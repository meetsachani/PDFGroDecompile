package oOOO0O0O.o0OoOoo0;

import android.content.res.ColorStateList;
import android.graphics.Color;
import android.util.StateSet;
import oOOO0O0O.o000Oo00.Wja3o2vx62;

/* renamed from: oOOO0O0O.o0OoOoo0.eyd3OXAZgV  reason: case insensitive filesystem */
public abstract class C5141eyd3OXAZgV {
    private static final int[] ENABLED_PRESSED_STATE_SET = {16842910, 16842919};
    private static final int[] FOCUSED_STATE_SET = {16842908};
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    private static final int[] HOVERED_FOCUSED_STATE_SET = {16843623, 16842908};
    private static final int[] HOVERED_STATE_SET = {16843623};
    private static final int[] PRESSED_STATE_SET = {16842919};
    private static final int[] SELECTED_FOCUSED_STATE_SET = {16842913, 16842908};
    private static final int[] SELECTED_HOVERED_FOCUSED_STATE_SET = {16842913, 16843623, 16842908};
    private static final int[] SELECTED_HOVERED_STATE_SET = {16842913, 16843623};
    private static final int[] SELECTED_PRESSED_STATE_SET = {16842913, 16842919};
    private static final int[] SELECTED_STATE_SET = {16842913};

    public static boolean DxDJysLV5r(int[] iArr) {
        boolean z = false;
        boolean z2 = false;
        for (int i : iArr) {
            if (i == 16842910) {
                z = true;
            } else if (i == 16842908 || i == 16842919 || i == 16843623) {
                z2 = true;
            }
        }
        return z && z2;
    }

    public static ColorStateList HISPj7KHQ7(ColorStateList colorStateList) {
        int[] iArr = FOCUSED_STATE_SET;
        return new ColorStateList(new int[][]{SELECTED_STATE_SET, iArr, StateSet.NOTHING}, new int[]{Wja3o2vx62(colorStateList, SELECTED_PRESSED_STATE_SET), Wja3o2vx62(colorStateList, iArr), Wja3o2vx62(colorStateList, PRESSED_STATE_SET)});
    }

    public static int Wja3o2vx62(ColorStateList colorStateList, int[] iArr) {
        int colorForState = colorStateList != null ? colorStateList.getColorForState(iArr, colorStateList.getDefaultColor()) : 0;
        return Wja3o2vx62.BsUTWEAMAI(colorForState, Math.min(Color.alpha(colorForState) * 2, 255));
    }

    public static ColorStateList eyd3OXAZgV(ColorStateList colorStateList) {
        return colorStateList != null ? colorStateList : ColorStateList.valueOf(0);
    }
}
