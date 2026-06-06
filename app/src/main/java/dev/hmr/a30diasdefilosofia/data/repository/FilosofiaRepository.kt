package dev.hmr.a30diasdefilosofia.data.repository

import dev.hmr.a30diasdefilosofia.R
import dev.hmr.a30diasdefilosofia.data.model.Dica

class FilosofiaRepository {
    companion object {
        val dicas = listOf<Dica>(
            // Item 1
            Dica(
                titleRes = R.string.maieutica_title,
                textRes = R.string.maieutica_text,
                descriptionRes = R.string.maieutica_image_description,
                imageRes = R.drawable.socrates
            ),
            // Item 2
            Dica(
                titleRes = R.string.teoria_das_formas_title,
                textRes = R.string.teoria_das_formas_text,
                descriptionRes = R.string.teoria_das_formas_image_description,
                imageRes = R.drawable.platao
            ),
            // Item 3
            Dica(
                titleRes = R.string.hilemorfismo_title,
                textRes = R.string.hilemorfismo_text,
                descriptionRes = R.string.hilemorfismo_image_description,
                imageRes = R.drawable.aristoteles_1
            ),
            // Item 4
            Dica(
                titleRes = R.string.eudaimonia_title,
                textRes = R.string.eudaimonia_text,
                descriptionRes = R.string.eudaimonia_image_description,
                imageRes = R.drawable.aristoteles_2
            ),
            // Item 5
            Dica(
                titleRes = R.string.ataraxia_title,
                textRes = R.string.ataraxia_text,
                descriptionRes = R.string.ataraxia_image_description,
                imageRes = R.drawable.epicuro
            ),
            // Item 6
            Dica(
                titleRes = R.string.iluminacao_divina_title,
                textRes = R.string.iluminacao_divina_text,
                descriptionRes = R.string.iluminacao_divina_image_description,
                imageRes = R.drawable.santo_agostinho
            ),
            // Item 7
            Dica(
                titleRes = R.string.escolastica_title,
                textRes = R.string.escolastica_text,
                descriptionRes = R.string.escolastica_image_description,
                imageRes = R.drawable.tomas_aquino
            ),
            // Item 8
            Dica(
                titleRes = R.string.nominalismo_title,
                textRes = R.string.nominalismo_text,
                descriptionRes = R.string.nominalismo_image_description,
                imageRes = R.drawable.guilherme_ockham
            ),
            // Item 9
            Dica(
                titleRes = R.string.realismo_politico_title,
                textRes = R.string.realismo_politico_text,
                descriptionRes = R.string.realismo_politico_image_description,
                imageRes = R.drawable.nicolau_maquiavel
            ),
            // Item 10
            Dica(
                titleRes = R.string.dualismo_cartesiano_title,
                textRes = R.string.dualismo_cartesiano_text,
                descriptionRes = R.string.dualismo_cartesiano_image_description,
                imageRes = R.drawable.rene_descartes
            ),
            // Item 11
            Dica(
                titleRes = R.string.monismo_de_substancia_title,
                textRes = R.string.monismo_de_substancia_text,
                descriptionRes = R.string.monismo_de_substancia_image_description,
                imageRes = R.drawable.baruch_espinoza
            ),
            // Item 12
            Dica(
                titleRes = R.string.tabula_rasa_title,
                textRes = R.string.tabula_rasa_text,
                descriptionRes = R.string.tabula_rasa_image_description,
                imageRes = R.drawable.john_locke
            ),
            // Item 13
            Dica(
                titleRes = R.string.contratualismo_title,
                textRes = R.string.contratualismo_text,
                descriptionRes = R.string.contratualismo_image_description,
                imageRes = R.drawable.leviata_hobbes
            ),
            // Item 14
            Dica(
                titleRes = R.string.ceticismo_radical_title,
                textRes = R.string.ceticismo_radical_text,
                descriptionRes = R.string.ceticismo_radical_image_description,
                imageRes = R.drawable.david_hume
            ),
            // Item 15
            Dica(
                titleRes = R.string.idealismo_transcendental_title,
                textRes = R.string.idealismo_transcendental_text,
                descriptionRes = R.string.idealismo_transcendental_image_description,
                imageRes = R.drawable.immanuel_kant_1
            ),
            // Item 16
            Dica(
                titleRes = R.string.imperativo_categorico_title,
                textRes = R.string.imperativo_categorico_text,
                descriptionRes = R.string.imperativo_categorico_image_description,
                imageRes = R.drawable.immanuel_kant_2
            ),
            // Item 17
            Dica(
                titleRes = R.string.dialetica_idealista_title,
                textRes = R.string.dialetica_idealista_text,
                descriptionRes = R.string.dialetica_idealista_image_description,
                imageRes = R.drawable.hegel
            ),
            // Item 18
            Dica(
                titleRes = R.string.materialismo_historico_dialetico_title,
                textRes = R.string.materialismo_historico_dialetico_text,
                descriptionRes = R.string.materialismo_historico_dialetico_image_description,
                imageRes = R.drawable.karl_marx
            ),
            // Item 19
            Dica(
                titleRes = R.string.utilitarismo_title,
                textRes = R.string.utilitarismo_text,
                descriptionRes = R.string.utilitarismo_image_description,
                imageRes = R.drawable.john_stuart_mill
            ),
            // Item 20
            Dica(
                titleRes = R.string.angustia_existencial_title,
                textRes = R.string.angustia_existencial_text,
                descriptionRes = R.string.angustia_existencial_image_description,
                imageRes = R.drawable.kierkegaard
            ),
            // Item 21
            Dica(
                titleRes = R.string.niilismo_title,
                textRes = R.string.niilismo_text,
                descriptionRes = R.string.niilismo_image_description,
                imageRes = R.drawable.nietzsche
            ),
            // Item 22
            Dica(
                titleRes = R.string.fenomenologia_title,
                textRes = R.string.fenomenologia_text,
                descriptionRes = R.string.fenomenologia_image_description,
                imageRes = R.drawable.edmund_husserl
            ),
            // Item 23
            Dica(
                titleRes = R.string.atomismo_logico_title,
                textRes = R.string.atomismo_logico_text,
                descriptionRes = R.string.atomismo_logico_image_description,
                imageRes = R.drawable.bertrand_russell
            ),
            // Item 24
            Dica(
                titleRes = R.string.giro_linguistico_title,
                textRes = R.string.giro_linguistico_text,
                descriptionRes = R.string.giro_linguistico_image_description,
                imageRes = R.drawable.ferdinand_saussure
            ),
            // Item 25
            Dica(
                titleRes = R.string.existencia_precede_essencia_title,
                textRes = R.string.existencia_precede_essencia_text,
                descriptionRes = R.string.existencia_precede_essencia_image_description,
                imageRes = R.drawable.jean_paul_sartre
            ),
            // Item 26
            Dica(
                titleRes = R.string.escola_de_frankfurt_title,
                textRes = R.string.escola_de_frankfurt_text,
                descriptionRes = R.string.escola_de_frankfurt_image_description,
                imageRes = R.drawable.frankfurt
            ),
            // Item 27
            Dica(
                titleRes = R.string.desconstrucao_title,
                textRes = R.string.desconstrucao_text,
                descriptionRes = R.string.desconstrucao_image_description,
                imageRes = R.drawable.jackie_elie_derrida
            ),
            // Item 28
            Dica(
                titleRes = R.string.biopolitica_title,
                textRes = R.string.biopolitica_text,
                descriptionRes = R.string.biopolitica_image_description,
                imageRes = R.drawable.michel_foucault
            ),
            // Item 29
            Dica(
                titleRes = R.string.agambenismo_title,
                textRes = R.string.agambenismo_text,
                descriptionRes = R.string.agambenismo_image_description,
                imageRes = R.drawable.giorgio_agamben
            ),
            // Item 30
            Dica(
                titleRes = R.string.realismo_especulativo_title,
                textRes = R.string.realismo_especulativo_text,
                descriptionRes = R.string.realismo_especulativo_image_description,
                imageRes = R.drawable.quentin_meillassoux
            )

        )
    }
}