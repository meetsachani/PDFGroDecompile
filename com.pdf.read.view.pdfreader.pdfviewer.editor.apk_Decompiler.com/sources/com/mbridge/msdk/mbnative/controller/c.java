package com.mbridge.msdk.mbnative.controller;

import android.os.Handler;
import android.view.View;
import android.view.ViewTreeObserver;
import com.mbridge.msdk.foundation.tools.b1;
import com.mbridge.msdk.foundation.tools.o0;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

public class c {
    /* access modifiers changed from: private */
    public WeakReference<ViewTreeObserver> a;

    /* renamed from: b  reason: collision with root package name */
    private List<View> f5722b;
    /* access modifiers changed from: private */
    public ViewTreeObserver.OnPreDrawListener c = null;
    private d d;
    private Handler e;
    private boolean f;
    private int g;

    public class a implements ViewTreeObserver.OnPreDrawListener {
        public a() {
        }

        public boolean onPreDraw() {
            c.this.b();
            return true;
        }
    }

    public class b implements Runnable {
        public b() {
        }

        public void run() {
            c.this.d();
        }
    }

    /* renamed from: com.mbridge.msdk.mbnative.controller.c$c  reason: collision with other inner class name */
    public class C0195c implements Runnable {
        final /* synthetic */ View a;

        public C0195c(View view) {
            this.a = view;
        }

        public void run() {
            ViewTreeObserver viewTreeObserver = this.a.getViewTreeObserver();
            if (viewTreeObserver == null || viewTreeObserver.isAlive()) {
                WeakReference unused = c.this.a = new WeakReference(viewTreeObserver);
                if (c.this.c != null) {
                    viewTreeObserver.addOnPreDrawListener(c.this.c);
                }
            }
        }
    }

    public interface d {
        void a(ArrayList<View> arrayList, ArrayList<View> arrayList2);
    }

    public c(List<View> list, d dVar, Handler handler, int i) {
        ArrayList arrayList = new ArrayList();
        this.f5722b = arrayList;
        this.d = dVar;
        this.e = handler;
        this.g = i;
        if (list != null) {
            this.f5722b = list;
        } else {
            arrayList.clear();
        }
        c();
    }

    /* access modifiers changed from: private */
    public void d() {
        try {
            this.f = false;
            List<View> list = this.f5722b;
            if (list != null && list.size() > 0) {
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                for (int i = 0; i < this.f5722b.size(); i++) {
                    View view = this.f5722b.get(i);
                    if (b(view)) {
                        arrayList.add(view);
                    } else {
                        arrayList2.add(view);
                    }
                }
                d dVar = this.d;
                if (dVar != null) {
                    dVar.a(arrayList, arrayList2);
                }
                if (arrayList.size() > 0) {
                    a();
                }
                arrayList.clear();
                arrayList2.clear();
            }
        } catch (Exception unused) {
        }
    }

    /* access modifiers changed from: private */
    public void b() {
        if (!this.f) {
            Handler handler = this.e;
            if (handler != null) {
                if (this.g == 1) {
                    d();
                } else {
                    handler.postDelayed(new b(), 100);
                }
            }
            this.f = true;
        }
    }

    private void c() {
        try {
            b();
        } catch (Throwable th) {
            o0.b("ImpressionTracker", th.getMessage(), th);
        }
        try {
            this.c = new a();
        } catch (Throwable th2) {
            o0.b("ImpressionTracker", th2.getMessage(), th2);
        }
    }

    public void a(View view) {
        View view2;
        if (view != null) {
            view2 = f.a(view.getContext(), view);
            this.f5722b.add(view);
        } else {
            List<View> list = this.f5722b;
            view2 = null;
            if (list != null && list.size() > 0) {
                int i = 0;
                while (i < this.f5722b.size() && ((r1 = this.f5722b.get(i)) == null || (view2 = f.a(r1.getContext(), r1)) == null)) {
                    i++;
                }
            }
        }
        if (view2 != null) {
            view2.post(new C0195c(view2));
        }
    }

    private boolean b(View view) {
        return !b1.a(view, this.g);
    }

    public void a() {
        try {
            this.f = false;
            WeakReference<ViewTreeObserver> weakReference = this.a;
            if (!(weakReference == null || weakReference.get() == null)) {
                ViewTreeObserver viewTreeObserver = this.a.get();
                if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
                    viewTreeObserver.removeOnPreDrawListener(this.c);
                }
                this.a.clear();
            }
            this.d = null;
            this.c = null;
            List<View> list = this.f5722b;
            if (list != null) {
                list.clear();
            }
            this.f5722b = null;
        } catch (Throwable unused) {
        }
    }
}
