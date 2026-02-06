package com.ironsource.mediationsdk;

import com.ironsource.mediationsdk.model.NetworkSettings;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public class h {
    public static final int c = -1;
    public static final int d = 0;
    private ConcurrentHashMap<String, ArrayList<a>> a = new ConcurrentHashMap<>();

    /* renamed from: b  reason: collision with root package name */
    private int f4952b;

    public enum a {
        ISAuctionPerformanceDidntAttemptToLoad,
        ISAuctionPerformanceFailedToLoad,
        ISAuctionPerformanceLoadedSuccessfully,
        ISAuctionPerformanceFailedToShow,
        ISAuctionPerformanceShowedSuccessfully,
        ISAuctionPerformanceNotPartOfWaterfall
    }

    public h(List<NetworkSettings> list, int i) {
        this.f4952b = i;
        for (NetworkSettings providerName : list) {
            this.a.put(providerName.getProviderName(), new ArrayList());
        }
    }

    public String a(String str) {
        ArrayList arrayList = this.a.get(str);
        String str2 = "";
        if (arrayList != null && !arrayList.isEmpty()) {
            Iterator it2 = arrayList.iterator();
            str2 = str2 + ((a) it2.next()).ordinal();
            while (it2.hasNext()) {
                StringBuilder OooOO0O = C2371HISPj7KHQ7.OooOO0O(C2371HISPj7KHQ7.OyIbF7L6XB(str2, ","));
                OooOO0O.append(((a) it2.next()).ordinal());
                str2 = OooOO0O.toString();
            }
        }
        return str2;
    }

    public void a(ConcurrentHashMap<String, a> concurrentHashMap) {
        if (this.f4952b != 0) {
            for (String next : this.a.keySet()) {
                a aVar = a.ISAuctionPerformanceNotPartOfWaterfall;
                if (concurrentHashMap.containsKey(next)) {
                    aVar = concurrentHashMap.get(next);
                }
                ArrayList arrayList = this.a.get(next);
                if (this.f4952b != -1 && arrayList.size() == this.f4952b) {
                    arrayList.remove(0);
                }
                arrayList.add(aVar);
            }
        }
    }
}
