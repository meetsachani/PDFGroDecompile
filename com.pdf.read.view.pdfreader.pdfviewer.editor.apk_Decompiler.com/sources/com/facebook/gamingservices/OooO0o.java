package com.facebook.gamingservices;

import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import com.facebook.AccessToken;
import com.facebook.FacebookSdk;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.facebook.internal.AppCall;
import com.facebook.internal.FacebookDialogBase;
import com.facebook.internal.NativeProtocol;
import com.facebook.share.model.GameRequestContent;
import oOOO0O0O.o00oO0o.C3038OoooO;
import org.json.JSONArray;

public final class OooO0o extends FacebookDialogBase.ModeHandler {
    public final /* synthetic */ GameRequestDialog HISPj7KHQ7;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public OooO0o(GameRequestDialog gameRequestDialog) {
        super(gameRequestDialog);
        this.HISPj7KHQ7 = gameRequestDialog;
    }

    public final boolean canShow(Object obj, boolean z) {
        GameRequestContent gameRequestContent = (GameRequestContent) obj;
        int i = GameRequestDialog.HISPj7KHQ7;
        PackageManager packageManager = this.HISPj7KHQ7.DxDJysLV5r().getPackageManager();
        Intent intent = new Intent("com.facebook.games.gaming_services.DEEPLINK");
        intent.setType("text/plain");
        boolean z2 = intent.resolveActivity(packageManager) != null;
        AccessToken currentAccessToken = AccessToken.getCurrentAccessToken();
        return z2 && (currentAccessToken != null && currentAccessToken.getGraphDomain() != null && FacebookSdk.GAMING.equals(currentAccessToken.getGraphDomain()));
    }

    public final AppCall createAppCall(Object obj) {
        GameRequestContent gameRequestContent = (GameRequestContent) obj;
        AppCall eyd3OXAZgV = this.HISPj7KHQ7.eyd3OXAZgV();
        Intent intent = new Intent("com.facebook.games.gaming_services.DEEPLINK");
        intent.setType("text/plain");
        AccessToken currentAccessToken = AccessToken.getCurrentAccessToken();
        Bundle DxDJysLV5r = C3038OoooO.DxDJysLV5r(SDKConstants.PARAM_TOURNAMENTS_DEEPLINK, "GAME_REQUESTS");
        if (currentAccessToken != null) {
            DxDJysLV5r.putString("app_id", currentAccessToken.getApplicationId());
        } else {
            DxDJysLV5r.putString("app_id", FacebookSdk.getApplicationId());
        }
        DxDJysLV5r.putString(SDKConstants.PARAM_GAME_REQUESTS_ACTION_TYPE, gameRequestContent.getActionType() != null ? gameRequestContent.getActionType().name() : null);
        DxDJysLV5r.putString("message", gameRequestContent.getMessage());
        DxDJysLV5r.putString("title", gameRequestContent.getTitle());
        DxDJysLV5r.putString("data", gameRequestContent.getData());
        DxDJysLV5r.putString("cta", gameRequestContent.getCta());
        gameRequestContent.getRecipients();
        JSONArray jSONArray = new JSONArray();
        if (gameRequestContent.getRecipients() != null) {
            for (String put : gameRequestContent.getRecipients()) {
                jSONArray.put(put);
            }
        }
        DxDJysLV5r.putString("to", jSONArray.toString());
        NativeProtocol.setupProtocolRequestIntent(intent, eyd3OXAZgV.getCallId().toString(), "", NativeProtocol.getLatestKnownVersion(), DxDJysLV5r);
        eyd3OXAZgV.setRequestIntent(intent);
        return eyd3OXAZgV;
    }
}
