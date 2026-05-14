package br.gov.sp.etec.gestaoestacionamento

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class EntradaActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_entrada)

        val editPlaca = findViewById<EditText>(R.id.editPlaca)
        val editModelo = findViewById<EditText>(R.id.editModelo)
        val editVaga = findViewById<EditText>(R.id.editVaga)
        val btnRegistrar = findViewById<Button>(R.id.btnRegistrar)

        btnRegistrar.setOnClickListener {
            val placa = editPlaca.text.toString()
            val modelo = editModelo.text.toString()
            val vaga = editVaga.text.toString()

            if (placa.isNotEmpty() && vaga.isNotEmpty()) {
                Toast.makeText(this, "Veículo $modelo ($placa) registrado na vaga $vaga", Toast.LENGTH_SHORT).show()

                editPlaca.text.clear()
                editModelo.text.clear()
                editVaga.text.clear()
            } else {
                Toast.makeText(this, "Preencha a Placa e a Vaga!", Toast.LENGTH_SHORT).show()
            }
        }
    }
}