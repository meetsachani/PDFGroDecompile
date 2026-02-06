package com.inmobi.media;

import java.util.Calendar;
import java.util.HashMap;

public abstract class G4 {
    public static HashMap a() {
        String str;
        HashMap hashMap = new HashMap();
        try {
            hashMap.put("mk-version", Lb.a());
            Boolean c = Jc.a.c();
            if (c != null) {
                hashMap.put("u-id-adt", c.booleanValue() ? "1" : "0");
            }
            hashMap.put("ts", String.valueOf(Calendar.getInstance().getTimeInMillis()));
            Calendar instance = Calendar.getInstance();
            hashMap.put("tz", String.valueOf(instance.get(16) + instance.get(15)));
            Pb.a.getClass();
            HashMap hashMap2 = new HashMap();
            if (Pb.e && (str = Pb.d) != null) {
                hashMap2.put("u-s-id", str);
            }
            hashMap.putAll(hashMap2);
        } catch (Exception unused) {
        }
        return hashMap;
    }
}
