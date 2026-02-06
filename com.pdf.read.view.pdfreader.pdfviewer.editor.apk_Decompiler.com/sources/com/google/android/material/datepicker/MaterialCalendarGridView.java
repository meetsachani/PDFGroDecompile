package com.google.android.material.datepicker;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.widget.Adapter;
import android.widget.GridView;
import android.widget.ListAdapter;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import java.util.Calendar;
import java.util.Iterator;
import oOOO0O0O.o000OooO.C1506eyd3OXAZgV;
import oOOO0O0O.o000Oooo.C1550OoooOo0;
import oOOO0O0O.o0OoOOoO.C5075OooOO0O;
import oOOO0O0O.o0OoOOoO.C5080Wja3o2vx62;
import oOOO0O0O.o0OoOOoO.C5081cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8252OooO0OO;

final class MaterialCalendarGridView extends GridView {
    private final Calendar dayCompute = C5075OooOO0O.cWbN6pumKk((Calendar) null);
    private final boolean nestedScrollable;

    public MaterialCalendarGridView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        if (OooO00o.OooO0O0(16843277, getContext())) {
            setNextFocusLeftId(R.id.cancel_button);
            setNextFocusRightId(R.id.confirm_button);
        }
        this.nestedScrollable = OooO00o.OooO0O0(R.attr.nestedScrollable, getContext());
        C1550OoooOo0.OooO0o0(this, new C5081cWbN6pumKk(2));
    }

    public final OooO0OO HISPj7KHQ7() {
        return (OooO0OO) super.getAdapter();
    }

    public final View Wja3o2vx62(int i) {
        return getChildAt(i - getFirstVisiblePosition());
    }

    public final Adapter getAdapter() {
        return (OooO0OO) super.getAdapter();
    }

    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ((OooO0OO) super.getAdapter()).notifyDataSetChanged();
    }

    public final void onDraw(Canvas canvas) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        MaterialCalendarGridView materialCalendarGridView = this;
        super.onDraw(canvas);
        OooO0OO oooO0OO = (OooO0OO) super.getAdapter();
        DateSelector dateSelector = oooO0OO.o0000OO;
        C5080Wja3o2vx62 wja3o2vx62 = oooO0OO.o0000OOO;
        int max = Math.max(oooO0OO.HISPj7KHQ7(), getFirstVisiblePosition());
        int min = Math.min(oooO0OO.eyd3OXAZgV(), getLastVisiblePosition());
        Long Wja3o2vx62 = oooO0OO.getItem(max);
        Long Wja3o2vx622 = oooO0OO.getItem(min);
        Iterator it2 = dateSelector.OooOoOO().iterator();
        while (it2.hasNext()) {
            C1506eyd3OXAZgV eyd3oxazgv = (C1506eyd3OXAZgV) it2.next();
            Object obj = eyd3oxazgv.HISPj7KHQ7;
            if (obj != null) {
                Object obj2 = eyd3oxazgv.Wja3o2vx62;
                if (obj2 != null) {
                    Long l = (Long) obj;
                    long longValue = l.longValue();
                    Long l2 = (Long) obj2;
                    long longValue2 = l2.longValue();
                    if (Wja3o2vx62 == null || Wja3o2vx622 == null || l.longValue() > Wja3o2vx622.longValue() || l2.longValue() < Wja3o2vx62.longValue()) {
                        materialCalendarGridView = this;
                        max = max;
                        oooO0OO = oooO0OO;
                        it2 = it2;
                    } else {
                        boolean OooOOo = C8252OooO0OO.OooOOo(this);
                        int i7 = (longValue > Wja3o2vx62.longValue() ? 1 : (longValue == Wja3o2vx62.longValue() ? 0 : -1));
                        Month month = oooO0OO.o0000OO0;
                        if (i7 < 0) {
                            i2 = max % month.o0000OOO == 0 ? 0 : !OooOOo ? materialCalendarGridView.Wja3o2vx62(max - 1).getRight() : materialCalendarGridView.Wja3o2vx62(max - 1).getLeft();
                            i = max;
                        } else {
                            materialCalendarGridView.dayCompute.setTimeInMillis(longValue);
                            i = oooO0OO.HISPj7KHQ7() + (materialCalendarGridView.dayCompute.get(5) - 1);
                            View Wja3o2vx623 = materialCalendarGridView.Wja3o2vx62(i);
                            i2 = (Wja3o2vx623.getWidth() / 2) + Wja3o2vx623.getLeft();
                        }
                        if (longValue2 > Wja3o2vx622.longValue()) {
                            i4 = (min + 1) % month.o0000OOO == 0 ? getWidth() : !OooOOo ? materialCalendarGridView.Wja3o2vx62(min).getRight() : materialCalendarGridView.Wja3o2vx62(min).getLeft();
                            i3 = min;
                        } else {
                            materialCalendarGridView.dayCompute.setTimeInMillis(longValue2);
                            i3 = oooO0OO.HISPj7KHQ7() + (materialCalendarGridView.dayCompute.get(5) - 1);
                            View Wja3o2vx624 = materialCalendarGridView.Wja3o2vx62(i3);
                            i4 = (Wja3o2vx624.getWidth() / 2) + Wja3o2vx624.getLeft();
                        }
                        int itemId = (int) oooO0OO.getItemId(i);
                        int itemId2 = (int) oooO0OO.getItemId(i3);
                        while (itemId <= itemId2) {
                            int numColumns = getNumColumns() * itemId;
                            OooO0OO oooO0OO2 = oooO0OO;
                            int numColumns2 = (getNumColumns() + numColumns) - 1;
                            View Wja3o2vx625 = materialCalendarGridView.Wja3o2vx62(numColumns);
                            int eyd3OXAZgV = wja3o2vx62.HISPj7KHQ7.eyd3OXAZgV() + Wja3o2vx625.getTop();
                            Iterator it3 = it2;
                            int bottom = Wja3o2vx625.getBottom() - wja3o2vx62.HISPj7KHQ7.Wja3o2vx62();
                            if (!OooOOo) {
                                i5 = numColumns > i ? 0 : i2;
                                i6 = i3 > numColumns2 ? getWidth() : i4;
                            } else {
                                int i8 = i3 > numColumns2 ? 0 : i4;
                                int width = numColumns > i ? getWidth() : i2;
                                i5 = i8;
                                i6 = width;
                            }
                            canvas.drawRect((float) i5, (float) eyd3OXAZgV, (float) i6, (float) bottom, wja3o2vx62.SJowARcXwM);
                            itemId++;
                            materialCalendarGridView = this;
                            max = max;
                            oooO0OO = oooO0OO2;
                            it2 = it3;
                        }
                    }
                }
            }
            materialCalendarGridView = this;
        }
    }

    public final void onFocusChanged(boolean z, int i, Rect rect) {
        if (!z) {
            super.onFocusChanged(false, i, rect);
        } else if (i == 33) {
            setSelection(((OooO0OO) super.getAdapter()).eyd3OXAZgV());
        } else if (i == 130) {
            setSelection(((OooO0OO) super.getAdapter()).HISPj7KHQ7());
        } else {
            super.onFocusChanged(true, i, rect);
        }
    }

    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (!super.onKeyDown(i, keyEvent)) {
            return false;
        }
        if (getSelectedItemPosition() == -1 || getSelectedItemPosition() >= ((OooO0OO) super.getAdapter()).HISPj7KHQ7()) {
            return true;
        }
        if (19 != i) {
            return false;
        }
        setSelection(((OooO0OO) super.getAdapter()).HISPj7KHQ7());
        return true;
    }

    public final void onMeasure(int i, int i2) {
        if (this.nestedScrollable) {
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(16777215, Integer.MIN_VALUE));
            getLayoutParams().height = getMeasuredHeight();
            return;
        }
        super.onMeasure(i, i2);
    }

    public final void setSelection(int i) {
        if (i < ((OooO0OO) super.getAdapter()).HISPj7KHQ7()) {
            super.setSelection(((OooO0OO) super.getAdapter()).HISPj7KHQ7());
        } else {
            super.setSelection(i);
        }
    }

    /* renamed from: getAdapter  reason: collision with other method in class */
    public final ListAdapter m257getAdapter() {
        return (OooO0OO) super.getAdapter();
    }

    public final void setAdapter(ListAdapter listAdapter) {
        if (listAdapter instanceof OooO0OO) {
            super.setAdapter(listAdapter);
            return;
        }
        throw new IllegalArgumentException(String.format("%1$s must have its Adapter set to a %2$s", new Object[]{MaterialCalendarGridView.class.getCanonicalName(), OooO0OO.class.getCanonicalName()}));
    }
}
