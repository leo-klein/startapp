package br.gov.sp.etec.gestaoestacionamento

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.ListView
import androidx.appcompat.app.AppCompatActivity

class HistoricoActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_historico)

        val listaHistorico = findViewById<ListView>(R.id.listaHistorico)

        val dadosHistorico = listOf(
            "ABC-1234 | Saída: 10:30",
            "XYZ-9876 | Saída: 11:15",
            "KJH-4455 | Saída: 12:00",
            "OPQ-1122 | Saída: 14:45",
            "LMN-3344 | Saída: 16:20"
        )

        val adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, dadosHistorico)
        listaHistorico.adapter = adapter
    }
}