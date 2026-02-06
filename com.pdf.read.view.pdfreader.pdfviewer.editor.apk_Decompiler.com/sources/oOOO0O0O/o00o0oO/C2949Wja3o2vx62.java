package oOOO0O0O.o00o0oo;

import androidx.work.impl.model.SystemIdInfo;
import androidx.work.impl.model.WorkSpec;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o00o0Oo0.C2830OooO0oo;
import oOOO0O0O.o00o0oO.C2893OooO;
import oOOO0O0O.o00o0oO.C2894OooO00o;
import oOOO0O0O.o00o0oO.C2895OooO0O0;
import oOOO0O0O.o00o0oO.C2902OooOO0;
import oOOO0O0O.o00o0oO.C2906SJowARcXwM;
import oOOO0O0O.o00o0oO.C2908cWbN6pumKk;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8258OooOO0;

/* renamed from: oOOO0O0O.o00o0oo.Wja3o2vx62  reason: case insensitive filesystem */
public abstract class C2949Wja3o2vx62 {
    /* access modifiers changed from: private */
    public static final String TAG;

    static {
        String OyIbF7L6XB = C2830OooO0oo.OyIbF7L6XB("DiagnosticsWrkr");
        C8255OooO0o0.OooOO0o(OyIbF7L6XB, "tagWithPrefix(\"DiagnosticsWrkr\")");
        TAG = OyIbF7L6XB;
    }

    public static final String Wja3o2vx62(C2894OooO00o oooO00o, C2893OooO oooO, C2908cWbN6pumKk cwbn6pumkk, ArrayList arrayList) {
        StringBuilder sb = new StringBuilder("\n Id \t Class Name\t Job Id\t State\t Unique Name\t Tags\t");
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            WorkSpec workSpec = (WorkSpec) it2.next();
            SystemIdInfo Wja3o2vx62 = ((C2906SJowARcXwM) cwbn6pumkk).Wja3o2vx62(C8258OooOO0.OooOo0O(workSpec));
            Integer valueOf = Wja3o2vx62 != null ? Integer.valueOf(Wja3o2vx62.Wja3o2vx62) : null;
            String str = workSpec.HISPj7KHQ7;
            String o0000O0O = OooOO0.o0000O0O(((C2895OooO0O0) oooO00o).HISPj7KHQ7(str), ",", (String) null, (String) null, (Function1) null, 62);
            String o0000O0O2 = OooOO0.o0000O0O(((C2902OooOO0) oooO).HISPj7KHQ7(str), ",", (String) null, (String) null, (Function1) null, 62);
            StringBuilder OooOOO0 = C2371HISPj7KHQ7.OooOOO0("\n", str, "\t ");
            OooOOO0.append(workSpec.eyd3OXAZgV);
            OooOOO0.append("\t ");
            OooOOO0.append(valueOf);
            OooOOO0.append("\t ");
            OooOOO0.append(workSpec.Wja3o2vx62.name());
            OooOOO0.append("\t ");
            OooOOO0.append(o0000O0O);
            OooOOO0.append("\t ");
            OooOOO0.append(o0000O0O2);
            OooOOO0.append(9);
            sb.append(OooOOO0.toString());
        }
        String sb2 = sb.toString();
        C8255OooO0o0.OooOO0o(sb2, "StringBuilder().apply(builderAction).toString()");
        return sb2;
    }
}
