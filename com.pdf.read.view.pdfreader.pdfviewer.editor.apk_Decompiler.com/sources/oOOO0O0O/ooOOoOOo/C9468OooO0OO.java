package oOOO0O0O.oOOOOooO;

import oOOO0O0O.o00oO000.C2954HISPj7KHQ7;
import oOOO0O0O.oOOOOoo.C9336OooOOo0;
import oOOO0O0O.oOOOo00.C5664OooO;
import oOOO0O0O.oOOOo00.C5669OooO0o;
import oOOO0O0O.oOOOo00.C5671OooO0oO;
import oOOO0O0O.oOOOo00.C5672OooO0oo;
import oOOO0O0O.oOOOo00.C5673OooOO0;
import oOOO0O0O.oOOOo00.C5674OooOO0O;
import oOOO0O0O.oOOOo00.C5675OooOO0o;
import oOOO0O0O.oOOOo00.C5676OooOOO;
import oOOO0O0O.oOOOo00.C5677OooOOO0;
import zendesk.support.HISPj7KHQ7;
import zendesk.support.requestlist.RequestListActivity;
import zendesk.support.requestlist.Wja3o2vx62;

/* renamed from: oOOO0O0O.oOOOOooO.OooO0OO  reason: case insensitive filesystem */
public final class C9468OooO0OO {
    public final /* synthetic */ HISPj7KHQ7 HISPj7KHQ7;
    private C2954HISPj7KHQ7 modelProvider;
    private C2954HISPj7KHQ7 presenterProvider;
    private C2954HISPj7KHQ7 refreshHandlerProvider;
    private C2954HISPj7KHQ7 repositoryProvider;
    private C2954HISPj7KHQ7 viewProvider;

    public C9468OooO0OO(HISPj7KHQ7 hISPj7KHQ7, C5671OooO0oO oooO0oO) {
        this.HISPj7KHQ7 = hISPj7KHQ7;
        this.viewProvider = oOOO0O0O.Wja3o2vx62.HISPj7KHQ7.HISPj7KHQ7(new C5675OooOO0o(oooO0oO, hISPj7KHQ7.providesPicassoProvider));
        C2954HISPj7KHQ7 HISPj7KHQ72 = oOOO0O0O.Wja3o2vx62.HISPj7KHQ7.HISPj7KHQ7(new C5674OooOO0O(hISPj7KHQ7.requestInfoDataSourceProvider, hISPj7KHQ7.supportUiStorageProvider, hISPj7KHQ7.providesRequestProvider, hISPj7KHQ7.mainThreadExecutorProvider, hISPj7KHQ7.getExecutorServiceProvider));
        this.repositoryProvider = HISPj7KHQ72;
        C2954HISPj7KHQ7 HISPj7KHQ73 = oOOO0O0O.Wja3o2vx62.HISPj7KHQ7.HISPj7KHQ7(new C5672OooO0oo(HISPj7KHQ72, hISPj7KHQ7.getMemoryCacheProvider, hISPj7KHQ7.providesBlipsProvider, hISPj7KHQ7.providesSettingsProvider));
        this.modelProvider = HISPj7KHQ73;
        C2954HISPj7KHQ7 HISPj7KHQ74 = oOOO0O0O.Wja3o2vx62.HISPj7KHQ7.HISPj7KHQ7(new C5664OooO(this.viewProvider, HISPj7KHQ73));
        this.presenterProvider = HISPj7KHQ74;
        this.refreshHandlerProvider = oOOO0O0O.Wja3o2vx62.HISPj7KHQ7.HISPj7KHQ7(new C5673OooOO0(HISPj7KHQ74));
    }

    public final void HISPj7KHQ7(RequestListActivity requestListActivity) {
        requestListActivity.o0000o0O = (C5677OooOOO0) this.presenterProvider.get();
        requestListActivity.o0000o = (Wja3o2vx62) this.viewProvider.get();
        C5669OooO0o oooO0o = (C5669OooO0o) this.modelProvider.get();
        requestListActivity.o0000o0 = C9336OooOOo0.HISPj7KHQ7(this.HISPj7KHQ7.coreModule);
        requestListActivity.o0000o0o = (C5676OooOOO) this.refreshHandlerProvider.get();
    }
}
