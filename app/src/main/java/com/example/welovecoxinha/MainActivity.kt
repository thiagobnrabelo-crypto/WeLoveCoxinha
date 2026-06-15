package com.example.welovecoxinha

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val cardCardapio = findViewById<CardView>(R.id.cardCardapio)
        val cardPromocoes = findViewById<CardView>(R.id.cardPromocoes)
        val cardContato = findViewById<CardView>(R.id.cardContato)

        cardCardapio.setOnClickListener {
            startActivity(Intent(this, CardapioActivity::class.java))
        }

        cardPromocoes.setOnClickListener {
            startActivity(Intent(this, PromocoesActivity::class.java))
        }

        cardContato.setOnClickListener {
            startActivity(Intent(this, ContatoActivity::class.java))
        }
    }
}