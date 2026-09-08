package com.koaung.buildtalk;

import android.app.Application;
import com.koaung.buildtalk.util.LocaleHelper;

public class MyApp extends Application {
    @Override
    public void onCreate() {
        super.onCreate();
        LocaleHelper.setLocale(this, LocaleHelper.getPersistedData(this, "en"));
    }
}