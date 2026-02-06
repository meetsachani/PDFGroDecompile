package oOOO0O0O.o00000oo;

import com.ironsource.mediationsdk.logger.IronSourceError;
import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.o00000Oo.C1089OooO0Oo;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o00000oo.DxDJysLV5r  reason: case insensitive filesystem */
public final class C1138DxDJysLV5r {
    private final boolean autoMirror;
    private final float defaultHeight;
    private final float defaultWidth;
    private boolean isConsumed;
    private final String name;
    private final ArrayList<C1173eyd3OXAZgV> nodes;
    private C1173eyd3OXAZgV root;
    private final int tintBlendMode;
    private final long tintColor;
    private final float viewportHeight;
    private final float viewportWidth;

    public C1138DxDJysLV5r(String str, float f, float f2, float f3, float f4, long j, int i, boolean z) {
        this.name = str;
        this.defaultWidth = f;
        this.defaultHeight = f2;
        this.viewportWidth = f3;
        this.viewportHeight = f4;
        this.tintColor = j;
        this.tintBlendMode = i;
        this.autoMirror = z;
        ArrayList<C1173eyd3OXAZgV> arrayList = new ArrayList<>();
        this.nodes = arrayList;
        C1173eyd3OXAZgV eyd3oxazgv = new C1173eyd3OXAZgV((String) null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, (List) null, IronSourceError.ERROR_RV_SHOW_CALLED_WRONG_STATE);
        this.root = eyd3oxazgv;
        arrayList.add(eyd3oxazgv);
    }

    public static C1165OooOoO0 eyd3OXAZgV(C1173eyd3OXAZgV eyd3oxazgv) {
        return new C1165OooOoO0(eyd3oxazgv.eyd3OXAZgV(), eyd3oxazgv.R7N8DF4OVS(), eyd3oxazgv.DxDJysLV5r(), eyd3oxazgv.BsUTWEAMAI(), eyd3oxazgv.cWbN6pumKk(), eyd3oxazgv.SJowARcXwM(), eyd3oxazgv.OyIbF7L6XB(), eyd3oxazgv.OooO00o(), eyd3oxazgv.Wja3o2vx62(), eyd3oxazgv.HISPj7KHQ7());
    }

    public final void BsUTWEAMAI() {
        R7N8DF4OVS();
        ArrayList<C1173eyd3OXAZgV> arrayList = this.nodes;
        ((C1173eyd3OXAZgV) C2371HISPj7KHQ7.BsUTWEAMAI(1, this.nodes)).HISPj7KHQ7().add(eyd3OXAZgV(arrayList.remove(arrayList.size() - 1)));
    }

    public final C1137BsUTWEAMAI DxDJysLV5r() {
        R7N8DF4OVS();
        while (this.nodes.size() > 1) {
            BsUTWEAMAI();
        }
        C1137BsUTWEAMAI bsUTWEAMAI = new C1137BsUTWEAMAI(this.name, this.defaultWidth, this.defaultHeight, this.viewportWidth, this.viewportHeight, eyd3OXAZgV(this.root), this.tintColor, this.tintBlendMode, this.autoMirror);
        this.isConsumed = true;
        return bsUTWEAMAI;
    }

    public final void HISPj7KHQ7(String str, float f, float f2, float f3, float f4, float f5, float f6, float f7, List list) {
        C8255OooO0o0.OooOOO0(str, "name");
        List list2 = list;
        C8255OooO0o0.OooOOO0(list2, "clipPathData");
        R7N8DF4OVS();
        this.nodes.add(new C1173eyd3OXAZgV(str, f, f2, f3, f4, f5, f6, f7, list2, 512));
    }

    public final void R7N8DF4OVS() {
        if (!(!this.isConsumed)) {
            throw new IllegalStateException("ImageVector.Builder is single use, create a new instance to create a new ImageVector".toString());
        }
    }

    public final void Wja3o2vx62(float f, float f2, float f3, float f4, float f5, float f6, float f7, int i, int i2, int i3, String str, List list, C1089OooO0Oo oooO0Oo, C1089OooO0Oo oooO0Oo2) {
        C8255OooO0o0.OooOOO0(list, "pathData");
        C8255OooO0o0.OooOOO0(str, "name");
        R7N8DF4OVS();
        C1167OooOoo0 oooOoo0 = r1;
        List HISPj7KHQ7 = ((C1173eyd3OXAZgV) C2371HISPj7KHQ7.BsUTWEAMAI(1, this.nodes)).HISPj7KHQ7();
        C1167OooOoo0 oooOoo02 = new C1167OooOoo0(f, f2, f3, f4, f5, f6, f7, i, i2, i3, str, list, oooO0Oo, oooO0Oo2);
        HISPj7KHQ7.add(oooOoo0);
    }
}
