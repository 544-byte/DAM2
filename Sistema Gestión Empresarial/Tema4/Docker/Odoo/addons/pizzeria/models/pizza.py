from odoo import api, models, fields
from odoo.exceptions import ValidationError

class Pizza(models.Model):
    _name = 'pizzeria_pizza'
    _description = 'Pizza de la pizzeria'

    name = fields.Char(string='Nombre', required=True)
    precio = fields.Float(string='Precio', required=True)
    precio_iva = fields.Float(string='Precio IVA', compute='_calcular_precio_iva')

    ingrediente_ids = fields.Many2many('pizzeria_ingrediente', string='Ingredientes')
    the_ingrediente_id = fields.Many2one(
        'pizzeria_ingrediente', string='Ingrediente Super Guapo'
    )

    def funcion(self):
        for record in self:
            self.precio = 100

    @api.depends('precio')
    def _calcular_precio_iva(self):
        for record in self:
            if self.precio:
                self.precio_iva = self.precio * 1.21
            else:
                self.precio_iva = 0.0

    @api.onchange('ingrediente_ids')
    def _recalcular_precio(self):
        for record in self:
            self.precio = len(self.ingrediente_ids) * 10

    @api.constrains('precio')
    def _check_precio(self):
        for record in self:
            if record.precio < 0.0:
                raise ValidationError("El precio no puede ser inferior a 0.0 €.")