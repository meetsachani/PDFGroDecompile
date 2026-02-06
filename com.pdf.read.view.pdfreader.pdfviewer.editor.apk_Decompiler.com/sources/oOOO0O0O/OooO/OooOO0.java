package oOOO0O0O.OooO;

import android.graphics.PointF;
import android.view.View;

public final class OooOO0 {
    private int a;

    /* renamed from: b  reason: collision with root package name */
    private int f3623b;
    private int c;
    private int d;
    private View e;
    private int f;
    private int g;

    public OooOO0(View view) {
        this.e = view;
    }

    public final void HISPj7KHQ7(PointF pointF) {
        this.a = Math.round(pointF.x);
        int round = Math.round(pointF.y);
        this.f3623b = round;
        int i = this.f + 1;
        this.f = i;
        if (i == this.g) {
            eyd3OXAZgV.eyd3OXAZgV(this.e, this.a, round, this.c, this.d);
            this.f = 0;
            this.g = 0;
        }
    }

    public final void Wja3o2vx62(PointF pointF) {
        this.c = Math.round(pointF.x);
        int round = Math.round(pointF.y);
        this.d = round;
        int i = this.g + 1;
        this.g = i;
        if (this.f == i) {
            eyd3OXAZgV.eyd3OXAZgV(this.e, this.a, this.f3623b, this.c, round);
            this.f = 0;
            this.g = 0;
        }
    }
}
