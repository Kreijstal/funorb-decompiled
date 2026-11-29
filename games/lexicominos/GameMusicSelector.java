/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class GameMusicSelector {
    static ArchiveSourceManager field_a;
    static String field_b;
    static RgbSprite[] field_c;

    final static void switchToGameMusicTrack(int param0, int param1, int param2, boolean param3) {
        if (ImageProducerRasterBuffer.field_i[param2] == null) {
          return;
        }
        AgeValidator.field_n = param2;
        if (param0 != 0) {
          return;
        }
        CrossfadingMidiPcmStream.field_n.switchTrack((byte) 76, param1, ImageProducerRasterBuffer.field_i[AgeValidator.field_n], (param3 ? 30 : 60) * AudioOutput.field_r / 22050);
    }

    public static void clearStaticReferences(int param0) {
        field_c = null;
        field_b = null;
        if (param0 != 60) {
          field_a = (ArchiveSourceManager) null;
        }
        field_a = null;
    }

    final static IndexedSprite loadIndexedSpriteByName(String param0, ResourceArchive param1, boolean param2, String param3) {
        int var4_int = 0;
        RuntimeException var4 = null;
        int var5 = 0;
        IndexedSprite stackIn_2_0 = null;
        IndexedSprite stackIn_4_0 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var4_int = param1.getGroupIdByName(param0, (byte) -89);
          if (param2) {
            stackIn_2_0 = (IndexedSprite) null;
            return stackIn_2_0;
          }
          var5 = param1.getFileIdByName(param3, -27964, var4_int);
          stackIn_4_0 = ProgressDialog.loadFirstIndexedSpriteById(-40, param1, var4_int, var5);
          return stackIn_4_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_7_0 = var4;
          stackIn_7_1 = new StringBuilder().append("nh.C(");
          if (param0 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          stackIn_10_1 = ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',');
          if (param1 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          stackIn_13_1 = ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(')').toString());
        }
    }

    final static String repeatCharacter(char param0, int param1, byte param2) {
        int var4 = 0;
        int var5 = Lexicominos.field_L ? 1 : 0;
        if (param2 < 44) {
          field_c = (RgbSprite[]) null;
        }
        char[] var6 = new char[param1];
        char[] var3 = var6;
        for (var4 = 0; var4 < param1; var4++) {
          var6[var4] = param0;
        }
        return new String(var6);
    }

    static {
        field_b = "That name is not available";
    }
}
