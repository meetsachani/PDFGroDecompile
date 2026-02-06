package oOOO0O0O.oOOOOoo;

import android.util.LruCache;

public final class o0000 implements C9357Oooo0o {
    public final LruCache HISPj7KHQ7 = new LruCache(50);

    public final Object HISPj7KHQ7(String str) {
        Object obj;
        synchronized (this) {
            obj = this.HISPj7KHQ7.get(str);
        }
        return obj;
    }

    public final void Wja3o2vx62(Object obj, String str) {
        synchronized (this) {
            this.HISPj7KHQ7.put(str, obj);
        }
    }
}
