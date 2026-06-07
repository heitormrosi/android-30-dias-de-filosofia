package dev.hmr.a30diasdefilosofia.ui.screen

import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import dev.hmr.a30diasdefilosofia.R
import dev.hmr.a30diasdefilosofia.data.model.Dica
import dev.hmr.a30diasdefilosofia.data.repository.FilosofiaRepository
import dev.hmr.a30diasdefilosofia.ui.theme._30DiasDeFilosofiaTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen() {
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        stringResource(R.string.app_name)
                    )
                }
            )
        }
    ) { innerPadding ->
        DicasList(FilosofiaRepository.dicas, modifier = Modifier.padding(innerPadding))
    }
}

@Composable
fun DicasList(
    dicas: List<Dica>, modifier: Modifier = Modifier
) {
    LazyColumn(
        verticalArrangement = Arrangement.spacedBy(8.dp),
        contentPadding = PaddingValues(horizontal = 8.dp),
        modifier = modifier
    ) {
        items(dicas, key = { dica -> dica.titleRes }) { dica ->
            DicasListItem(dica)
        }
    }
}

@Composable
fun DicasListItem(
    dica: Dica, modifier: Modifier = Modifier
) {
    var expanded by rememberSaveable { mutableStateOf(false) }

    Card(
        elevation = CardDefaults.cardElevation(4.dp),
        onClick = {
            expanded = !expanded
        },
        shape = RoundedCornerShape(16.dp),
        modifier = modifier
            .fillMaxWidth()
    ) {
        Column(
            verticalArrangement = Arrangement.spacedBy(16.dp),
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
                .animateContentSize()
        ) {
            Row {
                Text(
                    stringResource(dica.titleRes),
                    style = MaterialTheme.typography.titleLarge,
                    modifier = Modifier.weight(1f)
                )
                Icon(
                    painter = painterResource(
                        if (expanded) R.drawable.keyboard_arrow_up_24px else R.drawable.keyboard_arrow_down_24px
                    ),
                    contentDescription = stringResource(
                        if (expanded) R.string.keyboard_arrow_up_24px_description else R.string.keyboard_arrow_down_24px_description
                    )
                )
            }
            if (expanded) {
                HorizontalDivider()
                Text(
                    stringResource(dica.textRes), style = MaterialTheme.typography.bodyLarge
                )
                Image(
                    painter = painterResource(dica.imageRes),
                    contentDescription = stringResource(dica.descriptionRes),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(400.dp)
                        .clip(RoundedCornerShape(8.dp)),
                    contentScale = ContentScale.Crop,
                    alignment = Alignment.TopCenter
                )
            }
        }
    }
}

@Preview
@Composable
fun DicasListPreview() {
    _30DiasDeFilosofiaTheme {
        DicasList(FilosofiaRepository.dicas.subList(0, 5))
    }
}

@Preview
@Composable
fun DicasListItemPreview() {
    _30DiasDeFilosofiaTheme {
        DicasListItem(
            FilosofiaRepository.dicas[0]
        )
    }
}

@Preview
@Composable
fun MainScreenPreview() {
    _30DiasDeFilosofiaTheme {
        MainScreen()
    }
}