package com.example.quoteread

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.quoteread.repository.QuoteRepository
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private val repository = QuoteRepository()

    private lateinit var textView: TextView
    private lateinit var btnLoadQuote: Button
    private lateinit var btnShareQuote: Button

    private var currentQuote: String = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        textView = findViewById(R.id.hello)
        btnLoadQuote = findViewById(R.id.btnLoadQuote)
        btnShareQuote = findViewById(R.id.btnShareit)

        btnLoadQuote.setOnClickListener {
            loadQuote()
        }

        btnShareQuote.setOnClickListener {
            if (currentQuote.isNotEmpty()) {
                shareQuote(currentQuote)
            }
        }

        // Load a quote initially
        loadQuote()
    }

    private fun loadQuote() {
        CoroutineScope(Dispatchers.Main).launch {
            try {
                textView.text = "Loading..."
                val quote = repository.getRandomQuote()
                if (quote != null) {
                    currentQuote = "❝${quote.q}❞\n\n— ${quote.a}"
                    textView.text = currentQuote
                } else {
                    currentQuote = ""
                    textView.text = "No quote found"
                }
            } catch (e: Exception) {
                currentQuote = ""
                textView.text = "Error: ${e.message}"
            }
        }
    }

    private fun shareQuote(quote: String) {
        val message = "Hey, I built the quote app! ✨\n\nToday's quote is:\n$quote"
        val intent = Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(Intent.EXTRA_TEXT, message)
        }
        startActivity(Intent.createChooser(intent, "Share quote via"))
    }

}
