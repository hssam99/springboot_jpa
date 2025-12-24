package com.example.demo.controller;

import com.example.demo.dto.CommentDTO;
import com.example.demo.handler.PageHandler;
import com.example.demo.service.CommentService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;


@RequiredArgsConstructor
@Slf4j
@Controller
@RequestMapping("/comment/*")
public class CommentController {
    private final CommentService commentService;
//    @PostMapping("/post")
//    @ResponseBody
//    public String postComment(@RequestBody CommentDTO commentDTO) {
//        Long cno = commentService.postComment(commentDTO);
//        log.info(">>> New comment created with cno: {}", cno);
//        return "success";
//    }

    @PostMapping(value="/post",
            consumes= MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.TEXT_PLAIN_VALUE)
    public ResponseEntity<String> postComment(@RequestBody CommentDTO commentDTO){
        long cno = commentService.postComment(commentDTO);
        log.info(">>> New comment created with cno: {}", cno);
        return cno>0 ? new ResponseEntity<String>("1", org.springframework.http.HttpStatus.OK)
                : new ResponseEntity<String>("0", org.springframework.http.HttpStatus.INTERNAL_SERVER_ERROR);
    }


//    @GetMapping(value = "/list/{bno}",
//            produces = MediaType.APPLICATION_JSON_VALUE)
//    public ResponseEntity<List<CommentDTO>> list(@PathVariable Long bno){
//        List<CommentDTO> commentDTOList = commentService.getCommentList(bno);
//        log.info(">>> Comment list for bno {}: {}", bno, commentDTOList);
//        return new ResponseEntity<List<CommentDTO>>(commentDTOList, org.springframework.http.HttpStatus.OK);
//    }


    @GetMapping(value = "/list/{bno}/{page}",
            produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<PageHandler<CommentDTO>> list(@PathVariable Long bno, @PathVariable int page) {
        Page<CommentDTO> list = commentService.getCommentList(bno, page);
        PageHandler<CommentDTO> pageHandler = new PageHandler<>(list, page);
        return new ResponseEntity<>(pageHandler, HttpStatus.OK);
    }

    @PutMapping(value="/modify/{cno}",
            consumes= MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.TEXT_PLAIN_VALUE)
    public ResponseEntity<String> modify(@PathVariable Long cno, @RequestBody CommentDTO commentDTO){
        commentDTO.setCno(cno);  // cno 세팅
        long result = commentService.modifyComment(commentDTO);
        log.info(">>> Comment modified with cno: {}", cno);
        return result > 0 ? new ResponseEntity<>("1", HttpStatus.OK)
                : new ResponseEntity<>("0", HttpStatus.INTERNAL_SERVER_ERROR);
    }


    @DeleteMapping(value="/delete/{cno}")
    public ResponseEntity<String> deleteComment(@PathVariable Long cno){
        commentService.deleteComment(cno);
        log.info(">>> Comment deleted with cno: {}", cno);
        return new ResponseEntity<String>("1", org.springframework.http.HttpStatus.OK);
    }
}
