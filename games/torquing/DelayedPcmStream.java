/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class DelayedPcmStream extends PcmStream {
    static int field_r;
    private int field_s;
    static String field_n;
    static BitmapFont field_o;
    static Sprite field_p;
    static String field_t;
    static String field_u;
    private PcmStream field_q;

    final static void loadIntroFinalFrameSections(byte param0, ResourceArchive param1) {
        Sprite var2 = null;
        int var3 = 0;
        int var4 = 0;
        try {
          var2 = new Sprite(param1.getFileByName(-116, "", "final_frame.jpg"), (java.awt.Component) ((Object) QuickChatParameterKind.field_d));
          var3 = var2.field_s;
          var4 = var2.field_t;
          EmailValidationError.pushRasterState((byte) -56);
          LogoIntroResources.field_a = new Sprite(var3, var4 * 3 / 4);
          LogoIntroResources.field_a.bindAsRenderTarget();
          var2.drawOpaque(0, 0);
          IntroAndMenuResources.field_a = new Sprite(var3, -LogoIntroResources.field_a.field_t + var4);
          IntroAndMenuResources.field_a.bindAsRenderTarget();
          if (param0 != 66) {
            field_o = (BitmapFont) null;
          }
          var2.drawOpaque(0, -LogoIntroResources.field_a.field_t);
          IntroAndMenuResources.field_a.field_r = LogoIntroResources.field_a.field_t;
          RasterStateSupport.popRasterState(126);
        } catch (RuntimeException runtimeException) {
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) runtimeException), "kl.D(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final int getSchedulingPriority() {
        return this.field_q.getSchedulingPriority();
    }

    final void skipFrames(int param0) {
        if (param0 < this.field_s) {
          this.field_s = this.field_s - param0;
          return;
        }
        param0 = param0 - this.field_s;
        this.field_q.next = this.next;
        this.field_s = 0;
        this.field_q.previous = this.previous;
        this.next.previous = (IntrusiveNode) ((Object) this.field_q);
        this.previous.next = (IntrusiveNode) ((Object) this.field_q);
        this.next = null;
        this.previous = null;
        if (param0 > 0) {
          this.field_q.skipFrames(param0);
        }
    }

    final PcmStream firstChildStream() {
        return null;
    }

    final PcmStream nextChildStream() {
        return null;
    }

    final static void fillShapeRectangle(int param0, int param1, int param2, int param3, int param4, int param5) {
        if (param1 != 16011) {
          return;
        }
        if (param2 < RasterBuffer.field_e) {
          FrameTimer.fillClippedShapeRectangle(param2, param5, -126, param0, param3, param4);
          return;
        }
        if (VoronoiTextureOperation.field_z < param0) {
          FrameTimer.fillClippedShapeRectangle(param2, param5, -126, param0, param3, param4);
          return;
        }
        if (param3 < Bzip2State.field_q) {
          FrameTimer.fillClippedShapeRectangle(param2, param5, -126, param0, param3, param4);
          return;
        }
        if (LevelCompletionUpdate.field_p >= param4) {
          DualLinkNode.fillUnclippedShapeRectangle(0, param4, param3, param5, param2, param0);
          return;
        }
        FrameTimer.fillClippedShapeRectangle(param2, param5, -126, param0, param3, param4);
    }

    final int getSchedulingCost() {
        return 0;
    }

    public static void clearStaticReferences(int param0) {
        if (param0 <= -113) {
          field_n = null;
          field_p = null;
          field_t = null;
          field_u = null;
          field_o = null;
          return;
        }
        field_o = (BitmapFont) null;
        field_n = null;
        field_p = null;
        field_t = null;
        field_u = null;
        field_o = null;
    }

    final void mixInto(int[] param0, int param1, int param2) {
        RuntimeException var4 = null;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param2 < this.field_s) {
            this.field_s = this.field_s - param2;
            return;
          }
          param1 = param1 + this.field_s;
          param2 = param2 - this.field_s;
          this.field_q.next = this.next;
          this.field_q.previous = this.previous;
          this.field_s = 0;
          this.next.previous = (IntrusiveNode) ((Object) this.field_q);
          this.previous.next = (IntrusiveNode) ((Object) this.field_q);
          this.next = null;
          this.previous = null;
          if (0 >= param2) {
            return;
          }
          this.field_q.mixInto(param0, param1, param2);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_9_0 = var4;
          stackIn_9_1 = new StringBuilder().append("kl.A(");
          if (param0 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param1).append(',').append(param2).append(')').toString());
        }
    }

    DelayedPcmStream(PcmStream param0, int param1) {
        try {
          this.field_q = param0;
          this.field_s = param1;
          this.field_m = this.field_q.field_m;
        } catch (RuntimeException runtimeException) {
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) runtimeException), "kl.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    static {
        field_n = "Reload game";
        field_t = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
        field_u = "Highscores";
    }
}
