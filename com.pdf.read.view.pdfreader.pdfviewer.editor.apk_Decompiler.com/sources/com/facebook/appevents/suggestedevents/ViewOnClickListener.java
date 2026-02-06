package com.facebook.appevents.suggestedevents;

import android.os.Bundle;
import android.view.View;
import com.facebook.AccessToken;
import com.facebook.FacebookSdk;
import com.facebook.GraphRequest;
import com.facebook.appevents.BsUTWEAMAI;
import com.facebook.appevents.InternalAppEventsLogger;
import com.facebook.appevents.codeless.internal.ViewHierarchy;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.facebook.appevents.ml.ModelManager;
import com.facebook.internal.Utility;
import com.facebook.internal.instrument.crashshield.CrashShieldHandler;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;
import oOOO0O0O.o00ooOO.C3377HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oOo00.C8337OooOOo0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

public final class ViewOnClickListener implements View.OnClickListener {
    @NotNull
    private static final String API_ENDPOINT = "%s/suggested_events";
    @NotNull
    public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
    @NotNull
    public static final String OTHER_EVENT = "other";
    @NotNull
    private static final Set<Integer> viewsAttachedListener = new HashSet();
    @NotNull
    private final String activityName;
    @Nullable
    private final View.OnClickListener baseListener;
    @NotNull
    private final WeakReference<View> hostViewWeakReference;
    @NotNull
    private final WeakReference<View> rootViewWeakReference;

    public static final class Companion {
        public Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
        }

        public static void HISPj7KHQ7(String str, String str2, float[] fArr) {
            if (SuggestedEventsManager.isProductionEvents$facebook_core_release(str)) {
                new InternalAppEventsLogger(FacebookSdk.getApplicationContext()).logEventFromSE(str, str2);
            } else if (SuggestedEventsManager.isEligibleEvents$facebook_core_release(str)) {
                Bundle bundle = new Bundle();
                try {
                    bundle.putString("event_name", str);
                    JSONObject jSONObject = new JSONObject();
                    StringBuilder sb = new StringBuilder();
                    for (float append : fArr) {
                        sb.append(append);
                        sb.append(",");
                    }
                    jSONObject.put("dense", sb.toString());
                    jSONObject.put("button_text", str2);
                    bundle.putString(TtmlNode.TAG_METADATA, jSONObject.toString());
                    GraphRequest newPostRequest = GraphRequest.Companion.newPostRequest((AccessToken) null, String.format(Locale.US, ViewOnClickListener.API_ENDPOINT, Arrays.copyOf(new Object[]{FacebookSdk.getApplicationId()}, 1)), (JSONObject) null, (GraphRequest.Callback) null);
                    newPostRequest.setParameters(bundle);
                    newPostRequest.executeAndWait();
                } catch (JSONException unused) {
                }
            }
        }

        public static final /* synthetic */ void access$processPredictedResult(Companion companion, String str, String str2, float[] fArr) {
            companion.getClass();
            HISPj7KHQ7(str, str2, fArr);
        }

        public static final boolean access$queryHistoryAndProcess(Companion companion, String str, String str2) {
            companion.getClass();
            String queryEvent = PredictionHistoryManager.queryEvent(str);
            if (queryEvent == null) {
                return false;
            }
            if (!queryEvent.equals("other")) {
                Utility.runOnNonUiThread(new BsUTWEAMAI(queryEvent, str2, 1));
            }
            return true;
        }

        public final void attachListener$facebook_core_release(@NotNull View view, @NotNull View view2, @NotNull String str) {
            C8255OooO0o0.OooOOO0(view, "hostView");
            C8255OooO0o0.OooOOO0(view2, "rootView");
            C8255OooO0o0.OooOOO0(str, "activityName");
            int hashCode = view.hashCode();
            if (!ViewOnClickListener.access$getViewsAttachedListener$cp().contains(Integer.valueOf(hashCode))) {
                ViewHierarchy.setOnClickListener(view, new ViewOnClickListener(view, view2, str, (C8263OyIbF7L6XB) null));
                ViewOnClickListener.access$getViewsAttachedListener$cp().add(Integer.valueOf(hashCode));
            }
        }
    }

    public ViewOnClickListener(View view, View view2, String str, C8263OyIbF7L6XB oyIbF7L6XB) {
        this.baseListener = ViewHierarchy.getExistingOnClickListener(view);
        this.rootViewWeakReference = new WeakReference<>(view2);
        this.hostViewWeakReference = new WeakReference<>(view);
        String lowerCase = str.toLowerCase();
        C8255OooO0o0.OooOO0o(lowerCase, "this as java.lang.String).toLowerCase()");
        this.activityName = C8337OooOOo0.o00oO0o(lowerCase, "activity", "", false);
    }

    public static void HISPj7KHQ7(JSONObject jSONObject, String str, ViewOnClickListener viewOnClickListener, String str2) {
        Class<ViewOnClickListener> cls = ViewOnClickListener.class;
        if (!CrashShieldHandler.isObjectCrashing(cls)) {
            try {
                C8255OooO0o0.OooOOO0(str, "$buttonText");
                C8255OooO0o0.OooOOO0(viewOnClickListener, "this$0");
                try {
                    String lowerCase = Utility.getAppName(FacebookSdk.getApplicationContext()).toLowerCase();
                    C8255OooO0o0.OooOO0o(lowerCase, "this as java.lang.String).toLowerCase()");
                    float[] denseFeatures = FeatureExtractor.getDenseFeatures(jSONObject, lowerCase);
                    String textFeature = FeatureExtractor.getTextFeature(str, viewOnClickListener.activityName, lowerCase);
                    if (denseFeatures != null) {
                        String[] predict = ModelManager.predict(ModelManager.Task.MTML_APP_EVENT_PREDICTION, new float[][]{denseFeatures}, new String[]{textFeature});
                        if (predict != null) {
                            String str3 = predict[0];
                            PredictionHistoryManager.addPrediction(str2, str3);
                            if (!C8255OooO0o0.OooO0o(str3, "other")) {
                                Companion.access$processPredictedResult(Companion, str3, str, denseFeatures);
                            }
                        }
                    }
                } catch (Exception unused) {
                }
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, cls);
            }
        }
    }

    public static final /* synthetic */ Set access$getViewsAttachedListener$cp() {
        Class<ViewOnClickListener> cls = ViewOnClickListener.class;
        if (CrashShieldHandler.isObjectCrashing(cls)) {
            return null;
        }
        try {
            return viewsAttachedListener;
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, cls);
            return null;
        }
    }

    public static final void attachListener$facebook_core_release(@NotNull View view, @NotNull View view2, @NotNull String str) {
        Class<ViewOnClickListener> cls = ViewOnClickListener.class;
        if (!CrashShieldHandler.isObjectCrashing(cls)) {
            try {
                Companion.attachListener$facebook_core_release(view, view2, str);
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, cls);
            }
        }
    }

    public final void Wja3o2vx62() {
        if (!CrashShieldHandler.isObjectCrashing(this)) {
            try {
                View view = this.rootViewWeakReference.get();
                View view2 = this.hostViewWeakReference.get();
                if (view != null && view2 != null) {
                    try {
                        String textOfViewRecursively = SuggestedEventViewHierarchy.getTextOfViewRecursively(view2);
                        String pathID = PredictionHistoryManager.getPathID(view2, textOfViewRecursively);
                        if (pathID != null && !Companion.access$queryHistoryAndProcess(Companion, pathID, textOfViewRecursively)) {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("view", SuggestedEventViewHierarchy.getDictionaryOfView(view, view2));
                            jSONObject.put(ViewHierarchyConstants.SCREEN_NAME_KEY, this.activityName);
                            if (!CrashShieldHandler.isObjectCrashing(this)) {
                                try {
                                    Utility.runOnNonUiThread(new C3377HISPj7KHQ7(16, textOfViewRecursively, (Object) jSONObject, (Object) this, (Object) pathID));
                                } catch (Throwable th) {
                                    CrashShieldHandler.handleThrowable(th, this);
                                }
                            }
                        }
                    } catch (Exception unused) {
                    }
                }
            } catch (Throwable th2) {
                CrashShieldHandler.handleThrowable(th2, this);
            }
        }
    }

    public void onClick(@NotNull View view) {
        if (!CrashShieldHandler.isObjectCrashing(this)) {
            try {
                C8255OooO0o0.OooOOO0(view, "view");
                View.OnClickListener onClickListener = this.baseListener;
                if (onClickListener != null) {
                    onClickListener.onClick(view);
                }
                Wja3o2vx62();
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, this);
            }
        }
    }
}
