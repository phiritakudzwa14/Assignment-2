package com.unisa.s69558671.splitbill;

/*
 * Student Number : 69558671
 * Application    : S69558671 - Split the Bill
 * Purpose        : Welcome screen. Displays the app title, a logo image and
 *                   a button that opens the Bill screen where the user
 *                   enters the restaurant bill details and splits it.
 */

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private Button btnContinue;
    private Button btnExitMain;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnContinue = findViewById(R.id.btnContinue);
        btnExitMain = findViewById(R.id.btnExitMain);

        btnContinue.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, MainActivity2.class);
                startActivity(intent);
            }
        });

        btnExitMain.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finishAffinity();
            }
        });
    }
}
