package com.example.activity.controller;

import com.example.activity.common.ApiResponse;
import lombok.Data;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/ai")
public class AiController {
    @PostMapping("/activity-copy")
    public ApiResponse<Map<String, String>> generateCopy(@RequestBody AiCopyRequest request) {
        String text = "【" + request.getTitle() + "】正在招募参与者。活动亮点包括主题清晰、互动充分、适合校园同学参与。"
                + "建议提前报名，现场准时到达，一起体验有趣又有收获的校园活动。";
        return ApiResponse.ok(Map.of("content", text));
    }

    @Data
    static class AiCopyRequest {
        private String title;
        private String category;
    }
}

