package oOOO0O0O.o00O0Oo0;

import android.content.Context;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.google.common.collect.ImmutableList;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.o00O00O.Wja3o2vx62;
import oOOO0O0O.o0Ooo0oO.C5362HISPj7KHQ7;

/* renamed from: oOOO0O0O.o00O0Oo0.OooO00o  reason: case insensitive filesystem */
public final class C2149OooO00o {
    private Wja3o2vx62 clock;
    private final Context context;
    private Map<Integer, Long> initialBitrateEstimates;
    private boolean resetOnNetworkTypeChange;
    private int slidingWindowMaxWeight;

    public C2149OooO00o(Context context2) {
        String str;
        TelephonyManager telephonyManager;
        this.context = context2 == null ? null : context2.getApplicationContext();
        int i = C1919OooOo0o.HISPj7KHQ7;
        if (!(context2 == null || (telephonyManager = (TelephonyManager) context2.getSystemService("phone")) == null)) {
            String networkCountryIso = telephonyManager.getNetworkCountryIso();
            if (!TextUtils.isEmpty(networkCountryIso)) {
                str = C5362HISPj7KHQ7.DxDJysLV5r(networkCountryIso);
                int[] Wja3o2vx62 = C2150OooO0O0.Wja3o2vx62(str);
                HashMap hashMap = new HashMap(8);
                hashMap.put(0, 1000000L);
                ImmutableList immutableList = C2150OooO0O0.HISPj7KHQ7;
                hashMap.put(2, (Long) immutableList.get(Wja3o2vx62[0]));
                hashMap.put(3, (Long) C2150OooO0O0.Wja3o2vx62.get(Wja3o2vx62[1]));
                hashMap.put(4, (Long) C2150OooO0O0.eyd3OXAZgV.get(Wja3o2vx62[2]));
                hashMap.put(5, (Long) C2150OooO0O0.DxDJysLV5r.get(Wja3o2vx62[3]));
                hashMap.put(10, (Long) C2150OooO0O0.BsUTWEAMAI.get(Wja3o2vx62[4]));
                hashMap.put(9, (Long) C2150OooO0O0.R7N8DF4OVS.get(Wja3o2vx62[5]));
                hashMap.put(7, (Long) immutableList.get(Wja3o2vx62[0]));
                this.initialBitrateEstimates = hashMap;
                this.slidingWindowMaxWeight = 2000;
                this.clock = Wja3o2vx62.HISPj7KHQ7;
                this.resetOnNetworkTypeChange = true;
            }
        }
        str = C5362HISPj7KHQ7.DxDJysLV5r(Locale.getDefault().getCountry());
        int[] Wja3o2vx622 = C2150OooO0O0.Wja3o2vx62(str);
        HashMap hashMap2 = new HashMap(8);
        hashMap2.put(0, 1000000L);
        ImmutableList immutableList2 = C2150OooO0O0.HISPj7KHQ7;
        hashMap2.put(2, (Long) immutableList2.get(Wja3o2vx622[0]));
        hashMap2.put(3, (Long) C2150OooO0O0.Wja3o2vx62.get(Wja3o2vx622[1]));
        hashMap2.put(4, (Long) C2150OooO0O0.eyd3OXAZgV.get(Wja3o2vx622[2]));
        hashMap2.put(5, (Long) C2150OooO0O0.DxDJysLV5r.get(Wja3o2vx622[3]));
        hashMap2.put(10, (Long) C2150OooO0O0.BsUTWEAMAI.get(Wja3o2vx622[4]));
        hashMap2.put(9, (Long) C2150OooO0O0.R7N8DF4OVS.get(Wja3o2vx622[5]));
        hashMap2.put(7, (Long) immutableList2.get(Wja3o2vx622[0]));
        this.initialBitrateEstimates = hashMap2;
        this.slidingWindowMaxWeight = 2000;
        this.clock = Wja3o2vx62.HISPj7KHQ7;
        this.resetOnNetworkTypeChange = true;
    }

    public final C2150OooO0O0 HISPj7KHQ7() {
        return new C2150OooO0O0(this.context, this.initialBitrateEstimates, this.slidingWindowMaxWeight, this.clock, this.resetOnNetworkTypeChange);
    }
}
