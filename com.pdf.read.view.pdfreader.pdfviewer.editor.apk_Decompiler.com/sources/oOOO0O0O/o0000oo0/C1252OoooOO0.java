package oOOO0O0O.o0000Oo0;

import android.graphics.Outline;
import android.os.Build;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.NoWhenBranchMatchedException;
import oOOO0O0O.HISPj7KHQ7.Wja3o2vx62;
import oOOO0O0O.o00000OO.BsUTWEAMAI;
import oOOO0O0O.o00000OO.DxDJysLV5r;
import oOOO0O0O.o00000OO.HISPj7KHQ7;
import oOOO0O0O.o00000OO.R7N8DF4OVS;
import oOOO0O0O.o00000OO.eyd3OXAZgV;
import oOOO0O0O.o00000Oo.C1098OooOo0;
import oOOO0O0O.o00000Oo.C1099OooOo0O;
import oOOO0O0O.o00000Oo.C1100OooOo0o;
import oOOO0O0O.o00000Oo.C1101OooOoO;
import oOOO0O0O.o00000Oo.C1113Oooo0o;
import oOOO0O0O.o00000Oo.OooOo00;
import oOOO0O0O.o00000Oo.Oooo000;
import oOOO0O0O.o00000Oo.cWbN6pumKk;
import oOOO0O0O.o000Ooo.C1491Wja3o2vx62;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.o0ooO00o.C6676OooO0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;

/* renamed from: oOOO0O0O.o0000Oo0.OoooOO0  reason: case insensitive filesystem */
public final class C1252OoooOO0 {
    private boolean cacheIsDirty;
    private final Outline cachedOutline;
    private C1101OooOoO cachedRrectPath;
    private C1100OooOo0o calculatedOutline;
    private C1491Wja3o2vx62 density;
    private boolean isSupportedOutline = true;
    private LayoutDirection layoutDirection;
    private boolean outlineNeeded;
    private C1101OooOoO outlinePath;
    private long rectSize;
    private long rectTopLeft;
    private float roundedCornerRadius;
    private C1113Oooo0o shape;
    private long size;
    private C1101OooOoO tmpOpPath;
    private C1101OooOoO tmpPath;
    private BsUTWEAMAI tmpRoundRect;
    private C1101OooOoO tmpTouchPointPath;
    private boolean usePathForClip;

    public C1252OoooOO0(C1491Wja3o2vx62 wja3o2vx62) {
        C8255OooO0o0.OooOOO0(wja3o2vx62, "density");
        this.density = wja3o2vx62;
        Outline outline = new Outline();
        outline.setAlpha(1.0f);
        this.cachedOutline = outline;
        int i = R7N8DF4OVS.HISPj7KHQ7;
        this.size = R7N8DF4OVS.Zero;
        this.shape = Oooo000.HISPj7KHQ7();
        int i2 = eyd3OXAZgV.HISPj7KHQ7;
        this.rectTopLeft = eyd3OXAZgV.Zero;
        this.rectSize = R7N8DF4OVS.Zero;
        this.layoutDirection = LayoutDirection.Ltr;
    }

    public final boolean BsUTWEAMAI(long j) {
        C1100OooOo0o oooOo0o;
        boolean z = true;
        if (!this.outlineNeeded || (oooOo0o = this.calculatedOutline) == null) {
            return true;
        }
        float R7N8DF4OVS = eyd3OXAZgV.R7N8DF4OVS(j);
        float cWbN6pumKk = eyd3OXAZgV.cWbN6pumKk(j);
        C1101OooOoO oooOoO = this.tmpTouchPointPath;
        C1101OooOoO oooOoO2 = this.tmpOpPath;
        boolean z2 = false;
        if (oooOo0o instanceof C1098OooOo0) {
            DxDJysLV5r HISPj7KHQ7 = ((C1098OooOo0) oooOo0o).HISPj7KHQ7();
            if (HISPj7KHQ7.OyIbF7L6XB() <= R7N8DF4OVS && R7N8DF4OVS < HISPj7KHQ7.OooO00o() && HISPj7KHQ7.OooO0O0() <= cWbN6pumKk && cWbN6pumKk < HISPj7KHQ7.DxDJysLV5r()) {
                return true;
            }
        } else if (oooOo0o instanceof C1099OooOo0O) {
            BsUTWEAMAI HISPj7KHQ72 = ((C1099OooOo0O) oooOo0o).HISPj7KHQ7();
            if (R7N8DF4OVS >= HISPj7KHQ72.BsUTWEAMAI() && R7N8DF4OVS < HISPj7KHQ72.R7N8DF4OVS() && cWbN6pumKk >= HISPj7KHQ72.cWbN6pumKk() && cWbN6pumKk < HISPj7KHQ72.HISPj7KHQ7()) {
                if (HISPj7KHQ7.eyd3OXAZgV(HISPj7KHQ72.OyIbF7L6XB()) + HISPj7KHQ7.eyd3OXAZgV(HISPj7KHQ72.SJowARcXwM()) <= HISPj7KHQ72.OooO00o()) {
                    if (HISPj7KHQ7.eyd3OXAZgV(HISPj7KHQ72.eyd3OXAZgV()) + HISPj7KHQ7.eyd3OXAZgV(HISPj7KHQ72.Wja3o2vx62()) <= HISPj7KHQ72.OooO00o()) {
                        if (HISPj7KHQ7.DxDJysLV5r(HISPj7KHQ72.Wja3o2vx62()) + HISPj7KHQ7.DxDJysLV5r(HISPj7KHQ72.SJowARcXwM()) <= HISPj7KHQ72.DxDJysLV5r()) {
                            if (HISPj7KHQ7.DxDJysLV5r(HISPj7KHQ72.eyd3OXAZgV()) + HISPj7KHQ7.DxDJysLV5r(HISPj7KHQ72.OyIbF7L6XB()) <= HISPj7KHQ72.DxDJysLV5r()) {
                                float eyd3OXAZgV = HISPj7KHQ7.eyd3OXAZgV(HISPj7KHQ72.SJowARcXwM()) + HISPj7KHQ72.BsUTWEAMAI();
                                float DxDJysLV5r = HISPj7KHQ7.DxDJysLV5r(HISPj7KHQ72.SJowARcXwM()) + HISPj7KHQ72.cWbN6pumKk();
                                float R7N8DF4OVS2 = HISPj7KHQ72.R7N8DF4OVS() - HISPj7KHQ7.eyd3OXAZgV(HISPj7KHQ72.OyIbF7L6XB());
                                float cWbN6pumKk2 = HISPj7KHQ72.cWbN6pumKk() + HISPj7KHQ7.DxDJysLV5r(HISPj7KHQ72.OyIbF7L6XB());
                                float R7N8DF4OVS3 = HISPj7KHQ72.R7N8DF4OVS() - HISPj7KHQ7.eyd3OXAZgV(HISPj7KHQ72.eyd3OXAZgV());
                                float HISPj7KHQ73 = HISPj7KHQ72.HISPj7KHQ7() - HISPj7KHQ7.DxDJysLV5r(HISPj7KHQ72.eyd3OXAZgV());
                                float HISPj7KHQ74 = HISPj7KHQ72.HISPj7KHQ7() - HISPj7KHQ7.DxDJysLV5r(HISPj7KHQ72.Wja3o2vx62());
                                float eyd3OXAZgV2 = HISPj7KHQ7.eyd3OXAZgV(HISPj7KHQ72.Wja3o2vx62()) + HISPj7KHQ72.BsUTWEAMAI();
                                if (R7N8DF4OVS < eyd3OXAZgV && cWbN6pumKk < DxDJysLV5r) {
                                    z = C6676OooO0o.o0OOO0o(R7N8DF4OVS, cWbN6pumKk, HISPj7KHQ72.SJowARcXwM(), eyd3OXAZgV, DxDJysLV5r);
                                } else if (R7N8DF4OVS < eyd3OXAZgV2 && cWbN6pumKk > HISPj7KHQ74) {
                                    z = C6676OooO0o.o0OOO0o(R7N8DF4OVS, cWbN6pumKk, HISPj7KHQ72.Wja3o2vx62(), eyd3OXAZgV2, HISPj7KHQ74);
                                } else if (R7N8DF4OVS > R7N8DF4OVS2 && cWbN6pumKk < cWbN6pumKk2) {
                                    z = C6676OooO0o.o0OOO0o(R7N8DF4OVS, cWbN6pumKk, HISPj7KHQ72.OyIbF7L6XB(), R7N8DF4OVS2, cWbN6pumKk2);
                                } else if (R7N8DF4OVS > R7N8DF4OVS3 && cWbN6pumKk > HISPj7KHQ73) {
                                    z = C6676OooO0o.o0OOO0o(R7N8DF4OVS, cWbN6pumKk, HISPj7KHQ72.eyd3OXAZgV(), R7N8DF4OVS3, HISPj7KHQ73);
                                }
                                z2 = z;
                            }
                        }
                    }
                }
                C1101OooOoO HISPj7KHQ75 = oooOoO2 == null ? C3595DxDJysLV5r.HISPj7KHQ7() : oooOoO2;
                ((cWbN6pumKk) HISPj7KHQ75).DxDJysLV5r(HISPj7KHQ72);
                z2 = C6676OooO0o.o0ooOOo(HISPj7KHQ75, R7N8DF4OVS, cWbN6pumKk, oooOoO, oooOoO2);
            }
        } else if (oooOo0o instanceof OooOo00) {
            return C6676OooO0o.o0ooOOo(((OooOo00) oooOo0o).HISPj7KHQ7(), R7N8DF4OVS, cWbN6pumKk, oooOoO, oooOoO2);
        } else {
            throw new NoWhenBranchMatchedException();
        }
        return z2;
    }

    public final boolean DxDJysLV5r() {
        return !this.usePathForClip;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0077, code lost:
        if (oOOO0O0O.o00000OO.HISPj7KHQ7.eyd3OXAZgV(r4.SJowARcXwM()) == r2) goto L_0x00d7;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void HISPj7KHQ7(oOOO0O0O.o00000Oo.OooO0o r20) {
        /*
            r19 = this;
            r0 = r19
            r1 = r20
            java.lang.String r2 = "canvas"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r1, r2)
            r19.SJowARcXwM()
            oOOO0O0O.o00000Oo.OooOoO r2 = r0.outlinePath
            if (r2 == 0) goto L_0x0019
            int r3 = oOOO0O0O.o00000Oo.OooOO0.Intersect
            r1.eyd3OXAZgV(r2, r3)
            goto L_0x010e
        L_0x0019:
            float r2 = r0.roundedCornerRadius
            r3 = 0
            int r3 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r3 <= 0) goto L_0x00df
            oOOO0O0O.o00000Oo.OooOoO r3 = r0.tmpPath
            oOOO0O0O.o00000OO.BsUTWEAMAI r4 = r0.tmpRoundRect
            if (r3 == 0) goto L_0x007a
            long r5 = r0.rectTopLeft
            long r7 = r0.rectSize
            if (r4 == 0) goto L_0x007a
            boolean r9 = oOOO0O0O.o0000O0.DxDJysLV5r.OooOOOo(r4)
            if (r9 != 0) goto L_0x0033
            goto L_0x007a
        L_0x0033:
            float r9 = r4.BsUTWEAMAI()
            float r10 = oOOO0O0O.o00000OO.eyd3OXAZgV.R7N8DF4OVS(r5)
            int r9 = (r9 > r10 ? 1 : (r9 == r10 ? 0 : -1))
            if (r9 != 0) goto L_0x007a
            float r9 = r4.cWbN6pumKk()
            float r10 = oOOO0O0O.o00000OO.eyd3OXAZgV.cWbN6pumKk(r5)
            int r9 = (r9 > r10 ? 1 : (r9 == r10 ? 0 : -1))
            if (r9 != 0) goto L_0x007a
            float r9 = r4.R7N8DF4OVS()
            float r10 = oOOO0O0O.o00000OO.eyd3OXAZgV.R7N8DF4OVS(r5)
            float r11 = oOOO0O0O.o00000OO.R7N8DF4OVS.cWbN6pumKk(r7)
            float r11 = r11 + r10
            int r9 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r9 != 0) goto L_0x007a
            float r9 = r4.HISPj7KHQ7()
            float r5 = oOOO0O0O.o00000OO.eyd3OXAZgV.cWbN6pumKk(r5)
            float r6 = oOOO0O0O.o00000OO.R7N8DF4OVS.BsUTWEAMAI(r7)
            float r6 = r6 + r5
            int r5 = (r9 > r6 ? 1 : (r9 == r6 ? 0 : -1))
            if (r5 != 0) goto L_0x007a
            long r4 = r4.SJowARcXwM()
            float r4 = oOOO0O0O.o00000OO.HISPj7KHQ7.eyd3OXAZgV(r4)
            int r2 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r2 != 0) goto L_0x007a
            goto L_0x00d7
        L_0x007a:
            long r4 = r0.rectTopLeft
            float r7 = oOOO0O0O.o00000OO.eyd3OXAZgV.R7N8DF4OVS(r4)
            long r4 = r0.rectTopLeft
            float r8 = oOOO0O0O.o00000OO.eyd3OXAZgV.cWbN6pumKk(r4)
            long r4 = r0.rectTopLeft
            float r2 = oOOO0O0O.o00000OO.eyd3OXAZgV.R7N8DF4OVS(r4)
            long r4 = r0.rectSize
            float r4 = oOOO0O0O.o00000OO.R7N8DF4OVS.cWbN6pumKk(r4)
            float r9 = r4 + r2
            long r4 = r0.rectTopLeft
            float r2 = oOOO0O0O.o00000OO.eyd3OXAZgV.cWbN6pumKk(r4)
            long r4 = r0.rectSize
            float r4 = oOOO0O0O.o00000OO.R7N8DF4OVS.BsUTWEAMAI(r4)
            float r10 = r4 + r2
            float r2 = r0.roundedCornerRadius
            long r4 = oOOO0O0O.oOOoOoOO.C9591OooOO0o.HISPj7KHQ7(r2, r2)
            float r2 = oOOO0O0O.o00000OO.HISPj7KHQ7.eyd3OXAZgV(r4)
            float r4 = oOOO0O0O.o00000OO.HISPj7KHQ7.DxDJysLV5r(r4)
            long r17 = oOOO0O0O.oOOoOoOO.C9591OooOO0o.HISPj7KHQ7(r2, r4)
            oOOO0O0O.o00000OO.BsUTWEAMAI r2 = new oOOO0O0O.o00000OO.BsUTWEAMAI
            r6 = r2
            r11 = r17
            r13 = r17
            r15 = r17
            r6.<init>(r7, r8, r9, r10, r11, r13, r15, r17)
            if (r3 != 0) goto L_0x00c7
            oOOO0O0O.o00000Oo.cWbN6pumKk r3 = oOOO0O0O.o0O000oo.C3595DxDJysLV5r.HISPj7KHQ7()
            goto L_0x00cd
        L_0x00c7:
            r4 = r3
            oOOO0O0O.o00000Oo.cWbN6pumKk r4 = (oOOO0O0O.o00000Oo.cWbN6pumKk) r4
            r4.OooOO0()
        L_0x00cd:
            r4 = r3
            oOOO0O0O.o00000Oo.cWbN6pumKk r4 = (oOOO0O0O.o00000Oo.cWbN6pumKk) r4
            r4.DxDJysLV5r(r2)
            r0.tmpRoundRect = r2
            r0.tmpPath = r3
        L_0x00d7:
            int r2 = oOOO0O0O.o00000Oo.OooOO0.Intersect
            r1.eyd3OXAZgV(r3, r2)
            goto L_0x010e
        L_0x00df:
            long r2 = r0.rectTopLeft
            float r2 = oOOO0O0O.o00000OO.eyd3OXAZgV.R7N8DF4OVS(r2)
            long r3 = r0.rectTopLeft
            float r3 = oOOO0O0O.o00000OO.eyd3OXAZgV.cWbN6pumKk(r3)
            long r4 = r0.rectTopLeft
            float r4 = oOOO0O0O.o00000OO.eyd3OXAZgV.R7N8DF4OVS(r4)
            long r5 = r0.rectSize
            float r5 = oOOO0O0O.o00000OO.R7N8DF4OVS.cWbN6pumKk(r5)
            float r4 = r4 + r5
            long r5 = r0.rectTopLeft
            float r5 = oOOO0O0O.o00000OO.eyd3OXAZgV.cWbN6pumKk(r5)
            long r6 = r0.rectSize
            float r6 = oOOO0O0O.o00000OO.R7N8DF4OVS.BsUTWEAMAI(r6)
            float r5 = r5 + r6
            int r6 = oOOO0O0O.o00000Oo.OooOO0.Intersect
            r1 = r20
            r1.R7N8DF4OVS(r2, r3, r4, r5, r6)
        L_0x010e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0000Oo0.C1252OoooOO0.HISPj7KHQ7(oOOO0O0O.o00000Oo.OooO0o):void");
    }

    public final void OyIbF7L6XB(C1101OooOoO oooOoO) {
        if (Build.VERSION.SDK_INT > 28 || ((cWbN6pumKk) oooOoO).OyIbF7L6XB()) {
            Outline outline = this.cachedOutline;
            if (oooOoO instanceof cWbN6pumKk) {
                outline.setConvexPath(((cWbN6pumKk) oooOoO).SJowARcXwM());
                this.usePathForClip = !this.cachedOutline.canClip();
            } else {
                throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
            }
        } else {
            this.isSupportedOutline = false;
            this.cachedOutline.setEmpty();
            this.usePathForClip = true;
        }
        this.outlinePath = oooOoO;
    }

    public final boolean R7N8DF4OVS(C1113Oooo0o oooo0o, float f, boolean z, float f2, LayoutDirection layoutDirection2, C1491Wja3o2vx62 wja3o2vx62) {
        C8255OooO0o0.OooOOO0(oooo0o, "shape");
        C8255OooO0o0.OooOOO0(layoutDirection2, "layoutDirection");
        C8255OooO0o0.OooOOO0(wja3o2vx62, "density");
        this.cachedOutline.setAlpha(f);
        boolean z2 = !C8255OooO0o0.OooO0o(this.shape, oooo0o);
        if (z2) {
            this.shape = oooo0o;
            this.cacheIsDirty = true;
        }
        boolean z3 = z || f2 > 0.0f;
        if (this.outlineNeeded != z3) {
            this.outlineNeeded = z3;
            this.cacheIsDirty = true;
        }
        if (this.layoutDirection != layoutDirection2) {
            this.layoutDirection = layoutDirection2;
            this.cacheIsDirty = true;
        }
        if (!C8255OooO0o0.OooO0o(this.density, wja3o2vx62)) {
            this.density = wja3o2vx62;
            this.cacheIsDirty = true;
        }
        return z2;
    }

    public final void SJowARcXwM() {
        if (this.cacheIsDirty) {
            this.rectTopLeft = eyd3OXAZgV.Zero;
            long j = this.size;
            this.rectSize = j;
            this.roundedCornerRadius = 0.0f;
            this.outlinePath = null;
            this.cacheIsDirty = false;
            this.usePathForClip = false;
            if (!this.outlineNeeded || R7N8DF4OVS.cWbN6pumKk(j) <= 0.0f || R7N8DF4OVS.BsUTWEAMAI(this.size) <= 0.0f) {
                this.cachedOutline.setEmpty();
                return;
            }
            this.isSupportedOutline = true;
            C1100OooOo0o HISPj7KHQ7 = this.shape.HISPj7KHQ7(this.size, this.layoutDirection, this.density);
            this.calculatedOutline = HISPj7KHQ7;
            if (HISPj7KHQ7 instanceof C1098OooOo0) {
                DxDJysLV5r HISPj7KHQ72 = ((C1098OooOo0) HISPj7KHQ7).HISPj7KHQ7();
                this.rectTopLeft = Wja3o2vx62.BsUTWEAMAI(HISPj7KHQ72.OyIbF7L6XB(), HISPj7KHQ72.OooO0O0());
                this.rectSize = oOOO0O0O.o00O00O.HISPj7KHQ7.SJowARcXwM(HISPj7KHQ72.OooO0o0(), HISPj7KHQ72.SJowARcXwM());
                this.cachedOutline.setRect(C8275HISPj7KHQ7.OoooOO0(HISPj7KHQ72.OyIbF7L6XB()), C8275HISPj7KHQ7.OoooOO0(HISPj7KHQ72.OooO0O0()), C8275HISPj7KHQ7.OoooOO0(HISPj7KHQ72.OooO00o()), C8275HISPj7KHQ7.OoooOO0(HISPj7KHQ72.DxDJysLV5r()));
            } else if (HISPj7KHQ7 instanceof C1099OooOo0O) {
                BsUTWEAMAI HISPj7KHQ73 = ((C1099OooOo0O) HISPj7KHQ7).HISPj7KHQ7();
                float eyd3OXAZgV = HISPj7KHQ7.eyd3OXAZgV(HISPj7KHQ73.SJowARcXwM());
                this.rectTopLeft = Wja3o2vx62.BsUTWEAMAI(HISPj7KHQ73.BsUTWEAMAI(), HISPj7KHQ73.cWbN6pumKk());
                this.rectSize = oOOO0O0O.o00O00O.HISPj7KHQ7.SJowARcXwM(HISPj7KHQ73.OooO00o(), HISPj7KHQ73.DxDJysLV5r());
                if (oOOO0O0O.o0000O0.DxDJysLV5r.OooOOOo(HISPj7KHQ73)) {
                    this.cachedOutline.setRoundRect(C8275HISPj7KHQ7.OoooOO0(HISPj7KHQ73.BsUTWEAMAI()), C8275HISPj7KHQ7.OoooOO0(HISPj7KHQ73.cWbN6pumKk()), C8275HISPj7KHQ7.OoooOO0(HISPj7KHQ73.R7N8DF4OVS()), C8275HISPj7KHQ7.OoooOO0(HISPj7KHQ73.HISPj7KHQ7()), eyd3OXAZgV);
                    this.roundedCornerRadius = eyd3OXAZgV;
                    return;
                }
                C1101OooOoO oooOoO = this.cachedRrectPath;
                if (oooOoO == null) {
                    oooOoO = C3595DxDJysLV5r.HISPj7KHQ7();
                    this.cachedRrectPath = oooOoO;
                }
                cWbN6pumKk cwbn6pumkk = (cWbN6pumKk) oooOoO;
                cwbn6pumkk.OooOO0();
                cwbn6pumkk.DxDJysLV5r(HISPj7KHQ73);
                OyIbF7L6XB(oooOoO);
            } else if (HISPj7KHQ7 instanceof OooOo00) {
                OyIbF7L6XB(((OooOo00) HISPj7KHQ7).HISPj7KHQ7());
            }
        }
    }

    public final C1101OooOoO Wja3o2vx62() {
        SJowARcXwM();
        return this.outlinePath;
    }

    public final void cWbN6pumKk(long j) {
        if (!R7N8DF4OVS.DxDJysLV5r(this.size, j)) {
            this.size = j;
            this.cacheIsDirty = true;
        }
    }

    public final Outline eyd3OXAZgV() {
        SJowARcXwM();
        if (!this.outlineNeeded || !this.isSupportedOutline) {
            return null;
        }
        return this.cachedOutline;
    }
}
