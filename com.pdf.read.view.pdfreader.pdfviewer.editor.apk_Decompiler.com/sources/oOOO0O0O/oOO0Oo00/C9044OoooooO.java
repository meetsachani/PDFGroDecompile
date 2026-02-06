package oOOO0O0O.oOO0Oo00;

import oOOO0O0O.o00O00O.HISPj7KHQ7;
import oOOO0O0O.oOO0OOo.C8982OooO0Oo;
import oOOO0O0O.oOO0OOo.C8989eyd3OXAZgV;
import oOOO0O0O.oOO0OOo.OooO;

/* renamed from: oOOO0O0O.oOO0Oo00.OoooooO  reason: case insensitive filesystem */
public final class C9044OoooooO extends HISPj7KHQ7 {
    public final /* synthetic */ int o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ long[] o0000OOO;
    public final /* synthetic */ C8989eyd3OXAZgV o0000OOo;

    public /* synthetic */ C9044OoooooO(C8989eyd3OXAZgV eyd3oxazgv, int i, long[] jArr, int i2) {
        this.o0000OO0 = i2;
        this.o0000OOo = eyd3oxazgv;
        this.o0000OO = i;
        this.o0000OOO = jArr;
    }

    public final int OooOOo0() {
        switch (this.o0000OO0) {
            case 0:
                return this.o0000OO;
            default:
                return this.o0000OO;
        }
    }

    public final OooO OooOo0(int i) {
        switch (this.o0000OO0) {
            case 0:
                long[] jArr = new long[9];
                long[] jArr2 = new long[9];
                int i2 = 0;
                for (int i3 = 0; i3 < this.o0000OO; i3++) {
                    long j = (long) (((i3 ^ i) - 1) >> 31);
                    for (int i4 = 0; i4 < 9; i4++) {
                        long j2 = jArr[i4];
                        long[] jArr3 = this.o0000OOO;
                        jArr[i4] = j2 ^ (jArr3[i2 + i4] & j);
                        jArr2[i4] = jArr2[i4] ^ (jArr3[(i2 + 9) + i4] & j);
                    }
                    i2 += 18;
                }
                C9042Oooooo oooooo = new C9042Oooooo(jArr);
                C9042Oooooo oooooo2 = new C9042Oooooo(jArr2);
                C8982OooO0Oo[] OooO = C9045Ooooooo.SECT571K1_AFFINE_ZS;
                C9045Ooooooo ooooooo = (C9045Ooooooo) this.o0000OOo;
                ooooooo.getClass();
                return new C9014OooOoo(ooooooo, oooooo, oooooo2, OooO, 16);
            default:
                long[] jArr4 = new long[9];
                long[] jArr5 = new long[9];
                int i5 = 0;
                for (int i6 = 0; i6 < this.o0000OO; i6++) {
                    long j3 = (long) (((i6 ^ i) - 1) >> 31);
                    for (int i7 = 0; i7 < 9; i7++) {
                        long j4 = jArr4[i7];
                        long[] jArr6 = this.o0000OOO;
                        jArr4[i7] = j4 ^ (jArr6[i5 + i7] & j3);
                        jArr5[i7] = jArr5[i7] ^ (jArr6[(i5 + 9) + i7] & j3);
                    }
                    i5 += 18;
                }
                C9042Oooooo oooooo3 = new C9042Oooooo(jArr4);
                C9042Oooooo oooooo4 = new C9042Oooooo(jArr5);
                C8982OooO0Oo[] OooO2 = o0OoOo0.SECT571R1_AFFINE_ZS;
                o0OoOo0 o0oooo0 = (o0OoOo0) this.o0000OOo;
                o0oooo0.getClass();
                return new C9014OooOoo(o0oooo0, oooooo3, oooooo4, OooO2, 17);
        }
    }
}
