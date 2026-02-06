package com.bytedance.sdk.component.eV.Is;

import com.bytedance.sdk.component.eV.VH;
import com.bytedance.sdk.component.eV.eAq;
import com.bytedance.sdk.component.utils.YWK;
import java.util.WeakHashMap;

public class vDE {
    public static eAq Is() {
        return new eAq() {
            private WeakHashMap<String, String> Is = new WeakHashMap<>();

            public String Is(VH vh) {
                return Is(vh.Is() + "#width=" + vh.vDE() + "#height=" + vh.Eq() + "#scaletype=" + vh.EM() + "#bitmapConfig=" + vh.eV());
            }

            public String vDE(VH vh) {
                return Is(vh.Is());
            }

            private String Is(String str) {
                String str2 = this.Is.get(str);
                if (str2 != null) {
                    return str2;
                }
                String Is2 = YWK.Is(str);
                this.Is.put(str, Is2);
                return Is2;
            }
        };
    }
}
