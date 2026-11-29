/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class DialWidget extends InteractiveWidget {
    int field_B;
    int field_H;
    int field_A;
    int field_G;
    static LoginCredentialType field_I;
    int field_C;
    static String[] field_F;
    int field_D;

    final static MenuTheme getTooltipTheme(byte param0) {
        int var1 = 0;
        int var1Lifetime1;
        if (null != GameApplet.field_i) {
          var1 = 40 / ((param0 - 72) / 54);
          return GameApplet.field_i;
        }
        GameApplet.field_i = new MenuTheme();
        GameApplet.field_i.initializeMenuTheme(-71, MenuTheme.field_h);
        GameApplet.field_i.field_n = 2763306;
        GameApplet.field_i.field_c = 6;
        GameApplet.field_i.field_e = 4;
        GameApplet.field_i.field_l = 0;
        GameApplet.field_i.field_j = 14;
        GameApplet.field_i.field_m = MenuSelectionInput.field_i;
        GameApplet.field_i.field_g = 7697781;
        GameApplet.field_i.field_i = 5;
        var1Lifetime1 = 40 / ((param0 - 72) / 54);
        return GameApplet.field_i;
    }

    public static void clearStaticReferences(int param0) {
        if (param0 != 43) {
          return;
        }
        field_F = null;
        field_I = null;
    }

    final boolean pointerPressed(int param0, int param1, UiWidget param2, int param3, int param4, int param5, int param6) {
        RuntimeException stackIn_24_0 = null;
        StringBuilder stackIn_24_1 = null;
        String stackIn_25_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var8_int = 0;
        RuntimeException var8 = null;
        int var9 = 0;
        double var10 = 0.0;
        int var12 = 0;
        var12 = Transmogrify.field_A ? 1 : 0;
        try {
          if (!super.pointerPressed(param0, param1, param2, param3, param4 ^ 0, param5, param6)) {
            if (param4 == -30386) {
              return false;
            }
            return true;
          }
          var8_int = -this.field_H - param3 - (this.field_p - param0);
          var9 = param5 + (-this.field_G - param6 - this.field_n);
          if (var8_int * var8_int + var9 * var9 >= this.field_A * this.field_A) {
            return true;
          }
          var10 = Math.atan2((double)var9, (double)var8_int) - ArchiveProvider.field_d;
          if (!(0.0 > var10)) {
            if (0.0 < var10) {
              var10 = var10 + 3.141592653589793 / (double)this.field_C;
            }
          } else {
            var10 = var10 - 3.141592653589793 / (double)this.field_C;
          }
          this.field_B = (int)((double)this.field_C * var10 / 6.283185307179586);
          while (this.field_B >= this.field_C) {
            this.field_B = this.field_B - this.field_C;
          }
          while (this.field_B < 0) {
            this.field_B = this.field_B + this.field_C;
          }
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var8 = decompiledCaughtException;
          stackIn_24_0 = var8;
          stackIn_24_1 = new StringBuilder().append("wh.O(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_25_2 = "null";
          } else {
            stackIn_25_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_24_0), ((StringBuilder) (Object) stackIn_24_1).append(stackIn_25_2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(',').append(param6).append(')').toString());
        }
    }

    final static void mapPunctuationKeys(byte param0) {
        SocketArchiveNetworkClient.field_w[46] = 72;
        SocketArchiveNetworkClient.field_w[61] = 27;
        SocketArchiveNetworkClient.field_w[91] = 42;
        SocketArchiveNetworkClient.field_w[59] = 57;
        SocketArchiveNetworkClient.field_w[44] = 71;
        SocketArchiveNetworkClient.field_w[47] = 73;
        SocketArchiveNetworkClient.field_w[45] = 26;
        SocketArchiveNetworkClient.field_w[192] = 28;
        SocketArchiveNetworkClient.field_w[520] = 59;
        SocketArchiveNetworkClient.field_w[222] = 58;
        int var1 = 17 / ((param0 - 2) / 42);
        SocketArchiveNetworkClient.field_w[92] = 74;
        SocketArchiveNetworkClient.field_w[93] = 43;
    }

    final static void returnLastTileToRack(byte param0) {
        int var2 = 0;
        LetterTile dupTemp$1 = null;
        Object var1 = null;
        int var3 = 0;
        RuntimeException decompiledCaughtException = null;
        var3 = Transmogrify.field_A ? 1 : 0;
        try {
          var1 = null;
          if (param0 != 104) {
            DialWidget.clearStaticReferences(86);
          }
          for (var2 = 11; var2 >= 0; var2--) {
            dupTemp$1 = SoundPlaybackNode.submissionRack.tiles[var2];
            var1 = dupTemp$1;
            if (dupTemp$1 == null) {
              continue;
            }
            break;
          }
          TextLayoutAndTileSupport.returnTileToRack((LetterTile) (var1), 67);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw ClientExceptionFactory.wrapClientException((Throwable) (var1), "wh.C(" + param0 + ')');
        }
    }

    private DialWidget() throws Throwable {
        throw new Error();
    }

    static {
        field_I = new LoginCredentialType(3);
    }
}
