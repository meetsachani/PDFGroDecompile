package com.facebook.gamingservices;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.facebook.AccessToken;
import com.facebook.FacebookCallback;
import com.facebook.FacebookException;
import com.facebook.FacebookRequestError;
import com.facebook.GraphResponse;
import com.facebook.gamingservices.cloudgaming.CloudGameLoginHandler;
import com.facebook.gamingservices.cloudgaming.DaemonRequest;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.facebook.gamingservices.cloudgaming.internal.SDKMessageEnum;
import com.facebook.gamingservices.model.ContextChooseContent;
import com.facebook.internal.AppCall;
import com.facebook.internal.CallbackManagerImpl;
import com.facebook.internal.CustomTabUtils;
import com.facebook.internal.FacebookDialogBase;
import com.facebook.internal.FragmentWrapper;
import com.ironsource.d9;
import com.ironsource.qt;
import java.util.List;
import java.util.UUID;
import kotlin.Unit;
import oOOO0O0O.oO0oO0.OooOO0O;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public final class ContextChooseDialog extends FacebookDialogBase<ContextChooseContent, Result> {
    @NotNull
    private static final String CONTEXT_CHOOSE_DIALOG = "context_choose";
    @NotNull
    public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
    private static final int DEFAULT_REQUEST_CODE = CallbackManagerImpl.RequestCodeOffset.GamingContextChoose.toRequestCode();
    @Nullable
    private FacebookCallback<Result> callback;

    public static final class Companion {
        public Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ContextChooseDialog(@NotNull Activity activity) {
        super(activity, DEFAULT_REQUEST_CODE);
        C8255OooO0o0.OooOOO0(activity, "activity");
    }

    public static void SJowARcXwM(ContextChooseDialog contextChooseDialog, GraphResponse graphResponse) {
        Unit unit;
        C8255OooO0o0.OooOOO0(contextChooseDialog, "this$0");
        FacebookCallback<Result> facebookCallback = contextChooseDialog.callback;
        if (facebookCallback != null) {
            FacebookRequestError error = graphResponse.getError();
            if (error != null) {
                facebookCallback.onError(new FacebookException(error.getErrorMessage()));
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit == null) {
                facebookCallback.onSuccess(new Result(graphResponse));
            }
        }
    }

    public final List BsUTWEAMAI() {
        return OooOO0O.o00Ooo(new DxDJysLV5r(this), new eyd3OXAZgV(this));
    }

    public final void R7N8DF4OVS(CallbackManagerImpl callbackManagerImpl, FacebookCallback facebookCallback) {
        C8255OooO0o0.OooOOO0(callbackManagerImpl, "callbackManager");
        C8255OooO0o0.OooOOO0(facebookCallback, "callback");
        this.callback = facebookCallback;
        callbackManagerImpl.registerCallback(getRequestCode(), new HISPj7KHQ7(0, this, new ContextChooseDialog$registerCallbackImpl$resultProcessor$1(facebookCallback)));
    }

    public final AppCall eyd3OXAZgV() {
        return new AppCall(getRequestCode(), (UUID) null, 2, (C8263OyIbF7L6XB) null);
    }

    public void showImpl(Object obj, Object obj2) {
        ContextChooseContent contextChooseContent = (ContextChooseContent) obj;
        C8255OooO0o0.OooOOO0(contextChooseContent, "content");
        C8255OooO0o0.OooOOO0(obj2, d9.a.t);
        if (CloudGameLoginHandler.isRunningInCloud()) {
            AccessToken currentAccessToken = AccessToken.Companion.getCurrentAccessToken();
            if (currentAccessToken == null || currentAccessToken.isExpired()) {
                throw new FacebookException("Attempted to open ContextChooseContent with an invalid access token");
            }
            Wja3o2vx62 wja3o2vx62 = new Wja3o2vx62(this, 0);
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("filters", contextChooseContent.getFilters());
                jSONObject.put(SDKConstants.PARAM_CONTEXT_MIN_SIZE, contextChooseContent.getMinSize());
                List<String> filters = contextChooseContent.getFilters();
                if (filters != null) {
                    JSONArray jSONArray = new JSONArray();
                    for (String put : filters) {
                        jSONArray.put(put);
                    }
                    jSONObject.put("filters", jSONArray);
                }
                DaemonRequest.executeAsync((Context) DxDJysLV5r(), jSONObject, (DaemonRequest.Callback) wja3o2vx62, SDKMessageEnum.CONTEXT_CHOOSE);
            } catch (JSONException unused) {
                FacebookCallback<Result> facebookCallback = this.callback;
                if (facebookCallback != null) {
                    facebookCallback.onError(new FacebookException("Couldn't prepare Context Choose Dialog"));
                }
            }
        } else {
            super.showImpl(contextChooseContent, obj2);
        }
    }

    public static final class Result {
        @Nullable
        private String contextID;

        public Result(@NotNull Bundle bundle) {
            C8255OooO0o0.OooOOO0(bundle, "results");
            this.contextID = bundle.getString("id");
        }

        @Nullable
        public final String getContextID() {
            return this.contextID;
        }

        public final void setContextID(@Nullable String str) {
            this.contextID = str;
        }

        public Result(@NotNull GraphResponse graphResponse) {
            JSONObject optJSONObject;
            C8255OooO0o0.OooOOO0(graphResponse, qt.n);
            try {
                JSONObject jSONObject = graphResponse.getJSONObject();
                if (jSONObject != null && (optJSONObject = jSONObject.optJSONObject("data")) != null) {
                    this.contextID = optJSONObject.getString("id");
                }
            } catch (JSONException unused) {
                this.contextID = null;
            }
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ContextChooseDialog(@NotNull Fragment fragment) {
        super(new FragmentWrapper(fragment), DEFAULT_REQUEST_CODE);
        C8255OooO0o0.OooOOO0(fragment, "fragment");
    }

    public boolean canShow(@NotNull ContextChooseContent contextChooseContent) {
        C8255OooO0o0.OooOOO0(contextChooseContent, "content");
        if (!CloudGameLoginHandler.isRunningInCloud() && !new DxDJysLV5r(this).HISPj7KHQ7(contextChooseContent)) {
            new eyd3OXAZgV(this);
            return CustomTabUtils.getChromePackage() != null;
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ContextChooseDialog(@NotNull android.app.Fragment fragment) {
        super(new FragmentWrapper(fragment), DEFAULT_REQUEST_CODE);
        C8255OooO0o0.OooOOO0(fragment, "fragment");
    }
}
