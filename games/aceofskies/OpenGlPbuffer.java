/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class OpenGlPbuffer extends DualLinkNode {
    static Sprite field_o;
    private long field_p;
    int field_n;
    static String field_r;
    private OpenGlRenderer field_q;

    protected final void finalize() throws Throwable {
        this.releasePbuffer((byte) -95);
        super.finalize();
    }

    public static void clearPbufferStatics(int param0) {
        field_o = null;
        if (param0 <= -120) {
          field_r = null;
          return;
        }
        ResourceArchive var2 = (ResourceArchive) null;
        OpenGlPbuffer.createHardwareOpenGlRenderer(110, (TextureProvider) null, (java.awt.Canvas) null, (ResourceArchive) null, 56);
        field_r = null;
    }

    final static LoginIdentifierInput snapshotLoginIdentifier(byte param0) {
        if (param0 != -46) {
          return (LoginIdentifierInput) null;
        }
        return new LoginIdentifierInput(LoginIdentifierAndAudioState.getCurrentLoginEmailAddress(true), QueuedIndexedRequest.isEmailAvailabilityCheckPending((byte) 114));
    }

    final static GraphicsRenderer createHardwareOpenGlRenderer(int param0, TextureProvider param1, java.awt.Canvas param2, ResourceArchive param3, int param4) {
        String stackIn_14_2 = null;
        String stackIn_17_2 = null;
        String stackIn_20_2 = null;
        try {
          if (!OpenGlVertexLayout.loadHardwareRendererLibraries(true)) {
            throw new RuntimeException("");
          }
          if (!GzipInflater.loadClientNativeLibrary("jaggl", (byte) -16)) {
            throw new RuntimeException("");
          }
          if (param0 > -25) {
            OpenGlPbuffer.clearPbufferStatics(19);
          }
          jaggl.OpenGL var9 = new jaggl.OpenGL();
          long var6 = var9.init(param2, 8, 8, 8, 24, 0, param4);
          if (0L == var6) {
            throw new RuntimeException("");
          }
          HardwareOpenGlRenderer var8 = new HardwareOpenGlRenderer(var9, param2, var6, param1, param3, param4);
          var8.initializeTextureStageState((byte) 101);
          HardwareOpenGlRenderer stackIn_10_0 = var8;
          return (GraphicsRenderer) ((Object) stackIn_10_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var5 = decompiledCaughtException;
          RuntimeException stackIn_13_0 = var5;
          StringBuilder stackIn_13_1 = new StringBuilder().append("gt.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          StringBuilder stackIn_16_1 = ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',');
          if (param2 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          StringBuilder stackIn_19_1 = ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(',');
          if (param3 == null) {
            stackIn_20_2 = "null";
          } else {
            stackIn_20_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_19_1).append(stackIn_20_2).append(',').append(param4).append(')').toString());
        }
    }

    final static void completeAccountCreation(int param0, String param1, int param2, String[] param3) {
        String stackIn_17_2 = null;
        String stackIn_20_2 = null;
        int var5 = AceOfSkies.obfuscationControl ? 1 : 0;
        try {
          OpenGlEffectTextureData.field_c = LogoIntroAndResourceState.field_j;
          if (param0 <= 119) {
            field_o = (Sprite) null;
          }
          if (param2 != 255) {
            if (param2 < 100) {
              GameAppletShell.field_l = AccountRequestState.createAccountErrorResult(param2, 32, param1);
              return;
            }
            if (param2 > 105) {
              GameAppletShell.field_l = AccountRequestState.createAccountErrorResult(param2, 32, param1);
              return;
            }
            String[] var7 = param3;
            ArchiveIndex.publishAccountNameSuggestions(var7, (byte) -17);
            GameAppletShell.field_l = FullscreenStatusDialog.createAccountSuggestionsResult((byte) -93, param3);
            return;
          }
          int stackIn_6_0 = 111;
          boolean stackIn_7_1 = !(OpenGlWaterReflectionEffect.field_h >= 13);
          GameAppletShell.field_l = OpenGlRendererShaderProgram.createAccountSuccessResultWithIntGuard(stackIn_6_0, stackIn_7_1);
          String[] var6 = (String[]) null;
          ArchiveIndex.publishAccountNameSuggestions((String[]) null, (byte) -120);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var4 = decompiledCaughtException;
          RuntimeException stackIn_16_0 = var4;
          StringBuilder stackIn_16_1 = new StringBuilder().append("gt.F(").append(param0).append(',');
          if (param1 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          StringBuilder stackIn_19_1 = ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_20_2 = "null";
          } else {
            stackIn_20_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_16_0), ((StringBuilder) (Object) stackIn_19_1).append(stackIn_20_2).append(')').toString());
        }
    }

    private final void releasePbuffer(byte param0) {
        if (param0 <= -64) {
          if (this.field_p > 0L) {
            this.field_q.field_kc.releasePbuffer(this.field_p);
            this.field_p = 0L;
          }
          return;
        }
        this.field_q = (OpenGlRenderer) null;
        if (this.field_p > 0L) {
          this.field_q.field_kc.releasePbuffer(this.field_p);
          this.field_p = 0L;
        }
    }

    OpenGlPbuffer(OpenGlRenderer param0, int param1, int param2) {
        try {
          this.field_n = param2 * param1;
          this.field_q = param0;
          this.field_p = this.field_q.field_kc.createPbuffer(param1, param2);
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "gt.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ')');
        }
    }

    final long getPbufferHandle(int param0) {
        if (param0 != 25766) {
          return -63L;
        }
        return this.field_p;
    }

    static {
    }
}
