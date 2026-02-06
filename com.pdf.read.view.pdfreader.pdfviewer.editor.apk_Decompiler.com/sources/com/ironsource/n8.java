package com.ironsource;

import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class n8 {
    private final boolean a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private final p8 f5018b;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        /* JADX WARNING: Can't wrap try/catch for region: R(9:0|1|2|3|4|5|6|7|9) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
        static {
            /*
                com.ironsource.p8[] r0 = com.ironsource.p8.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.ironsource.p8 r1 = com.ironsource.p8.Delivery     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                com.ironsource.p8 r1 = com.ironsource.p8.Pacing     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                com.ironsource.p8 r1 = com.ironsource.p8.ShowCount     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ironsource.n8.a.<clinit>():void");
        }
    }

    public n8(boolean z, @Nullable p8 p8Var) {
        this.a = z;
        this.f5018b = p8Var;
    }

    public static /* synthetic */ n8 a(n8 n8Var, boolean z, p8 p8Var, int i, Object obj) {
        if ((i & 1) != 0) {
            z = n8Var.a;
        }
        if ((i & 2) != 0) {
            p8Var = n8Var.f5018b;
        }
        return n8Var.a(z, p8Var);
    }

    @Nullable
    public final p8 b() {
        return this.f5018b;
    }

    @Nullable
    public final p8 c() {
        return this.f5018b;
    }

    public final boolean d() {
        return this.a;
    }

    @Nullable
    public final String e() {
        p8 p8Var = this.f5018b;
        int i = p8Var == null ? -1 : a.a[p8Var.ordinal()];
        if (i == 1) {
            return "Placement delivery is false";
        }
        if (i == 2) {
            return "In pacing mode";
        }
        if (i != 3) {
            return null;
        }
        return "Max ad cap reached";
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n8)) {
            return false;
        }
        n8 n8Var = (n8) obj;
        return this.a == n8Var.a && this.f5018b == n8Var.f5018b;
    }

    public int hashCode() {
        boolean z = this.a;
        if (z) {
            z = true;
        }
        int i = (z ? 1 : 0) * true;
        p8 p8Var = this.f5018b;
        return i + (p8Var == null ? 0 : p8Var.hashCode());
    }

    @NotNull
    public String toString() {
        return "CappingStatus(isCapped=" + this.a + " reason=" + this.f5018b + ')';
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n8(boolean z, p8 p8Var, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
        this(z, (i & 2) != 0 ? null : p8Var);
    }

    @NotNull
    public final n8 a(boolean z, @Nullable p8 p8Var) {
        return new n8(z, p8Var);
    }

    public final boolean a() {
        return this.a;
    }
}
