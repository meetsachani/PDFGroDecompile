package androidx.core.app;

import android.app.Activity;
import android.os.Bundle;
import android.view.KeyEvent;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.ReportFragment;
import oOOO0O0O.OoooOo0.C0787OooOOo;
import oOOO0O0O.o000OOO.cWbN6pumKk;
import oOOO0O0O.o000Oooo.C1550OoooOo0;
import oOOO0O0O.o000Oooo.OooOO0O;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oO00o.C8197BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public class ComponentActivity extends Activity implements LifecycleOwner, OooOO0O {
    private final C0787OooOOo extraDataMap = new C0787OooOOo(0);
    private final LifecycleRegistry lifecycleRegistry = new LifecycleRegistry(this);

    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        C8255OooO0o0.OooOOO0(keyEvent, NotificationCompat.CATEGORY_EVENT);
        C8255OooO0o0.OooOO0o(getWindow().getDecorView(), "window.decorView");
        int i = C1550OoooOo0.HISPj7KHQ7;
        return superDispatchKeyEvent(keyEvent);
    }

    public boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
        C8255OooO0o0.OooOOO0(keyEvent, NotificationCompat.CATEGORY_EVENT);
        C8255OooO0o0.OooOO0o(getWindow().getDecorView(), "window.decorView");
        int i = C1550OoooOo0.HISPj7KHQ7;
        return super.dispatchKeyShortcutEvent(keyEvent);
    }

    @C8197BsUTWEAMAI
    public <T extends cWbN6pumKk> T getExtraData(Class<T> cls) {
        C8255OooO0o0.OooOOO0(cls, "extraDataClass");
        C2371HISPj7KHQ7.OooOo00(this.extraDataMap.get(cls));
        return null;
    }

    public Lifecycle getLifecycle() {
        return this.lifecycleRegistry;
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ReportFragment.Companion.injectIfNeededIn(this);
    }

    public void onSaveInstanceState(Bundle bundle) {
        C8255OooO0o0.OooOOO0(bundle, "outState");
        this.lifecycleRegistry.setCurrentState(Lifecycle.State.CREATED);
        super.onSaveInstanceState(bundle);
    }

    @C8197BsUTWEAMAI
    public void putExtraData(cWbN6pumKk cwbn6pumkk) {
        C8255OooO0o0.OooOOO0(cwbn6pumkk, "extraData");
        throw null;
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x002a, code lost:
        if (android.os.Build.VERSION.SDK_INT < 29) goto L_0x0056;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0033, code lost:
        if (r4.equals("--list-dumpables") == false) goto L_0x0056;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x003c, code lost:
        if (r4.equals("--dump-dumpable") == false) goto L_0x0056;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0043, code lost:
        if (android.os.Build.VERSION.SDK_INT < 33) goto L_0x0056;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0053, code lost:
        if (android.os.Build.VERSION.SDK_INT < 31) goto L_0x0056;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0018, code lost:
        if (r4.equals("--autofill") == false) goto L_0x0056;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x001b, code lost:
        r1 = true;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean shouldDumpInternalState(java.lang.String[] r4) {
        /*
            r3 = this;
            r0 = 1
            r1 = 0
            if (r4 == 0) goto L_0x0056
            int r2 = r4.length
            if (r2 != 0) goto L_0x0008
            goto L_0x0056
        L_0x0008:
            r4 = r4[r1]
            int r2 = r4.hashCode()
            switch(r2) {
                case -645125871: goto L_0x0046;
                case 100470631: goto L_0x0036;
                case 472614934: goto L_0x002d;
                case 1159329357: goto L_0x001d;
                case 1455016274: goto L_0x0012;
                default: goto L_0x0011;
            }
        L_0x0011:
            goto L_0x0056
        L_0x0012:
            java.lang.String r2 = "--autofill"
            boolean r4 = r4.equals(r2)
            if (r4 != 0) goto L_0x001b
            goto L_0x0056
        L_0x001b:
            r1 = r0
            goto L_0x0056
        L_0x001d:
            java.lang.String r2 = "--contentcapture"
            boolean r4 = r4.equals(r2)
            if (r4 != 0) goto L_0x0026
            goto L_0x0056
        L_0x0026:
            int r4 = android.os.Build.VERSION.SDK_INT
            r2 = 29
            if (r4 < r2) goto L_0x0056
            goto L_0x001b
        L_0x002d:
            java.lang.String r2 = "--list-dumpables"
            boolean r4 = r4.equals(r2)
            if (r4 != 0) goto L_0x003f
            goto L_0x0056
        L_0x0036:
            java.lang.String r2 = "--dump-dumpable"
            boolean r4 = r4.equals(r2)
            if (r4 != 0) goto L_0x003f
            goto L_0x0056
        L_0x003f:
            int r4 = android.os.Build.VERSION.SDK_INT
            r2 = 33
            if (r4 < r2) goto L_0x0056
            goto L_0x001b
        L_0x0046:
            java.lang.String r2 = "--translation"
            boolean r4 = r4.equals(r2)
            if (r4 != 0) goto L_0x004f
            goto L_0x0056
        L_0x004f:
            int r4 = android.os.Build.VERSION.SDK_INT
            r2 = 31
            if (r4 < r2) goto L_0x0056
            goto L_0x001b
        L_0x0056:
            r4 = r1 ^ 1
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.app.ComponentActivity.shouldDumpInternalState(java.lang.String[]):boolean");
    }

    public boolean superDispatchKeyEvent(KeyEvent keyEvent) {
        C8255OooO0o0.OooOOO0(keyEvent, NotificationCompat.CATEGORY_EVENT);
        return super.dispatchKeyEvent(keyEvent);
    }
}
