package com.example.studentrecords.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.studentrecords.StudentViewModel
import com.example.studentrecords.data.Student
import com.example.studentrecords.util.validateStudent

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditStudentScreen(
    viewModel: StudentViewModel,
    studentId: Int,
    onDone: () -> Unit
) {
    var student by remember { mutableStateOf<Student?>(null) }
    var name by remember { mutableStateOf("") }
    var course by remember { mutableStateOf("") }
    var yearText by remember { mutableStateOf("") }
    var errorMessage by remember { mutableStateOf<String?>(null) }
    var showDeleteDialog by remember { mutableStateOf(false) }

    LaunchedEffect(studentId) {
        val loaded = viewModel.getStudent(studentId)
        if (loaded != null) {
            student = loaded
            name = loaded.name
            course = loaded.course
            yearText = loaded.yearLevel.toString()
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Edit Student") })
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            OutlinedTextField(
                value = name,
                onValueChange = { name = it },
                label = { Text("Student Name") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            OutlinedTextField(
                value = course,
                onValueChange = { course = it },
                label = { Text("Course (e.g., BSIT, BSCS)") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            OutlinedTextField(
                value = yearText,
                onValueChange = { yearText = it },
                label = { Text("Year Level (1–5)") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            if (errorMessage != null) {
                Text(
                    text = errorMessage!!,
                    color = MaterialTheme.colorScheme.error,
                    style = MaterialTheme.typography.bodyMedium
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Button(
                    onClick = {
                        val validationError = validateStudent(name, course, yearText)
                        if (validationError != null) {
                            errorMessage = validationError
                        } else {
                            errorMessage = null
                            student?.let { current ->
                                viewModel.updateStudent(
                                    current.copy(
                                        name = name.trim(),
                                        course = course.trim(),
                                        yearLevel = yearText.trim().toInt()
                                    )
                                )
                            }
                            onDone()
                        }
                    },
                    modifier = Modifier.weight(1f)
                ) {
                    Text("Save")
                }

                OutlinedButton(
                    onClick = onDone,
                    modifier = Modifier.weight(1f)
                ) {
                    Text("Cancel")
                }
            }

            OutlinedButton(
                onClick = { showDeleteDialog = true },
                colors = ButtonDefaults.outlinedButtonColors(
                    contentColor = MaterialTheme.colorScheme.error
                ),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Delete Student")
            }
        }
    }

    if (showDeleteDialog && student != null) {
        DeleteConfirmDialog(
            studentName = student!!.name,
            onConfirm = {
                viewModel.deleteStudent(student!!)
                showDeleteDialog = false
                onDone()
            },
            onDismiss = { showDeleteDialog = false }
        )
    }
}