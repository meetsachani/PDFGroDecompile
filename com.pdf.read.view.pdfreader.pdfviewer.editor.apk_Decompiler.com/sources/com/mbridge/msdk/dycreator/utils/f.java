package com.mbridge.msdk.dycreator.utils;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.mbridge.msdk.dycreator.engine.b;
import java.io.File;

public class f {

    /* renamed from: b  reason: collision with root package name */
    private static volatile f f5511b;
    private b a = null;

    private f(Context context) {
        b a2 = b.a();
        this.a = a2;
        a2.a(context, "");
    }

    public static f a(Context context) {
        if (f5511b == null) {
            synchronized (f.class) {
                try {
                    if (f5511b == null) {
                        f5511b = new f(context.getApplicationContext());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f5511b;
    }

    public View a(String str) {
        if (new File(str).exists()) {
            return this.a.e(str);
        }
        return null;
    }

    public View a(ViewGroup viewGroup, String str) {
        if (viewGroup != null && !TextUtils.isEmpty(str)) {
            if (viewGroup.getId() == str.hashCode()) {
                return viewGroup;
            }
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup.getChildAt(i);
                if (childAt.getId() == str.hashCode()) {
                    return childAt;
                }
                if (childAt instanceof ViewGroup) {
                    a((ViewGroup) childAt, str);
                }
            }
        }
        return null;
    }
}
