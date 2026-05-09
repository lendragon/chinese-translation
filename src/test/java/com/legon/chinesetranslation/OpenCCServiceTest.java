package com.legon.chinesetranslation;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

/**
 * OpenCCService 单元测试类
 * <p>
 * 测试 OpenCCService 中所有简繁转换方法的正确性
 *
 * @author legon
 * @version 0.0.1
 */
@DisplayName("OpenCCService 简繁转换测试")
class OpenCCServiceTest {

    // ==================== 基本转换测试 ====================

    @Test
    @DisplayName("简体转繁体 - 基本测试")
    void testSimplifiedToTraditional() {
        String simplified = "简体中文";
        String traditional = OpenCCService.simplifiedToTraditional(simplified);
        assertEquals("簡體中文", traditional);
    }

    @Test
    @DisplayName("繁体转简体 - 基本测试")
    void testTraditionalToSimplified() {
        String traditional = "繁體中文";
        String simplified = OpenCCService.traditionalToSimplified(traditional);
        assertEquals("繁体中文", simplified);
    }

    // ==================== 香港地区转换测试 ====================

    @Test
    @DisplayName("简体转香港繁体")
    void testSimplifiedToHongKong() {
        String simplified = "香港简体";
        String hongKong = OpenCCService.simplifiedToHongKong(simplified);
        assertNotNull(hongKong);
        assertFalse(hongKong.isEmpty());
        // 应该是繁体形式
        assertNotEquals(simplified, hongKong);
    }

    @Test
    @DisplayName("香港繁体转简体")
    void testHongKongToSimplified() {
        String hongKong = "香港繁體";
        String simplified = OpenCCService.hongKongToSimplified(hongKong);
        assertNotNull(simplified);
        assertFalse(simplified.isEmpty());
        assertEquals("香港繁体", simplified);
    }

    // ==================== 台湾地区转换测试 ====================

    @Test
    @DisplayName("简体转台湾繁体")
    void testSimplifiedToTaiwan() {
        String simplified = "台湾简体";
        String taiwan = OpenCCService.simplifiedToTaiwan(simplified);
        assertNotNull(taiwan);
        assertFalse(taiwan.isEmpty());
        assertNotEquals(simplified, taiwan);
    }

    @Test
    @DisplayName("台湾繁体转简体")
    void testTaiwanToSimplified() {
        String taiwan = "台灣繁體";
        String simplified = OpenCCService.taiwanToSimplified(taiwan);
        assertNotNull(simplified);
        assertFalse(simplified.isEmpty());
        assertEquals("台湾繁体", simplified);
    }

    @Test
    @DisplayName("简体转台湾繁体（含常用词汇）")
    void testSimplifiedToTaiwanWithPhrases() {
        // 测试词汇转换
        String software = "软件";
        String result1 = OpenCCService.simplifiedToTaiwanWithPhrases(software);
        assertEquals("軟體", result1);

        String mouse = "鼠标";
        String result2 = OpenCCService.simplifiedToTaiwanWithPhrases(mouse);
        assertEquals("滑鼠", result2);

        String network = "网络";
        String result3 = OpenCCService.simplifiedToTaiwanWithPhrases(network);
        assertEquals("網路", result3);
    }

    @Test
    @DisplayName("台湾繁体转简体（含常用词汇）")
    void testTaiwanToSimplifiedWithPhrases() {
        // 测试词汇转换
        String software = "軟體";
        String result1 = OpenCCService.taiwanToSimplifiedWithPhrases(software);
        assertEquals("软件", result1);

        String mouse = "滑鼠";
        String result2 = OpenCCService.taiwanToSimplifiedWithPhrases(mouse);
        assertEquals("鼠标", result2);

        String network = "網路";
        String result3 = OpenCCService.taiwanToSimplifiedWithPhrases(network);
        assertEquals("网络", result3);
    }

    // ==================== 繁体与其他地区转换测试 ====================

    @Test
    @DisplayName("繁体转香港繁体")
    void testTraditionalToHongKong() {
        String traditional = "繁體中文";
        String hongKong = OpenCCService.traditionalToHongKong(traditional);
        assertNotNull(hongKong);
        assertFalse(hongKong.isEmpty());
        assertEquals(traditional, hongKong); // 繁体和香港繁体应该相同
    }

    @Test
    @DisplayName("繁体转台湾繁体")
    void testTraditionalToTaiwan() {
        String traditional = "繁體中文";
        String taiwan = OpenCCService.traditionalToTaiwan(traditional);
        assertNotNull(taiwan);
        assertFalse(taiwan.isEmpty());
        assertEquals(traditional, taiwan); // 繁体和台湾繁体应该相同
    }

    // ==================== 边界条件测试 ====================

    @Test
    @DisplayName("空字符串转换")
    void testEmptyString() {
        String result = OpenCCService.simplifiedToTraditional("");
        assertEquals("", result);
    }

    @Test
    @DisplayName("null 值处理")
    void testNullString() {
        String result = OpenCCService.simplifiedToTraditional(null);
        assertNull(result);
    }

    @Test
    @DisplayName("纯英文内容 - 应保持不变")
    void testEnglishContent() {
        String english = "Hello World";
        String result = OpenCCService.simplifiedToTraditional(english);
        assertEquals(english, result);
    }

    @Test
    @DisplayName("中英文混合内容")
    void testMixedContent() {
        String mixed = "Hello 简体中文 World";
        String result = OpenCCService.simplifiedToTraditional(mixed);
        assertEquals("Hello 簡體中文 World", result);
    }

    @Test
    @DisplayName("数字和符号 - 应保持不变")
    void testNumbersAndSymbols() {
        String input = "1234567890 !@#$%^&*()";
        String result = OpenCCService.simplifiedToTraditional(input);
        assertEquals(input, result);
    }

    @Test
    @DisplayName("长文本转换")
    void testLongText() {
        String longText = "这是一个很长的文本，用于测试长文本的转换性能。".repeat(100);
        String result = OpenCCService.simplifiedToTraditional(longText);
        assertNotNull(result);
        assertFalse(result.isEmpty());
        // 验证转换确实发生了
        assertNotEquals(longText, result);
    }

    // ==================== 参数化测试 ====================

    @ParameterizedTest
    @DisplayName("简体转繁体 - 多组测试数据")
    @CsvSource({
        "中,中",
        "国,國",
        "汉,漢",
        "字,字",
        "龙,龍",
        "龟,龜",
        "门,門",
        "车,車"
    })
    void testSimplifiedToTraditionalParameterized(String simplified, String expectedTraditional) {
        String result = OpenCCService.simplifiedToTraditional(simplified);
        assertEquals(expectedTraditional, result);
    }

    @ParameterizedTest
    @DisplayName("繁体转简体 - 多组测试数据")
    @CsvSource({
        "中,中",
        "國,国",
        "漢,汉",
        "字,字",
        "龍,龙",
        "龜,龟",
        "門,门",
        "車,车"
    })
    void testTraditionalToSimplifiedParameterized(String traditional, String expectedSimplified) {
        String result = OpenCCService.traditionalToSimplified(traditional);
        assertEquals(expectedSimplified, result);
    }
}
