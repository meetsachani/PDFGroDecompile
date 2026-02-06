package com.bytedance.sdk.openadsdk.YWK;

import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.ySz;
import com.ironsource.m5;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

public class Is implements Comparable<Is> {
    private long Bm;
    private final ArrayList<Long> Da = new ArrayList<>();
    private final ArrayList<Long> EM = new ArrayList<>();
    private int Eq;
    private final ArrayList<Long> Is = new ArrayList<>();
    private int PLq = 0;
    private final HashMap<String, vDE> VH = new HashMap<>();
    private int bTR;
    private final HashMap<String, vDE> eAq = new HashMap<>();
    private int eV;
    private int nO = 0;
    private final ArrayList<Long> rJU = new ArrayList<>();
    private final ArrayList<String> sWS = new ArrayList<>();
    private final String vDE;
    private int vZ = 0;

    public Is(String str) {
        this.vDE = str;
    }

    private void vDE(@NonNull JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        int i;
        int i2;
        int i3;
        long j;
        HashSet hashSet;
        HashSet hashSet2;
        HashSet hashSet3;
        JSONObject jSONObject3 = jSONObject;
        JSONObject jSONObject4 = jSONObject2;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        int[] eAq2 = com.bytedance.sdk.openadsdk.rJU.Is.Is().eAq();
        long j2 = ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS;
        if (eAq2 != null) {
            int i4 = 0;
            while (i4 < eAq2.length) {
                int i5 = eAq2[i4];
                long j3 = elapsedRealtime - (((long) i5) * j2);
                Iterator<String> it2 = this.eAq.keySet().iterator();
                long j4 = 0;
                while (it2.hasNext()) {
                    String next = it2.next();
                    Iterator<String> it3 = it2;
                    vDE vde = this.eAq.get(next);
                    if (vde != null) {
                        long Is2 = vde.Is(j3, elapsedRealtime);
                        j4 += Is2;
                        if (Is2 <= 0 && i4 == eAq2.length - 1) {
                            hashSet4.add(next);
                        }
                    }
                    it2 = it3;
                }
                if (j4 != 0) {
                    jSONObject3.put("lp_stay_t_".concat(String.valueOf(i5)), j4);
                    hashSet3 = hashSet4;
                    hashSet2 = hashSet5;
                    long optInt = ((long) jSONObject4.optInt("lp_stay_t_".concat(String.valueOf(i5)))) + j4;
                    if (optInt != 0) {
                        jSONObject4.put("lp_stay_t_".concat(String.valueOf(i5)), optInt);
                    }
                } else {
                    hashSet3 = hashSet4;
                    hashSet2 = hashSet5;
                }
                i4++;
                hashSet4 = hashSet3;
                hashSet5 = hashSet2;
                j2 = ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS;
            }
        }
        HashSet hashSet6 = hashSet4;
        HashSet hashSet7 = hashSet5;
        int[] vZ2 = com.bytedance.sdk.openadsdk.rJU.Is.Is().vZ();
        if (vZ2 != null) {
            int i6 = 0;
            while (i6 < vZ2.length) {
                int i7 = vZ2[i6];
                long j5 = elapsedRealtime - (((long) i7) * ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS);
                Iterator<String> it4 = this.VH.keySet().iterator();
                int i8 = 0;
                long j6 = 0;
                while (it4.hasNext()) {
                    String next2 = it4.next();
                    Iterator<String> it5 = it4;
                    vDE vde2 = this.VH.get(next2);
                    if (vde2 != null) {
                        long Is3 = vde2.Is(j5, elapsedRealtime);
                        j6 += Is3;
                        if (Is3 > 20000) {
                            i8++;
                        }
                        if (Is3 <= 0 && i6 == vZ2.length - 1) {
                            hashSet = hashSet7;
                            hashSet.add(next2);
                            hashSet7 = hashSet;
                            it4 = it5;
                        }
                    }
                    hashSet = hashSet7;
                    hashSet7 = hashSet;
                    it4 = it5;
                }
                HashSet hashSet8 = hashSet7;
                if (j6 != 0) {
                    jSONObject3.put("v_stay_t_".concat(String.valueOf(i7)), j6);
                    j = elapsedRealtime;
                    long optInt2 = ((long) jSONObject4.optInt("v_stay_t_".concat(String.valueOf(i7)))) + j6;
                    if (optInt2 != 0) {
                        jSONObject4.put("v_stay_t_".concat(String.valueOf(i7)), optInt2);
                    }
                } else {
                    j = elapsedRealtime;
                }
                if (i8 != 0) {
                    jSONObject3.put("v_20s_play_c_".concat(String.valueOf(i7)), i8);
                    int optInt3 = jSONObject4.optInt("v_20s_play_c_".concat(String.valueOf(i7))) + i8;
                    if (optInt3 != 0) {
                        jSONObject4.put("v_20s_play_c_".concat(String.valueOf(i7)), optInt3);
                    }
                }
                i6++;
                hashSet7 = hashSet8;
                elapsedRealtime = j;
            }
        }
        HashSet hashSet9 = hashSet7;
        if (!hashSet6.isEmpty()) {
            Iterator it6 = hashSet6.iterator();
            while (it6.hasNext()) {
                this.eAq.remove((String) it6.next());
            }
        }
        if (!hashSet9.isEmpty()) {
            Iterator it7 = hashSet9.iterator();
            while (it7.hasNext()) {
                this.VH.remove((String) it7.next());
            }
        }
        if (com.bytedance.sdk.openadsdk.rJU.Is.Is().sWS() && (i3 = this.nO) != 0) {
            jSONObject3.put("v_stay_t_s", i3);
            int optInt4 = jSONObject4.optInt("v_stay_t_s") + this.nO;
            if (optInt4 != 0) {
                jSONObject4.put("v_stay_t_s", optInt4);
            }
        }
        if (com.bytedance.sdk.openadsdk.rJU.Is.Is().Bm() && (i2 = this.vZ) != 0) {
            jSONObject3.put("lp_stay_t_s", i2);
            int optInt5 = jSONObject4.optInt("lp_stay_t_s") + this.vZ;
            if (optInt5 != 0) {
                jSONObject4.put("lp_stay_t_s", optInt5);
            }
        }
        if (com.bytedance.sdk.openadsdk.rJU.Is.Is().uQ() && (i = this.PLq) != 0) {
            jSONObject3.put("v_30p_play_c_s", i);
            int optInt6 = jSONObject4.optInt("v_30p_play_c_s") + this.PLq;
            if (optInt6 != 0) {
                jSONObject4.put("v_30p_play_c_s", optInt6);
            }
        }
    }

    public void Is(@NonNull String str, @Nullable String str2) {
        vDE vde;
        vDE vde2;
        vDE vde3;
        vDE vde4;
        vDE vde5;
        vDE vde6;
        str.getClass();
        char c = 65535;
        switch (str.hashCode()) {
            case -1908685858:
                if (str.equals("landingContinue")) {
                    c = 0;
                    break;
                }
                break;
            case -1769688545:
                if (str.equals("landingPause")) {
                    c = 1;
                    break;
                }
                break;
            case -1766371189:
                if (str.equals("landingStart")) {
                    c = 2;
                    break;
                }
                break;
            case -1643912491:
                if (str.equals("feed_over")) {
                    c = 3;
                    break;
                }
                break;
            case -1643892427:
                if (str.equals("feed_play")) {
                    c = 4;
                    break;
                }
                break;
            case 3529469:
                if (str.equals(m5.v)) {
                    c = 5;
                    break;
                }
                break;
            case 94750088:
                if (str.equals("click")) {
                    c = 6;
                    break;
                }
                break;
            case 533457448:
                if (str.equals("feed_continue")) {
                    c = 7;
                    break;
                }
                break;
            case 566194974:
                if (str.equals("feed_break")) {
                    c = 8;
                    break;
                }
                break;
            case 578633749:
                if (str.equals("feed_pause")) {
                    c = 9;
                    break;
                }
                break;
            case 695109002:
                if (str.equals("landingFinish")) {
                    c = 10;
                    break;
                }
                break;
            case 702698279:
                if (str.equals("videoPercent30")) {
                    c = 11;
                    break;
                }
                break;
            case 1338624943:
                if (str.equals("videoForceBreak")) {
                    c = 12;
                    break;
                }
                break;
            case 1671642405:
                if (str.equals("dislike")) {
                    c = 13;
                    break;
                }
                break;
            case 1912965437:
                if (str.equals("play_error")) {
                    c = 14;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                if (!TextUtils.isEmpty(str2) && (vde = this.eAq.get(str2)) != null) {
                    vde.EM(SystemClock.elapsedRealtime());
                    return;
                }
                return;
            case 1:
                if (!TextUtils.isEmpty(str2) && (vde2 = this.eAq.get(str2)) != null) {
                    vde2.Eq(SystemClock.elapsedRealtime());
                    return;
                }
                return;
            case 2:
                if (!TextUtils.isEmpty(str2) && this.eAq.get(str2) == null) {
                    vDE vde7 = new vDE();
                    this.eAq.put(str2, vde7);
                    vde7.Is(SystemClock.elapsedRealtime());
                    return;
                }
                return;
            case 3:
            case 8:
            case 12:
            case 14:
                if (!TextUtils.isEmpty(str2) && (vde3 = this.VH.get(str2)) != null && vde3.Is() != vDE.eV) {
                    vde3.vDE(SystemClock.elapsedRealtime());
                    if (com.bytedance.sdk.openadsdk.rJU.Is.Is().sWS()) {
                        this.nO = (int) (vde3.Is(this.Bm, SystemClock.elapsedRealtime()) + ((long) this.nO));
                        return;
                    }
                    return;
                }
                return;
            case 4:
                this.rJU.add(Long.valueOf(SystemClock.elapsedRealtime()));
                if (com.bytedance.sdk.openadsdk.rJU.Is.Is().Da()) {
                    this.bTR++;
                }
                if (!TextUtils.isEmpty(str2) && this.VH.get(str2) == null) {
                    vDE vde8 = new vDE();
                    this.VH.put(str2, vde8);
                    vde8.Is(SystemClock.elapsedRealtime());
                    return;
                }
                return;
            case 5:
                this.Is.add(Long.valueOf(SystemClock.elapsedRealtime()));
                if (com.bytedance.sdk.openadsdk.rJU.Is.Is().rJU()) {
                    this.Eq++;
                    return;
                }
                return;
            case 6:
                if (!this.sWS.contains(str2)) {
                    if (this.sWS.size() > 50) {
                        this.sWS.subList(0, 25).clear();
                    }
                    this.sWS.add(str2);
                    this.EM.add(Long.valueOf(SystemClock.elapsedRealtime()));
                    if (com.bytedance.sdk.openadsdk.rJU.Is.Is().bTR()) {
                        this.eV++;
                        return;
                    }
                    return;
                }
                return;
            case 7:
                if (!TextUtils.isEmpty(str2) && (vde4 = this.VH.get(str2)) != null) {
                    vde4.EM(SystemClock.elapsedRealtime());
                    return;
                }
                return;
            case 9:
                if (!TextUtils.isEmpty(str2) && (vde5 = this.VH.get(str2)) != null) {
                    vde5.Eq(SystemClock.elapsedRealtime());
                    return;
                }
                return;
            case 10:
                if (!TextUtils.isEmpty(str2) && (vde6 = this.eAq.get(str2)) != null && vde6.Is() != vDE.eV) {
                    vde6.vDE(SystemClock.elapsedRealtime());
                    if (com.bytedance.sdk.openadsdk.rJU.Is.Is().Bm()) {
                        this.vZ = (int) (vde6.Is(this.Bm, SystemClock.elapsedRealtime()) + ((long) this.vZ));
                        return;
                    }
                    return;
                }
                return;
            case 11:
                if (com.bytedance.sdk.openadsdk.rJU.Is.Is().uQ()) {
                    this.PLq++;
                    return;
                }
                return;
            case 13:
                this.Da.add(Long.valueOf(SystemClock.elapsedRealtime()));
                return;
            default:
                return;
        }
    }

    public JSONObject Is(JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        try {
            Is(jSONObject2, jSONObject);
            vDE(jSONObject2, jSONObject);
        } catch (Throwable th) {
            ySz.Eq(th.getMessage(), new Object[0]);
        }
        return jSONObject2;
    }

    public String vDE() {
        return this.vDE;
    }

    private void Is(String str, JSONObject jSONObject, ArrayList<Long> arrayList, int[] iArr, long j, JSONObject jSONObject2) throws JSONException {
        String str2 = str;
        ArrayList<Long> arrayList2 = arrayList;
        JSONObject jSONObject3 = jSONObject2;
        int size = arrayList.size() - 1;
        int i = 0;
        for (int i2 : iArr) {
            long j2 = j - (((long) i2) * ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS);
            while (size >= 0 && arrayList2.get(size).longValue() >= j2) {
                i++;
                size--;
            }
            if (i != 0) {
                jSONObject.put(str + i2, i);
                int optInt = jSONObject3.optInt(str + i2) + i;
                if (optInt != 0) {
                    jSONObject3.put(str + i2, optInt);
                }
            } else {
                JSONObject jSONObject4 = jSONObject;
            }
        }
        while (size >= 0) {
            arrayList2.remove(0);
            size--;
        }
    }

    private void Is(@NonNull JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        int i;
        int i2;
        int i3;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        JSONObject jSONObject3 = jSONObject;
        long j = elapsedRealtime;
        JSONObject jSONObject4 = jSONObject2;
        Is("show_c_", jSONObject3, this.Is, com.bytedance.sdk.openadsdk.rJU.Is.Is().VH(), j, jSONObject4);
        Is("click_c_", jSONObject3, this.EM, com.bytedance.sdk.openadsdk.rJU.Is.Is().nO(), j, jSONObject4);
        Is("v_play_c_", jSONObject3, this.rJU, com.bytedance.sdk.openadsdk.rJU.Is.Is().PLq(), j, jSONObject4);
        Is("dislike_c_", jSONObject3, this.Da, com.bytedance.sdk.openadsdk.rJU.Is.Is().YWK(), j, jSONObject4);
        if (com.bytedance.sdk.openadsdk.rJU.Is.Is().rJU() && (i3 = this.Eq) != 0) {
            jSONObject.put("show_c_s", i3);
            int optInt = jSONObject2.optInt("show_c_s") + this.Eq;
            if (optInt != 0) {
                jSONObject2.put("show_c_s", optInt);
            }
        }
        if (com.bytedance.sdk.openadsdk.rJU.Is.Is().bTR() && (i2 = this.eV) != 0) {
            jSONObject.put("click_c_s", i2);
            int optInt2 = jSONObject2.optInt("click_c_s") + this.eV;
            if (optInt2 != 0) {
                jSONObject2.put("click_c_s", optInt2);
            }
        }
        if (com.bytedance.sdk.openadsdk.rJU.Is.Is().Da() && (i = this.bTR) != 0) {
            jSONObject.put("v_play_c_s", i);
            int optInt3 = jSONObject2.optInt("v_play_c_s") + this.bTR;
            if (optInt3 != 0) {
                jSONObject2.put("v_play_c_s", optInt3);
            }
        }
    }

    public void Is() {
        this.Bm = SystemClock.elapsedRealtime();
        this.PLq = 0;
        this.eV = 0;
        this.Eq = 0;
        this.vZ = 0;
        this.nO = 0;
        this.bTR = 0;
    }

    /* renamed from: Is */
    public int compareTo(Is is) {
        return is.Eq - this.Eq;
    }
}
