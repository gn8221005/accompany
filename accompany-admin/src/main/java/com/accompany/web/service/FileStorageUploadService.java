package com.accompany.web.service;

import com.accompany.common.exception.ServiceException;
import com.accompany.common.utils.StringUtils;
import com.accompany.common.utils.file.FileUploadUtils;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.dromara.x.file.storage.core.FileInfo;
import org.dromara.x.file.storage.core.FileStorageService;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

/**
 * 统一文件上传服务，文件实际存储到七牛 Kodo。
 *
 * @author accompany
 */
@Service
@RequiredArgsConstructor
public class FileStorageUploadService {

    private final FileStorageService fileStorageService;

    /**
     * 上传文件，返回 Kodo 文件信息。
     * 路径格式：yyyy/MM/dd/amc + yyyyMMdd + _ + 8位随机串 + 扩展名。
     */
    public FileInfo upload(MultipartFile file) {
        LocalDate today = LocalDate.now();
        String date = today.format(DateTimeFormatter.BASIC_ISO_DATE);
        String datePath = today.format(DateTimeFormatter.ofPattern("yyyy/MM/dd")) + "/";
        String suffix = UUID.randomUUID().toString().replace("-", "").substring(0, 8);
        String ext = FileUploadUtils.getExtension(file);
        String filename = "amc" + date + "_" + suffix
                + (StringUtils.isBlank(ext) ? "" : "." + ext);
        FileInfo fileInfo = fileStorageService.of(file)
                .setPath(datePath)
                .setSaveFilename(filename)
                .upload();
        if (fileInfo == null || StringUtils.isBlank(fileInfo.getUrl())) {
            throw new ServiceException("文件上传失败");
        }
        return fileInfo;
    }
}
