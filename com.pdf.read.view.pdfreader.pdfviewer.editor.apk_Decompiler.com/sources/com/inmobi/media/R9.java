package com.inmobi.media;

import android.app.Application;
import android.content.Context;
import com.squareup.picasso.Callback;
import com.squareup.picasso.Picasso;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class R9 {
    public static final R9 a = new R9();

    /* renamed from: b  reason: collision with root package name */
    public static volatile Picasso f4418b;
    public static final Object c = new Object();
    public static final ArrayList d = new ArrayList();
    public static final Q9 e = new Q9();

    public static final /* synthetic */ String d() {
        return "R9";
    }

    public static final WeakReference a(R9 r9, Context context) {
        r9.getClass();
        int size = d.size();
        for (int i = 0; i < size; i++) {
            ArrayList arrayList = d;
            Context context2 = (Context) ((WeakReference) arrayList.get(i)).get();
            if (context2 != null && context2.equals(context)) {
                return (WeakReference) arrayList.get(i);
            }
        }
        return null;
    }

    @NotNull
    public final Picasso a(@NotNull Context context) {
        WeakReference weakReference;
        Picasso picasso;
        C8255OooO0o0.OooOOO0(context, "context");
        synchronized (c) {
            try {
                int size = d.size();
                int i = 0;
                while (true) {
                    if (i >= size) {
                        weakReference = null;
                        break;
                    }
                    ArrayList arrayList = d;
                    Context context2 = (Context) ((WeakReference) arrayList.get(i)).get();
                    if (context2 != null && C8255OooO0o0.OooO0o(context2, context)) {
                        weakReference = (WeakReference) arrayList.get(i);
                        break;
                    }
                    i++;
                }
                if (weakReference == null) {
                    d.add(new WeakReference(context));
                }
                picasso = f4418b;
                if (picasso == null) {
                    picasso = new Picasso.Builder(context).build();
                    f4418b = picasso;
                    Kb.a(context, (Application.ActivityLifecycleCallbacks) e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        C8255OooO0o0.OooOO0o(picasso, "synchronized(...)");
        return picasso;
    }

    @Nullable
    public final Object a(@NotNull InvocationHandler invocationHandler) {
        C8255OooO0o0.OooOOO0(invocationHandler, "connectionCallbackHandler");
        Class<Callback> cls = Callback.class;
        try {
            return Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, invocationHandler);
        } catch (Exception unused) {
            return null;
        }
    }
}
