package com.legon.chinesetranslation;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Pattern;

/**
 * OpenCC 词典加载器
 * 加载 TSV 格式的词典文件并提供词汇替换功能
 */
public final class OpenCCDictionaries {

    private static final Map<String, Map<String, String>> dictionaries = new HashMap<>();

    static {
        // 预加载常用词典
        loadDictionary("TWPhrases", "/dictionary/TWPhrases.txt");
        loadDictionary("TWPhrasesRev", "/dictionary/TWPhrasesRev.txt");
        loadDictionary("TSPhrases", "/dictionary/TSPhrases.txt");
        loadDictionary("TWVariants", "/dictionary/TWVariants.txt");
        loadDictionary("HKVariants", "/dictionary/HKVariants.txt");
    }

    private OpenCCDictionaries() {
        // 工具类不允许实例化
    }

    /**
     * 加载 TSV 格式的词典文件
     */
    private static void loadDictionary(String name, String resourcePath) {
        Map<String, String> dict = new HashMap<>();

        try (InputStream is = OpenCCDictionaries.class.getResourceAsStream(resourcePath);
             BufferedReader reader = new BufferedReader(new InputStreamReader(is, StandardCharsets.UTF_8))) {

            String line;
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty() || line.startsWith("#")) {
                    continue;
                }

                // TSV 格式：key\tvalue1 value2...
                String[] parts = line.split("\t", 2);
                if (parts.length == 2) {
                    String key = parts[0].trim();
                    // 取第一个值作为默认翻译
                    String value = parts[1].trim().split("\\s+")[0];
                    dict.put(key, value);
                }
            }

            dictionaries.put(name, dict);

        } catch (IOException | NullPointerException e) {
            // 词典加载失败时使用空字典，不影响基础功能
            dictionaries.put(name, new HashMap<>());
        }
    }

    /**
     * 获取词典
     */
    public static Map<String, String> getDictionary(String name) {
        return dictionaries.getOrDefault(name, new HashMap<>());
    }

    /**
     * 使用指定词典进行词汇替换
     * 按最长匹配优先原则进行替换
     */
    public static String replacePhrases(String text, Map<String, String> dictionary) {
        if (text == null || text.isEmpty() || dictionary.isEmpty()) {
            return text;
        }

        // 找出所有词典键的最大长度
        int maxKeyLen = dictionary.keySet().stream()
                .mapToInt(String::length)
                .max()
                .orElse(1);

        StringBuilder result = new StringBuilder();
        int i = 0;
        int len = text.length();

        while (i < len) {
            boolean matched = false;
            // 从最长可能的匹配开始尝试
            for (int l = Math.min(maxKeyLen, len - i); l >= 1; l--) {
                String substr = text.substring(i, i + l);
                String replacement = dictionary.get(substr);
                if (replacement != null) {
                    result.append(replacement);
                    i += l;
                    matched = true;
                    break;
                }
            }
            if (!matched) {
                result.append(text.charAt(i));
                i++;
            }
        }

        return result.toString();
    }
}
