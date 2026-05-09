package com.legon.chinesetranslation.actions;

import com.legon.chinesetranslation.OpenCCService;
import org.jetbrains.annotations.NotNull;

/**
 * 繁体转香港繁体 Action
 *
 * @author legon
 * @version 0.0.1
 */
public class TraditionalToHongKongAction extends BaseTranslationAction {

    /**
     * 执行繁体到香港繁体的转换
     *
     * @param text 繁体中文字符串
     * @return 香港繁体中文字符串
     */
    @Override
    @NotNull
    protected String translate(@NotNull String text) {
        return OpenCCService.traditionalToHongKong(text);
    }
}
