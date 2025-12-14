package com.example.cis_183_final_project;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Profile extends AppCompatActivity {

    ListView lv_j_profile_levels;
    TextView tv_j_profile_username;
    TextView tv_j_profile_OSRSusername;
    ListView lv_j_profile_bossdrops;
    Button btn_j_profile_friends;
    Button btn_j_profile_addfriends;
    Button btn_j_profile_adddrop;
    Button btn_j_profile_logout;
    User loggedInUser;
    SkillListAdaptor skillAdaptor;
    BossDropAdaptor bossDropAdaptor;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_profile);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        lv_j_profile_levels = findViewById(R.id.lv_v_profile_levels);
        tv_j_profile_username = findViewById(R.id.tv_v_profile_username);
        tv_j_profile_OSRSusername = findViewById(R.id.tv_v_profile_OSRSusername);
        lv_j_profile_bossdrops = findViewById(R.id.lv_v_profile_bossdrops);
        btn_j_profile_friends = findViewById(R.id.btn_v_profile_friends);
        btn_j_profile_addfriends = findViewById(R.id.btn_v_profile_addfriends);
        btn_j_profile_adddrop = findViewById(R.id.btn_v_profile_adddrop);
        btn_j_profile_logout = findViewById(R.id.btn_v_profile_logout);

        Intent intent = getIntent();
        loggedInUser = (User) intent.getSerializableExtra("loggedInUser");

        btn_j_profile_friends.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Profile.this, Friends.class);
                intent.putExtra("loggedInUser", loggedInUser);
                startActivity(intent);
            }
        });

        btn_j_profile_addfriends.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Profile.this, Add_Friend.class);
                intent.putExtra("loggedInUser", loggedInUser);
                startActivity(intent);
            }
        });

        btn_j_profile_adddrop.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Profile.this, Add_BossDrop.class);
                intent.putExtra("loggedInUser", loggedInUser);
                startActivity(intent);
            }
        });

        btn_j_profile_logout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Profile.this, MainActivity.class);
                startActivity(intent);
            }
        });

        lv_j_profile_levels.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                Intent intent = new Intent(Profile.this, Update_Level.class);
                Skills selectedSkill = (Skills) parent.getItemAtPosition(position);
                intent.putExtra("selectedSkill", selectedSkill);
                intent.putExtra("loggedInUser", loggedInUser);
                startActivity(intent);
            }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (loggedInUser != null) {
            // Refresh the user data from the global list
            for (User user : User.getAllUsers()) {
                if (user.getUsername().equalsIgnoreCase(loggedInUser.getUsername())) {
                    loggedInUser = user;
                    break;
                }
            }

            tv_j_profile_username.setText(loggedInUser.getUsername());
            tv_j_profile_OSRSusername.setText(loggedInUser.getOsrsUsername());

            skillAdaptor = new SkillListAdaptor(this, loggedInUser.getUserSkills());
            lv_j_profile_levels.setAdapter(skillAdaptor);

            bossDropAdaptor = new BossDropAdaptor(this, loggedInUser.getUserBossDrops());
            lv_j_profile_bossdrops.setAdapter(bossDropAdaptor);
        }
    }

    @Override
    protected void onPause() {
        super.onPause();
        if (loggedInUser != null) {
            User.updateUser(loggedInUser);
            UserPersistence.saveUsers(this, User.getAllUsers());
        }
    }
}
