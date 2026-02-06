package com.artifex.sonui.editor;

import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import com.artifex.solib.SODoc;
import com.artifex.solib.SOSelectionTableRange;
import java.util.HashMap;
import java.util.Map;

public class DocExcelView extends DocView implements SOEditTextOnEditorActionListener {
    Map<String, Integer> a = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    Map<String, Integer> f3783b = new HashMap();
    Map<String, Float> c = new HashMap();
    private Context d;
    private HorizontalRuler e = null;
    private VerticalRuler f = null;
    private SOTextView g;
    private SOEditText h;
    private boolean i = false;
    private int j = 0;
    private boolean k = false;
    private boolean l = true;
    private DocPageView m = null;
    private Runnable n = null;

    public DocExcelView(Context context) {
        super(context);
    }

    private float a(int i2) {
        DocPageView docPageView = (DocPageView) getOrCreateChild(i2);
        float[] verticalRuler = docPageView.getVerticalRuler();
        if (verticalRuler == null || verticalRuler.length < 2) {
            float max = Math.max(((float) docPageView.getPage().sizeAtZoom(1.0d).x) / 786.0f, 1.0f);
            return Utilities.isPhoneDevice(getContext()) ? max * 2.0f : max;
        }
        int min = Math.min(verticalRuler.length, 101);
        float f2 = 0.0f;
        for (int i3 = 1; i3 < min; i3++) {
            f2 += verticalRuler[i3] - verticalRuler[i3 - 1];
        }
        int pageToView = docPageView.pageToView((int) (f2 / ((float) (min - 1))));
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((Activity) getContext()).getWindowManager().getDefaultDisplay().getRealMetrics(displayMetrics);
        return 0.15f / (((float) pageToView) / ((float) displayMetrics.densityDpi));
    }

    private void b() {
        if (getPageCount() != 0) {
            if (this.e == null) {
                this.e = (HorizontalRuler) ((Activity) this.d).findViewById(R.id.horizontal_ruler);
            }
            if (this.f == null) {
                this.f = (VerticalRuler) ((Activity) this.d).findViewById(R.id.vertical_ruler);
            }
            DocPageView docPageView = (DocPageView) getOrCreateChild(0);
            if (docPageView != null) {
                this.e.setScale((float) docPageView.getZoomScale());
                this.e.setOffsetX(getScrollX());
                this.e.setGraduations(docPageView.getHorizontalRuler());
                this.e.update();
                this.f.setScale((float) docPageView.getZoomScale());
                this.f.setOffsetY(getScrollY());
                this.f.setGraduations(docPageView.getVerticalRuler());
                this.f.update();
            }
        }
    }

    public boolean clearAreaSelection() {
        return false;
    }

    public boolean copyEditTextToCell() {
        if (this.h.isEnabled()) {
            String selectionAsText = getDoc().getSelectionAsText();
            String str = "";
            if (selectionAsText == null) {
                selectionAsText = str;
            }
            String editText = getEditText();
            if (editText != null) {
                str = editText;
            }
            if (!str.equals(selectionAsText)) {
                getDoc().setSelectionText(str, 0, true);
                return true;
            }
        }
        return false;
    }

    public void copySelectionToEdit() {
        SODoc doc = getDoc();
        SOSelectionTableRange selectionTableRange = doc.selectionTableRange();
        if (selectionTableRange != null) {
            setEditText((selectionTableRange.rowCount() == 1 && selectionTableRange.columnCount() == 1) ? doc.getSelectionAsText() : "");
        }
    }

    public int countColumns() {
        return ((DocPageView) getOrCreateChild(0)).getHorizontalRuler().length - 1;
    }

    public int countRows() {
        return ((DocPageView) getOrCreateChild(0)).getVerticalRuler().length - 1;
    }

    public void deleteSelectedColumns() {
        SODoc doc = getDoc();
        SOSelectionTableRange selectionTableRange = doc.selectionTableRange();
        int firstColumn = selectionTableRange.firstColumn();
        int columnCount = selectionTableRange.columnCount();
        int countColumns = countColumns();
        doc.deleteColumns();
        if (((firstColumn + 1) + columnCount) - 1 >= countColumns) {
            doc.clearSelection();
        }
    }

    public void deleteSelectedRows() {
        SODoc doc = getDoc();
        SOSelectionTableRange selectionTableRange = doc.selectionTableRange();
        int firstRow = selectionTableRange.firstRow();
        int rowCount = selectionTableRange.rowCount();
        int countRows = countRows();
        doc.deleteRows();
        if (((firstRow + 1) + rowCount) - 1 >= countRows) {
            doc.clearSelection();
        }
    }

    public void doSingleTap(final float f2, final float f3) {
        this.i = true;
        if (copyEditTextToCell()) {
            this.n = new Runnable() {
                public void run() {
                    DocExcelView.this.a(f2, f3);
                }
            };
        } else {
            a(f2, f3);
        }
    }

    public void focusInputView() {
    }

    public int getCurrentSheet() {
        return this.j;
    }

    public String getEditText() {
        return this.h.getText().toString();
    }

    public int getPageCount() {
        return super.getPageCount() == 0 ? 0 : 1;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0008, code lost:
        r1 = r1.getPage();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.String getPageTitle(int r1) {
        /*
            r0 = this;
            android.view.View r1 = super.getViewFromAdapter(r1)
            com.artifex.sonui.editor.DocPageView r1 = (com.artifex.sonui.editor.DocPageView) r1
            if (r1 == 0) goto L_0x0013
            com.artifex.solib.SOPage r1 = r1.getPage()
            if (r1 == 0) goto L_0x0013
            java.lang.String r1 = r1.getPageTitle()
            return r1
        L_0x0013:
            java.lang.String r1 = ""
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.artifex.sonui.editor.DocExcelView.getPageTitle(int):java.lang.String");
    }

    public View getViewFromAdapter(int i2) {
        if (this.m == null) {
            this.m = new DocPageView((Activity) this.d, getDoc());
        }
        this.m.setupPage(this.j, getWidth(), 1);
        return this.m;
    }

    public void handleStartPage() {
        if (getStartPage() > 0) {
            setCurrentSheet(getStartPage() - 1);
            setStartPage(0);
        }
    }

    public void initialize(Context context) {
        super.initialize(context);
        this.d = context;
        SOEditText sOEditText = (SOEditText) ((Activity) context).findViewById(R.id.text_input);
        this.h = sOEditText;
        sOEditText.setImeActionLabel(this.d.getString(R.string.sodk_editor_ime_action_label_done), 66);
        this.h.setOnEditorActionListener(this);
        this.g = (SOTextView) ((Activity) this.d).findViewById(R.id.fx_button);
        this.h.setCustomSelectionActionModeCallback(Utilities.editFieldDlpHandler);
    }

    public void insertEditText(String str) {
        int max = Math.max(this.h.getSelectionStart(), 0);
        int max2 = Math.max(this.h.getSelectionEnd(), 0);
        this.h.getText().replace(Math.min(max, max2), Math.max(max, max2), str, 0, str.length());
    }

    public float maxScale() {
        return 50.0f;
    }

    public boolean onEditorAction(SOEditText sOEditText, int i2, KeyEvent keyEvent) {
        Utilities.hideKeyboard(getContext());
        this.h.clearFocus();
        getDoc().setSelectionText(this.h.getText().toString(), 0, true);
        return true;
    }

    public void onFoundText(int i2, RectF rectF) {
        this.l = false;
        this.mHostActivity.clickSheetButton(i2, true);
        this.l = true;
        scrollBoxIntoView(i2, rectF, true);
    }

    public void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        super.onLayout(z, i2, i3, i4, i5);
        if (!finished()) {
            handleStartPage();
            if (canEditText() && !NUIDocView.currentNUIDocView().isFullScreen()) {
                ((LinearLayout) ((Activity) this.d).findViewById(R.id.fx_bar)).setVisibility(0);
            }
            b();
        }
    }

    public void onLayoutChanged() {
        super.onLayoutChanged();
        Runnable runnable = this.n;
        if (runnable != null) {
            runnable.run();
            this.n = null;
        }
    }

    public void onLongPress(MotionEvent motionEvent) {
    }

    public void onLongPressMoving(MotionEvent motionEvent) {
    }

    public void onLongPressRelease() {
    }

    public void onSelectionChanged() {
        super.onSelectionChanged();
        boolean selectionCanHaveTextAltered = getDoc().getSelectionCanHaveTextAltered();
        this.h.setEnabled(selectionCanHaveTextAltered);
        this.g.setEnabled(selectionCanHaveTextAltered);
        if (selectionCanHaveTextAltered) {
            this.h.setFocusableInTouchMode(true);
            if (!NUIDocView.currentNUIDocView().isLandscapePhone() && this.i) {
                this.h.requestFocus();
                Utilities.showKeyboard(getContext());
            }
            copySelectionToEdit();
        } else {
            this.h.clearFocus();
            Utilities.hideKeyboard(getContext());
            this.h.setText("");
        }
        this.i = false;
    }

    public void onShowKeyboard(boolean z) {
        if (!z) {
            SODoc doc = getDoc();
            SOSelectionTableRange selectionTableRange = doc != null ? doc.selectionTableRange() : null;
            if (selectionTableRange != null && selectionTableRange.rowCount() == 1 && selectionTableRange.columnCount() == 1) {
                copyEditTextToCell();
            }
        }
        super.onShowKeyboard(z);
    }

    public void resetInputView() {
    }

    public void scrollBoxIntoView(int i2, RectF rectF) {
        Rect rect = new Rect();
        getGlobalVisibleRect(rect);
        rect.offset(0, -rect.top);
        Point pageToView = ((DocPageView) getOrCreateChild(i2)).pageToView((int) rectF.left, (int) rectF.bottom);
        int scrollY = pageToView.y - getScrollY();
        pageToView.y = scrollY;
        int i3 = rect.top;
        if (scrollY < i3 || scrollY > rect.bottom) {
            smoothScrollBy(0, ((i3 + rect.bottom) / 2) - scrollY);
        }
    }

    public void scrollSelectedCellAboveKeyboard() {
        DocPageView docPageView = (DocPageView) getOrCreateChild(getCurrentSheet());
        Rect pageToScreen = docPageView.pageToScreen(docPageView.selectionLimits().getBox());
        Rect rect = new Rect();
        getGlobalVisibleRect(rect);
        int keyboardHeight = getResources().getDisplayMetrics().heightPixels - this.mHostActivity.getKeyboardHeight();
        rect.bottom = keyboardHeight;
        int i2 = pageToScreen.top;
        int i3 = rect.top;
        if (i2 < i3 || pageToScreen.bottom > keyboardHeight) {
            smoothScrollBy(0, (((i3 + keyboardHeight) / 2) - (pageToScreen.height() / 2)) - ((i2 + pageToScreen.bottom) / 2));
        }
    }

    public void setCurrentSheet(int i2) {
        if (this.j < super.getPageCount()) {
            String pageTitle = getPageTitle(this.j);
            if (this.c.containsKey(pageTitle)) {
                this.a.put(pageTitle, Integer.valueOf(getScrollX()));
                this.f3783b.put(pageTitle, Integer.valueOf(getScrollY()));
                this.c.put(pageTitle, Float.valueOf(this.mScale));
            }
        }
        if (i2 != this.j || !this.k) {
            this.k = true;
            int i3 = 0;
            DocPageView docPageView = (DocPageView) getOrCreateChild(0);
            if (docPageView != null) {
                docPageView.stopRender();
            }
            this.j = i2;
            String pageTitle2 = getPageTitle(i2);
            final int i4 = this.a.get(pageTitle2);
            if (i4 == null) {
                i4 = 0;
            }
            final int i5 = this.f3783b.get(pageTitle2);
            if (i5 == null) {
                i5 = 0;
            }
            Float f2 = this.c.get(pageTitle2);
            if (f2 == null) {
                f2 = Float.valueOf(a(i2));
            }
            this.c.put(pageTitle2, f2);
            clearChildViews();
            removeAllViewsInLayout();
            DocPageView docPageView2 = (DocPageView) getOrCreateChild(0);
            if (docPageView2 != null) {
                LinearLayout linearLayout = (LinearLayout) ((Activity) getContext()).findViewById(R.id.hruler_holder);
                float[] horizontalRuler = docPageView2.getHorizontalRuler();
                linearLayout.setVisibility((horizontalRuler == null || horizontalRuler.length <= 0) ? 8 : 0);
                VerticalRuler verticalRuler = (VerticalRuler) ((Activity) getContext()).findViewById(R.id.vertical_ruler);
                float[] verticalRuler2 = docPageView2.getVerticalRuler();
                if (verticalRuler2 == null || verticalRuler2.length <= 0) {
                    i3 = 8;
                }
                verticalRuler.setVisibility(i3);
            }
            updateDragHandles();
            this.mScale = f2.floatValue();
            scaleChildren();
            final boolean z = this.l;
            post(new Runnable() {
                public void run() {
                    if (z) {
                        DocExcelView.this.setScrollX(i4.intValue());
                        DocExcelView.this.setScrollY(i5.intValue());
                    }
                    DocExcelView.this.requestLayout();
                }
            });
        }
    }

    public void setEditText(String str) {
        this.h.setText(str);
        SOEditText sOEditText = this.h;
        sOEditText.setSelection(sOEditText.getText().length());
    }

    public void setupNoteEditor() {
    }

    public boolean shouldLayout() {
        return true;
    }

    public void showKeyboardAndScroll(Point point) {
    }

    public boolean tapToFocus() {
        return false;
    }

    public void updateReview() {
    }

    public DocExcelView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    /* access modifiers changed from: private */
    public void a(float f2, float f3) {
        super.doSingleTap(f2, f3);
        setEditText(getDoc().getSelectionAsText());
    }

    public void scrollBoxIntoView(int i2, RectF rectF, boolean z) {
        super.scrollBoxIntoView(i2, rectF, z);
    }

    public DocExcelView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
    }
}
