package no.uio.ifi.in2000.tininl.oblig2.ui.home

import androidx.compose.runtime.Immutable
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import no.uio.ifi.in2000.tininl.oblig2.data.alpacas.AlpacaPartiesRepository
import no.uio.ifi.in2000.tininl.oblig2.model.alpacas.PartyInfo
import no.uio.ifi.in2000.tininl.oblig2.model.votes.District

class HomeViewModel : ViewModel() {
    private val alpacaPartiesRepository: AlpacaPartiesRepository = AlpacaPartiesRepository()

    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    init {
        loadParties()
        loadVotes(_uiState.value.selectedDistrict)
    }

    private fun loadParties() {
        viewModelScope.launch(Dispatchers.IO) {
            val parties = alpacaPartiesRepository.getPartyData()
            _uiState.value = _uiState.value.copy(parties = parties)
        }
    }

    private fun loadVotes(selectedDistrict: District) {
        viewModelScope.launch(Dispatchers.IO) {
            val votes = if (selectedDistrict == District.Total) {
                alpacaPartiesRepository.getTotalVotes()
            } else{
                alpacaPartiesRepository.getVotesWithPartyNames(selectedDistrict)
            }
            _uiState.value = _uiState.value.copy(
                votes = votes,
                selectedDistrict = selectedDistrict
            )
        }
    }


    fun selectDistrict(district: District) {
        _uiState.value = _uiState.value.copy(selectedDistrict = district)
        loadVotes(district)
    }
}


@Immutable
data class HomeUiState(
    val parties: List<PartyInfo> = emptyList(),
    val votes: List<Pair<PartyInfo, Int>> = emptyList(),
    val selectedDistrict: District = District.District1,
)

