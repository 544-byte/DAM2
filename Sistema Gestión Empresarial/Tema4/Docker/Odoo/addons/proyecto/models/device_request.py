from odoo import api, fields, models

class DeviceRequest(models.Model):
    _name = "device.request"
    _description = "Descripcion"

    reason = fields.Char()

    device_id = fields.Many2one("device", string="Dispositivo")
    user_id = fields.Many2one("res.partner", string="Usuario")