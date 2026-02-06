package oOOO0O0O.oO0oOOoo;

import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0oOOoo.cWbN6pumKk  reason: case insensitive filesystem */
public final class C8323cWbN6pumKk implements C8310OooO00o {
    /* access modifiers changed from: private */
    @NotNull
    public final Function1<Object, Boolean> predicate;
    /* access modifiers changed from: private */
    public final boolean sendWhen;
    /* access modifiers changed from: private */
    @NotNull
    public final C8310OooO00o sequence;

    public C8323cWbN6pumKk(C8318OooOO0 oooOO0, boolean z, Function1 function1) {
        this.sequence = oooOO0;
        this.sendWhen = z;
        this.predicate = function1;
    }

    public final Iterator iterator() {
        return new C8320R7N8DF4OVS(this);
    }
}
