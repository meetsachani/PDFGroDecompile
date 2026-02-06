package androidx.compose.ui.graphics;

import androidx.compose.ui.layout.BsUTWEAMAI;
import kotlin.Unit;
import kotlin.collections.HISPj7KHQ7;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00000Oo.C1109Oooo00O;
import oOOO0O0O.o00000Oo.C1113Oooo0o;
import oOOO0O0O.o00000Oo.C1120OoooO0O;
import oOOO0O0O.o00000Oo.OooOO0O;
import oOOO0O0O.o00000Oo.OooOOOO;
import oOOO0O0O.o0000OO.C1178OooOO0o;
import oOOO0O0O.o0000OO.C1179OooOOOo;
import oOOO0O0O.o0000OO.C1186OooOoO;
import oOOO0O0O.o0000OO.OooOOO;
import oOOO0O0O.o0000Oo0.C1239Oooo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class Wja3o2vx62 extends C1239Oooo implements BsUTWEAMAI {
    /* access modifiers changed from: private */
    public final float alpha;
    /* access modifiers changed from: private */
    public final long ambientShadowColor;
    /* access modifiers changed from: private */
    public final float cameraDistance;
    /* access modifiers changed from: private */
    public final boolean clip;
    /* access modifiers changed from: private */
    public final Function1<OooOOOO, Unit> layerBlock = new SimpleGraphicsLayerModifier$layerBlock$1(this);
    /* access modifiers changed from: private */
    public final C1109Oooo00O renderEffect;
    /* access modifiers changed from: private */
    public final float rotationX;
    /* access modifiers changed from: private */
    public final float rotationY;
    /* access modifiers changed from: private */
    public final float rotationZ;
    /* access modifiers changed from: private */
    public final float scaleX;
    /* access modifiers changed from: private */
    public final float scaleY;
    /* access modifiers changed from: private */
    public final float shadowElevation;
    /* access modifiers changed from: private */
    public final C1113Oooo0o shape;
    /* access modifiers changed from: private */
    public final long spotShadowColor;
    /* access modifiers changed from: private */
    public final long transformOrigin;
    /* access modifiers changed from: private */
    public final float translationX;
    /* access modifiers changed from: private */
    public final float translationY;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public Wja3o2vx62(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, long j, C1113Oooo0o oooo0o, boolean z, C1109Oooo00O oooo00O, long j2, long j3, Function1 function1) {
        super(function1);
        this.scaleX = f;
        this.scaleY = f2;
        this.alpha = f3;
        this.translationX = f4;
        this.translationY = f5;
        this.shadowElevation = f6;
        this.rotationX = f7;
        this.rotationY = f8;
        this.rotationZ = f9;
        this.cameraDistance = f10;
        this.transformOrigin = j;
        this.shape = oooo0o;
        this.clip = z;
        this.renderEffect = oooo00O;
        this.ambientShadowColor = j2;
        this.spotShadowColor = j3;
    }

    public final OooOOO HISPj7KHQ7(C1179OooOOOo oooOOOo, C1178OooOO0o oooOO0o, long j) {
        C8255OooO0o0.OooOOO0(oooOOOo, "$this$measure");
        C8255OooO0o0.OooOOO0(oooOO0o, "measurable");
        C1186OooOoO cWbN6pumKk = oooOO0o.cWbN6pumKk(j);
        return oooOOOo.OooOooo(cWbN6pumKk.OooOoOO(), cWbN6pumKk.OooO0oO(), HISPj7KHQ7.BsUTWEAMAI(), new SimpleGraphicsLayerModifier$measure$1(cWbN6pumKk, this));
    }

    public final boolean equals(Object obj) {
        Wja3o2vx62 wja3o2vx62 = obj instanceof Wja3o2vx62 ? (Wja3o2vx62) obj : null;
        if (wja3o2vx62 == null || this.scaleX != wja3o2vx62.scaleX || this.scaleY != wja3o2vx62.scaleY || this.alpha != wja3o2vx62.alpha || this.translationX != wja3o2vx62.translationX || this.translationY != wja3o2vx62.translationY || this.shadowElevation != wja3o2vx62.shadowElevation || this.rotationX != wja3o2vx62.rotationX || this.rotationY != wja3o2vx62.rotationY || this.rotationZ != wja3o2vx62.rotationZ || this.cameraDistance != wja3o2vx62.cameraDistance) {
            return false;
        }
        long j = this.transformOrigin;
        long j2 = wja3o2vx62.transformOrigin;
        int i = C1120OoooO0O.HISPj7KHQ7;
        return j == j2 && C8255OooO0o0.OooO0o(this.shape, wja3o2vx62.shape) && this.clip == wja3o2vx62.clip && C8255OooO0o0.OooO0o(this.renderEffect, wja3o2vx62.renderEffect) && OooOO0O.OooO00o(this.ambientShadowColor, wja3o2vx62.ambientShadowColor) && OooOO0O.OooO00o(this.spotShadowColor, wja3o2vx62.spotShadowColor);
    }

    public final int hashCode() {
        int HISPj7KHQ7 = C0810OooO0o.HISPj7KHQ7(this.cameraDistance, C0810OooO0o.HISPj7KHQ7(this.rotationZ, C0810OooO0o.HISPj7KHQ7(this.rotationY, C0810OooO0o.HISPj7KHQ7(this.rotationX, C0810OooO0o.HISPj7KHQ7(this.shadowElevation, C0810OooO0o.HISPj7KHQ7(this.translationY, C0810OooO0o.HISPj7KHQ7(this.translationX, C0810OooO0o.HISPj7KHQ7(this.alpha, C0810OooO0o.HISPj7KHQ7(this.scaleY, Float.hashCode(this.scaleX) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31);
        long j = this.transformOrigin;
        int i = C1120OoooO0O.HISPj7KHQ7;
        int R7N8DF4OVS = C0810OooO0o.R7N8DF4OVS((this.shape.hashCode() + C0810OooO0o.DxDJysLV5r(HISPj7KHQ7, 31, j)) * 31, 31, this.clip);
        C1109Oooo00O oooo00O = this.renderEffect;
        int hashCode = oooo00O != null ? oooo00O.hashCode() : 0;
        long j2 = this.ambientShadowColor;
        int i2 = OooOO0O.HISPj7KHQ7;
        return Long.hashCode(this.spotShadowColor) + C0810OooO0o.DxDJysLV5r((R7N8DF4OVS + hashCode) * 31, 31, j2);
    }

    public final String toString() {
        return "SimpleGraphicsLayerModifier(scaleX=" + this.scaleX + ", scaleY=" + this.scaleY + ", alpha = " + this.alpha + ", translationX=" + this.translationX + ", translationY=" + this.translationY + ", shadowElevation=" + this.shadowElevation + ", rotationX=" + this.rotationX + ", rotationY=" + this.rotationY + ", rotationZ=" + this.rotationZ + ", cameraDistance=" + this.cameraDistance + ", transformOrigin=" + C1120OoooO0O.Wja3o2vx62(this.transformOrigin) + ", shape=" + this.shape + ", clip=" + this.clip + ", renderEffect=" + this.renderEffect + ", ambientShadowColor=" + OooOO0O.OooO0oO(this.ambientShadowColor) + ", spotShadowColor=" + OooOO0O.OooO0oO(this.spotShadowColor) + ')';
    }
}
