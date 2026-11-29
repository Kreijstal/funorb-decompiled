/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class QuickChatPhraseDefinition extends DualLinkNode {
    private String[] field_w;
    int[] field_s;
    private int[][] field_t;
    static int[] field_u;
    private int[] field_v;

    final void decodePhraseDefinition(int param0, PacketBuffer param1) {
        int var3_int = 0;
        int var4 = 0;
        int var5 = 0;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3 = null;
        var5 = Confined.field_J ? 1 : 0;
        try {
          var3_int = 17 / ((-60 - param0) / 57);
          while (true) {
            var4 = param1.readUnsignedByte(32);
            if (var4 == 0) {
              return;
            }
            this.decodePhraseField(0, param1, var4);
          }
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_7_0 = var3;
          stackIn_7_1 = new StringBuilder().append("lb.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(')').toString());
        }
    }

    private final void decodePhraseField(int param0, PacketBuffer param1, int param2) {
        int[] array$0 = null;
        int var8 = 0;
        RuntimeException stackIn_22_0 = null;
        StringBuilder stackIn_22_1 = null;
        String stackIn_23_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var4_int = 0;
        RuntimeException var4 = null;
        int var5 = 0;
        int var6 = 0;
        QuickChatParameterType var7 = null;
        int var9 = 0;
        var9 = Confined.field_J ? 1 : 0;
        try {
          if (param0 != 0) {
            QuickChatPhraseDefinition.roundUpPowerOfTwo(-24, 127);
          }
          if (1 != param2) {
            if (param2 == 2) {
              var4_int = param1.readUnsignedByte(param0 + 32);
              this.field_s = new int[var4_int];
              for (var5 = 0; var4_int > var5; var5++) {
                this.field_s[var5] = param1.readUnsignedShort((byte) 25);
              }
            } else if (param2 == 3) {
              var4_int = param1.readUnsignedByte(32);
              this.field_v = new int[var4_int];
              this.field_t = new int[var4_int][];
              for (var5 = 0; var4_int > var5; var5++) {
                var6 = param1.readUnsignedShort((byte) 25);
                var7 = ArchiveNetworkClient.findQuickChatParameterType((byte) 126, var6);
                if (var7 != null) {
                  this.field_v[var5] = var6;
                  array$0 = new int[var7.field_b];
                  this.field_t[var5] = array$0;
                  for (var8 = 0; var7.field_b > var8; var8++) {
                    this.field_t[var5][var8] = param1.readUnsignedShort((byte) 25);
                  }
                }
              }
            } else {
              if (param2 != 4) {
                return;
              }
            }
          } else {
            this.field_w = SkeletalAnimationRig.splitOnCharacter(0, '<', param1.readString(true));
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_22_0 = var4;
          stackIn_22_1 = new StringBuilder().append("lb.C(").append(param0).append(',');
          if (param1 == null) {
            stackIn_23_2 = "null";
          } else {
            stackIn_23_2 = "{...}";
          }
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) stackIn_22_0), ((StringBuilder) (Object) stackIn_22_1).append(stackIn_23_2).append(',').append(param2).append(')').toString());
        }
    }

    final static void drawRotatingModelPreview(int param0, int param1, int param2, int param3, double param4, MeshData param5) {
        TriangleRasterizer.setProjectionCenter(param3 + 24, param0 + 24);
        int var7_int = (int)(Math.cos((double)(HighscoresRequest.field_r & 511) * 0.03681553890925539) * 65536.0);
        int var8 = (int)(65536.0 * Math.sin(0.03681553890925539 * (double)(511 & HighscoresRequest.field_r)));
        SoftwareModelMesh var9 = (SoftwareModelMesh) (param5.createModel(96, 455, -var8 / 256, -192, var7_int / 256));
        ArchiveRequest.field_u[11] = -var7_int;
        ArchiveRequest.field_u[9] = -var8;
        if (param1 < 32) {
          return;
        }
        try {
          ArchiveRequest.field_u[2] = (int)(param4 * (16.666666666666668 * (double)param2));
          ArchiveRequest.field_u[3] = -var7_int;
          ArchiveRequest.field_u[5] = var8;
          var9.projectAndDrawWithTransforms(CachedArchiveSource.field_A, ArchiveRequest.field_u);
          TriangleRasterizer.centerProjection();
        } catch (RuntimeException runtimeException) {
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) runtimeException), "lb.F(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + (param5 != null ? "{...}" : "null") + ')');
        }
    }

    public static void clearDeclaredStaticReferences(int param0) {
        field_u = null;
        if (param0 <= 113) {
          field_u = (int[]) null;
        }
    }

    final String getPhraseDisplayText(byte param0) {
        StringBuilder discarded$1 = null;
        StringBuilder discarded$2 = null;
        int var3 = 0;
        int var4 = Confined.field_J ? 1 : 0;
        StringBuilder var5 = new StringBuilder(80);
        StringBuilder var2 = var5;
        int var3Lifetime1;
        if (null == this.field_w) {
          return "";
        }
        StringBuilder discarded$0 = var5.append(this.field_w[0]);
        for (var3 = 1; this.field_w.length > var3; var3++) {
          discarded$1 = var2.append("...");
          discarded$2 = var5.append(this.field_w[var3]);
        }
        var3Lifetime1 = -120 % ((param0 - 12) / 50);
        return var2.toString();
    }

    final static int roundUpPowerOfTwo(int param0, int param1) {
        param1--;
        param1 = param1 | param1 >>> 1;
        param1 = param1 | param1 >>> 2;
        param1 = param1 | param1 >>> 4;
        param1 = param1 | param1 >>> 8;
        if (param0 != 675001474) {
          QuickChatPhraseDefinition.roundUpPowerOfTwo(-62, -60);
        }
        param1 = param1 | param1 >>> 16;
        return param1 + 1;
    }

    final void markExtendedPhraseLinks(int param0) {
        int var2 = 0;
        int var3 = Confined.field_J ? 1 : 0;
        if (null != this.field_s) {
          for (var2 = 0; this.field_s.length > var2; var2++) {
            this.field_s[var2] = DialogFrameAndTextSupport.bitwiseOr(this.field_s[var2], 32768);
          }
        }
        if (param0 != 0) {
          QuickChatPhraseDefinition.clearDeclaredStaticReferences(93);
        }
    }

    QuickChatPhraseDefinition() {
    }

    final static void clearStaticReferences(int param0) {
        if (param0 > -98) {
          field_u = (int[]) null;
        }
    }

    final static int getAccountResponseHeaderSize(int param0) {
        if (param0 != -30316) {
          field_u = (int[]) null;
          return 1;
        }
        return 1;
    }

    static {
        field_u = new int[8192];
    }
}
