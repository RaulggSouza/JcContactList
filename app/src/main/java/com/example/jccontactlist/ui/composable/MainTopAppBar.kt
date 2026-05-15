package com.example.jccontactlist.ui.composable

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults.topAppBarColors
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.example.jccontactlist.R
import com.example.jccontactlist.ui.theme.JcContactListTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainTopAppBar(showActions: Boolean = false, contactDetailsScreen: () -> Unit) {
    TopAppBar(
        title = { Text(stringResource(R.string.app_name)) },
        modifier = Modifier.fillMaxWidth(),
        colors = topAppBarColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer,
            titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer,
        ),
        actions = { if (showActions) ListDropdownMenu(contactDetailsScreen) }

    )
}

@Preview
@Composable
private fun MainTopAppBarPreview() {
    JcContactListTheme { MainTopAppBar() }
}