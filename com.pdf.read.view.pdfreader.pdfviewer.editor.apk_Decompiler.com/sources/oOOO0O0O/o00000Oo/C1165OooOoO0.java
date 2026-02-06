package oOOO0O0O.o00000oo;

import java.util.Iterator;
import java.util.List;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0o.C8271HISPj7KHQ7;

/* renamed from: oOOO0O0O.o00000oo.OooOoO0  reason: case insensitive filesystem */
public final class C1165OooOoO0 extends C1166OooOoOO implements Iterable, C8271HISPj7KHQ7 {
    /* access modifiers changed from: private */
    public final List<C1166OooOoOO> children;
    private final List<C1157OooOOo0> clipPathData;
    private final String name;
    private final float pivotX;
    private final float pivotY;
    private final float rotation;
    private final float scaleX;
    private final float scaleY;
    private final float translationX;
    private final float translationY;

    public C1165OooOoO0(String str, float f, float f2, float f3, float f4, float f5, float f6, float f7, List list, List list2) {
        C8255OooO0o0.OooOOO0(str, "name");
        C8255OooO0o0.OooOOO0(list, "clipPathData");
        C8255OooO0o0.OooOOO0(list2, "children");
        this.name = str;
        this.rotation = f;
        this.pivotX = f2;
        this.pivotY = f3;
        this.scaleX = f4;
        this.scaleY = f5;
        this.translationX = f6;
        this.translationY = f7;
        this.clipPathData = list;
        this.children = list2;
    }

    public final String BsUTWEAMAI() {
        return this.name;
    }

    public final List DxDJysLV5r() {
        return this.clipPathData;
    }

    public final float OooO00o() {
        return this.scaleX;
    }

    public final float OooO0O0() {
        return this.scaleY;
    }

    public final float OooO0OO() {
        return this.translationX;
    }

    public final float OooO0Oo() {
        return this.translationY;
    }

    public final float R7N8DF4OVS() {
        return this.pivotX;
    }

    public final float SJowARcXwM() {
        return this.rotation;
    }

    public final float cWbN6pumKk() {
        return this.pivotY;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof C1165OooOoO0)) {
            C1165OooOoO0 oooOoO0 = (C1165OooOoO0) obj;
            return C8255OooO0o0.OooO0o(this.name, oooOoO0.name) && this.rotation == oooOoO0.rotation && this.pivotX == oooOoO0.pivotX && this.pivotY == oooOoO0.pivotY && this.scaleX == oooOoO0.scaleX && this.scaleY == oooOoO0.scaleY && this.translationX == oooOoO0.translationX && this.translationY == oooOoO0.translationY && C8255OooO0o0.OooO0o(this.clipPathData, oooOoO0.clipPathData) && C8255OooO0o0.OooO0o(this.children, oooOoO0.children);
        }
        return false;
    }

    public final int hashCode() {
        return this.children.hashCode() + C0810OooO0o.BsUTWEAMAI(C0810OooO0o.HISPj7KHQ7(this.translationY, C0810OooO0o.HISPj7KHQ7(this.translationX, C0810OooO0o.HISPj7KHQ7(this.scaleY, C0810OooO0o.HISPj7KHQ7(this.scaleX, C0810OooO0o.HISPj7KHQ7(this.pivotY, C0810OooO0o.HISPj7KHQ7(this.pivotX, C0810OooO0o.HISPj7KHQ7(this.rotation, this.name.hashCode() * 31, 31), 31), 31), 31), 31), 31), 31), 31, this.clipPathData);
    }

    public final Iterator iterator() {
        return new C1159OooOo(this);
    }
}
