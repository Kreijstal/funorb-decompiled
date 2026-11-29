/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class WordTileAnimation extends IntrusiveNode {
    private int field_j;
    private int field_t;
    int field_n;
    private int field_p;
    private int field_k;
    static QuickChatParameterType field_m;
    private int field_q;
    int field_i;
    private String field_l;
    static int field_r;
    private int field_h;
    static String field_s;
    private int field_o;

    final void queueVerticalTileShift(int param0, int param1, int param2) {
        this.setAnimationTarget(param2, (byte) 108, param0 * 24 + this.field_k, this.field_t);
        if (param1 != 32211) {
          this.setAnimationTarget(88, (byte) -108, 54, -70);
        }
    }

    final void setAnimationTarget(int param0, byte param1, int param2, int param3) {
        int var5 = 82 / ((param1 - 28) / 58);
        this.field_q = this.field_n;
        this.field_t = param3;
        this.field_p = this.field_i;
        this.field_k = param2;
        this.field_o = this.field_h;
        this.field_j = param0;
    }

    final void updateAnimationPosition(int param0, boolean param1) {
        if (param0 == 0) {
          this.field_i = this.field_t;
          this.field_n = this.field_k;
          this.field_h = 0;
          return;
        }
        this.field_h = this.field_o * param0 / this.field_j;
        this.field_i = (this.field_p - this.field_t) * param0 / this.field_j + this.field_t;
        this.field_n = this.field_k + param0 * (-this.field_k + this.field_q) / this.field_j;
        if (!param1) {
          field_s = (String) null;
        }
    }

    public static void clearWordAnimationSupportReferences(byte param0) {
        if (param0 < -14) {
          field_m = null;
          field_s = null;
          return;
        }
        IntrusiveNode var2 = (IntrusiveNode) null;
        WordTileAnimation.insertNodeBefore((IntrusiveNode) null, -20, (IntrusiveNode) null);
        field_m = null;
        field_s = null;
    }

    final static void loadStartupLogoFinalFrameSlices(boolean param0, ResourceArchive param1) {
        RgbSprite var2 = new RgbSprite(param1.getFileByName((byte) 127, "", "final_frame.jpg"), (java.awt.Component) ((Object) CachedArchiveSource.field_y));
        int var3 = var2.field_p;
        int var4 = var2.field_u;
        SoundCache.pushRasterState((byte) -126);
        PendingHighScoreSubmission.field_n = new RgbSprite(var3, var4 * 3 / 4);
        if (param0) {
          return;
        }
        try {
          PendingHighScoreSubmission.field_n.bindAsRenderTarget();
          var2.drawOpaque(0, 0);
          ConfirmedEmailAvailabilityValidator.field_m = new RgbSprite(var3, -PendingHighScoreSubmission.field_n.field_u + var4);
          ConfirmedEmailAvailabilityValidator.field_m.bindAsRenderTarget();
          var2.drawOpaque(0, -PendingHighScoreSubmission.field_n.field_u);
          ConfirmedEmailAvailabilityValidator.field_m.field_w = PendingHighScoreSubmission.field_n.field_u;
          ReflectionCheckRequest.popRasterState(-22949);
        } catch (RuntimeException runtimeException) {
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) runtimeException), "vf.G(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final void drawAnimatedWord(int param0, WordBoardDictionary param1, int param2) {
        int var17 = 0;
        RgbSprite var4 = null;
        int var5 = 0;
        int var6 = 0;
        double var7 = 0.0;
        double var9 = 0.0;
        double var11 = 0.0;
        double var13 = 0.0;
        double var15 = 0.0;
        int var18 = 0;
        RgbSprite var19 = null;
        RuntimeException stackIn_11_0 = null;
        StringBuilder stackIn_11_1 = null;
        String stackIn_12_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var4_ref = null;
        var18 = Lexicominos.field_L ? 1 : 0;
        try {
          if (0 != this.field_h) {
            var19 = LocalizedStartupState.field_b[this.field_h % 32];
            var4 = var19;
            var5 = (AlphaWidgetContainer.field_H.field_p - var19.field_p) / 2;
            var6 = this.field_l.length();
            var7 = (double)this.field_h * 3.141592653589793 / 64.0;
            var9 = (double)(var5 + (this.field_i + param2));
            var11 = (double)(var5 + this.field_n);
            var13 = 24.0 * Math.cos(var7);
            var15 = 24.0 * Math.sin(var7);
            for (var17 = 0; var6 > var17; var17++) {
              PackedWordDictionary.drawLetterTile(29, param1, 0, var4, this.field_l.charAt(var17), (int)Math.round(var11), (int)Math.round(var9));
              var11 = var11 + var15;
              var9 = var9 + var13;
            }
          } else {
            TileLetterRenderer.drawTileText(0, SocketConnector.field_c, param2 + this.field_i, 0, this.field_l, this.field_n);
          }
          if (param0 == 17517) {
            return;
          }
          this.field_n = 31;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4_ref = decompiledCaughtException;
          stackIn_11_0 = var4_ref;
          stackIn_11_1 = new StringBuilder().append("vf.E(").append(param0).append(',');
          if (param1 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) stackIn_11_0), ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(',').append(param2).append(')').toString());
        }
    }

    final static void insertNodeBefore(IntrusiveNode param0, int param1, IntrusiveNode param2) {
        RuntimeException var3 = null;
        IntrusiveNode var4 = null;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        StringBuilder stackIn_11_1 = null;
        String stackIn_12_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (null != param2.previous) {
            param2.unlink((byte) -120);
          }
          param2.next = param0;
          param2.previous = param0.previous;
          param2.previous.next = param2;
          param2.next.previous = param2;
          if (param1 == 0) {
            return;
          }
          var4 = (IntrusiveNode) null;
          WordTileAnimation.insertNodeBefore((IntrusiveNode) null, 14, (IntrusiveNode) null);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_8_0 = var3;
          stackIn_8_1 = new StringBuilder().append("vf.C(");
          if (param0 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          stackIn_11_1 = ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(')').toString());
        }
    }

    WordTileAnimation(String param0, int param1, int param2, boolean param3) {
        try {
          this.field_n = param2;
          this.field_h = param3 ? 32 : 0;
          this.field_l = param0;
          this.field_i = param1;
        } catch (RuntimeException runtimeException) {
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) runtimeException), "vf.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ')');
        }
    }

    static {
        field_r = -1;
        field_s = "This password is part of your Player Name, and would be easy to guess";
        field_m = new QuickChatParameterType(13, 0, 1, 0);
    }
}
