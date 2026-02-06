package oOOO0O0O.o0O0ooO;

import android.content.Context;
import android.database.Cursor;
import oOOO0O0O.HISPj7KHQ7.Wja3o2vx62;
import oOOO0O0O.o000OoOO.C1464eyd3OXAZgV;
import oOOO0O0O.o00O0000.eyd3OXAZgV;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public abstract class BsUTWEAMAI {
    public boolean BsUTWEAMAI;
    public boolean DxDJysLV5r;
    public int HISPj7KHQ7;
    public boolean R7N8DF4OVS;
    public boolean SJowARcXwM;
    public eyd3OXAZgV Wja3o2vx62;
    public boolean cWbN6pumKk;
    public Context eyd3OXAZgV;

    public final void HISPj7KHQ7() {
        Wja3o2vx62 wja3o2vx62 = (Wja3o2vx62) this;
        if (wja3o2vx62.OyIbF7L6XB != null) {
            if (!wja3o2vx62.DxDJysLV5r) {
                wja3o2vx62.cWbN6pumKk = true;
            }
            if (wja3o2vx62.OooO00o != null) {
                wja3o2vx62.OyIbF7L6XB.getClass();
                wja3o2vx62.OyIbF7L6XB = null;
                return;
            }
            wja3o2vx62.OyIbF7L6XB.getClass();
            if (wja3o2vx62.OyIbF7L6XB.HISPj7KHQ7()) {
                wja3o2vx62.OooO00o = wja3o2vx62.OyIbF7L6XB;
                eyd3OXAZgV eyd3oxazgv = (eyd3OXAZgV) wja3o2vx62;
                synchronized (eyd3oxazgv) {
                    try {
                        C1464eyd3OXAZgV eyd3oxazgv2 = eyd3oxazgv.OooO;
                        if (eyd3oxazgv2 != null) {
                            eyd3oxazgv2.HISPj7KHQ7();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            wja3o2vx62.OyIbF7L6XB = null;
        }
    }

    public final void Wja3o2vx62() {
        eyd3OXAZgV eyd3oxazgv = (eyd3OXAZgV) this;
        eyd3oxazgv.HISPj7KHQ7();
        Cursor cursor = eyd3oxazgv.OooO0oo;
        if (cursor != null && !cursor.isClosed()) {
            eyd3oxazgv.OooO0oo.close();
        }
        eyd3oxazgv.OooO0oo = null;
        this.R7N8DF4OVS = true;
        this.DxDJysLV5r = false;
        this.BsUTWEAMAI = false;
        this.cWbN6pumKk = false;
        this.SJowARcXwM = false;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(64);
        Wja3o2vx62.OooO0oO(this, sb);
        sb.append(" id=");
        return C2371HISPj7KHQ7.OooO0o0(sb, this.HISPj7KHQ7, "}");
    }
}
