package com.mbridge.msdk.splash.manager;

import android.content.Context;
import android.view.View;
import com.mbridge.msdk.dycreator.listener.DyCountDownListener;
import com.mbridge.msdk.dycreator.wrapper.DyAdType;
import com.mbridge.msdk.dycreator.wrapper.DyOption;
import com.mbridge.msdk.dycreator.wrapper.DynamicViewBackListener;
import com.mbridge.msdk.dycreator.wrapper.DynamicViewCreator;
import com.mbridge.msdk.foundation.tools.t0;
import com.mbridge.msdk.setting.h;
import com.mbridge.msdk.splash.view.MBSplashView;
import java.util.List;

class c extends a {

    public class a implements DyCountDownListener {
        final /* synthetic */ DyOption a;

        public a(DyOption dyOption) {
            this.a = dyOption;
        }

        public void getCountDownValue(int i) {
            this.a.setDyCountDownListener(i);
        }
    }

    public class b implements DynamicViewBackListener {
        final /* synthetic */ com.mbridge.msdk.splash.inter.a a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ MBSplashView f5861b;
        final /* synthetic */ com.mbridge.msdk.splash.common.c c;
        final /* synthetic */ DyOption d;

        public b(com.mbridge.msdk.splash.inter.a aVar, MBSplashView mBSplashView, com.mbridge.msdk.splash.common.c cVar, DyOption dyOption) {
            this.a = aVar;
            this.f5861b = mBSplashView;
            this.c = cVar;
            this.d = dyOption;
        }

        /* JADX WARNING: Code restructure failed: missing block: B:2:0x0005, code lost:
            r0 = r0.getSplashSignalCommunicationImpl();
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void viewClicked(com.mbridge.msdk.dycreator.binding.response.base.BaseRespData r5) {
            /*
                r4 = this;
                com.mbridge.msdk.splash.view.MBSplashView r0 = r4.f5861b
                r1 = 0
                if (r0 == 0) goto L_0x0010
                com.mbridge.msdk.splash.signal.b r0 = r0.getSplashSignalCommunicationImpl()
                if (r0 == 0) goto L_0x0010
                com.mbridge.msdk.splash.middle.a r0 = r0.a()
                goto L_0x0011
            L_0x0010:
                r0 = r1
            L_0x0011:
                com.mbridge.msdk.dycreator.wrapper.DyOption r2 = r4.d
                if (r2 == 0) goto L_0x001a
                com.mbridge.msdk.foundation.entity.CampaignEx r2 = r2.getCampaignEx()
                goto L_0x001b
            L_0x001a:
                r2 = r1
            L_0x001b:
                boolean r3 = r5 instanceof com.mbridge.msdk.dycreator.binding.response.SplashResData
                if (r3 == 0) goto L_0x0026
                r1 = r5
                com.mbridge.msdk.dycreator.binding.response.SplashResData r1 = (com.mbridge.msdk.dycreator.binding.response.SplashResData) r1
                com.mbridge.msdk.dycreator.listener.action.EAction r1 = r1.geteAction()
            L_0x0026:
                if (r1 == 0) goto L_0x008e
                int[] r3 = com.mbridge.msdk.splash.manager.c.C0228c.a
                int r1 = r1.ordinal()
                r1 = r3[r1]
                r3 = 1
                if (r1 == r3) goto L_0x0071
                r3 = 2
                if (r1 == r3) goto L_0x006b
                r3 = 3
                if (r1 == r3) goto L_0x0055
                r3 = 4
                if (r1 == r3) goto L_0x003d
                goto L_0x008e
            L_0x003d:
                if (r5 == 0) goto L_0x008e
                boolean r1 = r5 instanceof com.mbridge.msdk.dycreator.binding.response.SplashResData
                if (r1 == 0) goto L_0x008e
                com.mbridge.msdk.dycreator.binding.response.SplashResData r5 = (com.mbridge.msdk.dycreator.binding.response.SplashResData) r5
                com.mbridge.msdk.dycreator.viewdata.base.a r1 = r5.getBaseViewData()
                if (r1 == 0) goto L_0x008e
                com.mbridge.msdk.dycreator.viewdata.base.a r5 = r5.getBaseViewData()
                com.mbridge.msdk.splash.manager.c r1 = com.mbridge.msdk.splash.manager.c.this
                r1.a((com.mbridge.msdk.splash.middle.a) r0, (com.mbridge.msdk.foundation.entity.CampaignEx) r2, (com.mbridge.msdk.dycreator.viewdata.base.a) r5)
                goto L_0x008e
            L_0x0055:
                com.mbridge.msdk.dycreator.wrapper.DyOption r5 = r4.d
                if (r5 == 0) goto L_0x008e
                com.mbridge.msdk.foundation.controller.c r5 = com.mbridge.msdk.foundation.controller.c.m()
                android.content.Context r5 = r5.d()
                com.mbridge.msdk.dycreator.wrapper.DyOption r0 = r4.d
                java.lang.String r0 = r0.getAdChoiceLink()
                com.mbridge.msdk.click.c.e(r5, r0)
                goto L_0x008e
            L_0x006b:
                if (r0 == 0) goto L_0x008e
                r0.close()
                goto L_0x008e
            L_0x0071:
                if (r0 == 0) goto L_0x008e
                if (r5 == 0) goto L_0x008b
                boolean r1 = r5 instanceof com.mbridge.msdk.dycreator.binding.response.SplashResData
                if (r1 == 0) goto L_0x008e
                com.mbridge.msdk.dycreator.binding.response.SplashResData r5 = (com.mbridge.msdk.dycreator.binding.response.SplashResData) r5
                com.mbridge.msdk.dycreator.viewdata.base.a r1 = r5.getBaseViewData()
                if (r1 == 0) goto L_0x008e
                com.mbridge.msdk.dycreator.viewdata.base.a r5 = r5.getBaseViewData()
                com.mbridge.msdk.splash.manager.c r1 = com.mbridge.msdk.splash.manager.c.this
                r1.a((com.mbridge.msdk.dycreator.viewdata.base.a) r5, (com.mbridge.msdk.splash.middle.a) r0, (com.mbridge.msdk.foundation.entity.CampaignEx) r2)
                goto L_0x008e
            L_0x008b:
                r0.a((com.mbridge.msdk.foundation.entity.CampaignEx) r2)
            L_0x008e:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.splash.manager.c.b.viewClicked(com.mbridge.msdk.dycreator.binding.response.base.BaseRespData):void");
        }

        public void viewCreateFail(com.mbridge.msdk.dycreator.error.a aVar) {
            MBSplashView mBSplashView = this.f5861b;
            if (mBSplashView != null) {
                Context context = mBSplashView.getContext();
                if (context == null) {
                    context = com.mbridge.msdk.foundation.controller.c.m().d();
                }
                c.this.a(context, this.f5861b, this.c, this.a);
            }
        }

        public void viewCreatedSuccess(View view) {
            com.mbridge.msdk.splash.inter.a aVar = this.a;
            if (aVar == null) {
                return;
            }
            if (view != null) {
                aVar.a(view);
            } else {
                aVar.onError("View render error.");
            }
        }
    }

    /* renamed from: com.mbridge.msdk.splash.manager.c$c  reason: collision with other inner class name */
    public static /* synthetic */ class C0228c {
        static final /* synthetic */ int[] a;

        /* JADX WARNING: Can't wrap try/catch for region: R(8:0|1|2|3|4|5|6|(3:7|8|10)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        static {
            /*
                com.mbridge.msdk.dycreator.listener.action.EAction[] r0 = com.mbridge.msdk.dycreator.listener.action.EAction.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                a = r0
                com.mbridge.msdk.dycreator.listener.action.EAction r1 = com.mbridge.msdk.dycreator.listener.action.EAction.DOWNLOAD     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.mbridge.msdk.dycreator.listener.action.EAction r1 = com.mbridge.msdk.dycreator.listener.action.EAction.CLOSE     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.mbridge.msdk.dycreator.listener.action.EAction r1 = com.mbridge.msdk.dycreator.listener.action.EAction.NOTICE     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.mbridge.msdk.dycreator.listener.action.EAction r1 = com.mbridge.msdk.dycreator.listener.action.EAction.FEEDBACK     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.splash.manager.c.C0228c.<clinit>():void");
        }
    }

    public static class d {
        /* access modifiers changed from: private */
        public static final c a = new c((a) null);
    }

    public /* synthetic */ c(a aVar) {
        this();
    }

    public static c a() {
        return d.a;
    }

    private c() {
    }

    public void a(List<String> list, MBSplashView mBSplashView, com.mbridge.msdk.splash.common.c cVar, com.mbridge.msdk.splash.inter.a aVar) {
        h.b().d(com.mbridge.msdk.foundation.controller.c.m().b());
        boolean z = false;
        DyOption.IViewOptionBuilder isApkInfoVisible = new DyOption.Builder().campaignEx(cVar.b()).fileDirs(list).dyAdType(DyAdType.SPLASH).canSkip(cVar.m()).isScreenClick(cVar.f() == 1).isClickButtonVisible(cVar.c() == 0).isShakeVisible(cVar.i() == 1).isApkInfoVisible(cVar.a() == 0);
        if (cVar.e() == 1) {
            z = true;
        }
        DyOption build = isApkInfoVisible.isLogoVisible(z).shakeStrenght(cVar.j()).shakeTime(cVar.k()).orientation(cVar.g()).countDownTime(cVar.d()).adChoiceLink(t0.a(cVar.b())).build();
        mBSplashView.setDyCountDownListener(new a(build));
        DynamicViewCreator.getInstance().createDynamicView(build, new b(aVar, mBSplashView, cVar, build));
    }
}
