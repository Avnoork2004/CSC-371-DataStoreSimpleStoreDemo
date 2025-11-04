package edu.farmingdale.datastoresimplestoredemo
import android.content.Context
import java.io.PrintWriter
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import edu.farmingdale.datastoresimplestoredemo.data.AppPreferences
import edu.farmingdale.datastoresimplestoredemo.ui.theme.DataStoreSimpleStoreDemoTheme
import kotlinx.coroutines.launch
import java.io.FileOutputStream

import androidx.compose.runtime.*

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DataStoreSimpleStoreDemoTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    DataStoreDemo(modifier = Modifier.padding(innerPadding))
                }
            }
        }
        writeToInternalFile()
        val fileContents = readFromInternalFile()
        Log.d("MainActivity", fileContents)
    }
    private fun writeToInternalFile() {
        val outputStream: FileOutputStream = openFileOutput("edufilename", Context.MODE_PRIVATE)
        val writer = PrintWriter(outputStream)

        // Write three lines
        writer.println("This world of fun")
        writer.println("and yet, and yet.")

        writer.close()
    }

    private fun readFromInternalFile(): String {
        val inputStream = openFileInput("edufilename")
        val reader = inputStream.bufferedReader()
        val stringBuilder = StringBuilder()

        // Append each line and newline character to stringBuilder
        reader.forEachLine {
            stringBuilder.append(it).append("\n CSC 371 \n").append(System.lineSeparator())
        }

        return stringBuilder.toString()
    }
}

@Composable
fun DataStoreDemo(modifier: Modifier) {
    val store = AppStorage(LocalContext.current)
    val appPrefs = store.appPreferenceFlow.collectAsState(AppPreferences())
    val coroutineScope = rememberCoroutineScope()

    // 2 - Answer
    var usernameInput by remember { mutableStateOf("") }

    // 1 - Answer
    var highScoreInput by remember { mutableStateOf("") }

    // 1 - Answer
    var darkModeEnabled by remember { mutableStateOf(false) }

    Column (modifier = Modifier.padding(50.dp)) {

        // 4 - Answer
        Text("Values = ${appPrefs.value.userName}, " +
                "${appPrefs.value.highScore}, ${appPrefs.value.darkMode}")


        // 2 - Answer
        OutlinedTextField(
            value = usernameInput,
            onValueChange = { usernameInput = it },
            label = { Text("Enter Username") },
            modifier = Modifier.fillMaxWidth()
        )

        // 3 - Answer
        Button(onClick = {
            coroutineScope.launch {
                store.saveUsername(usernameInput)
            }

        }) {
            Text("Save Username")
        }

        // 1 - Answer
        OutlinedTextField(
            value = highScoreInput,
            onValueChange = { highScoreInput = it },
            label = { Text("Enter High Score") },
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 16.dp)
        )

        // 1 - Answer
        Button(
            onClick = {
                coroutineScope.launch {
                    val score = highScoreInput.toIntOrNull() ?: 0
                    store.saveHighScore(score)
                }
            },
            modifier = Modifier.padding(top = 8.dp)
        ) {
            Text("Save High Score")
        }

        // 1 - Answer
        Button(
            onClick = {
                coroutineScope.launch {
                    darkModeEnabled = !darkModeEnabled
                    store.setDarkMode(darkModeEnabled)
                }
            },
            modifier = Modifier.padding(top = 8.dp)
        ) {
            Text(if (darkModeEnabled) "Disable Dark Mode" else "Enable Dark Mode")
        }
    }
}

// ToDo 1: Modify the App to store a high score and a dark mode preference

// ToDo 2: Modify the APP to store the username through a text field

// ToDo 3: Modify the App to save the username when the button is clicked

// ToDo 4: Modify the App to display the values stored in the DataStore


