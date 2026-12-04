/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class HostedAppletResources {
    static java.applet.Applet field_b;
    private static SpriteFrameSkin field_a;

    public static void clearStaticReferences(byte param0) {
        if (param0 != -127) {
          field_b = (java.applet.Applet) null;
        }
        field_a = null;
        field_b = null;
    }

    final static RgbSprite loadArchiveImageAsRgbSprite(String param0, ResourceArchive param1, String param2, byte param3) {
        int var5 = 0;
        RuntimeException var4 = null;
        int var6 = 0;
        RgbSprite var7 = null;
        RgbSprite var8 = null;
        RgbSprite stackIn_6_0 = null;
        RgbSprite stackIn_11_0 = null;
        RuntimeException stackIn_14_0 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        StringBuilder stackIn_17_1 = null;
        String stackIn_18_2 = null;
        StringBuilder stackIn_20_1 = null;
        String stackIn_21_2 = null;
        RuntimeException decompiledCaughtException = null;
        var6 = DungeonAssault.field_K;
        try {
          if (!param1.hasFileName(param2, param0, (byte) -82)) {
            param2 = param2 + ".jpg";
          }
          var7 = new RgbSprite(param1.getFileByName(param0, param2, (byte) -127), (java.awt.Component) ((Object) InstructionsScreen.getActiveCanvas(false)));
          var8 = var7;
          if (param3 != 71) {
            stackIn_6_0 = (RgbSprite) null;
            return stackIn_6_0;
          }
          for (var5 = 0; var5 < var8.field_B.length; var5++) {
            var8.field_B[var5] = ChatMessageBuffer.bitwiseAnd(var7.field_B[var5], 16777215);
          }
          stackIn_11_0 = var8;
          return stackIn_11_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_14_0 = var4;
          stackIn_14_1 = new StringBuilder().append("rc.C(");
          if (param0 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          stackIn_17_1 = ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(',');
          if (param1 == null) {
            stackIn_18_2 = "null";
          } else {
            stackIn_18_2 = "{...}";
          }
          stackIn_20_1 = ((StringBuilder) (Object) stackIn_17_1).append(stackIn_18_2).append(',');
          if (param2 == null) {
            stackIn_21_2 = "null";
          } else {
            stackIn_21_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_14_0), ((StringBuilder) (Object) stackIn_20_1).append(stackIn_21_2).append(',').append(param3).append(')').toString());
        }
    }

    final static void showEmptyLoginForm(int param0) {
        if (param0 <= 79) {
          field_a = (SpriteFrameSkin) null;
        }
        String var2 = (String) null;
        ScreenPoint.replaceLoginPanel((byte) -103, (String) null, "");
    }

    final static void readLoginFlagResetPacket(int param0) {
        RichTextWidget.field_M = false;
        IntHashTable.field_c.readUnsignedByte(true);
        if (param0 != 16777215) {
          field_b = (java.applet.Applet) null;
        }
    }

    final static void drawClientMessageDialogChoices(int param0) {
        int var3 = 0;
        int stackIn_10_0 = 0;
        boolean stackIn_11_1 = false;
        SpriteFrameSkin stackIn_16_0 = null;
        RuntimeException decompiledCaughtException = null;
        int var1_int = 0;
        RuntimeException var1 = null;
        int var2 = 0;
        int var4 = 0;
        int var5 = 0;
        String var6 = null;
        int var7 = 0;
        int var8 = 0;
        SpriteFrameSkin var9 = null;
        int var10 = 0;
        var10 = DungeonAssault.field_K;
        try {
          var1_int = 108 % ((0 - param0) / 52);
          DungeonTooltip.field_c = -(SoundEffectHandle.field_i >> 1) + WeightedCacheEntry.field_C;
          var2 = DungeonTooltip.field_c;
          for (var3 = 0; StripedProgressWidget.field_K.length > var3; var3++) {
            var4 = HorizontalScrollbar.field_A[var3];
            if (var4 < 0) {
              var5 = HighscoreServiceReplies.field_b;
            } else {
              if (var4 == RaiderDefinition.field_h.field_b) {
                var5 = CachedSpriteReference.field_a;
              } else {
                var5 = Bzip2State.field_l;
              }
            }
            var6 = StripedProgressWidget.field_K[var3];
            stackIn_10_0 = 107;
            stackIn_11_1 = !(var4 < 0);
            var7 = CheckboxWidget.measureSelectedFontTextWidthWithIntGuard(stackIn_10_0, stackIn_11_1, var6);
            var8 = -(var7 >> 1) + ArchiveIndex.field_e;
            if (var4 >= 0) {
              var2 = var2 + SoundCache.field_j;
              if (var4 != RaiderDefinition.field_h.field_b) {
                stackIn_16_0 = (SpriteFrameSkin) (field_a);
              } else {
                stackIn_16_0 = MidiPcmStream.field_y;
              }
              var9 = stackIn_16_0;
              if (var9 != null) {
                var9.drawFrame(var2, LoginIdentifier.field_e + (SavedRasterState.field_o << 1), var7 + (StateStyledWidget.field_w << 1), 112, var8 - StateStyledWidget.field_w);
              }
              var2 = var2 + SavedRasterState.field_o;
            }
            if (var4 >= 0) {
              ClientSoundAndTextSupport.field_a.drawString(var6, var8, AccountServiceResult.field_e + var2, var5, -1);
              var2 = var2 + (LoginIdentifier.field_e + (SavedRasterState.field_o + SoundCache.field_j));
            } else {
              IncomingGamePacketState.field_e.drawString(var6, var8, var2 + SingleChildWidgetContainer.field_C, var5, -1);
              var2 = var2 + QuickChatPhraseRepository.field_a;
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) var1), "rc.B(" + param0 + ')');
        }
    }

    static {
    }
}
