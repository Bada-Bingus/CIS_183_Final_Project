package com.example.cis_183_final_project;

import android.content.Context;
import android.content.SharedPreferences;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.lang.reflect.Type;
import java.util.ArrayList;

public class UserPersistence {

    private static final String PREFS_NAME = "user_prefs";
    private static final String USERS_KEY = "users_key";

    public static void saveUsers(Context context, ArrayList<User> users) {
        SharedPreferences prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = prefs.edit();
        Gson gson = new Gson();
        String json = gson.toJson(users);
        editor.putString(USERS_KEY, json);
        editor.apply();
    }

    public static ArrayList<User> loadUsers(Context context) {
        SharedPreferences prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        Gson gson = new Gson();
        String json = prefs.getString(USERS_KEY, null);
        Type type = new TypeToken<ArrayList<User>>() {}.getType();
        ArrayList<User> users = gson.fromJson(json, type);

        if (users == null) {
            users = new ArrayList<>();
        }

        return users;
    }
}
