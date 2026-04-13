@file:OptIn(ExperimentalMaterial3Api::class)

package com.example.kmmpracticecode

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.kmmpracticecode.constants.Constants.screenMarginHorizontal
import kmmpracticecode.composeapp.generated.resources.Res
import kmmpracticecode.composeapp.generated.resources.compose_multiplatform
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch
import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.compose.resources.painterResource
import kotlin.time.Clock


@Composable
@Preview
fun App() {

    Scaffold { innerPadding ->
        PreviewFunction(innerPadding)
    }


}

@Composable
fun PreviewFunction(
    innerPadding: PaddingValues,
) {

    var name by remember { mutableStateOf("") }
    //var list by remember { mutableStateOf(arrayListOf<Person>()) }
    val list = remember { mutableStateListOf<Person>(
        Person(id = 1.0.toLong(), name = "AAA", Res.drawable.compose_multiplatform),
        Person(id = 2.0.toLong(), name = "BBB", Res.drawable.compose_multiplatform),
        Person(id = 3.0.toLong(), name = "CCC", Res.drawable.compose_multiplatform),
    ) }

    Column(
        modifier = Modifier
            .padding(innerPadding)
            .fillMaxSize()
            .padding(horizontal = screenMarginHorizontal),
        verticalArrangement = Arrangement.spacedBy(10.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        OutlinedTextField(
            value = name,
            onValueChange = {
                name = it.trim()
            },
            placeholder = { Text(text = "first name") },
            isError = name.length > 8
        )

        Button(
            onClick = {
                val currentMillis = Clock.System.now().toEpochMilliseconds()
                list.add(Person(id = currentMillis, name = name, image = Res.drawable.compose_multiplatform))
                name = ""
            }
        ) {
            Text(text = "Add in the list")
        }

        LazyColumn(verticalArrangement = Arrangement.spacedBy(5.dp)) {
            items(list) { person ->
                ListItem(person = person, onClickCallback = { callBackItem ->
                    list.indices.find { list[it].id == callBackItem.id }?.apply {
                        list[this] = list[this].copy(name = "clicked")
                    }
                })
            }
        }
    }
}

@Composable
fun ListItem(person : Person, onClickCallback : (Person) -> Unit) {
    Row(modifier = Modifier.fillMaxWidth().clickable {
        onClickCallback.invoke(person)
    } , verticalAlignment = Alignment.CenterVertically) {
        Image(painter = painterResource(person.image), contentDescription = null, modifier = Modifier.height(40.dp).width(40.dp))
        Spacer(Modifier.width(10.dp))
        Text(text = person.name, fontSize = 20.sp)
    }
}

data class Person(val id : Long, var name : String, val image : DrawableResource)