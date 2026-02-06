package com.inmobi.media;

import android.content.Context;
import android.view.View;
import androidx.core.app.NotificationCompat;
import com.inmobi.commons.core.configs.AdConfig;
import java.util.HashMap;
import java.util.Set;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.c9  reason: case insensitive filesystem */
public final class C5769c9 extends R8 {
    public final /* synthetic */ C5784d9 e;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C5769c9(C5784d9 d9Var) {
        super(d9Var);
        this.e = d9Var;
    }

    public final View a(Context context) {
        C8255OooO0o0.OooOOO0(context, "context");
        try {
            Context applicationContext = context.getApplicationContext();
            C8255OooO0o0.OooOO0o(applicationContext, "getApplicationContext(...)");
            return new Ya(applicationContext, (byte) 0, (Set) null, (String) null, false, (String) null, 0, (C5756bb) null, (C5810f5) null, 252);
        } catch (Exception e2) {
            HashMap hashMap = C5784d9.c;
            C6058w5 w5Var = C6058w5.a;
            C6058w5.d.a(C5765c5.a(e2, NotificationCompat.CATEGORY_EVENT));
            return null;
        }
    }

    public final void a(View view, D7 d7, AdConfig adConfig) {
        C8255OooO0o0.OooOOO0(view, "view");
        C8255OooO0o0.OooOOO0(d7, "asset");
        C8255OooO0o0.OooOOO0(adConfig, "adConfig");
        super.a(view, d7, adConfig);
        if (view instanceof Ya) {
            Ya ya = (Ya) view;
            this.e.getClass();
            try {
                String str = null;
                C5814f9 f9Var = d7 instanceof C5814f9 ? (C5814f9) d7 : null;
                ya.a((C5741ab) Ya.O0, adConfig);
                C5810f5 f5Var = ya.i;
                if (f5Var != null) {
                    String str2 = Ya.P0;
                    C8255OooO0o0.OooOO0o(str2, "TAG");
                    ((C5825g5) f5Var).a(str2, "disableUrlsToOpenInExternalApp " + ya);
                }
                ya.s = true;
                Object obj = d7.e;
                String str3 = obj instanceof String ? (String) obj : null;
                if (f9Var != null) {
                    str = f9Var.y;
                }
                if (str != null) {
                    int hashCode = str.hashCode();
                    if (hashCode != -1081286672) {
                        if (hashCode != 84303) {
                            if (hashCode != 2228139) {
                                if (hashCode == 83774455) {
                                    if (!str.equals("REF_HTML")) {
                                    }
                                }
                            } else if (!str.equals("HTML")) {
                            }
                            ya.c(str3);
                            return;
                        } else if (!str.equals("URL")) {
                        }
                    } else if (!str.equals("REF_IFRAME")) {
                    }
                    ya.d(str3);
                    return;
                }
                ya.d(str3);
            } catch (Exception e2) {
                C6058w5 w5Var = C6058w5.a;
                C6058w5.d.a(C5765c5.a(e2, NotificationCompat.CATEGORY_EVENT));
            }
        }
    }

    public final void a(View view) {
        C8255OooO0o0.OooOOO0(view, "view");
        if ((view instanceof Ya) && !((Ya) view).T) {
            super.a(view);
        }
    }
}
