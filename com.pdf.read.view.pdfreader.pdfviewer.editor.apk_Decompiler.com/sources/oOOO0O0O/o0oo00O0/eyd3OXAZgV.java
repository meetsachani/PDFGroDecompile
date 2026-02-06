package oOOO0O0O.o0OO00o0;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.facebook.appevents.InternalAppEventsLogger;
import com.facebook.internal.AnalyticsEvents;
import com.facebook.internal.AppCall;
import com.facebook.internal.DialogPresenter;
import com.facebook.internal.FacebookDialogBase;
import com.facebook.share.internal.MessageDialogFeature;
import com.facebook.share.internal.ShareContentValidation;
import com.facebook.share.model.ShareContent;
import com.facebook.share.model.ShareLinkContent;
import com.facebook.share.widget.MessageDialog;
import oOOO0O0O.o00oO0o.C3038OoooO;

public final class eyd3OXAZgV extends FacebookDialogBase.ModeHandler {
    public final /* synthetic */ MessageDialog HISPj7KHQ7;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public eyd3OXAZgV(MessageDialog messageDialog) {
        super(messageDialog);
        this.HISPj7KHQ7 = messageDialog;
    }

    public final boolean canShow(Object obj, boolean z) {
        ShareContent shareContent = (ShareContent) obj;
        return shareContent != null && MessageDialog.canShow(shareContent.getClass());
    }

    public final AppCall createAppCall(Object obj) {
        ShareContent shareContent = (ShareContent) obj;
        ShareContentValidation.validateForMessage(shareContent);
        MessageDialog messageDialog = this.HISPj7KHQ7;
        AppCall eyd3OXAZgV = messageDialog.eyd3OXAZgV();
        boolean shouldFailOnDataError = messageDialog.getShouldFailOnDataError();
        Activity DxDJysLV5r = messageDialog.DxDJysLV5r();
        Class<ShareLinkContent> cls = ShareLinkContent.class;
        MessageDialogFeature messageDialogFeature = null;
        MessageDialogFeature messageDialogFeature2 = cls.isAssignableFrom(shareContent.getClass()) ? MessageDialogFeature.MESSAGE_DIALOG : null;
        MessageDialogFeature messageDialogFeature3 = MessageDialogFeature.MESSAGE_DIALOG;
        String str = messageDialogFeature2 == messageDialogFeature3 ? "status" : messageDialogFeature2 == MessageDialogFeature.MESSENGER_GENERIC_TEMPLATE ? AnalyticsEvents.PARAMETER_SHARE_MESSENGER_GENERIC_TEMPLATE : messageDialogFeature2 == MessageDialogFeature.MESSENGER_MEDIA_TEMPLATE ? AnalyticsEvents.PARAMETER_SHARE_MESSENGER_MEDIA_TEMPLATE : "unknown";
        InternalAppEventsLogger internalAppEventsLogger = new InternalAppEventsLogger((Context) DxDJysLV5r);
        Bundle DxDJysLV5r2 = C3038OoooO.DxDJysLV5r(AnalyticsEvents.PARAMETER_SHARE_DIALOG_CONTENT_TYPE, str);
        DxDJysLV5r2.putString(AnalyticsEvents.PARAMETER_SHARE_DIALOG_CONTENT_UUID, eyd3OXAZgV.getCallId().toString());
        DxDJysLV5r2.putString(AnalyticsEvents.PARAMETER_SHARE_DIALOG_CONTENT_PAGE_ID, shareContent.getPageId());
        internalAppEventsLogger.logEventImplicitly(AnalyticsEvents.EVENT_SHARE_MESSENGER_DIALOG_SHOW, DxDJysLV5r2);
        Wja3o2vx62 wja3o2vx62 = new Wja3o2vx62(eyd3OXAZgV, shareContent, shouldFailOnDataError);
        if (cls.isAssignableFrom(shareContent.getClass())) {
            messageDialogFeature = messageDialogFeature3;
        }
        DialogPresenter.setupAppCallForNativeDialog(eyd3OXAZgV, wja3o2vx62, messageDialogFeature);
        return eyd3OXAZgV;
    }
}
