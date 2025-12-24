package com.example.demo.controller;

import com.example.demo.dto.CommentDTO;
import com.example.demo.service.CommentService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import javax.print.attribute.standard.Media;
import java.util.List;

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


    @GetMapping(value = "/list/{bno}",
            produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<CommentDTO>> list(@PathVariable Long bno){
        List<CommentDTO> commentDTOList = commentService.getCommentList(bno);
        log.info(">>> Comment list for bno {}: {}", bno, commentDTOList);
        return new ResponseEntity<List<CommentDTO>>(commentDTOList, org.springframework.http.HttpStatus.OK);
    }

    @PutMapping(value="/modify",
            consumes= MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.TEXT_PLAIN_VALUE)
    public ResponseEntity<String> modify(@RequestBody CommentDTO commentDTO){
        long cno = commentService.modifyComment(commentDTO);
        log.info(">>> Comment modified with cno: {}", cno);
        return cno>0 ? new ResponseEntity<String>("1", org.springframework.http.HttpStatus.OK)
                : new ResponseEntity<String>("0", org.springframework.http.HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
