from odoo import api, fields, models
from odoo.exceptions import ValidationError


class Ordenador(models.Model):
    _name = "ordenador"
    _description = "El ordenador es el conjunto de componentes que lo forman"

    name = fields.Char(string="Nombre", required=True)
    serial_number = fields.Char(string="Número de serie", required=True)
    customer_id = fields.Many2one("res.partner", string="Cliente")
    mb_id = fields.Many2one("placa_base", string="Placa base", required=True)
    cpu_id = fields.Many2one("cpu", string="Procesador", required=True)
    ram_id = fields.Many2one("ram", string="Memoria RAM", required=True)
    storage = fields.Char(string="Almacenamiento")
    operating_system = fields.Char(string="Sistema operativo")
    state = fields.Selection([
        ("pendiente", "Pendiente de revisión"),
        ("diagnostico", "En diagnóstico"),
        ("reparacion", "En reparación"),
        ("reparado", "Reparado"),
        ("entregado", "Entregado"),
    ], string="Estado", default="pendiente", required=True)
    entry_date = fields.Date(string="Fecha de entrada", default=fields.Date.context_today)
    diagnosis_date = fields.Date(string="Fecha de diagnóstico")
    delivery_date = fields.Date(string="Fecha de entrega")
    description = fields.Text(string="Descripción y diagnóstico")
    estimated_days = fields.Integer(
        string="Días estimados",
        compute="_compute_estimated_days",
    )

    @api.depends("entry_date", "delivery_date")
    def _compute_estimated_days(self):
        for record in self:
            if record.entry_date and record.delivery_date:
                delta = record.delivery_date - record.entry_date
                record.estimated_days = max(delta.days, 0)
            else:
                record.estimated_days = 0

    @api.constrains("entry_date", "delivery_date")
    def _check_dates(self):
        for record in self:
            if record.entry_date and record.delivery_date:
                if record.delivery_date < record.entry_date:
                    raise ValidationError("La fecha de entrega no puede ser anterior a la de entrada.")

    @api.constrains("cpu_id", "mb_id", "ram_id")
    def _check_component_compatibility(self):
        for record in self:
            if record.cpu_id and record.mb_id:
                if record.cpu_id.socket != record.mb_id.socket:
                    raise ValidationError("El socket del procesador debe coincidir con el de la placa base.")
            if record.ram_id and record.mb_id:
                if record.ram_id.ddr != record.mb_id.ddr:
                    raise ValidationError("El tipo de memoria RAM debe coincidir con el admitido por la placa base.")

    @api.onchange("cpu_id", "mb_id", "ram_id")
    def _onchange_component_compatibility(self):
        if self.cpu_id and self.mb_id and self.cpu_id.socket != self.mb_id.socket:
            return {
                "warning": {
                    "title": "Incompatibilidad de socket",
                    "message": "La CPU y la placa base tienen sockets diferentes.",
                }
            }
        if self.ram_id and self.mb_id and self.ram_id.ddr != self.mb_id.ddr:
            return {
                "warning": {
                    "title": "Incompatibilidad de memoria",
                    "message": "La RAM no coincide con el tipo admitido por la placa base.",
                }
            }

    @api.onchange("state")
    def _onchange_state_dates(self):
        if self.state == "reparado" and not self.delivery_date:
            self.delivery_date = fields.Date.today()

    def action_diagnosticar(self):
        for record in self:
            if record.state != "pendiente":
                raise ValidationError("Solo puede diagnosticarse un ordenador pendiente.")
            record.write({"state": "diagnostico", "diagnosis_date": fields.Date.today()})

    def action_reparar(self):
        for record in self:
            if record.state != "diagnostico":
                raise ValidationError("Solo puede repararse un ordenador en diagnóstico.")
            record.write({"state": "reparacion"})

    def action_reparado(self):
        for record in self:
            if record.state != "reparacion":
                raise ValidationError("Solo puede marcarse como reparado un ordenador en reparación.")
            record.write({"state": "reparado", "delivery_date": fields.Date.today()})

    def action_entregar(self):
        for record in self:
            if record.state != "reparado":
                raise ValidationError("Solo puede entregarse un ordenador reparado.")
            record.write({"state": "entregado"})

    def write(self, vals):
        if "state" in vals:
            new_state = vals["state"]
            is_admin = self.env.user.has_group("base.group_system")
            if not is_admin:
                for record in self:
                    if record.state in ("reparado", "entregado"):
                        raise ValidationError("Un usuario normal no puede modificar un ordenador reparado o entregado.")
                    if new_state in ("reparado", "entregado"):
                        raise ValidationError("Solo un administrador puede marcar el ordenador como reparado o entregado.")
        return super().write(vals)