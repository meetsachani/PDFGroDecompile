package oOOO0O0O.o00OooO0;

import android.content.Context;
import java.io.File;
import kotlin.HISPj7KHQ7;
import oOOO0O0O.o00OoOO0.Oooo000;
import oOOO0O0O.o00Ooo0o.C2628Wja3o2vx62;
import oOOO0O0O.o00Ooo0o.C2629cWbN6pumKk;
import oOOO0O0O.o00Ooo0o.C2630eyd3OXAZgV;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o00OooO0.cWbN6pumKk  reason: case insensitive filesystem */
public final class C2640cWbN6pumKk implements C2629cWbN6pumKk {
    private static final String TAG = "SupportSQLite";
    private final boolean allowDataLossOnRecovery;
    private final C2630eyd3OXAZgV callback;
    private final Context context;
    private final C8218SJowARcXwM lazyDelegate = HISPj7KHQ7.Wja3o2vx62(new Oooo000(this, 1));
    private final String name;
    private final boolean useNoBackupDirectory;
    private boolean writeAheadLoggingEnabled;

    public C2640cWbN6pumKk(Context context2, String str, C2630eyd3OXAZgV eyd3oxazgv, boolean z, boolean z2) {
        C8255OooO0o0.OooOOO0(context2, "context");
        C8255OooO0o0.OooOOO0(eyd3oxazgv, "callback");
        this.context = context2;
        this.name = str;
        this.callback = eyd3oxazgv;
        this.useNoBackupDirectory = z;
        this.allowDataLossOnRecovery = z2;
    }

    public static androidx.sqlite.db.framework.HISPj7KHQ7 Wja3o2vx62(C2640cWbN6pumKk cwbn6pumkk) {
        androidx.sqlite.db.framework.HISPj7KHQ7 hISPj7KHQ7;
        if (cwbn6pumkk.name == null || !cwbn6pumkk.useNoBackupDirectory) {
            hISPj7KHQ7 = new androidx.sqlite.db.framework.HISPj7KHQ7(cwbn6pumkk.context, cwbn6pumkk.name, new C2634DxDJysLV5r(), cwbn6pumkk.callback, cwbn6pumkk.allowDataLossOnRecovery);
        } else {
            Context context2 = cwbn6pumkk.context;
            C8255OooO0o0.OooOOO0(context2, "context");
            File noBackupFilesDir = context2.getNoBackupFilesDir();
            C8255OooO0o0.OooOO0o(noBackupFilesDir, "getNoBackupFilesDir(...)");
            hISPj7KHQ7 = new androidx.sqlite.db.framework.HISPj7KHQ7(cwbn6pumkk.context, new File(noBackupFilesDir, cwbn6pumkk.name).getAbsolutePath(), new C2634DxDJysLV5r(), cwbn6pumkk.callback, cwbn6pumkk.allowDataLossOnRecovery);
        }
        hISPj7KHQ7.setWriteAheadLoggingEnabled(cwbn6pumkk.writeAheadLoggingEnabled);
        return hISPj7KHQ7;
    }

    public final void close() {
        if (this.lazyDelegate.isInitialized()) {
            ((androidx.sqlite.db.framework.HISPj7KHQ7) this.lazyDelegate.getValue()).close();
        }
    }

    public final String getDatabaseName() {
        return this.name;
    }

    public final C2628Wja3o2vx62 getWritableDatabase() {
        return ((androidx.sqlite.db.framework.HISPj7KHQ7) this.lazyDelegate.getValue()).Wja3o2vx62(true);
    }

    public final void setWriteAheadLoggingEnabled(boolean z) {
        if (this.lazyDelegate.isInitialized()) {
            ((androidx.sqlite.db.framework.HISPj7KHQ7) this.lazyDelegate.getValue()).setWriteAheadLoggingEnabled(z);
        }
        this.writeAheadLoggingEnabled = z;
    }
}
