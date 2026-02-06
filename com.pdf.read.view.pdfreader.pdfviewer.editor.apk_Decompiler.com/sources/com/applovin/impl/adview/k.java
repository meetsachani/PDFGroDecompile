package com.applovin.impl.adview;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.applovin.impl.x1;

public class k extends View {
    private final x1 a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f3274b;

    public interface a {
        void a();

        void onFailure();
    }

    public k(x1 x1Var, Context context) {
        super(context);
        this.a = x1Var;
        setClickable(false);
        setFocusable(false);
    }

    public boolean a() {
        return this.f3274b;
    }

    public void b() {
        a((a) null);
    }

    public String getIdentifier() {
        return this.a.b();
    }

    public void a(a aVar) {
        if (!this.f3274b) {
            Drawable a2 = this.a.a();
            if (a2 != null) {
                setBackground(a2);
                this.f3274b = true;
                if (aVar != null) {
                    aVar.a();
                }
            } else if (aVar != null) {
                aVar.onFailure();
            }
        } else if (aVar != null) {
            aVar.a();
        }
    }
}
