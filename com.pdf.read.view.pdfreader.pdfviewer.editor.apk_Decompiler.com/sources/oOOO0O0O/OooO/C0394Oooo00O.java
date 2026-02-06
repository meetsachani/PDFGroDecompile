package oOOO0O0O.OooO;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

/* renamed from: oOOO0O0O.OooO.Oooo00O  reason: case insensitive filesystem */
public final class C0394Oooo00O {
    public final HashMap HISPj7KHQ7 = new HashMap();
    public View Wja3o2vx62;
    public final ArrayList eyd3OXAZgV = new ArrayList();

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0394Oooo00O)) {
            return false;
        }
        C0394Oooo00O oooo00O = (C0394Oooo00O) obj;
        return this.Wja3o2vx62 == oooo00O.Wja3o2vx62 && this.HISPj7KHQ7.equals(oooo00O.HISPj7KHQ7);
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
