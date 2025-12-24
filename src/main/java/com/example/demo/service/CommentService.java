package com.example.demo.service;

import com.example.demo.dto.CommentDTO;
import com.example.demo.entity.Comment;

import java.util.List;

public interface CommentService {

    default Comment convertDtoToEntity(CommentDTO commentDTO) {
        return Comment.builder()
                .cno(commentDTO.getCno())
                .bno(commentDTO.getBno())
                .commenter(commentDTO.getCommenter())
                .content(commentDTO.getContent())
                .build();
    }

    default CommentDTO convertEntityToDto(Comment comment) {
        return CommentDTO.builder()
                .cno(comment.getCno())
                .bno(comment.getBno())
                .commenter(comment.getCommenter())
                .content(comment.getContent())
                .regDate(comment.getRegDate())
                .updateDate(comment.getUpdateDate())
                .build();
    }

    long postComment(CommentDTO commentDTO);

    List<CommentDTO> getCommentList(Long bno);

    long modifyComment(CommentDTO commentDTO);
}
