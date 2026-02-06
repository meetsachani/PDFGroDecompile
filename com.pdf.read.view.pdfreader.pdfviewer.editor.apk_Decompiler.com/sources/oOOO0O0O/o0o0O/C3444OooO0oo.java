package oOOO0O0O.o0O0o;

import android.graphics.Color;
import android.graphics.PointF;
import com.airbnb.lottie.parser.moshi.HISPj7KHQ7;
import com.airbnb.lottie.parser.moshi.JsonReader$Token;
import java.util.ArrayList;
import oOOO0O0O.o00oo.C3214HISPj7KHQ7;

/* renamed from: oOOO0O0O.o0O0o.OooO0oo  reason: case insensitive filesystem */
public abstract class C3444OooO0oo {
    private static final C3214HISPj7KHQ7 POINT_NAMES = C3214HISPj7KHQ7.HISPj7KHQ7("x", "y");

    public static float DxDJysLV5r(HISPj7KHQ7 hISPj7KHQ7) {
        JsonReader$Token OooOoOO = hISPj7KHQ7.OooOoOO();
        int i = C3443OooO0oO.HISPj7KHQ7[OooOoOO.ordinal()];
        if (i == 1) {
            return (float) hISPj7KHQ7.OooOOOo();
        }
        if (i == 2) {
            hISPj7KHQ7.eyd3OXAZgV();
            float OooOOOo = (float) hISPj7KHQ7.OooOOOo();
            while (hISPj7KHQ7.OooO0oo()) {
                hISPj7KHQ7.Oooo0o();
            }
            hISPj7KHQ7.OyIbF7L6XB();
            return OooOOOo;
        }
        throw new IllegalArgumentException("Unknown value for token of type " + OooOoOO);
    }

    public static int HISPj7KHQ7(HISPj7KHQ7 hISPj7KHQ7) {
        hISPj7KHQ7.eyd3OXAZgV();
        int OooOOOo = (int) (hISPj7KHQ7.OooOOOo() * 255.0d);
        int OooOOOo2 = (int) (hISPj7KHQ7.OooOOOo() * 255.0d);
        int OooOOOo3 = (int) (hISPj7KHQ7.OooOOOo() * 255.0d);
        while (hISPj7KHQ7.OooO0oo()) {
            hISPj7KHQ7.Oooo0o();
        }
        hISPj7KHQ7.OyIbF7L6XB();
        return Color.argb(255, OooOOOo, OooOOOo2, OooOOOo3);
    }

    public static PointF Wja3o2vx62(HISPj7KHQ7 hISPj7KHQ7, float f) {
        int i = C3443OooO0oO.HISPj7KHQ7[hISPj7KHQ7.OooOoOO().ordinal()];
        if (i == 1) {
            float OooOOOo = (float) hISPj7KHQ7.OooOOOo();
            float OooOOOo2 = (float) hISPj7KHQ7.OooOOOo();
            while (hISPj7KHQ7.OooO0oo()) {
                hISPj7KHQ7.Oooo0o();
            }
            return new PointF(OooOOOo * f, OooOOOo2 * f);
        } else if (i == 2) {
            hISPj7KHQ7.eyd3OXAZgV();
            float OooOOOo3 = (float) hISPj7KHQ7.OooOOOo();
            float OooOOOo4 = (float) hISPj7KHQ7.OooOOOo();
            while (hISPj7KHQ7.OooOoOO() != JsonReader$Token.END_ARRAY) {
                hISPj7KHQ7.Oooo0o();
            }
            hISPj7KHQ7.OyIbF7L6XB();
            return new PointF(OooOOOo3 * f, OooOOOo4 * f);
        } else if (i == 3) {
            hISPj7KHQ7.DxDJysLV5r();
            float f2 = 0.0f;
            float f3 = 0.0f;
            while (hISPj7KHQ7.OooO0oo()) {
                int Oooo00O = hISPj7KHQ7.Oooo00O(POINT_NAMES);
                if (Oooo00O == 0) {
                    f2 = DxDJysLV5r(hISPj7KHQ7);
                } else if (Oooo00O != 1) {
                    hISPj7KHQ7.Oooo0o0();
                    hISPj7KHQ7.Oooo0o();
                } else {
                    f3 = DxDJysLV5r(hISPj7KHQ7);
                }
            }
            hISPj7KHQ7.OooO0O0();
            return new PointF(f2 * f, f3 * f);
        } else {
            throw new IllegalArgumentException("Unknown point starts with " + hISPj7KHQ7.OooOoOO());
        }
    }

    public static ArrayList eyd3OXAZgV(HISPj7KHQ7 hISPj7KHQ7, float f) {
        ArrayList arrayList = new ArrayList();
        hISPj7KHQ7.eyd3OXAZgV();
        while (hISPj7KHQ7.OooOoOO() == JsonReader$Token.BEGIN_ARRAY) {
            hISPj7KHQ7.eyd3OXAZgV();
            arrayList.add(Wja3o2vx62(hISPj7KHQ7, f));
            hISPj7KHQ7.OyIbF7L6XB();
        }
        hISPj7KHQ7.OyIbF7L6XB();
        return arrayList;
    }
}
