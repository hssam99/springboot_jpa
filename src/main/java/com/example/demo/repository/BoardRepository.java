package com.example.demo.repository;

import com.example.demo.entity.Board;
import org.springframework.data.jpa.repository.JpaRepository;

// JPA 기능을 처리하는 인터페이스
// JpaRepository를 상속하여 기본적인 CRUD 메서드 제공
// JpaRepository<Board, id Type> 형태로 작성, id Type: 클래스 타입이어야만 함
public interface BoardRepository extends JpaRepository<Board, Long> {
    // 일반 DB 사용시 repository에서 할 일은 없음.


}
