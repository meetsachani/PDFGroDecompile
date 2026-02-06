package oOOO0O0O.oOO0OOoO;

import oOOO0O0O.o00O00O.HISPj7KHQ7;
import oOOO0O0O.oOO0OOo.C8982OooO0Oo;
import oOOO0O0O.oOO0OOo.C8985OooO0oo;
import oOOO0O0O.oOO0OOo.OooO;
import oOOO0O0O.oOO0OOo.SJowARcXwM;
import oOOO0O0O.oOO0OOoo.C8994HISPj7KHQ7;
import oOOO0O0O.oOO0OOoo.C8996eyd3OXAZgV;
import oOOO0O0O.oOO0Oo00.BsUTWEAMAI;
import oOOO0O0O.oOO0Oo00.C8999OooO0Oo;
import oOOO0O0O.oOO0Oo00.C9000OooO0o0;
import oOOO0O0O.oOO0Oo00.C9001OooO0oO;
import oOOO0O0O.oOO0Oo00.C9002OooO0oo;
import oOOO0O0O.oOO0Oo00.C9004OooOOOo;
import oOOO0O0O.oOO0Oo00.C9006OooOOo0;
import oOOO0O0O.oOO0Oo00.C9007OooOOoo;
import oOOO0O0O.oOO0Oo00.C9009OooOo0O;
import oOOO0O0O.oOO0Oo00.C9010OooOo0o;
import oOOO0O0O.oOO0Oo00.C9012OooOoO0;
import oOOO0O0O.oOO0Oo00.C9013OooOoOO;
import oOOO0O0O.oOO0Oo00.C9014OooOoo;
import oOOO0O0O.oOO0Oo00.C9015OooOoo0;
import oOOO0O0O.oOO0Oo00.C9016OooOooO;
import oOOO0O0O.oOO0Oo00.C9018Oooo;
import oOOO0O0O.oOO0Oo00.C9019Oooo00O;
import oOOO0O0O.oOO0Oo00.C9020Oooo00o;
import oOOO0O0O.oOO0Oo00.C9021Oooo0O0;
import oOOO0O0O.oOO0Oo00.C9022Oooo0OO;
import oOOO0O0O.oOO0Oo00.C9023Oooo0o;
import oOOO0O0O.oOO0Oo00.C9024Oooo0o0;
import oOOO0O0O.oOO0Oo00.C9026Oooo0oo;
import oOOO0O0O.oOO0Oo00.C9027OoooO;
import oOOO0O0O.oOO0Oo00.C9029OoooO00;
import oOOO0O0O.oOO0Oo00.C9030OoooO0O;
import oOOO0O0O.oOO0Oo00.C9031OoooOO0;
import oOOO0O0O.oOO0Oo00.C9032OoooOOO;
import oOOO0O0O.oOO0Oo00.C9033OoooOOo;
import oOOO0O0O.oOO0Oo00.C9035OoooOoO;
import oOOO0O0O.oOO0Oo00.C9036OoooOoo;
import oOOO0O0O.oOO0Oo00.C9037Ooooo00;
import oOOO0O0O.oOO0Oo00.C9039OooooO0;
import oOOO0O0O.oOO0Oo00.C9040OooooOO;
import oOOO0O0O.oOO0Oo00.C9041OooooOo;
import oOOO0O0O.oOO0Oo00.DxDJysLV5r;
import oOOO0O0O.oOO0Oo00.OooO00o;
import oOOO0O0O.oOO0Oo00.OooO0O0;
import oOOO0O0O.oOO0Oo00.OooOO0;
import oOOO0O0O.oOO0Oo00.OooOO0O;
import oOOO0O0O.oOO0Oo00.OooOOO;
import oOOO0O0O.oOO0Oo00.OooOOO0;
import oOOO0O0O.oOO0Oo00.OooOo00;
import oOOO0O0O.oOO0Oo00.Oooo000;
import oOOO0O0O.oOO0Oo00.cWbN6pumKk;
import oOOO0O0O.oOO0Oo00.eyd3OXAZgV;

/* renamed from: oOOO0O0O.oOO0OOoO.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C8991HISPj7KHQ7 extends HISPj7KHQ7 {
    public final /* synthetic */ int o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ Object o0000OOO;
    public final /* synthetic */ SJowARcXwM o0000OOo;

    public /* synthetic */ C8991HISPj7KHQ7(SJowARcXwM sJowARcXwM, int i, Object obj, int i2) {
        this.o0000OO0 = i2;
        this.o0000OOo = sJowARcXwM;
        this.o0000OO = i;
        this.o0000OOO = obj;
    }

    private final OooO OooOoo(int i) {
        long[] jArr = new long[7];
        long[] jArr2 = new long[7];
        int i2 = 0;
        for (int i3 = 0; i3 < this.o0000OO; i3++) {
            long j = (long) (((i3 ^ i) - 1) >> 31);
            for (int i4 = 0; i4 < 7; i4++) {
                long j2 = jArr[i4];
                long[] jArr3 = (long[]) this.o0000OOO;
                jArr[i4] = j2 ^ (jArr3[i2 + i4] & j);
                jArr2[i4] = jArr2[i4] ^ (jArr3[(i2 + 7) + i4] & j);
            }
            i2 += 14;
        }
        C9039OooooO0 oooooO0 = new C9039OooooO0(jArr);
        C9039OooooO0 oooooO02 = new C9039OooooO0(jArr2);
        C8982OooO0Oo[] OooO = C9040OooooOO.SECT409K1_AFFINE_ZS;
        C9040OooooOO oooooOO = (C9040OooooOO) this.o0000OOo;
        oooooOO.getClass();
        return new C9014OooOoo(oooooOO, oooooO0, oooooO02, OooO, 14);
    }

    public final int OooOOo0() {
        switch (this.o0000OO0) {
            case 0:
                return this.o0000OO;
            case 1:
                return this.o0000OO;
            case 2:
                return this.o0000OO;
            case 3:
                return this.o0000OO;
            case 4:
                return this.o0000OO;
            case 5:
                return this.o0000OO;
            case 6:
                return this.o0000OO;
            case 7:
                return this.o0000OO;
            case 8:
                return this.o0000OO;
            case 9:
                return this.o0000OO;
            case 10:
                return this.o0000OO;
            case 11:
                return this.o0000OO;
            case 12:
                return this.o0000OO;
            case 13:
                return this.o0000OO;
            case 14:
                return this.o0000OO;
            case 15:
                return this.o0000OO;
            case 16:
                return this.o0000OO;
            case 17:
                return this.o0000OO;
            case 18:
                return this.o0000OO;
            case 19:
                return this.o0000OO;
            case 20:
                return this.o0000OO;
            case 21:
                return this.o0000OO;
            case 22:
                return this.o0000OO;
            case 23:
                return this.o0000OO;
            case 24:
                return this.o0000OO;
            case 25:
                return this.o0000OO;
            case 26:
                return this.o0000OO;
            case 27:
                return this.o0000OO;
            case 28:
                return this.o0000OO;
            default:
                return this.o0000OO;
        }
    }

    public final OooO OooOo0(int i) {
        switch (this.o0000OO0) {
            case 0:
                int[] iArr = new int[8];
                int[] iArr2 = new int[8];
                int i2 = 0;
                for (int i3 = 0; i3 < this.o0000OO; i3++) {
                    int i4 = ((i3 ^ i) - 1) >> 31;
                    for (int i5 = 0; i5 < 8; i5++) {
                        int i6 = iArr[i5];
                        int[] iArr3 = (int[]) this.o0000OOO;
                        iArr[i5] = i6 ^ (iArr3[i2 + i5] & i4);
                        iArr2[i5] = iArr2[i5] ^ (iArr3[(i2 + 8) + i5] & i4);
                    }
                    i2 += 16;
                }
                C8990DxDJysLV5r dxDJysLV5r = new C8990DxDJysLV5r(iArr);
                C8990DxDJysLV5r dxDJysLV5r2 = new C8990DxDJysLV5r(iArr2);
                C8982OooO0Oo[] OooO0oo = C8992Wja3o2vx62.CURVE25519_AFFINE_ZS;
                C8992Wja3o2vx62 wja3o2vx62 = (C8992Wja3o2vx62) this.o0000OOo;
                wja3o2vx62.getClass();
                return new C8985OooO0oo(wja3o2vx62, dxDJysLV5r, dxDJysLV5r2, OooO0oo, 1);
            case 1:
                int[] iArr4 = new int[8];
                int[] iArr5 = new int[8];
                int i7 = 0;
                for (int i8 = 0; i8 < this.o0000OO; i8++) {
                    int i9 = ((i8 ^ i) - 1) >> 31;
                    for (int i10 = 0; i10 < 8; i10++) {
                        int i11 = iArr4[i10];
                        int[] iArr6 = (int[]) this.o0000OOO;
                        iArr4[i10] = i11 ^ (iArr6[i7 + i10] & i9);
                        iArr5[i10] = iArr5[i10] ^ (iArr6[(i7 + 8) + i10] & i9);
                    }
                    i7 += 16;
                }
                C8996eyd3OXAZgV eyd3oxazgv = new C8996eyd3OXAZgV(iArr4);
                C8996eyd3OXAZgV eyd3oxazgv2 = new C8996eyd3OXAZgV(iArr5);
                C8982OooO0Oo[] OooO0oo2 = C8994HISPj7KHQ7.SM2P256V1_AFFINE_ZS;
                C8994HISPj7KHQ7 hISPj7KHQ7 = (C8994HISPj7KHQ7) this.o0000OOo;
                hISPj7KHQ7.getClass();
                return new C8985OooO0oo(hISPj7KHQ7, eyd3oxazgv, eyd3oxazgv2, OooO0oo2, 2);
            case 2:
                int[] iArr7 = new int[4];
                int[] iArr8 = new int[4];
                int i12 = 0;
                for (int i13 = 0; i13 < this.o0000OO; i13++) {
                    int i14 = ((i13 ^ i) - 1) >> 31;
                    for (int i15 = 0; i15 < 4; i15++) {
                        int i16 = iArr7[i15];
                        int[] iArr9 = (int[]) this.o0000OOO;
                        iArr7[i15] = i16 ^ (iArr9[i12 + i15] & i14);
                        iArr8[i15] = iArr8[i15] ^ (iArr9[(i12 + 4) + i15] & i14);
                    }
                    i12 += 8;
                }
                eyd3OXAZgV eyd3oxazgv3 = new eyd3OXAZgV(iArr7);
                eyd3OXAZgV eyd3oxazgv4 = new eyd3OXAZgV(iArr8);
                C8982OooO0Oo[] OooO0oo3 = oOOO0O0O.oOO0Oo00.HISPj7KHQ7.SECP128R1_AFFINE_ZS;
                oOOO0O0O.oOO0Oo00.HISPj7KHQ7 hISPj7KHQ72 = (oOOO0O0O.oOO0Oo00.HISPj7KHQ7) this.o0000OOo;
                hISPj7KHQ72.getClass();
                return new C8985OooO0oo(hISPj7KHQ72, eyd3oxazgv3, eyd3oxazgv4, OooO0oo3, 3);
            case 3:
                int[] iArr10 = new int[5];
                int[] iArr11 = new int[5];
                int i17 = 0;
                for (int i18 = 0; i18 < this.o0000OO; i18++) {
                    int i19 = ((i18 ^ i) - 1) >> 31;
                    for (int i20 = 0; i20 < 5; i20++) {
                        int i21 = iArr10[i20];
                        int[] iArr12 = (int[]) this.o0000OOO;
                        iArr10[i20] = i21 ^ (iArr12[i17 + i20] & i19);
                        iArr11[i20] = iArr11[i20] ^ (iArr12[(i17 + 5) + i20] & i19);
                    }
                    i17 += 10;
                }
                OooO00o oooO00o = new OooO00o(iArr10);
                OooO00o oooO00o2 = new OooO00o(iArr11);
                C8982OooO0Oo[] OooO0oo4 = DxDJysLV5r.SECP160K1_AFFINE_ZS;
                DxDJysLV5r dxDJysLV5r3 = (DxDJysLV5r) this.o0000OOo;
                dxDJysLV5r3.getClass();
                return new C8985OooO0oo(dxDJysLV5r3, oooO00o, oooO00o2, OooO0oo4, 4);
            case 4:
                int[] iArr13 = new int[5];
                int[] iArr14 = new int[5];
                int i22 = 0;
                for (int i23 = 0; i23 < this.o0000OO; i23++) {
                    int i24 = ((i23 ^ i) - 1) >> 31;
                    for (int i25 = 0; i25 < 5; i25++) {
                        int i26 = iArr13[i25];
                        int[] iArr15 = (int[]) this.o0000OOO;
                        iArr13[i25] = i26 ^ (iArr15[i22 + i25] & i24);
                        iArr14[i25] = iArr14[i25] ^ (iArr15[(i22 + 5) + i25] & i24);
                    }
                    i22 += 10;
                }
                cWbN6pumKk cwbn6pumkk = new cWbN6pumKk(iArr13);
                cWbN6pumKk cwbn6pumkk2 = new cWbN6pumKk(iArr14);
                C8982OooO0Oo[] OooO0oo5 = BsUTWEAMAI.SECP160R1_AFFINE_ZS;
                BsUTWEAMAI bsUTWEAMAI = (BsUTWEAMAI) this.o0000OOo;
                bsUTWEAMAI.getClass();
                return new C8985OooO0oo(bsUTWEAMAI, cwbn6pumkk, cwbn6pumkk2, OooO0oo5, 5);
            case 5:
                int[] iArr16 = new int[5];
                int[] iArr17 = new int[5];
                int i27 = 0;
                for (int i28 = 0; i28 < this.o0000OO; i28++) {
                    int i29 = ((i28 ^ i) - 1) >> 31;
                    for (int i30 = 0; i30 < 5; i30++) {
                        int i31 = iArr16[i30];
                        int[] iArr18 = (int[]) this.o0000OOO;
                        iArr16[i30] = i31 ^ (iArr18[i27 + i30] & i29);
                        iArr17[i30] = iArr17[i30] ^ (iArr18[(i27 + 5) + i30] & i29);
                    }
                    i27 += 10;
                }
                OooO00o oooO00o3 = new OooO00o(iArr16);
                OooO00o oooO00o4 = new OooO00o(iArr17);
                C8982OooO0Oo[] OooO0oo6 = oOOO0O0O.oOO0Oo00.SJowARcXwM.SECP160R2_AFFINE_ZS;
                oOOO0O0O.oOO0Oo00.SJowARcXwM sJowARcXwM = (oOOO0O0O.oOO0Oo00.SJowARcXwM) this.o0000OOo;
                sJowARcXwM.getClass();
                return new C8985OooO0oo(sJowARcXwM, oooO00o3, oooO00o4, OooO0oo6, 6);
            case 6:
                int[] iArr19 = new int[6];
                int[] iArr20 = new int[6];
                int i32 = 0;
                for (int i33 = 0; i33 < this.o0000OO; i33++) {
                    int i34 = ((i33 ^ i) - 1) >> 31;
                    for (int i35 = 0; i35 < 6; i35++) {
                        int i36 = iArr19[i35];
                        int[] iArr21 = (int[]) this.o0000OOO;
                        iArr19[i35] = i36 ^ (iArr21[i32 + i35] & i34);
                        iArr20[i35] = iArr20[i35] ^ (iArr21[(i32 + 6) + i35] & i34);
                    }
                    i32 += 12;
                }
                C8999OooO0Oo oooO0Oo = new C8999OooO0Oo(iArr19);
                C8999OooO0Oo oooO0Oo2 = new C8999OooO0Oo(iArr20);
                C8982OooO0Oo[] OooO0oo7 = OooO0O0.SECP192K1_AFFINE_ZS;
                OooO0O0 oooO0O0 = (OooO0O0) this.o0000OOo;
                oooO0O0.getClass();
                return new C8985OooO0oo(oooO0O0, oooO0Oo, oooO0Oo2, OooO0oo7, 7);
            case 7:
                int[] iArr22 = new int[6];
                int[] iArr23 = new int[6];
                int i37 = 0;
                for (int i38 = 0; i38 < this.o0000OO; i38++) {
                    int i39 = ((i38 ^ i) - 1) >> 31;
                    for (int i40 = 0; i40 < 6; i40++) {
                        int i41 = iArr22[i40];
                        int[] iArr24 = (int[]) this.o0000OOO;
                        iArr22[i40] = i41 ^ (iArr24[i37 + i40] & i39);
                        iArr23[i40] = iArr23[i40] ^ (iArr24[(i37 + 6) + i40] & i39);
                    }
                    i37 += 12;
                }
                C9001OooO0oO oooO0oO = new C9001OooO0oO(iArr22);
                C9001OooO0oO oooO0oO2 = new C9001OooO0oO(iArr23);
                C8982OooO0Oo[] OooO0oo8 = C9000OooO0o0.SECP192R1_AFFINE_ZS;
                C9000OooO0o0 oooO0o0 = (C9000OooO0o0) this.o0000OOo;
                oooO0o0.getClass();
                return new C8985OooO0oo(oooO0o0, oooO0oO, oooO0oO2, OooO0oo8, 8);
            case 8:
                int[] iArr25 = new int[7];
                int[] iArr26 = new int[7];
                int i42 = 0;
                for (int i43 = 0; i43 < this.o0000OO; i43++) {
                    int i44 = ((i43 ^ i) - 1) >> 31;
                    for (int i45 = 0; i45 < 7; i45++) {
                        int i46 = iArr25[i45];
                        int[] iArr27 = (int[]) this.o0000OOO;
                        iArr25[i45] = i46 ^ (iArr27[i42 + i45] & i44);
                        iArr26[i45] = iArr26[i45] ^ (iArr27[(i42 + 7) + i45] & i44);
                    }
                    i42 += 14;
                }
                OooOO0 oooOO0 = new OooOO0(iArr25);
                OooOO0 oooOO02 = new OooOO0(iArr26);
                C8982OooO0Oo[] OooO0oo9 = C9002OooO0oo.SECP224K1_AFFINE_ZS;
                C9002OooO0oo oooO0oo = (C9002OooO0oo) this.o0000OOo;
                oooO0oo.getClass();
                return new C8985OooO0oo(oooO0oo, oooOO0, oooOO02, OooO0oo9, 9);
            case 9:
                int[] iArr28 = new int[7];
                int[] iArr29 = new int[7];
                int i47 = 0;
                for (int i48 = 0; i48 < this.o0000OO; i48++) {
                    int i49 = ((i48 ^ i) - 1) >> 31;
                    for (int i50 = 0; i50 < 7; i50++) {
                        int i51 = iArr28[i50];
                        int[] iArr30 = (int[]) this.o0000OOO;
                        iArr28[i50] = i51 ^ (iArr30[i47 + i50] & i49);
                        iArr29[i50] = iArr29[i50] ^ (iArr30[(i47 + 7) + i50] & i49);
                    }
                    i47 += 14;
                }
                OooOOO0 oooOOO0 = new OooOOO0(iArr28);
                OooOOO0 oooOOO02 = new OooOOO0(iArr29);
                C8982OooO0Oo[] OooO0oo10 = OooOO0O.SECP224R1_AFFINE_ZS;
                OooOO0O oooOO0O = (OooOO0O) this.o0000OOo;
                oooOO0O.getClass();
                return new C8985OooO0oo(oooOO0O, oooOOO0, oooOOO02, OooO0oo10, 10);
            case 10:
                int[] iArr31 = new int[8];
                int[] iArr32 = new int[8];
                int i52 = 0;
                for (int i53 = 0; i53 < this.o0000OO; i53++) {
                    int i54 = ((i53 ^ i) - 1) >> 31;
                    for (int i55 = 0; i55 < 8; i55++) {
                        int i56 = iArr31[i55];
                        int[] iArr33 = (int[]) this.o0000OOO;
                        iArr31[i55] = i56 ^ (iArr33[i52 + i55] & i54);
                        iArr32[i55] = iArr32[i55] ^ (iArr33[(i52 + 8) + i55] & i54);
                    }
                    i52 += 16;
                }
                C9004OooOOOo oooOOOo = new C9004OooOOOo(iArr31);
                C9004OooOOOo oooOOOo2 = new C9004OooOOOo(iArr32);
                C8982OooO0Oo[] OooO0oo11 = OooOOO.SECP256K1_AFFINE_ZS;
                OooOOO oooOOO = (OooOOO) this.o0000OOo;
                oooOOO.getClass();
                return new C8985OooO0oo(oooOOO, oooOOOo, oooOOOo2, OooO0oo11, 11);
            case 11:
                int[] iArr34 = new int[8];
                int[] iArr35 = new int[8];
                int i57 = 0;
                for (int i58 = 0; i58 < this.o0000OO; i58++) {
                    int i59 = ((i58 ^ i) - 1) >> 31;
                    for (int i60 = 0; i60 < 8; i60++) {
                        int i61 = iArr34[i60];
                        int[] iArr36 = (int[]) this.o0000OOO;
                        iArr34[i60] = i61 ^ (iArr36[i57 + i60] & i59);
                        iArr35[i60] = iArr35[i60] ^ (iArr36[(i57 + 8) + i60] & i59);
                    }
                    i57 += 16;
                }
                C9007OooOOoo oooOOoo = new C9007OooOOoo(iArr34);
                C9007OooOOoo oooOOoo2 = new C9007OooOOoo(iArr35);
                C8982OooO0Oo[] OooO0oo12 = C9006OooOOo0.SECP256R1_AFFINE_ZS;
                C9006OooOOo0 oooOOo0 = (C9006OooOOo0) this.o0000OOo;
                oooOOo0.getClass();
                return new C8985OooO0oo(oooOOo0, oooOOoo, oooOOoo2, OooO0oo12, 12);
            case 12:
                int[] iArr37 = new int[12];
                int[] iArr38 = new int[12];
                int i62 = 0;
                for (int i63 = 0; i63 < this.o0000OO; i63++) {
                    int i64 = ((i63 ^ i) - 1) >> 31;
                    for (int i65 = 0; i65 < 12; i65++) {
                        int i66 = iArr37[i65];
                        int[] iArr39 = (int[]) this.o0000OOO;
                        iArr37[i65] = i66 ^ (iArr39[i62 + i65] & i64);
                        iArr38[i65] = iArr38[i65] ^ (iArr39[(i62 + 12) + i65] & i64);
                    }
                    i62 += 24;
                }
                C9009OooOo0O oooOo0O = new C9009OooOo0O(iArr37);
                C9009OooOo0O oooOo0O2 = new C9009OooOo0O(iArr38);
                C8982OooO0Oo[] OooO0oo13 = OooOo00.SECP384R1_AFFINE_ZS;
                OooOo00 oooOo00 = (OooOo00) this.o0000OOo;
                oooOo00.getClass();
                return new C8985OooO0oo(oooOo00, oooOo0O, oooOo0O2, OooO0oo13, 13);
            case 13:
                int[] iArr40 = new int[17];
                int[] iArr41 = new int[17];
                int i67 = 0;
                for (int i68 = 0; i68 < this.o0000OO; i68++) {
                    int i69 = ((i68 ^ i) - 1) >> 31;
                    for (int i70 = 0; i70 < 17; i70++) {
                        int i71 = iArr40[i70];
                        int[] iArr42 = (int[]) this.o0000OOO;
                        iArr40[i70] = i71 ^ (iArr42[i67 + i70] & i69);
                        iArr41[i70] = iArr41[i70] ^ (iArr42[(i67 + 17) + i70] & i69);
                    }
                    i67 += 34;
                }
                C9012OooOoO0 oooOoO0 = new C9012OooOoO0(iArr40);
                C9012OooOoO0 oooOoO02 = new C9012OooOoO0(iArr41);
                C8982OooO0Oo[] OooO0oo14 = C9010OooOo0o.SECP521R1_AFFINE_ZS;
                C9010OooOo0o oooOo0o = (C9010OooOo0o) this.o0000OOo;
                oooOo0o.getClass();
                return new C8985OooO0oo(oooOo0o, oooOoO0, oooOoO02, OooO0oo14, 14);
            case 14:
                long[] jArr = new long[2];
                long[] jArr2 = new long[2];
                int i72 = 0;
                for (int i73 = 0; i73 < this.o0000OO; i73++) {
                    long j = (long) (((i73 ^ i) - 1) >> 31);
                    for (int i74 = 0; i74 < 2; i74++) {
                        long j2 = jArr[i74];
                        long[] jArr3 = (long[]) this.o0000OOO;
                        jArr[i74] = j2 ^ (jArr3[i72 + i74] & j);
                        jArr2[i74] = jArr2[i74] ^ (jArr3[(i72 + 2) + i74] & j);
                    }
                    i72 += 4;
                }
                C9013OooOoOO oooOoOO = new C9013OooOoOO(jArr);
                C9013OooOoOO oooOoOO2 = new C9013OooOoOO(jArr2);
                C8982OooO0Oo[] OooO = C9015OooOoo0.SECT113R1_AFFINE_ZS;
                C9015OooOoo0 oooOoo0 = (C9015OooOoo0) this.o0000OOo;
                oooOoo0.getClass();
                return new C9014OooOoo(oooOoo0, oooOoOO, oooOoOO2, OooO, 0);
            case 15:
                long[] jArr4 = new long[2];
                long[] jArr5 = new long[2];
                int i75 = 0;
                for (int i76 = 0; i76 < this.o0000OO; i76++) {
                    long j3 = (long) (((i76 ^ i) - 1) >> 31);
                    for (int i77 = 0; i77 < 2; i77++) {
                        long j4 = jArr4[i77];
                        long[] jArr6 = (long[]) this.o0000OOO;
                        jArr4[i77] = j4 ^ (jArr6[i75 + i77] & j3);
                        jArr5[i77] = jArr5[i77] ^ (jArr6[(i75 + 2) + i77] & j3);
                    }
                    i75 += 4;
                }
                C9013OooOoOO oooOoOO3 = new C9013OooOoOO(jArr4);
                C9013OooOoOO oooOoOO4 = new C9013OooOoOO(jArr5);
                C8982OooO0Oo[] OooO2 = C9016OooOooO.SECT113R2_AFFINE_ZS;
                C9016OooOooO oooOooO = (C9016OooOooO) this.o0000OOo;
                oooOooO.getClass();
                return new C9014OooOoo(oooOooO, oooOoOO3, oooOoOO4, OooO2, 1);
            case 16:
                long[] jArr7 = new long[3];
                long[] jArr8 = new long[3];
                int i78 = 0;
                for (int i79 = 0; i79 < this.o0000OO; i79++) {
                    long j5 = (long) (((i79 ^ i) - 1) >> 31);
                    for (int i80 = 0; i80 < 3; i80++) {
                        long j6 = jArr7[i80];
                        long[] jArr9 = (long[]) this.o0000OOO;
                        jArr7[i80] = j6 ^ (jArr9[i78 + i80] & j5);
                        jArr8[i80] = jArr8[i80] ^ (jArr9[(i78 + 3) + i80] & j5);
                    }
                    i78 += 6;
                }
                Oooo000 oooo000 = new Oooo000(jArr7);
                Oooo000 oooo0002 = new Oooo000(jArr8);
                C8982OooO0Oo[] OooO3 = C9019Oooo00O.SECT131R1_AFFINE_ZS;
                C9019Oooo00O oooo00O = (C9019Oooo00O) this.o0000OOo;
                oooo00O.getClass();
                return new C9014OooOoo(oooo00O, oooo000, oooo0002, OooO3, 2);
            case 17:
                long[] jArr10 = new long[3];
                long[] jArr11 = new long[3];
                int i81 = 0;
                for (int i82 = 0; i82 < this.o0000OO; i82++) {
                    long j7 = (long) (((i82 ^ i) - 1) >> 31);
                    for (int i83 = 0; i83 < 3; i83++) {
                        long j8 = jArr10[i83];
                        long[] jArr12 = (long[]) this.o0000OOO;
                        jArr10[i83] = j8 ^ (jArr12[i81 + i83] & j7);
                        jArr11[i83] = jArr11[i83] ^ (jArr12[(i81 + 3) + i83] & j7);
                    }
                    i81 += 6;
                }
                Oooo000 oooo0003 = new Oooo000(jArr10);
                Oooo000 oooo0004 = new Oooo000(jArr11);
                C8982OooO0Oo[] OooO4 = C9020Oooo00o.SECT131R2_AFFINE_ZS;
                C9020Oooo00o oooo00o = (C9020Oooo00o) this.o0000OOo;
                oooo00o.getClass();
                return new C9014OooOoo(oooo00o, oooo0003, oooo0004, OooO4, 3);
            case 18:
                long[] jArr13 = new long[3];
                long[] jArr14 = new long[3];
                int i84 = 0;
                for (int i85 = 0; i85 < this.o0000OO; i85++) {
                    long j9 = (long) (((i85 ^ i) - 1) >> 31);
                    for (int i86 = 0; i86 < 3; i86++) {
                        long j10 = jArr13[i86];
                        long[] jArr15 = (long[]) this.o0000OOO;
                        jArr13[i86] = j10 ^ (jArr15[i84 + i86] & j9);
                        jArr14[i86] = jArr14[i86] ^ (jArr15[(i84 + 3) + i86] & j9);
                    }
                    i84 += 6;
                }
                C9021Oooo0O0 oooo0O0 = new C9021Oooo0O0(jArr13);
                C9021Oooo0O0 oooo0O02 = new C9021Oooo0O0(jArr14);
                C8982OooO0Oo[] OooO5 = C9022Oooo0OO.SECT163K1_AFFINE_ZS;
                C9022Oooo0OO oooo0OO = (C9022Oooo0OO) this.o0000OOo;
                oooo0OO.getClass();
                return new C9014OooOoo(oooo0OO, oooo0O0, oooo0O02, OooO5, 4);
            case 19:
                long[] jArr16 = new long[3];
                long[] jArr17 = new long[3];
                int i87 = 0;
                for (int i88 = 0; i88 < this.o0000OO; i88++) {
                    long j11 = (long) (((i88 ^ i) - 1) >> 31);
                    for (int i89 = 0; i89 < 3; i89++) {
                        long j12 = jArr16[i89];
                        long[] jArr18 = (long[]) this.o0000OOO;
                        jArr16[i89] = j12 ^ (jArr18[i87 + i89] & j11);
                        jArr17[i89] = jArr17[i89] ^ (jArr18[(i87 + 3) + i89] & j11);
                    }
                    i87 += 6;
                }
                C9021Oooo0O0 oooo0O03 = new C9021Oooo0O0(jArr16);
                C9021Oooo0O0 oooo0O04 = new C9021Oooo0O0(jArr17);
                C8982OooO0Oo[] OooO6 = C9024Oooo0o0.SECT163R1_AFFINE_ZS;
                C9024Oooo0o0 oooo0o0 = (C9024Oooo0o0) this.o0000OOo;
                oooo0o0.getClass();
                return new C9014OooOoo(oooo0o0, oooo0O03, oooo0O04, OooO6, 5);
            case 20:
                long[] jArr19 = new long[3];
                long[] jArr20 = new long[3];
                int i90 = 0;
                for (int i91 = 0; i91 < this.o0000OO; i91++) {
                    long j13 = (long) (((i91 ^ i) - 1) >> 31);
                    for (int i92 = 0; i92 < 3; i92++) {
                        long j14 = jArr19[i92];
                        long[] jArr21 = (long[]) this.o0000OOO;
                        jArr19[i92] = j14 ^ (jArr21[i90 + i92] & j13);
                        jArr20[i92] = jArr20[i92] ^ (jArr21[(i90 + 3) + i92] & j13);
                    }
                    i90 += 6;
                }
                C9021Oooo0O0 oooo0O05 = new C9021Oooo0O0(jArr19);
                C9021Oooo0O0 oooo0O06 = new C9021Oooo0O0(jArr20);
                C8982OooO0Oo[] OooO7 = C9023Oooo0o.SECT163R2_AFFINE_ZS;
                C9023Oooo0o oooo0o = (C9023Oooo0o) this.o0000OOo;
                oooo0o.getClass();
                return new C9014OooOoo(oooo0o, oooo0O05, oooo0O06, OooO7, 6);
            case 21:
                long[] jArr22 = new long[4];
                long[] jArr23 = new long[4];
                int i93 = 0;
                for (int i94 = 0; i94 < this.o0000OO; i94++) {
                    long j15 = (long) (((i94 ^ i) - 1) >> 31);
                    for (int i95 = 0; i95 < 4; i95++) {
                        long j16 = jArr22[i95];
                        long[] jArr24 = (long[]) this.o0000OOO;
                        jArr22[i95] = j16 ^ (jArr24[i93 + i95] & j15);
                        jArr23[i95] = jArr23[i95] ^ (jArr24[(i93 + 4) + i95] & j15);
                    }
                    i93 += 8;
                }
                C9026Oooo0oo oooo0oo = new C9026Oooo0oo(jArr22);
                C9026Oooo0oo oooo0oo2 = new C9026Oooo0oo(jArr23);
                C8982OooO0Oo[] OooO8 = C9018Oooo.SECT193R1_AFFINE_ZS;
                C9018Oooo oooo = (C9018Oooo) this.o0000OOo;
                oooo.getClass();
                return new C9014OooOoo(oooo, oooo0oo, oooo0oo2, OooO8, 7);
            case 22:
                long[] jArr25 = new long[4];
                long[] jArr26 = new long[4];
                int i96 = 0;
                for (int i97 = 0; i97 < this.o0000OO; i97++) {
                    long j17 = (long) (((i97 ^ i) - 1) >> 31);
                    for (int i98 = 0; i98 < 4; i98++) {
                        long j18 = jArr25[i98];
                        long[] jArr27 = (long[]) this.o0000OOO;
                        jArr25[i98] = j18 ^ (jArr27[i96 + i98] & j17);
                        jArr26[i98] = jArr26[i98] ^ (jArr27[(i96 + 4) + i98] & j17);
                    }
                    i96 += 8;
                }
                C9026Oooo0oo oooo0oo3 = new C9026Oooo0oo(jArr25);
                C9026Oooo0oo oooo0oo4 = new C9026Oooo0oo(jArr26);
                C8982OooO0Oo[] OooO9 = C9029OoooO00.SECT193R2_AFFINE_ZS;
                C9029OoooO00 ooooO00 = (C9029OoooO00) this.o0000OOo;
                ooooO00.getClass();
                return new C9014OooOoo(ooooO00, oooo0oo3, oooo0oo4, OooO9, 8);
            case 23:
                long[] jArr28 = new long[4];
                long[] jArr29 = new long[4];
                int i99 = 0;
                for (int i100 = 0; i100 < this.o0000OO; i100++) {
                    long j19 = (long) (((i100 ^ i) - 1) >> 31);
                    for (int i101 = 0; i101 < 4; i101++) {
                        long j20 = jArr28[i101];
                        long[] jArr30 = (long[]) this.o0000OOO;
                        jArr28[i101] = j20 ^ (jArr30[i99 + i101] & j19);
                        jArr29[i101] = jArr29[i101] ^ (jArr30[(i99 + 4) + i101] & j19);
                    }
                    i99 += 8;
                }
                C9030OoooO0O ooooO0O = new C9030OoooO0O(jArr28);
                C9030OoooO0O ooooO0O2 = new C9030OoooO0O(jArr29);
                C8982OooO0Oo[] OooO10 = C9027OoooO.SECT233K1_AFFINE_ZS;
                C9027OoooO ooooO = (C9027OoooO) this.o0000OOo;
                ooooO.getClass();
                return new C9014OooOoo(ooooO, ooooO0O, ooooO0O2, OooO10, 9);
            case 24:
                long[] jArr31 = new long[4];
                long[] jArr32 = new long[4];
                int i102 = 0;
                for (int i103 = 0; i103 < this.o0000OO; i103++) {
                    long j21 = (long) (((i103 ^ i) - 1) >> 31);
                    for (int i104 = 0; i104 < 4; i104++) {
                        long j22 = jArr31[i104];
                        long[] jArr33 = (long[]) this.o0000OOO;
                        jArr31[i104] = j22 ^ (jArr33[i102 + i104] & j21);
                        jArr32[i104] = jArr32[i104] ^ (jArr33[(i102 + 4) + i104] & j21);
                    }
                    i102 += 8;
                }
                C9030OoooO0O ooooO0O3 = new C9030OoooO0O(jArr31);
                C9030OoooO0O ooooO0O4 = new C9030OoooO0O(jArr32);
                C8982OooO0Oo[] OooO11 = C9031OoooOO0.SECT233R1_AFFINE_ZS;
                C9031OoooOO0 ooooOO0 = (C9031OoooOO0) this.o0000OOo;
                ooooOO0.getClass();
                return new C9014OooOoo(ooooOO0, ooooO0O3, ooooO0O4, OooO11, 10);
            case 25:
                long[] jArr34 = new long[4];
                long[] jArr35 = new long[4];
                int i105 = 0;
                for (int i106 = 0; i106 < this.o0000OO; i106++) {
                    long j23 = (long) (((i106 ^ i) - 1) >> 31);
                    for (int i107 = 0; i107 < 4; i107++) {
                        long j24 = jArr34[i107];
                        long[] jArr36 = (long[]) this.o0000OOO;
                        jArr34[i107] = j24 ^ (jArr36[i105 + i107] & j23);
                        jArr35[i107] = jArr35[i107] ^ (jArr36[(i105 + 4) + i107] & j23);
                    }
                    i105 += 8;
                }
                C9032OoooOOO ooooOOO = new C9032OoooOOO(jArr34);
                C9032OoooOOO ooooOOO2 = new C9032OoooOOO(jArr35);
                C8982OooO0Oo[] OooO12 = C9033OoooOOo.SECT239K1_AFFINE_ZS;
                C9033OoooOOo ooooOOo = (C9033OoooOOo) this.o0000OOo;
                ooooOOo.getClass();
                return new C9014OooOoo(ooooOOo, ooooOOO, ooooOOO2, OooO12, 11);
            case 26:
                long[] jArr37 = new long[5];
                long[] jArr38 = new long[5];
                int i108 = 0;
                for (int i109 = 0; i109 < this.o0000OO; i109++) {
                    long j25 = (long) (((i109 ^ i) - 1) >> 31);
                    for (int i110 = 0; i110 < 5; i110++) {
                        long j26 = jArr37[i110];
                        long[] jArr39 = (long[]) this.o0000OOO;
                        jArr37[i110] = j26 ^ (jArr39[i108 + i110] & j25);
                        jArr38[i110] = jArr38[i110] ^ (jArr39[(i108 + 5) + i110] & j25);
                    }
                    i108 += 10;
                }
                C9035OoooOoO ooooOoO = new C9035OoooOoO(jArr37);
                C9035OoooOoO ooooOoO2 = new C9035OoooOoO(jArr38);
                C8982OooO0Oo[] OooO13 = C9036OoooOoo.SECT283K1_AFFINE_ZS;
                C9036OoooOoo ooooOoo = (C9036OoooOoo) this.o0000OOo;
                ooooOoo.getClass();
                return new C9014OooOoo(ooooOoo, ooooOoO, ooooOoO2, OooO13, 12);
            case 27:
                long[] jArr40 = new long[5];
                long[] jArr41 = new long[5];
                int i111 = 0;
                for (int i112 = 0; i112 < this.o0000OO; i112++) {
                    long j27 = (long) (((i112 ^ i) - 1) >> 31);
                    for (int i113 = 0; i113 < 5; i113++) {
                        long j28 = jArr40[i113];
                        long[] jArr42 = (long[]) this.o0000OOO;
                        jArr40[i113] = j28 ^ (jArr42[i111 + i113] & j27);
                        jArr41[i113] = jArr41[i113] ^ (jArr42[(i111 + 5) + i113] & j27);
                    }
                    i111 += 10;
                }
                C9035OoooOoO ooooOoO3 = new C9035OoooOoO(jArr40);
                C9035OoooOoO ooooOoO4 = new C9035OoooOoO(jArr41);
                C8982OooO0Oo[] OooO14 = C9037Ooooo00.SECT283R1_AFFINE_ZS;
                C9037Ooooo00 ooooo00 = (C9037Ooooo00) this.o0000OOo;
                ooooo00.getClass();
                return new C9014OooOoo(ooooo00, ooooOoO3, ooooOoO4, OooO14, 13);
            case 28:
                return OooOoo(i);
            default:
                long[] jArr43 = new long[7];
                long[] jArr44 = new long[7];
                int i114 = 0;
                for (int i115 = 0; i115 < this.o0000OO; i115++) {
                    long j29 = (long) (((i115 ^ i) - 1) >> 31);
                    for (int i116 = 0; i116 < 7; i116++) {
                        long j30 = jArr43[i116];
                        long[] jArr45 = (long[]) this.o0000OOO;
                        jArr43[i116] = j30 ^ (jArr45[i114 + i116] & j29);
                        jArr44[i116] = jArr44[i116] ^ (jArr45[(i114 + 7) + i116] & j29);
                    }
                    i114 += 14;
                }
                C9039OooooO0 oooooO0 = new C9039OooooO0(jArr43);
                C9039OooooO0 oooooO02 = new C9039OooooO0(jArr44);
                C8982OooO0Oo[] OooO15 = C9041OooooOo.SECT409R1_AFFINE_ZS;
                C9041OooooOo oooooOo = (C9041OooooOo) this.o0000OOo;
                oooooOo.getClass();
                return new C9014OooOoo(oooooOo, oooooO0, oooooO02, OooO15, 15);
        }
    }
}
