package oOOO0O0O.o0O00Oo;

import android.app.ActivityManager;
import android.content.Context;

/* renamed from: oOOO0O0O.o0O00Oo.OooO0o0  reason: case insensitive filesystem */
public final class C3645OooO0o0 {
    public final float DxDJysLV5r = ((float) 1);
    public final Context HISPj7KHQ7;
    public final ActivityManager Wja3o2vx62;
    public final C3644OooO0o eyd3OXAZgV;

    public C3645OooO0o0(Context context) {
        this.HISPj7KHQ7 = context;
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        this.Wja3o2vx62 = activityManager;
        this.eyd3OXAZgV = new C3644OooO0o(context.getResources().getDisplayMetrics());
        if (activityManager.isLowRamDevice()) {
            this.DxDJysLV5r = 0.0f;
        }
    }
}
