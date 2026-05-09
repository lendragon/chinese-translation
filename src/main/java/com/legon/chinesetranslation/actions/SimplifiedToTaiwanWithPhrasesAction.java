package com.legon.chinesetranslation.actions;

import com.legon.chinesetranslation.OpenCCService;
import org.jetbrains.annotations.NotNull;

/**
 * 简体转台湾繁体（含常用词汇） Action
 *
 * @author legon
 * @version 0.0.1
 */
public class SimplifiedToTaiwanWithPhrasesAction extends BaseTranslationAction {

    /**
     * 执行简体到台湾繁体（含常用词汇）的转换
     *
     * @param text 简体中文字符串
     * @return 台湾繁体中文字符串（含常用词汇）
     */
    @Override
    @NotNull
    protected String translate(@NotNull String text) {
        return OpenCCService.simplifiedToTaiwanWithPhrases(text);
    }
}
