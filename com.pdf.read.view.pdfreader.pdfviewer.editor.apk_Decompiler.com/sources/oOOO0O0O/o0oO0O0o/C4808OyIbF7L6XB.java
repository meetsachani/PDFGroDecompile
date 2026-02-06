package oOOO0O0O.o0oO0O0o;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import oOOO0O0O.o0O0O0oo.C3778eyd3OXAZgV;
import oOOO0O0O.o0ooO.Wja3o2vx62;

/* renamed from: oOOO0O0O.o0oO0O0o.OyIbF7L6XB  reason: case insensitive filesystem */
public final class C4808OyIbF7L6XB extends C3778eyd3OXAZgV {
    private final Handler handler;
    public final int o0000OO0;
    private Bitmap resource;
    private final long targetTime;

    public C4808OyIbF7L6XB(Handler handler2, int i, long j) {
        this.handler = handler2;
        this.o0000OO0 = i;
        this.targetTime = j;
    }

    public final Bitmap HISPj7KHQ7() {
        return this.resource;
    }

    public final void onLoadCleared(Drawable drawable) {
        this.resource = null;
    }

    public final void onResourceReady(Object obj, Wja3o2vx62 wja3o2vx62) {
        this.resource = (Bitmap) obj;
        this.handler.sendMessageAtTime(this.handler.obtainMessage(1, this), this.targetTime);
    }
}
