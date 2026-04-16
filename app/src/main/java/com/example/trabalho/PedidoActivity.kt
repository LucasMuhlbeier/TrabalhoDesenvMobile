package com.example.trabalho

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import java.util.Locale

class PedidoActivity : AppCompatActivity() {

    private var numeroPedidoAtual = 1001
    private var totalAcumulado = 0.0
    private var quantidadeTotalItens = 0 // REQUISITO G: Contador de itens
    private var listaItensTexto = ""
    private val memoriaPedidos = mutableMapOf<String, String>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_pedido)

        // Referências do XML
        val etItem = findViewById<EditText>(R.id.etItemNome)
        val etValor = findViewById<EditText>(R.id.etItemValor)
        val etQtd = findViewById<EditText>(R.id.etItemQtd)
        val etParcelas = findViewById<EditText>(R.id.etParcelas)
        val etBusca = findViewById<EditText>(R.id.etBuscaPedido)

        val tvNumeroPedido = findViewById<TextView>(R.id.tvNumeroPedido)
        val tvListaVisivel = findViewById<TextView>(R.id.tvListaItens)
        val tvTotalFinal = findViewById<TextView>(R.id.tvTotalFinal)
        val tvListaParcelas = findViewById<TextView>(R.id.tvListaParcelas)

        val btnAdd = findViewById<Button>(R.id.btnAdicionarItem)
        val btnVista = findViewById<Button>(R.id.btnCalcularVista)
        val btnPrazo = findViewById<Button>(R.id.btnCalcularPrazo)
        val btnFinalizar = findViewById<Button>(R.id.btnFinalizarPedido)
        val btnBuscar = findViewById<Button>(R.id.btnBuscarPedido)

        tvNumeroPedido.text = "Pedido nº: $numeroPedidoAtual"


        btnAdd.setOnClickListener {
            val nome = etItem.text.toString()
            val vlrStr = etValor.text.toString()
            val qStr = etQtd.text.toString()


            if (nome.isEmpty() || vlrStr.isEmpty() || qStr.isEmpty()) {
                Toast.makeText(this, "Preencha todos os campos!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val valor = vlrStr.toDoubleOrNull() ?: 0.0
            val qtd = qStr.toIntOrNull() ?: 0


            if (valor > 0 && qtd > 0) {
                val subtotal = valor * qtd
                totalAcumulado += subtotal
                quantidadeTotalItens += qtd

                listaItensTexto += "$nome - $qtd x R$$valor = R$$subtotal\n"

                tvListaVisivel.text = listaItensTexto

                tvTotalFinal.text = String.format(Locale.US, "Total: R$ %.2f (%d itens)", totalAcumulado, quantidadeTotalItens)

                etItem.text.clear(); etValor.text.clear(); etQtd.text.clear()
            } else {
                Toast.makeText(this, "Valores devem ser maiores que zero!", Toast.LENGTH_SHORT).show()
            }
        }


        btnVista.setOnClickListener {
            if (totalAcumulado > 0) {
                val total = totalAcumulado * 0.95
                tvTotalFinal.text = String.format(Locale.US, "Total à Vista (-5%%): R$ %.2f", total)
                tvListaParcelas.text = "Condição: À Vista"
            }
        }


        btnPrazo.setOnClickListener {
            if (totalAcumulado > 0) {
                val pStr = etParcelas.text.toString()
                if (pStr.isNotEmpty()) {
                    val nParc = pStr.toIntOrNull() ?: 1
                    val totalComAcrescimo = totalAcumulado * 1.05
                    val valorParcela = totalComAcrescimo / nParc


                    var listaP = String.format(Locale.US, "Total à Prazo (+5%%): R$ %.2f\n", totalComAcrescimo)
                    for (i in 1..nParc) {
                        listaP += "Parcela $i: R$ " + String.format("%.2f", valorParcela) + "\n"
                    }

                    tvListaParcelas.text = listaP
                    tvTotalFinal.text = String.format(Locale.US, "Total: R$ %.2f", totalComAcrescimo)
                } else {
                    Toast.makeText(this, "Informe o nº de parcelas!", Toast.LENGTH_SHORT).show()
                }
            }
        }


        btnBuscar.setOnClickListener {
            val codigo = etBusca.text.toString()
            if (memoriaPedidos.containsKey(codigo)) {
                tvListaVisivel.text = "DADOS RECUPERADOS:\n" + memoriaPedidos[codigo]
                Toast.makeText(this, "Pedido $codigo encontrado!", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Pedido não encontrado!", Toast.LENGTH_SHORT).show()
            }
        }


        btnFinalizar.setOnClickListener {
            if (totalAcumulado > 0) {
                // Salva antes de limpar
                val resumo = "Itens:\n$listaItensTexto\n${tvTotalFinal.text}"
                memoriaPedidos[numeroPedidoAtual.toString()] = resumo

                Toast.makeText(this, "Pedido $numeroPedidoAtual cadastrado com sucesso!", Toast.LENGTH_LONG).show()


                totalAcumulado = 0.0
                quantidadeTotalItens = 0
                listaItensTexto = ""
                tvListaVisivel.text = "Itens:\n"
                tvTotalFinal.text = "Total: R$ 0.00"
                tvListaParcelas.text = "Parcelas:\n"
                etParcelas.text.clear()
                etBusca.text.clear()

                numeroPedidoAtual++
                tvNumeroPedido.text = "Pedido nº: $numeroPedidoAtual"
            }
        }
    }
}