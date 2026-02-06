package oOOO0O0O.oO0ooOO0;

import java.util.Random;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0ooO.R7N8DF4OVS;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0ooOO0.BsUTWEAMAI  reason: case insensitive filesystem */
public final class C8758BsUTWEAMAI extends C8760HISPj7KHQ7 {
    private float createParticleMs;
    private float elapsedTime;
    @NotNull
    private final C8759DxDJysLV5r emitterConfig;
    private int particlesCreated;
    private final float pixelDensity;
    @NotNull
    private final Random random;

    public C8758BsUTWEAMAI(C8759DxDJysLV5r dxDJysLV5r, float f) {
        Random random2 = new Random();
        C8255OooO0o0.OooOOO0(dxDJysLV5r, "emitterConfig");
        this.emitterConfig = dxDJysLV5r;
        this.pixelDensity = f;
        this.random = random2;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v8, resolved type: kotlin.collections.EmptyList} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v12, resolved type: java.util.ArrayList} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v14, resolved type: kotlin.collections.EmptyList} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v15, resolved type: kotlin.collections.EmptyList} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v16, resolved type: kotlin.collections.EmptyList} */
    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0053, code lost:
        if (r0.elapsedTime >= ((float) r0.emitterConfig.Wja3o2vx62())) goto L_0x01f1;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.util.List HISPj7KHQ7(float r24, oOOO0O0O.oO0ooO.C8617Wja3o2vx62 r25, android.graphics.Rect r26) {
        /*
            r23 = this;
            r0 = r23
            java.lang.String r1 = "party"
            r2 = r25
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r2, r1)
            java.lang.String r1 = "drawArea"
            r3 = r26
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r3, r1)
            float r1 = r0.createParticleMs
            float r1 = r1 + r24
            r0.createParticleMs = r1
            oOOO0O0O.oO0ooOO0.DxDJysLV5r r1 = r0.emitterConfig
            long r4 = r1.Wja3o2vx62()
            float r1 = (float) r4
            r4 = 1148846080(0x447a0000, float:1000.0)
            float r1 = r1 / r4
            float r4 = r0.elapsedTime
            r5 = 0
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 != 0) goto L_0x002d
            int r4 = (r24 > r1 ? 1 : (r24 == r1 ? 0 : -1))
            if (r4 <= 0) goto L_0x002d
            r0.createParticleMs = r1
        L_0x002d:
            kotlin.collections.EmptyList r1 = kotlin.collections.EmptyList.INSTANCE
            float r4 = r0.createParticleMs
            oOOO0O0O.oO0ooOO0.DxDJysLV5r r5 = r0.emitterConfig
            float r5 = r5.HISPj7KHQ7()
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 < 0) goto L_0x01f1
            oOOO0O0O.oO0ooOO0.DxDJysLV5r r4 = r0.emitterConfig
            long r4 = r4.Wja3o2vx62()
            r6 = 0
            int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r4 != 0) goto L_0x0048
            goto L_0x0057
        L_0x0048:
            float r4 = r0.elapsedTime
            oOOO0O0O.oO0ooOO0.DxDJysLV5r r5 = r0.emitterConfig
            long r5 = r5.Wja3o2vx62()
            float r5 = (float) r5
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 < 0) goto L_0x0057
            goto L_0x01f1
        L_0x0057:
            float r1 = r0.createParticleMs
            oOOO0O0O.oO0ooOO0.DxDJysLV5r r4 = r0.emitterConfig
            float r4 = r4.HISPj7KHQ7()
            float r1 = r1 / r4
            int r1 = (int) r1
            oOOO0O0O.oO0oOOoO.SJowARcXwM r4 = new oOOO0O0O.oO0oOOoO.SJowARcXwM
            r5 = 1
            r4.<init>(r5, r1, r5)
            java.util.ArrayList r1 = new java.util.ArrayList
            r6 = 10
            int r6 = oOOO0O0O.oO0oO0.C8181OooOO0o.o0ooOO0(r4, r6)
            r1.<init>(r6)
            oOOO0O0O.oO0oOOoO.cWbN6pumKk r4 = r4.iterator()
        L_0x0076:
            boolean r6 = r4.hasNext()
            if (r6 == 0) goto L_0x01e6
            r4.HISPj7KHQ7()
            int r6 = r0.particlesCreated
            int r6 = r6 + r5
            r0.particlesCreated = r6
            java.util.List r6 = r25.OooO0O0()
            java.util.Random r7 = r0.random
            java.util.List r8 = r25.OooO0O0()
            int r8 = r8.size()
            int r7 = r7.nextInt(r8)
            java.lang.Object r6 = r6.get(r7)
            oOOO0O0O.oO0ooOO.DxDJysLV5r r6 = (oOOO0O0O.oO0ooOO.C8754DxDJysLV5r) r6
            oOOO0O0O.oO0ooO.BsUTWEAMAI r7 = r25.SJowARcXwM()
            boolean r8 = r7 instanceof oOOO0O0O.oO0ooO.C8618eyd3OXAZgV
            if (r8 == 0) goto L_0x00b4
            oOOO0O0O.oO0ooO.eyd3OXAZgV r8 = new oOOO0O0O.oO0ooO.eyd3OXAZgV
            oOOO0O0O.oO0ooO.eyd3OXAZgV r7 = (oOOO0O0O.oO0ooO.C8618eyd3OXAZgV) r7
            float r9 = r7.HISPj7KHQ7()
            float r7 = r7.Wja3o2vx62()
            r8.<init>(r9, r7)
            goto L_0x00d5
        L_0x00b4:
            boolean r8 = r7 instanceof oOOO0O0O.oO0ooO.C8615DxDJysLV5r
            if (r8 == 0) goto L_0x01e0
            oOOO0O0O.oO0ooO.eyd3OXAZgV r8 = new oOOO0O0O.oO0ooO.eyd3OXAZgV
            int r9 = r26.width()
            float r9 = (float) r9
            oOOO0O0O.oO0ooO.DxDJysLV5r r7 = (oOOO0O0O.oO0ooO.C8615DxDJysLV5r) r7
            double r10 = r7.HISPj7KHQ7()
            float r10 = (float) r10
            float r9 = r9 * r10
            int r10 = r26.height()
            float r10 = (float) r10
            double r11 = r7.Wja3o2vx62()
            float r7 = (float) r11
            float r10 = r10 * r7
            r8.<init>(r9, r10)
        L_0x00d5:
            oOOO0O0O.oO0ooOO.BsUTWEAMAI r10 = new oOOO0O0O.oO0ooOO.BsUTWEAMAI
            float r7 = r8.HISPj7KHQ7()
            float r8 = r8.Wja3o2vx62()
            r10.<init>(r7, r8)
            int r7 = r6.R7N8DF4OVS()
            float r7 = (float) r7
            float r8 = r0.pixelDensity
            float r12 = r7 * r8
            float r7 = r6.DxDJysLV5r()
            float r8 = r6.DxDJysLV5r()
            java.util.Random r9 = r0.random
            float r9 = r9.nextFloat()
            float r6 = r6.BsUTWEAMAI()
            float r6 = r6 * r9
            float r6 = r6 * r8
            float r13 = r6 + r7
            java.util.List r6 = r25.OooO00o()
            java.util.Random r7 = r0.random
            int r8 = r6.size()
            int r7 = r7.nextInt(r8)
            java.lang.Object r6 = r6.get(r7)
            r14 = r6
            oOOO0O0O.oO0ooOO.eyd3OXAZgV r14 = (oOOO0O0O.oO0ooOO.C8757eyd3OXAZgV) r14
            java.util.List r6 = r25.Wja3o2vx62()
            java.util.Random r7 = r0.random
            java.util.List r8 = r25.Wja3o2vx62()
            int r8 = r8.size()
            int r7 = r7.nextInt(r8)
            java.lang.Object r6 = r6.get(r7)
            java.lang.Number r6 = (java.lang.Number) r6
            int r11 = r6.intValue()
            long r15 = r25.OooO0o0()
            boolean r17 = r25.R7N8DF4OVS()
            float r6 = r25.cWbN6pumKk()
            r7 = -1082130432(0xffffffffbf800000, float:-1.0)
            int r6 = (r6 > r7 ? 1 : (r6 == r7 ? 0 : -1))
            if (r6 != 0) goto L_0x0149
            float r6 = r25.OooO0OO()
            goto L_0x015e
        L_0x0149:
            float r6 = r25.cWbN6pumKk()
            float r7 = r25.OooO0OO()
            float r6 = r6 - r7
            java.util.Random r7 = r0.random
            float r7 = r7.nextFloat()
            float r7 = r7 * r6
            float r6 = r25.OooO0OO()
            float r6 = r6 + r7
        L_0x015e:
            int r7 = r25.OooO0Oo()
            if (r7 != 0) goto L_0x016a
            int r7 = r25.HISPj7KHQ7()
            double r7 = (double) r7
            goto L_0x018d
        L_0x016a:
            int r7 = r25.HISPj7KHQ7()
            int r8 = r25.OooO0Oo()
            int r8 = r8 / 2
            int r7 = r7 - r8
            int r8 = r25.HISPj7KHQ7()
            int r9 = r25.OooO0Oo()
            int r9 = r9 / 2
            int r9 = r9 + r8
            int r9 = r9 - r7
            double r8 = (double) r9
            java.util.Random r5 = r0.random
            double r18 = r5.nextDouble()
            double r18 = r18 * r8
            double r7 = (double) r7
            double r7 = r18 + r7
        L_0x018d:
            double r7 = java.lang.Math.toRadians(r7)
            double r2 = java.lang.Math.cos(r7)
            float r2 = (float) r2
            float r2 = r2 * r6
            double r7 = java.lang.Math.sin(r7)
            float r3 = (float) r7
            float r6 = r6 * r3
            oOOO0O0O.oO0ooOO.BsUTWEAMAI r3 = new oOOO0O0O.oO0ooOO.BsUTWEAMAI
            r3.<init>(r2, r6)
            float r19 = r25.eyd3OXAZgV()
            oOOO0O0O.oO0ooO.R7N8DF4OVS r2 = r25.OyIbF7L6XB()
            float r2 = r0.eyd3OXAZgV(r2)
            oOOO0O0O.oO0ooO.R7N8DF4OVS r5 = r25.OyIbF7L6XB()
            float r5 = r5.Wja3o2vx62()
            float r21 = r5 * r2
            oOOO0O0O.oO0ooO.R7N8DF4OVS r2 = r25.OyIbF7L6XB()
            float r2 = r0.eyd3OXAZgV(r2)
            oOOO0O0O.oO0ooO.R7N8DF4OVS r5 = r25.OyIbF7L6XB()
            float r5 = r5.eyd3OXAZgV()
            float r20 = r5 * r2
            float r2 = r0.pixelDensity
            oOOO0O0O.oO0ooOO0.Wja3o2vx62 r5 = new oOOO0O0O.oO0ooOO0.Wja3o2vx62
            r9 = r5
            r18 = r3
            r22 = r2
            r9.<init>(r10, r11, r12, r13, r14, r15, r17, r18, r19, r20, r21, r22)
            r1.add(r5)
            r2 = r25
            r3 = r26
            r5 = 1
            goto L_0x0076
        L_0x01e0:
            kotlin.NoWhenBranchMatchedException r1 = new kotlin.NoWhenBranchMatchedException
            r1.<init>()
            throw r1
        L_0x01e6:
            float r2 = r0.createParticleMs
            oOOO0O0O.oO0ooOO0.DxDJysLV5r r3 = r0.emitterConfig
            float r3 = r3.HISPj7KHQ7()
            float r2 = r2 % r3
            r0.createParticleMs = r2
        L_0x01f1:
            float r2 = r0.elapsedTime
            r3 = 1000(0x3e8, float:1.401E-42)
            float r3 = (float) r3
            float r3 = r3 * r24
            float r3 = r3 + r2
            r0.elapsedTime = r3
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO0ooOO0.C8758BsUTWEAMAI.HISPj7KHQ7(float, oOOO0O0O.oO0ooO.Wja3o2vx62, android.graphics.Rect):java.util.List");
    }

    public final boolean Wja3o2vx62() {
        return this.emitterConfig.Wja3o2vx62() > 0 && this.elapsedTime >= ((float) this.emitterConfig.Wja3o2vx62());
    }

    public final float eyd3OXAZgV(R7N8DF4OVS r7n8df4ovs) {
        if (!r7n8df4ovs.HISPj7KHQ7()) {
            return 0.0f;
        }
        return (r7n8df4ovs.BsUTWEAMAI() * r7n8df4ovs.DxDJysLV5r() * ((this.random.nextFloat() * 2.0f) - 1.0f)) + r7n8df4ovs.DxDJysLV5r();
    }
}
