package oOOO0O0O.o00oo0o0;

import com.airbnb.lottie.Wja3o2vx62;
import com.airbnb.lottie.model.content.ShapeTrimPath$Type;
import oOOO0O0O.o00oOoo0.C3203cWbN6pumKk;
import oOOO0O0O.o00oo00O.C3245DxDJysLV5r;
import oOOO0O0O.o00oo00O.OooOOO;
import oOOO0O0O.o00oo0Oo.C3276Wja3o2vx62;
import oOOO0O0O.o00oo0o.C3292eyd3OXAZgV;

public final class OooO implements C3304eyd3OXAZgV {
    private final C3276Wja3o2vx62 end;
    private final boolean hidden;
    private final String name;
    private final C3276Wja3o2vx62 offset;
    private final C3276Wja3o2vx62 start;
    private final ShapeTrimPath$Type type;

    public OooO(String str, ShapeTrimPath$Type shapeTrimPath$Type, C3276Wja3o2vx62 wja3o2vx62, C3276Wja3o2vx62 wja3o2vx622, C3276Wja3o2vx62 wja3o2vx623, boolean z) {
        this.name = str;
        this.type = shapeTrimPath$Type;
        this.start = wja3o2vx62;
        this.end = wja3o2vx622;
        this.offset = wja3o2vx623;
        this.hidden = z;
    }

    public final C3276Wja3o2vx62 BsUTWEAMAI() {
        return this.start;
    }

    public final C3276Wja3o2vx62 DxDJysLV5r() {
        return this.offset;
    }

    public final C3245DxDJysLV5r HISPj7KHQ7(Wja3o2vx62 wja3o2vx62, C3203cWbN6pumKk cwbn6pumkk, C3292eyd3OXAZgV eyd3oxazgv) {
        return new OooOOO(eyd3oxazgv, this);
    }

    public final ShapeTrimPath$Type R7N8DF4OVS() {
        return this.type;
    }

    public final C3276Wja3o2vx62 Wja3o2vx62() {
        return this.end;
    }

    public final boolean cWbN6pumKk() {
        return this.hidden;
    }

    public final String eyd3OXAZgV() {
        return this.name;
    }

    public final String toString() {
        return "Trim Path: {start: " + this.start + ", end: " + this.end + ", offset: " + this.offset + "}";
    }
}
