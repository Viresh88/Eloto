package com.example.jetpacktutorial.ui.theme

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.jetpackapplication.ui.theme.LocalDimens
import com.example.jetpacktutorial.R

//

@Composable
fun PreferenceSelectionScreen(onSelectionComplete: () -> Unit) {
    val dimens = LocalDimens.current

    val plants = listOf("--Select Plant--", "Plant A", "Plant B")
    val factories = listOf("--Select Factory--", "Factory A", "Factory B")
    val departments = listOf("--Select Department--", "Dept A", "Dept B")
    val lines = listOf("--Select Line--", "Line A", "Line B")

    var selectedPlant by remember { mutableStateOf(plants[0]) }
    var selectedFactory by remember { mutableStateOf(factories[0]) }
    var selectedDepartment by remember { mutableStateOf(departments[0]) }
    var selectedLine by remember { mutableStateOf(lines[0]) }

    var showPlantError by remember { mutableStateOf(false) }
    var showFactoryError by remember { mutableStateOf(false) }
    var showDepartmentError by remember { mutableStateOf(false) }
    var showLineError by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .background(Color.White)
            .fillMaxSize()
            .statusBarsPadding()
            .padding(16.dp)
            ,
        verticalArrangement = Arrangement.Top
    ) {
        Text(
            text = "Please Select",
            color = Color(0xFF5F5BD5),
            fontFamily = Lexend,
            fontWeight = FontWeight.Bold,
            fontSize = 18.sp
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Plant Dropdown
        DropdownWithLabel(
            label = "Plant",
            items = plants,
            selectedItem = selectedPlant,
            onItemSelected = {
                selectedPlant = it
                showPlantError = false
            },
            showError = showPlantError
        )

        Spacer(modifier = Modifier.height(12.dp))

        // Factory Dropdown
        DropdownWithLabel(
            label = "Factory",
            items = factories,
            selectedItem = selectedFactory,
            onItemSelected = {
                selectedFactory = it
                showFactoryError = false
            },
            showError = showFactoryError
        )

        Spacer(modifier = Modifier.height(12.dp))

        // Department Dropdown
        DropdownWithLabel(
            label = "Department",
            items = departments,
            selectedItem = selectedDepartment,
            onItemSelected = {
                selectedDepartment = it
                showDepartmentError = false
            },
            showError = showDepartmentError
        )

        Spacer(modifier = Modifier.height(12.dp))

        // Line Dropdown
        DropdownWithLabel(
            label = "Line",
            items = lines,
            selectedItem = selectedLine,
            onItemSelected = {
                selectedLine = it
                showLineError = false
            },
            showError = showLineError
        )

        Spacer(modifier = Modifier.weight(1f))

        Button(
            onClick = {

                showPlantError = selectedPlant == "--Select Plant--"
                showFactoryError = selectedFactory == "--Select Factory--"
                showDepartmentError = selectedDepartment == "--Select Department--"
                showLineError = selectedLine == "--Select Line--"

                if (!showPlantError && !showFactoryError && !showDepartmentError && !showLineError) {
                    onSelectionComplete()
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(54.dp)
                .padding(bottom = 8.dp),
            shape = RoundedCornerShape(20.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF5C3DFF)
            )
        ) {
            Text(
                text = "Save My Preference", color = Color.White, fontSize = 16.sp
            )
        }
    }
}
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DropdownWithLabel(
    label: String,
    items: List<String>,
    selectedItem: String,
    onItemSelected: (String) -> Unit,
    showError: Boolean = false
) {
    var expanded by remember { mutableStateOf(false) }

    Column {
        // Heading label (outside of dropdown)
        Text(
            text = label,
            fontWeight = FontWeight.Thin,
            fontSize = 16.sp,
            fontFamily = Lexend
        )

        ExposedDropdownMenuBox(
            expanded = expanded,
            onExpandedChange = { expanded = !expanded }
        ) {
            // Visible TextField
            TextField(
                value = selectedItem,
                onValueChange = {},
                readOnly = true,
                placeholder = {
                    Text(
                        "--Select $label--",
                        color = Color(0xFFB0B0B0),
                        fontWeight = FontWeight.Thin,
                        fontStyle = FontStyle.Italic
                    )
                },
                modifier = Modifier
                    .menuAnchor()
                    .padding(top = 6.dp)
                    .fillMaxWidth()
                    .height(46.dp)
                    .border(
                        width = 1.dp,
                        color = if (showError) Color.Red else Color(0xFFF7F7F7),
                        shape = RoundedCornerShape(6.dp)
                    ),
                trailingIcon = {
                    Icon(
                        painter = painterResource(id = R.drawable.dropdownicon),
                        contentDescription = "Dropdown",
                        tint = if (expanded || !selectedItem.startsWith("--Select")) Color(0xFF5C3DFF) else Color.Black,
                        modifier = Modifier.size(20.dp)
                    )
                },
                textStyle = TextStyle(
                    color = if (selectedItem.startsWith("--Select")) Color.Black else Color(0xFF5C3DFF),
                    fontFamily = Lexend
                ),
                colors = TextFieldDefaults.textFieldColors(
                    containerColor = Color(0xFFF8F8F8),
                    disabledIndicatorColor = Color.Transparent,
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent
                )
            )

            // ✅ Dropdown menu (skip the first placeholder item)
            ExposedDropdownMenu(
                expanded = expanded,
                onDismissRequest = { expanded = false },
                modifier = Modifier
                    .exposedDropdownSize()
                    .background(Color.White, shape = RoundedCornerShape(8.dp))
                    .border(1.dp, Color.LightGray, shape = RoundedCornerShape(8.dp))
            ) {
                items.filterNot { it.startsWith("--Select") }.forEach { item ->
                    DropdownMenuItem(
                        text = {
                            Text(
                                text = item,
                                color = if (item == selectedItem) Color(0xFF5C3DFF) else Color.Black,
                                fontWeight = if (item == selectedItem) FontWeight.Bold else FontWeight.Normal
                            )
                        },
                        onClick = {
                            onItemSelected(item)
                            expanded = false
                        }
                    )
                }
            }
        }

        if (showError) {
            Text(
                text = "Please Select $label",
                color = Color.Red,
                fontSize = 12.sp,
                modifier = Modifier.padding(start = 4.dp, top = 2.dp)
            )
        }
    }
}
