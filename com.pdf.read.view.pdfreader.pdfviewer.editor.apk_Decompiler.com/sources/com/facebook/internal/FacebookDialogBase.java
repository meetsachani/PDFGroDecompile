package com.facebook.internal;

import android.app.Activity;
import android.util.Log;
import androidx.activity.result.HISPj7KHQ7;
import com.facebook.CallbackManager;
import com.facebook.FacebookCallback;
import com.facebook.FacebookDialog;
import com.facebook.FacebookException;
import com.facebook.FacebookSdk;
import com.ironsource.d9;
import java.util.Iterator;
import java.util.List;
import oOOO0O0O.Oooo0.OooO00o;
import oOOO0O0O.Oooo0O0.C0613Wja3o2vx62;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public abstract class FacebookDialogBase<CONTENT, RESULT> implements FacebookDialog<CONTENT, RESULT> {
    @NotNull
    public static final Object BASE_AUTOMATIC_MODE = new Object();
    @NotNull
    public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
    @NotNull
    private static final String TAG = "FacebookDialog";
    @Nullable
    private final Activity activity;
    @Nullable
    private CallbackManager callbackManager;
    @Nullable
    private final FragmentWrapper fragmentWrapper;
    @Nullable
    private List<? extends FacebookDialogBase<CONTENT, RESULT>.ModeHandler> modeHandlers;
    private int requestCodeField;

    public static final class Companion {
        public Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
        }
    }

    public abstract class ModeHandler {
        @NotNull
        private Object mode = FacebookDialogBase.BASE_AUTOMATIC_MODE;

        public ModeHandler(FacebookDialogBase facebookDialogBase) {
        }

        public abstract boolean canShow(CONTENT content, boolean z);

        @Nullable
        public abstract AppCall createAppCall(CONTENT content);

        @NotNull
        public Object getMode() {
            return this.mode;
        }

        public void setMode(@NotNull Object obj) {
            C8255OooO0o0.OooOOO0(obj, "<set-?>");
            this.mode = obj;
        }
    }

    public FacebookDialogBase(Activity activity2, int i) {
        C8255OooO0o0.OooOOO0(activity2, "activity");
        this.activity = activity2;
        this.fragmentWrapper = null;
        this.requestCodeField = i;
        this.callbackManager = null;
    }

    public abstract List BsUTWEAMAI();

    public final Activity DxDJysLV5r() {
        Activity activity2 = this.activity;
        if (activity2 != null) {
            return activity2;
        }
        FragmentWrapper fragmentWrapper2 = this.fragmentWrapper;
        if (fragmentWrapper2 != null) {
            return fragmentWrapper2.getActivity();
        }
        return null;
    }

    public final boolean HISPj7KHQ7(Object obj, Object obj2) {
        C8255OooO0o0.OooOOO0(obj2, d9.a.t);
        boolean z = obj2 == BASE_AUTOMATIC_MODE;
        if (this.modeHandlers == null) {
            this.modeHandlers = BsUTWEAMAI();
        }
        List<? extends FacebookDialogBase<CONTENT, RESULT>.ModeHandler> list = this.modeHandlers;
        C8255OooO0o0.OooOO0O(list, "null cannot be cast to non-null type kotlin.collections.List<com.facebook.internal.FacebookDialogBase.ModeHandler<CONTENT of com.facebook.internal.FacebookDialogBase, RESULT of com.facebook.internal.FacebookDialogBase>>");
        for (ModeHandler modeHandler : list) {
            if ((z || Utility.areObjectsEqual(modeHandler.getMode(), obj2)) && modeHandler.canShow(obj, false)) {
                return true;
            }
        }
        return false;
    }

    public abstract void R7N8DF4OVS(CallbackManagerImpl callbackManagerImpl, FacebookCallback facebookCallback);

    public final AppCall Wja3o2vx62(Object obj, Object obj2) {
        AppCall appCall;
        boolean z = obj2 == BASE_AUTOMATIC_MODE;
        if (this.modeHandlers == null) {
            this.modeHandlers = BsUTWEAMAI();
        }
        List<? extends FacebookDialogBase<CONTENT, RESULT>.ModeHandler> list = this.modeHandlers;
        C8255OooO0o0.OooOO0O(list, "null cannot be cast to non-null type kotlin.collections.List<com.facebook.internal.FacebookDialogBase.ModeHandler<CONTENT of com.facebook.internal.FacebookDialogBase, RESULT of com.facebook.internal.FacebookDialogBase>>");
        Iterator<? extends FacebookDialogBase<CONTENT, RESULT>.ModeHandler> it2 = list.iterator();
        while (true) {
            if (!it2.hasNext()) {
                appCall = null;
                break;
            }
            ModeHandler modeHandler = (ModeHandler) it2.next();
            if ((z || Utility.areObjectsEqual(modeHandler.getMode(), obj2)) && modeHandler.canShow(obj, true)) {
                try {
                    appCall = modeHandler.createAppCall(obj);
                    break;
                } catch (FacebookException e) {
                    AppCall eyd3OXAZgV = eyd3OXAZgV();
                    DialogPresenter.setupAppCallForValidationError(eyd3OXAZgV, e);
                    appCall = eyd3OXAZgV;
                }
            }
        }
        if (appCall != null) {
            return appCall;
        }
        AppCall eyd3OXAZgV2 = eyd3OXAZgV();
        DialogPresenter.setupAppCallForCannotShowError(eyd3OXAZgV2);
        return eyd3OXAZgV2;
    }

    /* JADX WARNING: Removed duplicated region for block: B:11:0x0031  */
    /* JADX WARNING: Removed duplicated region for block: B:13:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void cWbN6pumKk(android.content.Intent r4, int r5) {
        /*
            r3 = this;
            java.lang.String r0 = "intent"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r4, r0)
            android.app.Activity r0 = r3.DxDJysLV5r()
            boolean r1 = r0 instanceof oOOO0O0O.Oooo0.OooO00o
            if (r1 == 0) goto L_0x001e
            oOOO0O0O.Oooo0.OooO00o r0 = (oOOO0O0O.Oooo0.OooO00o) r0
            androidx.activity.result.HISPj7KHQ7 r0 = r0.getActivityResultRegistry()
            java.lang.String r1 = "activity as ActivityResu…r).activityResultRegistry"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, r1)
            com.facebook.CallbackManager r1 = r3.callbackManager
            com.facebook.internal.DialogPresenter.startActivityForResultWithAndroidX(r0, r1, r4, r5)
            goto L_0x002b
        L_0x001e:
            if (r0 == 0) goto L_0x0024
            r0.startActivityForResult(r4, r5)
            goto L_0x002b
        L_0x0024:
            com.facebook.internal.FragmentWrapper r0 = r3.fragmentWrapper
            if (r0 == 0) goto L_0x002d
            r0.startActivityForResult(r4, r5)
        L_0x002b:
            r4 = 0
            goto L_0x002f
        L_0x002d:
            java.lang.String r4 = "Failed to find Activity or Fragment to startActivityForResult "
        L_0x002f:
            if (r4 == 0) goto L_0x0041
            com.facebook.internal.Logger$Companion r5 = com.facebook.internal.Logger.Companion
            com.facebook.LoggingBehavior r0 = com.facebook.LoggingBehavior.DEVELOPER_ERRORS
            java.lang.Class r1 = r3.getClass()
            java.lang.String r1 = r1.getName()
            r2 = 6
            r5.log((com.facebook.LoggingBehavior) r0, (int) r2, (java.lang.String) r1, (java.lang.String) r4)
        L_0x0041:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.internal.FacebookDialogBase.cWbN6pumKk(android.content.Intent, int):void");
    }

    public boolean canShow(CONTENT content) {
        return HISPj7KHQ7(content, BASE_AUTOMATIC_MODE);
    }

    @NotNull
    public C0613Wja3o2vx62 createActivityResultContractForShowingDialog(@Nullable CallbackManager callbackManager2) {
        Object obj = BASE_AUTOMATIC_MODE;
        C8255OooO0o0.OooOOO0(obj, d9.a.t);
        return new FacebookDialogBase$createActivityResultContractForShowingDialog$1(this, obj, callbackManager2);
    }

    public abstract AppCall eyd3OXAZgV();

    @Nullable
    public final CallbackManager getCallbackManager$facebook_common_release() {
        return this.callbackManager;
    }

    public final int getRequestCode() {
        return this.requestCodeField;
    }

    public void registerCallback(@NotNull CallbackManager callbackManager2, @NotNull FacebookCallback<RESULT> facebookCallback) {
        C8255OooO0o0.OooOOO0(callbackManager2, "callbackManager");
        C8255OooO0o0.OooOOO0(facebookCallback, "callback");
        if (callbackManager2 instanceof CallbackManagerImpl) {
            CallbackManager callbackManager3 = this.callbackManager;
            if (callbackManager3 == null) {
                this.callbackManager = callbackManager2;
            } else if (callbackManager3 != callbackManager2) {
                Log.w(TAG, "You're registering a callback on a Facebook dialog with two different callback managers. It's almost wrong and may cause unexpected results. Only the first callback manager will be used for handling activity result with androidx.");
            }
            R7N8DF4OVS((CallbackManagerImpl) callbackManager2, facebookCallback);
            return;
        }
        throw new FacebookException("Unexpected CallbackManager, please use the provided Factory.");
    }

    public final void setCallbackManager(@Nullable CallbackManager callbackManager2) {
        this.callbackManager = callbackManager2;
    }

    public final void setCallbackManager$facebook_common_release(@Nullable CallbackManager callbackManager2) {
        this.callbackManager = callbackManager2;
    }

    public final void setRequestCode(int i) {
        if (!FacebookSdk.isFacebookRequestCode(i)) {
            this.requestCodeField = i;
            return;
        }
        throw new IllegalArgumentException(OooOOO0.SJowARcXwM("Request code ", i, " cannot be within the range reserved by the Facebook SDK.").toString());
    }

    public void show(CONTENT content) {
        showImpl(content, BASE_AUTOMATIC_MODE);
    }

    public void showImpl(Object obj, Object obj2) {
        C8255OooO0o0.OooOOO0(obj2, d9.a.t);
        AppCall Wja3o2vx62 = Wja3o2vx62(obj, obj2);
        if (Wja3o2vx62 == null) {
            Log.e(TAG, "No code path should ever result in a null appCall");
            if (!(!FacebookSdk.isDebugEnabled())) {
                throw new IllegalStateException("No code path should ever result in a null appCall".toString());
            }
        } else if (DxDJysLV5r() instanceof OooO00o) {
            Activity DxDJysLV5r = DxDJysLV5r();
            C8255OooO0o0.OooOO0O(DxDJysLV5r, "null cannot be cast to non-null type androidx.activity.result.ActivityResultRegistryOwner");
            HISPj7KHQ7 activityResultRegistry = ((OooO00o) DxDJysLV5r).getActivityResultRegistry();
            C8255OooO0o0.OooOO0o(activityResultRegistry, "registryOwner.activityResultRegistry");
            DialogPresenter.present(Wja3o2vx62, activityResultRegistry, this.callbackManager);
            Wja3o2vx62.setPending();
        } else {
            FragmentWrapper fragmentWrapper2 = this.fragmentWrapper;
            if (fragmentWrapper2 != null) {
                DialogPresenter.present(Wja3o2vx62, fragmentWrapper2);
                return;
            }
            Activity activity2 = this.activity;
            if (activity2 != null) {
                DialogPresenter.present(Wja3o2vx62, activity2);
            }
        }
    }

    public FacebookDialogBase(FragmentWrapper fragmentWrapper2, int i) {
        C8255OooO0o0.OooOOO0(fragmentWrapper2, "fragmentWrapper");
        this.fragmentWrapper = fragmentWrapper2;
        this.activity = null;
        this.requestCodeField = i;
        if (fragmentWrapper2.getActivity() == null) {
            throw new IllegalArgumentException("Cannot use a fragment that is not attached to an activity".toString());
        }
    }

    public void registerCallback(@NotNull CallbackManager callbackManager2, @NotNull FacebookCallback<RESULT> facebookCallback, int i) {
        C8255OooO0o0.OooOOO0(callbackManager2, "callbackManager");
        C8255OooO0o0.OooOOO0(facebookCallback, "callback");
        CallbackManager callbackManager3 = this.callbackManager;
        if (callbackManager3 == null) {
            this.callbackManager = callbackManager2;
        } else if (callbackManager3 != callbackManager2) {
            Log.w(TAG, "You're registering a callback on a Facebook dialog with two different callback managers. It's almost wrong and may cause unexpected results. Only the first callback manager will be used for handling activity result with androidx.");
        }
        setRequestCode(i);
        registerCallback(callbackManager2, facebookCallback);
    }

    public FacebookDialogBase(int i) {
        this.requestCodeField = i;
        this.activity = null;
        this.fragmentWrapper = null;
    }
}
