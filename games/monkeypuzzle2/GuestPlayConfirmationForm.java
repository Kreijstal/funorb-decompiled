/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class GuestPlayConfirmationForm extends WidgetContainer implements WidgetActivationListener {
    private ButtonWidget field_B;
    static Sprite[] field_E;
    private ButtonWidget field_F;
    static int field_z;
    private ButtonWidget field_G;
    static Sprite field_H;
    static QuickChatParameterType field_I;
    static String field_A;
    static ArchiveLoadingProgress field_C;
    static int[] field_D;

    final boolean handleKey(UiWidget param0, char param1, int param2, int param3) {
        int var5_int = 0;
        RuntimeException var5 = null;
        boolean stackIn_6_0 = false;
        boolean stackIn_9_0 = false;
        RuntimeException stackIn_14_0 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (super.handleKey(param0, param1, param2, 103)) {
            return true;
          }
          if (param2 == 98) {
            stackIn_6_0 = this.focusPreviousChild((byte) 114, param0);
            return stackIn_6_0;
          }
          var5_int = -36 / ((37 - param3) / 50);
          if (99 != param2) {
            return false;
          }
          stackIn_9_0 = this.focusNextChild(param0, false);
          return stackIn_9_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_14_0 = var5;
          stackIn_14_1 = new StringBuilder().append("lb.V(");
          if (param0 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) stackIn_14_0), ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    final static String getActiveAccountName(byte param0) {
        if (BufferedRandomAccessFile.field_d == ConnectionAndSpriteSupport.field_b) {
          return LabeledWidgetContainer.field_F;
        }
        if (param0 != -56) {
          return (String) null;
        }
        if (LogoMeshMaterial.field_c == ConnectionAndSpriteSupport.field_b) {
          return QuickChatPhraseDefinition.field_p;
        }
        if (EmailQueryState.field_a.isComplete(param0 + 56)) {
          return IndexedSpriteState.field_b;
        }
        return QuickChatPhraseDefinition.field_p;
    }

    public final void onWidgetActivated(int param0, int param1, int param2, int param3, ButtonWidget param4) {
        int var7 = 0;
        RuntimeException stackIn_13_0 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var6 = null;
        UiWidget var8 = null;
        var7 = MonkeyPuzzle2.field_F ? 1 : 0;
        try {
          if (this.field_F == param4) {
            WeightedObjectCache.showEmptyLoginForm(-117);
          } else {
            if (this.field_G != param4) {
              if (param4 == this.field_B) {
                PuzzlePieceConnection.showProgressAndEnterGuestPlay(true);
              }
            } else {
              IterableNodeHashTable.showAccountRegistrationForm(0);
            }
          }
          if (param3 != 7) {
            var8 = (UiWidget) null;
            this.handleKey((UiWidget) null, '￙', -4, -125);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_13_0 = var6;
          stackIn_13_1 = new StringBuilder().append("lb.D(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(')').toString());
        }
    }

    final void drawWidget(int param0, int param1, int param2, int param3) {
        int var6 = 0;
        int var5 = param3 + this.field_r;
        if (param0 == 30) {
          var6 = this.field_e + param2;
          ButtonWidget.field_z.drawParagraph(HighscoreAndAccountResponseSupport.field_b, var5 + 20, 20 + var6, -40 + this.field_l, this.field_p - 50, 16777215, -1, 1, 0, ButtonWidget.field_z.field_C);
          super.drawWidget(param0 + 0, param1, param2, param3);
          return;
        }
    }

    public GuestPlayConfirmationForm() {
        super(0, 0, 476, 225, (WidgetRenderer) null);
        this.field_G = new ButtonWidget(GrowableIntArray.field_g, (WidgetEventListener) null);
        this.field_F = new ButtonWidget(AccountFormTextValue.field_d, (WidgetEventListener) null);
        this.field_B = new ButtonWidget(GrowableIntArray.field_d, (WidgetEventListener) null);
        MenuButtonPainter var1 = new MenuButtonPainter();
        this.field_G.field_h = (WidgetRenderer) ((Object) var1);
        this.field_F.field_h = (WidgetRenderer) ((Object) var1);
        this.field_B.field_h = (WidgetRenderer) ((Object) var1);
        int var2 = 4;
        int var3 = 326;
        int var4 = var3 - var2 >> 1;
        this.field_F.setBounds(30, 13361, -var3 + this.field_l >> 1, var4, -var2 + (this.field_p - 48));
        this.field_B.setBounds(30, 13361, (-var3 + this.field_l >> 1) + var4 + var2, var4, -var2 + this.field_p - 48);
        this.field_G.setBounds(30, 13361, this.field_l - var3 >> 1, var3, this.field_p - (78 + 2 * var2));
        this.field_F.field_o = (WidgetEventListener) (this);
        this.field_G.field_o = (WidgetEventListener) (this);
        this.field_G.field_m = ArchiveIndex.field_s;
        this.field_B.field_o = (WidgetEventListener) (this);
        this.field_B.field_m = CachedArchiveSource.field_n;
        this.addChild((byte) -20, this.field_F);
        this.addChild((byte) -119, this.field_G);
        this.addChild((byte) -42, this.field_B);
    }

    public static void clearStaticReferences(byte param0) {
        field_H = null;
        field_A = null;
        field_C = null;
        field_E = null;
        int var1 = 1 % ((param0 + 47) / 59);
        field_D = null;
        field_I = null;
    }

    final static void playRandomSplashSound(boolean param0) {
        RuntimeException runtimeException = null;
        int var1_int = 0;
        int var2 = 0;
        int var3 = 0;
        int var4 = 0;
        RuntimeException decompiledCaughtException = null;
        var4 = MonkeyPuzzle2.field_F ? 1 : 0;
        try {
          var1_int = param0 ? 1 : 0;
          for (var2 = 0; BitmapFontAndProjectileSupport.field_a > var2; var2++) {
            if (BitmapFontAndProjectileSupport.field_b[var2] != null &&
              !BitmapFontAndProjectileSupport.field_b[var2].isSamplePositionOutOfRange()) {
              continue;
            }
            var1_int = 1;
            break;
          }
          if (var1_int == 0) {
            return;
          }
          var3 = ClientClockAndRandomSupport.nextBoundedRandomInt((byte) -103, 4);
          BitmapFontAndProjectileSupport.field_b[var2] = PcmSampleStream.createForPlaybackRate(AchievementNoticeAndErrorSupport.field_h[var3 + 8], 100, 96);
          FieldValidationState.queueSoundSamplePlayback((byte) 42, BitmapFontAndProjectileSupport.field_b[var2]);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) runtimeException), "lb.G(" + param0 + ')');
        }
    }

    final static Sprite[] loadRgbSpriteFramesByName(boolean param0, String param1, ResourceArchive param2, String param3) {
        int var4_int = 0;
        RuntimeException var4 = null;
        int var5 = 0;
        Sprite[] stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var4_int = param2.getGroupIdByName(param1, (byte) -105);
          var5 = param2.getFileIdByName(param3, var4_int, -28459);
          if (param0) {
            GuestPlayConfirmationForm.clearStaticReferences((byte) -92);
          }
          stackIn_3_0 = TextFieldValidator.loadRgbSpriteFramesById((byte) 83, var5, param2, var4_int);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_6_0 = var4;
          stackIn_6_1 = new StringBuilder().append("lb.C(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          stackIn_9_1 = ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',');
          if (param2 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          stackIn_12_1 = ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',');
          if (param3 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(')').toString());
        }
    }

    final static void drawNineSliceFrame(int param0, int param1, byte param2, Sprite[] param3, int param4, int param5) {
        int var22 = 0;
        int stackIn_11_0 = 0;
        int stackIn_14_0 = 0;
        int stackIn_17_0 = 0;
        int stackIn_20_0 = 0;
        RuntimeException stackIn_76_0 = null;
        StringBuilder stackIn_76_1 = null;
        String stackIn_77_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var6_int = 0;
        RuntimeException var6 = null;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        int var15 = 0;
        int var16 = 0;
        int var17 = 0;
        int var18 = 0;
        int var19 = 0;
        int var20 = 0;
        int var21 = 0;
        int var23 = 0;
        int var21Lifetime1;
        int var21Lifetime2;
        int var21Lifetime3;
        int var21Lifetime4;
        var23 = MonkeyPuzzle2.field_F ? 1 : 0;
        try {
          if (param3 == null) {
            return;
          }
          if (param1 > 0 &&
            param5 > 0) {
            if (null == param3[3]) {
              stackIn_11_0 = 0;
            } else {
              stackIn_11_0 = param3[3].field_m;
            }
            var6_int = stackIn_11_0;
            if (param3[5] == null) {
              stackIn_14_0 = 0;
            } else {
              stackIn_14_0 = param3[5].field_m;
            }
            var7 = stackIn_14_0;
            if (null == param3[1]) {
              stackIn_17_0 = 0;
            } else {
              stackIn_17_0 = param3[1].field_n;
            }
            var8 = stackIn_17_0;
            if (null != param3[7]) {
              stackIn_20_0 = param3[7].field_n;
            } else {
              stackIn_20_0 = 0;
            }
            var9 = stackIn_20_0;
            var10 = param1 + param0;
            var11 = param5 + param4;
            var12 = param0 + var6_int;
            var13 = -var7 + var10;
            var14 = var8 + param4;
            var15 = var11 - var9;
            var16 = var12;
            var17 = var13;
            if (var17 < var16) {
              var17 = param0 + param1 * var6_int / (var6_int + var7);
              var16 = param0 + param1 * var6_int / (var6_int + var7);
            }
            var18 = var14;
            var19 = 76 % ((param2 + 86) / 33);
            var20 = var15;
            if (var20 < var18) {
              var20 = var8 * param5 / (var8 + var9) + param4;
              var18 = var8 * param5 / (var8 + var9) + param4;
            }
            SoftwareRasterizer.saveClip(IntrusiveNodeHashTable.field_d);
            if (null != param3[0]) {
              SoftwareRasterizer.intersectClip(param0, param4, var16, var18);
              param3[0].draw(param0, param4);
              SoftwareRasterizer.restoreClip(IntrusiveNodeHashTable.field_d);
            }
            if (null != param3[2]) {
              SoftwareRasterizer.intersectClip(var17, param4, var10, var18);
              param3[2].draw(var13, param4);
              SoftwareRasterizer.restoreClip(IntrusiveNodeHashTable.field_d);
            }
            if (param3[6] != null) {
              SoftwareRasterizer.intersectClip(param0, var20, var16, var11);
              param3[6].draw(param0, var15);
              SoftwareRasterizer.restoreClip(IntrusiveNodeHashTable.field_d);
            }
            if (param3[8] != null) {
              SoftwareRasterizer.intersectClip(var17, var20, var10, var11);
              param3[8].draw(var13, var15);
              SoftwareRasterizer.restoreClip(IntrusiveNodeHashTable.field_d);
            }
            if (null != param3[1] &&
              param3[1].field_m != 0) {
              SoftwareRasterizer.intersectClip(var16, param4, var17, var18);
              for (var21 = var12; var21 < var13; var21 = var21 + param3[1].field_m) {
                param3[1].draw(var21, param4);
              }
              SoftwareRasterizer.restoreClip(IntrusiveNodeHashTable.field_d);
            }
            if (param3[7] != null &&
              0 != param3[7].field_m) {
              SoftwareRasterizer.intersectClip(var16, var20, var17, var11);
              for (var21Lifetime1 = var12; var13 > var21Lifetime1; var21Lifetime1 = var21Lifetime1 + param3[7].field_m) {
                param3[7].draw(var21Lifetime1, var15);
              }
              SoftwareRasterizer.restoreClip(IntrusiveNodeHashTable.field_d);
            }
            if (null != param3[3] &&
              param3[3].field_n != 0) {
              SoftwareRasterizer.intersectClip(param0, var18, var16, var20);
              for (var21Lifetime2 = var14; var15 > var21Lifetime2; var21Lifetime2 = var21Lifetime2 + param3[3].field_n) {
                param3[3].draw(param0, var21Lifetime2);
              }
              SoftwareRasterizer.restoreClip(IntrusiveNodeHashTable.field_d);
            }
            if (null != param3[5] &&
              param3[5].field_n != 0) {
              SoftwareRasterizer.intersectClip(var17, var18, var10, var20);
              for (var21Lifetime3 = var14; var15 > var21Lifetime3; var21Lifetime3 = var21Lifetime3 + param3[5].field_n) {
                param3[5].draw(var13, var21Lifetime3);
              }
              SoftwareRasterizer.restoreClip(IntrusiveNodeHashTable.field_d);
            }
            if (null != param3[4] &&
              param3[4].field_m != 0) {
              if (param3[4].field_n == 0) {
                return;
              }
              SoftwareRasterizer.intersectClip(var16, var18, var17, var20);
              for (var21Lifetime4 = var14; var21Lifetime4 < var15; var21Lifetime4 = var21Lifetime4 + param3[4].field_n) {
                for (var22 = var12; var13 > var22; var22 = var22 + param3[4].field_m) {
                  param3[4].draw(var22, var21Lifetime4);
                }
              }
              SoftwareRasterizer.restoreClip(IntrusiveNodeHashTable.field_d);
            }
            return;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_76_0 = var6;
          stackIn_76_1 = new StringBuilder().append("lb.J(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_77_2 = "null";
          } else {
            stackIn_77_2 = "{...}";
          }
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) stackIn_76_0), ((StringBuilder) (Object) stackIn_76_1).append(stackIn_77_2).append(',').append(param4).append(',').append(param5).append(')').toString());
        }
    }

    static {
        field_H = new Sprite(640, 480);
        field_A = "Press 'ENTER'";
        field_I = new QuickChatParameterType(6, 0, 4, 2);
        field_D = new int[10];
    }
}
