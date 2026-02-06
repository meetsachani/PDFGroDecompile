package com.inmobi.media;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public class J7 extends ViewGroup {
    public J7(Context context) {
        super(context);
    }

    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        C8255OooO0o0.OooOOO0(layoutParams, TtmlNode.TAG_P);
        return layoutParams instanceof I7;
    }

    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        C8255OooO0o0.OooOOO0(layoutParams, TtmlNode.TAG_P);
        return new I7(layoutParams);
    }

    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int childCount = getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            if (childAt.getVisibility() != 8) {
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                C8255OooO0o0.OooOO0O(layoutParams, "null cannot be cast to non-null type com.inmobi.ads.viewsv2.NativeContainerLayout.LayoutParams");
                I7 i7 = (I7) layoutParams;
                int i6 = i7.a;
                childAt.layout(i6, i7.f4365b, childAt.getMeasuredWidth() + i6, childAt.getMeasuredHeight() + i7.f4365b);
            }
        }
    }

    public final void onMeasure(int i, int i2) {
        measureChildren(i, i2);
        int childCount = getChildCount();
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            if (childAt.getVisibility() != 8) {
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                C8255OooO0o0.OooOO0O(layoutParams, "null cannot be cast to non-null type com.inmobi.ads.viewsv2.NativeContainerLayout.LayoutParams");
                I7 i7 = (I7) layoutParams;
                int i6 = i7.a;
                int i8 = i7.f4365b;
                i4 = Math.max(i4, childAt.getMeasuredWidth() + i6);
                i3 = Math.max(i3, childAt.getMeasuredHeight() + i8);
            }
        }
        setMeasuredDimension(View.resolveSize(Math.max(i4, getSuggestedMinimumWidth()), i), View.resolveSize(Math.max(i3, getSuggestedMinimumHeight()), i2));
    }
}
