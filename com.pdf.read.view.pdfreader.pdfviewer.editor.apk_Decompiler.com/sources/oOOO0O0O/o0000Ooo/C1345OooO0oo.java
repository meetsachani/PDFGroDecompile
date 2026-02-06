package oOOO0O0O.o0000oOo;

import androidx.datastore.preferences.protobuf.DescriptorProtos$Edition;
import com.google.logging.type.LogSeverity;
import java.util.List;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oO0.OooOO0O;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0000oOo.OooO0oo  reason: case insensitive filesystem */
public final class C1345OooO0oo implements Comparable {
    private static final C1345OooO0oo Black;
    /* access modifiers changed from: private */
    public static final C1345OooO0oo Bold;
    private static final C1345OooO0oo ExtraBold;
    private static final C1345OooO0oo ExtraLight;
    /* access modifiers changed from: private */
    public static final C1345OooO0oo Light;
    /* access modifiers changed from: private */
    public static final C1345OooO0oo Medium;
    /* access modifiers changed from: private */
    public static final C1345OooO0oo Normal;
    private static final C1345OooO0oo SemiBold;
    private static final C1345OooO0oo Thin;
    private static final C1345OooO0oo W100;
    private static final C1345OooO0oo W200;
    private static final C1345OooO0oo W300;
    private static final C1345OooO0oo W400;
    private static final C1345OooO0oo W500;
    /* access modifiers changed from: private */
    public static final C1345OooO0oo W600;
    private static final C1345OooO0oo W700;
    private static final C1345OooO0oo W800;
    private static final C1345OooO0oo W900;
    public static final /* synthetic */ int o0000OO0 = 0;
    private static final List<C1345OooO0oo> values;
    private final int weight;

    static {
        C1345OooO0oo oooO0oo = new C1345OooO0oo(100);
        W100 = oooO0oo;
        C1345OooO0oo oooO0oo2 = new C1345OooO0oo(200);
        W200 = oooO0oo2;
        C1345OooO0oo oooO0oo3 = new C1345OooO0oo(LogSeverity.NOTICE_VALUE);
        W300 = oooO0oo3;
        C1345OooO0oo oooO0oo4 = new C1345OooO0oo(400);
        W400 = oooO0oo4;
        C1345OooO0oo oooO0oo5 = new C1345OooO0oo(500);
        W500 = oooO0oo5;
        C1345OooO0oo oooO0oo6 = new C1345OooO0oo(600);
        W600 = oooO0oo6;
        C1345OooO0oo oooO0oo7 = new C1345OooO0oo(700);
        W700 = oooO0oo7;
        C1345OooO0oo oooO0oo8 = new C1345OooO0oo(LogSeverity.EMERGENCY_VALUE);
        W800 = oooO0oo8;
        C1345OooO0oo oooO0oo9 = new C1345OooO0oo(DescriptorProtos$Edition.EDITION_LEGACY_VALUE);
        W900 = oooO0oo9;
        Thin = oooO0oo;
        ExtraLight = oooO0oo2;
        Light = oooO0oo3;
        Normal = oooO0oo4;
        Medium = oooO0oo5;
        SemiBold = oooO0oo6;
        Bold = oooO0oo7;
        ExtraBold = oooO0oo8;
        Black = oooO0oo9;
        values = OooOO0O.o00Ooo(oooO0oo, oooO0oo2, oooO0oo3, oooO0oo4, oooO0oo5, oooO0oo6, oooO0oo7, oooO0oo8, oooO0oo9);
    }

    public C1345OooO0oo(int i) {
        this.weight = i;
        if (1 > i || i >= 1001) {
            throw new IllegalArgumentException(C2371HISPj7KHQ7.cWbN6pumKk(i, "Font weight can be in range [1, 1000]. Current value: ").toString());
        }
    }

    /* renamed from: R7N8DF4OVS */
    public final int compareTo(C1345OooO0oo oooO0oo) {
        C8255OooO0o0.OooOOO0(oooO0oo, "other");
        return C8255OooO0o0.OooOOo(this.weight, oooO0oo.weight);
    }

    public final int cWbN6pumKk() {
        return this.weight;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1345OooO0oo) && this.weight == ((C1345OooO0oo) obj).weight;
    }

    public final int hashCode() {
        return this.weight;
    }

    public final String toString() {
        return C2371HISPj7KHQ7.OooO0Oo(new StringBuilder("FontWeight(weight="), this.weight, ')');
    }
}
