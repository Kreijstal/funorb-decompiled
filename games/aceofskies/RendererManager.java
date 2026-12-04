/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class RendererManager {
    private boolean field_d;
    static SpriteData bulletSpriteData;
    private RendererContextState field_e;
    static int field_f;
    static int field_c;
    private TextureProvider field_b;
    private TextSubstitutionAndClockState[] field_g;

    public static void clearStaticReferences(boolean param0) {
        bulletSpriteData = null;
        if (!param0) {
          RendererManager.clearStaticReferences(false);
        }
    }

    private final boolean ensureRendererForCanvas(java.awt.Canvas param0, int param1) {
        boolean stackIn_15_0 = false;
        String stackIn_19_2 = null;
        try {
          if (param1 < 89) {
            HardwareOpenGlRenderer var4 = (HardwareOpenGlRenderer) null;
            RendererManager.compileOpenGlShader((byte) -63, 59, (byte[]) null, (HardwareOpenGlRenderer) null);
          }
          RendererContextState var3 = this.field_e;
          if (var3 == null ||
            !this.field_d ||
            param0 != var3.field_b) {
            this.selectRendererForCanvas(param0, 91);
          }
          if (null != this.field_e) {
            this.field_e.field_c.advanceRendererTime((int)(-this.field_e.field_a + MonotonicClientClock.correctedCurrentTimeMillis(-104)));
          }
          if (this.field_e != null && (var3 == null ||
            this.field_e.field_c != var3.field_c)) {
            stackIn_15_0 = true;
            boolean decompiledFrameRemainder0 = false;
          }
          else {
            stackIn_15_0 = false;
          }
          return stackIn_15_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var3_ref = decompiledCaughtException;
          RuntimeException stackIn_18_0 = var3_ref;
          StringBuilder stackIn_18_1 = new StringBuilder().append("l.B(");
          if (param0 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_18_0), ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(',').append(param1).append(')').toString());
        }
    }

    final static OpenGlShaderObject compileOpenGlShader(byte param0, int param1, byte[] param2, HardwareOpenGlRenderer param3) {
        String stackIn_21_2 = null;
        String stackIn_24_2 = null;
        try {
          if (param2 == null) {
            return null;
          }
          if (param2.length == 0) {
            return null;
          }
          if (param0 != 29) {
            field_f = -49;
          }
          long var4_long = jaggl.OpenGL.glCreateShaderObjectARB(param1);
          jaggl.OpenGL.glShaderSourceRawARB(var4_long, param2);
          jaggl.OpenGL.glCompileShaderARB(var4_long);
          jaggl.OpenGL.glGetObjectParameterivARB(var4_long, 35713, ContentTransitionDialog.field_Q, 0);
          if (ContentTransitionDialog.field_Q[0] == 0) {
            if (ContentTransitionDialog.field_Q[0] == 0) {
              System.out.println("Shader compile failed:");
            }
            jaggl.OpenGL.glGetObjectParameterivARB(var4_long, 35716, ContentTransitionDialog.field_Q, 1);
            if (ContentTransitionDialog.field_Q[1] > 1) {
              byte[] var10 = new byte[ContentTransitionDialog.field_Q[1]];
              jaggl.OpenGL.glGetInfoLogARB(var4_long, ContentTransitionDialog.field_Q[1], ContentTransitionDialog.field_Q, 0, var10, 0);
              System.out.println(new String(var10));
            }
            if (ContentTransitionDialog.field_Q[0] == 0) {
              jaggl.OpenGL.glDeleteObjectARB(var4_long);
              Object stackIn_15_0 = null;
              return (OpenGlShaderObject) (stackIn_15_0);
            }
          }
          OpenGlShaderObject stackIn_17_0 = new OpenGlShaderObject(param3, var4_long, param1);
          return stackIn_17_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var4 = decompiledCaughtException;
          RuntimeException stackIn_20_0 = var4;
          StringBuilder stackIn_20_1 = new StringBuilder().append("l.G(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_21_2 = "null";
          } else {
            stackIn_21_2 = "{...}";
          }
          StringBuilder stackIn_23_1 = ((StringBuilder) (Object) stackIn_20_1).append(stackIn_21_2).append(',');
          if (param3 == null) {
            stackIn_24_2 = "null";
          } else {
            stackIn_24_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_20_0), ((StringBuilder) (Object) stackIn_23_1).append(stackIn_24_2).append(')').toString());
        }
    }

    RendererManager(int param0, int param1, TextureProvider param2) {
        this(RendererBitmapFont.getOrOpenRendererUiArchive(param0, 1), ProxySocketConnector.getOrOpenRendererResourceArchive(param1, (byte) 118), param2, AccountValidationOutcome.field_b, IntrusiveDequeCursor.getDefaultRendererCandidates(false));
    }

    private final void selectRendererForCanvas(java.awt.Canvas param0, int param1) {
        String stackIn_119_2 = null;
        RuntimeException decompiledCaughtException = null;
        Object var3 = null;
        int var8_int = 0;
        int var9 = 0;
        int var10 = AceOfSkies.obfuscationControl ? 1 : 0;
        try {
          var3 = null;
          TextSubstitutionAndClockState[] var4 = this.field_g;
          if (param1 <= 55) {
            this.field_e = (RendererContextState) null;
          }
          for (int var5 = 0; var5 < var4.length; var5++) {
            boolean decompiledFrameRemainder0 = true;
            TextSubstitutionAndClockState var6 = var4[var5];
            if (var6.field_b) {
              int var7_int = var6.field_d;
              if (var7_int != 0) {
                if (5 == var7_int) {
                  if (!CommonUiArchiveAndFontState.field_d.ensureIndexLoaded((byte) -90)) {
                    return;
                  }
                  var7_int = LabeledWidgetContainer.getNativeLibraryLoadProgress("hw3d", (byte) -95);
                  if (-1 == var7_int) {
                    var6.field_b = false;
                    decompiledFrameRemainder0 = false;
                  }
                  else {
                    if (var7_int < 100) {
                      return;
                    }
                    var8_int = LabeledWidgetContainer.getNativeLibraryLoadProgress("jaclib", (byte) 49);
                    if (var8_int == -1) {
                      var6.field_b = false;
                      decompiledFrameRemainder0 = false;
                    }
                    else {
                      if (var8_int < 100) {
                        return;
                      }
                      var9 = LabeledWidgetContainer.getNativeLibraryLoadProgress("jaggl", (byte) -75);
                      if (var9 == -1) {
                        var6.field_b = false;
                        decompiledFrameRemainder0 = false;
                      } else if (var9 < 100) {
                        return;
                      }
                    }
                  }
                } else if (var7_int == 1) {
                  if (!CommonUiArchiveAndFontState.field_d.ensureIndexLoaded((byte) -44)) {
                    return;
                  }
                  var7_int = LabeledWidgetContainer.getNativeLibraryLoadProgress("jaclib", (byte) -120);
                  if (var7_int == -1) {
                    var6.field_b = false;
                    decompiledFrameRemainder0 = false;
                  }
                  else {
                    if (var7_int < 100) {
                      return;
                    }
                    var8_int = LabeledWidgetContainer.getNativeLibraryLoadProgress("jaggl", (byte) -80);
                    if (var8_int == -1) {
                      var6.field_b = false;
                      decompiledFrameRemainder0 = false;
                    } else if (var8_int < 100) {
                      return;
                    }
                  }
                } else if (var7_int == 3) {
                  if (!CommonUiArchiveAndFontState.field_d.ensureIndexLoaded((byte) 116)) {
                    return;
                  }
                  var7_int = LabeledWidgetContainer.getNativeLibraryLoadProgress("jaclib", (byte) 12);
                  if (var7_int == -1) {
                    var6.field_b = false;
                    decompiledFrameRemainder0 = false;
                  }
                  else {
                    if (var7_int < 100) {
                      return;
                    }
                    var8_int = LabeledWidgetContainer.getNativeLibraryLoadProgress("jagdx", (byte) 47);
                    if (var8_int == -1) {
                      var6.field_b = false;
                      decompiledFrameRemainder0 = false;
                    }
                    else {
                      if (var8_int < 100) {
                        return;
                      }
                      var9 = LabeledWidgetContainer.getNativeLibraryLoadProgress("hw3d", (byte) 1);
                      if (var9 == -1) {
                        var6.field_b = false;
                        decompiledFrameRemainder0 = false;
                      } else if (var9 < 100) {
                        return;
                      }
                    }
                  }
                } else {
                  if (var7_int != 2) {
                    throw new IllegalStateException("UT" + var6.field_d);
                  }
                  if (!CommonUiArchiveAndFontState.field_d.ensureIndexLoaded((byte) -39)) {
                    return;
                  }
                  var7_int = LabeledWidgetContainer.getNativeLibraryLoadProgress("jaclib", (byte) 74);
                  if (var7_int == -1) {
                    var6.field_b = false;
                    decompiledFrameRemainder0 = false;
                  }
                  else {
                    if (100 > var7_int) {
                      return;
                    }
                    var8_int = LabeledWidgetContainer.getNativeLibraryLoadProgress("sw3d", (byte) 41);
                    if (var8_int == -1) {
                      var6.field_b = false;
                      decompiledFrameRemainder0 = false;
                    } else if (var8_int < 100) {
                      return;
                    }
                  }
                }
              }
              if (decompiledFrameRemainder0) {
                if (null != this.field_e) {
                  if (this.field_e.field_d.isSameRendererKind((byte) -73, var6) &&
                    this.field_e.field_c != null &&
                    param0 == this.field_e.field_b &&
                    var6.canReuseRenderer(this.field_e, 0)) {
                    this.field_d = true;
                    return;
                  }
                  if (var6.field_d == this.field_e.field_d.field_d &&
                    null != this.field_e.field_c) {
                    var3 = this.field_e.captureRendererSnapshotOnce((byte) 38);
                    this.field_e.field_c.clearRendererSlotInUse(-9);
                    this.field_e = null;
                  }
                }
                try {
                  GraphicsRenderer var11 = HardwareCubeTextureProvider.createRendererForCanvas(IntegerPayloadNode.field_h, this.field_b, -106, var6.field_a, param0, var6.field_d);
                  if (var11 != null) {
                    RendererContextState var8 = new RendererContextState(var11, var6, param0);
                    if (var6.canReuseRenderer(var8, 0)) {
                      if (null != this.field_e) {
                        if (var8.field_c == this.field_e.field_c &&
                          var8.field_b == this.field_e.field_b) {
                          this.field_d = true;
                          this.field_e = var8;
                          return;
                        }
                        var3 = this.field_e.captureRendererSnapshotOnce((byte) 38);
                        this.field_e.field_c.clearRendererSlotInUse(-9);
                      }
                      if (var8.field_c.supportsGraphicsHeaps()) {
                        var8.field_c.selectGraphicsHeap(var8.field_c.createGraphicsHeap(100663296));
                      }
                      if (var3 == null) {
                        var8.field_a = MonotonicClientClock.correctedCurrentTimeMillis(-75);
                      } else {
                        ((RendererStateSnapshot) (var3)).restoreRendererState(true, var8);
                      }
                      this.field_d = true;
                      this.field_e = var8;
                      return;
                    }
                  }
                } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
                  decompiledCaughtException = decompiledCaughtParameter0;
                  RuntimeException var7 = decompiledCaughtException;
                  var7.printStackTrace();
                }
                var6.field_b = false;
              }
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
          decompiledCaughtException = decompiledCaughtParameter1;
          var3 = decompiledCaughtException;
          Object stackIn_118_0 = var3;
          StringBuilder stackIn_118_1 = new StringBuilder().append("l.A(");
          if (param0 == null) {
            stackIn_119_2 = "null";
          } else {
            stackIn_119_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) (stackIn_118_0), ((StringBuilder) (Object) stackIn_118_1).append(stackIn_119_2).append(',').append(param1).append(')').toString());
        }
    }

    private final void setRendererCandidates(byte param0, TextSubstitutionAndClockState[] param1) {
        String stackIn_11_2 = null;
        try {
          if (this.field_g != param1) {
            if (param1.length == 0) {
              throw new IllegalArgumentException();
            }
            this.field_g = param1;
            this.field_d = false;
          }
          if (param0 != 116) {
            this.field_d = false;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var3 = decompiledCaughtException;
          RuntimeException stackIn_10_0 = var3;
          StringBuilder stackIn_10_1 = new StringBuilder().append("l.D(").append(param0).append(',');
          if (param1 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(')').toString());
        }
    }

    final boolean updateRendererForActiveCanvas(int param0) {
        int var2 = 10 / ((param0 - 68) / 53);
        return this.ensureRendererForCanvas(HardwareVertexLayout.getActiveRenderCanvas(-8213), 118);
    }

    final GraphicsRenderer getActiveRenderer(byte param0) {
        if (param0 <= 59) {
          return (GraphicsRenderer) null;
        }
        if (null == this.field_e) {
          return null;
        }
        return this.field_e.field_c;
    }

    private RendererManager(ResourceArchive param0, ResourceArchive param1, TextureProvider param2, SystemTaskService param3, TextSubstitutionAndClockState[] param4) {
        this.field_d = false;
        try {
          CommonUiArchiveAndFontState.field_d = param0;
          this.field_b = param2;
          IntegerPayloadNode.field_h = param1;
          ViewportSizingController.configureNativeLibraryResources((byte) 100, param3, param0);
          this.setRendererCandidates((byte) 116, param4);
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "l.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + (param2 != null ? "{...}" : "null") + ',' + (param3 != null ? "{...}" : "null") + ',' + (param4 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_c = 256;
    }
}
