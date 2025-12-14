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

public class Update_Level extends AppCompatActivity {

    TextView tv_j_level_skill;
    Button btn_j_level_enter;
    TextView tv_j_level_level;
    EditText ett_j_level_level;
    User loggedInUser;
    Skills selectedSkill;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_update_level);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        tv_j_level_skill = findViewById(R.id.tv_v_level_skill);
        btn_j_level_enter = findViewById(R.id.btn_v_level_enter);
        tv_j_level_level = findViewById(R.id.tv_v_level_level);
        ett_j_level_level = findViewById(R.id.ett_v_level_level);

        Intent intent = getIntent();
        loggedInUser = (User) intent.getSerializableExtra("loggedInUser");
        selectedSkill = (Skills) intent.getSerializableExtra("selectedSkill");

        if (selectedSkill != null) {
            tv_j_level_skill.setText(selectedSkill.getSkillName());
        }

        btn_j_level_enter.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String levelString = ett_j_level_level.getText().toString();
                if (levelString.isEmpty()) {
                    Toast.makeText(Update_Level.this, "Please enter a level", Toast.LENGTH_SHORT).show();
                    return;
                }

                int newLevel = Integer.parseInt(levelString);

                if (newLevel < 1 || newLevel > 99) {
                    Toast.makeText(Update_Level.this, "Level must be between 1 and 99", Toast.LENGTH_SHORT).show();
                    return;
                }

                loggedInUser.setSkillLevel(selectedSkill.getSkillName(), newLevel);
                User.updateUser(loggedInUser);

                Intent intent = new Intent(Update_Level.this, Profile.class);
                intent.putExtra("loggedInUser", loggedInUser);
                startActivity(intent);
            }
        });
    }
}
