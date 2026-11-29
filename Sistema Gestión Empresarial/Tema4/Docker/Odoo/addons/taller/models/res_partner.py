from odoo import api, fields, models

class ResPartner(models.Model):
    _inherit = "res.partner"
    
    device_request_ids = fields.One2many("device.request", "user_id")