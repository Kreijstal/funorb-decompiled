/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class GameConnectionPhase {
    static Random field_f;
    static int field_a;
    static QuickChatParameterType field_c;
    static String field_e;
    static AccountRequestState field_h;
    static AccountServiceResult field_g;
    static int[] field_d;
    static int[] field_b;

    final static void writeAchievementSubmission(int param0, AchievementSubmission param1, int param2) {
        BitPacketBuffer var5 = null;
        int var4 = 0;
        try {
          var5 = GameOutputPacketState.field_b;
          if (param0 > -121) {
            field_h = (AccountRequestState) null;
          }
          var5.writeCipheredByte(param2, 92);
          var5.position = var5.position + 1;
          var4 = var5.position;
          var5.writeByte(1, -125);
          var5.writeByte(param1.field_h, -85);
          var5.writeByte(param1.field_i, -69);
          var5.writeInt(param1.field_m, -1);
          var5.writeInt(param1.field_n, -1);
          var5.writeInt(param1.field_k, -1);
          var5.writeInt(param1.field_f, -1);
          var5.appendCrc32(-18951, var4);
          var5.backpatchByteLength((byte) -77, -var4 + var5.position);
        } catch (RuntimeException runtimeException) {
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) runtimeException), "tl.B(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    final static int pollAccountDialogInput(int param0, int param1, boolean param2, byte param3) {
        int var4 = 14 % ((1 - param3) / 43);
        return DefenceGameView.pollAccountDialogInput((byte) -97);
    }

    final static boolean isAppletStartupMarkerSet(java.applet.Applet param0, int param1) {
        try {
          int var5 = 0;
          String var2 = null;
          String var3 = null;
          String[] var4 = null;
          int var6 = 0;
          int var7 = 0;
          boolean stackIn_20_0 = false;
          RuntimeException stackIn_23_0 = null;
          StringBuilder stackIn_23_1 = null;
          String stackIn_24_2 = null;
          Throwable decompiledCaughtException = null;
          Throwable var2_ref = null;
          RuntimeException var2_ref2 = null;
          var7 = OrbDefence.field_D ? 1 : 0;
          try {
            if (MeshMaterial.field_b) {
              return true;
            }
            try {
              var2 = "tuhstatbut";
              var3 = (String) (JavaScriptBridge.callWithoutArguments(-31183, "getcookies", param0));
              var4 = NanoFrameTimer.splitOnCharacter(param1 ^ -90, ';', var3);
              if (param1 != 61) {
                return false;
              }
              for (var5 = 0; var5 < var4.length; var5++) {
                var6 = var4[var5].indexOf('=');
                if (var6 >= 0 &&
                  var4[var5].substring(0, var6).trim().equals(var2)) {
                  return true;
                }
              }
            } catch (java.lang.Throwable decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var2_ref = decompiledCaughtException;
            }
            stackIn_20_0 = (param0.getParameter("tuhstatbut") != null);
            return stackIn_20_0;
          } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var2_ref2 = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_23_0 = var2_ref2;
            stackIn_23_1 = new StringBuilder().append("tl.G(");
            if (param0 == null) {
              stackIn_24_2 = "null";
            } else {
              stackIn_24_2 = "{...}";
            }
            throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) stackIn_23_0), ((StringBuilder) (Object) stackIn_23_1).append(stackIn_24_2).append(',').append(param1).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final boolean acceptsGameConnectionTraffic(byte param0) {
        boolean stackIn_8_0 = false;
        if (param0 != 74) {
          this.acceptsGameConnectionTraffic((byte) -102);
        }
        stackIn_8_0 = (this == Bzip2State.field_m) || (this == SharedInterfaceResources.field_e) || (Bzip2State.field_r == this);
        return stackIn_8_0;
    }

    public final String toString() {
        throw new IllegalStateException();
    }

    final static void openSubscriptionPage(byte param0, java.applet.Applet param1) {
        try {
          java.net.URL var2 = null;
          RuntimeException stackIn_8_0 = null;
          StringBuilder stackIn_8_1 = null;
          String stackIn_9_2 = null;
          Throwable decompiledCaughtException = null;
          Exception var2_ref = null;
          RuntimeException var2_ref2 = null;
          try {
            try {
              if (param0 != -102) {
                field_a = 43;
              }
              var2 = new java.net.URL(param1.getCodeBase(), "subscribe.ws");
              param1.getAppletContext().showDocument(DefenceRun.applyAppletSessionSettingsToUrl(param1, var2, param0 ^ -3), "_top");
            } catch (java.lang.Exception decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var2_ref = (Exception) (Object) decompiledCaughtException;
              var2_ref.printStackTrace();
            }
            return;
          } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var2_ref2 = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_8_0 = var2_ref2;
            stackIn_8_1 = new StringBuilder().append("tl.E(").append(param0).append(',');
            if (param1 == null) {
              stackIn_9_2 = "null";
            } else {
              stackIn_9_2 = "{...}";
            }
            throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    public static void clearStaticReferences(int param0) {
        field_b = null;
        field_e = null;
        field_d = null;
        field_f = null;
        if (param0 >= -88) {
          field_e = (String) null;
        }
        field_h = null;
        field_g = null;
        field_c = null;
    }

    final static void ensureRankingRowCapacity(int param0, int param1, int param2) {
        if (param1 != 12105912) {
          field_b = (int[]) null;
        }
        if (ValidationStatusWidget.field_U == null ||
          !(param0 <= ValidationStatusWidget.field_U.length)) {
          ValidationStatusWidget.field_U = new int[param0 * 2];
        }
        if (null == field_d ||
          !(field_d.length >= param0)) {
          field_d = new int[param0 * 2];
        }
        if (null == DiskCacheWorker.field_g ||
          !(param0 <= DiskCacheWorker.field_g.length)) {
          DiskCacheWorker.field_g = new int[param0 * 2];
        }
        if (null == GameSocketAndNoticeTextSupport.field_f ||
          !(GameSocketAndNoticeTextSupport.field_f.length >= param0)) {
          GameSocketAndNoticeTextSupport.field_f = new int[param0 * 2];
        }
        if (null == RasterColorAndConnectionSupport.field_b ||
          !(param0 <= RasterColorAndConnectionSupport.field_b.length)) {
          RasterColorAndConnectionSupport.field_b = new int[param0 * 2];
        }
        if (MenuPageTransitionSupport.field_c == null ||
          !(param0 <= MenuPageTransitionSupport.field_c.length)) {
          MenuPageTransitionSupport.field_c = new int[param0 * 2];
        }
        if (AccountNameAvailabilityValidator.field_o == null ||
          !(AccountNameAvailabilityValidator.field_o.length >= param2 + param0)) {
          AccountNameAvailabilityValidator.field_o = new int[(param2 + param0) * 2];
        }
        if (null == FrameClockAndArchiveSupport.field_c ||
          !(FrameClockAndArchiveSupport.field_c.length >= param0)) {
          FrameClockAndArchiveSupport.field_c = new boolean[param0 * 2];
        }
        KeyboardListener.field_a = 2147483647;
        ArchiveProvider.field_d = -2147483648;
        ClientResourceSupport.field_e = 2147483647;
        TimedIncomingPacket.field_j = -2147483648;
        MusicPatchEnvelope.field_d = 0;
    }

    final static void resetFeatureFlags(int param0) {
        FrameClockAndArchiveSupport.field_e = 0;
        if (param0 < 93) {
          field_g = (AccountServiceResult) null;
        }
    }

    final static void drawBeveledWidgetFrame(int param0, int param1, int param2, int param3, int param4) {
        int var5_int = 0;
        int var6 = 0;
        int var8 = 0;
        int var9 = 0;
        int var7 = 0;
        int var10 = OrbDefence.field_D ? 1 : 0;
        int var7Lifetime1;
        try {
          SoftwareRasterizer.drawHorizontalLine(param2, param1, param3 + 1, 10000536);
          SoftwareRasterizer.drawHorizontalLine(param2, param1 + param0, param3 + 1, 12105912);
          var5_int = 1;
          var6 = param0;
          if (var5_int + param1 < SoftwareRasterizer.field_d) {
            var5_int = -param1 + SoftwareRasterizer.field_d;
          }
          if (!(var6 + param1 <= SoftwareRasterizer.field_a)) {
            var6 = -param1 + SoftwareRasterizer.field_a;
          }
          for (var7 = var5_int; var7 < var6; var7++) {
            var8 = 152 + var7 * 48 / param0;
            var9 = var8 << 16 | var8 << 8 | var8;
            SoftwareRasterizer.field_b[(var7 + param1) * SoftwareRasterizer.field_f + param2] = var9;
            SoftwareRasterizer.field_b[param3 + SoftwareRasterizer.field_f * (param1 + var7) + param2] = var9;
          }
          var7Lifetime1 = -80 % ((85 - param4) / 33);
        } catch (RuntimeException runtimeException) {
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) runtimeException), "tl.D(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ')');
        }
    }

    static {
        field_f = new Random();
        field_c = new QuickChatParameterType(7, 0, 1, 1);
        field_h = new AccountRequestState();
    }
}
