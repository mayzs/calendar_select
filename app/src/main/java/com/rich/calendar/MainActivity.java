package com.rich.calendar;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;


import androidx.appcompat.app.AppCompatActivity;

import com.rich.library.calendar.CalendarNewUtil;

import java.util.Calendar;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        findViewById(R.id.single)
                .setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        Intent intent = new Intent(MainActivity.this, CalendarSelectAcitivity.class);
                        intent.putExtra("flag", "single");
                        startActivity(intent);
                    }
                });

        findViewById(R.id.mult)
                .setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        Intent intent = new Intent(MainActivity.this, CalendarSelectAcitivity.class);
                        intent.putExtra("flag", "mult");
                        startActivity(intent);
                    }
                });

        findViewById(R.id.calendar_new)
                .setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        CalendarNewUtil.getWeekCountOfMonth(Calendar.getInstance());
                        Intent intent = new Intent(MainActivity.this, CalendarSelectAcitivity.class);
                        intent.putExtra("flag", "calendar_new");
                        startActivity(intent);
                    }
                });
    }
}
