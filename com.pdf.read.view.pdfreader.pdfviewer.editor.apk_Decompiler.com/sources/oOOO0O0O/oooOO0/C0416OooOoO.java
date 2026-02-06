package oOOO0O0O.OooOO0;

import com.moloco.sdk.acm.db.HISPj7KHQ7;
import java.io.PrintWriter;
import oOOO0O0O.OooOo0.C0438OooO;
import oOOO0O0O.R7N8DF4OVS.OooO00o;
import oOOO0O0O.R7N8DF4OVS.OyIbF7L6XB;
import oOOO0O0O.R7N8DF4OVS.SJowARcXwM;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

/* renamed from: oOOO0O0O.OooOO0.OooOoO  reason: case insensitive filesystem */
public final class C0416OooOoO {
    private static final SJowARcXwM FACTORY = new HISPj7KHQ7(14);
    private boolean mCreatingLoader = false;
    private C0438OooO mLoaders = new C0438OooO();

    public static C0416OooOoO Wja3o2vx62(OooO00o oooO00o) {
        return new OyIbF7L6XB(oooO00o, FACTORY).HISPj7KHQ7();
    }

    public final void DxDJysLV5r() {
        if (this.mLoaders.OooO00o() <= 0) {
            this.mLoaders.Wja3o2vx62();
        } else {
            C2371HISPj7KHQ7.OooOo00(this.mLoaders.OooO0O0(0));
            throw null;
        }
    }

    public final void HISPj7KHQ7(String str, PrintWriter printWriter) {
        if (this.mLoaders.OooO00o() > 0) {
            printWriter.print(str);
            printWriter.println("Loaders:");
            if (this.mLoaders.OooO00o() > 0) {
                C2371HISPj7KHQ7.OooOo00(this.mLoaders.OooO0O0(0));
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(this.mLoaders.cWbN6pumKk(0));
                printWriter.print(": ");
                throw null;
            }
        }
    }

    public final void eyd3OXAZgV() {
        if (this.mLoaders.OooO00o() > 0) {
            C2371HISPj7KHQ7.OooOo00(this.mLoaders.OooO0O0(0));
            throw null;
        }
    }
}
