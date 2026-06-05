package com.hr.ats.controller;

import com.hr.ats.common.Result;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@RestController
@RequestMapping("/review")
public class ReviewController {

    /** 剥离 DeepSeek 推理块的正则: <think>...</think> */
    private static final Pattern THINK_PATTERN = Pattern.compile("<think>.*?</think>", Pattern.DOTALL);

    @PostMapping("/parse")
    public Result<Map<String, Object>> parse(@RequestParam String result) {
        // 1. 剥离 <think>...</think> 推理块，避免干扰标记提取
        Matcher thinkMatcher = THINK_PATTERN.matcher(result);
        String cleaned = thinkMatcher.replaceAll("");

        // 2. 按标记切割文本
        String pos1 = extractSection(cleaned, "===POS1===", "===POS2===");
        String pos2 = extractSection(cleaned, "===POS2===", "===INTERVIEW===");
        String interviewTips = extractSection(cleaned, "===INTERVIEW===", "===END===");

        // 3. 返回结果（驼峰字段名，兼容活字格 JSON 解析）
        Map<String, Object> data = new HashMap<>();
        data.put("pos1Content", pos1.trim());
        data.put("pos2Content", pos2.trim());
        data.put("interviewTips", interviewTips.trim());
        return Result.success("解析成功", data);
    }

    /**
     * 从文本中提取两个标记之间的内容
     */
    private String extractSection(String text, String startMarker, String endMarker) {
        int start = text.indexOf(startMarker);
        int end = text.indexOf(endMarker);
        if (start == -1 || end == -1 || start >= end) {
            return "";
        }
        return text.substring(start + startMarker.length(), end).trim();
    }
}
