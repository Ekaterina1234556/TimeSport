package com.example.stopwatchsport

import android.os.Bundle
import android.os.Handler
import android.os.HandlerThread
import android.os.Looper
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.stopwatchsport.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding : ActivityMainBinding
    private var isRun = false
    private var time = 0
    private val handler = Handler(Looper.getMainLooper())
    private val runnable = object : Runnable{
        override fun run() {
            time++
            val hour = time/ 3600
            val minute = (time % 3600)/60
            val second = time % 60

            binding.timeView.text = String.format("%02d:%02d:%02d", hour, minute, second)
            handler.postDelayed(this, 1000)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.startBtn.setOnClickListener {
            startTimer()
        }
        binding.stopBtn.setOnClickListener {
            stopTimer()
        }
        binding.resetBtn.setOnClickListener {
            resetTimer()
        }
    }

    fun startTimer(){
        if(!isRun){
            handler.postDelayed(runnable, 1000)
            isRun = true

            binding.startBtn.isEnabled = false
            binding.stopBtn.isEnabled = true
            binding.resetBtn.isEnabled = true
        }
    }
    fun stopTimer(){
        if(isRun){
            handler.removeCallbacks(runnable)
            isRun = false

            binding.startBtn.isEnabled = true
            binding.startBtn.text = "Resume"
            binding.stopBtn.isEnabled = false
            binding.resetBtn.isEnabled = true
        }
    }
    fun resetTimer(){
        stopTimer()
        time = 0
        binding.timeView.text = "00:00:00"
        binding.startBtn.text = "Start"
    }
}