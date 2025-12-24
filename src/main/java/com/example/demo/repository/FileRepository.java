package com.example.demo.repository;

import com.example.demo.dto.FileDTO;
import com.example.demo.entity.File;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FileRepository extends JpaRepository<File, String> {
    List<File> findByBno(Long bno);
}
