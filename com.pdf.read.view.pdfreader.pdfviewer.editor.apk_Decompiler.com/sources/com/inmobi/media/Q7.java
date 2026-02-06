package com.inmobi.media;

import android.os.Handler;
import android.os.Looper;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.viewpager.widget.PagerAdapter;
import oOOO0O0O.o0oo0OOO.C6530OooOO0o;
import oOOO0O0O.o0oo0OOO.C6537OooOOoo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class Q7 extends PagerAdapter implements C5903l8 {
    public final P7 a;

    /* renamed from: b  reason: collision with root package name */
    public final C5783d8 f4411b;
    public final String c = "Q7";
    public final int d = 50;
    public final Handler e = new Handler(Looper.getMainLooper());
    public boolean f;
    public final SparseArray g = new SparseArray();

    public Q7(P7 p7, C5783d8 d8Var) {
        C8255OooO0o0.OooOOO0(p7, "mNativeDataModel");
        C8255OooO0o0.OooOOO0(d8Var, "mNativeLayoutInflater");
        this.a = p7;
        this.f4411b = d8Var;
    }

    public static final void a(Object obj, Q7 q7) {
        C8255OooO0o0.OooOOO0(obj, "$item");
        C8255OooO0o0.OooOOO0(q7, "this$0");
        if (obj instanceof View) {
            C5783d8 d8Var = q7.f4411b;
            d8Var.getClass();
            d8Var.m.a((View) obj);
        }
    }

    public final void destroy() {
        this.f = true;
        int size = this.g.size();
        for (int i = 0; i < size; i++) {
            this.e.removeCallbacks((Runnable) this.g.get(this.g.keyAt(i)));
        }
        this.g.clear();
    }

    public final void destroyItem(ViewGroup viewGroup, int i, Object obj) {
        C8255OooO0o0.OooOOO0(viewGroup, "container");
        C8255OooO0o0.OooOOO0(obj, "item");
        if (obj instanceof View) {
            viewGroup.removeView((View) obj);
        }
        Runnable runnable = (Runnable) this.g.get(i);
        if (runnable != null) {
            this.e.removeCallbacks(runnable);
            C8255OooO0o0.OooOO0o(this.c, "TAG");
        }
        this.e.post(new C6530OooOO0o(5, obj, (Object) this));
    }

    public final int getCount() {
        return this.a.d();
    }

    public final int getItemPosition(Object obj) {
        C8255OooO0o0.OooOOO0(obj, "item");
        Object obj2 = null;
        View view = obj instanceof View ? (View) obj : null;
        if (view != null) {
            obj2 = view.getTag();
        }
        if (obj2 instanceof Integer) {
            return ((Number) obj2).intValue();
        }
        return -2;
    }

    public final Object instantiateItem(ViewGroup viewGroup, int i) {
        View view;
        C8255OooO0o0.OooOOO0(viewGroup, "container");
        C8255OooO0o0.OooOO0o(this.c, "TAG");
        H7 b2 = this.a.b(i);
        if (b2 == null || (view = a(i, viewGroup, b2)) == null) {
            view = new RelativeLayout(viewGroup.getContext());
        }
        view.setTag(Integer.valueOf(i));
        viewGroup.addView(view);
        return view;
    }

    public final boolean isViewFromObject(View view, Object obj) {
        C8255OooO0o0.OooOOO0(view, "view");
        C8255OooO0o0.OooOOO0(obj, "obj");
        return view.equals(obj);
    }

    public final ViewGroup a(int i, ViewGroup viewGroup, H7 h7) {
        C8255OooO0o0.OooOOO0(viewGroup, "parent");
        C8255OooO0o0.OooOOO0(h7, "pageContainerAsset");
        ViewGroup a2 = this.f4411b.a(viewGroup, h7);
        if (a2 != null) {
            int abs = Math.abs(this.f4411b.k - i);
            C6537OooOOoo oooOOoo = new C6537OooOOoo(this, i, a2, viewGroup, h7);
            this.g.put(i, oooOOoo);
            this.e.postDelayed(oooOOoo, (long) (abs * this.d));
        }
        return a2;
    }

    public static final void a(Q7 q7, int i, ViewGroup viewGroup, ViewGroup viewGroup2, H7 h7) {
        C8255OooO0o0.OooOOO0(q7, "this$0");
        C8255OooO0o0.OooOOO0(viewGroup, "$it");
        C8255OooO0o0.OooOOO0(viewGroup2, "$parent");
        C8255OooO0o0.OooOOO0(h7, "$pageContainerAsset");
        if (!q7.f) {
            q7.g.remove(i);
            C5783d8 d8Var = q7.f4411b;
            d8Var.getClass();
            d8Var.b(viewGroup, h7);
        }
    }
}
