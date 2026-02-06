package oOOO0O0O.o0O00Oo;

import java.io.File;

/* renamed from: oOOO0O0O.o0O00Oo.cWbN6pumKk  reason: case insensitive filesystem */
public abstract class C3652cWbN6pumKk implements C3638HISPj7KHQ7 {
    private final C3649R7N8DF4OVS cacheDirectoryGetter;
    private final long diskCacheSize = 262144000;

    public C3652cWbN6pumKk(C3648OyIbF7L6XB oyIbF7L6XB) {
        this.cacheDirectoryGetter = oyIbF7L6XB;
    }

    public final C3650SJowARcXwM HISPj7KHQ7() {
        C3648OyIbF7L6XB oyIbF7L6XB = (C3648OyIbF7L6XB) this.cacheDirectoryGetter;
        File cacheDir = oyIbF7L6XB.HISPj7KHQ7.getCacheDir();
        if (cacheDir == null) {
            cacheDir = null;
        } else {
            String str = oyIbF7L6XB.Wja3o2vx62;
            if (str != null) {
                cacheDir = new File(cacheDir, str);
            }
        }
        if (cacheDir == null) {
            return null;
        }
        if (cacheDir.isDirectory() || cacheDir.mkdirs()) {
            return new C3650SJowARcXwM(cacheDir, this.diskCacheSize);
        }
        return null;
    }
}
