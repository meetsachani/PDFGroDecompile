package oOOO0O0O.o00oo0o0;

import com.airbnb.lottie.Wja3o2vx62;
import com.airbnb.lottie.model.content.ShapeStroke$LineCapType;
import com.airbnb.lottie.model.content.ShapeStroke$LineJoinType;
import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.o00oOoo0.C3203cWbN6pumKk;
import oOOO0O0O.o00oo00O.C3245DxDJysLV5r;
import oOOO0O0O.o00oo00O.OooOOO0;
import oOOO0O0O.o00oo0Oo.C3267DxDJysLV5r;
import oOOO0O0O.o00oo0Oo.C3268HISPj7KHQ7;
import oOOO0O0O.o00oo0Oo.C3276Wja3o2vx62;
import oOOO0O0O.o00oo0o.C3292eyd3OXAZgV;

/* renamed from: oOOO0O0O.o00oo0o0.OooO0oo  reason: case insensitive filesystem */
public final class C3299OooO0oo implements C3304eyd3OXAZgV {
    private final ShapeStroke$LineCapType capType;
    private final C3268HISPj7KHQ7 color;
    private final boolean hidden;
    private final ShapeStroke$LineJoinType joinType;
    private final List<C3276Wja3o2vx62> lineDashPattern;
    private final float miterLimit;
    private final String name;
    private final C3276Wja3o2vx62 offset;
    private final C3267DxDJysLV5r opacity;
    private final C3276Wja3o2vx62 width;

    public C3299OooO0oo(String str, C3276Wja3o2vx62 wja3o2vx62, ArrayList arrayList, C3268HISPj7KHQ7 hISPj7KHQ7, C3267DxDJysLV5r dxDJysLV5r, C3276Wja3o2vx62 wja3o2vx622, ShapeStroke$LineCapType shapeStroke$LineCapType, ShapeStroke$LineJoinType shapeStroke$LineJoinType, float f, boolean z) {
        this.name = str;
        this.offset = wja3o2vx62;
        this.lineDashPattern = arrayList;
        this.color = hISPj7KHQ7;
        this.opacity = dxDJysLV5r;
        this.width = wja3o2vx622;
        this.capType = shapeStroke$LineCapType;
        this.joinType = shapeStroke$LineJoinType;
        this.miterLimit = f;
        this.hidden = z;
    }

    public final ShapeStroke$LineJoinType BsUTWEAMAI() {
        return this.joinType;
    }

    public final C3276Wja3o2vx62 DxDJysLV5r() {
        return this.offset;
    }

    public final C3245DxDJysLV5r HISPj7KHQ7(Wja3o2vx62 wja3o2vx62, C3203cWbN6pumKk cwbn6pumkk, C3292eyd3OXAZgV eyd3oxazgv) {
        return new OooOOO0(wja3o2vx62, eyd3oxazgv, this);
    }

    public final C3276Wja3o2vx62 OooO00o() {
        return this.width;
    }

    public final boolean OooO0O0() {
        return this.hidden;
    }

    public final C3267DxDJysLV5r OyIbF7L6XB() {
        return this.opacity;
    }

    public final List R7N8DF4OVS() {
        return this.lineDashPattern;
    }

    public final String SJowARcXwM() {
        return this.name;
    }

    public final ShapeStroke$LineCapType Wja3o2vx62() {
        return this.capType;
    }

    public final float cWbN6pumKk() {
        return this.miterLimit;
    }

    public final C3268HISPj7KHQ7 eyd3OXAZgV() {
        return this.color;
    }
}
