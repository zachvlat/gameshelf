package com.zachvlat.gamelibrary.library.cache

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase

@Database(entities = [CachedGame::class], version = 3, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {

    abstract fun gameCacheDao(): GameCacheDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        private val MIGRATION_1_2 = object : Migration(1, 2) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL("ALTER TABLE cached_games ADD COLUMN playtime_minutes INTEGER")
                db.execSQL("ALTER TABLE cached_games ADD COLUMN time_to_beat_hastily_minutes INTEGER")
                db.execSQL("ALTER TABLE cached_games ADD COLUMN time_to_beat_normally_minutes INTEGER")
                db.execSQL("ALTER TABLE cached_games ADD COLUMN time_to_beat_completely_minutes INTEGER")
            }
        }

        private val MIGRATION_2_3 = object : Migration(2, 3) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL("ALTER TABLE cached_games ADD COLUMN playtime_text TEXT")
                db.execSQL("ALTER TABLE cached_games ADD COLUMN last_played_text TEXT")
                db.execSQL("ALTER TABLE cached_games ADD COLUMN rating INTEGER")
                db.execSQL("ALTER TABLE cached_games ADD COLUMN platforms TEXT")
                db.execSQL("ALTER TABLE cached_games ADD COLUMN game_modes TEXT")
                db.execSQL("ALTER TABLE cached_games ADD COLUMN themes TEXT")
            }
        }

        fun getInstance(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "heroic_library_cache"
                ).addMigrations(MIGRATION_1_2, MIGRATION_2_3).build()
                INSTANCE = instance
                instance
            }
        }

        fun closeAndClearInstance() {
            synchronized(this) {
                INSTANCE?.close()
                INSTANCE = null
            }
        }
    }
}
