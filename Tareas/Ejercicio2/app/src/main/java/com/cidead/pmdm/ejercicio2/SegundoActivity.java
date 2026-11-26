package com.cidead.pmdm.ejercicio2;

import android.os.Bundle;
import android.webkit.WebView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class SegundoActivity extends AppCompatActivity {
    WebView wv;

    @Override

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_segundo);
        wv=(WebView)findViewById(R.id.wv);
        Bundle bundle=getIntent().getExtras();
        String url=bundle.getString("direccion");
        wv.loadUrl("https://" + url);
    }
}