package oOOO0O0O.oO0oOOoo;

import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0oOOoo.OooOO0  reason: case insensitive filesystem */
public final class C8318OooOO0 implements C8310OooO00o {
    /* access modifiers changed from: private */
    @NotNull
    public final C8310OooO00o sequence;
    /* access modifiers changed from: private */
    @NotNull
    public final Function1<Object, Object> transformer;

    public C8318OooOO0(C8310OooO00o oooO00o, Function1 function1) {
        C8255OooO0o0.OooOOO0(oooO00o, "sequence");
        C8255OooO0o0.OooOOO0(function1, "transformer");
        this.sequence = oooO00o;
        this.transformer = function1;
    }

    public final Iterator iterator() {
        return new C8309OooO(this);
    }
}
