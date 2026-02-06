package com.artifex.sonui.editor;

import android.content.Context;
import android.database.DataSetObserver;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import kankan.wheel.widget.WheelView;
import kankan.wheel.widget.apps.e;
import kankan.wheel.widget.d;

public class InkLineWidthDialog {
    /* access modifiers changed from: private */
    public static final float[] a = {0.25f, 0.5f, 1.0f, 1.5f, 3.0f, 4.5f, 6.0f, 8.0f, 12.0f, 18.0f, 24.0f};

    public static class LineWidthAdapter implements e {
        private Context a;

        /* renamed from: b  reason: collision with root package name */
        private float[] f3838b;

        public LineWidthAdapter(Context context, float[] fArr) {
            this.f3838b = fArr;
            this.a = context;
        }

        public View getEmptyItem(View view, ViewGroup viewGroup) {
            return null;
        }

        public View getItem(int i, View view, ViewGroup viewGroup) {
            if (view == null) {
                view = ((LayoutInflater) this.a.getSystemService("layout_inflater")).inflate(R.layout.sodk_editor_line_width_item, viewGroup, false);
            }
            float f = InkLineWidthDialog.a[i];
            ((SOTextView) view.findViewById(R.id.value)).setText(Utilities.formatFloat(f) + " pt");
            int i2 = (int) ((f * 3.0f) / 2.0f);
            if (i2 < 1) {
                i2 = 1;
            }
            View findViewById = view.findViewById(R.id.bar);
            findViewById.getLayoutParams().height = i2;
            findViewById.setLayoutParams(findViewById.getLayoutParams());
            return view;
        }

        public int getItemsCount() {
            return this.f3838b.length;
        }

        public void registerDataSetObserver(DataSetObserver dataSetObserver) {
        }

        public void unregisterDataSetObserver(DataSetObserver dataSetObserver) {
        }
    }

    public interface WidthChangedListener {
        void onWidthChanged(float f);
    }

    public static void show(Context context, View view, float f, final WidthChangedListener widthChangedListener) {
        View inflate = View.inflate(context, R.layout.sodk_editor_line_width_dialog, (ViewGroup) null);
        final WheelView findViewById = inflate.findViewById(R.id.wheel);
        findViewById.setViewAdapter(new LineWidthAdapter(context, a));
        findViewById.setVisibleItems(5);
        int i = 0;
        findViewById.setCurrentItem(0);
        while (true) {
            float[] fArr = a;
            if (i < fArr.length) {
                if (fArr[i] == f) {
                    findViewById.setCurrentItem(i);
                }
                i++;
            } else {
                findViewById.a(new d() {
                    public void a(WheelView wheelView) {
                    }

                    public void b(WheelView wheelView) {
                        widthChangedListener.onWidthChanged(InkLineWidthDialog.a[wheelView.getCurrentItem()]);
                    }
                });
                NUIPopupWindow nUIPopupWindow = new NUIPopupWindow(inflate, -2, -2);
                nUIPopupWindow.setFocusable(true);
                nUIPopupWindow.setOnDismissListener(new PopupWindow.OnDismissListener() {
                    public void onDismiss() {
                        findViewById.a();
                    }
                });
                nUIPopupWindow.showAsDropDown(view, 30, 30);
                return;
            }
        }
    }
}
