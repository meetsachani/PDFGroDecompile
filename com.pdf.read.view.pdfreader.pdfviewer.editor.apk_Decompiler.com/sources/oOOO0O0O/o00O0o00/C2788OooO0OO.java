package oOOO0O0O.o00o0O00;

import com.google.android.gms.ads.mediation.MediationConfiguration;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8267cWbN6pumKk;

/* renamed from: oOOO0O0O.o00o0O00.OooO0OO  reason: case insensitive filesystem */
public final class C2788OooO0OO extends C2787OooO0O0 {
    private final Function1<Object, Boolean> predicate;

    public C2788OooO0OO(C8267cWbN6pumKk cwbn6pumkk, Function1 function1) {
        super(cwbn6pumkk);
        this.predicate = function1;
    }

    public final boolean HISPj7KHQ7(Object obj, Object obj2) {
        C8255OooO0o0.OooOOO0(obj, "obj");
        C8255OooO0o0.OooOOO0(obj2, MediationConfiguration.CUSTOM_EVENT_SERVER_PARAMETER_FIELD);
        return this.predicate.invoke(obj2).booleanValue();
    }

    public final int hashCode() {
        return this.predicate.hashCode();
    }

    public final String toString() {
        return this.predicate.toString();
    }
}
