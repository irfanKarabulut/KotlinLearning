package com.ikarabulut.kotlinlearning

import android.content.Context
import android.content.DialogInterface
import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.ikarabulut.kotlinlearning.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var sharedPref : SharedPreferences
    private lateinit var binding: ActivityMainBinding
    private  var number1 : Double? = null
    private  var number2 : Double? = null

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        val view = binding.root
        setContentView(view)

        sharedPref = this.getSharedPreferences("com.ikarabulut.kotlinlearning", Context.MODE_PRIVATE)
        binding.textView.text = sharedPref.getString("result","Result:").toString()

        binding.buttonPlus.setOnClickListener {
            readNumbers()
            writeResultByOperator("+")
        }
        binding.buttonMinus.setOnClickListener {
            readNumbers()
            writeResultByOperator("-")
        }
        binding.buttonDiv.setOnClickListener {
            readNumbers()
            writeResultByOperator("/")
        }
        binding.buttonMultiply.setOnClickListener {
            readNumbers()
            writeResultByOperator("*")
        }
    }

    fun readNumbers(){
        number1 = binding.editTextNumber1.text.toString().toDoubleOrNull()
        number2 = binding.editTextNumber2.text.toString().toDoubleOrNull()
    }

    fun writeResultByOperator(operator:String){
        var result : String=""

        if (number1 != null && number2 != null){
            when (operator) {
                "+" -> result = (number1!! + number2!!).toString()
                "-" -> result = (number1!! - number2!!).toString()
                "*" -> result = (number1!! * number2!!).toString()
                "/" -> result = (number1!! / number2!!).toString()
                else -> result = "Unknown operator"
            }

            sharedPref.edit().putString("result","Last process: $number1 $operator $number2 = $result").apply()
            Toast.makeText(this@MainActivity,"Result saved!",Toast.LENGTH_LONG).show()

            val alert = AlertDialog.Builder(this@MainActivity)
            alert.setTitle("Info")
            alert.setMessage("Result saved!")
            alert.setPositiveButton("Ok", object : DialogInterface.OnClickListener{
                override fun onClick(p0: DialogInterface?, p1: Int) {
                    println("ok")
                }
            })
            alert.show()

        }else{
            result = "Type number please!"
        }
        binding.textView.text = result
    }

    fun buttonSentTo2ndPageClick(view: View){
        val intent = Intent(this@MainActivity,SecondPageActivity::class.java)
        intent.putExtra("resultValue",binding.textView.text.toString())
        startActivity(intent)
    }

}