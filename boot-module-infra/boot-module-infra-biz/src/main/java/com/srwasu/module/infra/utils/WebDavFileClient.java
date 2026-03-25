package com.srwasu.module.infra.utils;

import com.github.sardine.Sardine;
import com.github.sardine.SardineFactory;
import com.srwasu.framework.file.core.client.FileClient;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;

public class WebDavFileClient implements FileClient {

    private final Sardine sardine;
    private final String baseUrl = "http://192.168.88.88:5005";
    private final String rootPath = "/OSS/cubec/";

    public WebDavFileClient() {
        sardine = SardineFactory.begin("wsn", "Yanzhi123.");
    }

    @Override
    public String upload(byte[] content, String path, String contentType) {
        String fullUrl = baseUrl + rootPath + path;

        try {
            createDirectories(path);
            sardine.put(fullUrl, content);
        } catch (IOException e) {
            System.err.println("WebDAV 上传失败：" + fullUrl);
            e.printStackTrace();
            throw new RuntimeException("WebDAV 上传失败：" + fullUrl, e);
        }

        return "https://cubec.yz-cube.com:2025/uploads/cubec/" + path.replace("\\", "/");

    }

    @Override
    public void delete(String path) throws Exception {
        sardine.delete(baseUrl + rootPath + path);
    }

    @Override
    public byte[] getContent(String path) throws Exception {
        try (InputStream is = sardine.get(baseUrl + rootPath + path)) {
            return toByteArray(is);
        }
    }
    private byte[] toByteArray(InputStream input) throws IOException {
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        byte[] data = new byte[4096];
        int nRead;
        while ((nRead = input.read(data, 0, data.length)) != -1) {
            buffer.write(data, 0, nRead);
        }
        return buffer.toByteArray();
    }
    @Override
    public Long getId() {
        return 3L;
    }


    private void createDirectories(String path) throws IOException {
        String[] parts = path.split("/");
        String current = rootPath;

        for (int i = 0; i < parts.length - 1; i++) {
            String dir = parts[i];
            if (dir.isEmpty()) continue;

            current += dir + "/";
            String fullDirUrl = baseUrl + current;

            if (!sardine.exists(fullDirUrl)) {
                System.out.println("📁 正在创建目录: " + fullDirUrl);
                sardine.createDirectory(fullDirUrl);
            }
        }
    }
}

