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
import com.example.projeto_David_Neves_35294.databinding.ActivitySplashScreenBinding


class SplashScreen : AppCompatActivity() {

   private val binding by lazy { ActivitySplashScreenBinding.inflate(layoutInflater) }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val img:ImageView=binding.gifAnimado

        Glide.with(this)
            .asGif()
            .load(R.drawable.splash)
            .into(img)

        Handler(Looper.getMainLooper()).postDelayed({

            val intent= Intent(this, MainActivity::class.java)
            startActivity(intent)

        },10000) //alterar para 10s
    }
}