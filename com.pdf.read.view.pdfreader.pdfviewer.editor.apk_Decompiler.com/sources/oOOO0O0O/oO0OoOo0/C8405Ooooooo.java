package oOOO0O0O.oO0oOoO0;

import oOOO0O0O.oO0oo00O.C8569OooOOOo;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0oOoO0.Ooooooo  reason: case insensitive filesystem */
public abstract class C8405Ooooooo {
    /* access modifiers changed from: private */
    @NotNull
    public static final C8569OooOOOo COMPLETING_ALREADY = new C8569OooOOOo("COMPLETING_ALREADY");
    /* access modifiers changed from: private */
    @NotNull
    public static final C8569OooOOOo COMPLETING_RETRY = new C8569OooOOOo("COMPLETING_RETRY");
    /* access modifiers changed from: private */
    @NotNull
    public static final C8377Oooo0 EMPTY_ACTIVE = new C8377Oooo0(true);
    /* access modifiers changed from: private */
    @NotNull
    public static final C8377Oooo0 EMPTY_NEW = new C8377Oooo0(false);
    private static final int FALSE = 0;
    public static final C8569OooOOOo HISPj7KHQ7 = new C8569OooOOOo("COMPLETING_WAITING_CHILDREN");
    private static final int RETRY = -1;
    /* access modifiers changed from: private */
    @NotNull
    public static final C8569OooOOOo SEALED = new C8569OooOOOo("SEALED");
    /* access modifiers changed from: private */
    @NotNull
    public static final C8569OooOOOo TOO_LATE_TO_CANCEL = new C8569OooOOOo("TOO_LATE_TO_CANCEL");
    private static final int TRUE = 1;

    public static final Object cWbN6pumKk(Object obj) {
        C8391OoooOO0 ooooOO0;
        C8412o000oOoO o000oooo = obj instanceof C8412o000oOoO ? (C8412o000oOoO) obj : null;
        return (o000oooo == null || (ooooOO0 = o000oooo.HISPj7KHQ7) == null) ? obj : ooooOO0;
    }
}
