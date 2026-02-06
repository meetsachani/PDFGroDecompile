package oOOO0O0O.o0oOoO;

import android.content.Context;
import com.facebook.login.cWbN6pumKk;
import com.grow.common.utilities.subscription_module.helper.ProductPurchaseFoundListener;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import oOOO0O0O.o00OoOO0.Oooo000;
import oOOO0O0O.o00ooO0O.C3328DxDJysLV5r;

/* renamed from: oOOO0O0O.o0oOoO.Wja3o2vx62  reason: case insensitive filesystem */
public final /* synthetic */ class C6370Wja3o2vx62 implements Function0 {
    public final /* synthetic */ C6366BsUTWEAMAI o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ Context o0000OOO;
    public final /* synthetic */ ProductPurchaseFoundListener o0000OOo;

    public /* synthetic */ C6370Wja3o2vx62(C6366BsUTWEAMAI bsUTWEAMAI, Context context, ProductPurchaseFoundListener productPurchaseFoundListener, int i) {
        this.o0000OO0 = i;
        this.o0000OO = bsUTWEAMAI;
        this.o0000OOO = context;
        this.o0000OOo = productPurchaseFoundListener;
    }

    /* JADX WARNING: type inference failed for: r4v1, types: [java.lang.Object, oOOO0O0O.o00ooO0O.OooOo0] */
    /* JADX WARNING: type inference failed for: r4v3, types: [java.lang.Object, oOOO0O0O.o00ooO0O.OooOo0] */
    public final Object invoke() {
        switch (this.o0000OO0) {
            case 0:
                C6366BsUTWEAMAI bsUTWEAMAI = this.o0000OO;
                Context context = this.o0000OOO;
                ProductPurchaseFoundListener productPurchaseFoundListener = this.o0000OOo;
                C6370Wja3o2vx62 wja3o2vx62 = new C6370Wja3o2vx62(bsUTWEAMAI, context, productPurchaseFoundListener, 1);
                C3328DxDJysLV5r OooO0OO = bsUTWEAMAI.OooO0OO(context);
                if (OooO0OO != null) {
                    ? obj = new Object();
                    obj.Wja3o2vx62("inapp");
                    OooO0OO.R7N8DF4OVS(obj.HISPj7KHQ7(), new cWbN6pumKk(bsUTWEAMAI, productPurchaseFoundListener, "inapp", (Function0) wja3o2vx62));
                }
                return Unit.INSTANCE;
            default:
                ProductPurchaseFoundListener productPurchaseFoundListener2 = this.o0000OOo;
                Oooo000 oooo000 = new Oooo000(productPurchaseFoundListener2, 4);
                C6366BsUTWEAMAI bsUTWEAMAI2 = this.o0000OO;
                C3328DxDJysLV5r OooO0OO2 = bsUTWEAMAI2.OooO0OO(this.o0000OOO);
                if (OooO0OO2 != null) {
                    ? obj2 = new Object();
                    obj2.Wja3o2vx62("subs");
                    OooO0OO2.R7N8DF4OVS(obj2.HISPj7KHQ7(), new cWbN6pumKk(bsUTWEAMAI2, productPurchaseFoundListener2, "subs", (Function0) oooo000));
                }
                return Unit.INSTANCE;
        }
    }
}
