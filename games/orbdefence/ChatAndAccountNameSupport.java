/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ChatAndAccountNameSupport {
    static boolean field_b;
    static int field_a;
    static CrossfadingMidiPcmStream field_f;
    static int[] field_c;
    static int field_e;
    static String field_d;

    final static SocialContactEntry findIgnoredPlayer(String param0, int param1) {
        int var2_int = 0;
        String var3 = null;
        SocialContactEntry var4 = null;
        String var5 = null;
        int var6 = 0;
        CharSequence var7 = null;
        CharSequence var8 = null;
        Object stackIn_10_0 = null;
        SocialContactEntry stackIn_16_0 = null;
        RuntimeException stackIn_21_0 = null;
        StringBuilder stackIn_21_1 = null;
        String stackIn_22_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        var6 = OrbDefence.field_D ? 1 : 0;
        try {
          if (null == ArchiveNetworkClient.field_c) {
            return null;
          }
          if (param0 == null) {
            return null;
          }
          if (0 == param0.length()) {
            return null;
          }
          var2_int = 90 / ((34 - param1) / 63);
          var7 = (CharSequence) ((Object) param0);
          var3 = AccountNameAndSpriteSupport.normalizeAccountName(-28, var7);
          if (var3 == null) {
            stackIn_10_0 = null;
            return (SocialContactEntry) (stackIn_10_0);
          }
          var4 = (SocialContactEntry) (ArchiveNetworkClient.field_c.findByKey((byte) 125, (long)var3.hashCode()));
          while (true) {
            if (var4 == null) {
              return null;
            }
            var8 = (CharSequence) ((Object) var4.field_db);
            var5 = AccountNameAndSpriteSupport.normalizeAccountName(-102, var8);
            if (!var5.equals(var3)) {
              var4 = (SocialContactEntry) (ArchiveNetworkClient.field_c.findNextByKey((byte) -33));
              continue;
            }
            break;
          }
          stackIn_16_0 = var4;
          return stackIn_16_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_21_0 = var2;
          stackIn_21_1 = new StringBuilder().append("gi.E(");
          if (param0 == null) {
            stackIn_22_2 = "null";
          } else {
            stackIn_22_2 = "{...}";
          }
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) stackIn_21_0), ((StringBuilder) (Object) stackIn_21_1).append(stackIn_22_2).append(',').append(param1).append(')').toString());
        }
    }

    public static void clearChatSupportReferences(boolean param0) {
        if (param0) {
          field_f = null;
          field_d = null;
          field_c = null;
          return;
        }
        String var2 = (String) null;
        ChatAndAccountNameSupport.findIgnoredPlayer((String) null, -123);
        field_f = null;
        field_d = null;
        field_c = null;
    }

    final static void publishAccountNameSuggestions(String[] args, byte param1) {
        RuntimeException var2 = null;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 > -57) {
            field_f = (CrossfadingMidiPcmStream) null;
          }
          if (TickSliderPainter.field_j != null) {
            TickSliderPainter.field_j.field_M.setNameSuggestions(args, (byte) -34);
          }
          if (SocialContactEntry.field_bb == null) {
            return;
          }
          SocialContactEntry.field_bb.field_I.setNameSuggestions(args, (byte) -34);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_10_0 = var2;
          stackIn_10_1 = new StringBuilder().append("gi.B(");
          if (args == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param1).append(')').toString());
        }
    }

    final static void drawHalfBlendedFlatTriangle(int param0, int param1, int param2, int param3, int param4, int param5, int param6, int param7) {
        int var9 = OrbDefence.field_D ? 1 : 0;
        if (param4 < -7) {
          if (param3 >= param6) {
            if (param3 < param1) {
              DelegatingCanvas.rasterizeHalfBlendTriangle(SoftwareRasterizer.field_b, param3, param2, param7, 30979, param5, param6, param0, param1);
              return;
            }
            if (param1 > param6) {
              DelegatingCanvas.rasterizeHalfBlendTriangle(SoftwareRasterizer.field_b, param1, param7, param2, 30979, param5, param6, param0, param3);
              return;
            }
            DelegatingCanvas.rasterizeHalfBlendTriangle(SoftwareRasterizer.field_b, param6, param7, param5, 30979, param2, param1, param0, param3);
            return;
          }
          if (param6 < param1) {
            DelegatingCanvas.rasterizeHalfBlendTriangle(SoftwareRasterizer.field_b, param6, param2, param5, 30979, param7, param3, param0, param1);
            return;
          }
          if (param1 <= param3) {
            DelegatingCanvas.rasterizeHalfBlendTriangle(SoftwareRasterizer.field_b, param3, param5, param7, 30979, param2, param1, param0, param6);
            return;
          }
          DelegatingCanvas.rasterizeHalfBlendTriangle(SoftwareRasterizer.field_b, param1, param5, param2, 30979, param7, param3, param0, param6);
          return;
        }
        field_e = 95;
        if (param3 >= param6) {
          if (param3 < param1) {
            DelegatingCanvas.rasterizeHalfBlendTriangle(SoftwareRasterizer.field_b, param3, param2, param7, 30979, param5, param6, param0, param1);
            return;
          }
          if (param1 > param6) {
            DelegatingCanvas.rasterizeHalfBlendTriangle(SoftwareRasterizer.field_b, param1, param7, param2, 30979, param5, param6, param0, param3);
            return;
          }
          DelegatingCanvas.rasterizeHalfBlendTriangle(SoftwareRasterizer.field_b, param6, param7, param5, 30979, param2, param1, param0, param3);
          return;
        }
        if (param6 < param1) {
          DelegatingCanvas.rasterizeHalfBlendTriangle(SoftwareRasterizer.field_b, param6, param2, param5, 30979, param7, param3, param0, param1);
          return;
        }
        if (param1 <= param3) {
          DelegatingCanvas.rasterizeHalfBlendTriangle(SoftwareRasterizer.field_b, param3, param5, param7, 30979, param2, param1, param0, param6);
          return;
        }
        DelegatingCanvas.rasterizeHalfBlendTriangle(SoftwareRasterizer.field_b, param1, param5, param2, 30979, param7, param3, param0, param6);
    }

    static int bitwiseXor(int param0, int param1) {
        return param0 ^ param1;
    }

    static {
        field_c = new int[8192];
        field_e = 0;
        field_d = "You have 1 unread message!";
    }
}
