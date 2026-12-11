package com.example.secondaplication;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Switch;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ActivityAi extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_ai);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        EditText etMp2 = findViewById(R.id.etMp2);
        CheckBox cbBalcon = findViewById(R.id.cbBalcon);
        Switch swAerConditionat = findViewById(R.id.swAerConditionat);
        RadioGroup rgIncalzire = findViewById(R.id.rgIncalzire);
        Button btnSalveaza = findViewById(R.id.btnSalveaza);

        btnSalveaza.setOnClickListener(v -> {
            String textMp2 = etMp2.getText().toString();
            float mp2 = textMp2.isEmpty() ? 0f : Float.parseFloat(textMp2);
            boolean balcon = cbBalcon.isChecked();
            boolean aerConditionat = swAerConditionat.isChecked();

            int idSelectat = rgIncalzire.getCheckedRadioButtonId();
            RadioButton rbSelectat = findViewById(idSelectat);
            String incalzire = (rbSelectat != null) ? rbSelectat.getText().toString() : "Nementionat";

            Camera c = new Camera(mp2, balcon, aerConditionat, incalzire);

            long id = AppDatabase.getInstance(getApplicationContext()).cameraDao().insert(c);
            c.setId(id);

            Bundle bundle = new Bundle();
            bundle.putParcelable("CameraMea", c);

            Intent intentRezultat = new Intent();
            intentRezultat.putExtras(bundle);
            setResult(RESULT_OK, intentRezultat);

            finish();
        });
    }
}
