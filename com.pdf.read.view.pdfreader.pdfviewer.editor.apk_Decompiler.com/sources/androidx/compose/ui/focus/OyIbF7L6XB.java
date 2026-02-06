package androidx.compose.ui.focus;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.o00000O.HISPj7KHQ7;
import oOOO0O0O.o00000O.OooOOO0;
import oOOO0O0O.o00000O.OooOOOO;
import oOOO0O0O.o00000OO.DxDJysLV5r;
import oOOO0O0O.o0ooOO0.BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public abstract class OyIbF7L6XB {
    private static final String InvalidFocusDirection = "This function should only be used for 2-D focus search";
    private static final String NoActiveChild = "ActiveParent must have a focusedChild";

    public static final boolean BsUTWEAMAI(int i, DxDJysLV5r dxDJysLV5r, DxDJysLV5r dxDJysLV5r2) {
        if (HISPj7KHQ7.OyIbF7L6XB(i, HISPj7KHQ7.Left)) {
            if ((dxDJysLV5r2.OooO00o() <= dxDJysLV5r.OooO00o() && dxDJysLV5r2.OyIbF7L6XB() < dxDJysLV5r.OooO00o()) || dxDJysLV5r2.OyIbF7L6XB() <= dxDJysLV5r.OyIbF7L6XB()) {
                return false;
            }
        } else if (HISPj7KHQ7.OyIbF7L6XB(i, HISPj7KHQ7.Right)) {
            if ((dxDJysLV5r2.OyIbF7L6XB() >= dxDJysLV5r.OyIbF7L6XB() && dxDJysLV5r2.OooO00o() > dxDJysLV5r.OyIbF7L6XB()) || dxDJysLV5r2.OooO00o() >= dxDJysLV5r.OooO00o()) {
                return false;
            }
        } else if (HISPj7KHQ7.OyIbF7L6XB(i, HISPj7KHQ7.Up)) {
            if ((dxDJysLV5r2.DxDJysLV5r() <= dxDJysLV5r.DxDJysLV5r() && dxDJysLV5r2.OooO0O0() < dxDJysLV5r.DxDJysLV5r()) || dxDJysLV5r2.OooO0O0() <= dxDJysLV5r.OooO0O0()) {
                return false;
            }
        } else if (!HISPj7KHQ7.OyIbF7L6XB(i, HISPj7KHQ7.Down)) {
            throw new IllegalStateException(InvalidFocusDirection.toString());
        } else if ((dxDJysLV5r2.OooO0O0() >= dxDJysLV5r.OooO0O0() && dxDJysLV5r2.DxDJysLV5r() > dxDJysLV5r.OooO0O0()) || dxDJysLV5r2.DxDJysLV5r() >= dxDJysLV5r.DxDJysLV5r()) {
            return false;
        }
        return true;
    }

    public static final boolean DxDJysLV5r(DxDJysLV5r dxDJysLV5r, DxDJysLV5r dxDJysLV5r2, int i, Function1 function1) {
        if (cWbN6pumKk(dxDJysLV5r, dxDJysLV5r2, i, function1)) {
            return true;
        }
        Boolean bool = (Boolean) C8255OooO0o0.OoooOOO(dxDJysLV5r, i, new TwoDimensionalFocusSearchKt$generateAndSearchChildren$1(dxDJysLV5r, dxDJysLV5r2, i, function1));
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x003d, code lost:
        if (r5.OooO00o() <= r7.OyIbF7L6XB()) goto L_0x006d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0054, code lost:
        if (r5.OooO0O0() >= r7.DxDJysLV5r()) goto L_0x006d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x006b, code lost:
        if (r5.DxDJysLV5r() <= r7.OooO0O0()) goto L_0x006d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0026, code lost:
        if (r5.OyIbF7L6XB() >= r7.OooO00o()) goto L_0x006d;
     */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x00e1  */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x00eb  */
    /* JADX WARNING: Removed duplicated region for block: B:62:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final boolean HISPj7KHQ7(oOOO0O0O.o00000OO.DxDJysLV5r r5, oOOO0O0O.o00000OO.DxDJysLV5r r6, oOOO0O0O.o00000OO.DxDJysLV5r r7, int r8) {
        /*
            boolean r0 = Wja3o2vx62(r8, r7, r5)
            r1 = 0
            if (r0 != 0) goto L_0x0150
            boolean r0 = Wja3o2vx62(r8, r6, r5)
            if (r0 != 0) goto L_0x000f
            goto L_0x0150
        L_0x000f:
            int r0 = oOOO0O0O.o00000O.HISPj7KHQ7.Left
            boolean r0 = oOOO0O0O.o00000O.HISPj7KHQ7.OyIbF7L6XB(r8, r0)
            r2 = 1
            java.lang.String r3 = "This function should only be used for 2-D focus search"
            if (r0 == 0) goto L_0x0029
            float r0 = r5.OyIbF7L6XB()
            float r4 = r7.OooO00o()
            int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r0 < 0) goto L_0x0130
            goto L_0x006d
        L_0x0029:
            int r0 = oOOO0O0O.o00000O.HISPj7KHQ7.Right
            boolean r0 = oOOO0O0O.o00000O.HISPj7KHQ7.OyIbF7L6XB(r8, r0)
            if (r0 == 0) goto L_0x0040
            float r0 = r5.OooO00o()
            float r4 = r7.OyIbF7L6XB()
            int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r0 > 0) goto L_0x0130
            goto L_0x006d
        L_0x0040:
            int r0 = oOOO0O0O.o00000O.HISPj7KHQ7.Up
            boolean r0 = oOOO0O0O.o00000O.HISPj7KHQ7.OyIbF7L6XB(r8, r0)
            if (r0 == 0) goto L_0x0057
            float r0 = r5.OooO0O0()
            float r4 = r7.DxDJysLV5r()
            int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r0 < 0) goto L_0x0130
            goto L_0x006d
        L_0x0057:
            int r0 = oOOO0O0O.o00000O.HISPj7KHQ7.Down
            boolean r0 = oOOO0O0O.o00000O.HISPj7KHQ7.OyIbF7L6XB(r8, r0)
            if (r0 == 0) goto L_0x0146
            float r0 = r5.DxDJysLV5r()
            float r4 = r7.OooO0O0()
            int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r0 > 0) goto L_0x0130
        L_0x006d:
            int r0 = oOOO0O0O.o00000O.HISPj7KHQ7.Left
            boolean r0 = oOOO0O0O.o00000O.HISPj7KHQ7.OyIbF7L6XB(r8, r0)
            if (r0 != 0) goto L_0x0130
            int r0 = oOOO0O0O.o00000O.HISPj7KHQ7.Right
            boolean r0 = oOOO0O0O.o00000O.HISPj7KHQ7.OyIbF7L6XB(r8, r0)
            if (r0 == 0) goto L_0x0083
            goto L_0x0130
        L_0x0083:
            int r0 = oOOO0O0O.o00000O.HISPj7KHQ7.Left
            boolean r0 = oOOO0O0O.o00000O.HISPj7KHQ7.OyIbF7L6XB(r8, r0)
            if (r0 == 0) goto L_0x0097
            float r0 = r5.OyIbF7L6XB()
            float r6 = r6.OooO00o()
        L_0x0095:
            float r0 = r0 - r6
            goto L_0x00d2
        L_0x0097:
            int r0 = oOOO0O0O.o00000O.HISPj7KHQ7.Right
            boolean r0 = oOOO0O0O.o00000O.HISPj7KHQ7.OyIbF7L6XB(r8, r0)
            if (r0 == 0) goto L_0x00ac
            float r6 = r6.OyIbF7L6XB()
            float r0 = r5.OooO00o()
        L_0x00a9:
            float r0 = r6 - r0
            goto L_0x00d2
        L_0x00ac:
            int r0 = oOOO0O0O.o00000O.HISPj7KHQ7.Up
            boolean r0 = oOOO0O0O.o00000O.HISPj7KHQ7.OyIbF7L6XB(r8, r0)
            if (r0 == 0) goto L_0x00bf
            float r0 = r5.OooO0O0()
            float r6 = r6.DxDJysLV5r()
            goto L_0x0095
        L_0x00bf:
            int r0 = oOOO0O0O.o00000O.HISPj7KHQ7.Down
            boolean r0 = oOOO0O0O.o00000O.HISPj7KHQ7.OyIbF7L6XB(r8, r0)
            if (r0 == 0) goto L_0x013c
            float r6 = r6.OooO0O0()
            float r0 = r5.DxDJysLV5r()
            goto L_0x00a9
        L_0x00d2:
            r6 = 0
            float r6 = java.lang.Math.max(r6, r0)
            int r0 = oOOO0O0O.o00000O.HISPj7KHQ7.Left
            boolean r0 = oOOO0O0O.o00000O.HISPj7KHQ7.OyIbF7L6XB(r8, r0)
            if (r0 == 0) goto L_0x00eb
            float r5 = r5.OyIbF7L6XB()
            float r7 = r7.OyIbF7L6XB()
        L_0x00e9:
            float r5 = r5 - r7
            goto L_0x0126
        L_0x00eb:
            int r0 = oOOO0O0O.o00000O.HISPj7KHQ7.Right
            boolean r0 = oOOO0O0O.o00000O.HISPj7KHQ7.OyIbF7L6XB(r8, r0)
            if (r0 == 0) goto L_0x0100
            float r7 = r7.OooO00o()
            float r5 = r5.OooO00o()
        L_0x00fd:
            float r5 = r7 - r5
            goto L_0x0126
        L_0x0100:
            int r0 = oOOO0O0O.o00000O.HISPj7KHQ7.Up
            boolean r0 = oOOO0O0O.o00000O.HISPj7KHQ7.OyIbF7L6XB(r8, r0)
            if (r0 == 0) goto L_0x0113
            float r5 = r5.OooO0O0()
            float r7 = r7.OooO0O0()
            goto L_0x00e9
        L_0x0113:
            int r0 = oOOO0O0O.o00000O.HISPj7KHQ7.Down
            boolean r8 = oOOO0O0O.o00000O.HISPj7KHQ7.OyIbF7L6XB(r8, r0)
            if (r8 == 0) goto L_0x0132
            float r7 = r7.DxDJysLV5r()
            float r5 = r5.DxDJysLV5r()
            goto L_0x00fd
        L_0x0126:
            r7 = 1065353216(0x3f800000, float:1.0)
            float r5 = java.lang.Math.max(r7, r5)
            int r5 = (r6 > r5 ? 1 : (r6 == r5 ? 0 : -1))
            if (r5 >= 0) goto L_0x0150
        L_0x0130:
            r1 = r2
            goto L_0x0150
        L_0x0132:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = r3.toString()
            r5.<init>(r6)
            throw r5
        L_0x013c:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = r3.toString()
            r5.<init>(r6)
            throw r5
        L_0x0146:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = r3.toString()
            r5.<init>(r6)
            throw r5
        L_0x0150:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.focus.OyIbF7L6XB.HISPj7KHQ7(oOOO0O0O.o00000OO.DxDJysLV5r, oOOO0O0O.o00000OO.DxDJysLV5r, oOOO0O0O.o00000OO.DxDJysLV5r, int):boolean");
    }

    public static final long R7N8DF4OVS(int i, DxDJysLV5r dxDJysLV5r, DxDJysLV5r dxDJysLV5r2) {
        float OooO0O0;
        float DxDJysLV5r;
        float f;
        float OooO0o0;
        float OyIbF7L6XB;
        float OooO0o02;
        if (HISPj7KHQ7.OyIbF7L6XB(i, HISPj7KHQ7.Left)) {
            OooO0O0 = dxDJysLV5r.OyIbF7L6XB();
            DxDJysLV5r = dxDJysLV5r2.OooO00o();
        } else if (HISPj7KHQ7.OyIbF7L6XB(i, HISPj7KHQ7.Right)) {
            OooO0O0 = dxDJysLV5r2.OyIbF7L6XB();
            DxDJysLV5r = dxDJysLV5r.OooO00o();
        } else if (HISPj7KHQ7.OyIbF7L6XB(i, HISPj7KHQ7.Up)) {
            OooO0O0 = dxDJysLV5r.OooO0O0();
            DxDJysLV5r = dxDJysLV5r2.DxDJysLV5r();
        } else if (HISPj7KHQ7.OyIbF7L6XB(i, HISPj7KHQ7.Down)) {
            OooO0O0 = dxDJysLV5r2.OooO0O0();
            DxDJysLV5r = dxDJysLV5r.DxDJysLV5r();
        } else {
            throw new IllegalStateException(InvalidFocusDirection.toString());
        }
        long abs = (long) Math.abs(Math.max(0.0f, OooO0O0 - DxDJysLV5r));
        boolean z = true;
        if (HISPj7KHQ7.OyIbF7L6XB(i, HISPj7KHQ7.Left) ? true : HISPj7KHQ7.OyIbF7L6XB(i, HISPj7KHQ7.Right)) {
            f = (float) 2;
            OooO0o0 = (dxDJysLV5r.SJowARcXwM() / f) + dxDJysLV5r.OooO0O0();
            OyIbF7L6XB = dxDJysLV5r2.OooO0O0();
            OooO0o02 = dxDJysLV5r2.SJowARcXwM();
        } else {
            if (!HISPj7KHQ7.OyIbF7L6XB(i, HISPj7KHQ7.Up)) {
                z = HISPj7KHQ7.OyIbF7L6XB(i, HISPj7KHQ7.Down);
            }
            if (z) {
                f = (float) 2;
                OooO0o0 = (dxDJysLV5r.OooO0o0() / f) + dxDJysLV5r.OyIbF7L6XB();
                OyIbF7L6XB = dxDJysLV5r2.OyIbF7L6XB();
                OooO0o02 = dxDJysLV5r2.OooO0o0();
            } else {
                throw new IllegalStateException(InvalidFocusDirection.toString());
            }
        }
        long abs2 = (long) Math.abs(OooO0o0 - ((OooO0o02 / f) + OyIbF7L6XB));
        return (abs2 * abs2) + (((long) 13) * abs * abs);
    }

    public static final boolean SJowARcXwM(DxDJysLV5r dxDJysLV5r, int i, Function1 function1) {
        DxDJysLV5r dxDJysLV5r2;
        C8255OooO0o0.OooOOO0(dxDJysLV5r, "$this$twoDimensionalFocusSearch");
        FocusStateImpl OooO = dxDJysLV5r.OooO();
        int[] iArr = OooOOOO.HISPj7KHQ7;
        boolean z = true;
        switch (iArr[OooO.ordinal()]) {
            case 1:
            case 2:
                DxDJysLV5r OooOO0 = dxDJysLV5r.OooOO0();
                if (OooOO0 != null) {
                    switch (iArr[OooOO0.OooO().ordinal()]) {
                        case 1:
                        case 2:
                            if (SJowARcXwM(OooOO0, i, function1)) {
                                return true;
                            }
                            if (OooOO0.OooO() == FocusStateImpl.ActiveParent || OooOO0.OooO() == FocusStateImpl.DeactivatedParent) {
                                DxDJysLV5r Wja3o2vx62 = OooOOO0.Wja3o2vx62(OooOO0);
                                if (Wja3o2vx62 != null) {
                                    return DxDJysLV5r(dxDJysLV5r, Wja3o2vx62, i, function1);
                                }
                                throw new IllegalStateException(NoActiveChild.toString());
                            }
                            throw new IllegalStateException("Check failed.".toString());
                        case 3:
                        case 4:
                            return DxDJysLV5r(dxDJysLV5r, OooOO0, i, function1);
                        case 5:
                        case 6:
                            throw new IllegalStateException(NoActiveChild.toString());
                        default:
                            throw new NoWhenBranchMatchedException();
                    }
                } else {
                    throw new IllegalStateException(NoActiveChild.toString());
                }
            case 3:
            case 4:
                BsUTWEAMAI HISPj7KHQ7 = OooOOO0.HISPj7KHQ7(dxDJysLV5r);
                if (HISPj7KHQ7.OooO0Oo() <= 1) {
                    DxDJysLV5r dxDJysLV5r3 = (DxDJysLV5r) (HISPj7KHQ7.OooO0o() ? null : HISPj7KHQ7.OooO0OO()[0]);
                    if (dxDJysLV5r3 != null) {
                        return ((Boolean) function1.invoke(dxDJysLV5r3)).booleanValue();
                    }
                    return false;
                }
                if (HISPj7KHQ7.OyIbF7L6XB(i, HISPj7KHQ7.Right) ? true : HISPj7KHQ7.OyIbF7L6XB(i, HISPj7KHQ7.Down)) {
                    DxDJysLV5r DxDJysLV5r = OooOOO0.DxDJysLV5r(dxDJysLV5r);
                    dxDJysLV5r2 = new DxDJysLV5r(DxDJysLV5r.OyIbF7L6XB(), DxDJysLV5r.OooO0O0(), DxDJysLV5r.OyIbF7L6XB(), DxDJysLV5r.OooO0O0());
                } else {
                    if (!HISPj7KHQ7.OyIbF7L6XB(i, HISPj7KHQ7.Left)) {
                        z = HISPj7KHQ7.OyIbF7L6XB(i, HISPj7KHQ7.Up);
                    }
                    if (z) {
                        DxDJysLV5r DxDJysLV5r2 = OooOOO0.DxDJysLV5r(dxDJysLV5r);
                        dxDJysLV5r2 = new DxDJysLV5r(DxDJysLV5r2.OooO00o(), DxDJysLV5r2.DxDJysLV5r(), DxDJysLV5r2.OooO00o(), DxDJysLV5r2.DxDJysLV5r());
                    } else {
                        throw new IllegalStateException(InvalidFocusDirection.toString());
                    }
                }
                DxDJysLV5r eyd3OXAZgV = eyd3OXAZgV(HISPj7KHQ7, dxDJysLV5r2, i);
                if (eyd3OXAZgV != null) {
                    return ((Boolean) function1.invoke(eyd3OXAZgV)).booleanValue();
                }
                return false;
            case 5:
                return false;
            case 6:
                return ((Boolean) function1.invoke(dxDJysLV5r)).booleanValue();
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public static final boolean Wja3o2vx62(int i, DxDJysLV5r dxDJysLV5r, DxDJysLV5r dxDJysLV5r2) {
        if (!(HISPj7KHQ7.OyIbF7L6XB(i, HISPj7KHQ7.Left) ? true : HISPj7KHQ7.OyIbF7L6XB(i, HISPj7KHQ7.Right))) {
            if (!(HISPj7KHQ7.OyIbF7L6XB(i, HISPj7KHQ7.Up) ? true : HISPj7KHQ7.OyIbF7L6XB(i, HISPj7KHQ7.Down))) {
                throw new IllegalStateException(InvalidFocusDirection.toString());
            } else if (dxDJysLV5r.OooO00o() > dxDJysLV5r2.OyIbF7L6XB() && dxDJysLV5r.OyIbF7L6XB() < dxDJysLV5r2.OooO00o()) {
                return true;
            }
        } else if (dxDJysLV5r.DxDJysLV5r() > dxDJysLV5r2.OooO0O0() && dxDJysLV5r.OooO0O0() < dxDJysLV5r2.DxDJysLV5r()) {
            return true;
        }
        return false;
    }

    public static final boolean cWbN6pumKk(DxDJysLV5r dxDJysLV5r, DxDJysLV5r dxDJysLV5r2, int i, Function1 function1) {
        DxDJysLV5r eyd3OXAZgV;
        BsUTWEAMAI bsUTWEAMAI = new BsUTWEAMAI(new DxDJysLV5r[dxDJysLV5r.OooO0O0().OooO0Oo()]);
        bsUTWEAMAI.DxDJysLV5r(bsUTWEAMAI.OooO0Oo(), dxDJysLV5r.OooO0O0());
        while (bsUTWEAMAI.OooO0oO() && (eyd3OXAZgV = eyd3OXAZgV(bsUTWEAMAI, OooOOO0.DxDJysLV5r(dxDJysLV5r2), i)) != null) {
            if (!eyd3OXAZgV.OooO().isDeactivated()) {
                return ((Boolean) function1.invoke(eyd3OXAZgV)).booleanValue();
            }
            if (DxDJysLV5r(eyd3OXAZgV, dxDJysLV5r2, i, function1)) {
                return true;
            }
            bsUTWEAMAI.OooO(eyd3OXAZgV);
        }
        return false;
    }

    public static final DxDJysLV5r eyd3OXAZgV(BsUTWEAMAI bsUTWEAMAI, DxDJysLV5r dxDJysLV5r, int i) {
        DxDJysLV5r dxDJysLV5r2;
        if (HISPj7KHQ7.OyIbF7L6XB(i, HISPj7KHQ7.Left)) {
            dxDJysLV5r2 = dxDJysLV5r.OooO0oo(dxDJysLV5r.OooO0o0() + ((float) 1), 0.0f);
        } else if (HISPj7KHQ7.OyIbF7L6XB(i, HISPj7KHQ7.Right)) {
            dxDJysLV5r2 = dxDJysLV5r.OooO0oo(-(dxDJysLV5r.OooO0o0() + ((float) 1)), 0.0f);
        } else if (HISPj7KHQ7.OyIbF7L6XB(i, HISPj7KHQ7.Up)) {
            dxDJysLV5r2 = dxDJysLV5r.OooO0oo(0.0f, dxDJysLV5r.SJowARcXwM() + ((float) 1));
        } else if (HISPj7KHQ7.OyIbF7L6XB(i, HISPj7KHQ7.Down)) {
            dxDJysLV5r2 = dxDJysLV5r.OooO0oo(0.0f, -(dxDJysLV5r.SJowARcXwM() + ((float) 1)));
        } else {
            throw new IllegalStateException(InvalidFocusDirection.toString());
        }
        int OooO0Oo = bsUTWEAMAI.OooO0Oo();
        DxDJysLV5r dxDJysLV5r3 = null;
        if (OooO0Oo > 0) {
            Object[] OooO0OO = bsUTWEAMAI.OooO0OO();
            int i2 = 0;
            do {
                DxDJysLV5r dxDJysLV5r4 = (DxDJysLV5r) OooO0OO[i2];
                if (OooOOO0.BsUTWEAMAI(dxDJysLV5r4)) {
                    DxDJysLV5r DxDJysLV5r = OooOOO0.DxDJysLV5r(dxDJysLV5r4);
                    if (BsUTWEAMAI(i, DxDJysLV5r, dxDJysLV5r) && (!BsUTWEAMAI(i, dxDJysLV5r2, dxDJysLV5r) || HISPj7KHQ7(dxDJysLV5r, DxDJysLV5r, dxDJysLV5r2, i) || (!HISPj7KHQ7(dxDJysLV5r, dxDJysLV5r2, DxDJysLV5r, i) && R7N8DF4OVS(i, dxDJysLV5r, DxDJysLV5r) < R7N8DF4OVS(i, dxDJysLV5r, dxDJysLV5r2)))) {
                        dxDJysLV5r3 = dxDJysLV5r4;
                        dxDJysLV5r2 = DxDJysLV5r;
                    }
                }
                i2++;
            } while (i2 < OooO0Oo);
        }
        return dxDJysLV5r3;
    }
}
