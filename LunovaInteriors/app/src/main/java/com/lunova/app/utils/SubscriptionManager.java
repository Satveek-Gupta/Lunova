package com.lunova.app.utils;

import android.content.Context;
import android.content.SharedPreferences;

import androidx.security.crypto.EncryptedSharedPreferences;
import androidx.security.crypto.MasterKey;

public class SubscriptionManager {

    private static final String PREF_NAME = "SubscriptionPrefs";
    private static final String KEY_IS_PRO = "is_pro_user";
    private static final String KEY_FREE_COUNT = "free_design_count";
    private static final int MAX_FREE_DESIGNS = 3;

    private SharedPreferences prefs;

    public SubscriptionManager(Context context) {
        try {
            MasterKey masterKey = new MasterKey.Builder(context)
                    .setKeyScheme(MasterKey.KeyScheme.AES256_GCM)
                    .build();
            prefs = EncryptedSharedPreferences.create(
                    context,
                    PREF_NAME,
                    masterKey,
                    EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV,
                    EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM
            );
        } catch (Exception e) {
            e.printStackTrace();
            prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        }
    }

    public boolean isProUser() {
        return prefs.getBoolean(KEY_IS_PRO, false);
    }

    public void setProUser(boolean isPro) {
        prefs.edit().putBoolean(KEY_IS_PRO, isPro).apply();
    }

    public boolean canGenerateDesign() {
        if (isProUser()) return true;
        return prefs.getInt(KEY_FREE_COUNT, 0) < MAX_FREE_DESIGNS;
    }

    public int getRemainingFreeDesigns() {
        if (isProUser()) return 999;
        return Math.max(0, MAX_FREE_DESIGNS - prefs.getInt(KEY_FREE_COUNT, 0));
    }

    public void incrementDesignCount() {
        if (!isProUser()) {
            int current = prefs.getInt(KEY_FREE_COUNT, 0);
            prefs.edit().putInt(KEY_FREE_COUNT, current + 1).apply();
        }
    }
}
