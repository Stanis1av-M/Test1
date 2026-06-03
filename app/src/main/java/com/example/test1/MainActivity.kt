package com.example.test1

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.RadioGroup
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import kotlin.math.ceil //вверх
import kotlin.math.floor //вниз
import kotlin.math.roundToLong //до ближайшего целого

class MainActivity : AppCompatActivity() {

    private lateinit var etBill: EditText
    private lateinit var etTipPercent: EditText
    private lateinit var etPeople: EditText
    private lateinit var rgRounding: RadioGroup
    private lateinit var btnCalculate: Button //Расчитать
    private lateinit var tvTipResult: TextView
    private lateinit var tvTotalResult: TextView
    private lateinit var tvPerPersonResult: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main) //разметка загружается


        etBill = findViewById(R.id.etBill)
        etTipPercent = findViewById(R.id.etTipPercent)
        etPeople = findViewById(R.id.etPeople)
        rgRounding = findViewById(R.id.rgRounding)
        btnCalculate = findViewById(R.id.btnCalculate)
        tvTipResult = findViewById(R.id.tvTipResult)
        tvTotalResult = findViewById(R.id.tvTotalResult)
        tvPerPersonResult = findViewById(R.id.tvPerPersonResult)

        btnCalculate.setOnClickListener {
            calculate() //метод расчета при нажатии кнопки
        }
    }

    private fun calculate() {
        val billStr = etBill.text.toString()
        if (billStr.isEmpty()) {
            Toast.makeText(this, "Введите сумму счета", Toast.LENGTH_SHORT).show()
            return
        }
        val bill = billStr.toDoubleOrNull()
        if (bill == null || bill < 0) {
            Toast.makeText(this, "Некорректная сумма счета", Toast.LENGTH_SHORT).show()
            return
        }

        val tipPercent = etTipPercent.text.toString().toIntOrNull() ?: 15
        if (tipPercent !in 5..30) {
            Toast.makeText(this, "Процент чаевых должен быть от 5 до 30", Toast.LENGTH_SHORT).show()
            return
        }

        val people = etPeople.text.toString().toIntOrNull() ?: 1
        if (people !in 1..20) {
            Toast.makeText(this, "Количество человек должно быть от 1 до 20", Toast.LENGTH_SHORT).show()
            return
        }

        val exactTip = bill * tipPercent / 100.0

        val roundedTip = when (rgRounding.checkedRadioButtonId) {
            R.id.rbFloor -> floor(exactTip)
            R.id.rbCeil -> ceil(exactTip)
            else -> exactTip.roundToLong().toDouble()
        }

        val total = bill + roundedTip
        val perPerson = total / people

        tvTipResult.text = String.format("%.2f", roundedTip) //чаевые
        tvTotalResult.text = String.format("%.2f", total) // сумма
        tvPerPersonResult.text = String.format("%.2f", perPerson) //человек
    }
}