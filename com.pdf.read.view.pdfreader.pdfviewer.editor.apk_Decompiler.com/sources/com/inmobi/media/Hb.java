package com.inmobi.media;

import android.content.Context;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.inmobi.ads.viewsv2.NativeRecyclerViewAdapter;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class Hb extends C5888k8 {

    /* renamed from: b  reason: collision with root package name */
    public RecyclerView f4359b;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public Hb(Context context) {
        super(context, (byte) 1);
        C8255OooO0o0.OooOOO0(context, "context");
    }

    public final void a(H7 h7, C5903l8 l8Var, int i, int i2, C5783d8 d8Var) {
        C8255OooO0o0.OooOOO0(h7, "scrollableContainerAsset");
        C8255OooO0o0.OooOOO0(l8Var, "dataSource");
        RecyclerView recyclerView = new RecyclerView(getContext());
        this.f4359b = recyclerView;
        recyclerView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        recyclerView.getContext();
        recyclerView.setLayoutManager(new LinearLayoutManager(0, false));
        recyclerView.setAdapter(l8Var instanceof NativeRecyclerViewAdapter ? (NativeRecyclerViewAdapter) l8Var : null);
        addView(this.f4359b);
    }
}
