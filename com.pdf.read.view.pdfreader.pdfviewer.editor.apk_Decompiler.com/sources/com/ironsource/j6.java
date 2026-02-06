package com.ironsource;

import com.ironsource.d9;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.model.Placement;
import com.ironsource.sdk.controller.f;
import com.unity3d.mediation.LevelPlayAdSize;
import java.util.UUID;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class j6 extends e1 {
    @NotNull
    private final LevelPlayAdSize g;
    @Nullable
    private final Boolean h;
    @Nullable
    private final Long i;

    public j6() {
        this(tf.a.a(), "", (Placement) null, (LevelPlayAdSize) null, (Boolean) null, (Long) null, (jv) null, (Double) null, 252, (C8263OyIbF7L6XB) null);
    }

    @NotNull
    public final LevelPlayAdSize h() {
        return this.g;
    }

    @Nullable
    public final Boolean i() {
        return this.h;
    }

    @Nullable
    public final Long j() {
        return this.i;
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public j6(@NotNull UUID uuid, @NotNull String str, @Nullable Placement placement, @NotNull LevelPlayAdSize levelPlayAdSize, @Nullable Boolean bool, @Nullable Long l, @Nullable jv jvVar, @Nullable Double d) {
        super(IronSource.AD_UNIT.BANNER, uuid, str, placement, jvVar, d);
        C8255OooO0o0.OooOOO0(uuid, f.b.c);
        C8255OooO0o0.OooOOO0(str, "adUnitId");
        C8255OooO0o0.OooOOO0(levelPlayAdSize, d9.h.O);
        this.g = levelPlayAdSize;
        this.h = bool;
        this.i = l;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ j6(java.util.UUID r13, java.lang.String r14, com.ironsource.mediationsdk.model.Placement r15, com.unity3d.mediation.LevelPlayAdSize r16, java.lang.Boolean r17, java.lang.Long r18, com.ironsource.jv r19, java.lang.Double r20, int r21, oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB r22) {
        /*
            r12 = this;
            r0 = r21
            r1 = r0 & 4
            r2 = 0
            if (r1 == 0) goto L_0x0009
            r6 = r2
            goto L_0x000a
        L_0x0009:
            r6 = r15
        L_0x000a:
            r1 = r0 & 8
            if (r1 == 0) goto L_0x0012
            com.unity3d.mediation.LevelPlayAdSize r1 = com.unity3d.mediation.LevelPlayAdSize.BANNER
            r7 = r1
            goto L_0x0014
        L_0x0012:
            r7 = r16
        L_0x0014:
            r1 = r0 & 16
            if (r1 == 0) goto L_0x001a
            r8 = r2
            goto L_0x001c
        L_0x001a:
            r8 = r17
        L_0x001c:
            r1 = r0 & 32
            if (r1 == 0) goto L_0x0022
            r9 = r2
            goto L_0x0024
        L_0x0022:
            r9 = r18
        L_0x0024:
            r1 = r0 & 64
            if (r1 == 0) goto L_0x002a
            r10 = r2
            goto L_0x002c
        L_0x002a:
            r10 = r19
        L_0x002c:
            r0 = r0 & 128(0x80, float:1.794E-43)
            if (r0 == 0) goto L_0x0032
            r11 = r2
            goto L_0x0034
        L_0x0032:
            r11 = r20
        L_0x0034:
            r3 = r12
            r4 = r13
            r5 = r14
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.j6.<init>(java.util.UUID, java.lang.String, com.ironsource.mediationsdk.model.Placement, com.unity3d.mediation.LevelPlayAdSize, java.lang.Boolean, java.lang.Long, com.ironsource.jv, java.lang.Double, int, oOOO0O0O.oO0oOO0O.OyIbF7L6XB):void");
    }
}
