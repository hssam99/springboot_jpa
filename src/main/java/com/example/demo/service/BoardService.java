package com.example.demo.service;

import com.example.demo.dto.BoardDTO;
import com.example.demo.dto.BoardFileDTO;
import com.example.demo.dto.FileDTO;
import com.example.demo.entity.Board;
import com.example.demo.entity.File;
import org.springframework.data.domain.Page;

import java.util.List;

public interface BoardService {
    // 추상 메소드만 가능한 인터페이스
    // default method : 인터페이스에서 규칙을 잡거나, 로직을 잡거나 할 때 사용
    // 호환성 유지

    /*
    BoardDTO -> Board 객체로 변환
    BoardDTO(class) : bno, title, writer, content, viewCount, replyCount, fileCount, regDate, updateDate
    Board(entity) : bno, title, writer, content, viewCount, replyCount, fileCount
    화면 -> DB
     */

    default Board convertDtoToEntity(BoardDTO boardDTO) {
        return Board.builder()
                .bno(boardDTO.getBno())
                .title(boardDTO.getTitle())
                .writer(boardDTO.getWriter())
                .content(boardDTO.getContent())
                .viewCount(boardDTO.getViewCount())
                .replyCount(boardDTO.getReplyCount())
                .fileCount(boardDTO.getFileCount())
                .build();
    }

    //    반대케이스
//    DB -> 화면
    default BoardDTO convertEntityToDto(Board board) {
        return BoardDTO.builder()
                .bno(board.getBno())
                .title(board.getTitle())
                .writer(board.getWriter())
                .content(board.getContent())
                .viewCount(board.getViewCount())
                .replyCount(board.getReplyCount())
                .fileCount(board.getFileCount())
                .regDate(board.getRegDate())
                .updateDate(board.getUpdateDate())
                .build();
    }

    default File convertDtoToEntity(FileDTO fileDTO) {
        return File.builder()
                .uuid(fileDTO.getUuid())
                .fileName(fileDTO.getFileName())
                .uploadPath(fileDTO.getUploadPath())
                .fileType(fileDTO.getFileType())
                .bno(fileDTO.getBno())
                .fileSize(fileDTO.getFileSize())
                .build();
    }

    default FileDTO convertEntityToDto(File file) {
        return FileDTO.builder()
                .uuid(file.getUuid())
                .fileName(file.getFileName())
                .uploadPath(file.getUploadPath())
                .fileType(file.getFileType())
                .bno(file.getBno())
                .fileSize(file.getFileSize())
                .regDate(file.getRegDate())
                .updateDate(file.getUpdateDate())
                .build();
    }

    Long insert(BoardDTO boardDTO);

    Page<BoardDTO> getAllBoards(int page);

    BoardFileDTO getDetailBoard(Long bno);

    Long modifyBoard(BoardDTO boardDTO);

    void removeBoard(Long bno);

    Long insertBoardWithFiles(BoardFileDTO boardFileDTO);
}
