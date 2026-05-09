package com.legon.chinesetranslation.actions;

import com.legon.chinesetranslation.OpenCCService;
import org.jetbrains.annotations.NotNull;

/**
 * 繁体转台湾繁体 Action
 *
 * @author legon
 * @version 0.0.1
 */
public class TraditionalToTaiwanAction extends BaseTranslationAction {

    /**
     * 执行繁体到台湾繁体的转换
     *
     * @param text 繁体中文字符串
     * @return 台湾繁体中文字符串
     */
    @Override
    @NotNull
    protected String translate(@NotNull String text) {
        return OpenCCService.traditionalToTaiwan(text);
    }
}
