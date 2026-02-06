package oOOO0O0O.oO000O0O;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moloco.sdk.acm.db.eyd3OXAZgV;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import oOOO0O0O.o00o000o.C2695HISPj7KHQ7;
import oOOO0O0O.o0O00000.HISPj7KHQ7;
import oOOO0O0O.o0oooo0O.C7134Wja3o2vx62;
import oOOO0O0O.o0oooooo.C7162OooOO0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class OooO0O0 extends C7134Wja3o2vx62 {
    @NotNull
    private final Function0<Unit> callback;
    @NotNull
    private final Context mContext;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public OooO0O0(Context context, HISPj7KHQ7 hISPj7KHQ7) {
        super(context);
        C8255OooO0o0.OooOOO0(context, "mContext");
        this.mContext = context;
        this.callback = hISPj7KHQ7;
    }

    public static Unit OooO0oo(OooO0O0 oooO0O0, View view) {
        C8255OooO0o0.OooOOO0(view, "it");
        oooO0O0.callback.invoke();
        oooO0O0.dismiss();
        return Unit.INSTANCE;
    }

    public final C2695HISPj7KHQ7 OooO0o0() {
        View inflate = getLayoutInflater().inflate(R.layout.file_permission_dialog, (ViewGroup) null, false);
        int i = R.id.btnAllowAccess;
        AppCompatTextView appCompatTextView = (AppCompatTextView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.btnAllowAccess, inflate);
        if (appCompatTextView != null) {
            i = R.id.imgDialogLine;
            if (((AppCompatImageView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.imgDialogLine, inflate)) != null) {
                i = R.id.ivPermissionIcon;
                if (((AppCompatImageView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.ivPermissionIcon, inflate)) != null) {
                    i = R.id.tvDescription;
                    if (((AppCompatTextView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.tvDescription, inflate)) != null) {
                        i = R.id.tvTitleDialog;
                        if (((AppCompatTextView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.tvTitleDialog, inflate)) != null) {
                            return new C7162OooOO0o((ConstraintLayout) inflate, appCompatTextView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(inflate.getResources().getResourceName(i)));
    }

    public final void onCreate(Bundle bundle) {
        AppCompatTextView appCompatTextView;
        super.onCreate(bundle);
        C7162OooOO0o oooOO0o = (C7162OooOO0o) OooO0o();
        if (oooOO0o != null && (appCompatTextView = oooOO0o.HISPj7KHQ7) != null) {
            com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(appCompatTextView, new eyd3OXAZgV(this, 19));
        }
    }
}
