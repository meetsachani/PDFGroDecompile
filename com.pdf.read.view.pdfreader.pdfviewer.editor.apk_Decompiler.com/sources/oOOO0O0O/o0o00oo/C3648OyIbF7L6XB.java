package oOOO0O0O.o0O00Oo;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.view.Display;
import android.view.WindowManager;

/* renamed from: oOOO0O0O.o0O00Oo.OyIbF7L6XB  reason: case insensitive filesystem */
public final class C3648OyIbF7L6XB implements C3649R7N8DF4OVS {
    public final Context HISPj7KHQ7;
    public final String Wja3o2vx62;

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x001d, code lost:
        if (r0 != null) goto L_0x0032;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public C3648OyIbF7L6XB(android.content.Context r2, int r3) {
        /*
            r1 = this;
            switch(r3) {
                case 1: goto L_0x000d;
                default: goto L_0x0003;
            }
        L_0x0003:
            r1.<init>()
            r1.HISPj7KHQ7 = r2
            java.lang.String r2 = "image_manager_disk_cache"
            r1.Wja3o2vx62 = r2
            return
        L_0x000d:
            r1.<init>()
            r1.HISPj7KHQ7 = r2
            java.lang.String r3 = "com.five_corp.ad.user.id"
            android.content.SharedPreferences r2 = oOOO0O0O.o00OOoo.C2331OooO0OO.HISPj7KHQ7(r2)
            r0 = 0
            java.lang.String r0 = r2.getString(r3, r0)     // Catch:{ ClassCastException -> 0x0020 }
            if (r0 == 0) goto L_0x0020
            goto L_0x0032
        L_0x0020:
            java.util.UUID r0 = java.util.UUID.randomUUID()
            java.lang.String r0 = r0.toString()
            android.content.SharedPreferences$Editor r2 = r2.edit()
            r2.putString(r3, r0)
            r2.apply()
        L_0x0032:
            r1.Wja3o2vx62 = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0O00Oo.C3648OyIbF7L6XB.<init>(android.content.Context, int):void");
    }

    public Rect HISPj7KHQ7() {
        int i = Build.VERSION.SDK_INT;
        Context context = this.HISPj7KHQ7;
        if (i > 30) {
            return ((WindowManager) context.getSystemService("window")).getCurrentWindowMetrics().getBounds();
        }
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        Point point = new Point();
        defaultDisplay.getRealSize(point);
        return new Rect(0, 0, point.x, point.y);
    }
}
