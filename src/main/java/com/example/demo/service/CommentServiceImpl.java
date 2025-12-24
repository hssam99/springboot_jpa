package com.example.demo.service;

import com.example.demo.dto.CommentDTO;
import com.example.demo.entity.Comment;
import com.example.demo.repository.CommentRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;


@Slf4j
@RequiredArgsConstructor
@Service
public class CommentServiceImpl implements CommentService {
    private final CommentRepository commentRepository;

    @Override
    public long postComment(CommentDTO commentDTO) {
        return commentRepository.save(convertDtoToEntity(commentDTO)).getCno();
    }

//    @Override
//    public List<CommentDTO> getCommentList(Long bno) {
//        /*
//        findBy** -> 테이블 안에 있는 모든 컬럼이 ** 안에 들어갈 수 있음
//        없으면 repository에 메서드 추가 필요
//         */
//        List<Comment> commentList = commentRepository.findByBno(bno);
//        return commentList.stream()
//                .map(this::convertEntityToDto)
//                .toList();
//    }

    @Override
    public long modifyComment(CommentDTO commentDTO) {
        Comment comment = commentRepository.findById(commentDTO.getCno())
                .orElseThrow(() -> new EntityNotFoundException("해당 댓글을 찾을 수 없습니다"));
        comment.setContent(commentDTO.getContent());
        return commentRepository.save(comment).getCno();
    }

    @Override
    public void deleteComment(Long cno) {
        commentRepository.deleteById(cno);
    }

    @Override
    public Page<CommentDTO> getCommentList(Long bno, int page) {
        Pageable pageable = PageRequest.of(page - 1, 5, Sort.by("cno").descending());
        Page<Comment> commentPage = commentRepository.findByBno(bno, pageable);

        return commentPage.map(comment -> convertEntityToDto(comment));
    }

}
