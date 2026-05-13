package com.example.hallisante.ui

import android.net.Uri

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import coil.compose.AsyncImage

import com.google.firebase.firestore.FirebaseFirestore
import android.content.Intent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.hallisante.R
import com.example.hallisante.data.Product
import com.example.hallisante.ui.theme.Saffron
import com.example.hallisante.ui.theme.Terracotta
import androidx.compose.ui.graphics.Brush
import androidx.compose.foundation.layout.Arrangement

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProductGridScreen(
    viewModel: ProductViewModel,
    onProductClick: (Product) -> Unit
) {

    val categories = listOf(
        "All",
        "Handicraft",
        "Pottery",
        "Clothes",
        "Toys",
        "Vegetables",
        "Jewellery",
        "Home Decor",
        "Art",
        "Bags",
        "Furniture",
        "Flowers",
        "Organic Food",
        "Spices"
    )

    var selectedCategory by remember {
        mutableStateOf("All")
    }

    val products =
        if (selectedCategory == "All") {

            viewModel.filteredProducts

        } else {

            viewModel.filteredProducts.filter {

                it.category.equals(
                    selectedCategory,
                    ignoreCase = true
                )
            }
        }

    val searchQuery by viewModel.searchQuery

    Column(

        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF101827))
            .padding(top = 55.dp, start = 16.dp, end = 16.dp)
    ) {

        CenterAlignedTopAppBar(

            title = {

                Column(

                    horizontalAlignment = Alignment.CenterHorizontally,

                    verticalArrangement = Arrangement.Center,

                    modifier = Modifier.padding(bottom = 14.dp)
                ){

                    Text(

                        text = "Halli-Santhe",

                        color = Color.White,

                        fontSize = 35.sp,

                        fontWeight = FontWeight.Bold,

                        letterSpacing = 1.sp
                    )

                    Text(

                        text = "Supporting Local Artisans",

                        color = Color.White.copy(alpha = 0.8f),

                        fontSize = 12.sp
                    )
                }
            },

            colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                containerColor = Color(0xFFFF8F00)
            )
        )

        OutlinedTextField(
            value = searchQuery,
            onValueChange = { viewModel.onSearchQueryChange(it) },

            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),

            placeholder = {
                Text("Search products")
            },

            leadingIcon = {
                Icon(Icons.Default.Search, null)
            }
        )

        Row(
            modifier = Modifier
                .horizontalScroll(rememberScrollState())
                .padding(horizontal = 8.dp),

            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {

            categories.forEach { category ->

                FilterChip(
                    selected = selectedCategory == category,

                    onClick = {
                        selectedCategory = category
                    },

                    label = {
                        Text(category)
                    }
                )
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            contentPadding = PaddingValues(8.dp)
        ) {

            items(products) { product ->

                ProductCard(
                    product = product,
                    onClick = {
                        onProductClick(product)
                    },
                    viewModel = viewModel
                )
            }
        }
    }
}

@Composable
fun ProductCard(
    product: Product,
    onClick: () -> Unit,
    viewModel: ProductViewModel
) {

    var isFavorite by remember {
        mutableStateOf(false)
    }

    Card(

        modifier = Modifier
            .padding(10.dp)
            .fillMaxWidth()
            .clickable {
                onClick()
            },

        shape = RoundedCornerShape(24.dp),

        elevation = CardDefaults.cardElevation(
            defaultElevation = 8.dp
        ),

        colors = CardDefaults.cardColors(
            containerColor = Color(0xFF1E1E1E)
        )
    ) {

        Column {

            Box(

                modifier = Modifier
                    .fillMaxWidth()
                    .height(220.dp)
            ) {

                if (product.imageUri != null) {

                    AsyncImage(

                        model = product.imageUri,

                        contentDescription = product.name,

                        modifier = Modifier.fillMaxSize(),

                        contentScale = ContentScale.Crop
                    )

                } else {

                    Image(

                        painter = painterResource(
                            id = product.imageRes
                                ?: R.drawable.handicraft
                        ),

                        contentDescription = null,

                        modifier = Modifier.fillMaxSize(),

                        contentScale = ContentScale.Crop
                    )
                }

                IconButton(

                    onClick = {

                        isFavorite = !isFavorite

                        viewModel.toggleWishlist(product)
                    },

                    modifier = Modifier.align(Alignment.TopEnd)
                ) {

                    Icon(

                        Icons.Default.Favorite,

                        contentDescription = null,

                        tint =
                            if (isFavorite)
                                Color.Red
                            else
                                Color.White
                    )
                }
            }

            Column(

                modifier = Modifier.padding(14.dp)
            ) {

                Text(

                    text = product.name,

                    color = Color.White,

                    fontSize = 18.sp,

                    fontWeight = FontWeight.Bold,

                    maxLines = 1
                )

                Spacer(modifier = Modifier.height(6.dp))

                Text(

                    text = "₹${product.price}",

                    color = Color(0xFFFFB74D),

                    fontSize = 17.sp,

                    fontWeight = FontWeight.SemiBold
                )

                Spacer(modifier = Modifier.height(12.dp))

                Button(

                    onClick = {
                        viewModel.addToCart(product)
                    },

                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp),

                    shape = RoundedCornerShape(14.dp),

                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF7E57C2)
                    )

                ) {

                    Text(
                        text = "Add to Cart",
                        color = Color.White
                    )
                }
            }
        }
    }
}

@Composable
fun WishlistScreen(
    viewModel: ProductViewModel,
    onProductClick: (Product) -> Unit
) {

    val wishlist = viewModel.wishlist

    Text(

        text = "My Wishlist",

        color = Color.White,

        fontSize = 30.sp,

        fontWeight = FontWeight.Bold,

        modifier = Modifier.padding(
            top = 20.dp,
            start = 16.dp,
            bottom = 12.dp
        )
    )

    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        contentPadding = PaddingValues(
            top = 60.dp,
            start = 8.dp,
            end = 8.dp,
            bottom = 100.dp
        )
    ) {

        items(wishlist) { product ->

            ProductCard(
                product = product,
                onClick = {
                    onProductClick(product)
                },
                viewModel = viewModel
            )
        }
    }
}

@Composable
fun CartScreen(
    viewModel: ProductViewModel
) {

    val cart = viewModel.cart

    val total = viewModel.getTotalPrice()

    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text(

            text = "My Cart",

            fontSize = 30.sp,

            fontWeight = FontWeight.Bold,

            color = Color.White,

            modifier = Modifier.padding(
                top = 55.dp,
                start = 16.dp,
                bottom = 16.dp
            )
        )

        Spacer(modifier = Modifier.height(16.dp))

        LazyVerticalGrid(

            columns = GridCells.Fixed(2),

            contentPadding = PaddingValues(8.dp)
        ) {

            items(cart) { product ->

                Card(
                    modifier = Modifier.padding(8.dp)
                ) {

                    Column(
                        modifier = Modifier.padding(12.dp)
                    ) {

                        Image(
                            painter = painterResource(
                                id = product.imageRes ?: R.drawable.handicraft
                            ),

                            contentDescription = null,

                            modifier = Modifier
                                .fillMaxWidth()
                                .height(140.dp),

                            contentScale = ContentScale.Crop
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        Text(product.name)

                        Text(
                            "₹${product.price}",
                            color = Terracotta
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        Button(
                            onClick = {
                                viewModel.removeFromCart(product)
                            },

                            modifier = Modifier.fillMaxWidth()
                        ) {

                            Text("Remove")
                        }
                    }
                }
            }

            items(cart) { product ->

                Card(
                    modifier = Modifier.padding(8.dp)
                ) {

                    Column(
                        modifier = Modifier.padding(12.dp)
                    ) {

                        Image(
                            painter = painterResource(
                                id = product.imageRes ?: R.drawable.handicraft
                            ),

                            contentDescription = null,

                            modifier = Modifier
                                .fillMaxWidth()
                                .height(140.dp),

                            contentScale = ContentScale.Crop
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        Text(product.name)

                        Text(
                            "₹${product.price}",
                            color = Terracotta
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        Button(
                            onClick = {
                                viewModel.removeFromCart(product)
                            },

                            modifier = Modifier.fillMaxWidth()
                        ) {

                            Text("Remove")
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Total: ₹${total}",
            fontWeight = FontWeight.Bold,
            fontSize = 22.sp
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(

            onClick = {

                val message = buildString {

                    append("Hello, I want to order:\n\n")

                    cart.forEach {

                        append("${it.name} - ₹${it.price}\n")
                    }

                    append("\nTotal Amount: ₹${total}")
                }

                val intent = Intent(Intent.ACTION_VIEW)

                intent.data = Uri.parse(
                    "https://wa.me/9353144701?text=${Uri.encode(message)}"
                )

                context.startActivity(intent)
            },

            modifier = Modifier.fillMaxWidth(),

            colors = ButtonDefaults.buttonColors(
                containerColor = Saffron
            )
        ) {

            Text("Pay through WhatsApp")
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProductDetailScreen(
    product: Product,
    onBack: () -> Unit,
    viewModel: ProductViewModel
) {

    val context = LocalContext.current

    Scaffold(

        topBar = {

            TopAppBar(

                title = {
                    Text(product.name)
                },

                navigationIcon = {

                    IconButton(
                        onClick = onBack
                    ) {

                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                }
            )
        }

    ) { padding ->

        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .fillMaxSize()
        ) {

            Image(
                painter = painterResource(
                    id = product.imageRes ?: R.drawable.handicraft
                ),

                contentDescription = null,

                modifier = Modifier
                    .fillMaxWidth()
                    .height(320.dp)
                    .clip(RoundedCornerShape(16.dp)),

                contentScale = ContentScale.Crop
            )

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = product.name,
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "by ${product.artisanName}",
                fontSize = 16.sp,
                color = Saffron
            )

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = "₹${product.price}",
                fontSize = 24.sp,
                color = Terracotta,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = product.description,
                fontSize = 16.sp
            )

            Spacer(modifier = Modifier.height(24.dp))

            Button(

                onClick = {
                    viewModel.addToCart(product)
                },

                modifier = Modifier.fillMaxWidth(),

                colors = ButtonDefaults.buttonColors(
                    containerColor = Terracotta
                )

            ) {

                Text("Add to Cart")
            }

            Spacer(modifier = Modifier.height(12.dp))

            Button(
                onClick = {

                    val intent = Intent(Intent.ACTION_VIEW)

                    intent.data = Uri.parse(
                        "https://wa.me/9353144701?text=Hello, I am intrested in buying your product ${product.name}"
                    )

                    context.startActivity(intent)
                },

                modifier = Modifier.fillMaxWidth(),

                colors = ButtonDefaults.buttonColors(
                    containerColor = Saffron
                )

            ) {

                Text("Chat with Seller")
            }

            Spacer(modifier = Modifier.height(12.dp))

            Button(

                onClick = {

                    val intent = Intent(Intent.ACTION_DIAL)

                    intent.data = Uri.parse("tel:9731704697")

                    context.startActivity(intent)
                },

                modifier = Modifier.fillMaxWidth()

            ) {

                Text("Call Seller")
            }

            Spacer(modifier = Modifier.height(12.dp))

            OutlinedButton(

                onClick = {

                    val shareIntent = Intent(Intent.ACTION_SEND)

                    shareIntent.type = "text/plain"

                    shareIntent.putExtra(
                        Intent.EXTRA_TEXT,
                        "Check this product: ${product.name} for ₹${product.price}"
                    )

                    context.startActivity(
                        Intent.createChooser(
                            shareIntent,
                            "Share Product"
                        )
                    )
                },

                modifier = Modifier.fillMaxWidth()

            ) {

                Text("Share Product")
            }
        }
    }
}

@Composable
fun ArtisanUploadScreen(
    viewModel: ProductViewModel,
    onUploadSuccess: () -> Unit
) {
    var name by remember { mutableStateOf("") }
    var price by remember { mutableStateOf("") }
    var category by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }

    var imageUri: Uri? by remember {
        mutableStateOf(null)
    }
    val launcher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) {
        imageUri = it
    }

    val db = FirebaseFirestore.getInstance()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
    ) {
        Text(
            text = "Upload New Product",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold
        )

        OutlinedTextField(
            value = name,
            onValueChange = { name = it },
            label = { Text("Product Name") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = price,
            onValueChange = { price = it },
            label = { Text("Price") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = category,
            onValueChange = { category = it },
            label = { Text("Category") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = description,
            onValueChange = { description = it },
            label = { Text("Description") },
            modifier = Modifier.fillMaxWidth(),
            minLines = 3
        )

        Button(
            onClick = {
                launcher.launch("image/*")
            },
            modifier = Modifier.fillMaxWidth()
        ) {

            Text("Select Product Image")
        }

        Button(
            onClick = {
                if (name.isNotBlank() && price.isNotBlank()) {
                    viewModel.addProduct(

                        Product(
                            name = name,
                            price = price.toDoubleOrNull() ?: 0.0,
                            category = category,
                            imageUri = imageUri,
                            artisanName = "Local Seller",
                            description = description,
                            imageRes = R.drawable.handicraft
                        )
                    )
                    db.collection("products")
                        .add(
                            hashMapOf(
                                "name" to name,
                                "price" to price,
                                "category" to category,
                                "description" to description
                            )
                        )
                    onUploadSuccess()
                }
            },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(
                containerColor = Saffron
            )
        ) {
            Text("Upload Product")
        }
    }
}
