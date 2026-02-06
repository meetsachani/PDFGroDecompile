package oOOO0O0O.oO000O0O;

import android.app.Dialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import kotlin.jvm.functions.Function0;
import oOOO0O0O.o00O00O.HISPj7KHQ7;
import oOOO0O0O.o00oO0o.C3038OoooO;
import oOOO0O0O.o0oooooo.C7148BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO000O0O.OooOOoo  reason: case insensitive filesystem */
public final class C7207OooOOoo extends Dialog {
    @NotNull
    private final C7148BsUTWEAMAI binding;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C7207OooOOoo(Context context, Function0 function0, Function0 function02) {
        super(context);
        C8255OooO0o0.OooOOO0(context, "context");
        View inflate = LayoutInflater.from(context).inflate(R.layout.dialog_confirm_search, (ViewGroup) null, false);
        int i = R.id.layoutLinear;
        if (((LinearLayout) HISPj7KHQ7.OooOO0o(R.id.layoutLinear, inflate)) != null) {
            i = R.id.tvContinue;
            AppCompatTextView appCompatTextView = (AppCompatTextView) HISPj7KHQ7.OooOO0o(R.id.tvContinue, inflate);
            if (appCompatTextView != null) {
                i = R.id.tvDescription;
                if (((TextView) HISPj7KHQ7.OooOO0o(R.id.tvDescription, inflate)) != null) {
                    i = R.id.tvStop;
                    AppCompatTextView appCompatTextView2 = (AppCompatTextView) HISPj7KHQ7.OooOO0o(R.id.tvStop, inflate);
                    if (appCompatTextView2 != null) {
                        i = R.id.tvTitleDialog;
                        if (((TextView) HISPj7KHQ7.OooOO0o(R.id.tvTitleDialog, inflate)) != null) {
                            C7148BsUTWEAMAI bsUTWEAMAI = new C7148BsUTWEAMAI((ConstraintLayout) inflate, appCompatTextView, appCompatTextView2);
                            this.binding = bsUTWEAMAI;
                            setContentView(bsUTWEAMAI.HISPj7KHQ7());
                            Window window = getWindow();
                            window.getClass();
                            Window window2 = getWindow();
                            if (window2 != null) {
                                C3038OoooO.OooOO0o(window2, 0);
                            }
                            window.setLayout(-1, -2);
                            com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(appCompatTextView, new C7205OooOOo(function0, this, 0));
                            com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(appCompatTextView2, new C7205OooOOo(function02, this, 1));
                            return;
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(inflate.getResources().getResourceName(i)));
    }
}
