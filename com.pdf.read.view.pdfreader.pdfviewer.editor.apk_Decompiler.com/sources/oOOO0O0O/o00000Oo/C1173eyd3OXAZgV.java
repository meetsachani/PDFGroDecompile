package oOOO0O0O.o00000oo;

import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o00000oo.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C1173eyd3OXAZgV {
    private List<C1166OooOoOO> children;
    private List<? extends C1157OooOOo0> clipPathData;
    private String name;
    private float pivotX;
    private float pivotY;
    private float rotate;
    private float scaleX;
    private float scaleY;
    private float translationX;
    private float translationY;

    public C1173eyd3OXAZgV(String str, float f, float f2, float f3, float f4, float f5, float f6, float f7, List<? extends C1157OooOOo0> list, int i) {
        str = (i & 1) != 0 ? "" : str;
        f = (i & 2) != 0 ? 0.0f : f;
        f2 = (i & 4) != 0 ? 0.0f : f2;
        f3 = (i & 8) != 0 ? 0.0f : f3;
        f4 = (i & 16) != 0 ? 1.0f : f4;
        f5 = (i & 32) != 0 ? 1.0f : f5;
        f6 = (i & 64) != 0 ? 0.0f : f6;
        f7 = (i & 128) != 0 ? 0.0f : f7;
        list = (i & 256) != 0 ? C1164OooOoO.BsUTWEAMAI() : list;
        ArrayList arrayList = new ArrayList();
        C8255OooO0o0.OooOOO0(str, "name");
        C8255OooO0o0.OooOOO0(list, "clipPathData");
        this.name = str;
        this.rotate = f;
        this.pivotX = f2;
        this.pivotY = f3;
        this.scaleX = f4;
        this.scaleY = f5;
        this.translationX = f6;
        this.translationY = f7;
        this.clipPathData = list;
        this.children = arrayList;
    }

    public final float BsUTWEAMAI() {
        return this.pivotY;
    }

    public final float DxDJysLV5r() {
        return this.pivotX;
    }

    public final List HISPj7KHQ7() {
        return this.children;
    }

    public final float OooO00o() {
        return this.translationY;
    }

    public final float OyIbF7L6XB() {
        return this.translationX;
    }

    public final float R7N8DF4OVS() {
        return this.rotate;
    }

    public final float SJowARcXwM() {
        return this.scaleY;
    }

    public final List Wja3o2vx62() {
        return this.clipPathData;
    }

    public final float cWbN6pumKk() {
        return this.scaleX;
    }

    public final String eyd3OXAZgV() {
        return this.name;
    }
}
