/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class StatefulWidgetRenderer extends DefaultTextWidgetRenderer {
    static QuickChatParameterType field_v;
    private WidgetAppearance field_s;
    static int field_t;
    private WidgetAppearance[] field_y;
    static StandardContentDialog field_w;
    static MenuSelectionInput field_u;
    static String field_z;
    static LobbyWidget field_x;

    final void setIconForAllStates(RgbSprite param0, int param1) {
        int var4 = 0;
        WidgetAppearance[] var3 = null;
        WidgetAppearance var5 = null;
        int var6 = 0;
        WidgetAppearance[] var7 = null;
        RuntimeException stackIn_13_0 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3_ref = null;
        var6 = Chess.field_G;
        try {
          var7 = this.field_y;
          var3 = var7;
          if (param1 != -4755) {
            return;
          }
          for (var4 = 0; var7.length > var4; var4++) {
            var5 = var7[var4];
            if (var5 != null) {
              var5.field_k = param0;
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_13_0 = var3_ref;
          stackIn_13_1 = new StringBuilder().append("nj.K(");
          if (param0 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',').append(param1).append(')').toString());
        }
    }

    public final void paintWidget(byte param0, int param1, int param2, boolean param3, UiWidget param4) {
        UiWidget stackIn_3_0 = null;
        RuntimeException stackIn_30_0 = null;
        StringBuilder stackIn_30_1 = null;
        String stackIn_31_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var6 = null;
        WidgetAppearance var7 = null;
        WidgetAppearance var9 = null;
        InteractiveWidget var10 = null;
        WidgetAppearance var11 = null;
        WidgetAppearance var12 = null;
        WidgetAppearance var13 = null;
        WidgetAppearance var14 = null;
        try {
          if (param4 instanceof InteractiveWidget) {
            stackIn_3_0 = (UiWidget) (param4);
          } else {
            stackIn_3_0 = null;
          }
          var10 = (InteractiveWidget) (stackIn_3_0);
          LobbyContextMenu.pushAndIntersectClip(param4.field_C + (param4.field_r + param2), param4.field_y + (param1 + param4.field_u), param4.field_r + param2, 80, param4.field_u + param1);
          if (var10 != null) {
            param3 = param3 & var10.field_H;
          }
          var7 = this.field_y[0];
          this.field_s.resetAppearanceDefaults((byte) 102);
          var7.applyAppearanceOverrides(param4, this.field_s, param2, -22160, this, param1);
          if (var10 != null) {
            if (var10.field_I) {
              var11 = this.field_y[1];
              if (var11 != null) {
                var11.applyAppearanceOverrides(param4, this.field_s, param2, -22160, this, param1);
              }
            }
            if (var10.field_w) {
              var12 = this.field_y[3];
              if (var10.field_q != 0 &&
                var12 != null) {
                var12.applyAppearanceOverrides(param4, this.field_s, param2, -22160, this, param1);
              } else {
                var9 = this.field_y[2];
                if (var9 != null) {
                  var9.applyAppearanceOverrides(param4, this.field_s, param2, -22160, this, param1);
                }
              }
            }
          }
          if (param4.isFocused((byte) -67)) {
            var13 = this.field_y[5];
            if (var13 != null) {
              var13.applyAppearanceOverrides(param4, this.field_s, param2, -22160, this, param1);
            }
          }
          if (param0 < 58) {
            return;
          }
          if (!param3) {
            var14 = this.field_y[4];
            if (var14 != null) {
              var14.applyAppearanceOverrides(param4, this.field_s, param2, -22160, this, param1);
            }
          }
          this.field_s.drawWidgetAppearance(param1, this, -79, param4, param2);
          HighscoreQuery.restoreRasterTargetFromStack(28773);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_30_0 = var6;
          stackIn_30_1 = new StringBuilder().append("nj.C(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_31_2 = "null";
          } else {
            stackIn_31_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_30_0), ((StringBuilder) (Object) stackIn_30_1).append(stackIn_31_2).append(')').toString());
        }
    }

    final static int getContextMenuContentHeight(int param0) {
        if (param0 != 3) {
          String var2 = (String) null;
          StatefulWidgetRenderer.showLobbyNoticeText((byte) 53, (String) null);
          return LobbyMenuAndPiecePreviewResources.field_d;
        }
        return LobbyMenuAndPiecePreviewResources.field_d;
    }

    final static void readPackedScoreRow(byte param0, PacketBuffer param1) {
        int var2_int = 0;
        int var2_intLifetime1;
        int var2_intLifetime2;
        if (param0 != 20) {
          return;
        }
        try {
          DebouncedFieldValidator.field_b = param1.readUnsignedShort(param0 ^ 674914996) << 5;
          var2_int = param1.readUnsignedByte(-93);
          DebouncedFieldValidator.field_b = DebouncedFieldValidator.field_b + (var2_int >> 3);
          DualLinkNode.field_o = (7 & var2_int) << 18;
          DualLinkNode.field_o = DualLinkNode.field_o + (param1.readUnsignedShort(674914976) << 2);
          var2_intLifetime1 = param1.readUnsignedByte(-96);
          FrameTimer.field_c = 2064384 & var2_intLifetime1 << 15;
          DualLinkNode.field_o = DualLinkNode.field_o + (var2_intLifetime1 >> 6);
          FrameTimer.field_c = FrameTimer.field_c + (param1.readUnsignedByte(-106) << 7);
          var2_intLifetime2 = param1.readUnsignedByte(-120);
          LobbyActionAndBoardResources.field_e = var2_intLifetime2 << 16 & 65536;
          FrameTimer.field_c = FrameTimer.field_c + (var2_intLifetime2 >> 1);
          LobbyActionAndBoardResources.field_e = LobbyActionAndBoardResources.field_e + param1.readUnsignedShort(param0 ^ 674914996);
        } catch (RuntimeException runtimeException) {
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) runtimeException), "nj.N(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    public StatefulWidgetRenderer() {
        this.field_y = new WidgetAppearance[6];
        this.field_s = new WidgetAppearance();
        WidgetAppearance dupTemp$0 = new WidgetAppearance();
        this.field_y[0] = dupTemp$0;
        WidgetAppearance var1 = dupTemp$0;
        var1.resetAppearanceDefaults((byte) 102);
    }

    final static void setStartupLoadingStatus(int param0, String param1, float param2) {
        try {
          FramedTextWidgetRenderer.field_o = param2;
          NumericDateInputWidget.field_T = param1;
          if (param0 != -20) {
            field_t = -89;
          }
        } catch (RuntimeException runtimeException) {
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) runtimeException), "nj.A(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    public static void clearStaticReferences(int param0) {
        field_z = null;
        field_v = null;
        field_w = null;
        field_u = null;
        field_x = null;
        if (param0 != -10406) {
          field_w = (StandardContentDialog) null;
        }
    }

    StatefulWidgetRenderer(StatefulWidgetRenderer param0, boolean param1) {
        this();
        try {
          param0.copyRendererStylesTo(param1, (byte) 110, this);
        } catch (RuntimeException runtimeException) {
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) runtimeException), "nj.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final void setFrameSpritesForAllStates(byte param0, RgbSprite[] param1) {
        int var4 = 0;
        WidgetAppearance[] var3 = null;
        WidgetAppearance var5 = null;
        int var6 = 0;
        WidgetAppearance[] var7 = null;
        RuntimeException stackIn_12_0 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3_ref = null;
        var6 = Chess.field_G;
        try {
          var7 = this.field_y;
          var3 = var7;
          for (var4 = 0; var7.length > var4; var4++) {
            var5 = var7[var4];
            if (var5 != null) {
              var5.field_e = param1;
            }
          }
          if (param0 != -6) {
            field_z = (String) null;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_12_0 = var3_ref;
          stackIn_12_1 = new StringBuilder().append("nj.H(").append(param0).append(',');
          if (param1 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(')').toString());
        }
    }

    final static void configurePopupFrame(RgbSprite[] param0, byte param1, int param2, int param3) {
        try {
          IterableNodeHashTable.field_d = new NineSlicePanelSprites(param0);
          ActiveMusicStream.field_m = param3;
          DisplayMode.field_d = param2;
          StartupArchiveAndPanelStyle.drawNoticePanelFrameAndContent(115);
          if (param1 != -17) {
            field_t = -112;
          }
        } catch (RuntimeException runtimeException) {
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) runtimeException), "nj.J(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ')');
        }
    }

    final static void showLobbyNoticeText(byte param0, String param1) {
        int var2_int = 0;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        try {
          AgeValidator.field_o.field_db = param1;
          ModalDialogHost.field_V = true;
          var2_int = EncodedNameLoginCredentials.field_j.field_e;
          var3 = EncodedNameLoginCredentials.field_j.field_i;
          if (param0 != -101) {
            StatefulWidgetRenderer.clearStaticReferences(-5);
          }
          var4 = AgeValidator.field_o.field_xb.textHeight(param1, 272, AgeValidator.field_o.field_K);
          var5 = -(var4 / 2) + 7 + (var3 / 2 - 110);
          AccountAndClientServiceSupport.field_c.setWidgetBounds((-320 + var2_int) / 2, 320, -2147483648, -(var5 * 2) + var3 - 120, var5);
          AccountAndClientServiceSupport.field_c.field_Ab = ChatColorAndFrameSupport.createGradientNineSliceFrame(-82, AccountAndClientServiceSupport.field_c.field_pb, 3, 11579568, 8421504, 2105376);
          AgeValidator.field_o.setWidgetBounds(24, -24 + AccountAndClientServiceSupport.field_c.field_M - 24, -2147483648, -20 + AccountAndClientServiceSupport.field_c.field_pb - 24, 16);
          MenuSelectionInput.field_i.setWidgetBounds(120, 80, -2147483648, 24, AccountAndClientServiceSupport.field_c.field_pb - 44);
        } catch (RuntimeException runtimeException) {
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) runtimeException), "nj.L(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final static int pollAccountCreation(boolean param0, String param1, int param2, boolean param3, String param4, int param5, String param6) {
        AccountRequestText var7 = null;
        RuntimeException var7_ref = null;
        AccountRequestText var8 = null;
        int stackIn_3_0 = 0;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (!param0) {
            field_x = (LobbyWidget) null;
          }
          var7 = new AccountRequestText(param1);
          var8 = new AccountRequestText(param4);
          stackIn_3_0 = CachedArchiveSource.pollAccountServiceRequest(param2, var7, param6, var8, param5, (byte) -70, param3);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7_ref = decompiledCaughtException;
          stackIn_6_0 = var7_ref;
          stackIn_6_1 = new StringBuilder().append("nj.B(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          stackIn_9_1 = ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          stackIn_12_1 = ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param5).append(',');
          if (param6 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(')').toString());
        }
    }

    final void setStateFrameSprites(byte param0, int param1, RgbSprite[] param2) {
        int var4_int = param1;
        if (param0 != -32) {
          return;
        }
        try {
          if (this.field_y[var4_int] == null) {
            this.field_y[var4_int] = new WidgetAppearance();
          }
          this.field_y[param1].field_e = param2;
        } catch (RuntimeException runtimeException) {
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) runtimeException), "nj.E(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    private final void copyRendererStylesTo(boolean param0, byte param1, StatefulWidgetRenderer param2) {
        int var4_int = 0;
        WidgetAppearance dupTemp$0 = null;
        WidgetAppearance stackIn_10_0 = null;
        WidgetAppearance stackIn_11_1 = null;
        RuntimeException stackIn_18_0 = null;
        StringBuilder stackIn_18_1 = null;
        String stackIn_19_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var4 = null;
        WidgetAppearance var5 = null;
        WidgetAppearance var6 = null;
        int var7 = 0;
        WidgetAppearance var6Lifetime1;
        WidgetAppearance var6Lifetime2;
        var7 = Chess.field_G;
        try {
          super.copyStyleTo(param2, -1053);
          if (param1 < 19) {
            return;
          }
          if (!param0) {
            ArrayBlockSupport.copyObjectRange(this.field_y, 0, param2.field_y, 0, 6);
            return;
          }
          for (var4_int = 0; var4_int < 6; var4_int++) {
            var5 = this.field_y[var4_int];
            var6 = var5;
            var6Lifetime1 = var5;
            if (var5 != null) {
              var6Lifetime2 = param2.field_y[var4_int];
              stackIn_10_0 = var5;
              if (var6Lifetime2 != null) {
                stackIn_11_1 = var6Lifetime2;
              } else {
                dupTemp$0 = new WidgetAppearance();
                param2.field_y[var4_int] = dupTemp$0;
                stackIn_11_1 = dupTemp$0;
              }
              ((WidgetAppearance) (Object) stackIn_10_0).copyStyleTo(stackIn_11_1, (byte) -103);
            } else {
              param2.field_y[var4_int] = null;
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_18_0 = var4;
          stackIn_18_1 = new StringBuilder().append("nj.M(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_18_0), ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(')').toString());
        }
    }

    final WidgetAppearance createStateAppearance(int param0, int param1) {
        WidgetAppearance dupTemp$0 = null;
        if (param0 > 59) {
          dupTemp$0 = new WidgetAppearance();
          this.field_y[param1] = dupTemp$0;
          return dupTemp$0;
        }
        field_u = (MenuSelectionInput) null;
        WidgetAppearance dupTemp$1 = new WidgetAppearance();
        this.field_y[param1] = dupTemp$1;
        return dupTemp$1;
    }

    final static void showLoginDialog(boolean param0, int param1, String param2, boolean param3) {
        AccountSessionState.resetAccountDialogState((byte) 123);
        LobbyOverlayState.field_e.closeAllDialogs(0);
        ResourceArchive.field_b = new LoginPanel(LobbyMenuAndLeaderboardState.field_a, (String) null, SecondaryNodeHashTable.field_g, param0, param3);
        if (param1 != 2) {
          return;
        }
        try {
          field_w = new StandardContentDialog(LobbyOverlayState.field_e, ResourceArchive.field_b);
          LobbyOverlayState.field_e.showDialog(field_w, (byte) -75);
        } catch (RuntimeException runtimeException) {
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) runtimeException), "nj.F(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ')');
        }
    }

    static {
        field_v = new QuickChatParameterType(13, 0, 1, 0);
        field_u = new MenuSelectionInput(1);
        field_z = "Unfortunately you are not eligible to create an account.";
    }
}
