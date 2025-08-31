
package com.example.tictactoe

import android.os.Bundle
import android.view.View
import android.widget.ImageView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.example.tictactoe.databinding.ActivityAiPlayBinding
import kotlin.random.Random

class AiPlay : AppCompatActivity() {
    private var flag = 0 // 0 for player, 1 for device

    private var gameActive = true

    var holdState = intArrayOf(2, 2, 2, 2, 2, 2, 2, 2, 2)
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
private lateinit var binding: ActivityAiPlayBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        binding = ActivityAiPlayBinding.inflate(layoutInflater)
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)
    }
    fun tap(view: View) {
        if (!gameActive) {
            gameReset(view)
            return
        }

        val imageView = view as ImageView
        val tapped = Integer.parseInt(imageView.getTag().toString())

        if (holdState[tapped] == 2 && gameActive) {
            holdState[tapped] = flag
            updateBoard(imageView, flag)
            checkForWin()
            if (gameActive) {
                if (isDraw()) {
                    binding.winnerText.text = "It's a draw..."
                } else {
                    if (flag == 0) {
                        flag = 1
                        deviceMove()
                    }
                }
            }
        }
    }

    private fun updateBoard(imageView: ImageView, player: Int) {
        if (player == 0) {
            imageView.setImageResource(R.drawable.xy)
            binding.winnerText.text = "O's Turn tap to play"
        } else {
            imageView.setImageResource(R.drawable.ooo)
            binding.winnerText.text = "X's Turn tap to play"
        }
    }

    private fun checkForWin() {
        Wposition.forEach { innerArray ->
            val firstEle = holdState[innerArray[0]]
            val secondEle = holdState[innerArray[1]]
            val thirdEle = holdState[innerArray[2]]

            if (firstEle == secondEle && secondEle == thirdEle && firstEle != 2) {
                gameActive = false
                if (firstEle == 0) {
                    binding.winnerText.text = "X is the winner"
                } else {
                    binding.winnerText.text = "O is the winner"
                }
            }
        }
    }

    private fun isDraw(): Boolean {
        for (element in holdState) {
            if (element == 2) {
                return false
            }
        }
        gameActive = false
        return true
    }

    private fun deviceMove() {
        if (!gameActive) return

        // Simple AI: choose a random empty spot
        var tapped = Random.nextInt(0, 9)
        while (holdState[tapped] != 2) {
            tapped = Random.nextInt(0, 9)
        }

        holdState[tapped] = flag
        val imageView = getImageViewByTag(tapped)
        updateBoard(imageView, flag)
        checkForWin()

        if (gameActive) {
            if (!isDraw()) {
                flag = 0
            }
        }
    }

    private fun getImageViewByTag(tag: Int): ImageView {
        return when (tag) {
            0 -> binding.imageView1
            1 -> binding.imageView2
            2 -> binding.imageView3
            3 -> binding.imageView4
            4 -> binding.imageView5
            5 -> binding.imageView6
            6 -> binding.imageView7
            7 -> binding.imageView8
            8 -> binding.imageView9
            else -> throw IllegalArgumentException("Invalid tag")
        }
    }

    fun gameReset(view: View) {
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
