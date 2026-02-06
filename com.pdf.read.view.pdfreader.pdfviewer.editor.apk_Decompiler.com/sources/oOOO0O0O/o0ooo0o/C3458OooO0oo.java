package oOOO0O0O.o0OOO0o;

import java.util.Arrays;
import oOOO0O0O.o00O0O.SJowARcXwM;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0ooO00o.C6676OooO0o;
import oOOO0O0O.oO0oO0.C8179OooO0oO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOOoO.C8301R7N8DF4OVS;
import oOOO0O0O.oo0o0Oo.HISPj7KHQ7;
import oOOO0O0O.oo0o0Oo.eyd3OXAZgV;

/* renamed from: oOOO0O0O.o0OOO0o.OooO0oo  reason: case insensitive filesystem */
public final class C3458OooO0oo {
    /* access modifiers changed from: private */
    public static final C3458OooO0oo EMPTY = new C3458OooO0oo(0, 0, new Object[0], (eyd3OXAZgV) null);
    private Object[] buffer;
    private int dataMap;
    private int nodeMap;
    private final eyd3OXAZgV ownedBy;

    public C3458OooO0oo(int i, int i2, Object[] objArr, eyd3OXAZgV eyd3oxazgv) {
        this.dataMap = i;
        this.nodeMap = i2;
        this.ownedBy = eyd3oxazgv;
        this.buffer = objArr;
    }

    public static C3458OooO0oo OooO0Oo(int i, Object obj, Object obj2, int i2, Object obj3, Object obj4, int i3, eyd3OXAZgV eyd3oxazgv) {
        Object obj5 = obj;
        Object obj6 = obj2;
        Object obj7 = obj3;
        Object obj8 = obj4;
        int i4 = i3;
        eyd3OXAZgV eyd3oxazgv2 = eyd3oxazgv;
        if (i4 > 30) {
            return new C3458OooO0oo(0, 0, new Object[]{obj, obj2, obj7, obj8}, eyd3oxazgv2);
        }
        int i5 = i;
        int Oooo000 = C3607eyd3OXAZgV.Oooo000(i, i4);
        int i6 = i2;
        int Oooo0002 = C3607eyd3OXAZgV.Oooo000(i2, i4);
        if (Oooo000 != Oooo0002) {
            return new C3458OooO0oo((1 << Oooo000) | (1 << Oooo0002), 0, Oooo000 < Oooo0002 ? new Object[]{obj5, obj6, obj7, obj8} : new Object[]{obj7, obj8, obj5, obj6}, eyd3oxazgv2);
        }
        return new C3458OooO0oo(0, 1 << Oooo000, new Object[]{OooO0Oo(i, obj, obj2, i2, obj3, obj4, i4 + 5, eyd3oxazgv)}, eyd3oxazgv2);
    }

    public final boolean BsUTWEAMAI(int i, int i2, Object obj) {
        int Oooo000 = 1 << C3607eyd3OXAZgV.Oooo000(i, i2);
        if (OooO0O0(Oooo000)) {
            return C8255OooO0o0.OooO0o(obj, this.buffer[SJowARcXwM(Oooo000)]);
        } else if (!OooO0OO(Oooo000)) {
            return false;
        } else {
            C3458OooO0oo OooOOO0 = OooOOO0(OooOOO(Oooo000));
            return i2 == 30 ? OooOOO0.DxDJysLV5r(obj) : OooOOO0.BsUTWEAMAI(i, i2 + 5, obj);
        }
    }

    public final boolean DxDJysLV5r(Object obj) {
        C8301R7N8DF4OVS o00000oO = C6676OooO0o.o00000oO(2, C6676OooO0o.o0000oo(0, this.buffer.length));
        int HISPj7KHQ7 = o00000oO.HISPj7KHQ7();
        int DxDJysLV5r = o00000oO.DxDJysLV5r();
        int BsUTWEAMAI = o00000oO.BsUTWEAMAI();
        if ((BsUTWEAMAI > 0 && HISPj7KHQ7 <= DxDJysLV5r) || (BsUTWEAMAI < 0 && DxDJysLV5r <= HISPj7KHQ7)) {
            while (!C8255OooO0o0.OooO0o(obj, this.buffer[HISPj7KHQ7])) {
                if (HISPj7KHQ7 != DxDJysLV5r) {
                    HISPj7KHQ7 += BsUTWEAMAI;
                }
            }
            return true;
        }
        return false;
    }

    public final C3458OooO0oo OooO(int i, Object obj, Object obj2, int i2, BsUTWEAMAI bsUTWEAMAI) {
        C3458OooO0oo OooO;
        Object obj3 = obj;
        Object obj4 = obj2;
        int i3 = i2;
        BsUTWEAMAI bsUTWEAMAI2 = bsUTWEAMAI;
        int i4 = i;
        int Oooo000 = 1 << C3607eyd3OXAZgV.Oooo000(i, i2);
        if (OooO0O0(Oooo000)) {
            int SJowARcXwM = SJowARcXwM(Oooo000);
            return (!C8255OooO0o0.OooO0o(obj, this.buffer[SJowARcXwM]) || !C8255OooO0o0.OooO0o(obj2, OooOOo(SJowARcXwM))) ? this : OooOO0(SJowARcXwM, Oooo000, bsUTWEAMAI2);
        } else if (!OooO0OO(Oooo000)) {
            return this;
        } else {
            int OooOOO = OooOOO(Oooo000);
            C3458OooO0oo OooOOO0 = OooOOO0(OooOOO);
            if (i3 == 30) {
                C8301R7N8DF4OVS o00000oO = C6676OooO0o.o00000oO(2, C6676OooO0o.o0000oo(0, OooOOO0.buffer.length));
                int HISPj7KHQ7 = o00000oO.HISPj7KHQ7();
                int DxDJysLV5r = o00000oO.DxDJysLV5r();
                int BsUTWEAMAI = o00000oO.BsUTWEAMAI();
                if ((BsUTWEAMAI > 0 && HISPj7KHQ7 <= DxDJysLV5r) || (BsUTWEAMAI < 0 && DxDJysLV5r <= HISPj7KHQ7)) {
                    while (true) {
                        if (!C8255OooO0o0.OooO0o(obj, OooOOO0.buffer[HISPj7KHQ7]) || !C8255OooO0o0.OooO0o(obj2, OooOOO0.OooOOo(HISPj7KHQ7))) {
                            if (HISPj7KHQ7 == DxDJysLV5r) {
                                break;
                            }
                            HISPj7KHQ7 += BsUTWEAMAI;
                        } else {
                            OooO = OooOOO0.OooO0o0(HISPj7KHQ7, bsUTWEAMAI2);
                            break;
                        }
                    }
                }
                OooO = OooOOO0;
            } else {
                OooO = OooOOO0.OooO(i, obj, obj2, i3 + 5, bsUTWEAMAI);
            }
            return OooOO0O(OooOOO0, OooO, OooOOO, Oooo000, bsUTWEAMAI.OooO0O0());
        }
    }

    public final Object[] OooO00o() {
        return this.buffer;
    }

    public final boolean OooO0O0(int i) {
        return (i & this.dataMap) != 0;
    }

    public final boolean OooO0OO(int i) {
        return (i & this.nodeMap) != 0;
    }

    public final C3458OooO0oo OooO0o(int i, Object obj, Object obj2, int i2, BsUTWEAMAI bsUTWEAMAI) {
        C3458OooO0oo oooO0oo;
        int Oooo000 = 1 << C3607eyd3OXAZgV.Oooo000(i, i2);
        if (OooO0O0(Oooo000)) {
            int SJowARcXwM = SJowARcXwM(Oooo000);
            if (C8255OooO0o0.OooO0o(obj, this.buffer[SJowARcXwM])) {
                bsUTWEAMAI.OooO0Oo(OooOOo(SJowARcXwM));
                if (OooOOo(SJowARcXwM) == obj2) {
                    return this;
                }
                if (this.ownedBy == bsUTWEAMAI.OooO0O0()) {
                    this.buffer[SJowARcXwM + 1] = obj2;
                    return this;
                }
                bsUTWEAMAI.OooO0OO(bsUTWEAMAI.SJowARcXwM() + 1);
                Object[] objArr = this.buffer;
                Object[] copyOf = Arrays.copyOf(objArr, objArr.length);
                C8255OooO0o0.OooOO0o(copyOf, "copyOf(this, size)");
                copyOf[SJowARcXwM + 1] = obj2;
                return new C3458OooO0oo(this.dataMap, this.nodeMap, copyOf, bsUTWEAMAI.OooO0O0());
            }
            bsUTWEAMAI.OooO0o(bsUTWEAMAI.BsUTWEAMAI() + 1);
            eyd3OXAZgV OooO0O0 = bsUTWEAMAI.OooO0O0();
            if (this.ownedBy == OooO0O0) {
                this.buffer = Wja3o2vx62(SJowARcXwM, Oooo000, i, obj, obj2, i2, OooO0O0);
                this.dataMap ^= Oooo000;
                this.nodeMap |= Oooo000;
                return this;
            }
            return new C3458OooO0oo(this.dataMap ^ Oooo000, this.nodeMap | Oooo000, Wja3o2vx62(SJowARcXwM, Oooo000, i, obj, obj2, i2, OooO0O0), OooO0O0);
        } else if (OooO0OO(Oooo000)) {
            int OooOOO = OooOOO(Oooo000);
            C3458OooO0oo OooOOO0 = OooOOO0(OooOOO);
            if (i2 == 30) {
                C8301R7N8DF4OVS o00000oO = C6676OooO0o.o00000oO(2, C6676OooO0o.o0000oo(0, OooOOO0.buffer.length));
                int HISPj7KHQ7 = o00000oO.HISPj7KHQ7();
                int DxDJysLV5r = o00000oO.DxDJysLV5r();
                int BsUTWEAMAI = o00000oO.BsUTWEAMAI();
                if ((BsUTWEAMAI > 0 && HISPj7KHQ7 <= DxDJysLV5r) || (BsUTWEAMAI < 0 && DxDJysLV5r <= HISPj7KHQ7)) {
                    while (true) {
                        if (!C8255OooO0o0.OooO0o(obj, OooOOO0.buffer[HISPj7KHQ7])) {
                            if (HISPj7KHQ7 == DxDJysLV5r) {
                                break;
                            }
                            HISPj7KHQ7 += BsUTWEAMAI;
                        } else {
                            bsUTWEAMAI.OooO0Oo(OooOOO0.OooOOo(HISPj7KHQ7));
                            if (OooOOO0.ownedBy == bsUTWEAMAI.OooO0O0()) {
                                OooOOO0.buffer[HISPj7KHQ7 + 1] = obj2;
                                oooO0oo = OooOOO0;
                            } else {
                                bsUTWEAMAI.OooO0OO(bsUTWEAMAI.SJowARcXwM() + 1);
                                Object[] objArr2 = OooOOO0.buffer;
                                Object[] copyOf2 = Arrays.copyOf(objArr2, objArr2.length);
                                C8255OooO0o0.OooOO0o(copyOf2, "copyOf(this, size)");
                                copyOf2[HISPj7KHQ7 + 1] = obj2;
                                oooO0oo = new C3458OooO0oo(0, 0, copyOf2, bsUTWEAMAI.OooO0O0());
                            }
                        }
                    }
                }
                bsUTWEAMAI.OooO0o(bsUTWEAMAI.BsUTWEAMAI() + 1);
                oooO0oo = new C3458OooO0oo(0, 0, C3607eyd3OXAZgV.BsUTWEAMAI(OooOOO0.buffer, 0, obj, obj2), bsUTWEAMAI.OooO0O0());
            } else {
                oooO0oo = OooOOO0.OooO0o(i, obj, obj2, i2 + 5, bsUTWEAMAI);
            }
            return OooOOO0 == oooO0oo ? this : OooOO0o(OooOOO, oooO0oo, bsUTWEAMAI.OooO0O0());
        } else {
            bsUTWEAMAI.OooO0o(bsUTWEAMAI.BsUTWEAMAI() + 1);
            eyd3OXAZgV OooO0O02 = bsUTWEAMAI.OooO0O0();
            int SJowARcXwM2 = SJowARcXwM(Oooo000);
            if (this.ownedBy == OooO0O02) {
                this.buffer = C3607eyd3OXAZgV.BsUTWEAMAI(this.buffer, SJowARcXwM2, obj, obj2);
                this.dataMap |= Oooo000;
                return this;
            }
            return new C3458OooO0oo(this.dataMap | Oooo000, this.nodeMap, C3607eyd3OXAZgV.BsUTWEAMAI(this.buffer, SJowARcXwM2, obj, obj2), OooO0O02);
        }
    }

    public final C3458OooO0oo OooO0o0(int i, BsUTWEAMAI bsUTWEAMAI) {
        bsUTWEAMAI.OooO0o(bsUTWEAMAI.BsUTWEAMAI() - 1);
        bsUTWEAMAI.OooO0Oo(OooOOo(i));
        if (this.buffer.length == 2) {
            return null;
        }
        if (this.ownedBy != bsUTWEAMAI.OooO0O0()) {
            return new C3458OooO0oo(0, 0, C3607eyd3OXAZgV.R7N8DF4OVS(i, this.buffer), bsUTWEAMAI.OooO0O0());
        }
        this.buffer = C3607eyd3OXAZgV.R7N8DF4OVS(i, this.buffer);
        return this;
    }

    public final C3458OooO0oo OooO0oO(C3458OooO0oo oooO0oo, int i, HISPj7KHQ7 hISPj7KHQ7, BsUTWEAMAI bsUTWEAMAI) {
        C3458OooO0oo oooO0oo2;
        C3458OooO0oo oooO0oo3 = oooO0oo;
        int i2 = i;
        HISPj7KHQ7 hISPj7KHQ72 = hISPj7KHQ7;
        if (this == oooO0oo3) {
            hISPj7KHQ72.Wja3o2vx62(eyd3OXAZgV());
            return this;
        }
        int i3 = 1;
        if (i2 > 30) {
            eyd3OXAZgV OooO0O0 = bsUTWEAMAI.OooO0O0();
            Object[] objArr = this.buffer;
            Object[] copyOf = Arrays.copyOf(objArr, objArr.length + oooO0oo3.buffer.length);
            C8255OooO0o0.OooOO0o(copyOf, "copyOf(this, newSize)");
            int length = this.buffer.length;
            C8301R7N8DF4OVS o00000oO = C6676OooO0o.o00000oO(2, C6676OooO0o.o0000oo(0, oooO0oo3.buffer.length));
            int HISPj7KHQ7 = o00000oO.HISPj7KHQ7();
            int DxDJysLV5r = o00000oO.DxDJysLV5r();
            int BsUTWEAMAI = o00000oO.BsUTWEAMAI();
            if ((BsUTWEAMAI > 0 && HISPj7KHQ7 <= DxDJysLV5r) || (BsUTWEAMAI < 0 && DxDJysLV5r <= HISPj7KHQ7)) {
                while (true) {
                    if (!DxDJysLV5r(oooO0oo3.buffer[HISPj7KHQ7])) {
                        Object[] objArr2 = oooO0oo3.buffer;
                        copyOf[length] = objArr2[HISPj7KHQ7];
                        copyOf[length + 1] = objArr2[HISPj7KHQ7 + 1];
                        length += 2;
                    } else {
                        hISPj7KHQ72.eyd3OXAZgV(hISPj7KHQ7.HISPj7KHQ7() + 1);
                    }
                    if (HISPj7KHQ7 == DxDJysLV5r) {
                        break;
                    }
                    HISPj7KHQ7 += BsUTWEAMAI;
                }
            }
            if (length == this.buffer.length) {
                return this;
            }
            if (length == oooO0oo3.buffer.length) {
                return oooO0oo3;
            }
            if (length == copyOf.length) {
                return new C3458OooO0oo(0, 0, copyOf, OooO0O0);
            }
            Object[] copyOf2 = Arrays.copyOf(copyOf, length);
            C8255OooO0o0.OooOO0o(copyOf2, "copyOf(this, newSize)");
            return new C3458OooO0oo(0, 0, copyOf2, OooO0O0);
        }
        int i4 = this.nodeMap | oooO0oo3.nodeMap;
        int i5 = this.dataMap;
        int i6 = oooO0oo3.dataMap;
        int i7 = (i5 ^ i6) & (~i4);
        int i8 = i5 & i6;
        while (i8 != 0) {
            int lowestOneBit = Integer.lowestOneBit(i8);
            if (C8255OooO0o0.OooO0o(this.buffer[SJowARcXwM(lowestOneBit)], oooO0oo3.buffer[oooO0oo3.SJowARcXwM(lowestOneBit)])) {
                i7 |= lowestOneBit;
            } else {
                i4 |= lowestOneBit;
            }
            i8 ^= lowestOneBit;
        }
        if ((i4 & i7) == 0) {
            C3458OooO0oo oooO0oo4 = (C8255OooO0o0.OooO0o(this.ownedBy, bsUTWEAMAI.OooO0O0()) && this.dataMap == i7 && this.nodeMap == i4) ? this : new C3458OooO0oo(i7, i4, new Object[(Integer.bitCount(i4) + (Integer.bitCount(i7) * 2))], (eyd3OXAZgV) null);
            int i9 = 0;
            while (i4 != 0) {
                int lowestOneBit2 = Integer.lowestOneBit(i4);
                Object[] objArr3 = oooO0oo4.buffer;
                int length2 = (objArr3.length - i3) - i9;
                if (OooO0OO(lowestOneBit2)) {
                    oooO0oo2 = OooOOO0(OooOOO(lowestOneBit2));
                    if (oooO0oo3.OooO0OO(lowestOneBit2)) {
                        oooO0oo2 = oooO0oo2.OooO0oO(oooO0oo3.OooOOO0(oooO0oo3.OooOOO(lowestOneBit2)), i2 + 5, hISPj7KHQ72, bsUTWEAMAI);
                    } else {
                        BsUTWEAMAI bsUTWEAMAI2 = bsUTWEAMAI;
                        if (oooO0oo3.OooO0O0(lowestOneBit2)) {
                            int SJowARcXwM = oooO0oo3.SJowARcXwM(lowestOneBit2);
                            Object obj = oooO0oo3.buffer[SJowARcXwM];
                            Object OooOOo = oooO0oo3.OooOOo(SJowARcXwM);
                            int BsUTWEAMAI2 = bsUTWEAMAI.BsUTWEAMAI();
                            oooO0oo2 = oooO0oo2.OooO0o(obj != null ? obj.hashCode() : 0, obj, OooOOo, i2 + 5, bsUTWEAMAI);
                            if (bsUTWEAMAI.BsUTWEAMAI() == BsUTWEAMAI2) {
                                hISPj7KHQ72.eyd3OXAZgV(hISPj7KHQ7.HISPj7KHQ7() + i3);
                            }
                        }
                    }
                } else {
                    BsUTWEAMAI bsUTWEAMAI3 = bsUTWEAMAI;
                    if (oooO0oo3.OooO0OO(lowestOneBit2)) {
                        C3458OooO0oo OooOOO0 = oooO0oo3.OooOOO0(oooO0oo3.OooOOO(lowestOneBit2));
                        if (OooO0O0(lowestOneBit2)) {
                            int SJowARcXwM2 = SJowARcXwM(lowestOneBit2);
                            Object obj2 = this.buffer[SJowARcXwM2];
                            int i10 = i2 + 5;
                            if (OooOOO0.BsUTWEAMAI(obj2 != null ? obj2.hashCode() : 0, i10, obj2)) {
                                hISPj7KHQ72.eyd3OXAZgV(hISPj7KHQ7.HISPj7KHQ7() + 1);
                            } else {
                                oooO0oo2 = OooOOO0.OooO0o(obj2 != null ? obj2.hashCode() : 0, obj2, OooOOo(SJowARcXwM2), i10, bsUTWEAMAI);
                            }
                        }
                        oooO0oo2 = OooOOO0;
                    } else {
                        int SJowARcXwM3 = SJowARcXwM(lowestOneBit2);
                        Object obj3 = this.buffer[SJowARcXwM3];
                        Object OooOOo2 = OooOOo(SJowARcXwM3);
                        int SJowARcXwM4 = oooO0oo3.SJowARcXwM(lowestOneBit2);
                        Object obj4 = oooO0oo3.buffer[SJowARcXwM4];
                        oooO0oo2 = OooO0Oo(obj3 != null ? obj3.hashCode() : 0, obj3, OooOOo2, obj4 != null ? obj4.hashCode() : 0, obj4, oooO0oo3.OooOOo(SJowARcXwM4), i2 + 5, bsUTWEAMAI.OooO0O0());
                    }
                }
                objArr3[length2] = oooO0oo2;
                i9++;
                i4 ^= lowestOneBit2;
                i3 = 1;
            }
            int i11 = 0;
            while (i7 != 0) {
                int lowestOneBit3 = Integer.lowestOneBit(i7);
                int i12 = i11 * 2;
                if (!oooO0oo3.OooO0O0(lowestOneBit3)) {
                    int SJowARcXwM5 = SJowARcXwM(lowestOneBit3);
                    Object[] objArr4 = oooO0oo4.buffer;
                    objArr4[i12] = this.buffer[SJowARcXwM5];
                    objArr4[i12 + 1] = OooOOo(SJowARcXwM5);
                } else {
                    int SJowARcXwM6 = oooO0oo3.SJowARcXwM(lowestOneBit3);
                    Object[] objArr5 = oooO0oo4.buffer;
                    objArr5[i12] = oooO0oo3.buffer[SJowARcXwM6];
                    objArr5[i12 + 1] = oooO0oo3.OooOOo(SJowARcXwM6);
                    if (OooO0O0(lowestOneBit3)) {
                        hISPj7KHQ72.eyd3OXAZgV(hISPj7KHQ7.HISPj7KHQ7() + 1);
                        i11++;
                        i7 ^= lowestOneBit3;
                    }
                }
                i11++;
                i7 ^= lowestOneBit3;
            }
            return R7N8DF4OVS(oooO0oo4) ? this : oooO0oo3.R7N8DF4OVS(oooO0oo4) ? oooO0oo3 : oooO0oo4;
        }
        SJowARcXwM.Oooo00o("Check failed.");
        throw null;
    }

    public final C3458OooO0oo OooO0oo(int i, Object obj, int i2, BsUTWEAMAI bsUTWEAMAI) {
        C3458OooO0oo OooO0oo;
        int Oooo000 = 1 << C3607eyd3OXAZgV.Oooo000(i, i2);
        if (OooO0O0(Oooo000)) {
            int SJowARcXwM = SJowARcXwM(Oooo000);
            return C8255OooO0o0.OooO0o(obj, this.buffer[SJowARcXwM]) ? OooOO0(SJowARcXwM, Oooo000, bsUTWEAMAI) : this;
        } else if (!OooO0OO(Oooo000)) {
            return this;
        } else {
            int OooOOO = OooOOO(Oooo000);
            C3458OooO0oo OooOOO0 = OooOOO0(OooOOO);
            if (i2 == 30) {
                C8301R7N8DF4OVS o00000oO = C6676OooO0o.o00000oO(2, C6676OooO0o.o0000oo(0, OooOOO0.buffer.length));
                int HISPj7KHQ7 = o00000oO.HISPj7KHQ7();
                int DxDJysLV5r = o00000oO.DxDJysLV5r();
                int BsUTWEAMAI = o00000oO.BsUTWEAMAI();
                if ((BsUTWEAMAI > 0 && HISPj7KHQ7 <= DxDJysLV5r) || (BsUTWEAMAI < 0 && DxDJysLV5r <= HISPj7KHQ7)) {
                    while (true) {
                        if (!C8255OooO0o0.OooO0o(obj, OooOOO0.buffer[HISPj7KHQ7])) {
                            if (HISPj7KHQ7 == DxDJysLV5r) {
                                break;
                            }
                            HISPj7KHQ7 += BsUTWEAMAI;
                        } else {
                            OooO0oo = OooOOO0.OooO0o0(HISPj7KHQ7, bsUTWEAMAI);
                            break;
                        }
                    }
                }
                OooO0oo = OooOOO0;
            } else {
                OooO0oo = OooOOO0.OooO0oo(i, obj, i2 + 5, bsUTWEAMAI);
            }
            return OooOO0O(OooOOO0, OooO0oo, OooOOO, Oooo000, bsUTWEAMAI.OooO0O0());
        }
    }

    public final C3458OooO0oo OooOO0(int i, int i2, BsUTWEAMAI bsUTWEAMAI) {
        bsUTWEAMAI.OooO0o(bsUTWEAMAI.BsUTWEAMAI() - 1);
        bsUTWEAMAI.OooO0Oo(OooOOo(i));
        if (this.buffer.length == 2) {
            return null;
        }
        if (this.ownedBy == bsUTWEAMAI.OooO0O0()) {
            this.buffer = C3607eyd3OXAZgV.R7N8DF4OVS(i, this.buffer);
            this.dataMap ^= i2;
            return this;
        }
        return new C3458OooO0oo(i2 ^ this.dataMap, this.nodeMap, C3607eyd3OXAZgV.R7N8DF4OVS(i, this.buffer), bsUTWEAMAI.OooO0O0());
    }

    public final C3458OooO0oo OooOO0O(C3458OooO0oo oooO0oo, C3458OooO0oo oooO0oo2, int i, int i2, eyd3OXAZgV eyd3oxazgv) {
        if (oooO0oo2 == null) {
            Object[] objArr = this.buffer;
            if (objArr.length == 1) {
                return null;
            }
            if (this.ownedBy == eyd3oxazgv) {
                this.buffer = C3607eyd3OXAZgV.cWbN6pumKk(i, objArr);
                this.nodeMap ^= i2;
            } else {
                return new C3458OooO0oo(this.dataMap, i2 ^ this.nodeMap, C3607eyd3OXAZgV.cWbN6pumKk(i, objArr), eyd3oxazgv);
            }
        } else if (this.ownedBy == eyd3oxazgv || oooO0oo != oooO0oo2) {
            return OooOO0o(i, oooO0oo2, eyd3oxazgv);
        }
        return this;
    }

    public final C3458OooO0oo OooOO0o(int i, C3458OooO0oo oooO0oo, eyd3OXAZgV eyd3oxazgv) {
        Object[] objArr = this.buffer;
        if (objArr.length == 1 && oooO0oo.buffer.length == 2 && oooO0oo.nodeMap == 0) {
            oooO0oo.dataMap = this.nodeMap;
            return oooO0oo;
        } else if (this.ownedBy == eyd3oxazgv) {
            objArr[i] = oooO0oo;
            return this;
        } else {
            Object[] copyOf = Arrays.copyOf(objArr, objArr.length);
            C8255OooO0o0.OooOO0o(copyOf, "copyOf(this, size)");
            copyOf[i] = oooO0oo;
            return new C3458OooO0oo(this.dataMap, this.nodeMap, copyOf, eyd3oxazgv);
        }
    }

    public final int OooOOO(int i) {
        return (this.buffer.length - 1) - Integer.bitCount((i - 1) & this.nodeMap);
    }

    public final C3458OooO0oo OooOOO0(int i) {
        Object obj = this.buffer[i];
        C8255OooO0o0.OooOO0O(obj, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode>");
        return (C3458OooO0oo) obj;
    }

    public final C3457OooO0oO OooOOOO(int i, Object obj, Object obj2, int i2) {
        C3457OooO0oO oooO0oO;
        int Oooo000 = 1 << C3607eyd3OXAZgV.Oooo000(i, i2);
        if (OooO0O0(Oooo000)) {
            int SJowARcXwM = SJowARcXwM(Oooo000);
            if (!C8255OooO0o0.OooO0o(obj, this.buffer[SJowARcXwM])) {
                return new C3457OooO0oO(new C3458OooO0oo(this.dataMap ^ Oooo000, this.nodeMap | Oooo000, Wja3o2vx62(SJowARcXwM, Oooo000, i, obj, obj2, i2, (eyd3OXAZgV) null), (eyd3OXAZgV) null), 1);
            } else if (OooOOo(SJowARcXwM) == obj2) {
                return null;
            } else {
                Object[] objArr = this.buffer;
                Object[] copyOf = Arrays.copyOf(objArr, objArr.length);
                C8255OooO0o0.OooOO0o(copyOf, "copyOf(this, size)");
                copyOf[SJowARcXwM + 1] = obj2;
                return new C3457OooO0oO(new C3458OooO0oo(this.dataMap, this.nodeMap, copyOf, (eyd3OXAZgV) null), 0);
            }
        } else if (OooO0OO(Oooo000)) {
            int OooOOO = OooOOO(Oooo000);
            C3458OooO0oo OooOOO0 = OooOOO0(OooOOO);
            if (i2 == 30) {
                C8301R7N8DF4OVS o00000oO = C6676OooO0o.o00000oO(2, C6676OooO0o.o0000oo(0, OooOOO0.buffer.length));
                int HISPj7KHQ7 = o00000oO.HISPj7KHQ7();
                int DxDJysLV5r = o00000oO.DxDJysLV5r();
                int BsUTWEAMAI = o00000oO.BsUTWEAMAI();
                if ((BsUTWEAMAI > 0 && HISPj7KHQ7 <= DxDJysLV5r) || (BsUTWEAMAI < 0 && DxDJysLV5r <= HISPj7KHQ7)) {
                    while (true) {
                        if (!C8255OooO0o0.OooO0o(obj, OooOOO0.buffer[HISPj7KHQ7])) {
                            if (HISPj7KHQ7 == DxDJysLV5r) {
                                break;
                            }
                            HISPj7KHQ7 += BsUTWEAMAI;
                        } else if (obj2 == OooOOO0.OooOOo(HISPj7KHQ7)) {
                            oooO0oO = null;
                        } else {
                            Object[] objArr2 = OooOOO0.buffer;
                            Object[] copyOf2 = Arrays.copyOf(objArr2, objArr2.length);
                            C8255OooO0o0.OooOO0o(copyOf2, "copyOf(this, size)");
                            copyOf2[HISPj7KHQ7 + 1] = obj2;
                            oooO0oO = new C3457OooO0oO(new C3458OooO0oo(0, 0, copyOf2, (eyd3OXAZgV) null), 0);
                        }
                    }
                }
                oooO0oO = new C3457OooO0oO(new C3458OooO0oo(0, 0, C3607eyd3OXAZgV.BsUTWEAMAI(OooOOO0.buffer, 0, obj, obj2), (eyd3OXAZgV) null), 1);
                if (oooO0oO == null) {
                    return null;
                }
            } else {
                oooO0oO = OooOOO0.OooOOOO(i, obj, obj2, i2 + 5);
                if (oooO0oO == null) {
                    return null;
                }
            }
            oooO0oO.eyd3OXAZgV(OooOOo0(OooOOO, Oooo000, oooO0oO.HISPj7KHQ7()));
            return oooO0oO;
        } else {
            return new C3457OooO0oO(new C3458OooO0oo(this.dataMap | Oooo000, this.nodeMap, C3607eyd3OXAZgV.BsUTWEAMAI(this.buffer, SJowARcXwM(Oooo000), obj, obj2), (eyd3OXAZgV) null), 1);
        }
    }

    public final C3458OooO0oo OooOOOo(int i, int i2, Object obj) {
        C3458OooO0oo oooO0oo;
        int Oooo000 = 1 << C3607eyd3OXAZgV.Oooo000(i, i2);
        if (OooO0O0(Oooo000)) {
            int SJowARcXwM = SJowARcXwM(Oooo000);
            if (!C8255OooO0o0.OooO0o(obj, this.buffer[SJowARcXwM])) {
                return this;
            }
            Object[] objArr = this.buffer;
            if (objArr.length == 2) {
                return null;
            }
            return new C3458OooO0oo(this.dataMap ^ Oooo000, this.nodeMap, C3607eyd3OXAZgV.R7N8DF4OVS(SJowARcXwM, objArr), (eyd3OXAZgV) null);
        } else if (!OooO0OO(Oooo000)) {
            return this;
        } else {
            int OooOOO = OooOOO(Oooo000);
            C3458OooO0oo OooOOO0 = OooOOO0(OooOOO);
            if (i2 == 30) {
                C8301R7N8DF4OVS o00000oO = C6676OooO0o.o00000oO(2, C6676OooO0o.o0000oo(0, OooOOO0.buffer.length));
                int HISPj7KHQ7 = o00000oO.HISPj7KHQ7();
                int DxDJysLV5r = o00000oO.DxDJysLV5r();
                int BsUTWEAMAI = o00000oO.BsUTWEAMAI();
                if ((BsUTWEAMAI > 0 && HISPj7KHQ7 <= DxDJysLV5r) || (BsUTWEAMAI < 0 && DxDJysLV5r <= HISPj7KHQ7)) {
                    while (true) {
                        if (!C8255OooO0o0.OooO0o(obj, OooOOO0.buffer[HISPj7KHQ7])) {
                            if (HISPj7KHQ7 == DxDJysLV5r) {
                                break;
                            }
                            HISPj7KHQ7 += BsUTWEAMAI;
                        } else {
                            Object[] objArr2 = OooOOO0.buffer;
                            oooO0oo = objArr2.length == 2 ? null : new C3458OooO0oo(0, 0, C3607eyd3OXAZgV.R7N8DF4OVS(HISPj7KHQ7, objArr2), (eyd3OXAZgV) null);
                        }
                    }
                }
                oooO0oo = OooOOO0;
            } else {
                oooO0oo = OooOOO0.OooOOOo(i, i2 + 5, obj);
            }
            if (oooO0oo != null) {
                return OooOOO0 != oooO0oo ? OooOOo0(OooOOO, Oooo000, oooO0oo) : this;
            }
            Object[] objArr3 = this.buffer;
            if (objArr3.length == 1) {
                return null;
            }
            return new C3458OooO0oo(this.dataMap, Oooo000 ^ this.nodeMap, C3607eyd3OXAZgV.cWbN6pumKk(OooOOO, objArr3), (eyd3OXAZgV) null);
        }
    }

    public final Object OooOOo(int i) {
        return this.buffer[i + 1];
    }

    public final C3458OooO0oo OooOOo0(int i, int i2, C3458OooO0oo oooO0oo) {
        Object[] objArr = oooO0oo.buffer;
        if (objArr.length != 2 || oooO0oo.nodeMap != 0) {
            Object[] objArr2 = this.buffer;
            Object[] copyOf = Arrays.copyOf(objArr2, objArr2.length);
            C8255OooO0o0.OooOO0o(copyOf, "copyOf(this, newSize)");
            copyOf[i] = oooO0oo;
            return new C3458OooO0oo(this.dataMap, this.nodeMap, copyOf, (eyd3OXAZgV) null);
        } else if (this.buffer.length == 1) {
            oooO0oo.dataMap = this.nodeMap;
            return oooO0oo;
        } else {
            int SJowARcXwM = SJowARcXwM(i2);
            Object[] objArr3 = this.buffer;
            Object obj = objArr[0];
            Object obj2 = objArr[1];
            Object[] copyOf2 = Arrays.copyOf(objArr3, objArr3.length + 1);
            C8255OooO0o0.OooOO0o(copyOf2, "copyOf(this, newSize)");
            C8179OooO0oO.Oooooo0(copyOf2, i + 2, copyOf2, i + 1, objArr3.length);
            C8179OooO0oO.Oooooo0(copyOf2, SJowARcXwM + 2, copyOf2, SJowARcXwM, i);
            copyOf2[SJowARcXwM] = obj;
            copyOf2[SJowARcXwM + 1] = obj2;
            return new C3458OooO0oo(this.dataMap ^ i2, i2 ^ this.nodeMap, copyOf2, (eyd3OXAZgV) null);
        }
    }

    public final Object OyIbF7L6XB(int i, int i2, Object obj) {
        int Oooo000 = 1 << C3607eyd3OXAZgV.Oooo000(i, i2);
        if (OooO0O0(Oooo000)) {
            int SJowARcXwM = SJowARcXwM(Oooo000);
            if (C8255OooO0o0.OooO0o(obj, this.buffer[SJowARcXwM])) {
                return OooOOo(SJowARcXwM);
            }
            return null;
        } else if (!OooO0OO(Oooo000)) {
            return null;
        } else {
            C3458OooO0oo OooOOO0 = OooOOO0(OooOOO(Oooo000));
            if (i2 != 30) {
                return OooOOO0.OyIbF7L6XB(i, i2 + 5, obj);
            }
            C8301R7N8DF4OVS o00000oO = C6676OooO0o.o00000oO(2, C6676OooO0o.o0000oo(0, OooOOO0.buffer.length));
            int HISPj7KHQ7 = o00000oO.HISPj7KHQ7();
            int DxDJysLV5r = o00000oO.DxDJysLV5r();
            int BsUTWEAMAI = o00000oO.BsUTWEAMAI();
            if ((BsUTWEAMAI <= 0 || HISPj7KHQ7 > DxDJysLV5r) && (BsUTWEAMAI >= 0 || DxDJysLV5r > HISPj7KHQ7)) {
                return null;
            }
            while (!C8255OooO0o0.OooO0o(obj, OooOOO0.buffer[HISPj7KHQ7])) {
                if (HISPj7KHQ7 == DxDJysLV5r) {
                    return null;
                }
                HISPj7KHQ7 += BsUTWEAMAI;
            }
            return OooOOO0.OooOOo(HISPj7KHQ7);
        }
    }

    public final boolean R7N8DF4OVS(C3458OooO0oo oooO0oo) {
        if (this == oooO0oo) {
            return true;
        }
        if (this.nodeMap != oooO0oo.nodeMap || this.dataMap != oooO0oo.dataMap) {
            return false;
        }
        int length = this.buffer.length;
        for (int i = 0; i < length; i++) {
            if (this.buffer[i] != oooO0oo.buffer[i]) {
                return false;
            }
        }
        return true;
    }

    public final int SJowARcXwM(int i) {
        return Integer.bitCount((i - 1) & this.dataMap) * 2;
    }

    public final Object[] Wja3o2vx62(int i, int i2, int i3, Object obj, Object obj2, int i4, eyd3OXAZgV eyd3oxazgv) {
        int i5 = i;
        Object obj3 = this.buffer[i5];
        C3458OooO0oo OooO0Oo = OooO0Oo(obj3 != null ? obj3.hashCode() : 0, obj3, OooOOo(i), i3, obj, obj2, i4 + 5, eyd3oxazgv);
        int i6 = i2;
        int OooOOO = OooOOO(i2);
        int i7 = OooOOO + 1;
        Object[] objArr = this.buffer;
        Object[] objArr2 = new Object[(objArr.length - 1)];
        C8179OooO0oO.OoooooO(objArr, 0, objArr2, i, 6);
        C8179OooO0oO.Oooooo0(objArr, i, objArr2, i5 + 2, i7);
        objArr2[OooOOO - 1] = OooO0Oo;
        C8179OooO0oO.Oooooo0(objArr, OooOOO, objArr2, i7, objArr.length);
        return objArr2;
    }

    public final int cWbN6pumKk() {
        return Integer.bitCount(this.dataMap);
    }

    public final int eyd3OXAZgV() {
        if (this.nodeMap == 0) {
            return this.buffer.length / 2;
        }
        int bitCount = Integer.bitCount(this.dataMap);
        int length = this.buffer.length;
        for (int i = bitCount * 2; i < length; i++) {
            bitCount += OooOOO0(i).eyd3OXAZgV();
        }
        return bitCount;
    }
}
