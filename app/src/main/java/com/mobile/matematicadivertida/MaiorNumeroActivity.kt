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

class MaiorNumeroActivity : AppCompatActivity() {

    var rodadaAtual = 0
    var acertos = 0
    var respostaCorreta = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_maior_numero)

        gerarDesafio()

        val btn = findViewById<Button>(R.id.btnConfirmarMaior)
        btn.setOnClickListener {
            val campo = findViewById<EditText>(R.id.edtRespostaMaior)
            val texto = campo.text.toString()

            if (texto.isNotEmpty()) {
                verificar(texto.toInt())
                campo.text.clear()
            }
        }
    }

    fun gerarDesafio() {
        if (rodadaAtual >= 5) {
            mostrarNotaFinalPersonalizada()
            return
        }

        val d1 = (0..9).random()
        val d2 = (0..9).random()
        val d3 = (0..9).random()

        val txt = findViewById<TextView>(R.id.txtDigitos)
        txt.text = "$d1  -  $d2  -  $d3"

        val listaNumeros = listOf(d1, d2, d3).sortedDescending()
        val respostaString = "${listaNumeros[0]}${listaNumeros[1]}${listaNumeros[2]}"
        respostaCorreta = respostaString.toInt()
    }

    fun verificar(respostaUsuario: Int) {
        val acertou = respostaUsuario == respostaCorreta

        if (acertou) acertos++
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
            txtMensagem.text = "O maior número era $respostaCerta."
            btnAcao.backgroundTintList = ColorStateList.valueOf(Color.parseColor("#D32F2F"))
        }

        btnAcao.setOnClickListener {
            dialog.dismiss()
            rodadaAtual++
            gerarDesafio()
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