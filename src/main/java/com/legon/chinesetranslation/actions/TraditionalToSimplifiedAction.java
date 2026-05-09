package com.legon.chinesetranslation.actions;

import com.legon.chinesetranslation.OpenCCService;
import org.jetbrains.annotations.NotNull;

/**
 * 繁体转简体 Action
 *
 * @author legon
 * @version 0.0.1
 */
public class TraditionalToSimplifiedAction extends BaseTranslationAction {

    /**
     * 执行繁体到简体的转换
     *
     * @param text 繁体中文字符串
     * @return 简体中文字符串
     */
    @Override
    @NotNull
    protected String translate(@NotNull String text) {
        return OpenCCService.traditionalToSimplified(text);
    }
}
