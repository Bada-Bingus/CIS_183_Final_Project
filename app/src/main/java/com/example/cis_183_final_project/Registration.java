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

public class Registration extends AppCompatActivity {

    TextView tv_j_register_register;
    TextView tv_j_register_username;
    TextView tv_j_register_password;
    TextView tv_j_register_confirmpassword;
    TextView tv_j_register_OSRSusername;
    EditText ett_j_register_username;
    EditText ett_j_register_password;
    EditText ett_j_register_confirmpassword;
    EditText ett_j_register_OSRSusername;
    Button btn_j_register_register;
    Button btn_j_register_back;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_registration);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        tv_j_register_register = findViewById(R.id.tv_v_register_register);
        tv_j_register_username = findViewById(R.id.tv_v_register_username);
        ett_j_register_username = findViewById(R.id.ett_v_register_username);
        tv_j_register_password = findViewById(R.id.tv_v_register_password);
        ett_j_register_password = findViewById(R.id.ett_v_register_password);
        btn_j_register_register = findViewById(R.id.btn_v_register_register);
        tv_j_register_confirmpassword = findViewById(R.id.tv_v_register_confirmpassword);
        tv_j_register_OSRSusername = findViewById(R.id.tv_v_register_OSRSuser);
        ett_j_register_confirmpassword = findViewById(R.id.ett_v_register_confirmpassword);
        ett_j_register_OSRSusername = findViewById(R.id.ett_v_register_OSRSuser);
        btn_j_register_back = findViewById(R.id.btn_v_register_back);

        btn_j_register_back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Registration.this, MainActivity.class);
                startActivity(intent);
            }
        });

        btn_j_register_register.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String username = ett_j_register_username.getText().toString();
                String password = ett_j_register_password.getText().toString();
                String confirmPassword = ett_j_register_confirmpassword.getText().toString();
                String osrsUsername = ett_j_register_OSRSusername.getText().toString();

                if (username.isEmpty() || password.isEmpty() || osrsUsername.isEmpty()) {
                    Toast.makeText(Registration.this, "Please fill all fields", Toast.LENGTH_SHORT).show();
                    return;
                }

                if (!password.equals(confirmPassword)) {
                    Toast.makeText(Registration.this, "Passwords do not match", Toast.LENGTH_SHORT).show();
                    return;
                }

                User.setAllUsers(UserPersistence.loadUsers(Registration.this));

                if (User.isUsernameTaken(username)) {
                    Toast.makeText(Registration.this, "Username is already taken", Toast.LENGTH_SHORT).show();
                    return;
                }

                if (User.isOsrsUsernameTaken(osrsUsername)) {
                    Toast.makeText(Registration.this, "OSRS username is already taken", Toast.LENGTH_SHORT).show();
                    return;
                }

                User newUser = new User(username, password, osrsUsername);
                User.addUser(newUser);
                UserPersistence.saveUsers(Registration.this, User.getAllUsers());

                Toast.makeText(Registration.this, "Registration successful!", Toast.LENGTH_SHORT).show();

                Intent intent = new Intent(Registration.this, MainActivity.class);
                startActivity(intent);
            }
        });
    }
}
