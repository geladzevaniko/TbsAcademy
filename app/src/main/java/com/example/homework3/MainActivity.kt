package com.example.homework3

import com.example.homework3.R
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.ToggleButton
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
        val inputEditText = findViewById<EditText>(R.id.txt_input)
        var chckBtn = findViewById<Button>(R.id.btn_check)
        var resultView = findViewById<TextView>(R.id.view_result)
        var toggleBtn = findViewById<ToggleButton>(R.id.toggle_language)

        chckBtn.setOnClickListener {
            var enteredNumber = inputEditText.text.toString()
            if(enteredNumber.isEmpty()){
                inputEditText.error = "This fieled is equires"
            }else if(enteredNumber.toInt() in 1..1000){
                    if(toggleBtn.isChecked){
                        resultView.text = convertInToWordEng(enteredNumber.toInt())
                    }else{
                        resultView.text = convertIntToWordGeo(enteredNumber.toInt())
                    }
            }else{
                resultView.text = "შეყვანილი რიცხვი არ ჯდება 1-დან 1000-ს ჩათვლით შუალედში სცადეთ თავიდან"
            }
        }
    }
}

fun convertIntToWordGeo(inputedNumber: Int) : String {
    val erteulebi = arrayOf("", "ერთი", "ორი", "სამი", "ოთხი", "ხუთი", "ექვსი", "შვიდი", "რვა", "ცხრა")
    val ateulebi = arrayOf("", "თერთმეტი", "თორმეტი", "ცამეტი", "თოთხმეტი", "თხუთმეტი", "თექვსმეტი", "ჩვიდმეტი", "თვრამეტი", "ცხრამეტი")
    val ateuli = arrayOf("","ათი", "ოცი", "ოცდაათი", "ორმოცი", "ორმოცდაათი", "სამოცი", "სამოცდაათი", "ოთხმოცი", "ოთხმოცდაათი")
    val ateulebiKomplexuri = arrayOf("ოცდა", "ორმოცდა", "სამოცდა", "ოთხმოცდა",)
    val aseulebi = arrayOf("", "ასი", "ორასი", "სამასი", "ოთხასი", "ხუთასი", "ექვსასი", "შვიდასი", "რვაასი", "ცხრაასი", "ათასი")
    var aseulebiKomplexuri = arrayOf("","ას", "ორას", "სამას", "ოთხას", "ხუთას", "ექვსას", "შვიდას", "რვაას", "ცხრაას")

    var number = inputedNumber
    var y = number
    var x = number % 100
    var result = ""

    when (x) {
        in 1..9 -> result = erteulebi[x]
        in 11..19 -> result = ateulebi[x%10]
        10,20,30,40,50,60,70,80,90 -> result = ateuli[x/10]
        in 21..29 -> result = "${ateulebiKomplexuri[0]}${erteulebi[x%10]}"
        in 31..39 -> result = "${ateulebiKomplexuri[0]}${ateulebi[x%10]}"
        in 41..49 -> result = "${ateulebiKomplexuri[1]}${erteulebi[x%10]}"
        in 51..59 -> result = "${ateulebiKomplexuri[1]}${ateulebi[x%10]}"
        in 61..69 -> result = "${ateulebiKomplexuri[2]}${erteulebi[x%10]}"
        in 71..79 -> result = "${ateulebiKomplexuri[2]}${ateulebi[x%10]}"
        in 81..89 -> result = "${ateulebiKomplexuri[3]}${erteulebi[x%10]}"
        in 91..99 -> result = "${ateulebiKomplexuri[3]}${ateulebi[x%10]}"
    }

    when(y){
        100, 200, 300, 400, 500, 600, 700, 800, 900, 1000-> result = aseulebi[y/100]
        in 101..199 -> result = "${aseulebiKomplexuri[y/100]}$result"
        in 201..299 -> result = "${aseulebiKomplexuri[y/100]}$result"
        in 301..399 -> result = "${aseulebiKomplexuri[y/100]}$result"
        in 401..499 -> result = "${aseulebiKomplexuri[y/100]}$result"
        in 501..599 -> result = "${aseulebiKomplexuri[y/100]}$result"
        in 601..699 -> result = "${aseulebiKomplexuri[y/100]}$result"
        in 701..799 -> result = "${aseulebiKomplexuri[y/100]}$result"
        in 801..899 -> result = "${aseulebiKomplexuri[y/100]}$result"
        in 901..999 -> result = "${aseulebiKomplexuri[y/100]}$result"
    }
    return result
}

fun convertInToWordEng(inputedNumber: Int) :String {
    val units = arrayOf("", "one", "two", "three", "four", "five", "six", "seven", "eight", "nine")
    val teens = arrayOf("", "eleven", "twelve", "thirteen", "fourteen", "fifteen", "sixteen", "seventeen", "eighteen", "nineteen")
    val tens = arrayOf("", "ten", "twenty", "thirty", "forty", "fifty", "sixty", "seventy", "eighty", "ninety")

    var number = inputedNumber
    var y = number
    var x = number % 100
    var result = ""


    when(x){
        in 1..9 -> result = units[x]
        in 11..19 -> result = teens[x%10]
        10, 20, 30, 40, 50, 60, 70, 80, 90, -> result = tens[x/10]
        in 21..29 -> result = "${tens[x/10]}-${units[x%10]}"
        in 31..39 -> result = "${tens[x / 10]}-${units[x % 10]}"
        in 41..49 -> result = "${tens[x / 10]}-${units[x % 10]}"
        in 51..59 -> result = "${tens[x / 10]}-${units[x % 10]}"
        in 61..69 -> result = "${tens[x / 10]}-${units[x % 10]}"
        in 71..79 -> result = "${tens[x / 10]}-${units[x % 10]}"
        in 81..89 -> result = "${tens[x / 10]}-${units[x % 10]}"
        in 91..99 -> result = "${tens[x / 10]}-${units[x % 10]}"
    }

    when(y){
        100, 200, 300, 400, 500, 600, 700, 800, 900 -> result = "${units[y/100]} hundred"
        in 101..199 -> result = "${units[y/100]} hundred $result"
        in 201..299 ->result = "${units[y/100]} hundred $result"
        in 301..399 ->result = "${units[y/100]} hundred $result"
        in 401..499 ->result = "${units[y/100]} hundred $result"
        in 501..599 ->result = "${units[y/100]} hundred $result"
        in 601..699 ->result = "${units[y/100]} hundred $result"
        in 701..799 ->result = "${units[y/100]} hundred $result"
        in 801..899 ->result = "${units[y/100]} hundred $result"
        in 901..999 ->result = "${units[y/100]} hundred $result"
        1000 -> result = "one thousand"
    }
    return result
}
