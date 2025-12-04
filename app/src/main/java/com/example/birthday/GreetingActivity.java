package com.example.birthday;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class GreetingActivity extends AppCompatActivity {

    private TextView txtGreeting, txtAge;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_greeting);

        txtGreeting = findViewById(R.id.txtGreeting);
        txtAge = findViewById(R.id.txtAge);

        String name = getIntent().getStringExtra("name");
        String age = getIntent().getStringExtra("age");

        txtGreeting.setText("Happy birthday, " + name + "!");
        txtAge.setText("You old " + age + " age 🎉");
    }
}
