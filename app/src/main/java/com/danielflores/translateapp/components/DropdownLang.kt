package com.danielflores.translateapp.components

import androidx.compose.foundation.layout.Box
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

/***
 * Project: Translate App
 * Package: com.danielflores.translateapp.components
 * Created by Kevin Daniel Flores Nataren
 * File created at 04/abril/2025 at 13:25
 * All rights reserved 2025.
 **/

@Composable
fun DropdownLang(
    itemSelection: List<String>,
    selectedIndex: Int,
    expand: Boolean,
    onClickExpanded: () -> Unit,
    onclickDismiss: () -> Unit,
    onClickItem: (index: Int) -> Unit
){
    Box{
        OutlinedButton(onClick = { onClickExpanded() }){
            Text(text = itemSelection[selectedIndex])
            Icon(Icons.Default.ArrowDropDown, "")
        }
        DropdownMenu(
            expanded=expand,
            onDismissRequest = { onclickDismiss() }
        ) {
            itemSelection.forEachIndexed { index, item ->
                DropdownMenuItem(
                    text = { Text(item) }, onClick = { onClickItem(index) }
                )
            }
        }
    }
}