package com.grow.pdfpro.ui.activities;

import android.widget.TextView;
import android.widget.ViewAnimator;
import com.artifex.mupdfdemo.MuPDFCore;
import com.artifex.mupdfdemo.MuPDFReaderView;
import com.artifex.mupdfdemo.MuPDFView;
import com.grow.pdfpro.ui.activities.PdfViewActivity;
import java.util.Arrays;
import java.util.Locale;

public final class eyd3OXAZgV extends MuPDFReaderView {
    public final /* synthetic */ PdfViewActivity o0000OO0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public eyd3OXAZgV(PdfViewActivity pdfViewActivity) {
        super(pdfViewActivity);
        this.o0000OO0 = pdfViewActivity;
    }

    public final void onDocMotion() {
        this.o0000OO0.OooOooo();
    }

    public final void onHit(MuPDFView.Hit hit) {
        PdfViewActivity pdfViewActivity = this.o0000OO0;
        int ordinal = pdfViewActivity.OooOoOO().ordinal();
        if (ordinal == 3) {
            pdfViewActivity.Oooo0oo(PdfViewActivity.TopBarMode.Accept);
            ViewAnimator OooOoo0 = pdfViewActivity.OooOoo0();
            if (OooOoo0 != null) {
                OooOoo0.setDisplayedChild(pdfViewActivity.OooOoOO().ordinal());
            }
        } else if (ordinal == 4) {
            if (hit == MuPDFView.Hit.Annotation) {
                pdfViewActivity.OoooO00();
                pdfViewActivity.Oooo0oo(PdfViewActivity.TopBarMode.Delete);
                ViewAnimator OooOoo02 = pdfViewActivity.OooOoo0();
                if (OooOoo02 != null) {
                    OooOoo02.setDisplayedChild(pdfViewActivity.OooOoOO().ordinal());
                    return;
                }
                return;
            }
            return;
        }
        MuPDFReaderView OooOoO = pdfViewActivity.OooOoO();
        MuPDFView muPDFView = (MuPDFView) (OooOoO != null ? OooOoO.getDisplayedView() : null);
        if (muPDFView != null) {
            muPDFView.deselectAnnotation();
        }
    }

    public final void onMoveToChild(int i) {
        PdfViewActivity pdfViewActivity = this.o0000OO0;
        if (pdfViewActivity.OooOo() != null) {
            TextView OooOOO0 = pdfViewActivity.mPageNumberView;
            if (OooOOO0 != null) {
                Locale locale = Locale.getDefault();
                Integer valueOf = Integer.valueOf(i + 1);
                MuPDFCore OooOo = pdfViewActivity.OooOo();
                OooOOO0.setText(String.format(locale, "%d / %d", Arrays.copyOf(new Object[]{valueOf, OooOo != null ? Integer.valueOf(OooOo.countPages()) : null}, 2)));
            }
            super.onMoveToChild(i);
            pdfViewActivity.Oooo0oO();
        }
    }

    public final void onTapMainDocArea() {
        PdfViewActivity pdfViewActivity = this.o0000OO0;
        if (!pdfViewActivity.mButtonsVisible) {
            pdfViewActivity.OoooO00();
        } else if (pdfViewActivity.OooOoOO() == PdfViewActivity.TopBarMode.Main) {
            pdfViewActivity.OooOooo();
        }
    }
}
