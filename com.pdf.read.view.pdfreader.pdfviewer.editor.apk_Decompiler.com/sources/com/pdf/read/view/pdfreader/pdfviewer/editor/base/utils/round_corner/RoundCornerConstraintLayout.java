package com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.round_corner;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Unit;
import oOOO0O0O.o0oooo0.C7101BsUTWEAMAI;
import oOOO0O0O.oO0OoOOO.C7963HISPj7KHQ7;
import oOOO0O0O.oO0OoOOO.C7964Wja3o2vx62;
import oOOO0O0O.oO0OoOOO.C7965eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class RoundCornerConstraintLayout extends ConstraintLayout {
    @NotNull
    private final C7963HISPj7KHQ7 canvasRounder;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public RoundCornerConstraintLayout(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        C8255OooO0o0.OooOOO0(context, "context");
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C7101BsUTWEAMAI.SJowARcXwM, 0, 0);
        C8255OooO0o0.OooOO0o(obtainStyledAttributes, "obtainStyledAttributes(...)");
        float dimension = obtainStyledAttributes.getDimension(2, 0.0f);
        CornersHolder cornersHolder = new CornersHolder(obtainStyledAttributes.getDimension(3, dimension), obtainStyledAttributes.getDimension(4, dimension), obtainStyledAttributes.getDimension(1, dimension), obtainStyledAttributes.getDimension(0, dimension));
        obtainStyledAttributes.recycle();
        this.canvasRounder = new C7963HISPj7KHQ7(cornersHolder);
        setOutlineProvider(new C7965eyd3OXAZgV(cornersHolder));
    }

    public static Unit OooO0o(RoundCornerConstraintLayout roundCornerConstraintLayout, Canvas canvas) {
        C8255OooO0o0.OooOOO0(canvas, "it");
        super.draw(canvas);
        return Unit.INSTANCE;
    }

    public static Unit OooO0o0(RoundCornerConstraintLayout roundCornerConstraintLayout, Canvas canvas) {
        C8255OooO0o0.OooOOO0(canvas, "it");
        super.dispatchDraw(canvas);
        return Unit.INSTANCE;
    }

    public final void dispatchDraw(Canvas canvas) {
        C8255OooO0o0.OooOOO0(canvas, "canvas");
        this.canvasRounder.HISPj7KHQ7(canvas, new C7964Wja3o2vx62(this, 0));
    }

    public final void draw(Canvas canvas) {
        C8255OooO0o0.OooOOO0(canvas, "canvas");
        this.canvasRounder.HISPj7KHQ7(canvas, new C7964Wja3o2vx62(this, 1));
    }

    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.canvasRounder.Wja3o2vx62(i, i2);
    }
}
