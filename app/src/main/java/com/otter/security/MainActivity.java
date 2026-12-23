package com.otter.security;
import android.app.Activity;
import android.os.Bundle;
import android.widget.*;

public class MainActivity extends Activity {
    protected void onCreate(Bundle b){
        super.onCreate(b);
        setContentView(R.layout.activity_main);
        EditText input = findViewById(R.id.input);
        Button check = findViewById(R.id.btnCheck);
        check.setOnClickListener(v->{
            String text = input.getText().toString().trim();
            if(text.isEmpty())
                Toast.makeText(this,"Paste something first",Toast.LENGTH_SHORT).show();
            else
                Toast.makeText(this,"Checking: " + text,Toast.LENGTH_LONG).show();
        });
    }
}
