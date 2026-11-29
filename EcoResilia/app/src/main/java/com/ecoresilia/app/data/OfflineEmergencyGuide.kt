package com.ecoresilia.app.data

data class EmergencyGuideSection(
    val title: String,
    val instructions: List<String>
)

object OfflineEmergencyGuide {

    val sections = listOf(
        EmergencyGuideSection(
            title = "Antes de una emergencia",
            instructions = listOf(
                "Identifica rutas de evacuacion y zonas seguras de tu vivienda.",
                "Organiza un punto de encuentro familiar.",
                "Prepara y revisa periodicamente tu mochila de emergencia.",
                "Participa en simulacros y revisa los planes locales."
            )
        ),
        EmergencyGuideSection(
            title = "Durante un sismo",
            instructions = listOf(
                "Protegete de objetos que puedan caer. Agachate, cubrete y sujetate cuando corresponda.",
                "Alejate de ventanas, cristales y muebles inestables.",
                "Evita correr hacia las salidas durante el movimiento.",
                "Sigue las indicaciones de seguridad del lugar."
            )
        ),
        EmergencyGuideSection(
            title = "Despues de un sismo",
            instructions = listOf(
                "Comprueba si hay personas heridas y solicita ayuda cuando sea necesario.",
                "Evalua los riesgos antes de desplazarte o ingresar a edificios dañados.",
                "Mantente atento a replicas y a la informacion oficial.",
                "Evita cables caidos, instalaciones dañadas y zonas peligrosas."
            )
        ),
        EmergencyGuideSection(
            title = "Ante inundaciones",
            instructions = listOf(
                "Alejate de cauces, quebradas y zonas inundadas.",
                "Nunca intentes cruzar corrientes de agua a pie o en vehiculo.",
                "Busca zonas seguras siguiendo instrucciones de las autoridades.",
                "No manipules equipos electricos en areas inundadas."
            )
        ),
        EmergencyGuideSection(
            title = "Ante deslizamientos",
            instructions = listOf(
                "Presta atencion a grietas, caida de rocas y movimientos inusuales del terreno.",
                "Alejate de pendientes inestables y cauces de huaicos.",
                "Evacua hacia un lugar seguro si las autoridades lo indican.",
                "No regreses a una zona afectada sin confirmar que sea segura."
            )
        ),
        EmergencyGuideSection(
            title = "Comunicacion familiar",
            instructions = listOf(
                "Acuerda un contacto de referencia fuera de la zona afectada.",
                "Ten anotados telefonos importantes, incluso si no hay internet.",
                "Usa la radio y los canales oficiales para obtener informacion.",
                "Esta guia es orientativa y no sustituye las indicaciones de las autoridades."
            )
        )
    )
}