package oOOO0O0O.o0oo00oO;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.fragment.app.FragmentActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import oOOO0O0O.o000OOO.eyd3OXAZgV;
import oOOO0O0O.o000OOo0.Wja3o2vx62;
import oOOO0O0O.o00O00O.HISPj7KHQ7;
import oOOO0O0O.o00o000o.C2695HISPj7KHQ7;
import oOOO0O0O.o0oOoOOo.C6378HISPj7KHQ7;
import oOOO0O0O.o0oOoOoO.C6396OooO0O0;
import oOOO0O0O.o0oooo0O.C7134Wja3o2vx62;
import org.jetbrains.annotations.NotNull;

public final class OooO0O0 extends C7134Wja3o2vx62 {
    @NotNull
    private Activity mContext;

    public OooO0O0(FragmentActivity fragmentActivity) {
        super(fragmentActivity);
        this.mContext = fragmentActivity;
    }

    public final C2695HISPj7KHQ7 OooO0o0() {
        View inflate = getLayoutInflater().inflate(R.layout.dialog_permission_required, (ViewGroup) null, false);
        int i = R.id.android_11_guide;
        if (((Group) HISPj7KHQ7.OooOO0o(R.id.android_11_guide, inflate)) != null) {
            i = R.id.bg_11_guide;
            View OooOO0o = HISPj7KHQ7.OooOO0o(R.id.bg_11_guide, inflate);
            if (OooOO0o != null) {
                i = R.id.cl_desc;
                if (((ConstraintLayout) HISPj7KHQ7.OooOO0o(R.id.cl_desc, inflate)) != null) {
                    ConstraintLayout constraintLayout = (ConstraintLayout) inflate;
                    i = R.id.tv_11_guide;
                    AppCompatTextView appCompatTextView = (AppCompatTextView) HISPj7KHQ7.OooOO0o(R.id.tv_11_guide, inflate);
                    if (appCompatTextView != null) {
                        i = R.id.tv_desc;
                        if (((AppCompatTextView) HISPj7KHQ7.OooOO0o(R.id.tv_desc, inflate)) != null) {
                            i = R.id.tv_ok;
                            AppCompatTextView appCompatTextView2 = (AppCompatTextView) HISPj7KHQ7.OooOO0o(R.id.tv_ok, inflate);
                            if (appCompatTextView2 != null) {
                                i = R.id.tv_sub;
                                if (((AppCompatTextView) HISPj7KHQ7.OooOO0o(R.id.tv_sub, inflate)) != null) {
                                    i = R.id.tv_title;
                                    if (((AppCompatTextView) HISPj7KHQ7.OooOO0o(R.id.tv_title, inflate)) != null) {
                                        i = R.id.view;
                                        View OooOO0o2 = HISPj7KHQ7.OooOO0o(R.id.view, inflate);
                                        if (OooOO0o2 != null) {
                                            return new C6396OooO0O0(constraintLayout, OooOO0o, appCompatTextView, appCompatTextView2, OooOO0o2);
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

    public final void OooO0oo() {
        Activity activity = this.mContext;
        if (Build.VERSION.SDK_INT >= 30) {
            try {
                Intent intent = new Intent("android.settings.MANAGE_APP_ALL_FILES_ACCESS_PERMISSION");
                intent.addCategory("android.intent.category.DEFAULT");
                String packageName = activity.getApplicationContext().getPackageName();
                intent.setData(Uri.parse("package:" + packageName));
                activity.startActivityForResult(intent, C6378HISPj7KHQ7.HISPj7KHQ7);
            } catch (Exception unused) {
                Intent intent2 = new Intent();
                intent2.setAction("android.settings.MANAGE_ALL_FILES_ACCESS_PERMISSION");
                activity.startActivityForResult(intent2, C6378HISPj7KHQ7.HISPj7KHQ7);
            }
        } else if (Wja3o2vx62.checkSelfPermission(activity, "android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
            eyd3OXAZgV.HISPj7KHQ7(activity, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, C6378HISPj7KHQ7.Wja3o2vx62);
        }
        dismiss();
    }

    public final void onCreate(Bundle bundle) {
        AppCompatTextView appCompatTextView;
        AppCompatTextView appCompatTextView2;
        super.onCreate(bundle);
        C6396OooO0O0 oooO0O0 = (C6396OooO0O0) OooO0o();
        if (!(oooO0O0 == null || (appCompatTextView2 = oooO0O0.eyd3OXAZgV) == null)) {
            com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(appCompatTextView2, new OooO00o(this, 0));
        }
        C6396OooO0O0 oooO0O02 = (C6396OooO0O0) OooO0o();
        if (oooO0O02 != null && (appCompatTextView = oooO0O02.Wja3o2vx62) != null) {
            com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(appCompatTextView, new OooO00o(this, 1));
        }
    }
}
