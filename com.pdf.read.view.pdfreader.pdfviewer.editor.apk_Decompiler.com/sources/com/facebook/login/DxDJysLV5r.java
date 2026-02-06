package com.facebook.login;

import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;

public final class DxDJysLV5r {
    @NotNull
    private List<String> declinedPermissions;
    @NotNull
    private List<String> expiredPermissions;
    @NotNull
    private List<String> grantedPermissions;

    public DxDJysLV5r(ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        this.grantedPermissions = arrayList;
        this.declinedPermissions = arrayList2;
        this.expiredPermissions = arrayList3;
    }

    public final List HISPj7KHQ7() {
        return this.declinedPermissions;
    }

    public final List Wja3o2vx62() {
        return this.expiredPermissions;
    }

    public final List eyd3OXAZgV() {
        return this.grantedPermissions;
    }
}
