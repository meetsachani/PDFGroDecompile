package oOOO0O0O.o00oo00O;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import com.airbnb.lottie.Wja3o2vx62;
import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.o00oo0.C3219HISPj7KHQ7;
import oOOO0O0O.o00oo0.C3233OooOOO0;
import oOOO0O0O.o00oo0O.C3254BsUTWEAMAI;
import oOOO0O0O.o00oo0O.C3258R7N8DF4OVS;
import oOOO0O0O.o00oo0Oo.C3271OooO0OO;
import oOOO0O0O.o00oo0o.C3292eyd3OXAZgV;
import oOOO0O0O.o00ooO0.C3314eyd3OXAZgV;
import oOOO0O0O.o00ooO00.C3318OooO00o;
import oOOO0O0O.o00ooO00.C3319OooO0O0;
import oOOO0O0O.o00ooO00.C3324Wja3o2vx62;

public final class BsUTWEAMAI implements R7N8DF4OVS, OooO0o, C3219HISPj7KHQ7, C3258R7N8DF4OVS {
    private final List<C3245DxDJysLV5r> contents;
    private final boolean hidden;
    private final Wja3o2vx62 lottieDrawable;
    private final Matrix matrix;
    private final String name;
    private final RectF offScreenRectF;
    private final C3319OooO0O0 offscreenLayer;
    private final C3318OooO00o offscreenOp;
    private final Path path;
    private List<OooO0o> pathContents;
    private final RectF rect;
    private C3233OooOOO0 transformAnimation;

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public BsUTWEAMAI(com.airbnb.lottie.Wja3o2vx62 r8, oOOO0O0O.o00oo0o.C3292eyd3OXAZgV r9, oOOO0O0O.o00oo0o0.OooO0o r10, oOOO0O0O.o00oOoo0.C3203cWbN6pumKk r11) {
        /*
            r7 = this;
            java.lang.String r3 = r10.eyd3OXAZgV()
            boolean r4 = r10.DxDJysLV5r()
            java.util.List r0 = r10.Wja3o2vx62()
            java.util.ArrayList r5 = new java.util.ArrayList
            int r1 = r0.size()
            r5.<init>(r1)
            r1 = 0
            r2 = r1
        L_0x0017:
            int r6 = r0.size()
            if (r2 >= r6) goto L_0x002f
            java.lang.Object r6 = r0.get(r2)
            oOOO0O0O.o00oo0o0.eyd3OXAZgV r6 = (oOOO0O0O.o00oo0o0.C3304eyd3OXAZgV) r6
            oOOO0O0O.o00oo00O.DxDJysLV5r r6 = r6.HISPj7KHQ7(r8, r11, r9)
            if (r6 == 0) goto L_0x002c
            r5.add(r6)
        L_0x002c:
            int r2 = r2 + 1
            goto L_0x0017
        L_0x002f:
            java.util.List r10 = r10.Wja3o2vx62()
        L_0x0033:
            int r11 = r10.size()
            if (r1 >= r11) goto L_0x004a
            java.lang.Object r11 = r10.get(r1)
            oOOO0O0O.o00oo0o0.eyd3OXAZgV r11 = (oOOO0O0O.o00oo0o0.C3304eyd3OXAZgV) r11
            boolean r0 = r11 instanceof oOOO0O0O.o00oo0Oo.C3271OooO0OO
            if (r0 == 0) goto L_0x0047
            oOOO0O0O.o00oo0Oo.OooO0OO r11 = (oOOO0O0O.o00oo0Oo.C3271OooO0OO) r11
            r6 = r11
            goto L_0x004c
        L_0x0047:
            int r1 = r1 + 1
            goto L_0x0033
        L_0x004a:
            r10 = 0
            r6 = r10
        L_0x004c:
            r0 = r7
            r1 = r8
            r2 = r9
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00oo00O.BsUTWEAMAI.<init>(com.airbnb.lottie.Wja3o2vx62, oOOO0O0O.o00oo0o.eyd3OXAZgV, oOOO0O0O.o00oo0o0.OooO0o, oOOO0O0O.o00oOoo0.cWbN6pumKk):void");
    }

    public final void BsUTWEAMAI(RectF rectF, Matrix matrix2, boolean z) {
        this.matrix.set(matrix2);
        C3233OooOOO0 oooOOO0 = this.transformAnimation;
        if (oooOOO0 != null) {
            this.matrix.preConcat(oooOOO0.R7N8DF4OVS());
        }
        this.rect.set(0.0f, 0.0f, 0.0f, 0.0f);
        for (int size = this.contents.size() - 1; size >= 0; size--) {
            C3245DxDJysLV5r dxDJysLV5r = this.contents.get(size);
            if (dxDJysLV5r instanceof R7N8DF4OVS) {
                ((R7N8DF4OVS) dxDJysLV5r).BsUTWEAMAI(this.rect, this.matrix, z);
                rectF.union(this.rect);
            }
        }
    }

    public final void DxDJysLV5r(C3254BsUTWEAMAI bsUTWEAMAI, int i, ArrayList arrayList, C3254BsUTWEAMAI bsUTWEAMAI2) {
        if (bsUTWEAMAI.BsUTWEAMAI(i, this.name) || "__container".equals(this.name)) {
            if (!"__container".equals(this.name)) {
                bsUTWEAMAI2 = bsUTWEAMAI2.HISPj7KHQ7(this.name);
                if (bsUTWEAMAI.Wja3o2vx62(i, this.name)) {
                    arrayList.add(bsUTWEAMAI2.cWbN6pumKk(this));
                }
            }
            if (bsUTWEAMAI.R7N8DF4OVS(i, this.name)) {
                int DxDJysLV5r = bsUTWEAMAI.DxDJysLV5r(i, this.name) + i;
                for (int i2 = 0; i2 < this.contents.size(); i2++) {
                    C3245DxDJysLV5r dxDJysLV5r = this.contents.get(i2);
                    if (dxDJysLV5r instanceof C3258R7N8DF4OVS) {
                        ((C3258R7N8DF4OVS) dxDJysLV5r).DxDJysLV5r(bsUTWEAMAI, DxDJysLV5r, arrayList, bsUTWEAMAI2);
                    }
                }
            }
        }
    }

    public final void HISPj7KHQ7() {
        this.lottieDrawable.invalidateSelf();
    }

    public final boolean OooO00o() {
        int i = 0;
        for (int i2 = 0; i2 < this.contents.size(); i2++) {
            if ((this.contents.get(i2) instanceof R7N8DF4OVS) && (i = i + 1) >= 2) {
                return true;
            }
        }
        return false;
    }

    public final Matrix OyIbF7L6XB() {
        C3233OooOOO0 oooOOO0 = this.transformAnimation;
        if (oooOOO0 != null) {
            return oooOOO0.R7N8DF4OVS();
        }
        this.matrix.reset();
        return this.matrix;
    }

    public final List R7N8DF4OVS() {
        return this.contents;
    }

    public final List SJowARcXwM() {
        if (this.pathContents == null) {
            this.pathContents = new ArrayList();
            for (int i = 0; i < this.contents.size(); i++) {
                C3245DxDJysLV5r dxDJysLV5r = this.contents.get(i);
                if (dxDJysLV5r instanceof OooO0o) {
                    this.pathContents.add((OooO0o) dxDJysLV5r);
                }
            }
        }
        return this.pathContents;
    }

    public final void Wja3o2vx62(List list, List list2) {
        ArrayList arrayList = new ArrayList(this.contents.size() + list.size());
        arrayList.addAll(list);
        for (int size = this.contents.size() - 1; size >= 0; size--) {
            C3245DxDJysLV5r dxDJysLV5r = this.contents.get(size);
            dxDJysLV5r.Wja3o2vx62(arrayList, this.contents.subList(0, size));
            arrayList.add(dxDJysLV5r);
        }
    }

    public final void cWbN6pumKk(Canvas canvas, Matrix matrix2, int i, C3324Wja3o2vx62 wja3o2vx62) {
        if (!this.hidden) {
            this.matrix.set(matrix2);
            C3233OooOOO0 oooOOO0 = this.transformAnimation;
            if (oooOOO0 != null) {
                this.matrix.preConcat(oooOOO0.R7N8DF4OVS());
                i = (int) ((((((float) (this.transformAnimation.SJowARcXwM() == null ? 100 : ((Integer) this.transformAnimation.SJowARcXwM().R7N8DF4OVS()).intValue())) / 100.0f) * ((float) i)) / 255.0f) * 255.0f);
            }
            int i2 = 255;
            boolean z = (this.lottieDrawable.OooOoO() && OooO00o() && i != 255) || (wja3o2vx62 != null && this.lottieDrawable.OooOoOO() && OooO00o());
            if (!z) {
                i2 = i;
            }
            if (z) {
                this.offScreenRectF.set(0.0f, 0.0f, 0.0f, 0.0f);
                BsUTWEAMAI(this.offScreenRectF, matrix2, true);
                C3318OooO00o oooO00o = this.offscreenOp;
                oooO00o.HISPj7KHQ7 = i;
                if (wja3o2vx62 != null) {
                    wja3o2vx62.Wja3o2vx62(oooO00o);
                    wja3o2vx62 = null;
                } else {
                    oooO00o.Wja3o2vx62 = null;
                }
                canvas = this.offscreenLayer.BsUTWEAMAI(canvas, this.offScreenRectF, this.offscreenOp);
            } else if (wja3o2vx62 != null) {
                C3324Wja3o2vx62 wja3o2vx622 = new C3324Wja3o2vx62(wja3o2vx62);
                wja3o2vx622.SJowARcXwM(i2);
                wja3o2vx62 = wja3o2vx622;
            }
            for (int size = this.contents.size() - 1; size >= 0; size--) {
                C3245DxDJysLV5r dxDJysLV5r = this.contents.get(size);
                if (dxDJysLV5r instanceof R7N8DF4OVS) {
                    ((R7N8DF4OVS) dxDJysLV5r).cWbN6pumKk(canvas, this.matrix, i2, wja3o2vx62);
                }
            }
            if (z) {
                this.offscreenLayer.eyd3OXAZgV();
            }
        }
    }

    public final void eyd3OXAZgV(Object obj, C3314eyd3OXAZgV eyd3oxazgv) {
        C3233OooOOO0 oooOOO0 = this.transformAnimation;
        if (oooOOO0 != null) {
            oooOOO0.eyd3OXAZgV(obj, eyd3oxazgv);
        }
    }

    public final String getName() {
        return this.name;
    }

    public final Path getPath() {
        this.matrix.reset();
        C3233OooOOO0 oooOOO0 = this.transformAnimation;
        if (oooOOO0 != null) {
            this.matrix.set(oooOOO0.R7N8DF4OVS());
        }
        this.path.reset();
        if (this.hidden) {
            return this.path;
        }
        for (int size = this.contents.size() - 1; size >= 0; size--) {
            C3245DxDJysLV5r dxDJysLV5r = this.contents.get(size);
            if (dxDJysLV5r instanceof OooO0o) {
                this.path.addPath(((OooO0o) dxDJysLV5r).getPath(), this.matrix);
            }
        }
        return this.path;
    }

    public BsUTWEAMAI(Wja3o2vx62 wja3o2vx62, C3292eyd3OXAZgV eyd3oxazgv, String str, boolean z, ArrayList arrayList, C3271OooO0OO oooO0OO) {
        this.offscreenOp = new C3318OooO00o();
        this.offScreenRectF = new RectF();
        this.offscreenLayer = new C3319OooO0O0();
        this.matrix = new Matrix();
        this.path = new Path();
        this.rect = new RectF();
        this.name = str;
        this.lottieDrawable = wja3o2vx62;
        this.hidden = z;
        this.contents = arrayList;
        if (oooO0OO != null) {
            C3233OooOOO0 oooOOO0 = new C3233OooOOO0(oooO0OO);
            this.transformAnimation = oooOOO0;
            oooOOO0.HISPj7KHQ7(eyd3oxazgv);
            this.transformAnimation.Wja3o2vx62(this);
        }
        ArrayList arrayList2 = new ArrayList();
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            C3245DxDJysLV5r dxDJysLV5r = (C3245DxDJysLV5r) arrayList.get(size);
            if (dxDJysLV5r instanceof OooO0O0) {
                arrayList2.add((OooO0O0) dxDJysLV5r);
            }
        }
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            ((OooO0O0) arrayList2.get(size2)).R7N8DF4OVS(arrayList.listIterator(arrayList.size()));
        }
    }
}
