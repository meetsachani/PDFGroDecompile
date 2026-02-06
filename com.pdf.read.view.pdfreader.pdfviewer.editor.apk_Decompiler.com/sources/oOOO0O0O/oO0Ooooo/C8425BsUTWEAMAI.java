package oOOO0O0O.oO0oOoOo;

import oOOO0O0O.oO0oo00O.C8569OooOOOo;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0oOoOo.BsUTWEAMAI  reason: case insensitive filesystem */
public abstract class C8425BsUTWEAMAI {
    private static final int MAGIC = -1640531527;
    @NotNull
    private static final C8429OooO0O0 MARKED_NULL = new C8429OooO0O0((Object) null);
    @NotNull
    private static final C8429OooO0O0 MARKED_TRUE = new C8429OooO0O0(Boolean.TRUE);
    private static final int MIN_CAPACITY = 16;
    /* access modifiers changed from: private */
    @NotNull
    public static final C8569OooOOOo REHASH = new C8569OooOOOo("REHASH");

    public static final C8429OooO0O0 Wja3o2vx62(Object obj) {
        return obj == null ? MARKED_NULL : obj.equals(Boolean.TRUE) ? MARKED_TRUE : new C8429OooO0O0(obj);
    }
}
