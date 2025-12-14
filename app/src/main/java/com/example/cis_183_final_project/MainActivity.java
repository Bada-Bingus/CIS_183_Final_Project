package com.example.cis_183_final_project;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;

public class MainActivity extends AppCompatActivity {
    TextView tv_j_login_login;
    EditText ett_j_login_username;
    EditText ett_j_login_password;
    TextView tv_j_login_username;
    TextView tv_j_login_password;
    Button btn_j_login_login;
    Button btn_j_login_register;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Load users from persistence, or create dummy data if the list is empty
        ArrayList<User> users = UserPersistence.loadUsers(this);
        User.setAllUsers(users);

        if (users.isEmpty()) {
            createDummyData();
            UserPersistence.saveUsers(this, User.getAllUsers()); // Save the new dummy data
        }

        tv_j_login_login = findViewById(R.id.tv_v_login_login);
        ett_j_login_username = findViewById(R.id.ett_v_login_username);
        ett_j_login_password = findViewById(R.id.ett_v_login_password);
        tv_j_login_username = findViewById(R.id.tv_v_login_username);
        tv_j_login_password = findViewById(R.id.tv_v_login_password);
        btn_j_login_login = findViewById(R.id.btn_v_login_login);
        btn_j_login_register = findViewById(R.id.btn_v_login_register);

        btn_j_login_register.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, Registration.class);
            startActivity(intent);
        });

        btn_j_login_login.setOnClickListener(v -> {
            String username = ett_j_login_username.getText().toString();
            String password = ett_j_login_password.getText().toString();

            if (username.isEmpty() || password.isEmpty()) {
                Toast.makeText(MainActivity.this, "Please enter username and password", Toast.LENGTH_SHORT).show();
                return;
            }

            User user = User.findUser(username, password);

            if (user != null) {
                Intent intent = new Intent(MainActivity.this, Profile.class);
                intent.putExtra("loggedInUser", user);
                startActivity(intent);
            } else {
                Toast.makeText(MainActivity.this, "Invalid username or password", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void createDummyData() {
        String[] usernames = {
                "user1", "player_abc", "test_user", "gamer_xyz", "hero_99", "knight_42", "mage_lvl_8",
                "ranger_x", "dwarf_stout", "elf_archer", "noob_master", "pro_gamer", "the_legend",
                "shadow_kill", "dragon_born", "epic_player", "master_chief", "solid_snake", "link_hero", "final_boss"
        };

        String[] osrsUsernames = {
                "IronmanBTW", "Zezima_Jr", "Lvl3Skiller", "GuthixRest", "Saradominist", "Zamorakian",
                "GnomeChild", "KingBlackDrag", "VorkathSlayer", "Zulrah_God", "WiseOldMan", "RuneP1ure",
                "Jad_Killer", "Muspah_Hunter", "NightmareTM", "Obor_Smasher", "ChaosEleFan", "Giant_Mole",
                "Durial321", "B0nk_Made"
        };

        ArrayList<BossDrops> allBossDrops = new ArrayList<>();
        for (String bossName : BossDrops.BOSS_NAMES) {
            for (String itemName : BossDrops.BOSS_DROPS.get(bossName)) {
                allBossDrops.add(new BossDrops(itemName, bossName));
            }
        }

        Random random = new Random();

        for (int i = 0; i < 20; i++) {
            User newUser = new User(usernames[i], "password", osrsUsernames[i]);

            // Set random skill levels
            for (Skills skill : newUser.getUserSkills()) {
                skill.setSkillLevel(random.nextInt(99) + 1);
            }

            // Add random boss drops
            Collections.shuffle(allBossDrops);
            int dropCount = random.nextInt(11) + 5; // 5 to 15 drops
            for (int j = 0; j < dropCount; j++) {
                newUser.addUserBossDrop(allBossDrops.get(j));
            }

            User.addUser(newUser);
        }
    }
}
