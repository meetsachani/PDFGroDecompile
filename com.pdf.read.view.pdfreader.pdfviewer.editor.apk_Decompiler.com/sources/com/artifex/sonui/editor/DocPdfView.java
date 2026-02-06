package com.artifex.sonui.editor;

import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.widget.RelativeLayout;
import com.artifex.sonui.editor.NoteEditor;
import java.util.ArrayList;
import java.util.Iterator;

public class DocPdfView extends DocView {
    DocPdfPageView a = null;

    /* renamed from: b  reason: collision with root package name */
    ArrayList<DocPdfPageView> f3800b = new ArrayList<>();
    private NoteEditor c = null;
    private boolean d = false;
    private boolean e = false;
    private float f;
    private float g;
    private int h = -65536;
    private float i = 4.5f;

    public DocPdfView(Context context) {
        super(context);
    }

    private void a(float f2, float f3) {
        Point eventToScreen = eventToScreen(f2, f3);
        DocPdfPageView docPdfPageView = (DocPdfPageView) findPageViewContainingPoint(eventToScreen.x, eventToScreen.y, false);
        this.a = docPdfPageView;
        if (docPdfPageView != null) {
            docPdfPageView.startDrawInk((float) eventToScreen.x, (float) eventToScreen.y, this.h, this.i);
            if (!this.f3800b.contains(this.a)) {
                this.f3800b.add(this.a);
            }
            this.mHostActivity.selectionupdated();
        }
        this.f = f2;
        this.g = f3;
    }

    private void b() {
        DocPdfPageView docPdfPageView = this.a;
        if (docPdfPageView != null) {
            docPdfPageView.endDrawInk();
        }
    }

    public boolean canEditText() {
        return false;
    }

    public boolean canSelectionSpanPages() {
        return false;
    }

    public void clearInk() {
        Iterator<DocPdfPageView> it2 = this.f3800b.iterator();
        while (it2.hasNext()) {
            it2.next().clearInk();
        }
        this.f3800b.clear();
    }

    public void doDoubleTap(float f2, float f3) {
        if (this.mConfigOptions.c() && !((NUIDocView) this.mHostActivity).isFullScreen()) {
            doDoubleTap2(f2, f3);
        }
    }

    public boolean getDrawMode() {
        return this.e;
    }

    public int getInkLineColor() {
        return this.h;
    }

    public float getInkLineThickness() {
        return this.i;
    }

    public boolean getNoteMode() {
        return this.d;
    }

    public boolean handleFullscreenTap(float f2, float f3) {
        Point eventToScreen = eventToScreen(f2, f3);
        DocPageView findPageViewContainingPoint = findPageViewContainingPoint(eventToScreen.x, eventToScreen.y, false);
        if (findPageViewContainingPoint == null) {
            return false;
        }
        Point screenToPage = findPageViewContainingPoint.screenToPage(eventToScreen);
        return findPageViewContainingPoint.handleFullscreenTap(screenToPage.x, screenToPage.y);
    }

    public boolean hasNotSavedInk() {
        ArrayList<DocPdfPageView> arrayList = this.f3800b;
        return arrayList != null && arrayList.size() > 0;
    }

    public void onDrawMode() {
        boolean z = !this.e;
        this.e = z;
        this.d = false;
        if (!z) {
            saveInk();
        }
        getDoc().clearSelection();
        onSelectionChanged();
    }

    public void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        super.onLayout(z, i2, i3, i4, i5);
        if (!finished()) {
            this.c.move();
        }
    }

    public void onNoteMode() {
        this.d = !this.d;
        this.e = false;
        clearAreaSelection();
        onSelectionChanged();
    }

    public void onReloadFile() {
        for (int i2 = 0; i2 < getPageCount(); i2++) {
            ((DocMuPdfPageView) getOrCreateChild(i2)).onReloadFile();
        }
    }

    public void onSelectionChanged() {
        super.onSelectionChanged();
    }

    public boolean onSingleTap(float f2, float f3, DocPageView docPageView) {
        DocPdfPageView docPdfPageView = (DocPdfPageView) docPageView;
        if (!this.d || docPdfPageView == null) {
            return false;
        }
        docPdfPageView.createNote(f2, f3);
        this.d = false;
        return true;
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (finished()) {
            return true;
        }
        if (!getDrawMode()) {
            return super.onTouchEvent(motionEvent);
        }
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        int action = motionEvent.getAction();
        if (action == 0) {
            a(x, y);
        } else if (action == 1) {
            b();
        } else if (action == 2) {
            b(x, y);
        }
        return true;
    }

    public void resetModes() {
        this.e = false;
        saveInk();
        this.d = false;
        if (this.c.isVisible()) {
            this.c.saveData();
            Utilities.hideKeyboard(getContext());
            this.c.hide();
        }
        clearAreaSelection();
        onSelectionChanged();
    }

    public void saveInk() {
        Iterator<DocPdfPageView> it2 = this.f3800b.iterator();
        while (it2.hasNext()) {
            it2.next().saveInk();
        }
        this.f3800b.clear();
        this.a = null;
    }

    public void saveNoteData() {
        NoteEditor noteEditor = this.c;
        if (noteEditor != null) {
            noteEditor.saveData();
        }
    }

    public void setInkLineColor(int i2) {
        this.h = i2;
        Iterator<DocPdfPageView> it2 = this.f3800b.iterator();
        while (it2.hasNext()) {
            it2.next().setInkLineColor(i2);
        }
    }

    public void setInkLineThickness(float f2) {
        this.i = f2;
        Iterator<DocPdfPageView> it2 = this.f3800b.iterator();
        while (it2.hasNext()) {
            it2.next().setInkLineThickness(f2);
        }
    }

    public void setup(RelativeLayout relativeLayout) {
        super.setup(relativeLayout);
        this.c = new NoteEditor((Activity) getContext(), this, this.mHostActivity, new NoteEditor.NoteDataHandler() {
            public String getAuthor() {
                return DocPdfView.this.getDoc().getSelectionAnnotationAuthor();
            }

            public String getComment() {
                return DocPdfView.this.getDoc().getSelectionAnnotationComment();
            }

            public String getDate() {
                return DocPdfView.this.getDoc().getSelectionAnnotationDate();
            }

            public void setComment(String str) {
                DocPdfView.this.getDoc().setSelectionAnnotationComment(str);
            }
        });
    }

    public void showKeyboardAfterDoubleTap(Point point) {
    }

    public void updateReview() {
        if (getDoc() == null) {
            Log.e("DocPdfView", "getDoc() returned NULL in updateReview");
        } else if (getDoc().getSelectionHasAssociatedPopup()) {
            this.c.show(getSelectionLimits(), this.mSelectionStartPage);
            this.c.move();
            this.c.setCommentEditable(true);
            requestLayout();
        } else if (this.c.isVisible()) {
            Utilities.hideKeyboard(getContext());
            this.c.hide();
        }
    }

    public DocPdfView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    private void b(float f2, float f3) {
        float abs = Math.abs(f2 - this.f);
        float abs2 = Math.abs(f3 - this.g);
        if (abs >= 2.0f || abs2 >= 2.0f) {
            Point eventToScreen = eventToScreen(f2, f3);
            DocPdfPageView docPdfPageView = this.a;
            if (docPdfPageView != null) {
                docPdfPageView.continueDrawInk((float) eventToScreen.x, (float) eventToScreen.y);
            }
            this.f = f2;
            this.g = f3;
        }
    }

    public DocPdfView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
    }
}
