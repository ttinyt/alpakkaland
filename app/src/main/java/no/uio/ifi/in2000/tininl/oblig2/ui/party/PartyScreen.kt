package no.uio.ifi.in2000.tininl.oblig2.ui.party

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import coil3.compose.AsyncImage
import no.uio.ifi.in2000.tininl.oblig2.model.alpacas.PartyInfo

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PartyScreen(
    partyId: String,
    navController: NavController,
    viewModel: PartyViewModel = viewModel()) {

    val party by viewModel.party.collectAsState()

    LaunchedEffect(partyId) {
        viewModel.loadParty(partyId)
    }
    Scaffold(
        topBar = {
            TopAppBar(
                navigationIcon = {
                    IconButton(onClick = { navController.navigateUp() }) {
                        Icon(imageVector = Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                title = {
                    Text("Parti")
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = party?.color?.let { Color(android.graphics.Color.parseColor(it)) } ?: Color.Transparent,
                    titleContentColor = party?.color?.let { Color(android.graphics.Color.parseColor(it)) } ?: Color.Transparent,
                )
            )
        },
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .padding(innerPadding)
                .padding(16.dp)
                .fillMaxSize()
        ) {
            item{
                party?.let {
                    PartyDetails(it)
                }
            }
        }
    }
}

@Composable
fun PartyDetails(party: PartyInfo) {
    Column(
        modifier = Modifier.padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Top
    ) {

        Text(text = party.name, style = MaterialTheme.typography.headlineMedium, textAlign = TextAlign.Center)

        Spacer(modifier = Modifier.height(8.dp))


        Box(
            modifier = Modifier
                .size(160.dp)
                .clip(RoundedCornerShape(16.dp))
                .background(Color(android.graphics.Color.parseColor(party.color))),
                contentAlignment = Alignment.Center
        ) {
            AsyncImage(
                model = party.img,
                contentDescription = "party leader",
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
                    .clip(RoundedCornerShape(16.dp)),
                contentScale = ContentScale.Crop
        ) }
        Text(text = "Partileder: ${party.leader}", style = MaterialTheme.typography.bodyMedium, textAlign = TextAlign.Center)

        Spacer(modifier = Modifier.height(16.dp))

        Text(text = party.description, style = MaterialTheme.typography.bodyLarge)
    }
}