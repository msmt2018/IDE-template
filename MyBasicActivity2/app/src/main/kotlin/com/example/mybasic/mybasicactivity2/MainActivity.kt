package com.example.mybasic.mybasicactivity2

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.mybasic.mybasicactivity2.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    
    private var _binding: ActivityMainBinding? = null
    private val binding: ActivityMainBinding
        get() = checkNotNull(_binding) { "Activity has been destroyed" }
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        _binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        
        binding.textView.text = "Hello, Basic Activity!"
    }
    
    override fun onDestroy() {
        super.onDestroy()
        _binding = null
    }
}