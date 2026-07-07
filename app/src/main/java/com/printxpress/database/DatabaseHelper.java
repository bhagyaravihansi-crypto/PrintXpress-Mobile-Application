package com.printxpress.database;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import com.printxpress.models.Address;
import com.printxpress.models.CartItem;
import com.printxpress.models.Category;
import com.printxpress.models.Notification;
import com.printxpress.models.Order;
import com.printxpress.models.Product;
import com.printxpress.models.User;
import com.printxpress.R;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class DatabaseHelper extends SQLiteOpenHelper {
    private static final String DATABASE_NAME = "PrintXpress.db";
    private static final int DATABASE_VERSION = 7;

    // Users
    private static final String TABLE_USERS = "Users";
    private static final String COL_USER_ID = "user_id";
    private static final String COL_FULL_NAME = "full_name";
    private static final String COL_EMAIL = "email";
    private static final String COL_PHONE = "phone";
    private static final String COL_PASSWORD = "password";

    // Categories
    private static final String TABLE_CATEGORIES = "Categories";
    private static final String COL_CATEGORY_ID = "category_id";
    private static final String COL_CATEGORY_NAME = "category_name";
    private static final String COL_CATEGORY_ICON = "icon_res";

    // Products
    private static final String TABLE_PRODUCTS = "Products";
    private static final String COL_PRODUCT_ID = "product_id";
    private static final String COL_PROD_CAT_ID = "category_id";
    private static final String COL_PRODUCT_NAME = "product_name";
    private static final String COL_DESCRIPTION = "description";
    private static final String COL_MATERIAL = "material";
    private static final String COL_SIZE = "size";
    private static final String COL_PRICE = "price";
    private static final String COL_IMAGE = "image";

    // Orders
    private static final String TABLE_ORDERS = "Orders";
    private static final String COL_ORDER_ID = "order_id";
    private static final String COL_ORD_USER_ID = "user_id";
    private static final String COL_ORD_PRODUCT_ID = "product_id";
    private static final String COL_QUANTITY = "quantity";
    private static final String COL_TOTAL_PRICE = "total_price";
    private static final String COL_STATUS = "status";
    private static final String COL_ADDRESS = "address";
    private static final String COL_DELIVERY_TYPE = "delivery_type";
    private static final String COL_ORDER_DATE = "order_date";
    private static final String COL_ORDER_ARTWORK = "artwork_uri";

    // Cart
    private static final String TABLE_CART = "Cart";
    private static final String COL_CART_ID = "cart_id";
    private static final String COL_CART_USER_ID = "user_id";
    private static final String COL_CART_PRODUCT_ID = "product_id";
    private static final String COL_CART_QTY = "quantity";
    private static final String COL_CART_CUSTOM_TEXT = "custom_text";
    private static final String COL_CART_INSTRUCTIONS = "special_instructions";
    private static final String COL_CART_ARTWORK = "artwork_uri";

    // Addresses
    private static final String TABLE_ADDRESSES = "Addresses";
    private static final String COL_ADDR_ID = "address_id";
    private static final String COL_ADDR_USER_ID = "user_id";
    private static final String COL_ADDR_TEXT = "address";

    // Notifications
    private static final String TABLE_NOTIFICATIONS = "Notifications";
    private static final String COL_NOTIF_ID = "notification_id";
    private static final String COL_NOTIF_USER_ID = "user_id";
    private static final String COL_TITLE = "title";
    private static final String COL_MESSAGE = "message";
    private static final String COL_DATE = "date";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String createUsers = "CREATE TABLE " + TABLE_USERS + " (" +
                COL_USER_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_FULL_NAME + " TEXT, " +
                COL_EMAIL + " TEXT UNIQUE, " +
                COL_PHONE + " TEXT UNIQUE, " +
                COL_PASSWORD + " TEXT)";

        String createCategories = "CREATE TABLE " + TABLE_CATEGORIES + " (" +
                COL_CATEGORY_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_CATEGORY_NAME + " TEXT, " +
                COL_CATEGORY_ICON + " INTEGER)";

        String createProducts = "CREATE TABLE " + TABLE_PRODUCTS + " (" +
                COL_PRODUCT_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_PROD_CAT_ID + " INTEGER, " +
                COL_PRODUCT_NAME + " TEXT, " +
                COL_DESCRIPTION + " TEXT, " +
                COL_MATERIAL + " TEXT, " +
                COL_SIZE + " TEXT, " +
                COL_PRICE + " REAL, " +
                COL_IMAGE + " INTEGER)";

        String createOrders = "CREATE TABLE " + TABLE_ORDERS + " (" +
                COL_ORDER_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_ORD_USER_ID + " INTEGER, " +
                COL_ORD_PRODUCT_ID + " INTEGER, " +
                COL_QUANTITY + " INTEGER, " +
                COL_TOTAL_PRICE + " REAL, " +
                COL_STATUS + " TEXT, " +
                COL_ADDRESS + " TEXT, " +
                COL_DELIVERY_TYPE + " TEXT, " +
                COL_ORDER_DATE + " TEXT, " +
                COL_ORDER_ARTWORK + " TEXT)";

        String createCart = "CREATE TABLE " + TABLE_CART + " (" +
                COL_CART_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_CART_USER_ID + " INTEGER, " +
                COL_CART_PRODUCT_ID + " INTEGER, " +
                COL_CART_QTY + " INTEGER, " +
                COL_CART_CUSTOM_TEXT + " TEXT, " +
                COL_CART_INSTRUCTIONS + " TEXT, " +
                COL_CART_ARTWORK + " TEXT)";

        String createAddresses = "CREATE TABLE " + TABLE_ADDRESSES + " (" +
                COL_ADDR_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_ADDR_USER_ID + " INTEGER, " +
                COL_ADDR_TEXT + " TEXT)";

        String createNotifications = "CREATE TABLE " + TABLE_NOTIFICATIONS + " (" +
                COL_NOTIF_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_NOTIF_USER_ID + " INTEGER, " +
                COL_TITLE + " TEXT, " +
                COL_MESSAGE + " TEXT, " +
                COL_DATE + " TEXT)";

        db.execSQL(createUsers);
        db.execSQL(createCategories);
        db.execSQL(createProducts);
        db.execSQL(createOrders);
        db.execSQL(createCart);
        db.execSQL(createAddresses);
        db.execSQL(createNotifications);

        insertDummyData(db);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_USERS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_CATEGORIES);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_PRODUCTS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_ORDERS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_CART);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_ADDRESSES);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_NOTIFICATIONS);
        onCreate(db);
    }

    private void insertDummyData(SQLiteDatabase db) {
        // Dummy Categories
        ContentValues[] categories = {
                createCategoryValue("Business Cards", R.drawable.img_business_card),
                createCategoryValue("Flyers", R.drawable.img_flyer),
                createCategoryValue("Posters", R.drawable.img_poster_printed),
                createCategoryValue("Banners", R.drawable.img_banner),
                createCategoryValue("Stickers", R.drawable.img_sticker_printed),
                createCategoryValue("T-Shirts", R.drawable.img_tshirt_printed),
                createCategoryValue("Mugs", R.drawable.img_mug_printed)
        };
        for (ContentValues val : categories) db.insert(TABLE_CATEGORIES, null, val);

        // Dummy Products
        ContentValues[] products = {
                // Category 1: Business Cards
                createProductValue(1, "Premium Business Card", "Matte finish double sided", "Cardstock", "3.5x2", 15.00, R.drawable.img_bc_premium),
                createProductValue(1, "Glossy Business Card", "Glossy front side only", "Cardstock", "3.5x2", 10.00, R.drawable.img_bc_glossy),
                createProductValue(1, "Textured Business Card", "Premium textured feel", "Textured Paper", "3.5x2", 18.00, R.drawable.img_bc_textured),
                createProductValue(1, "Minimalist Card", "Simple clean design", "Matte Cardstock", "3.5x2", 12.00, R.drawable.img_bc_minimalist),
                createProductValue(1, "Gold Foil Card", "Luxury gold foil accents", "Premium Cardstock", "3.5x2", 25.00, R.drawable.img_bc_gold),

                // Category 2: Flyers
                createProductValue(2, "A4 Color Flyer", "Full color promotional flyer", "Glossy Paper", "A4", 25.00, R.drawable.img_flyer_a4),
                createProductValue(2, "A5 Event Flyer", "Compact event flyer", "Matte Paper", "A5", 15.00, R.drawable.img_flyer_event),
                createProductValue(2, "Folded Brochure", "Tri-fold promotional brochure", "Glossy Paper", "A4", 30.00, R.drawable.img_flyer_folded),
                createProductValue(2, "Club Flyer", "Thick card club flyer", "Cardstock", "4x6", 20.00, R.drawable.img_flyer_club),
                createProductValue(2, "Corporate Flyer", "Professional business flyer", "Premium Paper", "A4", 28.00, R.drawable.img_flyer_corporate),

                // Category 3: Posters
                createProductValue(3, "Event Poster", "High quality event poster", "Photo Paper", "A3", 50.00, R.drawable.img_poster_event),
                createProductValue(3, "Movie Poster", "Glossy movie style print", "Glossy Paper", "24x36", 80.00, R.drawable.img_poster_movie),
                createProductValue(3, "Art Print", "Matte fine art print", "Matte Paper", "18x24", 60.00, R.drawable.img_poster_art),
                createProductValue(3, "Advertising Poster", "Large promotional poster", "Standard Paper", "A2", 40.00, R.drawable.img_poster_ad),
                createProductValue(3, "Custom Wall Poster", "Your custom design", "Photo Paper", "Custom", 55.00, R.drawable.img_poster_custom),

                // Category 4: Banners
                createProductValue(4, "Vinyl Banner", "Durable outdoor banner", "Vinyl", "6x3 ft", 150.00, R.drawable.img_banner_vinyl),
                createProductValue(4, "Mesh Banner", "Wind resistant outdoor banner", "Mesh Vinyl", "8x4 ft", 200.00, R.drawable.img_banner_mesh),
                createProductValue(4, "Roll-up Banner", "Indoor standee banner", "Fabric", "2x6 ft", 120.00, R.drawable.img_banner_rollup),
                createProductValue(4, "Backdrop Banner", "Event photo backdrop", "Vinyl", "10x8 ft", 300.00, R.drawable.img_banner_backdrop),
                createProductValue(4, "Fabric Banner", "High quality indoor banner", "Polyester Fabric", "5x3 ft", 140.00, R.drawable.img_banner_fabric),

                // Category 5: Stickers
                createProductValue(5, "Custom Die-Cut Stickers", "Waterproof vinyl stickers", "Vinyl", "3x3 in", 5.00, R.drawable.img_sticker_diecut),
                createProductValue(5, "Logo Stickers", "Round logo stickers", "Paper", "2x2 in", 3.00, R.drawable.img_sticker_logo),
                createProductValue(5, "Bumper Stickers", "Durable car stickers", "Vinyl", "10x3 in", 8.00, R.drawable.img_sticker_bumper),
                createProductValue(5, "Clear Stickers", "Transparent background", "Clear Vinyl", "Custom", 6.00, R.drawable.img_sticker_clear),
                createProductValue(5, "Holographic Stickers", "Shiny holographic effect", "Holographic Vinyl", "3x3 in", 10.00, R.drawable.img_sticker_holographic),

                // Category 6: T-Shirts
                createProductValue(6, "Custom Printed T-Shirt", "100% Cotton, front print", "Cotton", "M/L/XL", 35.00, R.drawable.img_tshirt_custom),
                createProductValue(6, "Polo Shirt with Logo", "Embroidered/Printed logo", "Cotton Blend", "S/M/L/XL", 45.00, R.drawable.img_tshirt_polo),
                createProductValue(6, "V-Neck Graphic Tee", "Stylish V-neck design", "Cotton", "M/L", 38.00, R.drawable.img_tshirt_vneck),
                createProductValue(6, "Sports Jersey", "Dry-fit activewear print", "Polyester", "M/L/XL", 40.00, R.drawable.img_tshirt_sports),
                createProductValue(6, "Long Sleeve Print", "Full color long sleeve", "Cotton", "L/XL", 42.00, R.drawable.img_tshirt_longsleeve),

                // Category 7: Mugs
                createProductValue(7, "Personalized Mug", "Ceramic coffee mug 11oz", "Ceramic", "11oz", 20.00, R.drawable.img_mug_personalized),
                createProductValue(7, "Magic Color Changing Mug", "Reveals design when hot", "Ceramic", "11oz", 30.00, R.drawable.img_mug_magic),
                createProductValue(7, "Large 15oz Mug", "Extra large coffee mug", "Ceramic", "15oz", 25.00, R.drawable.img_mug_large),
                createProductValue(7, "Travel Mug", "Insulated metal print", "Stainless Steel", "14oz", 35.00, R.drawable.img_mug_travel),
                createProductValue(7, "Two-Tone Mug", "Colored inside and handle", "Ceramic", "11oz", 22.00, R.drawable.img_mug_twotone)
        };
        for (ContentValues val : products) db.insert(TABLE_PRODUCTS, null, val);
    }

    private ContentValues createCategoryValue(String name, int icon) {
        ContentValues val = new ContentValues();
        val.put(COL_CATEGORY_NAME, name);
        val.put(COL_CATEGORY_ICON, icon);
        return val;
    }

    private ContentValues createProductValue(int catId, String name, String desc, String mat, String size, double price, int img) {
        ContentValues val = new ContentValues();
        val.put(COL_PROD_CAT_ID, catId);
        val.put(COL_PRODUCT_NAME, name);
        val.put(COL_DESCRIPTION, desc);
        val.put(COL_MATERIAL, mat);
        val.put(COL_SIZE, size);
        val.put(COL_PRICE, price);
        val.put(COL_IMAGE, img);
        return val;
    }

    // --- User CRUD ---
    public long registerUser(User user) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues val = new ContentValues();
        val.put(COL_FULL_NAME, user.getFullName());
        val.put(COL_EMAIL, user.getEmail());
        val.put(COL_PHONE, user.getPhone());
        val.put(COL_PASSWORD, user.getPassword());
        return db.insert(TABLE_USERS, null, val);
    }

    public User loginUser(String identifier, String password) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_USERS, null, "(" + COL_EMAIL + "=? OR " + COL_PHONE + "=?) AND " + COL_PASSWORD + "=?", new String[]{identifier, identifier, password}, null, null, null);
        if (cursor != null && cursor.moveToFirst()) {
            @SuppressLint("Range") User user = new User(
                    cursor.getInt(cursor.getColumnIndex(COL_USER_ID)),
                    cursor.getString(cursor.getColumnIndex(COL_FULL_NAME)),
                    cursor.getString(cursor.getColumnIndex(COL_EMAIL)),
                    cursor.getString(cursor.getColumnIndex(COL_PHONE)),
                    cursor.getString(cursor.getColumnIndex(COL_PASSWORD))
            );
            cursor.close();
            return user;
        }
        if(cursor != null) cursor.close();
        return null;
    }

    public User getUserById(int userId) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_USERS, null, COL_USER_ID + "=?", new String[]{String.valueOf(userId)}, null, null, null);
        if (cursor != null && cursor.moveToFirst()) {
            @SuppressLint("Range") User user = new User(
                    cursor.getInt(cursor.getColumnIndex(COL_USER_ID)),
                    cursor.getString(cursor.getColumnIndex(COL_FULL_NAME)),
                    cursor.getString(cursor.getColumnIndex(COL_EMAIL)),
                    cursor.getString(cursor.getColumnIndex(COL_PHONE)),
                    cursor.getString(cursor.getColumnIndex(COL_PASSWORD))
            );
            cursor.close();
            return user;
        }
        if(cursor != null) cursor.close();
        return null;
    }

    public boolean checkEmailExists(String email) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_USERS, null, COL_EMAIL + "=?", new String[]{email}, null, null, null);
        boolean exists = (cursor.getCount() > 0);
        cursor.close();
        return exists;
    }

    // --- Categories & Products ---
    public List<Category> getAllCategories() {
        List<Category> list = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_CATEGORIES, null, null, null, null, null, null);
        if (cursor.moveToFirst()) {
            do {
                @SuppressLint("Range") Category c = new Category(
                        cursor.getInt(cursor.getColumnIndex(COL_CATEGORY_ID)),
                        cursor.getString(cursor.getColumnIndex(COL_CATEGORY_NAME)),
                        cursor.getInt(cursor.getColumnIndex(COL_CATEGORY_ICON))
                );
                list.add(c);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return list;
    }

    public List<Product> getProductsByCategory(int categoryId) {
        List<Product> list = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_PRODUCTS, null, COL_PROD_CAT_ID + "=?", new String[]{String.valueOf(categoryId)}, null, null, null);
        if (cursor.moveToFirst()) {
            do {
                @SuppressLint("Range") Product p = new Product(
                        cursor.getInt(cursor.getColumnIndex(COL_PRODUCT_ID)),
                        cursor.getInt(cursor.getColumnIndex(COL_PROD_CAT_ID)),
                        cursor.getString(cursor.getColumnIndex(COL_PRODUCT_NAME)),
                        cursor.getString(cursor.getColumnIndex(COL_DESCRIPTION)),
                        cursor.getString(cursor.getColumnIndex(COL_MATERIAL)),
                        cursor.getString(cursor.getColumnIndex(COL_SIZE)),
                        cursor.getDouble(cursor.getColumnIndex(COL_PRICE)),
                        cursor.getInt(cursor.getColumnIndex(COL_IMAGE))
                );
                list.add(p);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return list;
    }

    public List<Product> searchProducts(String query) {
        List<Product> list = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_PRODUCTS, null, COL_PRODUCT_NAME + " LIKE ? OR " + COL_DESCRIPTION + " LIKE ?", new String[]{"%" + query + "%", "%" + query + "%"}, null, null, null);
        if (cursor.moveToFirst()) {
            do {
                @SuppressLint("Range") Product p = new Product(
                        cursor.getInt(cursor.getColumnIndex(COL_PRODUCT_ID)),
                        cursor.getInt(cursor.getColumnIndex(COL_PROD_CAT_ID)),
                        cursor.getString(cursor.getColumnIndex(COL_PRODUCT_NAME)),
                        cursor.getString(cursor.getColumnIndex(COL_DESCRIPTION)),
                        cursor.getString(cursor.getColumnIndex(COL_MATERIAL)),
                        cursor.getString(cursor.getColumnIndex(COL_SIZE)),
                        cursor.getDouble(cursor.getColumnIndex(COL_PRICE)),
                        cursor.getInt(cursor.getColumnIndex(COL_IMAGE))
                );
                list.add(p);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return list;
    }

    public List<Product> getFeaturedProducts() {
        List<Product> list = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_PRODUCTS, null, null, null, null, null, "RANDOM()", "4");
        if (cursor.moveToFirst()) {
            do {
                @SuppressLint("Range") Product p = new Product(
                        cursor.getInt(cursor.getColumnIndex(COL_PRODUCT_ID)),
                        cursor.getInt(cursor.getColumnIndex(COL_PROD_CAT_ID)),
                        cursor.getString(cursor.getColumnIndex(COL_PRODUCT_NAME)),
                        cursor.getString(cursor.getColumnIndex(COL_DESCRIPTION)),
                        cursor.getString(cursor.getColumnIndex(COL_MATERIAL)),
                        cursor.getString(cursor.getColumnIndex(COL_SIZE)),
                        cursor.getDouble(cursor.getColumnIndex(COL_PRICE)),
                        cursor.getInt(cursor.getColumnIndex(COL_IMAGE))
                );
                list.add(p);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return list;
    }

    public Product getProductById(int productId) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_PRODUCTS, null, COL_PRODUCT_ID + "=?", new String[]{String.valueOf(productId)}, null, null, null);
        if (cursor != null && cursor.moveToFirst()) {
            @SuppressLint("Range") Product p = new Product(
                    cursor.getInt(cursor.getColumnIndex(COL_PRODUCT_ID)),
                    cursor.getInt(cursor.getColumnIndex(COL_PROD_CAT_ID)),
                    cursor.getString(cursor.getColumnIndex(COL_PRODUCT_NAME)),
                    cursor.getString(cursor.getColumnIndex(COL_DESCRIPTION)),
                    cursor.getString(cursor.getColumnIndex(COL_MATERIAL)),
                    cursor.getString(cursor.getColumnIndex(COL_SIZE)),
                    cursor.getDouble(cursor.getColumnIndex(COL_PRICE)),
                    cursor.getInt(cursor.getColumnIndex(COL_IMAGE))
            );
            cursor.close();
            return p;
        }
        if(cursor != null) cursor.close();
        return null;
    }

    // --- Cart CRUD ---
    public long addToCart(CartItem item) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues val = new ContentValues();
        val.put(COL_CART_USER_ID, item.getUserId());
        val.put(COL_CART_PRODUCT_ID, item.getProductId());
        val.put(COL_CART_QTY, item.getQuantity());
        val.put(COL_CART_CUSTOM_TEXT, item.getCustomText());
        val.put(COL_CART_INSTRUCTIONS, item.getSpecialInstructions());
        val.put(COL_CART_ARTWORK, item.getArtworkUri());
        return db.insert(TABLE_CART, null, val);
    }

    public List<CartItem> getCartItems(int userId) {
        List<CartItem> list = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_CART, null, COL_CART_USER_ID + "=?", new String[]{String.valueOf(userId)}, null, null, null);
        if (cursor.moveToFirst()) {
            do {
                @SuppressLint("Range") CartItem item = new CartItem(
                        cursor.getInt(cursor.getColumnIndex(COL_CART_ID)),
                        cursor.getInt(cursor.getColumnIndex(COL_CART_USER_ID)),
                        cursor.getInt(cursor.getColumnIndex(COL_CART_PRODUCT_ID)),
                        cursor.getInt(cursor.getColumnIndex(COL_CART_QTY)),
                        cursor.getString(cursor.getColumnIndex(COL_CART_CUSTOM_TEXT)),
                        cursor.getString(cursor.getColumnIndex(COL_CART_INSTRUCTIONS)),
                        cursor.getString(cursor.getColumnIndex(COL_CART_ARTWORK))
                );
                item.setProduct(getProductById(item.getProductId()));
                list.add(item);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return list;
    }

    public void removeCartItem(int cartId) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(TABLE_CART, COL_CART_ID + "=?", new String[]{String.valueOf(cartId)});
    }
    
    public void clearCart(int userId) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(TABLE_CART, COL_CART_USER_ID + "=?", new String[]{String.valueOf(userId)});
    }

    // --- Orders CRUD ---
    public void placeOrder(int userId, String address, String deliveryType) {
        List<CartItem> cartItems = getCartItems(userId);
        SQLiteDatabase db = this.getWritableDatabase();
        String date = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault()).format(new Date());

        for (CartItem item : cartItems) {
            double total = item.getQuantity() * item.getProduct().getPrice();
            ContentValues val = new ContentValues();
            val.put(COL_ORD_USER_ID, userId);
            val.put(COL_ORD_PRODUCT_ID, item.getProductId());
            val.put(COL_QUANTITY, item.getQuantity());
            val.put(COL_TOTAL_PRICE, total);
            val.put(COL_STATUS, "Pending");
            val.put(COL_ADDRESS, address);
            val.put(COL_DELIVERY_TYPE, deliveryType);
            val.put(COL_ORDER_DATE, date);
            val.put(COL_ORDER_ARTWORK, item.getArtworkUri());
            db.insert(TABLE_ORDERS, null, val);
        }
        clearCart(userId);
        addNotification(userId, "Order Confirmation", "Thank you! Your order has been placed successfully and is being processed.");
    }

    public List<Order> getOrdersByUser(int userId) {
        List<Order> list = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_ORDERS, null, COL_ORD_USER_ID + "=?", new String[]{String.valueOf(userId)}, null, null, COL_ORDER_ID + " DESC");
        if (cursor.moveToFirst()) {
            do {
                @SuppressLint("Range") Order o = new Order(
                        cursor.getInt(cursor.getColumnIndex(COL_ORDER_ID)),
                        cursor.getInt(cursor.getColumnIndex(COL_ORD_USER_ID)),
                        cursor.getInt(cursor.getColumnIndex(COL_ORD_PRODUCT_ID)),
                        cursor.getInt(cursor.getColumnIndex(COL_QUANTITY)),
                        cursor.getDouble(cursor.getColumnIndex(COL_TOTAL_PRICE)),
                        cursor.getString(cursor.getColumnIndex(COL_STATUS)),
                        cursor.getString(cursor.getColumnIndex(COL_ADDRESS)),
                        cursor.getString(cursor.getColumnIndex(COL_DELIVERY_TYPE)),
                        cursor.getString(cursor.getColumnIndex(COL_ORDER_DATE)),
                        cursor.getString(cursor.getColumnIndex(COL_ORDER_ARTWORK))
                );
                list.add(o);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return list;
    }

    public void updateOrderStatus(int orderId, String status) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues val = new ContentValues();
        val.put(COL_STATUS, status);
        db.update(TABLE_ORDERS, val, COL_ORDER_ID + "=?", new String[]{String.valueOf(orderId)});
        
        // Fetch userId for this order to send notification
        Cursor cursor = db.query(TABLE_ORDERS, new String[]{COL_ORD_USER_ID}, COL_ORDER_ID + "=?", new String[]{String.valueOf(orderId)}, null, null, null);
        if (cursor != null && cursor.moveToFirst()) {
            @SuppressLint("Range") int userId = cursor.getInt(cursor.getColumnIndex(COL_ORD_USER_ID));
            cursor.close();
            
            if ("Completed".equalsIgnoreCase(status) || "Delivered".equalsIgnoreCase(status)) {
                addNotification(userId, "Order Completion", "Your order #" + orderId + " has been completed and delivered!");
            } else if ("Cancelled".equalsIgnoreCase(status)) {
                addNotification(userId, "Order Cancelled", "Your order #" + orderId + " was cancelled.");
            }
        } else if (cursor != null) {
            cursor.close();
        }
    }

    // --- Notifications CRUD ---
    public void addNotification(int userId, String title, String message) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues val = new ContentValues();
        val.put(COL_NOTIF_USER_ID, userId);
        val.put(COL_TITLE, title);
        val.put(COL_MESSAGE, message);
        val.put(COL_DATE, new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault()).format(new Date()));
        db.insert(TABLE_NOTIFICATIONS, null, val);
    }

    public List<Notification> getNotifications(int userId) {
        ensurePromotionsExist(userId);
        
        List<Notification> list = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_NOTIFICATIONS, null, COL_NOTIF_USER_ID + "=?", new String[]{String.valueOf(userId)}, null, null, COL_NOTIF_ID + " DESC");
        if (cursor.moveToFirst()) {
            do {
                @SuppressLint("Range") Notification n = new Notification(
                        cursor.getInt(cursor.getColumnIndex(COL_NOTIF_ID)),
                        cursor.getInt(cursor.getColumnIndex(COL_NOTIF_USER_ID)),
                        cursor.getString(cursor.getColumnIndex(COL_TITLE)),
                        cursor.getString(cursor.getColumnIndex(COL_MESSAGE)),
                        cursor.getString(cursor.getColumnIndex(COL_DATE))
                );
                list.add(n);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return list;
    }

    private void ensurePromotionsExist(int userId) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_NOTIFICATIONS, null, COL_NOTIF_USER_ID + "=? AND " + COL_TITLE + " LIKE ?", new String[]{String.valueOf(userId), "%Offer%"}, null, null, null);
        boolean hasPromotions = (cursor != null && cursor.getCount() > 0);
        if (cursor != null) cursor.close();
        
        if (!hasPromotions) {
            addNotification(userId, "Seasonal Offer!", "Get 20% off on all bulk orders (100+ items). Limited time only!");
            addNotification(userId, "Festive Promotion", "Check out our new festive design templates and enjoy special discounts this season.");
        }
    }

    // --- User Profile & Address ---
    public void updateUserProfile(int userId, String name, String phone) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues val = new ContentValues();
        val.put(COL_FULL_NAME, name);
        val.put(COL_PHONE, phone);
        db.update(TABLE_USERS, val, COL_USER_ID + "=?", new String[]{String.valueOf(userId)});
    }

    public void changePassword(int userId, String newPassword) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues val = new ContentValues();
        val.put(COL_PASSWORD, newPassword);
        db.update(TABLE_USERS, val, COL_USER_ID + "=?", new String[]{String.valueOf(userId)});
    }

    public void addAddress(int userId, String address) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues val = new ContentValues();
        val.put(COL_ADDR_USER_ID, userId);
        val.put(COL_ADDR_TEXT, address);
        db.insert(TABLE_ADDRESSES, null, val);
    }

    public List<Address> getAddresses(int userId) {
        List<Address> list = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_ADDRESSES, null, COL_ADDR_USER_ID + "=?", new String[]{String.valueOf(userId)}, null, null, null);
        if (cursor.moveToFirst()) {
            do {
                @SuppressLint("Range") Address a = new Address(
                        cursor.getInt(cursor.getColumnIndex(COL_ADDR_ID)),
                        cursor.getInt(cursor.getColumnIndex(COL_ADDR_USER_ID)),
                        cursor.getString(cursor.getColumnIndex(COL_ADDR_TEXT))
                );
                list.add(a);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return list;
    }
}
