package androidx.test.runner.permission;

import oOOO0O0O.OoooOoo.C0810OooO0o;

enum UiAutomationShellCommand$PmCommand {
    GRANT_PERMISSION("grant");
    
    private final String pmCommand;

    private UiAutomationShellCommand$PmCommand(String str) {
        this.pmCommand = C0810OooO0o.OooO0o("pm ", str);
    }

    public String get() {
        return this.pmCommand;
    }
}
