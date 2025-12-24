package com.example.demo.entity;

import jakarta.persistence.*;
import lombok.*;

/*
@Table(name="board") : 테이블 이름 변경 가능
@id -> primary key
기본키 생성 전략: GeneratedValue
auto_increments -> GenerationType.IDENTITY
@Column(설정=값) -> 생략가능
 */

@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name="board")
public class Board extends TimeBase {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long bno;
    @Column(length = 200, nullable = false)
    private String title;
    @Column(length = 200, nullable = false)
    private String writer;
    @Column(length = 2000, nullable = false)
    private String content;
    @Column(name="view_count", columnDefinition = "int default 0")
    private int viewCount;
    @Column(name="reply_count", columnDefinition = "int default 0")
    private int replyCount;
    @Column(name="file_count", columnDefinition = "int default 0")
    private int fileCount;
}
