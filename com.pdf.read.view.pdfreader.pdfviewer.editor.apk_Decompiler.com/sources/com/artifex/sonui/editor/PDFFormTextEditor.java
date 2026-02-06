package com.artifex.sonui.editor;

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import com.artifex.solib.ConfigOptions;
import com.artifex.solib.c;
import com.artifex.solib.h;
import com.artifex.solib.k;
import com.artifex.solib.r;
import com.artifex.sonui.editor.PDFFormEditor;
import com.artifex.sonui.editor.SelectionHandle;
import java.util.ArrayList;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public class PDFFormTextEditor extends PDFFormEditor {
    boolean a = false;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public Rect[] f3857b = null;
    private int c = -1;
    private int d = -1;
    private SOEditTextOnEditorActionListener e;
    /* access modifiers changed from: private */
    public SelectionHandle f = null;
    /* access modifiers changed from: private */
    public SelectionHandle g = null;
    /* access modifiers changed from: private */
    public boolean h = false;
    /* access modifiers changed from: private */
    public PopupWindow i;
    protected boolean mWaitingForRender = false;

    public PDFFormTextEditor(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    private int a(float f2, float f3) {
        int i2;
        Rect[] rectArr = this.f3857b;
        if (rectArr == null || rectArr.length <= 0) {
            return -1;
        }
        int i3 = 0;
        int i4 = 0;
        while (true) {
            Rect[] rectArr2 = this.f3857b;
            if (i4 < rectArr2.length) {
                int i5 = rectArr2[i4].left;
                Rect rect = this.f3857b[i4];
                if (a(new Rect(i5, rect.top, rect.right, rect.bottom)).contains((int) f2, (int) f3)) {
                    return i4;
                }
                i4++;
            } else {
                if (rectArr2.length > 0) {
                    i2 = -1;
                    while (true) {
                        Rect[] rectArr3 = this.f3857b;
                        if (i3 >= rectArr3.length) {
                            break;
                        }
                        int i6 = rectArr3[i3].left;
                        Rect rect2 = this.f3857b[i3];
                        Rect a2 = a(new Rect(i6, rect2.top, rect2.right, rect2.bottom));
                        if (f3 >= ((float) a2.top) && f3 <= ((float) a2.bottom)) {
                            i2 = i3;
                        }
                        i3++;
                    }
                } else {
                    i2 = -1;
                }
                return i2 != -1 ? i2 : this.f3857b.length - 1;
            }
        }
    }

    private Rect b(Rect rect) {
        Rect rect2 = new Rect(rect);
        double factor = this.mPageView.getFactor();
        double d2 = (double) rect2.left;
        Double.isNaN(d2);
        Double.isNaN(d2);
        Double.isNaN(d2);
        rect2.left = (int) (d2 / factor);
        double d3 = (double) rect2.top;
        Double.isNaN(d3);
        Double.isNaN(d3);
        Double.isNaN(d3);
        rect2.top = (int) (d3 / factor);
        double d4 = (double) rect2.right;
        Double.isNaN(d4);
        Double.isNaN(d4);
        Double.isNaN(d4);
        rect2.right = (int) (d4 / factor);
        double d5 = (double) rect2.bottom;
        Double.isNaN(d5);
        Double.isNaN(d5);
        Double.isNaN(d5);
        rect2.bottom = (int) (d5 / factor);
        Rect rect3 = this.mWidgetBounds;
        rect2.offset(rect3.left, rect3.top);
        return rect2;
    }

    /* access modifiers changed from: private */
    public void e() {
        PopupWindow popupWindow = this.i;
        if (popupWindow != null) {
            popupWindow.dismiss();
        }
        this.i = null;
    }

    private Rect getCaretRect() {
        int convertDpToPixel = Utilities.convertDpToPixel(4.0f);
        Rect rect = new Rect();
        Rect[] rectArr = this.f3857b;
        if (rectArr == null || rectArr.length == 0) {
            rect.set(2, 0, convertDpToPixel + 2, getHeight());
            return rect;
        }
        int i2 = this.c;
        Rect rect2 = i2 < rectArr.length ? rectArr[i2] : rectArr[rectArr.length - 1];
        int i3 = rect2.left;
        rect.set(i3, rect2.top, i3, rect2.bottom);
        Rect a2 = a(rect);
        a2.right = a2.left + convertDpToPixel;
        return a2;
    }

    /* access modifiers changed from: private */
    public String getSelectedText() {
        return this.mEditText.getText().subSequence(this.mEditText.getSelectionStart(), this.mEditText.getSelectionEnd()).toString();
    }

    /* access modifiers changed from: private */
    public void setWidgetText(String str) {
        h hVar = this.mWidget;
        hVar.a(str + ' ');
        this.mDoc.a(this.mPageNumber);
        this.mWaitingForRender = true;
    }

    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (!this.f.dispatchTouchEvent(motionEvent) && !this.g.dispatchTouchEvent(motionEvent)) {
            return super.dispatchTouchEvent(motionEvent);
        }
        return true;
    }

    public void doubleTap(float f2, float f3) {
        Rect[] rectArr = this.f3857b;
        if (rectArr != null && rectArr.length > 0) {
            int i2 = 0;
            while (true) {
                Rect[] rectArr2 = this.f3857b;
                if (i2 < rectArr2.length) {
                    int i3 = rectArr2[i2].left;
                    Rect rect = this.f3857b[i2];
                    if (a(new Rect(i3, rect.top, rect.right, rect.bottom)).contains((int) f2, (int) f3)) {
                        String obj = this.mEditText.getText().toString();
                        if (obj.length() > 0) {
                            int min = Math.min(i2, obj.length() - 1);
                            while (min > 0 && obj.charAt(min) != ' ' && obj.charAt(min) != 10) {
                                min--;
                            }
                            if (obj.charAt(min) == ' ' || obj.charAt(min) == 10) {
                                min++;
                            }
                            int min2 = Math.min(i2, obj.length() - 1);
                            while (min2 < obj.length() - 1 && obj.charAt(min2) != ' ' && obj.charAt(min2) != 10) {
                                min2++;
                            }
                            if (obj.charAt(min2) == ' ' || obj.charAt(min2) == 10) {
                                min2--;
                            }
                            a(min, min2 + 1);
                            invalidate();
                            showMenu();
                            return;
                        }
                    }
                    i2++;
                } else {
                    singleTap(f2, f3);
                    return;
                }
            }
        }
    }

    public SOEditText getEditText() {
        return (SOEditText) findViewById(R.id.pdf_text_editor);
    }

    public void onDraw(Canvas canvas) {
        if (!this.mStopped) {
            super.onDraw(canvas);
            if (this.mDocViewAtRest && !this.mWaitingForRender) {
                a(canvas);
            }
        }
    }

    public void onGlobalLayout() {
        super.onGlobalLayout();
        this.f.setMayDraw(this.mDocViewAtRest);
        this.g.setMayDraw(this.mDocViewAtRest);
        b();
    }

    public void onRenderComplete() {
        super.onRenderComplete();
        if (this.mWaitingForRender) {
            a((Runnable) new Runnable() {
                public void run() {
                    if (PDFFormTextEditor.this.h) {
                        PDFFormTextEditor.this.a(0, PDFFormTextEditor.this.mEditText.getText().length());
                        boolean unused = PDFFormTextEditor.this.h = false;
                    } else {
                        PDFFormTextEditor pDFFormTextEditor = PDFFormTextEditor.this;
                        pDFFormTextEditor.b(pDFFormTextEditor.mEditText.getSelectionStart(), PDFFormTextEditor.this.mEditText.getSelectionEnd());
                    }
                    PDFFormTextEditor pDFFormTextEditor2 = PDFFormTextEditor.this;
                    if (pDFFormTextEditor2.mWaitingForRender) {
                        pDFFormTextEditor2.scrollIntoView();
                    }
                    PDFFormTextEditor pDFFormTextEditor3 = PDFFormTextEditor.this;
                    pDFFormTextEditor3.mWaitingForRender = false;
                    pDFFormTextEditor3.invalidate();
                }
            });
        }
    }

    public void scrollCaretIntoView() {
        if (this.c == this.d) {
            this.mDocView.scrollBoxIntoView(this.mPageNumber, new RectF(b(getCaretRect())), true, Utilities.convertDpToPixel(50.0f));
        }
    }

    public void scrollIntoView() {
        int i2 = this.c;
        int i3 = this.d;
        if (i2 == i3) {
            scrollCaretIntoView();
            return;
        }
        int min = Math.min(i3 - 1, this.f3857b.length - 1);
        Rect[] rectArr = this.f3857b;
        Rect rect = rectArr[this.c];
        int i4 = rect.left;
        int i5 = rect.top;
        Rect rect2 = rectArr[min];
        this.mDocView.scrollBoxIntoView(this.mPageNumber, new RectF(new Rect(i4, i5, rect2.right, rect2.bottom)), true, Utilities.convertDpToPixel(50.0f));
    }

    public void setInitialValue() {
        this.mWidget.a(true);
        String trim = this.mWidget.b().trim();
        this.mEditText.setText(trim);
        setWidgetText(trim);
        this.mWaitingForRender = true;
        this.h = true;
    }

    public void setupInput() {
        int i2;
        int g2 = this.mWidget.g();
        if (g2 != 1) {
            i2 = 4;
            if (!(g2 == 3 || g2 == 4)) {
                i2 = 1;
            }
        } else {
            i2 = 2;
        }
        this.mEditText.setInputType(524288 | i2);
        boolean h2 = this.mWidget.h();
        this.mEditText.setSingleLine(!h2);
        this.mEditText.setImeOptions((!h2 ? 6 : 1) | 301989888);
        int f2 = this.mWidget.f();
        this.mEditText.setFilters(f2 > 0 ? new InputFilter[]{new InputFilter.LengthFilter(f2)} : new InputFilter[0]);
    }

    public void show() {
        this.mEditText.requestFocus();
        super.show();
    }

    public void showMenu() {
        if (this.i != null) {
            e();
        }
        final ConfigOptions a2 = ConfigOptions.a();
        if (a2 == null || a2.i() || a2.j()) {
            View inflate = ((LayoutInflater) getContext().getSystemService("layout_inflater")).inflate(R.layout.sodk_editor_form_edittext_popup, (ViewGroup) null);
            PopupWindow popupWindow = new PopupWindow(inflate, -2, -2, true);
            this.i = popupWindow;
            popupWindow.setOutsideTouchable(true);
            this.i.setFocusable(false);
            this.i.showAsDropDown(this, 0, this.g.getVisibility() == 0 ? this.g.getHeight() : 0);
            this.i.setOnDismissListener(new PopupWindow.OnDismissListener() {
                public void onDismiss() {
                    PopupWindow unused = PDFFormTextEditor.this.i = null;
                }
            });
            View findViewById = inflate.findViewById(R.id.select_all);
            View findViewById2 = inflate.findViewById(R.id.cut);
            View findViewById3 = inflate.findViewById(R.id.copy);
            View findViewById4 = inflate.findViewById(R.id.paste);
            int selectionStart = this.mEditText.getSelectionStart();
            int selectionEnd = this.mEditText.getSelectionEnd();
            int length = this.mEditText.getText().toString().length();
            if (selectionStart == selectionEnd) {
                findViewById2.setVisibility(8);
                findViewById3.setVisibility(8);
            }
            if (selectionStart == 0 && selectionEnd == length) {
                findViewById.setVisibility(8);
            }
            if (a2 != null) {
                if (!a2.i()) {
                    findViewById4.setVisibility(8);
                }
                if (!a2.j()) {
                    findViewById3.setVisibility(8);
                }
            }
            findViewById.setOnClickListener(new View.OnClickListener() {
                public void onClick(View view) {
                    PDFFormTextEditor.this.e();
                    PDFFormTextEditor.this.mEditText.selectAll();
                    PDFFormTextEditor pDFFormTextEditor = PDFFormTextEditor.this;
                    pDFFormTextEditor.a(pDFFormTextEditor.mEditText.getSelectionStart(), PDFFormTextEditor.this.mEditText.getSelectionEnd());
                    PDFFormTextEditor.this.invalidate();
                    PDFFormTextEditor.this.showMenu();
                }
            });
            findViewById2.setOnClickListener(new View.OnClickListener() {
                public void onClick(View view) {
                    PDFFormTextEditor.this.e();
                    String f = PDFFormTextEditor.this.getSelectedText();
                    if (a2.j()) {
                        k.a(f);
                    }
                    PDFFormTextEditor.this.d();
                }
            });
            findViewById3.setOnClickListener(new View.OnClickListener() {
                public void onClick(View view) {
                    PDFFormTextEditor.this.e();
                    k.a(PDFFormTextEditor.this.getSelectedText());
                }
            });
            findViewById4.setOnClickListener(new View.OnClickListener() {
                public void onClick(View view) {
                    PDFFormTextEditor.this.e();
                    PDFFormTextEditor.this.d();
                    String b2 = k.b(PDFFormTextEditor.this.getContext());
                    PDFFormTextEditor.this.mEditText.getText().insert(PDFFormTextEditor.this.mEditText.getSelectionStart(), b2);
                }
            });
        }
    }

    public void singleTap(float f2, float f3) {
        int a2 = a(f2, f3);
        if (a2 >= 0 && a2 <= this.mEditText.getText().length()) {
            a(a2, a2);
            showMenu();
            invalidate();
        }
    }

    public void start(DocMuPdfPageView docMuPdfPageView, int i2, c cVar, DocView docView, h hVar, Rect rect, PDFFormEditor.EditorListener editorListener) {
        this.f = (SelectionHandle) ((Activity) getContext()).findViewById(R.id.pdf_form_text_editor_handle_upper);
        this.g = (SelectionHandle) ((Activity) getContext()).findViewById(R.id.pdf_form_text_editor_handle_lower);
        super.start(docMuPdfPageView, i2, cVar, docView, hVar, rect, editorListener);
        Utilities.showKeyboard(getContext());
        this.mEditText.setOnTextChangeListener(new SOEditTextOnTextChangeListener() {
            public void onTextChanged(CharSequence charSequence) {
                PDFFormTextEditor.this.setWidgetText(charSequence.toString());
            }
        });
        AnonymousClass6 r3 = new SOEditTextOnEditorActionListener() {
            public boolean onEditorAction(SOEditText sOEditText, int i, KeyEvent keyEvent) {
                if (i != 6) {
                    return false;
                }
                if (!PDFFormTextEditor.this.stop()) {
                    return true;
                }
                PDFFormTextEditor.this.mEditorListener.onStopped();
                return false;
            }
        };
        this.e = r3;
        this.mEditText.setOnEditorActionListener(r3);
        this.mEditText.setOnKeyListener(new View.OnKeyListener() {
            public boolean onKey(View view, int i, KeyEvent keyEvent) {
                if (keyEvent.getAction() == 0) {
                    boolean z = i == 61;
                    if (!PDFFormTextEditor.this.mWidget.h() && i == 66) {
                        z = true;
                    }
                    if (z && PDFFormTextEditor.this.stop()) {
                        PDFFormTextEditor.this.mEditorListener.onStopped();
                        return true;
                    }
                }
                return false;
            }
        });
        a();
        invalidate();
    }

    public boolean stop() {
        if (this.mStopped) {
            return true;
        }
        e();
        if (!c()) {
            return false;
        }
        super.stop();
        SelectionHandle selectionHandle = this.f;
        if (selectionHandle != null) {
            selectionHandle.hide();
        }
        SelectionHandle selectionHandle2 = this.g;
        if (selectionHandle2 != null) {
            selectionHandle2.hide();
        }
        SOEditText sOEditText = this.mEditText;
        if (sOEditText != null) {
            sOEditText.setOnTextChangeListener((SOEditTextOnTextChangeListener) null);
            this.mEditText.setOnEditorActionListener((SOEditTextOnEditorActionListener) null);
            this.mEditText.setOnKeyListener((View.OnKeyListener) null);
        }
        return true;
    }

    private Rect a(Rect rect) {
        Rect rect2 = new Rect(rect);
        double factor = this.mPageView.getFactor();
        Rect rect3 = this.mWidgetBounds;
        rect2.offset(-rect3.left, -rect3.top);
        double d2 = (double) rect2.left;
        Double.isNaN(d2);
        double d3 = factor;
        rect2.left = (int) C2371HISPj7KHQ7.HISPj7KHQ7(d2, d2, d2, d3);
        double d4 = (double) rect2.top;
        Double.isNaN(d4);
        rect2.top = (int) C2371HISPj7KHQ7.HISPj7KHQ7(d4, d4, d4, d3);
        double d5 = (double) rect2.right;
        Double.isNaN(d5);
        rect2.right = (int) C2371HISPj7KHQ7.HISPj7KHQ7(d5, d5, d5, d3);
        double d6 = (double) rect2.bottom;
        Double.isNaN(d6);
        rect2.bottom = (int) C2371HISPj7KHQ7.HISPj7KHQ7(d6, d6, d6, d3);
        return rect2;
    }

    private boolean c() {
        this.mWidget.a(false);
        this.mDoc.a((c.a) new c.a() {
            public void a(String str) {
                Utilities.showMessage((Activity) PDFFormTextEditor.this.getContext(), "", str);
                PDFFormTextEditor.this.mEditText.requestFocus();
            }
        });
        boolean a2 = this.mWidget.a(this.mEditText.getText().toString());
        if (!a2) {
            this.mWidget.a(true);
        } else {
            this.mDoc.a(this.mPageNumber);
        }
        return a2;
    }

    /* access modifiers changed from: private */
    public void d() {
        int selectionStart = this.mEditText.getSelectionStart();
        int selectionEnd = this.mEditText.getSelectionEnd();
        if (selectionStart != selectionEnd) {
            String obj = this.mEditText.getText().toString();
            String substring = obj.substring(0, selectionStart);
            String substring2 = obj.substring(selectionEnd);
            SOEditText sOEditText = this.mEditText;
            sOEditText.setText(substring + substring2);
            a(selectionStart, selectionStart);
        }
    }

    /* access modifiers changed from: private */
    public void b() {
        b(this.c, this.d);
    }

    /* access modifiers changed from: private */
    public boolean c(Rect rect) {
        Rect rect2 = new Rect(this.mWidgetBounds);
        Rect rect3 = new Rect(rect);
        return new Rect(rect2).intersect(rect3) && rect3.left >= rect2.left && rect3.right <= rect2.right;
    }

    /* access modifiers changed from: private */
    public void b(int i2, int i3) {
        this.c = i2;
        this.d = i3;
        Rect[] rectArr = this.f3857b;
        if (rectArr != null && rectArr.length > 0) {
            if (!this.a) {
                if (i2 == i3) {
                    this.f.hide();
                    this.g.hide();
                } else {
                    Rect a2 = a(rectArr[i2]);
                    this.f.setPoint(a2.left, a2.top);
                    Rect a3 = a(this.f3857b[Math.min(this.d - 1, this.f3857b.length - 1)]);
                    this.g.setPoint(a3.right, a3.bottom);
                    this.f.show();
                    this.g.show();
                }
            }
            invalidate();
        }
    }

    private void a() {
        this.f.setSelectionHandleListener(new SelectionHandle.SelectionHandleListener() {
            public void onDrag(SelectionHandle selectionHandle) {
                Point point = selectionHandle.getPoint();
                PDFFormTextEditor pDFFormTextEditor = PDFFormTextEditor.this;
                pDFFormTextEditor.a(pDFFormTextEditor.f.getKind(), point);
            }

            public void onEndDrag(SelectionHandle selectionHandle) {
                PDFFormTextEditor pDFFormTextEditor = PDFFormTextEditor.this;
                pDFFormTextEditor.a = false;
                pDFFormTextEditor.b();
                PDFFormTextEditor.this.showMenu();
            }

            public void onStartDrag(SelectionHandle selectionHandle) {
                PDFFormTextEditor pDFFormTextEditor = PDFFormTextEditor.this;
                pDFFormTextEditor.a = true;
                pDFFormTextEditor.e();
            }
        });
        this.g.setSelectionHandleListener(new SelectionHandle.SelectionHandleListener() {
            public void onDrag(SelectionHandle selectionHandle) {
                Point point = selectionHandle.getPoint();
                PDFFormTextEditor pDFFormTextEditor = PDFFormTextEditor.this;
                pDFFormTextEditor.a(pDFFormTextEditor.g.getKind(), point);
            }

            public void onEndDrag(SelectionHandle selectionHandle) {
                PDFFormTextEditor pDFFormTextEditor = PDFFormTextEditor.this;
                pDFFormTextEditor.a = false;
                pDFFormTextEditor.b();
                PDFFormTextEditor.this.showMenu();
            }

            public void onStartDrag(SelectionHandle selectionHandle) {
                PDFFormTextEditor pDFFormTextEditor = PDFFormTextEditor.this;
                pDFFormTextEditor.a = true;
                pDFFormTextEditor.e();
            }
        });
    }

    /* access modifiers changed from: private */
    public void a(int i2, int i3) {
        this.mEditText.setSelection(i2, i3);
        b(i2, i3);
    }

    /* access modifiers changed from: private */
    public void a(int i2, Point point) {
        int selectionStart = this.mEditText.getSelectionStart();
        int selectionEnd = this.mEditText.getSelectionEnd();
        int a2 = a((float) point.x, (float) point.y);
        if (a2 >= 0) {
            if (i2 == 1) {
                if (point.y < 0) {
                    a2 = 0;
                }
                int i3 = selectionEnd - 1;
                if (a2 >= i3) {
                    a2 = i3;
                }
                a(a2, selectionEnd);
            } else if (i2 == 2) {
                int i4 = selectionStart + 1;
                if (a2 <= i4) {
                    a2 = i4;
                }
                a(selectionStart, Math.min(a2, this.mEditText.getText().toString().length()));
            } else {
                return;
            }
            invalidate();
        }
    }

    private void a(Canvas canvas) {
        if (this.c == this.d) {
            Paint paint = new Paint();
            paint.setColor(-65536);
            Utilities.convertDpToPixel(4.0f);
            Rect caretRect = getCaretRect();
            Rect rect = new Rect(caretRect);
            if (new Rect(0, 0, getWidth(), getHeight()).intersect(caretRect)) {
                canvas.drawRect(rect, paint);
                return;
            }
            return;
        }
        Paint paint2 = new Paint();
        paint2.setColor(-12303292);
        paint2.setAlpha(50);
        Rect[] rectArr = this.f3857b;
        if (rectArr != null && rectArr.length > 0) {
            int min = Math.min(this.d, rectArr.length);
            for (int i2 = this.c; i2 < min; i2++) {
                Rect rect2 = this.f3857b[i2];
                canvas.drawRect(a(new Rect(rect2.left, rect2.top, rect2.right, rect2.bottom)), paint2);
            }
        }
    }

    private void a(final Runnable runnable) {
        this.mDoc.d().a((r.a) new r.a() {
            Rect[] a;

            public void a() {
                this.a = PDFFormTextEditor.this.mWidget.e();
            }

            public void run() {
                Rect rect;
                String obj = PDFFormTextEditor.this.mEditText.getText().toString();
                ArrayList arrayList = new ArrayList();
                int i = 0;
                String str = "";
                for (char c2 : obj.toCharArray()) {
                    Rect[] rectArr = this.a;
                    if (i >= rectArr.length) {
                        break;
                    }
                    if (c2 == 10 || c2 == 13) {
                        if (i == 0) {
                            Rect rect2 = this.a[i];
                            int i2 = rect2.left;
                            rect = new Rect(i2, rect2.top, i2, rect2.bottom);
                        } else {
                            int i3 = i - 1;
                            int i4 = rectArr[i3].right;
                            Rect rect3 = this.a[i3];
                            rect = new Rect(i4, rect3.top, rect3.right, rect3.bottom);
                        }
                        arrayList.add(rect);
                        str = str + c2;
                    } else {
                        if (i < rectArr.length && PDFFormTextEditor.this.c(rectArr[i])) {
                            arrayList.add(this.a[i]);
                            str = str + c2;
                        }
                        i++;
                    }
                }
                while (true) {
                    Rect[] rectArr2 = this.a;
                    if (i >= rectArr2.length) {
                        break;
                    }
                    arrayList.add(rectArr2[i]);
                    i++;
                }
                Rect[] unused = PDFFormTextEditor.this.f3857b = (Rect[]) arrayList.toArray(new Rect[arrayList.size()]);
                Runnable runnable = runnable;
                if (runnable != null) {
                    runnable.run();
                }
                if (!str.equals(obj)) {
                    int selectionStart = PDFFormTextEditor.this.mEditText.getSelectionStart();
                    int selectionEnd = PDFFormTextEditor.this.mEditText.getSelectionEnd();
                    PDFFormTextEditor.this.mEditText.setText(str);
                    if (selectionStart == selectionEnd) {
                        if (selectionStart > str.length()) {
                            selectionStart = str.length();
                        }
                        PDFFormTextEditor.this.a(selectionStart, selectionStart);
                    }
                }
            }
        });
    }
}
