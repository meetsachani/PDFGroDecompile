package com.facebook.share.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import com.facebook.CallbackManager;
import com.facebook.FacebookButtonBase;
import com.facebook.FacebookCallback;
import com.facebook.FacebookSdk;
import com.facebook.share.Sharer;
import com.facebook.share.internal.ShareInternalUtility;
import com.facebook.share.model.ShareContent;
import oOOO0O0O.OooOoO0.C0463HISPj7KHQ7;
import oOOO0O0O.o000ooo0.OooOOO0;

public abstract class ShareButtonBase extends FacebookButtonBase {
    public static final /* synthetic */ int o0000OO0 = 0;
    private CallbackManager callbackManager;
    private boolean enabledExplicitlySet = false;
    private int requestCode = 0;
    private ShareContent shareContent;

    public ShareButtonBase(Context context, AttributeSet attributeSet, int i, String str, String str2) {
        super(context, attributeSet, i, str, str2);
        this.requestCode = isInEditMode() ? 0 : getDefaultRequestCode();
        setEnabled(false);
        this.enabledExplicitlySet = false;
    }

    public void eyd3OXAZgV(Context context, AttributeSet attributeSet, int i, int i2) {
        super.eyd3OXAZgV(context, attributeSet, i, i2);
        setInternalOnClickListener(getShareOnClickListener());
    }

    public CallbackManager getCallbackManager() {
        return this.callbackManager;
    }

    public abstract ShareDialog getDialog();

    public int getRequestCode() {
        return this.requestCode;
    }

    public ShareContent getShareContent() {
        return this.shareContent;
    }

    public View.OnClickListener getShareOnClickListener() {
        return new C0463HISPj7KHQ7(this, 7);
    }

    public void registerCallback(CallbackManager callbackManager2, FacebookCallback<Sharer.Result> facebookCallback, int i) {
        setRequestCode(i);
        registerCallback(callbackManager2, facebookCallback);
    }

    public void setEnabled(boolean z) {
        super.setEnabled(z);
        this.enabledExplicitlySet = true;
    }

    public void setRequestCode(int i) {
        if (!FacebookSdk.isFacebookRequestCode(i)) {
            this.requestCode = i;
            return;
        }
        throw new IllegalArgumentException(OooOOO0.SJowARcXwM("Request code ", i, " cannot be within the range reserved by the Facebook SDK."));
    }

    public void setShareContent(ShareContent shareContent2) {
        this.shareContent = shareContent2;
        if (!this.enabledExplicitlySet) {
            setEnabled(getDialog().canShow(getShareContent()));
            this.enabledExplicitlySet = false;
        }
    }

    public void registerCallback(CallbackManager callbackManager2, FacebookCallback<Sharer.Result> facebookCallback) {
        CallbackManager callbackManager3 = this.callbackManager;
        if (callbackManager3 == null) {
            this.callbackManager = callbackManager2;
        } else if (callbackManager3 != callbackManager2) {
            Log.w(ShareButtonBase.class.toString(), "You're registering a callback on a Facebook Share Button with two different callback managers. It's almost wrong and may cause unexpected results. Only the first callback manager will be used for handling activity result with androidx.");
        }
        ShareInternalUtility.registerSharerCallback(getRequestCode(), callbackManager2, facebookCallback);
    }
}
