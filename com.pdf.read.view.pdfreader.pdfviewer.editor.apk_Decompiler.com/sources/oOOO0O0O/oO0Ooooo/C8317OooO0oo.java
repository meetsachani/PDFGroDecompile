package oOOO0O0O.oO0oOOoo;

import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0oOOoo.OooO0oo  reason: case insensitive filesystem */
public final class C8317OooO0oo implements C8310OooO00o {
    /* access modifiers changed from: private */
    @NotNull
    public final Function1<Object, Boolean> predicate;
    /* access modifiers changed from: private */
    @NotNull
    public final C8310OooO00o sequence;

    public C8317OooO0oo(C8310OooO00o oooO00o, Function1 function1) {
        this.sequence = oooO00o;
        this.predicate = function1;
    }

    public final Iterator iterator() {
        return new C8316OooO0oO(this);
    }
}
