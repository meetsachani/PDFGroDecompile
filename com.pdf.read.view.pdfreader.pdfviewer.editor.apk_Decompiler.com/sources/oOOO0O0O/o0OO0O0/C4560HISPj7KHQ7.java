package oOOO0O0O.o0Oo0O0;

import android.graphics.Bitmap;
import android.text.Layout;
import androidx.annotation.Nullable;

/* renamed from: oOOO0O0O.o0Oo0O0.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C4560HISPj7KHQ7 {
    @Nullable
    private Bitmap bitmap;
    private float bitmapHeight;
    private float line;
    private int lineAnchor;
    private int lineType;
    @Nullable
    private Layout.Alignment multiRowAlignment;
    private float position;
    private int positionAnchor;
    private float shearDegrees;
    private float size;
    @Nullable
    private CharSequence text;
    @Nullable
    private Layout.Alignment textAlignment;
    private float textSize;
    private int textSizeType;
    private int verticalType;
    private int windowColor;
    private boolean windowColorSet;

    public C4560HISPj7KHQ7() {
        this.text = null;
        this.bitmap = null;
        this.textAlignment = null;
        this.multiRowAlignment = null;
        this.line = -3.4028235E38f;
        this.lineType = Integer.MIN_VALUE;
        this.lineAnchor = Integer.MIN_VALUE;
        this.position = -3.4028235E38f;
        this.positionAnchor = Integer.MIN_VALUE;
        this.textSizeType = Integer.MIN_VALUE;
        this.textSize = -3.4028235E38f;
        this.size = -3.4028235E38f;
        this.bitmapHeight = -3.4028235E38f;
        this.windowColorSet = false;
        this.windowColor = -16777216;
        this.verticalType = Integer.MIN_VALUE;
    }

    public final CharSequence BsUTWEAMAI() {
        return this.text;
    }

    public final int DxDJysLV5r() {
        return this.positionAnchor;
    }

    public final C4567Wja3o2vx62 HISPj7KHQ7() {
        return new C4567Wja3o2vx62(this.text, this.textAlignment, this.multiRowAlignment, this.bitmap, this.line, this.lineType, this.lineAnchor, this.position, this.positionAnchor, this.textSizeType, this.textSize, this.size, this.bitmapHeight, this.windowColorSet, this.windowColor, this.verticalType, this.shearDegrees);
    }

    public final void OooO(int i) {
        this.verticalType = i;
    }

    public final void OooO00o(Layout.Alignment alignment) {
        this.multiRowAlignment = alignment;
    }

    public final void OooO0O0(float f) {
        this.position = f;
    }

    public final void OooO0OO(int i) {
        this.positionAnchor = i;
    }

    public final void OooO0Oo(float f) {
        this.shearDegrees = f;
    }

    public final void OooO0o(CharSequence charSequence) {
        this.text = charSequence;
    }

    public final void OooO0o0(float f) {
        this.size = f;
    }

    public final void OooO0oO(Layout.Alignment alignment) {
        this.textAlignment = alignment;
    }

    public final void OooO0oo(float f, int i) {
        this.textSize = f;
        this.textSizeType = i;
    }

    public final void OooOO0(int i) {
        this.windowColor = i;
        this.windowColorSet = true;
    }

    public final void OyIbF7L6XB(int i) {
        this.lineAnchor = i;
    }

    public final void R7N8DF4OVS(Bitmap bitmap2) {
        this.bitmap = bitmap2;
    }

    public final void SJowARcXwM(float f, int i) {
        this.line = f;
        this.lineType = i;
    }

    public final void Wja3o2vx62() {
        this.windowColorSet = false;
    }

    public final void cWbN6pumKk(float f) {
        this.bitmapHeight = f;
    }

    public final int eyd3OXAZgV() {
        return this.lineAnchor;
    }

    public C4560HISPj7KHQ7(C4567Wja3o2vx62 wja3o2vx62) {
        this.text = wja3o2vx62.o0000OO0;
        this.bitmap = wja3o2vx62.o0000OOo;
        this.textAlignment = wja3o2vx62.o0000OO;
        this.multiRowAlignment = wja3o2vx62.o0000OOO;
        this.line = wja3o2vx62.o0000Oo0;
        this.lineType = wja3o2vx62.o0000Oo;
        this.lineAnchor = wja3o2vx62.o0000OoO;
        this.position = wja3o2vx62.o0000o0;
        this.positionAnchor = wja3o2vx62.o0000o0O;
        this.textSizeType = wja3o2vx62.o0000oOo;
        this.textSize = wja3o2vx62.o0000oo0;
        this.size = wja3o2vx62.o0000o0o;
        this.bitmapHeight = wja3o2vx62.o0000o;
        this.windowColorSet = wja3o2vx62.o0000oO0;
        this.windowColor = wja3o2vx62.o0000oOO;
        this.verticalType = wja3o2vx62.o0000ooO;
        this.shearDegrees = wja3o2vx62.o000;
    }
}
