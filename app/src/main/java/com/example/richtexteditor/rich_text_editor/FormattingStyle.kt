package com.example.richtexteditor.rich_text_editor

import com.example.richtexteditor.rich_text_editor.util.TextColor
import com.example.richtexteditor.rich_text_editor.util.TextFontFamily
import com.example.richtexteditor.rich_text_editor.util.TextSize

data class FormattingStyle(
    val isBold: Boolean,
    val isItalic: Boolean,
    val isUnderline: Boolean,
    val color: TextColor,
    val fontFamily: TextFontFamily,
    val fontSize: TextSize
)