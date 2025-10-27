package com.example.quiz3.screen.game_start

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.GridLayout
import androidx.fragment.app.activityViewModels
import com.example.quiz3.R
import com.example.quiz3.databinding.FragmentStartedGameBinding
import com.example.quiz3.screen.base.BaseFragment
import com.example.quiz3.view_model.SharedViewModel


class StartedGameFragment : BaseFragment<FragmentStartedGameBinding>(
    bindingInflater = FragmentStartedGameBinding::inflate) {

    private val viewModel: SharedViewModel by activityViewModels()
    private var isXTrue = true
    private lateinit var buttons: Array<Array<Button>>

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        bind()
    }

    override fun bind() {
        val btnQuality = viewModel.btnQualityX
        drawGrid(btnQuality, btnQuality)
    }

    override fun listeners() {

    }

    private fun drawGrid(rows: Int, cols: Int) = with(binding){
        gameLayout.removeAllViews()
        gameLayout.rowCount = rows
        gameLayout.columnCount = cols

        buttons = Array(rows) { Array(cols) { Button(requireContext()) } }

        for(rows in 0 until rows){
            for(cols in 0 until cols){
                val btn = Button(requireContext()).apply {
                    layoutParams = GridLayout.LayoutParams().apply {
                        width = 0
                        height = GridLayout.LayoutParams.WRAP_CONTENT
                        columnSpec = GridLayout.spec(rows, 1f)
                        rowSpec = GridLayout.spec(cols)
                        setMargins(8, 8, 8, 8)
                    }

                    setOnClickListener {
                        buttonClick(this)
                    }
                }
                buttons[rows][cols] = btn
                gameLayout.addView(btn)
            }
        }
    }

    private fun buttonClick(button: Button){
        if (button.text.isNotEmpty()) return

        if(isXTrue){
            button.text = "X"
        }else{
            button.text = "O"
        }

        isXTrue = !isXTrue

        if(checkWinner()){
            winer(button.text.toString())
        }else if (noWiner()){
            showMessage()
        }
    }

    private fun checkWinner(): Boolean{
        val size = viewModel.btnQualityX

        for (rows in 0 until size) {
            val firstSymbol = buttons[rows][0].text
            if (firstSymbol.isNotEmpty()) {
                var allSame = true
                for (c in 1 until size) {
                    if (buttons[rows][c].text != firstSymbol) {
                        allSame = false
                        break
                    }
                }
                if (allSame) return true
            }
        }

        for (c in 0 until size) {
            val firstSymbol = buttons[0][c].text
            if (firstSymbol.isNotEmpty()) {
                var allSame = true
                for (r in 1 until size) {
                    if (buttons[r][c].text != firstSymbol) {
                        allSame = false
                        break
                    }
                }
                if (allSame) return true
            }
        }

        val firstDiagonal = buttons[0][0].text
        if (firstDiagonal.isNotEmpty()) {
            var allSame = true
            for (i in 1 until size) {
                if (buttons[i][i].text != firstDiagonal) {
                    allSame = false
                    break
                }
            }
            if (allSame) return true
        }

        val secondDiagonal = buttons[0][size - 1].text
        if (secondDiagonal.isNotEmpty()) {
            var allSame = true
            for (i in 1 until size) {
                if (buttons[i][size - 1 - i].text != secondDiagonal) {
                    allSame = false
                    break
                }
            }
            if (allSame) return true
        }
        return false
    }

    private fun winer(winner: String){
        for (row in buttons) {
            for (btn in row) {
                btn.isEnabled = false
            }
        }
        android.app.AlertDialog.Builder(requireContext())
            .setTitle(getString(R.string.game_over))
            .setMessage("$winner ${getString(R.string.win_game)}")
            .setPositiveButton("OK") { _, _ -> }
            .show()
    }

    private fun noWiner(): Boolean{
        var result = true
        for (row in buttons) {
            for (btn in row) {
                if (btn.text.isEmpty()) {
                    result = false
                }
            }
        }

        return result
    }

    private fun showMessage() {
        android.app.AlertDialog.Builder(requireContext())
            .setTitle(getString(R.string.game_over))
            .setMessage(getString(R.string.tie))
            .setPositiveButton("OK") { _, _ -> }
            .show()
    }
}