package com.example.interface_learn;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class ThirdActivity extends AppCompatActivity implements View.OnClickListener{
    @Override
    protected void onCreate(Bundle savedInstanceState){
        super.onCreate(savedInstanceState);
        setContentView(R.layout.screen_with_tablet);

        findViewById(R.id.button1).setOnClickListener(this);
        findViewById(R.id.button2).setOnClickListener(this);
    }

    //@SuppressLint("NonConstantResourceId")
    @Override
    //@SuppressLint("SwitchIntDef")
    public void onClick(View v) {
        if(v.getId() == R.id.button1){
                Intent intent = new Intent(this, SecondActivity.class);
                intent.putExtra("button_type", "button1");
                startActivity(intent);
        }

    }
}
