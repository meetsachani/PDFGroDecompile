package oOOO0O0O.ooo0Oo0;

import com.facebook.appevents.UserDataStore;
import oOOO0O0O.o00OoOo0.C2530Wja3o2vx62;
import oOOO0O0O.o00Ooo0o.C2628Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.ooo0Oo0.Wja3o2vx62  reason: case insensitive filesystem */
public final class C10001Wja3o2vx62 extends C2530Wja3o2vx62 {
    public final /* synthetic */ int eyd3OXAZgV;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C10001Wja3o2vx62(int i, int i2, int i3) {
        super(i, i2);
        this.eyd3OXAZgV = i3;
    }

    public final void HISPj7KHQ7(C2628Wja3o2vx62 wja3o2vx62) {
        switch (this.eyd3OXAZgV) {
            case 0:
                C8255OooO0o0.OooOOO0(wja3o2vx62, UserDataStore.DATE_OF_BIRTH);
                wja3o2vx62.OooO0Oo("CREATE TABLE IF NOT EXISTS all_apps (\n    title TEXT NOT NULL,\n    package_name TEXT NOT NULL,\n    activity_name TEXT NOT NULL,\n    `order` INTEGER NOT NULL,\n    app_icon BLOB,\n    thumbnail_color INTEGER NOT NULL,\n    launch_count INTEGER NOT NULL,\n    last_opened INTEGER NOT NULL,\n    is_hidden_app INTEGER NOT NULL,\n    app_version_name TEXT NOT NULL,\n    app_version_code INTEGER NOT NULL,\n    app_install_time INTEGER NOT NULL,\n    app_update_time INTEGER NOT NULL,\n    system_app INTEGER NOT NULL,\n    PRIMARY KEY(package_name)\n)");
                wja3o2vx62.OooO0Oo("CREATE TABLE IF NOT EXISTS home_screen_grid_items (\n    id INTEGER PRIMARY KEY AUTOINCREMENT,\n    `left` INTEGER NOT NULL,\n    `top` INTEGER NOT NULL,\n    `right` INTEGER NOT NULL,\n    `bottom` INTEGER NOT NULL,\n    page INTEGER NOT NULL,\n    package_name TEXT NOT NULL,\n    activity_name TEXT NOT NULL,\n    title TEXT NOT NULL,\n    type INTEGER NOT NULL,\n    class_name TEXT NOT NULL,\n    widget_id INTEGER NOT NULL,\n    shortcut_id TEXT NOT NULL,\n    icon BLOB,\n    docked INTEGER NOT NULL,\n    parent_id INTEGER\n)");
                wja3o2vx62.OooO0Oo("CREATE TABLE IF NOT EXISTS search_history (\n    brand TEXT NOT NULL PRIMARY KEY,\n    displayUrl TEXT NOT NULL,\n    redirectUrl TEXT NOT NULL,\n    imageData TEXT,\n    imageUrl TEXT,\n    rank TEXT,\n    bid TEXT,\n    impressionUrl TEXT,\n    suggestionType TEXT NOT NULL,\n    timestamp INTEGER NOT NULL\n)");
                return;
            default:
                C8255OooO0o0.OooOOO0(wja3o2vx62, UserDataStore.DATE_OF_BIRTH);
                wja3o2vx62.OooO0Oo("DROP TABLE IF EXISTS all_apps");
                wja3o2vx62.OooO0Oo("DROP TABLE IF EXISTS home_screen_grid_items");
                wja3o2vx62.OooO0Oo("DROP TABLE IF EXISTS search_history");
                return;
        }
    }
}
