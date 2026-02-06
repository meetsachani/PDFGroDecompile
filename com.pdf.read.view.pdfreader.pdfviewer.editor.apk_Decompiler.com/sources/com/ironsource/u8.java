package com.ironsource;

import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class u8 {
    @Nullable
    private final bs a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private final uj f5272b;
    @Nullable
    private final u6 c;
    @Nullable
    private final tn d;
    @Nullable
    private final z3 e;
    @Nullable
    private final uv f;
    @Nullable
    private final com.ironsource.mediationsdk.adquality.a g;

    public static final class a {
        @Nullable
        private bs a;
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        private uj f5273b;
        @Nullable
        private u6 c;
        @Nullable
        private tn d;
        @Nullable
        private z3 e;
        @Nullable
        private uv f;
        @Nullable
        private com.ironsource.mediationsdk.adquality.a g;

        public a() {
            this((bs) null, (uj) null, (u6) null, (tn) null, (z3) null, (uv) null, (com.ironsource.mediationsdk.adquality.a) null, 127, (C8263OyIbF7L6XB) null);
        }

        @NotNull
        public final a a(@Nullable bs bsVar) {
            this.a = bsVar;
            return this;
        }

        @Nullable
        public final bs b() {
            return this.a;
        }

        @Nullable
        public final uj c() {
            return this.f5273b;
        }

        @Nullable
        public final u6 d() {
            return this.c;
        }

        @Nullable
        public final tn e() {
            return this.d;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return C8255OooO0o0.OooO0o(this.a, aVar.a) && C8255OooO0o0.OooO0o(this.f5273b, aVar.f5273b) && C8255OooO0o0.OooO0o(this.c, aVar.c) && C8255OooO0o0.OooO0o(this.d, aVar.d) && C8255OooO0o0.OooO0o(this.e, aVar.e) && C8255OooO0o0.OooO0o(this.f, aVar.f) && C8255OooO0o0.OooO0o(this.g, aVar.g);
        }

        @Nullable
        public final z3 f() {
            return this.e;
        }

        @Nullable
        public final uv g() {
            return this.f;
        }

        @Nullable
        public final com.ironsource.mediationsdk.adquality.a h() {
            return this.g;
        }

        public int hashCode() {
            bs bsVar = this.a;
            int i = 0;
            int hashCode = (bsVar == null ? 0 : bsVar.hashCode()) * 31;
            uj ujVar = this.f5273b;
            int hashCode2 = (hashCode + (ujVar == null ? 0 : ujVar.hashCode())) * 31;
            u6 u6Var = this.c;
            int hashCode3 = (hashCode2 + (u6Var == null ? 0 : u6Var.hashCode())) * 31;
            tn tnVar = this.d;
            int hashCode4 = (hashCode3 + (tnVar == null ? 0 : tnVar.hashCode())) * 31;
            z3 z3Var = this.e;
            int hashCode5 = (hashCode4 + (z3Var == null ? 0 : z3Var.hashCode())) * 31;
            uv uvVar = this.f;
            int hashCode6 = (hashCode5 + (uvVar == null ? 0 : uvVar.hashCode())) * 31;
            com.ironsource.mediationsdk.adquality.a aVar = this.g;
            if (aVar != null) {
                i = aVar.hashCode();
            }
            return hashCode6 + i;
        }

        @Nullable
        public final com.ironsource.mediationsdk.adquality.a i() {
            return this.g;
        }

        @Nullable
        public final z3 j() {
            return this.e;
        }

        @Nullable
        public final u6 k() {
            return this.c;
        }

        @Nullable
        public final uj l() {
            return this.f5273b;
        }

        @Nullable
        public final tn m() {
            return this.d;
        }

        @Nullable
        public final bs n() {
            return this.a;
        }

        @Nullable
        public final uv o() {
            return this.f;
        }

        @NotNull
        public String toString() {
            return "Builder(rewardedVideoConfigurations=" + this.a + ", interstitialConfigurations=" + this.f5273b + ", bannerConfigurations=" + this.c + ", nativeAdConfigurations=" + this.d + ", applicationConfigurations=" + this.e + ", testSuiteSettings=" + this.f + ", adQualityConfigurations=" + this.g + ')';
        }

        public a(@Nullable bs bsVar, @Nullable uj ujVar, @Nullable u6 u6Var, @Nullable tn tnVar, @Nullable z3 z3Var, @Nullable uv uvVar, @Nullable com.ironsource.mediationsdk.adquality.a aVar) {
            this.a = bsVar;
            this.f5273b = ujVar;
            this.c = u6Var;
            this.d = tnVar;
            this.e = z3Var;
            this.f = uvVar;
            this.g = aVar;
        }

        @NotNull
        public final a a(@Nullable bs bsVar, @Nullable uj ujVar, @Nullable u6 u6Var, @Nullable tn tnVar, @Nullable z3 z3Var, @Nullable uv uvVar, @Nullable com.ironsource.mediationsdk.adquality.a aVar) {
            return new a(bsVar, ujVar, u6Var, tnVar, z3Var, uvVar, aVar);
        }

        @NotNull
        public final a b(@Nullable uv uvVar) {
            this.f = uvVar;
            return this;
        }

        /* JADX WARNING: Illegal instructions before constructor call */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public /* synthetic */ a(com.ironsource.bs r7, com.ironsource.uj r8, com.ironsource.u6 r9, com.ironsource.tn r10, com.ironsource.z3 r11, com.ironsource.uv r12, com.ironsource.mediationsdk.adquality.a r13, int r14, oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB r15) {
            /*
                r6 = this;
                r15 = r14 & 1
                r0 = 0
                if (r15 == 0) goto L_0x0007
                r15 = r0
                goto L_0x0008
            L_0x0007:
                r15 = r7
            L_0x0008:
                r7 = r14 & 2
                if (r7 == 0) goto L_0x000e
                r1 = r0
                goto L_0x000f
            L_0x000e:
                r1 = r8
            L_0x000f:
                r7 = r14 & 4
                if (r7 == 0) goto L_0x0015
                r2 = r0
                goto L_0x0016
            L_0x0015:
                r2 = r9
            L_0x0016:
                r7 = r14 & 8
                if (r7 == 0) goto L_0x001c
                r3 = r0
                goto L_0x001d
            L_0x001c:
                r3 = r10
            L_0x001d:
                r7 = r14 & 16
                if (r7 == 0) goto L_0x0023
                r4 = r0
                goto L_0x0024
            L_0x0023:
                r4 = r11
            L_0x0024:
                r7 = r14 & 32
                if (r7 == 0) goto L_0x002a
                r5 = r0
                goto L_0x002b
            L_0x002a:
                r5 = r12
            L_0x002b:
                r7 = r14 & 64
                if (r7 == 0) goto L_0x0031
                r14 = r0
                goto L_0x0032
            L_0x0031:
                r14 = r13
            L_0x0032:
                r7 = r6
                r8 = r15
                r9 = r1
                r10 = r2
                r11 = r3
                r12 = r4
                r13 = r5
                r7.<init>(r8, r9, r10, r11, r12, r13, r14)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ironsource.u8.a.<init>(com.ironsource.bs, com.ironsource.uj, com.ironsource.u6, com.ironsource.tn, com.ironsource.z3, com.ironsource.uv, com.ironsource.mediationsdk.adquality.a, int, oOOO0O0O.oO0oOO0O.OyIbF7L6XB):void");
        }

        @NotNull
        public final a a(@Nullable com.ironsource.mediationsdk.adquality.a aVar) {
            this.g = aVar;
            return this;
        }

        public final void b(@Nullable bs bsVar) {
            this.a = bsVar;
        }

        @NotNull
        public final a a(@Nullable tn tnVar) {
            this.d = tnVar;
            return this;
        }

        public final void b(@Nullable com.ironsource.mediationsdk.adquality.a aVar) {
            this.g = aVar;
        }

        @NotNull
        public final a a(@Nullable u6 u6Var) {
            this.c = u6Var;
            return this;
        }

        public final void b(@Nullable tn tnVar) {
            this.d = tnVar;
        }

        public static /* synthetic */ a a(a aVar, bs bsVar, uj ujVar, u6 u6Var, tn tnVar, z3 z3Var, uv uvVar, com.ironsource.mediationsdk.adquality.a aVar2, int i, Object obj) {
            if ((i & 1) != 0) {
                bsVar = aVar.a;
            }
            if ((i & 2) != 0) {
                ujVar = aVar.f5273b;
            }
            uj ujVar2 = ujVar;
            if ((i & 4) != 0) {
                u6Var = aVar.c;
            }
            u6 u6Var2 = u6Var;
            if ((i & 8) != 0) {
                tnVar = aVar.d;
            }
            tn tnVar2 = tnVar;
            if ((i & 16) != 0) {
                z3Var = aVar.e;
            }
            z3 z3Var2 = z3Var;
            if ((i & 32) != 0) {
                uvVar = aVar.f;
            }
            uv uvVar2 = uvVar;
            if ((i & 64) != 0) {
                aVar2 = aVar.g;
            }
            return aVar.a(bsVar, ujVar2, u6Var2, tnVar2, z3Var2, uvVar2, aVar2);
        }

        public final void b(@Nullable u6 u6Var) {
            this.c = u6Var;
        }

        @NotNull
        public final a a(@Nullable uj ujVar) {
            this.f5273b = ujVar;
            return this;
        }

        public final void b(@Nullable uj ujVar) {
            this.f5273b = ujVar;
        }

        @NotNull
        public final a a(@Nullable z3 z3Var) {
            this.e = z3Var;
            return this;
        }

        public final void b(@Nullable z3 z3Var) {
            this.e = z3Var;
        }

        @NotNull
        public final u8 a() {
            return new u8(this.a, this.f5273b, this.c, this.d, this.e, this.f, this.g, (C8263OyIbF7L6XB) null);
        }

        public final void a(@Nullable uv uvVar) {
            this.f = uvVar;
        }
    }

    private u8(bs bsVar, uj ujVar, u6 u6Var, tn tnVar, z3 z3Var, uv uvVar, com.ironsource.mediationsdk.adquality.a aVar) {
        this.a = bsVar;
        this.f5272b = ujVar;
        this.c = u6Var;
        this.d = tnVar;
        this.e = z3Var;
        this.f = uvVar;
        this.g = aVar;
    }

    @Nullable
    public final com.ironsource.mediationsdk.adquality.a a() {
        return this.g;
    }

    @Nullable
    public final z3 b() {
        return this.e;
    }

    @Nullable
    public final u6 c() {
        return this.c;
    }

    @Nullable
    public final uj d() {
        return this.f5272b;
    }

    @Nullable
    public final tn e() {
        return this.d;
    }

    @Nullable
    public final bs f() {
        return this.a;
    }

    @Nullable
    public final uv g() {
        return this.f;
    }

    @NotNull
    public String toString() {
        return "configurations(\n" + this.a + 10 + this.f5272b + 10 + this.c + 10 + this.d + ')';
    }

    public /* synthetic */ u8(bs bsVar, uj ujVar, u6 u6Var, tn tnVar, z3 z3Var, uv uvVar, com.ironsource.mediationsdk.adquality.a aVar, C8263OyIbF7L6XB oyIbF7L6XB) {
        this(bsVar, ujVar, u6Var, tnVar, z3Var, uvVar, aVar);
    }
}
