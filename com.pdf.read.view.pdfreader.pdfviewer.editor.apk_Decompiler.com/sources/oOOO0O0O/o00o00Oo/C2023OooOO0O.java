package oOOO0O0O.o00O00oO;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import com.applovin.impl.y3;
import com.artifex.sonui.editor.NUIDocView;
import com.grow.common.utilities.caller.activity.CallEndActivity;
import com.inmobi.media.C5770ca;
import com.inmobi.media.C5824g4;
import com.inmobi.media.C6047v8;
import com.inmobi.media.Kc;
import com.moloco.sdk.internal.publisher.R7N8DF4OVS;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.o000OOo0.Wja3o2vx62;
import oOOO0O0O.o000Oooo.C1548OoooOOO;
import oOOO0O0O.o000Oooo.C1550OoooOo0;
import oOOO0O0O.o000Oooo.o00000;
import oOOO0O0O.o0OOo0Oo.C4236OooO0oo;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;

/* renamed from: oOOO0O0O.o00O00oO.OooOO0O  reason: case insensitive filesystem */
public final /* synthetic */ class C2023OooOO0O implements Runnable {
    public final /* synthetic */ boolean o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ Object o0000OOO;

    public /* synthetic */ C2023OooOO0O(int i, Object obj, boolean z) {
        this.o0000OO0 = i;
        this.o0000OOO = obj;
        this.o0000OO = z;
    }

    public final void run() {
        o00000 o00000 = null;
        boolean z = this.o0000OO;
        Object obj = this.o0000OOO;
        switch (this.o0000OO0) {
            case 0:
                C2024OooOO0o.HISPj7KHQ7((C2024OooOO0o) obj, z);
                return;
            case 1:
                ((y3) obj).a(z);
                return;
            case 2:
                ((NUIDocView) obj).lambda$goBack$13(z);
                return;
            case 3:
                ((C8275HISPj7KHQ7) ((R7N8DF4OVS) obj).o0000OO).OyIbF7L6XB(z);
                return;
            case 4:
                C4236OooO0oo.cWbN6pumKk((C4236OooO0oo) obj, z);
                return;
            case 5:
                View view = (View) obj;
                if (z) {
                    int i = C1550OoooOo0.HISPj7KHQ7;
                    if (Build.VERSION.SDK_INT >= 30) {
                        o00000 = C1548OoooOOO.Wja3o2vx62(view);
                    } else {
                        Context context = view.getContext();
                        while (true) {
                            if (context instanceof ContextWrapper) {
                                if (context instanceof Activity) {
                                    Window window = ((Activity) context).getWindow();
                                    if (window != null) {
                                        o00000 = new o00000(view, window);
                                    }
                                } else {
                                    context = ((ContextWrapper) context).getBaseContext();
                                }
                            }
                        }
                    }
                    if (o00000 != null) {
                        o00000.R7N8DF4OVS();
                        return;
                    }
                }
                ((InputMethodManager) Wja3o2vx62.getSystemService(view.getContext(), InputMethodManager.class)).showSoftInput(view, 1);
                return;
            case 6:
                CallEndActivity.OooO0o0((CallEndActivity) obj, z);
                return;
            case 7:
                int i2 = CallEndActivity.o0000OO;
                ((Function1) obj).invoke(Boolean.valueOf(z));
                return;
            case 8:
                C5770ca.a((Context) obj, z);
                return;
            case 9:
                C5824g4.a((C5824g4) obj, (Kc) null, z);
                return;
            default:
                C6047v8.a((C6047v8) obj, z);
                return;
        }
    }

    public /* synthetic */ C2023OooOO0O(View view) {
        this.o0000OO0 = 5;
        this.o0000OOO = view;
        this.o0000OO = false;
    }

    public /* synthetic */ C2023OooOO0O(CallEndActivity callEndActivity, boolean z) {
        this.o0000OO0 = 6;
        this.o0000OO = z;
        this.o0000OOO = callEndActivity;
    }
}
