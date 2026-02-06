package com.ironsource;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.ironsource.sdk.utils.Logger;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class yh extends FrameLayout {
    @NotNull
    private final String a = "ISNNativeAdContainer";
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private a f5362b;

    public interface a {
        void a(@NotNull zw zwVar);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public yh(@NotNull Context context) {
        super(context);
        C8255OooO0o0.OooOOO0(context, "context");
    }

    private final zw a() {
        boolean z = false;
        boolean z2 = getVisibility() == 0;
        if (getWindowVisibility() == 0) {
            z = true;
        }
        return new zw(z2, z, isShown());
    }

    @Nullable
    public final a getListener$mediationsdk_release() {
        return this.f5362b;
    }

    public void onVisibilityChanged(@NotNull View view, int i) {
        C8255OooO0o0.OooOOO0(view, "changedView");
        String str = this.a;
        Logger.i(str, "onVisibilityChanged: " + i);
        a aVar = this.f5362b;
        if (aVar != null) {
            aVar.a(a());
        }
    }

    public void onWindowVisibilityChanged(int i) {
        String str = this.a;
        Logger.i(str, "onWindowVisibilityChanged: " + i);
        a aVar = this.f5362b;
        if (aVar != null) {
            aVar.a(a());
        }
    }

    public final void setListener$mediationsdk_release(@Nullable a aVar) {
        this.f5362b = aVar;
    }
}
