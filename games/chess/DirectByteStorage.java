/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class DirectByteStorage extends ByteStorage {
    static String field_e;
    private java.nio.ByteBuffer buffer;
    static java.awt.Canvas field_h;
    static String field_c;
    static int field_i;
    static boolean field_f;
    static IndexedSprite field_g;

    public static void clearLobbyAssetAndCanvasReferences(byte param0) {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        try {
          field_g = null;
          if (param0 != -115) {
            field_g = (IndexedSprite) null;
          }
          field_e = null;
          field_h = null;
          field_c = null;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) var1), "ja.H(" + param0 + ')');
        }
    }

    final static void initializeLobbyContactWidgets(ResourceArchive param0, int param1) {
        RuntimeException runtimeException = null;
        LobbyWidget var2 = null;
        LobbyWidget var3 = null;
        RuntimeException stackIn_5_0 = null;
        StringBuilder stackIn_5_1 = null;
        String stackIn_6_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          NamedSpriteAndAccountUiSupport.field_g = NamedSpriteAndAccountUiSupport.loadFirstSpriteByName(param0, 1, "display_name_changed", "basic");
          ValidationStatusWidget.field_bb = new ScrollableLobbyPane(0L, SecondaryNodeDeque.field_b, ActiveMusicStream.field_l, AchievementNotification.field_m);
          ClientErrorAndIgnoreListSupport.field_d = new ScrollableLobbyPane(0L, SecondaryNodeDeque.field_b, LobbyTabbedPanel.field_Lb, KeyboardInputHandler.field_b);
          LoginMethodsAndMeshSupport.field_a = new LobbyWidget(0L, (LobbyWidget) null);
          ChessMoveRecord.field_c = new LobbyWidget(0L, EditableTextField.field_P);
          ChessMoveRecord.field_c.field_fb = param1;
          NineSlicePanelSprites.field_e = new LobbyWidget(0L, AccountSessionState.field_e, LobbyWidgetNode.field_s);
          MusicPatch.field_t = new LobbyWidget(0L, DualLinkNode.field_j, DefaultWidgetThemeSupport.field_b);
          SecondaryNodeHashTable.field_h = new LobbyWidget(0L, MarkerSliderRenderer.field_k);
          LoginMethodsAndMeshSupport.field_a.addChildWidget((byte) 123, ChessMoveRecord.field_c);
          LoginMethodsAndMeshSupport.field_a.addChildWidget((byte) 124, NineSlicePanelSprites.field_e);
          LoginMethodsAndMeshSupport.field_a.addChildWidget((byte) 123, MusicPatch.field_t);
          LoginMethodsAndMeshSupport.field_a.addChildWidget((byte) 125, ValidationStatusWidget.field_bb);
          LoginMethodsAndMeshSupport.field_a.addChildWidget((byte) 127, SecondaryNodeHashTable.field_h);
          ValidationStatusWidget.field_bb.field_Kb.field_Jb.inheritDefinedStyleProperties(EditableTextField.field_P, param1 + 2147483647);
          var2 = ValidationStatusWidget.field_bb.field_Kb.field_Jb;
          ValidationStatusWidget.field_bb.field_Kb.field_Jb.field_cb = 1;
          var2.field_fb = 1;
          ClientErrorAndIgnoreListSupport.field_d.field_Kb.field_Jb.inheritDefinedStyleProperties(EditableTextField.field_P, -2147483648);
          var3 = ClientErrorAndIgnoreListSupport.field_d.field_Kb.field_Jb;
          ClientErrorAndIgnoreListSupport.field_d.field_Kb.field_Jb.field_cb = 1;
          var3.field_fb = 1;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_5_0 = runtimeException;
          stackIn_5_1 = new StringBuilder().append("ja.E(");
          if (param0 == null) {
            stackIn_6_2 = "null";
          } else {
            stackIn_6_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_5_0), ((StringBuilder) (Object) stackIn_5_1).append(stackIn_6_2).append(',').append(param1).append(')').toString());
        }
    }

    final byte[] getBytes(int param0) {
        byte[] var2 = null;
        RuntimeException var2_ref = null;
        byte[] stackIn_4_0 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var2 = new byte[this.buffer.capacity()];
          this.buffer.position(0);
          if (param0 != 438) {
            this.buffer = (java.nio.ByteBuffer) null;
          }
          this.buffer.get(var2);
          stackIn_4_0 = var2;
          return stackIn_4_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) var2_ref), "ja.D(" + param0 + ')');
        }
    }

    DirectByteStorage() {
    }

    final void setBytes(byte[] param0, int param1) {
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3 = null;
        try {
          if (param1 != 199) {
            DirectByteStorage.bucketVisibleMeshFacesByDepth((LogoMeshData) null, -70, (byte) -122, -75, true);
          }
          this.buffer = java.nio.ByteBuffer.allocateDirect(param0.length);
          this.buffer.position(0);
          this.buffer.put(param0);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_8_0 = var3;
          stackIn_8_1 = new StringBuilder().append("ja.A(");
          if (param0 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param1).append(')').toString());
        }
    }

    final static void bucketVisibleMeshFacesByDepth(LogoMeshData param0, int param1, byte param2, int param3, boolean param4) {
        byte dupTemp$0 = 0;
        boolean stackIn_14_0 = false;
        int stackIn_34_0 = 0;
        int stackIn_45_0 = 0;
        int stackIn_45_1 = 0;
        int stackIn_55_0 = 0;
        RuntimeException stackIn_71_0 = null;
        StringBuilder stackIn_71_1 = null;
        String stackIn_72_2 = null;
        RuntimeException decompiledCaughtException = null;
        boolean stackOut_13_0;
        int var5_int = 0;
        RuntimeException var5 = null;
        int var6 = 0;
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
        int stackIn_45_0Lifetime1;
        int stackIn_45_1Lifetime1;
        int var8Lifetime1;
        int var9Lifetime1;
        int var10Lifetime1;
        int var12Lifetime1;
        int var13Lifetime1;
        var19 = Chess.field_G;
        try {
          var5_int = ByteArrayPoolSupport.bitLength(-116, 3 * (-param3 + param1));
          var6 = 3 * param3;
          ToggleCheckboxWidget.clearMeshFaceBucketCounts(0);
          var7 = var5_int - 10;
          if (param0.field_j > 0 &&
            null != param0.field_y) {
            LobbyContextMenuController.clearMeshFaceDepthBuckets((byte) 95);
          }
          ResourceArchive.field_a = 0;
          if (param2 >= -67) {
            field_f = false;
          }
          var8 = 0;
          boolean decompiledNaturalLoopExit0 = false;
          while (!(decompiledNaturalLoopExit0 = (!(param0.field_e > var8)))) {
            var9 = param0.field_g[var8];
            var10 = param0.field_A[var8];
            var11 = param0.field_J[var8];
            stackOut_13_0 = param4;
            stackIn_55_0 = stackOut_13_0 ? 1 : 0;
            stackIn_14_0 = stackOut_13_0;
            if (var19 == 0) {
              if (stackIn_14_0) {
                var12 = ChessScreenAndThemeSupport.field_c[var9];
                var13 = DiskArchiveRequest.field_w[var9];
                var14 = ChessScreenAndThemeSupport.field_c[var10] - var12;
                var15 = -var12 + ChessScreenAndThemeSupport.field_c[var11];
                var16 = DiskArchiveRequest.field_w[var10] - var13;
                var17 = -var13 + DiskArchiveRequest.field_w[var11];
              }
              if (!stackIn_14_0 ||
                !(-(var16 * var15) + var14 * var17 >= 0)) {
                var12Lifetime1 = BrowserLoginMethod.field_i[var9];
                if (-2147483648 != var12Lifetime1) {
                  var13Lifetime1 = BrowserLoginMethod.field_i[var10];
                  if (var13Lifetime1 != -2147483648) {
                    var14 = BrowserLoginMethod.field_i[var11];
                    if (var14 != -2147483648) {
                      var15 = -var6 + (var12Lifetime1 + var13Lifetime1 + var14);
                      if (0 <= var7) {
                        stackIn_34_0 = var15 >> var7;
                      } else {
                        stackIn_34_0 = var15 << -var7;
                      }
                      var16 = -stackIn_34_0 + FullscreenStatusDialog.field_eb.length - 1;
                      var17 = FullscreenStatusDialog.field_eb[var16];
                      while (true) {
                        if (var17 >> 4 != 0) {
                          var16--;
                          stackIn_45_0 = 0;
                          stackIn_45_1 = var16;
                          if (stackIn_45_0 > stackIn_45_1) {
                            System.err.println("Out of range!");
                            break;
                          }
                          var17 = FullscreenStatusDialog.field_eb[var16];
                          continue;
                        }
                        stackIn_45_0Lifetime1 = var17;
                        stackIn_45_1Lifetime1 = var16 << 4;
                        var18 = stackIn_45_0Lifetime1 + stackIn_45_1Lifetime1;
                        ContactListRow.field_Hb[var18] = var8;
                        FullscreenStatusDialog.field_eb[var16] = var17 + 1;
                        if (param0.field_j > 0 &&
                          null != param0.field_y) {
                          dupTemp$0 = param0.field_y[var8];
                          BufferedRandomAccessFile.field_n[dupTemp$0] = BufferedRandomAccessFile.field_n[dupTemp$0] + 1;
                        }
                        ResourceArchive.field_a = ResourceArchive.field_a + 1;
                        break;
                      }
                    }
                  }
                }
              }
              var8++;
              continue;
            }
            break;
          }
          if (decompiledNaturalLoopExit0) {
            stackIn_55_0 = param0.field_j;
          }
          if (stackIn_55_0 > 0 &&
            param0.field_y != null) {
            var8Lifetime1 = 0;
            var9Lifetime1 = 0;
            while (!(BufferedRandomAccessFile.field_n.length <= var9Lifetime1)) {
              var10Lifetime1 = BufferedRandomAccessFile.field_n[var9Lifetime1];
              BufferedRandomAccessFile.field_n[var9Lifetime1] = var8Lifetime1;
              var8Lifetime1 = var8Lifetime1 + var10Lifetime1;
              var9Lifetime1++;
              if (var19 != 0) {
                return;
              }
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_71_0 = var5;
          stackIn_71_1 = new StringBuilder().append("ja.I(");
          if (param0 == null) {
            stackIn_72_2 = "null";
          } else {
            stackIn_72_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_71_0), ((StringBuilder) (Object) stackIn_71_1).append(stackIn_72_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    final static BrowserLoginMethod readRememberedLoginMethod(byte param0, java.applet.Applet param1) {
        String var2 = null;
        RuntimeException var2_ref = null;
        BrowserLoginMethod[] var3 = null;
        int var4 = 0;
        BrowserLoginMethod var5 = null;
        int var6 = 0;
        BrowserLoginMethod stackIn_3_0 = null;
        BrowserLoginMethod stackIn_14_0 = null;
        BrowserLoginMethod stackIn_17_0 = null;
        RuntimeException stackIn_21_0 = null;
        StringBuilder stackIn_21_1 = null;
        String stackIn_22_2 = null;
        RuntimeException decompiledCaughtException = null;
        var6 = Chess.field_G;
        try {
          var2 = DraggableWidgetContainer.getCookieValue(-2147483648, param1, "jagex-last-login-method");
          if (var2 == null) {
            stackIn_3_0 = QuickChatMenuSupport.field_f;
            return stackIn_3_0;
          }
          if (param0 < 126) {
            DirectByteStorage.readRememberedLoginMethod((byte) 47, (java.applet.Applet) null);
          }
          var3 = LoginMethodsAndMeshSupport.listBrowserLoginMethods(2);
          var4 = 0;
          boolean decompiledNaturalLoopExit0 = false;
          while (!(decompiledNaturalLoopExit0 = (var4 >= var3.length))) {
            var5 = var3[var4];
            stackIn_17_0 = var5;
            if (var6 == 0) {
              if (((BrowserLoginMethod) (Object) stackIn_17_0).matchesLoginMethod((byte) 111, var2)) {
                stackIn_14_0 = var5;
                return stackIn_14_0;
              }
              var4++;
              continue;
            }
            break;
          }
          if (decompiledNaturalLoopExit0) {
            stackIn_17_0 = QuickChatMenuSupport.field_f;
          }
          return stackIn_17_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          stackIn_21_0 = var2_ref;
          stackIn_21_1 = new StringBuilder().append("ja.G(").append(param0).append(',');
          if (param1 == null) {
            stackIn_22_2 = "null";
          } else {
            stackIn_22_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_21_0), ((StringBuilder) (Object) stackIn_21_1).append(stackIn_22_2).append(')').toString());
        }
    }

    final static void createPlayerActionContext(long param0, String param1, byte param2, ScrollableLobbyPanel param3, int param4, LobbyWidget param5, int[] param6, int param7, String param8) {
        RuntimeException runtimeException = null;
        int var10_int = 0;
        RuntimeException stackIn_5_0 = null;
        StringBuilder stackIn_5_1 = null;
        String stackIn_6_2 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        StringBuilder stackIn_17_1 = null;
        String stackIn_18_2 = null;
        StringBuilder stackIn_21_1 = null;
        String stackIn_22_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          ClientClockAndDisplaySupport.field_d = param3;
          LobbyMenuAndLeaderboardState.field_d = new LobbyContextMenuController(param5, param0, param8, param1, param7, param4, param6);
          var10_int = -39 % ((param2 + 30) / 50);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_5_0 = runtimeException;
          stackIn_5_1 = new StringBuilder().append("ja.F(").append(param0).append(',');
          if (param1 == null) {
            stackIn_6_2 = "null";
          } else {
            stackIn_6_2 = "{...}";
          }
          stackIn_9_1 = ((StringBuilder) (Object) stackIn_5_1).append(stackIn_6_2).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          stackIn_13_1 = ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param4).append(',');
          if (param5 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          stackIn_17_1 = ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',');
          if (param6 == null) {
            stackIn_18_2 = "null";
          } else {
            stackIn_18_2 = "{...}";
          }
          stackIn_21_1 = ((StringBuilder) (Object) stackIn_17_1).append(stackIn_18_2).append(',').append(param7).append(',');
          if (param8 == null) {
            stackIn_22_2 = "null";
          } else {
            stackIn_22_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_5_0), ((StringBuilder) (Object) stackIn_21_1).append(stackIn_22_2).append(')').toString());
        }
    }

    static {
        field_e = "You must be a member to play with the current options.";
        field_c = "Lobby";
    }

    /* Full JVM integer arguments; original narrow signature preserved. */
    final static void createPlayerActionContextWithIntGuard(long param0, String param1, int param2, ScrollableLobbyPanel param3, int param4, LobbyWidget param5, int[] param6, int param7, String param8) {
        RuntimeException runtimeException = null;
        int var10_int = 0;
        RuntimeException stackIn_5_0 = null;
        StringBuilder stackIn_5_1 = null;
        String stackIn_6_2 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        StringBuilder stackIn_17_1 = null;
        String stackIn_18_2 = null;
        StringBuilder stackIn_21_1 = null;
        String stackIn_22_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          ClientClockAndDisplaySupport.field_d = param3;
          LobbyMenuAndLeaderboardState.field_d = new LobbyContextMenuController(param5, param0, param8, param1, param7, param4, param6);
          var10_int = -39 % ((param2 + 30) / 50);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_5_0 = runtimeException;
          stackIn_5_1 = new StringBuilder().append("ja.F(").append(param0).append(',');
          if (param1 == null) {
            stackIn_6_2 = "null";
          } else {
            stackIn_6_2 = "{...}";
          }
          stackIn_9_1 = ((StringBuilder) (Object) stackIn_5_1).append(stackIn_6_2).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          stackIn_13_1 = ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param4).append(',');
          if (param5 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          stackIn_17_1 = ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',');
          if (param6 == null) {
            stackIn_18_2 = "null";
          } else {
            stackIn_18_2 = "{...}";
          }
          stackIn_21_1 = ((StringBuilder) (Object) stackIn_17_1).append(stackIn_18_2).append(',').append(param7).append(',');
          if (param8 == null) {
            stackIn_22_2 = "null";
          } else {
            stackIn_22_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_5_0), ((StringBuilder) (Object) stackIn_21_1).append(stackIn_22_2).append(')').toString());
        }
    }
}
