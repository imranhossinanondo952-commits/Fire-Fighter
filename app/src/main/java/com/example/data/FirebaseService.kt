package com.example.data

import android.util.Log
import com.example.BuildConfig
import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import okhttp3.OkHttpClient
import okhttp3.ResponseBody
import retrofit2.Converter
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory
import retrofit2.http.*

data class FirebaseAuthRequest(
    val email: String,
    val password: String,
    val returnSecureToken: Boolean = true
)

data class FirebaseAuthResponse(
    val localId: String,
    val email: String,
    val idToken: String?,
    val refreshToken: String?,
    val expiresIn: String?
)

data class FirebaseErrorContainer(
    val error: FirebaseErrorDetail?
)

data class FirebaseErrorDetail(
    val code: Int,
    val message: String,
    val errors: List<Map<String, Any>>? = null
)

interface FirebaseAuthApi {
    @POST("v1/accounts:signUp")
    suspend fun signUp(
        @Query("key") apiKey: String,
        @Body request: FirebaseAuthRequest
    ): FirebaseAuthResponse

    @POST("v1/accounts:signInWithPassword")
    suspend fun signIn(
        @Query("key") apiKey: String,
        @Body request: FirebaseAuthRequest
    ): FirebaseAuthResponse
}

interface FirebaseDatabaseApi {
    @PUT("users/{uid}.json")
    suspend fun saveUserProfile(
        @Path("uid") uid: String,
        @Body user: User,
        @Query("auth") idToken: String? = null
    ): User

    @GET("users/{uid}.json")
    suspend fun getUserProfile(
        @Path("uid") uid: String,
        @Query("auth") idToken: String? = null
    ): User?
}

object FirebaseService {
    private const val TAG = "FirebaseService"

    // Checks whether external Firebase project secrets are completely set
    val isConfigured: Boolean
        get() = try {
            val apiKey = BuildConfig.FIREBASE_API_KEY
            val projectId = BuildConfig.FIREBASE_PROJECT_ID
            apiKey.isNotEmpty() && apiKey != "MY_FIREBASE_API_KEY" &&
                    projectId.isNotEmpty() && projectId != "MY_FIREBASE_PROJECT_ID"
        } catch (e: Exception) {
            false
        }

    val firebaseApiKey: String
        get() = try { BuildConfig.FIREBASE_API_KEY } catch (e: Exception) { "" }

    val firebaseProjectId: String
        get() = try { BuildConfig.FIREBASE_PROJECT_ID } catch (e: Exception) { "" }

    private val moshi = Moshi.Builder()
        .addLast(KotlinJsonAdapterFactory())
        .build()

    private val authRetrofit by lazy {
        Retrofit.Builder()
            .baseUrl("https://identitytoolkit.googleapis.com/")
            .client(OkHttpClient.Builder().build())
            .addConverterFactory(MoshiConverterFactory.create(moshi))
            .build()
    }

    private val databaseRetrofit by lazy {
        val projectId = firebaseProjectId
        Retrofit.Builder()
            .baseUrl("https://$projectId-default-rtdb.firebaseio.com/")
            .client(OkHttpClient.Builder().build())
            .addConverterFactory(MoshiConverterFactory.create(moshi))
            .build()
    }

    val authApi: FirebaseAuthApi by lazy {
        authRetrofit.create(FirebaseAuthApi::class.java)
    }

    val databaseApi: FirebaseDatabaseApi by lazy {
        databaseRetrofit.create(FirebaseDatabaseApi::class.java)
    }

    fun parseError(responseBody: ResponseBody?): String {
        if (responseBody == null) return "Unknown Network Error"
        return try {
            val converter: Converter<ResponseBody, FirebaseErrorContainer> =
                authRetrofit.responseBodyConverter(FirebaseErrorContainer::class.java, emptyArray())
            val errorContainer = converter.convert(responseBody)
            val errorMessage = errorContainer?.error?.message ?: "General Auth Error"
            
            // Translate common Firebase Auth errors into simple, friendly user messages
            when {
                errorMessage.contains("EMAIL_EXISTS") -> "This email address is already in use by another firefighter account. (জিমেইলটি ইতিমধ্যে ব্যবহৃত হচ্ছে)"
                errorMessage.contains("INVALID_LOGIN_CREDENTIALS") -> "Incorrect email or password credentials. Please try again. (ভুল জিমেইল বা পাসওয়ার্ড)"
                errorMessage.contains("INVALID_EMAIL") -> "Please specify a valid email address structure. (সঠিক জিমেইল প্রদান করুন)"
                errorMessage.contains("WEAK_PASSWORD") -> "The authentication password must be at least 6 characters long. (পাসওয়ার্ড অন্তত ৬ অক্ষরের হতে হবে)"
                errorMessage.contains("EMAIL_NOT_FOUND") -> "No firefighter profile exists with this email. (এই জিমেইল আইডিতে কোনো অ্যাকাউন্ট নেই)"
                else -> errorMessage
            }
        } catch (e: Exception) {
            Log.e(TAG, "Error parsing Firebase rest payload", e)
            "Auth transaction failure. Check internet or credentials."
        }
    }
}
