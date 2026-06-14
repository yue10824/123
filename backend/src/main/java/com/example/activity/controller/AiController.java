package com.example.activity.controller;

import com.example.activity.common.ApiResponse;
import lombok.Data;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/ai")
public class AiController {
    private final RestTemplate restTemplate = new RestTemplate();

    @Value("${app.deepseek.base-url}")
    private String baseUrl;

    @Value("${app.deepseek.api-key:}")
    private String apiKey;

    @Value("${app.deepseek.model}")
    private String model;

    @PostMapping("/activity-copy")
    public ApiResponse<Map<String, String>> generateCopy(@RequestBody AiCopyRequest request) {
        if (!StringUtils.hasText(apiKey)) {
            return ApiResponse.ok(Map.of("content", fallbackCopy(request)));
        }
        try {
            return ApiResponse.ok(Map.of("content", callDeepSeek(request)));
        } catch (Exception ex) {
            return ApiResponse.ok(Map.of("content", fallbackCopy(request)));
        }
    }

    private String callDeepSeek(AiCopyRequest request) {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.setBearerAuth(apiKey);

        List<Map<String, String>> messages = new ArrayList<>();
        messages.add(Map.of(
                "role", "system",
                "content", "你是校园活动运营助手，擅长生成简洁、有吸引力、适合学生阅读的中文活动文案。"
        ));
        messages.add(Map.of(
                "role", "user",
                "content", "请为校园活动生成一段 80 字以内的报名宣传文案。活动标题："
                        + safe(request.getTitle()) + "。活动分类：" + safe(request.getCategory()) + "。"
        ));

        Map<String, Object> body = new LinkedHashMap<>();
        body.put("model", model);
        body.put("messages", messages);
        body.put("stream", false);
        if (model.contains("pro") || model.contains("reasoner")) {
            body.put("thinking", Map.of("type", "enabled"));
            body.put("reasoning_effort", "medium");
        }

        HttpEntity<Map<String, Object>> entity = new HttpEntity<>(body, headers);
        Map response = restTemplate.postForObject(baseUrl + "/chat/completions", entity, Map.class);
        if (response == null) {
            return fallbackCopy(request);
        }
        List choices = (List) response.get("choices");
        if (choices == null || choices.isEmpty()) {
            return fallbackCopy(request);
        }
        Map firstChoice = (Map) choices.get(0);
        Map message = (Map) firstChoice.get("message");
        Object content = message == null ? null : message.get("content");
        return content == null || !StringUtils.hasText(content.toString())
                ? fallbackCopy(request)
                : content.toString().trim();
    }

    private String fallbackCopy(AiCopyRequest request) {
        return "【" + safe(request.getTitle()) + "】正在招募参与者。活动亮点包括主题清晰、互动充分、适合校园同学参与。"
                + "建议提前报名，现场准时到达，一起体验有趣又有收获的校园活动。";
    }

    private String safe(String value) {
        return StringUtils.hasText(value) ? value : "未命名活动";
    }

    @Data
    static class AiCopyRequest {
        private String title;
        private String category;
    }
}

