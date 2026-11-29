/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class QuickChatPhrase extends DualLinkNode {
    static int field_s;
    int[] field_x;
    static int[] field_C;
    static int[] field_q;
    private int[] field_t;
    private String[] field_z;
    static long field_u;
    static int[] field_p;
    private int[][] field_A;
    static int[][][][][] field_r;
    static int[] field_B;
    static QuickChatFieldType field_w;
    static Sprite field_v;
    static String field_y;

    final static int pollAccountDialogAction(int param0) {
        int var1_int = 0;
        RuntimeException var1 = null;
        int var2 = 0;
        int stackIn_7_0 = 0;
        int stackIn_11_0 = 0;
        int stackIn_14_0 = 0;
        int stackIn_18_0 = 0;
        int stackIn_21_0 = 0;
        int stackIn_23_0 = 0;
        RuntimeException decompiledCaughtException = null;
        var2 = TorChallenge.field_F ? 1 : 0;
        try {
          LoginCredentials.field_b.processPointerInput(SpriteLoader.field_g, false, RandomAccessCacheFile.field_g, true);
          LoginCredentials.field_b.advanceDialogs(-91);
          while (DequeWidgetContainer.pollKeyboardEvent((byte) -39)) {
            LoginCredentials.field_b.processKeyInput(CachedArchiveSource.field_m, ModalDialog.field_J, 104);
          }
          if (-1 != AlternateNumericLoginCredentials.field_i) {
            var1_int = AlternateNumericLoginCredentials.field_i;
            TextFieldFrameRenderer.setPendingAccountDialogAction(true, -1);
            stackIn_7_0 = var1_int;
            return stackIn_7_0;
          }
          if (ClientClockAndInterfaceSupport.field_e) {
            stackIn_11_0 = 3;
            return stackIn_11_0;
          }
          if (SavedGameUpdate.field_p == InterfaceAndGamePacketState.field_i) {
            stackIn_14_0 = 1;
            return stackIn_14_0;
          }
          if (!HighscoreSubmission.field_k.hasAvailabilityReply(param0)) {
            stackIn_18_0 = 1;
            return stackIn_18_0;
          }
          if (InterfaceAndGamePacketState.field_i != WidgetStyleLayer.field_a) {
            stackIn_23_0 = -1;
            return stackIn_23_0;
          }
          stackIn_21_0 = 2;
          return stackIn_21_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var1), "lh.F(" + param0 + ')');
        }
    }

    public static void clearStaticReferences(int param0) {
        field_r = (int[][][][][]) null;
        field_y = null;
        field_q = null;
        field_C = null;
        field_p = null;
        field_v = null;
        field_w = null;
        if (param0 < 112) {
          return;
        }
        field_B = null;
    }

    final void markExtendedPhraseLinks(int param0) {
        int var2 = 0;
        int var3 = TorChallenge.field_F ? 1 : 0;
        if (null != this.field_x) {
          for (var2 = 0; this.field_x.length > var2; var2++) {
            this.field_x[var2] = TowerProjectionAndSpriteState.bitwiseOr(this.field_x[var2], 32768);
          }
        }
        if (param0 != 0) {
          this.field_z = (String[]) null;
        }
    }

    final String getPhrasePreviewText(boolean param0) {
        int var3 = 0;
        StringBuilder discarded$1 = null;
        StringBuilder discarded$2 = null;
        int var4 = TorChallenge.field_F ? 1 : 0;
        if (!param0) {
          QuickChatPhrase.clearStaticReferences(-86);
        }
        StringBuilder var5 = new StringBuilder(80);
        StringBuilder var2 = var5;
        if (null == this.field_z) {
          return "";
        }
        StringBuilder discarded$0 = var5.append(this.field_z[0]);
        for (var3 = 1; var3 < this.field_z.length; var3++) {
          discarded$1 = var2.append("...");
          discarded$2 = var5.append(this.field_z[var3]);
        }
        return var2.toString();
    }

    QuickChatPhrase() {
    }

    private final void decodePhraseField(int param0, PacketBuffer param1, int param2) {
        int[] array$0 = null;
        int var8 = 0;
        QuickChatFieldType stackIn_19_0 = null;
        RuntimeException stackIn_23_0 = null;
        StringBuilder stackIn_23_1 = null;
        String stackIn_24_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var4_int = 0;
        RuntimeException var4 = null;
        int var5 = 0;
        int var6 = 0;
        QuickChatFieldType var7 = null;
        int var9 = 0;
        var9 = TorChallenge.field_F ? 1 : 0;
        try {
          if (1 != param0) {
            if (param0 == 2) {
              var4_int = param1.readUnsignedByte(-95);
              this.field_x = new int[var4_int];
              for (var5 = 0; var5 < var4_int; var5++) {
                this.field_x[var5] = param1.readUnsignedShort(false);
              }
            } else {
              if (param0 == 3) {
                var4_int = param1.readUnsignedByte(-87);
                this.field_t = new int[var4_int];
                this.field_A = new int[var4_int][];
                for (var5 = 0; var5 < var4_int; var5++) {
                  var6 = param1.readUnsignedShort(false);
                  var7 = WhirlpoolAndBrowserSupport.findShortValueTypeById((byte) 123, var6);
                  if (var7 != null) {
                    this.field_t[var5] = var6;
                    array$0 = new int[var7.field_j];
                    this.field_A[var5] = array$0;
                    for (var8 = 0; var7.field_j > var8; var8++) {
                      this.field_A[var5][var8] = param1.readUnsignedShort(false);
                    }
                  }
                }
              } else {
                if (param0 == 4) {
                }
              }
            }
          } else {
            this.field_z = MusicPatchNode.splitOnCharacter(param1.readString(false), '<', -33);
          }
          if (param2 != -817) {
            stackIn_19_0 = (QuickChatFieldType) null;
            field_w = stackIn_19_0;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_23_0 = var4;
          stackIn_23_1 = new StringBuilder().append("lh.G(").append(param0).append(',');
          if (param1 == null) {
            stackIn_24_2 = "null";
          } else {
            stackIn_24_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_23_0), ((StringBuilder) (Object) stackIn_23_1).append(stackIn_24_2).append(',').append(param2).append(')').toString());
        }
    }

    final static void readShortValueResponse(int param0) {
        if (param0 <= 44) {
          return;
        }
        ShortValueRequest var1 = (ShortValueRequest) (AudioVolumeControls.field_c.first((byte) 116));
        if (var1 == null) {
          GameSocketAndScoreSupport.closeGameSocket(-103);
          return;
        }
        IsaacPacketBuffer var2 = ClientTimingAndPacketState.field_b;
        var2.readInt(67);
        var2.readInt(54);
        var2.readInt(65);
        var2.readInt(56);
        var1.unlink(true);
    }

    final void decodePhraseDefinition(PacketBuffer param0, byte param1) {
        int var3_int = 0;
        int var4 = 0;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3 = null;
        var4 = TorChallenge.field_F ? 1 : 0;
        try {
          if (param1 >= -97) {
            return;
          }
          while (true) {
            var3_int = param0.readUnsignedByte(-118);
            if (0 == var3_int) {
              return;
            }
            this.decodePhraseField(var3_int, param0, -817);
          }
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_9_0 = var3;
          stackIn_9_1 = new StringBuilder().append("lh.C(");
          if (param0 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param1).append(')').toString());
        }
    }

    static {
        field_s = -1;
        field_C = new int[]{192, 192, 256};
        field_q = new int[]{192, 192, 256};
        field_B = new int[]{96, 96, 128};
        field_p = new int[]{128, 128, 144};
        field_y = "Please wait...";
        field_r = new int[][][][][]{new int[][][][]{new int[][][]{new int[][]{new int[]{0, 0, 0, 0}, new int[]{0, 0, 0, 0}}, new int[][]{new int[]{0, 0, 0, 0}, new int[]{0, -field_p[0] / 2, field_C[0] / 2, field_p[0]}}, new int[][]{new int[]{0, 0, 0, 0}, new int[]{0, -field_p[0] / 2, field_C[0] / 2, field_p[0]}}, new int[][]{new int[]{-field_B[0] / 2, -field_q[0] / 2, field_B[0] / 2, field_q[0] / 2}, new int[]{0, -field_q[0] / 2, field_C[0] / 2, field_q[0] / 2}}, new int[][]{new int[]{0, 0, 0, 0}, new int[]{0, -field_p[0] / 2, field_C[0] / 2, field_p[0]}}, new int[][]{new int[]{0, 0, 0, 0}, new int[]{0, 0, 0, 0}}}, new int[][][]{new int[][]{new int[]{0, 0, 0, 0}, new int[]{0, 0, 0, 0}}}, new int[][][]{new int[][]{new int[]{0, 0, 0, 0}, new int[]{0, 0, 0, 0}}}, new int[][][]{new int[][]{new int[]{0, 0, 0, 0}, new int[]{0, 0, 0, 0}}, new int[][]{new int[]{-field_B[0] / 2, -field_q[0] / 2, field_B[0] / 2, 96}, new int[]{0, 0, 0, 0}}, new int[][]{new int[]{-field_C[0] / 2, -field_q[0] / 2, field_C[0] / 2, field_q[0] / 2}, new int[]{0, -field_q[0] / 2, field_B[0] / 2, field_q[0] / 2}}, new int[][]{new int[]{0, 0, 0, 0}, new int[]{0, -field_p[0] / 2, field_C[0] / 2, field_p[0] / 2 + field_q[0] / 2}}, new int[][]{new int[]{-field_C[0] / 2, 0, field_C[0] / 2, field_q[0] / 2}, new int[]{0, 0, field_B[0] / 2, field_q[0] / 2}}, new int[][]{new int[]{0, 0, 0, 0}, new int[]{0, 0, 0, 0}}}, new int[][][]{new int[][]{new int[]{0, 0, 0, 0}, new int[]{0, 0, 0, 0}}}, new int[][][]{new int[][]{new int[]{0, 0, 0, 0}, new int[]{0, 0, 0, 0}}}, new int[][][]{new int[][]{new int[]{0, 0, 0, 0}, new int[]{0, 0, 0, 0}}}}, new int[][][][]{new int[][][]{new int[][]{new int[]{0, 0, 0, 0}, new int[]{0, 0, 0, 0}}, new int[][]{new int[]{-field_B[1] / 2, -field_p[1] / 2, field_B[1] / 2, field_p[1]}, new int[]{0, -field_p[1] / 2, field_B[1] / 2, field_p[1]}}, new int[][]{new int[]{-field_B[1] / 2, -field_p[1] / 2, field_B[1] / 2, field_p[1]}, new int[]{0, -field_p[1] / 2, field_B[1] / 2, field_p[1]}}, new int[][]{new int[]{-field_B[1] / 2, -field_p[1] / 2, -field_B[1] / 2, field_p[1]}, new int[]{0, -field_p[1] / 2, field_C[1] / 2, field_p[1]}}, new int[][]{new int[]{-field_B[1] / 2, -field_p[1] / 2, field_B[1] / 2, field_p[1]}, new int[]{0, -field_p[1] / 2, field_B[1] / 2, field_p[1]}}, new int[][]{new int[]{0, 0, 0, 0}, new int[]{0, 0, 0, 0}}}, new int[][][]{new int[][]{new int[]{0, 0, 0, 0}, new int[]{0, 0, 0, 0}}, new int[][]{new int[]{0, 0, 0, 0}, new int[]{0, -field_p[1] / 2, field_B[1] / 2, field_p[1] / 2}}, new int[][]{new int[]{0, 0, 0, 0}, new int[]{0, -field_p[1] / 2, field_C[1] / 2, field_p[1] / 2}}, new int[][]{new int[]{0, 0, 0, 0}, new int[]{0, -field_p[1] / 2, field_B[1] / 2, field_p[1] / 2}}, new int[][]{new int[]{0, 0, 0, 0}, new int[]{0, -field_p[1] / 2, field_C[1] / 2, field_p[1] / 2}}}, new int[][][]{new int[][]{new int[]{-field_B[1] / 2, -field_p[1] / 2, -field_B[1] / 2, field_p[1]}, new int[]{0, -field_p[1] / 2, field_C[1] / 2, field_p[1]}}, new int[][]{new int[]{-field_B[1] / 2, -field_p[1] / 2, field_B[1] / 2, field_p[1]}, new int[]{0, -field_p[1] / 2, field_B[1] / 2, field_p[1]}}, new int[][]{new int[]{-field_B[1] / 2, -field_p[1] / 2, field_B[1] / 2, field_p[1]}, new int[]{0, 0, 0, 0}}, new int[][]{new int[]{-field_B[1] / 2, -field_p[1] / 2, field_B[1] / 2, field_p[1]}, new int[]{0, 0, 0, 0}}}, new int[][][]{new int[][]{new int[]{0, 0, 0, 0}, new int[]{0, 0, 0, 0}}}, new int[][][]{new int[][]{new int[]{0, 0, 0, 0}, new int[]{0, 0, 0, 0}}}, new int[][][]{new int[][]{new int[]{0, 0, 0, 0}, new int[]{0, 0, 0, 0}}, new int[][]{new int[]{0, 0, 0, 0}, new int[]{0, 0, 0, 0}}, new int[][]{new int[]{0, 0, 0, 0}, new int[]{0, 0, 0, 0}}, new int[][]{new int[]{0, 0, 0, 0}, new int[]{0, 0, 0, 0}}, new int[][]{new int[]{-field_B[1] / 2, -field_p[1] / 2, field_B[1] / 2, field_p[1]}, new int[]{0, -field_p[1] / 2, field_B[1] / 2, field_p[1]}}, new int[][]{new int[]{-field_B[1] / 2, -field_p[1] / 2, field_B[1] / 2, field_p[1]}, new int[]{0, -field_p[1] / 2, field_B[1] / 2, field_p[1]}}, new int[][]{new int[]{-field_B[1] / 2, -field_p[1] / 2, field_B[1] / 2, field_p[1]}, new int[]{0, -field_p[1] / 2, field_B[1] / 2, field_p[1]}}}, new int[][][]{new int[][]{new int[]{0, 0, 0, 0}, new int[]{0, 0, 0, 0}}}}, new int[][][][]{new int[][][]{new int[][]{new int[]{-128, -64, 128, 64}, new int[]{0, -128, 64, 128}}, new int[][]{new int[]{-128, 0, 128, 64}, new int[]{0, -128, 64, 128}}, new int[][]{new int[]{-128, -64, 128, 64}, new int[]{0, -96, 64, 96}}, new int[][]{new int[]{-64, -96, 64, 96}, new int[]{0, -64, 128, 64}}, new int[][]{new int[]{-96, -64, 96, 64}, new int[]{0, -64, 128, 64}}, new int[][]{new int[]{0, 0, 0, 0}, new int[]{0, 0, 0, 0}}}, new int[][][]{new int[][]{new int[]{0, 0, 0, 0}, new int[]{0, 0, 0, 0}}}, new int[][][]{new int[][]{new int[]{0, 0, 0, 0}, new int[]{0, 0, 0, 0}}}, new int[][][]{new int[][]{new int[]{0, 0, 0, 0}, new int[]{0, 0, 0, 0}}}, new int[][][]{new int[][]{new int[]{-128, -64, 128, 64}, new int[]{0, -64, 32, 64}}, new int[][]{new int[]{-64, -96, 64, 96}, new int[]{0, 0, 0, 0}}, new int[][]{new int[]{0, 0, 0, 0}, new int[]{0, 0, 0, 0}}, new int[][]{new int[]{0, 0, 0, 0}, new int[]{0, -96, 64, 96}}, new int[][]{new int[]{0, 0, 0, 0}, new int[]{0, -64, 128, 64}}, new int[][]{new int[]{-128, -64, 128, 64}, new int[]{0, -64, 128, 64}}}, new int[][][]{new int[][]{new int[]{0, 0, 0, 0}, new int[]{0, 0, 0, 0}}}, new int[][][]{new int[][]{new int[]{0, 0, 0, 0}, new int[]{0, 0, 0, 0}}, new int[][]{new int[]{0, 0, 0, 0}, new int[]{0, 0, 0, 0}}, new int[][]{new int[]{0, 0, 0, 0}, new int[]{0, 0, 0, 0}}, new int[][]{new int[]{-field_B[2] / 2, -field_p[2] / 2, field_B[2] / 2, field_p[2]}, new int[]{0, -field_p[2] / 2, field_B[2] / 2, field_p[2]}}, new int[][]{new int[]{-field_B[2] / 2, -field_p[2] / 2, field_B[2] / 2, field_p[2]}, new int[]{0, -field_p[2] / 2, field_B[2] / 2, field_p[2]}}, new int[][]{new int[]{-field_B[2] / 2, -field_p[2] / 2, field_B[2] / 2, field_p[2]}, new int[]{0, -field_p[2] / 2, field_B[2] / 2, field_p[2]}}}}};
        field_w = new QuickChatFieldType(4, 1, 1, 1);
    }
}
