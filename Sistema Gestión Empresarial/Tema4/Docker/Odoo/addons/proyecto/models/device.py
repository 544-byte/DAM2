from odoo import api, fields, models

class Device(models.Model):
    _name = "device"
    _description = "Descripcion"

    name = fields.Char()
    request_date = fields.Datetime()

    request_ids = fields.One2many("device.request", "device_id")