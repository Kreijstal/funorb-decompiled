/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class ValidationStatusWidget extends RichTextWidget {
    private FieldValidator field_S;
    private Sprite field_P;
    private int field_Q;
    private String field_R;

    final static int sampleFixedPointCosine(int param0, int param1) {
        if (param0 != 2048) {
          return -107;
        }
        param1 = param1 & 8191;
        if (4096 > param1) {
          return param1 >= 2048 ? -Cp1252AndAccountSupport.field_b[param1 - 2048] : Cp1252AndAccountSupport.field_b[2048 - param1];
        }
        return param1 >= 6144 ? Cp1252AndAccountSupport.field_b[-6144 + param1] : -Cp1252AndAccountSupport.field_b[6144 - param1];
    }

    final static void closeArchiveNetworkAndCache(int param0) {
        try {
          int var1_int = 0;
          int var3 = TrackController.field_F ? 1 : 0;
          if (SecondaryNodeDeque.field_d != null) {
            SecondaryNodeDeque.field_d.close((byte) 101);
          }
          if (param0 != 10228) {
            return;
          }
          try {
            if (TextLayout.field_a != null) {
              TextLayout.field_a.shutdown(83);
            }
            if (null != DiskCacheWorker.field_c) {
              try {
                DiskCacheWorker.field_c.close(0);
              } catch (IOException iOException) {
              }
            }
            if (LoginIdentifier.field_e != null) {
              for (var1_int = 0; var1_int < LoginIdentifier.field_e.length; var1_int++) {
                if (null != LoginIdentifier.field_e[var1_int]) {
                  try {
                    LoginIdentifier.field_e[var1_int].close(0);
                  } catch (IOException var2_ref) {
                  }
                }
              }
            }
          } catch (RuntimeException runtimeException) {
            throw LevelGrid.toClientException((Throwable) ((Object) runtimeException), "mi.I(" + param0 + ')');
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final void drawWidget(int param0, int param1, int param2, int param3) {
        String var5;
        OverlayAndLoadingStatus var6;
        TextWidgetRenderer var8;
        int var9;
        int var10;
        int var11;
        int var12;
        int var13;
        Sprite var14;
        Sprite var15;
        Sprite var16;
        OverlayAndLoadingStatus var6Lifetime1;
        var13 = TrackController.field_F ? 1 : 0;
        if (param3 != 29221) {
          return;
        }
        regionExit1: {
          regionExit2: {
            regionExit3: {
              var6 = this.field_S.getValidationStatus((byte) -61);
              if (DiskArchiveRequest.field_x != var6 &&
                var6 != AsyncRequest.field_t) {
                var5 = this.field_S.getValidationMessage(param3 ^ 19471);
                if (var5 == null) {
                  var5 = this.field_R;
                  break regionExit3;
                }
                if (!var5.equals(this.field_s)) {
                  break regionExit2;
                }
                break regionExit1;
              }
              var5 = WhirlpoolDigest.field_d;
            }
            if (var5.equals(this.field_s)) {
              break regionExit1;
            }
          }
          this.field_s = var5;
          this.rebuildHotspotBounds(true);
        }
        super.drawWidget(param0, param1, param2, param3 ^ 0);
        var6Lifetime1 = this.field_S.getValidationStatus((byte) -5);
        var8 = (TextWidgetRenderer) ((Object) this.field_y);
        var9 = param1 + this.field_p;
        var10 = var8.getTextOriginY((UiWidget) (this), param3 ^ -29188, param2) + (var8.getTextLayout((byte) 124, (UiWidget) (this)).getLayoutHeight(12323) >> 1);
        if (var6Lifetime1 != DiskArchiveRequest.field_x &&
          var6Lifetime1 != AsyncRequest.field_t) {
          if (StartupLogoModels.field_b == var6Lifetime1) {
            var16 = TrackController.field_D[2];
            var16.drawAdditiveWithIntensity(var9, var10 - (var16.field_q >> 1), 256);
          } else if (TrackController.field_G == var6Lifetime1) {
            var15 = TrackController.field_D[1];
            var15.drawAdditiveWithIntensity(var9, -(var15.field_q >> 1) + var10, 256);
          }
        } else {
          var14 = TrackController.field_D[0];
          var11 = var14.field_s << 1;
          var12 = var14.field_v << 1;
          if (null != this.field_P &&
            var11 <= this.field_P.field_t &&
            var12 <= this.field_P.field_q) {
            SecondaryNodeQueueWithCursor.pushSpriteRasterTarget((byte) 126, this.field_P);
            SoftwareRasterizer.clearRaster();
          } else {
            this.field_P = new Sprite(var11, var12);
            SecondaryNodeQueueWithCursor.pushSpriteRasterTarget((byte) -110, this.field_P);
          }
          var14.drawRotatedAbout(112, 144, var14.field_s << 4, var14.field_v << 4, -this.field_Q << 10, 4096);
          GameShell.restoreRasterState(57);
          this.field_P.drawAdditiveWithIntensity(-(var14.field_s >> 1) + var9, var10 - var14.field_v, 256);
        }
    }

    final void updatePointer(int param0, int param1, byte param2, UiWidget param3) {
        try {
          this.field_Q = this.field_Q + 1;
          super.updatePointer(param0, param1, param2, param3);
        } catch (RuntimeException runtimeException) {
          throw LevelGrid.toClientException((Throwable) ((Object) runtimeException), "mi.EA(" + param0 + ',' + param1 + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ')');
        }
    }

    final boolean takeFocus(byte param0, UiWidget param1) {
        RuntimeException var3 = null;
        UiWidget var4 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 >= -104) {
            var4 = (UiWidget) null;
            this.updatePointer(66, -39, (byte) 109, (UiWidget) null);
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_6_0 = var3;
          stackIn_6_1 = new StringBuilder().append("mi.QA(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    final String getTooltipText(int param0) {
        if (param0 == 0) {
          return null;
        }
        this.field_R = (String) null;
        return null;
    }

    ValidationStatusWidget(FieldValidator param0, String param1, int param2, int param3, int param4, int param5) {
        super(param1, SoundCache.getDefaultTextRenderer((byte) 97));
        try {
          this.field_S = param0;
          this.field_R = param1;
          this.setBounds(param5, -3050, param3, param4, param2);
        } catch (RuntimeException runtimeException) {
          throw LevelGrid.toClientException((Throwable) ((Object) runtimeException), "mi.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ')');
        }
    }

    static {
    }
}
