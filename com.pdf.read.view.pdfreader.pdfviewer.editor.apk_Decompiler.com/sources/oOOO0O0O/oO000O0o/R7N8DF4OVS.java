package oOOO0O0O.oO000O0O;

import android.app.Dialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import kotlin.Unit;
import oOOO0O0O.o00O00O.HISPj7KHQ7;
import oOOO0O0O.o0oooooo.C7149DxDJysLV5r;
import oOOO0O0O.oO000.Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class R7N8DF4OVS extends Dialog {
    @NotNull
    private final C7149DxDJysLV5r binding;
    @Nullable
    private final Wja3o2vx62 listener;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public R7N8DF4OVS(Context context, Wja3o2vx62 wja3o2vx62) {
        super(context);
        C8255OooO0o0.OooOOO0(context, "context");
        View inflate = LayoutInflater.from(context).inflate(R.layout.dialog_confirm_delete, (ViewGroup) null, false);
        int i = R.id.btnCancel;
        AppCompatTextView appCompatTextView = (AppCompatTextView) HISPj7KHQ7.OooOO0o(R.id.btnCancel, inflate);
        if (appCompatTextView != null) {
            i = R.id.btnDelete;
            AppCompatTextView appCompatTextView2 = (AppCompatTextView) HISPj7KHQ7.OooOO0o(R.id.btnDelete, inflate);
            if (appCompatTextView2 != null) {
                i = R.id.layoutLinear;
                if (((LinearLayout) HISPj7KHQ7.OooOO0o(R.id.layoutLinear, inflate)) != null) {
                    i = R.id.tvDescription;
                    if (((TextView) HISPj7KHQ7.OooOO0o(R.id.tvDescription, inflate)) != null) {
                        i = R.id.tvTitleDialog;
                        if (((TextView) HISPj7KHQ7.OooOO0o(R.id.tvTitleDialog, inflate)) != null) {
                            C7149DxDJysLV5r dxDJysLV5r = new C7149DxDJysLV5r((ConstraintLayout) inflate, appCompatTextView, appCompatTextView2);
                            this.binding = dxDJysLV5r;
                            setContentView(dxDJysLV5r.HISPj7KHQ7());
                            this.listener = wja3o2vx62;
                            com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(appCompatTextView2, new BsUTWEAMAI(this, 0));
                            com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(appCompatTextView, new BsUTWEAMAI(this, 1));
                            return;
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(inflate.getResources().getResourceName(i)));
    }

    public static Unit HISPj7KHQ7(R7N8DF4OVS r7n8df4ovs, View view) {
        C8255OooO0o0.OooOOO0(view, "it");
        Wja3o2vx62 wja3o2vx62 = r7n8df4ovs.listener;
        if (wja3o2vx62 != null) {
            wja3o2vx62.eyd3OXAZgV();
            r7n8df4ovs.dismiss();
        }
        r7n8df4ovs.dismiss();
        return Unit.INSTANCE;
    }
}
