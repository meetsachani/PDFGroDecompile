package oOOO0O0O.o00o00Oo;

import android.animation.LayoutTransition;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;

/* renamed from: oOOO0O0O.o00o00Oo.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C2708HISPj7KHQ7 {
    private static final ViewGroup.MarginLayoutParams ZERO_MARGIN_LAYOUT_PARAMS;
    private LinearLayoutManager mLayoutManager;

    static {
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -1);
        ZERO_MARGIN_LAYOUT_PARAMS = marginLayoutParams;
        marginLayoutParams.setMargins(0, 0, 0, 0);
    }

    public C2708HISPj7KHQ7(LinearLayoutManager linearLayoutManager) {
        this.mLayoutManager = linearLayoutManager;
    }

    public static boolean HISPj7KHQ7(View view) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            LayoutTransition layoutTransition = viewGroup.getLayoutTransition();
            if (layoutTransition != null && layoutTransition.isChangingLayout()) {
                return true;
            }
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                if (HISPj7KHQ7(viewGroup.getChildAt(i))) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:35:0x009e, code lost:
        if (r4[r0 - 1][1] >= r5) goto L_0x00a1;
     */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x00b2  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean Wja3o2vx62() {
        /*
            r11 = this;
            androidx.recyclerview.widget.LinearLayoutManager r0 = r11.mLayoutManager
            int r0 = r0.getChildCount()
            r1 = 0
            r2 = 1
            if (r0 != 0) goto L_0x000c
            goto L_0x00a1
        L_0x000c:
            androidx.recyclerview.widget.LinearLayoutManager r3 = r11.mLayoutManager
            int r3 = r3.getOrientation()
            if (r3 != 0) goto L_0x0016
            r3 = r2
            goto L_0x0017
        L_0x0016:
            r3 = r1
        L_0x0017:
            r4 = 2
            int[] r5 = new int[r4]
            r5[r2] = r4
            r5[r1] = r0
            java.lang.Class r4 = java.lang.Integer.TYPE
            java.lang.Object r4 = java.lang.reflect.Array.newInstance(r4, r5)
            int[][] r4 = (int[][]) r4
            r5 = r1
        L_0x0027:
            if (r5 >= r0) goto L_0x0073
            androidx.recyclerview.widget.LinearLayoutManager r6 = r11.mLayoutManager
            android.view.View r6 = r6.getChildAt(r5)
            if (r6 == 0) goto L_0x006b
            android.view.ViewGroup$LayoutParams r7 = r6.getLayoutParams()
            boolean r8 = r7 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r8 == 0) goto L_0x003c
            android.view.ViewGroup$MarginLayoutParams r7 = (android.view.ViewGroup.MarginLayoutParams) r7
            goto L_0x003e
        L_0x003c:
            android.view.ViewGroup$MarginLayoutParams r7 = ZERO_MARGIN_LAYOUT_PARAMS
        L_0x003e:
            r8 = r4[r5]
            if (r3 == 0) goto L_0x004a
            int r9 = r6.getLeft()
            int r10 = r7.leftMargin
        L_0x0048:
            int r9 = r9 - r10
            goto L_0x0051
        L_0x004a:
            int r9 = r6.getTop()
            int r10 = r7.topMargin
            goto L_0x0048
        L_0x0051:
            r8[r1] = r9
            r8 = r4[r5]
            if (r3 == 0) goto L_0x005f
            int r6 = r6.getRight()
            int r7 = r7.rightMargin
        L_0x005d:
            int r6 = r6 + r7
            goto L_0x0066
        L_0x005f:
            int r6 = r6.getBottom()
            int r7 = r7.bottomMargin
            goto L_0x005d
        L_0x0066:
            r8[r2] = r6
            int r5 = r5 + 1
            goto L_0x0027
        L_0x006b:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "null view contained in the view hierarchy"
            r0.<init>(r1)
            throw r0
        L_0x0073:
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.OyIbF7L6XB r3 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.OyIbF7L6XB
            r5 = 12
            r3.<init>(r5)
            java.util.Arrays.sort(r4, r3)
            r3 = r2
        L_0x007e:
            if (r3 >= r0) goto L_0x0090
            int r5 = r3 + -1
            r5 = r4[r5]
            r5 = r5[r2]
            r6 = r4[r3]
            r6 = r6[r1]
            if (r5 == r6) goto L_0x008d
            goto L_0x00a9
        L_0x008d:
            int r3 = r3 + 1
            goto L_0x007e
        L_0x0090:
            r3 = r4[r1]
            r5 = r3[r2]
            r3 = r3[r1]
            int r5 = r5 - r3
            if (r3 > 0) goto L_0x00a9
            int r0 = r0 - r2
            r0 = r4[r0]
            r0 = r0[r2]
            if (r0 >= r5) goto L_0x00a1
            goto L_0x00a9
        L_0x00a1:
            androidx.recyclerview.widget.LinearLayoutManager r0 = r11.mLayoutManager
            int r0 = r0.getChildCount()
            if (r0 > r2) goto L_0x00c3
        L_0x00a9:
            androidx.recyclerview.widget.LinearLayoutManager r0 = r11.mLayoutManager
            int r0 = r0.getChildCount()
            r3 = r1
        L_0x00b0:
            if (r3 >= r0) goto L_0x00c3
            androidx.recyclerview.widget.LinearLayoutManager r4 = r11.mLayoutManager
            android.view.View r4 = r4.getChildAt(r3)
            boolean r4 = HISPj7KHQ7(r4)
            if (r4 == 0) goto L_0x00c0
            r1 = r2
            goto L_0x00c3
        L_0x00c0:
            int r3 = r3 + 1
            goto L_0x00b0
        L_0x00c3:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00o00Oo.C2708HISPj7KHQ7.Wja3o2vx62():boolean");
    }
}
