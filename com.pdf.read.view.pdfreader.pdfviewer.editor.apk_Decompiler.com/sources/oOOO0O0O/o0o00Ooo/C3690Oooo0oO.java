package oOOO0O0O.o0O00Ooo;

import com.bumptech.glide.Registry$NoModelLoaderAvailableException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import oOOO0O0O.o000OooO.C1502DxDJysLV5r;
import oOOO0O0O.o0O0OO.C3783Wja3o2vx62;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;

/* renamed from: oOOO0O0O.o0O00Ooo.Oooo0oO  reason: case insensitive filesystem */
public final class C3690Oooo0oO {
    private static final C3688Oooo0o DEFAULT_FACTORY = new Object();
    private static final C3681OooOooO EMPTY_MODEL_LOADER = new Object();
    private final Set<C3689Oooo0o0> alreadyUsedEntries = new HashSet();
    private final List<C3689Oooo0o0> entries = new ArrayList();
    private final C3688Oooo0o factory;
    private final C1502DxDJysLV5r throwableListPool;

    public C3690Oooo0oO(C3783Wja3o2vx62 wja3o2vx62) {
        C3688Oooo0o oooo0o = DEFAULT_FACTORY;
        this.throwableListPool = wja3o2vx62;
        this.factory = oooo0o;
    }

    public final synchronized ArrayList BsUTWEAMAI(Class cls) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        for (C3689Oooo0o0 next : this.entries) {
            if (!arrayList.contains(next.HISPj7KHQ7) && next.HISPj7KHQ7(cls)) {
                arrayList.add(next.HISPj7KHQ7);
            }
        }
        return arrayList;
    }

    public final C3681OooOooO DxDJysLV5r(C3689Oooo0o0 oooo0o0) {
        C3681OooOooO OooO00o = oooo0o0.Wja3o2vx62.OooO00o(this);
        C8368OooOo0o.OooOOo0(OooO00o, "Argument must not be null");
        return OooO00o;
    }

    public final synchronized void HISPj7KHQ7(Class cls, Class cls2, C3682OooOooo oooOooo) {
        C3689Oooo0o0 oooo0o0 = new C3689Oooo0o0(cls, cls2, oooOooo);
        List<C3689Oooo0o0> list = this.entries;
        list.add(list.size(), oooo0o0);
    }

    public final synchronized ArrayList Wja3o2vx62(Class cls) {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList();
            for (C3689Oooo0o0 next : this.entries) {
                if (!this.alreadyUsedEntries.contains(next)) {
                    if (next.HISPj7KHQ7(cls)) {
                        this.alreadyUsedEntries.add(next);
                        arrayList.add(DxDJysLV5r(next));
                        this.alreadyUsedEntries.remove(next);
                    }
                }
            }
        } catch (Throwable th) {
            this.alreadyUsedEntries.clear();
            throw th;
        }
        return arrayList;
    }

    public final synchronized C3681OooOooO eyd3OXAZgV(Class cls, Class cls2) {
        try {
            ArrayList arrayList = new ArrayList();
            boolean z = false;
            for (C3689Oooo0o0 next : this.entries) {
                if (this.alreadyUsedEntries.contains(next)) {
                    z = true;
                } else if (next.Wja3o2vx62(cls, cls2)) {
                    this.alreadyUsedEntries.add(next);
                    arrayList.add(DxDJysLV5r(next));
                    this.alreadyUsedEntries.remove(next);
                }
            }
            if (arrayList.size() > 1) {
                C3688Oooo0o oooo0o = this.factory;
                C1502DxDJysLV5r dxDJysLV5r = this.throwableListPool;
                oooo0o.getClass();
                return new C3686Oooo0O0(arrayList, dxDJysLV5r);
            } else if (arrayList.size() == 1) {
                return (C3681OooOooO) arrayList.get(0);
            } else if (z) {
                return EMPTY_MODEL_LOADER;
            } else {
                throw new Registry$NoModelLoaderAvailableException((Class<?>) cls, (Class<?>) cls2);
            }
        } catch (Throwable th) {
            this.alreadyUsedEntries.clear();
            throw th;
        }
    }
}
