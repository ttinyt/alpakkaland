package no.uio.ifi.in2000.tininl.oblig2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import no.uio.ifi.in2000.tininl.oblig2.ui.home.HomeScreen
import no.uio.ifi.in2000.tininl.oblig2.ui.party.PartyScreen
import no.uio.ifi.in2000.tininl.oblig2.ui.party.PartyViewModel
import no.uio.ifi.in2000.tininl.oblig2.ui.theme.Tininl_oblig2Theme


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Tininl_oblig2Theme{AlpacaApp()}
        }
    }
}


@Composable
fun AlpacaApp() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "home",
    ) {

        composable("home") {
            HomeScreen(
                onPartyClick = { id ->
                    navController.navigate("party/$id")
            })
        }

        composable(
            route = "party/{partyID}",
            arguments = listOf(navArgument("partyID") { type = NavType.StringType })
        ) { backStackEntry ->
            val partyId = backStackEntry.arguments?.getString("partyID") ?: ""

            PartyScreen(
                partyId = partyId,
                navController = navController
            )
        }
    }
}