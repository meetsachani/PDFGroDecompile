package com.moloco.sdk.internal.services.bidtoken;

import android.hardware.SensorManager;
import com.google.protobuf.ByteString;
import com.google.protobuf.C5705OooOooO;
import com.moloco.sdk.BidToken$ClientBidTokenComponents$AudioInfo$MuteSwitchState;
import com.moloco.sdk.BidToken$ClientBidTokenComponents$BatteryInfo$BatteryStatus;
import com.moloco.sdk.BidToken$ClientBidTokenComponents$Device$Orientation;
import com.moloco.sdk.BidToken$ClientBidTokenComponents$NetworkInfo$ConnectionType;
import com.moloco.sdk.C4947OooO0Oo;
import com.moloco.sdk.C4948OooO0o0;
import com.moloco.sdk.C4951OooOO0o;
import com.moloco.sdk.C4952OooOOOo;
import com.moloco.sdk.C4953OooOOo;
import com.moloco.sdk.C4954OooOOo0;
import com.moloco.sdk.C4955OooOOoo;
import com.moloco.sdk.C4956OooOo0;
import com.moloco.sdk.C4957OooOo0O;
import com.moloco.sdk.C4958OooOo0o;
import com.moloco.sdk.C4959OooOoO;
import com.moloco.sdk.C4960OooOoO0;
import com.moloco.sdk.C4961OooOoOO;
import com.moloco.sdk.C4962OooOoo;
import com.moloco.sdk.C4963OooOoo0;
import com.moloco.sdk.C4964OooOooO;
import com.moloco.sdk.C4965OooOooo;
import com.moloco.sdk.OooO0o;
import com.moloco.sdk.OooOO0;
import com.moloco.sdk.OooOOO;
import com.moloco.sdk.OooOOO0;
import com.moloco.sdk.OooOo;
import com.moloco.sdk.OooOo00;
import com.moloco.sdk.OyIbF7L6XB;
import com.moloco.sdk.internal.services.BsUTWEAMAI;
import com.moloco.sdk.internal.services.C6899OooO0o0;
import com.moloco.sdk.internal.services.OooO00o;
import com.moloco.sdk.internal.services.OooO0OO;
import com.moloco.sdk.internal.services.OooOOOO;
import com.moloco.sdk.internal.services.R7N8DF4OVS;
import com.moloco.sdk.internal.services.Wja3o2vx62;
import com.moloco.sdk.internal.services.bidtoken.providers.C6908OooO0o0;
import com.moloco.sdk.internal.services.bidtoken.providers.C6909OooO0oO;
import com.moloco.sdk.internal.services.bidtoken.providers.HISPj7KHQ7;
import com.moloco.sdk.internal.services.bidtoken.providers.OooO;
import com.moloco.sdk.internal.services.bidtoken.providers.OooO0O0;
import com.moloco.sdk.internal.services.bidtoken.providers.OooOO0O;
import com.moloco.sdk.internal.services.bidtoken.providers.SJowARcXwM;
import com.moloco.sdk.internal.services.eyd3OXAZgV;
import com.moloco.sdk.internal.services.h0;
import com.moloco.sdk.internal.services.z;
import com.moloco.sdk.publisher.privacy.MolocoPrivacy;
import java.util.Date;
import java.util.TimeZone;
import kotlin.NoWhenBranchMatchedException;
import oOOO0O0O.oO0oOO0O.C8252OooO0OO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.moloco.sdk.internal.services.bidtoken.OooO0o0  reason: case insensitive filesystem */
public final class C6904OooO0o0 implements OooO0OO {
    public final C6899OooO0o0 HISPj7KHQ7;
    public final OooO0OO Wja3o2vx62;

    public C6904OooO0o0(C6899OooO0o0 oooO0o0, OooO0OO oooO0OO) {
        C8255OooO0o0.OooOOO0(oooO0o0, "deviceInfoService");
        C8255OooO0o0.OooOOO0(oooO0OO, "screenInfoService");
        this.HISPj7KHQ7 = oooO0o0;
        this.Wja3o2vx62 = oooO0OO;
    }

    public final C4965OooOooo HISPj7KHQ7(OooO0O0 oooO0O0, DxDJysLV5r dxDJysLV5r) {
        Boolean bool;
        BidToken$ClientBidTokenComponents$AudioInfo$MuteSwitchState bidToken$ClientBidTokenComponents$AudioInfo$MuteSwitchState;
        BidToken$ClientBidTokenComponents$Device$Orientation bidToken$ClientBidTokenComponents$Device$Orientation;
        BidToken$ClientBidTokenComponents$NetworkInfo$ConnectionType bidToken$ClientBidTokenComponents$NetworkInfo$ConnectionType;
        OooO0O0 oooO0O02 = oooO0O0;
        DxDJysLV5r dxDJysLV5r2 = dxDJysLV5r;
        C8255OooO0o0.OooOOO0(dxDJysLV5r2, "bidTokenConfig");
        C6899OooO0o0 oooO0o0 = this.HISPj7KHQ7;
        OooOOOO HISPj7KHQ72 = oooO0o0.HISPj7KHQ7();
        OooO00o HISPj7KHQ73 = this.Wja3o2vx62.HISPj7KHQ7();
        C4951OooOO0o OooO0Oo = C4965OooOooo.OooO0Oo();
        C4962OooOoo eyd3OXAZgV = C4964OooOooO.eyd3OXAZgV();
        eyd3OXAZgV.HISPj7KHQ7(oooO0O02.HISPj7KHQ7);
        OooO0Oo.SJowARcXwM((C4964OooOooO) eyd3OXAZgV.build());
        C4958OooOo0o BsUTWEAMAI = OooOo.BsUTWEAMAI();
        OooO oooO = oooO0O02.eyd3OXAZgV;
        Boolean bool2 = oooO.HISPj7KHQ7;
        if (bool2 != null) {
            BsUTWEAMAI.HISPj7KHQ7(bool2.booleanValue());
        }
        Long l = oooO.Wja3o2vx62;
        if (l != null) {
            BsUTWEAMAI.Wja3o2vx62(l.longValue());
        }
        Long l2 = oooO.eyd3OXAZgV;
        if (l2 != null) {
            BsUTWEAMAI.eyd3OXAZgV(l2.longValue());
        }
        OooO0Oo.OyIbF7L6XB((OooOo) BsUTWEAMAI.build());
        com.moloco.sdk.OooOOOO eyd3OXAZgV2 = C4952OooOOOo.eyd3OXAZgV();
        Long l3 = oooO0O02.DxDJysLV5r.HISPj7KHQ7;
        if (l3 != null) {
            eyd3OXAZgV2.HISPj7KHQ7(l3.longValue());
        }
        OooO0Oo.R7N8DF4OVS((C4952OooOOOo) eyd3OXAZgV2.build());
        C4960OooOoO0 R7N8DF4OVS = C4959OooOoO.R7N8DF4OVS();
        OooOO0O oooOO0O = oooO0O02.BsUTWEAMAI;
        Integer num = oooOO0O.HISPj7KHQ7;
        if (num != null) {
            R7N8DF4OVS.HISPj7KHQ7(num.intValue());
        }
        Integer num2 = oooOO0O.Wja3o2vx62;
        if (num2 != null) {
            R7N8DF4OVS.Wja3o2vx62(num2.intValue());
        }
        Boolean bool3 = oooOO0O.eyd3OXAZgV;
        if (bool3 != null) {
            R7N8DF4OVS.eyd3OXAZgV(bool3.booleanValue());
        }
        C8252OooO0OO oooO0OO = oooOO0O.DxDJysLV5r;
        if (oooO0OO != null) {
            if (oooO0OO instanceof Wja3o2vx62) {
                bidToken$ClientBidTokenComponents$NetworkInfo$ConnectionType = BidToken$ClientBidTokenComponents$NetworkInfo$ConnectionType.CELLULAR;
            } else if (oooO0OO.equals(eyd3OXAZgV.HISPj7KHQ7)) {
                bidToken$ClientBidTokenComponents$NetworkInfo$ConnectionType = BidToken$ClientBidTokenComponents$NetworkInfo$ConnectionType.NO_NETWORK;
            } else if (oooO0OO.equals(eyd3OXAZgV.Wja3o2vx62)) {
                bidToken$ClientBidTokenComponents$NetworkInfo$ConnectionType = BidToken$ClientBidTokenComponents$NetworkInfo$ConnectionType.WIFI;
            } else {
                throw new NoWhenBranchMatchedException();
            }
            R7N8DF4OVS.DxDJysLV5r(bidToken$ClientBidTokenComponents$NetworkInfo$ConnectionType);
        }
        OooO0Oo.OooO00o((C4959OooOoO) R7N8DF4OVS.build());
        OooOO0 BsUTWEAMAI2 = com.moloco.sdk.OooOO0O.BsUTWEAMAI();
        SJowARcXwM sJowARcXwM = oooO0O02.R7N8DF4OVS;
        Integer num3 = sJowARcXwM.HISPj7KHQ7;
        if (num3 != null) {
            BsUTWEAMAI2.eyd3OXAZgV(num3.intValue());
        }
        Integer num4 = sJowARcXwM.Wja3o2vx62;
        int i = 5;
        if (num4 != null) {
            int intValue = num4.intValue();
            BsUTWEAMAI2.HISPj7KHQ7(intValue != 2 ? intValue != 3 ? intValue != 4 ? intValue != 5 ? BidToken$ClientBidTokenComponents$BatteryInfo$BatteryStatus.UNKNOWN : BidToken$ClientBidTokenComponents$BatteryInfo$BatteryStatus.FULL : BidToken$ClientBidTokenComponents$BatteryInfo$BatteryStatus.NOT_CHARGING : BidToken$ClientBidTokenComponents$BatteryInfo$BatteryStatus.DISCHARGING : BidToken$ClientBidTokenComponents$BatteryInfo$BatteryStatus.CHARGING);
        }
        Boolean bool4 = sJowARcXwM.eyd3OXAZgV;
        if (bool4 != null) {
            BsUTWEAMAI2.Wja3o2vx62(bool4.booleanValue());
        }
        OooO0Oo.DxDJysLV5r((com.moloco.sdk.OooOO0O) BsUTWEAMAI2.build());
        C4947OooO0Oo DxDJysLV5r = C4948OooO0o0.DxDJysLV5r();
        C8255OooO0o0 oooO0o02 = oooO0O02.cWbN6pumKk;
        boolean z = false;
        if (oooO0o02 instanceof BsUTWEAMAI) {
            DxDJysLV5r.HISPj7KHQ7(false);
            DxDJysLV5r.Wja3o2vx62(((BsUTWEAMAI) oooO0o02).HISPj7KHQ7);
        } else if (C8255OooO0o0.OooO0o(oooO0o02, R7N8DF4OVS.HISPj7KHQ7)) {
            DxDJysLV5r.HISPj7KHQ7(true);
        }
        OooO0Oo.Wja3o2vx62((C4948OooO0o0) DxDJysLV5r.build());
        C4961OooOoOO cWbN6pumKk = C4963OooOoo0.cWbN6pumKk();
        MolocoPrivacy.PrivacySettings privacySettings = oooO0O02.Wja3o2vx62;
        Boolean isAgeRestrictedUser = privacySettings.isAgeRestrictedUser();
        if (isAgeRestrictedUser != null) {
            cWbN6pumKk.Wja3o2vx62(isAgeRestrictedUser.booleanValue());
        }
        Boolean isUserConsent = privacySettings.isUserConsent();
        if (isUserConsent != null) {
            cWbN6pumKk.eyd3OXAZgV(isUserConsent.booleanValue());
        }
        Boolean isDoNotSell = privacySettings.isDoNotSell();
        if (isDoNotSell != null) {
            cWbN6pumKk.HISPj7KHQ7(isDoNotSell.booleanValue());
        }
        String tCFConsent = privacySettings.getTCFConsent();
        if (tCFConsent != null) {
            cWbN6pumKk.DxDJysLV5r(tCFConsent);
        }
        cWbN6pumKk.BsUTWEAMAI(privacySettings.getUsPrivacy());
        OooO0Oo.OooO0O0((C4963OooOoo0) cWbN6pumKk.build());
        OooOOO0 OooOOOo = OooOOO.OooOOOo();
        OooOOOo.OooO0OO(HISPj7KHQ72.cWbN6pumKk);
        OooOOOo.OooO(HISPj7KHQ72.BsUTWEAMAI);
        OooOOOo.OooO0o0(HISPj7KHQ72.HISPj7KHQ7);
        OooOOOo.OooO0o(HISPj7KHQ72.Wja3o2vx62);
        OooOOOo.OyIbF7L6XB(HISPj7KHQ72.eyd3OXAZgV);
        OooOOOo.Wja3o2vx62(HISPj7KHQ72.SJowARcXwM);
        if (!HISPj7KHQ72.DxDJysLV5r) {
            i = 1;
        }
        OooOOOo.DxDJysLV5r(i);
        OooOOOo.OooO00o();
        C4954OooOOo0 eyd3OXAZgV3 = C4953OooOOo.eyd3OXAZgV();
        eyd3OXAZgV3.HISPj7KHQ7(TimeZone.getDefault().getOffset(new Date().getTime()) / 60000);
        OooOOOo.BsUTWEAMAI((C4953OooOOo) eyd3OXAZgV3.build());
        OooOOOo.OooOO0o(HISPj7KHQ73.HISPj7KHQ7);
        OooOOOo.R7N8DF4OVS(HISPj7KHQ73.eyd3OXAZgV);
        OooOOOo.OooOO0O((double) HISPj7KHQ73.BsUTWEAMAI);
        OooOOOo.OooOO0(HISPj7KHQ73.R7N8DF4OVS);
        OooOOOo.OooO0oo();
        if (dxDJysLV5r2.HISPj7KHQ7) {
            OooOOOo.eyd3OXAZgV(HISPj7KHQ72.OooO00o * ((long) 1000000));
        }
        C6908OooO0o0 oooO0o03 = oooO0O02.SJowARcXwM;
        h0 h0Var = oooO0o03.HISPj7KHQ7;
        if (h0Var != null) {
            int i2 = C6903OooO0Oo.HISPj7KHQ7[h0Var.ordinal()];
            if (i2 == 1) {
                bidToken$ClientBidTokenComponents$Device$Orientation = BidToken$ClientBidTokenComponents$Device$Orientation.UNKNOWN;
            } else if (i2 == 2) {
                bidToken$ClientBidTokenComponents$Device$Orientation = BidToken$ClientBidTokenComponents$Device$Orientation.PORTRAIT;
            } else if (i2 == 3) {
                bidToken$ClientBidTokenComponents$Device$Orientation = BidToken$ClientBidTokenComponents$Device$Orientation.LANDSCAPE;
            } else {
                throw new NoWhenBranchMatchedException();
            }
            OooOOOo.OooO0oO(bidToken$ClientBidTokenComponents$Device$Orientation);
        }
        oooO0o0.getClass();
        try {
            Object systemService = oooO0o0.HISPj7KHQ7.getSystemService("sensor");
            C8255OooO0o0.OooOO0O(systemService, "null cannot be cast to non-null type android.hardware.SensorManager");
            if (((SensorManager) systemService).getDefaultSensor(4) != null) {
                z = true;
            }
            bool = Boolean.valueOf(z);
        } catch (Exception unused) {
            bool = null;
        }
        if (bool != null) {
            OooOOOo.SJowARcXwM(bool.booleanValue());
        }
        String str = oooO0o03.eyd3OXAZgV;
        if (str != null) {
            OooOOOo.OooO0O0(str);
        }
        String str2 = oooO0o03.Wja3o2vx62;
        if (str2 != null) {
            OooOOOo.OooO0Oo(str2);
        }
        OooOOOo.OooOOO0(HISPj7KHQ73.cWbN6pumKk);
        OooOOOo.OooOOO(HISPj7KHQ73.SJowARcXwM);
        OooOOOo.cWbN6pumKk(HISPj7KHQ72.OooO0O0);
        OooOOOo.HISPj7KHQ7(HISPj7KHQ72.OooO0OO);
        OooO0Oo.BsUTWEAMAI((OooOOO) OooOOOo.build());
        OooO0o DxDJysLV5r2 = com.moloco.sdk.OooO.DxDJysLV5r();
        com.moloco.sdk.internal.services.bidtoken.providers.R7N8DF4OVS r7n8df4ovs = oooO0O02.OyIbF7L6XB;
        z zVar = r7n8df4ovs.HISPj7KHQ7;
        if (zVar != null) {
            int i3 = C6903OooO0Oo.Wja3o2vx62[zVar.ordinal()];
            if (i3 == 1) {
                bidToken$ClientBidTokenComponents$AudioInfo$MuteSwitchState = BidToken$ClientBidTokenComponents$AudioInfo$MuteSwitchState.SILENT;
            } else if (i3 == 2) {
                bidToken$ClientBidTokenComponents$AudioInfo$MuteSwitchState = BidToken$ClientBidTokenComponents$AudioInfo$MuteSwitchState.VIBRATE;
            } else if (i3 == 3) {
                bidToken$ClientBidTokenComponents$AudioInfo$MuteSwitchState = BidToken$ClientBidTokenComponents$AudioInfo$MuteSwitchState.NORMAL;
            } else {
                throw new NoWhenBranchMatchedException();
            }
            DxDJysLV5r2.HISPj7KHQ7(bidToken$ClientBidTokenComponents$AudioInfo$MuteSwitchState);
        }
        Integer num5 = r7n8df4ovs.Wja3o2vx62;
        if (num5 != null) {
            DxDJysLV5r2.Wja3o2vx62(num5.intValue());
        }
        OooO0Oo.eyd3OXAZgV((com.moloco.sdk.OooO) DxDJysLV5r2.build());
        com.moloco.sdk.OooO0O0 R7N8DF4OVS2 = com.moloco.sdk.OooO0OO.R7N8DF4OVS();
        HISPj7KHQ7 hISPj7KHQ7 = oooO0O02.OooO00o;
        Float f = hISPj7KHQ7.DxDJysLV5r;
        if (f != null) {
            R7N8DF4OVS2.eyd3OXAZgV(f.floatValue());
        }
        Boolean bool5 = hISPj7KHQ7.Wja3o2vx62;
        if (bool5 != null) {
            R7N8DF4OVS2.Wja3o2vx62(bool5.booleanValue());
        }
        Boolean bool6 = hISPj7KHQ7.HISPj7KHQ7;
        if (bool6 != null) {
            R7N8DF4OVS2.HISPj7KHQ7(bool6.booleanValue());
        }
        Boolean bool7 = hISPj7KHQ7.eyd3OXAZgV;
        if (bool7 != null) {
            R7N8DF4OVS2.DxDJysLV5r(bool7.booleanValue());
        }
        OooO0Oo.HISPj7KHQ7((com.moloco.sdk.OooO0OO) R7N8DF4OVS2.build());
        C6909OooO0oO oooO0oO = oooO0O02.OooO0O0;
        if (oooO0oO.HISPj7KHQ7.length() > 0) {
            C4955OooOOoo R7N8DF4OVS3 = C4957OooOo0O.R7N8DF4OVS();
            R7N8DF4OVS3.eyd3OXAZgV(oooO0oO.HISPj7KHQ7);
            R7N8DF4OVS3.Wja3o2vx62(oooO0oO.eyd3OXAZgV);
            R7N8DF4OVS3.DxDJysLV5r(oooO0oO.Wja3o2vx62);
            OooOo00 cWbN6pumKk2 = C4956OooOo0.cWbN6pumKk();
            cWbN6pumKk2.HISPj7KHQ7(oooO0oO.DxDJysLV5r);
            cWbN6pumKk2.eyd3OXAZgV(oooO0oO.BsUTWEAMAI);
            cWbN6pumKk2.DxDJysLV5r(oooO0oO.R7N8DF4OVS);
            cWbN6pumKk2.Wja3o2vx62(oooO0oO.cWbN6pumKk);
            cWbN6pumKk2.BsUTWEAMAI(oooO0oO.SJowARcXwM);
            R7N8DF4OVS3.HISPj7KHQ7((C4956OooOo0) cWbN6pumKk2.build());
            OooO0Oo.cWbN6pumKk((C4957OooOo0O) R7N8DF4OVS3.build());
        }
        C5705OooOooO build = OooO0Oo.build();
        C8255OooO0o0.OooOO0o(build, "newBuilder().apply {\n   …      }\n        }.build()");
        return (C4965OooOooo) build;
    }

    public final byte[] Wja3o2vx62(byte[] bArr, byte[] bArr2) {
        OyIbF7L6XB DxDJysLV5r = com.moloco.sdk.OooO00o.DxDJysLV5r();
        DxDJysLV5r.HISPj7KHQ7(ByteString.copyFrom(bArr2));
        DxDJysLV5r.Wja3o2vx62(ByteString.copyFrom(bArr));
        byte[] byteArray = ((com.moloco.sdk.OooO00o) DxDJysLV5r.build()).toByteArray();
        C8255OooO0o0.OooOO0o(byteArray, "newBuilder().apply {\n   …  }.build().toByteArray()");
        return byteArray;
    }
}
