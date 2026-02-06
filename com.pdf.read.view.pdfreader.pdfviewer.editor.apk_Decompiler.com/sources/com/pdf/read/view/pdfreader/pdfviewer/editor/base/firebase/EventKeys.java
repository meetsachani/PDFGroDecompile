package com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase;

import androidx.annotation.Keep;
import org.jetbrains.annotations.NotNull;

@Keep
public final class EventKeys {
    @NotNull
    public static final EventKeys INSTANCE = new EventKeys();
    @NotNull
    public static final String IUScreen = "app_scan";
    @NotNull
    public static final String app_lang = "app_lang";
    @NotNull
    public static final String app_lang2 = "app_lang2";
    @NotNull
    public static final String backUpID = "bkup";
    @NotNull
    public static final String backUpID_b = "bkup_b";
    @NotNull
    public static final String backUpID_lb = "bkup_lb";
    @NotNull
    public static final String backUpID_sb = "bkup_sb";
    @NotNull
    public static final String call_end = "call_end";
    @NotNull
    public static final String call_end_top = "call_end_t";
    @NotNull
    public static final String gen = "gen";
    @NotNull
    public static final String gen_b = "gen_b";
    @NotNull
    public static final String gen_lb = "gen_lb";
    @NotNull
    public static final String gen_sb = "gen_sb";
    @NotNull
    public static final String home = "home";
    @NotNull
    public static final String homeExit = "homeExit";
    @NotNull
    public static final String homeList = "home_list";
    @NotNull
    public static final String int_tap = "int_tap";
    @NotNull
    public static final String iu_screen = "iu_screen";
    @NotNull
    public static final String iu_screen_two = "iu_sc_two";
    @NotNull
    public static final String ob1 = "ob1";
    @NotNull
    public static final String ob2 = "ob2";
    @NotNull
    public static final String ob3 = "ob3";
    @NotNull
    public static final String ob_full_screen = "ob_fs";
    @NotNull
    public static final String ob_paywall = "ob_p";
    @NotNull
    public static final String ob_permission = "ob_perm";
    @NotNull
    public static final String onboarding_session_02 = "ob_s2";
    @NotNull
    public static final String spl = "spl";
    @NotNull
    public static final String spl2 = "spl2";
    @NotNull
    public static final String success_result = "success_result";
    @NotNull
    public static final String tools = "tools";

    private EventKeys() {
    }
}
