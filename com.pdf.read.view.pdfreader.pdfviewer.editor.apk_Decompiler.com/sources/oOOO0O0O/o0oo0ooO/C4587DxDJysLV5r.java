package oOOO0O0O.o0Oo0OOo;

import android.content.Context;
import android.graphics.Canvas;
import android.text.Layout;
import android.util.AttributeSet;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import oOOO0O0O.o00oo000.OooO0O0;
import oOOO0O0O.o0Oo0O0.C4560HISPj7KHQ7;
import oOOO0O0O.o0Oo0O0.C4567Wja3o2vx62;

/* renamed from: oOOO0O0O.o0Oo0OOo.DxDJysLV5r  reason: case insensitive filesystem */
public final class C4587DxDJysLV5r extends View implements C4612OooOoOO {
    private float bottomPaddingFraction = 0.08f;
    private List<C4567Wja3o2vx62> cues = Collections.emptyList();
    private final List<C4610OooOoO> painters = new ArrayList();
    private C4586BsUTWEAMAI style = C4586BsUTWEAMAI.cWbN6pumKk;
    private float textSize = 0.0533f;
    private int textSizeType = 0;

    public C4587DxDJysLV5r(Context context) {
        super(context, (AttributeSet) null);
    }

    public final void HISPj7KHQ7(List list, C4586BsUTWEAMAI bsUTWEAMAI, float f, int i, float f2) {
        this.cues = list;
        this.style = bsUTWEAMAI;
        this.textSize = f;
        this.textSizeType = i;
        this.bottomPaddingFraction = f2;
        while (this.painters.size() < list.size()) {
            this.painters.add(new C4610OooOoO(getContext()));
        }
        invalidate();
    }

    public final void dispatchDraw(Canvas canvas) {
        List<C4567Wja3o2vx62> list = this.cues;
        if (!list.isEmpty()) {
            int height = getHeight();
            int paddingLeft = getPaddingLeft();
            int paddingTop = getPaddingTop();
            int width = getWidth() - getPaddingRight();
            int paddingBottom = height - getPaddingBottom();
            if (paddingBottom > paddingTop && width > paddingLeft) {
                int i = paddingBottom - paddingTop;
                float OooOoO = OooO0O0.OooOoO(this.textSizeType, this.textSize, height, i);
                if (OooOoO > 0.0f) {
                    int size = list.size();
                    int i2 = 0;
                    int i3 = 0;
                    while (i3 < size) {
                        C4567Wja3o2vx62 wja3o2vx62 = list.get(i3);
                        if (wja3o2vx62.o0000ooO != Integer.MIN_VALUE) {
                            C4560HISPj7KHQ7 hISPj7KHQ7 = new C4560HISPj7KHQ7(wja3o2vx62);
                            hISPj7KHQ7.OooO0O0(-3.4028235E38f);
                            hISPj7KHQ7.OooO0OO(Integer.MIN_VALUE);
                            hISPj7KHQ7.OooO0oO((Layout.Alignment) null);
                            int i4 = wja3o2vx62.o0000Oo;
                            float f = wja3o2vx62.o0000Oo0;
                            if (i4 == 0) {
                                hISPj7KHQ7.SJowARcXwM(1.0f - f, i2);
                            } else {
                                hISPj7KHQ7.SJowARcXwM((-f) - 1.0f, 1);
                            }
                            int i5 = wja3o2vx62.o0000OoO;
                            if (i5 == 0) {
                                hISPj7KHQ7.OyIbF7L6XB(2);
                            } else if (i5 == 2) {
                                hISPj7KHQ7.OyIbF7L6XB(i2);
                            }
                            wja3o2vx62 = hISPj7KHQ7.HISPj7KHQ7();
                        }
                        C4567Wja3o2vx62 wja3o2vx622 = wja3o2vx62;
                        float OooOoO2 = OooO0O0.OooOoO(wja3o2vx622.o0000oOo, wja3o2vx622.o0000oo0, height, i);
                        int i6 = i3;
                        int i7 = paddingBottom;
                        this.painters.get(i3).HISPj7KHQ7(wja3o2vx622, this.style, OooOoO, OooOoO2, this.bottomPaddingFraction, canvas, paddingLeft, paddingTop, width, i7);
                        i3 = i6 + 1;
                        i2 = i2;
                        size = size;
                        i = i;
                        paddingBottom = i7;
                        width = width;
                    }
                }
            }
        }
    }
}
