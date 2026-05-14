package br.gov.sp.etec.gestaoestacionamento

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.ListView
import androidx.appcompat.app.AppCompatActivity

class VagasLivresActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_vagas_livres)

        val listaLivres = findViewById<ListView>(R.id.listaLivres)

        // Dados de exemplo para o visual do app
        val minhasVagas = listOf(
            "Vaga A-01",
            "Vaga A-02",
            "Vaga B-05",
            "Vaga B-07",
            "Vaga C-01"
        )

        val adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, minhasVagas)
        listaLivres.adapter = adapter
    }
}