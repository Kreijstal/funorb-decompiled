/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class SpriteBackedWidgetStyle {
    static int field_e;
    static String field_m;
    static String field_i;
    static int field_a;
    Sprite field_k;
    private int field_g;
    private boolean field_c;
    private int field_l;
    private int field_d;
    Sprite[] field_j;
    static PcmSample[] field_b;
    private int field_h;
    private int field_n;
    static QuickChatPhraseLoader field_f;

    public static void clearStaticReferences(byte param0) {
        field_m = null;
        field_i = null;
        field_b = null;
        field_f = null;
        if (param0 <= 105) {
          field_f = (QuickChatPhraseLoader) null;
        }
    }

    final SpriteBackedWidgetStyle setResolveBaseStyle(int param0, boolean param1) {
        if (param0 == 0) {
          this.field_c = param1 ? true : false;
          return this;
        }
        this.withStyleColor(-88, 84);
        this.field_c = param1 ? true : false;
        return this;
    }

    final SpriteBackedWidgetStyle setTextTopInset(int param0, int param1) {
        int var3 = 105 % ((param1 + 18) / 45);
        this.field_l = param0;
        return this;
    }

    final static boolean fillIncomingPacketBuffer(int param0, int param1) {
        try {
          int var2_int = 0;
          IOException var2 = null;
          Throwable decompiledCaughtException = null;
          if (AlphaWidgetContainer.field_N.position >= param1) {
            return true;
          }
          if (MouseWheelInput.field_d == null) {
            return false;
          }
          try {
            if (param0 < 35) {
              SpriteBackedWidgetStyle.fillIncomingPacketBuffer(-65, -12);
            }
            var2_int = MouseWheelInput.field_d.availableBytes(-30119);
            if (var2_int <= 0) {
              if (0 > var2_int) {
                ClientClockAndMusicLoadingText.closeActiveGameConnection(false);
                return false;
              }
              if (30000L >= GameApplet.getElapsedClientMillis(-1)) {
                return false;
              }
              ClientClockAndMusicLoadingText.closeActiveGameConnection(false);
              return false;
            }
            if (param1 - AlphaWidgetContainer.field_N.position < var2_int) {
              var2_int = param1 - AlphaWidgetContainer.field_N.position;
            }
            MouseWheelInput.field_d.readFully((byte) 59, AlphaWidgetContainer.field_N.position, var2_int, AlphaWidgetContainer.field_N.payload);
            DiskArchiveRequest.field_y = ClientClockAndMusicLoadingText.correctedCurrentTimeMillis(1);
            AlphaWidgetContainer.field_N.position = AlphaWidgetContainer.field_N.position + var2_int;
            if (AlphaWidgetContainer.field_N.position < param1) {
              return false;
            }
            AlphaWidgetContainer.field_N.position = 0;
            return true;
          } catch (java.io.IOException decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var2 = (IOException) (Object) decompiledCaughtException;
            ClientClockAndMusicLoadingText.closeActiveGameConnection(false);
            return false;
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final void applyStyleOverrides(SpriteBackedWidgetStyle param0, int param1, UiWidget param2, int param3, int param4, StatefulWidgetTheme param5) {
        RuntimeException var7 = null;
        RuntimeException stackIn_21_0 = null;
        StringBuilder stackIn_21_1 = null;
        String stackIn_22_2 = null;
        StringBuilder stackIn_24_1 = null;
        String stackIn_25_2 = null;
        StringBuilder stackIn_27_1 = null;
        String stackIn_28_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (this.field_c) {
            param0.paintWidgetStyle(90, param4, param1, param5, param2);
            param0.resetStyleValues(36);
          }
          if (null != this.field_k) {
            param0.field_k = this.field_k;
          }
          if (this.field_l != -2147483648) {
            param0.field_l = this.field_l;
          }
          if (-1 <= this.field_d) {
            param0.field_d = this.field_d;
          }
          if (param3 != this.field_g) {
            param0.field_g = this.field_g;
          }
          if (this.field_n >= -1) {
            param0.field_n = this.field_n;
          }
          if (this.field_h != -2147483648) {
            param0.field_h = this.field_h;
          }
          if (this.field_j == null) {
            return;
          }
          param0.field_j = this.field_j;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7 = decompiledCaughtException;
          stackIn_21_0 = var7;
          stackIn_21_1 = new StringBuilder().append("bf.C(");
          if (param0 == null) {
            stackIn_22_2 = "null";
          } else {
            stackIn_22_2 = "{...}";
          }
          stackIn_24_1 = ((StringBuilder) (Object) stackIn_21_1).append(stackIn_22_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_25_2 = "null";
          } else {
            stackIn_25_2 = "{...}";
          }
          stackIn_27_1 = ((StringBuilder) (Object) stackIn_24_1).append(stackIn_25_2).append(',').append(param3).append(',').append(param4).append(',');
          if (param5 == null) {
            stackIn_28_2 = "null";
          } else {
            stackIn_28_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_21_0), ((StringBuilder) (Object) stackIn_27_1).append(stackIn_28_2).append(')').toString());
        }
    }

    final SpriteBackedWidgetStyle setTextColor(int param0, int param1) {
        this.field_n = param0;
        if (param1 != 256) {
          this.resetStyleValues(-114);
          return this;
        }
        return this;
    }

    final static int getOverlayContentWidth(byte param0) {
        if (param0 > -34) {
          return -84;
        }
        return -ValidationStatusWidget.field_ab + GameApplet.field_h;
    }

    final SpriteBackedWidgetStyle withStyleColor(int param0, int param1) {
        this.field_d = param1;
        if (param0 > -114) {
          SpriteBackedWidgetStyle var4 = (SpriteBackedWidgetStyle) null;
          this.copyStyleTo((SpriteBackedWidgetStyle) null, 56);
          return this;
        }
        return this;
    }

    final void paintWidgetStyle(int param0, int param1, int param2, StatefulWidgetTheme param3, UiWidget param4) {
        BitmapFont stackIn_18_0 = null;
        String stackIn_18_1 = null;
        int stackIn_19_2 = 0;
        int stackIn_21_2;
        int stackIn_21_3;
        int stackIn_21_4;
        int stackIn_22_5 = 0;
        int stackIn_24_3;
        int stackIn_24_4;
        int stackIn_24_5;
        int stackIn_24_6;
        int stackIn_24_7;
        int stackIn_25_8;
        RuntimeException stackIn_31_0 = null;
        StringBuilder stackIn_31_1 = null;
        String stackIn_32_2 = null;
        StringBuilder stackIn_34_1 = null;
        String stackIn_35_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var6_int = 0;
        String var6 = null;
        RuntimeException var6_ref = null;
        int var7 = 0;
        try {
          DisplayMode.drawNineSliceFrame(param4.field_t, param4.field_x, param2 + param4.field_m, this.field_j, param1 + param4.field_j, 2);
          if (null != this.field_k) {
            var6_int = param2 + (param4.field_m + this.field_l);
            if (1 == param3.field_g) {
              var6_int = var6_int + (param4.field_t - this.field_k.field_q) / 2;
            }
            var7 = param1 - (-param4.field_j - this.field_h);
            if (param3.field_b == 1) {
              var7 = var7 + (-this.field_k.field_r + param4.field_x) / 2;
            }
            if (2 == param3.field_g) {
              var6_int = var6_int + (param4.field_t - this.field_k.field_q);
            }
            if (2 == param3.field_b) {
              var7 = var7 + (param4.field_x - this.field_k.field_r);
            }
            this.field_k.draw(var6_int, var7);
          }
          var6 = param3.resolveDisplayText(param4, 0);
          if (var6 != null &&
            param3.field_l != null &&
            this.field_d >= 0) {
            stackIn_18_0 = param3.field_l;
            stackIn_18_1 = var6;
            if (this.field_l == -2147483648) {
              stackIn_19_2 = 0;
            } else {
              stackIn_19_2 = this.field_l;
            }
            stackIn_21_2 = stackIn_19_2 + (param3.field_a + param2 + param4.field_m);
            stackIn_21_3 = param3.field_d;
            stackIn_21_4 = param4.field_j + param1;
            if (-2147483648 != this.field_h) {
              stackIn_22_5 = this.field_h;
            } else {
              stackIn_22_5 = 0;
            }
            stackIn_24_3 = stackIn_21_3 + (stackIn_21_4 + stackIn_22_5);
            stackIn_24_4 = -param3.field_n + (param4.field_t - param3.field_a);
            stackIn_24_5 = -param3.field_j + (-param3.field_d + param4.field_x);
            stackIn_24_6 = this.field_d;
            stackIn_24_7 = this.field_n;
            if (this.field_g != -2147483648) {
              stackIn_25_8 = this.field_g;
            } else {
              stackIn_25_8 = 256;
            }
            ((BitmapFont) (Object) stackIn_18_0).drawParagraphAlpha(stackIn_18_1, stackIn_21_2, stackIn_24_3, stackIn_24_4, stackIn_24_5, stackIn_24_6, stackIn_24_7, stackIn_25_8, param3.field_g, param3.field_b, param3.field_f);
          }
          if (param0 > 45) {
            return;
          }
          this.setTextColor(-35, 3);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6_ref = decompiledCaughtException;
          stackIn_31_0 = var6_ref;
          stackIn_31_1 = new StringBuilder().append("bf.B(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_32_2 = "null";
          } else {
            stackIn_32_2 = "{...}";
          }
          stackIn_34_1 = ((StringBuilder) (Object) stackIn_31_1).append(stackIn_32_2).append(',');
          if (param4 == null) {
            stackIn_35_2 = "null";
          } else {
            stackIn_35_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_31_0), ((StringBuilder) (Object) stackIn_34_1).append(stackIn_35_2).append(')').toString());
        }
    }

    final SpriteBackedWidgetStyle setFrameSprites(Sprite[] param0, byte param1) {
        RuntimeException var3 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          this.field_j = param0;
          if (param1 != 119) {
            field_i = (String) null;
          }
          return this;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_6_0 = var3;
          stackIn_6_1 = new StringBuilder().append("bf.L(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(')').toString());
        }
    }

    final SpriteBackedWidgetStyle setTextLeftInset(int param0, byte param1) {
        if (param1 < 59) {
          return (SpriteBackedWidgetStyle) null;
        }
        this.field_h = param0;
        return this;
    }

    final void resetStyleValues(int param0) {
        this.field_l = 0;
        this.field_h = 0;
        if (param0 == 36) {
          this.field_d = 0;
          this.field_g = 256;
          this.field_k = null;
          this.field_n = -1;
          this.field_j = null;
          return;
        }
        field_b = (PcmSample[]) null;
        this.field_d = 0;
        this.field_g = 256;
        this.field_k = null;
        this.field_n = -1;
        this.field_j = null;
    }

    SpriteBackedWidgetStyle() {
        this.field_l = -2147483648;
        this.field_k = null;
        this.field_d = -2;
        this.field_h = -2147483648;
        this.field_j = null;
        this.field_n = -2;
        this.field_g = -2147483648;
        this.field_c = false;
    }

    final void copyStyleTo(SpriteBackedWidgetStyle param0, int param1) {
        try {
          param0.field_k = this.field_k;
          param0.field_j = this.field_j;
          param0.field_h = this.field_h;
          param0.field_d = this.field_d;
          if (param1 != 2) {
            UiWidget var4 = (UiWidget) null;
            this.paintWidgetStyle(-90, 43, 73, (StatefulWidgetTheme) null, (UiWidget) null);
          }
          param0.field_l = this.field_l;
          param0.field_g = this.field_g;
          param0.field_n = this.field_n;
          param0.field_c = this.field_c;
        } catch (RuntimeException runtimeException) {
          throw MusicPatch.wrapClientException((Throwable) ((Object) runtimeException), "bf.E(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    static {
        field_a = -1;
        field_b = new PcmSample[36];
        field_m = "You have 1 unread message!";
    }
}
