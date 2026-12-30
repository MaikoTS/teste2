package com.exemplo.notas

import android.app.Activity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView

class LoginActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        title = "Login"

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(32, 32, 32, 32)
        }

        val campo0 = EditText(this).apply {
            hint = "email"
            textSize = 15f
        }
        layout.addView(campo0)
        val campo1 = EditText(this).apply {
            hint = "senha"
            textSize = 15f
        }
        layout.addView(campo1)

        val resultado = TextView(this).apply {
            textSize = 14f
        }
        layout.addView(resultado)

        val salvar = Button(this).apply {
            text = "Salvar"
            setOnClickListener {
                val texto = StringBuilder()
            resultado.append("email: ${campo0.text}\n")
            resultado.append("senha: ${campo1.text}\n")

                resultado.text = texto.toString()
            }
        }
        layout.addView(salvar)

        setContentView(layout)
    }
}
