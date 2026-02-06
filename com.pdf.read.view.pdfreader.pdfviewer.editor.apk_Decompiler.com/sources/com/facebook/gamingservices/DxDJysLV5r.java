package com.facebook.gamingservices;

import android.app.Activity;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import com.facebook.AccessToken;
import com.facebook.FacebookSdk;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.facebook.gamingservices.model.ContextChooseContent;
import com.facebook.internal.AppCall;
import com.facebook.internal.FacebookDialogBase;
import com.facebook.internal.NativeProtocol;
import oOOO0O0O.o00oO0o.C3038OoooO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.json.JSONArray;

public final class DxDJysLV5r extends FacebookDialogBase.ModeHandler {
    public final /* synthetic */ ContextChooseDialog HISPj7KHQ7;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public DxDJysLV5r(ContextChooseDialog contextChooseDialog) {
        super(contextChooseDialog);
        this.HISPj7KHQ7 = contextChooseDialog;
    }

    public final boolean HISPj7KHQ7(ContextChooseContent contextChooseContent) {
        C8255OooO0o0.OooOOO0(contextChooseContent, "content");
        Activity access$getActivityContext = this.HISPj7KHQ7.DxDJysLV5r();
        String str = null;
        PackageManager packageManager = access$getActivityContext != null ? access$getActivityContext.getPackageManager() : null;
        Intent intent = new Intent("com.facebook.games.gaming_services.DEEPLINK");
        intent.setType("text/plain");
        boolean z = (packageManager != null ? intent.resolveActivity(packageManager) : null) != null;
        AccessToken currentAccessToken = AccessToken.Companion.getCurrentAccessToken();
        if (currentAccessToken != null) {
            str = currentAccessToken.getGraphDomain();
        }
        return z && (str != null && FacebookSdk.GAMING.equals(currentAccessToken.getGraphDomain()));
    }

    public final /* bridge */ /* synthetic */ boolean canShow(Object obj, boolean z) {
        return HISPj7KHQ7((ContextChooseContent) obj);
    }

    public final AppCall createAppCall(Object obj) {
        ContextChooseContent contextChooseContent = (ContextChooseContent) obj;
        C8255OooO0o0.OooOOO0(contextChooseContent, "content");
        AppCall eyd3OXAZgV = this.HISPj7KHQ7.eyd3OXAZgV();
        Intent intent = new Intent("com.facebook.games.gaming_services.DEEPLINK");
        intent.setType("text/plain");
        AccessToken currentAccessToken = AccessToken.Companion.getCurrentAccessToken();
        Bundle DxDJysLV5r = C3038OoooO.DxDJysLV5r(SDKConstants.PARAM_TOURNAMENTS_DEEPLINK, "CONTEXT_CHOOSE");
        if (currentAccessToken != null) {
            DxDJysLV5r.putString("game_id", currentAccessToken.getApplicationId());
        } else {
            DxDJysLV5r.putString("game_id", FacebookSdk.getApplicationId());
        }
        if (contextChooseContent.getMinSize() != null) {
            DxDJysLV5r.putString("min_thread_size", contextChooseContent.getMinSize().toString());
        }
        if (contextChooseContent.getMaxSize() != null) {
            DxDJysLV5r.putString("max_thread_size", contextChooseContent.getMaxSize().toString());
        }
        if (contextChooseContent.getFilters() != null) {
            DxDJysLV5r.putString("filters", new JSONArray(contextChooseContent.getFilters()).toString());
        }
        NativeProtocol.setupProtocolRequestIntent(intent, eyd3OXAZgV.getCallId().toString(), "", NativeProtocol.getLatestKnownVersion(), DxDJysLV5r);
        eyd3OXAZgV.setRequestIntent(intent);
        return eyd3OXAZgV;
    }
}
