package com.ecoresilia.app.data

object EmergencyNoticeSamples {

    // Ejemplos ficticios. No representan eventos reales.
    // Solo se muestran cuando el usuario activa
    // expresamente el modo demostracion.

    val examples = listOf(
        EmergencyNotice(
            id = "demo-sismo",
            title = "EJEMPLO: Preparacion ante un sismo",
            description = "Ante un movimiento sismico, identifica zonas seguras y sigue las recomendaciones de las autoridades.",
            category = EmergencyNoticeCategory.SISMO,
            source = "SIMULACION EDUCATIVA",
            issuedAtEpochMs = 0L,
            isOfficialVerified = false
        ),
        EmergencyNotice(
            id = "demo-lluvia",
            title = "EJEMPLO: Lluvias intensas",
            description = "Como ejercicio, revisa rutas seguras y evita zonas que puedan inundarse.",
            category = EmergencyNoticeCategory.LLUVIAS,
            source = "SIMULACION EDUCATIVA",
            issuedAtEpochMs = 0L,
            isOfficialVerified = false
        ),
        EmergencyNotice(
            id = "demo-huaico",
            title = "EJEMPLO: Riesgo de huaicos",
            description = "Como medida preventiva, identifica quebradas y rutas de evacuacion de tu localidad.",
            category = EmergencyNoticeCategory.DESLIZAMIENTO,
            source = "SIMULACION EDUCATIVA",
            issuedAtEpochMs = 0L,
            isOfficialVerified = false
        ),
        EmergencyNotice(
            id = "demo-inundacion",
            title = "EJEMPLO: Prevencion de inundaciones",
            description = "Nunca cruces corrientes de agua y sigue las indicaciones de evacuacion de las autoridades.",
            category = EmergencyNoticeCategory.INUNDACION,
            source = "SIMULACION EDUCATIVA",
            issuedAtEpochMs = 0L,
            isOfficialVerified = false
        )
    )
}