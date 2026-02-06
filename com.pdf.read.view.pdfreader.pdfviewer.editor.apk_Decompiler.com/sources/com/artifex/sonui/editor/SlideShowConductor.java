package com.artifex.sonui.editor;

import android.graphics.PointF;
import android.graphics.RectF;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.artifex.solib.SODoc;
import com.artifex.solib.SOPage;
import com.artifex.solib.animation.SOAnimationColourEffectCommand;
import com.artifex.solib.animation.SOAnimationCommand;
import com.artifex.solib.animation.SOAnimationDisposeCommand;
import com.artifex.solib.animation.SOAnimationEasings;
import com.artifex.solib.animation.SOAnimationFadeCommand;
import com.artifex.solib.animation.SOAnimationMoveCommand;
import com.artifex.solib.animation.SOAnimationPlotCommand;
import com.artifex.solib.animation.SOAnimationRenderCommand;
import com.artifex.solib.animation.SOAnimationRotateCommand;
import com.artifex.solib.animation.SOAnimationScaleCommand;
import com.artifex.solib.animation.SOAnimationSetOpacityCommand;
import com.artifex.solib.animation.SOAnimationSetPositionCommand;
import com.artifex.solib.animation.SOAnimationSetTransformCommand;
import com.artifex.solib.animation.SOAnimationSetVisibilityCommand;
import com.artifex.solib.animation.SOAnimationWaitForEventCommand;
import com.artifex.solib.animation.SOAnimationWaitForLayerCommand;
import com.artifex.solib.animation.SOAnimationWaitForTimeCommand;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.Timer;
import java.util.TimerTask;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public final class SlideShowConductor {
    private final SODoc a;

    /* renamed from: b  reason: collision with root package name */
    private final SOPage f3888b;
    private boolean c;
    private boolean d;
    private int e;
    private SOAnimationCommand[] f;
    private ArrayList<c> g;
    private Timer h;
    /* access modifiers changed from: private */
    public final SlideShowConductorViewManager i;
    /* access modifiers changed from: private */
    public String j = "SlideShowConductor";
    /* access modifiers changed from: private */
    public boolean k = false;
    /* access modifiers changed from: private */
    public boolean l = false;

    public final class a extends l {

        /* renamed from: b  reason: collision with root package name */
        private com.artifex.sonui.editor.a.e f3889b = null;

        public a(SOAnimationColourEffectCommand sOAnimationColourEffectCommand, SlideShowConductorView slideShowConductorView) {
            super();
            int i = sOAnimationColourEffectCommand.a;
            if (i == 0 || i == 1 || i == 2 || i == 3 || i == 4 || i == 5) {
                this.f3889b = new com.artifex.sonui.editor.a.e(sOAnimationColourEffectCommand.g, sOAnimationColourEffectCommand.i, (int) (sOAnimationColourEffectCommand.k * 1000.0f), i, slideShowConductorView);
            }
            if (SlideShowConductor.this.k) {
                Log.i(SlideShowConductor.this.j, "SlideShowConductorColourEffectTask()");
            }
        }

        public void a(c cVar) {
            com.artifex.sonui.editor.a.e eVar = this.f3889b;
            if (eVar != null && !eVar.b() && !this.f3889b.c()) {
                this.f3889b.d();
            }
            if (SlideShowConductor.this.l) {
                Log.i(SlideShowConductor.this.j, String.format("SlideShowConductorFadeTask.execute(), progress:%f, layer: %d", new Object[]{Float.valueOf(this.h), Integer.valueOf(cVar.f3891b)}));
            }
        }

        public void b(c cVar) {
            com.artifex.sonui.editor.a.e eVar = this.f3889b;
            if (eVar == null || !eVar.b() || !this.f3889b.c()) {
                super.b(cVar);
                return;
            }
            this.f3889b.a();
            this.f3889b = null;
        }
    }

    public final class b extends l {
        SlideShowConductorView a;
        /* access modifiers changed from: private */
        public float j = 0.0f;
        /* access modifiers changed from: private */
        public float k = 1.0f;
        /* access modifiers changed from: private */
        public int l;
        private com.artifex.sonui.editor.a.h m = null;

        /* JADX WARNING: Can't fix incorrect switch cases order */
        /* JADX WARNING: Code restructure failed: missing block: B:11:0x0077, code lost:
            if (r10.e == 0.0f) goto L_0x0033;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:13:0x008d, code lost:
            if (r10.e == 0.0f) goto L_0x0033;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:15:0x00a3, code lost:
            if (r10.e == 0.0f) goto L_0x0033;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:17:0x00b9, code lost:
            if (r10.e == 0.0f) goto L_0x0033;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:19:0x00d0, code lost:
            if (r10.e == 0.0f) goto L_0x0033;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:21:0x00e7, code lost:
            if (r10.e == 0.0f) goto L_0x0033;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:23:0x00fe, code lost:
            if (r10.e == 0.0f) goto L_0x0033;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:25:0x0115, code lost:
            if (r10.e == 0.0f) goto L_0x0061;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:26:0x0119, code lost:
            r2.b(r1);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:28:0x0130, code lost:
            if (r10.e == 0.0f) goto L_0x0033;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:30:0x0147, code lost:
            if (r10.e == 0.0f) goto L_0x0033;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:31:0x014b, code lost:
            r2.b(r1);
            r8.m.a(r10.c);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:3:0x0031, code lost:
            if (r10.e == 0.0f) goto L_0x0033;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:4:0x0033, code lost:
            r1 = 1;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:6:0x0049, code lost:
            if (r10.e == 0.0f) goto L_0x0033;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:8:0x005f, code lost:
            if (r10.e == 0.0f) goto L_0x0061;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:9:0x0061, code lost:
            r1 = 1;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public b(com.artifex.solib.animation.SOAnimationFadeCommand r10, com.artifex.sonui.editor.SlideShowConductorView r11) {
            /*
                r8 = this;
                com.artifex.sonui.editor.SlideShowConductor.this = r9
                r8.<init>()
                r0 = 0
                r8.m = r0
                r0 = 0
                r8.j = r0
                r1 = 1065353216(0x3f800000, float:1.0)
                r8.k = r1
                r1 = 0
                r8.l = r1
                r8.a = r11
                int r2 = r10.a
                r3 = 1148846080(0x447a0000, float:1000.0)
                r4 = 1
                switch(r2) {
                    case 1: goto L_0x0134;
                    case 2: goto L_0x011d;
                    case 3: goto L_0x0102;
                    case 4: goto L_0x00eb;
                    case 5: goto L_0x00d4;
                    case 6: goto L_0x00bd;
                    case 7: goto L_0x00a6;
                    case 8: goto L_0x0090;
                    case 9: goto L_0x007a;
                    case 10: goto L_0x0064;
                    case 11: goto L_0x004c;
                    case 12: goto L_0x0036;
                    case 13: goto L_0x001e;
                    default: goto L_0x001c;
                }
            L_0x001c:
                goto L_0x0155
            L_0x001e:
                com.artifex.sonui.editor.a.p r2 = new com.artifex.sonui.editor.a.p
                int r5 = r10.g
                boolean r6 = r10.i
                float r7 = r10.k
                float r7 = r7 * r3
                int r3 = (int) r7
                r2.<init>(r5, r6, r3, r11)
                r8.m = r2
                float r11 = r10.e
                int r11 = (r11 > r0 ? 1 : (r11 == r0 ? 0 : -1))
                if (r11 != 0) goto L_0x014b
            L_0x0033:
                r1 = r4
                goto L_0x014b
            L_0x0036:
                com.artifex.sonui.editor.a.o r2 = new com.artifex.sonui.editor.a.o
                int r5 = r10.g
                boolean r6 = r10.i
                float r7 = r10.k
                float r7 = r7 * r3
                int r3 = (int) r7
                r2.<init>(r5, r6, r3, r11)
                r8.m = r2
                float r11 = r10.e
                int r11 = (r11 > r0 ? 1 : (r11 == r0 ? 0 : -1))
                if (r11 != 0) goto L_0x014b
                goto L_0x0033
            L_0x004c:
                com.artifex.sonui.editor.a.n r2 = new com.artifex.sonui.editor.a.n
                int r5 = r10.g
                boolean r6 = r10.i
                float r7 = r10.k
                float r7 = r7 * r3
                int r3 = (int) r7
                r2.<init>(r5, r6, r3, r11)
                r8.m = r2
                float r10 = r10.e
                int r10 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
                if (r10 != 0) goto L_0x0119
            L_0x0061:
                r1 = r4
                goto L_0x0119
            L_0x0064:
                com.artifex.sonui.editor.a.m r2 = new com.artifex.sonui.editor.a.m
                int r5 = r10.g
                boolean r6 = r10.i
                float r7 = r10.k
                float r7 = r7 * r3
                int r3 = (int) r7
                r2.<init>(r5, r6, r3, r11)
                r8.m = r2
                float r11 = r10.e
                int r11 = (r11 > r0 ? 1 : (r11 == r0 ? 0 : -1))
                if (r11 != 0) goto L_0x014b
                goto L_0x0033
            L_0x007a:
                com.artifex.sonui.editor.a.l r2 = new com.artifex.sonui.editor.a.l
                int r5 = r10.g
                boolean r6 = r10.i
                float r7 = r10.k
                float r7 = r7 * r3
                int r3 = (int) r7
                r2.<init>(r5, r6, r3, r11)
                r8.m = r2
                float r11 = r10.e
                int r11 = (r11 > r0 ? 1 : (r11 == r0 ? 0 : -1))
                if (r11 != 0) goto L_0x014b
                goto L_0x0033
            L_0x0090:
                com.artifex.sonui.editor.a.i r2 = new com.artifex.sonui.editor.a.i
                int r5 = r10.g
                boolean r6 = r10.i
                float r7 = r10.k
                float r7 = r7 * r3
                int r3 = (int) r7
                r2.<init>(r5, r6, r3, r11)
                r8.m = r2
                float r11 = r10.e
                int r11 = (r11 > r0 ? 1 : (r11 == r0 ? 0 : -1))
                if (r11 != 0) goto L_0x014b
                goto L_0x0033
            L_0x00a6:
                com.artifex.sonui.editor.a.f r2 = new com.artifex.sonui.editor.a.f
                int r5 = r10.g
                boolean r6 = r10.i
                float r7 = r10.k
                float r7 = r7 * r3
                int r3 = (int) r7
                r2.<init>(r5, r6, r3, r11)
                r8.m = r2
                float r11 = r10.e
                int r11 = (r11 > r0 ? 1 : (r11 == r0 ? 0 : -1))
                if (r11 != 0) goto L_0x014b
                goto L_0x0033
            L_0x00bd:
                com.artifex.sonui.editor.a.b r2 = new com.artifex.sonui.editor.a.b
                int r5 = r10.g
                boolean r6 = r10.i
                float r7 = r10.k
                float r7 = r7 * r3
                int r3 = (int) r7
                r2.<init>(r5, r6, r3, r11)
                r8.m = r2
                float r11 = r10.e
                int r11 = (r11 > r0 ? 1 : (r11 == r0 ? 0 : -1))
                if (r11 != 0) goto L_0x014b
                goto L_0x0033
            L_0x00d4:
                com.artifex.sonui.editor.a.d r2 = new com.artifex.sonui.editor.a.d
                int r5 = r10.g
                boolean r6 = r10.i
                float r7 = r10.k
                float r7 = r7 * r3
                int r3 = (int) r7
                r2.<init>(r5, r6, r3, r11)
                r8.m = r2
                float r11 = r10.e
                int r11 = (r11 > r0 ? 1 : (r11 == r0 ? 0 : -1))
                if (r11 != 0) goto L_0x014b
                goto L_0x0033
            L_0x00eb:
                com.artifex.sonui.editor.a.j r2 = new com.artifex.sonui.editor.a.j
                int r5 = r10.g
                boolean r6 = r10.i
                float r7 = r10.k
                float r7 = r7 * r3
                int r3 = (int) r7
                r2.<init>(r5, r6, r3, r11)
                r8.m = r2
                float r11 = r10.e
                int r11 = (r11 > r0 ? 1 : (r11 == r0 ? 0 : -1))
                if (r11 != 0) goto L_0x014b
                goto L_0x0033
            L_0x0102:
                com.artifex.sonui.editor.a.g r2 = new com.artifex.sonui.editor.a.g
                int r5 = r10.g
                boolean r6 = r10.i
                float r7 = r10.k
                float r7 = r7 * r3
                int r3 = (int) r7
                r2.<init>(r5, r6, r3, r11)
                r8.m = r2
                float r10 = r10.e
                int r10 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
                if (r10 != 0) goto L_0x0119
                goto L_0x0061
            L_0x0119:
                r2.b(r1)
                goto L_0x0155
            L_0x011d:
                com.artifex.sonui.editor.a.c r2 = new com.artifex.sonui.editor.a.c
                int r5 = r10.g
                boolean r6 = r10.i
                float r7 = r10.k
                float r7 = r7 * r3
                int r3 = (int) r7
                r2.<init>(r5, r6, r3, r11)
                r8.m = r2
                float r11 = r10.e
                int r11 = (r11 > r0 ? 1 : (r11 == r0 ? 0 : -1))
                if (r11 != 0) goto L_0x014b
                goto L_0x0033
            L_0x0134:
                com.artifex.sonui.editor.a.a r2 = new com.artifex.sonui.editor.a.a
                int r5 = r10.g
                boolean r6 = r10.i
                float r7 = r10.k
                float r7 = r7 * r3
                int r3 = (int) r7
                r2.<init>(r5, r6, r3, r11)
                r8.m = r2
                float r11 = r10.e
                int r11 = (r11 > r0 ? 1 : (r11 == r0 ? 0 : -1))
                if (r11 != 0) goto L_0x014b
                goto L_0x0033
            L_0x014b:
                r2.b(r1)
                com.artifex.sonui.editor.a.h r11 = r8.m
                int r10 = r10.c
                r11.a(r10)
            L_0x0155:
                boolean r10 = r9.k
                if (r10 == 0) goto L_0x0164
                java.lang.String r9 = r9.j
                java.lang.String r10 = "SlideShowConductorFadeTask()"
                android.util.Log.i(r9, r10)
            L_0x0164:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.artifex.sonui.editor.SlideShowConductor.b.<init>(com.artifex.sonui.editor.SlideShowConductor, com.artifex.solib.animation.SOAnimationFadeCommand, com.artifex.sonui.editor.SlideShowConductorView):void");
        }

        public void b(c cVar) {
            com.artifex.sonui.editor.a.h hVar = this.m;
            if (hVar == null || !hVar.hasStarted() || this.m.hasEnded()) {
                super.b(cVar);
                return;
            }
            this.m.a();
            this.m = null;
        }

        public void a(c cVar) {
            com.artifex.sonui.editor.a.h hVar = this.m;
            if (hVar == null || hVar.hasStarted() || this.m.hasEnded()) {
                int i = this.l;
                float f = this.j;
                cVar.a(SOAnimationEasings.a(i, f, this.k - f, this.h));
            } else {
                this.a.startAnimation(this.m);
            }
            if (SlideShowConductor.this.l) {
                Log.i(SlideShowConductor.this.j, String.format("SlideShowConductorFadeTask.execute(), progress:%f, layer: %d", new Object[]{Float.valueOf(this.h), Integer.valueOf(cVar.f3891b)}));
            }
        }
    }

    public final class c {
        /* access modifiers changed from: private */

        /* renamed from: b  reason: collision with root package name */
        public final int f3891b;
        private boolean c = false;
        private final PointF d = new PointF();
        private int e = 0;
        private float f = 0.0f;
        private float g = 1.0f;
        private float h = 1.0f;
        private float i = 1.0f;
        private com.artifex.solib.i j = new com.artifex.solib.i();
        private final SOAnimationRenderCommand k = null;
        /* access modifiers changed from: private */
        public SlideShowConductorView l = null;
        /* access modifiers changed from: private */
        public final ArrayList<l> m = new ArrayList<>();
        /* access modifiers changed from: private */
        public final ArrayList<o> n = new ArrayList<>();
        private boolean o = true;
        private boolean p = true;
        private boolean q = true;
        private boolean r = true;
        private boolean s = true;
        private boolean t = true;
        private boolean u = true;

        public c(int i2) {
            this.f3891b = i2;
        }

        /* access modifiers changed from: private */
        public void f(c cVar) {
            if (!this.n.isEmpty() && cVar == this.n.get(0).d) {
                c unused = this.n.get(0).d = null;
                i();
            }
        }

        private void h() {
            if (SlideShowConductor.this.k) {
                Log.i(SlideShowConductor.this.j, "scheduleCommandConsumption()");
            }
            new Handler(Looper.getMainLooper()).post(new Runnable() {
                public void run() {
                    SlideShowConductor.this.d();
                }
            });
        }

        /* access modifiers changed from: private */
        public void i() {
            if (!d()) {
                if (SlideShowConductor.this.k) {
                    Log.i(SlideShowConductor.this.j, String.format("unpause(), layer: %d", new Object[]{Integer.valueOf(this.f3891b)}));
                }
                if (!this.n.isEmpty()) {
                    o oVar = this.n.get(0);
                    ArrayList d2 = oVar.f3903b;
                    if (d2.size() > 0) {
                        float b2 = SlideShowConductor.d(oVar.g, new Date());
                        Date unused = oVar.g = null;
                        if (SlideShowConductor.this.k) {
                            Log.i(SlideShowConductor.this.j, "Copy deferred tasks over");
                        }
                        Iterator it2 = d2.iterator();
                        while (it2.hasNext()) {
                            l lVar = (l) it2.next();
                            Date unused2 = lVar.f3900b = SlideShowConductor.b(lVar.f3900b, b2);
                        }
                        this.m.addAll(d2);
                    }
                    this.n.remove(0);
                    if (!SlideShowConductor.this.a()) {
                        SlideShowConductor.this.b();
                    }
                }
            }
        }

        private float j() {
            Iterator<l> it2 = (!this.n.isEmpty() ? ((o) C2371HISPj7KHQ7.BsUTWEAMAI(1, this.n)).f3903b : this.m).iterator();
            float f2 = 0.0f;
            while (it2.hasNext()) {
                l next = it2.next();
                float f3 = (next.d * ((float) next.f)) + next.c;
                if (f3 > f2) {
                    f2 = f3;
                }
            }
            return f2;
        }

        /* access modifiers changed from: private */
        public void k(c cVar) {
            cVar.h(this);
            o oVar = new o();
            oVar.b(cVar);
            this.n.add(oVar);
        }

        public void g() {
            if (SlideShowConductor.this.k) {
                Log.i(SlideShowConductor.this.j, String.format("runCurrentTasksToEnd(), layer: %d", new Object[]{Integer.valueOf(this.f3891b)}));
            }
            Iterator<l> it2 = this.m.iterator();
            while (it2.hasNext()) {
                l next = it2.next();
                if (!next.a) {
                    next.b(this);
                }
            }
            b();
            Iterator<o> it3 = this.n.iterator();
            while (it3.hasNext()) {
                Iterator it4 = it3.next().f3903b.iterator();
                while (it4.hasNext()) {
                    ((l) it4.next()).b(this);
                }
            }
            this.n.clear();
        }

        /* access modifiers changed from: private */
        public void d(int i2) {
            o oVar = new o();
            oVar.a(i2);
            this.n.add(oVar);
        }

        /* access modifiers changed from: private */
        public void g(c cVar) {
            if (!this.n.isEmpty() && cVar == this.n.get(0).e) {
                c unused = this.n.get(0).e = null;
                i();
            }
        }

        private void h(c cVar) {
            m mVar = new m(cVar);
            mVar.c = j();
            mVar.d = 0.001f;
            a((l) mVar);
        }

        private void i(c cVar) {
            n nVar = new n(cVar);
            nVar.c = 0.0f;
            nVar.d = 0.001f;
            a((l) nVar);
        }

        public void b() {
            ArrayList arrayList = new ArrayList();
            Iterator<l> it2 = this.m.iterator();
            while (it2.hasNext()) {
                l next = it2.next();
                if (next.a) {
                    arrayList.add(next);
                }
            }
            this.m.removeAll(arrayList);
        }

        public boolean e() {
            return !this.n.isEmpty() && this.n.get(0).f != -1;
        }

        public boolean f() {
            o oVar = this.n.isEmpty() ? null : this.n.get(0);
            if (!(oVar == null || oVar.c == null)) {
                if (SlideShowConductor.c(oVar.c, new Date()) == 1) {
                    Date unused = oVar.c = null;
                    return true;
                }
            }
            return false;
        }

        public void a() {
            SlideShowConductorView slideShowConductorView;
            if ((this.o || this.p || this.q || this.r || this.s || this.t || this.u) && (slideShowConductorView = this.l) != null) {
                slideShowConductorView.begin();
                if (this.o) {
                    this.l.setVisibility(this.c);
                    this.o = false;
                }
                if (this.p) {
                    this.l.setOpacity(this.g);
                    this.p = false;
                }
                if (this.q) {
                    this.l.setPosition(this.d);
                    this.q = false;
                }
                if (this.r) {
                    this.l.setZPosition(this.e);
                    this.r = false;
                }
                if (this.s) {
                    this.l.setScale(this.h, this.i);
                    this.s = false;
                }
                if (this.t) {
                    this.l.setRotation(this.f);
                    this.t = false;
                }
                if (this.u) {
                    this.l.setTransform(this.j.a());
                    this.u = false;
                }
                this.l.commit();
            }
        }

        public void b(float f2) {
            if (f2 != this.f) {
                this.f = f2;
                this.t = true;
            }
        }

        public boolean c() {
            Iterator<l> it2 = this.m.iterator();
            while (it2.hasNext()) {
                if (!it2.next().a) {
                    return true;
                }
            }
            return false;
        }

        private boolean c(int i2) {
            if (this.n.isEmpty() || this.n.get(0).f != i2) {
                return false;
            }
            int unused = this.n.get(0).f = -1;
            return true;
        }

        public void a(float f2) {
            if (f2 != this.g) {
                this.g = f2;
                this.p = true;
            }
        }

        public boolean d() {
            return !this.n.isEmpty() && this.n.get(0).a();
        }

        /* access modifiers changed from: private */
        public void j(c cVar) {
            cVar.i(this);
            o oVar = new o();
            oVar.a(cVar);
            this.n.add(oVar);
        }

        public void a(float f2, float f3) {
            if (f2 != this.h || f3 != this.i) {
                this.h = f2;
                this.i = f3;
                this.s = true;
            }
        }

        public boolean b(int i2) {
            if (!c(i2)) {
                return false;
            }
            if (SlideShowConductor.this.k) {
                Log.i(SlideShowConductor.this.j, "Layer.sendEvent()");
            }
            SlideShowConductor.this.endAllCurrentTasks();
            i();
            h();
            return true;
        }

        public void a(int i2) {
            if (i2 != this.e) {
                this.e = i2;
                this.r = true;
            }
        }

        public void a(PointF pointF) {
            if (!pointF.equals(this.d)) {
                PointF pointF2 = this.d;
                pointF2.x = pointF.x;
                pointF2.y = pointF.y;
                this.q = true;
            }
        }

        public void a(com.artifex.solib.i iVar) {
            if (!iVar.equals(this.j)) {
                this.j = iVar;
                this.u = true;
            }
        }

        public void a(l lVar) {
            if (d()) {
                ((o) C2371HISPj7KHQ7.BsUTWEAMAI(1, this.n)).a(lVar);
            } else {
                this.m.add(lVar);
            }
            SlideShowConductor.this.b();
        }

        /* access modifiers changed from: private */
        public void a(Date date) {
            o oVar = new o();
            oVar.a(date);
            this.n.add(oVar);
        }

        public void a(boolean z) {
            if (z != this.c) {
                this.c = z;
                this.o = true;
            }
        }
    }

    public final class h extends l {
        /* access modifiers changed from: private */

        /* renamed from: b  reason: collision with root package name */
        public float f3896b = 0.0f;

        public h() {
            super();
            if (SlideShowConductor.this.k) {
                Log.i(SlideShowConductor.this.j, "SlideShowConductorSetOpacityTask()");
            }
        }

        public void a(c cVar) {
            if (this.h >= 1.0f) {
                cVar.a(this.f3896b);
            }
            if (SlideShowConductor.this.l) {
                Log.i(SlideShowConductor.this.j, String.format("SlideShowConductorSetOpacityTask.execute(), progress:%f, layer: %d", new Object[]{Float.valueOf(this.h), Integer.valueOf(cVar.f3891b)}));
            }
        }
    }

    public final class i extends l {
        /* access modifiers changed from: private */

        /* renamed from: b  reason: collision with root package name */
        public PointF f3897b = new PointF();

        public i() {
            super();
            if (SlideShowConductor.this.k) {
                Log.i(SlideShowConductor.this.j, "SlideShowConductorSetPositionTask()");
            }
        }

        public void a(c cVar) {
            if (this.h >= 1.0f) {
                cVar.a(this.f3897b);
            }
            if (SlideShowConductor.this.l) {
                Log.i(SlideShowConductor.this.j, String.format("SlideShowConductorSetPositionTask.execute(), progress:%f, layer: %d", new Object[]{Float.valueOf(this.h), Integer.valueOf(cVar.f3891b)}));
            }
        }
    }

    public final class j extends l {
        /* access modifiers changed from: private */

        /* renamed from: b  reason: collision with root package name */
        public final com.artifex.solib.i f3898b = new com.artifex.solib.i();

        public j() {
            super();
            if (SlideShowConductor.this.k) {
                Log.i(SlideShowConductor.this.j, "SlideShowConductorSetTransformTask()");
            }
        }

        public void a(c cVar) {
            if (this.h >= 1.0f) {
                cVar.a(this.f3898b);
            }
            if (SlideShowConductor.this.l) {
                Log.i(SlideShowConductor.this.j, String.format("SlideShowConductorSetTransformTask.execute(), progress:%f, layer: %d", new Object[]{Float.valueOf(this.h), Integer.valueOf(cVar.f3891b)}));
            }
        }
    }

    public final class k extends l {
        /* access modifiers changed from: private */

        /* renamed from: b  reason: collision with root package name */
        public boolean f3899b = false;

        public k() {
            super();
            if (SlideShowConductor.this.k) {
                Log.i(SlideShowConductor.this.j, "SlideShowConductorSetVisibilityTask()");
            }
        }

        public void a(c cVar) {
            if (this.h >= 1.0f) {
                cVar.a(this.f3899b);
            }
            if (SlideShowConductor.this.l) {
                Log.i(SlideShowConductor.this.j, String.format("SlideShowConductorSetVisibilityTask.execute(), progress:%f, layer: %d", new Object[]{Float.valueOf(this.h), Integer.valueOf(cVar.f3891b)}));
            }
        }
    }

    public abstract class l {
        /* access modifiers changed from: private */
        public boolean a = false;
        /* access modifiers changed from: private */

        /* renamed from: b  reason: collision with root package name */
        public Date f3900b = new Date();
        protected float c = 0.0f;
        protected float d = 0.0f;
        protected boolean e = false;
        protected int f = 1;
        protected boolean g = false;
        protected float h = 0.0f;

        public l() {
        }

        public abstract void a(c cVar);

        public void b(c cVar) {
            if (SlideShowConductor.this.k) {
                Log.i(SlideShowConductor.this.j, String.format("SlideShowConductorTask.end(), layer: %d", new Object[]{Integer.valueOf(cVar.f3891b)}));
            }
            if (this.g && this.f % 2 == 0) {
                this.e = !this.e;
            }
            this.h = this.e ? 0.0f : 1.0f;
            this.a = true;
            a(cVar);
        }
    }

    public final class m extends l {

        /* renamed from: b  reason: collision with root package name */
        private c f3901b;

        public m(c cVar) {
            super();
            this.f3901b = cVar;
            if (SlideShowConductor.this.k) {
                Log.i(SlideShowConductor.this.j, "UnblockLayerOnCompleteTask()");
            }
        }

        public void a(c cVar) {
            if (this.h >= 1.0f) {
                this.f3901b.f(cVar);
            }
            if (SlideShowConductor.this.l) {
                Log.i(SlideShowConductor.this.j, String.format("UnblockLayerOnCompleteTask.execute(), progress:%f, layer: %d", new Object[]{Float.valueOf(this.h), Integer.valueOf(cVar.f3891b)}));
            }
        }
    }

    public final class n extends l {

        /* renamed from: b  reason: collision with root package name */
        private c f3902b;

        public n(c cVar) {
            super();
            this.f3902b = cVar;
            if (SlideShowConductor.this.k) {
                Log.i(SlideShowConductor.this.j, "UnblockLayerOnStartTask()");
            }
        }

        public void a(c cVar) {
            if (this.h >= 1.0f) {
                this.f3902b.g(cVar);
            }
            if (SlideShowConductor.this.l) {
                Log.i(SlideShowConductor.this.j, String.format("UnblockLayerOnStartTask.execute(), progress:%f, layer: %d", new Object[]{Float.valueOf(this.h), Integer.valueOf(cVar.f3891b)}));
            }
        }
    }

    public SlideShowConductor(SODoc sODoc, SOPage sOPage, SlideShowConductorViewManager slideShowConductorViewManager) {
        this.a = sODoc;
        this.f3888b = sOPage;
        this.c = false;
        this.d = true;
        this.i = slideShowConductorViewManager;
    }

    /* access modifiers changed from: private */
    public static int c(Date date, Date date2) {
        float d2 = d(date, date2);
        if (d2 > 0.0f) {
            return 1;
        }
        return d2 < 0.0f ? -1 : 0;
    }

    /* access modifiers changed from: private */
    public static float d(Date date, Date date2) {
        return ((float) (date2.getTime() - date.getTime())) / 1000.0f;
    }

    /* access modifiers changed from: private */
    public void f() {
        a(new Date());
        g();
        if (a()) {
            c();
            if (this.e == this.f.length) {
                this.i.animationsCompleted();
            } else {
                this.i.animationsWaiting();
            }
        }
    }

    public void endAllCurrentTasks() {
        Iterator<c> it2 = this.g.iterator();
        while (it2.hasNext()) {
            it2.next().g();
        }
    }

    public boolean getPaused() {
        return this.d;
    }

    public boolean getRunning() {
        return this.c;
    }

    public void pause() {
        if (!this.d) {
            this.d = true;
        }
    }

    public void resume() {
        if (this.d) {
            this.d = false;
        }
    }

    public boolean sendEvent(int i2) {
        ArrayList<c> arrayList = this.g;
        if (arrayList == null) {
            return false;
        }
        Iterator<c> it2 = arrayList.iterator();
        while (it2.hasNext()) {
            if (it2.next().b(i2)) {
                return true;
            }
        }
        return false;
    }

    public void start() {
        if (!this.c) {
            SOAnimationCommand[] animations = this.f3888b.getAnimations();
            this.f = animations;
            if (animations != null && animations.length != 0) {
                this.g = new ArrayList<>();
                this.c = true;
                this.d = false;
                d();
                this.i.animationsStarted();
            }
        }
    }

    public void stop() {
        if (this.c) {
            this.c = false;
            this.d = true;
            c();
            this.g.clear();
        }
    }

    public final class d extends l {
        /* access modifiers changed from: private */

        /* renamed from: b  reason: collision with root package name */
        public PointF f3892b = new PointF();
        /* access modifiers changed from: private */
        public PointF j = new PointF();
        /* access modifiers changed from: private */
        public int k = 0;

        public d() {
            super();
            if (SlideShowConductor.this.k) {
                Log.i(SlideShowConductor.this.j, "SlideShowConductorMoveTask()");
            }
        }

        public void a(c cVar) {
            int i = this.k;
            float f = this.f3892b.x;
            float a2 = SOAnimationEasings.a(i, f, this.j.x - f, this.h);
            int i2 = this.k;
            float f2 = this.f3892b.y;
            cVar.a(new PointF(a2, SOAnimationEasings.a(i2, f2, this.j.y - f2, this.h)));
            if (SlideShowConductor.this.l) {
                Log.i(SlideShowConductor.this.j, String.format("SlideShowConductorMoveTask.execute(), progress:%f, layer: %d", new Object[]{Float.valueOf(this.h), Integer.valueOf(cVar.f3891b)}));
            }
        }
    }

    public final class e extends l {
        /* access modifiers changed from: private */

        /* renamed from: b  reason: collision with root package name */
        public PointF f3893b = new PointF();
        /* access modifiers changed from: private */
        public int j = 0;

        public e() {
            super();
            if (SlideShowConductor.this.k) {
                Log.i(SlideShowConductor.this.j, "SlideShowConductorPlotTask()");
            }
        }

        public void a(c cVar) {
            if (this.h >= 1.0f) {
                cVar.a(this.f3893b);
                cVar.a(true);
                cVar.a(this.j);
                SlideShowConductor.this.i.add(cVar.l);
            }
            if (SlideShowConductor.this.l) {
                Log.i(SlideShowConductor.this.j, String.format("SlideShowConductorPlotTask.execute(), progress:%f, layer: %d", new Object[]{Float.valueOf(this.h), Integer.valueOf(cVar.f3891b)}));
            }
        }
    }

    public final class g extends l {
        /* access modifiers changed from: private */

        /* renamed from: b  reason: collision with root package name */
        public float f3895b = 0.0f;
        /* access modifiers changed from: private */
        public float j = 0.0f;
        /* access modifiers changed from: private */
        public float k = 1.0f;
        /* access modifiers changed from: private */
        public float l = 1.0f;
        private final PointF m = new PointF();
        /* access modifiers changed from: private */
        public int n = 0;

        public g() {
            super();
            if (SlideShowConductor.this.k) {
                Log.i(SlideShowConductor.this.j, "SlideShowConductorScaleTask()");
            }
        }

        public void a(c cVar) {
            int i = this.n;
            float f = this.f3895b;
            float a2 = SOAnimationEasings.a(i, f, this.k - f, this.h);
            int i2 = this.n;
            float f2 = this.j;
            cVar.a(a2, SOAnimationEasings.a(i2, f2, this.l - f2, this.h));
            if (SlideShowConductor.this.l) {
                Log.i(SlideShowConductor.this.j, String.format("SlideShowConductorScaleTask.execute(), progress:%f, layer: %d", new Object[]{Float.valueOf(this.h), Integer.valueOf(cVar.f3891b)}));
            }
        }
    }

    private c a(int i2) {
        c cVar = new c(i2);
        this.g.add(cVar);
        return cVar;
    }

    private c b(int i2) {
        Iterator<c> it2 = this.g.iterator();
        while (it2.hasNext()) {
            c next = it2.next();
            if (next.f3891b == i2) {
                return next;
            }
        }
        return null;
    }

    private c c(int i2) {
        c b2 = b(i2);
        return b2 == null ? a(i2) : b2;
    }

    private boolean e() {
        int i2 = this.e;
        SOAnimationCommand[] sOAnimationCommandArr = this.f;
        if (i2 >= sOAnimationCommandArr.length) {
            return true;
        }
        this.e = i2 + 1;
        SOAnimationCommand sOAnimationCommand = sOAnimationCommandArr[i2];
        c c2 = c(sOAnimationCommand.f3659b);
        if (sOAnimationCommand instanceof SOAnimationRenderCommand) {
            b((SOAnimationRenderCommand) sOAnimationCommand, c2);
        } else if (sOAnimationCommand instanceof SOAnimationDisposeCommand) {
            a((SOAnimationDisposeCommand) sOAnimationCommand, c2);
        } else if (sOAnimationCommand instanceof SOAnimationWaitForTimeCommand) {
            a((SOAnimationWaitForTimeCommand) sOAnimationCommand, c2);
        } else if (sOAnimationCommand instanceof SOAnimationWaitForLayerCommand) {
            a((SOAnimationWaitForLayerCommand) sOAnimationCommand, c2);
        } else if (sOAnimationCommand instanceof SOAnimationWaitForEventCommand) {
            a((SOAnimationWaitForEventCommand) sOAnimationCommand, c2);
            return true;
        } else if (sOAnimationCommand instanceof SOAnimationPlotCommand) {
            a((SOAnimationPlotCommand) sOAnimationCommand, c2);
        } else if (sOAnimationCommand instanceof SOAnimationSetVisibilityCommand) {
            a((SOAnimationSetVisibilityCommand) sOAnimationCommand, c2);
        } else if (sOAnimationCommand instanceof SOAnimationSetPositionCommand) {
            a((SOAnimationSetPositionCommand) sOAnimationCommand, c2);
        } else if (sOAnimationCommand instanceof SOAnimationSetOpacityCommand) {
            a((SOAnimationSetOpacityCommand) sOAnimationCommand, c2);
        } else if (sOAnimationCommand instanceof SOAnimationSetTransformCommand) {
            a((SOAnimationSetTransformCommand) sOAnimationCommand, c2);
        } else if (sOAnimationCommand instanceof SOAnimationMoveCommand) {
            a((SOAnimationMoveCommand) sOAnimationCommand, c2);
        } else if (sOAnimationCommand instanceof SOAnimationFadeCommand) {
            a((SOAnimationFadeCommand) sOAnimationCommand, c2);
        } else if (sOAnimationCommand instanceof SOAnimationScaleCommand) {
            a((SOAnimationScaleCommand) sOAnimationCommand, c2);
        } else if (sOAnimationCommand instanceof SOAnimationRotateCommand) {
            a((SOAnimationRotateCommand) sOAnimationCommand, c2);
        } else if (sOAnimationCommand instanceof SOAnimationColourEffectCommand) {
            a((SOAnimationColourEffectCommand) sOAnimationCommand, c2);
        }
        return this.e == this.f.length;
    }

    private void g() {
        Iterator<c> it2 = this.g.iterator();
        while (it2.hasNext()) {
            it2.next().b();
        }
    }

    public final class f extends l {
        /* access modifiers changed from: private */

        /* renamed from: b  reason: collision with root package name */
        public PointF f3894b = new PointF();
        /* access modifiers changed from: private */
        public float j = 0.0f;
        /* access modifiers changed from: private */
        public float k = 1.0f;
        /* access modifiers changed from: private */
        public int l = 0;

        public f() {
            super();
            if (SlideShowConductor.this.k) {
                Log.i(SlideShowConductor.this.j, "SlideShowConductorRotateTask()");
            }
        }

        public void a(c cVar) {
            int i = this.l;
            float f = this.j;
            cVar.b(SOAnimationEasings.a(i, f, this.k - f, this.h));
            if (SlideShowConductor.this.l) {
                Log.i(SlideShowConductor.this.j, String.format("SlideShowConductorRotateTask.execute(), progress:%f, layer: %d", new Object[]{Float.valueOf(this.h), Integer.valueOf(cVar.f3891b)}));
            }
        }
    }

    public final class o {
        /* access modifiers changed from: private */

        /* renamed from: b  reason: collision with root package name */
        public final ArrayList<l> f3903b;
        /* access modifiers changed from: private */
        public Date c;
        /* access modifiers changed from: private */
        public c d;
        /* access modifiers changed from: private */
        public c e;
        /* access modifiers changed from: private */
        public int f;
        /* access modifiers changed from: private */
        public Date g;

        private o() {
            this.f3903b = new ArrayList<>();
            this.c = null;
            this.d = null;
            this.e = null;
            this.f = -1;
            this.g = null;
        }

        /* access modifiers changed from: private */
        public void a(int i) {
            if (this.g == null) {
                this.g = new Date();
                this.f = i;
            }
        }

        /* access modifiers changed from: private */
        public void b(c cVar) {
            if (this.g == null) {
                this.g = new Date();
                this.d = cVar;
            }
        }

        /* access modifiers changed from: private */
        public void a(c cVar) {
            if (this.g == null) {
                this.g = new Date();
                this.e = cVar;
            }
        }

        /* access modifiers changed from: private */
        public void a(l lVar) {
            this.f3903b.add(lVar);
        }

        /* access modifiers changed from: private */
        public void a(Date date) {
            if (this.g == null) {
                this.g = new Date();
                this.c = date;
            }
        }

        /* access modifiers changed from: private */
        public boolean a() {
            return (this.c == null && this.d == null && this.e == null && this.f == -1) ? false : true;
        }
    }

    /* access modifiers changed from: private */
    public static Date b(Date date, float f2) {
        return new Date(date.getTime() + ((long) (f2 * 1000.0f)));
    }

    private void c() {
        Timer timer = this.h;
        if (timer != null) {
            timer.cancel();
            this.h = null;
        }
    }

    /* access modifiers changed from: private */
    public void d() {
        do {
        } while (!e());
    }

    private void a(SOAnimationColourEffectCommand sOAnimationColourEffectCommand, c cVar) {
        if (this.k) {
            Log.i(this.j, String.format("consumeColourEffect(), layer: %d, effect:%d", new Object[]{Integer.valueOf(cVar.f3891b), Integer.valueOf(sOAnimationColourEffectCommand.a)}));
        }
        a aVar = new a(sOAnimationColourEffectCommand, cVar.l);
        aVar.g = sOAnimationColourEffectCommand.i;
        aVar.e = sOAnimationColourEffectCommand.h;
        aVar.f = sOAnimationColourEffectCommand.g;
        aVar.c = sOAnimationColourEffectCommand.j;
        aVar.d = sOAnimationColourEffectCommand.k;
        cVar.a((l) aVar);
    }

    /* access modifiers changed from: private */
    public void b() {
        if (this.h == null && !a()) {
            this.i.animationsRunning();
            this.h = new Timer();
            this.h.scheduleAtFixedRate(new TimerTask() {
                public void run() {
                    new Handler(Looper.getMainLooper()).post(new Runnable() {
                        public void run() {
                            SlideShowConductor.this.f();
                        }
                    });
                }
            }, 0, 33);
        }
    }

    private void a(SOAnimationDisposeCommand sOAnimationDisposeCommand, c cVar) {
        if (this.k) {
            Log.i(this.j, String.format("consumeDispose(), layer: %d", new Object[]{Integer.valueOf(cVar.f3891b)}));
        }
        if (cVar.l != null) {
            cVar.l.dispose();
            this.i.remove(cVar.l);
        }
    }

    private void b(SOAnimationRenderCommand sOAnimationRenderCommand, c cVar) {
        if (this.k) {
            Log.i(this.j, String.format("consumeRender(), layer: %d", new Object[]{Integer.valueOf(cVar.f3891b)}));
        }
        a(sOAnimationRenderCommand, cVar);
    }

    private void a(SOAnimationFadeCommand sOAnimationFadeCommand, c cVar) {
        if (this.k) {
            Log.i(this.j, String.format("consumeFade(), layer: %d", new Object[]{Integer.valueOf(cVar.f3891b)}));
        }
        b bVar = new b(sOAnimationFadeCommand, cVar.l);
        bVar.g = sOAnimationFadeCommand.i;
        bVar.e = sOAnimationFadeCommand.h;
        bVar.f = sOAnimationFadeCommand.g;
        bVar.c = sOAnimationFadeCommand.j;
        bVar.d = sOAnimationFadeCommand.k;
        float unused = bVar.j = sOAnimationFadeCommand.d;
        float unused2 = bVar.k = sOAnimationFadeCommand.e;
        int unused3 = bVar.l = sOAnimationFadeCommand.f;
        cVar.a((l) bVar);
    }

    private void a(SOAnimationMoveCommand sOAnimationMoveCommand, c cVar) {
        if (this.k) {
            Log.i(this.j, String.format("consumeMove(), layer: %d, x: %f, y:%f", new Object[]{Integer.valueOf(cVar.f3891b), Float.valueOf(sOAnimationMoveCommand.c.x), Float.valueOf(sOAnimationMoveCommand.c.y)}));
        }
        d dVar = new d();
        dVar.g = sOAnimationMoveCommand.i;
        dVar.e = sOAnimationMoveCommand.h;
        dVar.f = sOAnimationMoveCommand.g;
        dVar.c = sOAnimationMoveCommand.j;
        dVar.d = sOAnimationMoveCommand.k;
        PointF unused = dVar.f3892b = sOAnimationMoveCommand.a;
        PointF unused2 = dVar.j = sOAnimationMoveCommand.c;
        int unused3 = dVar.k = sOAnimationMoveCommand.d;
        cVar.a((l) dVar);
    }

    private void a(SOAnimationPlotCommand sOAnimationPlotCommand, c cVar) {
        if (this.k) {
            Log.i(this.j, String.format("consumePlot(), layer: %d", new Object[]{Integer.valueOf(cVar.f3891b)}));
        }
        e eVar = new e();
        eVar.c = sOAnimationPlotCommand.a;
        eVar.d = 0.001f;
        PointF unused = eVar.f3893b = sOAnimationPlotCommand.c;
        int unused2 = eVar.j = sOAnimationPlotCommand.d;
        cVar.a((l) eVar);
    }

    private void a(SOAnimationRenderCommand sOAnimationRenderCommand, c cVar) {
        if (cVar.l != null) {
            cVar.l.dispose();
            this.i.remove(cVar.l);
        }
        PointF pointF = sOAnimationRenderCommand.d;
        SlideShowConductorView unused = cVar.l = this.i.newLayer(this.a, this.f3888b, sOAnimationRenderCommand.a, new PointF(pointF.x, pointF.y), new RectF(sOAnimationRenderCommand.e, sOAnimationRenderCommand.f, sOAnimationRenderCommand.g, sOAnimationRenderCommand.h));
        cVar.l.render();
    }

    private void a(SOAnimationRotateCommand sOAnimationRotateCommand, c cVar) {
        if (this.k) {
            Log.i(this.j, String.format("consumeRotate(), layer: %d, start: %f, end:%f", new Object[]{Integer.valueOf(cVar.f3891b), Float.valueOf(sOAnimationRotateCommand.c), Float.valueOf(sOAnimationRotateCommand.d)}));
        }
        f fVar = new f();
        fVar.g = sOAnimationRotateCommand.i;
        fVar.e = sOAnimationRotateCommand.h;
        fVar.f = sOAnimationRotateCommand.g;
        fVar.c = sOAnimationRotateCommand.j;
        fVar.d = sOAnimationRotateCommand.k;
        float unused = fVar.j = sOAnimationRotateCommand.c;
        float unused2 = fVar.k = sOAnimationRotateCommand.d;
        PointF unused3 = fVar.f3894b = sOAnimationRotateCommand.a;
        int unused4 = fVar.l = sOAnimationRotateCommand.e;
        cVar.a((l) fVar);
    }

    private void a(SOAnimationScaleCommand sOAnimationScaleCommand, c cVar) {
        if (this.k) {
            Log.i(this.j, String.format("consumeScale(), layer: %d, x-scale: %f, y-scale:%f", new Object[]{Integer.valueOf(cVar.f3891b), Float.valueOf(sOAnimationScaleCommand.d), Float.valueOf(sOAnimationScaleCommand.e)}));
        }
        g gVar = new g();
        gVar.g = sOAnimationScaleCommand.i;
        gVar.e = sOAnimationScaleCommand.h;
        gVar.f = sOAnimationScaleCommand.g;
        gVar.c = sOAnimationScaleCommand.j;
        gVar.d = sOAnimationScaleCommand.k;
        float unused = gVar.f3895b = sOAnimationScaleCommand.a;
        float unused2 = gVar.j = sOAnimationScaleCommand.c;
        float unused3 = gVar.k = sOAnimationScaleCommand.d;
        float unused4 = gVar.l = sOAnimationScaleCommand.e;
        int unused5 = gVar.n = sOAnimationScaleCommand.l;
        cVar.a((l) gVar);
    }

    private void a(SOAnimationSetOpacityCommand sOAnimationSetOpacityCommand, c cVar) {
        if (this.k) {
            Log.i(this.j, String.format("consumeSetOpacity(), layer: %d, visible: %f", new Object[]{Integer.valueOf(cVar.f3891b), Float.valueOf(sOAnimationSetOpacityCommand.c)}));
        }
        h hVar = new h();
        hVar.c = sOAnimationSetOpacityCommand.a;
        hVar.d = 0.001f;
        float unused = hVar.f3896b = sOAnimationSetOpacityCommand.c;
        cVar.a((l) hVar);
    }

    private void a(SOAnimationSetPositionCommand sOAnimationSetPositionCommand, c cVar) {
        if (this.k) {
            Log.i(this.j, String.format("consumeSetPosition(), layer: %d, x: %f, y:%f", new Object[]{Integer.valueOf(cVar.f3891b), Float.valueOf(sOAnimationSetPositionCommand.c.x), Float.valueOf(sOAnimationSetPositionCommand.c.y)}));
        }
        i iVar = new i();
        iVar.c = sOAnimationSetPositionCommand.a;
        iVar.d = 0.001f;
        PointF unused = iVar.f3897b = sOAnimationSetPositionCommand.c;
        cVar.a((l) iVar);
    }

    private void a(SOAnimationSetTransformCommand sOAnimationSetTransformCommand, c cVar) {
        if (this.k) {
            Log.i(this.j, String.format("consumeSetTransform(), layer: %d", new Object[]{Integer.valueOf(cVar.f3891b)}));
        }
        j jVar = new j();
        jVar.f3898b.a = sOAnimationSetTransformCommand.c;
        jVar.f3898b.f3678b = sOAnimationSetTransformCommand.d;
        jVar.f3898b.c = sOAnimationSetTransformCommand.e;
        jVar.f3898b.d = sOAnimationSetTransformCommand.f;
        jVar.f3898b.e = sOAnimationSetTransformCommand.g;
        jVar.f3898b.f = sOAnimationSetTransformCommand.h;
        cVar.a((l) jVar);
    }

    private void a(SOAnimationSetVisibilityCommand sOAnimationSetVisibilityCommand, c cVar) {
        if (this.k) {
            Log.i(this.j, String.format("consumeSetVisibility(), layer: %d, visible: %b", new Object[]{Integer.valueOf(cVar.f3891b), Boolean.valueOf(sOAnimationSetVisibilityCommand.c)}));
        }
        k kVar = new k();
        kVar.c = sOAnimationSetVisibilityCommand.a;
        kVar.d = 0.001f;
        boolean unused = kVar.f3899b = sOAnimationSetVisibilityCommand.c;
        cVar.a((l) kVar);
    }

    private void a(SOAnimationWaitForEventCommand sOAnimationWaitForEventCommand, c cVar) {
        if (this.k) {
            Log.i(this.j, String.format("consumeWaitForEvent(), layer: %d, event: %d", new Object[]{Integer.valueOf(cVar.f3891b), Integer.valueOf(sOAnimationWaitForEventCommand.a)}));
        }
        cVar.d(sOAnimationWaitForEventCommand.a);
    }

    private void a(SOAnimationWaitForLayerCommand sOAnimationWaitForLayerCommand, c cVar) {
        if (this.k) {
            Log.i(this.j, String.format("consumeWaitForLayer(), this layer: %d, waitee:%d, whence: %d", new Object[]{Integer.valueOf(cVar.f3891b), Integer.valueOf(sOAnimationWaitForLayerCommand.f3659b), Integer.valueOf(sOAnimationWaitForLayerCommand.c)}));
        }
        int i2 = sOAnimationWaitForLayerCommand.c;
        c c2 = c(sOAnimationWaitForLayerCommand.a);
        if (i2 != 1) {
            cVar.j(c2);
        } else {
            cVar.k(c2);
        }
    }

    private void a(SOAnimationWaitForTimeCommand sOAnimationWaitForTimeCommand, c cVar) {
        Date date = new Date();
        if (this.k) {
            Log.i(this.j, String.format("consumeWaitForTime(), layer: %d, time: %f", new Object[]{Integer.valueOf(cVar.f3891b), Float.valueOf(sOAnimationWaitForTimeCommand.a)}));
        }
        cVar.a(b(date, sOAnimationWaitForTimeCommand.a));
    }

    private void a(Date date) {
        ArrayList<c> arrayList;
        if (!this.d && (arrayList = this.g) != null && !arrayList.isEmpty()) {
            Iterator<c> it2 = this.g.iterator();
            while (it2.hasNext()) {
                c next = it2.next();
                if (next.l != null && !a(next)) {
                    Iterator it3 = next.m.iterator();
                    while (it3.hasNext()) {
                        l lVar = (l) it3.next();
                        if (!lVar.a) {
                            float d2 = d(lVar.f3900b, date);
                            float f2 = lVar.c;
                            if (d2 >= f2) {
                                float f3 = (d2 - f2) / lVar.d;
                                boolean z = lVar.e;
                                if (f3 >= 1.0f) {
                                    int i2 = lVar.f;
                                    if (i2 <= 0 || f3 < ((float) i2)) {
                                        if (lVar.g && f3 % 2.0f >= 1.0f) {
                                            z = !z;
                                        }
                                        f3 %= 1.0f;
                                    } else {
                                        if (lVar.g && i2 % 2 == 0) {
                                            z = !z;
                                        }
                                        boolean unused = lVar.a = true;
                                        f3 = 1.0f;
                                    }
                                }
                                if (z) {
                                    f3 = 1.0f - f3;
                                }
                                lVar.h = f3;
                                lVar.a(next);
                            }
                        }
                    }
                    next.a();
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public boolean a() {
        Iterator<c> it2 = this.g.iterator();
        while (it2.hasNext()) {
            c next = it2.next();
            if (next.m.size() > 0) {
                return false;
            }
            if (next.n.size() > 0 && !next.e()) {
                return false;
            }
        }
        return true;
    }

    private boolean a(c cVar) {
        if (cVar.c() || !cVar.d()) {
            return false;
        }
        if (!cVar.f()) {
            return true;
        }
        cVar.i();
        return cVar.d();
    }
}
