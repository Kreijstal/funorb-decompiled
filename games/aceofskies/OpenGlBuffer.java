/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class OpenGlBuffer implements HardwareBuffer {
    private int field_k;
    HardwareOpenGlRenderer field_a;
    private int field_m;
    private int field_i;
    static float[] field_c;
    static int[] field_h;
    private boolean field_e;
    private int field_b;
    private jaclib.memory.heap.NativeHeapBuffer field_f;
    static String field_j;
    private int field_n;
    static GameKeyHandler field_d;
    static int[][] menuActions;
    static RenderSprite[] counterPanelSprites;

    final jaclib.memory.Buffer mapBufferForWrite(jaggl.MapBuffer param0, boolean param1, int param2) {
        int stackIn_9_4 = 0;
        String stackIn_25_2 = null;
        try {
          if (this.field_m == 0) {
            this.createBufferObjectIfNeeded(-1);
            if (this.field_k <= 0) {
              this.field_m = 2;
              jaclib.memory.heap.NativeHeapBuffer stackIn_4_0 = this.field_f;
              return (jaclib.memory.Buffer) ((Object) stackIn_4_0);
            }
            jaggl.OpenGL.glBindBufferARB(this.field_b, this.field_k);
            if (param1) {
              int stackIn_8_0 = this.field_b;
              int stackIn_8_1 = this.field_i;
              Object stackIn_8_2 = null;
              int stackIn_8_3 = 0;
              stackIn_9_4 = (this.field_e) ? (35040) : (35044);
              jaggl.OpenGL.glBufferDataARBub(stackIn_8_0, stackIn_8_1, (byte[]) (stackIn_8_2), stackIn_8_3, stackIn_9_4);
              if (this.field_n <= this.field_a.field_Q.c) {
                this.field_m = 1;
                jaclib.memory.heap.NativeHeapBuffer stackIn_11_0 = this.field_a.field_Q;
                return (jaclib.memory.Buffer) ((Object) stackIn_11_0);
              }
            }
            if (!param0.isMapped() &&
              param0.map(this.field_b, this.field_n, 35001)) {
              this.field_m = 2;
              jaggl.MapBuffer stackIn_16_0 = (jaggl.MapBuffer) (param0);
              return (jaclib.memory.Buffer) ((Object) stackIn_16_0);
            }
          }
          if (param2 == -10386) {
            return null;
          }
          jaclib.memory.Buffer stackIn_20_0 = (jaclib.memory.Buffer) null;
          return stackIn_20_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var4 = decompiledCaughtException;
          RuntimeException stackIn_24_0 = var4;
          StringBuilder stackIn_24_1 = new StringBuilder().append("ua.D(");
          if (param0 == null) {
            stackIn_25_2 = "null";
          } else {
            stackIn_25_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_24_0), ((StringBuilder) (Object) stackIn_24_1).append(stackIn_25_2).append(',').append(param1).append(',').append(param2).append(')').toString());
        }
    }

    final void bindBufferObject(int param0) {
        if (this.field_a.field_Cc) {
          jaggl.OpenGL.glBindBufferARB(this.field_b, this.field_k);
        }
        if (param0 != -17310) {
          jaggl.MapBuffer var3 = (jaggl.MapBuffer) null;
          this.finishBufferWrite((jaggl.MapBuffer) null, (byte) 10);
        }
    }

    public static void clearDeclaredStaticReferences(int param0) {
        field_j = null;
        menuActions = (int[][]) null;
        field_d = null;
        field_h = null;
        counterPanelSprites = null;
        field_c = null;
        int var1 = -51 / ((param0 - 59) / 37);
    }

    final static short[] readPackedShortArray(CipherPacketBuffer param0, short[] param1, int param2, int param3) {
        int var7 = 0;
        String stackIn_20_2 = null;
        String stackIn_23_2 = null;
        int var8 = AceOfSkies.obfuscationControl ? 1 : 0;
        try {
          int var4_int = param0.readBits((byte) 103, param3);
          if (var4_int == 0) {
            Object stackIn_3_0 = null;
            return (short[]) (stackIn_3_0);
          }
          if (param1 == null ||
            param1.length != var4_int) {
            param1 = new short[var4_int];
          }
          int var5 = param0.readBits((byte) -95, 4);
          int var6 = (short)param0.readBits((byte) 89, 16);
          if (param2 < var5) {
            for (var7 = 0; var7 < var4_int; var7++) {
              param1[var7] = (short)(param0.readBits((byte) 96, var5) + var6);
            }
          } else {
            for (var7 = 0; var4_int > var7; var7++) {
              param1[var7] = (short)var6;
            }
          }
          short[] stackIn_16_0 = (short[]) (param1);
          return stackIn_16_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var4 = decompiledCaughtException;
          RuntimeException stackIn_19_0 = var4;
          StringBuilder stackIn_19_1 = new StringBuilder().append("ua.L(");
          if (param0 == null) {
            stackIn_20_2 = "null";
          } else {
            stackIn_20_2 = "{...}";
          }
          StringBuilder stackIn_22_1 = ((StringBuilder) (Object) stackIn_19_1).append(stackIn_20_2).append(',');
          if (param1 == null) {
            stackIn_23_2 = "null";
          } else {
            stackIn_23_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_19_0), ((StringBuilder) (Object) stackIn_22_1).append(stackIn_23_2).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    final boolean finishBufferWrite(jaggl.MapBuffer param0, byte param1) {
        String stackIn_16_2 = null;
        try {
          if (param1 != -115) {
            this.createBufferObjectIfNeeded(53);
          }
          boolean var3_int = true;
          if (this.field_m != 0) {
            if (0 < this.field_k) {
              jaggl.OpenGL.glBindBufferARB(this.field_b, this.field_k);
              if (this.field_m == 1) {
                jaggl.OpenGL.glBufferSubDataARBa(this.field_b, 0, this.field_i, this.field_a.field_Q.getAddress());
              } else {
                boolean stackIn_8_0 = !(!param0.unmap());
                var3_int = stackIn_8_0;
              }
            }
            this.field_m = 0;
          }
          boolean stackIn_12_0 = var3_int;
          return (stackIn_12_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var3 = decompiledCaughtException;
          RuntimeException stackIn_15_0 = var3;
          StringBuilder stackIn_15_1 = new StringBuilder().append("ua.F(");
          if (param0 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',').append(param1).append(')').toString());
        }
    }

    void ensureBufferCapacity(int param0, int param1) {
        if (param0 != -12880) {
          return;
        }
        if (this.field_i < param1) {
          this.createBufferObjectIfNeeded(-1);
          if (this.field_k > 0) {
            jaggl.OpenGL.glBindBufferARB(this.field_b, this.field_k);
            jaggl.OpenGL.glBufferDataARBub(this.field_b, param1, (byte[]) null, 0, !this.field_e ? 35044 : 35040);
            this.field_a.field_j = this.field_a.field_j + (-this.field_i + param1);
          } else {
            this.field_f = this.field_a.allocateGraphicsHeapBuffer((byte) -77, param1, false);
          }
          this.field_i = param1;
        }
        this.field_n = param1;
    }

    void releaseBuffer(int param0) {
        if (this.field_k > 0) {
          this.field_a.queueHardwareBufferDeletion(this.field_n, 9841, this.field_k);
          this.field_k = -1;
        }
        if (param0 != 4665) {
          field_d = (GameKeyHandler) null;
        }
    }

    protected final void finalize() throws Throwable {
        this.releaseBuffer(4665);
        super.finalize();
    }

    final static void showEmptyLoginPanel(int param0) {
        if (param0 != 4754) {
          field_d = (GameKeyHandler) null;
        }
        String var2 = (String) null;
        MidiNoteMask.replaceLoginPanel("", (String) null, -89);
    }

    private final void createBufferObjectIfNeeded(int param0) {
        if (~this.field_k <= param0) {
          return;
        }
        if (!this.field_a.field_Cc) {
          this.field_k = 0;
        } else {
          jaggl.OpenGL.glGenBuffersARB(1, OpenGlFoamWaterReflectionEffect.field_m, 0);
          this.field_k = OpenGlFoamWaterReflectionEffect.field_m[0];
          jaggl.OpenGL.glBindBufferARB(this.field_b, this.field_k);
        }
    }

    final long getClientBufferAddress(byte param0) {
        if (param0 <= 29) {
          return -98L;
        }
        return this.field_k == 0 ? this.field_f.getAddress() : 0L;
    }

    final static void markAppletStartupComplete(int param0) {
        HardwareNormalCubeMapEffect.setAppletStartupMarker(param0 ^ 26099, EditableTextField.getActiveApplet(124));
        if (param0 != 0) {
          short[] var2 = (short[]) null;
          OpenGlBuffer.readPackedShortArray((CipherPacketBuffer) null, (short[]) null, 101, 22);
        }
    }

    final static void showLoginProgressDialog(String param0, boolean param1, byte param2) {
        try {
          int var3_int = 117 % ((16 - param2) / 58);
          HardwareTextureFallbackEffect.field_f = param1 ? true : false;
          StripedProgressWidget.field_t = true;
          InstrumentPatch.field_m = new ProgressMessageDialog(AgeValidator.field_f, AccountDialogInputState.field_c, param0, TextureCoordinateGenerationMode.field_a, HardwareTextureFallbackEffect.field_f);
          AgeValidator.field_f.showDialog(InstrumentPatch.field_m, 0);
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "ua.B(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ')');
        }
    }

    OpenGlBuffer(HardwareOpenGlRenderer param0, int param1, boolean param2) {
        this.field_m = 0;
        this.field_k = -1;
        try {
          this.field_e = param2 ? true : false;
          this.field_b = param1;
          this.field_a = param0;
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "ua.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ')');
        }
    }

    static {
        field_c = new float[]{0.0f, -1.0f, 0.0f, 0.0f};
        field_h = new int[4096];
        for (int var0 = 0; var0 < 4096; var0++) {
          field_h[var0] = SoftwareRendererThreadContext.smoothNoiseCoordinate(var0, -1);
        }
        field_d = new GameKeyHandler();
        menuActions = new int[8][];
    }
}
