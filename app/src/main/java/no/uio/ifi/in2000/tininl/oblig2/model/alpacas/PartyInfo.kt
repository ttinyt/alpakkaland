package no.uio.ifi.in2000.tininl.oblig2.model.alpacas

import kotlinx.serialization.Serializable


@Serializable
data class PartyInfo(
    val id: String,
    val name: String,
    val leader: String,
    val img: String,
    val color: String,
    val description: String
)

@Serializable
data class PartiesResponse
    (val parties: List<PartyInfo>)