package oOOO0O0O.o00000Oo;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.Region;
import java.util.ArrayList;
import kotlin.Unit;
import oOOO0O0O.o00000OO.DxDJysLV5r;
import oOOO0O0O.o00000OO.eyd3OXAZgV;
import oOOO0O0O.o000Ooo.C1492cWbN6pumKk;
import oOOO0O0O.o00oo000.OooO0O0;
import oOOO0O0O.o0ooO00o.C6676OooO0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOOoO.C8301R7N8DF4OVS;

/* renamed from: oOOO0O0O.o00000Oo.Wja3o2vx62  reason: case insensitive filesystem */
public final class C1122Wja3o2vx62 implements OooO0o {
    private final Rect dstRect = new Rect();
    private Canvas internalCanvas = C1123eyd3OXAZgV.EmptyCanvas;
    private final Rect srcRect = new Rect();

    public final void BsUTWEAMAI(float f, float f2, float f3, float f4, OooOo oooOo) {
        C8255OooO0o0.OooOOO0(oooOo, "paint");
        this.internalCanvas.drawRect(f, f2, f3, f4, ((C1086BsUTWEAMAI) oooOo).HISPj7KHQ7());
    }

    public final void DxDJysLV5r(int i, ArrayList arrayList, OooOo oooOo) {
        if (i == C1107OooOooo.Lines) {
            OooOOO0(2, arrayList, oooOo);
        } else if (i == C1107OooOooo.Polygon) {
            OooOOO0(1, arrayList, oooOo);
        } else if (i == C1107OooOooo.Points) {
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                long OooO0OO = ((eyd3OXAZgV) arrayList.get(i2)).OooO0OO();
                this.internalCanvas.drawPoint(eyd3OXAZgV.R7N8DF4OVS(OooO0OO), eyd3OXAZgV.cWbN6pumKk(OooO0OO), ((C1086BsUTWEAMAI) oooOo).HISPj7KHQ7());
            }
        }
    }

    public final void HISPj7KHQ7(float f, float f2) {
        this.internalCanvas.scale(f, f2);
    }

    public final void OooO(DxDJysLV5r dxDJysLV5r, OooOo oooOo) {
        this.internalCanvas.saveLayer(dxDJysLV5r.OyIbF7L6XB(), dxDJysLV5r.OooO0O0(), dxDJysLV5r.OooO00o(), dxDJysLV5r.DxDJysLV5r(), ((C1086BsUTWEAMAI) oooOo).HISPj7KHQ7(), 31);
    }

    public final void OooO00o() {
        C1092OooO0oo.HISPj7KHQ7(this.internalCanvas, true);
    }

    public final void OooO0O0(C1096OooOOo0 oooOOo0, long j, OooOo oooOo) {
        C8255OooO0o0.OooOOO0(oooOOo0, "image");
        this.internalCanvas.drawBitmap(OooO0O0.OyIbF7L6XB(oooOOo0), eyd3OXAZgV.R7N8DF4OVS(j), eyd3OXAZgV.cWbN6pumKk(j), ((C1086BsUTWEAMAI) oooOo).HISPj7KHQ7());
    }

    public final void OooO0OO() {
        this.internalCanvas.save();
    }

    public final void OooO0Oo() {
        C1092OooO0oo.HISPj7KHQ7(this.internalCanvas, false);
    }

    public final void OooO0o(float[] fArr) {
        float[] fArr2 = fArr;
        int i = 0;
        while (i < 4) {
            int i2 = 0;
            while (i2 < 4) {
                if (fArr2[(i * 4) + i2] == (i == i2 ? 1.0f : 0.0f)) {
                    i2++;
                } else {
                    Matrix matrix = new Matrix();
                    float f = fArr2[2];
                    if (f == 0.0f) {
                        float f2 = fArr2[6];
                        if (f2 == 0.0f && fArr2[10] == 1.0f && fArr2[14] == 0.0f) {
                            float f3 = fArr2[8];
                            if (f3 == 0.0f && fArr2[9] == 0.0f && fArr2[11] == 0.0f) {
                                float f4 = fArr2[0];
                                float f5 = fArr2[1];
                                float f6 = fArr2[3];
                                float f7 = fArr2[4];
                                float f8 = fArr2[5];
                                float f9 = fArr2[7];
                                float f10 = fArr2[12];
                                float f11 = fArr2[13];
                                float f12 = fArr2[15];
                                fArr2[0] = f4;
                                fArr2[1] = f7;
                                fArr2[2] = f10;
                                fArr2[3] = f5;
                                fArr2[4] = f8;
                                fArr2[5] = f11;
                                fArr2[6] = f6;
                                fArr2[7] = f9;
                                fArr2[8] = f12;
                                matrix.setValues(fArr2);
                                fArr2[0] = f4;
                                fArr2[1] = f5;
                                fArr2[2] = f;
                                fArr2[3] = f6;
                                fArr2[4] = f7;
                                fArr2[5] = f8;
                                fArr2[6] = f2;
                                fArr2[7] = f9;
                                fArr2[8] = f3;
                                this.internalCanvas.concat(matrix);
                                return;
                            }
                        }
                    }
                    throw new IllegalArgumentException("Android does not support arbitrary transforms".toString());
                }
            }
            i++;
        }
    }

    public final void OooO0o0(float f, float f2, float f3, float f4, float f5, float f6, OooOo oooOo) {
        this.internalCanvas.drawRoundRect(f, f2, f3, f4, f5, f6, ((C1086BsUTWEAMAI) oooOo).HISPj7KHQ7());
    }

    public final void OooO0oO(long j, long j2, OooOo oooOo) {
        this.internalCanvas.drawLine(eyd3OXAZgV.R7N8DF4OVS(j), eyd3OXAZgV.cWbN6pumKk(j), eyd3OXAZgV.R7N8DF4OVS(j2), eyd3OXAZgV.cWbN6pumKk(j2), ((C1086BsUTWEAMAI) oooOo).HISPj7KHQ7());
    }

    public final void OooO0oo(C1096OooOOo0 oooOOo0, long j, long j2, long j3, long j4, OooOo oooOo) {
        C1096OooOOo0 oooOOo02 = oooOOo0;
        C8255OooO0o0.OooOOO0(oooOOo0, "image");
        Canvas canvas = this.internalCanvas;
        Bitmap OyIbF7L6XB = OooO0O0.OyIbF7L6XB(oooOOo0);
        Rect rect = this.srcRect;
        int i = C1492cWbN6pumKk.HISPj7KHQ7;
        int i2 = (int) (j >> 32);
        rect.left = i2;
        int i3 = (int) (j & 4294967295L);
        rect.top = i3;
        rect.right = i2 + ((int) (j2 >> 32));
        rect.bottom = i3 + ((int) (j2 & 4294967295L));
        Unit unit = Unit.INSTANCE;
        Rect rect2 = this.dstRect;
        int i4 = (int) (j3 >> 32);
        rect2.left = i4;
        int i5 = (int) (j3 & 4294967295L);
        rect2.top = i5;
        rect2.right = i4 + ((int) (j4 >> 32));
        rect2.bottom = i5 + ((int) (j4 & 4294967295L));
        canvas.drawBitmap(OyIbF7L6XB, rect, rect2, ((C1086BsUTWEAMAI) oooOo).HISPj7KHQ7());
    }

    public final void OooOO0() {
        this.internalCanvas.rotate(45.0f);
    }

    public final void OooOO0O(float f, float f2, float f3, float f4, float f5, float f6, OooOo oooOo) {
        this.internalCanvas.drawArc(f, f2, f3, f4, f5, f6, false, ((C1086BsUTWEAMAI) oooOo).HISPj7KHQ7());
    }

    public final Canvas OooOOO() {
        return this.internalCanvas;
    }

    public final void OooOOO0(int i, ArrayList arrayList, OooOo oooOo) {
        if (arrayList.size() >= 2) {
            C8301R7N8DF4OVS o00000oO = C6676OooO0o.o00000oO(i, C6676OooO0o.o0000oo(0, arrayList.size() - 1));
            int HISPj7KHQ7 = o00000oO.HISPj7KHQ7();
            int DxDJysLV5r = o00000oO.DxDJysLV5r();
            int BsUTWEAMAI = o00000oO.BsUTWEAMAI();
            if ((BsUTWEAMAI > 0 && HISPj7KHQ7 <= DxDJysLV5r) || (BsUTWEAMAI < 0 && DxDJysLV5r <= HISPj7KHQ7)) {
                while (true) {
                    long OooO0OO = ((eyd3OXAZgV) arrayList.get(HISPj7KHQ7)).OooO0OO();
                    long OooO0OO2 = ((eyd3OXAZgV) arrayList.get(HISPj7KHQ7 + 1)).OooO0OO();
                    this.internalCanvas.drawLine(eyd3OXAZgV.R7N8DF4OVS(OooO0OO), eyd3OXAZgV.cWbN6pumKk(OooO0OO), eyd3OXAZgV.R7N8DF4OVS(OooO0OO2), eyd3OXAZgV.cWbN6pumKk(OooO0OO2), ((C1086BsUTWEAMAI) oooOo).HISPj7KHQ7());
                    if (HISPj7KHQ7 != DxDJysLV5r) {
                        HISPj7KHQ7 += BsUTWEAMAI;
                    } else {
                        return;
                    }
                }
            }
        }
    }

    public final void OooOOOO(Canvas canvas) {
        C8255OooO0o0.OooOOO0(canvas, "<set-?>");
        this.internalCanvas = canvas;
    }

    public final void OyIbF7L6XB() {
        this.internalCanvas.restore();
    }

    public final void R7N8DF4OVS(float f, float f2, float f3, float f4, int i) {
        this.internalCanvas.clipRect(f, f2, f3, f4, i == OooOO0.Difference ? Region.Op.DIFFERENCE : Region.Op.INTERSECT);
    }

    public final void SJowARcXwM(float f, long j, OooOo oooOo) {
        this.internalCanvas.drawCircle(eyd3OXAZgV.R7N8DF4OVS(j), eyd3OXAZgV.cWbN6pumKk(j), f, ((C1086BsUTWEAMAI) oooOo).HISPj7KHQ7());
    }

    public final void Wja3o2vx62(C1101OooOoO oooOoO, OooOo oooOo) {
        C8255OooO0o0.OooOOO0(oooOoO, "path");
        Canvas canvas = this.internalCanvas;
        if (oooOoO instanceof cWbN6pumKk) {
            canvas.drawPath(((cWbN6pumKk) oooOoO).SJowARcXwM(), ((C1086BsUTWEAMAI) oooOo).HISPj7KHQ7());
            return;
        }
        throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
    }

    public final void cWbN6pumKk(float f, float f2) {
        this.internalCanvas.translate(f, f2);
    }

    public final void eyd3OXAZgV(C1101OooOoO oooOoO, int i) {
        C8255OooO0o0.OooOOO0(oooOoO, "path");
        Canvas canvas = this.internalCanvas;
        if (oooOoO instanceof cWbN6pumKk) {
            canvas.clipPath(((cWbN6pumKk) oooOoO).SJowARcXwM(), i == OooOO0.Difference ? Region.Op.DIFFERENCE : Region.Op.INTERSECT);
            return;
        }
        throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
    }
}
