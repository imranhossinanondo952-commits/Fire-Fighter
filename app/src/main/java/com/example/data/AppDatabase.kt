package com.example.data

import androidx.room.Dao
import androidx.room.Database
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.RoomDatabase
import kotlinx.coroutines.flow.Flow

@Dao
interface UserDao {
    @Query("SELECT * FROM users WHERE email = :email LIMIT 1")
    fun getUserFlow(email: String): Flow<User?>

    @Query("SELECT * FROM users WHERE email = :email LIMIT 1")
    suspend fun getUserByEmail(email: String): User?

    @Query("SELECT * FROM users LIMIT 1")
    suspend fun getFirstUser(): User?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertUser(user: User)

    @Query("UPDATE users SET selectedLanguage = :lang WHERE email = :email")
    suspend fun updateSelectedLanguage(email: String, lang: String)

    @Query("UPDATE users SET avatarIndex = :avatarIndex WHERE email = :email")
    suspend fun updateSelectedAvatar(email: String, avatarIndex: Int)

    @Query("DELETE FROM users")
    suspend fun deleteAllUsers()
}

@Dao
interface FireStationDao {
    @Query("SELECT * FROM fire_stations ORDER BY nameBn ASC")
    fun getStationsFlow(): Flow<List<FireStation>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertStations(stations: List<FireStation>)
}

@Dao
interface QuizProgressDao {
    @Query("SELECT * FROM quiz_progress WHERE email = :email")
    fun getUserProgressFlow(email: String): Flow<List<QuizProgress>>

    @Query("SELECT * FROM quiz_progress WHERE email = :email")
    suspend fun getUserProgressSync(email: String): List<QuizProgress>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertOrUpdateProgress(progress: QuizProgress)
}

@Dao
interface CompetitorDao {
    @Query("SELECT * FROM competitors ORDER BY score DESC")
    fun getCompetitorsFlow(): Flow<List<Competitor>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCompetitors(competitors: List<Competitor>)
}

@Database(
    entities = [User::class, FireStation::class, QuizProgress::class, Competitor::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun userDao(): UserDao
    abstract fun fireStationDao(): FireStationDao
    abstract fun quizProgressDao(): QuizProgressDao
    abstract fun competitorDao(): CompetitorDao
}
