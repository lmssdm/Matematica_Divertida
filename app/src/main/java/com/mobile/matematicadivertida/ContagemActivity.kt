package com.mobile.matematicadivertida

import android.app.Dialog
import android.content.Intent
import android.content.res.ColorStateList
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ContagemActivity : AppCompatActivity() {

    data class DesafioImagem(val imagemId: Int, val qtdCorreta: Int)

    val todosDesafios = listOf(
        DesafioImagem(R.drawable.img_um, 1),
        DesafioImagem(R.drawable.img_dois, 2),
        DesafioImagem(R.drawable.img_tres, 3),
        DesafioImagem(R.drawable.img_quatro, 4),
        DesafioImagem(R.drawable.img_cinco, 5),
        DesafioImagem(R.drawable.img_seis, 6),
        DesafioImagem(R.drawable.img_sete, 7),
        DesafioImagem(R.drawable.img_oito, 8),
        DesafioImagem(R.drawable.img_nove, 9),
        DesafioImagem(R.drawable.img_dez, 10)
    )

    var listaPerguntas = listOf<DesafioImagem>()
    var rodadaAtual = 0
    var acertos = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_contagem)

        listaPerguntas = todosDesafios.shuffled().take(5)
        mostrarPergunta()
    }

    fun mostrarPergunta() {
        if (rodadaAtual >= 5) {
            mostrarNotaFinalPersonalizada()
            return
        }

        val desafioDaVez = listaPerguntas[rodadaAtual]

        val imgView = findViewById<ImageView>(R.id.imgPergunta)
        imgView.setImageResource(desafioDaVez.imagemId)

        val opcoes = gerarOpcoes(desafioDaVez.qtdCorreta)

        val btn1 = findViewById<Button>(R.id.btnOpcao1)
        val btn2 = findViewById<Button>(R.id.btnOpcao2)
        val btn3 = findViewById<Button>(R.id.btnOpcao3)

        btn1.text = opcoes[0].toString()
        btn2.text = opcoes[1].toString()
        btn3.text = opcoes[2].toString()

        val ouvinteDeClique = { view: android.view.View ->
            val botaoClicado = view as Button
            val respostaEscolhida = botaoClicado.text.toString().toInt()

            verificarResposta(respostaEscolhida, desafioDaVez.qtdCorreta)
        }

        btn1.setOnClickListener(ouvinteDeClique)
        btn2.setOnClickListener(ouvinteDeClique)
        btn3.setOnClickListener(ouvinteDeClique)
    }

    fun gerarOpcoes(correta: Int): List<Int> {
        val lista = mutableListOf(correta)
        while (lista.size < 3) {
            val errada = (1..10).random()
            if (!lista.contains(errada)) {
                lista.add(errada)
            }
        }
        return lista.shuffled()
    }

    fun verificarResposta(escolhida: Int, correta: Int) {
        val acertou = escolhida == correta

        if (acertou) {
            acertos++
        }
        mostrarResultadoPersonalizado(acertou, correta)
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
            mostrarPergunta()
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