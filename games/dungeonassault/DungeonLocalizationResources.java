/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class DungeonLocalizationResources {
    static String field_b;
    static int field_e;
    static IndexedSprite[] field_c;
    static ResourceArchive field_d;
    static String field_a;
    static MenuSelectionInput field_g;
    static boolean field_f;

    final static int measureFirstQuadrantAngle(int param0, int param1, int param2) {
        if (param0 >= -72) {
          DungeonLocalizationResources.measureFirstQuadrantAngle(48, -124, 86);
          if (param1 >= param2) {
            return FrameTimer.lookupFixedPointArctangent((param2 << 16) / param1, -106);
          }
          return 2048 - FrameTimer.lookupFixedPointArctangent((param1 << 16) / param2, -111);
        }
        if (param1 >= param2) {
          return FrameTimer.lookupFixedPointArctangent((param2 << 16) / param1, -106);
        }
        return 2048 - FrameTimer.lookupFixedPointArctangent((param1 << 16) / param2, -111);
    }

    final static ChatMessage decodeChatMessage(boolean param0, byte param1) {
        boolean stackIn_5_0 = false;
        int stackIn_11_0 = 0;
        int[] stackIn_24_0 = null;
        Throwable decompiledCaughtException = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        Exception var6 = null;
        int var7 = 0;
        CipherPacketBuffer var8 = null;
        QuickChatPhraseDefinition var9 = null;
        var7 = DungeonAssault.field_K;
        if (param1 <= 40) {
          DungeonLocalizationResources.pushRasterClip(-103, -28, 93, -59, false);
        }
        var8 = IntHashTable.field_c;
        var3 = var8.readUnsignedByte(true);
        GzipDecompressor.field_a = 127 & var3;
        stackIn_5_0 = ((128 & var3) != 0);
        DungeonRoomType.field_l = stackIn_5_0;
        SpriteAnimationPlayer.field_j = var8.readUnsignedByte(true);
        ScreenPoint.field_d = var8.readLong((byte) 69);
        if (GzipDecompressor.field_a != 2) {
          RenownRankingEntry.field_d = 0;
          FindDragonDialog.field_w = 0;
        } else {
          RenownRankingEntry.field_d = var8.readUnsignedShort(0);
          FindDragonDialog.field_w = var8.readUnsignedMedium(-114);
        }
        stackIn_11_0 = (var8.readUnsignedByte(true) != 1) ? 0 : 1;
        var4 = stackIn_11_0;
        AccountNameResponses.field_f = var8.readString(-124);
        if (var4 == 0) {
          IntroSlideshow.field_v = AccountNameResponses.field_f;
        } else {
          IntroSlideshow.field_v = var8.readString(-96);
        }
        if (GzipDecompressor.field_a == 1) {
          var8.readUnsignedShort(0);
          var8.readString(-101);
        } else {
          if (GzipDecompressor.field_a == 4) {
            var8.readUnsignedShort(0);
            var8.readString(-101);
          }
        }
        if (!param0) {
          AnimatedTooltipDisplay.field_t = AlternateUsernameLoginCredentials.readHuffmanCompressedText(80, var8, 5);
          ClientShutdownSupport.field_a = null;
          return new ChatMessage(param0);
        }
        var5 = var8.readUnsignedShort(0);
        try {
          var9 = TextTemplateVariables.field_f.getQuickChatPhrase(var5, -19256);
          AnimatedTooltipDisplay.field_t = var9.getQuickChatPhrasePreview((byte) -122);
          if (IntroSlideshow.field_v.equals(CrossfadingMidiPcmStream.field_u)) {
            stackIn_24_0 = null;
          } else {
            stackIn_24_0 = var9.field_D;
          }
          ClientShutdownSupport.field_a = stackIn_24_0;
        } catch (java.lang.Exception decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = (Exception) (Object) decompiledCaughtException;
          LogoMeshMaterial.reportClientError((Throwable) ((Object) var6), 1, "CC1");
          ClientShutdownSupport.field_a = null;
          AnimatedTooltipDisplay.field_t = null;
          return new ChatMessage(param0);
        }
        return new ChatMessage(param0);
    }

    final static void pushRasterClip(int param0, int param1, int param2, int param3, boolean param4) {
        ButtonGroupLink.pushRasterState(121);
        if (param4) {
          return;
        }
        SoftwareRasterizer.intersectClip(param0, param3, param2, param1);
    }

    public static void clearStaticReferences(int param0) {
        field_g = null;
        if (param0 == 0) {
          field_d = null;
          field_a = null;
          field_b = null;
          field_c = null;
          return;
        }
        field_g = (MenuSelectionInput) null;
        field_d = null;
        field_a = null;
        field_b = null;
        field_c = null;
    }

    static {
        field_b = "Invalid password.";
        field_a = "Goblin Runt";
        field_f = false;
        field_g = new MenuSelectionInput(1);
    }
}
