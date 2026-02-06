package com.applovin.impl;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

public class c implements Application.ActivityLifecycleCallbacks {
    private final List a = Collections.synchronizedList(new ArrayList());

    /* renamed from: b  reason: collision with root package name */
    private WeakReference f3283b = new WeakReference((Object) null);
    private WeakReference c = new WeakReference((Object) null);

    public c(Context context) {
        if (context instanceof Activity) {
            Activity activity = (Activity) context;
            this.f3283b = new WeakReference(activity);
            if (activity.hasWindowFocus()) {
                this.c = this.f3283b;
            }
        }
        ((Application) context.getApplicationContext()).registerActivityLifecycleCallbacks(this);
    }

    public Activity a() {
        return (Activity) this.c.get();
    }

    public Activity b() {
        return (Activity) this.f3283b.get();
    }

    public void onActivityCreated(Activity activity, Bundle bundle) {
        Iterator it2 = new ArrayList(this.a).iterator();
        while (it2.hasNext()) {
            ((b) it2.next()).onActivityCreated(activity, bundle);
        }
    }

    public void onActivityDestroyed(Activity activity) {
        Iterator it2 = new ArrayList(this.a).iterator();
        while (it2.hasNext()) {
            ((b) it2.next()).onActivityDestroyed(activity);
        }
    }

    public void onActivityPaused(Activity activity) {
        this.c = new WeakReference((Object) null);
        Iterator it2 = new ArrayList(this.a).iterator();
        while (it2.hasNext()) {
            ((b) it2.next()).onActivityPaused(activity);
        }
    }

    public void onActivityResumed(Activity activity) {
        WeakReference weakReference = new WeakReference(activity);
        this.f3283b = weakReference;
        this.c = weakReference;
        Iterator it2 = new ArrayList(this.a).iterator();
        while (it2.hasNext()) {
            ((b) it2.next()).onActivityResumed(activity);
        }
    }

    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        Iterator it2 = new ArrayList(this.a).iterator();
        while (it2.hasNext()) {
            ((b) it2.next()).onActivitySaveInstanceState(activity, bundle);
        }
    }

    public void onActivityStarted(Activity activity) {
        Iterator it2 = new ArrayList(this.a).iterator();
        while (it2.hasNext()) {
            ((b) it2.next()).onActivityStarted(activity);
        }
    }

    public void onActivityStopped(Activity activity) {
        Iterator it2 = new ArrayList(this.a).iterator();
        while (it2.hasNext()) {
            ((b) it2.next()).onActivityStopped(activity);
        }
    }

    public void a(b bVar) {
        this.a.add(bVar);
    }

    public void b(b bVar) {
        this.a.remove(bVar);
    }
}
