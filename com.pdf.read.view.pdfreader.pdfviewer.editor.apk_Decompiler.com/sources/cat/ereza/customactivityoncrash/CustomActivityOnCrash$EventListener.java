package cat.ereza.customactivityoncrash;

import java.io.Serializable;

public interface CustomActivityOnCrash$EventListener extends Serializable {
    void onCloseAppFromErrorActivity();

    void onLaunchErrorActivity();

    void onRestartAppFromErrorActivity();
}
