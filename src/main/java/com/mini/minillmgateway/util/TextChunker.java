package com.mini.minillmgateway.util;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class TextChunker {

    // 匹配汉字、英文单词、数字、常见标点（包括中英文括号、方括号）
    private static final Pattern WORD_PATTERN = Pattern.compile(
            "[\\u4e00-\\u9fa5]+|[a-zA-Z]+|[0-9]+|[，,。！？；：\"'【】（）《》]+"
    );

    public static List<String> splitIntoWords(String text) {
        List<String> words = new ArrayList<>();
        Matcher m = WORD_PATTERN.matcher(text);
        while (m.find()) {
            words.add(m.group());
        }
        if (words.isEmpty()) {
            for (char c : text.toCharArray()) {
                words.add(String.valueOf(c));
            }
        }
        return words;
    }
}