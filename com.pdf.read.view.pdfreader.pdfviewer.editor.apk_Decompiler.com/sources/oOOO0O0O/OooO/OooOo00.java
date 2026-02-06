package oOOO0O0O.OooO;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;

public final class OooOo00 {
    private Context a;

    /* renamed from: b  reason: collision with root package name */
    private int f3625b = -1;
    private ViewGroup c;
    private View d;
    private Runnable e;
    private Runnable f;

    public OooOo00(ViewGroup viewGroup, View view) {
        this.c = viewGroup;
        this.d = view;
    }

    public static OooOo00 HISPj7KHQ7(View view) {
        return (OooOo00) view.getTag(2131296933);
    }

    public final void Wja3o2vx62() {
        Runnable runnable;
        if (HISPj7KHQ7(this.c) == this && (runnable = this.f) != null) {
            runnable.run();
        }
    }
}
