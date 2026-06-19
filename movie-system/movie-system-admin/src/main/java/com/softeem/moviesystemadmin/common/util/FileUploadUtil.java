package com.softeem.moviesystemadmin.common.util;

import cn.hutool.core.io.FileUtil;
import cn.hutool.core.util.IdUtil;
import com.softeem.moviesystemadmin.common.constant.UploadConstant;
import com.softeem.moviesystemadmin.common.exception.BusinessException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;

@Component
public class FileUploadUtil {
    @Value("${upload.local.path}")
    private String localPath;
    @Value("${upload.local.prefix}")
    private String prefix;

    public String upload(MultipartFile file) {
        // 校验大小
        if (file.getSize() > UploadConstant.MAX_SIZE) {
            throw new BusinessException("文件不能超过10MB");
        }
        String suffix = FileUtil.getSuffix(file.getOriginalFilename());
        if (!UploadConstant.IMAGE_SUFFIX.contains(suffix)) {
            throw new BusinessException("仅支持jpg/png/jpeg图片");
        }
        String fileName = IdUtil.simpleUUID() + "." + suffix;
        File targetFile = new File(localPath, fileName);
        FileUtil.mkdir(targetFile.getParentFile());
        try {
            file.transferTo(targetFile);
        } catch (Exception e) {
            throw new BusinessException("上传失败");
        }
        return prefix + "/" + fileName;
    }
}