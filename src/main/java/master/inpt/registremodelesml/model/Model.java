package master.inpt.registremodelesml.model;


import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "models")
public class Model {

    @Id
    private String id = UUID.randomUUID().toString();

    @Column(nullable = false, length = 50)
    private String name;

    @Column(length = 1000)
    private String description;

    @Column(nullable = false)
    private String framework;

    @Column(nullable = false)
    private String version;

    private String artifactUrl;

    private Integer downloads = 0;

    private LocalDateTime publishDate;

    @ElementCollection
    @CollectionTable(
            name = "model_tags",
            joinColumns = @JoinColumn(name = "model_id")
    )
    @Column(name = "tag")
    private List<String> tags = new ArrayList<>();

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "owner_id", nullable = false)
    private User owner;

    public Model() {
    }

    public Model(String name, String description, String framework,
                 String version, String artifactUrl, Integer downloads,
                 LocalDateTime publishDate, List<String> tags, User owner) {

        this.id = UUID.randomUUID().toString();
        this.name = name;
        this.description = description;
        this.framework = framework;
        this.version = version;
        this.artifactUrl = artifactUrl;
        this.downloads = downloads;
        this.publishDate = publishDate;
        this.tags = tags;
        this.owner = owner;
    }

    @PrePersist
    public void beforeSave() {
        if (id == null) {
            id = UUID.randomUUID().toString();
        }

        if (downloads == null) {
            downloads = 0;
        }

        if (publishDate == null) {
            publishDate = LocalDateTime.now();
        }
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getFramework() {
        return framework;
    }

    public void setFramework(String framework) {
        this.framework = framework;
    }

    public String getVersion() {
        return version;
    }

    public void setVersion(String version) {
        this.version = version;
    }

    public String getArtifactUrl() {
        return artifactUrl;
    }

    public void setArtifactUrl(String artifactUrl) {
        this.artifactUrl = artifactUrl;
    }

    public Integer getDownloads() {
        return downloads;
    }

    public void setDownloads(Integer downloads) {
        this.downloads = downloads;
    }

    public LocalDateTime getPublishDate() {
        return publishDate;
    }

    public void setPublishDate(LocalDateTime publishDate) {
        this.publishDate = publishDate;
    }

    public List<String> getTags() {
        return tags;
    }

    public void setTags(List<String> tags) {
        this.tags = tags;
    }

    public User getOwner() {
        return owner;
    }

    public void setOwner(User owner) {
        this.owner = owner;
    }
}
