package androidx.compose.ui.platform.actionmodecallback;

import kotlin.NoWhenBranchMatchedException;
import oOOO0O0O.o0000Oo.C1217Wja3o2vx62;

public enum MenuItemOption {
    Copy(0),
    Paste(1),
    Cut(2),
    SelectAll(3);
    
    private final int id;
    private final int order;

    private MenuItemOption(int i) {
        this.id = i;
        this.order = i;
    }

    public final int getId() {
        return this.id;
    }

    public final int getOrder() {
        return this.order;
    }

    public final int getTitleResource() {
        int i = C1217Wja3o2vx62.HISPj7KHQ7[ordinal()];
        if (i == 1) {
            return 17039361;
        }
        if (i == 2) {
            return 17039371;
        }
        if (i == 3) {
            return 17039363;
        }
        if (i == 4) {
            return 17039373;
        }
        throw new NoWhenBranchMatchedException();
    }
}
