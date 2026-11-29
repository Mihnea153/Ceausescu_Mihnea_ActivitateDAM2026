package com.example.secondaplication;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class ImaginiActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_imagini);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        ListView lvImagini = findViewById(R.id.lvImagini);

        ArrayList<CameraImagine> lista = new ArrayList<>();
        lista.add(new CameraImagine("Living", "https://images.unsplash.com/photo-1600596542815-ffad4c1539a9?w=500", "https://ro.wikipedia.org/wiki/Sufragerie"));
        lista.add(new CameraImagine("Dormitor", "https://images.unsplash.com/photo-1505691938895-1758d7feb511?w=500", "https://ro.wikipedia.org/wiki/Dormitor"));
        lista.add(new CameraImagine("Bucatarie", "https://images.unsplash.com/photo-1556910103-1c02745a872f?w=500", "https://ro.wikipedia.org/wiki/Buc%C4%83t%C4%83rie"));
        lista.add(new CameraImagine("Baie", "https://images.unsplash.com/photo-1584622650111-993a426fbf0a?w=500", "https://ro.wikipedia.org/wiki/Baie_(camer%C4%83)"));
        lista.add(new CameraImagine("Balcon", "https://images.unsplash.com/photo-1522708323590-d24dbb6b0267?w=500", "https://ro.wikipedia.org/wiki/Balcon"));

        ImagineAdapter adapter = new ImagineAdapter(this, lista);
        lvImagini.setAdapter(adapter);

        lvImagini.setOnItemClickListener((parent, view, position, id) -> {
            CameraImagine selectat = lista.get(position);
            Intent intent = new Intent(ImaginiActivity.this, WebViewActivity.class);
            intent.putExtra("url_web", selectat.getUrlWeb());
            startActivity(intent);
        });
    }
}
