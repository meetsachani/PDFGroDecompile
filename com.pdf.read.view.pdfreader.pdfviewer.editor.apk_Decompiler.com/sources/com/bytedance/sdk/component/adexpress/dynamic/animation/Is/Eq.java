package com.bytedance.sdk.component.adexpress.dynamic.animation.Is;

import android.view.View;
import android.view.ViewGroup;
import com.bytedance.sdk.component.adexpress.dynamic.EM.Is;

public class Eq {
    private static volatile Eq Is;

    private Eq() {
    }

    public static Eq Is() {
        if (Is == null) {
            synchronized (Eq.class) {
                try {
                    if (Is == null) {
                        Is = new Eq();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return Is;
    }

    public EM Is(View view, Is is) {
        if (is == null) {
            return null;
        }
        if (view.getParent() != null) {
            ((ViewGroup) view.getParent()).setClipChildren(false);
        }
        if (view.getParent().getParent() != null) {
            ((ViewGroup) view.getParent().getParent()).setClipChildren(false);
        }
        if ("scale".equals(is.VH())) {
            return new PLq(view, is);
        }
        if ("translate".equals(is.VH())) {
            return new sWS(view, is);
        }
        if ("ripple".equals(is.VH())) {
            return new Da(view, is);
        }
        if ("marquee".equals(is.VH())) {
            return new bTR(view, is);
        }
        if ("waggle".equals(is.VH())) {
            return new YWK(view, is);
        }
        if ("shine".equals(is.VH())) {
            return new eAq(view, is);
        }
        if ("swing".equals(is.VH())) {
            return new Bm(view, is);
        }
        if ("fade".equals(is.VH())) {
            return new Is(view, is);
        }
        if ("rubIn".equals(is.VH())) {
            return new nO(view, is);
        }
        if ("rotate".equals(is.VH())) {
            return new VH(view, is);
        }
        if ("cutIn".equals(is.VH())) {
            return new rJU(view, is);
        }
        if ("stretch".equals(is.VH())) {
            return new vZ(view, is);
        }
        if ("bounce".equals(is.VH())) {
            return new eV(view, is);
        }
        return null;
    }
}
