package com.example.cis_183_final_project;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class Add_BossDrop extends AppCompatActivity {

    TextView tv_j_adddrop_name;
    Button btn_j_adddrop_back;
    EditText ett_j_adddrop_name;
    EditText ett_j_adddrop_boss;
    TextView tv_j_adddrop_boss;
    ListView lv_j_addrop_list;
    User loggedInUser;
    BossDropAdaptor bossDropAdaptor;
    ArrayList<BossDrops> allBossDrops;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_add_boss_drop);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        tv_j_adddrop_name = findViewById(R.id.tv_v_adddrop_name);
        btn_j_adddrop_back = findViewById(R.id.btn_v_adddrop_back);
        ett_j_adddrop_name = findViewById(R.id.ett_v_adddrop_name);
        ett_j_adddrop_boss = findViewById(R.id.ett_v_adddrop_boss);
        tv_j_adddrop_boss = findViewById(R.id.tv_v_adddrop_boss);
        lv_j_addrop_list = findViewById(R.id.lv_v_addrop_list);

        Intent intent = getIntent();
        loggedInUser = (User) intent.getSerializableExtra("loggedInUser");

        allBossDrops = new ArrayList<>();
        for (String bossName : BossDrops.BOSS_NAMES) {
            for (String itemName : BossDrops.BOSS_DROPS.get(bossName)) {
                allBossDrops.add(new BossDrops(itemName, bossName));
            }
        }

        for (BossDrops userDrop : loggedInUser.getUserBossDrops()) {
            for (int i = 0; i < allBossDrops.size(); i++) {
                if (allBossDrops.get(i).getItemName().equals(userDrop.getItemName())) {
                    allBossDrops.remove(i);
                    break;
                }
            }
        }

        bossDropAdaptor = new BossDropAdaptor(this, allBossDrops);
        lv_j_addrop_list.setAdapter(bossDropAdaptor);

        btn_j_adddrop_back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Add_BossDrop.this, Profile.class);
                intent.putExtra("loggedInUser", loggedInUser);
                startActivity(intent);
            }
        });

        lv_j_addrop_list.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                BossDrops selectedDrop = (BossDrops) parent.getItemAtPosition(position);
                loggedInUser.addUserBossDrop(selectedDrop);
                User.updateUser(loggedInUser);
                Toast.makeText(Add_BossDrop.this, "Boss Drop Added!", Toast.LENGTH_SHORT).show();
                allBossDrops.remove(selectedDrop);
                bossDropAdaptor.notifyDataSetChanged();
            }
        });

        ett_j_adddrop_name.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                bossDropAdaptor.getFilter().filter(s);
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });

        ett_j_adddrop_boss.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                bossDropAdaptor.getFilter().filter(s);
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });
    }
}
