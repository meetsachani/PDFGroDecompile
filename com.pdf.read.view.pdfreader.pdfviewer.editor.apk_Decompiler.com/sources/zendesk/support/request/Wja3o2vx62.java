package zendesk.support.request;

import java.util.List;
import java.util.Set;
import java.util.TreeSet;
import oOOO0O0O.oO00ooOO.C7546HISPj7KHQ7;
import zendesk.support.request.StateAttachments;

public final class Wja3o2vx62 {
    private Set<StateRequestAttachment> attachmentNotSelectedButVisible;
    private List<StateRequestAttachment> selectedAttachments;

    public Wja3o2vx62(StateAttachments stateAttachments) {
        this.selectedAttachments = C7546HISPj7KHQ7.HISPj7KHQ7(stateAttachments.getSelectedAttachments());
        TreeSet treeSet = new TreeSet(new StateAttachments.UriComparator());
        this.attachmentNotSelectedButVisible = treeSet;
        treeSet.addAll(stateAttachments.getAllSelectedAttachments());
    }
}
