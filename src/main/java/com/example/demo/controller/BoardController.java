package com.example.demo.controller;

import com.example.demo.dto.BoardDTO;
import com.example.demo.dto.BoardFileDTO;
import com.example.demo.dto.FileDTO;
import com.example.demo.entity.File;
import com.example.demo.handler.FileHandler;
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
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/board/*")
@Slf4j
@RequiredArgsConstructor
public class BoardController {
    private final BoardService boardService;
    private final FileHandler fileHandler;

    @GetMapping("/write")
    public void writeBoard(){}

    @PostMapping("/write")
    public String writeBoardPost(BoardDTO boardDTO,
                                 @RequestParam(name="files", required = false)MultipartFile[] files, RedirectAttributes redirectAttributes) {
        // 파일처리
        List<FileDTO> fileList = null;
        if(files!=null && files[0].getSize()>0){
            // 핸들러 호출
            fileList = fileHandler.uploadFile(files);
        }
        log.info(">>> fileList {}:", fileList);
        BoardFileDTO boardFileDTO = new BoardFileDTO(boardDTO, fileList);
        Long bno = boardService.insertBoardWithFiles(boardFileDTO);
        log.info(">>> New board created with bno: {}", bno);

//        Long bno = boardService.insert(boardDTO);
//        log.info(">>> New board created with bno: {}", bno);
        return "redirect:/board/list";
    }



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
        BoardFileDTO boardDTO = boardService.getDetailBoard(bno);
        model.addAttribute("files", boardDTO.getFiles());
        model.addAttribute("board", boardDTO.getBoard());
        log.info(">>> Detail board bno: {}", bno);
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
