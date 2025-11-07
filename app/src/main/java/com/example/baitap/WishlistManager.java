package com.example.baitap;

import android.content.Context;
import android.content.SharedPreferences;

import java.util.HashSet;
import java.util.Set;

public class WishlistManager {

    private static final String PREFS_NAME = "WishlistPrefs";
    private static final String WISHLIST_KEY = "wishlist_ids";
    private SharedPreferences sharedPreferences;

    public WishlistManager(Context context) {
        sharedPreferences = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
    }

    private Set<String> getMutableWishlist() {
        Set<String> immutableSet = sharedPreferences.getStringSet(WISHLIST_KEY, new HashSet<>());
        return new HashSet<>(immutableSet);
    }

    public void addToWishlist(Product product) {
        Set<String> wishlist = getMutableWishlist();
        wishlist.add(String.valueOf(product.getId()));
        saveWishlistIds(wishlist);
    }

    public void removeFromWishlist(Product product) {
        Set<String> wishlist = getMutableWishlist();
        wishlist.remove(String.valueOf(product.getId()));
        saveWishlistIds(wishlist);
    }

    public boolean isProductInWishlist(Product product) {
        Set<String> wishlist = getMutableWishlist();
        return wishlist.contains(String.valueOf(product.getId()));
    }

    public Set<String> getWishlistIds() {
        return getMutableWishlist();
    }

    private void saveWishlistIds(Set<String> wishlist) {
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putStringSet(WISHLIST_KEY, wishlist);
        editor.apply(); // THIS WAS THE MISSING PIECE
    }
}
