package com.inmobi.ads.viewsv2;

import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.OooO0OO;
import com.inmobi.media.C5783d8;
import com.inmobi.media.C5858i8;
import com.inmobi.media.C5903l8;
import com.inmobi.media.H7;
import com.inmobi.media.P7;
import java.lang.ref.WeakReference;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class NativeRecyclerViewAdapter extends OooO0OO implements C5903l8 {
    public P7 a;

    /* renamed from: b  reason: collision with root package name */
    public C5783d8 f4326b;
    public final SparseArray c = new SparseArray();

    public NativeRecyclerViewAdapter(@NotNull P7 p7, @NotNull C5783d8 d8Var) {
        C8255OooO0o0.OooOOO0(p7, "nativeDataModel");
        C8255OooO0o0.OooOOO0(d8Var, "nativeLayoutInflater");
        this.a = p7;
        this.f4326b = d8Var;
    }

    @Nullable
    public ViewGroup buildScrollableView(int i, @NotNull ViewGroup viewGroup, @NotNull H7 h7) {
        C5783d8 d8Var;
        C8255OooO0o0.OooOOO0(viewGroup, "parent");
        C8255OooO0o0.OooOOO0(h7, "pageContainerAsset");
        C5783d8 d8Var2 = this.f4326b;
        ViewGroup a2 = d8Var2 != null ? d8Var2.a(viewGroup, h7) : null;
        if (!(a2 == null || (d8Var = this.f4326b) == null)) {
            d8Var.b(a2, h7);
        }
        return a2;
    }

    public void destroy() {
        P7 p7 = this.a;
        if (p7 != null) {
            p7.l = null;
            p7.g = null;
        }
        this.a = null;
        this.f4326b = null;
    }

    public int getItemCount() {
        P7 p7 = this.a;
        if (p7 != null) {
            return p7.d();
        }
        return 0;
    }

    public void onBindViewHolder(@NotNull C5858i8 i8Var, int i) {
        View view;
        C8255OooO0o0.OooOOO0(i8Var, "holder");
        P7 p7 = this.a;
        H7 b2 = p7 != null ? p7.b(i) : null;
        WeakReference weakReference = (WeakReference) this.c.get(i);
        if (b2 != null) {
            if (weakReference == null || (view = (View) weakReference.get()) == null) {
                view = buildScrollableView(i, i8Var.a, b2);
            }
            if (view != null) {
                if (i != getItemCount() - 1) {
                    i8Var.a.setPadding(0, 0, 16, 0);
                }
                i8Var.a.addView(view);
                this.c.put(i, new WeakReference(view));
            }
        }
    }

    @NotNull
    public C5858i8 onCreateViewHolder(@NotNull ViewGroup viewGroup, int i) {
        C8255OooO0o0.OooOOO0(viewGroup, "parent");
        return new C5858i8(new FrameLayout(viewGroup.getContext()));
    }

    public void onViewRecycled(@NotNull C5858i8 i8Var) {
        C8255OooO0o0.OooOOO0(i8Var, "holder");
        i8Var.a.removeAllViews();
        super.onViewRecycled(i8Var);
    }
}
