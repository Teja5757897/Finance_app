package com.example.elite.frontScreen

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog

// Home card data class
data class HomeItem(var title: String, val color: Color)

@Composable
fun EditableHomeScreen() {
    val homeItems = remember {
        mutableStateListOf(
            HomeItem("Expense Tracker", Color(0xFFB39DDB)),
            HomeItem("Income Tracker", Color(0xFF80CBC4)),
            HomeItem("Budget Planner", Color(0xFFFFAB91)),
            HomeItem("Investments", Color(0xFFA5D6A7)),
            HomeItem("Reports", Color(0xFFFFCC80)),
            HomeItem("Goals", Color(0xFF90CAF9))
        )
    }

    var showDialog by remember { mutableStateOf(false) }
    var editIndex by remember { mutableStateOf(-1) }
    var textState by remember { mutableStateOf(TextFieldValue("")) }

    Box(modifier = Modifier.fillMaxSize().padding(16.dp)) {

        Column {
            Text(
                text = "Welcome to Elite Finance",
                fontSize = 24.sp,
                color = Color.Black,
                modifier = Modifier.padding(bottom = 16.dp)
            )

            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                verticalArrangement = Arrangement.spacedBy(16.dp),
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                itemsIndexed(homeItems) { index, item ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(120.dp)
                            .clickable { /* Add card click action here */ },
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = item.color)
                    ) {
                        Box(
                            contentAlignment = Alignment.Center,
                            modifier = Modifier.fillMaxSize()
                        ) {
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Text(item.title, fontSize = 18.sp, color = Color.White)
                                Spacer(modifier = Modifier.height(8.dp))
                                Row {
                                    Button(onClick = {
                                        editIndex = index
                                        textState = TextFieldValue(item.title)
                                        showDialog = true
                                    }) { Text("Edit") }

                                    Spacer(modifier = Modifier.width(8.dp))
                                    Button(onClick = { homeItems.removeAt(index) }) { Text("Remove") }
                                }
                            }
                        }
                    }
                }
            }
        }

        // Floating Add Button
        FloatingActionButton(
            onClick = {
                editIndex = -1
                textState = TextFieldValue("")
                showDialog = true
            },
            modifier = Modifier.align(Alignment.BottomEnd)
        ) {
            Text("+")
        }

        // Dialog for Add/Edit
        if (showDialog) {
            Dialog(onDismissRequest = { showDialog = false }) {
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = Color.White,
                    modifier = Modifier.padding(16.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        TextField(
                            value = textState,
                            onValueChange = { textState = it },
                            label = { Text("Card Title") }
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        Row {
                            Button(onClick = {
                                if (editIndex >= 0) {
                                    homeItems[editIndex].title = textState.text
                                } else {
                                    homeItems.add(HomeItem(textState.text, Color.Gray))
                                }
                                showDialog = false
                            }) {
                                Text(if (editIndex >= 0) "Save" else "Add")
                            }
                            Spacer(modifier = Modifier.width(8.dp))
                            Button(onClick = { showDialog = false }) { Text("Cancel") }
                        }
                    }
                }
            }
        }
    }
}