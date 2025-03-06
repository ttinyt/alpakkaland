package no.uio.ifi.in2000.tininl.oblig2.data.votes

import no.uio.ifi.in2000.tininl.oblig2.model.votes.District
import no.uio.ifi.in2000.tininl.oblig2.model.votes.DistrictVotes


class VotesRepository{
    private val individualDataSource = IndividualVotesDataSource()
    private val aggregatedDataSource = AggregatedVotesDataSource

    suspend fun getVotesForDistrict(district: District): List<DistrictVotes> {
        return when (district) {
            District.District1 -> individualDataSource.getDistrict1Votes()
            District.District2 -> individualDataSource.getDistrict2Votes()
            District.District3 -> aggregatedDataSource.getDistrict3Votes()
            District.Total -> getAllDistrictVotes()
        }
    }

    suspend fun getAllDistrictVotes(): List<DistrictVotes> {
        return District.entries.filter {
            it != District.Total
        }.flatMap { district -> getVotesForDistrict(district) }
    }
}