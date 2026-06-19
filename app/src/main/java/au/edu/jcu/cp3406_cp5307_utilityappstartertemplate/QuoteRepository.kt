package au.edu.jcu.cp3406_cp5307_utilityappstartertemplate
// Repository responsible for fetching motivational quotes
// from the ZenQuotes API using Retrofit.

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET

data class Quote(
    val q: String,
    val a: String
)

interface QuoteApiService {
    @GET("today")
    suspend fun getRandomQuote(): List<Quote>
}

class QuoteRepository {
    private val retrofit = Retrofit.Builder()
        .baseUrl("https://zenquotes.io/api/")
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    private val api = retrofit.create(QuoteApiService::class.java)

    suspend fun getRandomQuote(): Quote {
        return api.getRandomQuote().first()
    }
}