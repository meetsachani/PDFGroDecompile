package oOOO0O0O.oO00oOO0;

import com.vungle.ads.internal.model.ConfigPayload$IABSettings$TcfStatus;
import com.vungle.ads.internal.privacy.PrivacyManager$DeviceIdAllowed;

/* renamed from: oOOO0O0O.oO00oOO0.HISPj7KHQ7  reason: case insensitive filesystem */
public abstract /* synthetic */ class C7518HISPj7KHQ7 {
    public static final /* synthetic */ int[] $EnumSwitchMapping$0;
    public static final /* synthetic */ int[] $EnumSwitchMapping$1;

    static {
        int[] iArr = new int[PrivacyManager$DeviceIdAllowed.values().length];
        iArr[PrivacyManager$DeviceIdAllowed.DISABLE_ID.ordinal()] = 1;
        iArr[PrivacyManager$DeviceIdAllowed.FALLBACK.ordinal()] = 2;
        iArr[PrivacyManager$DeviceIdAllowed.ALLOW_ID.ordinal()] = 3;
        $EnumSwitchMapping$0 = iArr;
        int[] iArr2 = new int[ConfigPayload$IABSettings$TcfStatus.values().length];
        iArr2[ConfigPayload$IABSettings$TcfStatus.DISABLE_ID.ordinal()] = 1;
        iArr2[ConfigPayload$IABSettings$TcfStatus.ALLOW_ID.ordinal()] = 2;
        iArr2[ConfigPayload$IABSettings$TcfStatus.LEGACY.ordinal()] = 3;
        $EnumSwitchMapping$1 = iArr2;
    }
}
