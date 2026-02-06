package oOOO0O0O.o0oOOOoo;

import android.os.Process;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.ironsource.d9;
import java.util.IllegalFormatException;
import java.util.Locale;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00oO0o.C3038OoooO;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;

/* renamed from: oOOO0O0O.o0oOOOoo.OooO0o0  reason: case insensitive filesystem */
public final class C5612OooO0o0 {
    private final String zza;

    public C5612OooO0o0(String str) {
        this.zza = C5436HISPj7KHQ7.BsUTWEAMAI(Process.myUid(), Process.myPid(), "UID: [", "]  PID: [", "] ").concat(str);
    }

    public static String R7N8DF4OVS(String str, String str2, Object... objArr) {
        if (objArr.length > 0) {
            try {
                str2 = String.format(Locale.US, str2, objArr);
            } catch (IllegalFormatException e) {
                Log.e("PlayCore", "Unable to format ".concat(str2), e);
                str2 = C3038OoooO.OooO0o(str2, " [", TextUtils.join(", ", objArr), d9.i.e);
            }
        }
        return C0810OooO0o.OooO0oo(str, " : ", str2);
    }

    public final void BsUTWEAMAI(Object... objArr) {
        if (Log.isLoggable("PlayCore", 5)) {
            Log.w("PlayCore", R7N8DF4OVS(this.zza, "Phonesky package is not signed -- possibly self-built package. Could not verify.", objArr));
        }
    }

    public final void DxDJysLV5r(String str, Object... objArr) {
        if (Log.isLoggable("PlayCore", 4)) {
            Log.i("PlayCore", R7N8DF4OVS(this.zza, str, objArr));
        }
    }

    public final void HISPj7KHQ7(String str, Object... objArr) {
        if (Log.isLoggable("PlayCore", 3)) {
            Log.d("PlayCore", R7N8DF4OVS(this.zza, str, objArr));
        }
    }

    public final void Wja3o2vx62(String str, Object... objArr) {
        if (Log.isLoggable("PlayCore", 6)) {
            Log.e("PlayCore", R7N8DF4OVS(this.zza, str, objArr));
        }
    }

    public final void eyd3OXAZgV(RemoteException remoteException, String str, Object... objArr) {
        if (Log.isLoggable("PlayCore", 6)) {
            Log.e("PlayCore", R7N8DF4OVS(this.zza, str, objArr), remoteException);
        }
    }
}
