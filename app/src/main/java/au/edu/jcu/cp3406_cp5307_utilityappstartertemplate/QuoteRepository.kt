package au.edu.jcu.cp3406_cp5307_utilityappstartertemplate

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET

data class Quote(
    val content: String,
    val author: String
)

interface QuoteApiService {
    @GET("random")
    suspend fun getRandomQuote(): Quote
}

class QuoteRepository {
    private val retrofit = Retrofit.Builder()
        .baseUrl("https://api.quotable.io/")
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    private val api = retrofit.create(QuoteApiService::class.java)

    suspend fun getRandomQuote(): Quote {
        return api.getRandomQuote()
    }
}