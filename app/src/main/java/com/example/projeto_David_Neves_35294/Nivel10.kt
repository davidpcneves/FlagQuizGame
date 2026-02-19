package com.example.projeto_David_Neves_35294

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.projeto_David_Neves_35294.databinding.ActivityNivel10Binding

class Nivel10 : AppCompatActivity() {

    private val binding by lazy { ActivityNivel10Binding.inflate(layoutInflater) }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }


        val i = intent
        val user = i.getStringExtra("user")
        var pontos = i.getIntExtra("pontos", 0)
        binding.textviewMensagem.text = "Bem-vindo $user"
        binding.textviewPontos.text = pontos.toString()

        //OPÇÃO CERTA

        binding.btnOpcaoC.setOnClickListener {
            binding.btnOpcaoC.setBackgroundColor(ContextCompat.getColor(this, R.color.verde))

            pontos += 1
            binding.textviewPontos.text = pontos.toString()

            pontos.toString().toInt()
            Handler(Looper.getMainLooper()).postDelayed({
                val intent = Intent(this, FinalActivity::class.java)
                intent.putExtra("user", user)
                intent.putExtra("pontos", pontos)
                startActivity(intent)

            }, 1000)
        }


        //OPÇÕES ERRADAS

        binding.btnOpcaoD.setOnClickListener {
            binding.btnOpcaoD.setBackgroundColor(ContextCompat.getColor(this, R.color.vermelho))

            pontos += 0
            binding.textviewPontos.text = pontos.toString()

            pontos.toString().toInt()
            Handler(Looper.getMainLooper()).postDelayed({
                val intent = Intent(this, FinalActivity::class.java)
                intent.putExtra("user", user)
                intent.putExtra("pontos", pontos)
                startActivity(intent)

            }, 1000)
        }
        binding.btnOpcaoB.setOnClickListener {
            binding.btnOpcaoB.setBackgroundColor(ContextCompat.getColor(this, R.color.vermelho))

            pontos += 0
            binding.textviewPontos.text = pontos.toString()

            pontos.toString().toInt()
            Handler(Looper.getMainLooper()).postDelayed({
                val intent = Intent(this, FinalActivity::class.java)
                intent.putExtra("user", user)
                intent.putExtra("pontos", pontos)
                startActivity(intent)

            }, 1000)
        }
        binding.btnOpcaoA.setOnClickListener {
            binding.btnOpcaoA.setBackgroundColor(ContextCompat.getColor(this, R.color.vermelho))

            pontos += 0
            binding.textviewPontos.text = pontos.toString()

            pontos.toString().toInt()
            Handler(Looper.getMainLooper()).postDelayed({
                val intent = Intent(this, FinalActivity::class.java)
                intent.putExtra("user", user)
                intent.putExtra("pontos", pontos)
                startActivity(intent)

            }, 1000)
        }
    }
}