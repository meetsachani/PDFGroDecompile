package com.artifex.sonui.editor;

import android.content.Context;
import android.util.AttributeSet;

public class DocPowerPointView extends DocView {
    public DocPowerPointView(Context context) {
        super(context);
    }

    public void setupNoteEditor() {
    }

    public boolean shouldPreclearSelection() {
        return true;
    }

    public void updateReview() {
    }

    public DocPowerPointView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public DocPowerPointView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
