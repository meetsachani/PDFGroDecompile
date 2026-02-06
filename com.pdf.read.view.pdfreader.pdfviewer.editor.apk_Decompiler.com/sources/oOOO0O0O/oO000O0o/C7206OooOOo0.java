package oOOO0O0O.oO000O0O;

import android.app.Dialog;
import android.content.Context;
import android.text.Html;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import kotlin.Unit;
import oOOO0O0O.o00O00O.HISPj7KHQ7;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0oooooo.C7151OooO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.oO000O0O.OooOOo0  reason: case insensitive filesystem */
public final class C7206OooOOo0 extends Dialog {
    @NotNull
    private final C7151OooO binding;
    @Nullable
    private final C7204OooOOOo listener;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C7206OooOOo0(Context context, C7204OooOOOo oooOOOo) {
        super(context);
        C8255OooO0o0.OooOOO0(context, "context");
        View inflate = LayoutInflater.from(context).inflate(R.layout.dialog_save_warning, (ViewGroup) null, false);
        int i = R.id.iconWarning;
        if (((AppCompatImageView) HISPj7KHQ7.OooOO0o(R.id.iconWarning, inflate)) != null) {
            i = R.id.layoutLinear;
            if (((LinearLayout) HISPj7KHQ7.OooOO0o(R.id.layoutLinear, inflate)) != null) {
                i = R.id.tvContinueEditing;
                AppCompatTextView appCompatTextView = (AppCompatTextView) HISPj7KHQ7.OooOO0o(R.id.tvContinueEditing, inflate);
                if (appCompatTextView != null) {
                    i = R.id.tvDescription;
                    if (((TextView) HISPj7KHQ7.OooOO0o(R.id.tvDescription, inflate)) != null) {
                        i = R.id.tvDiscard;
                        AppCompatTextView appCompatTextView2 = (AppCompatTextView) HISPj7KHQ7.OooOO0o(R.id.tvDiscard, inflate);
                        if (appCompatTextView2 != null) {
                            i = R.id.tvSave;
                            AppCompatTextView appCompatTextView3 = (AppCompatTextView) HISPj7KHQ7.OooOO0o(R.id.tvSave, inflate);
                            if (appCompatTextView3 != null) {
                                i = R.id.tvTitleDialog;
                                if (((TextView) HISPj7KHQ7.OooOO0o(R.id.tvTitleDialog, inflate)) != null) {
                                    C7151OooO oooO = new C7151OooO((ConstraintLayout) inflate, appCompatTextView, appCompatTextView2, appCompatTextView3);
                                    this.binding = oooO;
                                    setContentView(oooO.HISPj7KHQ7());
                                    this.listener = oooOOOo;
                                    appCompatTextView2.setText(Html.fromHtml(C3607eyd3OXAZgV.OooOo0o(R.string.sodk_editor_discard, context), appCompatTextView2.getPaintFlags() | 8));
                                    com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(appCompatTextView3, new OooOOOO(this, oooOOOo));
                                    com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(appCompatTextView2, new OooOOOO(oooOOOo, this, 1));
                                    com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(appCompatTextView, new OooOOOO(oooOOOo, this, 2));
                                    return;
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(inflate.getResources().getResourceName(i)));
    }

    public static Unit HISPj7KHQ7(C7206OooOOo0 oooOOo0, C7204OooOOOo oooOOOo, View view) {
        C8255OooO0o0.OooOOO0(view, "it");
        if (oooOOo0.listener != null) {
            oooOOOo.onSave();
            oooOOo0.dismiss();
        }
        oooOOo0.dismiss();
        return Unit.INSTANCE;
    }
}
