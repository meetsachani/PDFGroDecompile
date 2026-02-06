package com.bytedance.sdk.openadsdk.Eq;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.bytedance.sdk.openadsdk.Eq.nO;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.utils.Ayh;
import java.util.List;

public class Da extends ViewGroup implements nO.Eq {
    /* access modifiers changed from: private */
    public final nO Is;

    public Da(Context context, nO nOVar) {
        super(context);
        this.Is = nOVar;
        nOVar.Is((nO.Eq) this);
    }

    private View vDE(FilterWord filterWord) {
        TextView textView = new TextView(getContext());
        textView.setTag(filterWord);
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, -2);
        int vDE = Ayh.vDE(getContext(), 8.0f);
        marginLayoutParams.leftMargin = vDE;
        marginLayoutParams.bottomMargin = vDE;
        textView.setTextColor(Is());
        textView.setText(filterWord.getName());
        textView.setPadding(vDE, vDE, vDE, vDE);
        textView.setBackground(vDE());
        textView.setSelected(false);
        textView.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                if (Da.this.Is == null) {
                    return;
                }
                if (view.isSelected()) {
                    Da.this.Is.Is(nO.Is);
                    return;
                }
                Object tag = view.getTag();
                if (tag instanceof FilterWord) {
                    Da.this.Is.Is((FilterWord) tag);
                }
            }
        });
        textView.setSelected(false);
        textView.setLayoutParams(marginLayoutParams);
        return textView;
    }

    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ViewGroup.MarginLayoutParams(getContext(), attributeSet);
    }

    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int childCount = getChildCount();
        int i6 = i3 - i;
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        while (i7 < childCount) {
            View childAt = getChildAt(i7);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) childAt.getLayoutParams();
            int measuredWidth = childAt.getMeasuredWidth();
            int measuredHeight = childAt.getMeasuredHeight();
            int i10 = i7 != 0 ? marginLayoutParams.leftMargin : 0;
            if (measuredWidth + i10 + i8 < i6) {
                i5 = i8 + i10;
            } else {
                i9 += marginLayoutParams.bottomMargin + measuredHeight;
                i5 = 0;
            }
            childAt.layout(i5, marginLayoutParams.topMargin + i9, i5 + measuredWidth, measuredHeight + i9);
            i8 = i5 + measuredWidth + marginLayoutParams.rightMargin;
            i7++;
        }
    }

    public void onMeasure(int i, int i2) {
        View.MeasureSpec.getMode(i);
        View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i);
        View.MeasureSpec.getSize(i2);
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        while (i3 < getChildCount()) {
            View childAt = getChildAt(i3);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) childAt.getLayoutParams();
            measureChild(childAt, i, i2);
            int measuredWidth = childAt.getMeasuredWidth();
            int measuredHeight = childAt.getMeasuredHeight();
            int i6 = i3 != 0 ? marginLayoutParams.leftMargin : 0;
            int i7 = (measuredWidth + i6) + i5 < size ? i5 + i6 : 0;
            if (i7 == 0) {
                i4 += measuredHeight + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
            }
            i5 = i7 + measuredWidth + marginLayoutParams.rightMargin;
            i3++;
        }
        setMeasuredDimension(size, i4);
    }

    public void Is(List<FilterWord> list) {
        if (list != null) {
            for (int i = 0; i < list.size(); i++) {
                FilterWord filterWord = list.get(i);
                if (filterWord != null) {
                    addView(vDE(filterWord));
                }
            }
        }
    }

    private ColorStateList Is() {
        return new ColorStateList(new int[][]{new int[]{16842913}, new int[0]}, new int[]{Color.rgb(255, 44, 85), -16777216});
    }

    public void Is(FilterWord filterWord) {
        if (filterWord != null) {
            for (int i = 0; i < getChildCount(); i++) {
                View childAt = getChildAt(i);
                if (childAt != null) {
                    if (nO.Is.equals(filterWord)) {
                        childAt.setSelected(false);
                    } else {
                        childAt.setSelected(filterWord.equals(childAt.getTag()));
                    }
                }
            }
        }
    }

    private Drawable vDE() {
        GradientDrawable gradientDrawable = new GradientDrawable();
        float vDE = (float) Ayh.vDE(getContext(), 5.0f);
        gradientDrawable.setCornerRadius(vDE);
        gradientDrawable.setColor(Color.parseColor("#0D000000"));
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setStroke(Ayh.vDE(getContext(), 1.0f), Color.parseColor("#FE2C55"));
        gradientDrawable2.setCornerRadius(vDE);
        gradientDrawable2.setColor(Color.parseColor("#12FE2C55"));
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{16842913}, gradientDrawable2);
        stateListDrawable.addState(new int[0], gradientDrawable);
        return stateListDrawable;
    }
}
