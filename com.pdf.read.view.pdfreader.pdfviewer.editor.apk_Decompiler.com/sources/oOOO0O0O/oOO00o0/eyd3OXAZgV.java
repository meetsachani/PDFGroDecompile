package oOOO0O0O.oOO00o0;

import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.oOO00Ooo.C8940OooO0O0;
import oOOO0O0O.oOOO00oO.C9193R7N8DF4OVS;
import org.bouncycastle.crypto.CryptoServicePurpose;

public abstract class eyd3OXAZgV implements C8940OooO0O0, C9193R7N8DF4OVS {
    private static final int BYTE_LENGTH = 128;
    public static final long[] OooO00o = {4794697086780616226L, 8158064640168781261L, -5349999486874862801L, -1606136188198331460L, 4131703408338449720L, 6480981068601479193L, -7908458776815382629L, -6116909921290321640L, -2880145864133508542L, 1334009975649890238L, 2608012711638119052L, 6128411473006802146L, 8268148722764581231L, -9160688886553864527L, -7215885187991268811L, -4495734319001033068L, -1973867731355612462L, -1171420211273849373L, 1135362057144423861L, 2597628984639134821L, 3308224258029322869L, 5365058923640841347L, 6679025012923562964L, 8573033837759648693L, -7476448914759557205L, -6327057829258317296L, -5763719355590565569L, -4658551843659510044L, -4116276920077217854L, -3051310485924567259L, 489312712824947311L, 1452737877330783856L, 2861767655752347644L, 3322285676063803686L, 5560940570517711597L, 5996557281743188959L, 7280758554555802590L, 8532644243296465576L, -9096487096722542874L, -7894198246740708037L, -6719396339535248540L, -6333637450476146687L, -4446306890439682159L, -4076793802049405392L, -3345356375505022440L, -2983346525034927856L, -860691631967231958L, 1182934255886127544L, 1847814050463011016L, 2177327727835720531L, 2830643537854262169L, 3796741975233480872L, 4115178125766777443L, 5681478168544905931L, 6601373596472566643L, 7507060721942968483L, 8399075790359081724L, 8693463985226723168L, -8878714635349349518L, -8302665154208450068L, -8016688836872298968L, -6606660893046293015L, -4685533653050689259L, -4147400797238176981L, -3880063495543823972L, -3348786107499101689L, -1523767162380948706L, -757361751448694408L, 500013540394364858L, 748580250866718886L, 1242879168328830382L, 1977374033974150939L, 2944078676154940804L, 3659926193048069267L, 4368137639120453308L, 4836135668995329356L, 5532061633213252278L, 6448918945643986474L, 6902733635092675308L, 7801388544844847127L};
    public long BsUTWEAMAI;
    public long DxDJysLV5r;
    public final CryptoServicePurpose HISPj7KHQ7;
    public long OyIbF7L6XB;
    public long R7N8DF4OVS;
    public long SJowARcXwM;
    private long[] W = new long[80];
    public long Wja3o2vx62;
    private long byteCount1;
    private long byteCount2;
    public long cWbN6pumKk;
    public long eyd3OXAZgV;
    private int wOff;
    private byte[] xBuf = new byte[8];
    private int xBufOff;

    public eyd3OXAZgV(eyd3OXAZgV eyd3oxazgv) {
        this.HISPj7KHQ7 = eyd3oxazgv.HISPj7KHQ7;
        OooO0OO(eyd3oxazgv);
    }

    public static long OooO00o(long j) {
        return ((j >>> 39) | (j << 25)) ^ (((j << 36) | (j >>> 28)) ^ ((j << 30) | (j >>> 34)));
    }

    public static long OooO0O0(long j) {
        return ((j >>> 41) | (j << 23)) ^ (((j << 50) | (j >>> 14)) ^ ((j << 46) | (j >>> 18)));
    }

    public static long OyIbF7L6XB(long j, long j2, long j3) {
        return ((j & j3) ^ (j & j2)) ^ (j2 & j3);
    }

    public static long SJowARcXwM(long j, long j2, long j3) {
        return ((~j) & j3) ^ (j2 & j);
    }

    public final void OooO0OO(eyd3OXAZgV eyd3oxazgv) {
        byte[] bArr = eyd3oxazgv.xBuf;
        System.arraycopy(bArr, 0, this.xBuf, 0, bArr.length);
        this.xBufOff = eyd3oxazgv.xBufOff;
        this.byteCount1 = eyd3oxazgv.byteCount1;
        this.byteCount2 = eyd3oxazgv.byteCount2;
        this.Wja3o2vx62 = eyd3oxazgv.Wja3o2vx62;
        this.eyd3OXAZgV = eyd3oxazgv.eyd3OXAZgV;
        this.DxDJysLV5r = eyd3oxazgv.DxDJysLV5r;
        this.BsUTWEAMAI = eyd3oxazgv.BsUTWEAMAI;
        this.R7N8DF4OVS = eyd3oxazgv.R7N8DF4OVS;
        this.cWbN6pumKk = eyd3oxazgv.cWbN6pumKk;
        this.SJowARcXwM = eyd3oxazgv.SJowARcXwM;
        this.OyIbF7L6XB = eyd3oxazgv.OyIbF7L6XB;
        long[] jArr = eyd3oxazgv.W;
        System.arraycopy(jArr, 0, this.W, 0, jArr.length);
        this.wOff = eyd3oxazgv.wOff;
    }

    public final void OooO0Oo() {
        long j = this.byteCount1;
        if (j > 2305843009213693951L) {
            this.byteCount2 += j >>> 61;
            this.byteCount1 = j & 2305843009213693951L;
        }
        long j2 = this.byteCount1 << 3;
        long j3 = this.byteCount2;
        byte b2 = Byte.MIN_VALUE;
        while (true) {
            Wja3o2vx62(b2);
            if (this.xBufOff == 0) {
                break;
            }
            b2 = 0;
        }
        if (this.wOff > 14) {
            OooO0o0();
        }
        long[] jArr = this.W;
        jArr[14] = j3;
        jArr[15] = j2;
        OooO0o0();
    }

    public final void OooO0o0() {
        long j = this.byteCount1;
        if (j > 2305843009213693951L) {
            this.byteCount2 += j >>> 61;
            this.byteCount1 = j & 2305843009213693951L;
        }
        for (int i = 16; i <= 79; i++) {
            long[] jArr = this.W;
            long j2 = jArr[i - 2];
            long j3 = ((j2 >>> 6) ^ (((j2 << 45) | (j2 >>> 19)) ^ ((j2 << 3) | (j2 >>> 61)))) + jArr[i - 7];
            long j4 = jArr[i - 15];
            jArr[i] = j3 + ((((j4 >>> 8) | (j4 << 56)) ^ ((j4 << 63) | (j4 >>> 1))) ^ (j4 >>> 7)) + jArr[i - 16];
        }
        long j5 = this.Wja3o2vx62;
        long j6 = this.eyd3OXAZgV;
        long j7 = this.DxDJysLV5r;
        long j8 = this.BsUTWEAMAI;
        long j9 = this.R7N8DF4OVS;
        long j10 = this.cWbN6pumKk;
        long j11 = j5;
        long j12 = this.SJowARcXwM;
        long j13 = j6;
        long j14 = this.OyIbF7L6XB;
        int i2 = 0;
        long j15 = j9;
        long j16 = j10;
        int i3 = 0;
        long j17 = j7;
        while (i3 < 10) {
            long[] jArr2 = OooO00o;
            int i4 = i2 + 1;
            long OooO0O0 = j14 + OooO0O0(j15) + SJowARcXwM(j15, j16, j12) + jArr2[i2] + this.W[i2];
            long j18 = j8 + OooO0O0;
            long OooO00o2 = OooO00o(j11) + OyIbF7L6XB(j11, j13, j17) + OooO0O0;
            int i5 = i2 + 2;
            long OooO0O02 = j12 + OooO0O0(j18) + SJowARcXwM(j18, j15, j16) + jArr2[i4] + this.W[i4];
            long j19 = j17 + OooO0O02;
            long OooO00o3 = OooO00o(OooO00o2) + OyIbF7L6XB(OooO00o2, j11, j13) + OooO0O02;
            int i6 = i2 + 3;
            long OooO0O03 = OooO0O0(j19) + SJowARcXwM(j19, j18, j15) + jArr2[i5] + this.W[i5] + j16;
            long j20 = j13 + OooO0O03;
            long OooO00o4 = OooO00o(OooO00o3) + OyIbF7L6XB(OooO00o3, OooO00o2, j11) + OooO0O03;
            int i7 = i2 + 4;
            long OooO0O04 = OooO0O0(j20) + SJowARcXwM(j20, j19, j18) + jArr2[i6] + this.W[i6] + j15;
            long j21 = j11 + OooO0O04;
            long OooO00o5 = OooO00o(OooO00o4) + OyIbF7L6XB(OooO00o4, OooO00o3, OooO00o2) + OooO0O04;
            int i8 = i2 + 5;
            long OooO0O05 = OooO0O0(j21) + SJowARcXwM(j21, j20, j19) + jArr2[i7] + this.W[i7] + j18;
            j14 = OooO00o2 + OooO0O05;
            long OooO00o6 = OooO00o(OooO00o5) + OyIbF7L6XB(OooO00o5, OooO00o4, OooO00o3) + OooO0O05;
            int i9 = i2 + 6;
            long OooO0O06 = OooO0O0(j14) + SJowARcXwM(j14, j21, j20) + jArr2[i8] + this.W[i8] + j19;
            j12 = OooO00o3 + OooO0O06;
            j17 = OooO00o(OooO00o6) + OyIbF7L6XB(OooO00o6, OooO00o5, OooO00o4) + OooO0O06;
            int i10 = i2 + 7;
            long OooO0O07 = OooO0O0(j12) + SJowARcXwM(j12, j14, j21) + jArr2[i9] + this.W[i9] + j20;
            j16 = OooO00o4 + OooO0O07;
            j13 = OooO00o(j17) + OyIbF7L6XB(j17, OooO00o6, OooO00o5) + OooO0O07;
            i2 += 8;
            long OooO0O08 = OooO0O0(j16) + SJowARcXwM(j16, j12, j14) + jArr2[i10] + this.W[i10] + j21;
            i3++;
            j15 = OooO00o5 + OooO0O08;
            j8 = OooO00o6;
            j11 = OooO00o(j13) + OyIbF7L6XB(j13, j17, OooO00o6) + OooO0O08;
        }
        this.Wja3o2vx62 += j11;
        this.eyd3OXAZgV += j13;
        this.DxDJysLV5r += j17;
        this.BsUTWEAMAI += j8;
        this.R7N8DF4OVS += j15;
        this.cWbN6pumKk += j16;
        this.SJowARcXwM += j12;
        this.OyIbF7L6XB += j14;
        this.wOff = 0;
        for (int i11 = 0; i11 < 16; i11++) {
            this.W[i11] = 0;
        }
    }

    public final void Wja3o2vx62(byte b2) {
        byte[] bArr = this.xBuf;
        int i = this.xBufOff;
        int i2 = i + 1;
        this.xBufOff = i2;
        bArr[i] = b2;
        if (i2 == bArr.length) {
            this.W[this.wOff] = C4651Wja3o2vx62.OooO0o0(0, bArr);
            int i3 = this.wOff + 1;
            this.wOff = i3;
            if (i3 == 16) {
                OooO0o0();
            }
            this.xBufOff = 0;
        }
        this.byteCount1++;
    }

    public final void cWbN6pumKk(int i, int i2, byte[] bArr) {
        while (this.xBufOff != 0 && i2 > 0) {
            Wja3o2vx62(bArr[i]);
            i++;
            i2--;
        }
        while (i2 >= this.xBuf.length) {
            this.W[this.wOff] = C4651Wja3o2vx62.OooO0o0(i, bArr);
            int i3 = this.wOff + 1;
            this.wOff = i3;
            if (i3 == 16) {
                OooO0o0();
            }
            byte[] bArr2 = this.xBuf;
            i += bArr2.length;
            i2 -= bArr2.length;
            this.byteCount1 += (long) bArr2.length;
        }
        while (i2 > 0) {
            Wja3o2vx62(bArr[i]);
            i++;
            i2--;
        }
    }

    public void reset() {
        this.byteCount1 = 0;
        this.byteCount2 = 0;
        int i = 0;
        this.xBufOff = 0;
        int i2 = 0;
        while (true) {
            byte[] bArr = this.xBuf;
            if (i2 >= bArr.length) {
                break;
            }
            bArr[i2] = 0;
            i2++;
        }
        this.wOff = 0;
        while (true) {
            long[] jArr = this.W;
            if (i != jArr.length) {
                jArr[i] = 0;
                i++;
            } else {
                return;
            }
        }
    }

    public eyd3OXAZgV(CryptoServicePurpose cryptoServicePurpose) {
        this.HISPj7KHQ7 = cryptoServicePurpose;
        this.xBufOff = 0;
        reset();
    }
}
