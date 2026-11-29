package com.example.secondaplication;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import java.io.InputStream;
import java.net.URL;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ImagineAdapter extends ArrayAdapter<CameraImagine> {

    private final ExecutorService executorService = Executors.newFixedThreadPool(4);
    private final Handler handler = new Handler(Looper.getMainLooper());

    public ImagineAdapter(Context context, List<CameraImagine> imagini) {
        super(context, 0, imagini);
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(getContext()).inflate(R.layout.item_imagine, parent, false);
        }

        CameraImagine item = getItem(position);
        TextView tvTitlu = convertView.findViewById(R.id.tvTitluCamera);
        ImageView ivImagine = convertView.findViewById(R.id.ivImagineCamera);

        if (item != null) {
            tvTitlu.setText(item.getTitlu());
            ivImagine.setImageBitmap(null);

            String urlImagine = item.getUrlImagine();
            ivImagine.setTag(urlImagine);

            executorService.execute(() -> {
                try {
                    InputStream in = new URL(urlImagine).openStream();
                    Bitmap bitmap = BitmapFactory.decodeStream(in);
                    handler.post(() -> {
                        if (urlImagine.equals(ivImagine.getTag())) {
                            ivImagine.setImageBitmap(bitmap);
                        }
                    });
                } catch (Exception e) {
                    e.printStackTrace();
                }
            });
        }

        return convertView;
    }
}
