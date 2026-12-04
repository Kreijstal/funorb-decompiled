/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;
import java.util.*;

final class OpenGlRenderer extends GraphicsRenderer {
    private int field_ec;
    jaggl.OpenGL field_kc;
    static float[] field_Ub;
    private long field_gc;
    static int[] field_m;
    private java.awt.Canvas field_Wb;
    static Object field_r;
    static Object field_Kb;
    private int field_Yb;
    private Hashtable field_R;
    private long field_Db;
    static String field_zc;
    int field_bb;
    private int field_g;
    private OpenGlFramebufferEffectManager field_pc;
    int field_Ab;
    private OpenGlDynamicVertexResources field_q;
    private OpenGlMaterialEffectManager field_vb;
    private FloatFramebufferEffect field_yb;
    int field_Hb;
    private OpenGlTextureCache field_X;
    private boolean field_S;
    jaclib.memory.heap.NativeHeap field_mb;
    OpenGlNormalMapGenerator field_cc;
    private IntrusiveDeque field_jb;
    int field_hb;
    private OpenGlFramebuffer field_y;
    private int field_fc;
    private FramebufferBinding[] field_Fc;
    private SecondaryNodeDeque field_Ec;
    private OpenGlRenderSprite field_j;
    private int field_rc;
    private FramebufferBinding field_Rb;
    private int field_Y;
    private FramebufferBinding field_qb;
    private FramebufferBinding[] field_ob;
    private FramebufferBinding[] field_Jb;
    private IntrusiveNodeHashTable field_s;
    private int field_rb;
    private IntrusiveDeque field_Gc;
    int field_lb;
    int field_ib;
    private int field_yc;
    private IntrusiveDeque field_nb;
    private IntrusiveDeque field_Ac;
    private IntrusiveDeque field_zb;
    private IntrusiveDeque field_Gb;
    private IntrusiveDeque field_dc;
    private IntrusiveDeque field_f;
    private boolean field_uc;
    private boolean field_hc;
    private boolean field_k;
    private boolean field_P;
    private int field_z;
    private int field_Cb;
    private long field_l;
    private int field_O;
    OpenGlAffineTransform field_h;
    OpenGlAffineTransform field_H;
    private boolean field_V;
    int field_Lb;
    private int field_jc;
    private LegacyOpenGlCubeTextureProvider field_cb;
    private int field_e;
    private int field_oc;
    boolean field_u;
    private int field_Bb;
    private boolean field_xb;
    private boolean field_ac;
    private OpenGlVertexSource field_gb;
    private boolean field_tc;
    private boolean field_p;
    boolean field_v;
    private int field_L;
    private int field_Pb;
    float field_Fb;
    boolean field_eb;
    private int field_T;
    private int field_d;
    OpenGlFramebuffer field_o;
    private float field_sc;
    int field_U;
    float field_ic;
    int field_E;
    float field_w;
    boolean field_i;
    private int field_db;
    boolean field_x;
    private boolean field_Bc;
    private int field_Q;
    private float field_D;
    private float field_fb;
    boolean field_G;
    private int field_kb;
    private int field_Ib;
    boolean field_Cc;
    LegacyOpenGlTexture2D field_Vb;
    private boolean field_vc;
    float field_wb;
    boolean field_J;
    private int field_Sb;
    private String field_sb;
    private float field_ab;
    private int field_W;
    private float[] field_pb;
    private int field_wc;
    private int field_K;
    private boolean field_xc;
    private int field_F;
    int field_Xb;
    private boolean field_Mb;
    private FixedFunctionOpenGlTexture[] field_bc;
    private boolean field_Eb;
    private int field_ub;
    private boolean field_I;
    private float field_t;
    int field_C;
    float field_Tb;
    int field_tb;
    boolean field_Nb;
    private boolean field_M;
    private OpenGlVertexSource field_Qb;
    private boolean field_qc;
    private float field_Zb;
    boolean field_A;
    boolean field_nc;
    private int field_Z;
    private int field_mc;
    float[] field_n;
    private int field_N;
    int field_Dc;
    boolean field_lc;
    private int field_Ob;
    private String field_B;

    final RenderSprite createSprite(SpriteData data, boolean preferIndexed) {
        int stackIn_9_2 = 0;
        String stackIn_22_2 = null;
        int var6_int = 0;
        int var7 = 0;
        int var9 = AceOfSkies.obfuscationControl ? 1 : 0;
        try {
          int[] var10 = new int[data.width * data.height];
          int[] var12 = var10;
          int[] var11 = var12;
          int[] var3 = var11;
          int var4 = 0;
          int var5 = 0;
          if (data.alpha != null) {
            for (var6_int = 0; var6_int < data.height; var6_int++) {
              for (var7 = 0; data.width > var7; var7++) {
                int incrementValue$0 = var5;
                var5++;
                var3[incrementValue$0] = TextFieldValidator.bitwiseOr(data.palette[CanvasListenerRegistration.bitwiseAnd(255, (int) data.indices[var4])], data.alpha[var4] << 24);
                var4++;
              }
            }
          } else {
            for (var6_int = 0; var6_int < data.height; var6_int++) {
              for (var7 = 0; data.width > var7; var7++) {
                int incrementValue$1 = var4;
                var4++;
                int var8 = data.palette[data.indices[incrementValue$1] & 255];
                int incrementValue$2 = var5;
                var5++;
                int[] stackIn_8_0 = var10;
                int stackIn_8_1 = incrementValue$2;
                if (var8 == 0) {
                  stackIn_9_2 = 0;
                } else {
                  stackIn_9_2 = TextFieldValidator.bitwiseOr(var8, -16777216);
                }
                stackIn_8_0[stackIn_8_1] = stackIn_9_2;
              }
            }
          }
          RenderSprite var6 = this.createSpriteFromArgbPixels(97, data.height, var12, 0, data.width, data.width);
          var6.setSpriteInsets(data.padLeft, data.padTop, data.padRight, data.padBottom);
          RenderSprite stackIn_18_0 = var6;
          return stackIn_18_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var3_ref = decompiledCaughtException;
          RuntimeException stackIn_21_0 = var3_ref;
          StringBuilder stackIn_21_1 = new StringBuilder().append("wl.HA(");
          if (data == null) {
            stackIn_22_2 = "null";
          } else {
            stackIn_22_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_21_0), ((StringBuilder) (Object) stackIn_21_1).append(stackIn_22_2).append(',').append(preferIndexed).append(')').toString());
        }
    }

    final void setDepthRange(int param0, int param1) {
        if (param0 != this.field_db ||
          this.field_Ob != param1) {
          this.field_db = param0;
          this.field_Ob = param1;
          this.rebuildOpenGlPerspectiveMatrix(3);
          this.applyOpenGlFogDistances(-107);
          if (this.field_N == 3) {
            this.applyOpenGlOrthographicDepthProjection(5888);
          } else if (2 == this.field_N) {
            this.uploadOpenGlPerspectiveMatrix((byte) 125);
          }
        }
    }

    final int[] readFramebufferPixels(int param0, int param1, byte param2, int param3, int param4) {
        int var8 = AceOfSkies.obfuscationControl ? 1 : 0;
        if (param2 != -78) {
          FramebufferBinding var9 = (FramebufferBinding) null;
          this.popOpenGlReadFramebuffer((FramebufferBinding) null, (byte) -74);
        }
        int[] var10 = new int[param3 * param1];
        int[] var6 = var10;
        for (int var7 = 0; param1 > var7; var7++) {
          jaggl.OpenGL.glReadPixelsi(param0, -param4 + (this.field_bb - var7), param3, 1, 32993, this.field_tb, var10, var7 * param3);
        }
        return var10;
    }

    private final void applyOpenGlMaterial(int param0, int param1, boolean param2) {
        this.bindOpenGlMaterial(true, param0, (byte) 125, param2);
        if (param1 != 4873) {
          this.setTextureEnvironmentArgb(80, -100);
        }
    }

    final void bindTextureOnActiveStage(FixedFunctionOpenGlTexture param0, int param1) {
        String stackIn_19_2 = null;
        int var4 = AceOfSkies.obfuscationControl ? 1 : 0;
        try {
          if (param1 != 1) {
            return;
          }
          FixedFunctionOpenGlTexture var3 = this.field_bc[this.field_Pb];
          if (param0 != var3) {
            if (param0 == null) {
              jaggl.OpenGL.glDisable(var3.field_f);
            } else {
              if (var3 == null) {
                jaggl.OpenGL.glEnable(param0.field_f);
              } else if (param0.field_f != var3.field_f) {
                jaggl.OpenGL.glDisable(var3.field_f);
                jaggl.OpenGL.glEnable(param0.field_f);
              }
              jaggl.OpenGL.glBindTexture(param0.field_f, param0.getTextureName(125));
            }
            this.field_bc[this.field_Pb] = param0;
          }
          this.field_O = this.field_O & -2;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var3_ref = decompiledCaughtException;
          RuntimeException stackIn_18_0 = var3_ref;
          StringBuilder stackIn_18_1 = new StringBuilder().append("wl.TA(");
          if (param0 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_18_0), ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(',').append(param1).append(')').toString());
        }
    }

    private final void checkOpenGlMaterialGuard(int param0) {
        if (param0 != 5149) {
          this.setTextureEnvironmentArgb(-102, -84);
        }
    }

    OpenGlRenderer(java.awt.Canvas param0, TextureProvider param1, int param2) {
        super(param1);
        int stackIn_12_1 = 0;
        String stackIn_64_2 = null;
        String stackIn_67_2 = null;
        boolean decompiledRegionSelector0 = false;
        Throwable decompiledCaughtException = null;
        Object var18 = null;
        Object var19 = null;
        Object var20 = null;
        this.field_R = new Hashtable();
        this.field_Ab = 128;
        this.field_q = new OpenGlDynamicVertexResources();
        OpenGlAffineTransform discarded$0 = new OpenGlAffineTransform();
        OpenGlAffineTransform discarded$1 = new OpenGlAffineTransform();
        this.field_S = false;
        this.field_jb = new IntrusiveDeque();
        this.field_Fc = new FramebufferBinding[4];
        this.field_Y = -1;
        this.field_rc = -1;
        this.field_fc = -1;
        this.field_ob = new FramebufferBinding[4];
        this.field_Jb = new FramebufferBinding[4];
        this.field_Ec = new SecondaryNodeDeque();
        this.field_s = new IntrusiveNodeHashTable(16);
        this.field_Gc = new IntrusiveDeque();
        this.field_nb = new IntrusiveDeque();
        this.field_Ac = new IntrusiveDeque();
        this.field_zb = new IntrusiveDeque();
        this.field_Gb = new IntrusiveDeque();
        this.field_dc = new IntrusiveDeque();
        this.field_f = new IntrusiveDeque();
        OpenGlAffineTransform discarded$2 = new OpenGlAffineTransform();
        this.field_h = new OpenGlAffineTransform();
        this.field_H = new OpenGlAffineTransform();
        this.field_Lb = 0;
        this.field_Bb = 8448;
        this.field_ic = 1.0f;
        this.field_w = 1.0f;
        this.field_db = 50;
        this.field_U = -1;
        this.field_D = 1.0f;
        this.field_d = 0;
        this.field_L = 0;
        this.field_p = true;
        this.field_wb = 1.0f;
        this.field_W = 8448;
        this.field_wc = 0;
        this.field_Ib = 0;
        this.field_sc = 1.0f;
        this.field_ub = 512;
        this.field_pb = new float[16];
        this.field_oc = 0;
        this.field_T = 0;
        this.field_e = 0;
        this.field_C = -1;
        this.field_F = -1;
        this.field_vc = false;
        this.field_jc = 0;
        this.field_Dc = -1;
        this.field_mc = 512;
        this.field_n = new float[4];
        this.field_Ob = 3584;
        this.field_Zb = 0.0f;
        this.field_Q = 0;
        VertexDataBuffer discarded$3 = new VertexDataBuffer(8192);
        try {
          this.field_Wb = param0;
          this.field_Hb = param2;
          if (!GzipInflater.loadClientNativeLibrary("jaclib", (byte) -16)) {
            throw new RuntimeException("");
          }
          if (!GzipInflater.loadClientNativeLibrary("jaggl", (byte) -16)) {
            throw new RuntimeException("");
          }
          try {
            this.field_kc = new jaggl.OpenGL();
            long dupTemp$4 = this.field_kc.init(param0, 8, 8, 8, 24, 0, this.field_Hb);
            this.field_Db = dupTemp$4;
            this.field_gc = dupTemp$4;
            if (0L == this.field_Db) {
              throw new RuntimeException("");
            }
            this.acquireOpenGlContextWithRetry(false);
            int var4_int = this.checkOpenGlCapabilities((byte) -94);
            if (var4_int != 0) {
              throw new RuntimeException("");
            }
            stackIn_12_1 = (!this.field_V) ? (5121) : (33639);
            this.field_tb = stackIn_12_1;
            if (this.field_sb.indexOf("radeon") != -1) {
              int var5_int = 0;
              boolean var6 = false;
              boolean var7 = false;
              String[] var8 = LegacyOpenGlCubeTextureProvider.splitStringOnCharacter((byte) 10, ' ', this.field_sb.replace('/', ' '));
              for (int var9 = 0; var8.length > var9; var9++) {
                String var13 = var8[var9];
                String var10 = var13;
                var10 = var13;
                var10 = var13;
                try {
                  boolean decompiledFrameRemainder0 = true;
                  if (var13.length() > 0) {
                    if (120 == var13.charAt(0) &&
                      var13.length() >= 3) {
                      CharSequence var21 = (CharSequence) ((Object) var13.substring(1, 3));
                      if (CancelCaptionAndSpriteAssets.isValidDecimalInteger(10, var21)) {
                        var7 = true;
                        var10 = var13.substring(1);
                      }
                    }
                    if (var10.equals("hd")) {
                      var6 = true;
                    } else {
                      if (var10.startsWith("hd")) {
                        var6 = true;
                        var10 = var10.substring(2);
                      }
                      if (var10.length() >= 4) {
                        CharSequence var22 = (CharSequence) ((Object) var10.substring(0, 4));
                        if (CancelCaptionAndSpriteAssets.isValidDecimalInteger(10, var22)) {
                          CharSequence var23 = (CharSequence) ((Object) var10.substring(0, 4));
                          var5_int = GuestPlayPromptState.parseDecimalInteger(var23, (byte) 38);
                          decompiledRegionSelector0 = true;
                          decompiledFrameRemainder0 = false;
                        }
                      }
                    }
                  }
                  if (decompiledFrameRemainder0) {
                    decompiledRegionSelector0 = false;
                  }
                } catch (java.lang.Exception decompiledCaughtParameter0) {
                  decompiledCaughtException = decompiledCaughtParameter0;
                  Exception var11 = (Exception) (Object) decompiledCaughtException;
                  decompiledRegionSelector0 = false;
                }
                if (!decompiledRegionSelector0) {
                  continue;
                }
                break;
              }
              if (!var6 ||
                var5_int < 4000) {
                this.field_J = false;
              }
              if (!var7 &&
                !var6) {
                if (var5_int >= 7000 &&
                  7999 >= var5_int) {
                  this.field_M = false;
                }
                if (var5_int >= 7000 &&
                  var5_int <= 9250) {
                  this.field_G = false;
                }
              }
              this.field_u = this.field_u & this.field_kc.isExtensionAvailable("GL_ARB_half_float_pixel");
              this.field_xb = this.field_M;
            }
            if (this.field_B.indexOf("intel") != -1) {
              this.field_A = false;
            }
            boolean stackIn_51_1 = !(this.field_B.equals("s3 graphics"));
            this.field_Eb = stackIn_51_1;
            if (this.field_M) {
              try {
                int[] var17 = new int[1];
                jaggl.OpenGL.glGenBuffersARB(1, var17, 0);
              } catch (java.lang.Throwable decompiledCaughtParameter1) {
                decompiledCaughtException = decompiledCaughtParameter1;
                Throwable var5 = decompiledCaughtException;
                throw new RuntimeException("");
              }
            }
            AccountServiceResult.retainRasterPalettes(false, 0, true);
            this.field_S = true;
            this.field_X = new OpenGlTextureCache(this, this.field_a);
            this.initializeOpenGlFallbackResources(-26394);
            this.field_cc = new OpenGlNormalMapGenerator(this);
            this.field_pc = new OpenGlFramebufferEffectManager(this);
            if (this.field_pc.hasEffectFramebuffer(1)) {
              this.field_yb = new FloatFramebufferEffect(this);
              if (!this.field_yb.supportsFloatFramebufferEffects(0)) {
                this.field_yb.releaseEffectResources((byte) -31);
                this.field_yb = null;
              }
            }
            this.field_vb = new OpenGlMaterialEffectManager(this);
            this.resetFixedFunctionTextureUnits((byte) -66);
            this.updateOpenGlCanvasDimensions(-11103);
            this.copyFrontBufferToBack();
            return;
          } catch (java.lang.Throwable decompiledCaughtParameter2) {
            decompiledCaughtException = decompiledCaughtParameter2;
            Throwable var4 = decompiledCaughtException;
            var4.printStackTrace();
            this.releaseRendererResources();
            throw new RuntimeException("");
          }
        } catch (java.lang.RuntimeException decompiledCaughtParameter3) {
          decompiledCaughtException = decompiledCaughtParameter3;
          RuntimeException var4_ref = (RuntimeException) (Object) decompiledCaughtException;
          RuntimeException stackIn_63_0 = var4_ref;
          StringBuilder stackIn_63_1 = new StringBuilder().append("wl.<init>(");
          if (param0 == null) {
            stackIn_64_2 = "null";
          } else {
            stackIn_64_2 = "{...}";
          }
          StringBuilder stackIn_66_1 = ((StringBuilder) (Object) stackIn_63_1).append(stackIn_64_2).append(',');
          if (param1 == null) {
            stackIn_67_2 = "null";
          } else {
            stackIn_67_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_63_0), ((StringBuilder) (Object) stackIn_66_1).append(stackIn_67_2).append(',').append(param2).append(')').toString());
        }
    }

    private final void acquireOpenGlContextWithRetry(boolean param0) {
        int var3 = AceOfSkies.obfuscationControl ? 1 : 0;
        if (param0) {
          this.applyOpenGlOrthographicDepthProjection(56);
        }
        int var2 = 0;
        while (!this.field_kc.attachToThread()) {
          int incrementValue$0 = var2;
          var2++;
          if (incrementValue$0 > 5) {
            throw new RuntimeException("");
          }
          IntrusiveNode.sleepMillis(1000L, false);
        }
    }

    private final void translateTextureMatrix(float param0, float param1, float param2, int param3) {
        jaggl.OpenGL.glMatrixMode(5890);
        if (this.field_Bc) {
          jaggl.OpenGL.glLoadIdentity();
        }
        jaggl.OpenGL.glTranslatef(param1, param2, param0);
        jaggl.OpenGL.glMatrixMode(param3);
        this.field_Bc = true;
    }

    final void getClip(int[] bounds) {
        try {
          bounds[3] = this.field_Q;
          bounds[0] = this.field_L;
          bounds[2] = this.field_d;
          bounds[1] = this.field_e;
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "wl.K(" + (bounds != null ? "{...}" : "null") + ')');
        }
    }

    final void drawLine(int x1, int y1, int x2, int y2, int argb, int blendMode) {
        this.prepareUntexturedOpenGlDrawing(1);
        this.setOpenGlBlendMode((byte) -122, blendMode);
        float var7 = (float)x2 - (float)x1;
        float var8 = (float)y2 - (float)y1;
        if (0.0f == var7 &&
          0.0f == var8) {
          var7 = 1.0f;
        } else {
          float var9 = (float)(1.0 / Math.sqrt((double)(var7 * var7 + var8 * var8)));
          var8 = var8 * var9;
          var7 = var7 * var9;
        }
        jaggl.OpenGL.glColor4ub((byte)(argb >> 16), (byte)(argb >> 8), (byte)argb, (byte)(argb >> 24));
        jaggl.OpenGL.glBegin(1);
        jaggl.OpenGL.glVertex2f(0.3499999940395355f + (float)x1, (float)y1 + 0.3499999940395355f);
        jaggl.OpenGL.glVertex2f(var7 + (float)x2 + 0.3499999940395355f, 0.3499999940395355f + (var8 + (float)y2));
        jaggl.OpenGL.glEnd();
    }

    final synchronized void queueTextureDeletion(int param0, int param1, int param2) {
        int var5 = 40 / ((69 - param2) / 47);
        IntegerPayloadNode var4 = new IntegerPayloadNode(param1);
        var4.key = (long)param0;
        this.field_Ac.addLast(80, var4);
    }

    final void setClip(int left, int top, int right, int bottom) {
        if (left < 0) {
          left = 0;
        }
        if (this.field_bb < bottom) {
          bottom = this.field_bb;
        }
        if (right > this.field_ec) {
          right = this.field_ec;
        }
        if (top < 0) {
          top = 0;
        }
        this.field_e = top;
        this.field_Q = bottom;
        this.field_d = right;
        this.field_L = left;
        jaggl.OpenGL.glEnable(3089);
        this.checkOpenGlMaterialGuard(5149);
        this.applyScissorRectangle(0);
    }

    final LegacyOpenGlCubeTexture getCurrentLegacyCubeTexture(boolean param0) {
        if (!param0) {
          this.setOpenGlTextureCombineMode(108, (byte) -128);
        }
        return this.field_cb == null ? null : this.field_cb.getLegacyCubeTexture((byte) 127);
    }

    final void prepareOpenGlEffectDrawing(byte param0) {
        if (this.field_O != 4) {
          this.setCanvasOrthographicProjection(-84);
          this.setOpenGlFogRequested(false, false);
          this.setOpenGlLightingRequested(false, (byte) -125);
          this.setOpenGlDepthTest(false, param0 ^ -117);
          this.setOpenGlDepthWriteRequested(false, (byte) -28);
          this.resetOpenGlMaterialSelection(-2, -100);
          this.setOpenGlBlendMode((byte) -103, 1);
          this.field_O = 4;
        }
        if (param0 != 10) {
          this.prepareOpenGlSpriteDrawing(9);
        }
    }

    private final void releaseOpenGlContext(int param0) {
        if (param0 != 8960) {
          this.applyOpenGlOrthographicDepthProjection(-118);
        }
        this.field_kc.detachFromThread();
    }

    final void drawHorizontalLine(int x, int y, int length, int argb, int blendMode) {
        this.prepareUntexturedOpenGlDrawing(1);
        this.setOpenGlBlendMode((byte) 35, blendMode);
        float var6 = 0.3499999940395355f + (float)x;
        jaggl.OpenGL.glColor4ub((byte)(argb >> 16), (byte)(argb >> 8), (byte)argb, (byte)(argb >> 24));
        float var7 = 0.3499999940395355f + (float)y;
        jaggl.OpenGL.glBegin(1);
        jaggl.OpenGL.glVertex2f(var6, var7);
        jaggl.OpenGL.glVertex2f(var6 + (float)length, var7);
        jaggl.OpenGL.glEnd();
    }

    final int getOpenGlTextureCombineOperation(boolean param0, int param1) {
        if (!param0) {
          this.applyOpenGlMaterial(-87, -43, true);
        }
        if (param1 == 1) {
          return 7681;
        }
        if (param1 == 0) {
          return 8448;
        }
        if (param1 == 2) {
          return 34165;
        }
        if (param1 == 3) {
          return 260;
        }
        if (param1 != 4) {
          throw new IllegalArgumentException();
        }
        return 34023;
    }

    final void setTextureCombineOperations(int param0, int param1, int param2) {
        if (this.field_Pb != 0) {
          jaggl.OpenGL.glTexEnvi(8960, 34161, param0);
          jaggl.OpenGL.glTexEnvi(8960, 34162, param2);
        } else {
          boolean var4 = false;
          if (this.field_Bb != param0) {
            jaggl.OpenGL.glTexEnvi(8960, 34161, param0);
            this.field_Bb = param0;
            var4 = true;
          }
          if (param2 != this.field_W) {
            jaggl.OpenGL.glTexEnvi(8960, 34162, param2);
            this.field_W = param2;
            var4 = true;
          }
          if (var4) {
            this.field_O = this.field_O & -30;
          }
        }
        if (param1 != -26625) {
          this.field_Xb = 59;
        }
    }

    private final void applyViewport(int param0) {
        if (param0 != 0) {
          this.field_kc = (jaggl.OpenGL) null;
        }
        jaggl.OpenGL.glViewport(this.field_wc, this.field_T, this.field_ec, this.field_bb);
    }

    final void selectGraphicsHeap(GraphicsMemoryHeap param0) {
        String stackIn_10_2 = null;
        try {
          this.field_mb = ((OpenGlRendererNativeHeap) (param0)).field_g;
          if (null == this.field_gb) {
            VertexDataBuffer var3 = new VertexDataBuffer(80);
            if (!this.field_V) {
              var3.writeLittleEndianFloat((byte) -90, -1.0f);
              var3.writeLittleEndianFloat((byte) -90, -1.0f);
              var3.writeLittleEndianFloat((byte) -90, 0.0f);
              var3.writeLittleEndianFloat((byte) -90, 0.0f);
              var3.writeLittleEndianFloat((byte) -90, 1.0f);
              var3.writeLittleEndianFloat((byte) -90, 1.0f);
              var3.writeLittleEndianFloat((byte) -90, -1.0f);
              var3.writeLittleEndianFloat((byte) -90, 0.0f);
              var3.writeLittleEndianFloat((byte) -90, 1.0f);
              var3.writeLittleEndianFloat((byte) -90, 1.0f);
              var3.writeLittleEndianFloat((byte) -90, 1.0f);
              var3.writeLittleEndianFloat((byte) -90, 1.0f);
              var3.writeLittleEndianFloat((byte) -90, 0.0f);
              var3.writeLittleEndianFloat((byte) -90, 1.0f);
              var3.writeLittleEndianFloat((byte) -90, 0.0f);
              var3.writeLittleEndianFloat((byte) -90, -1.0f);
              var3.writeLittleEndianFloat((byte) -90, 1.0f);
              var3.writeLittleEndianFloat((byte) -90, 0.0f);
              var3.writeLittleEndianFloat((byte) -90, 0.0f);
              var3.writeLittleEndianFloat((byte) -90, 0.0f);
            } else {
              var3.writeBigEndianFloat((byte) 125, -1.0f);
              var3.writeBigEndianFloat((byte) 127, -1.0f);
              var3.writeBigEndianFloat((byte) 115, 0.0f);
              var3.writeBigEndianFloat((byte) 108, 0.0f);
              var3.writeBigEndianFloat((byte) 82, 1.0f);
              var3.writeBigEndianFloat((byte) 64, 1.0f);
              var3.writeBigEndianFloat((byte) 102, -1.0f);
              var3.writeBigEndianFloat((byte) 90, 0.0f);
              var3.writeBigEndianFloat((byte) 116, 1.0f);
              var3.writeBigEndianFloat((byte) 82, 1.0f);
              var3.writeBigEndianFloat((byte) 87, 1.0f);
              var3.writeBigEndianFloat((byte) 102, 1.0f);
              var3.writeBigEndianFloat((byte) 75, 0.0f);
              var3.writeBigEndianFloat((byte) 81, 1.0f);
              var3.writeBigEndianFloat((byte) 113, 0.0f);
              var3.writeBigEndianFloat((byte) 60, -1.0f);
              var3.writeBigEndianFloat((byte) 72, 1.0f);
              var3.writeBigEndianFloat((byte) 104, 0.0f);
              var3.writeBigEndianFloat((byte) 95, 0.0f);
              var3.writeBigEndianFloat((byte) 60, 0.0f);
            }
            this.field_gb = this.createVertexArrayBuffer((byte) -49, 20, var3.payload, var3.position, false);
            OpenGlVertexAttributeDescription discarded$2 = new OpenGlVertexAttributeDescription(this.field_gb, 5126, 3, 0);
            OpenGlVertexAttributeDescription discarded$3 = new OpenGlVertexAttributeDescription(this.field_gb, 5126, 2, 12);
            this.field_q.allocateDynamicVertexBuffer((byte) 102, this);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var2 = decompiledCaughtException;
          RuntimeException stackIn_9_0 = var2;
          StringBuilder stackIn_9_1 = new StringBuilder().append("wl.NA(");
          if (param0 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(')').toString());
        }
    }

    final synchronized void queueAssemblyProgramDeletion(int param0, int param1) {
        int var3 = 19 / ((param0 + 68) / 56);
        IntrusiveNode var4 = new IntrusiveNode();
        var4.key = (long)param1;
        this.field_dc.addLast(110, var4);
    }

    private final void resetScissorBounds(int param0) {
        this.field_d = this.field_ec;
        if (param0 != 24643) {
          return;
        }
        this.field_Q = this.field_bb;
        this.field_L = 0;
        this.field_e = 0;
        jaggl.OpenGL.glDisable(3089);
        this.checkOpenGlMaterialGuard(5149);
    }

    private final void resetFixedFunctionTextureUnits(byte param0) {
        int var5 = AceOfSkies.obfuscationControl ? 1 : 0;
        this.resetOpenGlMaterialSelection(-2, -88);
        for (int var2 = this.field_Xb - 1; var2 >= 0; var2--) {
          this.selectOpenGlTextureUnit(false, var2);
          this.bindTextureOnActiveStage((FixedFunctionOpenGlTexture) null, 1);
          jaggl.OpenGL.glTexEnvi(8960, 8704, 34160);
        }
        this.setTextureCombineOperations(8448, param0 ^ 26689, 8448);
        this.setOpenGlColorCombineArgument(34168, 770, param0 + 34242, 2);
        this.resetOpenGlTextureMatrix(-127);
        this.field_Cb = 1;
        jaggl.OpenGL.glEnable(3042);
        jaggl.OpenGL.glBlendFunc(770, 771);
        this.field_z = 1;
        jaggl.OpenGL.glEnable(3008);
        jaggl.OpenGL.glAlphaFunc(516, 0.0f);
        this.field_k = true;
        jaggl.OpenGL.glColorMask(true, true, true, true);
        this.field_hc = true;
        this.setOpenGlFogRequested(false, true);
        this.setOpenGlLightingRequested(true, (byte) -125);
        this.setOpenGlDepthTest(true, param0 - 61);
        this.setOpenGlDepthWriteRequested(true, (byte) -28);
        if (param0 != -66) {
          return;
        }
        this.clearOpenGlAuxiliaryDrawMode(param0 + 189);
        this.field_kc.setSwapInterval(0);
        jaggl.OpenGL.glShadeModel(7425);
        jaggl.OpenGL.glClearDepth(1.0f);
        jaggl.OpenGL.glDepthFunc(515);
        jaggl.OpenGL.glPolygonMode(1028, 6914);
        jaggl.OpenGL.glEnable(2884);
        jaggl.OpenGL.glCullFace(1029);
        jaggl.OpenGL.glMatrixMode(5888);
        jaggl.OpenGL.glLoadIdentity();
        jaggl.OpenGL.glColorMaterial(1028, 5634);
        jaggl.OpenGL.glEnable(2903);
        float[] var6 = new float[]{0.0f, 0.0f, 0.0f, 1.0f};
        for (int var3 = 0; var3 < 8; var3++) {
          int var4 = var3 + 16384;
          jaggl.OpenGL.glLightfv(var4, 4608, var6, 0);
          jaggl.OpenGL.glLightf(var4, 4615, 0.0f);
          jaggl.OpenGL.glLightf(var4, 4616, 0.0f);
        }
        jaggl.OpenGL.glEnable(16384);
        jaggl.OpenGL.glEnable(16385);
        jaggl.OpenGL.glFogf(2914, 0.949999988079071f);
        jaggl.OpenGL.glFogi(2917, 9729);
        jaggl.OpenGL.glHint(3156, 4353);
        this.field_F = -1;
        this.resetScissorBounds(24643);
    }

    private final void bindOpenGlMaterial(boolean param0, int param1, byte param2, boolean param3) {
        boolean stackIn_9_1 = false;
        int var13 = AceOfSkies.obfuscationControl ? 1 : 0;
        if (param2 <= 124) {
          field_Ub = (float[]) null;
        }
        boolean decompiledFrameRemainder0 = true;
        if (param1 == this.field_kb) {
          boolean stackIn_6_0 = !(this.field_qc);
          stackIn_9_1 = !(this.field_vc);
          decompiledFrameRemainder0 = ((stackIn_6_0 != stackIn_9_1));
        }
        if (decompiledFrameRemainder0) {
          Object var5 = null;
          int var6 = 0;
          int var7 = 0;
          int var8 = 0;
          int stackIn_14_0 = (this.field_qc) ? 3 : 0;
          int var9 = stackIn_14_0;
          if (param1 >= 0) {
            var5 = this.field_X.getOrCreateOpenGlTexture(param1, (byte) 14);
            TextureMaterialDefinition var10 = this.field_a.getTextureMetadata(false, param1);
            if (0 == var10.field_n &&
              0 == var10.field_j) {
              this.resetOpenGlTextureMatrix(67);
            } else {
              int stackIn_22_0 = (!var10.field_o) ? 128 : 64;
              int var11 = stackIn_22_0;
              int var12 = 50 * var11;
              this.translateTextureMatrix(0.0f, (float)(this.field_hb % var12 * var10.field_n) / (float)var12, (float)(var10.field_j * (this.field_hb % var12)) / (float)var12, 5888);
            }
            var6 = var10.field_e;
            if (!this.field_qc) {
              var8 = var10.field_h;
              var7 = var10.field_s;
              var9 = var10.field_c;
            }
          } else {
            this.resetOpenGlTextureMatrix(116);
          }
          this.field_vb.selectMaterialEffect(var9, param3, 2147483647, var8, param0, var7);
          if (!this.field_vb.bindActiveTextureEffect(var6, -1896, (FixedFunctionOpenGlTexture) (var5))) {
            this.bindTextureOnActiveStage((FixedFunctionOpenGlTexture) (var5), 1);
            this.setOpenGlTextureCombineMode(var6, (byte) -39);
          }
          this.field_vc = this.field_qc;
          this.field_kb = param1;
        }
        this.field_O = this.field_O & -8;
    }

    private final void applyFixedFunctionLighting(byte param0) {
        if (param0 != -67) {
          this.prepareOpenGlEffectDrawing((byte) -71);
        }
        if (this.field_ac &&
          !this.field_xc) {
          jaggl.OpenGL.glEnable(2896);
        } else {
          jaggl.OpenGL.glDisable(2896);
        }
    }

    final void setOpenGlBlendMode(byte param0, int param1) {
        boolean var3;
        boolean var4;
        int var5;
        int var6 = AceOfSkies.obfuscationControl ? 1 : 0;
        if (this.field_Cb != param1) {
          if (param1 == 1) {
            var5 = 1;
            var4 = true;
            var3 = true;
          } else if (2 == param1) {
            var3 = true;
            var4 = false;
            var5 = 2;
          } else if (param1 == 128) {
            var4 = true;
            var3 = true;
            var5 = 3;
          } else {
            var3 = true;
            var4 = false;
            var5 = 0;
          }
          boolean stackIn_10_0 = var3;
          boolean stackIn_11_1 = !(this.field_hc);
          if (stackIn_10_0 == stackIn_11_1) {
            jaggl.OpenGL.glColorMask((var3), (var3), (var3), true);
            boolean stackIn_15_1 = ((var3));
            this.field_hc = stackIn_15_1;
          }
          boolean stackIn_18_0 = this.field_k;
          int stackIn_19_1 = ((var4)) ? 0 : 1;
          if ((stackIn_18_0 ? 1 : 0) == stackIn_19_1) {
            if (var4) {
              jaggl.OpenGL.glEnable(3008);
            } else {
              jaggl.OpenGL.glDisable(3008);
            }
            boolean stackIn_27_1 = ((var4));
            this.field_k = stackIn_27_1;
          }
          if (this.field_z != var5) {
            if (var5 == 1) {
              jaggl.OpenGL.glEnable(3042);
              jaggl.OpenGL.glBlendFunc(770, 771);
            } else if (2 == var5) {
              jaggl.OpenGL.glEnable(3042);
              jaggl.OpenGL.glBlendFunc(1, 1);
            } else if (var5 != 3) {
              jaggl.OpenGL.glDisable(3042);
            } else {
              jaggl.OpenGL.glEnable(3042);
              jaggl.OpenGL.glBlendFunc(774, 1);
            }
            this.field_z = var5;
          }
          this.field_Cb = param1;
          this.field_O = this.field_O & -29;
        }
        int var3Lifetime1 = 78 / ((param0 + 41) / 36);
    }

    final void intersectClip(int left, int top, int right, int bottom) {
        if (this.field_d > right) {
          this.field_d = right;
        }
        if (this.field_Q > bottom) {
          this.field_Q = bottom;
        }
        if (top > this.field_e) {
          this.field_e = top;
        }
        if (left > this.field_L) {
          this.field_L = left;
        }
        jaggl.OpenGL.glEnable(3089);
        this.checkOpenGlMaterialGuard(5149);
        this.applyScissorRectangle(0);
    }

    final synchronized void queueShaderObjectDeletion(long param0, int param1) {
        if (param1 != 3) {
          return;
        }
        IntrusiveNode var4 = new IntrusiveNode();
        var4.key = param0;
        this.field_f.addLast(param1 + 98, var4);
    }

    private final void applyScissorRectangle(int param0) {
        if (param0 != 0) {
          return;
        }
        if (this.field_d >= this.field_L &&
          this.field_e <= this.field_Q) {
          jaggl.OpenGL.glScissor(this.field_wc + this.field_L, -this.field_Q + this.field_bb + this.field_T, -this.field_L + this.field_d, this.field_Q - this.field_e);
        } else {
          jaggl.OpenGL.glScissor(0, 0, 0, 0);
        }
    }

    private final void applyFogEnabled(int param0) {
        if (this.field_tc &&
          this.field_C >= 0) {
          jaggl.OpenGL.glEnable(2912);
        } else {
          jaggl.OpenGL.glDisable(2912);
        }
        if (param0 != -1) {
          this.setTextureCombineOperations(-19, -108, -19);
        }
    }

    final void prepareOpenGlSpriteDrawing(int param0) {
        if (this.field_O != 2) {
          this.setCanvasOrthographicProjection(-109);
          this.setOpenGlFogRequested(false, false);
          this.setOpenGlLightingRequested(false, (byte) -125);
          this.setOpenGlDepthTest(false, -128);
          this.setOpenGlDepthWriteRequested(false, (byte) -28);
          this.resetOpenGlMaterialSelection(-2, 115);
          this.field_O = 2;
        }
        if (param0 != 1025208104) {
          this.resetFixedFunctionTextureUnits((byte) 124);
        }
    }

    final void popOpenGlFramebuffer(byte param0, FramebufferBinding param1) {
        String stackIn_16_2 = null;
        int var4 = AceOfSkies.obfuscationControl ? 1 : 0;
        try {
          boolean decompiledFrameRemainder0 = true;
          if (!this.field_i) {
            if (this.field_rc >= 0 &&
              this.field_Jb[this.field_rc] == param1) {
              int fieldTemp$18 = this.field_rc;
              this.field_rc = this.field_rc - 1;
              this.field_Jb[fieldTemp$18] = null;
              param1.unbindFramebuffer(10383);
              if (this.field_rc < 0) {
                this.field_Rb = null;
                this.field_qb = null;
              } else {
                FramebufferBinding dupTemp$19 = this.field_Jb[this.field_rc];
                this.field_qb = dupTemp$19;
                this.field_Rb = dupTemp$19;
                this.field_Rb.bindFramebuffer(param0 ^ 18952);
              }
              decompiledFrameRemainder0 = false;
            }
            else {
              throw new RuntimeException();
            }
          }
          if (decompiledFrameRemainder0) {
            this.popOpenGlDrawFramebuffer((byte) -94, param1);
            this.popOpenGlReadFramebuffer(param1, (byte) 49);
          }
          if (param0 != -113) {
            this.field_v = true;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var3 = decompiledCaughtException;
          RuntimeException stackIn_15_0 = var3;
          StringBuilder stackIn_15_1 = new StringBuilder().append("wl.HB(").append(param0).append(',');
          if (param1 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(')').toString());
        }
    }

    private final void pushOpenGlReadFramebuffer(int param0, FramebufferBinding param1) {
        try {
          if (~this.field_Y <= param0) {
            throw new RuntimeException();
          }
          if (this.field_Y >= 0) {
            this.field_ob[this.field_Y].unbindDrawFramebuffer((byte) -40);
          }
          int fieldTemp$0 = this.field_Y + 1;
          this.field_Y = this.field_Y + 1;
          this.field_ob[fieldTemp$0] = param1;
          this.field_qb = param1;
          this.field_qb.bindDrawFramebuffer(-1122);
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "wl.KC(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final void setOpenGlTextureCombineMode(int param0, byte param1) {
        int var4 = AceOfSkies.obfuscationControl ? 1 : 0;
        if (1 == param0) {
          this.setTextureCombineOperations(7681, -26625, 7681);
        } else if (param0 == 0) {
          this.setTextureCombineOperations(8448, -26625, 8448);
        } else if (param0 == 2) {
          this.setTextureCombineOperations(34165, -26625, 7681);
        } else if (param0 == 3) {
          this.setTextureCombineOperations(260, -26625, 8448);
        } else if (4 == param0) {
          this.setTextureCombineOperations(34023, param1 ^ 26662, 34023);
        }
        if (param1 != -39) {
          this.applyOpenGlMaterial(-44, -126, true);
        }
    }

    public static void clearStaticReferences(int param0) {
        if (param0 != 32598) {
          OpenGlRenderer.clearStaticReferences(40);
        }
        field_m = null;
        field_Ub = null;
        field_r = null;
        field_zc = null;
        field_Kb = null;
    }

    final void bindVertexArrayBuffer(byte param0, OpenGlVertexSource param1) {
        String stackIn_11_2 = null;
        try {
          if (param0 != -120) {
            this.field_ob = (FramebufferBinding[]) null;
          }
          if (this.field_Qb != param1) {
            if (this.field_M) {
              jaggl.OpenGL.glBindBufferARB(34962, param1.getBufferObjectId(param0 + 6650));
            }
            this.field_Qb = param1;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var3 = decompiledCaughtException;
          RuntimeException stackIn_10_0 = var3;
          StringBuilder stackIn_10_1 = new StringBuilder().append("wl.MC(").append(param0).append(',');
          if (param1 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(')').toString());
        }
    }

    final void setOpenGlLightingSuppressed(byte param0, boolean param1) {
        if ((!param1 ? 1 : 0) != (!this.field_xc ? 1 : 0)) {
          this.field_xc = param1 ? true : false;
          this.applyFixedFunctionLighting((byte) -67);
        }
        if (param0 != -126) {
          OpenGlVertexSource var4 = (OpenGlVertexSource) null;
          this.bindVertexArrayBuffer((byte) -46, (OpenGlVertexSource) null);
        }
    }

    private final int getTrackedVideoMemoryBytes(int param0) {
        if (param0 != 8705) {
          this.field_ob = (FramebufferBinding[]) null;
        }
        return this.field_ib - (-this.field_lb - this.field_yc);
    }

    final void pushOpenGlFramebuffer(FramebufferBinding param0, int param1) {
        String stackIn_14_2 = null;
        try {
          if (this.field_i) {
            this.pushOpenGlDrawFramebuffer(param0, param1 ^ 32993);
            this.pushOpenGlReadFramebuffer(-4, param0);
          } else {
            if (this.field_rc >= 3) {
              throw new RuntimeException();
            }
            if (this.field_rc >= 0) {
              this.field_Jb[this.field_rc].unbindFramebuffer(param1 ^ 43026);
            }
            int fieldTemp$1 = this.field_rc + 1;
            this.field_rc = this.field_rc + 1;
            this.field_Jb[fieldTemp$1] = param0;
            this.field_qb = param0;
            this.field_Rb = param0;
            this.field_Rb.bindFramebuffer(param1 - 51990);
          }
          if (param1 != 32925) {
            this.field_D = -1.2460601329803467f;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var3 = decompiledCaughtException;
          RuntimeException stackIn_13_0 = var3;
          StringBuilder stackIn_13_1 = new StringBuilder().append("wl.PC(");
          if (param0 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',').append(param1).append(')').toString());
        }
    }

    private final void setOpenGlDepthTest(boolean param0, int param1) {
        if (this.field_P != param0) {
          if (param0) {
            jaggl.OpenGL.glEnable(2929);
          } else {
            jaggl.OpenGL.glDisable(2929);
          }
          this.field_P = param0 ? true : false;
          this.field_O = this.field_O & -32;
        }
        if (param1 > -126) {
          this.field_dc = (IntrusiveDeque) null;
        }
    }

    final int getFarClipDistance() {
        return this.field_Ob;
    }

    final void setProjectionParameters(int param0, int param1, int param2, int param3) {
        this.field_jc = param1;
        this.field_ub = param2;
        this.field_mc = param3;
        this.field_Ib = param0;
        this.rebuildOpenGlPerspectiveMatrix(3);
        this.checkOpenGlMaterialGuard(5149);
        if (this.field_N == 3) {
          this.applyOpenGlOrthographicDepthProjection(5888);
        } else if (this.field_N == 2) {
          this.uploadOpenGlPerspectiveMatrix((byte) 90);
        }
    }

    final synchronized void advanceRendererTime(int param0) {
        int var4 = AceOfSkies.obfuscationControl ? 1 : 0;
        param0 = param0 & 2147483647;
        int var2 = 0;
        while (!this.field_nb.isEmpty(true)) {
          IntegerPayloadNode var5 = (IntegerPayloadNode) (this.field_nb.removeFirst(123));
          int incrementValue$3 = var2;
          var2++;
          OpenGlRendererShaderProgram.field_b[incrementValue$3] = (int)var5.key;
          this.field_ib = this.field_ib - var5.field_f;
          if (1000 != var2) {
            continue;
          }
          jaggl.OpenGL.glDeleteBuffersARB(var2, OpenGlRendererShaderProgram.field_b, 0);
          var2 = 0;
        }
        if (var2 > 0) {
          jaggl.OpenGL.glDeleteBuffersARB(var2, OpenGlRendererShaderProgram.field_b, 0);
          var2 = 0;
        }
        while (!this.field_Ac.isEmpty(true)) {
          IntegerPayloadNode var6 = (IntegerPayloadNode) (this.field_Ac.removeFirst(121));
          int incrementValue$2 = var2;
          var2++;
          OpenGlRendererShaderProgram.field_b[incrementValue$2] = (int)var6.key;
          this.field_lb = this.field_lb - var6.field_f;
          if (var2 != 1000) {
            continue;
          }
          jaggl.OpenGL.glDeleteTextures(var2, OpenGlRendererShaderProgram.field_b, 0);
          var2 = 0;
        }
        if (0 < var2) {
          jaggl.OpenGL.glDeleteTextures(var2, OpenGlRendererShaderProgram.field_b, 0);
          var2 = 0;
        }
        while (!this.field_zb.isEmpty(true)) {
          IntegerPayloadNode var7 = (IntegerPayloadNode) (this.field_zb.removeFirst(124));
          int incrementValue$1 = var2;
          var2++;
          OpenGlRendererShaderProgram.field_b[incrementValue$1] = var7.field_f;
          if (1000 != var2) {
            continue;
          }
          jaggl.OpenGL.glDeleteFramebuffersEXT(var2, OpenGlRendererShaderProgram.field_b, 0);
          var2 = 0;
        }
        if (var2 > 0) {
          jaggl.OpenGL.glDeleteFramebuffersEXT(var2, OpenGlRendererShaderProgram.field_b, 0);
          var2 = 0;
        }
        while (!this.field_Gb.isEmpty(true)) {
          IntegerPayloadNode var8 = (IntegerPayloadNode) (this.field_Gb.removeFirst(127));
          int incrementValue$0 = var2;
          var2++;
          OpenGlRendererShaderProgram.field_b[incrementValue$0] = (int)var8.key;
          this.field_yc = this.field_yc - var8.field_f;
          if (var2 != 1000) {
            continue;
          }
          jaggl.OpenGL.glDeleteRenderbuffersEXT(var2, OpenGlRendererShaderProgram.field_b, 0);
          var2 = 0;
        }
        if (var2 > 0) {
          jaggl.OpenGL.glDeleteRenderbuffersEXT(var2, OpenGlRendererShaderProgram.field_b, 0);
          var2 = 0;
        }
        while (!this.field_Gc.isEmpty(true)) {
          IntegerPayloadNode var9 = (IntegerPayloadNode) (this.field_Gc.removeFirst(121));
          jaggl.OpenGL.glDeleteLists((int)var9.key, var9.field_f);
        }
        while (!this.field_dc.isEmpty(true)) {
          IntrusiveNode var10 = this.field_dc.removeFirst(121);
          jaggl.OpenGL.glDeleteProgramARB((int)var10.key);
        }
        while (!this.field_f.isEmpty(true)) {
          IntrusiveNode var11 = this.field_f.removeFirst(127);
          jaggl.OpenGL.glDeleteObjectARB(var11.key);
        }
        while (!this.field_Gc.isEmpty(true)) {
          IntegerPayloadNode var12 = (IntegerPayloadNode) (this.field_Gc.removeFirst(124));
          jaggl.OpenGL.glDeleteLists((int)var12.key, var12.field_f);
        }
        this.field_X.ageTextureCache(64);
        if (this.getTrackedVideoMemoryBytes(8705) > 100663296 &&
          60000L + this.field_l < MonotonicClientClock.correctedCurrentTimeMillis(-57)) {
          System.gc();
          this.field_l = MonotonicClientClock.correctedCurrentTimeMillis(-109);
        }
        this.field_hb = param0;
    }

    final void setTextureEnvironmentArgb(int param0, int param1) {
        MenuTransitionAndNameHash.field_a[0] = (float)CanvasListenerRegistration.bitwiseAnd(16711680, param1) / 16711680.0f;
        MenuTransitionAndNameHash.field_a[1] = (float)CanvasListenerRegistration.bitwiseAnd(65280, param1) / 65280.0f;
        MenuTransitionAndNameHash.field_a[param0] = (float)CanvasListenerRegistration.bitwiseAnd(255, param1) / 255.0f;
        MenuTransitionAndNameHash.field_a[3] = (float)(param1 >>> 24) / 255.0f;
        jaggl.OpenGL.glTexEnvfv(8960, 8705, MenuTransitionAndNameHash.field_a, 0);
    }

    private final void restoreProjectionDepthCoefficients(int param0) {
        if (param0 <= 44) {
          this.field_E = 48;
        }
        this.field_pb[14] = this.field_ab;
        this.field_pb[10] = this.field_fb;
    }

    private final void prepareUntexturedOpenGlDrawing(int param0) {
        if (this.field_O != param0) {
          this.setCanvasOrthographicProjection(-114);
          this.setOpenGlFogRequested(false, false);
          this.setOpenGlLightingRequested(false, (byte) -125);
          this.setOpenGlDepthTest(false, -128);
          this.setOpenGlDepthWriteRequested(false, (byte) -28);
          this.bindTextureOnActiveStage((FixedFunctionOpenGlTexture) null, param0 ^ 0);
          this.resetOpenGlMaterialSelection(-2, 103);
          this.setOpenGlTextureCombineMode(1, (byte) -39);
          this.field_O = 1;
        }
    }

    private final void popOpenGlReadFramebuffer(FramebufferBinding param0, byte param1) {
        String stackIn_13_2 = null;
        try {
          if (this.field_Y >= 0 &&
            param0 == this.field_ob[this.field_Y]) {
            int fieldTemp$1 = this.field_Y;
            this.field_Y = this.field_Y - 1;
            this.field_ob[fieldTemp$1] = null;
            param0.unbindDrawFramebuffer((byte) -128);
            if (param1 <= 7) {
              this.field_ac = true;
            }
            if (this.field_Y >= 0) {
              this.field_qb = this.field_ob[this.field_Y];
              this.field_qb.bindDrawFramebuffer(-1122);
            } else {
              this.field_qb = null;
            }
            return;
          }
          throw new RuntimeException();
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var3 = decompiledCaughtException;
          RuntimeException stackIn_12_0 = var3;
          StringBuilder stackIn_12_1 = new StringBuilder().append("wl.LB(");
          if (param0 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',').append(param1).append(')').toString());
        }
    }

    private final void setOpenGlDepthWriteRequested(boolean param0, byte param1) {
        if (param1 != -28) {
          this.field_D = -1.1227154731750488f;
        }
        if ((!param0 ? 1 : 0) == (this.field_uc ? 1 : 0)) {
          this.field_uc = param0 ? true : false;
          this.applyOpenGlDepthWriteMask(param1 ^ 102);
          this.field_O = this.field_O & -32;
        }
    }

    final void releaseRendererResources() {
        int var4 = AceOfSkies.obfuscationControl ? 1 : 0;
        IntrusiveNode var1 = this.field_jb.first(268435455);
        while (var1 != null) {
          ((OpenGlRendererNativeHeap) (var1)).closeOpenGlRendererHeap(-125);
          var1 = this.field_jb.next((byte) 103);
        }
        if (this.field_pc != null) {
          this.field_pc.releaseFramebufferEffectResources(1);
        }
        if (this.field_kc != null) {
          this.releaseOpenGlContext(8960);
          Enumeration var1_ref = this.field_R.keys();
          while (var1_ref.hasMoreElements()) {
            java.awt.Canvas var2 = (java.awt.Canvas) (var1_ref.nextElement());
            Long var3 = (Long) (this.field_R.get(var2));
            this.field_kc.releaseSurface(var2, var3.longValue());
          }
          this.field_kc.release();
          this.field_kc = null;
        }
        if (this.field_S) {
          RendererBitmapFont.releaseRasterPaletteReferences(120, true, false);
          this.field_S = false;
        }
    }

    final synchronized void queueFramebufferDeletion(byte param0, int param1) {
        if (param0 != -85) {
          this.applyOpenGlDepthWriteMask(8);
        }
        IntegerPayloadNode var3 = new IntegerPayloadNode(param1);
        this.field_zb.addLast(118, var3);
    }

    final void drawRectOutline(int x, int y, int width, int height, int argb, int blendMode) {
        float var7 = 0.3499999940395355f + (float)x;
        float var8 = (float)y + 0.3499999940395355f;
        float var9 = -1.0f + (var7 + (float)width);
        float var10 = -1.0f + (var8 + (float)height);
        this.prepareUntexturedOpenGlDrawing(1);
        this.setOpenGlBlendMode((byte) -124, blendMode);
        jaggl.OpenGL.glColor4ub((byte)(argb >> 16), (byte)(argb >> 8), (byte)argb, (byte)(argb >> 24));
        if (this.field_I) {
          jaggl.OpenGL.glDisable(32925);
        }
        jaggl.OpenGL.glBegin(2);
        jaggl.OpenGL.glVertex2f(var7, var8);
        jaggl.OpenGL.glVertex2f(var7, var10);
        jaggl.OpenGL.glVertex2f(var9, var10);
        jaggl.OpenGL.glVertex2f(var9, var8);
        jaggl.OpenGL.glEnd();
        if (this.field_I) {
          jaggl.OpenGL.glEnable(32925);
        }
    }

    private final void uploadOpenGlPerspectiveMatrix(byte param0) {
        jaggl.OpenGL.glMatrixMode(5889);
        jaggl.OpenGL.glLoadMatrixf(this.field_pb, 0);
        jaggl.OpenGL.glMatrixMode(5888);
        if (param0 <= 30) {
          this.bindOpenGlMaterial(false, -1, (byte) 62, true);
        }
    }

    private final void popOpenGlDrawFramebuffer(byte param0, FramebufferBinding param1) {
        String stackIn_13_2 = null;
        try {
          if (this.field_fc >= 0 &&
            this.field_Fc[this.field_fc] == param1) {
            int fieldTemp$1 = this.field_fc;
            this.field_fc = this.field_fc - 1;
            this.field_Fc[fieldTemp$1] = null;
            param1.unbindReadFramebuffer((byte) 97);
            if (param0 != -94) {
              return;
            }
            if (0 <= this.field_fc) {
              this.field_Rb = this.field_Fc[this.field_fc];
              this.field_Rb.bindReadFramebuffer((byte) 109);
            } else {
              this.field_Rb = null;
            }
            return;
          }
          throw new RuntimeException();
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var3 = decompiledCaughtException;
          RuntimeException stackIn_12_0 = var3;
          StringBuilder stackIn_12_1 = new StringBuilder().append("wl.BD(").append(param0).append(',');
          if (param1 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(')').toString());
        }
    }

    private final void applyOpenGlDepthWriteMask(int param0) {
        int var2 = 70 % ((param0 + 17) / 58);
        boolean stackIn_4_0 = (this.field_uc) && (this.field_p);
        jaggl.OpenGL.glDepthMask(stackIn_4_0);
    }

    final int getOpenGlPixelFormatComponentCount(int param0, int param1) {
        if (param1 == 6406) {
          return 1;
        }
        if (param1 == 6409) {
          return 1;
        }
        if (param1 != 6410 &&
          param1 != 34846 &&
          34844 != param1) {
          if (param1 == 6407) {
            return 3;
          }
          if (6408 != param1 &&
            param1 != 34847) {
            if (param1 == 34843) {
              return 6;
            }
            if (param1 == 34842) {
              return 8;
            }
            if (6402 == param1) {
              return 3;
            }
            if (param1 == 6401) {
              return 1;
            }
            if (param0 != -32334) {
              this.field_Vb = (LegacyOpenGlTexture2D) null;
            }
            throw new IllegalArgumentException("");
          }
          return 4;
        }
        return 2;
    }

    final void fillRect(int x, int y, int width, int height, int argb, int blendMode) {
        float var7 = (float)x + 0.3499999940395355f;
        float var8 = (float)y + 0.3499999940395355f;
        float var9 = var7 + (float)width;
        this.prepareUntexturedOpenGlDrawing(1);
        float var10 = var8 + (float)height;
        this.setOpenGlBlendMode((byte) -118, blendMode);
        jaggl.OpenGL.glColor4ub((byte)(argb >> 16), (byte)(argb >> 8), (byte)argb, (byte)(argb >> 24));
        if (this.field_I) {
          jaggl.OpenGL.glDisable(32925);
        }
        jaggl.OpenGL.glBegin(7);
        jaggl.OpenGL.glVertex2f(var7, var8);
        jaggl.OpenGL.glVertex2f(var7, var10);
        jaggl.OpenGL.glVertex2f(var9, var10);
        jaggl.OpenGL.glVertex2f(var9, var8);
        jaggl.OpenGL.glEnd();
        if (this.field_I) {
          jaggl.OpenGL.glEnable(32925);
        }
    }

    private final void rebuildOpenGlPerspectiveMatrix(int param0) {
        float[] var8 = this.field_pb;
        float[] var2 = var8;
        float var3 = (float)(this.field_db * -this.field_Ib) / (float)this.field_ub;
        float var4 = (float)((-this.field_Ib + this.field_ec) * this.field_db) / (float)this.field_ub;
        float var5 = (float)(this.field_db * this.field_jc) / (float)this.field_mc;
        float var6 = (float)(this.field_db * (-this.field_bb + this.field_jc)) / (float)this.field_mc;
        if (param0 != 3) {
          this.field_Eb = true;
        }
        if (var4 != var3 &&
          var5 != var6) {
          float var7 = 2.0f * (float)this.field_db;
          var8[5] = var7 / (-var6 + var5);
          var8[7] = 0.0f;
          var8[2] = 0.0f;
          var8[12] = 0.0f;
          var8[1] = 0.0f;
          var8[13] = 0.0f;
          var8[4] = 0.0f;
          var8[8] = (var3 + var4) / (var4 - var3);
          var8[15] = 0.0f;
          var8[9] = (var5 + var6) / (-var6 + var5);
          var8[0] = var7 / (var4 - var3);
          var8[3] = 0.0f;
          this.field_fb = (float)(-(this.field_Ob + this.field_db)) / (float)(-this.field_db + this.field_Ob);
          var8[10] = (float)(-(this.field_Ob + this.field_db)) / (float)(-this.field_db + this.field_Ob);
          this.field_ab = -((float)this.field_Ob * var7) / (float)(-this.field_db + this.field_Ob);
          var8[14] = -((float)this.field_Ob * var7) / (float)(-this.field_db + this.field_Ob);
          var8[11] = -1.0f;
          var8[6] = 0.0f;
        } else {
          var8[4] = 0.0f;
          var8[15] = 1.0f;
          var8[7] = 0.0f;
          var8[10] = 1.0f;
          var8[6] = 0.0f;
          var8[8] = 0.0f;
          var8[13] = 0.0f;
          var8[9] = 0.0f;
          var8[5] = 1.0f;
          var8[12] = 0.0f;
          var8[3] = 0.0f;
          var8[11] = 0.0f;
          var8[1] = 0.0f;
          var8[0] = 1.0f;
          var8[2] = 0.0f;
          var8[14] = 0.0f;
        }
        this.restoreProjectionDepthCoefficients(121);
    }

    final OpenGlVertexSource createVertexArrayBuffer(byte param0, int param1, byte[] param2, int param3, boolean param4) {
        String stackIn_14_2 = null;
        try {
          if (this.field_M && (!param4 ||
            this.field_xb)) {
            OpenGlVertexArrayBuffer stackIn_5_0 = new OpenGlVertexArrayBuffer(this, param1, param2, param3, param4);
            return (OpenGlVertexSource) ((Object) stackIn_5_0);
          }
          if (param0 == -49) {
            OpenGlClientVertexSource stackIn_10_0 = new OpenGlClientVertexSource(this, param1, param2, param3);
            return (OpenGlVertexSource) ((Object) stackIn_10_0);
          }
          OpenGlVertexSource stackIn_8_0 = (OpenGlVertexSource) null;
          return stackIn_8_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var6 = decompiledCaughtException;
          RuntimeException stackIn_13_0 = var6;
          StringBuilder stackIn_13_1 = new StringBuilder().append("wl.CA(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    final RenderSprite createArgbSprite(int[] pixels, int offset, int stride, int width, int height, boolean param5) {
        String stackIn_5_2 = null;
        try {
          OpenGlRenderSprite stackIn_1_0 = new OpenGlRenderSprite(this, width, height, pixels, offset, stride);
          return (RenderSprite) ((Object) stackIn_1_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var7 = decompiledCaughtException;
          RuntimeException stackIn_4_0 = var7;
          StringBuilder stackIn_4_1 = new StringBuilder().append("wl.O(");
          if (pixels == null) {
            stackIn_5_2 = "null";
          } else {
            stackIn_5_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_4_0), ((StringBuilder) (Object) stackIn_4_1).append(stackIn_5_2).append(',').append(offset).append(',').append(stride).append(',').append(width).append(',').append(height).append(',').append(param5).append(')').toString());
        }
    }

    private final void applyOpenGlOrthographicDepthProjection(int param0) {
        float var2 = (float)(-this.field_Ib) * this.field_sc / (float)this.field_ub;
        float var3 = (float)(-this.field_jc) * this.field_sc / (float)this.field_mc;
        float var4 = this.field_sc * (float)(this.field_ec - this.field_Ib) / (float)this.field_ub;
        float var5 = (float)(this.field_bb - this.field_jc) * this.field_sc / (float)this.field_mc;
        jaggl.OpenGL.glMatrixMode(5889);
        jaggl.OpenGL.glLoadIdentity();
        if (var4 != var2 &&
          var5 != var3) {
          jaggl.OpenGL.glOrtho((double)var2, (double)var4, (double)(-var5), (double)(-var3), (double)this.field_db, (double)this.field_Ob);
        }
        jaggl.OpenGL.glMatrixMode(param0);
    }

    final boolean supportsOpenGlEffectSlotThree(byte param0) {
        if (param0 != 16) {
          return false;
        }
        return this.field_vb.isIndexedEffectSupported((byte) -118, 3);
    }

    private final void resetOpenGlTextureMatrix(int param0) {
        if (this.field_Bc) {
          jaggl.OpenGL.glMatrixMode(5890);
          jaggl.OpenGL.glLoadIdentity();
          jaggl.OpenGL.glMatrixMode(5888);
          this.field_Bc = false;
        }
        int var2 = -124 % ((param0 - 6) / 58);
    }

    final void setOpenGlFogDistanceInputs(float param0, float param1, int param2) {
        this.field_D = param0;
        if (param2 < 8) {
          return;
        }
        this.field_Zb = param1;
        this.applyOpenGlFogDistances(-91);
    }

    private final void applyOpenGlFogDistances(int param0) {
        this.field_t = -this.field_Zb + (float)(this.field_Ob - this.field_oc);
        this.field_Tb = this.field_t - (float)this.field_C * this.field_D;
        if ((float)this.field_db > this.field_Tb) {
          this.field_Tb = (float)this.field_db;
        }
        if (param0 > -83) {
          this.field_G = true;
        }
        jaggl.OpenGL.glFogf(2915, this.field_Tb);
        jaggl.OpenGL.glFogf(2916, this.field_t);
        MenuTransitionAndNameHash.field_a[2] = (float)CanvasListenerRegistration.bitwiseAnd(255, this.field_F) / 255.0f;
        MenuTransitionAndNameHash.field_a[1] = (float)CanvasListenerRegistration.bitwiseAnd(this.field_F, 65280) / 65280.0f;
        MenuTransitionAndNameHash.field_a[0] = (float)CanvasListenerRegistration.bitwiseAnd(this.field_F, 16711680) / 16711680.0f;
        jaggl.OpenGL.glFogfv(2918, MenuTransitionAndNameHash.field_a, 0);
    }

    final void selectOpenGlTextureUnit(boolean param0, int param1) {
        if (param1 != this.field_Pb) {
          jaggl.OpenGL.glActiveTexture(param1 + 33984);
          this.field_Pb = param1;
        }
        if (param0) {
          this.field_mb = (jaclib.memory.heap.NativeHeap) null;
        }
    }

    final void presentFrameAt(int param0, int param1) throws FramePresentationException {
        try {
          this.field_kc.swapBuffers();
        } catch (java.lang.Exception decompiledCaughtParameter0) {
          Throwable decompiledCaughtException = decompiledCaughtParameter0;
          Exception var3 = (Exception) (Object) decompiledCaughtException;
        }
    }

    final Framebuffer createFramebuffer(ColorBuffer param0, DepthBuffer param1) {
        String stackIn_5_2 = null;
        String stackIn_8_2 = null;
        try {
          Object stackIn_1_0 = null;
          return (Framebuffer) (stackIn_1_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var3 = decompiledCaughtException;
          RuntimeException stackIn_4_0 = var3;
          StringBuilder stackIn_4_1 = new StringBuilder().append("wl.G(");
          if (param0 == null) {
            stackIn_5_2 = "null";
          } else {
            stackIn_5_2 = "{...}";
          }
          StringBuilder stackIn_7_1 = ((StringBuilder) (Object) stackIn_4_1).append(stackIn_5_2).append(',');
          if (param1 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_4_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(')').toString());
        }
    }

    final synchronized void queueBufferDeletion(int param0, int param1, int param2) {
        IntegerPayloadNode var4 = new IntegerPayloadNode(param1);
        var4.key = (long)param0;
        int var5 = 112 % ((param2 + 54) / 58);
        this.field_nb.addLast(96, var4);
    }

    final static int advanceArchiveServerHandshake(int param0) {
        try {
          if (MaskedPasswordFieldPainter.field_r.field_j >= 4) {
            if (MaskedPasswordFieldPainter.field_r.field_e == -1) {
              return 3;
            }
            if (MaskedPasswordFieldPainter.field_r.field_e != -2) {
              return 1;
            }
            return 4;
          }
          try {
            if (EditableTextField.field_z == 0) {
              ModelMeshGeometry.field_l = OpenGlNormalMapGenerator.field_d.requestDirectSocket(2, AlphaWidgetContainer.field_x, RendererManager.field_f);
              EditableTextField.field_z = EditableTextField.field_z + 1;
            }
            if (EditableTextField.field_z == 1) {
              if (ModelMeshGeometry.field_l.status == 2) {
                int stackIn_15_0 = OpenGlAffineTransform.recordArchiveSocketFailureAndRotatePort(-112, -1);
                return stackIn_15_0;
              }
              if (ModelMeshGeometry.field_l.status == 1) {
                EditableTextField.field_z = EditableTextField.field_z + 1;
              }
            }
            if (param0 != 19078) {
              int stackIn_20_0 = -63;
              return stackIn_20_0;
            }
            if (2 == EditableTextField.field_z) {
              VertexDataBuffer.field_m = new BufferedSocket((java.net.Socket) (ModelMeshGeometry.field_l.result), OpenGlNormalMapGenerator.field_d);
              PacketBuffer var2 = new PacketBuffer(13);
              SavedGameListAndBlendState.writeClientHandshakePreamble(var2, LogoIntroAndResourceState.field_g, SoundCache.field_e, IntKeyLookup.field_b, 0);
              var2.writeByte(-1336879960, 15);
              var2.writeInt((byte) 20, OpenGlDisplayListBlock.field_c);
              VertexDataBuffer.field_m.enqueueWrite(13, 0, 41, var2.payload);
              EditableTextField.field_z = EditableTextField.field_z + 1;
              AircraftDefinition.field_j = 30000L + MonotonicClientClock.correctedCurrentTimeMillis(-70);
            }
            if (EditableTextField.field_z == 3) {
              if (!(VertexDataBuffer.field_m.availableBytes(-120) <= 0)) {
                int var1_int = VertexDataBuffer.field_m.readByteOrEof((byte) -116);
                if (var1_int != 0) {
                  int stackIn_29_0 = OpenGlAffineTransform.recordArchiveSocketFailureAndRotatePort(92, var1_int);
                  return stackIn_29_0;
                }
                EditableTextField.field_z = EditableTextField.field_z + 1;
              } else if (MonotonicClientClock.correctedCurrentTimeMillis(-116) > AircraftDefinition.field_j) {
                int stackIn_34_0 = OpenGlAffineTransform.recordArchiveSocketFailureAndRotatePort(-126, -2);
                return stackIn_34_0;
              }
            }
            if (4 != EditableTextField.field_z) {
              int stackIn_39_0 = -1;
              return stackIn_39_0;
            }
            MaskedPasswordFieldPainter.field_r.attachSocket(param0 ^ 16696, RegistrationAgreementPane.field_C, VertexDataBuffer.field_m);
            ModelMeshGeometry.field_l = null;
            EditableTextField.field_z = 0;
            VertexDataBuffer.field_m = null;
            int stackIn_37_0 = 0;
            return stackIn_37_0;
          } catch (java.io.IOException decompiledCaughtParameter0) {
            Throwable decompiledCaughtException = decompiledCaughtParameter0;
            IOException var1 = (IOException) (Object) decompiledCaughtException;
            return OpenGlAffineTransform.recordArchiveSocketFailureAndRotatePort(107, -3);
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    private final void setOpenGlLightingRequested(boolean param0, byte param1) {
        if (this.field_ac != param0) {
          this.field_ac = param0 ? true : false;
          this.applyFixedFunctionLighting((byte) -67);
          this.field_O = this.field_O & -8;
        }
        if (param1 != -125) {
          RenderSprite var4 = (RenderSprite) null;
          this.bindSpriteTarget((RenderSprite) null, true);
        }
    }

    final boolean supportsGraphicsHeaps() {
        return true;
    }

    final void setTextureEnvironmentRgba(float param0, float param1, float param2, float param3, byte param4) {
        MenuTransitionAndNameHash.field_a[1] = param1;
        MenuTransitionAndNameHash.field_a[2] = param0;
        MenuTransitionAndNameHash.field_a[0] = param2;
        if (param4 != 35) {
          return;
        }
        MenuTransitionAndNameHash.field_a[3] = param3;
        jaggl.OpenGL.glTexEnvfv(8960, 8705, MenuTransitionAndNameHash.field_a, 0);
    }

    final void setOpenGlAlphaCombineArgument(int param0, int param1, int param2, byte param3) {
        jaggl.OpenGL.glTexEnvi(8960, 34184 + param2, param1);
        if (param3 <= 74) {
          this.field_gb = (OpenGlVertexSource) null;
        }
        jaggl.OpenGL.glTexEnvi(8960, param2 + 34200, param0);
    }

    final synchronized void queueRenderbufferDeletion(byte param0, int param1, int param2) {
        if (param0 != -126) {
          this.createGraphicsHeap(27);
        }
        IntegerPayloadNode var4 = new IntegerPayloadNode(param1);
        var4.key = (long)param2;
        this.field_Gb.addLast(93, var4);
    }

    final static void detachKeyboardListeners(java.awt.Component param0, byte param1) {
        try {
          if (param1 != -3) {
            java.awt.Component var3 = (java.awt.Component) null;
            OpenGlRenderer.detachKeyboardListeners((java.awt.Component) null, (byte) -81);
          }
          param0.removeKeyListener(OpenGlBuffer.field_d);
          param0.removeFocusListener(OpenGlBuffer.field_d);
          ClientInputSnapshot.field_a = -1;
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "wl.UB(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final boolean supportsFloatingPointTextures() {
        return this.field_yb != null && this.field_yb.isEffectEnabled(-118);
    }

    final void setOpenGlColorCombineArgument(int param0, int param1, int param2, int param3) {
        jaggl.OpenGL.glTexEnvi(8960, param3 + param2, param0);
        jaggl.OpenGL.glTexEnvi(8960, 34192 + param3, param1);
    }

    final void copyFrontBufferToBack() {
        if (!this.field_Eb) {
          return;
        }
        if (this.field_ec > 0 &&
          0 < this.field_bb) {
          int var1 = this.field_L;
          int var2 = this.field_d;
          int var3 = this.field_e;
          int var4 = this.field_Q;
          this.resetScissorBounds(24643);
          jaggl.OpenGL.glReadBuffer(1028);
          jaggl.OpenGL.glDrawBuffer(1029);
          this.clearOpenGlAuxiliaryDrawMode(65);
          this.setOpenGlFogRequested(false, false);
          this.setOpenGlLightingRequested(false, (byte) -125);
          this.setOpenGlDepthTest(false, -127);
          this.setOpenGlDepthWriteRequested(false, (byte) -28);
          this.bindTextureOnActiveStage((FixedFunctionOpenGlTexture) null, 1);
          this.resetOpenGlMaterialSelection(-2, 126);
          this.setOpenGlTextureCombineMode(1, (byte) -39);
          this.setOpenGlBlendMode((byte) -97, 0);
          jaggl.OpenGL.glMatrixMode(5889);
          jaggl.OpenGL.glLoadIdentity();
          jaggl.OpenGL.glOrtho(0.0, 1.0, 0.0, 1.0, -1.0, 1.0);
          jaggl.OpenGL.glMatrixMode(5888);
          jaggl.OpenGL.glLoadIdentity();
          jaggl.OpenGL.glRasterPos2i(0, 0);
          jaggl.OpenGL.glCopyPixels(0, 0, this.field_ec, this.field_bb, 6144);
          jaggl.OpenGL.glFlush();
          jaggl.OpenGL.glReadBuffer(1029);
          jaggl.OpenGL.glDrawBuffer(1029);
          this.setClip(var1, var3, var2, var4);
          return;
        }
    }

    final void bindSpriteTarget(RenderSprite param0, boolean param1) {
        String stackIn_32_2 = null;
        DualLinkNode var4 = null;
        int var6 = AceOfSkies.obfuscationControl ? 1 : 0;
        try {
          this.field_j = (OpenGlRenderSprite) (param0);
          if (this.field_A) {
            if (null == this.field_y) {
              this.field_y = new OpenGlFramebuffer(this);
            }
            if (this.field_qb == this.field_y) {
              throw new RuntimeException();
            }
            this.pushOpenGlFramebuffer(this.field_y, 32925);
            if (param1) {
              OpenGlRenderbuffer var3 = (OpenGlRenderbuffer) (this.field_s.findByKey((byte) 106, (long)(this.field_j.getWidth() << 16 | this.field_j.getHeight())));
              if (var3 == null) {
                OpenGlRenderbuffer var9 = new OpenGlRenderbuffer(this, 6402, this.field_j.getWidth(), this.field_j.getHeight());
                var3 = var9;
                this.field_rb = this.field_rb + var9.field_o;
                while (this.field_rb > 2097152) {
                  var4 = this.field_Ec.removeLast(3);
                  if (var4 != null) {
                    OpenGlRenderbuffer var10 = (OpenGlRenderbuffer) (var4);
                    var10.unlinkSecondaryNode(-128);
                    var10.unlink(-126);
                    var10.releaseRenderbuffer((byte) -108);
                    this.field_rb = this.field_rb - var10.field_o;
                    continue;
                  }
                  break;
                }
                this.field_s.put(106, (long)(this.field_j.getWidth() << 16 | this.field_j.getHeight()), var9);
              }
              this.field_Ec.addFirst(var3, (byte) 123);
              this.field_y.attachRenderbuffer(var3, 8, (byte) 119);
            }
            this.field_y.attachTextureImage(0, this.field_j.field_j, -5531);
          } else {
            if (!this.field_Mb) {
              throw new RuntimeException("");
            }
            OpenGlPbuffer var3_ref = (OpenGlPbuffer) (this.field_s.findByKey((byte) 106, (long)(this.field_j.getWidth() << 16 | this.field_j.getHeight())));
            if (var3_ref == null) {
              OpenGlPbuffer var7 = new OpenGlPbuffer(this, this.field_j.getWidth(), this.field_j.getHeight());
              var3_ref = var7;
              this.field_rb = this.field_rb + var7.field_n * 4;
              while (this.field_rb > 2097152) {
                var4 = this.field_Ec.removeLast(3);
                if (var4 != null) {
                  OpenGlPbuffer var8 = (OpenGlPbuffer) (var4);
                  var8.unlinkSecondaryNode(-127);
                  var8.unlink(-126);
                  this.field_kc.releasePbuffer(var8.getPbufferHandle(25766));
                  this.field_rb = this.field_rb - var8.field_n;
                  continue;
                }
                break;
              }
              this.field_s.put(115, (long)(this.field_j.getWidth() << 16 | this.field_j.getHeight()), var7);
            }
            this.field_Ec.addFirst(var3_ref, (byte) 125);
            this.field_kc.setPbuffer(var3_ref.getPbufferHandle(25766));
          }
          this.field_ec = param0.getWidth();
          this.field_bb = param0.getHeight();
          this.clearOpenGlAuxiliaryDrawMode(-123);
          this.applyViewport(0);
          this.resetScissorBounds(24643);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var3_ref2 = decompiledCaughtException;
          RuntimeException stackIn_31_0 = var3_ref2;
          StringBuilder stackIn_31_1 = new StringBuilder().append("wl.R(");
          if (param0 == null) {
            stackIn_32_2 = "null";
          } else {
            stackIn_32_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_31_0), ((StringBuilder) (Object) stackIn_31_1).append(stackIn_32_2).append(',').append(param1).append(')').toString());
        }
    }

    final void restoreDefaultFramebuffer() {
        if (this.field_A) {
          if (this.field_qb != this.field_y) {
            throw new RuntimeException();
          }
          this.field_y.detachAttachment(0, (byte) -54);
          this.field_y.detachAttachment(8, (byte) -24);
          this.popOpenGlFramebuffer((byte) -113, this.field_y);
        } else {
          if (!this.field_Mb) {
            throw new RuntimeException("");
          }
          this.field_j.copyFramebufferToSpriteTexture(this.field_ec, 0, 0, 0, 0, -14164, this.field_bb);
          this.field_kc.setSurface(this.field_gc);
        }
        this.field_bb = this.field_Yb;
        this.field_ec = this.field_g;
        this.field_j = null;
        this.clearOpenGlAuxiliaryDrawMode(47);
        this.applyViewport(0);
        this.resetScissorBounds(24643);
    }

    private final void setOpenGlFogRequested(boolean param0, boolean param1) {
        if (param1 != this.field_tc) {
          this.field_tc = param1 ? true : false;
          this.applyFogEnabled(-1);
          this.field_O = this.field_O & -32;
        }
        if (param0) {
          this.releaseRendererResources();
        }
    }

    final int[] getProjectionParameters() {
        return new int[]{this.field_Ib, this.field_jc, this.field_ub, this.field_mc};
    }

    private final void setCanvasOrthographicProjection(int param0) {
        if (this.field_N != 1) {
          jaggl.OpenGL.glMatrixMode(5889);
          jaggl.OpenGL.glLoadIdentity();
          if (0 < this.field_ec &&
            this.field_bb > 0) {
            jaggl.OpenGL.glOrtho(0.0, (double)this.field_ec, (double)this.field_bb, 0.0, -1.0, 1.0);
          }
          jaggl.OpenGL.glMatrixMode(5888);
          jaggl.OpenGL.glLoadIdentity();
          this.field_N = 1;
          this.field_O = this.field_O & -25;
        }
        if (param0 > -49) {
          field_m = (int[]) null;
        }
    }

    private final void updateOpenGlCanvasDimensions(int param0) {
        if (null == this.field_Wb) {
          this.field_Yb = 0;
          this.field_g = 0;
        } else {
          java.awt.Dimension var2 = this.field_Wb.getSize();
          this.field_Yb = var2.height;
          this.field_g = var2.width;
        }
        if (this.field_qb == null) {
          this.field_ec = this.field_g;
          this.field_bb = this.field_Yb;
          this.applyViewport(0);
        }
        this.clearOpenGlAuxiliaryDrawMode(-98);
        if (param0 != -11103) {
          this.setDepthRange(-17, -62);
        }
        this.resetScissorBounds(24643);
    }

    final void bindFramebuffer(Framebuffer param0) {
    }

    final RendererBitmapFont createFont(BitmapFontMetrics metrics, SpriteData[] glyphSprites, boolean param2) {
        String stackIn_5_2 = null;
        String stackIn_8_2 = null;
        try {
          OpenGlAtlasBitmapFont stackIn_1_0 = new OpenGlAtlasBitmapFont(this, metrics, glyphSprites, param2);
          return (RendererBitmapFont) ((Object) stackIn_1_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var4 = decompiledCaughtException;
          RuntimeException stackIn_4_0 = var4;
          StringBuilder stackIn_4_1 = new StringBuilder().append("wl.E(");
          if (metrics == null) {
            stackIn_5_2 = "null";
          } else {
            stackIn_5_2 = "{...}";
          }
          StringBuilder stackIn_7_1 = ((StringBuilder) (Object) stackIn_4_1).append(stackIn_5_2).append(',');
          if (glyphSprites == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_4_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param2).append(')').toString());
        }
    }

    private final int checkOpenGlCapabilities(byte param0) {
        int var2 = 0;
        this.field_B = jaggl.OpenGL.glGetString(7936).toLowerCase();
        this.field_sb = jaggl.OpenGL.glGetString(7937).toLowerCase();
        if (this.field_B.indexOf("microsoft") != -1) {
          var2 = var2 | 1;
        }
        if (this.field_B.indexOf("brian paul") != -1 ||
          this.field_B.indexOf("mesa") != -1) {
          var2 = var2 | 1;
        }
        String var3 = jaggl.OpenGL.glGetString(7938);
        String[] var4 = LegacyOpenGlCubeTextureProvider.splitStringOnCharacter((byte) 10, ' ', var3.replace('.', ' '));
        if (var4.length < 2) {
          var2 = var2 | 4;
        } else {
          try {
            int var5_int = GuestPlayPromptState.parseDecimalInteger((CharSequence) ((Object) var4[0]), (byte) 38);
            int var6 = GuestPlayPromptState.parseDecimalInteger((CharSequence) ((Object) var4[1]), (byte) 38);
            this.field_Z = var6 + 10 * var5_int;
          } catch (java.lang.NumberFormatException decompiledCaughtParameter0) {
            Throwable decompiledCaughtException = decompiledCaughtParameter0;
            NumberFormatException var5 = (NumberFormatException) (Object) decompiledCaughtException;
            var2 = var2 | 4;
          }
        }
        if (12 > this.field_Z) {
          var2 = var2 | 2;
        }
        if (!this.field_kc.isExtensionAvailable("GL_ARB_multitexture")) {
          var2 = var2 | 8;
        }
        if (!this.field_kc.isExtensionAvailable("GL_ARB_texture_env_combine")) {
          var2 = var2 | 32;
        }
        int[] var11 = new int[1];
        int[] var9 = var11;
        int[] var7 = var9;
        int[] var13 = var7;
        jaggl.OpenGL.glGetIntegerv(34018, var13, 0);
        if (param0 != -94) {
          this.field_pc = (OpenGlFramebufferEffectManager) null;
        }
        this.field_Xb = var11[0];
        jaggl.OpenGL.glGetIntegerv(34929, var11, 0);
        this.field_Sb = var11[0];
        jaggl.OpenGL.glGetIntegerv(34930, var11, 0);
        this.field_K = var11[0];
        if (this.field_Xb < 2 ||
          this.field_Sb < 2 ||
          2 > this.field_K) {
          var2 = var2 | 16;
        }
        this.field_V = jaclib.memory.Stream.isNativeBigEndian();
        this.field_Mb = this.field_kc.arePbuffersAvailable();
        this.field_M = this.field_kc.isExtensionAvailable("GL_ARB_vertex_buffer_object");
        this.field_I = this.field_kc.isExtensionAvailable("GL_ARB_multisample");
        this.field_x = this.field_kc.isExtensionAvailable("GL_ARB_vertex_program");
        this.field_kc.isExtensionAvailable("GL_ARB_fragment_program");
        this.field_v = this.field_kc.isExtensionAvailable("GL_ARB_vertex_shader");
        this.field_lc = this.field_kc.isExtensionAvailable("GL_ARB_fragment_shader");
        this.field_G = this.field_kc.isExtensionAvailable("GL_EXT_texture3D");
        this.field_u = this.field_kc.isExtensionAvailable("GL_ARB_texture_rectangle");
        this.field_nc = this.field_kc.isExtensionAvailable("GL_ARB_texture_cube_map");
        this.field_J = this.field_kc.isExtensionAvailable("GL_ARB_texture_float");
        this.field_Cc = false;
        this.field_A = this.field_kc.isExtensionAvailable("GL_EXT_framebuffer_object");
        this.field_i = this.field_kc.isExtensionAvailable("GL_EXT_framebuffer_blit");
        this.field_Nb = this.field_kc.isExtensionAvailable("GL_EXT_framebuffer_multisample");
        this.field_eb = AppletSessionCookieAndExit.field_b.startsWith("mac");
        jaggl.OpenGL.glGetFloatv(2834, MenuTransitionAndNameHash.field_a, 0);
        int stackIn_29_0 = (var2 == 0) ? 0 : var2;
        return stackIn_29_0;
    }

    private final void resetOpenGlMaterialSelection(int param0, int param1) {
        this.applyOpenGlMaterial(param0, 4873, true);
        int var3 = -24 % ((param1 - 44) / 50);
    }

    final void copyPixels(int x, int y, int width, int height, int[] pixels, int offset, int stride) {
        try {
          this.setCanvasOrthographicProjection(-59);
          this.bindTextureOnActiveStage((FixedFunctionOpenGlTexture) null, 1);
          this.setOpenGlBlendMode((byte) -118, 0);
          jaggl.OpenGL.glPixelZoom(1.0f, -1.0f);
          jaggl.OpenGL.glRasterPos2i(x, y);
          jaggl.OpenGL.glDrawPixelsi(width, height, 32993, this.field_tb, pixels, offset);
          jaggl.OpenGL.glRasterPos2i(0, 0);
          jaggl.OpenGL.glPixelZoom(1.0f, 1.0f);
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "wl.SA(" + x + ',' + y + ',' + width + ',' + height + ',' + (pixels != null ? "{...}" : "null") + ',' + offset + ',' + stride + ')');
        }
    }

    private final void pushOpenGlDrawFramebuffer(FramebufferBinding param0, int param1) {
        try {
          if (this.field_fc >= 3) {
            throw new RuntimeException();
          }
          if (this.field_fc >= 0) {
            this.field_Fc[this.field_fc].unbindReadFramebuffer((byte) 125);
          }
          if (param1 < 95) {
            this.supportsOpenGlEffectSlotThree((byte) -104);
          }
          int fieldTemp$0 = this.field_fc + 1;
          this.field_fc = this.field_fc + 1;
          this.field_Fc[fieldTemp$0] = param0;
          this.field_Rb = param0;
          this.field_Rb.bindReadFramebuffer((byte) 82);
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "wl.QB(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final DepthBuffer createDepthBuffer(int param0, int param1) {
        return null;
    }

    final int getNearClipDistance() {
        return this.field_db;
    }

    private final void clearOpenGlAuxiliaryDrawMode(int param0) {
        if (this.field_N != 0) {
          this.field_O = this.field_O & -32;
          this.field_N = 0;
        }
        int var2 = 39 % ((param0 + 31) / 58);
    }

    final GraphicsMemoryHeap createGraphicsHeap(int param0) {
        OpenGlRendererNativeHeap var2 = new OpenGlRendererNativeHeap(param0);
        this.field_jb.addLast(87, var2);
        return (GraphicsMemoryHeap) ((Object) var2);
    }

    private final void initializeOpenGlFallbackResources(int param0) {
        this.field_bc = new FixedFunctionOpenGlTexture[this.field_Xb];
        this.field_Vb = new LegacyOpenGlTexture2D(this, 3553, 6408, 1, 1);
        LegacyOpenGlTexture2D discarded$0 = new LegacyOpenGlTexture2D(this, 3553, 6408, 1, 1);
        LegacyOpenGlTexture2D discarded$3 = new LegacyOpenGlTexture2D(this, 3553, 6408, 1, 1);
        if (param0 != -26394) {
          this.field_Bc = false;
        }
        OpenGlEffectTextureData discarded$4 = new OpenGlEffectTextureData(this);
        OpenGlEffectTextureData discarded$5 = new OpenGlEffectTextureData(this);
        OpenGlEffectTextureData discarded$6 = new OpenGlEffectTextureData(this);
        OpenGlEffectTextureData discarded$7 = new OpenGlEffectTextureData(this);
        OpenGlEffectTextureData discarded$8 = new OpenGlEffectTextureData(this);
        OpenGlEffectTextureData discarded$9 = new OpenGlEffectTextureData(this);
        OpenGlEffectTextureData discarded$10 = new OpenGlEffectTextureData(this);
        OpenGlEffectTextureData discarded$11 = new OpenGlEffectTextureData(this);
        OpenGlEffectTextureData discarded$12 = new OpenGlEffectTextureData(this);
        OpenGlEffectTextureData discarded$16 = new OpenGlEffectTextureData(this);
        if (this.field_A) {
          this.field_o = new OpenGlFramebuffer(this);
          OpenGlFramebuffer discarded$17 = new OpenGlFramebuffer(this);
        }
    }

    static {
        field_Ub = new float[]{0.0f, 0.0f, 0.0f, 0.0f};
        field_zc = "MY HIGHSCORES";
        field_m = new int[2];
    }
}
