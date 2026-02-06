package oOOO0O0O.oO00OooO;

import com.ironsource.d9;
import java.util.Arrays;
import oOOO0O0O.oOOoOOO0.C9557HISPj7KHQ7;
import oOOO0O0O.oOOoOOO0.C9561OooO0OO;
import oOOO0O0O.oOOoOOO0.C9572R7N8DF4OVS;
import oOOO0O0O.oOOoOOO0.C9574Wja3o2vx62;

/* renamed from: oOOO0O0O.oO00OooO.cWbN6pumKk  reason: case insensitive filesystem */
public final class C7397cWbN6pumKk implements C7398eyd3OXAZgV {
    private static final float POINTS_PER_INCH = 72.0f;
    private static final float POINTS_PER_MM = 2.8346457f;
    private final C9557HISPj7KHQ7 rectArray;

    static {
        new C7397cWbN6pumKk(612.0f, 792.0f);
        new C7397cWbN6pumKk(612.0f, 1008.0f);
        new C7397cWbN6pumKk(2383.937f, 3370.3938f);
        new C7397cWbN6pumKk(1683.7795f, 2383.937f);
        new C7397cWbN6pumKk(1190.5513f, 1683.7795f);
        new C7397cWbN6pumKk(841.8898f, 1190.5513f);
        new C7397cWbN6pumKk(595.27563f, 841.8898f);
        new C7397cWbN6pumKk(419.52756f, 595.27563f);
        new C7397cWbN6pumKk(297.63782f, 419.52756f);
    }

    public C7397cWbN6pumKk(float f, float f2) {
        C9557HISPj7KHQ7 hISPj7KHQ7 = new C9557HISPj7KHQ7();
        this.rectArray = hISPj7KHQ7;
        hISPj7KHQ7.OooOoOO(new C9572R7N8DF4OVS(0.0f));
        hISPj7KHQ7.OooOoOO(new C9572R7N8DF4OVS(0.0f));
        hISPj7KHQ7.OooOoOO(new C9572R7N8DF4OVS(f + 0.0f));
        hISPj7KHQ7.OooOoOO(new C9572R7N8DF4OVS(0.0f + f2));
    }

    public final C9574Wja3o2vx62 DxDJysLV5r() {
        return this.rectArray;
    }

    public final String toString() {
        return d9.i.d + ((C9561OooO0OO) this.rectArray.Oooo0o0(0)).OooOOOo() + "," + ((C9561OooO0OO) this.rectArray.Oooo0o0(1)).OooOOOo() + "," + ((C9561OooO0OO) this.rectArray.Oooo0o0(2)).OooOOOo() + "," + ((C9561OooO0OO) this.rectArray.Oooo0o0(3)).OooOOOo() + d9.i.e;
    }

    public C7397cWbN6pumKk(C9557HISPj7KHQ7 hISPj7KHQ7) {
        float[] copyOf = Arrays.copyOf(hISPj7KHQ7.o00000o0(), 4);
        C9557HISPj7KHQ7 hISPj7KHQ72 = new C9557HISPj7KHQ7();
        this.rectArray = hISPj7KHQ72;
        hISPj7KHQ72.OooOoOO(new C9572R7N8DF4OVS(Math.min(copyOf[0], copyOf[2])));
        hISPj7KHQ72.OooOoOO(new C9572R7N8DF4OVS(Math.min(copyOf[1], copyOf[3])));
        hISPj7KHQ72.OooOoOO(new C9572R7N8DF4OVS(Math.max(copyOf[0], copyOf[2])));
        hISPj7KHQ72.OooOoOO(new C9572R7N8DF4OVS(Math.max(copyOf[1], copyOf[3])));
    }
}
