package com.bytedance.sdk.component.utils;

import android.content.Context;
import android.content.pm.Signature;
import com.inmobi.ads.controllers.PublisherCallbacks;
import com.inmobi.commons.core.configs.AdConfig;
import com.mbridge.msdk.foundation.tools.SameMD5;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.HashMap;

public class Eq {
    private static HashMap<String, ArrayList<String>> Is = new HashMap<>();

    public static ArrayList<String> Is(Context context, String str) {
        ArrayList<String> arrayList = null;
        if (!(context == null || str == null)) {
            String packageName = context.getPackageName();
            if (packageName == null) {
                return null;
            }
            if (Is.get(str) != null) {
                return Is.get(str);
            }
            arrayList = new ArrayList<>();
            try {
                for (Signature signature : vDE(context, packageName)) {
                    String str2 = "error!";
                    if (SameMD5.TAG.equals(str)) {
                        str2 = Is(signature, SameMD5.TAG);
                    } else if ("SHA1".equals(str)) {
                        str2 = Is(signature, "SHA1");
                    } else if ("SHA256".equals(str)) {
                        str2 = Is(signature, "SHA256");
                    }
                    arrayList.add(str2);
                }
            } catch (Exception unused) {
            }
            Is.put(str, arrayList);
        }
        return arrayList;
    }

    private static Signature[] vDE(Context context, String str) {
        try {
            return context.getPackageManager().getPackageInfo(str, 64).signatures;
        } catch (Exception unused) {
            return null;
        }
    }

    public static String Is(Context context) {
        StringBuilder sb = new StringBuilder();
        ArrayList<String> Is2 = Is(context, "SHA1");
        if (!(Is2 == null || Is2.size() == 0)) {
            for (int i = 0; i < Is2.size(); i++) {
                sb.append(Is2.get(i));
                if (i < Is2.size() - 1) {
                    sb.append(",");
                }
            }
        }
        return sb.toString();
    }

    private static String Is(Signature signature, String str) {
        byte[] byteArray = signature.toByteArray();
        try {
            MessageDigest instance = MessageDigest.getInstance(str);
            if (instance == null) {
                return "error!";
            }
            byte[] digest = instance.digest(byteArray);
            StringBuilder sb = new StringBuilder();
            for (byte b2 : digest) {
                sb.append(Integer.toHexString((b2 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | PublisherCallbacks.NORMAL_FLOW).substring(1, 3).toUpperCase());
                sb.append(":");
            }
            return sb.substring(0, sb.length() - 1).toString();
        } catch (Exception unused) {
            return "error!";
        }
    }
}
