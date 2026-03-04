package com.example.vtokno;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity implements View.OnClickListener {

    final String TAG = "States";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Log.d(TAG, "MainActivity: onCreate()");

        Button btn = findViewById(R.id.btnActTwo);
        btn.setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {
        if (v.getId() == R.id.btnActTwo) {

            EditText editText = findViewById(R.id.editName);
            String name = editText.getText().toString();

            Intent intent = new Intent(this, ActivityTwo.class);
            intent.putExtra("username", name);
            startActivity(intent);
        }
    }

    // Жизненный цикл
    @Override protected void onStart(){ super.onStart(); Log.d(TAG,"onStart"); }
    @Override protected void onResume(){ super.onResume(); Log.d(TAG,"onResume"); }
    @Override protected void onPause(){ super.onPause(); Log.d(TAG,"onPause"); }
    @Override protected void onStop(){ super.onStop(); Log.d(TAG,"onStop"); }
    @Override protected void onDestroy(){ super.onDestroy(); Log.d(TAG,"onDestroy"); }
    @Override protected void onRestart(){ super.onRestart(); Log.d(TAG,"onRestart"); }

    // меню
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {

        switch (item.getItemId()) {
            case R.id.menu_main:
                startActivity(new Intent(this, MainActivity.class));
                return true;

            case R.id.menu_two:
                startActivity(new Intent(this, ActivityTwo.class));
                return true;

            case R.id.menu_three:
                startActivity(new Intent(this, ActivityThree.class));
                return true;

            case R.id.menu_four:
                startActivity(new Intent(this, ActivityFour.class));
                return true;
        }
        return super.onOptionsItemSelected(item);
    }
}