/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class HyperlinkPainter implements WidgetRenderer {
    static int field_g;
    static RgbSprite field_f;
    static IndexedSprite[] field_b;
    private BitmapFont field_c;
    private int field_a;
    static int field_e;
    private int field_d;
    static IndexedSprite field_h;

    final static void handleProgressLoadOrUpdateReply(int param0) {
        int var7 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        int var2 = 0;
        int var3 = 0;
        ProgressLoadRequest var4 = null;
        int var4_int = 0;
        int var5 = 0;
        GameProgressUpdate var5_ref_nl = null;
        int[] var6 = null;
        int var8 = 0;
        BitPacketBuffer var9 = null;
        int[] var10 = null;
        int[] var11 = null;
        var8 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        try {
          boolean decompiledFrameRemainder0 = true;
          var9 = LabeledWidgetContainer.field_N;
          var2 = var9.readUnsignedByte(31760);
          var3 = var9.readUnsignedByte(31760);
          if (0 == var2) {
            var4 = (ProgressLoadRequest) (ClientSocketSupport.field_c.beginForward(-11151));
            if (var4 == null) {
              ClientSocketSupport.closeClientSocket((byte) 126);
              return;
            }
            var5 = LevelProjectile.field_C - var9.position;
            var11 = var4.field_j;
            var10 = var11;
            var6 = var10;
            if (var5 > var11.length << 2) {
              var5 = var11.length << 2;
            }
            for (var7 = 0; var7 < var5; var7++) {
              var6[var7 >> 2] = var6[var7 >> 2] + (var9.readUnsignedByte(31760) << (ButtonSpriteResources.bitwiseAnd(var7, 3) << 8));
            }
            var4.field_i = true;
            var4.unlink(param0 + 14939);
          } else {
            if (var2 == 1) {
              var4_int = var9.readSignedSmart(param0 + 33464);
              var5_ref_nl = (GameProgressUpdate) (LevelProjectile.field_A.beginForward(-11151));
              while (var5_ref_nl != null) {
                if (var3 != var5_ref_nl.field_j ||
                  var5_ref_nl.field_l != var4_int) {
                  var5_ref_nl = (GameProgressUpdate) (LevelProjectile.field_A.nextForward(0));
                  continue;
                }
                break;
              }
              if (var5_ref_nl == null) {
                ClientSocketSupport.closeClientSocket((byte) 126);
                return;
              }
              var5_ref_nl.unlink(-16175);
              decompiledFrameRemainder0 = false;
            }
            else {
              ArchiveNetworkClient.reportClientError((Throwable) null, "LR1: " + ClientResourceFactories.formatInboundPacketDiagnostic(param0 ^ 31183), 10);
              ClientSocketSupport.closeClientSocket((byte) 126);
            }
          }
          if (param0 != -31114) {
            field_b = (IndexedSprite[]) null;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) var1), "uk.B(" + param0 + ')');
        }
    }

    public static void clearStaticReferences(boolean param0) {
        field_f = null;
        field_h = null;
        if (param0) {
          HyperlinkPainter.clearStaticReferences(true);
        }
        field_b = null;
    }

    public final void paintWidget(boolean param0, int param1, UiWidget param2, int param3, int param4) {
        int stackIn_8_0 = 0;
        RuntimeException stackIn_23_0 = null;
        StringBuilder stackIn_23_1 = null;
        String stackIn_24_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var6_int = 0;
        RuntimeException var6 = null;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        var11 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        try {
          if (param1 < 94) {
            field_b = (IndexedSprite[]) null;
          }
          if (!param2.field_n &&
            !param2.isFocused(true)) {
            stackIn_8_0 = 2188450;
          } else {
            stackIn_8_0 = 3249872;
          }
          var6_int = stackIn_8_0;
          this.field_c.drawParagraph("<u=" + Integer.toString(var6_int, 16) + ">" + param2.field_p + "</u>", param4 + param2.field_o, param2.field_m + param3, param2.field_w, param2.field_k, var6_int, -1, this.field_d, this.field_a, this.field_c.field_S + this.field_c.field_x);
          if (param2.isFocused(true)) {
            var7 = this.field_c.stringWidth(param2.field_p);
            var8 = this.field_c.field_S + this.field_c.field_x;
            var9 = param4 + param2.field_o;
            if (2 == this.field_d) {
              var9 = var9 + (param2.field_w - var7);
            } else {
              if (this.field_d == 1) {
                var9 = var9 + (-var7 + param2.field_w >> 1);
              }
            }
            var10 = param2.field_m + param3;
            if (2 != this.field_a) {
              if (this.field_a == 1) {
                var10 = var10 + (param2.field_k - var8 >> 1);
              }
            } else {
              var10 = var10 + (-var8 + param2.field_k);
            }
            ArchiveContainerDecoder.drawClippedDottedRectangle(var8, -2 + var9, -16579, var7 + 4, 2 + var10);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_23_0 = var6;
          stackIn_23_1 = new StringBuilder().append("uk.J(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_24_2 = "null";
          } else {
            stackIn_24_2 = "{...}";
          }
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_23_0), ((StringBuilder) (Object) stackIn_23_1).append(stackIn_24_2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    public HyperlinkPainter() {
        this.field_d = 1;
        this.field_a = 1;
        this.field_c = DualLinkNode.field_i;
    }

    HyperlinkPainter(BitmapFont param0, int param1, int param2) {
        try {
          this.field_a = param2;
          this.field_d = param1;
          this.field_c = param0;
        } catch (RuntimeException runtimeException) {
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) runtimeException), "uk.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ')');
        }
    }

    static {
        field_g = 20;
    }
}
