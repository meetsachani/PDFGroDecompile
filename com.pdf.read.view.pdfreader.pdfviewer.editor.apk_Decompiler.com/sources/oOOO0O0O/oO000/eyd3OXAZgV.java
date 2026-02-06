package oOOO0O0O.oO000;

import com.google.firebase.crashlytics.internal.common.IdManager;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.preferences.PreferenceHolder;
import java.math.BigDecimal;
import kotlin.Triple;
import oOOO0O0O.o0o0OOOO.C6290eyd3OXAZgV;
import oOOO0O0O.o0oOo0OO.C6355eyd3OXAZgV;
import oOOO0O0O.oO00000.Wja3o2vx62;
import oOOO0O0O.oO0OOooo.C7893HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

public final class eyd3OXAZgV {
    @Nullable
    private Triple<? extends BigDecimal, ? extends BigDecimal, ? extends BigDecimal> hltvUserData;

    /* JADX WARNING: type inference failed for: r1v11, types: [oOOO0O0O.oO00000.Wja3o2vx62, java.lang.Object] */
    public final void HISPj7KHQ7(long j, C6290eyd3OXAZgV eyd3oxazgv) {
        Triple<? extends BigDecimal, ? extends BigDecimal, ? extends BigDecimal> triple;
        BigDecimal valueOf = BigDecimal.valueOf(j);
        C8255OooO0o0.OooOO0o(valueOf, "valueOf(...)");
        PreferenceHolder preferenceHolder = PreferenceHolder.INSTANCE;
        BigDecimal add = new BigDecimal(preferenceHolder.getHltvUserSum()).add(valueOf);
        C8255OooO0o0.OooOO0o(add, "add(...)");
        preferenceHolder.setHltvUserSum(add.toPlainString());
        C6355eyd3OXAZgV eyd3oxazgv2 = new C6355eyd3OXAZgV(1, add, eyd3oxazgv);
        Triple<? extends BigDecimal, ? extends BigDecimal, ? extends BigDecimal> triple2 = this.hltvUserData;
        if (triple2 == null) {
            try {
                if (Wja3o2vx62.instance == null) {
                    Wja3o2vx62.instance = new Object();
                }
                Wja3o2vx62 HISPj7KHQ7 = Wja3o2vx62.instance;
                C8255OooO0o0.OooOO0(HISPj7KHQ7);
                String OooO0oo = HISPj7KHQ7.OooO0oo("hltv_user_segment");
                if (OooO0oo.length() > 0) {
                    JSONObject jSONObject = new JSONObject(OooO0oo);
                    BigDecimal bigDecimal = new BigDecimal(jSONObject.optString("l_segment", IdManager.DEFAULT_VERSION_NAME));
                    BigDecimal bigDecimal2 = BigDecimal.TEN;
                    triple = new Triple<>(bigDecimal.multiply(bigDecimal2.pow(6)), new BigDecimal(jSONObject.optString("m_segment", IdManager.DEFAULT_VERSION_NAME)).multiply(bigDecimal2.pow(6)), new BigDecimal(jSONObject.optString("h_segment", IdManager.DEFAULT_VERSION_NAME)).multiply(bigDecimal2.pow(6)));
                } else {
                    triple = null;
                }
                triple2 = triple;
            } catch (Exception e) {
                System.out.println(e.getMessage());
                triple2 = null;
            }
            if (triple2 != null) {
                this.hltvUserData = triple2;
            } else {
                triple2 = null;
            }
        }
        if (triple2 != null) {
            BigDecimal bigDecimal3 = (BigDecimal) triple2.component2();
            BigDecimal bigDecimal4 = (BigDecimal) triple2.component3();
            if (add.compareTo((BigDecimal) triple2.component1()) >= 0) {
                int i = C7893HISPj7KHQ7.HISPj7KHQ7;
                if (!((Boolean) C7893HISPj7KHQ7.Wja3o2vx62(Boolean.FALSE, "l_segment_event_triggered")).booleanValue()) {
                    eyd3oxazgv2.invoke("lltv_user", "l_segment_event_triggered");
                    return;
                }
            }
            if (add.compareTo(bigDecimal3) >= 0) {
                int i2 = C7893HISPj7KHQ7.HISPj7KHQ7;
                if (!((Boolean) C7893HISPj7KHQ7.Wja3o2vx62(Boolean.FALSE, "m_segment_event_triggered")).booleanValue()) {
                    eyd3oxazgv2.invoke("mltv_user", "m_segment_event_triggered");
                    return;
                }
            }
            if (add.compareTo(bigDecimal4) >= 0) {
                int i3 = C7893HISPj7KHQ7.HISPj7KHQ7;
                if (!((Boolean) C7893HISPj7KHQ7.Wja3o2vx62(Boolean.FALSE, "h_segment_event_triggered")).booleanValue()) {
                    eyd3oxazgv2.invoke("hltv_user", "h_segment_event_triggered");
                }
            }
        }
    }
}
