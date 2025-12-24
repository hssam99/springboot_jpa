package com.example.demo.dto;

import lombok.*;

import java.time.LocalDateTime;

@Builder
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Setter
@Getter
public class BoardDTO {
    private Long bno;
    private String title;
    private String writer;
    private String content;
    private int viewCount;
    private int replyCount;
    private int fileCount;
    private LocalDateTime regDate, updateDate;
}
