package com.example.demo.controller;

import com.example.demo.dto.BoardDTO;
import com.example.demo.handler.PageHandler;
import com.example.demo.service.BoardService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/board/*")
@Slf4j
@RequiredArgsConstructor
public class BoardController {
    private final BoardService boardService;

    @GetMapping("/write")
    public void writeBoard(){}

    @PostMapping("/write")
    public String writeBoardPost(BoardDTO boardDTO) {
        Long bno = boardService.insert(boardDTO);
        log.info(">>> New board created with bno: {}", bno);
        return "redirect:/board/list";
    }

//    @GetMapping("/list")
//    public void listBoards(Model model){
//        페이징네이션 X
//        List<BoardDTO> boardDTOList = boardService.getAllBoards();
//        model.addAttribute("boardList", boardDTOList);
//    }


    @GetMapping("/list")
    public void list(Model model,
                     @RequestParam(name="page", defaultValue = "1", required = false) int page){
        // select * from board order by bno desc limit 0,10
        Page<BoardDTO> boarList = boardService.getAllBoards(page - 1);
        log.info(">>> getTotalElements: {}", boarList.getTotalElements());
        log.info(">>> getTotalPages: {}", boarList.getTotalPages());
        log.info(">>> getPageable: {}", boarList.getPageable());
        log.info(">>> hasNext: {}", boarList.hasNext());
        log.info(">>> hasPrevious: {}", boarList.hasPrevious());

        PageHandler<BoardDTO> pageHandler = new PageHandler<>(boarList, page);
        model.addAttribute("ph", pageHandler);
    }


    @GetMapping("/detail")
    public void detailBoard(@RequestParam("bno") Long bno, Model model){
        BoardDTO boardDTO = boardService.getDetailBoard(bno);
        model.addAttribute("board", boardDTO);
        log.info(">>> Detail board bno: {}", bno);
        // bno에 해당하는 게시물 조회
        // boardService.getBoardByBno(bno);
        // model.addAttribute("board", boardDTO);
    }

    @PostMapping("/modify")
    public String modifyBoard(BoardDTO boardDTO, RedirectAttributes redirectAttributes){
        Long bno = boardService.modifyBoard(boardDTO);
        redirectAttributes.addAttribute("bno", boardDTO.getBno());
        return "redirect:/board/detail";
    }

    @PostMapping("/remove")
    public String removeBoard(@RequestParam("bno") Long bno, RedirectAttributes redirectAttributes){
         boardService.removeBoard(bno);
        return "redirect:/board/list";
    }



}
