package zendesk.support;

import java.io.Serializable;

public class Section implements Serializable {
    private Long categoryId;
    private Long id;
    private String name;

    public Long getCategoryId() {
        return this.categoryId;
    }

    public Long getId() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }
}
