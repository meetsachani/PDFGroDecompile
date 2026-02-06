package com.inmobi.media;

import android.app.Activity;
import android.graphics.Point;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.core.app.NotificationCompat;
import com.inmobi.ads.rendering.InMobiAdActivity;
import java.lang.ref.WeakReference;
import oOOO0O0O.o0oo0OOO.C6530OooOO0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.b6  reason: case insensitive filesystem */
public final class C5751b6 extends P {
    public final WeakReference e;
    public final C6066x f;
    public final RelativeLayout g;
    public boolean h;
    public boolean i;
    public L8 j;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C5751b6(WeakReference weakReference, C6066x xVar, RelativeLayout relativeLayout) {
        super(relativeLayout);
        C8255OooO0o0.OooOOO0(weakReference, "activityRef");
        C8255OooO0o0.OooOOO0(xVar, "adContainer");
        C8255OooO0o0.OooOOO0(relativeLayout, "adBackgroundView");
        this.e = weakReference;
        this.f = xVar;
        this.g = relativeLayout;
    }

    public static final void a(C5751b6 b6Var, C8 c8) {
        C8255OooO0o0.OooOOO0(b6Var, "this$0");
        if (b6Var.f.getPlacementType() == 1) {
            Object obj = c8.t.get("didCompleteQ4");
            C8255OooO0o0.OooOO0O(obj, "null cannot be cast to non-null type kotlin.Boolean");
            if (((Boolean) obj).booleanValue()) {
                return;
            }
        }
        L8 l8 = b6Var.j;
        if (l8 != null) {
            l8.start();
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v4, resolved type: com.inmobi.media.C8} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v7, resolved type: com.inmobi.media.M8} */
    /* JADX WARNING: type inference failed for: r1v1 */
    /* JADX WARNING: type inference failed for: r1v11 */
    /* JADX WARNING: type inference failed for: r1v12 */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void b() {
        /*
            r4 = this;
            java.lang.ref.WeakReference r0 = r4.e
            java.lang.Object r0 = r0.get()
            android.app.Activity r0 = (android.app.Activity) r0
            boolean r1 = r0 instanceof com.inmobi.ads.rendering.InMobiAdActivity
            if (r1 != 0) goto L_0x000e
            r0 = 0
            goto L_0x0012
        L_0x000e:
            com.inmobi.ads.rendering.InMobiAdActivity r0 = (com.inmobi.ads.rendering.InMobiAdActivity) r0
            boolean r0 = r0.e
        L_0x0012:
            r1 = 0
            if (r0 == 0) goto L_0x0045
            com.inmobi.media.x r0 = r4.f
            boolean r2 = r0 instanceof com.inmobi.media.A8
            if (r2 == 0) goto L_0x003d
            com.inmobi.media.A8 r0 = (com.inmobi.media.A8) r0
            android.view.View r0 = r0.getVideoContainerView()
            boolean r2 = r0 instanceof com.inmobi.media.M8
            if (r2 == 0) goto L_0x0028
            r1 = r0
            com.inmobi.media.M8 r1 = (com.inmobi.media.M8) r1
        L_0x0028:
            if (r1 == 0) goto L_0x0089
            com.inmobi.media.L8 r0 = r1.getVideoView()
            java.lang.Object r0 = r0.getTag()
            java.lang.String r1 = "null cannot be cast to non-null type com.inmobi.ads.modelsv2.NativeVideoAsset"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0O(r0, r1)
            com.inmobi.media.C8 r0 = (com.inmobi.media.C8) r0
            r4.a(r0)
            goto L_0x0089
        L_0x003d:
            boolean r0 = r0 instanceof com.inmobi.media.C6018t7
            if (r0 == 0) goto L_0x0089
            r4.a(r1)
            goto L_0x0089
        L_0x0045:
            com.inmobi.media.x r0 = r4.f
            boolean r2 = r0 instanceof com.inmobi.media.A8
            if (r2 == 0) goto L_0x0070
            com.inmobi.media.L8 r2 = r4.j
            if (r2 == 0) goto L_0x0054
            java.lang.Object r2 = r2.getTag()
            goto L_0x0055
        L_0x0054:
            r2 = r1
        L_0x0055:
            boolean r3 = r2 instanceof com.inmobi.media.C8
            if (r3 == 0) goto L_0x005c
            r1 = r2
            com.inmobi.media.C8 r1 = (com.inmobi.media.C8) r1
        L_0x005c:
            if (r1 == 0) goto L_0x0077
            com.inmobi.media.t7 r0 = (com.inmobi.media.C6018t7) r0
            byte r0 = r0.a
            r2 = 1
            if (r2 != r0) goto L_0x006c
            com.inmobi.media.L8 r0 = r4.j
            if (r0 == 0) goto L_0x006c
            r0.f()
        L_0x006c:
            r4.a(r1)
            goto L_0x0077
        L_0x0070:
            boolean r0 = r0 instanceof com.inmobi.media.C6018t7
            if (r0 == 0) goto L_0x0077
            r4.a(r1)
        L_0x0077:
            android.util.SparseArray r0 = com.inmobi.ads.rendering.InMobiAdActivity.k
            com.inmobi.media.x r0 = r4.f
            java.lang.String r1 = "container"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r0, r1)
            android.util.SparseArray r1 = com.inmobi.ads.rendering.InMobiAdActivity.k
            int r0 = r0.hashCode()
            r1.remove(r0)
        L_0x0089:
            com.inmobi.media.x r0 = r4.f
            r0.b()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.C5751b6.b():void");
    }

    public final void c() {
        C6066x xVar = this.f;
        C8 c8 = null;
        if (xVar instanceof A8) {
            L8 l8 = this.j;
            Object tag = l8 != null ? l8.getTag() : null;
            if (tag instanceof C8) {
                c8 = (C8) tag;
            }
            if (c8 != null && this.h) {
                new Handler(Looper.getMainLooper()).postDelayed(new C6530OooOO0o(9, (Object) this, (Object) c8), 50);
            }
            try {
                if (!this.i) {
                    this.i = true;
                    C6052w fullScreenEventsListener = this.f.getFullScreenEventsListener();
                    if (fullScreenEventsListener != null) {
                        fullScreenEventsListener.a(c8);
                    }
                }
            } catch (Exception e2) {
                C6058w5 w5Var = C6058w5.a;
                C6058w5.d.a(C5765c5.a(e2, NotificationCompat.CATEGORY_EVENT));
            }
        } else if (xVar instanceof C6018t7) {
            try {
                if (!this.i) {
                    this.i = true;
                    C6052w fullScreenEventsListener2 = xVar.getFullScreenEventsListener();
                    if (fullScreenEventsListener2 != null) {
                        fullScreenEventsListener2.a((Object) null);
                    }
                }
            } catch (Exception e3) {
                C6058w5 w5Var2 = C6058w5.a;
                C6058w5.d.a(C5765c5.a(e3, NotificationCompat.CATEGORY_EVENT));
            }
        }
        this.h = false;
    }

    public final void d() {
        this.h = true;
        L8 l8 = this.j;
        if (l8 != null) {
            l8.pause();
        }
    }

    public final void f() {
        H7 h7;
        E7 e7;
        byte placementType = this.f.getPlacementType();
        this.g.setBackgroundColor(-16777216);
        Object dataModel = this.f.getDataModel();
        P7 p7 = dataModel instanceof P7 ? (P7) dataModel : null;
        Point point = (p7 == null || (h7 = p7.e) == null || (e7 = h7.d) == null) ? null : e7.a;
        C5923md viewableAd = this.f.getViewableAd();
        int i2 = 0;
        View a = viewableAd != null ? viewableAd.a((View) null, this.g, false) : null;
        C6066x xVar = this.f;
        if (xVar instanceof A8) {
            View videoContainerView = ((A8) xVar).getVideoContainerView();
            M8 m8 = videoContainerView instanceof M8 ? (M8) videoContainerView : null;
            if (m8 != null) {
                L8 videoView = m8.getVideoView();
                this.j = videoView;
                if (videoView != null) {
                    videoView.requestFocus();
                }
                L8 l8 = this.j;
                Object tag = l8 != null ? l8.getTag() : null;
                C8255OooO0o0.OooOO0O(tag, "null cannot be cast to non-null type com.inmobi.ads.modelsv2.NativeVideoAsset");
                C8 c8 = (C8) tag;
                D7 d7 = c8.w;
                if (d7 != null) {
                    c8.a((C8) d7);
                }
                if (placementType == 0) {
                    c8.t.put("placementType", (byte) 0);
                } else {
                    c8.t.put("placementType", (byte) 1);
                }
            }
        }
        if (a != null) {
            C8255OooO0o0.OooOO0(point);
            this.g.addView(a, new RelativeLayout.LayoutParams(point.x, point.y));
        }
        Activity activity = (Activity) this.e.get();
        if (activity != null && p7 != null) {
            byte b2 = p7.f4404b;
            if (b2 == 1) {
                i2 = 1;
            } else if (b2 != 2) {
                i2 = activity.getRequestedOrientation();
            }
            if (activity instanceof InMobiAdActivity) {
                R4 r4 = ((InMobiAdActivity) activity).a;
                if (r4 != null) {
                    r4.a.setRequestedOrientation(i2);
                } else {
                    C8255OooO0o0.Ooooo00("orientationHandler");
                    throw null;
                }
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:45:?, code lost:
        return;
     */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
    /* JADX WARNING: Missing exception handler attribute for start block: B:31:0x0060 */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x0068 A[Catch:{ Exception -> 0x0014 }] */
    /* JADX WARNING: Removed duplicated region for block: B:44:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void g() {
        /*
            r6 = this;
            com.inmobi.media.x r0 = r6.f     // Catch:{ Exception -> 0x0014 }
            com.inmobi.commons.core.configs.AdConfig r0 = r0.getAdConfig()     // Catch:{ Exception -> 0x0014 }
            com.inmobi.media.x r1 = r6.f     // Catch:{ Exception -> 0x0014 }
            com.inmobi.media.md r1 = r1.getViewableAd()     // Catch:{ Exception -> 0x0014 }
            r2 = 0
            if (r1 == 0) goto L_0x0016
            android.view.View r3 = r1.b()     // Catch:{ Exception -> 0x0014 }
            goto L_0x0017
        L_0x0014:
            r0 = move-exception
            goto L_0x006c
        L_0x0016:
            r3 = r2
        L_0x0017:
            if (r3 == 0) goto L_0x0084
            com.inmobi.media.x r3 = r6.f     // Catch:{ Exception -> 0x0014 }
            boolean r4 = r3 instanceof com.inmobi.media.A8     // Catch:{ Exception -> 0x0014 }
            if (r4 == 0) goto L_0x0058
            com.inmobi.media.L8 r3 = r6.j     // Catch:{ Exception -> 0x0014 }
            if (r3 == 0) goto L_0x0028
            java.lang.Object r3 = r3.getTag()     // Catch:{ Exception -> 0x0014 }
            goto L_0x0029
        L_0x0028:
            r3 = r2
        L_0x0029:
            boolean r4 = r3 instanceof com.inmobi.media.C8     // Catch:{ Exception -> 0x0014 }
            if (r4 == 0) goto L_0x0030
            com.inmobi.media.C8 r3 = (com.inmobi.media.C8) r3     // Catch:{ Exception -> 0x0014 }
            goto L_0x0031
        L_0x0030:
            r3 = r2
        L_0x0031:
            if (r3 == 0) goto L_0x0084
            com.inmobi.commons.core.configs.AdConfig$ViewabilityConfig r0 = r0.getViewability()     // Catch:{ Exception -> 0x0014 }
            int r4 = r0.getVideoImpressionMinTimeViewed()     // Catch:{ Exception -> 0x0014 }
            java.util.HashMap r3 = r3.F     // Catch:{ Exception -> 0x0014 }
            if (r3 == 0) goto L_0x0046
            java.lang.String r5 = "time"
            java.lang.Object r3 = r3.get(r5)     // Catch:{ Exception -> 0x0014 }
            goto L_0x0047
        L_0x0046:
            r3 = r2
        L_0x0047:
            boolean r5 = r3 instanceof java.lang.Integer     // Catch:{ Exception -> 0x0014 }
            if (r5 == 0) goto L_0x0051
            java.lang.Number r3 = (java.lang.Number) r3     // Catch:{ Exception -> 0x0014 }
            int r4 = r3.intValue()     // Catch:{ Exception -> 0x0014 }
        L_0x0051:
            r0.setVideoImpressionMinTimeViewed(r4)     // Catch:{ Exception -> 0x0014 }
            r1.a((java.util.HashMap) r2)     // Catch:{ Exception -> 0x0014 }
            goto L_0x0084
        L_0x0058:
            boolean r0 = r3 instanceof com.inmobi.media.C6018t7     // Catch:{ Exception -> 0x0014 }
            if (r0 == 0) goto L_0x0084
            r1.a((java.util.HashMap) r2)     // Catch:{ Exception -> 0x0060 }
            goto L_0x0084
        L_0x0060:
            com.inmobi.media.x r0 = r6.f     // Catch:{ Exception -> 0x0014 }
            com.inmobi.media.w r0 = r0.getFullScreenEventsListener()     // Catch:{ Exception -> 0x0014 }
            if (r0 == 0) goto L_0x0084
            r0.a()     // Catch:{ Exception -> 0x0014 }
            goto L_0x0084
        L_0x006c:
            com.inmobi.media.x r1 = r6.f
            com.inmobi.media.w r1 = r1.getFullScreenEventsListener()
            if (r1 == 0) goto L_0x0077
            r1.a()
        L_0x0077:
            com.inmobi.media.w5 r1 = com.inmobi.media.C6058w5.a
            java.lang.String r1 = "event"
            com.inmobi.media.d2 r0 = com.inmobi.media.C5765c5.a(r0, r1)
            com.inmobi.media.g6 r1 = com.inmobi.media.C6058w5.d
            r1.a((com.inmobi.media.C5777d2) r0)
        L_0x0084:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.C5751b6.g():void");
    }

    public final void a() {
        if (!this.f.c()) {
            C6066x xVar = this.f;
            if (xVar instanceof A8) {
                if (!((A8) xVar).f4569b.c) {
                    Activity activity = (Activity) this.e.get();
                    if (activity instanceof InMobiAdActivity) {
                        ((InMobiAdActivity) activity).e = true;
                    }
                    L8 l8 = this.j;
                    if (l8 == null) {
                        Activity activity2 = (Activity) this.e.get();
                        if (activity2 != null) {
                            activity2.finish();
                            return;
                        }
                        return;
                    }
                    Object tag = l8.getTag();
                    C8 c8 = tag instanceof C8 ? (C8) tag : null;
                    if (c8 != null) {
                        if (1 == ((C6018t7) xVar).a) {
                            l8.f();
                        }
                        try {
                            Object obj = c8.t.get("isFullScreen");
                            C8255OooO0o0.OooOO0O(obj, "null cannot be cast to non-null type kotlin.Boolean");
                            if (((Boolean) obj).booleanValue()) {
                                c8.t.put("seekPosition", Integer.valueOf(l8.getCurrentPosition()));
                                ((A8) xVar).b(c8);
                            }
                        } catch (Exception e2) {
                            I6.a((byte) 2, "InMobi", "SDK encountered unexpected error in closing video");
                            C6058w5 w5Var = C6058w5.a;
                            C6058w5.d.a(C5765c5.a(e2, NotificationCompat.CATEGORY_EVENT));
                        }
                    }
                }
            } else if (xVar instanceof C6018t7) {
                C6018t7 t7Var = (C6018t7) xVar;
                if (!t7Var.f4569b.c) {
                    t7Var.a();
                }
            } else {
                Activity activity3 = (Activity) this.e.get();
                if (activity3 != null) {
                    activity3.finish();
                }
            }
        }
    }

    public final void a(C8 c8) {
        try {
            C6052w fullScreenEventsListener = this.f.getFullScreenEventsListener();
            if (fullScreenEventsListener != null) {
                fullScreenEventsListener.b(c8);
            }
        } catch (Exception e2) {
            I6.a((byte) 2, "InMobi", "SDK encountered unexpected error while finishing fullscreen view");
            C6058w5 w5Var = C6058w5.a;
            C6058w5.d.a(C5765c5.a(e2, NotificationCompat.CATEGORY_EVENT));
        }
    }
}
