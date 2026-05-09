package com.legon.chinesetranslation.actions;

import com.legon.chinesetranslation.OpenCCService;
import org.jetbrains.annotations.NotNull;

/**
 * 台湾繁体转简体 Action
 *
 * @author legon
 * @version 0.0.1
 */
public class TaiwanToSimplifiedAction extends BaseTranslationAction {

    /**
     * 执行台湾繁体到简体的转换
     *
     * @param text 台湾繁体中文字符串
     * @return 简体中文字符串
     */
    @Override
    @NotNull
    protected String translate(@NotNull String text) {
        return OpenCCService.taiwanToSimplified(text);
    }
}
