package com.example.tictactoe

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.tictactoe.databinding.ActivitySelectionBinding

class selection : AppCompatActivity() {
    private  lateinit var  binding: ActivitySelectionBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        binding = ActivitySelectionBinding.inflate(layoutInflater)
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)
    binding.ai.setOnClickListener {
        startActivity(Intent(this,AiPlay::class.java))
    }
        binding.frnd.setOnClickListener {
            startActivity(Intent(this,playScreen::class.java))
        }
    }
}