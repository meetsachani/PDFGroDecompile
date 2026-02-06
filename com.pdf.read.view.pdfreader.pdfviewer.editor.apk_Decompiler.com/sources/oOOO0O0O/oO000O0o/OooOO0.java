package oOOO0O0O.oO000O0O;

import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import androidx.appcompat.widget.AppCompatTextView;
import com.grow.commondata.utils.HISPj7KHQ7;
import com.moloco.sdk.acm.db.eyd3OXAZgV;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import oOOO0O0O.o00o000o.C2695HISPj7KHQ7;
import oOOO0O0O.o00oO0o.C3038OoooO;
import oOOO0O0O.o00ooOO.C3380OooO0OO;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0oo0OoO.C6600OooOo00;
import oOOO0O0O.o0oo0OoO.C6612cWbN6pumKk;
import oOOO0O0O.o0ooO00O.C6668Wja3o2vx62;
import oOOO0O0O.o0oooo0O.C7134Wja3o2vx62;
import oOOO0O0O.o0oooooo.C7153OooO0O0;
import oOOO0O0O.oO0000oO.cWbN6pumKk;
import oOOO0O0O.oO0OOooo.C7893HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class OooOO0 extends C7134Wja3o2vx62 {
    @NotNull
    private final Activity context;
    private boolean hasUserInteractedWithPermission;
    private final boolean ignoreCounter;
    private boolean isDismissed;
    private boolean isPermissionDialogShown;
    private boolean isWaitingForUserReturn;
    @Nullable
    private final Function0<Unit> onDismissCallback;
    @Nullable
    private final cWbN6pumKk permissionManager;
    private long settingsDialogStartTime;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public OooOO0(Activity activity, cWbN6pumKk cwbn6pumkk, boolean z, Function0<Unit> function0, int i) {
        super(activity);
        z = (i & 4) != 0 ? false : z;
        function0 = (i & 8) != 0 ? null : function0;
        C8255OooO0o0.OooOOO0(activity, "context");
        this.context = activity;
        this.permissionManager = cwbn6pumkk;
        this.ignoreCounter = z;
        this.onDismissCallback = function0;
    }

    public static void OooO(OooOO0 oooOO0) {
        oooOO0.isWaitingForUserReturn = true;
        oooOO0.hasUserInteractedWithPermission = true;
        oooOO0.dismiss();
    }

    public static Unit OooO0oo(OooOO0 oooOO0, View view) {
        C8255OooO0o0.OooOOO0(view, "it");
        oooOO0.isPermissionDialogShown = true;
        oooOO0.isWaitingForUserReturn = false;
        oooOO0.hasUserInteractedWithPermission = false;
        oooOO0.settingsDialogStartTime = System.currentTimeMillis();
        cWbN6pumKk cwbn6pumkk = oooOO0.permissionManager;
        if (cwbn6pumkk != null) {
            cwbn6pumkk.OooO0o0(oooOO0.context, new C6668Wja3o2vx62(21));
        }
        return Unit.INSTANCE;
    }

    public final C2695HISPj7KHQ7 OooO0o0() {
        return C7153OooO0O0.eyd3OXAZgV(getLayoutInflater());
    }

    public final void dismiss() {
        super.dismiss();
        if (this.isWaitingForUserReturn && this.hasUserInteractedWithPermission && !this.isDismissed) {
            this.isDismissed = true;
            this.isWaitingForUserReturn = false;
            this.hasUserInteractedWithPermission = false;
            Function0<Unit> function0 = this.onDismissCallback;
            if (function0 != null) {
                function0.invoke();
            }
        }
    }

    public final void onCreate(Bundle bundle) {
        View decorView;
        ViewTreeObserver viewTreeObserver;
        AppCompatTextView appCompatTextView;
        super.onCreate(bundle);
        if (!this.ignoreCounter) {
            Activity activity = this.context;
            C8255OooO0o0.OooOOO0(activity, "<this>");
            int i = C7893HISPj7KHQ7.HISPj7KHQ7;
            C7893HISPj7KHQ7.eyd3OXAZgV(Integer.valueOf(((Number) C7893HISPj7KHQ7.Wja3o2vx62(0, C3607eyd3OXAZgV.OooOo0o(R.string.pref_key_daily_dialog_count, activity))).intValue() + 1), C3607eyd3OXAZgV.OooOo0o(R.string.pref_key_daily_dialog_count, activity));
        }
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
        OooO0oO(C7153OooO0O0.eyd3OXAZgV(getLayoutInflater()));
        C2695HISPj7KHQ7 OooO0o = OooO0o();
        C8255OooO0o0.OooOO0(OooO0o);
        setContentView((View) ((C7153OooO0O0) OooO0o).HISPj7KHQ7());
        C7153OooO0O0 oooO0O0 = (C7153OooO0O0) OooO0o();
        if (!(oooO0O0 == null || (appCompatTextView = oooO0O0.Wja3o2vx62) == null)) {
            HISPj7KHQ7.eyd3OXAZgV(appCompatTextView, new eyd3OXAZgV(this, 21));
        }
        Window window2 = getWindow();
        if (!(window2 == null || (decorView = window2.getDecorView()) == null || (viewTreeObserver = decorView.getViewTreeObserver()) == null)) {
            viewTreeObserver.addOnWindowFocusChangeListener(new C6612cWbN6pumKk(this, 1));
        }
        setOnDismissListener(new C3380OooO0OO(this, 4));
    }

    public final void onWindowFocusChanged(boolean z) {
        if (z && this.isPermissionDialogShown && !this.isWaitingForUserReturn && System.currentTimeMillis() - this.settingsDialogStartTime > 500) {
            this.isWaitingForUserReturn = true;
            this.hasUserInteractedWithPermission = true;
            new Handler(Looper.getMainLooper()).post(new C6600OooOo00((Object) this, 16));
        }
    }
}
