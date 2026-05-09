package com.legon.chinesetranslation.actions;

import com.legon.chinesetranslation.OpenCCService;
import org.jetbrains.annotations.NotNull;

/**
 * 简体转繁体 Action
 *
 * @author legon
 * @version 0.0.1
 */
public class SimplifiedToTraditionalAction extends BaseTranslationAction {

    /**
     * 执行简体到繁体的转换
     *
     * @param text 简体中文字符串
     * @return 繁体中文字符串
     */
    @Override
    @NotNull
    protected String translate(@NotNull String text) {
        return OpenCCService.simplifiedToTraditional(text);
    }
}
