package com.koaung.buildtalk;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.koaung.buildtalk.util.LocaleHelper;

public class BaseActivity extends AppCompatActivity {
    @Override
    protected void attachBaseContext(Context newBase) {
        super.attachBaseContext(LocaleHelper.onAttach(newBase));
    }
}