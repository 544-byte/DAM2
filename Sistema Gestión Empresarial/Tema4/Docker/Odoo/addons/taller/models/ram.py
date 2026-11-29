from odoo import api, fields, models

class RAM(models.Model):
    _name = "ram"
    _description = "La memoria RAM es el almacenamiento volátil de un ordenador"

    name = fields.Char(string='Nombre de la memoria RAM', required=True)
    manufacturer = fields.Char(string='Fabricante', required=True)
    price = fields.Float(string='Precio de la memoria RAM', required=True)
    ddr = fields.Selection(
        selection=[
            ('ddr3', 'DDR3'),
            ('ddr4', 'DDR4'),
            ('ddr5', 'DDR5')
        ],
        string='Tipo de memoria RAM',
        required=True
    )
    capacity = fields.Integer(string='Capacidad GB', required=True)
    speed = fields.Float(string='Velocidad MHz', required=True)
    modules = fields.Integer(string='Número de módulos', default=1)
    ecc = fields.Boolean(string='Memoria ECC', default=False)
    state = fields.Selection(
        selection=[
            ('nuevo', 'Nueva'),
            ('disponible', 'Disponible'),
            ('instalada', 'Instalada'),
            ('averiada', 'Averiada')
        ],
        string='Estado',
        default='nuevo',
        required=True
    )
    purchase_date = fields.Date(string='Fecha de compra')
    warranty_end = fields.Date(string='Fin de garantía')
    description = fields.Text(string='Descripción')
    ordenador_ids = fields.One2many('ordenador', 'ram_id', string='Ordenadores')
