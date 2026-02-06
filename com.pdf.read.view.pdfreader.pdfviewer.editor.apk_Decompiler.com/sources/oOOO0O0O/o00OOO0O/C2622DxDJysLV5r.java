package oOOO0O0O.o00Ooo0o;

import android.content.Context;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o00Ooo0o.DxDJysLV5r  reason: case insensitive filesystem */
public final class C2622DxDJysLV5r {
    private boolean allowDataLossOnRecovery;
    private C2630eyd3OXAZgV callback;
    private final Context context;
    private String name;
    private boolean useNoBackupDirectory;

    public C2622DxDJysLV5r(Context context2) {
        C8255OooO0o0.OooOOO0(context2, "context");
        this.context = context2;
    }

    public final void BsUTWEAMAI() {
        this.useNoBackupDirectory = true;
    }

    public final void DxDJysLV5r(String str) {
        this.name = str;
    }

    public final void HISPj7KHQ7() {
        this.allowDataLossOnRecovery = true;
    }

    public final C2621BsUTWEAMAI Wja3o2vx62() {
        String str;
        C2630eyd3OXAZgV eyd3oxazgv = this.callback;
        if (eyd3oxazgv == null) {
            throw new IllegalArgumentException("Must set a callback to create the configuration.".toString());
        } else if (!this.useNoBackupDirectory || ((str = this.name) != null && str.length() != 0)) {
            return new C2621BsUTWEAMAI(this.context, this.name, eyd3oxazgv, this.useNoBackupDirectory, this.allowDataLossOnRecovery);
        } else {
            throw new IllegalArgumentException("Must set a non-null database name to a configuration that uses the no backup directory.".toString());
        }
    }

    public final void eyd3OXAZgV(C2630eyd3OXAZgV eyd3oxazgv) {
        C8255OooO0o0.OooOOO0(eyd3oxazgv, "callback");
        this.callback = eyd3oxazgv;
    }
}
