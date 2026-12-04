/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class VertexAttributeFormat {
    private BufferElementType field_h;
    private int field_d;
    static VertexAttributeFormat field_b;
    int field_l;
    int field_f;
    static VertexAttributeFormat field_m;
    static VertexAttributeFormat field_c;
    static VertexAttributeFormat field_k;
    static VertexAttributeFormat field_j;
    static VertexAttributeFormat field_g;
    static VertexAttributeFormat field_n;
    static int field_e;
    static boolean field_p;
    static String field_i;
    static int[] field_a;
    static BlendFactorAndModelDecodeSupport field_o;

    final static VertexAttributeFormat getVertexAttributeFormat(int param0, byte param1) {
        int var4 = AceOfSkies.obfuscationControl ? 1 : 0;
        int var2 = 49 / ((-9 - param1) / 45);
        int var3 = param0;
        if (var3 == 0) {
          return field_b;
        }
        if (var3 == 1) {
          return field_m;
        }
        if (2 == var3) {
          return field_c;
        }
        if (var3 == 3) {
          return field_k;
        }
        if (4 == var3) {
          return field_j;
        }
        if (var3 == 5) {
          return field_g;
        }
        if (var3 != 6) {
          return null;
        }
        return field_n;
    }

    public static void clearStaticReferences(int param0) {
        field_b = null;
        field_k = null;
        if (param0 == -12785) {
          field_o = null;
          field_j = null;
          field_a = null;
          field_g = null;
          field_m = null;
          field_i = null;
          field_n = null;
          field_c = null;
          return;
        }
    }

    public final String toString() {
        throw new IllegalStateException();
    }

    final static int getOpenGlPixelFormatSize(int param0, int param1) {
        if (param0 != 4) {
          field_k = (VertexAttributeFormat) null;
          if (param1 == 6406) {
            return 1;
          }
          if (6409 == param1) {
            return 1;
          }
          if (param1 == 32841) {
            return 1;
          }
          if (param1 == 6410) {
            return 2;
          }
          if (param1 == 6407) {
            return 3;
          }
          if (param1 == 6408) {
            return 4;
          }
          throw new IllegalArgumentException("");
        }
        if (param1 == 6406) {
          return 1;
        }
        if (6409 == param1) {
          return 1;
        }
        if (param1 == 32841) {
          return 1;
        }
        if (param1 == 6410) {
          return 2;
        }
        if (param1 == 6407) {
          return 3;
        }
        if (param1 == 6408) {
          return 4;
        }
        throw new IllegalArgumentException("");
    }

    final static boolean isPointInsideRectangle(byte param0, int param1, int param2, int param3, int param4, int param5, int param6) {
        if (param0 != -21) {
          VertexAttributeFormat.getVertexAttributeFormat(122, (byte) -53);
          if (param1 < param5) {
            return false;
          }
          if (param1 >= param5 + param3) {
            return false;
          }
          if (param6 > param2) {
            return false;
          }
          if (param6 + param4 > param2) {
            return true;
          }
          return false;
        }
        if (param1 < param5) {
          return false;
        }
        if (param1 >= param5 + param3) {
          return false;
        }
        if (param6 > param2) {
          return false;
        }
        if (param6 + param4 > param2) {
          return true;
        }
        return false;
    }

    final static void showReconnectProgressDialog(byte param0) {
        FixedPointNoiseVolumeGenerator.resetLoginFlowState((byte) -98);
        IntKeyLookup.field_a = true;
        if (param0 == 0) {
          TextureCoordinateGenerationMode.field_a = true;
          AgeValidator.field_f.closeAllDialogs((byte) 89);
          OpenGlBuffer.showLoginProgressDialog(RasterStateSnapshot.field_e, false, (byte) 104);
          return;
        }
        VertexAttributeFormat.getVertexAttributeFormat(-83, (byte) 35);
        TextureCoordinateGenerationMode.field_a = true;
        AgeValidator.field_f.closeAllDialogs((byte) 89);
        OpenGlBuffer.showLoginProgressDialog(RasterStateSnapshot.field_e, false, (byte) 104);
    }

    private VertexAttributeFormat(int param0, int param1, BufferElementType param2) {
        String stackIn_6_2 = null;
        try {
          this.field_h = param2;
          this.field_f = param0;
          this.field_d = param1;
          this.field_l = this.field_h.field_c * this.field_d;
          if (this.field_f < 16) {
            return;
          }
          throw new RuntimeException();
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var4 = decompiledCaughtException;
          RuntimeException stackIn_5_0 = var4;
          StringBuilder stackIn_5_1 = new StringBuilder().append("rl.<init>(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_6_2 = "null";
          } else {
            stackIn_6_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_5_0), ((StringBuilder) (Object) stackIn_5_1).append(stackIn_6_2).append(')').toString());
        }
    }

    static {
        field_b = new VertexAttributeFormat(0, 3, BufferElementType.field_i);
        field_m = new VertexAttributeFormat(1, 3, BufferElementType.field_i);
        field_c = new VertexAttributeFormat(2, 4, BufferElementType.field_h);
        field_k = new VertexAttributeFormat(3, 1, BufferElementType.field_i);
        field_j = new VertexAttributeFormat(4, 2, BufferElementType.field_i);
        field_g = new VertexAttributeFormat(5, 3, BufferElementType.field_i);
        field_n = new VertexAttributeFormat(6, 4, BufferElementType.field_i);
        field_e = NameSuggestionsPanel.bitLength((byte) 108, 16);
        field_p = false;
        field_i = "Unfortunately you are not eligible to create an account.";
        field_a = new int[4];
        field_o = new BlendFactorAndModelDecodeSupport();
    }
}
