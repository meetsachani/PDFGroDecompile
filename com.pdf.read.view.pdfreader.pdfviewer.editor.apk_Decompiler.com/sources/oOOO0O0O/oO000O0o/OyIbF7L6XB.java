package oOOO0O0O.oO000O0O;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moloco.sdk.acm.db.eyd3OXAZgV;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.enums.DocumentType;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import oOOO0O0O.o00O00O.HISPj7KHQ7;
import oOOO0O0O.o00o000o.C2695HISPj7KHQ7;
import oOOO0O0O.o0oooo0O.C7132HISPj7KHQ7;
import oOOO0O0O.o0oooooo.C7184R7N8DF4OVS;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class OyIbF7L6XB extends C7132HISPj7KHQ7 {
    @Nullable
    private final cWbN6pumKk callback;
    @NotNull
    private final Context context;
    @NotNull
    private final DocumentType type;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public OyIbF7L6XB(Context context2, DocumentType documentType, cWbN6pumKk cwbn6pumkk) {
        super(context2, R.style.pdfOperationExecutorDialog);
        C8255OooO0o0.OooOOO0(context2, "context");
        C8255OooO0o0.OooOOO0(documentType, "type");
        this.context = context2;
        this.type = documentType;
        this.callback = cwbn6pumkk;
    }

    public static Unit DxDJysLV5r(OyIbF7L6XB oyIbF7L6XB, View view) {
        C8255OooO0o0.OooOOO0(view, "it");
        cWbN6pumKk cwbn6pumkk = oyIbF7L6XB.callback;
        if (cwbn6pumkk != null) {
            cwbn6pumkk.HISPj7KHQ7();
        }
        oyIbF7L6XB.dismiss();
        return Unit.INSTANCE;
    }

    public final C2695HISPj7KHQ7 HISPj7KHQ7() {
        View inflate = getLayoutInflater().inflate(R.layout.dialog_converter, (ViewGroup) null, false);
        int i = R.id.constConvertFree;
        ConstraintLayout constraintLayout = (ConstraintLayout) HISPj7KHQ7.OooOO0o(R.id.constConvertFree, inflate);
        if (constraintLayout != null) {
            i = R.id.imgAdShow;
            if (((AppCompatImageView) HISPj7KHQ7.OooOO0o(R.id.imgAdShow, inflate)) != null) {
                i = R.id.imgConverter;
                AppCompatImageView appCompatImageView = (AppCompatImageView) HISPj7KHQ7.OooOO0o(R.id.imgConverter, inflate);
                if (appCompatImageView != null) {
                    i = R.id.tvConvertFree;
                    if (((AppCompatTextView) HISPj7KHQ7.OooOO0o(R.id.tvConvertFree, inflate)) != null) {
                        i = R.id.tvDescription;
                        AppCompatTextView appCompatTextView = (AppCompatTextView) HISPj7KHQ7.OooOO0o(R.id.tvDescription, inflate);
                        if (appCompatTextView != null) {
                            i = R.id.tvTitle;
                            AppCompatTextView appCompatTextView2 = (AppCompatTextView) HISPj7KHQ7.OooOO0o(R.id.tvTitle, inflate);
                            if (appCompatTextView2 != null) {
                                return new C7184R7N8DF4OVS((ConstraintLayout) inflate, constraintLayout, appCompatImageView, appCompatTextView, appCompatTextView2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(inflate.getResources().getResourceName(i)));
    }

    public final void Wja3o2vx62() {
        ConstraintLayout constraintLayout;
        AppCompatTextView appCompatTextView;
        AppCompatTextView appCompatTextView2;
        AppCompatImageView appCompatImageView;
        AppCompatTextView appCompatTextView3;
        AppCompatTextView appCompatTextView4;
        AppCompatImageView appCompatImageView2;
        AppCompatTextView appCompatTextView5;
        AppCompatTextView appCompatTextView6;
        AppCompatImageView appCompatImageView3;
        AppCompatTextView appCompatTextView7;
        AppCompatTextView appCompatTextView8;
        AppCompatImageView appCompatImageView4;
        AppCompatTextView appCompatTextView9;
        AppCompatTextView appCompatTextView10;
        AppCompatImageView appCompatImageView5;
        if (((C7184R7N8DF4OVS) eyd3OXAZgV()) != null) {
            int i = SJowARcXwM.HISPj7KHQ7[this.type.ordinal()];
            if (i == 1) {
                C7184R7N8DF4OVS r7n8df4ovs = (C7184R7N8DF4OVS) eyd3OXAZgV();
                if (!(r7n8df4ovs == null || (appCompatImageView = r7n8df4ovs.Wja3o2vx62) == null)) {
                    appCompatImageView.setImageResource(R.drawable.img_pdf_to_image);
                }
                C7184R7N8DF4OVS r7n8df4ovs2 = (C7184R7N8DF4OVS) eyd3OXAZgV();
                if (!(r7n8df4ovs2 == null || (appCompatTextView2 = r7n8df4ovs2.DxDJysLV5r) == null)) {
                    appCompatTextView2.setText(this.context.getString(R.string.pdf_to_image_converter));
                }
                C7184R7N8DF4OVS r7n8df4ovs3 = (C7184R7N8DF4OVS) eyd3OXAZgV();
                if (!(r7n8df4ovs3 == null || (appCompatTextView = r7n8df4ovs3.eyd3OXAZgV) == null)) {
                    appCompatTextView.setText(this.context.getString(R.string.pdf_to_image_converter_des));
                }
            } else if (i == 2) {
                C7184R7N8DF4OVS r7n8df4ovs4 = (C7184R7N8DF4OVS) eyd3OXAZgV();
                if (!(r7n8df4ovs4 == null || (appCompatImageView2 = r7n8df4ovs4.Wja3o2vx62) == null)) {
                    appCompatImageView2.setImageResource(R.drawable.img_doc_to_pdf);
                }
                C7184R7N8DF4OVS r7n8df4ovs5 = (C7184R7N8DF4OVS) eyd3OXAZgV();
                if (!(r7n8df4ovs5 == null || (appCompatTextView4 = r7n8df4ovs5.DxDJysLV5r) == null)) {
                    appCompatTextView4.setText(this.context.getString(R.string.doc_to_pdf));
                }
                C7184R7N8DF4OVS r7n8df4ovs6 = (C7184R7N8DF4OVS) eyd3OXAZgV();
                if (!(r7n8df4ovs6 == null || (appCompatTextView3 = r7n8df4ovs6.eyd3OXAZgV) == null)) {
                    appCompatTextView3.setText(this.context.getString(R.string.doc_to_pdf_des));
                }
            } else if (i == 3) {
                C7184R7N8DF4OVS r7n8df4ovs7 = (C7184R7N8DF4OVS) eyd3OXAZgV();
                if (!(r7n8df4ovs7 == null || (appCompatImageView3 = r7n8df4ovs7.Wja3o2vx62) == null)) {
                    appCompatImageView3.setImageResource(R.drawable.img_xls_to_pdf);
                }
                C7184R7N8DF4OVS r7n8df4ovs8 = (C7184R7N8DF4OVS) eyd3OXAZgV();
                if (!(r7n8df4ovs8 == null || (appCompatTextView6 = r7n8df4ovs8.DxDJysLV5r) == null)) {
                    appCompatTextView6.setText(this.context.getString(R.string.xls_to_pdf));
                }
                C7184R7N8DF4OVS r7n8df4ovs9 = (C7184R7N8DF4OVS) eyd3OXAZgV();
                if (!(r7n8df4ovs9 == null || (appCompatTextView5 = r7n8df4ovs9.eyd3OXAZgV) == null)) {
                    appCompatTextView5.setText(this.context.getString(R.string.xls_to_pdf_des));
                }
            } else if (i == 4) {
                C7184R7N8DF4OVS r7n8df4ovs10 = (C7184R7N8DF4OVS) eyd3OXAZgV();
                if (!(r7n8df4ovs10 == null || (appCompatImageView4 = r7n8df4ovs10.Wja3o2vx62) == null)) {
                    appCompatImageView4.setImageResource(R.drawable.img_ppt_to_pdf);
                }
                C7184R7N8DF4OVS r7n8df4ovs11 = (C7184R7N8DF4OVS) eyd3OXAZgV();
                if (!(r7n8df4ovs11 == null || (appCompatTextView8 = r7n8df4ovs11.DxDJysLV5r) == null)) {
                    appCompatTextView8.setText(this.context.getString(R.string.ppt_to_pdf));
                }
                C7184R7N8DF4OVS r7n8df4ovs12 = (C7184R7N8DF4OVS) eyd3OXAZgV();
                if (!(r7n8df4ovs12 == null || (appCompatTextView7 = r7n8df4ovs12.eyd3OXAZgV) == null)) {
                    appCompatTextView7.setText(this.context.getString(R.string.ppt_to_pdf_des));
                }
            } else if (i == 5) {
                C7184R7N8DF4OVS r7n8df4ovs13 = (C7184R7N8DF4OVS) eyd3OXAZgV();
                if (!(r7n8df4ovs13 == null || (appCompatImageView5 = r7n8df4ovs13.Wja3o2vx62) == null)) {
                    appCompatImageView5.setImageResource(R.drawable.img_txt_to_pdf);
                }
                C7184R7N8DF4OVS r7n8df4ovs14 = (C7184R7N8DF4OVS) eyd3OXAZgV();
                if (!(r7n8df4ovs14 == null || (appCompatTextView10 = r7n8df4ovs14.DxDJysLV5r) == null)) {
                    appCompatTextView10.setText(this.context.getString(R.string.txt_to_pdf));
                }
                C7184R7N8DF4OVS r7n8df4ovs15 = (C7184R7N8DF4OVS) eyd3OXAZgV();
                if (!(r7n8df4ovs15 == null || (appCompatTextView9 = r7n8df4ovs15.eyd3OXAZgV) == null)) {
                    appCompatTextView9.setText(this.context.getString(R.string.txt_to_pdf_des));
                }
            } else {
                throw new NoWhenBranchMatchedException();
            }
            C7184R7N8DF4OVS r7n8df4ovs16 = (C7184R7N8DF4OVS) eyd3OXAZgV();
            if (r7n8df4ovs16 != null && (constraintLayout = r7n8df4ovs16.HISPj7KHQ7) != null) {
                com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(constraintLayout, new eyd3OXAZgV(this, 17));
            }
        }
    }
}
