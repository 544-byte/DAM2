{
    'name': 'Taller de Mantenimiento',
    'version': '1.0',
    'description': "Modulo representativo de un taller de mantenimiento",
    'depends': [
        'base_setup'
    ],
    'data': [
        'security/ir.model.access.csv',
        'views/ordenador_views.xml',
        'views/cpu_views.xml',
        'views/placa_base_views.xml',
        'views/ram_views.xml',
    ],
    'installable': True,
    'application': True,
    'auto_install': False
}
