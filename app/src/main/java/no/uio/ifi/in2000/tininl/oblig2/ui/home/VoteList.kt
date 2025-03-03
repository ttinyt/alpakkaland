package no.uio.ifi.in2000.tininl.oblig2.ui.home

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun VoteList(votes: List<Pair<String, Int>>) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(start = 16.dp, end = 16.dp, bottom = 16.dp)
    ) {
        Row(
            modifier = Modifier.padding(bottom = 8.dp)
        ) {
            Text(
                text = "Parti",
                style = MaterialTheme.typography.titleMedium,
                modifier = Modifier.weight(1f)
            )
            Text(
                text = "Antall stemmer",
                style = MaterialTheme.typography.titleMedium,
                modifier = Modifier.weight(1f)
            )
        }
        votes.sortedBy { it.first }.forEach { (partyName, vote) ->
            Row(
                modifier = Modifier.padding(vertical = 8.dp)) {
                Text(
                    text = partyName,
                    style = MaterialTheme.typography.bodyLarge,
                    modifier = Modifier.weight(1f)
                )
                Text(
                    text = vote.toString(),
                    style = MaterialTheme.typography.bodyLarge,
                    modifier = Modifier.weight(1f)
                )
            }
        }
    }
}


@Preview(showBackground = true)
@Composable
fun VoteListPreview() {
    val arbVotes = listOf(
        "AlpacaNorth" to 2000,
        "AlpacaSouth" to 1000,
        "AlpacaEast" to 500,
        "AlpacaWest" to 250
    )
    VoteList(votes  = arbVotes)
}