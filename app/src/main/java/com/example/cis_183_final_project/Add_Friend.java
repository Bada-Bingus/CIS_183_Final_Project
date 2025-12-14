package com.example.cis_183_final_project;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class Add_Friend extends AppCompatActivity {

    Button btn_j_add_back;
    ListView lv_j_add_list;
    User loggedInUser;
    FriendSearchAdapter friendSearchAdapter;
    ArrayList<User> allUsers;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_add_friend);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        btn_j_add_back = findViewById(R.id.btn_v_add_back);
        lv_j_add_list = findViewById(R.id.lv_v_add_list);

        Intent intent = getIntent();
        loggedInUser = (User) intent.getSerializableExtra("loggedInUser");

        allUsers = new ArrayList<>(User.getAllUsers());
        allUsers.remove(loggedInUser);
        allUsers.removeAll(loggedInUser.getFriendsList());

        friendSearchAdapter = new FriendSearchAdapter(this, allUsers);
        lv_j_add_list.setAdapter(friendSearchAdapter);

        btn_j_add_back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Add_Friend.this, Profile.class);
                intent.putExtra("loggedInUser", loggedInUser);
                startActivity(intent);
            }
        });

        lv_j_add_list.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                User selectedUser = allUsers.get(position);
                loggedInUser.addFriend(selectedUser);
                User.updateUser(loggedInUser);
                Toast.makeText(Add_Friend.this, "Friend Added!", Toast.LENGTH_SHORT).show();
                allUsers.remove(selectedUser);
                friendSearchAdapter.notifyDataSetChanged();
            }
        });
    }
}
