package com.legon.chinesetranslation.actions;

import com.legon.chinesetranslation.OpenCCService;
import org.jetbrains.annotations.NotNull;

/**
 * 台湾繁体转简体（含常用词汇） Action
 *
 * @author legon
 * @version 0.0.1
 */
public class TaiwanToSimplifiedWithPhrasesAction extends BaseTranslationAction {

    /**
     * 执行台湾繁体到简体（含常用词汇）的转换
     *
     * @param text 台湾繁体中文字符串（含常用词汇）
     * @return 简体中文字符串
     */
    @Override
    @NotNull
    protected String translate(@NotNull String text) {
        return OpenCCService.taiwanToSimplifiedWithPhrases(text);
    }
}
