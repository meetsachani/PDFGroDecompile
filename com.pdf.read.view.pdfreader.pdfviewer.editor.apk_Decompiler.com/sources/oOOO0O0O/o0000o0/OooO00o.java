package oOOO0O0O.o0000o0;

import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class OooO00o implements OyIbF7L6XB {
    /* access modifiers changed from: private */
    public static AtomicInteger lastIdentifier = new AtomicInteger(0);
    private final int id;
    private final cWbN6pumKk semanticsConfiguration;

    public OooO00o(int i, boolean z, boolean z2, Function1 function1) {
        C8255OooO0o0.OooOOO0(function1, "properties");
        this.id = i;
        cWbN6pumKk cwbn6pumkk = new cWbN6pumKk();
        cwbn6pumkk.OooO0o(z);
        cwbn6pumkk.OooO0o0(z2);
        function1.invoke(cwbn6pumkk);
        this.semanticsConfiguration = cwbn6pumkk;
    }

    public final cWbN6pumKk OooO0O0() {
        return this.semanticsConfiguration;
    }

    public final int SJowARcXwM() {
        return this.id;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OooO00o)) {
            return false;
        }
        OooO00o oooO00o = (OooO00o) obj;
        return this.id == oooO00o.id && C8255OooO0o0.OooO0o(this.semanticsConfiguration, oooO00o.semanticsConfiguration);
    }

    public final int hashCode() {
        return Integer.hashCode(this.id) + (this.semanticsConfiguration.hashCode() * 31);
    }
}
