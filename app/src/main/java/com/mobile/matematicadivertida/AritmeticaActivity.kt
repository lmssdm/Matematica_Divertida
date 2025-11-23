package com.mobile.matematicadivertida

import android.app.Dialog
import android.content.res.ColorStateList
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import kotlin.random.Random

class AritmeticaActivity : AppCompatActivity() {

    var rodadaAtual = 0
    var acertos = 0
    var respostaCorreta = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_aritmetica)

        gerarNovaConta()

        val btn = findViewById<Button>(R.id.btnResponder)
        btn.setOnClickListener {
            val campoTexto = findViewById<EditText>(R.id.edtResposta)
            val textoDigitado = campoTexto.text.toString()

            if (textoDigitado.isNotEmpty()) {
                val respostaUsuario = textoDigitado.toInt()
                verificarResposta(respostaUsuario)
                campoTexto.text.clear()
            }
        }
    }

    fun gerarNovaConta() {
        if (rodadaAtual >= 5) {
            mostrarNotaFinalPersonalizada()
            return
        }

        val num1 = (0..9).random()
        val num2 = (0..9).random()
        val ehSoma = Random.nextBoolean()

        val txtEquacao = findViewById<TextView>(R.id.txtEquacao)

        if (ehSoma) {
            respostaCorreta = num1 + num2
            txtEquacao.text = "$num1 + $num2"
        } else {
            respostaCorreta = num1 - num2
            txtEquacao.text = "$num1 - $num2"
        }
    }

    fun verificarResposta(respostaUsuario: Int) {
        val acertou = respostaUsuario == respostaCorreta

        if (acertou) {
            acertos++
        }
        mostrarResultadoPersonalizado(acertou, respostaCorreta)
    }

    fun mostrarResultadoPersonalizado(acertou: Boolean, respostaCerta: Int?) {
        val dialog = Dialog(this)
        dialog.setContentView(R.layout.dialogo_personalizado)
        dialog.window?.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
        dialog.setCancelable(false)

        val txtIcone = dialog.findViewById<TextView>(R.id.txtIcone)
        val txtTitulo = dialog.findViewById<TextView>(R.id.txtTitulo)
        val txtMensagem = dialog.findViewById<TextView>(R.id.txtMensagem)
        val btnAcao = dialog.findViewById<Button>(R.id.btnAcao)

        if (acertou) {
            txtIcone.text = "✅"
            txtTitulo.text = "Muito Bem!"
            txtMensagem.text = "Você acertou a resposta."
            btnAcao.backgroundTintList = ColorStateList.valueOf(Color.parseColor("#388E3C"))
        } else {
            txtIcone.text = "❌"
            txtTitulo.text = "Que pena!"
            txtMensagem.text = "A resposta correta era $respostaCerta."
            btnAcao.backgroundTintList = ColorStateList.valueOf(Color.parseColor("#D32F2F"))
        }

        btnAcao.setOnClickListener {
            dialog.dismiss()
            rodadaAtual++
            gerarNovaConta()
        }

        dialog.show()
    }

    fun mostrarNotaFinalPersonalizada() {
        val dialog = Dialog(this)
        dialog.setContentView(R.layout.dialogo_personalizado)
        dialog.window?.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
        dialog.setCancelable(false)

        val txtIcone = dialog.findViewById<TextView>(R.id.txtIcone)
        val txtTitulo = dialog.findViewById<TextView>(R.id.txtTitulo)
        val txtMensagem = dialog.findViewById<TextView>(R.id.txtMensagem)
        val btnAcao = dialog.findViewById<Button>(R.id.btnAcao)

        val nota = acertos * 20

        txtIcone.text = "🏆"
        txtTitulo.text = "Fim de Jogo!"
        txtMensagem.text = "Sua nota final foi:\n$nota pontos"
        txtMensagem.textSize = 20f
        btnAcao.text = "VOLTAR AO MENU"
        btnAcao.backgroundTintList = ColorStateList.valueOf(Color.parseColor("#1976D2"))

        btnAcao.setOnClickListener {
            dialog.dismiss()
            finish()
        }

        dialog.show()
    }
}