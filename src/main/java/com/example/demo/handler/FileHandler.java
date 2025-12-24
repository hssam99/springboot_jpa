package com.example.demo.handler;

import com.example.demo.dto.FileDTO;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import lombok.extern.slf4j.Slf4j;
import net.coobird.thumbnailator.Thumbnails;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;


@Component
@Slf4j
public class FileHandler {
    private final String UPLOAD_PATH = "/Users/suminhong/web_0826_hsm/_myProject/_java/_fileUpload";
    public List<FileDTO> uploadFile(MultipartFile[] files) {
        List<FileDTO> fileDTOList = new ArrayList<>();

        LocalDate date = LocalDate.now();
        String today = date.toString().replace("-", File.separator);

        File folders = new File(UPLOAD_PATH, today);

        // 해당 폴더가 없으면 생성 / 있으면 생성 안함.
        // mkdir(1개의 폴더 생성) / mkdirs (하위 폴더도 동시에 생성)
        if (!folders.exists()) {
            folders.mkdirs();
        }

        for(MultipartFile file : files){
            log.info(">>> 업로드 파일명: {}", file.getOriginalFilename());
            log.info(">>> 업로드 파일타입: {}", file.getContentType());
            log.info(">>> 업로드 리소스: {}", file.getResource());

            FileDTO fileDTO = new FileDTO();
            fileDTO.setFileName(file.getOriginalFilename());
            fileDTO.setFileSize(file.getSize());
            fileDTO.setFileType(file.getContentType().startsWith("image")?1:0);
            fileDTO.setUploadPath(today);

            UUID uuid = UUID.randomUUID();
            String uuidString = uuid.toString();
            fileDTO.setUuid(uuidString);

            // file save
            String fileName = uuidString + "_" + file.getOriginalFilename();
            String fileThName = uuidString + "_th_" + file.getOriginalFilename();

            File saveFile = new File(folders, fileName);

            // 실 저장 객체
            try{
                file.transferTo(saveFile);
                // 그림 파일만 썸네일 저장
                if(fileDTO.getFileType()==1){
                    File thumbnail = new File(folders, fileThName);
                    Thumbnails.of(saveFile).size(100,100).toFile(thumbnail);
                }

            }catch (Exception e){
                log.info(">>> 파일 업로드 중 에러 발생: {}", e.getMessage());
                e.printStackTrace();
            }
            fileDTOList.add(fileDTO);
        }

        return fileDTOList;
    }
}
