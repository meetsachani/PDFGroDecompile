package com.ironsource;

import android.content.Context;
import kotlin.NoWhenBranchMatchedException;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ca implements uf {

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        /* JADX WARNING: Can't wrap try/catch for region: R(11:0|1|2|3|4|5|6|7|8|9|11) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0022 */
        static {
            /*
                com.ironsource.y9[] r0 = com.ironsource.y9.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.ironsource.y9 r1 = com.ironsource.y9.IADS     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                com.ironsource.y9 r1 = com.ironsource.y9.UADS     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                com.ironsource.y9 r1 = com.ironsource.y9.SHARED     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                com.ironsource.y9 r1 = com.ironsource.y9.NONE     // Catch:{ NoSuchFieldError -> 0x002b }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x002b }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x002b }
            L_0x002b:
                a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ironsource.ca.a.<clinit>():void");
        }
    }

    @Nullable
    public ea a(@NotNull Context context, @NotNull y9 y9Var) {
        ba baVar;
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(y9Var, "source");
        int i = a.a[y9Var.ordinal()];
        if (i == 1) {
            baVar = new ba(context, da.f4697b);
        } else if (i == 2) {
            baVar = new ba(context, da.a);
        } else if (i == 3) {
            baVar = new ba(context, da.c);
        } else if (i == 4) {
            return null;
        } else {
            throw new NoWhenBranchMatchedException();
        }
        return baVar;
    }
}
