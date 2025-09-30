package life.league.challenge.kotlin.data.api


import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit

/**
 * Singleton Retrofit client for making network requests.
 * Configured with timeouts and automatic retry on connection failure.
 */
object RetrofitClient {

    private const val HOST = "https://northamerica-northeast1-league-engineering-hiring.cloudfunctions.net/mobile-challenge-api/"
    private const val TAG = "Service"
    private val okHttpClient: OkHttpClient by lazy {
        OkHttpClient.Builder()
            .connectTimeout(30, TimeUnit.SECONDS)   // connection timeout
            .readTimeout(30, TimeUnit.SECONDS)      // server response read timeout
            .writeTimeout(30, TimeUnit.SECONDS)     // request body write timeout
            .retryOnConnectionFailure(true)         // automatically retry on failure
            .build()
    }
    val apiService: Api by lazy {
        Retrofit.Builder()
                .baseUrl(HOST)
                .client(okHttpClient)
                .addConverterFactory(GsonConverterFactory.create())
                .build()
            .create(Api::class.java)

    }
}
