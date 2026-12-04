package com.example.studentrecords

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.runtime.*
import com.example.studentrecords.ui.*
import com.example.studentrecords.ui.theme.StudentRecordsTheme

sealed class Screen {
    data object List : Screen()
    data object Add : Screen()
    data class Edit(val id: Int) : Screen()
}

class MainActivity : ComponentActivity() {
    private val viewModel: StudentViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            StudentRecordsTheme {
                var screen by remember { mutableStateOf<Screen>(Screen.List) }
                val students by viewModel.students.collectAsState()

                when (val current = screen) {
                    Screen.List -> StudentListScreen(
                        students = students,
                        onAddClick = { screen = Screen.Add },
                        onStudentClick = { student -> screen = Screen.Edit(student.id) },
                        onEditClick = { student -> screen = Screen.Edit(student.id) },
                        onDeleteClick = { student -> viewModel.deleteStudent(student) }
                    )

                    Screen.Add ->
                        AddStudentScreen(
                            viewModel = viewModel,
                            onDone = { screen = Screen.List }
                        )

                    is Screen.Edit ->
                        EditStudentScreen(
                            viewModel = viewModel,
                            studentId = current.id,
                            onDone = { screen = Screen.List }
                        )
                }

            }
        }
    }
}