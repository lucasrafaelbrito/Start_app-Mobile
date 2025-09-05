package com.example.applucasbrito

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        var Email = findViewById<EditText>(R.id.editTextEmail)
        var Senha = findViewById<EditText>(R.id.editTextSenha)
        var btnLogar = findViewById<Button>(R.id.buttonLogar)
        var btnCadastrar = findViewById<Button>(R.id.buttonCadastrar)

        btnLogar.setOnClickListener {
            if (Email.text.isEmpty() || Senha.text.isEmpty()) {
                Toast.makeText(this, "E-mail ou senha vazio", Toast.LENGTH_SHORT).show()
            } else {
                var Intent = Intent(this, ::class.java)
                startActivity(Intent)
            }
        }
        btnCadastrar.setOnClickListener{
            var Intent = Intent(this, ::class.java)
            startActivity(Intent)
        }

    }
}