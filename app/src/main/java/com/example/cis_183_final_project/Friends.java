package com.example.cis_183_final_project;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class Friends extends AppCompatActivity {

    Button btn_j_friends_back;
    ListView lv_j_friends_list;
    User loggedInUser;
    FriendSearchAdapter friendSearchAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_friends);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        btn_j_friends_back = findViewById(R.id.btn_v_friends_back);
        lv_j_friends_list = findViewById(R.id.lv_v_friends_list);

        Intent intent = getIntent();
        loggedInUser = (User) intent.getSerializableExtra("loggedInUser");

        friendSearchAdapter = new FriendSearchAdapter(this, loggedInUser.getFriendsList());
        lv_j_friends_list.setAdapter(friendSearchAdapter);

        btn_j_friends_back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Friends.this, Profile.class);
                intent.putExtra("loggedInUser", loggedInUser);
                startActivity(intent);
            }
        });

        lv_j_friends_list.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                Intent intent = new Intent(Friends.this, Friends_Profile.class);
                User selectedFriend = (User) parent.getItemAtPosition(position);
                intent.putExtra("selectedFriend", selectedFriend);
                intent.putExtra("loggedInUser", loggedInUser);
                startActivity(intent);
            }
        });
    }
}
