package com.printbind.model;

import jakarta.persistence.*;
import lombok.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;

@Entity
@Table(name = "notifications")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EntityListeners(AuditingEntityListener.class)
public class Notification {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Lob
    @Column(name = "title", columnDefinition = "longtext", nullable = false)
    private String title;

    @Lob
    @Column(name = "subtitle", columnDefinition = "longtext")
    private String subtitle;

    @Lob
    @Column(name = "image",columnDefinition = "LONGBLOB")
    private byte[] image;

    @CreatedDate
    @Column(name = "date", nullable = false, updatable = false)
    private LocalDateTime date;

    @Column(name = "status")
    @Enumerated(EnumType.STRING)
    private Status status;

    public enum Status {
        HOT, NEW, NONE
    }
}
