package master.inpt.registremodelesml.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "evaluations")
public class Evaluation {

    @Id
    private String id = UUID.randomUUID().toString();

    @Column(nullable = false)
    private String metric;

    @Column(name = "metric_value", nullable = false)
    private Double value;

    @Column(length = 100)
    private String datasetName;

    @Column(length = 500)
    private String comment;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "author_id", nullable = false)
    private User author;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "model_id", nullable = false)
    private Model model;

    private LocalDateTime publishDate;

    public Evaluation() {
    }

    public Evaluation(String metric, Double value, String datasetName,
                      String comment, User author, Model model,
                      LocalDateTime publishDate) {

        this.id = UUID.randomUUID().toString();
        this.metric = metric;
        this.value = value;
        this.datasetName = datasetName;
        this.comment = comment;
        this.author = author;
        this.model = model;
        this.publishDate = publishDate;
    }

    @PrePersist
    public void beforeSave() {
        if (id == null) {
            id = UUID.randomUUID().toString();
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

    public String getMetric() {
        return metric;
    }

    public void setMetric(String metric) {
        this.metric = metric;
    }

    public Double getValue() {
        return value;
    }

    public void setValue(Double value) {
        this.value = value;
    }

    public String getDatasetName() {
        return datasetName;
    }

    public void setDatasetName(String datasetName) {
        this.datasetName = datasetName;
    }

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }

    public User getAuthor() {
        return author;
    }

    public void setAuthor(User author) {
        this.author = author;
    }

    public Model getModel() {
        return model;
    }

    public void setModel(Model model) {
        this.model = model;
    }

    public LocalDateTime getPublishDate() {
        return publishDate;
    }

    public void setPublishDate(LocalDateTime publishDate) {
        this.publishDate = publishDate;
    }
}
