package oOOO0O0O.OoooO0;

import android.content.Context;
import android.os.Build;
import android.util.Log;
import android.view.MenuItem;
import android.widget.PopupWindow;
import java.lang.reflect.Method;
import oOOO0O0O.OoooO00.C0744OooO0Oo;
import oOOO0O0O.OoooO00.OooO0o;

public final class o0OOO0o extends C0738o00oO0o implements o00oO0O {
    private static final String TAG = "MenuPopupWindow";
    private static Method sSetTouchModalMethod;
    private o00oO0O mHoverListener;

    static {
        try {
            if (Build.VERSION.SDK_INT <= 28) {
                sSetTouchModalMethod = PopupWindow.class.getDeclaredMethod("setTouchModal", new Class[]{Boolean.TYPE});
            }
        } catch (NoSuchMethodException unused) {
            Log.i(TAG, "Could not find method setTouchModal() on PopupWindow. Oh well.");
        }
    }

    public final void OooO00o(C0744OooO0Oo oooO0Oo, OooO0o oooO0o) {
        o00oO0O o00oo0o = this.mHoverListener;
        if (o00oo0o != null) {
            o00oo0o.OooO00o(oooO0Oo, oooO0o);
        }
    }

    public final void OooO0Oo(C0744OooO0Oo oooO0Oo, MenuItem menuItem) {
        o00oO0O o00oo0o = this.mHoverListener;
        if (o00oo0o != null) {
            o00oo0o.OooO0Oo(oooO0Oo, menuItem);
        }
    }

    public final C0718Oooooo OooO0oO(Context context, boolean z) {
        C0741o0ooOoO o0ooooo = new C0741o0ooOoO(context, z);
        o0ooooo.setHoverListener(this);
        return o0ooooo;
    }

    public final void OooOo0() {
        int i = Build.VERSION.SDK_INT;
        C0685OooOo0O oooOo0O = this.o0000Oo0;
        if (i <= 28) {
            Method method = sSetTouchModalMethod;
            if (method != null) {
                try {
                    method.invoke(oooOo0O, new Object[]{Boolean.FALSE});
                } catch (Exception unused) {
                    Log.i(TAG, "Could not invoke setTouchModal() on PopupWindow. Oh well.");
                }
            }
        } else {
            o0ooOOo.HISPj7KHQ7(oooOo0O, false);
        }
    }

    public final void OooOo00(o00oO0O o00oo0o) {
        this.mHoverListener = o00oo0o;
    }
}
