package no.uio.ifi.in2000.tininl.oblig2.ui.party

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import no.uio.ifi.in2000.tininl.oblig2.data.alpacas.AlpacaPartiesRepository
import no.uio.ifi.in2000.tininl.oblig2.model.alpacas.PartyInfo


class PartyViewModel(private val repository: AlpacaPartiesRepository = AlpacaPartiesRepository()) : ViewModel() {
    private val _party = MutableStateFlow<PartyInfo?>(null)
    val party: StateFlow<PartyInfo?> = _party

    fun loadParty(partyId: String) {
        viewModelScope.launch {
            Log.d("PartyViewModel", "Loading party data for $partyId")
            _party.value = repository.getPartyById(partyId)
        }
    }
}