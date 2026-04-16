package com.example.trabalho

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class ProdutoActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_produto)


        val etCod = findViewById<EditText>(R.id.etCodProduto)
        val etDesc = findViewById<EditText>(R.id.etDescProduto)
        val etValor = findViewById<EditText>(R.id.etValorProduto)
        val btnSalvar = findViewById<Button>(R.id.btnSalvarProduto)

        btnSalvar.setOnClickListener {
            val desc = etDesc.text.toString()
            val valorStr = etValor.text.toString()


            if (desc.isEmpty() || valorStr.isEmpty()) {
                Toast.makeText(this, "Preencha todos os campos!", Toast.LENGTH_SHORT).show()
            } else {
                val valor = valorStr.toDouble()
                if (valor <= 0) {
                    Toast.makeText(this, "O valor deve ser maior que zero!", Toast.LENGTH_SHORT).show()
                } else {
                    Toast.makeText(this, "Produto $desc cadastrado!", Toast.LENGTH_SHORT).show()
                    finish()
                }
            }
        }
    }
}