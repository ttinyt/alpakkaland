package no.uio.ifi.in2000.tininl.oblig2.model.votes

import kotlinx.serialization.Serializable


@Serializable
data class DistrictVotes(
    val district: District,
    val alpacaPartyId: String,
    val numberOfVotesForParty: Int
)