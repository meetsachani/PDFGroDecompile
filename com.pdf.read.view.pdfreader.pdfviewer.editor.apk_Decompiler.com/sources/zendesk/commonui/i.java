package zendesk.commonui;

import java.io.Serializable;
import java.util.List;

public interface i extends Serializable {
    List<i> getUiConfigs();
}
