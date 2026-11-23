package net.mehvahdjukaar.amendments.client.gui;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.components.MultilineTextField;
import net.minecraft.client.gui.components.Whence;
import net.minecraft.client.input.KeyEvent;
import org.jetbrains.annotations.Nullable;

import java.util.Objects;

public class StyledTextHelper {

    private static final char TOKEN = ChatFormatting.PREFIX_CODE;

    //MultilineTextField#insertText runs the input through StringUtil.filterText which eats the format
    //token, so we have to rebuild the whole value and put the cursor back ourselves
    public static void insertStyledText(MultilineTextField field, String text, ChatFormatting color, ChatFormatting style) {
        String wanted = modifier(color, style);
        String previous = previousModifier(field);
        boolean changesStyle = !Objects.equals(wanted, previous);
        String insert = changesStyle ? wanted + text : text;

        MultilineTextField.StringView selected = field.getSelected();
        String value = field.value();
        StringBuilder sb = new StringBuilder(value).replace(selected.beginIndex(), selected.endIndex(), insert);
        int cursor = selected.beginIndex() + insert.length();
        //typing in the middle of already styled text, put the old style back after us
        if (changesStyle && previous != null && selected.endIndex() < value.length()) {
            sb.insert(cursor, previous);
        }
        field.setValue(sb.toString());
        field.seekCursor(Whence.ABSOLUTE, cursor);
    }

    //false means vanilla handles key
    public static boolean keyPressed(MultilineTextField field, KeyEvent event) {
        if (event.hasControlDownWithQuirk()) {
            return false;
        }
        int key = event.key();
        if (key == InputConstants.KEY_LEFT || key == InputConstants.KEY_RIGHT) {
            field.setSelecting(event.hasShiftDown());
            moveBy(field, key == InputConstants.KEY_LEFT ? -1 : 1);
            return true;
        }
        if (key == InputConstants.KEY_BACKSPACE || key == InputConstants.KEY_DELETE) {
            if (field.hasSelection()) return false;
            field.setSelecting(false);
            removeFromCursor(field, (key == InputConstants.KEY_BACKSPACE) ? -1 : 1);
            return true;
        }
        return false;
    }

    private static void removeFromCursor(MultilineTextField field, int direction) {
        String msg = field.value();
        int cursorPos = field.cursor();
        boolean hasTokenAtCursor = cursorPos < msg.length() && msg.charAt(cursorPos) == TOKEN;
        if (direction < 0) {
            int k = getIndexBeforeToken(direction, msg, cursorPos);
            if (cursorPos == msg.length() || hasTokenAtCursor) {
                direction = k;
            }
            field.deleteText(direction);
            if (k != direction) {
                moveBy(field, k + 1);
            }
        } else {
            if (hasTokenAtCursor) {
                moveBy(field, direction);
                removeFromCursor(field, -1);
            } else field.deleteText(direction);
        }
    }

    private static int getIndexBeforeToken(int i, String msg, int cursorPos) {
        int p = cursorPos - 3;
        if (p >= 0 && msg.length() > p &&
                msg.charAt(p) == TOKEN) {
            i = -3;
            int p1 = cursorPos - 5;
            if (p1 >= 0 && msg.charAt(p1) == TOKEN) {
                i = -5;
            }
        }
        return i;
    }

    private static void moveBy(MultilineTextField field, int i) {
        String msg = field.value();
        int cursorPos = field.cursor();
        if (i < 0) {
            i = getIndexBeforeToken(i, msg, cursorPos);
        } else {
            if (cursorPos < msg.length() && msg.charAt(cursorPos) == TOKEN) {
                i = 3;
                int p = cursorPos + 2;
                if (p < msg.length() && msg.charAt(p) == TOKEN) {
                    i = 5;
                }
            }
        }
        field.seekCursor(Whence.RELATIVE, i);
    }

    private static String modifier(ChatFormatting color, ChatFormatting style) {
        String s = color.toString();
        if (style != ChatFormatting.RESET) s += style.toString();
        return s;
    }

    @Nullable
    private static String previousModifier(MultilineTextField field) {
        String text = field.value();
        for (int i = Math.min(field.cursor(), text.length()) - 1; i >= 0; i--) {
            if (text.charAt(i) != TOKEN) continue;
            int start = i;
            int end = i + 2;
            if (i >= 2 && text.charAt(i - 2) == TOKEN) start -= 2;
            if (end <= text.length()) return text.substring(start, end);
        }
        return null;
    }
}
