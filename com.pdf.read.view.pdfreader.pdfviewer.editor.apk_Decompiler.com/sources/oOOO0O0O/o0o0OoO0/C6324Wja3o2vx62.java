package oOOO0O0O.o0o0Ooo0;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import oOOO0O0O.o00O00O.HISPj7KHQ7;
import oOOO0O0O.o0o0OoOO.C6314BsUTWEAMAI;
import oOOO0O0O.o0oooo0O.C7136eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0o0Ooo0.Wja3o2vx62  reason: case insensitive filesystem */
public final class C6324Wja3o2vx62 extends C7136eyd3OXAZgV {
    private C6314BsUTWEAMAI binding;

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C8255OooO0o0.OooOOO0(layoutInflater, "inflater");
        View inflate = layoutInflater.inflate(R.layout.fragment_media_recovery, viewGroup, false);
        int i = R.id.imgImageToPdf;
        if (((AppCompatImageView) HISPj7KHQ7.OooOO0o(R.id.imgImageToPdf, inflate)) != null) {
            i = R.id.imgMergePdf;
            if (((AppCompatImageView) HISPj7KHQ7.OooOO0o(R.id.imgMergePdf, inflate)) != null) {
                i = R.id.imgPdfToImage;
                if (((AppCompatImageView) HISPj7KHQ7.OooOO0o(R.id.imgPdfToImage, inflate)) != null) {
                    i = R.id.imgSplitPdf;
                    if (((AppCompatImageView) HISPj7KHQ7.OooOO0o(R.id.imgSplitPdf, inflate)) != null) {
                        i = R.id.layoutImageToPdf;
                        ConstraintLayout constraintLayout = (ConstraintLayout) HISPj7KHQ7.OooOO0o(R.id.layoutImageToPdf, inflate);
                        if (constraintLayout != null) {
                            i = R.id.layoutMergePdf;
                            ConstraintLayout constraintLayout2 = (ConstraintLayout) HISPj7KHQ7.OooOO0o(R.id.layoutMergePdf, inflate);
                            if (constraintLayout2 != null) {
                                i = R.id.layoutPdfToImage;
                                ConstraintLayout constraintLayout3 = (ConstraintLayout) HISPj7KHQ7.OooOO0o(R.id.layoutPdfToImage, inflate);
                                if (constraintLayout3 != null) {
                                    i = R.id.layoutSplitPdf;
                                    ConstraintLayout constraintLayout4 = (ConstraintLayout) HISPj7KHQ7.OooOO0o(R.id.layoutSplitPdf, inflate);
                                    if (constraintLayout4 != null) {
                                        i = R.id.txtImageToPdf;
                                        if (((AppCompatTextView) HISPj7KHQ7.OooOO0o(R.id.txtImageToPdf, inflate)) != null) {
                                            i = R.id.txtMergePdf;
                                            if (((AppCompatTextView) HISPj7KHQ7.OooOO0o(R.id.txtMergePdf, inflate)) != null) {
                                                i = R.id.txtPdfToImage;
                                                if (((AppCompatTextView) HISPj7KHQ7.OooOO0o(R.id.txtPdfToImage, inflate)) != null) {
                                                    i = R.id.txtSplitPdf;
                                                    if (((AppCompatTextView) HISPj7KHQ7.OooOO0o(R.id.txtSplitPdf, inflate)) != null) {
                                                        C6314BsUTWEAMAI bsUTWEAMAI = new C6314BsUTWEAMAI((NestedScrollView) inflate, constraintLayout, constraintLayout2, constraintLayout3, constraintLayout4);
                                                        this.binding = bsUTWEAMAI;
                                                        NestedScrollView HISPj7KHQ7 = bsUTWEAMAI.HISPj7KHQ7();
                                                        C8255OooO0o0.OooOO0o(HISPj7KHQ7, "getRoot(...)");
                                                        return HISPj7KHQ7;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(inflate.getResources().getResourceName(i)));
    }

    public final void onViewCreated(View view, Bundle bundle) {
        C8255OooO0o0.OooOOO0(view, "view");
        super.onViewCreated(view, bundle);
        C6314BsUTWEAMAI bsUTWEAMAI = this.binding;
        if (bsUTWEAMAI != null) {
            ConstraintLayout constraintLayout = bsUTWEAMAI.HISPj7KHQ7;
            C8255OooO0o0.OooOO0o(constraintLayout, "layoutImageToPdf");
            com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(constraintLayout, new C6323HISPj7KHQ7(this, 0));
            ConstraintLayout constraintLayout2 = bsUTWEAMAI.eyd3OXAZgV;
            C8255OooO0o0.OooOO0o(constraintLayout2, "layoutPdfToImage");
            com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(constraintLayout2, new C6323HISPj7KHQ7(this, 1));
            ConstraintLayout constraintLayout3 = bsUTWEAMAI.DxDJysLV5r;
            C8255OooO0o0.OooOO0o(constraintLayout3, "layoutSplitPdf");
            com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(constraintLayout3, new C6323HISPj7KHQ7(this, 2));
            ConstraintLayout constraintLayout4 = bsUTWEAMAI.Wja3o2vx62;
            C8255OooO0o0.OooOO0o(constraintLayout4, "layoutMergePdf");
            com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(constraintLayout4, new C6323HISPj7KHQ7(this, 3));
            return;
        }
        C8255OooO0o0.Ooooo00("binding");
        throw null;
    }
}
