package oOOO0O0O.o0O0OOOo;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import oOOO0O0O.o0O0OOoO.C3798Wja3o2vx62;
import org.json.JSONObject;

public final class Wja3o2vx62 {
    private float Bm = -1.0f;
    private String Da;
    private int Dv = 307200;
    private double EM;
    private long Eq;
    private int ID = 0;
    private int Is;
    private double PLq;
    private String VH;
    private int YWK = 0;
    private String bTR;
    private int eAq;
    private String eV;
    private String nO;
    private String rJU;
    private int sWS = 0;
    private int uQ = 0;
    private int vDE;
    private int vZ;
    private int ySz = 1;

    public final int BsUTWEAMAI() {
        return this.vZ;
    }

    public final int DxDJysLV5r() {
        return this.sWS;
    }

    public final String HISPj7KHQ7() {
        if (TextUtils.isEmpty(this.nO)) {
            this.nO = C3798Wja3o2vx62.HISPj7KHQ7(this.bTR);
        }
        return this.nO;
    }

    public final String OooO() {
        return this.bTR;
    }

    public final void OooO00o(String str) {
        this.bTR = str;
    }

    public final int OooO0O0() {
        return this.ySz;
    }

    public final JSONObject OooO0OO() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("cover_height", this.Is);
            jSONObject.put("cover_url", this.rJU);
            jSONObject.put("cover_width", this.vDE);
            jSONObject.put(CampaignEx.JSON_NATIVE_VIDEO_ENDCARD, this.Da);
            jSONObject.put("file_hash", HISPj7KHQ7());
            jSONObject.put("resolution", this.eV);
            jSONObject.put("size", this.Eq);
            jSONObject.put("video_duration", this.EM);
            jSONObject.put(CampaignEx.JSON_KEY_VIDEO_URL, this.bTR);
            jSONObject.put("playable_download_url", this.VH);
            jSONObject.put("if_playable_loading_show", this.sWS);
            jSONObject.put("remove_loading_page_type", this.YWK);
            jSONObject.put("fallback_endcard_judge", this.eAq);
            jSONObject.put("video_preload_size", OooOo0o());
            jSONObject.put("reward_video_cached_type", this.uQ);
            jSONObject.put("execute_cached_type", this.ID);
            jSONObject.put("endcard_render", this.vZ);
            jSONObject.put("replay_time", this.ySz);
            jSONObject.put("play_speed_ratio", (double) this.Bm);
            double d = this.PLq;
            if (d > 0.0d) {
                jSONObject.put("start", d);
            }
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    public final int OooO0Oo() {
        return this.eAq;
    }

    public final void OooO0o(int i) {
        this.eAq = i;
    }

    public final void OooO0o0(double d) {
        this.EM = d;
    }

    public final void OooO0oO(long j) {
        this.Eq = j;
    }

    public final void OooO0oo(String str) {
        this.eV = str;
    }

    public final String OooOO0() {
        return this.eV;
    }

    public final void OooOO0O(int i) {
        this.YWK = i;
    }

    public final void OooOO0o(int i) {
        this.ID = i;
    }

    public final long OooOOO() {
        return this.Eq;
    }

    public final String OooOOO0() {
        return this.Da;
    }

    public final void OooOOOO(int i) {
        this.Dv = i;
    }

    public final void OooOOOo(String str) {
        this.VH = str;
    }

    public final String OooOOo() {
        return this.rJU;
    }

    public final boolean OooOOo0() {
        return this.uQ == 0;
    }

    public final void OooOOoo(int i) {
        this.ySz = Math.min(4, Math.max(1, i));
    }

    public final int OooOo() {
        return this.Is;
    }

    public final void OooOo0(int i) {
        this.uQ = i;
    }

    public final double OooOo00() {
        return this.EM;
    }

    public final void OooOo0O(String str) {
        this.nO = str;
    }

    public final int OooOo0o() {
        if (this.Dv < 0) {
            this.Dv = 307200;
        }
        long j = this.Eq;
        if (((long) this.Dv) > j) {
            this.Dv = (int) j;
        }
        return this.Dv;
    }

    public final void OooOoO(String str) {
        this.rJU = str;
    }

    public final void OooOoO0(int i) {
        this.Is = i;
    }

    public final String OooOoOO() {
        return this.VH;
    }

    public final int OooOoo0() {
        return this.YWK;
    }

    public final void OyIbF7L6XB(int i) {
        this.vDE = i;
    }

    public final void R7N8DF4OVS(int i) {
        this.vZ = i;
    }

    public final int SJowARcXwM() {
        return this.vDE;
    }

    public final float Wja3o2vx62() {
        return this.Bm;
    }

    public final void cWbN6pumKk(String str) {
        this.Da = str;
    }

    public final void eyd3OXAZgV(int i) {
        this.sWS = i;
    }
}
