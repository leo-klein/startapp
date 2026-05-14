package br.gov.sp.etec.gestaoestacionamento

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class SaidaActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_saida)

        val editPlaca = findViewById<EditText>(R.id.editPlacaSaida)
        val btnSaida = findViewById<Button>(R.id.btnConfirmarSaida)

        btnSaida.setOnClickListener {
            val placa = editPlaca.text.toString()

            if (placa.isNotEmpty()) {
                // Simulação de mensagem de sucesso
                Toast.makeText(this, "Saída do veículo $placa registrada!", Toast.LENGTH_LONG).show()

                editPlaca.text.clear()
            } else {
                Toast.makeText(this, "Por favor, digite a placa.", Toast.LENGTH_SHORT).show()
            }
        }
    }
}