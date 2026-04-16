package com.example.trabalho

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.layout)

        val btnCliente = findViewById<Button>(R.id.btnAbrirCliente)
        val btnProduto = findViewById<Button>(R.id.btnAbrirProduto)
        val btnPedido = findViewById<Button>(R.id.btnAbrirPedido)

        btnCliente.setOnClickListener {
            startActivity(Intent(this, ClientActivity::class.java))
        }

        btnProduto.setOnClickListener {
            startActivity(Intent(this, ProdutoActivity::class.java))
        }

        btnPedido.setOnClickListener {
            startActivity(Intent(this, PedidoActivity::class.java))
        }
    }
}