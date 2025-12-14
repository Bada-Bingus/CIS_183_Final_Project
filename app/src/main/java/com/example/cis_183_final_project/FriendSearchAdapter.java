package com.example.cis_183_final_project;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.util.ArrayList;

public class FriendSearchAdapter extends ArrayAdapter<User> {

    public FriendSearchAdapter(Context context, ArrayList<User> users) {
        super(context, 0, users);
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        View listItemView = convertView;
        if (listItemView == null) {
            listItemView = LayoutInflater.from(getContext()).inflate(
                    R.layout.friend_search_cell, parent, false);
        }

        User currentUser = getItem(position);

        TextView usernameTextView = listItemView.findViewById(R.id.tv_v_cell_fsearch_username);
        TextView osrsUsernameTextView = listItemView.findViewById(R.id.tv_v_cell_fsearch_OSRSusername);

        if (currentUser != null) {
            usernameTextView.setText(currentUser.getUsername());
            osrsUsernameTextView.setText(currentUser.getOsrsUsername());
        }

        return listItemView;
    }
}
