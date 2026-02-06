package oOOO0O0O.oO0oo00O;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.ServiceConfigurationError;
import kotlinx.coroutines.android.AndroidDispatcherFactory;
import oOOO0O0O.oO0oOOoo.C8313OooO0Oo;
import oOOO0O0O.oO0oOoO0.o00O0O;

/* renamed from: oOOO0O0O.oO0oo00O.OooO0oo  reason: case insensitive filesystem */
public abstract class C8562OooO0oo {
    private static final boolean FAST_SERVICE_LOADER_ENABLED = false;
    public static final o00O0O HISPj7KHQ7;

    static {
        String str;
        int i = C8571OooOOo0.HISPj7KHQ7;
        Object obj = null;
        try {
            str = System.getProperty("kotlinx.coroutines.fast.service.loader");
        } catch (SecurityException unused) {
            str = null;
        }
        if (str != null) {
            Boolean.parseBoolean(str);
        }
        try {
            List OooO0O0 = C8313OooO0Oo.OooO0O0(C8313OooO0Oo.Wja3o2vx62(Arrays.asList(new C8561OooO0oO[]{new AndroidDispatcherFactory()}).iterator()));
            Iterator it2 = OooO0O0.iterator();
            if (it2.hasNext()) {
                obj = it2.next();
                if (it2.hasNext()) {
                    int eyd3OXAZgV = ((C8561OooO0oO) obj).eyd3OXAZgV();
                    do {
                        Object next = it2.next();
                        int eyd3OXAZgV2 = ((C8561OooO0oO) next).eyd3OXAZgV();
                        if (eyd3OXAZgV < eyd3OXAZgV2) {
                            obj = next;
                            eyd3OXAZgV = eyd3OXAZgV2;
                        }
                    } while (it2.hasNext());
                }
            }
            C8561OooO0oO oooO0oO = (C8561OooO0oO) obj;
            if (oooO0oO != null) {
                try {
                    o00O0O Wja3o2vx62 = oooO0oO.Wja3o2vx62(OooO0O0);
                    if (Wja3o2vx62 != null) {
                        HISPj7KHQ7 = Wja3o2vx62;
                        return;
                    }
                } catch (Throwable th) {
                    oooO0oO.HISPj7KHQ7();
                    throw th;
                }
            }
            throw new IllegalStateException("Module with the Main dispatcher is missing. Add dependency providing the Main dispatcher, e.g. 'kotlinx-coroutines-android' and ensure it has the same version as 'kotlinx-coroutines-core'");
        } catch (Throwable th2) {
            throw new ServiceConfigurationError(th2.getMessage(), th2);
        }
    }
}
