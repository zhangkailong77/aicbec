package com.srwasu.module.infra.utils;

import com.jcraft.jsch.ChannelSftp;
import com.jcraft.jsch.JSch;
import com.jcraft.jsch.Session;
import com.jcraft.jsch.SftpException;
import com.srwasu.framework.file.core.client.FileClient;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.util.Properties;

public class RemoteSftpFileClient implements FileClient {


    @Override
    public Long getId() {
        return 1L;
    }

    @Override
    public String upload(byte[] content, String path, String contentType) {
        long start = System.currentTimeMillis();
        String host = "192.168.88.4";
        int port = 22;
        String username = "yzcube";
        String password = "Yanzhi2024.";

        String remotePath = "/data/uploads/" + path;

        try {
            JSch jsch = new JSch();
            Session session = jsch.getSession(username, host, port);
            session.setPassword(password);

            Properties config = new Properties();
            config.put("StrictHostKeyChecking", "no");
            session.setConfig(config);
            session.connect();

            ChannelSftp sftp = (ChannelSftp) session.openChannel("sftp");
            sftp.connect();

            // 确保目录存在（支持多层创建）
            createDirectoriesIfNotExist(sftp, remotePath);

            sftp.put(new ByteArrayInputStream(content), remotePath);

            sftp.disconnect();
            session.disconnect();
            long end = System.currentTimeMillis();
            long duration = end - start;

            System.out.println("上传耗时：" + duration + " ms，文件大小：" + content.length + " 字节");
            // 返回可访问 URL（取决于你的 FileBrowser 或 nginx 映射）
            return "http://ai.yz-cube.com:8082/uploads/" + path.replace("\\", "/");

        } catch (Exception e) {
            throw new RuntimeException("SFTP 上传失败: " + e.getMessage(), e);
        }
    }

    @Override
    public void delete(String path) throws Exception {
        String host = "192.168.88.4";
        int port = 22;
        String username = "yzcube";
        String password = "Yanzhi2024.";

        String remotePath = "/data/uploads/" + path;

        JSch jsch = new JSch();
        Session session = jsch.getSession(username, host, port);
        session.setPassword(password);

        Properties config = new Properties();
        config.put("StrictHostKeyChecking", "no");
        session.setConfig(config);
        session.connect();

        ChannelSftp sftp = (ChannelSftp) session.openChannel("sftp");
        sftp.connect();

        sftp.rm(remotePath); // 删除文件

        sftp.disconnect();
        session.disconnect();
    }

    @Override
    public byte[] getContent(String path) throws Exception {
        String host = "192.168.88.4";
        int port = 22;
        String username = "yzcube";
        String password = "Yanzhi2024.";

        String remotePath = "/data/uploads/" + path;

        JSch jsch = new JSch();
        Session session = jsch.getSession(username, host, port);
        session.setPassword(password);

        Properties config = new Properties();
        config.put("StrictHostKeyChecking", "no");
        session.setConfig(config);
        session.connect();

        ChannelSftp sftp = (ChannelSftp) session.openChannel("sftp");
        sftp.connect();

        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        sftp.get(remotePath, outputStream); // 读取文件

        sftp.disconnect();
        session.disconnect();

        return outputStream.toByteArray();
    }

    private void createDirectoriesIfNotExist(ChannelSftp sftp, String fullPath) throws SftpException {
        String[] folders = fullPath.split("/");
        String path = "";
        for (int i = 0; i < folders.length - 1; i++) {
            if (folders[i].isEmpty()) continue;
            path += "/" + folders[i];
            try {
                sftp.cd(path);
            } catch (SftpException e) {
                sftp.mkdir(path);
                sftp.cd(path);
            }
        }
    }
}
