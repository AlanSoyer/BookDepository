package ru.rsue.bookdepository

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.ui.unit.dp
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.Alignment
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import java.util.*

class BookPagerActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val bookId = intent.getSerializableExtra("book_id") as UUID?
        val book = bookId?.let { BookLab.get().getBook(it) }

        setContent {
            MaterialTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    if (book != null) {
                        BookDetailScreen(book = book)
                    } else {
                        Text("Книга не найдена")
                    }
                }
            }
        }
    }
}

@Composable
fun BookDetailScreen(book: Book) {
    var showDatePicker by remember { mutableStateOf(false) }
    var selectedDate by remember { mutableStateOf("Дата не выбрана") }
    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = book.title,
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(16.dp)
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = { showDatePicker = true }) {
            Text("Выбрать дату")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = selectedDate,
            style = MaterialTheme.typography.bodyLarge
        )
    }

    if (showDatePicker) {
        DatePickerDialog(
            onDismiss = { showDatePicker = false },
            onDateSelected = { date ->
                selectedDate = date
                showDatePicker = false
            }
        )
    }
}

@Composable
fun DatePickerDialog(
    onDismiss: () -> Unit,
    onDateSelected: (String) -> Unit
) {
    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            shape = MaterialTheme.shapes.medium
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Выберите дату",
                    style = MaterialTheme.typography.titleLarge,
                    modifier = Modifier.padding(bottom = 16.dp)
                )

                // Простой выбор даты (для демонстрации)
                var year by remember { mutableStateOf(2024) }
                var month by remember { mutableStateOf(1) }
                var day by remember { mutableStateOf(1) }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("День")
                        Button(onClick = { if (day < 31) day++ }) { Text("+") }
                        Text("$day")
                        Button(onClick = { if (day > 1) day-- }) { Text("-") }
                    }
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("Месяц")
                        Button(onClick = { if (month < 12) month++ }) { Text("+") }
                        Text("$month")
                        Button(onClick = { if (month > 1) month-- }) { Text("-") }
                    }
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("Год")
                        Button(onClick = { year++ }) { Text("+") }
                        Text("$year")
                        Button(onClick = { if (year > 2000) year-- }) { Text("-") }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    Button(onClick = onDismiss) {
                        Text("Отмена")
                    }
                    Button(
                        onClick = {
                            val date = "$day.$month.$year"
                            onDateSelected(date)
                        }
                    ) {
                        Text("OK")
                    }
                }
            }
        }
    }
}