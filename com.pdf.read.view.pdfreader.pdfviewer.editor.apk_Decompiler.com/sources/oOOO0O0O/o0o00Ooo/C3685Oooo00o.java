package oOOO0O0O.o0O00Ooo;

import com.bumptech.glide.Registry$NoModelLoaderAvailableException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import oOOO0O0O.o0O0OO.C3783Wja3o2vx62;

/* renamed from: oOOO0O0O.o0O00Ooo.Oooo00o  reason: case insensitive filesystem */
public final class C3685Oooo00o {
    private final C3684Oooo00O cache = new C3684Oooo00O();
    private final C3690Oooo0oO multiModelLoaderFactory;

    public C3685Oooo00o(C3783Wja3o2vx62 wja3o2vx62) {
        C3690Oooo0oO oooo0oO = new C3690Oooo0oO(wja3o2vx62);
        this.multiModelLoaderFactory = oooo0oO;
    }

    public final synchronized void HISPj7KHQ7(Class cls, Class cls2, C3682OooOooo oooOooo) {
        this.multiModelLoaderFactory.HISPj7KHQ7(cls, cls2, oooOooo);
        this.cache.HISPj7KHQ7();
    }

    public final synchronized ArrayList Wja3o2vx62(Class cls) {
        return this.multiModelLoaderFactory.BsUTWEAMAI(cls);
    }

    public final List eyd3OXAZgV(Object obj) {
        List Wja3o2vx62;
        Class<?> cls = obj.getClass();
        synchronized (this) {
            Wja3o2vx62 = this.cache.Wja3o2vx62(cls);
            if (Wja3o2vx62 == null) {
                Wja3o2vx62 = Collections.unmodifiableList(this.multiModelLoaderFactory.Wja3o2vx62(cls));
                this.cache.eyd3OXAZgV(cls, Wja3o2vx62);
            }
        }
        if (!Wja3o2vx62.isEmpty()) {
            int size = Wja3o2vx62.size();
            List emptyList = Collections.emptyList();
            boolean z = true;
            for (int i = 0; i < size; i++) {
                C3681OooOooO oooOooO = (C3681OooOooO) Wja3o2vx62.get(i);
                if (oooOooO.HISPj7KHQ7(obj)) {
                    if (z) {
                        emptyList = new ArrayList(size - i);
                        z = false;
                    }
                    emptyList.add(oooOooO);
                }
            }
            if (!emptyList.isEmpty()) {
                return emptyList;
            }
            throw new Registry$NoModelLoaderAvailableException(obj, (List<C3681OooOooO>) Wja3o2vx62);
        }
        throw new Registry$NoModelLoaderAvailableException(obj);
    }
}
