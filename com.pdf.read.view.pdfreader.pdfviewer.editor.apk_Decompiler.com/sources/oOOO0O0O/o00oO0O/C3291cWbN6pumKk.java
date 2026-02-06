package oOOO0O0O.o00oo0o;

import com.airbnb.lottie.model.content.LBlendMode;
import com.airbnb.lottie.model.layer.Layer$LayerType;
import com.airbnb.lottie.model.layer.Layer$MatteType;
import java.util.List;
import java.util.Locale;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o00oOoo0.C3203cWbN6pumKk;
import oOOO0O0O.o00oo0Oo.C3269OooO00o;
import oOOO0O0O.o00oo0Oo.C3270OooO0O0;
import oOOO0O0O.o00oo0Oo.C3271OooO0OO;
import oOOO0O0O.o00oo0Oo.C3276Wja3o2vx62;
import oOOO0O0O.o00oo0o0.C3295HISPj7KHQ7;
import oOOO0O0O.o00oo0o0.C3303cWbN6pumKk;
import oOOO0O0O.o00oo0o0.C3304eyd3OXAZgV;
import oOOO0O0O.o00ooO0.C3312HISPj7KHQ7;
import oOOO0O0O.o0O0o.OyIbF7L6XB;

/* renamed from: oOOO0O0O.o00oo0o.cWbN6pumKk  reason: case insensitive filesystem */
public final class C3291cWbN6pumKk {
    private final LBlendMode blendMode;
    private final C3295HISPj7KHQ7 blurEffect;
    private final C3203cWbN6pumKk composition;
    private final OyIbF7L6XB dropShadowEffect;
    private final boolean hidden;
    private final List<C3312HISPj7KHQ7> inOutKeyframes;
    private final long layerId;
    private final String layerName;
    private final Layer$LayerType layerType;
    private final List<C3303cWbN6pumKk> masks;
    private final Layer$MatteType matteType;
    private final long parentId;
    private final float preCompHeight;
    private final float preCompWidth;
    private final String refId;
    private final List<C3304eyd3OXAZgV> shapes;
    private final int solidColor;
    private final int solidHeight;
    private final int solidWidth;
    private final float startFrame;
    private final C3269OooO00o text;
    private final C3270OooO0O0 textProperties;
    private final C3276Wja3o2vx62 timeRemapping;
    private final float timeStretch;
    private final C3271OooO0OO transform;

    public C3291cWbN6pumKk(List list, C3203cWbN6pumKk cwbn6pumkk, String str, long j, Layer$LayerType layer$LayerType, long j2, String str2, List list2, C3271OooO0OO oooO0OO, int i, int i2, int i3, float f, float f2, float f3, float f4, C3269OooO00o oooO00o, C3270OooO0O0 oooO0O0, List list3, Layer$MatteType layer$MatteType, C3276Wja3o2vx62 wja3o2vx62, boolean z, C3295HISPj7KHQ7 hISPj7KHQ7, OyIbF7L6XB oyIbF7L6XB, LBlendMode lBlendMode) {
        this.shapes = list;
        this.composition = cwbn6pumkk;
        this.layerName = str;
        this.layerId = j;
        this.layerType = layer$LayerType;
        this.parentId = j2;
        this.refId = str2;
        this.masks = list2;
        this.transform = oooO0OO;
        this.solidWidth = i;
        this.solidHeight = i2;
        this.solidColor = i3;
        this.timeStretch = f;
        this.startFrame = f2;
        this.preCompWidth = f3;
        this.preCompHeight = f4;
        this.text = oooO00o;
        this.textProperties = oooO0O0;
        this.inOutKeyframes = list3;
        this.matteType = layer$MatteType;
        this.timeRemapping = wja3o2vx62;
        this.hidden = z;
        this.blurEffect = hISPj7KHQ7;
        this.dropShadowEffect = oyIbF7L6XB;
        this.blendMode = lBlendMode;
    }

    public final long BsUTWEAMAI() {
        return this.layerId;
    }

    public final OyIbF7L6XB DxDJysLV5r() {
        return this.dropShadowEffect;
    }

    public final LBlendMode HISPj7KHQ7() {
        return this.blendMode;
    }

    public final int OooO() {
        return this.solidWidth;
    }

    public final String OooO00o() {
        return this.layerName;
    }

    public final long OooO0O0() {
        return this.parentId;
    }

    public final float OooO0OO() {
        return this.preCompHeight;
    }

    public final float OooO0Oo() {
        return this.preCompWidth;
    }

    public final List OooO0o() {
        return this.shapes;
    }

    public final String OooO0o0() {
        return this.refId;
    }

    public final int OooO0oO() {
        return this.solidColor;
    }

    public final int OooO0oo() {
        return this.solidHeight;
    }

    public final float OooOO0() {
        return this.startFrame / this.composition.BsUTWEAMAI();
    }

    public final C3269OooO00o OooOO0O() {
        return this.text;
    }

    public final C3270OooO0O0 OooOO0o() {
        return this.textProperties;
    }

    public final float OooOOO() {
        return this.timeStretch;
    }

    public final C3276Wja3o2vx62 OooOOO0() {
        return this.timeRemapping;
    }

    public final C3271OooO0OO OooOOOO() {
        return this.transform;
    }

    public final boolean OooOOOo() {
        return this.hidden;
    }

    public final String OooOOo0(String str) {
        StringBuilder OooOO0O = C2371HISPj7KHQ7.OooOO0O(str);
        OooOO0O.append(this.layerName);
        OooOO0O.append("\n");
        C3291cWbN6pumKk OooOO0O2 = this.composition.OooOO0O(this.parentId);
        if (OooOO0O2 != null) {
            OooOO0O.append("\t\tParents: ");
            OooOO0O.append(OooOO0O2.layerName);
            C3291cWbN6pumKk OooOO0O3 = this.composition.OooOO0O(OooOO0O2.parentId);
            while (OooOO0O3 != null) {
                OooOO0O.append("->");
                OooOO0O.append(OooOO0O3.layerName);
                OooOO0O3 = this.composition.OooOO0O(OooOO0O3.parentId);
            }
            OooOO0O.append(str);
            OooOO0O.append("\n");
        }
        if (!this.masks.isEmpty()) {
            OooOO0O.append(str);
            OooOO0O.append("\tMasks: ");
            OooOO0O.append(this.masks.size());
            OooOO0O.append("\n");
        }
        if (!(this.solidWidth == 0 || this.solidHeight == 0)) {
            OooOO0O.append(str);
            OooOO0O.append("\tBackground: ");
            OooOO0O.append(String.format(Locale.US, "%dx%d %X\n", new Object[]{Integer.valueOf(this.solidWidth), Integer.valueOf(this.solidHeight), Integer.valueOf(this.solidColor)}));
        }
        if (!this.shapes.isEmpty()) {
            OooOO0O.append(str);
            OooOO0O.append("\tShapes:\n");
            for (C3304eyd3OXAZgV next : this.shapes) {
                OooOO0O.append(str);
                OooOO0O.append("\t\t");
                OooOO0O.append(next);
                OooOO0O.append("\n");
            }
        }
        return OooOO0O.toString();
    }

    public final Layer$MatteType OyIbF7L6XB() {
        return this.matteType;
    }

    public final List R7N8DF4OVS() {
        return this.inOutKeyframes;
    }

    public final List SJowARcXwM() {
        return this.masks;
    }

    public final C3295HISPj7KHQ7 Wja3o2vx62() {
        return this.blurEffect;
    }

    public final Layer$LayerType cWbN6pumKk() {
        return this.layerType;
    }

    public final C3203cWbN6pumKk eyd3OXAZgV() {
        return this.composition;
    }

    public final String toString() {
        return OooOOo0("");
    }
}
