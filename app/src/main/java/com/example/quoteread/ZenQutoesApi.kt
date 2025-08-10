package com.example.quoteread.api

import com.example.quoteread.model.Quote
import retrofit2.http.GET

interface ZenQuotesApi {
    @GET("api/random")
    suspend fun getRandomQuote(): List<Quote>
}
