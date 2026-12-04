/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;
import java.util.*;

final class ImageProducerCanvasImageBuffer extends CanvasImageBuffer implements java.awt.image.ImageProducer {
    private java.awt.image.ColorModel field_l;
    private java.awt.image.ImageConsumer field_k;
    private java.awt.Canvas field_i;
    private java.awt.Image field_j;

    public final void startProduction(java.awt.image.ImageConsumer param0) {
        try {
          this.addConsumer(param0);
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "br.startProduction(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    private final synchronized void publishPixelRegionToConsumer(int param0, int param1, int param2, int param3, boolean param4) {
        if (this.field_k == null) {
          return;
        }
        this.field_k.setPixels(param1, param3, param2, param0, this.field_l, this.field_e, this.field_g * param3 + param1, this.field_g);
        if (param4) {
          return;
        }
        this.field_k.imageComplete(2);
    }

    public final synchronized void removeConsumer(java.awt.image.ImageConsumer param0) {
        String stackIn_7_2 = null;
        try {
          if (param0 == this.field_k) {
            this.field_k = null;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var2 = decompiledCaughtException;
          RuntimeException stackIn_6_0 = var2;
          StringBuilder stackIn_6_1 = new StringBuilder().append("br.removeConsumer(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    private final synchronized void publishPixelsToConsumer(int param0) {
        if (param0 > -101) {
          this.field_k = (java.awt.image.ImageConsumer) null;
        }
        if (null == this.field_k) {
          return;
        }
        this.field_k.setPixels(0, 0, this.field_g, this.field_h, this.field_l, this.field_e, 0, this.field_g);
        this.field_k.imageComplete(2);
    }

    final void initializeCanvasImage(int param0, int param1, java.awt.Canvas param2, int param3) {
        try {
          this.field_i = param2;
          this.field_h = param3;
          this.field_g = param1;
          this.field_e = new int[this.field_h * this.field_g];
          this.field_l = (java.awt.image.ColorModel) ((Object) new java.awt.image.DirectColorModel(32, 16711680, 65280, 255));
          this.field_j = this.field_i.createImage((java.awt.image.ImageProducer) (this));
          if (param0 != -12189) {
            OpenGlRendererShader[] var6 = (OpenGlRendererShader[]) null;
            ImageProducerCanvasImageBuffer.linkOpenGlShaderProgram((OpenGlRenderer) null, (OpenGlRendererShader[]) null, (byte) -2);
          }
          this.publishPixelsToConsumer(param0 + 12078);
          this.field_i.prepareImage(this.field_j, (java.awt.image.ImageObserver) ((Object) this.field_i));
          this.publishPixelsToConsumer(-113);
          this.field_i.prepareImage(this.field_j, (java.awt.image.ImageObserver) ((Object) this.field_i));
          this.publishPixelsToConsumer(-115);
          this.field_i.prepareImage(this.field_j, (java.awt.image.ImageObserver) ((Object) this.field_i));
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "br.A(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ')');
        }
    }

    final static OpenGlRendererShaderProgram linkOpenGlShaderProgram(OpenGlRenderer param0, OpenGlRendererShader[] param1, byte param2) {
        String stackIn_29_2 = null;
        String stackIn_32_2 = null;
        try {
          for (int var3_int = 0; var3_int < param1.length; var3_int++) {
            if (param1[var3_int] == null) {
              return null;
            }
            if (0L >= param1[var3_int].field_a) {
              return null;
            }
          }
          long var3_long = jaggl.OpenGL.glCreateProgramObjectARB();
          for (int var5 = 0; param1.length > var5; var5++) {
            jaggl.OpenGL.glAttachObjectARB(var3_long, param1[var5].field_a);
          }
          int var6 = 70 % ((param2 + 51) / 47);
          jaggl.OpenGL.glLinkProgramARB(var3_long);
          jaggl.OpenGL.glGetObjectParameterivARB(var3_long, 35714, OpenGlVolumeTexture.field_l, 0);
          if (0 == OpenGlVolumeTexture.field_l[0]) {
            if (0 == OpenGlVolumeTexture.field_l[0]) {
              System.out.println("Shader linking failed:");
            }
            jaggl.OpenGL.glGetObjectParameterivARB(var3_long, 35716, OpenGlVolumeTexture.field_l, 1);
            if (OpenGlVolumeTexture.field_l[1] > 1) {
              byte[] var11 = new byte[OpenGlVolumeTexture.field_l[1]];
              jaggl.OpenGL.glGetInfoLogARB(var3_long, OpenGlVolumeTexture.field_l[1], OpenGlVolumeTexture.field_l, 0, var11, 0);
              System.out.println(new String(var11));
            }
            if (OpenGlVolumeTexture.field_l[0] == 0) {
              int var7 = 0;
              int var5Lifetime1 = var7;
              while (param1.length > var7) {
                jaggl.OpenGL.glDetachObjectARB(var3_long, param1[var7].field_a);
                var7++;
              }
              jaggl.OpenGL.glDeleteObjectARB(var3_long);
              Object stackIn_23_0 = null;
              return (OpenGlRendererShaderProgram) (stackIn_23_0);
            }
          }
          OpenGlRendererShaderProgram stackIn_25_0 = new OpenGlRendererShaderProgram(param0, var3_long, param1);
          return stackIn_25_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var3 = decompiledCaughtException;
          RuntimeException stackIn_28_0 = var3;
          StringBuilder stackIn_28_1 = new StringBuilder().append("br.G(");
          if (param0 == null) {
            stackIn_29_2 = "null";
          } else {
            stackIn_29_2 = "{...}";
          }
          StringBuilder stackIn_31_1 = ((StringBuilder) (Object) stackIn_28_1).append(stackIn_29_2).append(',');
          if (param1 == null) {
            stackIn_32_2 = "null";
          } else {
            stackIn_32_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_28_0), ((StringBuilder) (Object) stackIn_31_1).append(stackIn_32_2).append(',').append(param2).append(')').toString());
        }
    }

    public final void requestTopDownLeftRightResend(java.awt.image.ImageConsumer param0) {
    }

    final void drawCanvasImageRegion(int param0, int param1, int param2, int param3, int param4, java.awt.Graphics param5, int param6, int param7) {
        try {
          int var10 = -117 / ((param4 - 65) / 59);
          this.publishPixelRegionToConsumer(param3, param6, param0, param1, false);
          java.awt.Shape var9 = param5.getClip();
          param5.clipRect(param2, param7, param0, param3);
          param5.drawImage(this.field_j, param2 - param6, -param1 + param7, (java.awt.image.ImageObserver) ((Object) this.field_i));
          param5.setClip(var9);
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "br.D(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + (param5 != null ? "{...}" : "null") + ',' + param6 + ',' + param7 + ')');
        }
    }

    public final synchronized boolean isConsumer(java.awt.image.ImageConsumer param0) {
        return this.field_k == param0;
    }

    final static String formatCompactExceptionTrace(Throwable param0, byte param1) throws IOException {
        String var2;
        String var11Lifetime5Lifetime2;
        int var13 = AceOfSkies.obfuscationControl ? 1 : 0;
        if (param0 instanceof ClientException) {
          ClientException var14 = (ClientException) ((Object) param0);
          var2 = var14.field_a + " | ";
          String var11 = var2;
          var2 = var11;
          String var11Lifetime6 = var2;
          param0 = var14.field_c;
        } else {
          var2 = "";
        }
        StringWriter var15 = new StringWriter();
        PrintWriter var4 = new PrintWriter((Writer) ((Object) var15));
        param0.printStackTrace(var4);
        var4.close();
        String var5 = var15.toString();
        String var11Lifetime1 = var5;
        String var2Lifetime1 = var11Lifetime1;
        String var11Lifetime2 = var5;
        BufferedReader var6 = new BufferedReader((Reader) ((Object) new StringReader(var5)));
        String var7 = var6.readLine();
        String var11Lifetime3 = var7;
        String var2Lifetime2 = var11Lifetime3;
        String var11Lifetime4 = var7;
        while (true) {
          String var8 = var6.readLine();
          String var11Lifetime5 = var8;
          String var2Lifetime3 = var11Lifetime5;
          String var11Lifetime5Lifetime1 = var8;
          if (var8 == null) {
            if (param1 != -29) {
              return (String) null;
            }
            var2Lifetime3 = var2Lifetime3 + "| " + var7;
            return var2Lifetime3;
          }
          int var9 = var8.indexOf('(');
          int var10 = var8.indexOf(')', var9 + 1);
          if (-1 != var9) {
            var11Lifetime5Lifetime2 = var8.substring(0, var9);
            String var2Lifetime3Lifetime1 = var11Lifetime5Lifetime2;
            var2Lifetime3Lifetime1 = var11Lifetime5Lifetime2;
          } else {
            var11Lifetime5Lifetime2 = var8;
          }
          String var16 = var11Lifetime5Lifetime2.trim();
          String var2Lifetime3Lifetime2 = var16;
          String var2Lifetime3Lifetime3 = var16;
          String var17 = var16.substring(var16.lastIndexOf(' ') + 1);
          String var2Lifetime3Lifetime4 = var17;
          String var2Lifetime3Lifetime5 = var17;
          String var18 = var17.substring(var17.lastIndexOf('\t') + 1);
          String var2Lifetime3Lifetime6 = var18;
          String var2Lifetime3Lifetime7 = var18;
          String var19 = var2Lifetime3Lifetime7 + var18;
          String var2Lifetime3Lifetime8 = var19;
          String var2Lifetime3Lifetime9 = var19;
          String var2Lifetime3Lifetime10 = var19;
          if (-1 != var9) {
            if (-1 == var10) {
              var2Lifetime3Lifetime10 = var2Lifetime3Lifetime10 + ' ';
              continue;
            }
            int var12 = var8.indexOf(".java:", var9);
            if (var12 >= 0) {
              var2Lifetime3Lifetime10 = var19 + var8.substring(var12 + 5, var10);
            }
          }
          var2Lifetime3Lifetime10 = var2Lifetime3Lifetime10 + ' ';
        }
    }

    final static void completeQueuedValueRequest(int param0) {
        QueuedGameValueRequest var1 = (QueuedGameValueRequest) (QuickChatParameterTypes.field_d.first(268435455));
        if (var1 == null) {
          ClientTimingAndSocketCleanupState.closeGameSocket(true);
          return;
        }
        if (param0 <= 88) {
          return;
        }
        CipherPacketBuffer var2 = IntKeyLookup.incomingPacket;
        var2.readInt((byte) 115);
        var2.readInt((byte) 107);
        var2.readInt((byte) 113);
        var2.readInt((byte) 109);
        var1.unlink(-125);
    }

    public final synchronized void addConsumer(java.awt.image.ImageConsumer param0) {
        try {
          this.field_k = param0;
          param0.setDimensions(this.field_g, this.field_h);
          param0.setProperties((Hashtable) null);
          param0.setColorModel(this.field_l);
          param0.setHints(14);
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "br.addConsumer(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    ImageProducerCanvasImageBuffer() {
    }

    static {
    }
}
