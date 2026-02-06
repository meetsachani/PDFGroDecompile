package com.inmobi.media;

import android.graphics.Rect;
import android.view.View;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.x7  reason: case insensitive filesystem */
public final class C6074x7 implements sd {
    public final Rect a = new Rect();

    public final boolean a(View view, View view2, int i) {
        C8255OooO0o0.OooOOO0(view, "rootView");
        C8255OooO0o0.OooOOO0(view2, "adView");
        return true;
    }

    public final boolean a(View view, View view2, int i, Object obj) {
        C5828g8 mediaPlayer;
        if (!(obj instanceof C6018t7) || ((C6018t7) obj).t) {
            return false;
        }
        if (((view2 instanceof L8) && (mediaPlayer = ((L8) view2).getMediaPlayer()) != null && 3 != mediaPlayer.a) || view2 == null || !view2.isShown()) {
            return false;
        }
        if ((view != null ? view.getParent() : null) == null || !view2.getGlobalVisibleRect(this.a)) {
            return false;
        }
        long height = ((long) this.a.height()) * ((long) this.a.width());
        long width = ((long) view.getWidth()) * ((long) view.getHeight());
        if (width <= 0 || ((long) 100) * height < ((long) i) * width) {
            return false;
        }
        return true;
    }
}
