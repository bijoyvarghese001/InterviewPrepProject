package life.league.challenge.kotlin.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import life.league.challenge.kotlin.data.local.dao.PostDao
import life.league.challenge.kotlin.data.local.dao.UserDao
import life.league.challenge.kotlin.data.local.entity.PostEntity
import life.league.challenge.kotlin.data.local.entity.UserEntity

@Database(entities = [PostEntity::class, UserEntity::class], version = 1)
abstract class AppDatabase : RoomDatabase() {
    abstract fun postDao(): PostDao
    abstract fun userDao(): UserDao
}
