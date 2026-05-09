package com.legon.chinesetranslation.actions;

import com.intellij.openapi.actionSystem.AnAction;
import com.intellij.openapi.actionSystem.AnActionEvent;
import com.intellij.openapi.actionSystem.CommonDataKeys;
import com.intellij.openapi.command.WriteCommandAction;
import com.intellij.openapi.editor.Document;
import com.intellij.openapi.editor.Editor;
import com.intellij.openapi.editor.SelectionModel;
import com.intellij.openapi.project.Project;
import com.intellij.openapi.ui.Messages;
import com.intellij.openapi.util.TextRange;
import org.jetbrains.annotations.NotNull;

/**
 * 简繁转换 Action 基类
 * <p>
 * 提供通用的文本转换逻辑：
 * 1. 获取选中文本或当前行
 * 2. 调用子类实现的转换方法
 * 3. 替换文档内容
 * <p>
 * 子类只需实现 {@link #translate(String)} 方法即可
 *
 * @author legon
 * @version 0.0.1
 * @see AnAction
 */
public abstract class BaseTranslationAction extends AnAction {

    /**
     * 执行转换操作
     * <p>
     * 这是 AnAction 的入口方法，当用户触发 Action 时调用
     *
     * @param event 包含环境信息的 Action 事件
     */
    @Override
    public void actionPerformed(@NotNull AnActionEvent event) {
        // 获取项目和编辑器
        Project project = event.getProject();
        Editor editor = event.getData(CommonDataKeys.EDITOR);

        // 检查必要的环境
        if (editor == null || project == null) {
            Messages.showErrorDialog("No active editor found", "Chinese Translation Error");
            return;
        }

        try {
            // 执行转换操作
            performTranslation(project, editor);
        } catch (Exception ex) {
            Messages.showErrorDialog(
                "Translation failed: " + ex.getMessage(),
                "Chinese Translation Error"
            );
        }
    }

    /**
     * 执行实际的转换操作
     * <p>
     * 包含以下步骤：
     * 1. 获取选中文本或当前行
     * 2. 调用子类的转换方法
     * 3. 在写命令中替换文本
     * 4. 更新选区到转换后的文本
     *
     * @param project 当前项目
     * @param editor 当前编辑器
     */
    private void performTranslation(@NotNull Project project, @NotNull Editor editor) {
        Document document = editor.getDocument();
        SelectionModel selectionModel = editor.getSelectionModel();

        // 获取选中文本或当前行
        TextRange textRange = getTextRange(editor, document, selectionModel);
        String textToTranslate = document.getText(textRange);

        // 如果文本为空，直接返回
        if (textToTranslate.isEmpty()) {
            return;
        }

        // 执行转换
        String translatedText = translate(textToTranslate);

        // 在写命令中替换文本
        WriteCommandAction.runWriteCommandAction(project, () -> {
            document.replaceString(textRange.getStartOffset(), textRange.getEndOffset(), translatedText);
        });

        // 更新选区为转换后的文本
        int newSelectionEnd = textRange.getStartOffset() + translatedText.length();
        editor.getCaretModel().moveToOffset(newSelectionEnd);
        editor.getSelectionModel().setSelection(textRange.getStartOffset(), newSelectionEnd);
    }

    /**
     * 获取待翻译的文本范围
     * <p>
     * 如果有选中文本则返回选区，否则返回当前行
     *
     * @param editor 编辑器对象
     * @param document 文档对象
     * @param selectionModel 选区模型
     * @return 文本范围
     */
    @NotNull
    private TextRange getTextRange(@NotNull Editor editor, @NotNull Document document, @NotNull SelectionModel selectionModel) {
        if (selectionModel.hasSelection()) {
            // 有选中文本，返回选区
            int startOffset = selectionModel.getSelectionStart();
            int endOffset = selectionModel.getSelectionEnd();
            return new TextRange(startOffset, endOffset);
        } else {
            // 没有选中文本，获取当前行
            int caretOffset = editor.getCaretModel().getOffset();
            int lineNumber = document.getLineNumber(caretOffset);
            int lineStartOffset = document.getLineStartOffset(lineNumber);
            int lineEndOffset = document.getLineEndOffset(lineNumber);
            return new TextRange(lineStartOffset, lineEndOffset);
        }
    }

    /**
     * 子类必须实现的转换方法
     * <p>
     * 每个具体的 Action 类实现此方法，调用对应的转换逻辑
     *
     * @param text 待转换的文本
     * @return 转换后的文本
     */
    @NotNull
    protected abstract String translate(@NotNull String text);
}
