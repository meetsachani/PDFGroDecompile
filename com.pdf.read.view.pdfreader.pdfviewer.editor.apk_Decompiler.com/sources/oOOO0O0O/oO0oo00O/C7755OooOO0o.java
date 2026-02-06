package oOOO0O0O.oO0OO00O;

import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0OO00O.OooOO0o  reason: case insensitive filesystem */
public final class C7755OooOO0o {
    @NotNull
    public static final C7755OooOO0o INSTANCE = new C7755OooOO0o();

    private C7755OooOO0o() {
    }

    public static /* synthetic */ boolean isInRange$default(C7755OooOO0o oooOO0o, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 4) != 0) {
            i3 = Integer.MAX_VALUE;
        }
        return oooOO0o.isInRange(i, i2, i3);
    }

    public final boolean isInRange(int i, int i2, int i3) {
        return i2 <= i && i <= i3;
    }

    public static /* synthetic */ boolean isInRange$default(C7755OooOO0o oooOO0o, float f, float f2, float f3, int i, Object obj) {
        if ((i & 4) != 0) {
            f3 = Float.MAX_VALUE;
        }
        return oooOO0o.isInRange(f, f2, f3);
    }

    public final boolean isInRange(float f, float f2, float f3) {
        return f2 <= f && f <= f3;
    }
}
