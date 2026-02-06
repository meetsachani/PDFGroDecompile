package zendesk.support;

import java.io.Serializable;
import java.util.Date;
import oOOO0O0O.oOOOOooO.o000OOo;

public class Article implements Serializable {
    private o000OOo author;
    private Long authorId;
    private String body;
    private Date createdAt;
    private String htmlUrl;
    private Long id;
    private String locale;
    private Long sectionId;
    private String title;

    public o000OOo getAuthor() {
        return this.author;
    }

    public Long getAuthorId() {
        return this.authorId;
    }

    public String getBody() {
        return this.body;
    }

    public Date getCreatedAt() {
        Date date = this.createdAt;
        if (date == null) {
            return null;
        }
        return new Date(date.getTime());
    }

    public String getHtmlUrl() {
        return this.htmlUrl;
    }

    public Long getId() {
        return this.id;
    }

    public String getLocale() {
        return this.locale;
    }

    public Long getSectionId() {
        return this.sectionId;
    }

    public String getTitle() {
        return this.title;
    }

    public void setAuthor(o000OOo o000ooo) {
    }
}
