/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class StatefulWidgetTheme extends DefaultTextWidgetRenderer {
    private SpriteBackedWidgetStyle[] field_s;
    static String field_q;
    static IndexedSprite[] field_u;
    static int[] field_r;
    private SpriteBackedWidgetStyle field_t;
    static FullscreenAndMenuSpriteState field_w;
    static int field_v;

    final void setStateFrameSprites(int param0, int param1, Sprite[] param2) {
        int var4_int = 0;
        try {
          var4_int = param1;
          if (null == this.field_s[var4_int]) {
            this.field_s[var4_int] = new SpriteBackedWidgetStyle();
          }
          if (param0 != 4) {
            field_u = (IndexedSprite[]) null;
          }
          this.field_s[param1].field_c = param2;
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "w.M(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    public final void paintWidget(int param0, boolean param1, int param2, int param3, UiWidget param4) {
        UiWidget stackIn_3_0 = null;
        RuntimeException stackIn_29_0 = null;
        StringBuilder stackIn_29_1 = null;
        String stackIn_30_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var6 = null;
        int var7 = 0;
        SpriteBackedWidgetStyle var8 = null;
        SpriteBackedWidgetStyle var10 = null;
        InteractiveWidget var11 = null;
        SpriteBackedWidgetStyle var12 = null;
        SpriteBackedWidgetStyle var13 = null;
        SpriteBackedWidgetStyle var14 = null;
        SpriteBackedWidgetStyle var15 = null;
        try {
          if (!(param4 instanceof InteractiveWidget)) {
            stackIn_3_0 = null;
          } else {
            stackIn_3_0 = (UiWidget) (param4);
          }
          var11 = (InteractiveWidget) (stackIn_3_0);
          AlternateUsernameLoginCredentials.pushRasterClip(true, param4.field_f + param4.field_j + param3, param0 + param4.field_s, param3 + param4.field_j, param4.field_i + (param4.field_s + param0));
          if (var11 != null) {
            param1 = param1 & var11.field_u;
          }
          var7 = 121 / ((param2 - 2) / 54);
          var8 = this.field_s[0];
          this.field_t.resetStyleDefaults(30644);
          var8.applyStyleOverrides(this.field_t, param0, param3, param4, -1, this);
          if (var11 != null) {
            if (var11.field_z) {
              var12 = this.field_s[1];
              if (var12 != null) {
                var12.applyStyleOverrides(this.field_t, param0, param3, param4, -1, this);
              }
            }
            if (var11.field_h) {
              var13 = this.field_s[3];
              if (var11.field_l != 0 &&
                var13 != null) {
                var13.applyStyleOverrides(this.field_t, param0, param3, param4, -1, this);
              } else {
                var10 = this.field_s[2];
                if (var10 != null) {
                  var10.applyStyleOverrides(this.field_t, param0, param3, param4, -1, this);
                }
              }
            }
          }
          if (param4.isFocused(true)) {
            var14 = this.field_s[5];
            if (var14 != null) {
              var14.applyStyleOverrides(this.field_t, param0, param3, param4, -1, this);
            }
          }
          if (!param1) {
            var15 = this.field_s[4];
            if (var15 != null) {
              var15.applyStyleOverrides(this.field_t, param0, param3, param4, -1, this);
            }
          }
          this.field_t.drawWidgetAppearance(param0, 56, param3, this, param4);
          AchievementUnlockNotice.popRasterTarget(-107);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_29_0 = var6;
          stackIn_29_1 = new StringBuilder().append("w.L(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_30_2 = "null";
          } else {
            stackIn_30_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_29_0), ((StringBuilder) (Object) stackIn_29_1).append(stackIn_30_2).append(')').toString());
        }
    }

    final SpriteBackedWidgetStyle createStateStyle(int param0, byte param1) {
        if (param1 != -76) {
          StatefulWidgetTheme.clearStaticReferences(-56);
        }
        SpriteBackedWidgetStyle dupTemp$0 = new SpriteBackedWidgetStyle();
        this.field_s[param0] = dupTemp$0;
        return dupTemp$0;
    }

    private final void copyStatefulStyleTo(int param0, StatefulWidgetTheme param1, boolean param2) {
        int var4_int = 0;
        SpriteBackedWidgetStyle dupTemp$0 = null;
        SpriteBackedWidgetStyle stackIn_11_0 = null;
        SpriteBackedWidgetStyle stackIn_12_1 = null;
        RuntimeException stackIn_17_0 = null;
        StringBuilder stackIn_17_1 = null;
        String stackIn_18_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var4 = null;
        SpriteBackedWidgetStyle var5 = null;
        SpriteBackedWidgetStyle var6 = null;
        int var7 = 0;
        Sprite var8 = null;
        var7 = StarCannon.field_A;
        try {
          super.copyStyleTo(-71, param1);
          if (param0 != 6) {
            var8 = (Sprite) null;
            this.setSharedContentSprite(77, (Sprite) null);
          }
          if (param2) {
            for (var4_int = 0; var4_int < 6; var4_int++) {
              var5 = this.field_s[var4_int];
              if (var5 != null) {
                var6 = param1.field_s[var4_int];
                stackIn_11_0 = var5;
                if (var6 == null) {
                  dupTemp$0 = new SpriteBackedWidgetStyle();
                  param1.field_s[var4_int] = dupTemp$0;
                  stackIn_12_1 = dupTemp$0;
                } else {
                  stackIn_12_1 = var6;
                }
                ((SpriteBackedWidgetStyle) (Object) stackIn_11_0).copyStyleTo(stackIn_12_1, -2147483648);
              } else {
                param1.field_s[var4_int] = null;
              }
            }
            return;
          }
          ArrayBlockSupport.copyObjectRange(this.field_s, 0, param1.field_s, 0, 6);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_17_0 = var4;
          stackIn_17_1 = new StringBuilder().append("w.FA(").append(param0).append(',');
          if (param1 == null) {
            stackIn_18_2 = "null";
          } else {
            stackIn_18_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_17_0), ((StringBuilder) (Object) stackIn_17_1).append(stackIn_18_2).append(',').append(param2).append(')').toString());
        }
    }

    StatefulWidgetTheme(StatefulWidgetTheme param0, boolean param1) {
        this();
        try {
          param0.copyStatefulStyleTo(6, this, param1);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "w.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    public static void clearStaticReferences(int param0) {
        if (param0 != 3) {
          return;
        }
        field_w = null;
        field_r = null;
        field_u = null;
        field_q = null;
    }

    final static void finishConnectionAttempt(byte param0) {
        int var1 = 0;
        if (param0 != 14) {
          return;
        }
        LoginCredentialType.field_c = false;
        WidgetThemeAndAccountAlphabet.field_n = null;
        if (!ModalDialogHost.field_x) {
          var1 = RegistrationAgreementPane.field_F;
          if (var1 > 0) {
            if (var1 == 1) {
              WidgetThemeAndAccountAlphabet.field_n = ArchiveDataAndUnreadMessageState.field_j;
            } else {
              WidgetThemeAndAccountAlphabet.field_n = ChatRecordAndNameSuggestionText.substituteIndexedPlaceholders(InteractiveWidget.field_x, 127, new String[]{Integer.toString(var1)});
            }
            WidgetThemeAndAccountAlphabet.field_n = LoginPanel.concatenateText(true, new CharSequence[]{(CharSequence) ((Object) WidgetThemeAndAccountAlphabet.field_n), (CharSequence) ((Object) "<br>"), (CharSequence) ((Object) BufferedSocket.field_f)});
          }
          StripedProgressWidget.field_G.closeDialog(3);
          EventQueueAndGameDataSupport.showConnectionProgressDialog(-101);
        } else {
          StripedProgressWidget.field_G.showConnectionFailure(param0 + 109);
        }
    }

    public StatefulWidgetTheme() {
        this.field_s = new SpriteBackedWidgetStyle[6];
        this.field_t = new SpriteBackedWidgetStyle();
        SpriteBackedWidgetStyle dupTemp$0 = new SpriteBackedWidgetStyle();
        this.field_s[0] = dupTemp$0;
        SpriteBackedWidgetStyle var1 = dupTemp$0;
        var1.resetStyleDefaults(30644);
    }

    final static void showLoadingProgressDialog(String param0, byte param1, boolean param2, float param3) {
        if (param1 != 86) {
          return;
        }
        try {
          if (GrowableIntArray.field_f == null) {
            GrowableIntArray.field_f = new ProgressDialog(ArchiveProvider.field_b, WidgetThemeAndAccountAlphabet.field_n);
            ArchiveProvider.field_b.showDialog((byte) 93, (UiWidget) (GrowableIntArray.field_f));
          }
          GrowableIntArray.field_f.setProgress(param0, param2, param3, true);
          SoftwareRasterizer.clearRaster();
          HyperlinkRendererAndOfferParameters.drawAccountDialogLayers(true, true);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "w.EA(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ')');
        }
    }

    final void setSharedFrameSprites(byte param0, Sprite[] param1) {
        SpriteBackedWidgetStyle[] var3 = null;
        int var4 = 0;
        SpriteBackedWidgetStyle var5 = null;
        int var6 = 0;
        RuntimeException stackIn_11_0 = null;
        StringBuilder stackIn_11_1 = null;
        String stackIn_12_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3_ref = null;
        var6 = StarCannon.field_A;
        try {
          var3 = this.field_s;
          var4 = 0;
          if (param0 != 68) {
            this.createStateStyle(73, (byte) -45);
          }
          while (var4 < var3.length) {
            var5 = var3[var4];
            if (var5 != null) {
              var5.field_c = param1;
            }
            var4++;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_11_0 = var3_ref;
          stackIn_11_1 = new StringBuilder().append("w.K(").append(param0).append(',');
          if (param1 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_11_0), ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(')').toString());
        }
    }

    final void setSharedContentSprite(int param0, Sprite param1) {
        SpriteBackedWidgetStyle[] var3 = null;
        int var4 = 0;
        SpriteBackedWidgetStyle var5 = null;
        int var6 = 0;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3_ref = null;
        var6 = StarCannon.field_A;
        try {
          var3 = this.field_s;
          var4 = 0;
          if (param0 > -12) {
            field_r = (int[]) null;
          }
          while (var3.length > var4) {
            var5 = var3[var4];
            if (var5 != null) {
              var5.field_d = param1;
            }
            var4++;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_10_0 = var3_ref;
          stackIn_10_1 = new StringBuilder().append("w.CA(").append(param0).append(',');
          if (param1 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(')').toString());
        }
    }

    static int bitwiseAnd(int param0, int param1) {
        return param0 & param1;
    }

    static {
        field_q = "Service unavailable";
        IntrusiveDeque discarded$0 = new IntrusiveDeque();
        field_w = new FullscreenAndMenuSpriteState();
    }
}
