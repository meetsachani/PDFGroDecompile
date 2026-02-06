package com.moloco.sdk.internal.services.init;

import android.net.Uri;
import com.moloco.sdk.BuildConfig;
import com.moloco.sdk.C5000o00o0O;
import com.moloco.sdk.C5002o00ooo;
import com.moloco.sdk.C5003o0ooOO0;
import com.moloco.sdk.MetricsRequest$SDKInitFailureTrackingRequest$ClientError$ClientErrorTypes;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.o00O0O;
import com.moloco.sdk.o00Oo0;
import com.moloco.sdk.o00Ooo;
import com.moloco.sdk.o0ooOOo;
import com.moloco.sdk.oo000o;
import com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.HISPj7KHQ7;
import com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.eyd3OXAZgV;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import oOOO0O0O.oO0O0O.Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class OooO0O0 implements OyIbF7L6XB {
    public final eyd3OXAZgV HISPj7KHQ7;

    public OooO0O0(HISPj7KHQ7 hISPj7KHQ7) {
        C8255OooO0o0.OooOOO0(hISPj7KHQ7, "httpRequestClient");
        this.HISPj7KHQ7 = hISPj7KHQ7;
    }

    public static byte[] Wja3o2vx62(cWbN6pumKk cwbn6pumkk, long j) {
        MetricsRequest$SDKInitFailureTrackingRequest$ClientError$ClientErrorTypes metricsRequest$SDKInitFailureTrackingRequest$ClientError$ClientErrorTypes;
        C5003o0ooOO0 BsUTWEAMAI = o0ooOOo.BsUTWEAMAI();
        o00O0O DxDJysLV5r = oo000o.DxDJysLV5r();
        if (cwbn6pumkk instanceof BsUTWEAMAI) {
            o00Oo0 eyd3OXAZgV = o00Ooo.eyd3OXAZgV();
            switch (OooO00o.HISPj7KHQ7[((BsUTWEAMAI) cwbn6pumkk).HISPj7KHQ7.ordinal()]) {
                case 1:
                    metricsRequest$SDKInitFailureTrackingRequest$ClientError$ClientErrorTypes = MetricsRequest$SDKInitFailureTrackingRequest$ClientError$ClientErrorTypes.UNKNOWN;
                    break;
                case 2:
                    metricsRequest$SDKInitFailureTrackingRequest$ClientError$ClientErrorTypes = MetricsRequest$SDKInitFailureTrackingRequest$ClientError$ClientErrorTypes.HTTP_REQUEST_TIMEOUT;
                    break;
                case 3:
                    metricsRequest$SDKInitFailureTrackingRequest$ClientError$ClientErrorTypes = MetricsRequest$SDKInitFailureTrackingRequest$ClientError$ClientErrorTypes.HTTP_UKNOWN_HOST;
                    break;
                case 4:
                    metricsRequest$SDKInitFailureTrackingRequest$ClientError$ClientErrorTypes = MetricsRequest$SDKInitFailureTrackingRequest$ClientError$ClientErrorTypes.HTTP_SOCKET;
                    break;
                case 5:
                    metricsRequest$SDKInitFailureTrackingRequest$ClientError$ClientErrorTypes = MetricsRequest$SDKInitFailureTrackingRequest$ClientError$ClientErrorTypes.HTTP_SSL_ERROR;
                    break;
                case 6:
                    metricsRequest$SDKInitFailureTrackingRequest$ClientError$ClientErrorTypes = MetricsRequest$SDKInitFailureTrackingRequest$ClientError$ClientErrorTypes.ANDROID_WORK_MANAGER_ISSUE;
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
            eyd3OXAZgV.HISPj7KHQ7(metricsRequest$SDKInitFailureTrackingRequest$ClientError$ClientErrorTypes);
            DxDJysLV5r.HISPj7KHQ7((o00Ooo) eyd3OXAZgV.build());
        } else if (cwbn6pumkk instanceof R7N8DF4OVS) {
            C5000o00o0O eyd3OXAZgV2 = C5002o00ooo.eyd3OXAZgV();
            eyd3OXAZgV2.HISPj7KHQ7(((R7N8DF4OVS) cwbn6pumkk).HISPj7KHQ7);
            DxDJysLV5r.Wja3o2vx62((C5002o00ooo) eyd3OXAZgV2.build());
        }
        BsUTWEAMAI.HISPj7KHQ7((oo000o) DxDJysLV5r.build());
        BsUTWEAMAI.Wja3o2vx62(j);
        byte[] byteArray = ((o0ooOOo) BsUTWEAMAI.build()).toByteArray();
        C8255OooO0o0.OooOO0o(byteArray, "newBuilder().apply {\n   …  }.build().toByteArray()");
        return byteArray;
    }

    public final Unit HISPj7KHQ7(cWbN6pumKk cwbn6pumkk, long j) {
        try {
            if (cwbn6pumkk instanceof BsUTWEAMAI) {
                MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
                MolocoLogger.debug$default(molocoLogger, "InitTrackingApi", "Reporting InitTracking client failure: " + ((BsUTWEAMAI) cwbn6pumkk).HISPj7KHQ7, false, 4, (Object) null);
            } else if (cwbn6pumkk instanceof R7N8DF4OVS) {
                MolocoLogger molocoLogger2 = MolocoLogger.INSTANCE;
                MolocoLogger.debug$default(molocoLogger2, "InitTrackingApi", "Reporting InitTracking server failure: " + ((R7N8DF4OVS) cwbn6pumkk).HISPj7KHQ7, false, 4, (Object) null);
            }
            Uri build = Uri.parse(BuildConfig.MOLOCO_ENDPOINT_INIT_TRACKING).buildUpon().build();
            byte[] Wja3o2vx62 = Wja3o2vx62(cwbn6pumkk, j);
            eyd3OXAZgV eyd3oxazgv = this.HISPj7KHQ7;
            String uri = build.toString();
            C8255OooO0o0.OooOO0o(uri, "preparedUrl.toString()");
            eyd3oxazgv.HISPj7KHQ7(uri, Wja3o2vx62, Wja3o2vx62.Wja3o2vx62(), (String) null);
        } catch (Exception e) {
            MolocoLogger.error$default(MolocoLogger.INSTANCE, "InitTrackingApi", "Failed to send notifyFailure post request", e, false, 8, (Object) null);
        }
        return Unit.INSTANCE;
    }
}
