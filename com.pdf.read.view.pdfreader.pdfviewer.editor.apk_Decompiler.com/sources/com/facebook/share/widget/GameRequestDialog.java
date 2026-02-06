package com.facebook.share.widget;

import android.app.Activity;
import androidx.fragment.app.Fragment;
import com.facebook.FacebookCallback;
import com.facebook.internal.AppCall;
import com.facebook.internal.CallbackManagerImpl;
import com.facebook.internal.FacebookDialogBase;
import com.facebook.internal.FragmentWrapper;
import com.facebook.share.model.GameRequestContent;
import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.o0OO00o0.HISPj7KHQ7;

@Deprecated
public class GameRequestDialog extends FacebookDialogBase<GameRequestContent, Result> {
    private static final int DEFAULT_REQUEST_CODE = CallbackManagerImpl.RequestCodeOffset.GameRequest.toRequestCode();
    private static final String GAME_REQUEST_DIALOG = "apprequests";
    public static final /* synthetic */ int HISPj7KHQ7 = 0;

    public static final class Result {
        public String HISPj7KHQ7;
        public ArrayList Wja3o2vx62;

        public String getRequestId() {
            return this.HISPj7KHQ7;
        }

        public List<String> getRequestRecipients() {
            return this.Wja3o2vx62;
        }
    }

    public GameRequestDialog(Activity activity) {
        super(activity, DEFAULT_REQUEST_CODE);
    }

    public static boolean canShow() {
        return true;
    }

    public static void show(Activity activity, GameRequestContent gameRequestContent) {
        new GameRequestDialog(activity).show(gameRequestContent);
    }

    public final List BsUTWEAMAI() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new Wja3o2vx62(this));
        arrayList.add(new eyd3OXAZgV(this));
        return arrayList;
    }

    public final void R7N8DF4OVS(CallbackManagerImpl callbackManagerImpl, FacebookCallback facebookCallback) {
        callbackManagerImpl.registerCallback(getRequestCode(), new HISPj7KHQ7(this, facebookCallback == null ? null : new HISPj7KHQ7(facebookCallback, facebookCallback)));
    }

    public final AppCall eyd3OXAZgV() {
        return new AppCall(getRequestCode());
    }

    public GameRequestDialog(Fragment fragment) {
        super(new FragmentWrapper(fragment), DEFAULT_REQUEST_CODE);
    }

    public static void show(Fragment fragment, GameRequestContent gameRequestContent) {
        new GameRequestDialog(new FragmentWrapper(fragment)).show(gameRequestContent);
    }

    public GameRequestDialog(android.app.Fragment fragment) {
        super(new FragmentWrapper(fragment), DEFAULT_REQUEST_CODE);
    }

    public static void show(android.app.Fragment fragment, GameRequestContent gameRequestContent) {
        new GameRequestDialog(new FragmentWrapper(fragment)).show(gameRequestContent);
    }

    public GameRequestDialog(FragmentWrapper fragmentWrapper) {
        super(fragmentWrapper, DEFAULT_REQUEST_CODE);
    }
}
