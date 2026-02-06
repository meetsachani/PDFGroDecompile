package com.artifex.sonui.editor;

import android.content.Context;
import android.database.DataSetObserver;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import com.artifex.solib.SODoc;
import kankan.wheel.widget.WheelView;
import kankan.wheel.widget.apps.e;
import kankan.wheel.widget.d;

public class LineTypeDialog {
    /* access modifiers changed from: private */
    public static final int[] a = {0, 2, 5, 1, 6, 7, 3, 8, 9, 4, 10};
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public static final float[][] f3843b = {new float[]{1.0f, 0.0f}, new float[]{1.0f, 1.0f}, new float[]{1.0f, 3.0f}, new float[]{3.0f, 1.0f}, new float[]{4.0f, 3.0f}, new float[]{8.0f, 3.0f}, new float[]{3.0f, 1.0f, 1.0f, 1.0f}, new float[]{4.0f, 3.0f, 1.0f, 3.0f}, new float[]{8.0f, 3.0f, 1.0f, 3.0f}, new float[]{3.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f}, new float[]{8.0f, 3.0f, 1.0f, 3.0f, 1.0f, 3.0f}};

    public static class LineTypeAdapter implements e {
        private Context a;

        /* renamed from: b  reason: collision with root package name */
        private int[] f3844b;

        public LineTypeAdapter(Context context, int[] iArr) {
            this.f3844b = iArr;
            this.a = context;
        }

        public View getEmptyItem(View view, ViewGroup viewGroup) {
            return null;
        }

        public View getItem(int i, View view, ViewGroup viewGroup) {
            if (view == null) {
                view = ((LayoutInflater) this.a.getSystemService("layout_inflater")).inflate(R.layout.sodk_editor_line_type_item, viewGroup, false);
            }
            int i2 = this.f3844b[i];
            ((DottedLineView) view.findViewById(R.id.bar)).setPattern(LineTypeDialog.f3843b[i]);
            return view;
        }

        public int getItemsCount() {
            return this.f3844b.length;
        }

        public void registerDataSetObserver(DataSetObserver dataSetObserver) {
        }

        public void unregisterDataSetObserver(DataSetObserver dataSetObserver) {
        }
    }

    public static void show(Context context, View view, final SODoc sODoc) {
        int selectionLineType = sODoc.getSelectionLineType();
        View inflate = View.inflate(context, R.layout.sodk_editor_line_width_dialog, (ViewGroup) null);
        final WheelView findViewById = inflate.findViewById(R.id.wheel);
        findViewById.setViewAdapter(new LineTypeAdapter(context, a));
        findViewById.setVisibleItems(5);
        int i = 0;
        findViewById.setCurrentItem(0);
        while (true) {
            int[] iArr = a;
            if (i < iArr.length) {
                if (iArr[i] == selectionLineType) {
                    findViewById.setCurrentItem(i);
                }
                i++;
            } else {
                findViewById.a(new d() {
                    public void a(WheelView wheelView) {
                    }

                    public void b(WheelView wheelView) {
                        sODoc.setSelectionLineType(LineTypeDialog.a[wheelView.getCurrentItem()]);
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
