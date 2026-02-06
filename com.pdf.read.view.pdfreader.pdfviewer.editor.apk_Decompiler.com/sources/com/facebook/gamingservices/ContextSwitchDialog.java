package com.facebook.gamingservices;

import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.Fragment;
import com.facebook.AccessToken;
import com.facebook.FacebookCallback;
import com.facebook.FacebookException;
import com.facebook.FacebookRequestError;
import com.facebook.GraphResponse;
import com.facebook.gamingservices.cloudgaming.CloudGameLoginHandler;
import com.facebook.gamingservices.cloudgaming.DaemonRequest;
import com.facebook.gamingservices.cloudgaming.internal.SDKMessageEnum;
import com.facebook.gamingservices.model.ContextSwitchContent;
import com.facebook.internal.AppCall;
import com.facebook.internal.CallbackManagerImpl;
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
import org.json.JSONException;
import org.json.JSONObject;

public final class ContextSwitchDialog extends FacebookDialogBase<ContextSwitchContent, Result> {
    @NotNull
    public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
    private static final int DEFAULT_REQUEST_CODE = CallbackManagerImpl.RequestCodeOffset.GamingContextSwitch.toRequestCode();
    @Nullable
    private FacebookCallback<Result> callback;

    public static final class Companion {
        public Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ContextSwitchDialog(@NotNull Activity activity) {
        super(activity, DEFAULT_REQUEST_CODE);
        C8255OooO0o0.OooOOO0(activity, "activity");
    }

    public static void SJowARcXwM(ContextSwitchDialog contextSwitchDialog, GraphResponse graphResponse) {
        Unit unit;
        C8255OooO0o0.OooOOO0(contextSwitchDialog, "this$0");
        FacebookCallback<Result> facebookCallback = contextSwitchDialog.callback;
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
        return OooOO0O.o00Ooo(new cWbN6pumKk(this), new SJowARcXwM(this));
    }

    public final void R7N8DF4OVS(CallbackManagerImpl callbackManagerImpl, FacebookCallback facebookCallback) {
        C8255OooO0o0.OooOOO0(callbackManagerImpl, "callbackManager");
        C8255OooO0o0.OooOOO0(facebookCallback, "callback");
        this.callback = facebookCallback;
        callbackManagerImpl.registerCallback(getRequestCode(), new HISPj7KHQ7(2, this, new ContextSwitchDialog$registerCallbackImpl$resultProcessor$1(facebookCallback)));
    }

    public final AppCall eyd3OXAZgV() {
        return new AppCall(getRequestCode(), (UUID) null, 2, (C8263OyIbF7L6XB) null);
    }

    public void showImpl(Object obj, Object obj2) {
        ContextSwitchContent contextSwitchContent = (ContextSwitchContent) obj;
        C8255OooO0o0.OooOOO0(contextSwitchContent, "content");
        C8255OooO0o0.OooOOO0(obj2, d9.a.t);
        if (CloudGameLoginHandler.isRunningInCloud()) {
            AccessToken currentAccessToken = AccessToken.Companion.getCurrentAccessToken();
            if (currentAccessToken == null || currentAccessToken.isExpired()) {
                throw new FacebookException("Attempted to open ContextSwitchContent with an invalid access token");
            }
            Wja3o2vx62 wja3o2vx62 = new Wja3o2vx62(this, 2);
            String contextID = contextSwitchContent.getContextID();
            if (contextID == null) {
                FacebookCallback<Result> facebookCallback = this.callback;
                if (facebookCallback != null) {
                    facebookCallback.onError(new FacebookException("Required string contextID not provided."));
                    return;
                }
                return;
            }
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("id", contextID);
                DaemonRequest.executeAsync((Context) DxDJysLV5r(), jSONObject, (DaemonRequest.Callback) wja3o2vx62, SDKMessageEnum.CONTEXT_SWITCH);
            } catch (JSONException unused) {
                FacebookCallback<Result> facebookCallback2 = this.callback;
                if (facebookCallback2 != null) {
                    facebookCallback2.onError(new FacebookException("Couldn't prepare Context Switch Dialog"));
                }
            }
        } else {
            super.showImpl(contextSwitchContent, obj2);
        }
    }

    public static final class Result {
        @Nullable
        private String contextID;

        public Result(@NotNull String str) {
            C8255OooO0o0.OooOOO0(str, "contextID");
            this.contextID = str;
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
    public ContextSwitchDialog(@NotNull Fragment fragment) {
        super(new FragmentWrapper(fragment), DEFAULT_REQUEST_CODE);
        C8255OooO0o0.OooOOO0(fragment, "fragment");
    }

    public boolean canShow(@NotNull ContextSwitchContent contextSwitchContent) {
        C8255OooO0o0.OooOOO0(contextSwitchContent, "content");
        if (CloudGameLoginHandler.isRunningInCloud() || new cWbN6pumKk(this).HISPj7KHQ7(contextSwitchContent)) {
            return true;
        }
        new SJowARcXwM(this);
        return true;
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ContextSwitchDialog(@NotNull android.app.Fragment fragment) {
        super(new FragmentWrapper(fragment), DEFAULT_REQUEST_CODE);
        C8255OooO0o0.OooOOO0(fragment, "fragment");
    }
}
