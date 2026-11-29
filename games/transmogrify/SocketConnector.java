/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

abstract class SocketConnector {
    static InputValidationIssue field_d;
    int field_e;
    static IntrusiveDeque field_b;
    static int[] field_c;
    String field_a;

    final static void setSoundEffectVolume(int param0, int param1) {
        SoundPlaybackNode var2 = null;
        int var3 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2_ref = null;
        SoundPlaybackNode var2Lifetime1;
        var3 = Transmogrify.field_A ? 1 : 0;
        try {
          MusicPatchNode.field_g = param0;
          var2 = (SoundPlaybackNode) (AccountInputAndLoginState.field_f.beginForward((byte) -95));
          while (var2 != null) {
            if (!var2.field_i.isLinked(param1 - 9948)) {
              var2.unlink(param1 - 9951);
            } else {
              var2.field_j.setVolume(128 + var2.field_k * MusicPatchNode.field_g >> 8);
            }
            var2 = (SoundPlaybackNode) (AccountInputAndLoginState.field_f.nextForward(true));
          }
          if (param1 != 9956) {
            SocketConnector.drawModalBackdrop(true, true, 47);
          }
          if (null != PasswordFieldPainter.field_q) {
            var2Lifetime1 = (SoundPlaybackNode) (PasswordFieldPainter.field_q.beginForward((byte) -95));
            while (var2Lifetime1 != null) {
              if (var2Lifetime1.field_i.isLinked(8)) {
                var2Lifetime1.field_j.setVolume(128 + var2Lifetime1.field_k * MusicPatchNode.field_g >> 8);
              } else {
                var2Lifetime1.unlink(5);
              }
              var2Lifetime1 = (SoundPlaybackNode) (PasswordFieldPainter.field_q.nextForward(true));
            }
            return;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) var2_ref), "ec.M(" + param0 + ',' + param1 + ')');
        }
    }

    public static void clearStaticReferences(int param0) {
        field_c = null;
        field_d = null;
        if (param0 != 0) {
          field_c = (int[]) null;
          field_b = null;
          return;
        }
        field_b = null;
    }

    final static void drawModalBackdrop(boolean param0, boolean param1, int param2) {
        int var3 = 0;
        int var3Lifetime1;
        if (!param0) {
          SoftwareRasterizer.clearRaster();
          LoginMethod.drawRootWidgetTree(-75, param0);
          var3 = 119 % ((-73 - param2) / 42);
          return;
        }
        SoftwareRasterizer.fillRectangleAlpha(0, 0, SoftwareRasterizer.field_c, SoftwareRasterizer.field_g, 0, 192);
        LoginMethod.drawRootWidgetTree(-75, param0);
        var3Lifetime1 = 119 % ((-73 - param2) / 42);
    }

    final static PcmSample copyAudioSampleRange(int param0, int param1, int param2, PcmSample param3) {
        PcmSample var4 = null;
        RuntimeException var4_ref = null;
        PcmSample stackIn_1_0 = null;
        RuntimeException stackIn_4_0 = null;
        StringBuilder stackIn_4_1 = null;
        String stackIn_5_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var4 = new PcmSample(param3.field_h, -param2 + param0);
          ArrayBlockSupport.copyByteRange(param3.field_l, param2, var4.field_l, param1, var4.field_l.length);
          stackIn_1_0 = var4;
          return stackIn_1_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4_ref = decompiledCaughtException;
          stackIn_4_0 = var4_ref;
          stackIn_4_1 = new StringBuilder().append("ec.G(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_5_2 = "null";
          } else {
            stackIn_5_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_4_0), ((StringBuilder) (Object) stackIn_4_1).append(stackIn_5_2).append(')').toString());
        }
    }

    abstract java.net.Socket openSocket(int param0) throws IOException;

    final static ResourceArchive openStartupArchive(boolean param0, byte param1, int param2, int param3, boolean param4) {
        if (param1 == 77) {
          return ArchiveAndClientRequestSupport.openCachedArchive(-26159, param4, param0, false, param2, param3);
        }
        SocketConnector.openStartupArchive(true, (byte) 79, -120, 125, true);
        return ArchiveAndClientRequestSupport.openCachedArchive(-26159, param4, param0, false, param2, param3);
    }

    final static void openAccountLoginPanel(String param0, int param1, String param2) {
        try {
          if (null != SecondaryNodeDequeIterator.field_d) {
            SecondaryNodeDequeIterator.field_d.closeDialog(77);
          }
          AppletLinksAndLoginPanel.field_a = new LoginPanel(param0, param2, false, true, true);
          int var3_int = -114 / ((57 - param1) / 56);
          LogoPoseCalculator.field_d.replaceContent(-88, AppletLinksAndLoginPanel.field_a);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) runtimeException), "ec.K(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    final java.net.Socket openDirectSocket(int param0) throws IOException {
        if (param0 == -9008) {
          return new java.net.Socket(this.field_a, this.field_e);
        }
        field_c = (int[]) null;
        return new java.net.Socket(this.field_a, this.field_e);
    }

    static {
        field_d = new InputValidationIssue();
        field_c = new int[8192];
        field_b = new IntrusiveDeque();
    }
}
