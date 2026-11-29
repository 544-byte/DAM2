from odoo import api, models, fields

class Ingrediente(models.Model):
    _name = 'pizzeria_ingrediente'
    _description = 'Ingrediente de la Pizza'

    name = fields.Char(string='Nombre', required=True)

    pizza_ids = fields.Many2many('pizzeria_pizza', string='Pizza')

    pizza_guay_ids = fields.One2many(
        'pizzeria_pizza', 'the_ingrediente_id', string='Ingrediente Super Guapo'
    )