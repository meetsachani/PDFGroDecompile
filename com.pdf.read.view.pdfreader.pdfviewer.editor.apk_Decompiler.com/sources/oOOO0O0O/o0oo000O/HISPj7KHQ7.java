package oOOO0O0O.o0OO000o;

import com.facebook.GraphRequest;
import com.facebook.GraphResponse;
import com.facebook.internal.instrument.InstrumentData;
import com.facebook.internal.instrument.anrreport.ANRHandler;
import com.facebook.internal.instrument.crashshield.CrashShieldHandler;
import com.ironsource.qt;
import java.util.List;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.json.JSONException;
import org.json.JSONObject;

public final /* synthetic */ class HISPj7KHQ7 implements GraphRequest.Callback {
    public final /* synthetic */ int HISPj7KHQ7;
    public final /* synthetic */ List Wja3o2vx62;

    public /* synthetic */ HISPj7KHQ7(List list, int i) {
        this.HISPj7KHQ7 = i;
        this.Wja3o2vx62 = list;
    }

    public final void onCompleted(GraphResponse graphResponse) {
        JSONObject jsonObject;
        JSONObject jsonObject2;
        List<InstrumentData> list = this.Wja3o2vx62;
        switch (this.HISPj7KHQ7) {
            case 0:
                ANRHandler aNRHandler = ANRHandler.INSTANCE;
                Class<ANRHandler> cls = ANRHandler.class;
                if (!CrashShieldHandler.isObjectCrashing(cls)) {
                    try {
                        C8255OooO0o0.OooOOO0(list, "$validReports");
                        C8255OooO0o0.OooOOO0(graphResponse, qt.n);
                        try {
                            if (graphResponse.getError() == null && (jsonObject = graphResponse.getJsonObject()) != null && jsonObject.getBoolean("success")) {
                                for (InstrumentData clear : list) {
                                    clear.clear();
                                }
                                return;
                            }
                            return;
                        } catch (JSONException unused) {
                            return;
                        }
                    } catch (Throwable th) {
                        CrashShieldHandler.handleThrowable(th, cls);
                        return;
                    }
                } else {
                    return;
                }
            default:
                C8255OooO0o0.OooOOO0(list, "$validReports");
                C8255OooO0o0.OooOOO0(graphResponse, qt.n);
                try {
                    if (graphResponse.getError() == null && (jsonObject2 = graphResponse.getJsonObject()) != null && jsonObject2.getBoolean("success")) {
                        for (InstrumentData clear2 : list) {
                            clear2.clear();
                        }
                        return;
                    }
                    return;
                } catch (JSONException unused2) {
                    return;
                }
        }
    }
}
