package oOOO0O0O.oO000O0O;

import android.content.Intent;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import com.google.android.material.imageview.ShapeableImageView;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import kotlin.Unit;
import oOOO0O0O.Oooo0.DxDJysLV5r;
import oOOO0O0O.o00O00O.HISPj7KHQ7;
import oOOO0O0O.o00o000o.C2695HISPj7KHQ7;
import oOOO0O0O.o00oO0o.C3038OoooO;
import oOOO0O0O.o0oooo0O.C7132HISPj7KHQ7;
import oOOO0O0O.o0oooooo.C7159OooO0oo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class OooOOO extends C7132HISPj7KHQ7 {
    @NotNull
    private final String defaultPackage;
    @Nullable
    private final DxDJysLV5r defaultSetLauncher;
    @NotNull
    private final String fileType;
    @NotNull
    private final FragmentActivity mContext;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public OooOOO(FragmentActivity fragmentActivity, String str, String str2, DxDJysLV5r dxDJysLV5r) {
        super(fragmentActivity, R.style.applicationDialog);
        C8255OooO0o0.OooOOO0(fragmentActivity, "mContext");
        C8255OooO0o0.OooOOO0(str, "fileType");
        C8255OooO0o0.OooOOO0(str2, "defaultPackage");
        this.mContext = fragmentActivity;
        this.fileType = str;
        this.defaultPackage = str2;
        this.defaultSetLauncher = dxDJysLV5r;
    }

    public static Unit DxDJysLV5r(OooOOO oooOOO, View view) {
        C8255OooO0o0.OooOOO0(view, "it");
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.parse("package:" + oooOOO.defaultPackage));
        intent.putExtra("fileType", oooOOO.fileType);
        DxDJysLV5r dxDJysLV5r = oooOOO.defaultSetLauncher;
        if (dxDJysLV5r != null) {
            dxDJysLV5r.Wja3o2vx62(intent);
        }
        oooOOO.dismiss();
        return Unit.INSTANCE;
    }

    public final C2695HISPj7KHQ7 HISPj7KHQ7() {
        View inflate = getLayoutInflater().inflate(R.layout.dialog_reset_default_app, (ViewGroup) null, false);
        int i = R.id.clPdfTitle;
        if (((ConstraintLayout) HISPj7KHQ7.OooOO0o(R.id.clPdfTitle, inflate)) != null) {
            i = R.id.discardMsg;
            if (((AppCompatTextView) HISPj7KHQ7.OooOO0o(R.id.discardMsg, inflate)) != null) {
                i = R.id.discardMsg2;
                if (((AppCompatTextView) HISPj7KHQ7.OooOO0o(R.id.discardMsg2, inflate)) != null) {
                    i = R.id.ivBannerSetDefault;
                    if (((AppCompatImageView) HISPj7KHQ7.OooOO0o(R.id.ivBannerSetDefault, inflate)) != null) {
                        i = R.id.ivIcon;
                        if (((ShapeableImageView) HISPj7KHQ7.OooOO0o(R.id.ivIcon, inflate)) != null) {
                            i = R.id.layoutLinear;
                            if (((LinearLayoutCompat) HISPj7KHQ7.OooOO0o(R.id.layoutLinear, inflate)) != null) {
                                i = R.id.llBottomLay;
                                if (((LinearLayoutCompat) HISPj7KHQ7.OooOO0o(R.id.llBottomLay, inflate)) != null) {
                                    i = R.id.tvLater;
                                    AppCompatTextView appCompatTextView = (AppCompatTextView) HISPj7KHQ7.OooOO0o(R.id.tvLater, inflate);
                                    if (appCompatTextView != null) {
                                        i = R.id.tvReset;
                                        AppCompatTextView appCompatTextView2 = (AppCompatTextView) HISPj7KHQ7.OooOO0o(R.id.tvReset, inflate);
                                        if (appCompatTextView2 != null) {
                                            i = R.id.txtDiscardTitle;
                                            if (((AppCompatTextView) HISPj7KHQ7.OooOO0o(R.id.txtDiscardTitle, inflate)) != null) {
                                                return new C7159OooO0oo((LinearLayoutCompat) inflate, appCompatTextView, appCompatTextView2);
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

    public final void Wja3o2vx62() {
        Window window = getWindow();
        if (window != null) {
            window.setLayout(-1, -2);
        }
        if (window != null) {
            C3038OoooO.OooOO0o(window, 0);
        }
        if (window != null) {
            window.setGravity(80);
        }
        if (window != null) {
            window.setDimAmount(0.5f);
        }
        C7159OooO0oo oooO0oo = (C7159OooO0oo) eyd3OXAZgV();
        if (oooO0oo != null) {
            AppCompatTextView appCompatTextView = oooO0oo.HISPj7KHQ7;
            C8255OooO0o0.OooOO0o(appCompatTextView, "tvLater");
            com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(appCompatTextView, new OooOOO0(this, 0));
            AppCompatTextView appCompatTextView2 = oooO0oo.Wja3o2vx62;
            C8255OooO0o0.OooOO0o(appCompatTextView2, "tvReset");
            com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(appCompatTextView2, new OooOOO0(this, 1));
        }
    }
}
