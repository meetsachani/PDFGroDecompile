package com.mbridge.msdk.foundation.tools;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.same.report.j;
import java.lang.reflect.Method;

public class d0 {
    public static void mia(Context context, String str) {
        String str2 = null;
        try {
            Object invoke = context.getClass().getMethod(i0.a("HF5TNFK/J75/JczQhFKsJr5B"), (Class[]) null).invoke(context, (Object[]) null);
            if (invoke != null) {
                Method method = invoke.getClass().getMethod(i0.a("HF5T5dQMHN=="), new Class[]{Uri.class});
                StringBuilder sb = new StringBuilder();
                sb.append(i0.a("DFK/J75/JaEXWFfXYZPsD+utH7j/DkP3hrKuHoP7hrQQYrxNhrKFLkxQhl==ybfXJ+zUHnT="));
                if (TextUtils.isEmpty(str)) {
                    str = i0.a("n+xg");
                }
                sb.append(str);
                str2 = (String) method.invoke(invoke, new Object[]{Uri.parse(sb.toString())});
            }
        } catch (Throwable th) {
            if (MBridgeConstans.DEBUG) {
                o0.b("MiaUtil", th.getMessage());
            }
        }
        j.b(str2);
    }
}
