package com.facebook.login;

import android.content.ComponentName;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.facebook.common.R;
import com.facebook.gamingservices.Wja3o2vx62;
import com.facebook.login.LoginClient;
import oOOO0O0O.Oooo0.DxDJysLV5r;
import oOOO0O0O.Oooo0O0.OyIbF7L6XB;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class LoginFragment extends Fragment {
    @NotNull
    public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
    @NotNull
    public static final String EXTRA_REQUEST = "request";
    @NotNull
    private static final String NULL_CALLING_PKG_ERROR_MSG = "Cannot call LoginFragment with a null calling package. This can occur if the launchMode of the caller is singleInstance.";
    @NotNull
    public static final String REQUEST_KEY = "com.facebook.LoginFragment:Request";
    @NotNull
    public static final String RESULT_KEY = "com.facebook.LoginFragment:Result";
    @NotNull
    private static final String SAVED_LOGIN_CLIENT = "loginClient";
    @NotNull
    private static final String TAG = "LoginFragment";
    @Nullable
    private String callingPackage;
    private DxDJysLV5r launcher;
    private LoginClient loginClient;
    private View progressBar;
    @Nullable
    private LoginClient.Request request;

    public static final class Companion {
        public Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
        }
    }

    public static final void access$hideSpinner(LoginFragment loginFragment) {
        View view = loginFragment.progressBar;
        if (view != null) {
            view.setVisibility(8);
        } else {
            C8255OooO0o0.Ooooo00("progressBar");
            throw null;
        }
    }

    public static final void access$showSpinner(LoginFragment loginFragment) {
        View view = loginFragment.progressBar;
        if (view != null) {
            view.setVisibility(0);
        } else {
            C8255OooO0o0.Ooooo00("progressBar");
            throw null;
        }
    }

    public static void eyd3OXAZgV(LoginFragment loginFragment, LoginClient.Result result) {
        C8255OooO0o0.OooOOO0(loginFragment, "this$0");
        C8255OooO0o0.OooOOO0(result, "outcome");
        loginFragment.request = null;
        int i = result.code == LoginClient.Result.Code.CANCEL ? 0 : -1;
        Bundle bundle = new Bundle();
        bundle.putParcelable(RESULT_KEY, result);
        Intent intent = new Intent();
        intent.putExtras(bundle);
        FragmentActivity activity = loginFragment.getActivity();
        if (loginFragment.isAdded() && activity != null) {
            activity.setResult(i, intent);
            activity.finish();
        }
    }

    @NotNull
    public final DxDJysLV5r getLauncher() {
        DxDJysLV5r dxDJysLV5r = this.launcher;
        if (dxDJysLV5r != null) {
            return dxDJysLV5r;
        }
        C8255OooO0o0.Ooooo00("launcher");
        throw null;
    }

    @NotNull
    public final LoginClient getLoginClient() {
        LoginClient loginClient2 = this.loginClient;
        if (loginClient2 != null) {
            return loginClient2;
        }
        C8255OooO0o0.Ooooo00(SAVED_LOGIN_CLIENT);
        throw null;
    }

    public void onActivityResult(int i, int i2, @Nullable Intent intent) {
        super.onActivityResult(i, i2, intent);
        getLoginClient().onActivityResult(i, i2, intent);
    }

    public void onCreate(@Nullable Bundle bundle) {
        Bundle bundleExtra;
        super.onCreate(bundle);
        LoginClient loginClient2 = bundle != null ? (LoginClient) bundle.getParcelable(SAVED_LOGIN_CLIENT) : null;
        if (loginClient2 != null) {
            loginClient2.setFragment(this);
        } else {
            loginClient2 = new LoginClient((Fragment) this);
        }
        this.loginClient = loginClient2;
        getLoginClient().setOnCompletedListener(new Wja3o2vx62(this, 3));
        FragmentActivity activity = getActivity();
        if (activity != null) {
            ComponentName callingActivity = activity.getCallingActivity();
            if (callingActivity != null) {
                this.callingPackage = callingActivity.getPackageName();
            }
            Intent intent = activity.getIntent();
            if (!(intent == null || (bundleExtra = intent.getBundleExtra(REQUEST_KEY)) == null)) {
                this.request = (LoginClient.Request) bundleExtra.getParcelable("request");
            }
            DxDJysLV5r registerForActivityResult = registerForActivityResult(new OyIbF7L6XB(2), new R7N8DF4OVS(new LoginFragment$getLoginMethodHandlerCallback$1(this, activity)));
            C8255OooO0o0.OooOO0o(registerForActivityResult, "registerForActivityResul…andlerCallback(activity))");
            this.launcher = registerForActivityResult;
        }
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        C8255OooO0o0.OooOOO0(layoutInflater, "inflater");
        View inflate = layoutInflater.inflate(R.layout.com_facebook_login_fragment, viewGroup, false);
        View findViewById = inflate.findViewById(R.id.com_facebook_login_fragment_progress_bar);
        C8255OooO0o0.OooOO0o(findViewById, "view.findViewById<View>(…in_fragment_progress_bar)");
        this.progressBar = findViewById;
        getLoginClient().setBackgroundProcessingListener(new LoginFragment$onCreateView$1(this));
        return inflate;
    }

    public void onDestroy() {
        getLoginClient().cancelCurrentHandler();
        super.onDestroy();
    }

    public void onPause() {
        super.onPause();
        View view = getView();
        View findViewById = view != null ? view.findViewById(R.id.com_facebook_login_fragment_progress_bar) : null;
        if (findViewById != null) {
            findViewById.setVisibility(8);
        }
    }

    public void onResume() {
        super.onResume();
        if (this.callingPackage == null) {
            Log.e(TAG, NULL_CALLING_PKG_ERROR_MSG);
            FragmentActivity activity = getActivity();
            if (activity != null) {
                activity.finish();
                return;
            }
            return;
        }
        getLoginClient().startOrContinueAuth(this.request);
    }

    public void onSaveInstanceState(@NotNull Bundle bundle) {
        C8255OooO0o0.OooOOO0(bundle, "outState");
        super.onSaveInstanceState(bundle);
        bundle.putParcelable(SAVED_LOGIN_CLIENT, getLoginClient());
    }
}
