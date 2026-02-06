package com.artifex.sonui.editor;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.widget.FrameLayout;
import com.artifex.solib.a;
import com.artifex.solib.k;
import com.itextpdf.text.xml.xmp.PdfSchema;
import oOOO0O0O.OoooOoo.C0810OooO0o;

public class NUIView extends FrameLayout {
    private NUIDocView a;

    /* renamed from: b  reason: collision with root package name */
    private OnDoneListener f3851b = null;

    public interface OnDoneListener {
        void done();
    }

    public NUIView(Context context) {
        super(context);
        a(context);
    }

    private void a(Context context) {
    }

    public boolean doKeyDown(int i, KeyEvent keyEvent) {
        NUIDocView nUIDocView = this.a;
        if (nUIDocView != null) {
            return nUIDocView.doKeyDown(i, keyEvent);
        }
        return false;
    }

    public void endDocSession(boolean z) {
        NUIDocView nUIDocView = this.a;
        if (nUIDocView != null) {
            nUIDocView.endDocSession(z);
        }
    }

    public boolean isDocModified() {
        NUIDocView nUIDocView = this.a;
        if (nUIDocView != null) {
            return nUIDocView.documentHasBeenModified();
        }
        return false;
    }

    public void onActivityResult(int i, int i2, Intent intent) {
        NUIDocView nUIDocView = this.a;
        if (nUIDocView != null) {
            nUIDocView.onActivityResult(i, i2, intent);
        }
    }

    public void onBackPressed() {
        NUIDocView nUIDocView = this.a;
        if (nUIDocView != null) {
            nUIDocView.onBackPressed();
        }
    }

    public void onConfigurationChange(Configuration configuration) {
        this.a.onConfigurationChange(configuration);
    }

    public void onDestroy() {
        this.a.onDestroy();
    }

    public void onPause() {
        NUIDocView nUIDocView = this.a;
        if (nUIDocView != null) {
            nUIDocView.onPause();
        }
        Utilities.hideKeyboard(getContext());
    }

    public void onResume() {
        NUIDocView nUIDocView = this.a;
        if (nUIDocView != null) {
            nUIDocView.onResume();
        }
    }

    public void releaseBitmaps() {
        NUIDocView nUIDocView = this.a;
        if (nUIDocView != null) {
            nUIDocView.releaseBitmaps();
        }
    }

    public void setConfigurableButtons() {
        NUIDocView nUIDocView = this.a;
        if (nUIDocView != null) {
            nUIDocView.setConfigurableButtons();
        }
    }

    public void setOnDoneListener(OnDoneListener onDoneListener) {
        this.f3851b = onDoneListener;
    }

    public void start(Uri uri, boolean z, int i, String str, String str2) {
        a(uri, str2);
        addView(this.a);
        this.a.start(uri, z, i, str, this.f3851b);
    }

    public NUIView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context);
    }

    private void a(Uri uri, String str) {
        a(C0810OooO0o.OooO0o("SomeFileName.", a.a(getContext(), uri, str)));
    }

    public void start(SODocSession sODocSession, int i, String str) {
        a(sODocSession.getUserPath());
        addView(this.a);
        this.a.start(sODocSession, i, str, this.f3851b);
    }

    public NUIView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        a(context);
    }

    public void start(SOFileState sOFileState, int i) {
        a(sOFileState.getOpenedPath());
        addView(this.a);
        this.a.start(sOFileState, i, this.f3851b);
    }

    private void a(String str) {
        this.a = a.c(str, PdfSchema.DEFAULT_XPATH_ID) ? new NUIDocViewPdf(getContext()) : a.c(str, "svg") ? new NUIDocViewMuPdf(getContext()) : a.c(str, "epub") ? new NUIDocViewMuPdf(getContext()) : a.c(str, "xps") ? new NUIDocViewMuPdf(getContext()) : a.c(str, "fb2") ? new NUIDocViewMuPdf(getContext()) : a.c(str, "xhtml") ? new NUIDocViewMuPdf(getContext()) : a.c(str, "cbz") ? new NUIDocViewMuPdf(getContext()) : k.c((Activity) getContext(), str) ? new NUIDocViewXls(getContext()) : k.d((Activity) getContext(), str) ? new NUIDocViewPpt(getContext()) : k.e((Activity) getContext(), str) ? new NUIDocViewPdf(getContext()) : k.f((Activity) getContext(), str) ? new NUIDocViewDoc(getContext()) : new NUIDocViewOther(getContext());
    }
}
