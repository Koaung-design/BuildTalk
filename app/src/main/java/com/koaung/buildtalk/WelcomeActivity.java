package com.koaung.buildtalk;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import com.koaung.buildtalk.util.LocaleHelper;

public class WelcomeActivity extends BaseActivity {

    private Button btnMyanmar, btnEnglish, btnChinese;
    private TextView tvConfirm, tvTitle;
    private String selectedLangCode = "en";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_welcome);

        btnMyanmar = findViewById(R.id.btnMyanmar);
        btnEnglish = findViewById(R.id.btnEnglish);
        btnChinese = findViewById(R.id.btnChinese);
        tvConfirm = findViewById(R.id.tvConfirm);
        tvTitle = findViewById(R.id.tvTitle);

        SharedPreferences prefs = getSharedPreferences("Settings", Context.MODE_PRIVATE);
        selectedLangCode = prefs.getString("App_Language", "en");
        highlightLanguage(selectedLangCode);

        View.OnClickListener languageListener = new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (v.getId() == R.id.btnMyanmar) selectedLangCode = "my";
                else if (v.getId() == R.id.btnEnglish) selectedLangCode = "en";
                else if (v.getId() == R.id.btnChinese) selectedLangCode = "zh";

                LocaleHelper.setLocale(WelcomeActivity.this, selectedLangCode);
                recreate();
            }
        };

        btnMyanmar.setOnClickListener(languageListener);
        btnEnglish.setOnClickListener(languageListener);
        btnChinese.setOnClickListener(languageListener);

        tvConfirm.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                SharedPreferences.Editor editor = getSharedPreferences("Settings", Context.MODE_PRIVATE).edit();
                editor.putString("App_Language", selectedLangCode);
                editor.apply();

                LocaleHelper.setLocale(WelcomeActivity.this, selectedLangCode);

                Intent intent = new Intent(WelcomeActivity.this, LoginActivity.class);
                startActivity(intent);
                finishAffinity();
            }
        });
    }

    private void highlightLanguage(String langCode) {
        btnMyanmar.setBackgroundResource(R.drawable.bg_button_unselected);
        btnEnglish.setBackgroundResource(R.drawable.bg_button_unselected);
        btnChinese.setBackgroundResource(R.drawable.bg_button_unselected);

        if (langCode.equals("my")) {
            btnMyanmar.setBackgroundResource(R.drawable.bg_button_selected);
        } else if (langCode.equals("zh")) {
            btnChinese.setBackgroundResource(R.drawable.bg_button_selected);
        } else {
            btnEnglish.setBackgroundResource(R.drawable.bg_button_selected);
        }
    }
}