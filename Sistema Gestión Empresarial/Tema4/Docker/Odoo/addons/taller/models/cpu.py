from odoo import api, fields, models
from odoo.exceptions import ValidationError


class CPU(models.Model):
    _name = "cpu"
    _description = "El procesador que ejecuta las instrucciones de un ordenador"

    name = fields.Char(string="Nombre", required=True)
    manufacturer = fields.Selection([
        ("intel", "Intel"),
        ("amd", "AMD"),
    ], string="Fabricante", required=True)
    price = fields.Float(string="Precio", required=True)
    socket = fields.Selection([
        ("lga1700", "LGA 1700"),
        ("am4", "AM4"),
        ("am5", "AM5"),
    ], string="Socket", required=True)
    speed = fields.Float(string="Velocidad GHz", required=True)
    cores = fields.Integer(string="Núcleos", required=True)
    threads = fields.Integer(string="Hilos", required=True)
    integrated_graphics = fields.Boolean(string="Gráficos integrados", default=False)
    state = fields.Selection([
        ("nuevo", "Nuevo"),
        ("disponible", "Disponible"),
        ("instalada", "Instalada"),
        ("averiado", "Averiado"),
    ], string="Estado", default="nuevo", required=True)
    purchase_date = fields.Date(string="Fecha de compra")
    warranty_end = fields.Date(string="Fin de garantía")
    description = fields.Text(string="Descripción")
    ordenador_ids = fields.One2many("ordenador", "cpu_id", string="Ordenadores")
    ordenador_count = fields.Integer(
        string="Número de ordenadores",
        compute="_compute_ordenador_count",
    )

    @api.depends("ordenador_ids")
    def _compute_ordenador_count(self):
        for record in self:
            record.ordenador_count = len(record.ordenador_ids)

    @api.onchange("price")
    def _onchange_price(self):
        if self.price is not None and self.price < 0:
            return {
                "warning": {
                    "title": "Precio no válido",
                    "message": "El precio de la CPU no puede ser negativo.",
                }
            }

    @api.constrains("price", "cores", "threads")
    def _check_values(self):
        for record in self:
            if record.price < 0:
                raise ValidationError("El precio no puede ser negativo.")
            if record.cores < 1:
                raise ValidationError("La CPU debe tener al menos un núcleo.")
            if record.threads < record.cores:
                raise ValidationError("El número de hilos no puede ser menor que el de núcleos.")

    def action_disponible(self):
        self.write({"state": "disponible"})

    def action_instalada(self):
        self.write({"state": "instalada"})

    def action_averiado(self):
        self.write({"state": "averiado"})