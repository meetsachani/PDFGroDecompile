package oOOO0O0O.o0OOo00;

import com.google.firebase.crashlytics.internal.CrashlyticsNativeComponent;
import com.google.firebase.crashlytics.internal.model.StaticSessionData;
import com.google.firebase.inject.Deferred;
import com.google.firebase.inject.Provider;
import oOOO0O0O.o0OOOoOo.C4095OooO0o0;
import oOOO0O0O.o0OOOoOo.C4099OooOOOo;
import oOOO0O0O.o0OOo00o.C4136HISPj7KHQ7;

public final /* synthetic */ class SJowARcXwM implements C4136HISPj7KHQ7, Deferred.DeferredHandler {
    public final /* synthetic */ Object o0000OO;
    public final /* synthetic */ long o0000OO0;
    public final /* synthetic */ Object o0000OOO;
    public final /* synthetic */ Object o0000OOo;

    public /* synthetic */ SJowARcXwM(String str, String str2, long j, StaticSessionData staticSessionData) {
        this.o0000OO = str;
        this.o0000OOO = str2;
        this.o0000OO0 = j;
        this.o0000OOo = staticSessionData;
    }

    public Object execute() {
        OooO00o.Wja3o2vx62((OooO00o) this.o0000OO, (Iterable) this.o0000OOO, (C4095OooO0o0) ((C4099OooOOOo) this.o0000OOo), this.o0000OO0);
        return null;
    }

    public void handle(Provider provider) {
        ((CrashlyticsNativeComponent) provider.get()).prepareNativeSession((String) this.o0000OO, (String) this.o0000OOO, this.o0000OO0, (StaticSessionData) this.o0000OOo);
    }

    public /* synthetic */ SJowARcXwM(OooO00o oooO00o, Iterable iterable, C4095OooO0o0 oooO0o0, long j) {
        this.o0000OO = oooO00o;
        this.o0000OOO = iterable;
        this.o0000OOo = oooO0o0;
        this.o0000OO0 = j;
    }
}
