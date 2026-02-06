package oOOO0O0O.o000oo0o;

import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.Signature;
import java.util.List;

/* renamed from: oOOO0O0O.o000oo0o.BsUTWEAMAI  reason: case insensitive filesystem */
public final class C1765BsUTWEAMAI extends C1766DxDJysLV5r {
    public final ProviderInfo HISPj7KHQ7(ResolveInfo resolveInfo) {
        return resolveInfo.providerInfo;
    }

    public final Signature[] Wja3o2vx62(PackageManager packageManager, String str) {
        return packageManager.getPackageInfo(str, 64).signatures;
    }

    public final List eyd3OXAZgV(PackageManager packageManager, Intent intent) {
        return packageManager.queryIntentContentProviders(intent, 0);
    }
}
