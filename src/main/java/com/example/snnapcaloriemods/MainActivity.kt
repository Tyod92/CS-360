package com.example.snnapcaloriemods

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Camera
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.snnapcaloriemods.ui.theme.SnnapCalorieModsTheme

// The main entry point for my app
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Load my UI
        setContent {
            SnnapCalorieModsTheme {
                // This now sets up and controls which screen is shown.
                AppNavigation()
            }
        }
    }
}

// This function defines all the possible screens and how to navigate between them
@Composable
fun AppNavigation() {
    // This controller will manage switching between my app's screens
    val navController = rememberNavController()

    // NavHost is the container for all my screens
    NavHost(navController = navController, startDestination = "login") {
        // Defines the "login" screen. When the app starts, it will show this.
        composable("login") {
            LoginScreen(navController = navController)
        }

        // Defines the "home" screen.
        composable("home") {
            HomeScreen(navController = navController)
        }

        // TODO: Define routes for "progress" and "settings" screens here later
    }
}


// This is the UI for my main screen
@Composable
fun HomeScreen(navController: NavHostController) { // I pass the navController here now
    // State for the user's name input
    var name by remember { mutableStateOf("") }
    // State for the greeting message
    var greeting by remember { mutableStateOf("") }

    // This is the main layout for the screen (top bar, content, bottom bar)
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Snap Calorie – Home") }
            )
        },
        floatingActionButton = {
            Column {
                FloatingActionButton(
                    onClick = { /* TODO: Go to the 'Add Food' screen */ },
                    modifier = Modifier.padding(bottom = 16.dp)
                ) {
                    Icon(Icons.Filled.Add, contentDescription = "Add Food")
                }
                FloatingActionButton(onClick = { /* TODO: Open the camera for a quick scan */ }) {
                    Icon(Icons.Filled.Camera, contentDescription = "Quick Scan")
                }
            }
        },
        bottomBar = {
            // My navigation bar at the bottom, it needs the navController
            BottomNavigationBar(navController)
        }
    ) { innerPadding ->
        // This is the main content area in the middle of the screen
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
                .padding(16.dp) // Add space around the edges
        ) {
            // --- Greeting Section ---

            // My text box for entering a name
            OutlinedTextField(
                value = name,
                onValueChange = { name = it }, // Update 'name' when I type
                label = { Text("Enter your name") },
                modifier = Modifier.fillMaxWidth() // Make it stretch across the screen
            )

            Spacer(modifier = Modifier.height(8.dp))

            // My "Say Hello" button
            Button(
                onClick = {
                    // What happens when I click the button
                    greeting = "Hello, $name!"
                },
                // Enable the button only if the name box isn't empty
                enabled = name.isNotBlank(),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Say Hello")
            }

            // Show the greeting message if it has been set
            if (greeting.isNotEmpty()) {
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = greeting,
                    style = MaterialTheme.typography.headlineSmall
                )
            }

            // --- Calorie Section ---

            Spacer(modifier = Modifier.height(16.dp))

            // My hard-coded calorie summary text
            Text(
                text = "Calories: 1200/2000",
                style = MaterialTheme.typography.headlineSmall
            )

            Spacer(modifier = Modifier.height(8.dp))

            // My hard-coded list of meals
            MealLogList(
                meals = listOf(
                    "Oatmeal - 150 cal",
                    "Banana - 100 cal",
                    "Chicken Salad - 350 cal"
                )
            )
        }
    }
}

// UI for my list of logged meals
@Composable
fun MealLogList(meals: List<String>) {
    LazyColumn(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(8.dp) // Puts space between each item
    ) {
        items(meals) { meal ->
            Card(modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = meal,
                    modifier = Modifier.padding(16.dp)
                )
            }
        }
    }
}

// UI for my bottom navigation bar
@Composable
fun BottomNavigationBar(navController: NavHostController) {
    NavigationBar {
        // This gets the current screen's route to highlight the correct icon
        val navBackStackEntry by navController.currentBackStackEntryAsState()
        val currentRoute = navBackStackEntry?.destination?.route

        NavigationBarItem(
            selected = currentRoute == "home",
            onClick = { navController.navigate("home") },
            icon = { Icon(Icons.Filled.Home, contentDescription = "Home") },
            label = { Text("Home") }
        )
        NavigationBarItem(
            selected = currentRoute == "progress",
            onClick = { /* TODO: Make this navigate to the Progress screen */ },
            icon = { Icon(Icons.Filled.BarChart, contentDescription = "Progress") },
            label = { Text("Progress") }
        )
        NavigationBarItem(
            selected = currentRoute == "settings",
            onClick = { /* TODO: Make this navigate to the Settings screen */ },
            icon = { Icon(Icons.Filled.Settings, contentDescription = "Settings") },
            label = { Text("Settings") }
        )
    }
}
