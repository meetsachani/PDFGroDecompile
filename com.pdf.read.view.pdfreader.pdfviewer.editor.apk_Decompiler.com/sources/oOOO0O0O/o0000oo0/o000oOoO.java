package oOOO0O0O.o0000Oo0;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.view.DisplayListCanvas;
import android.view.RenderNode;
import androidx.compose.ui.platform.eyd3OXAZgV;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.o00000Oo.C1091OooO0oO;
import oOOO0O0O.o00000Oo.C1101OooOoO;
import oOOO0O0O.o00000Oo.C1109Oooo00O;
import oOOO0O0O.o00000Oo.C1122Wja3o2vx62;
import oOOO0O0O.o00000Oo.OooO0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class o000oOoO implements C1240Oooo00O {
    private static boolean needToValidateAccess = true;
    private static boolean testFailCreateRenderNode;
    private int bottom;
    private boolean clipToBounds;
    private int left;
    private final eyd3OXAZgV ownerView;
    private C1109Oooo00O renderEffect;
    private final RenderNode renderNode;
    private int right;
    private int top;

    public o000oOoO(eyd3OXAZgV eyd3oxazgv) {
        C8255OooO0o0.OooOOO0(eyd3oxazgv, "ownerView");
        this.ownerView = eyd3oxazgv;
        RenderNode create = RenderNode.create("Compose", eyd3oxazgv);
        C8255OooO0o0.OooOO0o(create, "create(\"Compose\", ownerView)");
        this.renderNode = create;
        if (needToValidateAccess) {
            create.setScaleX(create.getScaleX());
            create.setScaleY(create.getScaleY());
            create.setTranslationX(create.getTranslationX());
            create.setTranslationY(create.getTranslationY());
            create.setElevation(create.getElevation());
            create.setRotation(create.getRotation());
            create.setRotationX(create.getRotationX());
            create.setRotationY(create.getRotationY());
            create.setCameraDistance(create.getCameraDistance());
            create.setPivotX(create.getPivotX());
            create.setPivotY(create.getPivotY());
            create.setClipToOutline(create.getClipToOutline());
            create.setClipToBounds(false);
            create.setAlpha(create.getAlpha());
            create.isValid();
            create.setLeftTopRightBottom(0, 0, 0, 0);
            create.offsetLeftAndRight(0);
            create.offsetTopAndBottom(0);
            C1257OoooOoo ooooOoo = C1257OoooOoo.HISPj7KHQ7;
            ooooOoo.eyd3OXAZgV(create, ooooOoo.HISPj7KHQ7(create));
            ooooOoo.DxDJysLV5r(create, ooooOoo.Wja3o2vx62(create));
            C1256OoooOoO.HISPj7KHQ7.HISPj7KHQ7(create);
            needToValidateAccess = false;
        }
        if (testFailCreateRenderNode) {
            throw new NoClassDefFoundError();
        }
    }

    public final boolean BsUTWEAMAI(int i, int i2, int i3, int i4) {
        this.left = i;
        this.top = i2;
        this.right = i3;
        this.bottom = i4;
        return this.renderNode.setLeftTopRightBottom(i, i2, i3, i4);
    }

    public final void DxDJysLV5r(boolean z) {
        this.clipToBounds = z;
        this.renderNode.setClipToBounds(z);
    }

    public final void HISPj7KHQ7(Canvas canvas) {
        ((DisplayListCanvas) canvas).drawRenderNode(this.renderNode);
    }

    public final void OooO(float f) {
        this.renderNode.setRotationX(f);
    }

    public final boolean OooO00o() {
        return this.renderNode.setHasOverlappingRendering(true);
    }

    public final boolean OooO0O0() {
        return this.clipToBounds;
    }

    public final int OooO0OO() {
        return this.top;
    }

    public final void OooO0Oo(float f) {
        this.renderNode.setScaleX(f);
    }

    public final boolean OooO0o() {
        return this.renderNode.getClipToOutline();
    }

    public final void OooO0o0(C1109Oooo00O oooo00O) {
        this.renderEffect = oooo00O;
    }

    public final float OooO0oO() {
        return this.renderNode.getAlpha();
    }

    public final void OooO0oo(float f) {
        this.renderNode.setCameraDistance(-f);
    }

    public final void OooOO0(Matrix matrix) {
        C8255OooO0o0.OooOOO0(matrix, "matrix");
        this.renderNode.getMatrix(matrix);
    }

    public final void OooOO0O(float f) {
        this.renderNode.setRotationY(f);
    }

    public final void OooOO0o(int i) {
        this.left += i;
        this.right += i;
        this.renderNode.offsetLeftAndRight(i);
    }

    public final void OooOOO(float f) {
        this.renderNode.setRotation(f);
    }

    public final int OooOOO0() {
        return this.bottom;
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
        Canvas start = this.renderNode.start(getWidth(), getHeight());
        C8255OooO0o0.OooOO0o(start, "renderNode.start(width, height)");
        Canvas OooOOO = oooO0oO.HISPj7KHQ7().OooOOO();
        oooO0oO.HISPj7KHQ7().OooOOOO(start);
        C1122Wja3o2vx62 HISPj7KHQ7 = oooO0oO.HISPj7KHQ7();
        if (oooOoO != null) {
            HISPj7KHQ7.OooO0OO();
            OooO0o.OooOO0o(HISPj7KHQ7, oooOoO);
        }
        function1.invoke(HISPj7KHQ7);
        if (oooOoO != null) {
            HISPj7KHQ7.OyIbF7L6XB();
        }
        oooO0oO.HISPj7KHQ7().OooOOOO(OooOOO);
        this.renderNode.end(start);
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
        C1257OoooOoo.HISPj7KHQ7.eyd3OXAZgV(this.renderNode, i);
    }

    public final void OooOo00(float f) {
        this.renderNode.setAlpha(f);
    }

    public final void OooOo0O(float f) {
        this.renderNode.setTranslationX(f);
    }

    public final int OooOo0o() {
        return this.right;
    }

    public final float OooOoO() {
        return this.renderNode.getElevation();
    }

    public final void OooOoO0(int i) {
        C1257OoooOoo.HISPj7KHQ7.DxDJysLV5r(this.renderNode, i);
    }

    public final boolean OyIbF7L6XB() {
        return this.renderNode.isValid();
    }

    public final void R7N8DF4OVS() {
        C1256OoooOoO.HISPj7KHQ7.HISPj7KHQ7(this.renderNode);
    }

    public final void SJowARcXwM(int i) {
        this.top += i;
        this.bottom += i;
        this.renderNode.offsetTopAndBottom(i);
    }

    public final int Wja3o2vx62() {
        return this.left;
    }

    public final void cWbN6pumKk(float f) {
        this.renderNode.setElevation(f);
    }

    public final void eyd3OXAZgV(float f) {
        this.renderNode.setTranslationY(f);
    }

    public final int getHeight() {
        return this.bottom - this.top;
    }

    public final int getWidth() {
        return this.right - this.left;
    }
}
