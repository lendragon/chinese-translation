package com.legon.chinesetranslation;

import com.github.houbb.opencc4j.util.ZhConverterUtil;

import java.util.Map;

/**
 * OpenCC 简繁转换服务
 * 封装 OpenCC4J 提供的各种简繁体中文转换功能
 *
 * @author legon
 * @version 0.0.2
 */
public final class OpenCCService {

    private OpenCCService() {
        // 工具类不需要实例化
    }

    /**
     * 简体转繁体
     *
     * @param text 简体中文字符串
     * @return 繁体中文字符串
     */
    public static String simplifiedToTraditional(String text) {
        if (text == null || text.isEmpty()) {
            return text;
        }
        return ZhConverterUtil.toTraditional(text);
    }

    /**
     * 繁体转简体
     *
     * @param text 繁体中文字符串
     * @return 简体中文字符串
     */
    public static String traditionalToSimplified(String text) {
        if (text == null || text.isEmpty()) {
            return text;
        }
        return ZhConverterUtil.toSimple(text);
    }

    /**
     * 简体转香港繁体
     *
     * @param text 简体中文字符串
     * @return 香港繁体中文字符串
     */
    public static String simplifiedToHongKong(String text) {
        if (text == null || text.isEmpty()) {
            return text;
        }
        String result = ZhConverterUtil.toTraditional(text);
        Map<String, String> hkVariants = OpenCCDictionaries.getDictionary("HKVariants");
        return OpenCCDictionaries.replacePhrases(result, hkVariants);
    }

    /**
     * 香港繁体转简体
     *
     * @param text 香港繁体中文字符串
     * @return 简体中文字符串
     */
    public static String hongKongToSimplified(String text) {
        if (text == null || text.isEmpty()) {
            return text;
        }
        return ZhConverterUtil.toSimple(text);
    }

    /**
     * 简体转台湾繁体
     *
     * @param text 简体中文字符串
     * @return 台湾繁体中文字符串
     */
    public static String simplifiedToTaiwan(String text) {
        if (text == null || text.isEmpty()) {
            return text;
        }
        String result = ZhConverterUtil.toTraditional(text);
        Map<String, String> twVariants = OpenCCDictionaries.getDictionary("TWVariants");
        return OpenCCDictionaries.replacePhrases(result, twVariants);
    }

    /**
     * 台湾繁体转简体
     *
     * @param text 台湾繁体中文字符串
     * @return 简体中文字符串
     */
    public static String taiwanToSimplified(String text) {
        if (text == null || text.isEmpty()) {
            return text;
        }
        return ZhConverterUtil.toSimple(text);
    }

    /**
     * 繁体转香港繁体
     *
     * @param text 繁体中文字符串
     * @return 香港繁体中文字符串
     */
    public static String traditionalToHongKong(String text) {
        if (text == null || text.isEmpty()) {
            return text;
        }
        String result = ZhConverterUtil.toTraditional(text);
        Map<String, String> hkVariants = OpenCCDictionaries.getDictionary("HKVariants");
        return OpenCCDictionaries.replacePhrases(result, hkVariants);
    }

    /**
     * 繁体转台湾繁体
     *
     * @param text 繁体中文字符串
     * @return 台湾繁体中文字符串
     */
    public static String traditionalToTaiwan(String text) {
        if (text == null || text.isEmpty()) {
            return text;
        }
        String result = ZhConverterUtil.toTraditional(text);
        Map<String, String> twVariants = OpenCCDictionaries.getDictionary("TWVariants");
        return OpenCCDictionaries.replacePhrases(result, twVariants);
    }

    /**
     * 简体转台湾繁体（含常用词汇）
     *
     * @param text 简体中文字符串
     * @return 台湾繁体中文字符串（含常用词汇）
     */
    public static String simplifiedToTaiwanWithPhrases(String text) {
        if (text == null || text.isEmpty()) {
            return text;
        }
        String result = ZhConverterUtil.toTraditional(text);
        Map<String, String> twVariants = OpenCCDictionaries.getDictionary("TWVariants");
        result = OpenCCDictionaries.replacePhrases(result, twVariants);
        Map<String, String> twPhrases = OpenCCDictionaries.getDictionary("TWPhrases");
        return OpenCCDictionaries.replacePhrases(result, twPhrases);
    }

    /**
     * 台湾繁体转简体（含常用词汇）
     *
     * @param text 台湾繁体中文字符串（含常用词汇）
     * @return 简体中文字符串
     */
    public static String taiwanToSimplifiedWithPhrases(String text) {
        if (text == null || text.isEmpty()) {
            return text;
        }
        String result = text;
        // 先应用台湾词汇转通用繁体
        Map<String, String> twPhrasesRev = OpenCCDictionaries.getDictionary("TWPhrasesRev");
        result = OpenCCDictionaries.replacePhrases(result, twPhrasesRev);
        // 再转简体
        return ZhConverterUtil.toSimple(result);
    }
}
