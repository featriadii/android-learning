package com.example.belajarandroid;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {
    private Button myButton = null;
    private TextView showText = null;
    private int cek = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        myButton = findViewById(R.id.button);
        myButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if(cek == 0){
                    showText.setText("Tapi Bohong!");
                    cek++;
                }
                else{
                    showText.setText("Saya jujur!");
                    cek--;
                }

            }
        });

        showText = findViewById(R.id.textView);

        showText.setText("Saya jujur!");
    }
}
