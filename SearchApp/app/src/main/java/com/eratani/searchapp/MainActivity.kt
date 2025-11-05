package com.eratani.searchapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.eratani.searchapp.ui.theme.SearchAppTheme

class MainActivity : ComponentActivity() {

    private val searchAlgorithm by lazy { SearchAlgorithm() }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SearchAppTheme {
                var query by remember { mutableStateOf("") }
                var selectedAlgorithmIndex by remember { mutableIntStateOf(0) }
                var result by remember { mutableStateOf("")}
                var isNotFound by remember { mutableStateOf(false) }
                var enabled by remember { mutableStateOf(false) }
                var collections by remember { mutableStateOf(searchAlgorithm.collections) }
                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    containerColor = MaterialTheme.colorScheme.background
                ) { innerPadding ->
                    ContentSearchScreen(
                        query = query,
                        onSearch = {
                            query = it
                            enabled = query.isNotEmpty()
                            result = ""
                            if (query.isEmpty()) {
                                isNotFound = false
                                collections = searchAlgorithm.collections
                            }
                        },
                        onSearchSubmit = {
                            result = when (selectedAlgorithmIndex) {
                                0 -> searchAlgorithm.linearSearch(query)
                                1 -> searchAlgorithm.binarySearch(query)
                                else -> searchAlgorithm.jumpSearch(query)
                            }
                            isNotFound = result.isEmpty()
                            collections = if (isNotFound) {
                                searchAlgorithm.collections
                            } else {
                                listOf(result)
                            }
                        },
                        onSelectedAlgorithm = { selectedAlgorithmIndex = it},
                        selectedIndexAlgorithm = selectedAlgorithmIndex,
                        modifier = Modifier.padding(innerPadding),
                        result = result,
                        isNotFound = isNotFound,
                        enabledButton = enabled,
                        collections = collections
                    )
                }
            }
        }
    }
}

@Composable
private fun ContentSearchScreen(
    query: String,
    result: String,
    onSearch: (String) -> Unit,
    onSearchSubmit: () -> Unit,
    collections: List<String>,
    onSelectedAlgorithm: (Int) -> Unit,
    modifier: Modifier = Modifier,
    selectedIndexAlgorithm: Int = 0,
    isNotFound: Boolean = false,
    enabledButton: Boolean = true,
) {
    val algorithms = listOf("Linear", "Binary", "Jump")
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp)
            .padding(bottom = 16.dp)
    ) {
        Text(
            text = "Algorithm",
            style = MaterialTheme.typography.titleMedium,
        )
        SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
            algorithms.forEachIndexed { index, label ->
                SegmentedButton(
                    shape = SegmentedButtonDefaults.itemShape(
                        index = index,
                        count = algorithms.size
                    ),
                    onClick = { onSelectedAlgorithm(index) },
                    selected = index == selectedIndexAlgorithm,
                    label = { Text(label) }
                )
            }
        }
        Spacer(Modifier.height(16.dp))
        SearchBox(
            query = query,
            onSearch = onSearch,
            hint = "Search fruits name"
        )
        Spacer(Modifier.height(16.dp))
        AnimatedVisibility(
            collections.isNotEmpty() && !isNotFound,
            modifier = Modifier.weight(1f)
        ) {
            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                items(collections) { fruitName ->
                    Column(modifier = Modifier.fillMaxWidth()) {
                        Text(
                            text = fruitName,
                            style = MaterialTheme.typography.labelMedium,
                            modifier = Modifier.animateItem()
                        )
                        Spacer(Modifier.height(16.dp))
                        HorizontalDivider()
                    }
                }
            }
        }
        if (result.isEmpty() && isNotFound) Spacer(Modifier.weight(1f))
        AnimatedVisibility(isNotFound && result.isEmpty()) {
            EmptyState(
                title = "No results found",
                description = "Try a different keyword",
                modifier = Modifier
                    .weight(1f)
                    .align(Alignment.CenterHorizontally)
            )
        }
        if (result.isEmpty() && isNotFound) Spacer(Modifier.weight(1f))
        Button(
            onClick = onSearchSubmit,
            modifier = Modifier.fillMaxWidth(),
            enabled = enabledButton
        ) {
            Text(
                text = "Search",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onPrimary
            )
        }
    }
}

@Composable
fun EmptyState(
    title: String,
    description: String,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = painterResource(R.drawable.img_search_not_found),
            contentDescription = null,
            modifier = Modifier.size(100.dp)
        )
        Spacer(Modifier.height(16.dp))
        Text(
            text = title,
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onBackground
        )
        Spacer(Modifier.height(8.dp))
        Text(
            text = description,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onBackground
        )
    }
}

@Composable
fun SearchBox(
    query: String,
    modifier: Modifier = Modifier,
    onSearch: (String) -> Unit = {},
    hint: String = ""
) {
    var searchQuery by remember { mutableStateOf(query) }
    Row(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(MaterialTheme.colorScheme.surfaceContainerHigh)
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = Icons.Default.Search,
            contentDescription = null,
            modifier = Modifier.size(24.dp),
            tint = MaterialTheme.colorScheme.onSurface
        )
        Spacer(Modifier.width(16.dp))
        BasicTextField(
            value = searchQuery,
            onValueChange = { newText ->
                searchQuery = newText
                onSearch(searchQuery)
            },
            modifier = Modifier.fillMaxWidth(),
            decorationBox = { innerBox ->
                if (searchQuery.isEmpty() && hint.isNotEmpty()) {
                    Text(
                        text = hint,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                } else {
                    innerBox()
                }
            },
            singleLine = true,
            keyboardOptions = KeyboardOptions(
                imeAction = ImeAction.Search,
                keyboardType = KeyboardType.Text
            )
        )
        AnimatedVisibility(searchQuery.isNotEmpty()) {
            Icon(
                imageVector = Icons.Default.Close,
                contentDescription = null,
                modifier = Modifier
                    .size(24.dp)
                    .clip(CircleShape)
                    .clickable {
                        searchQuery = ""
                        onSearch(searchQuery)
                    }
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ContentSearchScreenPreview() {
    SearchAppTheme {
        ContentSearchScreen(
            query = "",
            onSearch = {},
            onSearchSubmit = {},
            onSelectedAlgorithm = {},
            result = "",
            collections = emptyList()
        )
    }
}

