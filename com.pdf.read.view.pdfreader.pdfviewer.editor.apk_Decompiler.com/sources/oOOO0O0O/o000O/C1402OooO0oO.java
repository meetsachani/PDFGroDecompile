package oOOO0O0O.o000O;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseIntArray;

/* renamed from: oOOO0O0O.o000O.OooO0oO  reason: case insensitive filesystem */
public final class C1402OooO0oO {
    private static final int ELEVATION = 11;
    private static final int ROTATION = 1;
    private static final int ROTATION_X = 2;
    private static final int ROTATION_Y = 3;
    private static final int SCALE_X = 4;
    private static final int SCALE_Y = 5;
    private static final int TRANSFORM_PIVOT_TARGET = 12;
    private static final int TRANSFORM_PIVOT_X = 6;
    private static final int TRANSFORM_PIVOT_Y = 7;
    private static final int TRANSLATION_X = 8;
    private static final int TRANSLATION_Y = 9;
    private static final int TRANSLATION_Z = 10;
    private static SparseIntArray sMapToConstant;
    public float BsUTWEAMAI;
    public float DxDJysLV5r;
    public float HISPj7KHQ7;
    public float OooO00o;
    public float OooO0O0;
    public boolean OooO0OO;
    public float OooO0Oo;
    public float OyIbF7L6XB;
    public float R7N8DF4OVS;
    public int SJowARcXwM;
    public float Wja3o2vx62;
    public float cWbN6pumKk;
    public float eyd3OXAZgV;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sMapToConstant = sparseIntArray;
        sparseIntArray.append(6, 1);
        sMapToConstant.append(7, 2);
        sMapToConstant.append(8, 3);
        sMapToConstant.append(4, 4);
        sMapToConstant.append(5, 5);
        sMapToConstant.append(0, 6);
        sMapToConstant.append(1, 7);
        sMapToConstant.append(2, 8);
        sMapToConstant.append(3, 9);
        sMapToConstant.append(9, 10);
        sMapToConstant.append(10, 11);
        sMapToConstant.append(11, 12);
    }

    public final void HISPj7KHQ7(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, OooOO0O.OyIbF7L6XB);
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = obtainStyledAttributes.getIndex(i);
            switch (sMapToConstant.get(index)) {
                case 1:
                    this.HISPj7KHQ7 = obtainStyledAttributes.getFloat(index, this.HISPj7KHQ7);
                    break;
                case 2:
                    this.Wja3o2vx62 = obtainStyledAttributes.getFloat(index, this.Wja3o2vx62);
                    break;
                case 3:
                    this.eyd3OXAZgV = obtainStyledAttributes.getFloat(index, this.eyd3OXAZgV);
                    break;
                case 4:
                    this.DxDJysLV5r = obtainStyledAttributes.getFloat(index, this.DxDJysLV5r);
                    break;
                case 5:
                    this.BsUTWEAMAI = obtainStyledAttributes.getFloat(index, this.BsUTWEAMAI);
                    break;
                case 6:
                    this.R7N8DF4OVS = obtainStyledAttributes.getDimension(index, this.R7N8DF4OVS);
                    break;
                case 7:
                    this.cWbN6pumKk = obtainStyledAttributes.getDimension(index, this.cWbN6pumKk);
                    break;
                case 8:
                    this.OyIbF7L6XB = obtainStyledAttributes.getDimension(index, this.OyIbF7L6XB);
                    break;
                case 9:
                    this.OooO00o = obtainStyledAttributes.getDimension(index, this.OooO00o);
                    break;
                case 10:
                    this.OooO0O0 = obtainStyledAttributes.getDimension(index, this.OooO0O0);
                    break;
                case 11:
                    this.OooO0OO = true;
                    this.OooO0Oo = obtainStyledAttributes.getDimension(index, this.OooO0Oo);
                    break;
                case 12:
                    this.SJowARcXwM = C1403OooO0oo.OyIbF7L6XB(obtainStyledAttributes, index, this.SJowARcXwM);
                    break;
            }
        }
        obtainStyledAttributes.recycle();
    }
}
