package oOOO0O0O.oO000O0O;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.model.Quadruple;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import oOOO0O0O.o00O00O.HISPj7KHQ7;
import oOOO0O0O.o00o000o.C2695HISPj7KHQ7;
import oOOO0O0O.o0oo0OoO.C6585OooO0o0;
import oOOO0O0O.o0oooo0O.C7134Wja3o2vx62;
import oOOO0O0O.o0oooooo.C7180OooOooO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class OooO extends C7134Wja3o2vx62 {
    @NotNull
    private final Function0<Unit> exitCallback;
    @Nullable
    private Quadruple<String, String, String, String> pendingTexts;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public OooO(Context context, Function0 function0) {
        super(context);
        C8255OooO0o0.OooOOO0(context, "mContext");
        this.exitCallback = function0;
    }

    public static Unit OooO0oo(OooO oooO, View view) {
        C8255OooO0o0.OooOOO0(view, "it");
        if (oooO.isShowing()) {
            oooO.dismiss();
        }
        oooO.exitCallback.invoke();
        return Unit.INSTANCE;
    }

    public final void OooO(String str, String str2, String str3, String str4) {
        C8255OooO0o0.OooOOO0(str, "title");
        C8255OooO0o0.OooOOO0(str2, "message");
        C8255OooO0o0.OooOOO0(str3, "positiveBtn");
        C8255OooO0o0.OooOOO0(str4, "negativeBtn");
        this.pendingTexts = new Quadruple<>(str, str2, str3, str4);
        C7180OooOooO oooOooO = (C7180OooOooO) OooO0o();
        if (oooOooO != null) {
            oooOooO.DxDJysLV5r.setText(str);
            oooOooO.eyd3OXAZgV.setText(str2);
            oooOooO.Wja3o2vx62.setText(str3);
            oooOooO.HISPj7KHQ7.setText(str4);
        }
    }

    public final C2695HISPj7KHQ7 OooO0o0() {
        View inflate = getLayoutInflater().inflate(R.layout.leave_between_proccess_dialog, (ViewGroup) null, false);
        int i = R.id.btnCancel;
        AppCompatTextView appCompatTextView = (AppCompatTextView) HISPj7KHQ7.OooOO0o(R.id.btnCancel, inflate);
        if (appCompatTextView != null) {
            i = R.id.btnDelete;
            AppCompatTextView appCompatTextView2 = (AppCompatTextView) HISPj7KHQ7.OooOO0o(R.id.btnDelete, inflate);
            if (appCompatTextView2 != null) {
                i = R.id.iconWarning;
                if (((ImageView) HISPj7KHQ7.OooOO0o(R.id.iconWarning, inflate)) != null) {
                    i = R.id.layoutLinear;
                    if (((LinearLayout) HISPj7KHQ7.OooOO0o(R.id.layoutLinear, inflate)) != null) {
                        i = R.id.tvMessage;
                        TextView textView = (TextView) HISPj7KHQ7.OooOO0o(R.id.tvMessage, inflate);
                        if (textView != null) {
                            i = R.id.tvTitle;
                            TextView textView2 = (TextView) HISPj7KHQ7.OooOO0o(R.id.tvTitle, inflate);
                            if (textView2 != null) {
                                return new C7180OooOooO((ConstraintLayout) inflate, appCompatTextView, appCompatTextView2, textView, textView2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(inflate.getResources().getResourceName(i)));
    }

    public final void onCreate(Bundle bundle) {
        C7180OooOooO oooOooO;
        TextView textView;
        super.onCreate(bundle);
        setCancelable(false);
        setCanceledOnTouchOutside(false);
        setOnDismissListener(this);
        C7180OooOooO oooOooO2 = (C7180OooOooO) OooO0o();
        if (oooOooO2 != null) {
            AppCompatTextView appCompatTextView = oooOooO2.Wja3o2vx62;
            C8255OooO0o0.OooOO0o(appCompatTextView, "btnDelete");
            com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(appCompatTextView, new C7202OooO0oo(this, 0));
            AppCompatTextView appCompatTextView2 = oooOooO2.HISPj7KHQ7;
            C8255OooO0o0.OooOO0o(appCompatTextView2, "btnCancel");
            com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(appCompatTextView2, new C7202OooO0oo(this, 1));
        }
        Quadruple<String, String, String, String> quadruple = this.pendingTexts;
        if (quadruple != null && (oooOooO = (C7180OooOooO) OooO0o()) != null && (textView = oooOooO.DxDJysLV5r) != null) {
            textView.post(new C6585OooO0o0(29, this, quadruple));
        }
    }

    public final void onDismiss(DialogInterface dialogInterface) {
        OooO0oO((C2695HISPj7KHQ7) null);
    }
}
