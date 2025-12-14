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

public class Compare extends AppCompatActivity {

    ListView lv_j_compare_user;
    ListView lv_j_compare_friend;
    Button btn_j_compare_back;
    TextView tv_j_compare_user;
    TextView tv_j_compare_friend;
    User loggedInUser;
    User selectedFriend;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_compare);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        lv_j_compare_user = findViewById(R.id.lv_v_compare_user);
        lv_j_compare_friend = findViewById(R.id.lv_v_compare_friend);
        btn_j_compare_back = findViewById(R.id.btn_v_compare_back);
        tv_j_compare_user = findViewById(R.id.tv_v_compare_user);
        tv_j_compare_friend = findViewById(R.id.tv_v_compare_friend);

        Intent intent = getIntent();
        loggedInUser = (User) intent.getSerializableExtra("loggedInUser");
        selectedFriend = (User) intent.getSerializableExtra("selectedFriend");
        String compareType = intent.getStringExtra("compareType");

        if (loggedInUser != null && selectedFriend != null) {
            tv_j_compare_user.setText(loggedInUser.getUsername());
            tv_j_compare_friend.setText(selectedFriend.getUsername());

            if ("skills".equals(compareType)) {
                SkillListAdaptor userSkillAdaptor = new SkillListAdaptor(this, loggedInUser.getUserSkills());
                lv_j_compare_user.setAdapter(userSkillAdaptor);

                SkillListAdaptor friendSkillAdaptor = new SkillListAdaptor(this, selectedFriend.getUserSkills());
                lv_j_compare_friend.setAdapter(friendSkillAdaptor);
            } else if ("drops".equals(compareType)) {
                BossDropAdaptor userBossDropAdaptor = new BossDropAdaptor(this, loggedInUser.getUserBossDrops());
                lv_j_compare_user.setAdapter(userBossDropAdaptor);

                BossDropAdaptor friendBossDropAdaptor = new BossDropAdaptor(this, selectedFriend.getUserBossDrops());
                lv_j_compare_friend.setAdapter(friendBossDropAdaptor);
            }
        }

        btn_j_compare_back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Compare.this, Friends_Profile.class);
                intent.putExtra("loggedInUser", loggedInUser);
                intent.putExtra("selectedFriend", selectedFriend);
                startActivity(intent);
            }
        });
    }
}
