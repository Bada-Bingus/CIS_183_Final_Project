package com.example.cis_183_final_project;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Friends_Profile extends AppCompatActivity {

    ListView lv_j_friendprofile_levels;
    TextView tv_j_profile_username2;
    TextView tv_j_profile_OSRSusername2;
    Button btn_j_friendprofile_comparelvls;
    Button btn_j_friendprofile_comparedrops;
    Button btn_j_friendprofile_back;
    ListView lv_j_friendprofile_bossdrops;
    User loggedInUser;
    User selectedFriend;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_friends_profile);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        lv_j_friendprofile_levels = findViewById(R.id.lv_v_friendprofile_levels);
        tv_j_profile_username2 = findViewById(R.id.tv_v_profile_username2);
        tv_j_profile_OSRSusername2 = findViewById(R.id.tv_v_profile_OSRSusername2);
        btn_j_friendprofile_comparelvls = findViewById(R.id.btn_v_friendprofile_comparelvls);
        btn_j_friendprofile_comparedrops = findViewById(R.id.btn_v_friendprofile_comparedrops);
        btn_j_friendprofile_back = findViewById(R.id.btn_v_friendprofile_back);
        lv_j_friendprofile_bossdrops = findViewById(R.id.lv_v_friendprofile_bossdrops);

        Intent intent = getIntent();
        loggedInUser = (User) intent.getSerializableExtra("loggedInUser");
        selectedFriend = (User) intent.getSerializableExtra("selectedFriend");

        if (selectedFriend != null) {
            tv_j_profile_username2.setText(selectedFriend.getUsername());
            tv_j_profile_OSRSusername2.setText(selectedFriend.getOsrsUsername());

            SkillListAdaptor skillAdaptor = new SkillListAdaptor(this, selectedFriend.getUserSkills());
            lv_j_friendprofile_levels.setAdapter(skillAdaptor);

            BossDropAdaptor bossDropAdaptor = new BossDropAdaptor(this, selectedFriend.getUserBossDrops());
            lv_j_friendprofile_bossdrops.setAdapter(bossDropAdaptor);
        }

        btn_j_friendprofile_back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Friends_Profile.this, Friends.class);
                intent.putExtra("loggedInUser", loggedInUser);
                startActivity(intent);
            }
        });

        btn_j_friendprofile_comparelvls.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Friends_Profile.this, Compare.class);
                intent.putExtra("loggedInUser", loggedInUser);
                intent.putExtra("selectedFriend", selectedFriend);
                intent.putExtra("compareType", "skills");
                startActivity(intent);
            }
        });

        btn_j_friendprofile_comparedrops.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Friends_Profile.this, Compare.class);
                intent.putExtra("loggedInUser", loggedInUser);
                intent.putExtra("selectedFriend", selectedFriend);
                intent.putExtra("compareType", "drops");
                startActivity(intent);
            }
        });
    }
}
