/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class IndexedSpriteState {
    int field_e;
    int field_g;
    int field_b;
    static long field_a;
    int field_h;
    int field_f;
    int field_c;
    static FullscreenNoticeType field_d;

    public static void clearDeclaredStaticReferences(byte param0) {
        if (param0 < 3) {
          String var2 = (String) null;
          IndexedSpriteState.replaceAccountContentWithLoginForm((String) null, -12, (String) null);
        }
        field_d = null;
    }

    abstract void drawAlpha(int param0, int param1, int param2);

    abstract void draw(int param0, int param1);

    final static void drawNineSliceFrame(RgbSprite[] param0, byte param1, int param2, int param3, int param4, int param5) {
        int var21 = 0;
        int stackIn_10_0 = 0;
        int stackIn_13_0 = 0;
        int stackIn_16_0 = 0;
        int stackIn_19_0 = 0;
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
        int var22 = 0;
        String var23 = null;
        int var20Lifetime1;
        int var20Lifetime2;
        int var20Lifetime3;
        int var20Lifetime4;
        var22 = Main.field_T;
        try {
          if (param0 == null) {
            return;
          }
          if (param4 > 0 &&
            param2 > 0) {
            if (param0[3] == null) {
              stackIn_10_0 = 0;
            } else {
              stackIn_10_0 = param0[3].field_l;
            }
            var6_int = stackIn_10_0;
            if (param0[5] != null) {
              stackIn_13_0 = param0[5].field_l;
            } else {
              stackIn_13_0 = 0;
            }
            var7 = stackIn_13_0;
            if (null == param0[1]) {
              stackIn_16_0 = 0;
            } else {
              stackIn_16_0 = param0[1].field_k;
            }
            var8 = stackIn_16_0;
            if (null != param0[7]) {
              stackIn_19_0 = param0[7].field_k;
            } else {
              stackIn_19_0 = 0;
            }
            var9 = stackIn_19_0;
            var10 = param4 + param5;
            var11 = param2 + param3;
            if (param1 != -104) {
              var23 = (String) null;
              IndexedSpriteState.replaceAccountContentWithLoginForm((String) null, 4, (String) null);
            }
            var12 = param5 + var6_int;
            var13 = var10 - var7;
            var14 = var8 + param3;
            var15 = -var9 + var11;
            var16 = var12;
            var17 = var13;
            if (var17 < var16) {
              var17 = param5 + param4 * var6_int / (var6_int + var7);
              var16 = param5 + param4 * var6_int / (var6_int + var7);
            }
            var18 = var14;
            var19 = var15;
            if (var18 > var19) {
              var19 = param2 * var8 / (var8 + var9) + param3;
              var18 = param2 * var8 / (var8 + var9) + param3;
            }
            SoftwareRasterizer.saveClip(AccountReplyAndRasterClipState.field_a);
            if (param0[0] != null) {
              SoftwareRasterizer.intersectClip(param5, param3, var16, var18);
              param0[0].draw(param5, param3);
              SoftwareRasterizer.restoreClip(AccountReplyAndRasterClipState.field_a);
            }
            if (null != param0[2]) {
              SoftwareRasterizer.intersectClip(var17, param3, var10, var18);
              param0[2].draw(var13, param3);
              SoftwareRasterizer.restoreClip(AccountReplyAndRasterClipState.field_a);
            }
            if (param0[6] != null) {
              SoftwareRasterizer.intersectClip(param5, var19, var16, var11);
              param0[6].draw(param5, var15);
              SoftwareRasterizer.restoreClip(AccountReplyAndRasterClipState.field_a);
            }
            if (param0[8] != null) {
              SoftwareRasterizer.intersectClip(var17, var19, var10, var11);
              param0[8].draw(var13, var15);
              SoftwareRasterizer.restoreClip(AccountReplyAndRasterClipState.field_a);
            }
            if (null != param0[1] &&
              0 != param0[1].field_l) {
              SoftwareRasterizer.intersectClip(var16, param3, var17, var18);
              for (var20 = var12; var20 < var13; var20 = var20 + param0[1].field_l) {
                param0[1].draw(var20, param3);
              }
              SoftwareRasterizer.restoreClip(AccountReplyAndRasterClipState.field_a);
            }
            if (null != param0[7] &&
              param0[7].field_l != 0) {
              SoftwareRasterizer.intersectClip(var16, var19, var17, var11);
              for (var20Lifetime1 = var12; var13 > var20Lifetime1; var20Lifetime1 = var20Lifetime1 + param0[7].field_l) {
                param0[7].draw(var20Lifetime1, var15);
              }
              SoftwareRasterizer.restoreClip(AccountReplyAndRasterClipState.field_a);
            }
            if (null != param0[3] &&
              param0[3].field_k != 0) {
              SoftwareRasterizer.intersectClip(param5, var18, var16, var19);
              for (var20Lifetime2 = var14; var15 > var20Lifetime2; var20Lifetime2 = var20Lifetime2 + param0[3].field_k) {
                param0[3].draw(param5, var20Lifetime2);
              }
              SoftwareRasterizer.restoreClip(AccountReplyAndRasterClipState.field_a);
            }
            if (param0[5] != null &&
              0 != param0[5].field_k) {
              SoftwareRasterizer.intersectClip(var17, var18, var10, var19);
              for (var20Lifetime3 = var14; var15 > var20Lifetime3; var20Lifetime3 = var20Lifetime3 + param0[5].field_k) {
                param0[5].draw(var13, var20Lifetime3);
              }
              SoftwareRasterizer.restoreClip(AccountReplyAndRasterClipState.field_a);
            }
            if (null != param0[4] &&
              param0[4].field_l != 0) {
              if (param0[4].field_k == 0) {
                return;
              }
              SoftwareRasterizer.intersectClip(var16, var18, var17, var19);
              for (var20Lifetime4 = var14; var15 > var20Lifetime4; var20Lifetime4 = var20Lifetime4 + param0[4].field_k) {
                for (var21 = var12; var13 > var21; var21 = var21 + param0[4].field_l) {
                  param0[4].draw(var21, var20Lifetime4);
                }
              }
              SoftwareRasterizer.restoreClip(AccountReplyAndRasterClipState.field_a);
            }
            return;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_76_0 = var6;
          stackIn_76_1 = new StringBuilder().append("uk.E(");
          if (param0 == null) {
            stackIn_77_2 = "null";
          } else {
            stackIn_77_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) stackIn_76_0), ((StringBuilder) (Object) stackIn_76_1).append(stackIn_77_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(')').toString());
        }
    }

    final static void replaceAccountContentWithLoginForm(String param0, int param1, String param2) {
        if (param1 != -23804) {
          return;
        }
        try {
          if (Crc32Table.field_a != null) {
            Crc32Table.field_a.closeDialog(-101);
          }
          LoginDialogState.field_a = new LoginPanel(param0, param2, false, true, true);
          IntrusiveNodeHashTable.field_h.replaceContent(LoginDialogState.field_a, (byte) 106);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) runtimeException), "uk.F(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    final static void drawStartupProgressBar(int param0, boolean param1, byte param2, java.awt.Color param3, String param4) {
        RuntimeException stackIn_24_0 = null;
        StringBuilder stackIn_24_1 = null;
        String stackIn_25_2 = null;
        StringBuilder stackIn_27_1 = null;
        String stackIn_28_2 = null;
        Throwable decompiledCaughtException = null;
        Exception var5 = null;
        RuntimeException var5_ref = null;
        Exception var6_ref_Exception = null;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        java.awt.Graphics var9 = null;
        java.awt.Graphics var10 = null;
        try {
          try {
            var9 = MarkerSliderRenderer.field_c.getGraphics();
            if (MeshMaterialAndFontResources.field_a == null) {
              MeshMaterialAndFontResources.field_a = new java.awt.Font("Helvetica", 1, 13);
            }
            if (param1) {
              var9.setColor(java.awt.Color.black);
              var9.fillRect(0, 0, RasterRestoreAndMusicSupport.field_d, AccountNameAvailabilityValidator.field_j);
            }
            if (param3 == null) {
              param3 = new java.awt.Color(140, 17, 17);
            }
            try {
              if (CheckboxWidget.field_F == null) {
                CheckboxWidget.field_F = MarkerSliderRenderer.field_c.createImage(304, 34);
              }
              var10 = CheckboxWidget.field_F.getGraphics();
              var10.setColor(param3);
              var10.drawRect(0, 0, 303, 33);
              var10.fillRect(2, 2, param0 * 3, 30);
              var10.setColor(java.awt.Color.black);
              var10.drawRect(1, 1, 301, 31);
              var10.fillRect(2 + param0 * 3, 2, -(param0 * 3) + 300, 30);
              var10.setFont(MeshMaterialAndFontResources.field_a);
              var10.setColor(java.awt.Color.white);
              var10.drawString(param4, (-(param4.length() * 6) + 304) / 2, 22);
              var9.drawImage(CheckboxWidget.field_F, -152 + RasterRestoreAndMusicSupport.field_d / 2, AccountNameAvailabilityValidator.field_j / 2 - 18, (java.awt.image.ImageObserver) null);
            } catch (java.lang.Exception decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var6_ref_Exception = (Exception) (Object) decompiledCaughtException;
              var7 = RasterRestoreAndMusicSupport.field_d / 2 - 152;
              var8 = AccountNameAvailabilityValidator.field_j / 2 - 18;
              var9.setColor(param3);
              var9.drawRect(var7, var8, 303, 33);
              var9.fillRect(var7 + 2, var8 + 2, param0 * 3, 30);
              var9.setColor(java.awt.Color.black);
              var9.drawRect(var7 + 1, 1 + var8, 301, 31);
              var9.fillRect(3 * param0 + (var7 + 2), 2 + var8, 300 - 3 * param0, 30);
              var9.setFont(MeshMaterialAndFontResources.field_a);
              var9.setColor(java.awt.Color.white);
              var9.drawString(param4, (-(param4.length() * 6) + 304) / 2 + var7, 22 + var8);
            }
            if (null != RichTextLayout.field_k) {
              var9.setFont(MeshMaterialAndFontResources.field_a);
              var9.setColor(java.awt.Color.white);
              var9.drawString(RichTextLayout.field_k, RasterRestoreAndMusicSupport.field_d / 2 - 6 * RichTextLayout.field_k.length() / 2, AccountNameAvailabilityValidator.field_j / 2 - 26);
            }
            var6 = -29 % ((-48 - param2) / 46);
          } catch (java.lang.Exception decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var5 = (Exception) (Object) decompiledCaughtException;
            MarkerSliderRenderer.field_c.repaint();
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter2) {
          decompiledCaughtException = decompiledCaughtParameter2;
          var5_ref = (RuntimeException) (Object) decompiledCaughtException;
          stackIn_24_0 = var5_ref;
          stackIn_24_1 = new StringBuilder().append("uk.H(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_25_2 = "null";
          } else {
            stackIn_25_2 = "{...}";
          }
          stackIn_27_1 = ((StringBuilder) (Object) stackIn_24_1).append(stackIn_25_2).append(',');
          if (param4 == null) {
            stackIn_28_2 = "null";
          } else {
            stackIn_28_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) stackIn_24_0), ((StringBuilder) (Object) stackIn_27_1).append(stackIn_28_2).append(')').toString());
        }
    }

    static {
        field_d = new FullscreenNoticeType();
    }
}
