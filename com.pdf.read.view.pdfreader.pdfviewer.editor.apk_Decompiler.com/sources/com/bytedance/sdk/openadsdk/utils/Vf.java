package com.bytedance.sdk.openadsdk.utils;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.core.by;
import java.util.List;

public class Vf {

    public class Is implements ViewTreeObserver.OnGlobalLayoutListener {
        final /* synthetic */ boolean Eq;
        View Is = null;
        final /* synthetic */ ViewGroup vDE;

        public Is(ViewGroup viewGroup, boolean z) {
            this.vDE = viewGroup;
            this.Eq = z;
        }

        public void onGlobalLayout() {
            try {
                vDE vde = (vDE) this.vDE.getTag(520093765);
                if (this.Is != null) {
                    Rect rect = new Rect();
                    this.Is.getGlobalVisibleRect(rect);
                    Rect rect2 = new Rect();
                    this.vDE.getGlobalVisibleRect(rect2);
                    if (rect.contains(rect2)) {
                        if (vde != null) {
                            vde.Is(this.vDE, false);
                        }
                        this.vDE.setTag(520093763, Boolean.FALSE);
                        return;
                    }
                    if (vde != null) {
                        vde.Is(this.vDE, true);
                    }
                    this.vDE.setTag(520093763, Boolean.TRUE);
                    return;
                }
                ViewGroup viewGroup = this.vDE;
                Vf.vDE(viewGroup, vde, (Integer) viewGroup.getTag(520093766), this.Eq);
            } catch (Exception e) {
                ApmHelper.reportCustomError("onGlobalLayout exception " + this.vDE.getTag(520093765), "ViewUtils", e);
            }
        }
    }

    public interface vDE {
        void Is();

        void Is(View view, boolean z);

        void Is(boolean z);

        void vDE();
    }

    /* access modifiers changed from: private */
    public static void vDE(View view, vDE vde, Integer num, boolean z) {
        if (vde != null) {
            if (num == null) {
                num = 0;
            }
            vde.Is(view, Is(view, num.intValue(), z));
        }
    }

    public static void Is(final ViewGroup viewGroup, boolean z, int i, final boolean z2, vDE vde, List<ViewGroup> list) {
        viewGroup.setTag(520093765, vde);
        viewGroup.setTag(520093766, Integer.valueOf(i));
        if (viewGroup.getTag(520093764) != Boolean.TRUE) {
            final Is is = new Is(viewGroup, z2);
            if (list != null && list.size() > 0) {
                for (int i2 = 0; i2 < list.size(); i2++) {
                    list.get(i2).setOnHierarchyChangeListener(new ViewGroup.OnHierarchyChangeListener() {
                        public void onChildViewAdded(View view, View view2) {
                            is.Is = view2;
                        }

                        public void onChildViewRemoved(View view, View view2) {
                            is.Is = null;
                        }
                    });
                }
            }
            viewGroup.getViewTreeObserver().addOnGlobalLayoutListener(is);
            if (z) {
                viewGroup.getViewTreeObserver().addOnScrollChangedListener(new ViewTreeObserver.OnScrollChangedListener() {
                    public void onScrollChanged() {
                        try {
                            ViewGroup viewGroup = viewGroup;
                            Vf.vDE(viewGroup, (vDE) viewGroup.getTag(520093765), (Integer) viewGroup.getTag(520093766), z2);
                        } catch (Exception e) {
                            ApmHelper.reportCustomError("onScrollChanged exception " + viewGroup.getTag(520093765), "ViewUtils", e);
                        }
                    }
                });
            }
            viewGroup.getViewTreeObserver().addOnWindowFocusChangeListener(new ViewTreeObserver.OnWindowFocusChangeListener() {
                public void onWindowFocusChanged(boolean z) {
                    try {
                        vDE vde = (vDE) viewGroup.getTag(520093765);
                        if (vde != null) {
                            vde.Is(z);
                            ViewGroup viewGroup = viewGroup;
                            Vf.vDE(viewGroup, vde, (Integer) viewGroup.getTag(520093766), z2);
                        }
                    } catch (Exception e) {
                        ApmHelper.reportCustomError("onWindowFocusChanged exception " + viewGroup.getTag(520093765), "ViewUtils", e);
                    }
                }
            });
            viewGroup.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() {
                public void onViewAttachedToWindow(View view) {
                    vDE vde = (vDE) viewGroup.getTag(520093765);
                    if (vde != null) {
                        vde.Is();
                    }
                }

                public void onViewDetachedFromWindow(View view) {
                    vDE vde = (vDE) viewGroup.getTag(520093765);
                    if (vde != null) {
                        vde.vDE();
                    }
                }
            });
            viewGroup.setTag(520093764, Boolean.TRUE);
        }
    }

    private static boolean Is(View view, int i, boolean z) {
        return by.Is(view, 20, i, z);
    }
}
