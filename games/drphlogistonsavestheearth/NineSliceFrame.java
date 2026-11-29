/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class NineSliceFrame {
    private RgbSprite[] field_c;
    static String field_b;
    static String field_a;

    public static void clearFrameSharedReferences(boolean param0) {
        field_a = null;
        if (param0) {
          ChatMessage var2 = (ChatMessage) null;
          NineSliceFrame.appendUniqueChatMessage((ChatMessage) null, 112);
          field_b = null;
          return;
        }
        field_b = null;
    }

    final static void appendUniqueChatMessage(ChatMessage param0, int param1) {
        int var2_int = 0;
        ChatMessage var3 = null;
        int var4 = 0;
        RuntimeException stackIn_24_0 = null;
        StringBuilder stackIn_24_1 = null;
        String stackIn_25_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        var4 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        try {
          if (param0.field_i == null) {
            return;
          }
          if (param0.field_g != 0 ||
            param0.field_d != 0) {
            for (var2_int = 0; TooltipAndWidgetTheme.field_e > var2_int; var2_int++) {
              var3 = TextLineMetrics.field_c[var2_int];
              if (2 == var3.field_a &&
                var3.field_g == param0.field_g &&
                param0.field_d == var3.field_d) {
                return;
              }
            }
          }
          if (param1 != -15980) {
            field_b = (String) null;
          }
          if (null == param0.field_e) {
          }
          MutableModelMesh.appendBoundedChatHistory(param0, (byte) -60);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_24_0 = var2;
          stackIn_24_1 = new StringBuilder().append("gk.C(");
          if (param0 == null) {
            stackIn_25_2 = "null";
          } else {
            stackIn_25_2 = "{...}";
          }
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_24_0), ((StringBuilder) (Object) stackIn_24_1).append(stackIn_25_2).append(',').append(param1).append(')').toString());
        }
    }

    NineSliceFrame(RgbSprite[] param0) {
        try {
          this.field_c = param0;
        } catch (RuntimeException runtimeException) {
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) runtimeException), "gk.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    final static boolean containsTextOrReverseIgnoringUnderscores(int param0, String param1, String param2) {
        String var3 = null;
        boolean stackIn_7_0 = false;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3_ref = null;
        try {
          param1 = TitleScreenResources.replaceCharacter(param1, (byte) -21, '_', "");
          var3 = ResourceArchive.reverseStringCodeUnits(param2, -121);
          if (param0 != -1) {
            field_a = (String) null;
          }
          stackIn_7_0 = (-1 != param1.indexOf(param2)) || (param1.indexOf(var3) != -1);
          return stackIn_7_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_10_0 = var3_ref;
          stackIn_10_1 = new StringBuilder().append("gk.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          stackIn_13_1 = ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',');
          if (param2 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(')').toString());
        }
    }

    final void drawFrame(int param0, int param1, int param2, int param3, int param4) {
        if (param4 == 7453) {
          MusicPatchPcmStream.drawNineSliceFrame(param3, param0, param2, this.field_c, 14673, param1);
          return;
        }
        ChatMessage var7 = (ChatMessage) null;
        NineSliceFrame.appendUniqueChatMessage((ChatMessage) null, -125);
        MusicPatchPcmStream.drawNineSliceFrame(param3, param0, param2, this.field_c, 14673, param1);
    }

    final static String getLoginFormIdentifier(int param0) {
        String var1 = "";
        if (DraggableWidgetContainer.field_O != null) {
          var1 = DraggableWidgetContainer.field_O.getAccountIdentifier(false);
        }
        if (param0 == var1.length()) {
          var1 = MusicPatchPcmStream.getCurrentDisplayName(0);
        }
        if (var1.length() == 0) {
          var1 = LoginCredentials.field_e;
        }
        return var1;
    }

    static {
        field_b = "Username: ";
        field_a = "OVER <%0>";
    }
}
