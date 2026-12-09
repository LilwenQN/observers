package com.example.observers

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.BasicAlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedSecureTextField
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import javafx.scene.control.Alert
import javafx.scene.control.Alert.AlertType

@Composable
@Preview
fun App() {
    val currentUser: MutableState<User?> = remember { mutableStateOf(null) }
    val errorMessage = mutableStateOf("")

    val loginHandler = remember { LoginHandler() } // remember prevents this from being reinitialised on Recompose.
    val userHandler = remember {
        Observer<User> {
            currentUser.value = it
        }
    }
    loginHandler.addObserver(userHandler)

    MaterialTheme {
        Column {
            if (currentUser.value == null) {
                Login(onLogin={
                    loginHandler.notifyAll(it)
                },
                    onError = {
                        errorMessage.value = it
                    })
            }
            else{
                ShowUserInfo(currentUser.value!!.name)
            }

            Text(errorMessage.value, color=Color.Red)
        }
    }
}

@Composable
fun Login(onLogin: (User) -> Unit, onError: (String) -> Unit) {
    val usernameState = remember { mutableStateOf("") }
    val passwordState = remember { TextFieldState() }

    Column {
        OutlinedTextField(usernameState.value, singleLine = true, label={ Text("Username: ")}, onValueChange = {
            usernameState.value = it
        })

        OutlinedSecureTextField(passwordState, label={ Text("Password: ")})

        Button(onClick = {
            if (usernameState.value == "admin" && passwordState.text == "admin") {
                val user = User("admin", true)
                onLogin(user)
            }
            else {
                onError("Username or password is incorrect")
            }
        }){
            Text("Login")
        }
    }
}

@Composable
fun ShowUserInfo(username: String) {
    Column {
        Text("Logged in as $username")
    }
}

@Composable
fun AlertDialogText(content: String){
    MaterialTheme {
        Text(content)
    }
}