package oOOO0O0O.o00oOOo0;

import java.io.File;
import oOOO0O0O.o00oOo0O.OooO0OO;

/* renamed from: oOOO0O0O.o00oOOo0.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C3116HISPj7KHQ7 implements C3117Wja3o2vx62 {
    private final boolean addLastModifiedToFileCacheKey;

    public C3116HISPj7KHQ7(boolean z) {
        this.addLastModifiedToFileCacheKey = z;
    }

    public final String HISPj7KHQ7(Object obj, OooO0OO oooO0OO) {
        File file = (File) obj;
        if (!this.addLastModifiedToFileCacheKey) {
            return file.getPath();
        }
        return file.getPath() + ':' + file.lastModified();
    }
}
