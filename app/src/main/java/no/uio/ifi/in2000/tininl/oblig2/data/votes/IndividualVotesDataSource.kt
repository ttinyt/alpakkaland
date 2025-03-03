package no.uio.ifi.in2000.tininl.oblig2.data.votes

import io.ktor.client.call.body
import io.ktor.client.request.get
import kotlinx.serialization.Serializable
import no.uio.ifi.in2000.tininl.oblig2.data.ktorClient
import no.uio.ifi.in2000.tininl.oblig2.model.votes.District
import no.uio.ifi.in2000.tininl.oblig2.model.votes.DistrictVotes


class IndividualVotesDataSource {
    private val urlD1 = "https://in2000-proxy.ifi.uio.no/alpacaapi/v2/district1"
    private val urlD2 = "https://in2000-proxy.ifi.uio.no/alpacaapi/v2/district2"

    suspend fun getDistrict1Votes(): List<DistrictVotes> {
        return try {
            val indVotes: List<IndividualVote> = ktorClient.get(urlD1).body()

            val grouped = indVotes.groupBy { it.id }.mapValues { (_, votes) -> votes.size }

            grouped.map { (partyId, count) ->
                DistrictVotes(
                    district = District.District1,
                    alpacaPartyId = partyId,
                    numberOfVotesForParty = count)
            }
        } catch (e: Exception) {
            emptyList()
        }
    }

    suspend fun getDistrict2Votes(): List<DistrictVotes> {
        return try {
            val indVotes: List<IndividualVote> = ktorClient.get(urlD2).body()

            val grouped = indVotes.groupBy { it.id }.mapValues { (_, votes) -> votes.size }

            grouped.map { (partyId, count) ->
                DistrictVotes(
                    district = District.District2,
                    alpacaPartyId = partyId,
                    numberOfVotesForParty = count)
            }
        } catch (e: Exception) {
            emptyList()
        }
    }
}

@Serializable
data class IndividualVote(
    val id: String
)