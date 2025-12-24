package com.example.demo.service;

import com.example.demo.dto.BoardDTO;
import com.example.demo.dto.BoardFileDTO;
import com.example.demo.dto.FileDTO;
import com.example.demo.entity.Board;
import com.example.demo.entity.File;
import com.example.demo.repository.BoardRepository;
import com.example.demo.repository.FileRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
@Slf4j
@Service
public class BoardServiceImpl implements BoardService {
    private final BoardRepository boardRepository;
    private final FileRepository fileRepository;

    @Override
    public Long insert(BoardDTO boardDTO) {
        // save() : 저장
        // 저장 객체는 Entity (Board)
        // DTO -> Entity 변환
        Board board = convertDtoToEntity(boardDTO);
        Long bno = boardRepository.save(board).getBno();
        log.info(">>> Board saved with bno: {}", bno);
        return bno;
    }

    @Override
    public Page<BoardDTO> getAllBoards(int page) {
        Pageable pageable = PageRequest.of(page, 10, Sort.by("bno").descending());
        Page<Board> boardPage = boardRepository.findAll(pageable);
        log.info(">>> ✅Boards saved with page: {}", boardPage);
        Page<BoardDTO> boardDTOPage = boardPage.map(this::convertEntityToDto);
        return boardDTOPage;
    }

    @Override
    public BoardFileDTO getDetailBoard(Long bno) {
        Optional<Board> optional = boardRepository.findById(bno);
        if(optional.isPresent()) {
            Board board = optional.get();
            board.setViewCount(board.getViewCount() + 1);

            BoardDTO boardDTO = convertEntityToDto(board);

            List<File> fileList = fileRepository.findByBno(bno);
            List<FileDTO> fileDTOList = fileList.stream()
                    .map(this::convertEntityToDto)
                    .toList();
            return new BoardFileDTO(boardDTO, fileDTOList);
        }

        return null;
    }

//    @Override
//    public BoardFileDTO getDetailBoard(Long bno) {
//        // findOne -> 기본키 이용해서 원하는 객체 검색
//        // findBy 칼럼명 -> 원하는 칼럼명을 이용하여 검색
//        // findById = findOne
//        /*
//        Optional<T> : NullPointerException 방지
//        Optional.isEmpty() : 값이 존재하는지 확인, null일 경우 true 반환
//        Optional.get() : 값 가져오기
//        Optional.isPresent() : 값이 존재하는지 확인, null이 아닐 경우 true 반환
//         */
////        Optional<Board> optionalBoard = boardRepository.findById(bno);
////        if (optionalBoard.isPresent()) {
////            Board board = optionalBoard.get();
////            boardViewCountIncrement(board, 1); // 조회수 1 증가
////            BoardFileDTO boardDTO = convertEntityToDto(board);
////            return boardDTO;
////        }
////        return null;
//    }

    @Override
    public Long modifyBoard(BoardDTO boardDTO) {
        Board board = boardRepository.findById(boardDTO.getBno())
                .orElseThrow(() -> new EntityNotFoundException(">>> ❌Board not found with bno: " + boardDTO.getBno()));
        board.setTitle(boardDTO.getTitle());
        board.setContent(boardDTO.getContent());
        boardViewCountIncrement(board, -1);

        return boardDTO.getBno();
    }

    @Override
    public void removeBoard(Long bno) {
        boardRepository.deleteById(bno);
        log.info(">>> Board deleted with bno: {}", bno);
    }

    @Transactional
    @Override
    public Long insertBoardWithFiles(BoardFileDTO boardFileDTO) {
        BoardDTO boardDTO = boardFileDTO.getBoard();
        Long bno = boardRepository.save(convertDtoToEntity(boardDTO)).getBno();

        List<FileDTO> fileDTOList = boardFileDTO.getFiles();
        if(bno>0 && fileDTOList != null){
            for(FileDTO fileDTO : fileDTOList){
                fileDTO.setBno(bno); // bno 세팅
                bno = fileRepository.save(convertDtoToEntity(fileDTO)).getBno();
            }
        }

        return bno;
    }

    private void boardViewCountIncrement(Board board, int i) {
        board.setViewCount(board.getViewCount() + i);
        boardRepository.save(board);
    }
}
