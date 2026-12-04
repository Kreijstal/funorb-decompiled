/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ClientSocialListSupport {
    static String[] field_a;
    static String field_g;
    static String field_b;
    static RgbSprite field_i;
    static String field_e;
    static ClientWidgetTheme field_h;
    static int field_c;
    static String field_d;
    static IntrusiveDeque field_f;

    final static void drawDungeonPlanDoorMarkers(int param0, int param1, int param2, int param3) {
        if (param1 % 7 != 0 &&
          DungeonProfileState.field_d.field_k.isBitSet(-(param1 / 7) + (-1 + param1), (byte) 105)) {
          WhirlpoolHasher.field_a[0].drawAdditive(param3, param0, 256);
        }
        if (param1 % 7 != 6 &&
          DungeonProfileState.field_d.field_k.isBitSet(param1 - param1 / 7, (byte) 109)) {
          WhirlpoolHasher.field_a[2].drawAdditive(param3, param0, 256);
        }
        if (param2 != 3) {
          ClientSocialListSupport.drawDungeonPlanDoorMarkers(125, 94, 37, 21);
        }
        if (6 < param1 &&
          DungeonProfileState.field_d.field_k.isBitSet(param1 + 35, (byte) 117)) {
          WhirlpoolHasher.field_a[1].drawAdditive(param3, param0, 256);
        }
        if (42 > param1 &&
          DungeonProfileState.field_d.field_k.isBitSet(param1 + 42, (byte) 114)) {
          WhirlpoolHasher.field_a[3].drawAdditive(param3, param0, 256);
        }
    }

    final static void appendUniqueChatMessage(ChatMessage param0, byte param1) {
        int var2_int = 0;
        ChatMessage var3 = null;
        int var4 = 0;
        ChatMessage var5 = null;
        RuntimeException stackIn_23_0 = null;
        StringBuilder stackIn_23_1 = null;
        String stackIn_24_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        var4 = DungeonAssault.field_K;
        try {
          if (null == param0.field_d) {
            return;
          }
          if (0 != param0.field_o ||
            0 != param0.field_m) {
            for (var2_int = 0; var2_int < IntroSequenceScreen.field_x; var2_int++) {
              var3 = ChatMessageBuffer.field_a[var2_int];
              if (var3.field_n == 2 &&
                var3.field_o == param0.field_o &&
                var3.field_m == param0.field_m) {
                return;
              }
            }
          }
          if (param1 != 116) {
            var5 = (ChatMessage) null;
            ClientSocialListSupport.appendUniqueChatMessage((ChatMessage) null, (byte) 75);
          }
          if (null != param0.field_i) {
          }
          ChatHistory.appendBoundedChatHistory(param0, -440);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_23_0 = var2;
          stackIn_23_1 = new StringBuilder().append("jm.E(");
          if (param0 == null) {
            stackIn_24_2 = "null";
          } else {
            stackIn_24_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_23_0), ((StringBuilder) (Object) stackIn_23_1).append(stackIn_24_2).append(',').append(param1).append(')').toString());
        }
    }

    final static void drawHorizontalThreeSlice(int param0, int param1, RgbSprite[] param2, int param3, int param4) {
        RuntimeException stackIn_12_0 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var5_int = 0;
        RuntimeException var5 = null;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        var10 = DungeonAssault.field_K;
        try {
          if (param2 != null &&
            param1 > 0) {
            var5_int = param2[0].field_E;
            var6 = param2[2].field_E;
            var7 = param2[1].field_E;
            param2[param3].draw(param0, param4);
            param2[2].draw(param0 + param1 - var6, param4);
            SoftwareRasterizer.saveClip(MidiNoteMask.field_i);
            SoftwareRasterizer.intersectClip(param0 + var5_int, param4, param1 + (param0 - var6), param4 + param2[1].field_G);
            var8 = var5_int + param0;
            var9 = param1 + param0 - var6;
            for (param0 = var8; var9 > param0; param0 = param0 + var7) {
              param2[1].draw(param0, param4);
            }
            SoftwareRasterizer.restoreClip(MidiNoteMask.field_i);
            return;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_12_0 = var5;
          stackIn_12_1 = new StringBuilder().append("jm.F(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    final static void clearSharedFrameReferences(boolean param0) {
        ArchiveNetworkClient.field_e = null;
        AccountCreationFlow.field_a = null;
        if (param0) {
          ChatMessage var2 = (ChatMessage) null;
          ClientSocialListSupport.appendUniqueChatMessage((ChatMessage) null, (byte) -11);
        }
    }

    public static void clearStaticReferences(byte param0) {
        field_f = null;
        field_h = null;
        field_g = null;
        field_i = null;
        field_a = null;
        field_e = null;
        field_d = null;
        field_b = null;
        if (param0 >= -114) {
          field_i = (RgbSprite) null;
        }
    }

    final static void drawStatBarFrame(int param0, int param1, int param2, int param3, int param4) {
        SoftwareRasterizer.drawRectangleOutline(param1, param4, param2, param0, 0);
        SoftwareRasterizer.drawRectangleOutline(param1 - 1, param4 - 1, param2 + 2, 2 + param0, 12632256);
        DungeonAssaultScreen.drawOuterPanelShadow(param1 - 1, -1 + param4, 2 + param2, param0 + 2, 192, 64, 3, 192);
        if (param3 >= -73) {
          ChatMessage var6 = (ChatMessage) null;
          ClientSocialListSupport.appendUniqueChatMessage((ChatMessage) null, (byte) 25);
        }
    }

    final static String normalizeDisplayName(byte param0, CharSequence param1) {
        int var6 = 0;
        StringBuilder discarded$0 = null;
        Object stackIn_28_0 = null;
        String stackIn_30_0 = null;
        RuntimeException stackIn_33_0 = null;
        StringBuilder stackIn_33_1 = null;
        String stackIn_34_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        StringBuilder var5 = null;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        var9 = DungeonAssault.field_K;
        try {
          if (param1 == null) {
            return null;
          }
          var2_int = 0;
          var3 = param1.length();
          while (var3 > var2_int) {
            if (DecodedSpriteMetrics.isAccountNameSeparator(param1.charAt(var2_int), 48)) {
              var2_int++;
              continue;
            }
            break;
          }
          while (var3 > var2_int) {
            if (DecodedSpriteMetrics.isAccountNameSeparator(param1.charAt(-1 + var3), -119)) {
              var3--;
              continue;
            }
            break;
          }
          var4 = -var2_int + var3;
          if (var4 < 1) {
            return null;
          }
          if (var4 > 12) {
            return null;
          }
          var5 = new StringBuilder(var4);
          if (param0 != 59) {
            ClientSocialListSupport.drawDungeonPlanDoorMarkers(52, -105, -111, 63);
          }
          for (var6 = var2_int; var3 > var6; var6++) {
            var7 = param1.charAt(var6);
            if (CachedSpriteReference.isPermittedDisplayNameCharacter(true, (char) var7)) {
              var8 = AsyncUrlDownload.normalizeAccountNameCharacter((byte) -69, (char) var7);
              if (0 != var8) {
                discarded$0 = var5.append((char) var8);
              }
            }
          }
          if (var5.length() != 0) {
            stackIn_30_0 = var5.toString();
            return stackIn_30_0;
          }
          stackIn_28_0 = null;
          return (String) (stackIn_28_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_33_0 = var2;
          stackIn_33_1 = new StringBuilder().append("jm.B(").append(param0).append(',');
          if (param1 == null) {
            stackIn_34_2 = "null";
          } else {
            stackIn_34_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_33_0), ((StringBuilder) (Object) stackIn_33_1).append(stackIn_34_2).append(')').toString());
        }
    }

    final static void sendRaidTargetSearchQuery(int param0) {
        int var1 = 0;
        if (ScrollableWidgetContainer.isOfflineMode(true)) {
          return;
        }
        if (!DialControlRenderer.field_c) {
          DungeonRoomType.field_B.writeCipheredByte((byte) -80, 70);
          DungeonRoomType.field_B.writeMedium((byte) -106, SocialListConnectionState.field_b);
          DungeonRoomType.field_B.writeByte(6, InsetIconLabelRenderer.field_s);
        } else {
          DungeonRoomType.field_B.writeCipheredByte((byte) -113, 71);
          DungeonRoomType.field_B.position = DungeonRoomType.field_B.position + 1;
          var1 = DungeonRoomType.field_B.position;
          DungeonRoomType.field_B.writePrefixedString(2, TextFieldValidator.field_j);
          DungeonRoomType.field_B.writeByte(6, InsetIconLabelRenderer.field_s);
          DungeonRoomType.field_B.backpatchByteLength(DungeonRoomType.field_B.position - var1, -1);
        }
        if (param0 != -17573) {
          ClientSocialListSupport.clearSharedFrameReferences(false);
        }
    }

    static {
        field_g = "A very large, well-muscled creature with the head of a bull and the body of a man. It wields a massive axe but wears little in the way of protective clothing.";
        field_e = "Names cannot start or end with space or underscore";
        field_b = "achievements to collect";
        field_a = new String[]{"Summon Zombie", "From the miscellaneous body parts found so frequently around a dungeon, the <%0> is able to assemble a zombie to scout the next room. The zombie is incapable of fighting or disarming traps. (Single use)"};
        field_d = "Most reptiles don't have eight legs. Saying that, most reptiles don't have a penchant for eating raiders.";
    }
}
