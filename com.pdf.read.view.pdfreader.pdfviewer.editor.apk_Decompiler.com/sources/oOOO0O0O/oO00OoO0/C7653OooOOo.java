package oOOO0O0O.oO00ooo0;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.logging.Logger;
import oOOO0O0O.oOo0000O.C9719o00O0Oo;
import oOOO0O0O.oOo000oo.C9753Wja3o2vx62;

/* renamed from: oOOO0O0O.oO00ooo0.OooOOo  reason: case insensitive filesystem */
public abstract class C7653OooOOo {
    private static final Logger log = Logger.getLogger(C7653OooOOo.class.getName());

    public static byte[][] HISPj7KHQ7(ArrayList arrayList) {
        byte[][] bArr = new byte[(arrayList.size() * 2)][];
        Iterator it2 = arrayList.iterator();
        int i = 0;
        while (it2.hasNext()) {
            C9753Wja3o2vx62 wja3o2vx62 = (C9753Wja3o2vx62) it2.next();
            int i2 = i + 1;
            bArr[i] = wja3o2vx62.HISPj7KHQ7.toByteArray();
            i += 2;
            bArr[i2] = wja3o2vx62.Wja3o2vx62.toByteArray();
        }
        return C9719o00O0Oo.eyd3OXAZgV(bArr);
    }
}
