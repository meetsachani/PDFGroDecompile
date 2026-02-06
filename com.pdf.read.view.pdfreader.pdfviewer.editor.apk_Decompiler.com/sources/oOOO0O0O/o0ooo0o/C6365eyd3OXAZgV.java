package oOOO0O0O.o0oOo0o;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import oOOO0O0O.o00O00O.HISPj7KHQ7;
import oOOO0O0O.o00o000o.C2695HISPj7KHQ7;
import oOOO0O0O.o00oO0o.C3038OoooO;
import oOOO0O0O.o0oOo0O.C6347Wja3o2vx62;
import oOOO0O0O.o0oOo0OO.C6350DxDJysLV5r;
import oOOO0O0O.o0oOoO0.C6373Wja3o2vx62;
import oOOO0O0O.o0oooo0O.C7134Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.o0oOo0o.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C6365eyd3OXAZgV extends C7134Wja3o2vx62 {
    @NotNull
    private final Function0<Unit> exitCallback;
    @NotNull
    private final Context mContext;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C6365eyd3OXAZgV(Context context, C6350DxDJysLV5r dxDJysLV5r) {
        super(context);
        C8255OooO0o0.OooOOO0(context, "mContext");
        this.mContext = context;
        this.exitCallback = dxDJysLV5r;
    }

    public static Unit OooO(C6365eyd3OXAZgV eyd3oxazgv, View view) {
        C8255OooO0o0.OooOOO0(view, "it");
        Function3 HISPj7KHQ7 = C6373Wja3o2vx62.HISPj7KHQ7();
        String string = eyd3oxazgv.mContext.getString(R.string.exit);
        C8255OooO0o0.OooOO0o(string, "getString(...)");
        HISPj7KHQ7.invoke(string, new Bundle(), Boolean.FALSE);
        if (eyd3oxazgv.isShowing()) {
            eyd3oxazgv.dismiss();
        }
        eyd3oxazgv.exitCallback.invoke();
        return Unit.INSTANCE;
    }

    public static Unit OooO0oo(C6365eyd3OXAZgV eyd3oxazgv, View view) {
        C8255OooO0o0.OooOOO0(view, "it");
        Function3 HISPj7KHQ7 = C6373Wja3o2vx62.HISPj7KHQ7();
        String string = eyd3oxazgv.mContext.getString(R.string.cancel);
        C8255OooO0o0.OooOO0o(string, "getString(...)");
        HISPj7KHQ7.invoke(string, new Bundle(), Boolean.FALSE);
        if (eyd3oxazgv.isShowing()) {
            eyd3oxazgv.dismiss();
        }
        return Unit.INSTANCE;
    }

    public final C2695HISPj7KHQ7 OooO0o0() {
        View inflate = LayoutInflater.from(this.mContext).inflate(R.layout.dialog_exit_feedback, (ViewGroup) null, false);
        int i = R.id.btnExit;
        AppCompatTextView appCompatTextView = (AppCompatTextView) HISPj7KHQ7.OooOO0o(R.id.btnExit, inflate);
        if (appCompatTextView != null) {
            i = R.id.discardMsg;
            if (((AppCompatTextView) HISPj7KHQ7.OooOO0o(R.id.discardMsg, inflate)) != null) {
                i = R.id.imgDialogLine;
                View OooOO0o = HISPj7KHQ7.OooOO0o(R.id.imgDialogLine, inflate);
                if (OooOO0o != null) {
                    i = R.id.layout;
                    if (((LinearLayoutCompat) HISPj7KHQ7.OooOO0o(R.id.layout, inflate)) != null) {
                        i = R.id.layoutLinear;
                        if (((ConstraintLayout) HISPj7KHQ7.OooOO0o(R.id.layoutLinear, inflate)) != null) {
                            i = R.id.tvCancel;
                            AppCompatTextView appCompatTextView2 = (AppCompatTextView) HISPj7KHQ7.OooOO0o(R.id.tvCancel, inflate);
                            if (appCompatTextView2 != null) {
                                i = R.id.txtDiscardTitle;
                                if (((AppCompatTextView) HISPj7KHQ7.OooOO0o(R.id.txtDiscardTitle, inflate)) != null) {
                                    return new C6347Wja3o2vx62(OooOO0o, appCompatTextView, appCompatTextView2, (ConstraintLayout) inflate);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(inflate.getResources().getResourceName(i)));
    }

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            window.setLayout(-1, -2);
        }
        Window window2 = getWindow();
        if (window2 != null) {
            C3038OoooO.OooOO0o(window2, 0);
        }
        Window window3 = getWindow();
        if (window3 != null) {
            window3.setGravity(80);
        }
        setCanceledOnTouchOutside(false);
        setOnDismissListener(this);
        C6347Wja3o2vx62 wja3o2vx62 = (C6347Wja3o2vx62) OooO0o();
        if (wja3o2vx62 != null) {
            AppCompatTextView appCompatTextView = wja3o2vx62.HISPj7KHQ7;
            C8255OooO0o0.OooOO0o(appCompatTextView, "btnExit");
            com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(appCompatTextView, new C6364Wja3o2vx62(this, 0));
            AppCompatTextView appCompatTextView2 = wja3o2vx62.eyd3OXAZgV;
            C8255OooO0o0.OooOO0o(appCompatTextView2, "tvCancel");
            com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(appCompatTextView2, new C6364Wja3o2vx62(this, 1));
        }
    }

    public final void onDismiss(DialogInterface dialogInterface) {
        OooO0oO((C2695HISPj7KHQ7) null);
    }
}
