package com.ecoresilia.app.data

import android.content.Context
import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Entity(tableName = "emergency_bag_items")
data class EmergencyBagEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val name: String,
    val category: String,
    val quantity: Int,
    val prepared: Boolean,
    val expiresOn: String
)

@Dao
interface EmergencyBagDao {

    @Query("SELECT * FROM emergency_bag_items ORDER BY id DESC")
    fun observeAll(): Flow<List<EmergencyBagEntity>>

    @Insert
    suspend fun insert(item: EmergencyBagEntity): Long

    @Update
    suspend fun update(item: EmergencyBagEntity): Int

    @Delete
    suspend fun delete(item: EmergencyBagEntity): Int
}

@Database(
    entities = [EmergencyBagEntity::class],
    version = 1,
    exportSchema = false
)
abstract class EmergencyBagDatabase : RoomDatabase() {

    abstract fun dao(): EmergencyBagDao

    companion object {
        @Volatile
        private var INSTANCE: EmergencyBagDatabase? = null

        fun get(context: Context): EmergencyBagDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    EmergencyBagDatabase::class.java,
                    "ampara_emergency_bag.db"
                ).build().also {
                    INSTANCE = it
                }
            }
        }
    }
}

fun EmergencyItem.toBagEntity(): EmergencyBagEntity {
    return EmergencyBagEntity(
        id = id,
        name = name,
        category = category,
        quantity = quantity,
        prepared = prepared,
        expiresOn = expiresOn
    )
}

fun EmergencyBagEntity.toEmergencyItem(): EmergencyItem {
    return EmergencyItem(
        id = id,
        name = name,
        category = category,
        quantity = quantity,
        prepared = prepared,
        expiresOn = expiresOn
    )
}