package com.mbridge.msdk.video.signal.communication;

import android.os.Handler;
import android.os.Looper;

public class VideoCommunication extends BaseVideoCommunication {
    public static final /* synthetic */ int j = 0;
    private Handler i = new Handler(Looper.getMainLooper());

    public class a implements Runnable {
        final /* synthetic */ Object a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f6146b;

        public a(Object obj, String str) {
            this.a = obj;
            this.f6146b = str;
        }

        public void run() {
            VideoCommunication.super.progressBarOperate(this.a, this.f6146b);
        }
    }

    public class a0 implements Runnable {
        final /* synthetic */ Object a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f6147b;

        public a0(Object obj, String str) {
            this.a = obj;
            this.f6147b = str;
        }

        public void run() {
            VideoCommunication.super.setViewRect(this.a, this.f6147b);
        }
    }

    public class a1 implements Runnable {
        final /* synthetic */ Object a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f6148b;

        public a1(Object obj, String str) {
            this.a = obj;
            this.f6148b = str;
        }

        public void run() {
            VideoCommunication.super.playerUpdateFrame(this.a, this.f6148b);
        }
    }

    public class a2 implements Runnable {
        final /* synthetic */ Object a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f6149b;

        public a2(Object obj, String str) {
            this.a = obj;
            this.f6149b = str;
        }

        public void run() {
            VideoCommunication.super.getRewardUnitSetting(this.a, this.f6149b);
        }
    }

    public class b implements Runnable {
        final /* synthetic */ Object a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f6150b;

        public b(Object obj, String str) {
            this.a = obj;
            this.f6150b = str;
        }

        public void run() {
            VideoCommunication.super.getCurrentProgress(this.a, this.f6150b);
        }
    }

    public class b0 implements Runnable {
        final /* synthetic */ Object a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f6151b;

        public b0(Object obj, String str) {
            this.a = obj;
            this.f6151b = str;
        }

        public void run() {
            VideoCommunication.super.removeFromSuperView(this.a, this.f6151b);
        }
    }

    public class b1 implements Runnable {
        final /* synthetic */ Object a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f6152b;

        public b1(Object obj, String str) {
            this.a = obj;
            this.f6152b = str;
        }

        public void run() {
            VideoCommunication.super.playerMute(this.a, this.f6152b);
        }
    }

    public class b2 implements Runnable {
        final /* synthetic */ Object a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f6153b;

        public b2(Object obj, String str) {
            this.a = obj;
            this.f6153b = str;
        }

        public void run() {
            VideoCommunication.super.getUnitSetting(this.a, this.f6153b);
        }
    }

    public class c implements Runnable {
        final /* synthetic */ Object a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f6154b;

        public c(Object obj, String str) {
            this.a = obj;
            this.f6154b = str;
        }

        public void run() {
            VideoCommunication.super.showVideoClickView(this.a, this.f6154b);
        }
    }

    public class c0 implements Runnable {
        final /* synthetic */ Object a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f6155b;

        public c0(Object obj, String str) {
            this.a = obj;
            this.f6155b = str;
        }

        public void run() {
            VideoCommunication.super.appendSubView(this.a, this.f6155b);
        }
    }

    public class c1 implements Runnable {
        final /* synthetic */ Object a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f6156b;

        public c1(Object obj, String str) {
            this.a = obj;
            this.f6156b = str;
        }

        public void run() {
            VideoCommunication.super.showVideoLocation(this.a, this.f6156b);
        }
    }

    public class c2 implements Runnable {
        final /* synthetic */ Object a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f6157b;

        public c2(Object obj, String str) {
            this.a = obj;
            this.f6157b = str;
        }

        public void run() {
            VideoCommunication.super.getEncryptPrice(this.a, this.f6157b);
        }
    }

    public class d implements Runnable {
        final /* synthetic */ Object a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f6158b;

        public d(Object obj, String str) {
            this.a = obj;
            this.f6158b = str;
        }

        public void run() {
            VideoCommunication.super.setScaleFitXY(this.a, this.f6158b);
        }
    }

    public class d0 implements Runnable {
        final /* synthetic */ Object a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f6159b;

        public d0(Object obj, String str) {
            this.a = obj;
            this.f6159b = str;
        }

        public void run() {
            VideoCommunication.super.appendViewTo(this.a, this.f6159b);
        }
    }

    public class d1 implements Runnable {
        final /* synthetic */ Object a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f6160b;

        public d1(Object obj, String str) {
            this.a = obj;
            this.f6160b = str;
        }

        public void run() {
            VideoCommunication.super.playerUnmute(this.a, this.f6160b);
        }
    }

    public class d2 implements Runnable {
        final /* synthetic */ Object a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f6161b;

        public d2(Object obj, String str) {
            this.a = obj;
            this.f6161b = str;
        }

        public void run() {
            VideoCommunication.super.closeVideoOperte(this.a, this.f6161b);
        }
    }

    public class e implements Runnable {
        final /* synthetic */ Object a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f6162b;

        public e(Object obj, String str) {
            this.a = obj;
            this.f6162b = str;
        }

        public void run() {
            VideoCommunication.super.notifyCloseBtn(this.a, this.f6162b);
        }
    }

    public class e0 implements Runnable {
        final /* synthetic */ Object a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f6163b;

        public e0(Object obj, String str) {
            this.a = obj;
            this.f6163b = str;
        }

        public void run() {
            VideoCommunication.super.onlyAppendSubView(this.a, this.f6163b);
        }
    }

    public class e1 implements Runnable {
        final /* synthetic */ Object a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f6164b;

        public e1(Object obj, String str) {
            this.a = obj;
            this.f6164b = str;
        }

        public void run() {
            VideoCommunication.super.playerGetMuteState(this.a, this.f6164b);
        }
    }

    public class e2 implements Runnable {
        final /* synthetic */ Object a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f6165b;

        public e2(Object obj, String str) {
            this.a = obj;
            this.f6165b = str;
        }

        public void run() {
            VideoCommunication.super.progressOperate(this.a, this.f6165b);
        }
    }

    public class f implements Runnable {
        final /* synthetic */ Object a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f6166b;

        public f(Object obj, String str) {
            this.a = obj;
            this.f6166b = str;
        }

        public void run() {
            VideoCommunication.super.toggleCloseBtn(this.a, this.f6166b);
        }
    }

    public class f0 implements Runnable {
        final /* synthetic */ Object a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f6167b;

        public f0(Object obj, String str) {
            this.a = obj;
            this.f6167b = str;
        }

        public void run() {
            VideoCommunication.super.onlyAppendViewTo(this.a, this.f6167b);
        }
    }

    public class f1 implements Runnable {
        final /* synthetic */ Object a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f6168b;

        public f1(Object obj, String str) {
            this.a = obj;
            this.f6168b = str;
        }

        public void run() {
            VideoCommunication.super.playerSetSource(this.a, this.f6168b);
        }
    }

    public class g implements Runnable {
        final /* synthetic */ Object a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f6169b;

        public g(Object obj, String str) {
            this.a = obj;
            this.f6169b = str;
        }

        public void run() {
            VideoCommunication.super.handlerH5Exception(this.a, this.f6169b);
        }
    }

    public class g0 implements Runnable {
        final /* synthetic */ Object a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f6170b;

        public g0(Object obj, String str) {
            this.a = obj;
            this.f6170b = str;
        }

        public void run() {
            VideoCommunication.super.statistics(this.a, this.f6170b);
        }
    }

    public class g1 implements Runnable {
        final /* synthetic */ Object a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f6171b;

        public g1(Object obj, String str) {
            this.a = obj;
            this.f6171b = str;
        }

        public void run() {
            VideoCommunication.super.playerSetRenderType(this.a, this.f6171b);
        }
    }

    public class h implements Runnable {
        final /* synthetic */ Object a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f6172b;

        public h(Object obj, String str) {
            this.a = obj;
            this.f6172b = str;
        }

        public void run() {
            VideoCommunication.super.isSystemResume(this.a, this.f6172b);
        }
    }

    public class h0 implements Runnable {
        final /* synthetic */ Object a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f6173b;

        public h0(Object obj, String str) {
            this.a = obj;
            this.f6173b = str;
        }

        public void run() {
            VideoCommunication.super.bringViewToFront(this.a, this.f6173b);
        }
    }

    public class h1 implements Runnable {
        final /* synthetic */ Object a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f6174b;

        public h1(Object obj, String str) {
            this.a = obj;
            this.f6174b = str;
        }

        public void run() {
            VideoCommunication.super.preloadSubPlayTemplateView(this.a, this.f6174b);
        }
    }

    public class i implements Runnable {
        final /* synthetic */ Object a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f6175b;

        public i(Object obj, String str) {
            this.a = obj;
            this.f6175b = str;
        }

        public void run() {
            VideoCommunication.super.readyStatus(this.a, this.f6175b);
        }
    }

    public class i0 implements Runnable {
        final /* synthetic */ Object a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f6176b;

        public i0(Object obj, String str) {
            this.a = obj;
            this.f6176b = str;
        }

        public void run() {
            VideoCommunication.super.hideView(this.a, this.f6176b);
        }
    }

    public class i1 implements Runnable {
        final /* synthetic */ Object a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f6177b;

        public i1(Object obj, String str) {
            this.a = obj;
            this.f6177b = str;
        }

        public void run() {
            VideoCommunication.super.closeAd(this.a, this.f6177b);
        }
    }

    public class j implements Runnable {
        final /* synthetic */ Object a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f6178b;

        public j(Object obj, String str) {
            this.a = obj;
            this.f6178b = str;
        }

        public void run() {
            VideoCommunication.super.playVideoFinishOperate(this.a, this.f6178b);
        }
    }

    public class j0 implements Runnable {
        final /* synthetic */ Object a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f6179b;

        public j0(Object obj, String str) {
            this.a = obj;
            this.f6179b = str;
        }

        public void run() {
            VideoCommunication.super.showView(this.a, this.f6179b);
        }
    }

    public class j1 implements Runnable {
        final /* synthetic */ Object a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f6180b;

        public j1(Object obj, String str) {
            this.a = obj;
            this.f6180b = str;
        }

        public void run() {
            VideoCommunication.super.broadcast(this.a, this.f6180b);
        }
    }

    public class k implements Runnable {
        final /* synthetic */ Object a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f6181b;

        public k(Object obj, String str) {
            this.a = obj;
            this.f6181b = str;
        }

        public void run() {
            VideoCommunication.super.init(this.a, this.f6181b);
        }
    }

    public class k0 implements Runnable {
        final /* synthetic */ Object a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f6182b;

        public k0(Object obj, String str) {
            this.a = obj;
            this.f6182b = str;
        }

        public void run() {
            VideoCommunication.super.setViewBgColor(this.a, this.f6182b);
        }
    }

    public class k1 implements Runnable {
        final /* synthetic */ Object a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f6183b;

        public k1(Object obj, String str) {
            this.a = obj;
            this.f6183b = str;
        }

        public void run() {
            VideoCommunication.super.ivRewardAdsWithoutVideo(this.a, this.f6183b);
        }
    }

    public class l implements Runnable {
        final /* synthetic */ Object a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f6184b;

        public l(Object obj, String str) {
            this.a = obj;
            this.f6184b = str;
        }

        public void run() {
            VideoCommunication.super.openURL(this.a, this.f6184b);
        }
    }

    public class l0 implements Runnable {
        final /* synthetic */ Object a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f6185b;

        public l0(Object obj, String str) {
            this.a = obj;
            this.f6185b = str;
        }

        public void run() {
            VideoCommunication.super.setViewAlpha(this.a, this.f6185b);
        }
    }

    public class l1 implements Runnable {
        final /* synthetic */ Object a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f6186b;

        public l1(Object obj, String str) {
            this.a = obj;
            this.f6186b = str;
        }

        public void run() {
            VideoCommunication.super.setSubPlayTemplateInfo(this.a, this.f6186b);
        }
    }

    public class m implements Runnable {
        final /* synthetic */ Object a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f6187b;

        public m(Object obj, String str) {
            this.a = obj;
            this.f6187b = str;
        }

        public void run() {
            VideoCommunication.super.showAlertView(this.a, this.f6187b);
        }
    }

    public class m0 implements Runnable {
        final /* synthetic */ Object a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f6188b;

        public m0(Object obj, String str) {
            this.a = obj;
            this.f6188b = str;
        }

        public void run() {
            VideoCommunication.super.setViewScale(this.a, this.f6188b);
        }
    }

    public class m1 implements Runnable {
        final /* synthetic */ Object a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f6189b;

        public m1(Object obj, String str) {
            this.a = obj;
            this.f6189b = str;
        }

        public void run() {
            VideoCommunication.super.webviewFireEvent(this.a, this.f6189b);
        }
    }

    public class n implements Runnable {
        final /* synthetic */ Object a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f6190b;

        public n(Object obj, String str) {
            this.a = obj;
            this.f6190b = str;
        }

        public void run() {
            VideoCommunication.super.closeWeb(this.a, this.f6190b);
        }
    }

    public class n0 implements Runnable {
        final /* synthetic */ Object a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f6191b;

        public n0(Object obj, String str) {
            this.a = obj;
            this.f6191b = str;
        }

        public void run() {
            VideoCommunication.super.insertViewAbove(this.a, this.f6191b);
        }
    }

    public class n1 implements Runnable {
        final /* synthetic */ Object a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f6192b;

        public n1(Object obj, String str) {
            this.a = obj;
            this.f6192b = str;
        }

        public void run() {
            VideoCommunication.super.soundOperate(this.a, this.f6192b);
        }
    }

    public class o implements Runnable {
        final /* synthetic */ Object a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f6193b;

        public o(Object obj, String str) {
            this.a = obj;
            this.f6193b = str;
        }

        public void run() {
            VideoCommunication.super.getSDKInfo(this.a, this.f6193b);
        }
    }

    public class o0 implements Runnable {
        final /* synthetic */ Object a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f6194b;

        public o0(Object obj, String str) {
            this.a = obj;
            this.f6194b = str;
        }

        public void run() {
            VideoCommunication.super.insertViewBelow(this.a, this.f6194b);
        }
    }

    public class o1 implements Runnable {
        final /* synthetic */ Object a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f6195b;

        public o1(Object obj, String str) {
            this.a = obj;
            this.f6195b = str;
        }

        public void run() {
            VideoCommunication.super.increaseOfferFrequence(this.a, this.f6195b);
        }
    }

    public class p implements Runnable {
        final /* synthetic */ Object a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f6196b;

        public p(Object obj, String str) {
            this.a = obj;
            this.f6196b = str;
        }

        public void run() {
            VideoCommunication.super.getFileInfo(this.a, this.f6196b);
        }
    }

    public class p0 implements Runnable {
        final /* synthetic */ Object a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f6197b;

        public p0(Object obj, String str) {
            this.a = obj;
            this.f6197b = str;
        }

        public void run() {
            VideoCommunication.super.onlyInsertViewAbove(this.a, this.f6197b);
        }
    }

    public class p1 implements Runnable {
        final /* synthetic */ Object a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f6198b;

        public p1(Object obj, String str) {
            this.a = obj;
            this.f6198b = str;
        }

        public void run() {
            VideoCommunication.super.handleNativeObject(this.a, this.f6198b);
        }
    }

    public class q implements Runnable {
        final /* synthetic */ Object a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f6199b;

        public q(Object obj, String str) {
            this.a = obj;
            this.f6199b = str;
        }

        public void run() {
            VideoCommunication.super.loadads(this.a, this.f6199b);
        }
    }

    public class q0 implements Runnable {
        final /* synthetic */ Object a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f6200b;

        public q0(Object obj, String str) {
            this.a = obj;
            this.f6200b = str;
        }

        public void run() {
            VideoCommunication.super.onlyInsertViewBelow(this.a, this.f6200b);
        }
    }

    public class q1 implements Runnable {
        final /* synthetic */ Object a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f6201b;

        public q1(Object obj, String str) {
            this.a = obj;
            this.f6201b = str;
        }

        public void run() {
            VideoCommunication.super.loadingResourceStatus(this.a, this.f6201b);
        }
    }

    public class r implements Runnable {
        final /* synthetic */ Object a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f6202b;

        public r(Object obj, String str) {
            this.a = obj;
            this.f6202b = str;
        }

        public void run() {
            VideoCommunication.super.reactDeveloper(this.a, this.f6202b);
        }
    }

    public class r0 implements Runnable {
        final /* synthetic */ Object a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f6203b;

        public r0(Object obj, String str) {
            this.a = obj;
            this.f6203b = str;
        }

        public void run() {
            VideoCommunication.super.triggerCloseBtn(this.a, this.f6203b);
        }
    }

    public class r1 implements Runnable {
        final /* synthetic */ Object a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f6204b;

        public r1(Object obj, String str) {
            this.a = obj;
            this.f6204b = str;
        }

        public void run() {
            VideoCommunication.super.createNativeEC(this.a, this.f6204b);
        }
    }

    public class s implements Runnable {
        final /* synthetic */ Object a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f6205b;

        public s(Object obj, String str) {
            this.a = obj;
            this.f6205b = str;
        }

        public void run() {
            VideoCommunication.super.reportUrls(this.a, this.f6205b);
        }
    }

    public class s0 implements Runnable {
        final /* synthetic */ Object a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f6206b;

        public s0(Object obj, String str) {
            this.a = obj;
            this.f6206b = str;
        }

        public void run() {
            VideoCommunication.super.webviewLoad(this.a, this.f6206b);
        }
    }

    public class s1 implements Runnable {
        final /* synthetic */ Object a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f6207b;

        public s1(Object obj, String str) {
            this.a = obj;
            this.f6207b = str;
        }

        public void run() {
            VideoCommunication.super.setCacheItem(this.a, this.f6207b);
        }
    }

    public class t implements Runnable {
        final /* synthetic */ Object a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f6208b;

        public t(Object obj, String str) {
            this.a = obj;
            this.f6208b = str;
        }

        public void run() {
            VideoCommunication.super.createWebview(this.a, this.f6208b);
        }
    }

    public class t0 implements Runnable {
        final /* synthetic */ Object a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f6209b;

        public t0(Object obj, String str) {
            this.a = obj;
            this.f6209b = str;
        }

        public void run() {
            VideoCommunication.super.webviewReload(this.a, this.f6209b);
        }
    }

    public class t1 implements Runnable {
        final /* synthetic */ Object a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f6210b;

        public t1(Object obj, String str) {
            this.a = obj;
            this.f6210b = str;
        }

        public void run() {
            VideoCommunication.super.removeCacheItem(this.a, this.f6210b);
        }
    }

    public class u implements Runnable {
        final /* synthetic */ Object a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f6211b;

        public u(Object obj, String str) {
            this.a = obj;
            this.f6211b = str;
        }

        public void run() {
            VideoCommunication.super.createView(this.a, this.f6211b);
        }
    }

    public class u0 implements Runnable {
        final /* synthetic */ Object a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f6212b;

        public u0(Object obj, String str) {
            this.a = obj;
            this.f6212b = str;
        }

        public void run() {
            VideoCommunication.super.webviewGoBack(this.a, this.f6212b);
        }
    }

    public class u1 implements Runnable {
        final /* synthetic */ Object a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f6213b;

        public u1(Object obj, String str) {
            this.a = obj;
            this.f6213b = str;
        }

        public void run() {
            VideoCommunication.super.getAllCache(this.a, this.f6213b);
        }
    }

    public class v implements Runnable {
        final /* synthetic */ Object a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f6214b;

        public v(Object obj, String str) {
            this.a = obj;
            this.f6214b = str;
        }

        public void run() {
            VideoCommunication.super.click(this.a, this.f6214b);
        }
    }

    public class v0 implements Runnable {
        final /* synthetic */ Object a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f6215b;

        public v0(Object obj, String str) {
            this.a = obj;
            this.f6215b = str;
        }

        public void run() {
            VideoCommunication.super.webviewGoForward(this.a, this.f6215b);
        }
    }

    public class v1 implements Runnable {
        final /* synthetic */ Object a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f6216b;

        public v1(Object obj, String str) {
            this.a = obj;
            this.f6216b = str;
        }

        public void run() {
            VideoCommunication.super.clearAllCache(this.a, this.f6216b);
        }
    }

    public class w implements Runnable {
        final /* synthetic */ Object a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f6217b;

        public w(Object obj, String str) {
            this.a = obj;
            this.f6217b = str;
        }

        public void run() {
            VideoCommunication.super.createPlayerView(this.a, this.f6217b);
        }
    }

    public class w0 implements Runnable {
        final /* synthetic */ Object a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f6218b;

        public w0(Object obj, String str) {
            this.a = obj;
            this.f6218b = str;
        }

        public void run() {
            VideoCommunication.super.playerPlay(this.a, this.f6218b);
        }
    }

    public class w1 implements Runnable {
        final /* synthetic */ Object a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f6219b;

        public w1(Object obj, String str) {
            this.a = obj;
            this.f6219b = str;
        }

        public void run() {
            VideoCommunication.super.getCutout(this.a, this.f6219b);
        }
    }

    public class x implements Runnable {
        final /* synthetic */ Object a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f6220b;

        public x(Object obj, String str) {
            this.a = obj;
            this.f6220b = str;
        }

        public void run() {
            VideoCommunication.super.createSubPlayTemplateView(this.a, this.f6220b);
        }
    }

    public class x0 implements Runnable {
        final /* synthetic */ Object a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f6221b;

        public x0(Object obj, String str) {
            this.a = obj;
            this.f6221b = str;
        }

        public void run() {
            VideoCommunication.super.playerPause(this.a, this.f6221b);
        }
    }

    public class x1 implements Runnable {
        final /* synthetic */ Object a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f6222b;

        public x1(Object obj, String str) {
            this.a = obj;
            this.f6222b = str;
        }

        public void run() {
            VideoCommunication.super.getAppSetting(this.a, this.f6222b);
        }
    }

    public class y implements Runnable {
        final /* synthetic */ Object a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f6223b;

        public y(Object obj, String str) {
            this.a = obj;
            this.f6223b = str;
        }

        public void run() {
            VideoCommunication.super.destroyComponent(this.a, this.f6223b);
        }
    }

    public class y0 implements Runnable {
        final /* synthetic */ Object a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f6224b;

        public y0(Object obj, String str) {
            this.a = obj;
            this.f6224b = str;
        }

        public void run() {
            VideoCommunication.super.playerResume(this.a, this.f6224b);
        }
    }

    public class y1 implements Runnable {
        final /* synthetic */ Object a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f6225b;

        public y1(Object obj, String str) {
            this.a = obj;
            this.f6225b = str;
        }

        public void run() {
            VideoCommunication.super.videoOperate(this.a, this.f6225b);
        }
    }

    public class z implements Runnable {
        final /* synthetic */ Object a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f6226b;

        public z(Object obj, String str) {
            this.a = obj;
            this.f6226b = str;
        }

        public void run() {
            VideoCommunication.super.getComponentOptions(this.a, this.f6226b);
        }
    }

    public class z0 implements Runnable {
        final /* synthetic */ Object a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f6227b;

        public z0(Object obj, String str) {
            this.a = obj;
            this.f6227b = str;
        }

        public void run() {
            VideoCommunication.super.playerStop(this.a, this.f6227b);
        }
    }

    public class z1 implements Runnable {
        final /* synthetic */ Object a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f6228b;

        public z1(Object obj, String str) {
            this.a = obj;
            this.f6228b = str;
        }

        public void run() {
            VideoCommunication.super.getRewardSetting(this.a, this.f6228b);
        }
    }

    public void appendSubView(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.t0.h()) {
            super.appendSubView(obj, str);
        } else {
            this.i.post(new c0(obj, str));
        }
    }

    public void appendViewTo(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.t0.h()) {
            super.appendViewTo(obj, str);
        } else {
            this.i.post(new d0(obj, str));
        }
    }

    public void bringViewToFront(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.t0.h()) {
            super.bringViewToFront(obj, str);
        } else {
            this.i.post(new h0(obj, str));
        }
    }

    public void broadcast(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.t0.h()) {
            super.broadcast(obj, str);
        } else {
            this.i.post(new j1(obj, str));
        }
    }

    public void clearAllCache(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.t0.h()) {
            super.clearAllCache(obj, str);
        } else {
            this.i.post(new v1(obj, str));
        }
    }

    public void click(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.t0.h()) {
            super.click(obj, str);
        } else {
            this.i.post(new v(obj, str));
        }
    }

    public void closeAd(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.t0.h()) {
            super.closeAd(obj, str);
        } else {
            this.i.post(new i1(obj, str));
        }
    }

    public void closeVideoOperte(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.t0.h()) {
            super.closeVideoOperte(obj, str);
        } else {
            this.i.post(new d2(obj, str));
        }
    }

    public void closeWeb(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.t0.h()) {
            super.closeWeb(obj, str);
            return;
        }
        this.i.post(new n(obj, str));
        com.mbridge.msdk.foundation.tools.o0.b("JS-Video-Brigde", "type" + str);
    }

    public void createNativeEC(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.t0.h()) {
            super.createNativeEC(obj, str);
        } else {
            this.i.post(new r1(obj, str));
        }
    }

    public void createPlayerView(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.t0.h()) {
            super.createPlayerView(obj, str);
        } else {
            this.i.post(new w(obj, str));
        }
    }

    public void createSubPlayTemplateView(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.t0.h()) {
            super.createSubPlayTemplateView(obj, str);
        } else {
            this.i.post(new x(obj, str));
        }
    }

    public void createView(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.t0.h()) {
            super.createView(obj, str);
        } else {
            this.i.post(new u(obj, str));
        }
    }

    public void createWebview(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.t0.h()) {
            super.createWebview(obj, str);
        } else {
            this.i.post(new t(obj, str));
        }
    }

    public void destroyComponent(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.t0.h()) {
            super.destroyComponent(obj, str);
        } else {
            this.i.post(new y(obj, str));
        }
    }

    public void getAllCache(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.t0.h()) {
            super.getAllCache(obj, str);
        } else {
            this.i.post(new u1(obj, str));
        }
    }

    public void getAppSetting(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.t0.h()) {
            super.getAppSetting(obj, str);
        } else {
            this.i.post(new x1(obj, str));
        }
    }

    public void getComponentOptions(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.t0.h()) {
            super.getComponentOptions(obj, str);
        } else {
            this.i.post(new z(obj, str));
        }
    }

    public void getCurrentProgress(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.t0.h()) {
            super.getCurrentProgress(obj, str);
        } else {
            this.i.post(new b(obj, str));
        }
    }

    public void getCutout(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.t0.h()) {
            super.getCutout(obj, str);
        } else {
            this.i.post(new w1(obj, str));
        }
    }

    public void getEncryptPrice(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.t0.h()) {
            super.getEncryptPrice(obj, str);
        } else {
            this.i.post(new c2(obj, str));
        }
    }

    public void getFileInfo(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.t0.h()) {
            super.getFileInfo(obj, str);
        } else {
            this.i.post(new p(obj, str));
        }
    }

    public void getRewardSetting(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.t0.h()) {
            super.getRewardSetting(obj, str);
        } else {
            this.i.post(new z1(obj, str));
        }
    }

    public void getRewardUnitSetting(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.t0.h()) {
            super.getRewardUnitSetting(obj, str);
        } else {
            this.i.post(new a2(obj, str));
        }
    }

    public void getSDKInfo(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.t0.h()) {
            super.getSDKInfo(obj, str);
        } else {
            this.i.post(new o(obj, str));
        }
    }

    public void getUnitSetting(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.t0.h()) {
            super.getUnitSetting(obj, str);
        } else {
            this.i.post(new b2(obj, str));
        }
    }

    public void handleNativeObject(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.t0.h()) {
            super.handleNativeObject(obj, str);
        } else {
            this.i.post(new p1(obj, str));
        }
    }

    public void handlerH5Exception(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.t0.h()) {
            super.handlerH5Exception(obj, str);
        } else {
            this.i.post(new g(obj, str));
        }
    }

    public void hideView(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.t0.h()) {
            super.hideView(obj, str);
        } else {
            this.i.post(new i0(obj, str));
        }
    }

    public void increaseOfferFrequence(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.t0.h()) {
            super.increaseOfferFrequence(obj, str);
        } else {
            this.i.post(new o1(obj, str));
        }
    }

    public void init(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.t0.h()) {
            super.init(obj, str);
        } else {
            this.i.post(new k(obj, str));
        }
    }

    public void insertViewAbove(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.t0.h()) {
            super.insertViewAbove(obj, str);
        } else {
            this.i.post(new n0(obj, str));
        }
    }

    public void insertViewBelow(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.t0.h()) {
            super.insertViewBelow(obj, str);
        } else {
            this.i.post(new o0(obj, str));
        }
    }

    public void isSystemResume(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.t0.h()) {
            super.isSystemResume(obj, str);
        } else {
            this.i.post(new h(obj, str));
        }
    }

    public void ivRewardAdsWithoutVideo(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.t0.h()) {
            super.ivRewardAdsWithoutVideo(obj, str);
        } else {
            this.i.post(new k1(obj, str));
        }
    }

    public void loadads(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.t0.h()) {
            super.loadads(obj, str);
        } else {
            this.i.post(new q(obj, str));
        }
    }

    public void loadingResourceStatus(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.t0.h()) {
            super.loadingResourceStatus(obj, str);
        } else {
            this.i.post(new q1(obj, str));
        }
    }

    public void notifyCloseBtn(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.t0.h()) {
            super.notifyCloseBtn(obj, str);
        } else {
            this.i.post(new e(obj, str));
        }
    }

    public void onlyAppendSubView(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.t0.h()) {
            super.onlyAppendSubView(obj, str);
        } else {
            this.i.post(new e0(obj, str));
        }
    }

    public void onlyAppendViewTo(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.t0.h()) {
            super.onlyAppendViewTo(obj, str);
        } else {
            this.i.post(new f0(obj, str));
        }
    }

    public void onlyInsertViewAbove(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.t0.h()) {
            super.onlyInsertViewAbove(obj, str);
        } else {
            this.i.post(new p0(obj, str));
        }
    }

    public void onlyInsertViewBelow(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.t0.h()) {
            super.onlyInsertViewBelow(obj, str);
        } else {
            this.i.post(new q0(obj, str));
        }
    }

    public void openURL(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.t0.h()) {
            super.openURL(obj, str);
        } else {
            this.i.post(new l(obj, str));
        }
    }

    public void playVideoFinishOperate(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.t0.h()) {
            super.playVideoFinishOperate(obj, str);
        } else {
            this.i.post(new j(obj, str));
        }
    }

    public void playerGetMuteState(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.t0.h()) {
            super.playerGetMuteState(obj, str);
        } else {
            this.i.post(new e1(obj, str));
        }
    }

    public void playerMute(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.t0.h()) {
            super.playerMute(obj, str);
        } else {
            this.i.post(new b1(obj, str));
        }
    }

    public void playerPause(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.t0.h()) {
            super.playerPause(obj, str);
        } else {
            this.i.post(new x0(obj, str));
        }
    }

    public void playerPlay(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.t0.h()) {
            super.playerPlay(obj, str);
        } else {
            this.i.post(new w0(obj, str));
        }
    }

    public void playerResume(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.t0.h()) {
            super.playerResume(obj, str);
        } else {
            this.i.post(new y0(obj, str));
        }
    }

    public void playerSetRenderType(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.t0.h()) {
            super.playerSetRenderType(obj, str);
        } else {
            this.i.post(new g1(obj, str));
        }
    }

    public void playerSetSource(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.t0.h()) {
            super.playerSetSource(obj, str);
        } else {
            this.i.post(new f1(obj, str));
        }
    }

    public void playerStop(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.t0.h()) {
            super.playerStop(obj, str);
        } else {
            this.i.post(new z0(obj, str));
        }
    }

    public void playerUnmute(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.t0.h()) {
            super.playerUnmute(obj, str);
        } else {
            this.i.post(new d1(obj, str));
        }
    }

    public void playerUpdateFrame(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.t0.h()) {
            super.playerUpdateFrame(obj, str);
        } else {
            this.i.post(new a1(obj, str));
        }
    }

    public void preloadSubPlayTemplateView(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.t0.h()) {
            super.preloadSubPlayTemplateView(obj, str);
        } else {
            this.i.post(new h1(obj, str));
        }
    }

    public void progressBarOperate(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.t0.h()) {
            super.progressBarOperate(obj, str);
        } else {
            this.i.post(new a(obj, str));
        }
    }

    public void progressOperate(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.t0.h()) {
            super.progressOperate(obj, str);
        } else {
            this.i.post(new e2(obj, str));
        }
    }

    public void reactDeveloper(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.t0.h()) {
            super.reactDeveloper(obj, str);
        } else {
            this.i.post(new r(obj, str));
        }
    }

    public void readyStatus(Object obj, String str) {
        com.mbridge.msdk.foundation.tools.o0.c("JS-Video-Brigde", "VIDEOBridge readyStatus");
        if (com.mbridge.msdk.foundation.tools.t0.h()) {
            super.readyStatus(obj, str);
        } else {
            this.i.post(new i(obj, str));
        }
    }

    public void removeCacheItem(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.t0.h()) {
            super.removeCacheItem(obj, str);
        } else {
            this.i.post(new t1(obj, str));
        }
    }

    public void removeFromSuperView(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.t0.h()) {
            super.removeFromSuperView(obj, str);
        } else {
            this.i.post(new b0(obj, str));
        }
    }

    public void reportUrls(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.t0.h()) {
            super.reportUrls(obj, str);
        } else {
            this.i.post(new s(obj, str));
        }
    }

    public void setCacheItem(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.t0.h()) {
            super.setCacheItem(obj, str);
        } else {
            this.i.post(new s1(obj, str));
        }
    }

    public void setScaleFitXY(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.t0.h()) {
            super.setScaleFitXY(obj, str);
        } else {
            this.i.post(new d(obj, str));
        }
    }

    public void setSubPlayTemplateInfo(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.t0.h()) {
            super.setSubPlayTemplateInfo(obj, str);
        } else {
            this.i.post(new l1(obj, str));
        }
    }

    public void setViewAlpha(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.t0.h()) {
            super.setViewAlpha(obj, str);
        } else {
            this.i.post(new l0(obj, str));
        }
    }

    public void setViewBgColor(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.t0.h()) {
            super.setViewBgColor(obj, str);
        } else {
            this.i.post(new k0(obj, str));
        }
    }

    public void setViewRect(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.t0.h()) {
            super.setViewRect(obj, str);
        } else {
            this.i.post(new a0(obj, str));
        }
    }

    public void setViewScale(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.t0.h()) {
            super.setViewScale(obj, str);
        } else {
            this.i.post(new m0(obj, str));
        }
    }

    public void showAlertView(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.t0.h()) {
            super.showAlertView(obj, str);
        } else {
            this.i.post(new m(obj, str));
        }
    }

    public void showVideoClickView(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.t0.h()) {
            super.showVideoClickView(obj, str);
        } else {
            this.i.post(new c(obj, str));
        }
    }

    public void showVideoLocation(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.t0.h()) {
            super.showVideoLocation(obj, str);
        } else {
            this.i.post(new c1(obj, str));
        }
    }

    public void showView(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.t0.h()) {
            super.showView(obj, str);
        } else {
            this.i.post(new j0(obj, str));
        }
    }

    public void soundOperate(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.t0.h()) {
            super.soundOperate(obj, str);
        } else {
            this.i.post(new n1(obj, str));
        }
    }

    public void statistics(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.t0.h()) {
            super.statistics(obj, str);
        } else {
            this.i.post(new g0(obj, str));
        }
    }

    public void toggleCloseBtn(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.t0.h()) {
            super.toggleCloseBtn(obj, str);
        } else {
            this.i.post(new f(obj, str));
        }
    }

    public void triggerCloseBtn(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.t0.h()) {
            super.triggerCloseBtn(obj, str);
        } else {
            this.i.post(new r0(obj, str));
        }
    }

    public void videoOperate(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.t0.h()) {
            super.videoOperate(obj, str);
        } else {
            this.i.post(new y1(obj, str));
        }
    }

    public void webviewFireEvent(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.t0.h()) {
            super.webviewFireEvent(obj, str);
        } else {
            this.i.post(new m1(obj, str));
        }
    }

    public void webviewGoBack(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.t0.h()) {
            super.webviewGoBack(obj, str);
        } else {
            this.i.post(new u0(obj, str));
        }
    }

    public void webviewGoForward(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.t0.h()) {
            super.webviewGoForward(obj, str);
        } else {
            this.i.post(new v0(obj, str));
        }
    }

    public void webviewLoad(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.t0.h()) {
            super.webviewLoad(obj, str);
        } else {
            this.i.post(new s0(obj, str));
        }
    }

    public void webviewReload(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.t0.h()) {
            super.webviewReload(obj, str);
        } else {
            this.i.post(new t0(obj, str));
        }
    }
}
