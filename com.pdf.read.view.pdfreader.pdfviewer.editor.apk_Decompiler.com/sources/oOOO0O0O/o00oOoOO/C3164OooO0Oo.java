package oOOO0O0O.o00oOoOO;

import android.content.Context;
import java.io.File;
import oOOO0O0O.o00oOOO0.C3091HISPj7KHQ7;
import oOOO0O0O.o00oOOO0.C3096Wja3o2vx62;
import oOOO0O0O.oO0oO.OyIbF7L6XB;

/* renamed from: oOOO0O0O.o00oOoOO.OooO0Oo  reason: case insensitive filesystem */
public final class C3164OooO0Oo {
    private static final String FOLDER_NAME = "image_cache";
    public static final C3164OooO0Oo HISPj7KHQ7 = new Object();
    private static C3096Wja3o2vx62 instance;

    public final synchronized C3096Wja3o2vx62 HISPj7KHQ7(Context context) {
        C3096Wja3o2vx62 wja3o2vx62;
        wja3o2vx62 = instance;
        if (wja3o2vx62 == null) {
            C3091HISPj7KHQ7 hISPj7KHQ7 = new C3091HISPj7KHQ7();
            int i = C3167R7N8DF4OVS.HISPj7KHQ7;
            File cacheDir = context.getCacheDir();
            cacheDir.mkdirs();
            hISPj7KHQ7.Wja3o2vx62(OyIbF7L6XB.Oooo0OO(cacheDir));
            wja3o2vx62 = hISPj7KHQ7.HISPj7KHQ7();
            instance = wja3o2vx62;
        }
        return wja3o2vx62;
    }
}
