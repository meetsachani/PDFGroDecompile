package com.bytedance.sdk.openadsdk.utils;

import android.content.BroadcastReceiver;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.SystemClock;
import android.util.Log;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.core.uQ;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;

public class bTR {
    private static long Eq = 0;
    static int Is = -1;
    static float vDE;

    public static class Is {
        public final int Is;
        public final float vDE;

        public Is(int i, float f) {
            this.Is = i;
            this.vDE = f;
        }
    }

    private static void Is(Intent intent) {
        if (intent.getIntExtra("status", -1) == 2) {
            Is = 1;
        } else {
            Is = 0;
        }
        vDE = ((float) (intent.getIntExtra("level", -1) * 100)) / ((float) intent.getIntExtra("scale", -1));
    }

    @NonNull
    public static Is Is() {
        if (Eq == 0 || SystemClock.elapsedRealtime() - Eq > ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS) {
            Intent registerReceiver = uQ.Is().registerReceiver((BroadcastReceiver) null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            Log.d("BatteryDataWatcher", "obtainCurrentState: registerReceiver result is ".concat(String.valueOf(registerReceiver)));
            if (registerReceiver != null) {
                Is(registerReceiver);
                Eq = SystemClock.elapsedRealtime();
            }
        }
        return new Is(Is, vDE);
    }
}
