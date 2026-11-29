package com.ecoresilia.app.data

data class HouseholdProfile(
    val adults: Int = 1,
    val children: Int = 0,
    val babies: Int = 0,
    val olderAdults: Int = 0,
    val pets: Int = 0
) {
    val people: Int
        get() = adults + children + babies + olderAdults

    fun isValid(): Boolean {
        return adults >= 0 &&
            children >= 0 &&
            babies >= 0 &&
            olderAdults >= 0 &&
            pets in 0..20 &&
            people in 1..20
    }
}

data class HouseholdRecommendation(
    val title: String,
    val description: String
)

object HouseholdRecommendations {

    fun forProfile(
        profile: HouseholdProfile
    ): List<HouseholdRecommendation> {

        require(profile.isValid()) {
            "Perfil familiar invalido"
        }

        return buildList {
            add(
                HouseholdRecommendation(
                    "Agua potable y alimentos",
                    "Organiza reservas adecuadas para ${profile.people} personas. Ajusta las cantidades segun edades, clima y necesidades."
                )
            )

            add(
                HouseholdRecommendation(
                    "Documentos y contactos",
                    "Guarda copias protegidas de documentos y una lista de contactos de emergencia."
                )
            )

            add(
                HouseholdRecommendation(
                    "Botiquin",
                    "Revisa materiales de primeros auxilios y medicamentos personales indicados."
                )
            )

            if (profile.children > 0) {
                add(
                    HouseholdRecommendation(
                        "Preparacion para niños",
                        "Considera alimentos, ropa, identificacion y elementos de tranquilidad para ${profile.children} niño(s)."
                    )
                )
            }

            if (profile.babies > 0) {
                add(
                    HouseholdRecommendation(
                        "Articulos para bebes",
                        "Prepara pañales, alimento apropiado y suministros individuales para ${profile.babies} bebe(s)."
                    )
                )
            }

            if (profile.olderAdults > 0) {
                add(
                    HouseholdRecommendation(
                        "Adultos mayores",
                        "Revisa medicamentos prescritos, ayudas para movilidad y necesidades de ${profile.olderAdults} adulto(s) mayor(es)."
                    )
                )
            }

            if (profile.pets > 0) {
                add(
                    HouseholdRecommendation(
                        "Mascotas",
                        "Considera agua, alimento, identificacion y transportadoras para ${profile.pets} mascota(s)."
                    )
                )
            }
        }
    }
}