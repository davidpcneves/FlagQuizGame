package com.example.projeto_David_Neves_35294

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.widget.ImageView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.bumptech.glide.Glide
import com.example.projeto_David_Neves_35294.databinding.ActivityFinalBinding

class FinalActivity : AppCompatActivity() {
    private val binding by lazy { ActivityFinalBinding.inflate(layoutInflater) }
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
        binding.textviewMensagem.text = "Parabéns $user"
        binding.textviewPontos.text = pontos.toString() + "/10"

        val img: ImageView = binding.Final

        Glide.with(this)
            .asGif()
            .load(R.drawable.fim)
            .into(img)


        binding.btnJogarNovamente.setOnClickListener {

            Handler(Looper.getMainLooper()).postDelayed(
                {

                    val intent = Intent(this, MainActivity::class.java)
                    startActivity(intent)

                },1000)

        }

        binding.btnFechar.setOnClickListener {

            finishAffinity()

        }


        }


    }