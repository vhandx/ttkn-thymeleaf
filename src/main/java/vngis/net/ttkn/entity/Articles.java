package vngis.net.ttkn.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.UUID;


@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Articles{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long no;
    private UUID id;

    private String title;
    private String slug;

    @Column(columnDefinition = "TEXT")
    private String content;

    private String summary;
    private UUID authorId;
    private UUID categoryId;

    private LocalDateTime publishedAt;

    private int status;
    private String createdBy;
    private LocalDateTime createdDate;
    private String updatedBy;
    private LocalDateTime updatedDate;
}