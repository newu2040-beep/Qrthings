package com.example.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface QrDao {
    @Query("SELECT * FROM qr_codes ORDER BY timestamp DESC")
    fun getAll(): Flow<List<QrCode>>
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(qrCode: QrCode)
    @Query("UPDATE qr_codes SET scanCount = scanCount + 1 WHERE id = :id")
    suspend fun incrementScanCount(id: Long)
}
