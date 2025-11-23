package com.mobile.matematicadivertida

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Configura o botão para abrir o Jogo de Contagem
        val botaoContagem = findViewById<Button>(R.id.btnContagem)
        botaoContagem.setOnClickListener {
            val intent = Intent(this, ContagemActivity::class.java)
            startActivity(intent)
        }

        // Configura o botão para abrir o Jogo de Aritmética
        val botaoAritmetica = findViewById<Button>(R.id.btnAritmetica)
        botaoAritmetica.setOnClickListener {
            val intent = Intent(this, AritmeticaActivity::class.java)
            startActivity(intent)
        }

        // Configura o botão para abrir o Jogo do Maior Número
        val botaoMaiorNumero = findViewById<Button>(R.id.btnMaiorNumero)
        botaoMaiorNumero.setOnClickListener {
            val intent = Intent(this, MaiorNumeroActivity::class.java)
            startActivity(intent)
        }
    }
}