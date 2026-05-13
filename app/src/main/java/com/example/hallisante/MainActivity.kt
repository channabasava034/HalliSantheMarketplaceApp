package com.example.hallisante

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddCircle
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.Icon
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteScaffold
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.hallisante.data.Product
import com.example.hallisante.ui.ArtisanUploadScreen
import com.example.hallisante.ui.MyListingsScreen
import com.example.hallisante.ui.ProductDetailScreen
import com.example.hallisante.ui.ProductGridScreen
import com.example.hallisante.ui.ProductViewModel
import com.example.hallisante.ui.ProfileScreen
import com.example.hallisante.ui.theme.HalliSanteTheme
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.ui.graphics.Color
import com.example.hallisante.ui.WishlistScreen
import com.example.hallisante.ui.CartScreen


class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {

            HalliSanteTheme {

                HalliSanteApp()
            }
        }
    }
}

@Composable
fun HalliSanteApp(
    viewModel: ProductViewModel = viewModel()
) {

    var currentDestination by rememberSaveable {
        mutableStateOf(AppDestinations.BROWSE)
    }

    var selectedProduct by remember {
        mutableStateOf<Product?>(null)
    }

    var showMyListings by remember {
        mutableStateOf(false)
    }

    if (selectedProduct != null) {

        ProductDetailScreen(

            product = selectedProduct!!,

            onBack = {
                selectedProduct = null
            },

            viewModel = viewModel
        )

    } else if (showMyListings) {

        MyListingsScreen(

            viewModel = viewModel,

            onBack = {
                showMyListings = false
            }
        )

    } else {

        NavigationSuiteScaffold(

            navigationSuiteItems = {

                AppDestinations.entries.forEach {

                    item(

                        icon = {

                            Icon(

                                imageVector = it.icon,

                                contentDescription = it.label,

                                tint =
                                    if (it == currentDestination)
                                        Color(0xFFFF9800)
                                    else
                                        Color.Gray
                            )
                        },

                        label = {

                            Text(

                                text = it.label,

                                color =
                                    if (it == currentDestination)
                                        Color(0xFFFF9800)
                                    else
                                        Color.Gray
                            )
                        },

                        selected = it == currentDestination,

                        onClick = {
                            currentDestination = it
                        }
                    )
                }
            }

        ) {

            Surface(

                modifier = Modifier.fillMaxSize(),

                color = MaterialTheme.colorScheme.background
            ) {

                when (currentDestination) {

                    AppDestinations.BROWSE -> {

                        ProductGridScreen(

                            viewModel = viewModel,

                            onProductClick = {
                                selectedProduct = it
                            }
                        )
                    }

                    AppDestinations.WISHLIST -> {

                        WishlistScreen(
                            viewModel = viewModel,
                            onProductClick = {
                                selectedProduct = it
                            }
                        )
                    }

                    AppDestinations.CART -> {

                        CartScreen(viewModel)
                    }

                    AppDestinations.UPLOAD -> {

                        ArtisanUploadScreen(

                            viewModel = viewModel,

                            onUploadSuccess = {
                                currentDestination =
                                    AppDestinations.BROWSE
                            }
                        )
                    }

                    AppDestinations.PROFILE -> {

                        ProfileScreen(

                            onMyListingsClick = {
                                showMyListings = true
                            },

                            onLogoutClick = {

                                currentDestination =
                                    AppDestinations.BROWSE
                            }
                        )
                    }
                }
            }
        }
    }
}

enum class AppDestinations(

    val label: String,

    val icon: ImageVector,
) {

    BROWSE(
        "Home",
        Icons.Default.Home
    ),

    WISHLIST(
        "Wishlist",
        Icons.Default.Favorite
    ),

    UPLOAD(
        "Sell",
        Icons.Default.AddCircle
    ),

    CART(
        "Cart",
        Icons.Default.ShoppingCart
    ),

    PROFILE(
        "Profile",
        Icons.Default.Person
    ),
}