package com.srwasu.server.controller;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.http.HttpEntity;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.entity.StringEntity;
import org.apache.http.util.EntityUtils;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class test {
    private static final String OLLAMA_API_URL = "http://192.168.88.4:11434/api/generate";

    public static int getProductGrade(String category, String content) {
        try (CloseableHttpClient client = HttpClients.createDefault()) {
            HttpPost post = new HttpPost(OLLAMA_API_URL);
            post.setHeader("Content-Type", "application/json;charset=UTF-8");

            // 构建 Prompt 文本
            String prompt = String.format(
                    "你是一位资深的电商产品评审专家。请根据下列输入内容进行评价，现在是在进行电商比赛，你需要根据实际情况打分，并给出一个0到100之间的整数质量分数。注意：所有的“内容”必须使用英文，如果不是英文，请输出0分。请只输出数字，不附带任何解释说明。产品类别：%s；输入类型：Title；内容：'%s'；评分：",
                    category, content
            );

            String json = String.format(
                    "{ \"model\": \"deepseek-r1\", \"prompt\": \"%s\", \"stream\": false }",
                    prompt.replace("\"", "\\\"")
            );

            StringEntity entity = new StringEntity(json, "UTF-8");
            post.setEntity(entity);

            try (CloseableHttpResponse response = client.execute(post)) {
                HttpEntity responseEntity = response.getEntity();
                String responseString = EntityUtils.toString(responseEntity, "UTF-8");

                // 打印原始 JSON 响应（调试用）
                System.out.println("原始响应：" + responseString);

                ObjectMapper objectMapper = new ObjectMapper();
                JsonNode rootNode = objectMapper.readTree(responseString);

                // 提取 response 字符串内容
                String rawResponse = rootNode.path("response").asText().trim();
                System.out.println("模型返回 response：" + rawResponse);

                // 用正则匹配最后一个数字（0~100 分）
                Pattern pattern = Pattern.compile("\\b\\d{1,3}\\b");
                Matcher matcher = pattern.matcher(rawResponse);

                int lastNumber = 0;
                while (matcher.find()) {
                    lastNumber = Integer.parseInt(matcher.group());
                }

                System.out.println("评分是：" + lastNumber);
                return lastNumber;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }
    public static int getDescriptionGrade(String category, String description) {
        try (CloseableHttpClient client = HttpClients.createDefault()) {
            HttpPost post = new HttpPost(OLLAMA_API_URL);
            post.setHeader("Content-Type", "application/json;charset=UTF-8");

            // 构建 Prompt
            String prompt = String.format(
                    "你是一位资深的电商产品评审专家。请根据下列输入内容进行评价，现在是在进行电商比赛，你需要根据实际情况打分，并给出一个0到100之间的整数质量分数。" +
                            "注意：所有的“内容”必须使用英文，如果不是英文，请输出0分。请只输出数字，不附带任何解释说明。" +
                            "产品类别：%s；输入类型：Description；内容：'%s'；评分：",
                    category, description
            );

            String json = String.format(
                    "{ \"model\": \"deepseek-r1\", \"prompt\": \"%s\", \"stream\": false }",
                    prompt.replace("\"", "\\\"")
            );

            StringEntity entity = new StringEntity(json, "UTF-8");
            post.setEntity(entity);

            try (CloseableHttpResponse response = client.execute(post)) {
                HttpEntity responseEntity = response.getEntity();
                String responseString = EntityUtils.toString(responseEntity, "UTF-8");

                System.out.println("原始响应：" + responseString);

                ObjectMapper objectMapper = new ObjectMapper();
                JsonNode rootNode = objectMapper.readTree(responseString);
                String rawResponse = rootNode.path("response").asText().trim();
                System.out.println("模型返回 response：" + rawResponse);

                Pattern pattern = Pattern.compile("\\b\\d{1,3}\\b");
                Matcher matcher = pattern.matcher(rawResponse);

                int lastNumber = 0;
                while (matcher.find()) {
                    lastNumber = Integer.parseInt(matcher.group());
                }

                System.out.println("评分是：" + lastNumber);
                return lastNumber;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }

        public static void main(String[] args) {
//            int score = getProductGrade("Smartphone", "UltraSlim Pro");
//            System.out.println("最终评分：" + score);
            int descScore = getDescriptionGrade("Smartphone",
                    "<table style=\"width: auto;\"><tbody><tr><td colSpan=\"2\" rowSpan=\"1\" width=\"626\">· 【<strong>Compatible with T-Mobile 5G and Verizon 5G</strong>】Depending on availability, prepared for 5G on other specific networks; please contact your service provider for more details. Compatible with all major 4G carriers in the United States, including Verizon, AT&T, and T-Mobile. It also works with prepaid carriers, including Cricket Wireless, Metro by T-Mobile, Simple Mobile, Total Wireless, Tracfone, Net10, Mint, TracFone, and H2O.<br>· 【<strong>Box Contents</strong>】YANZ ROLA Edge+ (2024), 68W fast charger, USB cable, guide, SIM tool.<br>· 【<strong>Stunning Quad-curved Design</strong>】Experience the curves on every side, crafting unparalleled beauty and comfort.<br>· 【<strong>Industry-leading Snapdragon 8 Performance</strong>】Experience the breakthrough speed of Qualcomm's latest mobile platform Snapdragon 8 Gen2.<br>· 【<strong>Triple High-Resolution Cameras + Telephoto Portrait Lens</strong>】Capture stunning photos in any light and situation, as well as naturally beautiful portraits.<br>· 【<strong>IP68 Water Protection</strong>】Your phone can withstand dust, dirt, and sand, and can even be quickly submerged in water, ensuring your comfort.<br>· 【<strong>Battery Life + 68W Charging</strong>】Enjoy more than a day on a single charge, and get a day's worth of power in just 9 minutes with 68W TurboPower charging.<br>· 【<strong>Borderless Display + Dolby Atmos Sound</strong>】Experience a billion shades on the 6.67-inch pOLED 165Hz display, immersed in multidimensional sound.<br>· 【<strong>Unleash Your Phone</strong>】Wirelessly connect to your TV, play mobile games, make video calls, and use your phone's apps on a large screen.<br>· 【<strong>Hotspot Connection</strong>】YANZ ROLA Edge+ offers 2.4GHz and 5GHz Wi-Fi hotspot connections for the best experience.</td></tr></tbody></table><p><br></p>");
            System.out.println("商品描述评分：" + descScore);

        }


}
