/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class ArchiveProvider {
    static QuickChatParameterType field_d;
    static int[] field_e;
    static int[] field_b;
    static NineSliceFrame field_c;
    static IndexedSprite[] field_f;
    static IndexedSprite[] field_a;

    abstract int getGroupRequestProgressPercent(int param0, int param1);

    abstract ArchiveIndex loadIndex(byte param0);

    public static void clearStaticReferences(int param0) {
        field_c = null;
        field_b = null;
        field_d = null;
        field_f = null;
        field_a = null;
        if (param0 < 36) {
          return;
        }
        field_e = null;
    }

    abstract byte[] takeGroupData(int param0, int param1);

    final static void drawMembershipScreenshotPreview(int param0) {
        RuntimeException decompiledCaughtException = null;
        RgbSprite var1 = null;
        RuntimeException var1_ref = null;
        int var2_int = 0;
        Object var2 = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        RgbSprite var6 = null;
        RgbSprite var7 = null;
        RgbSprite var8 = null;
        int var3Lifetime1;
        var4 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        try {
          SoftwareRasterizer.drawRectangleOutline(243, 197, 369, 143, 16777215);
          SoftwareRasterizer.fillRectangle(244, 198, 367, 141, 0);
          if (null == ClientException.field_e) {
            if (ByteArrayPoolSupport.field_f != null) {
              ByteArrayPoolSupport.field_f.drawParagraph(AlienBackgroundArtwork.field_e, 245, 199, 365, 139, 16777215, -1, 1, 1, 0);
            }
            return;
          }
          if (param0 != 139) {
            return;
          }
          var6 = ClientException.field_e[MusicPatch.field_k];
          var1 = var6;
          if (var6 != null) {
            var6.draw(245, 199);
          } else {
            if (null != ByteArrayPoolSupport.field_f) {
              ByteArrayPoolSupport.field_f.drawParagraph(AlienBackgroundArtwork.field_e, 245, 199, 365, 139, 16777215, -1, 1, 1, 0);
            }
          }
          if (InterfaceThemeAndRosterSupport.field_b < StrongCacheEntry.field_F) {
            var7 = ClientException.field_e[ModalDialog.field_L];
            if (var7 != null) {
              var2_int = InterfaceThemeAndRosterSupport.field_b * (60 + var7.field_z) / StrongCacheEntry.field_F;
              var3 = var2_int - 30;
              if (!TextButtonPainter.field_B) {
                DirectByteStorage.drawSpriteWithHorizontalOpacityGradient(var7, 256 * (-var3 + var7.field_z) / 30, var3 * -256 / 30, (byte) 110, 199, 245);
              } else {
                DirectByteStorage.drawSpriteWithHorizontalOpacityGradient(var7, -256 * var3 / 30, (-var3 + var7.field_z) * 256 / 30, (byte) 77, 199, 245);
              }
            }
          }
          if (null != ByteArrayPoolSupport.field_f) {
            var2 = null;
            var5 = 0;
            var3Lifetime1 = var5;
            while (var5 < ClientException.field_e.length) {
              var8 = ClientException.field_e[var5];
              if (var8 != null && (var8.field_z != 365 ||
                var8.field_C != 139)) {
                if (var2 == null) {
                  var2 = Integer.toString(var5);
                } else {
                  var2 = (String) (var2) + ", " + var5;
                }
              }
              var5++;
            }
            if (var2 == null) {
              return;
            }
            ByteArrayPoolSupport.field_f.drawParagraph("Screenshot(s) " + (String) (var2) + " is/are the wrong size! Should be " + 365 + "<times>" + 139, 245, 199, 365, 139, 16737843, 0, 1, 1, 0);
            return;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1_ref = decompiledCaughtException;
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) var1_ref), "wd.L(" + param0 + ')');
        }
    }

    static {
        field_d = new QuickChatParameterType(10, 2, 2, 0);
        field_b = new int[8192];
        field_e = new int[12];
    }
}
