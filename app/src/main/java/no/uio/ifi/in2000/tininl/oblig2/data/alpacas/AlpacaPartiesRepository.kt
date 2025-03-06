package no.uio.ifi.in2000.tininl.oblig2.data.alpacas

import android.util.Log
import no.uio.ifi.in2000.tininl.oblig2.data.votes.VotesRepository
import no.uio.ifi.in2000.tininl.oblig2.model.alpacas.PartyInfo
import no.uio.ifi.in2000.tininl.oblig2.model.votes.District


class AlpacaPartiesRepository {
    private val votesRepository: VotesRepository = VotesRepository()
    private var cachedPartyData: List<PartyInfo>? = null

    suspend fun getPartyData(): List<PartyInfo> {
        if (cachedPartyData == null) {
            Log.d("AlpacaPartiesRepository", "Fetching party data")
            cachedPartyData = AlpacaPartiesDataSource.partydata()
        } else {
            Log.d("AlpacaPartiesRepository", "Using cached party data")
        }
        return cachedPartyData!!
    }

    suspend fun getPartyById(id: String): PartyInfo? {
        Log.d("AlpacaPartiesRepository", "Fetching party data for ID: $id")
        return getPartyData().firstOrNull { it.id == id }
    }

    suspend fun getVotesWithPartyNames(district: District): List<Pair<PartyInfo, Int>> {
        Log.d("AlpacaPartiesRepository", "Fetching votes for district: $district")
        val votes = votesRepository.getVotesForDistrict(district)
        return votes.mapNotNull { vote ->
            val party = getPartyById(vote.alpacaPartyId)
            party?.let { it to vote.numberOfVotesForParty }
        }
    }

    suspend fun getTotalVotes(): List<Pair<PartyInfo, Int>> {
        Log.d("AlpacaPartiesRepository", "Fetching total votes")
        val allVotes = votesRepository.getAllDistrictVotes()
        return allVotes
            .groupBy { it.alpacaPartyId }
            .mapNotNull { (partyId, votes) ->
                val party = getPartyById(partyId)
                party?.let { it to votes.sumOf { vote -> vote.numberOfVotesForParty } }
            }
    }
}