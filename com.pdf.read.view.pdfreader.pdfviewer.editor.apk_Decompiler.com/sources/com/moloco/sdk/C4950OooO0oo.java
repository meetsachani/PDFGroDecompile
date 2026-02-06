package com.moloco.sdk;

import oOOO0O0O.o0o00oo0.C6142OoooO0;

/* renamed from: com.moloco.sdk.OooO0oo  reason: case insensitive filesystem */
public final class C4950OooO0oo implements C6142OoooO0 {
    public static final C4950OooO0oo BsUTWEAMAI = new C4950OooO0oo(3);
    public static final C4950OooO0oo DxDJysLV5r = new C4950OooO0oo(2);
    public static final C4950OooO0oo OooO00o = new C4950OooO0oo(8);
    public static final C4950OooO0oo OooO0O0 = new C4950OooO0oo(9);
    public static final C4950OooO0oo OooO0OO = new C4950OooO0oo(10);
    public static final C4950OooO0oo OooO0Oo = new C4950OooO0oo(11);
    public static final C4950OooO0oo OyIbF7L6XB = new C4950OooO0oo(7);
    public static final C4950OooO0oo R7N8DF4OVS = new C4950OooO0oo(4);
    public static final C4950OooO0oo SJowARcXwM = new C4950OooO0oo(6);
    public static final C4950OooO0oo Wja3o2vx62 = new C4950OooO0oo(0);
    public static final C4950OooO0oo cWbN6pumKk = new C4950OooO0oo(5);
    public static final C4950OooO0oo eyd3OXAZgV = new C4950OooO0oo(1);
    public final /* synthetic */ int HISPj7KHQ7;

    public /* synthetic */ C4950OooO0oo(int i) {
        this.HISPj7KHQ7 = i;
    }

    public final boolean isInRange(int i) {
        switch (this.HISPj7KHQ7) {
            case 0:
                return BidToken$ClientBidTokenComponents$AudioInfo$MuteSwitchState.forNumber(i) != null;
            case 1:
                return BidToken$ClientBidTokenComponents$BatteryInfo$BatteryStatus.forNumber(i) != null;
            case 2:
                return BidToken$ClientBidTokenComponents$Device$Orientation.forNumber(i) != null;
            case 3:
                return BidToken$ClientBidTokenComponents$NetworkInfo$ConnectionType.forNumber(i) != null;
            case 4:
                return Init$SDKInitResponse$AdUnit$InventoryType.forNumber(i) != null;
            case 5:
                return Init$SDKInitResponse$AdUnit$Native$Type.forNumber(i) != null;
            case 6:
                return Init$SDKInitResponse$Region.forNumber(i) != null;
            case 7:
                return Init$SDKInitResponse$SupportedNetworks.forNumber(i) != null;
            case 8:
                return MetricsRequest$SDKInitFailureTrackingRequest$ClientError$ClientErrorTypes.forNumber(i) != null;
            case 9:
                return UserIntent$UserAdInteractionExt$Button$Type.forNumber(i) != null;
            case 10:
                return UserIntent$UserAdInteractionExt$Device$OsType.forNumber(i) != null;
            default:
                return UserIntent$UserAdInteractionExt$Network$ConnectionType.forNumber(i) != null;
        }
    }
}
