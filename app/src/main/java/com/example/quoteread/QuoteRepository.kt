package com.example.quoteread.repository

import com.example.quoteread.RetrofitObject
import com.example.quoteread.model.Quote

class QuoteRepository {
    suspend fun getRandomQuote(): Quote? {
        val response = RetrofitObject.api.getRandomQuote()
        return if (response.isNotEmpty()) response[0] else null
    }
}
