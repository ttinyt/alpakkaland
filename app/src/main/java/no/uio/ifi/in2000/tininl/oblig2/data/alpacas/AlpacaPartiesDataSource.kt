package no.uio.ifi.in2000.tininl.oblig2.data.alpacas

import io.ktor.client.call.body
import io.ktor.client.request.get
import no.uio.ifi.in2000.tininl.oblig2.data.ktorClient
import no.uio.ifi.in2000.tininl.oblig2.model.alpacas.PartiesResponse
import no.uio.ifi.in2000.tininl.oblig2.model.alpacas.PartyInfo

object AlpacaPartiesDataSource {

    suspend fun partydata(): List<PartyInfo> {
        val url = "https://in2000-proxy.ifi.uio.no/alpacaapi/v2/alpacaparties"

        return try {
            val response = ktorClient.get(url).body<PartiesResponse>()
            response.parties
        }catch (e: Exception) {
            println("Feil ved henting av partier: ${e.message}")
            emptyList()
        }
    }
}