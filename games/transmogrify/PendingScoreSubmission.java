/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class PendingScoreSubmission extends IntrusiveNode {
    int field_p;
    long field_o;
    int[] field_m;
    static PacketBuffer field_q;
    int field_i;
    int field_k;
    int field_g;
    static int field_n;
    int field_l;
    int field_h;
    int field_j;

    final static void switchMusicTrack(boolean param0, int param1, MusicTrack param2, byte param3) {
        Object var4 = null;
        int var4_int = 0;
        RuntimeException stackIn_19_0 = null;
        StringBuilder stackIn_19_1 = null;
        String stackIn_20_2 = null;
        Throwable decompiledCaughtException = null;
        RuntimeException var4_ref = null;
        try {
          if (null != SoundEffectsAndDateLabels.field_a) {
            LoginPanel.switchMusicTrackWithTransition(param2, param0, param1, 1048576, (byte) 40);
          }
          if (null != GuestPlayConfirmationForm.field_D) {
            var4 = Bzip2State.field_h;
            synchronized (var4) {
              GuestPlayConfirmationForm.field_D.setChannelGain(-1, param1, 0);
              if (ClientErrorReporter.field_e == param2) {
                return;
              }
              GuestPlayConfirmationForm.field_D.stopPlayback(16);
              Bzip2State.field_h.flushAndMarkDrainCheck();
              ClientErrorReporter.field_e = param2;
              if (ClientErrorReporter.field_e != null) {
                GuestPlayConfirmationForm.field_D.playTrack(-63, param0, ClientErrorReporter.field_e);
              }
            }
          }
          var4_int = -81 % ((-55 - param3) / 56);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4_ref = (RuntimeException) (Object) decompiledCaughtException;
          stackIn_19_0 = var4_ref;
          stackIn_19_1 = new StringBuilder().append("am.B(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_20_2 = "null";
          } else {
            stackIn_20_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_19_0), ((StringBuilder) (Object) stackIn_19_1).append(stackIn_20_2).append(',').append(param3).append(')').toString());
        }
    }

    public static void clearStaticReferences(byte param0) {
        field_q = null;
        if (param0 != 5) {
          PendingScoreSubmission.clearStaticReferences((byte) -97);
        }
    }

    final static BinaryBitmapFont loadSpriteFontByName(String param0, ResourceArchive param1, byte param2, ResourceArchive param3, String param4) {
        int var5_int = 0;
        RuntimeException var5 = null;
        int var6 = 0;
        BinaryBitmapFont stackIn_2_0 = null;
        BinaryBitmapFont stackIn_4_0 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param2 != 72) {
            stackIn_2_0 = (BinaryBitmapFont) null;
            return stackIn_2_0;
          }
          var5_int = param1.getGroupIdByName(114, param4);
          var6 = param1.getFileIdByName(param2 - 73, param0, var5_int);
          stackIn_4_0 = PacketBuffer.loadBitmapFontFromArchives(-123, param3, param1, var5_int, var6);
          return stackIn_4_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_7_0 = var5;
          stackIn_7_1 = new StringBuilder().append("am.A(");
          if (param0 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          stackIn_10_1 = ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',');
          if (param1 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          stackIn_13_1 = ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          stackIn_16_1 = ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',');
          if (param4 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(')').toString());
        }
    }

    PendingScoreSubmission(int param0, int param1, int param2, int param3, int param4, int param5, int[] param6) {
        int fieldTemp$0 = 0;
        try {
          this.field_i = param1;
          this.field_k = param3;
          this.field_m = param6;
          this.field_g = param2;
          this.field_l = param5;
          this.field_j = param0;
          this.field_h = param4;
          fieldTemp$0 = ActionButtonRenderer.field_r;
          ActionButtonRenderer.field_r = ActionButtonRenderer.field_r + 1;
          this.field_p = 65535 & fieldTemp$0;
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) runtimeException), "am.<init>(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ',' + (param6 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_q = new PacketBuffer((byte[]) null);
    }
}
