package com.example.inventory.ui.item

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "items") // Establishes the SQLite table
data class Item(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val name: String,
    val detail: String, // Can hold a phone number, relationship, or item type
    val isConfirmed: Boolean = false
)