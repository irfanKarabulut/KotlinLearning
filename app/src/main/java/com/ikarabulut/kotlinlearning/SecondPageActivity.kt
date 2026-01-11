package com.ikarabulut.kotlinlearning

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.ikarabulut.kotlinlearning.databinding.ActivitySecondPageBinding

class SecondPageActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySecondPageBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivitySecondPageBinding.inflate(layoutInflater)
        val view = binding.root
        setContentView(view)

        val intentFromMain = intent
        binding.textValue.text = intentFromMain.getStringExtra("resultValue")
    }

    fun testFun(){
        println("Github repo commit test")
    }
}