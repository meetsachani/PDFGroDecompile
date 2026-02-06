package oOOO0O0O.o000oOoo;

import java.util.Collections;
import java.util.Map;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

/* renamed from: oOOO0O0O.o000oOoo.OooOOOo  reason: case insensitive filesystem */
public final class C1688OooOOOo {
    public static final C1688OooOOOo HISPj7KHQ7 = new C1688OooOOOo();
    private static volatile boolean eagerlyParseMessageSets = false;
    private static volatile C1688OooOOOo emptyRegistry;
    private final Map<C1687OooOOOO, Object> extensionsByNumber = Collections.emptyMap();

    public static C1688OooOOOo Wja3o2vx62() {
        int i = C1726Ooooo0o.HISPj7KHQ7;
        C1688OooOOOo oooOOOo = emptyRegistry;
        if (oooOOOo == null) {
            synchronized (C1688OooOOOo.class) {
                try {
                    oooOOOo = emptyRegistry;
                    if (oooOOOo == null) {
                        Class cls = C1685OooOOO.HISPj7KHQ7;
                        C1688OooOOOo oooOOOo2 = null;
                        if (cls != null) {
                            try {
                                oooOOOo2 = (C1688OooOOOo) cls.getDeclaredMethod("getEmptyRegistry", (Class[]) null).invoke((Object) null, (Object[]) null);
                            } catch (Exception unused) {
                            }
                        }
                        if (oooOOOo2 == null) {
                            oooOOOo2 = HISPj7KHQ7;
                        }
                        emptyRegistry = oooOOOo2;
                        oooOOOo = oooOOOo2;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return oooOOOo;
    }

    public final void HISPj7KHQ7(C1740o000oOoO o000oooo, int i) {
        C2371HISPj7KHQ7.OooOo00(this.extensionsByNumber.get(new C1687OooOOOO(o000oooo, i)));
    }
}
