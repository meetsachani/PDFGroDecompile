package com.facebook.gamingservices;

import com.facebook.FacebookException;
import com.facebook.GraphResponse;
import com.facebook.gamingservices.FriendFinderDialog;
import com.facebook.gamingservices.cloudgaming.DaemonRequest;

public final class OyIbF7L6XB implements DaemonRequest.Callback {
    public final /* synthetic */ FriendFinderDialog o0000OO0;

    public OyIbF7L6XB(FriendFinderDialog friendFinderDialog) {
        this.o0000OO0 = friendFinderDialog;
    }

    public final void onCompleted(GraphResponse graphResponse) {
        FriendFinderDialog friendFinderDialog = this.o0000OO0;
        if (friendFinderDialog.mCallback == null) {
            return;
        }
        if (graphResponse.getError() != null) {
            friendFinderDialog.mCallback.onError(new FacebookException(graphResponse.getError().getErrorMessage()));
        } else {
            friendFinderDialog.mCallback.onSuccess(new FriendFinderDialog.Result());
        }
    }
}
