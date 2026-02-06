package oOOO0O0O.o0oOooO0;

import android.graphics.Color;
import com.google.common.primitives.HISPj7KHQ7;
import oOOO0O0O.o00oO0o.C3038OoooO;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0Oo0Oo.C4632OooOOOo;

/* renamed from: oOOO0O0O.o0oOooO0.DxDJysLV5r  reason: case insensitive filesystem */
public final class C4863DxDJysLV5r {
    private static final String TAG = "SsaStyle";
    public final float BsUTWEAMAI;
    public final Integer DxDJysLV5r;
    public final String HISPj7KHQ7;
    public final int OooO00o;
    public final boolean OyIbF7L6XB;
    public final boolean R7N8DF4OVS;
    public final boolean SJowARcXwM;
    public final int Wja3o2vx62;
    public final boolean cWbN6pumKk;
    public final Integer eyd3OXAZgV;

    public C4863DxDJysLV5r(String str, int i, Integer num, Integer num2, float f, boolean z, boolean z2, boolean z3, boolean z4, int i2) {
        this.HISPj7KHQ7 = str;
        this.Wja3o2vx62 = i;
        this.eyd3OXAZgV = num;
        this.DxDJysLV5r = num2;
        this.BsUTWEAMAI = f;
        this.R7N8DF4OVS = z;
        this.cWbN6pumKk = z2;
        this.SJowARcXwM = z3;
        this.OyIbF7L6XB = z4;
        this.OooO00o = i2;
    }

    public static int HISPj7KHQ7(String str) {
        try {
            int parseInt = Integer.parseInt(str.trim());
            switch (parseInt) {
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                case 9:
                    return parseInt;
            }
        } catch (NumberFormatException unused) {
        }
        C3038OoooO.OooOOO("Ignoring unknown alignment: ", str, TAG);
        return -1;
    }

    public static boolean Wja3o2vx62(String str) {
        try {
            int parseInt = Integer.parseInt(str);
            return parseInt == 1 || parseInt == -1;
        } catch (NumberFormatException e) {
            C4632OooOOOo.cWbN6pumKk(TAG, "Failed to parse boolean value: '" + str + "'", e);
            return false;
        }
    }

    public static Integer eyd3OXAZgV(String str) {
        try {
            long parseLong = str.startsWith("&H") ? Long.parseLong(str.substring(2), 16) : Long.parseLong(str);
            C3607eyd3OXAZgV.OooO00o(parseLong <= 4294967295L);
            return Integer.valueOf(Color.argb(HISPj7KHQ7.Wja3o2vx62(((parseLong >> 24) & 255) ^ 255), HISPj7KHQ7.Wja3o2vx62(parseLong & 255), HISPj7KHQ7.Wja3o2vx62((parseLong >> 8) & 255), HISPj7KHQ7.Wja3o2vx62((parseLong >> 16) & 255)));
        } catch (IllegalArgumentException e) {
            C4632OooOOOo.cWbN6pumKk(TAG, "Failed to parse color expression: '" + str + "'", e);
            return null;
        }
    }
}
