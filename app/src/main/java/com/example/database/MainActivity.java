package com.example.database;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    EditText edt1;
    Button btn1, btn2;
    ListView list;

    ArrayList<String> tasks;
    ArrayAdapter<String> adapter;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        edt1= findViewById(R.id.edt1);
        btn1= findViewById(R.id.btn1);
        btn2= findViewById(R.id.btn2);
        list= findViewById(R.id.list);

        tasks = new ArrayList<>();
        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, tasks);
        list.setAdapter(adapter);


        btn1.setOnClickListener(view -> {
            String task = edt1.getText().toString();
            if(task.isEmpty()){
                edt1.setError("Enter Task");
            }

                tasks.add(task);
                adapter.notifyDataSetChanged();
                edt1.setText("");
            });
        btn2.setOnClickListener(v ->  {
            Intent intent = new Intent(MainActivity.this, API.class);
            startActivity(intent);


        });

    }
}