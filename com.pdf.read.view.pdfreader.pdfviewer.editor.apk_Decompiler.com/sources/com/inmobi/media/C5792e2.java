package com.inmobi.media;

import android.telephony.CellIdentityCdma;
import android.telephony.CellIdentityGsm;
import android.telephony.CellIdentityWcdma;
import android.telephony.CellInfo;
import android.telephony.CellInfoCdma;
import android.telephony.CellInfoGsm;
import android.telephony.CellInfoWcdma;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.inmobi.media.e2  reason: case insensitive filesystem */
public final class C5792e2 {
    public String a;

    /* renamed from: b  reason: collision with root package name */
    public int f4486b;
    public int c;

    public C5792e2() {
    }

    public static String a(String str, String str2, int i, int i2, int i3, int i4) {
        C8255OooO0o0.OooOOO0(str, "mcc");
        C8255OooO0o0.OooOOO0(str2, "mnc");
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append('#');
        sb.append(str2);
        sb.append('#');
        sb.append(i);
        sb.append('#');
        sb.append(i2);
        sb.append('#');
        Object obj = "";
        sb.append(i3 == -1 ? obj : Integer.valueOf(i3));
        sb.append('#');
        if (i4 != Integer.MAX_VALUE) {
            obj = Integer.valueOf(i4);
        }
        sb.append(obj);
        return sb.toString();
    }

    public C5792e2(CellInfo cellInfo, String str, String str2, int i) {
        C8255OooO0o0.OooOOO0(str, "mcc");
        C8255OooO0o0.OooOOO0(str2, "mnc");
        if (cellInfo instanceof CellInfoGsm) {
            this.c = i;
            CellInfoGsm cellInfoGsm = (CellInfoGsm) cellInfo;
            this.f4486b = cellInfoGsm.getCellSignalStrength().getDbm();
            CellIdentityGsm cellIdentity = cellInfoGsm.getCellIdentity();
            C8255OooO0o0.OooOO0o(cellIdentity, "getCellIdentity(...)");
            this.a = a(str, str2, cellIdentity.getLac(), cellIdentity.getCid(), -1, Integer.MAX_VALUE);
        } else if (cellInfo instanceof CellInfoCdma) {
            this.c = i;
            CellInfoCdma cellInfoCdma = (CellInfoCdma) cellInfo;
            this.f4486b = cellInfoCdma.getCellSignalStrength().getDbm();
            CellIdentityCdma cellIdentity2 = cellInfoCdma.getCellIdentity();
            C8255OooO0o0.OooOO0o(cellIdentity2, "getCellIdentity(...)");
            int systemId = cellIdentity2.getSystemId();
            int networkId = cellIdentity2.getNetworkId();
            int basestationId = cellIdentity2.getBasestationId();
            this.a = str + '#' + systemId + '#' + networkId + '#' + basestationId;
        } else if (cellInfo instanceof CellInfoWcdma) {
            this.c = i;
            CellInfoWcdma cellInfoWcdma = (CellInfoWcdma) cellInfo;
            this.f4486b = cellInfoWcdma.getCellSignalStrength().getDbm();
            CellIdentityWcdma cellIdentity3 = cellInfoWcdma.getCellIdentity();
            C8255OooO0o0.OooOO0o(cellIdentity3, "getCellIdentity(...)");
            this.a = a(str, str2, cellIdentity3.getLac(), cellIdentity3.getCid(), cellIdentity3.getPsc(), Integer.MAX_VALUE);
        }
    }

    public final JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("id", this.a);
            int i = this.f4486b;
            if (i != Integer.MAX_VALUE) {
                jSONObject.put("ss", i);
            }
            jSONObject.put("nt", this.c);
        } catch (JSONException unused) {
        }
        return jSONObject;
    }
}
