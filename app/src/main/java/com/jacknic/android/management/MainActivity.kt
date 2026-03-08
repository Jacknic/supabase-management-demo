package com.jacknic.android.management

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.jacknic.android.management.ui.add.AddProductScreen
import com.jacknic.android.management.ui.details.ProductDetailsScreen
import com.jacknic.android.management.ui.list.ProductListScreen
import com.jacknic.android.management.ui.signin.SignInScreen
import com.jacknic.android.management.ui.signup.SignUpScreen
import com.jacknic.android.management.ui.theme.ManageProductsTheme
import dagger.hilt.android.AndroidEntryPoint
import io.github.jan.supabase.SupabaseClient
import javax.inject.Inject

@AndroidEntryPoint
class MainActivity : AppCompatActivity() {
    @Inject
    lateinit var supabaseClient: SupabaseClient

    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ManageProductsTheme {
                val navController = rememberNavController()
                NavHost(
                    navController = navController,
                    startDestination = ProductListDestination.route,
                ) {
                    composable(ProductListDestination.route) {
                        ProductListScreen(
                            navController = navController
                        )
                    }

                    composable(AuthenticationDestination.route) {
                        SignInScreen(
                            navController = navController
                        )
                    }

                    composable(SignUpDestination.route) {
                        SignUpScreen(
                            navController = navController
                        )
                    }

                    composable(AddProductDestination.route) {
                        AddProductScreen(
                            navController = navController
                        )
                    }

                    composable(
                        route = "${ProductDetailsDestination.route}/{${ProductDetailsDestination.productId}}",
                        arguments = ProductDetailsDestination.arguments
                    ) { navBackStackEntry ->
                        val productId =
                            navBackStackEntry.arguments?.getString(ProductDetailsDestination.productId)
                        ProductDetailsScreen(
                            productId = productId,
                            navController = navController,
                        )
                    }
                }
            }
        }
    }
}