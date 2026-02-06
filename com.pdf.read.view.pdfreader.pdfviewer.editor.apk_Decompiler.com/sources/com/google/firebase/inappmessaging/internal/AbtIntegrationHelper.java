package com.google.firebase.inappmessaging.internal;

import com.google.firebase.abt.AbtException;
import com.google.firebase.abt.AbtExperimentInfo;
import com.google.firebase.abt.FirebaseABTesting;
import com.google.firebase.annotations.concurrent.Blocking;
import com.google.firebase.inappmessaging.ExperimentPayloadProto;
import com.google.firebase.inappmessaging.internal.injection.scopes.FirebaseAppScope;
import com.google.internal.firebase.inappmessaging.v1.CampaignProto$ThickContent$PayloadCase;
import java.util.ArrayList;
import java.util.Date;
import java.util.concurrent.Executor;
import oOOO0O0O.o0OOoooO.C4504eyd3OXAZgV;
import oOOO0O0O.o0o00oO.C5556R7N8DF4OVS;
import oOOO0O0O.o0o00oOO.C5567OooO0o;

@FirebaseAppScope
public class AbtIntegrationHelper {
    private final FirebaseABTesting abTesting;
    Executor executor;

    public AbtIntegrationHelper(FirebaseABTesting firebaseABTesting, @Blocking Executor executor2) {
        this.abTesting = firebaseABTesting;
        this.executor = executor2;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$setExperimentActive$1(ExperimentPayloadProto.ExperimentPayload experimentPayload) {
        try {
            Logging.logd("Updating active experiment: " + experimentPayload.toString());
            this.abTesting.reportActiveExperiment(new AbtExperimentInfo(experimentPayload.getExperimentId(), experimentPayload.getVariantId(), experimentPayload.getTriggerEvent(), new Date(experimentPayload.getExperimentStartTimeMillis()), experimentPayload.getTriggerTimeoutMillis(), experimentPayload.getTimeToLiveMillis()));
        } catch (AbtException e) {
            Logging.loge("Unable to set experiment as active with ABT, missing analytics?\n" + e.getMessage());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$updateRunningExperiments$0(ArrayList arrayList) {
        try {
            Logging.logd("Updating running experiments with: " + arrayList.size() + " experiments");
            this.abTesting.validateRunningExperiments(arrayList);
        } catch (AbtException e) {
            Logging.loge("Unable to register experiments with ABT, missing analytics?\n" + e.getMessage());
        }
    }

    public void setExperimentActive(ExperimentPayloadProto.ExperimentPayload experimentPayload) {
        this.executor.execute(new C4504eyd3OXAZgV(13, this, experimentPayload));
    }

    public void updateRunningExperiments(C5567OooO0o oooO0o) {
        ArrayList arrayList = new ArrayList();
        for (C5556R7N8DF4OVS r7n8df4ovs : oooO0o.BsUTWEAMAI()) {
            if (!r7n8df4ovs.DxDJysLV5r() && r7n8df4ovs.BsUTWEAMAI().equals(CampaignProto$ThickContent$PayloadCase.EXPERIMENTAL_PAYLOAD)) {
                ExperimentPayloadProto.ExperimentPayload R7N8DF4OVS = r7n8df4ovs.eyd3OXAZgV().R7N8DF4OVS();
                arrayList.add(new AbtExperimentInfo(R7N8DF4OVS.getExperimentId(), R7N8DF4OVS.getVariantId(), R7N8DF4OVS.getTriggerEvent(), new Date(R7N8DF4OVS.getExperimentStartTimeMillis()), R7N8DF4OVS.getTriggerTimeoutMillis(), R7N8DF4OVS.getTimeToLiveMillis()));
            }
        }
        if (!arrayList.isEmpty()) {
            this.executor.execute(new C4504eyd3OXAZgV(12, this, arrayList));
        }
    }
}
