package com.facebook.gamingservices;

import android.content.Intent;
import com.facebook.FacebookCallback;
import com.facebook.gamingservices.ContextChooseDialog;
import com.facebook.gamingservices.ContextCreateDialog;
import com.facebook.gamingservices.ContextSwitchDialog;
import com.facebook.gamingservices.TournamentJoinDialog;
import com.facebook.gamingservices.TournamentShareDialog;
import com.facebook.internal.CallbackManagerImpl;
import com.facebook.login.LoginManager;
import com.facebook.share.internal.ResultProcessor;
import com.facebook.share.internal.ShareInternalUtility;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final /* synthetic */ class HISPj7KHQ7 implements CallbackManagerImpl.Callback {
    public final /* synthetic */ int HISPj7KHQ7;
    public final /* synthetic */ Object Wja3o2vx62;
    public final /* synthetic */ Object eyd3OXAZgV;

    public /* synthetic */ HISPj7KHQ7(int i, Object obj, Object obj2) {
        this.HISPj7KHQ7 = i;
        this.Wja3o2vx62 = obj;
        this.eyd3OXAZgV = obj2;
    }

    public final boolean onActivityResult(int i, Intent intent) {
        Object obj = this.eyd3OXAZgV;
        Object obj2 = this.Wja3o2vx62;
        switch (this.HISPj7KHQ7) {
            case 0:
                ContextChooseDialog.Companion companion = ContextChooseDialog.Companion;
                ContextChooseDialog contextChooseDialog = (ContextChooseDialog) obj2;
                C8255OooO0o0.OooOOO0(contextChooseDialog, "this$0");
                ContextChooseDialog$registerCallbackImpl$resultProcessor$1 contextChooseDialog$registerCallbackImpl$resultProcessor$1 = (ContextChooseDialog$registerCallbackImpl$resultProcessor$1) obj;
                C8255OooO0o0.OooOOO0(contextChooseDialog$registerCallbackImpl$resultProcessor$1, "$resultProcessor");
                return ShareInternalUtility.handleActivityResult(contextChooseDialog.getRequestCode(), i, intent, contextChooseDialog$registerCallbackImpl$resultProcessor$1);
            case 1:
                ContextCreateDialog.Companion companion2 = ContextCreateDialog.Companion;
                ContextCreateDialog contextCreateDialog = (ContextCreateDialog) obj2;
                C8255OooO0o0.OooOOO0(contextCreateDialog, "this$0");
                ResultProcessor resultProcessor = (ResultProcessor) obj;
                C8255OooO0o0.OooOOO0(resultProcessor, "$resultProcessor");
                return ShareInternalUtility.handleActivityResult(contextCreateDialog.getRequestCode(), i, intent, resultProcessor);
            case 2:
                ContextSwitchDialog.Companion companion3 = ContextSwitchDialog.Companion;
                ContextSwitchDialog contextSwitchDialog = (ContextSwitchDialog) obj2;
                C8255OooO0o0.OooOOO0(contextSwitchDialog, "this$0");
                ResultProcessor resultProcessor2 = (ResultProcessor) obj;
                C8255OooO0o0.OooOOO0(resultProcessor2, "$resultProcessor");
                return ShareInternalUtility.handleActivityResult(contextSwitchDialog.getRequestCode(), i, intent, resultProcessor2);
            case 3:
                TournamentJoinDialog.Companion companion4 = TournamentJoinDialog.Companion;
                TournamentJoinDialog tournamentJoinDialog = (TournamentJoinDialog) obj2;
                C8255OooO0o0.OooOOO0(tournamentJoinDialog, "this$0");
                ResultProcessor resultProcessor3 = (ResultProcessor) obj;
                C8255OooO0o0.OooOOO0(resultProcessor3, "$resultProcessor");
                return ShareInternalUtility.handleActivityResult(tournamentJoinDialog.getRequestCode(), i, intent, resultProcessor3);
            case 4:
                TournamentShareDialog.Companion companion5 = TournamentShareDialog.Companion;
                TournamentShareDialog tournamentShareDialog = (TournamentShareDialog) obj2;
                C8255OooO0o0.OooOOO0(tournamentShareDialog, "this$0");
                return ShareInternalUtility.handleActivityResult(tournamentShareDialog.getRequestCode(), i, intent, (ResultProcessor) obj);
            default:
                LoginManager.Companion companion6 = LoginManager.Companion;
                LoginManager loginManager = (LoginManager) obj2;
                C8255OooO0o0.OooOOO0(loginManager, "this$0");
                return loginManager.onActivityResult(i, intent, (FacebookCallback) obj);
        }
    }
}
