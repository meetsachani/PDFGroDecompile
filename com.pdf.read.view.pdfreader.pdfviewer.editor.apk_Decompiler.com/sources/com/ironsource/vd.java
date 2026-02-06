package com.ironsource;

import android.app.Activity;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.NoWhenBranchMatchedException;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface vd {

    public static final class a {
        @NotNull
        private final c a;

        public a(@NotNull c cVar) {
            C8255OooO0o0.OooOOO0(cVar, "strategyType");
            this.a = cVar;
        }

        public static /* synthetic */ a a(a aVar, c cVar, int i, Object obj) {
            if ((i & 1) != 0) {
                cVar = aVar.a;
            }
            return aVar.a(cVar);
        }

        @NotNull
        public final c b() {
            return this.a;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && this.a == ((a) obj).a;
        }

        public int hashCode() {
            return this.a.hashCode();
        }

        @NotNull
        public String toString() {
            return "Config(strategyType=" + this.a + ')';
        }

        @NotNull
        public final a a(@NotNull c cVar) {
            C8255OooO0o0.OooOOO0(cVar, "strategyType");
            return new a(cVar);
        }

        @NotNull
        public final c a() {
            return this.a;
        }
    }

    public static final class b {

        public /* synthetic */ class a {
            public static final /* synthetic */ int[] a;

            /* JADX WARNING: Can't wrap try/catch for region: R(9:0|1|2|3|4|5|6|7|9) */
            /* JADX WARNING: Failed to process nested try/catch */
            /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
            /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
            static {
                /*
                    com.ironsource.vd$c[] r0 = com.ironsource.vd.c.values()
                    int r0 = r0.length
                    int[] r0 = new int[r0]
                    com.ironsource.vd$c r1 = com.ironsource.vd.c.SINGLE     // Catch:{ NoSuchFieldError -> 0x0010 }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                    r2 = 1
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
                L_0x0010:
                    com.ironsource.vd$c r1 = com.ironsource.vd.c.PROGRESSIVE_ON_SHOW_SUCCESS     // Catch:{ NoSuchFieldError -> 0x0019 }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                    r2 = 2
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
                L_0x0019:
                    com.ironsource.vd$c r1 = com.ironsource.vd.c.PROGRESSIVE_ON_LOAD_SUCCESS     // Catch:{ NoSuchFieldError -> 0x0022 }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                    r2 = 3
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
                L_0x0022:
                    a = r0
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ironsource.vd.b.a.<clinit>():void");
            }
        }

        @NotNull
        public final vd a(@NotNull m1 m1Var, @NotNull a aVar, @NotNull rd rdVar, @NotNull td tdVar, @NotNull ud udVar) {
            C8255OooO0o0.OooOOO0(m1Var, "adTools");
            C8255OooO0o0.OooOOO0(aVar, "config");
            C8255OooO0o0.OooOOO0(rdVar, "fullscreenAdUnitFactory");
            C8255OooO0o0.OooOOO0(tdVar, "fullscreenAdUnitListener");
            C8255OooO0o0.OooOOO0(udVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
            int i = a.a[aVar.b().ordinal()];
            if (i == 1) {
                return new je(m1Var, aVar, rdVar, tdVar, udVar);
            }
            if (i == 2) {
                return new ce(m1Var, rdVar, tdVar, udVar);
            }
            if (i == 3) {
                return new wd(m1Var, rdVar, tdVar, udVar);
            }
            throw new NoWhenBranchMatchedException();
        }
    }

    public enum c {
        SINGLE("Single"),
        PROGRESSIVE_ON_SHOW_SUCCESS("OnShowSuccess"),
        PROGRESSIVE_ON_LOAD_SUCCESS("OnLoadSuccess");
        
        @NotNull
        private final String a;

        private c(String str) {
            this.a = str;
        }

        @NotNull
        public final String b() {
            return this.a;
        }
    }

    void a(@NotNull Activity activity);

    void loadAd();
}
