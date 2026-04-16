package com.example.trabalho

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class ClientActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_client)


        val etNome = findViewById<EditText>(R.id.etNomeCliente)
        val etCpf = findViewById<EditText>(R.id.etCpfCliente)
        val btnSalvar = findViewById<Button>(R.id.btnSalvarCliente)

        btnSalvar.setOnClickListener {
            val nome = etNome.text.toString()
            val cpf = etCpf.text.toString()


            if (nome.isEmpty() || cpf.isEmpty()) {
                Toast.makeText(this, "Preencha todos os campos!", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Cliente $nome salvo com sucesso!", Toast.LENGTH_SHORT).show()
                finish()
            }
        }
    }
}