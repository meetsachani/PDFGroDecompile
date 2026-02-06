package oOOO0O0O.oO00Oo0o;

import android.content.Context;
import android.content.SharedPreferences;

/* renamed from: oOOO0O0O.oO00Oo0o.Wja3o2vx62  reason: case insensitive filesystem */
public final class C7343Wja3o2vx62 {
    private final SharedPreferences preferences;

    public C7343Wja3o2vx62(Context context) {
        this.preferences = context.getApplicationContext().getSharedPreferences("com.tiktok.sdk.keystore", 0);
    }

    public final String HISPj7KHQ7() {
        return this.preferences.getString("com.tiktok.sdk.anonymousId", (String) null);
    }

    public final void Wja3o2vx62(String str) {
        this.preferences.edit().putString("com.tiktok.sdk.anonymousId", str.toString()).apply();
    }
}
