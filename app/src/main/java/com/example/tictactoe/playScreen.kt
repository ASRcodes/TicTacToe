package com.example.tictactoe

import android.os.Bundle
import android.view.View
import android.widget.ImageView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.example.tictactoe.databinding.ActivityPlayScreenBinding

class playScreen : AppCompatActivity() {
    private var flag =0

    private var gameActive = true

    var holdState = intArrayOf(2,2,2,2,2,2,2,2,2)
    var Wposition = arrayOf(
        intArrayOf(0, 1, 2),
        intArrayOf(3, 4, 5),
        intArrayOf(6, 7, 8),
        intArrayOf(0, 3, 6),
        intArrayOf(1, 4, 7),
        intArrayOf(2, 5, 8),
        intArrayOf(0, 4, 8),
        intArrayOf(2, 4, 6)
    )

    private lateinit var binding: ActivityPlayScreenBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        binding = ActivityPlayScreenBinding.inflate(layoutInflater)
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)
    }
    fun tap(view : View) {
        val imageView = view as ImageView
//        On click of images we'll first do count++
        val tapped = Integer.parseInt(imageView.getTag().toString())
        if(!gameActive){
            gameReset(view)
        }
        if (holdState[tapped]==2 && gameActive){
            holdState[tapped] = flag
            if (flag == 0){
                imageView.setImageResource(R.drawable.xy)
                flag = 1
                binding.winnerText.text = "O's Turn tap to play"
            }
            else{
                imageView.setImageResource(R.drawable.ooo)
                flag = 0
                binding.winnerText.text = "X's Turn tap to play"
            }
        }
        Wposition.forEach { innerArray ->
            val firstEle = holdState[innerArray[0]]
            val secondEle = holdState[innerArray[1]]
            val thirdEle = holdState[innerArray[2]]

            if(firstEle==secondEle && secondEle == thirdEle && firstEle != 2){
                gameActive = false
                if (firstEle==0){
                    binding.winnerText.text = "X is the winner"
                }
                else{
                    binding.winnerText.text = "O is the winner"
                }
            }
        }
        if (gameActive){
            var isDraw = true
            for (element in holdState){
                if (element==2) {
                    isDraw = false
                    break
                }
            }
            if (isDraw){
                gameActive = false
                binding.winnerText.text = "It's a draw..."
            }
        }
    }
    fun gameReset(view: View){
        gameActive = true
        flag = 0
        holdState.fill(2)

        binding.imageView1.setImageResource(0)
        binding.imageView2.setImageResource(0)
        binding.imageView3.setImageResource(0)
        binding.imageView4.setImageResource(0)
        binding.imageView5.setImageResource(0)
        binding.imageView6.setImageResource(0)
        binding.imageView7.setImageResource(0)
        binding.imageView8.setImageResource(0)
        binding.imageView9.setImageResource(0)

        binding.winnerText.text = "X's Turn tap to play"

        Toast.makeText(this, "Game has been reset", Toast.LENGTH_SHORT).show()
    }
}