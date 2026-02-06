package oOOO0O0O.Oooo0o0;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.Toolbar;
import com.facebook.bolts.HISPj7KHQ7;
import java.lang.ref.WeakReference;
import java.util.Objects;
import oOOO0O0O.Oooo.C0583Wja3o2vx62;
import oOOO0O0O.Oooo.C0585eyd3OXAZgV;
import oOOO0O0O.OoooOo0.C0769DxDJysLV5r;
import oOOO0O0O.OoooOo0.C0796Wja3o2vx62;
import oOOO0O0O.o000OOO.BsUTWEAMAI;
import oOOO0O0O.o000OoOO.C1456BsUTWEAMAI;
import oOOO0O0O.o000OoOO.C1463cWbN6pumKk;

/* renamed from: oOOO0O0O.Oooo0o0.OooO0oO  reason: case insensitive filesystem */
public abstract class C0621OooO0oO {
    public static final OooO0o o0000OO0 = new OooO0o(new HISPj7KHQ7(3));
    private static final C0769DxDJysLV5r sActivityDelegates = new C0769DxDJysLV5r(0);
    private static final Object sActivityDelegatesLock = new Object();
    private static final Object sAppLocalesStorageSyncLock = new Object();
    private static int sDefaultNightMode = -100;
    private static Boolean sIsAutoStoreLocalesOptedIn = null;
    private static boolean sIsFrameworkSyncChecked = false;
    private static C1456BsUTWEAMAI sRequestedAppLocales = null;
    private static C1456BsUTWEAMAI sStoredAppLocales = null;

    public static void DxDJysLV5r() {
        C0769DxDJysLV5r dxDJysLV5r = sActivityDelegates;
        dxDJysLV5r.getClass();
        C0796Wja3o2vx62 wja3o2vx62 = new C0796Wja3o2vx62(dxDJysLV5r);
        while (wja3o2vx62.hasNext()) {
            C0621OooO0oO oooO0oO = (C0621OooO0oO) ((WeakReference) wja3o2vx62.next()).get();
            if (oooO0oO != null) {
                OooOo oooOo = (OooOo) oooO0oO;
                Context context = oooOo.o0000OOO;
                if (OooO0Oo(context) && OooO00o() != null && !OooO00o().equals(sStoredAppLocales)) {
                    o0000OO0.execute(new OooO0OO(context, 1));
                }
                oooOo.OooOo0O(true, true);
            }
        }
    }

    public static void HISPj7KHQ7(Context context) {
        if (Build.VERSION.SDK_INT >= 33) {
            ComponentName componentName = new ComponentName(context, "androidx.appcompat.app.AppLocalesMetadataHolderService");
            if (context.getPackageManager().getComponentEnabledSetting(componentName) != 1) {
                if (cWbN6pumKk().DxDJysLV5r()) {
                    String Wja3o2vx62 = BsUTWEAMAI.Wja3o2vx62(context);
                    Object systemService = context.getSystemService("locale");
                    if (systemService != null) {
                        C0620OooO0o0.Wja3o2vx62(systemService, C0619OooO0Oo.HISPj7KHQ7(Wja3o2vx62));
                    }
                }
                context.getPackageManager().setComponentEnabledSetting(componentName, 1, 1);
            }
        }
        sIsFrameworkSyncChecked = true;
    }

    public static void OooO(C0621OooO0oO oooO0oO) {
        synchronized (sActivityDelegatesLock) {
            try {
                C0769DxDJysLV5r dxDJysLV5r = sActivityDelegates;
                dxDJysLV5r.getClass();
                C0796Wja3o2vx62 wja3o2vx62 = new C0796Wja3o2vx62(dxDJysLV5r);
                while (wja3o2vx62.hasNext()) {
                    C0621OooO0oO oooO0oO2 = (C0621OooO0oO) ((WeakReference) wja3o2vx62.next()).get();
                    if (oooO0oO2 == oooO0oO || oooO0oO2 == null) {
                        wja3o2vx62.remove();
                    }
                }
            } finally {
            }
        }
    }

    public static C1456BsUTWEAMAI OooO00o() {
        return sRequestedAppLocales;
    }

    public static boolean OooO0Oo(Context context) {
        if (sIsAutoStoreLocalesOptedIn == null) {
            try {
                int i = C0636OooOooO.o0000OO0;
                Bundle bundle = context.getPackageManager().getServiceInfo(new ComponentName(context, C0636OooOooO.class), C0634OooOoo.HISPj7KHQ7() | 128).metaData;
                if (bundle != null) {
                    sIsAutoStoreLocalesOptedIn = Boolean.valueOf(bundle.getBoolean("autoStoreLocales"));
                }
            } catch (PackageManager.NameNotFoundException unused) {
                Log.d("AppCompatDelegate", "Checking for metadata for AppLocalesMetadataHolderService : Service not found");
                sIsAutoStoreLocalesOptedIn = Boolean.FALSE;
            }
        }
        return sIsAutoStoreLocalesOptedIn.booleanValue();
    }

    public static void OooO0oo(C0621OooO0oO oooO0oO) {
        synchronized (sActivityDelegatesLock) {
            OooO(oooO0oO);
        }
    }

    public static void OooOO0O(C1456BsUTWEAMAI bsUTWEAMAI) {
        Objects.requireNonNull(bsUTWEAMAI);
        if (Build.VERSION.SDK_INT >= 33) {
            Object OyIbF7L6XB = OyIbF7L6XB();
            if (OyIbF7L6XB != null) {
                C0620OooO0o0.Wja3o2vx62(OyIbF7L6XB, C0619OooO0Oo.HISPj7KHQ7(bsUTWEAMAI.R7N8DF4OVS()));
            }
        } else if (!bsUTWEAMAI.equals(sRequestedAppLocales)) {
            synchronized (sActivityDelegatesLock) {
                sRequestedAppLocales = bsUTWEAMAI;
                DxDJysLV5r();
            }
        }
    }

    public static void OooOOOo(int i) {
        if (i != -1 && i != 0 && i != 1 && i != 2 && i != 3) {
            Log.d("AppCompatDelegate", "setDefaultNightMode() called with an unknown mode");
        } else if (sDefaultNightMode != i) {
            sDefaultNightMode = i;
            synchronized (sActivityDelegatesLock) {
                try {
                    C0769DxDJysLV5r dxDJysLV5r = sActivityDelegates;
                    dxDJysLV5r.getClass();
                    C0796Wja3o2vx62 wja3o2vx62 = new C0796Wja3o2vx62(dxDJysLV5r);
                    while (wja3o2vx62.hasNext()) {
                        C0621OooO0oO oooO0oO = (C0621OooO0oO) ((WeakReference) wja3o2vx62.next()).get();
                        if (oooO0oO != null) {
                            ((OooOo) oooO0oO).OooOo0O(true, true);
                        }
                    }
                } finally {
                }
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:29:?, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void OooOo0(android.content.Context r3) {
        /*
            boolean r0 = OooO0Oo(r3)
            if (r0 != 0) goto L_0x0007
            return
        L_0x0007:
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 33
            if (r0 < r1) goto L_0x001d
            boolean r0 = sIsFrameworkSyncChecked
            if (r0 != 0) goto L_0x0058
            oOOO0O0O.Oooo0o0.OooO0o r0 = o0000OO0
            oOOO0O0O.Oooo0o0.OooO0OO r1 = new oOOO0O0O.Oooo0o0.OooO0OO
            r2 = 0
            r1.<init>(r3, r2)
            r0.execute(r1)
            goto L_0x0058
        L_0x001d:
            java.lang.Object r0 = sAppLocalesStorageSyncLock
            monitor-enter(r0)
            oOOO0O0O.o000OoOO.BsUTWEAMAI r1 = sRequestedAppLocales     // Catch:{ all -> 0x0033 }
            if (r1 != 0) goto L_0x0044
            oOOO0O0O.o000OoOO.BsUTWEAMAI r1 = sStoredAppLocales     // Catch:{ all -> 0x0033 }
            if (r1 != 0) goto L_0x0035
            java.lang.String r3 = oOOO0O0O.o000OOO.BsUTWEAMAI.Wja3o2vx62(r3)     // Catch:{ all -> 0x0033 }
            oOOO0O0O.o000OoOO.BsUTWEAMAI r3 = oOOO0O0O.o000OoOO.C1456BsUTWEAMAI.HISPj7KHQ7(r3)     // Catch:{ all -> 0x0033 }
            sStoredAppLocales = r3     // Catch:{ all -> 0x0033 }
            goto L_0x0035
        L_0x0033:
            r3 = move-exception
            goto L_0x0059
        L_0x0035:
            oOOO0O0O.o000OoOO.BsUTWEAMAI r3 = sStoredAppLocales     // Catch:{ all -> 0x0033 }
            boolean r3 = r3.DxDJysLV5r()     // Catch:{ all -> 0x0033 }
            if (r3 == 0) goto L_0x003f
            monitor-exit(r0)     // Catch:{ all -> 0x0033 }
            return
        L_0x003f:
            oOOO0O0O.o000OoOO.BsUTWEAMAI r3 = sStoredAppLocales     // Catch:{ all -> 0x0033 }
            sRequestedAppLocales = r3     // Catch:{ all -> 0x0033 }
            goto L_0x0057
        L_0x0044:
            oOOO0O0O.o000OoOO.BsUTWEAMAI r2 = sStoredAppLocales     // Catch:{ all -> 0x0033 }
            boolean r1 = r1.equals(r2)     // Catch:{ all -> 0x0033 }
            if (r1 != 0) goto L_0x0057
            oOOO0O0O.o000OoOO.BsUTWEAMAI r1 = sRequestedAppLocales     // Catch:{ all -> 0x0033 }
            sStoredAppLocales = r1     // Catch:{ all -> 0x0033 }
            java.lang.String r1 = r1.R7N8DF4OVS()     // Catch:{ all -> 0x0033 }
            oOOO0O0O.o000OOO.BsUTWEAMAI.HISPj7KHQ7(r3, r1)     // Catch:{ all -> 0x0033 }
        L_0x0057:
            monitor-exit(r0)     // Catch:{ all -> 0x0033 }
        L_0x0058:
            return
        L_0x0059:
            monitor-exit(r0)     // Catch:{ all -> 0x0033 }
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.Oooo0o0.C0621OooO0oO.OooOo0(android.content.Context):void");
    }

    public static Object OyIbF7L6XB() {
        Context context;
        C0769DxDJysLV5r dxDJysLV5r = sActivityDelegates;
        dxDJysLV5r.getClass();
        C0796Wja3o2vx62 wja3o2vx62 = new C0796Wja3o2vx62(dxDJysLV5r);
        while (wja3o2vx62.hasNext()) {
            C0621OooO0oO oooO0oO = (C0621OooO0oO) ((WeakReference) wja3o2vx62.next()).get();
            if (oooO0oO != null && (context = ((OooOo) oooO0oO).o0000OOO) != null) {
                return context.getSystemService("locale");
            }
        }
        return null;
    }

    public static int SJowARcXwM() {
        return sDefaultNightMode;
    }

    public static void Wja3o2vx62(C0621OooO0oO oooO0oO) {
        synchronized (sActivityDelegatesLock) {
            OooO(oooO0oO);
            sActivityDelegates.add(new WeakReference(oooO0oO));
        }
    }

    public static C1456BsUTWEAMAI cWbN6pumKk() {
        if (Build.VERSION.SDK_INT >= 33) {
            Object OyIbF7L6XB = OyIbF7L6XB();
            if (OyIbF7L6XB != null) {
                return new C1456BsUTWEAMAI(new C1463cWbN6pumKk(C0620OooO0o0.HISPj7KHQ7(OyIbF7L6XB)));
            }
        } else {
            C1456BsUTWEAMAI bsUTWEAMAI = sRequestedAppLocales;
            if (bsUTWEAMAI != null) {
                return bsUTWEAMAI;
            }
        }
        return C1456BsUTWEAMAI.eyd3OXAZgV();
    }

    public abstract Context BsUTWEAMAI(Context context);

    public abstract void OooO0O0();

    public abstract void OooO0OO();

    public abstract void OooO0o();

    public abstract void OooO0o0(Configuration configuration);

    public abstract void OooO0oO();

    public abstract boolean OooOO0(int i);

    public abstract void OooOOO(View view);

    public abstract void OooOOO0(int i);

    public abstract void OooOOOO(View view, ViewGroup.LayoutParams layoutParams);

    public abstract void OooOOo(int i);

    public abstract void OooOOo0(Toolbar toolbar);

    public abstract void OooOOoo(CharSequence charSequence);

    public abstract C0585eyd3OXAZgV OooOo00(C0583Wja3o2vx62 wja3o2vx62);

    public abstract void eyd3OXAZgV(View view, ViewGroup.LayoutParams layoutParams);
}
