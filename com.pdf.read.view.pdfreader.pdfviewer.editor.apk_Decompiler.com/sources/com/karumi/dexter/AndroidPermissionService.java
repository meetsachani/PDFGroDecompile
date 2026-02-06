package com.karumi.dexter;

import android.app.Activity;
import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import oOOO0O0O.o000OOO.eyd3OXAZgV;
import oOOO0O0O.o0ooO00o.C6676OooO0o;

class AndroidPermissionService {
    public int checkSelfPermission(@NonNull Context context, @NonNull String str) {
        return C6676OooO0o.Oooo0OO(context, str);
    }

    public boolean isPermissionPermanentlyDenied(@Nullable Activity activity, @NonNull String str) {
        return !shouldShowRequestPermissionRationale(activity, str);
    }

    public void requestPermissions(@Nullable Activity activity, @NonNull String[] strArr, int i) {
        if (activity != null) {
            eyd3OXAZgV.HISPj7KHQ7(activity, strArr, i);
        }
    }

    public boolean shouldShowRequestPermissionRationale(@Nullable Activity activity, @NonNull String str) {
        if (activity == null) {
            return false;
        }
        return eyd3OXAZgV.Wja3o2vx62(activity, str);
    }
}
