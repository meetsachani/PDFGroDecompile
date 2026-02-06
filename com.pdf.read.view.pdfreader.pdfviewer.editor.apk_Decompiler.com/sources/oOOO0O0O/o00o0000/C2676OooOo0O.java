package oOOO0O0O.o00o0000;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

/* renamed from: oOOO0O0O.o00o0000.OooOo0O  reason: case insensitive filesystem */
public final class C2676OooOo0O {
    public final HashMap HISPj7KHQ7 = new HashMap();
    public final View Wja3o2vx62;
    public final ArrayList eyd3OXAZgV = new ArrayList();

    public C2676OooOo0O(View view) {
        this.Wja3o2vx62 = view;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0004, code lost:
        r3 = (oOOO0O0O.o00o0000.C2676OooOo0O) r3;
        r0 = r3.Wja3o2vx62;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean equals(java.lang.Object r3) {
        /*
            r2 = this;
            boolean r0 = r3 instanceof oOOO0O0O.o00o0000.C2676OooOo0O
            if (r0 == 0) goto L_0x0018
            oOOO0O0O.o00o0000.OooOo0O r3 = (oOOO0O0O.o00o0000.C2676OooOo0O) r3
            android.view.View r0 = r3.Wja3o2vx62
            android.view.View r1 = r2.Wja3o2vx62
            if (r1 != r0) goto L_0x0018
            java.util.HashMap r0 = r2.HISPj7KHQ7
            java.util.HashMap r3 = r3.HISPj7KHQ7
            boolean r3 = r0.equals(r3)
            if (r3 == 0) goto L_0x0018
            r3 = 1
            return r3
        L_0x0018:
            r3 = 0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00o0000.C2676OooOo0O.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        return this.HISPj7KHQ7.hashCode() + (this.Wja3o2vx62.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder OooOO0o = C2371HISPj7KHQ7.OooOO0o("TransitionValues@" + Integer.toHexString(hashCode()) + ":\n", "    view = ");
        OooOO0o.append(this.Wja3o2vx62);
        OooOO0o.append("\n");
        String OyIbF7L6XB = C2371HISPj7KHQ7.OyIbF7L6XB(OooOO0o.toString(), "    values:");
        HashMap hashMap = this.HISPj7KHQ7;
        for (String str : hashMap.keySet()) {
            OyIbF7L6XB = OyIbF7L6XB + "    " + str + ": " + hashMap.get(str) + "\n";
        }
        return OyIbF7L6XB;
    }
}
