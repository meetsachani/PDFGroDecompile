package com.facebook.gamingservices;

import android.app.Activity;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import com.facebook.AccessToken;
import com.facebook.FacebookSdk;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.facebook.gamingservices.model.ContextCreateContent;
import com.facebook.internal.AppCall;
import com.facebook.internal.FacebookDialogBase;
import com.facebook.internal.NativeProtocol;
import oOOO0O0O.o00oO0o.C3038OoooO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class BsUTWEAMAI extends FacebookDialogBase.ModeHandler {
    public final /* synthetic */ ContextCreateDialog HISPj7KHQ7;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public BsUTWEAMAI(ContextCreateDialog contextCreateDialog) {
        super(contextCreateDialog);
        this.HISPj7KHQ7 = contextCreateDialog;
    }

    public final boolean HISPj7KHQ7(ContextCreateContent contextCreateContent) {
        C8255OooO0o0.OooOOO0(contextCreateContent, "content");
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
        return HISPj7KHQ7((ContextCreateContent) obj);
    }

    public final AppCall createAppCall(Object obj) {
        ContextCreateContent contextCreateContent = (ContextCreateContent) obj;
        C8255OooO0o0.OooOOO0(contextCreateContent, "content");
        AppCall eyd3OXAZgV = this.HISPj7KHQ7.eyd3OXAZgV();
        Intent intent = new Intent("com.facebook.games.gaming_services.DEEPLINK");
        intent.setType("text/plain");
        AccessToken currentAccessToken = AccessToken.Companion.getCurrentAccessToken();
        Bundle DxDJysLV5r = C3038OoooO.DxDJysLV5r(SDKConstants.PARAM_TOURNAMENTS_DEEPLINK, "CONTEXT_CREATE");
        if (currentAccessToken != null) {
            DxDJysLV5r.putString("game_id", currentAccessToken.getApplicationId());
        } else {
            DxDJysLV5r.putString("game_id", FacebookSdk.getApplicationId());
        }
        if (contextCreateContent.getSuggestedPlayerID() != null) {
            DxDJysLV5r.putString("player_id", contextCreateContent.getSuggestedPlayerID());
        }
        NativeProtocol.setupProtocolRequestIntent(intent, eyd3OXAZgV.getCallId().toString(), "", NativeProtocol.getLatestKnownVersion(), DxDJysLV5r);
        eyd3OXAZgV.setRequestIntent(intent);
        return eyd3OXAZgV;
    }
}
