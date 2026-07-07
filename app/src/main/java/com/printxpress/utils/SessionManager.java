package com.printxpress.utils;

import android.content.Context;
import android.content.SharedPreferences;

public class SessionManager {
    private SharedPreferences prefs;
    private SharedPreferences.Editor editor;
    private Context context;
    
    private static final String PREF_NAME = "PrintXpressSession";
    private static final String IS_LOGIN = "IsLoggedIn";
    public static final String KEY_USER_ID = "userId";
    public static final String KEY_FULL_NAME = "fullName";
    
    public SessionManager(Context context) {
        this.context = context;
        prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        editor = prefs.edit();
    }
    
    public void createLoginSession(int userId, String fullName) {
        editor.putBoolean(IS_LOGIN, true);
        editor.putInt(KEY_USER_ID, userId);
        editor.putString(KEY_FULL_NAME, fullName);
        editor.commit();
    }
    
    public boolean isLoggedIn() {
        return prefs.getBoolean(IS_LOGIN, false);
    }
    
    public int getUserId() {
        return prefs.getInt(KEY_USER_ID, -1);
    }
    
    public String getFullName() {
        return prefs.getString(KEY_FULL_NAME, "");
    }
    
    public void updateFullName(String fullName) {
        editor.putString(KEY_FULL_NAME, fullName);
        editor.commit();
    }
    
    public void logoutUser() {
        editor.clear();
        editor.commit();
    }
}
