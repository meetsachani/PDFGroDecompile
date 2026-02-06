package com.google.android.gms.location;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Context;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApi;
import com.google.android.gms.common.api.internal.TaskApiCall;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.tasks.Task;

public class ActivityRecognitionClient extends GoogleApi<Api.ApiOptions.NoOptions> {
    public static final /* synthetic */ int zza = 0;

    public ActivityRecognitionClient(@NonNull Activity activity) {
        super(activity, LocationServices.API, Api.ApiOptions.NO_OPTIONS, GoogleApi.Settings.DEFAULT_SETTINGS);
    }

    @NonNull
    public Task<Void> removeActivityTransitionUpdates(@NonNull PendingIntent pendingIntent) {
        return doWrite(TaskApiCall.builder().run(new zzg(pendingIntent)).setMethodKey(2406).build());
    }

    @NonNull
    public Task<Void> removeActivityUpdates(@NonNull PendingIntent pendingIntent) {
        return doWrite(TaskApiCall.builder().run(new zze(pendingIntent)).setMethodKey(2402).build());
    }

    @NonNull
    public Task<Void> removeSleepSegmentUpdates(@NonNull PendingIntent pendingIntent) {
        return doWrite(TaskApiCall.builder().run(new zzh(pendingIntent)).setMethodKey(2411).build());
    }

    @NonNull
    public Task<Void> requestActivityTransitionUpdates(@NonNull ActivityTransitionRequest activityTransitionRequest, @NonNull PendingIntent pendingIntent) {
        activityTransitionRequest.zza(getContextAttributionTag());
        return doWrite(TaskApiCall.builder().run(new zzf(activityTransitionRequest, pendingIntent)).setMethodKey(2405).build());
    }

    @NonNull
    public Task<Void> requestActivityUpdates(long j, @NonNull PendingIntent pendingIntent) {
        return doWrite(TaskApiCall.builder().run(new zzc(j, pendingIntent)).setMethodKey(2401).build());
    }

    @NonNull
    public Task<Void> requestSleepSegmentUpdates(@NonNull PendingIntent pendingIntent, @NonNull SleepSegmentRequest sleepSegmentRequest) {
        Preconditions.checkNotNull(pendingIntent, "PendingIntent must be specified.");
        return doRead(TaskApiCall.builder().run(new zzd(this, pendingIntent, sleepSegmentRequest)).setFeatures(zzu.zzb).setMethodKey(2410).build());
    }

    public ActivityRecognitionClient(@NonNull Context context) {
        super(context, LocationServices.API, Api.ApiOptions.NO_OPTIONS, GoogleApi.Settings.DEFAULT_SETTINGS);
    }
}
