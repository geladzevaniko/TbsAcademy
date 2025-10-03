package com.example.quiz1

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.quiz1.databinding.ActivityMainBinding


class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private var elementsList = mutableListOf<String>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val printAnagram = binding.textViewPrintAnagrams
        val saveBtn = binding.btnSave
        val outputBtn = binding.btnOutput

        saveBtn.setOnClickListener {
            if(validation()){
                addElements()
            }
        }

        outputBtn.setOnClickListener {
            var elementsAanagram = checkAnagrams()
            printAnagram.text = elementsAanagram.joinToString()
        }
    }

    private fun validation() : Boolean {
        var anagrams = binding.editTextAnagram
        var angramsTxt = anagrams.text.toString()
        var result = true

        if(angramsTxt.isEmpty()){
            anagrams.error = getString(R.string.error_anagrams_empty)
            result = false
        }

        return result
    }

    private fun addElements(): List<String>{
        var anagrams = binding.editTextAnagram
        var angramsTxt = anagrams.text.toString()

        elementsList.add(angramsTxt)
        anagrams.setText("")

        return elementsList
    }

    private fun checkAnagrams(): List<List<String>> {
        val elementsAnagrams = mutableListOf<MutableList<String>>()

        for (i in 0 until elementsList.size) {
            var makeGroup: MutableList<String>? = null

            for (item in elementsAnagrams) {
                if (item[0].toSet() == elementsList[i].toSet()) {
                    makeGroup = item
                    break
                }
            }

            if (makeGroup != null) {
                makeGroup.add(elementsList[i])
            } else {
                elementsAnagrams.add(mutableListOf(elementsList[i]))
            }
        }

        return elementsAnagrams
    }
}

