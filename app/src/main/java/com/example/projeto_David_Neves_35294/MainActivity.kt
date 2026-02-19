package com.example.projeto_David_Neves_35294

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.projeto_David_Neves_35294.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private val binding by lazy { ActivityMainBinding.inflate(layoutInflater) }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding.btnIniciarJogo.setOnClickListener{
            val user=binding.txtUser.text.toString()

            if(user.isEmpty() ){
                Toast.makeText(this,"Por favor insira o Nome de Utilizador para continuar!!!",
                    Toast.LENGTH_LONG).show()

            }

            else {
                val intent = Intent(this, Nivel1::class.java)
                intent.putExtra("user", user)
                startActivity(intent)
            }
        }

    }
}