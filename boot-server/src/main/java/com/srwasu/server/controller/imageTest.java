package com.srwasu.server.controller;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.http.HttpEntity;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.util.EntityUtils;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.net.URL;
import java.net.HttpURLConnection;
import java.util.Base64;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class imageTest {

    public static void main(String[] args) throws Exception {
        // 图片 URL 地址
        String imageUrl = "http://yzcube.ddns.net:8002/uploads/4668bb295fc07d280f50676e8ebe6a16062b97bc7c1af66648052595c91d25c9.png";

        // 下载图片为 byte[]
        byte[] imageBytes = downloadImageBytes(imageUrl);

        // 传入评分方法
        int score = getImageScore(imageBytes);

        System.out.println("图片评分结果是：" + score);
    }

    // ✅ 下载网络图片为 byte[]
    public static byte[] downloadImageBytes(String imageUrl) throws Exception {
        URL url = new URL(imageUrl);
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod("GET");
        conn.setConnectTimeout(5000);

        try (InputStream in = conn.getInputStream();
             ByteArrayOutputStream out = new ByteArrayOutputStream()) {
            byte[] buffer = new byte[4096];
            int len;
            while ((len = in.read(buffer)) != -1) {
                out.write(buffer, 0, len);
            }
            return out.toByteArray();
        }
    }

    // ✅ 调用 Ollama API 对图片进行评分
    public static int getImageScore(byte[] imageBytes) {
        try (CloseableHttpClient client = HttpClients.createDefault()) {
            HttpPost post = new HttpPost("http://192.168.88.4:11434/api/generate");
            post.setHeader("Content-Type", "application/json");

            String base64 = Base64.getEncoder().encodeToString(imageBytes);
            String prompt = "你是一位电商平台的资深视觉审核专家，请对下图商品图片的质量进行评分。评分范围是 0 到 100，评分标准包括清晰度、美观度、背景是否干净。请**只返回最终的综合评分数字，不需要解释、分析、标点、单位或文字说明，只输出一个整数。**";


            String json = String.format(
                    "{ \"model\": \"llava:13b\", \"prompt\": \"%s\", \"images\": [\"%s\"], \"stream\": false }",
                    prompt.replace("\"", "\\\""), base64
            );

            StringEntity entity = new StringEntity(json, "UTF-8");
            post.setEntity(entity);

            try (CloseableHttpResponse response = client.execute(post)) {
                String responseString = EntityUtils.toString(response.getEntity(), "UTF-8");
                JsonNode rootNode = new ObjectMapper().readTree(responseString);
                String rawResponse = rootNode.path("response").asText().trim();

                // 提取评分数字
                Pattern pattern = Pattern.compile("\\b\\d{1,3}\\b");
                Matcher matcher = pattern.matcher(rawResponse);
                int lastNumber = 0;
                while (matcher.find()) {
                    lastNumber = Integer.parseInt(matcher.group());
                }

                System.out.println("模型原始响应：" + rawResponse);
                return lastNumber;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }
}
