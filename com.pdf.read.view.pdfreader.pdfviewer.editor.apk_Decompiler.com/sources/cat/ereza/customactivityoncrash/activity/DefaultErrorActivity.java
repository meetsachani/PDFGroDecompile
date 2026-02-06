package cat.ereza.customactivityoncrash.activity;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Process;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import cat.ereza.customactivityoncrash.config.CaocConfig;
import com.moloco.sdk.acm.db.eyd3OXAZgV;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.activity.ParentBaseActivity;
import kotlin.Unit;
import oOOO0O0O.o00O00O.HISPj7KHQ7;
import oOOO0O0O.o00oO0.C2953HISPj7KHQ7;
import oOOO0O0O.o00oO00O.C2956Wja3o2vx62;
import oOOO0O0O.o00oO00o.C2957HISPj7KHQ7;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class DefaultErrorActivity extends ParentBaseActivity {
    public static final /* synthetic */ int o0000OOO = 0;
    private C2953HISPj7KHQ7 binding;
    private CaocConfig config;

    public static Unit OooO0o(DefaultErrorActivity defaultErrorActivity, AppCompatActivity appCompatActivity, View view) {
        C8255OooO0o0.OooOOO0(view, "it");
        CaocConfig caocConfig = defaultErrorActivity.config;
        if (caocConfig != null) {
            int i = C2956Wja3o2vx62.HISPj7KHQ7;
            Intent intent = new Intent(appCompatActivity, caocConfig.getRestartActivityClass());
            intent.addFlags(270565376);
            if (intent.getComponent() != null) {
                intent.setAction("android.intent.action.MAIN");
                intent.addCategory("android.intent.category.LAUNCHER");
            }
            if (caocConfig.getEventListener() != null) {
                try {
                    caocConfig.getEventListener().onRestartAppFromErrorActivity();
                } catch (Throwable th) {
                    Log.e("CustomActivityOnCrash", "An unknown error occurred while invoking the event listener's onRestartAppFromErrorActivity. Please check your implementation.", th);
                }
            }
            appCompatActivity.finish();
            appCompatActivity.startActivity(intent);
            Process.killProcess(Process.myPid());
            System.exit(10);
        }
        return Unit.INSTANCE;
    }

    public static Unit OooO0o0(DefaultErrorActivity defaultErrorActivity, AppCompatActivity appCompatActivity, View view) {
        C8255OooO0o0.OooOOO0(view, "it");
        CaocConfig caocConfig = defaultErrorActivity.config;
        if (caocConfig != null) {
            int i = C2956Wja3o2vx62.HISPj7KHQ7;
            if (caocConfig.getEventListener() != null) {
                try {
                    caocConfig.getEventListener().onCloseAppFromErrorActivity();
                } catch (Throwable th) {
                    Log.e("CustomActivityOnCrash", "An unknown error occurred while invoking the event listener's onCloseAppFromErrorActivity. Please check your implementation.", th);
                }
            }
            appCompatActivity.finish();
            Process.killProcess(Process.myPid());
            System.exit(10);
        }
        return Unit.INSTANCE;
    }

    public final void onCreate(Bundle bundle) {
        C2953HISPj7KHQ7 hISPj7KHQ7;
        AppCompatImageView appCompatImageView;
        super.onCreate(bundle);
        Class<? extends Activity> cls = null;
        View inflate = getLayoutInflater().inflate(R.layout.customcrashactivity, (ViewGroup) null, false);
        int i = R.id.btnReportUs;
        AppCompatTextView appCompatTextView = (AppCompatTextView) HISPj7KHQ7.OooOO0o(R.id.btnReportUs, inflate);
        if (appCompatTextView != null) {
            i = R.id.btnRestartApp;
            AppCompatTextView appCompatTextView2 = (AppCompatTextView) HISPj7KHQ7.OooOO0o(R.id.btnRestartApp, inflate);
            if (appCompatTextView2 != null) {
                i = R.id.imgCrash;
                AppCompatImageView appCompatImageView2 = (AppCompatImageView) HISPj7KHQ7.OooOO0o(R.id.imgCrash, inflate);
                if (appCompatImageView2 != null) {
                    ConstraintLayout constraintLayout = (ConstraintLayout) inflate;
                    if (((AppCompatTextView) HISPj7KHQ7.OooOO0o(R.id.txtCrashDescription, inflate)) != null) {
                        C2953HISPj7KHQ7 hISPj7KHQ72 = new C2953HISPj7KHQ7(constraintLayout, appCompatTextView, appCompatTextView2, appCompatImageView2);
                        this.binding = hISPj7KHQ72;
                        setContentView((View) hISPj7KHQ72.HISPj7KHQ7());
                        C2953HISPj7KHQ7 hISPj7KHQ73 = this.binding;
                        if (!(hISPj7KHQ73 == null || (appCompatImageView = hISPj7KHQ73.eyd3OXAZgV) == null)) {
                            appCompatImageView.setImageDrawable(C3607eyd3OXAZgV.OooOo0O(R.drawable.ic_crash_icon, this));
                        }
                        Intent intent = getIntent();
                        int i2 = C2956Wja3o2vx62.HISPj7KHQ7;
                        CaocConfig caocConfig = (CaocConfig) intent.getSerializableExtra("cat.ereza.customactivityoncrash.EXTRA_CONFIG");
                        if (!(caocConfig == null || !caocConfig.isLogErrorOnRestart() || intent.getStringExtra("cat.ereza.customactivityoncrash.EXTRA_STACK_TRACE") == null)) {
                            Log.e("CustomActivityOnCrash", "The previous app process crashed. This is the stack trace of the crash:\n" + intent.getStringExtra("cat.ereza.customactivityoncrash.EXTRA_STACK_TRACE"));
                        }
                        this.config = caocConfig;
                        if (caocConfig == null) {
                            finish();
                        }
                        CaocConfig caocConfig2 = this.config;
                        if (caocConfig2 != null && (hISPj7KHQ7 = this.binding) != null) {
                            boolean isShowRestartButton = caocConfig2.isShowRestartButton();
                            AppCompatTextView appCompatTextView3 = hISPj7KHQ7.Wja3o2vx62;
                            if (isShowRestartButton) {
                                CaocConfig caocConfig3 = this.config;
                                if (caocConfig3 != null) {
                                    cls = caocConfig3.getRestartActivityClass();
                                }
                                if (cls != null) {
                                    C8255OooO0o0.OooOO0o(appCompatTextView3, "btnRestartApp");
                                    com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(appCompatTextView3, new C2957HISPj7KHQ7(this, this, 0));
                                    AppCompatTextView appCompatTextView4 = hISPj7KHQ7.HISPj7KHQ7;
                                    C8255OooO0o0.OooOO0o(appCompatTextView4, "btnReportUs");
                                    com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(appCompatTextView4, new eyd3OXAZgV(this, 3));
                                    return;
                                }
                            }
                            C8255OooO0o0.OooOO0o(appCompatTextView3, "btnRestartApp");
                            com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(appCompatTextView3, new C2957HISPj7KHQ7(this, this, 1));
                            AppCompatTextView appCompatTextView42 = hISPj7KHQ7.HISPj7KHQ7;
                            C8255OooO0o0.OooOO0o(appCompatTextView42, "btnReportUs");
                            com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(appCompatTextView42, new eyd3OXAZgV(this, 3));
                            return;
                        }
                        return;
                    }
                    i = R.id.txtCrashDescription;
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(inflate.getResources().getResourceName(i)));
    }
}
