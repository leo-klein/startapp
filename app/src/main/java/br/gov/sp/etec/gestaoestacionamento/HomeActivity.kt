package br.gov.sp.etec.gestaoestacionamento

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity

class HomeActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)
    }

    fun abrirEntrada(view: View) {
        val intent = Intent(this, EntradaActivity::class.java)
        startActivity(intent)
    }

    fun abrirSaida(view: View) {
        val intent = Intent(this, SaidaActivity::class.java)
        startActivity(intent)
    }

    fun abrirVagas(view: View) {
        // Ajustado para o nome da Activity que criamos antes
        val intent = Intent(this, VagasLivresActivity::class.java)
        startActivity(intent)
    }

    fun abrirHistorico(view: View) {
        val intent = Intent(this, HistoricoActivity::class.java)
        startActivity(intent)
    }
}