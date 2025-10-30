package com.sucy.pwd4postest285.roomcitizen


import androidx.room.Entity
import androidx.room.PrimaryKey


@Entity(tableName = "citizens")
data class Citizen(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val name: String,
    val nik: String,
    val kabupaten: String,
    val kecamatan: String,
    val desa: String,
    val rt: String,
    val rw: String,
    val gender: String,
    val status: String
)