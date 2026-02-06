package oOOO0O0O.o00oo0o0;

import android.graphics.Path;
import com.airbnb.lottie.Wja3o2vx62;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o00oOoo0.C3203cWbN6pumKk;
import oOOO0O0O.o00oo00O.C3245DxDJysLV5r;
import oOOO0O0O.o00oo00O.SJowARcXwM;
import oOOO0O0O.o00oo0Oo.C3267DxDJysLV5r;
import oOOO0O0O.o00oo0Oo.C3268HISPj7KHQ7;
import oOOO0O0O.o00oo0o.C3292eyd3OXAZgV;

/* renamed from: oOOO0O0O.o00oo0o0.OooO0o0  reason: case insensitive filesystem */
public final class C3297OooO0o0 implements C3304eyd3OXAZgV {
    private final C3268HISPj7KHQ7 color;
    private final boolean fillEnabled;
    private final Path.FillType fillType;
    private final boolean hidden;
    private final String name;
    private final C3267DxDJysLV5r opacity;

    public C3297OooO0o0(String str, boolean z, Path.FillType fillType2, C3268HISPj7KHQ7 hISPj7KHQ7, C3267DxDJysLV5r dxDJysLV5r, boolean z2) {
        this.name = str;
        this.fillEnabled = z;
        this.fillType = fillType2;
        this.color = hISPj7KHQ7;
        this.opacity = dxDJysLV5r;
        this.hidden = z2;
    }

    public final C3267DxDJysLV5r BsUTWEAMAI() {
        return this.opacity;
    }

    public final String DxDJysLV5r() {
        return this.name;
    }

    public final C3245DxDJysLV5r HISPj7KHQ7(Wja3o2vx62 wja3o2vx62, C3203cWbN6pumKk cwbn6pumkk, C3292eyd3OXAZgV eyd3oxazgv) {
        return new SJowARcXwM(wja3o2vx62, eyd3oxazgv, this);
    }

    public final boolean R7N8DF4OVS() {
        return this.hidden;
    }

    public final C3268HISPj7KHQ7 Wja3o2vx62() {
        return this.color;
    }

    public final Path.FillType eyd3OXAZgV() {
        return this.fillType;
    }

    public final String toString() {
        return C2371HISPj7KHQ7.OooO0oo(new StringBuilder("ShapeFill{color=, fillEnabled="), this.fillEnabled, '}');
    }
}
