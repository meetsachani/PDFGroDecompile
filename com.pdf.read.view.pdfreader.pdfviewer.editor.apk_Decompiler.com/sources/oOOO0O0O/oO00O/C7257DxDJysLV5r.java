package oOOO0O0O.oO00O;

import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.OyIbF7L6XB;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;
import java.util.WeakHashMap;
import oOOO0O0O.oO0oOO0O.C8259OooOO0O;

/* renamed from: oOOO0O0O.oO00O.DxDJysLV5r  reason: case insensitive filesystem */
public final class C7257DxDJysLV5r {
    private static final Map<Class<?>, C7257DxDJysLV5r> CACHE = new WeakHashMap();
    private static final Map<Class<?>, C7257DxDJysLV5r> CACHE_IGNORE_CASE = new WeakHashMap();
    public final List HISPj7KHQ7;
    private final Class<?> clazz;
    private final boolean ignoreCase;
    private final IdentityHashMap<String, C7260OooO00o> nameToFieldInfoMap = new IdentityHashMap<>();

    public C7257DxDJysLV5r(Class cls, boolean z) {
        this.clazz = cls;
        this.ignoreCase = z;
        String str = "cannot ignore case on an enum: " + cls;
        if (!z || !cls.isEnum()) {
            TreeSet treeSet = new TreeSet(new OyIbF7L6XB(23));
            for (Field field : cls.getDeclaredFields()) {
                C7260OooO00o R7N8DF4OVS = C7260OooO00o.R7N8DF4OVS(field);
                if (R7N8DF4OVS != null) {
                    String Wja3o2vx62 = R7N8DF4OVS.Wja3o2vx62();
                    Wja3o2vx62 = z ? Wja3o2vx62.toLowerCase().intern() : Wja3o2vx62;
                    C7260OooO00o oooO00o = this.nameToFieldInfoMap.get(Wja3o2vx62);
                    C8259OooOO0O.OooO0o(oooO00o == null, "two fields have the same %sname <%s>: %s and %s", z ? "case-insensitive " : "", Wja3o2vx62, field, oooO00o == null ? null : oooO00o.HISPj7KHQ7());
                    this.nameToFieldInfoMap.put(Wja3o2vx62, R7N8DF4OVS);
                    treeSet.add(Wja3o2vx62);
                }
            }
            Class superclass = cls.getSuperclass();
            if (superclass != null) {
                C7257DxDJysLV5r DxDJysLV5r = DxDJysLV5r(superclass, z);
                treeSet.addAll(DxDJysLV5r.HISPj7KHQ7);
                for (Map.Entry next : DxDJysLV5r.nameToFieldInfoMap.entrySet()) {
                    String str2 = (String) next.getKey();
                    if (!this.nameToFieldInfoMap.containsKey(str2)) {
                        this.nameToFieldInfoMap.put(str2, next.getValue());
                    }
                }
            }
            this.HISPj7KHQ7 = treeSet.isEmpty() ? Collections.emptyList() : Collections.unmodifiableList(new ArrayList(treeSet));
            return;
        }
        throw new IllegalArgumentException(String.valueOf(str));
    }

    public static C7257DxDJysLV5r DxDJysLV5r(Class cls, boolean z) {
        C7257DxDJysLV5r dxDJysLV5r;
        Map<Class<?>, C7257DxDJysLV5r> map = z ? CACHE_IGNORE_CASE : CACHE;
        synchronized (map) {
            try {
                dxDJysLV5r = map.get(cls);
                if (dxDJysLV5r == null) {
                    dxDJysLV5r = new C7257DxDJysLV5r(cls, z);
                    map.put(cls, dxDJysLV5r);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return dxDJysLV5r;
    }

    public final C7260OooO00o HISPj7KHQ7(String str) {
        if (str != null) {
            if (this.ignoreCase) {
                str = str.toLowerCase();
            }
            str = str.intern();
        }
        return this.nameToFieldInfoMap.get(str);
    }

    public final boolean Wja3o2vx62() {
        return this.ignoreCase;
    }

    public final boolean eyd3OXAZgV() {
        return this.clazz.isEnum();
    }
}
