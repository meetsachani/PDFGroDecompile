package com.google.android.gms.location;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Context;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApi;
import com.google.android.gms.common.api.internal.TaskApiCall;
import com.google.android.gms.tasks.Task;
import java.util.List;

public class GeofencingClient extends GoogleApi<Api.ApiOptions.NoOptions> {
    public static final /* synthetic */ int zza = 0;

    public GeofencingClient(@NonNull Activity activity) {
        super(activity, LocationServices.API, Api.ApiOptions.NO_OPTIONS, GoogleApi.Settings.DEFAULT_SETTINGS);
    }

    @NonNull
    public Task<Void> addGeofences(@NonNull GeofencingRequest geofencingRequest, @NonNull PendingIntent pendingIntent) {
        return doWrite(TaskApiCall.builder().run(new zzaq(geofencingRequest.zza(getContextAttributionTag()), pendingIntent)).setMethodKey(2424).build());
    }

    @NonNull
    public Task<Void> removeGeofences(@NonNull PendingIntent pendingIntent) {
        return doWrite(TaskApiCall.builder().run(new zzar(pendingIntent)).setMethodKey(2425).build());
    }

    public GeofencingClient(@NonNull Context context) {
        super(context, LocationServices.API, Api.ApiOptions.NO_OPTIONS, GoogleApi.Settings.DEFAULT_SETTINGS);
    }

    @NonNull
    public Task<Void> removeGeofences(@NonNull List<String> list) {
        return doWrite(TaskApiCall.builder().run(new zzas(list)).setMethodKey(2425).build());
    }
}
