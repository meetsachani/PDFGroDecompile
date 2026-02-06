package com.artifex.sonui.editor;

import android.app.Activity;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.artifex.solib.SODoc;
import com.artifex.solib.SOSelectionLimits;

public class NoteEditor {
    /* access modifiers changed from: private */
    public View a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public SOEditText f3852b;
    private SOTextView c;
    private SOTextView d;
    /* access modifiers changed from: private */
    public View e;
    /* access modifiers changed from: private */
    public DocView f;
    /* access modifiers changed from: private */
    public int g = 0;
    private SOSelectionLimits h;
    private DocPageView i;
    private NoteDataHandler j;

    public interface NoteDataHandler {
        String getAuthor();

        String getComment();

        String getDate();

        void setComment(String str);
    }

    public NoteEditor(final Activity activity, DocView docView, DocViewHost docViewHost, NoteDataHandler noteDataHandler) {
        this.f = docView;
        this.j = noteDataHandler;
        this.a = activity.findViewById(R.id.doc_note_editor);
        this.e = activity.findViewById(R.id.doc_cover);
        ViewGroup viewGroup = (ViewGroup) this.a.getParent();
        this.f3852b = (SOEditText) activity.findViewById(R.id.doc_note_editor_text);
        this.c = (SOTextView) activity.findViewById(R.id.doc_note_editor_date);
        this.d = (SOTextView) activity.findViewById(R.id.doc_note_editor_author);
        this.f3852b.setEnabled(false);
        this.e.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                Utilities.hideKeyboard(activity);
                NoteEditor.this.f3852b.clearFocus();
                NoteEditor.this.e.setVisibility(8);
            }
        });
        this.f3852b.setOnFocusChangeListener(new View.OnFocusChangeListener() {
            public void onFocusChange(View view, boolean z) {
                if (z) {
                    NoteEditor.this.e.setVisibility(0);
                    Rect rect = new Rect();
                    NoteEditor.this.f.getGlobalVisibleRect(rect);
                    rect.offset(0, -rect.top);
                    int unused = NoteEditor.this.g = rect.top - ((RelativeLayout.LayoutParams) NoteEditor.this.a.getLayoutParams()).topMargin;
                    NoteEditor.this.f.smoothScrollBy(0, NoteEditor.this.g);
                    return;
                }
                NoteEditor.this.e.setVisibility(8);
                NoteEditor.this.saveData();
                NoteEditor.this.f.smoothScrollBy(0, -NoteEditor.this.g);
                int unused2 = NoteEditor.this.g = 0;
            }
        });
    }

    public void focus() {
        this.f3852b.requestFocus();
    }

    public Rect getRect() {
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.a.getLayoutParams();
        Rect rect = new Rect();
        int i2 = layoutParams.leftMargin;
        rect.left = i2;
        rect.top = layoutParams.topMargin;
        rect.right = this.a.getMeasuredWidth() + i2;
        rect.bottom = this.a.getMeasuredHeight() + rect.top;
        return rect;
    }

    public void hide() {
        this.a.setVisibility(8);
        this.e.setVisibility(8);
    }

    public boolean isVisible() {
        return this.a.getVisibility() == 0;
    }

    public void move() {
        View view = this.a;
        if (view != null && this.h != null && view.getVisibility() == 0 && this.i != null) {
            RectF box = this.h.getBox();
            Point pageToView = this.i.pageToView((int) box.left, (int) box.bottom);
            pageToView.offset(this.i.getLeft(), this.i.getTop());
            pageToView.offset(-this.f.getScrollX(), -this.f.getScrollY());
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.a.getLayoutParams();
            layoutParams.leftMargin = pageToView.x;
            layoutParams.topMargin = pageToView.y;
            this.a.setLayoutParams(layoutParams);
        }
    }

    public void preMoving() {
        if (this.f3852b.isEnabled()) {
            saveData();
            this.f3852b.setEnabled(false);
        }
    }

    public void saveData() {
        this.j.setComment(this.f3852b.getText().toString());
    }

    public void setCommentEditable(boolean z) {
        this.f3852b.setEnabled(z);
    }

    public void show(SOSelectionLimits sOSelectionLimits, DocPageView docPageView) {
        this.h = sOSelectionLimits;
        this.i = docPageView;
        SODoc doc = this.f.getDoc();
        String author = this.j.getAuthor();
        String date = this.j.getDate();
        String comment = this.j.getComment();
        if (author == null || author.isEmpty()) {
            this.d.setVisibility(8);
        } else {
            this.d.setVisibility(0);
            this.d.setText(author);
        }
        if (date == null || date.isEmpty()) {
            this.c.setVisibility(8);
        } else {
            this.c.setVisibility(0);
            this.c.setText(Utilities.formatDateForLocale(this.f.getContext(), date, doc.z()));
        }
        this.f3852b.setText(comment);
        this.a.setVisibility(0);
    }
}
