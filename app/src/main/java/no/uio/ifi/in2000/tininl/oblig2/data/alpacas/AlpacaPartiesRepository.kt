package no.uio.ifi.in2000.tininl.oblig2.data.alpacas

import no.uio.ifi.in2000.tininl.oblig2.data.votes.VotesRepository
import no.uio.ifi.in2000.tininl.oblig2.model.alpacas.PartyInfo
import no.uio.ifi.in2000.tininl.oblig2.model.votes.District


class AlpacaPartiesRepository {
    private val votesRepository: VotesRepository = VotesRepository()

    suspend fun getPartyData(): List<PartyInfo> {
        return AlpacaPartiesDataSource.partydata()
    }

    suspend fun getPartyById(id: String): PartyInfo? {
        return getPartyData().firstOrNull { it.id == id }
    }

    suspend fun getVotesWithPartyNames(district: District): List<Pair<PartyInfo, Int>> {
        val votes = votesRepository.getVotesForDistrict(district)
        return votes.mapNotNull { vote ->
            val party = getPartyById(vote.alpacaPartyId)
            party?.let { it to vote.numberOfVotesForParty }
        }
    }

    suspend fun getTotalVotes(): List<Pair<PartyInfo, Int>> {
        val allVotes = votesRepository.getAllDistrictVotes()
        return allVotes
            .groupBy { it.alpacaPartyId }
            .mapNotNull { (partyId, votes) ->
                val party = getPartyById(partyId)
                party?.let { it to votes.sumOf { vote -> vote.numberOfVotesForParty } }
            }
    }
}