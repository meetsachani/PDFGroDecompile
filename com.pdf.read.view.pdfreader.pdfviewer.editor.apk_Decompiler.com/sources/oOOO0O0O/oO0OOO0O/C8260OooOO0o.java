package oOOO0O0O.oO0oOO0O;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.KType;
import kotlin.reflect.KTypeProjection;
import kotlin.reflect.KVariance;
import oOOO0O0O.oO0oOo00.C8331OooO0o0;
import org.slf4j.Marker;

/* renamed from: oOOO0O0O.oO0oOO0O.OooOO0o  reason: case insensitive filesystem */
public final /* synthetic */ class C8260OooOO0o implements Function1 {
    public final /* synthetic */ Object o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C8260OooOO0o(Object obj, int i) {
        this.o0000OO0 = i;
        this.o0000OO = obj;
    }

    public final Object invoke(Object obj) {
        String str;
        switch (this.o0000OO0) {
            case 0:
                KTypeProjection kTypeProjection = (KTypeProjection) obj;
                C8255OooO0o0.OooOOO0(kTypeProjection, "it");
                ((C8261OooOOO) this.o0000OO).getClass();
                if (kTypeProjection.getVariance() == null) {
                    return Marker.ANY_MARKER;
                }
                KType type = kTypeProjection.getType();
                C8261OooOOO oooOOO = type instanceof C8261OooOOO ? (C8261OooOOO) type : null;
                if (oooOOO == null || (str = oooOOO.HISPj7KHQ7(true)) == null) {
                    str = String.valueOf(kTypeProjection.getType());
                }
                KVariance variance = kTypeProjection.getVariance();
                int i = variance == null ? -1 : C8262OooOOO0.HISPj7KHQ7[variance.ordinal()];
                if (i == 1) {
                    return str;
                }
                if (i == 2) {
                    return "in ".concat(str);
                }
                if (i == 3) {
                    return "out ".concat(str);
                }
                throw new NoWhenBranchMatchedException();
            default:
                return ((C8331OooO0o0) this.o0000OO).HISPj7KHQ7(((Integer) obj).intValue());
        }
    }
}
