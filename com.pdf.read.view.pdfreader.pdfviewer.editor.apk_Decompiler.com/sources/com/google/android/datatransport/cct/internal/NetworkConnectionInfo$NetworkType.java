package com.google.android.datatransport.cct.internal;

import android.util.SparseArray;
import androidx.annotation.Nullable;

public enum NetworkConnectionInfo$NetworkType {
    MOBILE(0),
    WIFI(1),
    MOBILE_MMS(2),
    MOBILE_SUPL(3),
    MOBILE_DUN(4),
    MOBILE_HIPRI(5),
    WIMAX(6),
    BLUETOOTH(7),
    DUMMY(8),
    ETHERNET(9),
    MOBILE_FOTA(10),
    MOBILE_IMS(11),
    MOBILE_CBS(12),
    WIFI_P2P(13),
    MOBILE_IA(14),
    MOBILE_EMERGENCY(15),
    PROXY(16),
    VPN(17),
    NONE(-1);
    
    private static final SparseArray<NetworkConnectionInfo$NetworkType> valueMap = null;
    private final int value;

    static {
        NetworkConnectionInfo$NetworkType networkConnectionInfo$NetworkType;
        NetworkConnectionInfo$NetworkType networkConnectionInfo$NetworkType2;
        NetworkConnectionInfo$NetworkType networkConnectionInfo$NetworkType3;
        NetworkConnectionInfo$NetworkType networkConnectionInfo$NetworkType4;
        NetworkConnectionInfo$NetworkType networkConnectionInfo$NetworkType5;
        NetworkConnectionInfo$NetworkType networkConnectionInfo$NetworkType6;
        NetworkConnectionInfo$NetworkType networkConnectionInfo$NetworkType7;
        NetworkConnectionInfo$NetworkType networkConnectionInfo$NetworkType8;
        NetworkConnectionInfo$NetworkType networkConnectionInfo$NetworkType9;
        NetworkConnectionInfo$NetworkType networkConnectionInfo$NetworkType10;
        NetworkConnectionInfo$NetworkType networkConnectionInfo$NetworkType11;
        NetworkConnectionInfo$NetworkType networkConnectionInfo$NetworkType12;
        NetworkConnectionInfo$NetworkType networkConnectionInfo$NetworkType13;
        NetworkConnectionInfo$NetworkType networkConnectionInfo$NetworkType14;
        NetworkConnectionInfo$NetworkType networkConnectionInfo$NetworkType15;
        NetworkConnectionInfo$NetworkType networkConnectionInfo$NetworkType16;
        NetworkConnectionInfo$NetworkType networkConnectionInfo$NetworkType17;
        NetworkConnectionInfo$NetworkType networkConnectionInfo$NetworkType18;
        NetworkConnectionInfo$NetworkType networkConnectionInfo$NetworkType19;
        SparseArray<NetworkConnectionInfo$NetworkType> sparseArray = new SparseArray<>();
        valueMap = sparseArray;
        sparseArray.put(0, networkConnectionInfo$NetworkType14);
        sparseArray.put(1, networkConnectionInfo$NetworkType11);
        sparseArray.put(2, networkConnectionInfo$NetworkType8);
        sparseArray.put(3, networkConnectionInfo$NetworkType5);
        sparseArray.put(4, networkConnectionInfo$NetworkType2);
        sparseArray.put(5, networkConnectionInfo$NetworkType);
        sparseArray.put(6, networkConnectionInfo$NetworkType3);
        sparseArray.put(7, networkConnectionInfo$NetworkType4);
        sparseArray.put(8, networkConnectionInfo$NetworkType6);
        sparseArray.put(9, networkConnectionInfo$NetworkType7);
        sparseArray.put(10, networkConnectionInfo$NetworkType9);
        sparseArray.put(11, networkConnectionInfo$NetworkType10);
        sparseArray.put(12, networkConnectionInfo$NetworkType12);
        sparseArray.put(13, networkConnectionInfo$NetworkType13);
        sparseArray.put(14, networkConnectionInfo$NetworkType15);
        sparseArray.put(15, networkConnectionInfo$NetworkType16);
        sparseArray.put(16, networkConnectionInfo$NetworkType18);
        sparseArray.put(17, networkConnectionInfo$NetworkType17);
        sparseArray.put(-1, networkConnectionInfo$NetworkType19);
    }

    private NetworkConnectionInfo$NetworkType(int i) {
        this.value = i;
    }

    @Nullable
    public static NetworkConnectionInfo$NetworkType forNumber(int i) {
        return valueMap.get(i);
    }

    public int getValue() {
        return this.value;
    }
}
