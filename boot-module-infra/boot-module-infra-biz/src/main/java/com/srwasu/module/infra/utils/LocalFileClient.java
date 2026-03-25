package com.srwasu.module.infra.utils;


import com.srwasu.framework.file.core.client.FileClient;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class LocalFileClient implements FileClient {

    private final String baseDir = "/data/uploads/";

    @Override
    public String upload(byte[] content, String path, String contentType) {
        File targetFile = new File(baseDir + path);
        File parent = targetFile.getParentFile();
        if (!parent.exists()) parent.mkdirs();

        try (FileOutputStream fos = new FileOutputStream(targetFile)) {
            fos.write(content);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        // 生成返回可访问 URL
        return "http://ai.yz-cube.com:8082/uploads/" + path;
    }

    @Override
    public Long getId() {
        return 2L; // 自定义配置 ID
    }




    @Override
    public void delete(String path) throws Exception {
        new File(baseDir + path).delete();
    }

    @Override
    public byte[] getContent(String path) throws Exception {
        return Files.readAllBytes(Paths.get(baseDir + path));
    }
}
