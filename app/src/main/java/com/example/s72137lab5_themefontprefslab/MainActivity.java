package com.example.s72137lab5_themefontprefslab;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.SeekBar;
import android.widget.LinearLayout;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;


public class MainActivity extends AppCompatActivity {

    LinearLayout rootLayout;
    TextView txtTitle, txtPreview, txtFontLabel;
    Spinner spTheme;
    SeekBar seekFont;
    Button btnSave;

    PrefManager pm;

    String[] themes = {"light", "dark", "blue"};
    private String selectedFont;

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        //bind views
        rootLayout = findViewById(R.id.rootLayout);
        txtTitle = findViewById(R.id.txtTitle);
        txtPreview = findViewById(R.id.txtPreview);
        txtFontLabel = findViewById(R.id.txtFontLabel);
        spTheme = findViewById(R.id.spTheme);
        seekFont = findViewById(R.id.seekFont);
        btnSave = findViewById(R.id.btnSave);

        //pref manager
        pm = new PrefManager(this);

        //spinner setup
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, themes);
        spTheme.setAdapter(adapter);

        //1) load saved settings
        String savedTheme = pm.getTheme();
        int savedFontSize = pm.getFontSize();

        //2) set UI controls saved values
        spTheme.setSelection(themeIndex(savedTheme));
        seekFont.setProgress(savedFontSize);
        txtFontLabel.setText("Font size: " + savedFontSize);

        //3) apply settings immediately on app start
        applyTheme(savedTheme);
        applyFontSize(savedFontSize);

        //4) save button applies
        btnSave.setOnClickListener(v -> {
            String selectedTheme = spTheme.getSelectedItem().toString();
            int selectedFontSize = seekFont.getProgress();

            //save sharedPreferences
            pm.saveSettings(selectedTheme, selectedFontSize);

            // apply dashboard
            applyTheme(selectedTheme);
            applyFontSize(selectedFontSize);

            txtFontLabel.setText("Font size: " + selectedFont);
        });

        //optonal:update label while sliding
        seekFont.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                txtFontLabel.setText("Font size: " + safeFont(progress));
            }
            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {}
            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {}
        });
    }
    private int safeFont(int value) {
        return (value<12) ? 12 : value;
    }

    private int themeIndex(String theme) {
        for (int i = 0; i < themes.length; i++) {
            if (themes[i].equals(theme)) return i;
        }
        return 2; //default
    }

    private void applyFontSize(int fontSize) {
        txtPreview.setTextSize(fontSize);
        txtTitle.setTextSize(fontSize + 4);
        txtFontLabel.setTextSize(Math.max(12, fontSize - 2));
    }

    private void applyTheme(String theme) {
        if (theme.equals("dark")) {
            rootLayout.setBackgroundColor(0xFF222222);
            txtTitle.setTextColor(0xFFFFFFFF);
            txtPreview.setTextColor(0xFFFFFFFF);
            txtFontLabel.setTextColor(0xFFFFFFFF);
        } else if (theme.equals("blue")) {
            rootLayout.setBackgroundColor(0xFF0D47A1);
            txtTitle.setTextColor(0xFFFFFFFF);
            txtPreview.setTextColor(0xFFFFFFFF);
            txtFontLabel.setTextColor(0xFFFFFFFF);
        } else {
            rootLayout.setBackgroundColor(0xFFFFFFFF);
            txtTitle.setTextColor(0xFF000000);
            txtPreview.setTextColor(0xFF000000);
            txtFontLabel.setTextColor(0xFF000000);
        }
    }
}