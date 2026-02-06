package com.bytedance.sdk.component.utils;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.view.View;
import com.bytedance.sdk.component.Da.Da;
import java.util.concurrent.ExecutorService;

public class vDE {
    private static Is Is;

    public interface Is {
        ExecutorService getAsyncStartActivityThreadPool();

        boolean isEnableAsyncStartActivity();

        boolean isStartActivityBySubThread();
    }

    /* renamed from: com.bytedance.sdk.component.utils.vDE$vDE  reason: collision with other inner class name */
    public interface C0060vDE {
        void Is();

        void Is(Throwable th);
    }

    /* access modifiers changed from: private */
    public static boolean Eq(Context context, Intent intent, C0060vDE vde) {
        if (!(context == null || intent == null)) {
            try {
                if (!(context instanceof Activity)) {
                    intent.addFlags(268435456);
                }
                context.startActivity(intent);
                if (vde == null) {
                    return true;
                }
                vde.Is();
                return true;
            } catch (Throwable th) {
                if (vde != null) {
                    vde.Is(th);
                }
            }
        }
        return false;
    }

    public static void Is(Is is) {
        Is = is;
    }

    public static void Is(final Context context, final Intent intent, final C0060vDE vde) {
        ExecutorService asyncStartActivityThreadPool;
        Is is = Is;
        if (is == null || !is.isStartActivityBySubThread() || (asyncStartActivityThreadPool = Is.getAsyncStartActivityThreadPool()) == null) {
            Eq(context, intent, vde);
        } else {
            asyncStartActivityThreadPool.execute(new Da("startAct") {
                public void run() {
                    boolean unused = vDE.Eq(context, intent, vde);
                }
            });
        }
    }

    public static boolean Is(final Context context, final Intent intent, final C0060vDE vde, boolean z) {
        Is is;
        ExecutorService asyncStartActivityThreadPool;
        if (!z || (is = Is) == null || !is.isEnableAsyncStartActivity() || (asyncStartActivityThreadPool = Is.getAsyncStartActivityThreadPool()) == null) {
            return Eq(context, intent, vde);
        }
        asyncStartActivityThreadPool.execute(new Da("startAct") {
            public void run() {
                boolean unused = vDE.Eq(context, intent, vde);
            }
        });
        return true;
    }

    public static Activity Is(View view) {
        View findViewById;
        Context context;
        if (view == null) {
            return null;
        }
        Context context2 = view.getContext();
        if (context2 instanceof Activity) {
            return (Activity) context2;
        }
        View rootView = view.getRootView();
        if (rootView == null || (findViewById = rootView.findViewById(16908290)) == null || (context = findViewById.getContext()) == null) {
            return null;
        }
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextWrapper) {
            Context baseContext = ((ContextWrapper) context).getBaseContext();
            if (baseContext instanceof Activity) {
                return (Activity) baseContext;
            }
        }
        return null;
    }
}
