from odoo import api, fields, models

class PlacaBase(models.Model):
    _name = "placa_base"
    _description = "La placa base es el componente principal de un ordenador"

    name = fields.Char(string="Nombre", required=True)
    manufacturer = fields.Char(string="Fabricante", required=True)
    price = fields.Float(string="Precio", required=True)
    socket = fields.Selection([
        ("lga1700", "LGA 1700"),
        ("am4", "AM4"),
        ("am5", "AM5"),
    ], string="Socket", required=True)
    ddr = fields.Selection([
        ("ddr3", "DDR3"),
        ("ddr4", "DDR4"),
        ("ddr5", "DDR5"),
    ], string="Tipo de memoria RAM", required=True)
    max_ram = fields.Integer(string="RAM máxima GB", required=True)
    sata_ports = fields.Integer(string="Puertos SATA")
    m2_slots = fields.Integer(string="Conectores M.2")
    state = fields.Selection([
        ("nuevo", "Nueva"),
        ("disponible", "Disponible"),
        ("instalada", "Instalada"),
        ("averiada", "Averiada"),
    ], string="Estado", default="nuevo", required=True)
    purchase_date = fields.Date(string="Fecha de compra")
    warranty_end = fields.Date(string="Fin de garantía")
    description = fields.Text(string="Descripción")
    ordenador_ids = fields.One2many("ordenador", "mb_id", string="Ordenadores")