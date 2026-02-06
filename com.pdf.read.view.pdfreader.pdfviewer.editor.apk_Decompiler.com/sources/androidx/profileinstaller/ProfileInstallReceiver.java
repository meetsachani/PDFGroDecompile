package androidx.profileinstaller;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Process;
import android.util.Log;
import com.moloco.sdk.acm.eventprocessing.eyd3OXAZgV;
import java.io.File;
import java.io.Serializable;
import oOOO0O0O.OoooO0O.C0758HISPj7KHQ7;
import oOOO0O0O.o00OoO0o.DxDJysLV5r;
import oOOO0O0O.o00OoO0o.OooO00o;

public class ProfileInstallReceiver extends BroadcastReceiver {
    private static final String EXTRA_BENCHMARK_OPERATION = "EXTRA_BENCHMARK_OPERATION";
    private static final String EXTRA_BENCHMARK_OPERATION_DROP_SHADER_CACHE = "DROP_SHADER_CACHE";
    private static final String EXTRA_SKIP_FILE_OPERATION = "EXTRA_SKIP_FILE_OPERATION";
    private static final String EXTRA_SKIP_FILE_OPERATION_DELETE = "DELETE_SKIP_FILE";
    private static final String EXTRA_SKIP_FILE_OPERATION_WRITE = "WRITE_SKIP_FILE";

    public final void onReceive(Context context, Intent intent) {
        Bundle extras;
        if (intent != null) {
            String action = intent.getAction();
            if ("androidx.profileinstaller.action.INSTALL_PROFILE".equals(action)) {
                DxDJysLV5r.eyd3OXAZgV(context, new C0758HISPj7KHQ7(2), new eyd3OXAZgV(this, 23), true);
            } else if ("androidx.profileinstaller.action.SKIP_FILE".equals(action)) {
                Bundle extras2 = intent.getExtras();
                if (extras2 != null) {
                    String string = extras2.getString(EXTRA_SKIP_FILE_OPERATION);
                    if (EXTRA_SKIP_FILE_OPERATION_WRITE.equals(string)) {
                        eyd3OXAZgV eyd3oxazgv = new eyd3OXAZgV(this, 23);
                        try {
                            DxDJysLV5r.HISPj7KHQ7(context.getPackageManager().getPackageInfo(context.getApplicationContext().getPackageName(), 0), context.getFilesDir());
                            eyd3oxazgv.SJowARcXwM(10, (Serializable) null);
                        } catch (PackageManager.NameNotFoundException e) {
                            eyd3oxazgv.SJowARcXwM(7, e);
                        }
                    } else if (EXTRA_SKIP_FILE_OPERATION_DELETE.equals(string)) {
                        new File(context.getFilesDir(), "profileinstaller_profileWrittenFor_lastUpdateTime.dat").delete();
                        Log.d("ProfileInstaller", "RESULT_DELETE_SKIP_FILE_SUCCESS");
                        setResultCode(11);
                    }
                }
            } else if ("androidx.profileinstaller.action.SAVE_PROFILE".equals(action)) {
                Process.sendSignal(Process.myPid(), 10);
                Log.d("ProfileInstaller", "");
                setResultCode(12);
            } else if ("androidx.profileinstaller.action.BENCHMARK_OPERATION".equals(action) && (extras = intent.getExtras()) != null) {
                String string2 = extras.getString(EXTRA_BENCHMARK_OPERATION);
                eyd3OXAZgV eyd3oxazgv2 = new eyd3OXAZgV(this, 23);
                if (EXTRA_BENCHMARK_OPERATION_DROP_SHADER_CACHE.equals(string2)) {
                    if (OooO00o.Wja3o2vx62(Build.VERSION.SDK_INT >= 34 ? context.createDeviceProtectedStorageContext().getCacheDir() : context.createDeviceProtectedStorageContext().getCodeCacheDir())) {
                        eyd3oxazgv2.SJowARcXwM(14, (Serializable) null);
                    } else {
                        eyd3oxazgv2.SJowARcXwM(15, (Serializable) null);
                    }
                } else {
                    eyd3oxazgv2.SJowARcXwM(16, (Serializable) null);
                }
            }
        }
    }
}
