package android.supportv1.v4.app;

import android.archv1.lifecycle.c$b;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Collections;
import java.util.List;
import oOOO0O0O.OooOO0.C0408OooOO0o;
import oOOO0O0O.OooOO0.C0418OooOoOO;
import oOOO0O0O.OooOO0.HISPj7KHQ7;
import oOOO0O0O.OooOO0.OooOO0;
import oOOO0O0O.OooOO0.OyIbF7L6XB;
import oOOO0O0O.OooOO0.SJowARcXwM;
import oOOO0O0O.OooOO0.cWbN6pumKk;
import oOOO0O0O.OooOo0.C0438OooO;
import oOOO0O0O.R7N8DF4OVS.OooO00o;
import oOOO0O0O.R7N8DF4OVS.OooO0O0;
import okhttp3.internal.http2.Settings;

public class FragmentActivity extends SupportActivity implements OooO0O0, HISPj7KHQ7 {
    private static final String TAG = "FragmentActivity";
    private OooO00o mViewModelStore;
    public final oOOO0O0O.OooOO0.OooO0O0 o0000OO = new oOOO0O0O.OooOO0.OooO0O0(new OyIbF7L6XB(this));
    public boolean o0000OO0;
    public final SJowARcXwM o0000OOO = new SJowARcXwM(this);
    public int o0000OOo;
    public boolean o0000Oo;
    public C0438OooO o0000Oo0;
    public boolean o0000OoO = true;

    public static void HISPj7KHQ7(int i) {
        if ((i & -65536) != 0) {
            throw new IllegalArgumentException("Can only use lower 16 bits for requestCode");
        }
    }

    public static boolean Wja3o2vx62(OooOO0 oooOO0, c$b c_b) {
        List<cWbN6pumKk> list;
        Wja3o2vx62 wja3o2vx62 = (Wja3o2vx62) oooOO0;
        if (wja3o2vx62.o0000OOO.isEmpty()) {
            list = Collections.emptyList();
        } else {
            synchronized (wja3o2vx62.o0000OOO) {
                list = (List) wja3o2vx62.o0000OOO.clone();
            }
        }
        boolean z = false;
        for (cWbN6pumKk cwbn6pumkk : list) {
            if (cwbn6pumkk != null) {
                if (cwbn6pumkk.o000Oo0.HISPj7KHQ7().a(c$b.STARTED)) {
                    cwbn6pumkk.o000Oo0.eyd3OXAZgV(c_b);
                    z = true;
                }
                Wja3o2vx62 wja3o2vx622 = cwbn6pumkk.o0000Oo;
                if (wja3o2vx622 != null) {
                    z |= Wja3o2vx62(wja3o2vx622, c_b);
                }
            }
        }
        return z;
    }

    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        printWriter.print(str);
        printWriter.print("Local FragmentActivity ");
        printWriter.print(Integer.toHexString(System.identityHashCode(this)));
        printWriter.println(" State:");
        String str2 = str + "  ";
        printWriter.print(str2);
        printWriter.print("mCreated=");
        printWriter.print(this.o0000OO0);
        printWriter.print(" mResumed=");
        printWriter.print(this.o0000Oo);
        printWriter.print(" mStopped=");
        printWriter.print(this.o0000OoO);
        if (getApplication() != null) {
            new C0418OooOoOO(this, getViewModelStore()).HISPj7KHQ7(str2, fileDescriptor, printWriter, strArr);
        }
        this.o0000OO.OooOO0O().OooOo0o(str, fileDescriptor, printWriter, strArr);
    }

    public final OooO00o getViewModelStore() {
        if (getApplication() != null) {
            if (this.mViewModelStore == null) {
                oOOO0O0O.OooOO0.OooO00o oooO00o = (oOOO0O0O.OooOO0.OooO00o) getLastNonConfigurationInstance();
                if (oooO00o != null) {
                    this.mViewModelStore = oooO00o.Wja3o2vx62;
                }
                if (this.mViewModelStore == null) {
                    this.mViewModelStore = new OooO00o();
                }
            }
            return this.mViewModelStore;
        }
        throw new IllegalStateException("Your activity is not yet attached to the Application instance. You can't request ViewModel before onCreate call.");
    }

    public final void onActivityResult(int i, int i2, Intent intent) {
        oOOO0O0O.OooOO0.OooO0O0 oooO0O0 = this.o0000OO;
        oooO0O0.OooOO0o();
        int i3 = i >> 16;
        if (i3 != 0) {
            int i4 = i3 - 1;
            String str = (String) this.o0000Oo0.R7N8DF4OVS(i4, (Integer) null);
            this.o0000Oo0.OyIbF7L6XB(i4);
            if (str == null) {
                Log.w(TAG, "Activity result delivered for unknown Fragment.");
                return;
            }
            cWbN6pumKk OooOO0 = oooO0O0.OooOO0(str);
            if (OooOO0 == null) {
                Log.w(TAG, "Activity result no fragment exists for who: ".concat(str));
            } else {
                OooOO0.OyIbF7L6XB(i & Settings.DEFAULT_INITIAL_WINDOW_SIZE, i2, intent);
            }
        } else {
            super.onActivityResult(i, i2, intent);
        }
    }

    public void onBackPressed() {
        Wja3o2vx62 OooOO0O = this.o0000OO.OooOO0O();
        if (OooOO0O.o000O0O || OooOO0O.o000Oo0 || !OooOO0O.Oooo0oO()) {
            super.onBackPressed();
        }
    }

    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        oOOO0O0O.OooOO0.OooO0O0 oooO0O0 = this.o0000OO;
        oooO0O0.OooOO0o();
        oooO0O0.eyd3OXAZgV();
    }

    public void onCreate(Bundle bundle) {
        OooO00o oooO00o;
        oOOO0O0O.OooOO0.OooO0O0 oooO0O0 = this.o0000OO;
        oooO0O0.HISPj7KHQ7();
        super.onCreate(bundle);
        oOOO0O0O.OooOO0.OooO00o oooO00o2 = (oOOO0O0O.OooOO0.OooO00o) getLastNonConfigurationInstance();
        if (!(oooO00o2 == null || (oooO00o = oooO00o2.Wja3o2vx62) == null || this.mViewModelStore != null)) {
            this.mViewModelStore = oooO00o;
        }
        if (bundle != null) {
            oooO0O0.OooOOO(bundle.getParcelable("android:support:fragments"), oooO00o2 != null ? oooO00o2.HISPj7KHQ7 : null);
            if (bundle.containsKey("android:support:next_request_index")) {
                this.o0000OOo = bundle.getInt("android:support:next_request_index");
                int[] intArray = bundle.getIntArray("android:support:request_indicies");
                String[] stringArray = bundle.getStringArray("android:support:request_fragment_who");
                if (intArray == null || stringArray == null || intArray.length != stringArray.length) {
                    Log.w(TAG, "Invalid requestCode mapping in savedInstanceState.");
                } else {
                    this.o0000Oo0 = new C0438OooO(intArray.length);
                    for (int i = 0; i < intArray.length; i++) {
                        this.o0000Oo0.SJowARcXwM(intArray[i], stringArray[i]);
                    }
                }
            }
        }
        if (this.o0000Oo0 == null) {
            this.o0000Oo0 = new C0438OooO();
            this.o0000OOo = 0;
        }
        oooO0O0.BsUTWEAMAI();
    }

    public final boolean onCreatePanelMenu(int i, Menu menu) {
        if (i != 0) {
            return super.onCreatePanelMenu(i, menu);
        }
        boolean onCreatePanelMenu = super.onCreatePanelMenu(i, menu);
        getMenuInflater();
        return onCreatePanelMenu | this.o0000OO.R7N8DF4OVS();
    }

    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        View OooOOO0 = this.o0000OO.OooOOO0(view, str, context, attributeSet);
        return OooOOO0 == null ? super.onCreateView(view, str, context, attributeSet) : OooOOO0;
    }

    public void onDestroy() {
        super.onDestroy();
        if (this.mViewModelStore != null && !isChangingConfigurations()) {
            this.mViewModelStore.Wja3o2vx62();
        }
        this.o0000OO.cWbN6pumKk();
    }

    public final void onLowMemory() {
        super.onLowMemory();
        this.o0000OO.SJowARcXwM();
    }

    public boolean onMenuItemSelected(int i, MenuItem menuItem) {
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        oOOO0O0O.OooOO0.OooO0O0 oooO0O0 = this.o0000OO;
        if (i == 0) {
            return oooO0O0.OooO00o();
        }
        if (i != 6) {
            return false;
        }
        return oooO0O0.DxDJysLV5r();
    }

    public final void onMultiWindowModeChanged(boolean z) {
        this.o0000OO.OyIbF7L6XB(z);
    }

    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        this.o0000OO.OooOO0o();
    }

    public void onPanelClosed(int i, Menu menu) {
        if (i == 0) {
            this.o0000OO.OooO0O0();
        }
        super.onPanelClosed(i, menu);
    }

    public void onPause() {
        super.onPause();
        this.o0000Oo = false;
        SJowARcXwM sJowARcXwM = this.o0000OOO;
        boolean hasMessages = sJowARcXwM.hasMessages(2);
        oOOO0O0O.OooOO0.OooO0O0 oooO0O0 = this.o0000OO;
        if (hasMessages) {
            sJowARcXwM.removeMessages(2);
            oooO0O0.OooO0o();
        }
        oooO0O0.OooO0OO();
    }

    public final void onPictureInPictureModeChanged(boolean z) {
        this.o0000OO.OooO0Oo(z);
    }

    public void onPostResume() {
        super.onPostResume();
        this.o0000OOO.removeMessages(2);
        oOOO0O0O.OooOO0.OooO0O0 oooO0O0 = this.o0000OO;
        oooO0O0.OooO0o();
        oooO0O0.OooO();
    }

    public final boolean onPreparePanel(int i, View view, Menu menu) {
        return (i != 0 || menu == null) ? super.onPreparePanel(i, view, menu) : super.onPreparePanel(0, view, menu) | this.o0000OO.OooO0o0();
    }

    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        oOOO0O0O.OooOO0.OooO0O0 oooO0O0 = this.o0000OO;
        oooO0O0.OooOO0o();
        int i2 = (i >> 16) & Settings.DEFAULT_INITIAL_WINDOW_SIZE;
        if (i2 != 0) {
            int i3 = i2 - 1;
            String str = (String) this.o0000Oo0.R7N8DF4OVS(i3, (Integer) null);
            this.o0000Oo0.OyIbF7L6XB(i3);
            if (str == null) {
                Log.w(TAG, "Activity result delivered for unknown Fragment.");
                return;
            }
            cWbN6pumKk OooOO0 = oooO0O0.OooOO0(str);
            if (OooOO0 == null) {
                Log.w(TAG, "Activity result no fragment exists for who: ".concat(str));
            } else {
                OooOO0.OooO0Oo(i & Settings.DEFAULT_INITIAL_WINDOW_SIZE, strArr, iArr);
            }
        }
    }

    public void onResume() {
        super.onResume();
        this.o0000OOO.sendEmptyMessage(2);
        this.o0000Oo = true;
        this.o0000OO.OooO();
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [oOOO0O0O.OooOO0.OooO00o, java.lang.Object] */
    public final Object onRetainNonConfigurationInstance() {
        C0408OooOO0o OooOOOO = this.o0000OO.OooOOOO();
        if (OooOOOO == null && this.mViewModelStore == null) {
            return null;
        }
        ? obj = new Object();
        obj.Wja3o2vx62 = this.mViewModelStore;
        obj.HISPj7KHQ7 = OooOOOO;
        return obj;
    }

    public void onSaveInstanceState(Bundle bundle) {
        oOOO0O0O.OooOO0.OooO0O0 oooO0O0;
        super.onSaveInstanceState(bundle);
        do {
            oooO0O0 = this.o0000OO;
        } while (Wja3o2vx62(oooO0O0.OooOO0O(), c$b.CREATED));
        Parcelable OooOOOo = oooO0O0.OooOOOo();
        if (OooOOOo != null) {
            bundle.putParcelable("android:support:fragments", OooOOOo);
        }
        if (this.o0000Oo0.OooO00o() > 0) {
            bundle.putInt("android:support:next_request_index", this.o0000OOo);
            int[] iArr = new int[this.o0000Oo0.OooO00o()];
            String[] strArr = new String[this.o0000Oo0.OooO00o()];
            for (int i = 0; i < this.o0000Oo0.OooO00o(); i++) {
                iArr[i] = this.o0000Oo0.cWbN6pumKk(i);
                strArr[i] = (String) this.o0000Oo0.OooO0O0(i);
            }
            bundle.putIntArray("android:support:request_indicies", iArr);
            bundle.putStringArray("android:support:request_fragment_who", strArr);
        }
    }

    public void onStart() {
        super.onStart();
        this.o0000OoO = false;
        boolean z = this.o0000OO0;
        oOOO0O0O.OooOO0.OooO0O0 oooO0O0 = this.o0000OO;
        if (!z) {
            this.o0000OO0 = true;
            oooO0O0.Wja3o2vx62();
        }
        oooO0O0.OooOO0o();
        oooO0O0.OooO();
        oooO0O0.OooO0oO();
    }

    public final void onStateNotSaved() {
        this.o0000OO.OooOO0o();
    }

    public void onStop() {
        oOOO0O0O.OooOO0.OooO0O0 oooO0O0;
        super.onStop();
        this.o0000OoO = true;
        do {
            oooO0O0 = this.o0000OO;
        } while (Wja3o2vx62(oooO0O0.OooOO0O(), c$b.CREATED));
        oooO0O0.OooO0oo();
    }

    public final void startActivityForResult(Intent intent, int i) {
        if (i != -1) {
            HISPj7KHQ7(i);
        }
        super.startActivityForResult(intent, i);
    }

    public final void startIntentSenderForResult(IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4) {
        if (i != -1) {
            HISPj7KHQ7(i);
        }
        super.startIntentSenderForResult(intentSender, i, intent, i2, i3, i4);
    }

    public final void startActivityForResult(Intent intent, int i, Bundle bundle) {
        if (i != -1) {
            HISPj7KHQ7(i);
        }
        super.startActivityForResult(intent, i, bundle);
    }

    public final void startIntentSenderForResult(IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4, Bundle bundle) {
        if (i != -1) {
            HISPj7KHQ7(i);
        }
        super.startIntentSenderForResult(intentSender, i, intent, i2, i3, i4, bundle);
    }

    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        View OooOOO0 = this.o0000OO.OooOOO0((View) null, str, context, attributeSet);
        return OooOOO0 == null ? super.onCreateView(str, context, attributeSet) : OooOOO0;
    }
}
