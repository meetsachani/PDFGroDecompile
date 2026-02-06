package com.facebook.share.internal;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.facebook.AccessTokenTracker;
import com.facebook.FacebookCallback;
import com.facebook.FacebookException;
import com.facebook.GraphRequest;
import com.facebook.GraphResponse;
import com.facebook.gamingservices.internal.TournamentShareDialogURIBuilder;
import com.facebook.internal.Utility;
import com.facebook.internal.Validate;
import com.facebook.internal.WorkQueue;
import com.facebook.share.Sharer;
import com.facebook.share.model.ShareVideo;
import com.facebook.share.model.ShareVideoContent;
import java.io.FileNotFoundException;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;
import oOOO0O0O.o0OO00Oo.BsUTWEAMAI;
import oOOO0O0O.o0OO00Oo.R7N8DF4OVS;
import org.json.JSONException;

public class VideoUploader {
    private static final String ERROR_BAD_SERVER_RESPONSE = "Unexpected error in server response";
    private static final String ERROR_UPLOAD = "Video upload failed";
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    private static final int MAX_RETRIES_PER_PHASE = 2;
    private static final String PARAM_DESCRIPTION = "description";
    private static final String PARAM_END_OFFSET = "end_offset";
    private static final String PARAM_FILE_SIZE = "file_size";
    private static final String PARAM_REF = "ref";
    private static final String PARAM_SESSION_ID = "upload_session_id";
    private static final String PARAM_START_OFFSET = "start_offset";
    private static final String PARAM_TITLE = "title";
    private static final String PARAM_UPLOAD_PHASE = "upload_phase";
    private static final String PARAM_VALUE_UPLOAD_FINISH_PHASE = "finish";
    private static final String PARAM_VALUE_UPLOAD_START_PHASE = "start";
    private static final String PARAM_VALUE_UPLOAD_TRANSFER_PHASE = "transfer";
    private static final String PARAM_VIDEO_FILE_CHUNK = "video_file_chunk";
    private static final String PARAM_VIDEO_ID = "video_id";
    private static final int RETRY_DELAY_BACK_OFF_FACTOR = 3;
    private static final int RETRY_DELAY_UNIT_MS = 5000;
    private static final String TAG = "VideoUploader";
    private static final int UPLOAD_QUEUE_MAX_CONCURRENT = 8;
    private static AccessTokenTracker accessTokenTracker;
    private static Handler handler;
    private static boolean initialized;
    private static Set<BsUTWEAMAI> pendingUploads = new HashSet();
    private static WorkQueue uploadQueue = new WorkQueue(8);

    public static void BsUTWEAMAI(FacebookException facebookException, String str, Object... objArr) {
        Log.e(TAG, String.format(Locale.ROOT, str, objArr), facebookException);
    }

    public static synchronized void DxDJysLV5r(BsUTWEAMAI bsUTWEAMAI, R7N8DF4OVS r7n8df4ovs) {
        synchronized (VideoUploader.class) {
            bsUTWEAMAI.OooO0o = uploadQueue.addActiveWorkItem(r7n8df4ovs);
        }
    }

    public static void HISPj7KHQ7() {
        synchronized (VideoUploader.class) {
            for (BsUTWEAMAI bsUTWEAMAI : pendingUploads) {
                bsUTWEAMAI.OooO0o0 = true;
            }
        }
    }

    public static synchronized void R7N8DF4OVS(ShareVideoContent shareVideoContent, String str, FacebookCallback facebookCallback, GraphRequest.OnProgressCallback onProgressCallback) {
        synchronized (VideoUploader.class) {
            try {
                if (!initialized) {
                    accessTokenTracker = new AccessTokenTracker();
                    initialized = true;
                }
                Validate.notNull(shareVideoContent, "videoContent");
                Validate.notNull(str, "graphNode");
                ShareVideo video = shareVideoContent.getVideo();
                Validate.notNull(video, "videoContent.video");
                Validate.notNull(video.getLocalUrl(), "videoContent.video.localUrl");
                BsUTWEAMAI bsUTWEAMAI = new BsUTWEAMAI(shareVideoContent, str, facebookCallback, onProgressCallback);
                BsUTWEAMAI.HISPj7KHQ7(bsUTWEAMAI);
                pendingUploads.add(bsUTWEAMAI);
                DxDJysLV5r(bsUTWEAMAI, new R7N8DF4OVS(bsUTWEAMAI, 0));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static Handler Wja3o2vx62() {
        Handler handler2;
        synchronized (VideoUploader.class) {
            try {
                if (handler == null) {
                    handler = new Handler(Looper.getMainLooper());
                }
                handler2 = handler;
            } catch (Throwable th) {
                throw th;
            }
        }
        return handler2;
    }

    public static void eyd3OXAZgV(BsUTWEAMAI bsUTWEAMAI, FacebookException facebookException, GraphResponse graphResponse, String str) {
        synchronized (VideoUploader.class) {
            pendingUploads.remove(bsUTWEAMAI);
        }
        Utility.closeQuietly(bsUTWEAMAI.OooO0O0);
        FacebookCallback facebookCallback = bsUTWEAMAI.cWbN6pumKk;
        if (facebookCallback != null) {
            if (facebookException != null) {
                ShareInternalUtility.invokeOnErrorCallback((FacebookCallback<Sharer.Result>) facebookCallback, facebookException);
            } else if (bsUTWEAMAI.OooO0o0) {
                ShareInternalUtility.invokeOnCancelCallback(facebookCallback);
            } else {
                ShareInternalUtility.invokeOnSuccessCallback(facebookCallback, str);
            }
        }
        if (bsUTWEAMAI.SJowARcXwM != null) {
            if (graphResponse != null) {
                try {
                    if (graphResponse.getJSONObject() != null) {
                        graphResponse.getJSONObject().put(PARAM_VIDEO_ID, str);
                    }
                } catch (JSONException unused) {
                }
            }
            bsUTWEAMAI.SJowARcXwM.onCompleted(graphResponse);
        }
    }

    public static synchronized void uploadAsync(ShareVideoContent shareVideoContent, String str, FacebookCallback<Sharer.Result> facebookCallback) throws FileNotFoundException {
        synchronized (VideoUploader.class) {
            R7N8DF4OVS(shareVideoContent, str, facebookCallback, (GraphRequest.OnProgressCallback) null);
        }
    }

    public static synchronized void uploadAsyncWithProgressCallback(ShareVideoContent shareVideoContent, GraphRequest.OnProgressCallback onProgressCallback) throws FileNotFoundException {
        synchronized (VideoUploader.class) {
            R7N8DF4OVS(shareVideoContent, TournamentShareDialogURIBuilder.f4084me, (FacebookCallback) null, onProgressCallback);
        }
    }

    public static synchronized void uploadAsyncWithProgressCallback(ShareVideoContent shareVideoContent, String str, GraphRequest.OnProgressCallback onProgressCallback) throws FileNotFoundException {
        synchronized (VideoUploader.class) {
            R7N8DF4OVS(shareVideoContent, str, (FacebookCallback) null, onProgressCallback);
        }
    }
}
