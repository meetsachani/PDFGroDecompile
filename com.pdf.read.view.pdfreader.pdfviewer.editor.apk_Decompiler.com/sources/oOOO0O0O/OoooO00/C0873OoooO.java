package oOOO0O0O.Ooooo00;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import oOOO0O0O.o0ooO00o.C6676OooO0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.Ooooo00.OoooO  reason: case insensitive filesystem */
public final class C0873OoooO implements C0872Oooo0oo {
    private final int delayMillis;
    private final int durationMillis;
    private final Map<Integer, Pair<C0880OyIbF7L6XB, C0842OooO0oo>> keyframes;
    private C0880OyIbF7L6XB valueVector;
    private C0880OyIbF7L6XB velocityVector;

    public C0873OoooO(LinkedHashMap linkedHashMap, int i, int i2) {
        this.keyframes = linkedHashMap;
        this.durationMillis = i;
        this.delayMillis = i2;
    }

    public final int BsUTWEAMAI() {
        return this.delayMillis;
    }

    public final C0880OyIbF7L6XB DxDJysLV5r(long j, C0880OyIbF7L6XB oyIbF7L6XB, C0880OyIbF7L6XB oyIbF7L6XB2, C0880OyIbF7L6XB oyIbF7L6XB3) {
        C8255OooO0o0.OooOOO0(oyIbF7L6XB, "initialValue");
        C8255OooO0o0.OooOOO0(oyIbF7L6XB2, "targetValue");
        C8255OooO0o0.OooOOO0(oyIbF7L6XB3, "initialVelocity");
        long OoooO0O = C6676OooO0o.OoooO0O((j / 1000000) - ((long) BsUTWEAMAI()), 0, (long) R7N8DF4OVS());
        if (OoooO0O <= 0) {
            return oyIbF7L6XB3;
        }
        C0880OyIbF7L6XB cWbN6pumKk = cWbN6pumKk((OoooO0O - 1) * 1000000, oyIbF7L6XB, oyIbF7L6XB2, oyIbF7L6XB3);
        C0880OyIbF7L6XB cWbN6pumKk2 = cWbN6pumKk(OoooO0O * 1000000, oyIbF7L6XB, oyIbF7L6XB2, oyIbF7L6XB3);
        if (this.valueVector == null) {
            this.valueVector = oyIbF7L6XB.eyd3OXAZgV();
            this.velocityVector = oyIbF7L6XB.eyd3OXAZgV();
        }
        int Wja3o2vx62 = cWbN6pumKk.Wja3o2vx62();
        int i = 0;
        while (i < Wja3o2vx62) {
            C0880OyIbF7L6XB oyIbF7L6XB4 = this.velocityVector;
            if (oyIbF7L6XB4 != null) {
                oyIbF7L6XB4.BsUTWEAMAI((cWbN6pumKk.HISPj7KHQ7(i) - cWbN6pumKk2.HISPj7KHQ7(i)) * 1000.0f, i);
                i++;
            } else {
                C8255OooO0o0.Ooooo00("velocityVector");
                throw null;
            }
        }
        C0880OyIbF7L6XB oyIbF7L6XB5 = this.velocityVector;
        if (oyIbF7L6XB5 != null) {
            return oyIbF7L6XB5;
        }
        C8255OooO0o0.Ooooo00("velocityVector");
        throw null;
    }

    public final int R7N8DF4OVS() {
        return this.durationMillis;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v11, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v3, resolved type: oOOO0O0O.Ooooo00.OyIbF7L6XB} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v10, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v3, resolved type: oOOO0O0O.Ooooo00.OyIbF7L6XB} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final oOOO0O0O.Ooooo00.C0880OyIbF7L6XB cWbN6pumKk(long r10, oOOO0O0O.Ooooo00.C0880OyIbF7L6XB r12, oOOO0O0O.Ooooo00.C0880OyIbF7L6XB r13, oOOO0O0O.Ooooo00.C0880OyIbF7L6XB r14) {
        /*
            r9 = this;
            r0 = 1
            java.lang.String r1 = "initialValue"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r12, r1)
            java.lang.String r1 = "targetValue"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r13, r1)
            java.lang.String r1 = "initialVelocity"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r14, r1)
            r1 = 1000000(0xf4240, double:4.940656E-318)
            long r10 = r10 / r1
            int r14 = r9.BsUTWEAMAI()
            long r1 = (long) r14
            long r3 = r10 - r1
            int r10 = r9.R7N8DF4OVS()
            long r7 = (long) r10
            r5 = 0
            long r10 = oOOO0O0O.o0ooO00o.C6676OooO0o.OoooO0O(r3, r5, r7)
            int r10 = (int) r10
            java.util.Map<java.lang.Integer, kotlin.Pair<oOOO0O0O.Ooooo00.OyIbF7L6XB, oOOO0O0O.Ooooo00.OooO0oo>> r11 = r9.keyframes
            java.lang.Integer r14 = java.lang.Integer.valueOf(r10)
            boolean r11 = r11.containsKey(r14)
            if (r11 == 0) goto L_0x0046
            java.util.Map<java.lang.Integer, kotlin.Pair<oOOO0O0O.Ooooo00.OyIbF7L6XB, oOOO0O0O.Ooooo00.OooO0oo>> r11 = r9.keyframes
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)
            java.lang.Object r10 = kotlin.collections.HISPj7KHQ7.R7N8DF4OVS(r10, r11)
            kotlin.Pair r10 = (kotlin.Pair) r10
            java.lang.Object r10 = r10.getFirst()
            oOOO0O0O.Ooooo00.OyIbF7L6XB r10 = (oOOO0O0O.Ooooo00.C0880OyIbF7L6XB) r10
            return r10
        L_0x0046:
            int r11 = r9.durationMillis
            if (r10 < r11) goto L_0x004b
            return r13
        L_0x004b:
            if (r10 > 0) goto L_0x004e
            return r12
        L_0x004e:
            oOOO0O0O.Ooooo00.OooO0oo r14 = oOOO0O0O.Ooooo00.C0843OooOO0.Wja3o2vx62()
            java.util.Map<java.lang.Integer, kotlin.Pair<oOOO0O0O.Ooooo00.OyIbF7L6XB, oOOO0O0O.Ooooo00.OooO0oo>> r1 = r9.keyframes
            java.util.Set r1 = r1.entrySet()
            java.util.Iterator r1 = r1.iterator()
            r2 = 0
            r4 = r12
            r3 = r2
        L_0x005f:
            boolean r5 = r1.hasNext()
            if (r5 == 0) goto L_0x009b
            java.lang.Object r5 = r1.next()
            java.util.Map$Entry r5 = (java.util.Map.Entry) r5
            java.lang.Object r6 = r5.getKey()
            java.lang.Number r6 = (java.lang.Number) r6
            int r6 = r6.intValue()
            java.lang.Object r5 = r5.getValue()
            kotlin.Pair r5 = (kotlin.Pair) r5
            if (r10 <= r6) goto L_0x008e
            if (r6 < r3) goto L_0x008e
            java.lang.Object r14 = r5.getFirst()
            r4 = r14
            oOOO0O0O.Ooooo00.OyIbF7L6XB r4 = (oOOO0O0O.Ooooo00.C0880OyIbF7L6XB) r4
            java.lang.Object r14 = r5.getSecond()
            oOOO0O0O.Ooooo00.OooO0oo r14 = (oOOO0O0O.Ooooo00.C0842OooO0oo) r14
            r3 = r6
            goto L_0x005f
        L_0x008e:
            if (r10 >= r6) goto L_0x005f
            if (r6 > r11) goto L_0x005f
            java.lang.Object r11 = r5.getFirst()
            r13 = r11
            oOOO0O0O.Ooooo00.OyIbF7L6XB r13 = (oOOO0O0O.Ooooo00.C0880OyIbF7L6XB) r13
            r11 = r6
            goto L_0x005f
        L_0x009b:
            int r10 = r10 - r3
            float r10 = (float) r10
            int r11 = r11 - r3
            float r11 = (float) r11
            float r10 = r10 / r11
            float r10 = r14.HISPj7KHQ7(r10)
            oOOO0O0O.Ooooo00.OyIbF7L6XB r11 = r9.valueVector
            if (r11 != 0) goto L_0x00b4
            oOOO0O0O.Ooooo00.OyIbF7L6XB r11 = r12.eyd3OXAZgV()
            r9.valueVector = r11
            oOOO0O0O.Ooooo00.OyIbF7L6XB r11 = r12.eyd3OXAZgV()
            r9.velocityVector = r11
        L_0x00b4:
            int r11 = r4.Wja3o2vx62()
        L_0x00b8:
            r12 = 0
            java.lang.String r14 = "valueVector"
            if (r2 >= r11) goto L_0x00d9
            oOOO0O0O.Ooooo00.OyIbF7L6XB r1 = r9.valueVector
            if (r1 == 0) goto L_0x00d5
            float r12 = r4.HISPj7KHQ7(r2)
            float r14 = r13.HISPj7KHQ7(r2)
            int r3 = androidx.compose.animation.core.SJowARcXwM.HISPj7KHQ7
            float r3 = (float) r0
            float r3 = r3 - r10
            float r3 = r3 * r12
            float r14 = r14 * r10
            float r14 = r14 + r3
            r1.BsUTWEAMAI(r14, r2)
            int r2 = r2 + r0
            goto L_0x00b8
        L_0x00d5:
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.Ooooo00(r14)
            throw r12
        L_0x00d9:
            oOOO0O0O.Ooooo00.OyIbF7L6XB r10 = r9.valueVector
            if (r10 == 0) goto L_0x00de
            return r10
        L_0x00de:
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.Ooooo00(r14)
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.Ooooo00.C0873OoooO.cWbN6pumKk(long, oOOO0O0O.Ooooo00.OyIbF7L6XB, oOOO0O0O.Ooooo00.OyIbF7L6XB, oOOO0O0O.Ooooo00.OyIbF7L6XB):oOOO0O0O.Ooooo00.OyIbF7L6XB");
    }
}
