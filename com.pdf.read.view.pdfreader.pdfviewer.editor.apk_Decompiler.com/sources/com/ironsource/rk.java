package com.ironsource;

import android.content.Context;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.webkit.WebView;
import androidx.core.app.NotificationCompat;
import com.ironsource.cl;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class rk extends WebView implements dl {
    private cl a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private up f5098b;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public rk(@NotNull Context context) {
        super(context);
        C8255OooO0o0.OooOOO0(context, "context");
    }

    public final void a() {
        this.f5098b = null;
    }

    public boolean onKeyDown(int i, @NotNull KeyEvent keyEvent) {
        up upVar;
        C8255OooO0o0.OooOOO0(keyEvent, NotificationCompat.CATEGORY_EVENT);
        if (i == 4 && (upVar = this.f5098b) != null && upVar.onBackButtonPressed()) {
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public rk(@NotNull Context context, @NotNull AttributeSet attributeSet) {
        super(context, attributeSet);
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(attributeSet, "attrs");
    }

    public final void a(@Nullable up upVar) {
        this.f5098b = upVar;
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public rk(@NotNull Context context, @NotNull AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(attributeSet, "attrs");
    }

    public void a(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "script");
        cl clVar = this.a;
        if (clVar != null) {
            if (!clVar.a()) {
                cl clVar2 = this.a;
                if (clVar2 != null) {
                    clVar2.a((WebView) this);
                } else {
                    C8255OooO0o0.Ooooo00("javascriptEngine");
                    throw null;
                }
            }
            cl clVar3 = this.a;
            if (clVar3 != null) {
                clVar3.a(str);
            } else {
                C8255OooO0o0.Ooooo00("javascriptEngine");
                throw null;
            }
        } else {
            C8255OooO0o0.Ooooo00("javascriptEngine");
            throw null;
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public rk(@NotNull Context context, @NotNull cl clVar) {
        this(context);
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(clVar, "javascriptEngine");
        this.a = clVar;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rk(Context context, cl clVar, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
        this(context, (i & 2) != 0 ? new cl.a(0, 1, (C8263OyIbF7L6XB) null) : clVar);
    }
}
