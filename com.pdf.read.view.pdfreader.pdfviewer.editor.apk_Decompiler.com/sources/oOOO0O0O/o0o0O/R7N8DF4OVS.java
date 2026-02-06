package oOOO0O0O.o0O0o;

import android.graphics.Color;
import android.graphics.PointF;
import com.airbnb.lottie.parser.moshi.HISPj7KHQ7;
import com.airbnb.lottie.parser.moshi.JsonReader$Token;
import oOOO0O0O.o00ooO0.C3311DxDJysLV5r;

public final class R7N8DF4OVS implements C3453OooOoO0 {
    public static final R7N8DF4OVS BsUTWEAMAI = new R7N8DF4OVS(3);
    public static final R7N8DF4OVS DxDJysLV5r = new R7N8DF4OVS(2);
    public static final R7N8DF4OVS R7N8DF4OVS = new R7N8DF4OVS(4);
    public static final R7N8DF4OVS Wja3o2vx62 = new R7N8DF4OVS(0);
    public static final R7N8DF4OVS cWbN6pumKk = new R7N8DF4OVS(5);
    public static final R7N8DF4OVS eyd3OXAZgV = new R7N8DF4OVS(1);
    public final /* synthetic */ int HISPj7KHQ7;

    public /* synthetic */ R7N8DF4OVS(int i) {
        this.HISPj7KHQ7 = i;
    }

    public final Object HISPj7KHQ7(HISPj7KHQ7 hISPj7KHQ7, float f) {
        switch (this.HISPj7KHQ7) {
            case 0:
                boolean z = hISPj7KHQ7.OooOoOO() == JsonReader$Token.BEGIN_ARRAY;
                if (z) {
                    hISPj7KHQ7.eyd3OXAZgV();
                }
                double OooOOOo = hISPj7KHQ7.OooOOOo();
                double OooOOOo2 = hISPj7KHQ7.OooOOOo();
                double OooOOOo3 = hISPj7KHQ7.OooOOOo();
                double OooOOOo4 = hISPj7KHQ7.OooOoOO() == JsonReader$Token.NUMBER ? hISPj7KHQ7.OooOOOo() : 1.0d;
                if (z) {
                    hISPj7KHQ7.OyIbF7L6XB();
                }
                if (OooOOOo <= 1.0d && OooOOOo2 <= 1.0d && OooOOOo3 <= 1.0d) {
                    OooOOOo *= 255.0d;
                    OooOOOo2 *= 255.0d;
                    OooOOOo3 *= 255.0d;
                    if (OooOOOo4 <= 1.0d) {
                        OooOOOo4 *= 255.0d;
                    }
                }
                return Integer.valueOf(Color.argb((int) OooOOOo4, (int) OooOOOo, (int) OooOOOo2, (int) OooOOOo3));
            case 1:
                return Float.valueOf(C3444OooO0oo.DxDJysLV5r(hISPj7KHQ7) * f);
            case 2:
                return Integer.valueOf(Math.round(C3444OooO0oo.DxDJysLV5r(hISPj7KHQ7) * f));
            case 3:
                return C3444OooO0oo.Wja3o2vx62(hISPj7KHQ7, f);
            case 4:
                JsonReader$Token OooOoOO = hISPj7KHQ7.OooOoOO();
                if (OooOoOO == JsonReader$Token.BEGIN_ARRAY) {
                    return C3444OooO0oo.Wja3o2vx62(hISPj7KHQ7, f);
                }
                if (OooOoOO == JsonReader$Token.BEGIN_OBJECT) {
                    return C3444OooO0oo.Wja3o2vx62(hISPj7KHQ7, f);
                }
                if (OooOoOO == JsonReader$Token.NUMBER) {
                    PointF pointF = new PointF(((float) hISPj7KHQ7.OooOOOo()) * f, ((float) hISPj7KHQ7.OooOOOo()) * f);
                    while (hISPj7KHQ7.OooO0oo()) {
                        hISPj7KHQ7.Oooo0o();
                    }
                    return pointF;
                }
                throw new IllegalArgumentException("Cannot convert json to point. Next token is " + OooOoOO);
            default:
                boolean z2 = hISPj7KHQ7.OooOoOO() == JsonReader$Token.BEGIN_ARRAY;
                if (z2) {
                    hISPj7KHQ7.eyd3OXAZgV();
                }
                float OooOOOo5 = (float) hISPj7KHQ7.OooOOOo();
                float OooOOOo6 = (float) hISPj7KHQ7.OooOOOo();
                while (hISPj7KHQ7.OooO0oo()) {
                    hISPj7KHQ7.Oooo0o();
                }
                if (z2) {
                    hISPj7KHQ7.OyIbF7L6XB();
                }
                return new C3311DxDJysLV5r((OooOOOo5 / 100.0f) * f, (OooOOOo6 / 100.0f) * f);
        }
    }
}
