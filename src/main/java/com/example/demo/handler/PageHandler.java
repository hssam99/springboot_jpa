package com.example.demo.handler;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.springframework.data.domain.Page;

import java.util.List;

@Getter
@Setter
@ToString
public class PageHandler<T> {
    private int boardQtyPerPage = 10; // 한 페이지에 보여줄 데이터 개수
    private int startPage;    // 시작 페이지 번호
    private int endPage;      // 끝 페이지 번호
    private int totalPage;     // 전체 페이지 개수
    private int totalElement; // 전체 데이터 개수
    private int currPage;        // 현재 페이지 번호
    private boolean hasNext, hasPrev; // 다음, 이전 페이지 존재 여부
    private List<T> list; // JPA Page 객체

    public PageHandler(Page<T> list, int pageNo) {
        this.list=list.getContent();
        this.currPage = pageNo;
        this.totalPage = list.getTotalPages();
        this.totalElement = (int)list.getTotalElements();

        this.endPage = (int)(Math.ceil(currPage / (double)boardQtyPerPage) * boardQtyPerPage);
        this.startPage = this.endPage - boardQtyPerPage + 1;

        endPage = (endPage > totalPage) ? totalPage : endPage;

        this.hasPrev = this.startPage > 1;
        this.hasNext = endPage < totalPage;
    }
}
