package com.example.finances;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.example.finances.Views.ApiResultsActivity;
import com.example.finances.Views.DatabaseActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        Button btnApi = findViewById(R.id.btnGoApi);
        Button btnDatabase = findViewById(R.id.btnGoDatabase);

        btnApi.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, ApiResultsActivity.class))
        );

        btnDatabase.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, DatabaseActivity.class))
        );
    }
}
