package oOOO0O0O.o0OOOoOo;

import android.content.Context;
import oOOO0O0O.o0OOOoo.C4107HISPj7KHQ7;
import oOOO0O0O.o0OOOoo.C4109eyd3OXAZgV;
import oOOO0O0O.o0OOOoo0.OooO0O0;
import oOOO0O0O.o0OOOoo0.SJowARcXwM;
import oOOO0O0O.o0OOo00.C4128OooO0Oo;
import oOOO0O0O.o0OOo000.BsUTWEAMAI;
import oOOO0O0O.o0OOo000.DxDJysLV5r;
import oOOO0O0O.o0OOo000.Wja3o2vx62;
import oOOO0O0O.o0OOo00O.OooO00o;
import oOOO0O0O.o0OOo00O.OooO0OO;
import oOOO0O0O.o0OOo00O.OooOO0;
import oOOO0O0O.o0OOo00O.OooOOO;
import oOOO0O0O.o0OOo00O.OyIbF7L6XB;
import oOOO0O0O.o0OOo00O.cWbN6pumKk;
import oOOO0O0O.o0OOo0O0.C4212BsUTWEAMAI;
import oOOO0O0O.o0OOo0O0.C4213DxDJysLV5r;
import oOOO0O0O.o0OOo0O0.C4216Wja3o2vx62;
import oOOO0O0O.o0OOo0O0.C4217eyd3OXAZgV;
import oOOO0O0O.oO0oO00.C8196HISPj7KHQ7;

/* renamed from: oOOO0O0O.o0OOOoOo.OooO0oO  reason: case insensitive filesystem */
public final class C4096OooO0oO extends C4103OooOo0 {
    private C8196HISPj7KHQ7 configProvider;
    private C8196HISPj7KHQ7 creationContextFactoryProvider;
    private C8196HISPj7KHQ7 defaultSchedulerProvider;
    private C8196HISPj7KHQ7 executorProvider = C4107HISPj7KHQ7.HISPj7KHQ7(OooOO0O.INSTANCE);
    private C8196HISPj7KHQ7 metadataBackendRegistryProvider;
    private C8196HISPj7KHQ7 packageNameProvider;
    private C8196HISPj7KHQ7 sQLiteEventStoreProvider;
    private C8196HISPj7KHQ7 schemaManagerProvider;
    private C8196HISPj7KHQ7 setApplicationContextProvider;
    private final C4096OooO0oO transportRuntimeComponentImpl = this;
    private C8196HISPj7KHQ7 transportRuntimeProvider;
    private C8196HISPj7KHQ7 uploaderProvider;
    private C8196HISPj7KHQ7 workInitializerProvider;
    private C8196HISPj7KHQ7 workSchedulerProvider;

    public C4096OooO0oO(Context context) {
        if (context != null) {
            C4109eyd3OXAZgV eyd3oxazgv = new C4109eyd3OXAZgV(context);
            this.setApplicationContextProvider = eyd3oxazgv;
            SJowARcXwM sJowARcXwM = new SJowARcXwM(eyd3oxazgv, C4216Wja3o2vx62.INSTANCE, C4213DxDJysLV5r.INSTANCE);
            this.creationContextFactoryProvider = sJowARcXwM;
            this.metadataBackendRegistryProvider = C4107HISPj7KHQ7.HISPj7KHQ7(new OooO0O0(this.setApplicationContextProvider, sJowARcXwM));
            this.schemaManagerProvider = new OooOOO(this.setApplicationContextProvider, cWbN6pumKk.INSTANCE, OooO00o.INSTANCE);
            this.packageNameProvider = C4107HISPj7KHQ7.HISPj7KHQ7(new OyIbF7L6XB(this.setApplicationContextProvider));
            this.sQLiteEventStoreProvider = C4107HISPj7KHQ7.HISPj7KHQ7(new OooOO0(C4216Wja3o2vx62.INSTANCE, C4213DxDJysLV5r.INSTANCE, OooO0OO.INSTANCE, this.schemaManagerProvider, this.packageNameProvider));
            DxDJysLV5r dxDJysLV5r = new DxDJysLV5r(C4216Wja3o2vx62.INSTANCE);
            this.configProvider = dxDJysLV5r;
            BsUTWEAMAI bsUTWEAMAI = new BsUTWEAMAI(this.setApplicationContextProvider, this.sQLiteEventStoreProvider, dxDJysLV5r, C4213DxDJysLV5r.INSTANCE);
            this.workSchedulerProvider = bsUTWEAMAI;
            C8196HISPj7KHQ7 hISPj7KHQ7 = this.executorProvider;
            C8196HISPj7KHQ7 hISPj7KHQ72 = this.metadataBackendRegistryProvider;
            C8196HISPj7KHQ7 hISPj7KHQ73 = this.sQLiteEventStoreProvider;
            this.defaultSchedulerProvider = new Wja3o2vx62(hISPj7KHQ7, hISPj7KHQ72, bsUTWEAMAI, hISPj7KHQ73, hISPj7KHQ73);
            C8196HISPj7KHQ7 hISPj7KHQ74 = this.setApplicationContextProvider;
            C4217eyd3OXAZgV HISPj7KHQ7 = C4216Wja3o2vx62.INSTANCE;
            C4212BsUTWEAMAI HISPj7KHQ72 = C4213DxDJysLV5r.INSTANCE;
            C8196HISPj7KHQ7 hISPj7KHQ75 = this.sQLiteEventStoreProvider;
            this.uploaderProvider = new oOOO0O0O.o0OOo00.OooO0O0(hISPj7KHQ74, hISPj7KHQ72, hISPj7KHQ73, bsUTWEAMAI, hISPj7KHQ7, hISPj7KHQ73, HISPj7KHQ7, HISPj7KHQ72, hISPj7KHQ75);
            this.workInitializerProvider = new C4128OooO0Oo(this.executorProvider, hISPj7KHQ75, this.workSchedulerProvider, hISPj7KHQ75);
            this.transportRuntimeProvider = C4107HISPj7KHQ7.HISPj7KHQ7(new C4104OooOo0O(C4216Wja3o2vx62.INSTANCE, C4213DxDJysLV5r.INSTANCE, this.defaultSchedulerProvider, this.uploaderProvider, this.workInitializerProvider));
            return;
        }
        throw new NullPointerException("instance cannot be null");
    }

    public final oOOO0O0O.o0OOo00O.BsUTWEAMAI Wja3o2vx62() {
        return (oOOO0O0O.o0OOo00O.BsUTWEAMAI) this.sQLiteEventStoreProvider.get();
    }

    public final OooOo00 eyd3OXAZgV() {
        return (OooOo00) this.transportRuntimeProvider.get();
    }
}
