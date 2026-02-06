package oOOO0O0O.o00ooO0O;

import org.json.JSONObject;

/* renamed from: oOOO0O0O.o00ooO0O.OooO  reason: case insensitive filesystem */
public final class C3330OooO {
    private final int commitmentPaymentsCount;
    private final int subsequentCommitmentPaymentsCount;

    public C3330OooO(JSONObject jSONObject) {
        this.commitmentPaymentsCount = jSONObject.getInt("commitmentPaymentsCount");
        this.subsequentCommitmentPaymentsCount = jSONObject.optInt("subsequentCommitmentPaymentsCount");
    }
}
