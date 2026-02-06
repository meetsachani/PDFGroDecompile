package zendesk.support;

import java.util.List;
import oOOO0O0O.o00oO000.C2954HISPj7KHQ7;
import oOOO0O0O.oOOOOoo.C9321OooO0O0;
import oOOO0O0O.oOOOOoo.C9334OooOOOo;
import oOOO0O0O.oOOOOoo.C9335OooOOo;
import oOOO0O0O.oOOOOoo.C9336OooOOo0;
import oOOO0O0O.oOOOOoo.C9337OooOOoo;
import oOOO0O0O.oOOOOoo.C9340OooOo00;
import oOOO0O0O.oOOOOoo.C9341OooOo0O;
import oOOO0O0O.oOOOOoo.C9342OooOo0o;
import oOOO0O0O.oOOOOoo.C9344OooOoO0;
import oOOO0O0O.oOOOOoo.C9360Oooo0oo;
import oOOO0O0O.oOOOOooO.C9473OooO0oo;
import oOOO0O0O.oOOOOooO.C9507OoooOoo;
import oOOO0O0O.oOOOOooO.C9508Ooooo00;
import oOOO0O0O.oOOOOooO.C9509Ooooo0o;
import oOOO0O0O.oOOOOooO.C9510OooooO0;
import oOOO0O0O.oOOOOooO.C9511OooooOO;
import oOOO0O0O.oOOOOooO.C9512OooooOo;
import oOOO0O0O.oOOOOooO.C9514Oooooo0;
import oOOO0O0O.oOOOOooO.C9515OoooooO;
import oOOO0O0O.oOOOOooO.C9516Ooooooo;
import oOOO0O0O.oOOOOooO.C9535o00o0O;
import oOOO0O0O.oOOOOooO.C9536o00oO0o;
import oOOO0O0O.oOOOOooO.C9537o00ooo;
import oOOO0O0O.oOOOOooO.C9539o0ooOoO;
import oOOO0O0O.oOOOOooO.C9540ooOO;
import oOOO0O0O.oOOOOooO.o00000O;
import oOOO0O0O.oOOOOooO.o00O0O;
import oOOO0O0O.oOOOOooO.o00Oo0;
import oOOO0O0O.oOOOOooO.o00Ooo;
import oOOO0O0O.oOOOOooO.o00oO0O;
import oOOO0O0O.oOOOOooO.o0OoOo0;
import oOOO0O0O.oOOOOooO.oo000o;
import okhttp3.OkHttpClient;
import zendesk.support.guide.HelpCenterActivity;
import zendesk.support.guide.ViewArticleActivity;

public final class HISPj7KHQ7 implements C9514Oooooo0 {
    private C2954HISPj7KHQ7 actionHandlerRegistryProvider;
    /* access modifiers changed from: private */
    public final C9334OooOOOo coreModule;
    private C2954HISPj7KHQ7 getApplicationConfigurationProvider;
    private C2954HISPj7KHQ7 getApplicationContextProvider;
    private C2954HISPj7KHQ7 getAuthenticationProvider;
    /* access modifiers changed from: private */
    public C2954HISPj7KHQ7 getExecutorServiceProvider;
    /* access modifiers changed from: private */
    public C2954HISPj7KHQ7 getMemoryCacheProvider;
    private C2954HISPj7KHQ7 getSessionStorageProvider;
    /* access modifiers changed from: private */
    public C2954HISPj7KHQ7 mainThreadExecutorProvider;
    private C2954HISPj7KHQ7 providesActionHandlersProvider;
    /* access modifiers changed from: private */
    public C2954HISPj7KHQ7 providesBlipsProvider;
    private C2954HISPj7KHQ7 providesDeepLinkHelperProvider;
    private C2954HISPj7KHQ7 providesDeepLinkParserProvider;
    private C2954HISPj7KHQ7 providesOkHttpClientProvider;
    private C2954HISPj7KHQ7 providesParserModuleProvider;
    /* access modifiers changed from: private */
    public C2954HISPj7KHQ7 providesPicassoProvider;
    private C2954HISPj7KHQ7 providesProvider;
    private C2954HISPj7KHQ7 providesRequestDiskLruCacheProvider;
    /* access modifiers changed from: private */
    public C2954HISPj7KHQ7 providesRequestProvider;
    /* access modifiers changed from: private */
    public C2954HISPj7KHQ7 providesSettingsProvider;
    private C2954HISPj7KHQ7 providesUploadProvider;
    private C2954HISPj7KHQ7 providesZendeskUrlProvider;
    /* access modifiers changed from: private */
    public C2954HISPj7KHQ7 requestInfoDataSourceProvider;
    private final C9507OoooOoo supportModule;
    /* access modifiers changed from: private */
    public C2954HISPj7KHQ7 supportUiStorageProvider;

    public HISPj7KHQ7(C9334OooOOOo oooOOOo, C9507OoooOoo ooooOoo, C9515OoooooO ooooooO) {
        this.supportModule = ooooOoo;
        this.coreModule = oooOOOo;
        this.actionHandlerRegistryProvider = new C9336OooOOo0(oooOOOo);
        C9335OooOOo oooOOo = new C9335OooOOo(oooOOOo);
        this.getApplicationConfigurationProvider = oooOOo;
        this.providesZendeskUrlProvider = oOOO0O0O.Wja3o2vx62.HISPj7KHQ7.HISPj7KHQ7(new oo000o(ooooooO, oooOOo));
        C2954HISPj7KHQ7 HISPj7KHQ7 = oOOO0O0O.Wja3o2vx62.HISPj7KHQ7.HISPj7KHQ7(new o00Ooo(ooooooO));
        this.providesParserModuleProvider = HISPj7KHQ7;
        C2954HISPj7KHQ7 HISPj7KHQ72 = oOOO0O0O.Wja3o2vx62.HISPj7KHQ7.HISPj7KHQ7(new o00O0O(ooooooO, this.providesZendeskUrlProvider, HISPj7KHQ7));
        this.providesDeepLinkParserProvider = HISPj7KHQ72;
        this.providesDeepLinkHelperProvider = oOOO0O0O.Wja3o2vx62.HISPj7KHQ7.HISPj7KHQ7(new C9540ooOO(ooooooO, this.actionHandlerRegistryProvider, HISPj7KHQ72));
        this.providesActionHandlersProvider = oOOO0O0O.Wja3o2vx62.HISPj7KHQ7.HISPj7KHQ7(new o0OoOo0(ooooooO));
        this.providesRequestProvider = new C9510OooooO0(ooooOoo);
        this.providesSettingsProvider = new C9511OooooOO(ooooOoo);
        this.providesUploadProvider = new C9512OooooOo(ooooOoo);
        this.getApplicationContextProvider = new C9337OooOOoo(oooOOOo);
        C9344OooOoO0 oooOoO0 = new C9344OooOoO0(oooOOOo);
        this.getSessionStorageProvider = oooOoO0;
        this.providesRequestDiskLruCacheProvider = oOOO0O0O.Wja3o2vx62.HISPj7KHQ7.HISPj7KHQ7(new C9537o00ooo(ooooooO, oooOoO0));
        C2954HISPj7KHQ7 HISPj7KHQ73 = oOOO0O0O.Wja3o2vx62.HISPj7KHQ7.HISPj7KHQ7(new o00Oo0(ooooooO));
        this.providesProvider = HISPj7KHQ73;
        this.supportUiStorageProvider = oOOO0O0O.Wja3o2vx62.HISPj7KHQ7.HISPj7KHQ7(new o00oO0O(ooooooO, this.providesRequestDiskLruCacheProvider, HISPj7KHQ73));
        this.getExecutorServiceProvider = new C9341OooOo0O(oooOOOo);
        C2954HISPj7KHQ7 HISPj7KHQ74 = oOOO0O0O.Wja3o2vx62.HISPj7KHQ7.HISPj7KHQ7(new C9516Ooooooo(ooooooO));
        this.mainThreadExecutorProvider = HISPj7KHQ74;
        this.getAuthenticationProvider = new C9340OooOo00(oooOOOo);
        this.providesBlipsProvider = new C9508Ooooo00(ooooOoo);
        C9509Ooooo0o ooooo0o = new C9509Ooooo0o(ooooOoo);
        this.providesOkHttpClientProvider = ooooo0o;
        C2954HISPj7KHQ7 hISPj7KHQ7 = this.supportUiStorageProvider;
        C2954HISPj7KHQ7 hISPj7KHQ72 = this.getExecutorServiceProvider;
        this.requestInfoDataSourceProvider = new C9536o00oO0o(ooooooO, hISPj7KHQ7, HISPj7KHQ74, hISPj7KHQ72);
        this.providesPicassoProvider = oOOO0O0O.Wja3o2vx62.HISPj7KHQ7.HISPj7KHQ7(new C9535o00o0O(ooooooO, this.getApplicationContextProvider, ooooo0o, hISPj7KHQ72));
        this.getMemoryCacheProvider = new C9342OooOo0o(oooOOOo);
    }

    public final void OooO0O0(SdkDependencyProvider sdkDependencyProvider) {
        sdkDependencyProvider.registry = C9336OooOOo0.HISPj7KHQ7(this.coreModule);
        sdkDependencyProvider.actionHandlers = (List) this.providesActionHandlersProvider.get();
    }

    public final void OooO0OO(HelpCenterActivity helpCenterActivity) {
        oOOO0O0O.o00O00O.HISPj7KHQ7.OooO0Oo(this.supportModule.DxDJysLV5r());
        helpCenterActivity.getClass();
        oOOO0O0O.o00O00O.HISPj7KHQ7.OooO0Oo(this.supportModule.cWbN6pumKk());
        C9360Oooo0oo SJowARcXwM = this.coreModule.SJowARcXwM();
        oOOO0O0O.o00O00O.HISPj7KHQ7.OooO0Oo(SJowARcXwM);
        helpCenterActivity.o0000o0 = SJowARcXwM;
        C9336OooOOo0.HISPj7KHQ7(this.coreModule);
        helpCenterActivity.getClass();
    }

    public final void OooO0Oo(ViewArticleActivity viewArticleActivity) {
        OkHttpClient BsUTWEAMAI = this.supportModule.BsUTWEAMAI();
        oOOO0O0O.o00O00O.HISPj7KHQ7.OooO0Oo(BsUTWEAMAI);
        viewArticleActivity.o0000oO0 = BsUTWEAMAI;
        C9321OooO0O0 Wja3o2vx62 = this.coreModule.Wja3o2vx62();
        oOOO0O0O.o00O00O.HISPj7KHQ7.OooO0Oo(Wja3o2vx62);
        viewArticleActivity.o0000o0 = Wja3o2vx62;
        C9473OooO0oo DxDJysLV5r = this.supportModule.DxDJysLV5r();
        oOOO0O0O.o00O00O.HISPj7KHQ7.OooO0Oo(DxDJysLV5r);
        viewArticleActivity.o0000o0o = DxDJysLV5r;
        oOOO0O0O.o00O00O.HISPj7KHQ7.OooO0Oo(this.supportModule.Wja3o2vx62());
        viewArticleActivity.o0000o0O = (o00000O) this.providesDeepLinkHelperProvider.get();
        C9360Oooo0oo SJowARcXwM = this.coreModule.SJowARcXwM();
        oOOO0O0O.o00O00O.HISPj7KHQ7.OooO0Oo(SJowARcXwM);
        viewArticleActivity.o0000o = SJowARcXwM;
        C9539o0ooOoO cWbN6pumKk = this.supportModule.cWbN6pumKk();
        oOOO0O0O.o00O00O.HISPj7KHQ7.OooO0Oo(cWbN6pumKk);
        viewArticleActivity.o0000oOO = cWbN6pumKk;
        C9336OooOOo0.HISPj7KHQ7(this.coreModule);
        viewArticleActivity.getClass();
    }
}
