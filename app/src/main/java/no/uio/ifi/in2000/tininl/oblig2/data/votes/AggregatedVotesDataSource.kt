package no.uio.ifi.in2000.tininl.oblig2.data.votes

import io.ktor.client.call.body
import io.ktor.client.request.get
import kotlinx.serialization.Serializable
import no.uio.ifi.in2000.tininl.oblig2.data.ktorClient
import no.uio.ifi.in2000.tininl.oblig2.model.votes.District
import no.uio.ifi.in2000.tininl.oblig2.model.votes.DistrictVotes


object AggregatedVotesDataSource {

    suspend fun getDistrict3Votes(): List<DistrictVotes> {
        val url = "https://in2000-proxy.ifi.uio.no/alpacaapi/v2/district3"
        val response: AggregatedVotesResponse = ktorClient.get(url).body()

        return try {
            response.parties.map { aggregated ->
                DistrictVotes(
                    district = District.District3,
                    alpacaPartyId = aggregated.partyId,
                    numberOfVotesForParty = aggregated.votes)
            }
        }catch (e: Exception) {
            emptyList()
        }
    }
}

@Serializable
data class AggregatedVote(
    val partyId: String,
    val votes: Int)


@Serializable
data class AggregatedVotesResponse(
    val parties: List<AggregatedVote>
)