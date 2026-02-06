package oOOO0O0O.o0000Oo0;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.RecordingCanvas;
import android.graphics.RenderNode;
import android.os.Build;
import androidx.compose.ui.platform.eyd3OXAZgV;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.o00000Oo.C1091OooO0oO;
import oOOO0O0O.o00000Oo.C1101OooOoO;
import oOOO0O0O.o00000Oo.C1109Oooo00O;
import oOOO0O0O.o00000Oo.C1122Wja3o2vx62;
import oOOO0O0O.o00000Oo.OooOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0000Oo0.OoooOOo  reason: case insensitive filesystem */
public final class C1254OoooOOo implements C1240Oooo00O {
    private C1109Oooo00O internalRenderEffect;
    private final eyd3OXAZgV ownerView;
    private final RenderNode renderNode = C1253OoooOOO.R7N8DF4OVS();

    public C1254OoooOOo(eyd3OXAZgV eyd3oxazgv) {
        C8255OooO0o0.OooOOO0(eyd3oxazgv, "ownerView");
        this.ownerView = eyd3oxazgv;
    }

    public final boolean BsUTWEAMAI(int i, int i2, int i3, int i4) {
        return this.renderNode.setPosition(i, i2, i3, i4);
    }

    public final void DxDJysLV5r(boolean z) {
        this.renderNode.setClipToBounds(z);
    }

    public final void HISPj7KHQ7(Canvas canvas) {
        canvas.drawRenderNode(this.renderNode);
    }

    public final void OooO(float f) {
        this.renderNode.setRotationX(f);
    }

    public final boolean OooO00o() {
        return this.renderNode.setHasOverlappingRendering(true);
    }

    public final boolean OooO0O0() {
        return this.renderNode.getClipToBounds();
    }

    public final int OooO0OO() {
        return this.renderNode.getTop();
    }

    public final void OooO0Oo(float f) {
        this.renderNode.setScaleX(f);
    }

    public final boolean OooO0o() {
        return this.renderNode.getClipToOutline();
    }

    public final void OooO0o0(C1109Oooo00O oooo00O) {
        this.internalRenderEffect = oooo00O;
        if (Build.VERSION.SDK_INT >= 31) {
            C1255OoooOo0.HISPj7KHQ7.HISPj7KHQ7(this.renderNode, oooo00O);
        }
    }

    public final float OooO0oO() {
        return this.renderNode.getAlpha();
    }

    public final void OooO0oo(float f) {
        this.renderNode.setCameraDistance(f);
    }

    public final void OooOO0(Matrix matrix) {
        C8255OooO0o0.OooOOO0(matrix, "matrix");
        this.renderNode.getMatrix(matrix);
    }

    public final void OooOO0O(float f) {
        this.renderNode.setRotationY(f);
    }

    public final void OooOO0o(int i) {
        this.renderNode.offsetLeftAndRight(i);
    }

    public final void OooOOO(float f) {
        this.renderNode.setRotationZ(f);
    }

    public final int OooOOO0() {
        return this.renderNode.getBottom();
    }

    public final void OooOOOO(float f) {
        this.renderNode.setPivotX(f);
    }

    public final void OooOOOo(float f) {
        this.renderNode.setPivotY(f);
    }

    public final void OooOOo(C1091OooO0oO oooO0oO, C1101OooOoO oooOoO, Function1 function1) {
        C8255OooO0o0.OooOOO0(oooO0oO, "canvasHolder");
        C8255OooO0o0.OooOOO0(function1, "drawBlock");
        RecordingCanvas BsUTWEAMAI = this.renderNode.beginRecording();
        C8255OooO0o0.OooOO0o(BsUTWEAMAI, "renderNode.beginRecording()");
        Canvas OooOOO = oooO0oO.HISPj7KHQ7().OooOOO();
        oooO0oO.HISPj7KHQ7().OooOOOO(BsUTWEAMAI);
        C1122Wja3o2vx62 HISPj7KHQ7 = oooO0oO.HISPj7KHQ7();
        if (oooOoO != null) {
            HISPj7KHQ7.OooO0OO();
            HISPj7KHQ7.eyd3OXAZgV(oooOoO, OooOO0.Intersect);
        }
        function1.invoke(HISPj7KHQ7);
        if (oooOoO != null) {
            HISPj7KHQ7.OyIbF7L6XB();
        }
        oooO0oO.HISPj7KHQ7().OooOOOO(OooOOO);
        this.renderNode.endRecording();
    }

    public final void OooOOo0(float f) {
        this.renderNode.setScaleY(f);
    }

    public final void OooOOoo(Outline outline) {
        this.renderNode.setOutline(outline);
    }

    public final void OooOo(boolean z) {
        this.renderNode.setClipToOutline(z);
    }

    public final void OooOo0(int i) {
        this.renderNode.setAmbientShadowColor(i);
    }

    public final void OooOo00(float f) {
        this.renderNode.setAlpha(f);
    }

    public final void OooOo0O(float f) {
        this.renderNode.setTranslationX(f);
    }

    public final int OooOo0o() {
        return this.renderNode.getRight();
    }

    public final float OooOoO() {
        return this.renderNode.getElevation();
    }

    public final void OooOoO0(int i) {
        this.renderNode.setSpotShadowColor(i);
    }

    public final boolean OyIbF7L6XB() {
        return this.renderNode.hasDisplayList();
    }

    public final void R7N8DF4OVS() {
        this.renderNode.discardDisplayList();
    }

    public final void SJowARcXwM(int i) {
        this.renderNode.offsetTopAndBottom(i);
    }

    public final int Wja3o2vx62() {
        return this.renderNode.getLeft();
    }

    public final void cWbN6pumKk(float f) {
        this.renderNode.setElevation(f);
    }

    public final void eyd3OXAZgV(float f) {
        this.renderNode.setTranslationY(f);
    }

    public final int getHeight() {
        return this.renderNode.getHeight();
    }

    public final int getWidth() {
        return this.renderNode.getWidth();
    }
}
