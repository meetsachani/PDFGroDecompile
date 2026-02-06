package oOOO0O0O.o00OO0O;

import com.google.common.primitives.ImmutableIntArray;
import oOOO0O0O.o00O00O.C1913OooOOOo;
import oOOO0O0O.o00O0OoO.C2187OooOOo0;
import oOOO0O0O.o00O0OoO.C2207Oooo0oo;

public abstract class OooOOOO {
    private static final int[] COMPATIBLE_BRANDS = {1769172845, 1769172786, 1769172787, 1769172788, 1769172789, 1769172790, 1769172793, 1635148593, 1752589105, 1751479857, 1635135537, 1836069937, 1836069938, 862401121, 862401122, 862417462, 862417718, 862414134, 862414646, 1295275552, 1295270176, 1714714144, 1801741417, 1295275600, 1903435808, 1297305174, 1684175153, 1769172332, 1885955686};
    private static final int SEARCH_LENGTH = 4096;

    public static boolean HISPj7KHQ7(int i, boolean z) {
        if ((i >>> 8) == 3368816) {
            return true;
        }
        if (i == 1751476579 && z) {
            return true;
        }
        for (int i2 : COMPATIBLE_BRANDS) {
            if (i2 == i) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARNING: type inference failed for: r0v6, types: [oOOO0O0O.o00O0OoO.Oooo0oo, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r0v7, types: [oOOO0O0O.o00O0OoO.Oooo0oo, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r0v8, types: [oOOO0O0O.o00O0OoO.Oooo0oo, java.lang.Object] */
    public static C2207Oooo0oo Wja3o2vx62(C2187OooOOo0 oooOOo0, boolean z, boolean z2) {
        boolean z3;
        int i;
        boolean z4;
        boolean z5;
        int[] iArr;
        C2187OooOOo0 oooOOo02 = oooOOo0;
        boolean z6 = z2;
        long length = oooOOo0.getLength();
        long j = -1;
        int i2 = (length > -1 ? 1 : (length == -1 ? 0 : -1));
        long j2 = 4096;
        if (i2 != 0 && length <= 4096) {
            j2 = length;
        }
        int i3 = (int) j2;
        C1913OooOOOo oooOOOo = new C1913OooOOOo(64);
        boolean z7 = false;
        int i4 = 0;
        boolean z8 = false;
        while (true) {
            if (i4 >= i3) {
                break;
            }
            oooOOOo.OooOoOO(8);
            if (!oooOOo02.peekFully(oooOOOo.DxDJysLV5r(), z7 ? 1 : 0, 8, true)) {
                break;
            }
            long OooOo00 = oooOOOo.OooOo00();
            int OooO0OO = oooOOOo.OooO0OO();
            if (OooOo00 == 1) {
                oooOOo02.peekFully(oooOOOo.DxDJysLV5r(), 8, 8);
                i = 16;
                oooOOOo.OooOoo(16);
                OooOo00 = oooOOOo.OooOO0o();
            } else {
                if (OooOo00 == 0) {
                    long length2 = oooOOo0.getLength();
                    if (length2 != j) {
                        OooOo00 = (length2 - oooOOo0.getPeekPosition()) + ((long) 8);
                    }
                }
                i = 8;
            }
            long j3 = OooOo00;
            long j4 = (long) i;
            if (j3 < j4) {
                return new Object();
            }
            i4 += i;
            if (OooO0OO == 1836019574) {
                i3 += (int) j3;
                if (i2 != 0 && ((long) i3) > length) {
                    i3 = (int) length;
                }
            } else if (OooO0OO == 1836019558 || OooO0OO == 1836475768) {
                z3 = true;
            } else {
                long j5 = length;
                if (OooO0OO == 1835295092) {
                    z8 = true;
                }
                int i5 = i4;
                if ((((long) i4) + j3) - j4 >= ((long) i3)) {
                    z3 = false;
                    break;
                }
                int i6 = (int) (j3 - j4);
                i4 = i5 + i6;
                if (OooO0OO != 1718909296) {
                    z4 = false;
                    if (i6 != 0) {
                        oooOOo02.advancePeekPosition(i6);
                    }
                } else if (i6 < 8) {
                    return new Object();
                } else {
                    oooOOOo.OooOoOO(i6);
                    z4 = false;
                    oooOOo02.peekFully(oooOOOo.DxDJysLV5r(), 0, i6);
                    if (HISPj7KHQ7(oooOOOo.OooO0OO(), z6)) {
                        z8 = true;
                    }
                    oooOOOo.OooOooo(4);
                    int HISPj7KHQ7 = oooOOOo.HISPj7KHQ7() / 4;
                    if (!z8 && HISPj7KHQ7 > 0) {
                        iArr = new int[HISPj7KHQ7];
                        int i7 = 0;
                        while (true) {
                            if (i7 >= HISPj7KHQ7) {
                                z5 = z8;
                                break;
                            }
                            int OooO0OO2 = oooOOOo.OooO0OO();
                            iArr[i7] = OooO0OO2;
                            if (HISPj7KHQ7(OooO0OO2, z6)) {
                                z5 = true;
                                break;
                            }
                            i7++;
                        }
                    } else {
                        z5 = z8;
                        iArr = null;
                    }
                    if (!z5) {
                        ? obj = new Object();
                        if (iArr != null) {
                            ImmutableIntArray.copyOf(iArr);
                        } else {
                            ImmutableIntArray.of();
                        }
                        return obj;
                    }
                    z8 = z5;
                }
                z7 = z4;
                length = j5;
            }
            j = -1;
        }
        z3 = z7;
        if (!z8) {
            return C2248OooO0oo.eyd3OXAZgV;
        }
        if (z != z3) {
            return z3 ? C2248OooO0oo.HISPj7KHQ7 : C2248OooO0oo.Wja3o2vx62;
        }
        return null;
    }
}
