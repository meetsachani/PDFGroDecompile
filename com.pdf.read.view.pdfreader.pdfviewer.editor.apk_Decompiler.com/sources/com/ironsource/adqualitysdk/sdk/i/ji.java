package com.ironsource.adqualitysdk.sdk.i;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.media.AudioTrack;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;

public abstract class ji {

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static ji f2716;

    /* renamed from: ﻛ  reason: contains not printable characters */
    private Set<jh> f2717 = new HashSet();

    /* renamed from: ﾇ  reason: contains not printable characters */
    boolean f2718 = false;

    public static class e extends ji {

        /* renamed from: ﮐ  reason: contains not printable characters */
        private static int f2726 = 0;

        /* renamed from: ﱟ  reason: contains not printable characters */
        private static int f2727 = 1;

        /* renamed from: ﻏ  reason: contains not printable characters */
        private static char f2728 = '컿';

        /* renamed from: ﻐ  reason: contains not printable characters */
        private static char f2729 = '䥩';

        /* renamed from: ｋ  reason: contains not printable characters */
        private static char f2730 = '싞';

        /* renamed from: ﾒ  reason: contains not printable characters */
        private static char f2731 = '';

        /* renamed from: ﻛ  reason: contains not printable characters */
        private Context f2732;

        public /* synthetic */ e(byte b2) {
            this();
        }

        /* renamed from: ﻛ  reason: contains not printable characters */
        public final boolean m3685() {
            List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) this.f2732.getSystemService(m3684("쇎잁✝㘹᪋갞鋬", (ViewConfiguration.getTapTimeout() >> 16) + 8).intern())).getRunningAppProcesses();
            if (runningAppProcesses == null) {
                int i = f2726 + 23;
                f2727 = i % 128;
                if (i % 2 == 0) {
                    return true;
                }
                return false;
            }
            String packageName = this.f2732.getPackageName();
            for (ActivityManager.RunningAppProcessInfo next : runningAppProcesses) {
                f2727 = (f2726 + 41) % 128;
                if (next.importance == 100 && next.processName.equals(packageName)) {
                    return true;
                }
                f2727 = (f2726 + 49) % 128;
            }
            return false;
        }

        /* renamed from: ｋ  reason: contains not printable characters */
        public final synchronized void m3686(Application application, Activity activity) {
            int i = f2727;
            f2726 = (i + 45) % 128;
            if (application != null) {
                int i2 = i + 59;
                f2726 = i2 % 128;
                if (i2 % 2 == 0) {
                    this.f2732 = application.getApplicationContext();
                } else {
                    this.f2732 = application.getApplicationContext();
                    throw null;
                }
            } else {
                if (activity != null) {
                    this.f2732 = activity.getApplicationContext();
                }
                f2727 = (f2726 + 63) % 128;
            }
        }

        /* renamed from: ﾒ  reason: contains not printable characters */
        public final Activity m3687() {
            int i = f2726;
            int i2 = i + 9;
            f2727 = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 88 / 0;
            }
            f2727 = (i + Sdk$SDKError.Reason.INVALID_RI_ENDPOINT_VALUE) % 128;
            return null;
        }

        private e() {
        }

        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v1, resolved type: java.lang.String} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v5, resolved type: char[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v6, resolved type: java.lang.String} */
        /* JADX WARNING: Failed to insert additional move for type inference */
        /* JADX WARNING: Multi-variable type inference failed */
        /* renamed from: ﻛ  reason: contains not printable characters */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private static java.lang.String m3684(java.lang.String r12, int r13) {
            /*
                if (r12 == 0) goto L_0x0006
                char[] r12 = r12.toCharArray()
            L_0x0006:
                char[] r12 = (char[]) r12
                java.lang.Object r0 = com.ironsource.adqualitysdk.sdk.i.m.f2892
                monitor-enter(r0)
                int r1 = r12.length     // Catch:{ all -> 0x005b }
                char[] r1 = new char[r1]     // Catch:{ all -> 0x005b }
                r2 = 0
                com.ironsource.adqualitysdk.sdk.i.m.f2891 = r2     // Catch:{ all -> 0x005b }
                r3 = 2
                char[] r3 = new char[r3]     // Catch:{ all -> 0x005b }
            L_0x0014:
                int r4 = com.ironsource.adqualitysdk.sdk.i.m.f2891     // Catch:{ all -> 0x005b }
                int r5 = r12.length     // Catch:{ all -> 0x005b }
                if (r4 >= r5) goto L_0x006e
                char r5 = r12[r4]     // Catch:{ all -> 0x005b }
                r3[r2] = r5     // Catch:{ all -> 0x005b }
                int r4 = r4 + 1
                char r4 = r12[r4]     // Catch:{ all -> 0x005b }
                r5 = 1
                r3[r5] = r4     // Catch:{ all -> 0x005b }
                r4 = 58224(0xe370, float:8.1589E-41)
                r6 = r2
            L_0x0028:
                r7 = 16
                if (r6 >= r7) goto L_0x005d
                char r7 = r3[r5]     // Catch:{ all -> 0x005b }
                char r8 = r3[r2]     // Catch:{ all -> 0x005b }
                int r9 = r8 + r4
                int r10 = r8 << 4
                char r11 = f2729     // Catch:{ all -> 0x005b }
                int r10 = r10 + r11
                r9 = r9 ^ r10
                int r10 = r8 >>> 5
                char r11 = f2728     // Catch:{ all -> 0x005b }
                int r10 = r10 + r11
                r9 = r9 ^ r10
                int r7 = r7 - r9
                char r7 = (char) r7     // Catch:{ all -> 0x005b }
                r3[r5] = r7     // Catch:{ all -> 0x005b }
                int r9 = r7 + r4
                int r10 = r7 << 4
                char r11 = f2730     // Catch:{ all -> 0x005b }
                int r10 = r10 + r11
                r9 = r9 ^ r10
                int r7 = r7 >>> 5
                char r10 = f2731     // Catch:{ all -> 0x005b }
                int r7 = r7 + r10
                r7 = r7 ^ r9
                int r8 = r8 - r7
                char r7 = (char) r8     // Catch:{ all -> 0x005b }
                r3[r2] = r7     // Catch:{ all -> 0x005b }
                r7 = 40503(0x9e37, float:5.6757E-41)
                int r4 = r4 - r7
                int r6 = r6 + 1
                goto L_0x0028
            L_0x005b:
                r12 = move-exception
                goto L_0x0075
            L_0x005d:
                int r4 = com.ironsource.adqualitysdk.sdk.i.m.f2891     // Catch:{ all -> 0x005b }
                char r6 = r3[r2]     // Catch:{ all -> 0x005b }
                r1[r4] = r6     // Catch:{ all -> 0x005b }
                int r6 = r4 + 1
                char r5 = r3[r5]     // Catch:{ all -> 0x005b }
                r1[r6] = r5     // Catch:{ all -> 0x005b }
                int r4 = r4 + 2
                com.ironsource.adqualitysdk.sdk.i.m.f2891 = r4     // Catch:{ all -> 0x005b }
                goto L_0x0014
            L_0x006e:
                java.lang.String r12 = new java.lang.String     // Catch:{ all -> 0x005b }
                r12.<init>(r1, r2, r13)     // Catch:{ all -> 0x005b }
                monitor-exit(r0)     // Catch:{ all -> 0x005b }
                return r12
            L_0x0075:
                monitor-exit(r0)
                throw r12
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.ji.e.m3684(java.lang.String, int):java.lang.String");
        }
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public static synchronized ji m3669() {
        ji jiVar;
        synchronized (ji.class) {
            try {
                if (f2716 == null) {
                    f2716 = new d((byte) 0);
                }
                jiVar = f2716;
            } catch (Throwable th) {
                throw th;
            }
        }
        return jiVar;
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public final synchronized void m3671(jh jhVar) {
        this.f2717.remove(jhVar);
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public final synchronized void m3672(jh jhVar) {
        this.f2717.add(jhVar);
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public abstract boolean m3673();

    /* renamed from: ｋ  reason: contains not printable characters */
    public abstract void m3674(Application application, Activity activity);

    /* renamed from: ﾒ  reason: contains not printable characters */
    public abstract Activity m3675();

    public static class d extends ji implements Application.ActivityLifecycleCallbacks {

        /* renamed from: ﺙ  reason: contains not printable characters */
        private static int f2719 = 0;

        /* renamed from: ﻏ  reason: contains not printable characters */
        private static int f2720 = 1;

        /* renamed from: ﾒ  reason: contains not printable characters */
        private static long f2721 = -94023936668216804L;

        /* renamed from: ﻐ  reason: contains not printable characters */
        private WeakReference<Activity> f2722;

        /* renamed from: ﻛ  reason: contains not printable characters */
        private WeakReference<Application> f2723;

        /* renamed from: ｋ  reason: contains not printable characters */
        private Map<Activity, Boolean> f2724;

        private d() {
            this.f2724 = new WeakHashMap();
        }

        /* renamed from: ﻐ  reason: contains not printable characters */
        private void m3677(Activity activity) {
            f2720 = (f2719 + 119) % 128;
            Iterator<jh> it2 = m3670().iterator();
            while (it2.hasNext()) {
                int i = f2720 + 73;
                f2719 = i % 128;
                if (i % 2 == 0) {
                    it2.next().m3667(activity);
                } else {
                    it2.next().m3667(activity);
                    throw null;
                }
            }
        }

        /* renamed from: ﾇ  reason: contains not printable characters */
        private void m3679(final Activity activity) {
            this.f2722 = new WeakReference<>(activity);
            s.m4074(new it() {
                /* renamed from: ﾒ  reason: contains not printable characters */
                public final void m3683() throws Exception {
                    jy.m3802(activity);
                }
            });
            f2720 = (f2719 + 49) % 128;
        }

        public final void onActivityCreated(Activity activity, Bundle bundle) {
            try {
                synchronized (ji.class) {
                    if (this.f2722 == null) {
                        m3679(activity);
                        ji.class.notifyAll();
                    }
                }
                for (jh onActivityCreated : m3670()) {
                    onActivityCreated.onActivityCreated(activity, bundle);
                }
            } catch (Exception e) {
                kb.m3855(m3676("뻇豽뺀帍冭⚨傞隝ᤞ項⹁삁⇥柴❽蠗楀齮習ぶ뻙풙끔ﯠ왿ంࢳꍔี䖴䄴", ViewConfiguration.getTapTimeout() >> 16).intern(), m3676("튨튷틭Ù猗흝ၽ晆骪젛㮜껗䉨뀤ᜈ஛禯ꪼ徯℟ዜ蠪룪?恭噯", -1 - ImageFormat.getBitsPerPixel(0)).intern(), (Throwable) e, false);
            } catch (Throwable th) {
                throw th;
            }
        }

        public final void onActivityDestroyed(Activity activity) {
            f2719 = (f2720 + 55) % 128;
            try {
                Iterator<jh> it2 = m3670().iterator();
                while (it2.hasNext()) {
                    int i = f2719 + 95;
                    f2720 = i % 128;
                    if (i % 2 != 0) {
                        it2.next().onActivityDestroyed(activity);
                    } else {
                        it2.next().onActivityDestroyed(activity);
                        throw null;
                    }
                }
            } catch (Exception e) {
                kb.m3855(m3676("뻇豽뺀帍冭⚨傞隝ᤞ項⹁삁⇥柴❽蠗楀齮習ぶ뻙풙끔ﯠ왿ంࢳꍔี䖴䄴", (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1))).intern(), m3676("숴ꁘ쉱父㜻鍱镸訶뫴羰巩勴싋ꘇᬇୀ겑台困笓ꡡ鱧鵭ε烻⒝엌쯓", TextUtils.indexOf("", '0') + 1).intern(), (Throwable) e, false);
            }
        }

        public final void onActivityPaused(Activity activity) {
            f2719 = (f2720 + 101) % 128;
            try {
                Iterator<jh> it2 = m3670().iterator();
                while (it2.hasNext()) {
                    int i = f2719 + 15;
                    f2720 = i % 128;
                    if (i % 2 == 0) {
                        it2.next().onActivityPaused(activity);
                        int i2 = 4 / 0;
                    } else {
                        it2.next().onActivityPaused(activity);
                    }
                }
            } catch (Exception e) {
                kb.m3855(m3676("뻇豽뺀帍冭⚨傞隝ᤞ項⹁삁⇥柴❽蠗楀齮習ぶ뻙풙끔ﯠ왿ంࢳꍔี䖴䄴", ViewConfiguration.getMinimumFlingVelocity() >> 16).intern(), m3676("븞?빛ผ完ￆ?굘웞ጇ旉⻞뻡쪰?札睪舧钱龷⿚㩇䌧푏㮂೚", View.combineMeasuredStates(0, 0)).intern(), (Throwable) e, false);
            }
        }

        public final void onActivityResumed(Activity activity) {
            int i = f2720 + Sdk$SDKError.Reason.TPAT_ERROR_VALUE;
            f2719 = i % 128;
            if (i % 2 == 0) {
                try {
                    m3679(activity);
                    Iterator<jh> it2 = m3670().iterator();
                    while (it2.hasNext()) {
                        int i2 = f2720 + 103;
                        f2719 = i2 % 128;
                        if (i2 % 2 == 0) {
                            it2.next().onActivityResumed(activity);
                        } else {
                            it2.next().onActivityResumed(activity);
                            throw null;
                        }
                    }
                    int i3 = f2720 + 113;
                    f2719 = i3 % 128;
                    if (i3 % 2 != 0) {
                        throw null;
                    }
                } catch (Exception e) {
                    kb.m3855(m3676("뻇豽뺀帍冭⚨傞隝ᤞ項⹁삁⇥柴❽蠗楀齮習ぶ뻙풙끔ﯠ왿ంࢳꍔี䖴䄴", ExpandableListView.getPackedPositionGroup(0)).intern(), m3676("婬⨴娩᰿롵ῡ槚ቮ゘咴ꅋ쪬䢧贃ᢔ荟脬얔倳篅?練螧〹ᘋ뙨（껬", Color.alpha(0)).intern(), (Throwable) e, false);
                }
            } else {
                m3679(activity);
                m3670().iterator();
                throw null;
            }
        }

        public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            f2720 = (f2719 + 15) % 128;
            try {
                for (jh onActivitySaveInstanceState : m3670()) {
                    f2720 = (f2719 + 77) % 128;
                    onActivitySaveInstanceState.onActivitySaveInstanceState(activity, bundle);
                }
            } catch (Exception e) {
                kb.m3855(m3676("뻇豽뺀帍冭⚨傞隝ᤞ項⹁삁⇥柴❽蠗楀齮習ぶ뻙풙끔ﯠ왿ంࢳꍔี䖴䄴", (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1))).intern(), m3676("跙䢄趜髪镝ㄗØ監엛刨?빲ᴙ⨗ѡޭ哪䳶伊거묬颟璾㼚㼗챋枻⡍皧藋긺燯츭嵹훛륩", ViewConfiguration.getMinimumFlingVelocity() >> 16).intern(), (Throwable) e, false);
            }
        }

        public final void onActivityStarted(Activity activity) {
            if (this.f2722 == null) {
                m3679(activity);
            }
            synchronized (this) {
                this.f2724.put(activity, Boolean.TRUE);
            }
            for (jh onActivityStarted : m3670()) {
                onActivityStarted.onActivityStarted(activity);
            }
            if (!activity.getLocalClassName().equals(m3676("䯏ಓ䮬?氷졢靎ϊᙱ⒣径?湜ﴞ鋯ꞓ떋껩橪］ප祵↑ザ왾ǉ錄衃黛즹낺쇍坺逢ࠠ᥷⾣墡쁜勫鿆ꪛ낃", TextUtils.indexOf("", "")).intern())) {
                synchronized (this) {
                    try {
                        if (this.f2724.size() == 1 && !this.f2718) {
                            m3677(activity);
                        }
                    } catch (Exception e) {
                        kb.m3855(m3676("뻇豽뺀帍冭⚨傞隝ᤞ項⹁삁⇥柴❽蠗楀齮習ぶ뻙풙끔ﯠ왿ంࢳꍔี䖴䄴", ViewConfiguration.getKeyRepeatTimeout() >> 16).intern(), m3676("煂宀焇觮啭㢛亠㥀䄬리蘱㤓怛㿮ꡱ⢌睉僫꠨郬ꃜᬆ枭孷?쎇?", ViewConfiguration.getMaximumFlingVelocity() >> 16).intern(), (Throwable) e, false);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }

        /* JADX WARNING: No exception handlers in catch block: Catch:{  } */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void onActivityStopped(android.app.Activity r5) {
            /*
                r4 = this;
                java.util.List r0 = r4.m3670()     // Catch:{ Exception -> 0x0018 }
                java.util.Iterator r0 = r0.iterator()     // Catch:{ Exception -> 0x0018 }
            L_0x0008:
                boolean r1 = r0.hasNext()     // Catch:{ Exception -> 0x0018 }
                if (r1 == 0) goto L_0x001a
                java.lang.Object r1 = r0.next()     // Catch:{ Exception -> 0x0018 }
                com.ironsource.adqualitysdk.sdk.i.jh r1 = (com.ironsource.adqualitysdk.sdk.i.jh) r1     // Catch:{ Exception -> 0x0018 }
                r1.onActivityStopped(r5)     // Catch:{ Exception -> 0x0018 }
                goto L_0x0008
            L_0x0018:
                r5 = move-exception
                goto L_0x0061
            L_0x001a:
                boolean r0 = r5.isChangingConfigurations()     // Catch:{ Exception -> 0x0018 }
                r4.f2718 = r0     // Catch:{ Exception -> 0x0018 }
                monitor-enter(r4)     // Catch:{ Exception -> 0x0018 }
                java.util.Map<android.app.Activity, java.lang.Boolean> r0 = r4.f2724     // Catch:{ all -> 0x004f }
                boolean r0 = r0.containsKey(r5)     // Catch:{ all -> 0x004f }
                if (r0 == 0) goto L_0x0051
                java.lang.String r0 = r5.getLocalClassName()     // Catch:{ all -> 0x004f }
                java.lang.String r1 = "䯏ಓ䮬?氷졢靎ϊᙱ⒣径?湜ﴞ鋯ꞓ떋껩橪］ප祵↑ザ왾ǉ錄衃黛즹낺쇍坺逢ࠠ᥷⾣墡쁜勫鿆ꪛ낃"
                int r2 = android.view.KeyEvent.getMaxKeyCode()     // Catch:{ all -> 0x004f }
                int r2 = r2 >> 16
                java.lang.String r1 = m3676(r1, r2)     // Catch:{ all -> 0x004f }
                java.lang.String r1 = r1.intern()     // Catch:{ all -> 0x004f }
                boolean r0 = r0.equals(r1)     // Catch:{ all -> 0x004f }
                if (r0 != 0) goto L_0x0051
                java.util.Map<android.app.Activity, java.lang.Boolean> r0 = r4.f2724     // Catch:{ all -> 0x004f }
                r0.remove(r5)     // Catch:{ all -> 0x004f }
                java.util.Map<android.app.Activity, java.lang.Boolean> r0 = r4.f2724     // Catch:{ all -> 0x004f }
                int r0 = r0.size()     // Catch:{ all -> 0x004f }
                goto L_0x0052
            L_0x004f:
                r5 = move-exception
                goto L_0x005f
            L_0x0051:
                r0 = -1
            L_0x0052:
                monitor-exit(r4)     // Catch:{ all -> 0x004f }
                if (r0 < 0) goto L_0x005e
                if (r0 != 0) goto L_0x005e
                boolean r0 = r4.f2718     // Catch:{ Exception -> 0x0018 }
                if (r0 != 0) goto L_0x005e
                r4.m3678(r5)     // Catch:{ Exception -> 0x0018 }
            L_0x005e:
                return
            L_0x005f:
                monitor-exit(r4)     // Catch:{ Exception -> 0x0018 }
                throw r5     // Catch:{ Exception -> 0x0018 }
            L_0x0061:
                java.lang.String r0 = "뻇豽뺀帍冭⚨傞隝ᤞ項⹁삁⇥柴❽蠗楀齮習ぶ뻙풙끔ﯠ왿ంࢳꍔี䖴䄴"
                java.lang.String r1 = ""
                java.lang.String r2 = ""
                int r1 = android.text.TextUtils.indexOf(r1, r2)
                java.lang.String r0 = m3676(r0, r1)
                java.lang.String r0 = r0.intern()
                java.lang.String r1 = "똾ꃀ뙻犮䥎瓽ˆ︼멬ꖏ쩗⛾쉓簸玈漍௘㒯㬯鞗卨賏?鳣䝖鐉ӻ␘"
                r2 = 0
                int r3 = android.graphics.Color.green(r2)
                java.lang.String r1 = m3676(r1, r3)
                java.lang.String r1 = r1.intern()
                com.ironsource.adqualitysdk.sdk.i.kb.m3855((java.lang.String) r0, (java.lang.String) r1, (java.lang.Throwable) r5, (boolean) r2)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.ji.d.onActivityStopped(android.app.Activity):void");
        }

        /* renamed from: ﻛ  reason: contains not printable characters */
        public final synchronized boolean m3680() {
            f2720 = (f2719 + 71) % 128;
            if (this.f2724.size() <= 0) {
                return false;
            }
            int i = f2719 + 1;
            f2720 = i % 128;
            if (i % 2 != 0) {
                return true;
            }
            throw null;
        }

        /*  JADX ERROR: IndexOutOfBoundsException in pass: RegionMakerVisitor
            java.lang.IndexOutOfBoundsException: Index: 0, Size: 0
            	at java.util.ArrayList.rangeCheck(ArrayList.java:659)
            	at java.util.ArrayList.get(ArrayList.java:435)
            	at jadx.core.dex.nodes.InsnNode.getArg(InsnNode.java:101)
            	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:611)
            	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
            	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
            	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
            	at jadx.core.dex.visitors.regions.RegionMaker.processMonitorEnter(RegionMaker.java:561)
            	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:133)
            	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
            	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:693)
            	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:123)
            	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
            	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:693)
            	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:123)
            	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
            	at jadx.core.dex.visitors.regions.RegionMaker.processMonitorEnter(RegionMaker.java:598)
            	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:133)
            	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
            	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:49)
            */
        /* renamed from: ｋ  reason: contains not printable characters */
        public final synchronized void m3681(android.app.Application r3, android.app.Activity r4) {
            /*
                r2 = this;
                monitor-enter(r2)
                java.lang.ref.WeakReference<android.app.Application> r0 = r2.f2723     // Catch:{ all -> 0x001e }
                if (r0 != 0) goto L_0x0023
                java.lang.ref.WeakReference r0 = new java.lang.ref.WeakReference     // Catch:{ all -> 0x001e }
                r0.<init>(r3)     // Catch:{ all -> 0x001e }
                r2.f2723 = r0     // Catch:{ all -> 0x001e }
                if (r4 == 0) goto L_0x0020
                r2.m3679(r4)     // Catch:{ all -> 0x001e }
                monitor-enter(r2)     // Catch:{ all -> 0x001e }
                java.util.Map<android.app.Activity, java.lang.Boolean> r0 = r2.f2724     // Catch:{ all -> 0x001b }
                java.lang.Boolean r1 = java.lang.Boolean.TRUE     // Catch:{ all -> 0x001b }
                r0.put(r4, r1)     // Catch:{ all -> 0x001b }
                monitor-exit(r2)     // Catch:{ all -> 0x001b }
                goto L_0x0020
            L_0x001b:
                r3 = move-exception
                monitor-exit(r2)     // Catch:{ all -> 0x001e }
                throw r3     // Catch:{ all -> 0x001e }
            L_0x001e:
                r3 = move-exception
                goto L_0x0025
            L_0x0020:
                r3.registerActivityLifecycleCallbacks(r2)     // Catch:{ all -> 0x001e }
            L_0x0023:
                monitor-exit(r2)
                return
            L_0x0025:
                monitor-exit(r2)
                throw r3
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.ji.d.m3681(android.app.Application, android.app.Activity):void");
        }

        /* renamed from: ﾒ  reason: contains not printable characters */
        public final Activity m3682() {
            int i = f2720;
            f2719 = (i + 99) % 128;
            WeakReference<Activity> weakReference = this.f2722;
            if (weakReference != null) {
                return weakReference.get();
            }
            f2719 = (i + 63) % 128;
            return null;
        }

        public /* synthetic */ d(byte b2) {
            this();
        }

        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v1, resolved type: java.lang.String} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v5, resolved type: char[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v6, resolved type: java.lang.String} */
        /* JADX WARNING: Failed to insert additional move for type inference */
        /* JADX WARNING: Multi-variable type inference failed */
        /* renamed from: ﻐ  reason: contains not printable characters */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private static java.lang.String m3676(java.lang.String r9, int r10) {
            /*
                if (r9 == 0) goto L_0x0006
                char[] r9 = r9.toCharArray()
            L_0x0006:
                char[] r9 = (char[]) r9
                java.lang.Object r0 = com.ironsource.adqualitysdk.sdk.i.f.f1977
                monitor-enter(r0)
                long r1 = f2721     // Catch:{ all -> 0x0034 }
                char[] r9 = com.ironsource.adqualitysdk.sdk.i.f.m2954(r1, r9, r10)     // Catch:{ all -> 0x0034 }
                r10 = 4
                com.ironsource.adqualitysdk.sdk.i.f.f1976 = r10     // Catch:{ all -> 0x0034 }
            L_0x0014:
                int r1 = com.ironsource.adqualitysdk.sdk.i.f.f1976     // Catch:{ all -> 0x0034 }
                int r2 = r9.length     // Catch:{ all -> 0x0034 }
                if (r1 >= r2) goto L_0x0036
                int r2 = r1 + -4
                com.ironsource.adqualitysdk.sdk.i.f.f1975 = r2     // Catch:{ all -> 0x0034 }
                char r3 = r9[r1]     // Catch:{ all -> 0x0034 }
                int r4 = r1 % 4
                char r4 = r9[r4]     // Catch:{ all -> 0x0034 }
                r3 = r3 ^ r4
                long r3 = (long) r3     // Catch:{ all -> 0x0034 }
                long r5 = (long) r2     // Catch:{ all -> 0x0034 }
                long r7 = f2721     // Catch:{ all -> 0x0034 }
                long r5 = r5 * r7
                long r2 = r3 ^ r5
                int r2 = (int) r2     // Catch:{ all -> 0x0034 }
                char r2 = (char) r2     // Catch:{ all -> 0x0034 }
                r9[r1] = r2     // Catch:{ all -> 0x0034 }
                int r1 = r1 + 1
                com.ironsource.adqualitysdk.sdk.i.f.f1976 = r1     // Catch:{ all -> 0x0034 }
                goto L_0x0014
            L_0x0034:
                r9 = move-exception
                goto L_0x003f
            L_0x0036:
                java.lang.String r1 = new java.lang.String     // Catch:{ all -> 0x0034 }
                int r2 = r9.length     // Catch:{ all -> 0x0034 }
                int r2 = r2 - r10
                r1.<init>(r9, r10, r2)     // Catch:{ all -> 0x0034 }
                monitor-exit(r0)     // Catch:{ all -> 0x0034 }
                return r1
            L_0x003f:
                monitor-exit(r0)
                throw r9
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.ji.d.m3676(java.lang.String, int):java.lang.String");
        }

        /* renamed from: ｋ  reason: contains not printable characters */
        private void m3678(Activity activity) {
            f2720 = (f2719 + 51) % 128;
            for (jh r1 : m3670()) {
                f2719 = (f2720 + 105) % 128;
                r1.m3668(activity);
            }
        }
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public final synchronized List<jh> m3670() {
        return new ArrayList(this.f2717);
    }
}
