/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class QuickChatPhraseDefinition extends DualLinkNode {
    static String field_p;
    private int[][] field_s;
    static boolean field_u;
    private String[] field_q;
    static int[] field_n;
    private int[] field_o;
    static String field_r;
    int[] field_t;

    public static void clearStaticReferences(boolean param0) {
        field_r = null;
        if (param0) {
          return;
        }
        field_n = null;
        field_p = null;
    }

    final static boolean hasReachedGameplayState(byte param0) {
        if (param0 != 32) {
          QuickChatPhraseDefinition.hasReachedGameplayState((byte) 88);
        }
        boolean stackIn_6_0 = (SoundCache.field_d >= 10) && (13 <= SectorCacheStore.field_c);
        return stackIn_6_0;
    }

    final static void decodeIndexedSpriteSheet(byte[] param0, int param1) {
        boolean stackIn_38_1 = false;
        boolean stackIn_49_1 = false;
        String stackIn_55_2 = null;
        int var12 = 0;
        int var13 = 0;
        int var15 = AceOfSkies.obfuscationControl ? 1 : 0;
        try {
          PacketBuffer var17 = new PacketBuffer(param0);
          PacketBuffer var18 = var17;
          var18.position = param0.length - 2;
          SingleChildWidgetContainer.field_t = var18.readUnsignedShort((byte) 0);
          SpriteWidthAndTextureCoordinateState.field_b = new int[SingleChildWidgetContainer.field_t];
          FullscreenNoticeType.field_a = new int[SingleChildWidgetContainer.field_t];
          LegacyOpenGlCubeTexture.field_k = new boolean[SingleChildWidgetContainer.field_t];
          RidgedNoiseVolume.field_j = new int[SingleChildWidgetContainer.field_t];
          PerlinNoiseGenerator.field_p = new byte[SingleChildWidgetContainer.field_t][];
          IndexedSpritePixelScratch.field_a = new byte[SingleChildWidgetContainer.field_t][];
          LegacyOpenGlCubeTextureProvider.field_e = new int[SingleChildWidgetContainer.field_t];
          var18.position = -(SingleChildWidgetContainer.field_t * 8) + (-7 + param0.length);
          SpriteDecodeWidthAndCanvasPaintState.field_a = var18.readUnsignedShort((byte) 0);
          JaggrabDownloader.field_i = var18.readUnsignedShort((byte) 0);
          int var3 = (var18.readUnsignedByte(param1 ^ 7055) & 255) + 1;
          for (int var4 = 0; SingleChildWidgetContainer.field_t > var4; var4++) {
            FullscreenNoticeType.field_a[var4] = var17.readUnsignedShort((byte) 0);
          }
          for (int var4Lifetime1 = 0; var4Lifetime1 < SingleChildWidgetContainer.field_t; var4Lifetime1++) {
            RidgedNoiseVolume.field_j[var4Lifetime1] = var18.readUnsignedShort((byte) 0);
          }
          if (param1 != 7148) {
            byte[] var16 = (byte[]) null;
            QuickChatPhraseDefinition.decodeIndexedSpriteSheet((byte[]) null, -128);
          }
          for (int var4Lifetime2 = 0; SingleChildWidgetContainer.field_t > var4Lifetime2; var4Lifetime2++) {
            SpriteWidthAndTextureCoordinateState.field_b[var4Lifetime2] = var18.readUnsignedShort((byte) 0);
          }
          for (int var4Lifetime3 = 0; var4Lifetime3 < SingleChildWidgetContainer.field_t; var4Lifetime3++) {
            LegacyOpenGlCubeTextureProvider.field_e[var4Lifetime3] = var18.readUnsignedShort((byte) 0);
          }
          var18.position = param0.length - 7 - SingleChildWidgetContainer.field_t * 8 - (-3 + 3 * var3);
          ProceduralTextureNode.field_e = new int[var3];
          for (int var4Lifetime4 = 1; var3 > var4Lifetime4; var4Lifetime4++) {
            ProceduralTextureNode.field_e[var4Lifetime4] = var18.readUnsignedMedium((byte) -107);
            if (ProceduralTextureNode.field_e[var4Lifetime4] == 0) {
              ProceduralTextureNode.field_e[var4Lifetime4] = 1;
            }
          }
          var18.position = 0;
          for (int var4Lifetime5 = 0; var4Lifetime5 < SingleChildWidgetContainer.field_t; var4Lifetime5++) {
            int var5 = SpriteWidthAndTextureCoordinateState.field_b[var4Lifetime5];
            int var6 = LegacyOpenGlCubeTextureProvider.field_e[var4Lifetime5];
            int var7 = var5 * var6;
            byte[] var21 = new byte[var7];
            byte[] var19 = var21;
            byte[] var8 = var19;
            IndexedSpritePixelScratch.field_a[var4Lifetime5] = var21;
            byte[] var22 = new byte[var7];
            byte[] var20 = var22;
            byte[] var9 = var20;
            PerlinNoiseGenerator.field_p[var4Lifetime5] = var22;
            boolean var10 = false;
            int var11 = var18.readUnsignedByte(param1 ^ 7088);
            if (0 == (var11 & 1)) {
              for (var12 = 0; var12 < var7; var12++) {
                var8[var12] = var18.readByte(param1 - 7148);
              }
              if ((2 & var11) != 0) {
                for (var12 = 0; var7 > var12; var12++) {
                  byte dupTemp$0 = var18.readByte(EmailAvailabilityRequest.bitwiseXor(param1, 7148));
                  var9[var12] = dupTemp$0;
                  var13 = dupTemp$0;
                  boolean stackIn_48_0 = var10;
                  stackIn_49_1 = !(var13 == -1);
                  var10 = stackIn_48_0 | stackIn_49_1;
                }
              }
            } else {
              for (var12 = 0; var12 < var5; var12++) {
                for (var13 = 0; var6 > var13; var13++) {
                  var8[var13 * var5 + var12] = var18.readByte(0);
                }
              }
              if ((var11 & 2) != 0) {
                for (var12 = 0; var5 > var12; var12++) {
                  for (var13 = 0; var6 > var13; var13++) {
                    byte dupTemp$1 = var18.readByte(0);
                    var9[var5 * var13 + var12] = dupTemp$1;
                    int var14 = dupTemp$1;
                    boolean stackIn_37_0 = var10;
                    stackIn_38_1 = !(var14 == -1);
                    var10 = stackIn_37_0 | stackIn_38_1;
                  }
                }
              }
            }
            LegacyOpenGlCubeTexture.field_k[var4Lifetime5] = (var10);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var2 = decompiledCaughtException;
          RuntimeException stackIn_54_0 = var2;
          StringBuilder stackIn_54_1 = new StringBuilder().append("jr.B(");
          if (param0 == null) {
            stackIn_55_2 = "null";
          } else {
            stackIn_55_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_54_0), ((StringBuilder) (Object) stackIn_54_1).append(stackIn_55_2).append(',').append(param1).append(')').toString());
        }
    }

    final String getPhraseTemplate(byte param0) {
        int var4 = AceOfSkies.obfuscationControl ? 1 : 0;
        StringBuilder var6 = new StringBuilder(80);
        StringBuilder var2 = var6;
        if (null == this.field_q) {
          return "";
        }
        StringBuilder discarded$15 = var6.append(this.field_q[0]);
        if (param0 != 1) {
          byte[] var5 = (byte[]) null;
          QuickChatPhraseDefinition.decodeIndexedSpriteSheet((byte[]) null, 105);
        }
        for (int var3 = 1; this.field_q.length > var3; var3++) {
          StringBuilder discarded$16 = var2.append("...");
          StringBuilder discarded$17 = var6.append(this.field_q[var3]);
        }
        return var2.toString();
    }

    final void markExtendedResponseIds(boolean param0) {
        int var3 = AceOfSkies.obfuscationControl ? 1 : 0;
        if (!param0) {
          return;
        }
        if (null != this.field_t) {
          for (int var2 = 0; var2 < this.field_t.length; var2++) {
            this.field_t[var2] = TextFieldValidator.bitwiseOr(this.field_t[var2], 32768);
          }
        }
    }

    private final void decodePhraseField(PacketBuffer param0, int param1, int param2) {
        String stackIn_24_2 = null;
        int var4_int = 0;
        int var5 = 0;
        int var9 = AceOfSkies.obfuscationControl ? 1 : 0;
        try {
          if (param1 > -71) {
            this.field_t = (int[]) null;
          }
          if (param2 == 1) {
            this.field_q = LegacyOpenGlCubeTextureProvider.splitStringOnCharacter((byte) 10, '<', param0.readNullTerminatedText(-17883));
          } else {
            if (param2 == 2) {
              var4_int = param0.readUnsignedByte(-61);
              this.field_t = new int[var4_int];
              for (var5 = 0; var5 < var4_int; var5++) {
                this.field_t[var5] = param0.readUnsignedShort((byte) 0);
              }
            } else if (3 == param2) {
              var4_int = param0.readUnsignedByte(82);
              this.field_o = new int[var4_int];
              this.field_s = new int[var4_int][];
              for (var5 = 0; var4_int > var5; var5++) {
                int var6 = param0.readUnsignedShort((byte) 0);
                QuickChatParameterType var7 = QuickChatParameterTypes.findQuickChatParameterType(var6, -28228);
                if (var7 != null) {
                  this.field_o[var5] = var6;
                  int[] array$0 = new int[var7.field_c];
                  this.field_s[var5] = array$0;
                  for (int var8 = 0; var7.field_c > var8; var8++) {
                    this.field_s[var5][var8] = param0.readUnsignedShort((byte) 0);
                  }
                }
              }
            } else {
              if (param2 == 4) {
                return;
              }
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var4 = decompiledCaughtException;
          RuntimeException stackIn_23_0 = var4;
          StringBuilder stackIn_23_1 = new StringBuilder().append("jr.G(");
          if (param0 == null) {
            stackIn_24_2 = "null";
          } else {
            stackIn_24_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_23_0), ((StringBuilder) (Object) stackIn_23_1).append(stackIn_24_2).append(',').append(param1).append(',').append(param2).append(')').toString());
        }
    }

    final void decodePhraseDefinition(byte param0, PacketBuffer param1) {
        String stackIn_9_2 = null;
        int var4 = AceOfSkies.obfuscationControl ? 1 : 0;
        try {
          while (true) {
            int var3_int = param1.readUnsignedByte(99);
            if (var3_int != 0) {
              this.decodePhraseField(param1, -112, var3_int);
              continue;
            }
            break;
          }
          if (param0 <= 99) {
            field_n = (int[]) null;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var3 = decompiledCaughtException;
          RuntimeException stackIn_8_0 = var3;
          StringBuilder stackIn_8_1 = new StringBuilder().append("jr.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(')').toString());
        }
    }

    QuickChatPhraseDefinition() {
    }

    static {
        field_n = new int[16384];
        field_r = "Please wait...";
        field_p = "Invalid password.";
    }
}
