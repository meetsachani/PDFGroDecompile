package com.artifex.sonui.editor;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.RelativeLayout;
import com.artifex.solib.c;
import com.artifex.solib.h;
import com.artifex.sonui.editor.DocView;

public class PDFFormEditor extends RelativeLayout {
    private ViewTreeObserver a;

    /* renamed from: b  reason: collision with root package name */
    private ViewTreeObserver.OnGlobalLayoutListener f3854b;
    protected c mDoc = null;
    protected DocView mDocView = null;
    protected boolean mDocViewAtRest = true;
    protected SOEditText mEditText = null;
    protected EditorListener mEditorListener = null;
    protected int mPageNumber;
    protected DocMuPdfPageView mPageView = null;
    protected boolean mStopped = false;
    protected h mWidget = null;
    protected Rect mWidgetBounds = null;

    public interface EditorListener {
        void onStopped();
    }

    public PDFFormEditor(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setWillNotDraw(false);
    }

    private void a() {
        if (getVisibility() == 0) {
            Rect rect = new Rect();
            rect.set(this.mWidgetBounds);
            this.mPageView.pageToView(rect, rect);
            rect.offset(this.mPageView.getLeft(), this.mPageView.getTop());
            rect.offset(-this.mDocView.getScrollX(), -this.mDocView.getScrollY());
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) getLayoutParams();
            layoutParams.leftMargin = rect.left;
            layoutParams.topMargin = rect.top;
            setLayoutParams(layoutParams);
            this.mEditText.setLayoutParams(new RelativeLayout.LayoutParams(rect.width(), rect.height()));
            invalidate();
        }
    }

    public void doubleTap(float f, float f2) {
    }

    public SOEditText getEditText() {
        return null;
    }

    public void onGlobalLayout() {
        this.mDocViewAtRest = this.mDocView.isAtRest();
        invalidate();
    }

    public void onRenderComplete() {
        a();
        invalidate();
    }

    public void scrollCaretIntoView() {
    }

    public void scrollIntoView() {
        this.mDocView.scrollBoxIntoView(this.mPageNumber, new RectF(this.mWidgetBounds), true);
    }

    public void setInitialValue() {
    }

    public void setupInput() {
    }

    public void show() {
        setVisibility(0);
        this.mEditText.requestFocus();
        a();
    }

    public void singleTap(float f, float f2) {
    }

    public void start(DocMuPdfPageView docMuPdfPageView, int i, c cVar, DocView docView, h hVar, Rect rect, EditorListener editorListener) {
        this.mDoc = cVar;
        this.mWidget = hVar;
        this.mPageView = docMuPdfPageView;
        this.mDocView = docView;
        this.mEditText = getEditText();
        this.mEditorListener = editorListener;
        this.mPageNumber = i;
        this.mStopped = false;
        this.mWidgetBounds = new Rect(rect);
        setupInput();
        show();
        setInitialValue();
        this.a = this.mDocView.getViewTreeObserver();
        AnonymousClass1 r1 = new ViewTreeObserver.OnGlobalLayoutListener() {
            public void onGlobalLayout() {
                this.onGlobalLayout();
            }
        };
        this.f3854b = r1;
        this.a.addOnGlobalLayoutListener(r1);
        final GestureDetector gestureDetector = new GestureDetector(getContext(), new GestureDetector.SimpleOnGestureListener() {
            public boolean onDoubleTap(MotionEvent motionEvent) {
                PDFFormEditor.this.doubleTap(motionEvent.getX(), motionEvent.getY());
                return true;
            }

            public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
                PDFFormEditor.this.singleTap(motionEvent.getX(), motionEvent.getY());
                return true;
            }
        });
        this.mEditText.setOnTouchListener(new View.OnTouchListener() {
            public boolean onTouch(View view, MotionEvent motionEvent) {
                gestureDetector.onTouchEvent(motionEvent);
                return true;
            }
        });
    }

    public boolean stop() {
        this.mStopped = true;
        this.mPageView.invalidate();
        SOEditText sOEditText = this.mEditText;
        if (sOEditText != null) {
            sOEditText.clearFocus();
            this.mEditText.setOnTouchListener((View.OnTouchListener) null);
        }
        c cVar = this.mDoc;
        if (cVar != null) {
            cVar.a((c.a) null);
        }
        DocView docView = this.mDocView;
        if (docView != null) {
            docView.setShowKeyboardListener((DocView.a) null);
        }
        ViewTreeObserver viewTreeObserver = this.a;
        if (viewTreeObserver != null) {
            viewTreeObserver.removeOnGlobalLayoutListener(this.f3854b);
            this.a = null;
            this.f3854b = null;
        }
        setVisibility(8);
        return true;
    }
}
