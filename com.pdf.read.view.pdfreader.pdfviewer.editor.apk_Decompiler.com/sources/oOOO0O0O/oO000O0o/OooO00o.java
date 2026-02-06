package oOOO0O0O.oO000O0O;

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moloco.sdk.acm.db.eyd3OXAZgV;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import oOOO0O0O.o00O00O.HISPj7KHQ7;
import oOOO0O0O.o0oooooo.C7185SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.Nullable;

public final class OooO00o extends Dialog {
    @Nullable
    private final String fileName;
    @Nullable
    private C7185SJowARcXwM mBinding;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public OooO00o(Context context, String str) {
        super(context);
        C8255OooO0o0.OooOOO0(context, "context");
        this.fileName = str;
    }

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        View inflate = getLayoutInflater().inflate(R.layout.dialog_file_corrupt, (ViewGroup) null, false);
        ConstraintLayout constraintLayout = (ConstraintLayout) inflate;
        int i = R.id.imgFileCorrupted;
        if (((ImageView) HISPj7KHQ7.OooOO0o(R.id.imgFileCorrupted, inflate)) != null) {
            i = R.id.tvOkay;
            AppCompatTextView appCompatTextView = (AppCompatTextView) HISPj7KHQ7.OooOO0o(R.id.tvOkay, inflate);
            if (appCompatTextView != null) {
                i = R.id.txtFileCorrupted;
                if (((TextView) HISPj7KHQ7.OooOO0o(R.id.txtFileCorrupted, inflate)) != null) {
                    i = R.id.txtFileCorruptedSubTitle;
                    TextView textView = (TextView) HISPj7KHQ7.OooOO0o(R.id.txtFileCorruptedSubTitle, inflate);
                    if (textView != null) {
                        C7185SJowARcXwM sJowARcXwM = new C7185SJowARcXwM(constraintLayout, appCompatTextView, textView);
                        this.mBinding = sJowARcXwM;
                        ConstraintLayout HISPj7KHQ7 = sJowARcXwM.HISPj7KHQ7();
                        if (HISPj7KHQ7 != null) {
                            setContentView(HISPj7KHQ7);
                            C7185SJowARcXwM sJowARcXwM2 = this.mBinding;
                            if (sJowARcXwM2 != null) {
                                sJowARcXwM2.Wja3o2vx62.setText(this.fileName);
                                AppCompatTextView appCompatTextView2 = sJowARcXwM2.HISPj7KHQ7;
                                C8255OooO0o0.OooOO0o(appCompatTextView2, "tvOkay");
                                com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(appCompatTextView2, new eyd3OXAZgV(this, 18));
                            }
                            Window window = getWindow();
                            if (window != null) {
                                window.setLayout(-1, -2);
                                window.setBackgroundDrawable(new ColorDrawable(0));
                                window.setGravity(17);
                                window.setDimAmount(0.5f);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(inflate.getResources().getResourceName(i)));
    }
}
