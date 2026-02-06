package oOOO0O0O.o0o00oOO;

import io.grpc.MethodDescriptor$MethodType;
import oOOO0O0O.o0o00oo0.OooOo;
import oOOO0O0O.oO00ooOo.o0000O00;
import oOOO0O0O.oO00ooOo.o000OOo;
import oOOO0O0O.oO00oooo.C7662Wja3o2vx62;
import oOOO0O0O.oO00oooo.C7663eyd3OXAZgV;

/* renamed from: oOOO0O0O.o0o00oOO.OooO0oo  reason: case insensitive filesystem */
public abstract class C5570OooO0oo {
    private static final int METHODID_FETCH_ELIGIBLE_CAMPAIGNS = 0;
    private static volatile o000OOo getFetchEligibleCampaignsMethod;
    private static volatile o0000O00 serviceDescriptor;

    /* JADX WARNING: type inference failed for: r0v5, types: [java.lang.Object, oOOO0O0O.oO00ooOo.oo0o0Oo] */
    public static o000OOo HISPj7KHQ7() {
        o000OOo o000ooo = getFetchEligibleCampaignsMethod;
        if (o000ooo == null) {
            synchronized (C5570OooO0oo.class) {
                try {
                    o000ooo = getFetchEligibleCampaignsMethod;
                    if (o000ooo == null) {
                        ? obj = new Object();
                        obj.eyd3OXAZgV((C7662Wja3o2vx62) null);
                        obj.DxDJysLV5r((C7662Wja3o2vx62) null);
                        obj.R7N8DF4OVS(MethodDescriptor$MethodType.UNARY);
                        obj.Wja3o2vx62(o000OOo.HISPj7KHQ7("google.internal.firebase.inappmessaging.v1.sdkserving.InAppMessagingSdkServing", "FetchEligibleCampaigns"));
                        obj.BsUTWEAMAI();
                        C5565OooO0OO R7N8DF4OVS = C5565OooO0OO.R7N8DF4OVS();
                        OooOo oooOo = C7663eyd3OXAZgV.HISPj7KHQ7;
                        obj.eyd3OXAZgV(new C7662Wja3o2vx62(R7N8DF4OVS));
                        obj.DxDJysLV5r(new C7662Wja3o2vx62(C5567OooO0o.eyd3OXAZgV()));
                        o000ooo = obj.HISPj7KHQ7();
                        getFetchEligibleCampaignsMethod = o000ooo;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return o000ooo;
    }
}
