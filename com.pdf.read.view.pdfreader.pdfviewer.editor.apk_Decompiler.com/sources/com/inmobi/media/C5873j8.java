package com.inmobi.media;

import android.content.Context;
import java.lang.ref.WeakReference;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.Nullable;

/* renamed from: com.inmobi.media.j8  reason: case insensitive filesystem */
public final class C5873j8 extends J7 {
    public WeakReference a;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C5873j8(Context context) {
        super(context);
        C8255OooO0o0.OooOOO0(context, "context");
    }

    @Nullable
    public final C6018t7 getNativeStrandAd() {
        WeakReference weakReference = this.a;
        if (weakReference != null) {
            return (C6018t7) weakReference.get();
        }
        return null;
    }

    public final void setNativeStrandAd(@Nullable C6018t7 t7Var) {
        this.a = new WeakReference(t7Var);
    }
}
