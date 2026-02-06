package androidx.compose.ui.node;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o0000OOo.C1209OooOo0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class OwnerSnapshotObserver$clearInvalidObservations$1 extends Lambda implements Function1<Object, Boolean> {
    public static final OwnerSnapshotObserver$clearInvalidObservations$1 INSTANCE = new OwnerSnapshotObserver$clearInvalidObservations$1();

    public OwnerSnapshotObserver$clearInvalidObservations$1() {
        super(1);
    }

    public final Boolean invoke(Object obj) {
        C8255OooO0o0.OooOOO0(obj, "it");
        return Boolean.valueOf(!((C1209OooOo0o) obj).OooOoo0());
    }
}
