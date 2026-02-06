package oOOO0O0O.o000O;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import com.google.firebase.sessions.settings.RemoteSettings;
import oOOO0O0O.o000O0Oo.HISPj7KHQ7;

/* renamed from: oOOO0O0O.o000O.OooO0o0  reason: case insensitive filesystem */
public final class C1401OooO0o0 {
    private static final int ANIMATE_CIRCLE_ANGLE_TO = 6;
    private static final int ANIMATE_RELATIVE_TO = 5;
    private static final int INTERPOLATOR_REFERENCE_ID = -2;
    private static final int INTERPOLATOR_UNDEFINED = -3;
    private static final int MOTION_DRAW_PATH = 4;
    private static final int MOTION_STAGGER = 7;
    private static final int PATH_MOTION_ARC = 2;
    private static final int QUANTIZE_MOTION_INTERPOLATOR = 10;
    private static final int QUANTIZE_MOTION_PHASE = 9;
    private static final int QUANTIZE_MOTION_STEPS = 8;
    private static final int SPLINE_STRING = -1;
    private static final int TRANSITION_EASING = 3;
    private static final int TRANSITION_PATH_ROTATE = 1;
    private static SparseIntArray sMapToConstant;
    public float BsUTWEAMAI;
    public float DxDJysLV5r;
    public int HISPj7KHQ7;
    public int OyIbF7L6XB;
    public float R7N8DF4OVS;
    public String SJowARcXwM;
    public int Wja3o2vx62;
    public int cWbN6pumKk;
    public int eyd3OXAZgV;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sMapToConstant = sparseIntArray;
        sparseIntArray.append(3, 1);
        sMapToConstant.append(5, 2);
        sMapToConstant.append(9, 3);
        sMapToConstant.append(2, 4);
        sMapToConstant.append(1, 5);
        sMapToConstant.append(0, 6);
        sMapToConstant.append(4, 7);
        sMapToConstant.append(8, 8);
        sMapToConstant.append(7, 9);
        sMapToConstant.append(6, 10);
    }

    public final void HISPj7KHQ7(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, OooOO0O.R7N8DF4OVS);
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = obtainStyledAttributes.getIndex(i);
            switch (sMapToConstant.get(index)) {
                case 1:
                    this.BsUTWEAMAI = obtainStyledAttributes.getFloat(index, this.BsUTWEAMAI);
                    break;
                case 2:
                    this.eyd3OXAZgV = obtainStyledAttributes.getInt(index, this.eyd3OXAZgV);
                    break;
                case 3:
                    if (obtainStyledAttributes.peekValue(index).type != 3) {
                        String str = HISPj7KHQ7.HISPj7KHQ7[obtainStyledAttributes.getInteger(index, 0)];
                        break;
                    } else {
                        obtainStyledAttributes.getString(index);
                        break;
                    }
                case 4:
                    obtainStyledAttributes.getInt(index, 0);
                    break;
                case 5:
                    this.HISPj7KHQ7 = C1403OooO0oo.OyIbF7L6XB(obtainStyledAttributes, index, this.HISPj7KHQ7);
                    break;
                case 6:
                    this.Wja3o2vx62 = obtainStyledAttributes.getInteger(index, this.Wja3o2vx62);
                    break;
                case 7:
                    this.DxDJysLV5r = obtainStyledAttributes.getFloat(index, this.DxDJysLV5r);
                    break;
                case 8:
                    this.cWbN6pumKk = obtainStyledAttributes.getInteger(index, this.cWbN6pumKk);
                    break;
                case 9:
                    this.R7N8DF4OVS = obtainStyledAttributes.getFloat(index, this.R7N8DF4OVS);
                    break;
                case 10:
                    int i2 = obtainStyledAttributes.peekValue(index).type;
                    if (i2 != 1) {
                        if (i2 != 3) {
                            obtainStyledAttributes.getInteger(index, this.OyIbF7L6XB);
                            break;
                        } else {
                            String string = obtainStyledAttributes.getString(index);
                            this.SJowARcXwM = string;
                            if (string.indexOf(RemoteSettings.FORWARD_SLASH_STRING) <= 0) {
                                break;
                            } else {
                                this.OyIbF7L6XB = obtainStyledAttributes.getResourceId(index, -1);
                                break;
                            }
                        }
                    } else {
                        this.OyIbF7L6XB = obtainStyledAttributes.getResourceId(index, -1);
                        break;
                    }
            }
        }
        obtainStyledAttributes.recycle();
    }
}
