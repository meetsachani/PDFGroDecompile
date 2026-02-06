package oOOO0O0O.oOO0o0o0;

public final class SJowARcXwM extends OyIbF7L6XB {
    public final /* synthetic */ int eyd3OXAZgV;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SJowARcXwM(int i, int i2) {
        super(i);
        this.eyd3OXAZgV = i2;
    }

    public short BsUTWEAMAI(short s, short s2) {
        long[] jArr = {2301339409586323456L, 4494803534348288L, 8778913153024L, 17146314752L, 33423360, 122880};
        long j = (long) s;
        long j2 = (long) s2;
        long j3 = (j2 << 18) * (64 & j);
        long j4 = j ^ (j << 21);
        long j5 = ((j2 * (j4 & 8589934624L)) << 15) ^ (((((j3 ^ ((268435457 & j4) * j2)) ^ (((536870914 & j4) * j2) << 3)) ^ (((1073741828 & j4) * j2) << 6)) ^ (((2147483656L & j4) * j2) << 9)) ^ (((4294967312L & j4) * j2) << 12));
        for (int i = 0; i < 6; i++) {
            long j6 = jArr[i] & j5;
            j5 ^= (j6 >> 13) ^ (((j6 >> 9) ^ (j6 >> 10)) ^ (j6 >> 12));
        }
        return (short) ((int) (j5 & ((long) this.Wja3o2vx62)));
    }

    public short DxDJysLV5r(short s) {
        long[] jArr = {1229782938247303441L, 217020518514230019L, 4222189076152335L, 1095216660735L};
        long[] jArr2 = {561850441793536L, 1097364144128L, 2143289344, 4186112};
        long j = (long) s;
        long j2 = (j | (j << 24)) & jArr[3];
        long j3 = (j2 | (j2 << 12)) & jArr[2];
        long j4 = (j3 | (j3 << 6)) & jArr[1];
        long j5 = (j4 | (j4 << 3)) & jArr[0];
        for (int i = 0; i < 4; i++) {
            long j6 = jArr2[i] & j5;
            j5 ^= (j6 >> 13) ^ (((j6 >> 9) ^ (j6 >> 10)) ^ (j6 >> 12));
        }
        return (short) ((int) (((long) this.Wja3o2vx62) & j5));
    }

    public final short HISPj7KHQ7(short s) {
        switch (this.eyd3OXAZgV) {
            case 0:
                short Wja3o2vx62 = Wja3o2vx62(eyd3OXAZgV(s), s);
                short Wja3o2vx622 = Wja3o2vx62(eyd3OXAZgV(eyd3OXAZgV(Wja3o2vx62)), Wja3o2vx62);
                return eyd3OXAZgV(Wja3o2vx62(eyd3OXAZgV(Wja3o2vx62(eyd3OXAZgV(eyd3OXAZgV(Wja3o2vx62(eyd3OXAZgV(eyd3OXAZgV(eyd3OXAZgV(eyd3OXAZgV(Wja3o2vx622)))), Wja3o2vx622))), Wja3o2vx62)), s));
            default:
                short R7N8DF4OVS = R7N8DF4OVS(s, s);
                short BsUTWEAMAI = BsUTWEAMAI(R7N8DF4OVS, R7N8DF4OVS);
                return R7N8DF4OVS(BsUTWEAMAI(DxDJysLV5r(BsUTWEAMAI(DxDJysLV5r(BsUTWEAMAI), BsUTWEAMAI)), BsUTWEAMAI), 1);
        }
    }

    public short R7N8DF4OVS(short s, short s2) {
        long[] jArr = {137170518016L, 267911168, 516096};
        long j = (long) s;
        long j2 = (long) s2;
        long j3 = (j2 << 6) * (64 & j);
        long j4 = j ^ (j << 7);
        long j5 = ((j2 * (j4 & 524320)) << 5) ^ (((((j3 ^ ((16385 & j4) * j2)) ^ (((32770 & j4) * j2) << 1)) ^ (((65540 & j4) * j2) << 2)) ^ (((131080 & j4) * j2) << 3)) ^ (((262160 & j4) * j2) << 4));
        for (int i = 0; i < 3; i++) {
            long j6 = jArr[i] & j5;
            j5 ^= (j6 >> 13) ^ (((j6 >> 9) ^ (j6 >> 10)) ^ (j6 >> 12));
        }
        return (short) ((int) (j5 & ((long) this.Wja3o2vx62)));
    }

    public final short Wja3o2vx62(short s, short s2) {
        switch (this.eyd3OXAZgV) {
            case 0:
                int i = (s2 & 1) * s;
                int i2 = 1;
                while (true) {
                    int i3 = this.HISPj7KHQ7;
                    if (i2 < i3) {
                        i ^= ((1 << i2) & s2) * s;
                        i2++;
                    } else {
                        int i4 = 8372224 & i;
                        int i5 = (i4 >> 12) ^ ((i4 >> 9) ^ i);
                        int i6 = i5 & 12288;
                        return (short) (((i5 ^ (i6 >> 9)) ^ (i6 >> 12)) & ((1 << i3) - 1));
                    }
                }
            default:
                long j = (long) s;
                long j2 = (long) s2;
                long j3 = (1 & j2) * j;
                for (int i7 = 1; i7 < this.HISPj7KHQ7; i7++) {
                    j3 ^= (((long) (1 << i7)) & j2) * j;
                }
                long j4 = 33488896 & j3;
                long j5 = ((j4 >> 13) ^ (((j4 >> 9) ^ (j4 >> 10)) ^ (j4 >> 12))) ^ j3;
                long j6 = 57344 & j5;
                return (short) ((int) ((j5 ^ ((((j6 >> 10) ^ (j6 >> 9)) ^ (j6 >> 12)) ^ (j6 >> 13))) & ((long) this.Wja3o2vx62)));
        }
    }

    public short eyd3OXAZgV(short s) {
        int[] iArr = {1431655765, 858993459, 252645135, 16711935};
        short s2 = (s | (s << 8)) & iArr[3];
        short s3 = (s2 | (s2 << 4)) & iArr[2];
        short s4 = (s3 | (s3 << 2)) & iArr[1];
        short s5 = (s4 | (s4 << 1)) & iArr[0];
        short s6 = 8372224 & s5;
        short s7 = (s5 ^ (s6 >> 9)) ^ (s6 >> 12);
        short s8 = s7 & 12288;
        return (short) (((s7 ^ (s8 >> 9)) ^ (s8 >> 12)) & ((1 << this.HISPj7KHQ7) - 1));
    }
}
