package com.exemplo.notas

import android.app.Activity
import android.os.Bundle
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class AtividadePrincipal : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(32, 32, 32, 32)
        }

        val titulo = TextView(this).apply {
            text = "Minhas Notas"
            textSize = 22f
            gravity = Gravity.CENTER
        }
        layout.addView(titulo)

        val botao = Button(this).apply {
            text = "Abrir"
            setOnClickListener {
                titulo.text = "Forja ativa"
            }
        }
        layout.addView(botao)

        setContentView(layout)
    }
}
