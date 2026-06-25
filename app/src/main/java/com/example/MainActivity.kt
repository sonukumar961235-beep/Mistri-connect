package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.ViewModelProvider
import androidx.room.Room
import com.example.data.AppDatabase
import com.example.data.AppRepository
import com.example.ui.MainViewModel
import com.example.ui.MainViewModelFactory
import com.example.ui.navigation.AppNavigation
import com.example.ui.theme.MyApplicationTheme

class MainActivity : ComponentActivity() {
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)

    val database = Room.databaseBuilder(
        applicationContext,
        AppDatabase::class.java,
        "mistri_database"
    ).build()
    val repository = AppRepository(database.workerDao(), database.jobDao())
    val viewModelFactory = MainViewModelFactory(repository)
    val viewModel = ViewModelProvider(this, viewModelFactory)[MainViewModel::class.java]
    
    // Insert dummy data
    viewModel.initDummyData()

    enableEdgeToEdge()
    setContent {
      MyApplicationTheme {
        AppNavigation(viewModel = viewModel)
      }
    }
  }
}
