/*
 * Decompiled by CFR-JS 0.4.0.
 */
class IntrusiveNode {
    long key;
    IntrusiveNode next;
    static int[] field_g;
    IntrusiveNode previous;
    static SavedLoginMethod field_j;
    static int field_f;
    static BinaryBitmapFont field_e;
    static String field_h;
    static String field_b;
    static ArgbSprite[] field_i;
    static int field_d;
    static Sprite field_m;
    static int[] field_l;

    public static void clearDeclaredStaticReferences(int param0) {
        field_e = null;
        field_h = null;
        field_i = null;
        field_b = null;
        field_l = null;
        field_j = null;
        field_g = null;
        field_m = null;
        if (param0 != 55) {
          IntrusiveNode.clearDeclaredStaticReferences(-58);
        }
    }

    final static QuickChatParameterType findQuickChatParameterType(int param0, int param1) {
        int var3 = 0;
        QuickChatParameterType[] var2;
        int var4;
        QuickChatParameterType[] var5;
        var4 = Vertigo2.field_L ? 1 : 0;
        if (param1 >= -21) {
          field_g = (int[]) null;
        }
        var5 = GzipDecompressor.getQuickChatParameterTypes(-15922);
        var2 = var5;
        for (var3 = 0; var3 < var5.length; var3++) {
          if (var5[var3].field_e == param0) {
            return var5[var3];
          }
        }
        return null;
    }

    final boolean isLinked(int param0) {
        if (param0 < 76) {
          this.next = (IntrusiveNode) null;
        }
        if (this.next != null) {
          return true;
        }
        return false;
    }

    final static int parseIntInRadix(int param0, boolean param1, CharSequence param2, boolean param3) {
        int var8 = 0;
        int stackIn_42_0 = 0;
        RuntimeException stackIn_45_0 = null;
        StringBuilder stackIn_45_1 = null;
        String stackIn_46_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var4_int = 0;
        RuntimeException var4 = null;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        var11 = Vertigo2.field_L ? 1 : 0;
        try {
          if (param0 >= 2 &&
            36 >= param0) {
            var4_int = 0;
            var5 = 0;
            var6 = 0;
            if (!param3) {
              field_b = (String) null;
            }
            var7 = param2.length();
            for (var8 = 0; var7 > var8; var8++) {
              boolean decompiledFrameRemainder0 = true;
              var9 = param2.charAt(var8);
              if ((var8 == 0) &&
                (var9 == 45)) {
                var4_int = 1;
                decompiledFrameRemainder0 = false;
              }
              if ((decompiledFrameRemainder0) && (var8 != 0 || (var9 != 43 ||
                !param1))) {
                if (48 <= var9 &&
                  var9 <= 57) {
                  var9 -= 48;
                } else if (var9 >= 65 &&
                  var9 <= 90) {
                  var9 -= 55;
                } else if (var9 >= 97 &&
                  var9 <= 122) {
                  var9 -= 87;
                } else {
                  throw new NumberFormatException();
                }
                if (param0 <= var9) {
                  throw new NumberFormatException();
                }
                if (var4_int != 0) {
                  var9 = -var9;
                }
                var10 = param0 * var6 + var9;
                if (var6 != var10 / param0) {
                  throw new NumberFormatException();
                }
                var5 = 1;
                var6 = var10;
              }
            }
            if (var5 == 0) {
              throw new NumberFormatException();
            }
            stackIn_42_0 = var6;
            return stackIn_42_0;
          }
          throw new IllegalArgumentException("" + param0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_45_0 = var4;
          stackIn_45_1 = new StringBuilder().append("li.RB(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_46_2 = "null";
          } else {
            stackIn_46_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_45_0), ((StringBuilder) (Object) stackIn_45_1).append(stackIn_46_2).append(',').append(param3).append(')').toString());
        }
    }

    final void unlink(int param0) {
        if (param0 != 2) {
          IntrusiveNode.selectLocalizedLoadingMessages(true, -15);
        }
        if (null == this.next) {
          return;
        }
        this.next.previous = this.previous;
        this.previous.next = this.next;
        this.next = null;
        this.previous = null;
    }

    final static void selectLocalizedLoadingMessages(boolean param0, int param1) {
        CanvasInputAndMusicPatchSupport.field_g = RichTextWidget.field_Q[param1];
        LoginDialogState.field_a = RangeMaskTextureFilter.field_I[param1];
        NormalMapTextureFilter.field_A = Vertigo2.field_H[param1];
        if (!param0) {
          field_d = 61;
        }
    }

    static {
        field_j = new SavedLoginMethod("email");
        field_b = "Your rating is <%0>";
        field_d = 0;
        field_f = 12;
        field_l = new int[256];
    }
}
