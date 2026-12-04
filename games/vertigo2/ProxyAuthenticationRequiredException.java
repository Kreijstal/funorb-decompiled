/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class ProxyAuthenticationRequiredException extends IOException {
    static ConnectionPhase field_d;
    static boolean field_b;
    static String field_h;
    static IndexedSprite[] field_e;
    static boolean field_a;
    static BufferedRandomAccessFile[] field_g;
    static int field_c;
    static int field_f;

    final static int floorMod(int param0, int param1, int param2) {
        int var3 = param1 >> 31 & -1 + param2;
        if (param0 >= 32) {
          return var3 + (param1 + (param1 >>> 31)) % param2;
        }
        field_a = true;
        return var3 + (param1 + (param1 >>> 31)) % param2;
    }

    final static void positionQuickChatMenu(int param0, int param1, int param2, int param3, int param4, int param5, int param6) {
        BirthDateChatEnableForm.field_L.setBoundsAndResetScroll(88, param0, param3, param2, param6);
        if (param4 == -4803) {
          if (TextureOperator.field_n != null) {
            TextureOperator.field_n.layoutQuickChatMenu(param3, param3, param1, param5, -FullscreenStatusDialog.field_Y + param5, -126);
          }
          return;
        }
    }

    ProxyAuthenticationRequiredException(String param0) {
        super(param0);
    }

    final static void drawChatContextMenusAndPrompts(byte param0, boolean param1) {
        if (NumericDateInputWidget.field_S != null) {
          WidgetWrapper.drawPointerTooltip(NumericDateInputWidget.field_S, false);
        }
        if (null != ContactNamePrompt.field_Lb) {
          ContactNamePrompt.field_Lb.drawContextMenu(param1, -64);
          BezierTexturePrimitive.drawContactListPrompt(3206, param1);
          if (WeaveTextureFilter.field_z == null) {
            CellularNoiseTextureFilter.drawActiveChatOverlay(param1, (byte) -110);
            if (param0 == 53) {
              return;
            }
            field_g = (BufferedRandomAccessFile[]) null;
            return;
          }
          WeaveTextureFilter.field_z.drawWidgetAtYOffset(param1, 0);
          CellularNoiseTextureFilter.drawActiveChatOverlay(param1, (byte) -110);
          if (param0 != 53) {
            field_g = (BufferedRandomAccessFile[]) null;
            return;
          }
          return;
        }
        BezierTexturePrimitive.drawContactListPrompt(3206, param1);
        if (WeaveTextureFilter.field_z != null) {
          WeaveTextureFilter.field_z.drawWidgetAtYOffset(param1, 0);
          CellularNoiseTextureFilter.drawActiveChatOverlay(param1, (byte) -110);
          if (param0 == 53) {
            return;
          }
          field_g = (BufferedRandomAccessFile[]) null;
          return;
        }
        CellularNoiseTextureFilter.drawActiveChatOverlay(param1, (byte) -110);
        if (param0 == 53) {
          return;
        }
        field_g = (BufferedRandomAccessFile[]) null;
    }

    public static void clearStaticReferences(byte param0) {
        field_d = null;
        field_g = null;
        field_h = null;
        field_e = null;
        int var1 = 80 / ((-45 - param0) / 57);
    }

    static {
        field_h = "Yes";
        field_c = 0;
    }
}
