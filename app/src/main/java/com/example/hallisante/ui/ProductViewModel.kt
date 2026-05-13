package com.example.hallisante.ui

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import com.example.hallisante.R
import com.example.hallisante.data.Product

class ProductViewModel : ViewModel() {

    private val _products = mutableStateListOf<Product>()

    private val _wishlist = mutableStateListOf<Product>()

    private val _cart = mutableStateListOf<Product>()

    val wishlist: List<Product> = _wishlist

    val cart: List<Product> = _cart

    val products: List<Product> = _products

    private val _searchQuery = mutableStateOf("")

    val searchQuery: State<String> = _searchQuery

    fun onSearchQueryChange(query: String) {
        _searchQuery.value = query
    }

    val filteredProducts: List<Product>

        get() =

            if (_searchQuery.value.isEmpty()) {

                _products

            } else {

                _products.filter {

                    it.name.contains(
                        _searchQuery.value,
                        ignoreCase = true
                    )
                }
            }

    fun addProduct(product: Product) {

        _products.add(product)
    }

    fun deleteProduct(product: Product) {

        _products.remove(product)

        _wishlist.remove(product)

        _cart.remove(product)
    }

    fun toggleWishlist(product: Product) {

        if (_wishlist.contains(product)) {

            _wishlist.remove(product)

        } else {

            _wishlist.add(product)
        }
    }

    fun addToCart(product: Product) {

        _cart.add(product)
    }

    fun removeFromCart(product: Product) {

        _cart.remove(product)
    }

    fun getTotalPrice(): Double {

        return _cart.sumOf {
            it.price
        }
    }

    init {

        _products.add(

            Product(
                name = "Clay Pot",
                price = 350.0,
                category = "Pottery",
                artisanName = "Ramesh",
                description = "Traditional handmade clay pot",
                imageRes = R.drawable.pottery
            )
        )

        _products.add(

            Product(
                name = "Cotton Saree",
                price = 2500.0,
                category = "Clothes",
                artisanName = "Lakshmi",
                description = "Handwoven cotton saree",
                imageRes = R.drawable.clothes
            )
        )

        _products.add(

            Product(
                name = "Bamboo Basket",
                price = 450.0,
                category = "Handicraft",
                artisanName = "Shivu",
                description = "Eco-friendly handmade bamboo basket",
                imageRes = R.drawable.handicraft
            )
        )

        _products.add(

            Product(
                name = "Wooden Toy",
                price = 300.0,
                category = "Toys",
                artisanName = "Raju",
                description = "Traditional handmade toy",
                imageRes = R.drawable.toy
            )
        )

        _products.add(

            Product(
                name = "Silver Necklace",
                price = 1500.0,
                category = "Jewellery",
                artisanName = "Kavya",
                description = "Traditional silver jewellery",
                imageRes = R.drawable.jewellery
            )
        )

        _products.add(

            Product(
                name = "Flower Vase",
                price = 700.0,
                category = "Home Decor",
                artisanName = "Manju",
                description = "Decorative handmade vase",
                imageRes = R.drawable.vase
            )
        )

        _products.add(

            Product(
                name = "Wall Painting",
                price = 2200.0,
                category = "Art",
                artisanName = "Shivu",
                description = "Beautiful handmade painting",
                imageRes = R.drawable.art
            )
        )

        _products.add(

            Product(
                name = "Handmade Bag",
                price = 850.0,
                category = "Bags",
                artisanName = "Lakshmi",
                description = "Eco-friendly handmade bag",
                imageRes = R.drawable.bag
            )
        )

        _products.add(

            Product(
                name = "Rose Flowers",
                price = 250.0,
                category = "Flowers",
                artisanName = "Ravi",
                description = "Fresh flowers for decoration",
                imageRes = R.drawable.flowers
            )
        )

        _products.add(

            Product(
                name = "Organic Spices",
                price = 400.0,
                category = "Spices",
                artisanName = "Farmer Kumar",
                description = "Fresh organic village spices",
                imageRes = R.drawable.spices
            )
        )

        _products.add(

            Product(
                name = "flower pots",
                price = 400.0,
                category = "Home Decor",
                artisanName = "Kumar",
                description = "hand made flower pots",
                imageRes = R.drawable.vase
            )
        )

        _products.add(

            Product(
                name = "sindhanur rice",
                price = 400.0,
                category = "vegetables",
                artisanName = "Kumar",
                description = "land rice",
                imageRes = R.drawable.sindhanur_rice
            )
        )

        _products.add(

            Product(
                name = "earings and chains",
                price = 400.0,
                category = "jewellery",
                artisanName = "Kumar",
                description = "good jewellary items",
                imageRes = R.drawable.jewellery
            )
        )

        _products.add(

            Product(
                name = "stickers",
                price = 400.0,
                category = "Art",
                artisanName = "Kumar",
                description = "drawing arts to the homes",
                imageRes = R.drawable.art
            )
        )

        _products.add(

            Product(
                name = "bag",
                price = 400.0,
                category = "Bags",
                artisanName = "Kumar",
                description = "hand made bags",
                imageRes = R.drawable.handicraft
            )
        )

        _products.add(

            Product(
                name = "furnitures",
                price = 400.0,
                category = "furnitures",
                artisanName = "Kumar",
                description = "suitable furnitures for home",
                imageRes = R.drawable.furnitures
            )
        )

        _products.add(

            Product(
                name = "organic spicies",
                price = 400.0,
                category = "organic foo",
                artisanName = "Kumar",
                description = "helathy organic foods",
                imageRes = R.drawable.organic_food
            )
        )


        _products.add(
            Product(
                name = "Organic Turmeric Powder",
                price = 250.0,
                category = "Organic Food",
                artisanName = "Kumar",
                description = "Pure turmeric powder rich in antioxidants and boosts immunity.",
                imageRes = R.drawable.turmeric
            )
        )

        _products.add(
            Product(
                name = "Organic Red Chilli Powder",
                price = 300.0,
                category = "Organic Food",
                artisanName = "Kumar",
                description = "Naturally grown chilli powder with rich color and spicy flavor.",
                imageRes = R.drawable.red_chilli
            )
        )

        _products.add(
            Product(
                name = "Organic Garam Masala",
                price = 350.0,
                category = "Organic Food",
                artisanName = "Kumar",
                description = "Traditional homemade spice blend made from organic ingredients.",
                imageRes = R.drawable.garam_masala
            )
        )

        _products.add(
            Product(
                name = "Organic Coriander Powder",
                price = 200.0,
                category = "Organic Food",
                artisanName = "Kumar",
                description = "Fresh and aromatic coriander powder made from organic seeds.",
                imageRes = R.drawable.coriander
            )
        )

        _products.add(
            Product(
                name = "Organic Black Pepper",
                price = 280.0,
                category = "Organic Food",
                artisanName = "Kumar",
                description = "Freshly ground black pepper with strong aroma and natural taste.",
                imageRes = R.drawable.black_pepper
            )
        )

        _products.add(
            Product(
                name = "Organic Cumin Seeds",
                price = 220.0,
                category = "Organic Food",
                artisanName = "Kumar",
                description = "High-quality cumin seeds that enhance flavor and digestion.",
                imageRes = R.drawable.cumin
            )
        )

        _products.add(
            Product(
                name = "Organic Mustard Seeds",
                price = 180.0,
                category = "Organic Food",
                artisanName = "Kumar",
                description = "Natural mustard seeds perfect for cooking and seasoning.",
                imageRes = R.drawable.mustard
            )
        )

        _products.add(
            Product(
                name = "Organic Ginger Powder",
                price = 260.0,
                category = "Organic Food",
                artisanName = "Kumar",
                description = "Dry ginger powder with medicinal benefits and strong flavor.",
                imageRes = R.drawable.ginger
            )
        )

        _products.add(
            Product(
                name = "Organic Cardamom",
                price = 500.0,
                category = "Organic Food",
                artisanName = "Kumar",
                description = "Premium green cardamom with rich aroma and taste.",
                imageRes = R.drawable.cardamom
            )
        )

        _products.add(
            Product(
                name = "Organic Cloves",
                price = 450.0,
                category = "Organic Food",
                artisanName = "Kumar",
                description = "Strong and aromatic cloves used in traditional cooking.",
                imageRes = R.drawable.cloves
            )
        )

        _products.add(
            Product(
                name = "Organic Cinnamon",
                price = 300.0,
                category = "Organic Food",
                artisanName = "Kumar",
                description = "Natural cinnamon sticks with sweet aroma and flavor.",
                imageRes = R.drawable.cinnamon
            )
        )

        _products.add(
            Product(
                name = "Organic Fenugreek Seeds",
                price = 160.0,
                category = "Organic Food",
                artisanName = "Kumar",
                description = "Healthy fenugreek seeds beneficial for digestion and health.",
                imageRes = R.drawable.fenugreek
            )
        )

        _products.add(
            Product(
                name = "Organic Asafoetida",
                price = 350.0,
                category = "Organic Food",
                artisanName = "Kumar",
                description = "Pure hing with strong flavor used in Indian cooking.",
                imageRes = R.drawable.asafoetida
            )
        )

        _products.add(
            Product(
                name = "Organic Dry Mango Powder",
                price = 270.0,
                category = "Organic Food",
                artisanName = "Kumar",
                description = "Tangy amchur powder used to enhance taste of dishes.",
                imageRes = R.drawable.amchur
            )
        )

        _products.add(
            Product(
                name = "Handmade Clay Pot",
                price = 350.0,
                category = "Handicraft",
                artisanName = "Ramesh",
                description = "Traditional handmade clay pot perfect for cooking and decoration.",
                imageRes = R.drawable.clay_pot
            )
        )

        _products.add(
            Product(
                name = "Wooden Handcrafted Bowl",
                price = 450.0,
                category = "Handicraft",
                artisanName = "Ramesh",
                description = "Eco-friendly wooden bowl carved by skilled artisans.",
                imageRes = R.drawable.wooden_bowl
            )
        )

        _products.add(
            Product(
                name = "Bamboo Basket",
                price = 300.0,
                category = "Handicraft",
                artisanName = "Ramesh",
                description = "Strong and lightweight bamboo basket for daily use.",
                imageRes = R.drawable.bamboo_basket
            )
        )

        _products.add(
            Product(
                name = "Terracotta Diya Set",
                price = 200.0,
                category = "Handicraft",
                artisanName = "Ramesh",
                description = "Set of decorative terracotta diyas for festivals and home decor.",
                imageRes = R.drawable.terracotta_diya
            )
        )

        _products.add(
            Product(
                name = "Handwoven Cotton Bag",
                price = 250.0,
                category = "Handicraft",
                artisanName = "Ramesh",
                description = "Reusable eco-friendly cotton bag made by local artisans.",
                imageRes = R.drawable.cotton_bag
            )
        )

        _products.add(
            Product(
                name = "Wooden Carved Elephant",
                price = 600.0,
                category = "Handicraft",
                artisanName = "Ramesh",
                description = "Beautiful wooden elephant sculpture with intricate carvings.",
                imageRes = R.drawable.wooden_elephant
            )
        )


        _products.add(
            Product(
                name = "Palm Leaf Basket",
                price = 280.0,
                category = "Handicraft",
                artisanName = "Ramesh",
                description = "Eco-friendly basket made from dried palm leaves.",
                imageRes = R.drawable.palm_basket
            )
        )

        _products.add(
            Product(
                name = "Handmade Jute Rug",
                price = 700.0,
                category = "Handicraft",
                artisanName = "Ramesh",
                description = "Durable and stylish jute rug for home decor.",
                imageRes = R.drawable.jute_rug
            )
        )

        _products.add(
            Product(
                name = "Painted Clay Vase",
                price = 550.0,
                category = "Handicraft",
                artisanName = "Ramesh",
                description = "Colorful hand-painted clay vase for decoration.",
                imageRes = R.drawable.clay_vase
            )
        )

        _products.add(
            Product(
                name = "Traditional Clay Water Pot",
                price = 300.0,
                category = "Pottery",
                artisanName = "Lakshmi",
                description = "Natural clay pot used for storing drinking water, keeps water cool.",
                imageRes = R.drawable.water_pot
            )
        )

        _products.add(
            Product(
                name = "Handmade Cooking Pot",
                price = 450.0,
                category = "Pottery",
                artisanName = "Lakshmi",
                description = "Clay cooking pot ideal for traditional cooking with natural flavor.",
                imageRes = R.drawable.cooking_pot
            )
        )

        _products.add(
            Product(
                name = "Terracotta Flower Pot",
                price = 200.0,
                category = "Pottery",
                artisanName = "Lakshmi",
                description = "Eco-friendly flower pot perfect for indoor and outdoor plants.",
                imageRes = R.drawable.flower_pot
            )
        )

        _products.add(
            Product(
                name = "Clay Tea Cups Set",
                price = 250.0,
                category = "Pottery",
                artisanName = "Lakshmi",
                description = "Set of traditional kulhad cups for serving tea with earthy flavor.",
                imageRes = R.drawable.tea_cups
            )
        )

        _products.add(
            Product(
                name = "Decorative Clay Lamp",
                price = 180.0,
                category = "Pottery",
                artisanName = "Lakshmi",
                description = "Handcrafted clay lamp for home decoration and festivals.",
                imageRes = R.drawable.clay_lamp
            )
        )

        _products.add(
            Product(
                name = "Clay Storage Jar",
                price = 350.0,
                category = "Pottery",
                artisanName = "Lakshmi",
                description = "Durable clay jar used for storing grains and pickles.",
                imageRes = R.drawable.storage_jar
            )
        )

        _products.add(
            Product(
                name = "Handmade Clay Plates",
                price = 400.0,
                category = "Pottery",
                artisanName = "Lakshmi",
                description = "Eco-friendly clay plates suitable for serving traditional meals.",
                imageRes = R.drawable.clay_plate
            )
        )

        _products.add(
            Product(
                name = "Terracotta Wall Hanging",
                price = 500.0,
                category = "Pottery",
                artisanName = "Lakshmi",
                description = "Beautiful handcrafted wall decor made with terracotta art.",
                imageRes = R.drawable.wall_pottery
            )
        )



        _products.add(
            Product(
                name = "Mini Clay Idols",
                price = 350.0,
                category = "Pottery",
                artisanName = "Lakshmi",
                description = "Small handcrafted clay idols for home decor and pooja.",
                imageRes = R.drawable.clay_idols
            )
        )

        _products.add(
            Product(
                name = "Handloom Cotton Saree",
                price = 1200.0,
                category = "Clothes",
                artisanName = "Meena",
                description = "Traditional handloom cotton saree with natural dyes and soft fabric.",
                imageRes = R.drawable.cotton_saree
            )
        )

        _products.add(
            Product(
                name = "Khadi Kurta",
                price = 800.0,
                category = "Clothes",
                artisanName = "Meena",
                description = "Eco-friendly khadi kurta made from hand-spun fabric.",
                imageRes = R.drawable.kurta
            )
        )

        _products.add(
            Product(
                name = "Handwoven Shawl",
                price = 950.0,
                category = "Clothes",
                artisanName = "Meena",
                description = "Warm and soft handwoven shawl crafted by local artisans.",
                imageRes = R.drawable.shawl
            )
        )

        _products.add(
            Product(
                name = "Traditional Dhoti",
                price = 600.0,
                category = "Clothes",
                artisanName = "Meena",
                description = "Comfortable cotton dhoti suitable for traditional wear.",
                imageRes = R.drawable.dhoti
            )
        )

        _products.add(
            Product(
                name = "Handmade Silk Saree",
                price = 2500.0,
                category = "Clothes",
                artisanName = "Meena",
                description = "Elegant silk saree with handcrafted designs and rich texture.",
                imageRes = R.drawable.silk_saree
            )
        )

        _products.add(
            Product(
                name = "Cotton Dupatta",
                price = 350.0,
                category = "Clothes",
                artisanName = "Meena",
                description = "Lightweight cotton dupatta with traditional prints.",
                imageRes = R.drawable.dupatta
            )
        )

        _products.add(
            Product(
                name = "Handmade Wool Sweater",
                price = 1100.0,
                category = "Clothes",
                artisanName = "Meena",
                description = "Warm wool sweater knitted by hand for winter comfort.",
                imageRes = R.drawable.sweater
            )
        )

        _products.add(
            Product(
                name = "Cotton Shirt",
                price = 700.0,
                category = "Clothes",
                artisanName = "Meena",
                description = "Breathable cotton shirt perfect for daily wear.",
                imageRes = R.drawable.cotton_shirt
            )
        )

        _products.add(
            Product(
                name = "Handwoven Skirt",
                price = 850.0,
                category = "Clothes",
                artisanName = "Meena",
                description = "Colorful handwoven skirt with traditional patterns.",
                imageRes = R.drawable.skirt
            )
        )

        _products.add(
            Product(
                name = "Kids Traditional Dress",
                price = 500.0,
                category = "Clothes",
                artisanName = "Meena",
                description = "Comfortable and stylish traditional dress for kids.",
                imageRes = R.drawable.kids_dress
            )
        )

        _products.add(
            Product(
                name = "Wooden Toy Car",
                price = 250.0,
                category = "Toys",
                artisanName = "Ravi",
                description = "Handcrafted wooden toy car made from eco-friendly materials.",
                imageRes = R.drawable.toy_car
            )
        )

        _products.add(
            Product(
                name = "Handmade Cloth Doll",
                price = 300.0,
                category = "Toys",
                artisanName = "Ravi",
                description = "Soft cloth doll stitched by artisans, safe for kids.",
                imageRes = R.drawable.cloth_doll
            )
        )

        _products.add(
            Product(
                name = "Wooden Puzzle Set",
                price = 400.0,
                category = "Toys",
                artisanName = "Ravi",
                description = "Educational wooden puzzle that improves kids' thinking skills.",
                imageRes = R.drawable.puzzle
            )
        )

        _products.add(
            Product(
                name = "Spinning Top (Lattu)",
                price = 150.0,
                category = "Toys",
                artisanName = "Ravi",
                description = "Traditional spinning top toy made of wood.",
                imageRes = R.drawable.lattu
            )
        )

        _products.add(
            Product(
                name = "Handmade Wooden Train",
                price = 500.0,
                category = "Toys",
                artisanName = "Ravi",
                description = "Classic wooden train toy crafted with smooth finishing.",
                imageRes = R.drawable.toy_train
            )
        )

        _products.add(
            Product(
                name = "Bamboo Flute Toy",
                price = 180.0,
                category = "Toys",
                artisanName = "Ravi",
                description = "Simple bamboo flute that produces soft musical sound.",
                imageRes = R.drawable.flute
            )
        )

        _products.add(
            Product(
                name = "Clay Animal Toys",
                price = 220.0,
                category = "Toys",
                artisanName = "Ravi",
                description = "Set of small clay animal figures for kids play and learning.",
                imageRes = R.drawable.clay_animals
            )
        )

        _products.add(
            Product(
                name = "Handmade Kite",
                price = 120.0,
                category = "Toys",
                artisanName = "Ravi",
                description = "Colorful kite made with paper and bamboo sticks.",
                imageRes = R.drawable.kite
            )
        )

        _products.add(
            Product(
                name = "Wooden Building Blocks",
                price = 450.0,
                category = "Toys",
                artisanName = "Ravi",
                description = "Stacking wooden blocks to improve creativity and motor skills.",
                imageRes = R.drawable.blocks
            )
        )

        _products.add(
            Product(
                name = "Traditional Puppet Toy",
                price = 350.0,
                category = "Toys",
                artisanName = "Ravi",
                description = "Colorful puppet used in traditional storytelling.",
                imageRes = R.drawable.puppet
            )
        )

        _products.add(
            Product(
                name = "Fresh Tomatoes",
                price = 40.0,
                category = "Vegetables",
                artisanName = "Raju",
                description = "Farm fresh red tomatoes grown naturally without chemicals.",
                imageRes = R.drawable.tomato
            )
        )

        _products.add(
            Product(
                name = "Organic Carrots",
                price = 60.0,
                category = "Vegetables",
                artisanName = "Raju",
                description = "Fresh organic carrots rich in vitamins and nutrients.",
                imageRes = R.drawable.carrot
            )
        )

        _products.add(
            Product(
                name = "Green Cabbage",
                price = 35.0,
                category = "Vegetables",
                artisanName = "Raju",
                description = "Healthy green cabbage directly sourced from local farms.",
                imageRes = R.drawable.cabbage
            )
        )

        _products.add(
            Product(
                name = "Fresh Brinjal",
                price = 50.0,
                category = "Vegetables",
                artisanName = "Raju",
                description = "Naturally grown fresh brinjals perfect for cooking.",
                imageRes = R.drawable.brinjal
            )
        )

        _products.add(
            Product(
                name = "Organic Potatoes",
                price = 45.0,
                category = "Vegetables",
                artisanName = "Raju",
                description = "Fresh organic potatoes cultivated using eco-friendly methods.",
                imageRes = R.drawable.potato
            )
        )

        _products.add(
            Product(
                name = "Green Chillies",
                price = 30.0,
                category = "Vegetables",
                artisanName = "Raju",
                description = "Spicy green chillies freshly harvested from farms.",
                imageRes = R.drawable.green_chilli
            )
        )

        _products.add(
            Product(
                name = "Fresh Onion",
                price = 55.0,
                category = "Vegetables",
                artisanName = "Raju",
                description = "Premium quality onions with natural freshness.",
                imageRes = R.drawable.onion
            )
        )

        _products.add(
            Product(
                name = "Organic Spinach",
                price = 25.0,
                category = "Vegetables",
                artisanName = "Raju",
                description = "Fresh leafy spinach rich in iron and nutrients.",
                imageRes = R.drawable.spinach
            )
        )

        _products.add(
            Product(
                name = "Cauliflower",
                price = 40.0,
                category = "Vegetables",
                artisanName = "Raju",
                description = "Farm fresh cauliflower perfect for healthy cooking.",
                imageRes = R.drawable.cauliflower
            )
        )

        _products.add(
            Product(
                name = "Fresh Beans",
                price = 70.0,
                category = "Vegetables",
                artisanName = "Raju",
                description = "Tender green beans directly sourced from local farmers.",
                imageRes = R.drawable.beans
            )
        )

        _products.add(
            Product(
                name = "Traditional Gold Necklace",
                price = 2500.0,
                category = "Jewellery",
                artisanName = "Anjali",
                description = "Beautiful traditional necklace crafted with elegant design.",
                imageRes = R.drawable.gold_necklace
            )
        )

        _products.add(
            Product(
                name = "Silver Anklet",
                price = 850.0,
                category = "Jewellery",
                artisanName = "Anjali",
                description = "Handcrafted silver anklet with traditional patterns.",
                imageRes = R.drawable.anklet
            )
        )

        _products.add(
            Product(
                name = "Pearl Earrings",
                price = 600.0,
                category = "Jewellery",
                artisanName = "Anjali",
                description = "Elegant pearl earrings suitable for all occasions.",
                imageRes = R.drawable.pearl_earrings
            )
        )

        _products.add(
            Product(
                name = "Bangles Set",
                price = 1200.0,
                category = "Jewellery",
                artisanName = "Anjali",
                description = "Colorful handcrafted bangles with ethnic style.",
                imageRes = R.drawable.bangles
            )
        )

        _products.add(
            Product(
                name = "Temple Jewellery Set",
                price = 3500.0,
                category = "Jewellery",
                artisanName = "Anjali",
                description = "Traditional temple jewellery inspired by South Indian culture.",
                imageRes = R.drawable.temple_jewellery
            )
        )

        _products.add(
            Product(
                name = "Oxidized Jhumka",
                price = 450.0,
                category = "Jewellery",
                artisanName = "Anjali",
                description = "Stylish oxidized jhumka earrings with antique finish.",
                imageRes = R.drawable.jhumka
            )
        )

        _products.add(
            Product(
                name = "Wooden Wall Clock",
                price = 950.0,
                category = "Home Decor",
                artisanName = "Suresh",
                description = "Handcrafted wooden wall clock with traditional design.",
                imageRes = R.drawable.wall_clock
            )
        )


        _products.add(
            Product(
                name = "Clay Table Lamp",
                price = 1200.0,
                category = "Home Decor",
                artisanName = "Suresh",
                description = "Stylish clay lamp designed for warm home lighting.",
                imageRes = R.drawable.table_lamp
            )
        )

        _products.add(
            Product(
                name = "Bamboo Basket Decor",
                price = 450.0,
                category = "Home Decor",
                artisanName = "Suresh",
                description = "Eco-friendly bamboo basket for decoration and storage.",
                imageRes = R.drawable.bamboo_decor
            )
        )

        _products.add(
            Product(
                name = "Traditional Floor Mat",
                price = 850.0,
                category = "Home Decor",
                artisanName = "Suresh",
                description = "Handwoven floor mat with colorful traditional patterns.",
                imageRes = R.drawable.floor_mat
            )
        )

        _products.add(
            Product(
                name = "Traditional Village Painting",
                price = 1500.0,
                category = "Art",
                artisanName = "Raghav",
                description = "Hand-painted village scenery inspired by rural culture and traditions.",
                imageRes = R.drawable.village_painting
            )
        )

        _products.add(
            Product(
                name = "Madhubani Art Frame",
                price = 2200.0,
                category = "Art",
                artisanName = "Raghav",
                description = "Beautiful Madhubani artwork with vibrant traditional patterns.",
                imageRes = R.drawable.madhubani_art
            )
        )

        _products.add(
            Product(
                name = "Warli Art Painting",
                price = 1800.0,
                category = "Art",
                artisanName = "Raghav",
                description = "Traditional Warli tribal art showcasing cultural storytelling.",
                imageRes = R.drawable.warli_art
            )
        )

        _products.add(
            Product(
                name = "Handmade Canvas Painting",
                price = 2500.0,
                category = "Art",
                artisanName = "Raghav",
                description = "Colorful handmade canvas painting for modern home decoration.",
                imageRes = R.drawable.canvas_painting
            )
        )

        _products.add(
            Product(
                name = "Nature Landscape Art",
                price = 2000.0,
                category = "Art",
                artisanName = "Raghav",
                description = "Scenic landscape painting inspired by natural beauty and greenery.",
                imageRes = R.drawable.landscape_art
            )
        )

        _products.add(
            Product(
                name = "Traditional Folk Art",
                price = 1700.0,
                category = "Art",
                artisanName = "Raghav",
                description = "Folk art painting crafted with traditional colors and designs.",
                imageRes = R.drawable.folk_art
            )
        )

        _products.add(
            Product(
                name = "Handmade Jute Bag",
                price = 450.0,
                category = "Bags",
                artisanName = "Lakshmi",
                description = "Eco-friendly handmade jute bag suitable for shopping and daily use.",
                imageRes = R.drawable.jute_bag
            )
        )

        _products.add(
            Product(
                name = "Traditional Cloth Bag",
                price = 350.0,
                category = "Bags",
                artisanName = "Lakshmi",
                description = "Reusable cotton cloth bag with traditional handwoven design.",
                imageRes = R.drawable.cloth_bag
            )
        )

        _products.add(
            Product(
                name = "Bamboo Hand Bag",
                price = 900.0,
                category = "Bags",
                artisanName = "Lakshmi",
                description = "Stylish bamboo handbag crafted by local artisans.",
                imageRes = R.drawable.bamboo_bag
            )
        )

        _products.add(
            Product(
                name = "Embroidered Shoulder Bag",
                price = 750.0,
                category = "Bags",
                artisanName = "Lakshmi",
                description = "Beautiful shoulder bag with colorful embroidery work.",
                imageRes = R.drawable.shoulder_bag
            )
        )

        _products.add(
            Product(
                name = "Handwoven Travel Bag",
                price = 1200.0,
                category = "Bags",
                artisanName = "Lakshmi",
                description = "Durable handwoven travel bag with spacious storage.",
                imageRes = R.drawable.travel_bag
            )
        )

        _products.add(
            Product(
                name = "Traditional Potli Bag",
                price = 500.0,
                category = "Bags",
                artisanName = "Lakshmi",
                description = "Elegant potli bag designed for festivals and traditional wear.",
                imageRes = R.drawable.potli_bag
            )
        )
    }
}