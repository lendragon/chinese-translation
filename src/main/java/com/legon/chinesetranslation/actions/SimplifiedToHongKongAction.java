package com.legon.chinesetranslation.actions;

import com.legon.chinesetranslation.OpenCCService;
import org.jetbrains.annotations.NotNull;

/**
 * 简体转香港繁体 Action
 *
 * @author legon
 * @version 0.0.1
 */
public class SimplifiedToHongKongAction extends BaseTranslationAction {

    /**
     * 执行简体到香港繁体的转换
     *
     * @param text 简体中文字符串
     * @return 香港繁体中文字符串
     */
    @Override
    @NotNull
    protected String translate(@NotNull String text) {
        return OpenCCService.simplifiedToHongKong(text);
    }
}
