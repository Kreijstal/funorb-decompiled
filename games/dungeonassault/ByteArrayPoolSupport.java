/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ByteArrayPoolSupport {
    static boolean field_g;
    static boolean field_c;
    static int field_b;
    static boolean field_e;
    static PlatformTaskDispatcher field_f;
    static String field_a;
    static String field_d;

    final synchronized static byte[] acquireByteArray(int param0, boolean param1) {
        int fieldTemp$3 = 0;
        int fieldTemp$4 = 0;
        int fieldTemp$5 = 0;
        int var2 = 0;
        int dupTemp$6 = 0;
        byte[][] arrayValue$7 = null;
        byte[] var2_ref_byte__;
        byte[] var3;
        byte[] var2_ref_byte__Lifetime1;
        byte[] var2_ref_byte__Lifetime2;
        if (param0 == 100 &&
          TextLineMetrics.field_g > 0) {
          fieldTemp$3 = TextLineMetrics.field_g - 1;
          TextLineMetrics.field_g = TextLineMetrics.field_g - 1;
          var2_ref_byte__ = ClientOverlayActionSupport.field_d[fieldTemp$3];
          ClientOverlayActionSupport.field_d[TextLineMetrics.field_g] = null;
          return var2_ref_byte__;
        }
        if (param1) {
          field_c = true;
        }
        if (param0 == 5000 &&
          0 < IntrusiveDequeCursor.field_a) {
          fieldTemp$4 = IntrusiveDequeCursor.field_a - 1;
          IntrusiveDequeCursor.field_a = IntrusiveDequeCursor.field_a - 1;
          var2_ref_byte__Lifetime1 = ClientSecureRandomState.field_c[fieldTemp$4];
          ClientSecureRandomState.field_c[IntrusiveDequeCursor.field_a] = null;
          return var2_ref_byte__Lifetime1;
        }
        if (param0 == 30000 &&
          AchievementIconEntry.field_s > 0) {
          fieldTemp$5 = AchievementIconEntry.field_s - 1;
          AchievementIconEntry.field_s = AchievementIconEntry.field_s - 1;
          var2_ref_byte__Lifetime2 = UiWidget.field_l[fieldTemp$5];
          UiWidget.field_l[AchievementIconEntry.field_s] = null;
          return var2_ref_byte__Lifetime2;
        }
        if (IndexedSpriteState.field_c != null) {
          for (var2 = 0; var2 < MainMenuTitleArtwork.field_c.length; var2++) {
            if (param0 == MainMenuTitleArtwork.field_c[var2] &&
              0 < RaiderStatChangeText.field_c[var2]) {
              dupTemp$6 = RaiderStatChangeText.field_c[var2] - 1;
              arrayValue$7 = IndexedSpriteState.field_c[var2];
              RaiderStatChangeText.field_c[var2] = dupTemp$6;
              var3 = arrayValue$7[dupTemp$6];
              IndexedSpriteState.field_c[var2][RaiderStatChangeText.field_c[var2]] = null;
              return var3;
            }
          }
        }
        return new byte[param0];
    }

    public static void clearStaticReferences(int param0) {
        field_a = null;
        field_d = null;
        if (param0 != 0) {
          String var2 = (String) null;
          ByteArrayPoolSupport.loadRaiderActionSoundEffects(114, (String) null, -104, -11, 95, -38, (String) null, (String) null);
        }
        field_f = null;
    }

    final static void loadRaiderActionSoundEffects(int param0, String param1, int param2, int param3, int param4, int param5, String param6, String param7) {
        RaiderDefinition stackIn_5_0 = null;
        SoundEffect stackIn_6_1 = null;
        RaiderDefinition stackIn_8_0 = null;
        SoundEffect stackIn_9_1 = null;
        RaiderDefinition stackIn_13_0 = null;
        SoundEffect stackIn_14_1 = null;
        RuntimeException stackIn_18_0 = null;
        StringBuilder stackIn_18_1 = null;
        String stackIn_19_2 = null;
        StringBuilder stackIn_21_1 = null;
        String stackIn_22_2 = null;
        StringBuilder stackIn_24_1 = null;
        String stackIn_25_2 = null;
        RuntimeException decompiledCaughtException = null;
        RaiderDefinition var8 = null;
        RuntimeException var8_ref = null;
        String var9 = null;
        try {
          var8 = RaiderTypeDefinitions.field_b[param2];
          if (var8 == null) {
            return;
          }
          stackIn_5_0 = var8;
          if (param7 != null) {
            stackIn_6_1 = BufferedRandomAccessFile.loadNamedSoundEffect(false, param0, "da_raider_" + param7);
          } else {
            stackIn_6_1 = null;
          }
          stackIn_5_0.field_p = stackIn_6_1;
          stackIn_8_0 = var8;
          if (param1 == null) {
            stackIn_9_1 = null;
          } else {
            stackIn_9_1 = BufferedRandomAccessFile.loadNamedSoundEffect(false, param3, "da_raider_" + param1);
          }
          stackIn_8_0.field_g = stackIn_9_1;
          if (param4 < 123) {
            var9 = (String) null;
            ByteArrayPoolSupport.loadRaiderActionSoundEffects(19, (String) null, 101, 48, 18, -38, (String) null, (String) null);
          }
          stackIn_13_0 = var8;
          if (param6 != null) {
            stackIn_14_1 = BufferedRandomAccessFile.loadNamedSoundEffect(false, param5, "da_raider_" + param6);
          } else {
            stackIn_14_1 = null;
          }
          stackIn_13_0.field_a = stackIn_14_1;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var8_ref = decompiledCaughtException;
          stackIn_18_0 = var8_ref;
          stackIn_18_1 = new StringBuilder().append("kn.B(").append(param0).append(',');
          if (param1 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          stackIn_21_1 = ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(',');
          if (param6 == null) {
            stackIn_22_2 = "null";
          } else {
            stackIn_22_2 = "{...}";
          }
          stackIn_24_1 = ((StringBuilder) (Object) stackIn_21_1).append(stackIn_22_2).append(',');
          if (param7 == null) {
            stackIn_25_2 = "null";
          } else {
            stackIn_25_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_18_0), ((StringBuilder) (Object) stackIn_24_1).append(stackIn_25_2).append(')').toString());
        }
    }

    final static RgbSprite[] loadOpaqueSpriteFramesByName(ResourceArchive param0, String param1, String param2, int param3) {
        int var4_int = 0;
        RuntimeException var4 = null;
        int var5 = 0;
        RgbSprite[] stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var4_int = param0.getGroupIdByName(param1, 1000);
          if (param3 >= -43) {
            field_c = true;
          }
          var5 = param0.getFileIdByName(0, param2, var4_int);
          stackIn_3_0 = DraggableWidgetContainer.loadOpaqueSpriteFramesById(0, var4_int, var5, param0);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_6_0 = var4;
          stackIn_6_1 = new StringBuilder().append("kn.D(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          stackIn_9_1 = ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',');
          if (param1 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          stackIn_12_1 = ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',');
          if (param2 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',').append(param3).append(')').toString());
        }
    }

    static {
        field_a = "Retry";
        field_d = "Open in popup window";
    }
}
