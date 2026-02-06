package oOOO0O0O.o0OO0o00;

import android.util.Log;
import com.five_corp.ad.internal.n;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public final class cWbN6pumKk {
    public final n HISPj7KHQ7;
    public final String Wja3o2vx62;
    public final Throwable eyd3OXAZgV;

    public cWbN6pumKk(n nVar, String str, Throwable th) {
        this.HISPj7KHQ7 = nVar;
        this.Wja3o2vx62 = str;
        this.eyd3OXAZgV = th;
    }

    public final String HISPj7KHQ7() {
        String name = this.HISPj7KHQ7.name();
        String valueOf = String.valueOf(this.Wja3o2vx62);
        return C2371HISPj7KHQ7.OooO0oO(OooOOO0.OooO0oo("DetailedErrorCode: ", name, ", information: ", valueOf, ", exception: "), Log.getStackTraceString(this.eyd3OXAZgV), ", cause: null");
    }
}
