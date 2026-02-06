package com.moloco.sdk;

import oOOO0O0O.o0o00oo0.C6132Oooo;
import oOOO0O0O.o0o00oo0.C6143OoooO00;
import oOOO0O0O.o0o00oo0.C6145OoooOO0;

/* renamed from: com.moloco.sdk.OooO0oO  reason: case insensitive filesystem */
public final class C4949OooO0oO implements C6143OoooO00, C6145OoooOO0 {
    public final /* synthetic */ int HISPj7KHQ7;

    public /* synthetic */ C4949OooO0oO(int i) {
        this.HISPj7KHQ7 = i;
    }

    public Object convert(Object obj) {
        Init$SDKInitResponse$SupportedNetworks forNumber = Init$SDKInitResponse$SupportedNetworks.forNumber(((Integer) obj).intValue());
        return forNumber == null ? Init$SDKInitResponse$SupportedNetworks.UNRECOGNIZED : forNumber;
    }

    public C6132Oooo findValueByNumber(int i) {
        switch (this.HISPj7KHQ7) {
            case 0:
                return BidToken$ClientBidTokenComponents$AudioInfo$MuteSwitchState.forNumber(i);
            case 1:
                return BidToken$ClientBidTokenComponents$BatteryInfo$BatteryStatus.forNumber(i);
            case 2:
                return BidToken$ClientBidTokenComponents$Device$Orientation.forNumber(i);
            case 3:
                return BidToken$ClientBidTokenComponents$NetworkInfo$ConnectionType.forNumber(i);
            case 4:
                return Init$SDKInitResponse$AdUnit$InventoryType.forNumber(i);
            case 5:
                return Init$SDKInitResponse$AdUnit$Native$Type.forNumber(i);
            case 7:
                return Init$SDKInitResponse$Region.forNumber(i);
            case 8:
                return Init$SDKInitResponse$SupportedNetworks.forNumber(i);
            case 9:
                return MetricsRequest$SDKInitFailureTrackingRequest$ClientError$ClientErrorTypes.forNumber(i);
            case 10:
                return UserIntent$UserAdInteractionExt$Button$Type.forNumber(i);
            case 11:
                return UserIntent$UserAdInteractionExt$Device$OsType.forNumber(i);
            default:
                return UserIntent$UserAdInteractionExt$Network$ConnectionType.forNumber(i);
        }
    }
}
