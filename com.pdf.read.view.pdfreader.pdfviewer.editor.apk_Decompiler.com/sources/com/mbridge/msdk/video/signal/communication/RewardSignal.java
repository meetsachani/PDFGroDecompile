package com.mbridge.msdk.video.signal.communication;

import android.os.Handler;
import android.os.Looper;
import com.mbridge.msdk.foundation.tools.t0;

public class RewardSignal extends BaseRewardSignal implements BaseIRewardCommunication {
    public static final /* synthetic */ int i = 0;
    private Handler h = new Handler(Looper.getMainLooper());

    public class a implements Runnable {
        final /* synthetic */ Object a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f6138b;

        public a(Object obj, String str) {
            this.a = obj;
            this.f6138b = str;
        }

        public void run() {
            RewardSignal.super.getEndScreenInfo(this.a, this.f6138b);
        }
    }

    public class b implements Runnable {
        final /* synthetic */ Object a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f6139b;

        public b(Object obj, String str) {
            this.a = obj;
            this.f6139b = str;
        }

        public void run() {
            RewardSignal.super.install(this.a, this.f6139b);
        }
    }

    public class c implements Runnable {
        final /* synthetic */ Object a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f6140b;

        public c(Object obj, String str) {
            this.a = obj;
            this.f6140b = str;
        }

        public void run() {
            RewardSignal.super.notifyCloseBtn(this.a, this.f6140b);
        }
    }

    public class d implements Runnable {
        final /* synthetic */ Object a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f6141b;

        public d(Object obj, String str) {
            this.a = obj;
            this.f6141b = str;
        }

        public void run() {
            RewardSignal.super.toggleCloseBtn(this.a, this.f6141b);
        }
    }

    public class e implements Runnable {
        final /* synthetic */ Object a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f6142b;

        public e(Object obj, String str) {
            this.a = obj;
            this.f6142b = str;
        }

        public void run() {
            RewardSignal.super.getEndScreenInfo(this.a, this.f6142b);
        }
    }

    public class f implements Runnable {
        final /* synthetic */ Object a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f6143b;

        public f(Object obj, String str) {
            this.a = obj;
            this.f6143b = str;
        }

        public void run() {
            RewardSignal.super.setOrientation(this.a, this.f6143b);
        }
    }

    public class g implements Runnable {
        final /* synthetic */ Object a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f6144b;

        public g(Object obj, String str) {
            this.a = obj;
            this.f6144b = str;
        }

        public void run() {
            RewardSignal.super.handlerPlayableException(this.a, this.f6144b);
        }
    }

    public class h implements Runnable {
        final /* synthetic */ Object a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f6145b;

        public h(Object obj, String str) {
            this.a = obj;
            this.f6145b = str;
        }

        public void run() {
            RewardSignal.super.openURL(this.a, this.f6145b);
        }
    }

    public void getEndScreenInfo(Object obj, String str) {
        if (t0.h()) {
            super.getEndScreenInfo(obj, str);
        } else {
            this.h.post(new a(obj, str));
        }
    }

    public void handlerPlayableException(Object obj, String str) {
        if (t0.h()) {
            super.handlerPlayableException(obj, str);
        } else {
            this.h.post(new g(obj, str));
        }
    }

    public void install(Object obj, String str) {
        if (t0.h()) {
            super.install(obj, str);
        } else {
            this.h.post(new b(obj, str));
        }
    }

    public void notifyCloseBtn(Object obj, String str) {
        if (t0.h()) {
            super.notifyCloseBtn(obj, str);
        } else {
            this.h.post(new c(obj, str));
        }
    }

    public void openURL(Object obj, String str) {
        if (t0.h()) {
            super.openURL(obj, str);
        } else {
            this.h.post(new h(obj, str));
        }
    }

    public void setOrientation(Object obj, String str) {
        if (t0.h()) {
            super.setOrientation(obj, str);
        } else {
            this.h.post(new f(obj, str));
        }
    }

    public void toggleCloseBtn(Object obj, String str) {
        if (t0.h()) {
            super.toggleCloseBtn(obj, str);
        } else {
            this.h.post(new d(obj, str));
        }
    }

    public void triggerCloseBtn(Object obj, String str) {
        if (t0.h()) {
            super.triggerCloseBtn(obj, str);
        } else {
            this.h.post(new e(obj, str));
        }
    }
}
