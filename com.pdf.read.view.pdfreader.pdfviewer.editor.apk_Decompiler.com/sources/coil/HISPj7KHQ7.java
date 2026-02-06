package coil;

import android.content.Context;
import kotlin.collections.EmptyList;
import oOOO0O0O.o00oOo0O.C3142Wja3o2vx62;
import oOOO0O0O.o00oOoOO.C3159DxDJysLV5r;
import oOOO0O0O.o00oOoOO.C3161OooO00o;
import oOOO0O0O.o00oOoOO.C3163OooO0OO;
import oOOO0O0O.o0oOOo.BsUTWEAMAI;
import oOOO0O0O.o0oOOo.eyd3OXAZgV;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;

public final class HISPj7KHQ7 {
    /* access modifiers changed from: private */
    public final Context applicationContext;
    private C8218SJowARcXwM callFactory = null;
    private eyd3OXAZgV componentRegistry = null;
    private C3142Wja3o2vx62 defaults = C3159DxDJysLV5r.Wja3o2vx62();
    private C8218SJowARcXwM diskCache = null;
    private BsUTWEAMAI eventListenerFactory = null;
    private C3163OooO0OO logger;
    private C8218SJowARcXwM memoryCache = null;
    private C3161OooO00o options = new C3161OooO00o();

    public HISPj7KHQ7(Context context) {
        this.applicationContext = context.getApplicationContext();
    }

    public final Wja3o2vx62 Wja3o2vx62() {
        Context context = this.applicationContext;
        C3142Wja3o2vx62 wja3o2vx62 = this.defaults;
        C8218SJowARcXwM sJowARcXwM = this.memoryCache;
        if (sJowARcXwM == null) {
            sJowARcXwM = kotlin.HISPj7KHQ7.Wja3o2vx62(new ImageLoader$Builder$build$1(this));
        }
        C8218SJowARcXwM sJowARcXwM2 = sJowARcXwM;
        C8218SJowARcXwM sJowARcXwM3 = this.diskCache;
        if (sJowARcXwM3 == null) {
            sJowARcXwM3 = kotlin.HISPj7KHQ7.Wja3o2vx62(new ImageLoader$Builder$build$2(this));
        }
        C8218SJowARcXwM sJowARcXwM4 = sJowARcXwM3;
        C8218SJowARcXwM sJowARcXwM5 = this.callFactory;
        if (sJowARcXwM5 == null) {
            sJowARcXwM5 = kotlin.HISPj7KHQ7.Wja3o2vx62(ImageLoader$Builder$build$3.INSTANCE);
        }
        C8218SJowARcXwM sJowARcXwM6 = sJowARcXwM5;
        BsUTWEAMAI bsUTWEAMAI = this.eventListenerFactory;
        if (bsUTWEAMAI == null) {
            bsUTWEAMAI = BsUTWEAMAI.OooOo00;
        }
        BsUTWEAMAI bsUTWEAMAI2 = bsUTWEAMAI;
        eyd3OXAZgV eyd3oxazgv = this.componentRegistry;
        if (eyd3oxazgv == null) {
            EmptyList emptyList = EmptyList.INSTANCE;
            eyd3oxazgv = new eyd3OXAZgV(emptyList, emptyList, emptyList, emptyList, emptyList);
        }
        return new Wja3o2vx62(context, wja3o2vx62, sJowARcXwM2, sJowARcXwM4, sJowARcXwM6, bsUTWEAMAI2, eyd3oxazgv, this.options);
    }
}
