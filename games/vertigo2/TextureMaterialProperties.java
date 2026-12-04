/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class TextureMaterialProperties {
    short field_f;
    static UiPanel field_b;
    boolean field_c;
    boolean field_a;
    static int field_g;
    boolean field_i;
    int field_h;
    static Model field_e;
    static int field_d;

    final static Sprite[] createBeveledNineSliceSprites(int param0, int param1, int param2, int param3, int param4, int param5, int param6, int param7, int param8) {
        int stackIn_13_0 = 0;
        int stackIn_28_0 = 0;
        int stackIn_30_0 = 0;
        int stackIn_30_1 = 0;
        int stackIn_41_0 = 0;
        int stackIn_53_0 = 0;
        Sprite[] stackIn_64_0 = null;
        RuntimeException decompiledCaughtException = null;
        int var9_int = 0;
        RuntimeException var9 = null;
        Sprite[] var10 = null;
        Sprite[] var11_ref_er__ = null;
        int var11 = 0;
        int var12 = 0;
        Sprite var13 = null;
        int var14 = 0;
        int var15 = 0;
        int var11Lifetime1;
        int var12Lifetime1;
        int var12Lifetime2;
        int var12Lifetime2Lifetime1;
        int var12Lifetime2Lifetime2;
        var15 = Vertigo2.field_L ? 1 : 0;
        try {
          var9_int = param0 + param1 + param5;
          var10 = new Sprite[]{new Sprite(var9_int, var9_int), new Sprite(param8, var9_int), new Sprite(var9_int, var9_int), new Sprite(var9_int, param8), new Sprite(64, 64), new Sprite(var9_int, param8), new Sprite(var9_int, var9_int), new Sprite(param8, var9_int), new Sprite(var9_int, var9_int)};
          var11_ref_er__ = var10;
          var12 = 0;
          scanLoop1: while (true) {
            if (var12 < var11_ref_er__.length) {
              var13 = var11_ref_er__[var12];
              stackIn_13_0 = 0;
              if (var15 != 0) {
                break scanLoop1;
              }
              var14 = stackIn_13_0;
              while (var14 < var13.field_F.length) {
                var13.field_F[var14] = param7;
                var14++;
              }
              var12++;
              continue scanLoop1;
            }
            stackIn_13_0 = param6;
            break;
          }
          if (stackIn_13_0 != 5) {
            field_d = 37;
          }
          var11 = 0;
          scanLoop2: while (true) {
            if (var11 < param0) {
              stackIn_28_0 = 0;
              if (var15 != 0) {
                break scanLoop2;
              }
              var12Lifetime1 = stackIn_28_0;
              while (var9_int > var12Lifetime1) {
                var10[6].field_F[var12Lifetime1 + (-1 + (var9_int - var11)) * var9_int] = param2;
                var10[8].field_F[var12Lifetime1 + (-1 - var11 + var9_int) * var9_int] = param2;
                var10[2].field_F[-1 + var9_int + (-var11 + var9_int * var12Lifetime1)] = param2;
                var10[8].field_F[-var11 + var9_int - 1 + var9_int * var12Lifetime1] = param2;
                var12Lifetime1++;
              }
              var11++;
              continue scanLoop2;
            }
            stackIn_28_0 = 0;
            break;
          }
          var11Lifetime1 = stackIn_28_0;
          while (true) {
            stackIn_30_0 = param0;
            stackIn_30_1 = var11Lifetime1;
            if (stackIn_30_0 > stackIn_30_1) {
              stackIn_41_0 = 0;
              if (var15 == 0) {
                var12Lifetime2 = stackIn_41_0;
                while (var12Lifetime2 < var9_int) {
                  var10[0].field_F[var12Lifetime2 + var9_int * var11Lifetime1] = param4;
                  var10[0].field_F[var9_int * var12Lifetime2 + var11Lifetime1] = param4;
                  stackIn_30_0 = var9_int - var11Lifetime1;
                  stackIn_30_1 = var12Lifetime2;
                  if (stackIn_30_0 > stackIn_30_1) {
                    var10[2].field_F[var11Lifetime1 * var9_int + var12Lifetime2] = param4;
                    var10[6].field_F[var9_int * var12Lifetime2 + var11Lifetime1] = param4;
                  }
                  var12Lifetime2++;
                }
                var11Lifetime1++;
                continue;
              }
            } else {
              stackIn_41_0 = 0;
            }
            var11Lifetime1 = stackIn_41_0;
            scanLoop3: while (true) {
              if (param8 > var11Lifetime1) {
                stackIn_53_0 = 0;
                if (var15 != 0) {
                  break scanLoop3;
                }
                var12Lifetime2Lifetime1 = stackIn_53_0;
                while (param0 > var12Lifetime2Lifetime1) {
                  var10[7].field_F[var11Lifetime1 + (-var12Lifetime2Lifetime1 + (var9_int - 1)) * param8] = param2;
                  var10[5].field_F[-var12Lifetime2Lifetime1 + (-1 + (var9_int + var11Lifetime1 * var9_int))] = param2;
                  var10[1].field_F[var11Lifetime1 + param8 * var12Lifetime2Lifetime1] = param4;
                  var10[3].field_F[var12Lifetime2Lifetime1 + var11Lifetime1 * var9_int] = param4;
                  var12Lifetime2Lifetime1++;
                }
                var11Lifetime1++;
                continue scanLoop3;
              }
              stackIn_53_0 = 0;
              break;
            }
            var11Lifetime1 = stackIn_53_0;
            scanLoop4: while (param8 >> 1 > var11Lifetime1) {
              var12Lifetime2Lifetime2 = 0;
              while (true) {
                if (param5 > var12Lifetime2Lifetime2) {
                  var10[1].field_F[param8 * (-1 - var12Lifetime2Lifetime2 + var9_int) + var11Lifetime1] = param3;
                  var10[3].field_F[-1 + (var9_int - (var12Lifetime2Lifetime2 - var11Lifetime1 * var9_int))] = param3;
                  var10[7].field_F[var11Lifetime1 + var12Lifetime2Lifetime2 * param8] = param3;
                  var10[5].field_F[var12Lifetime2Lifetime2 + var11Lifetime1 * var9_int] = param3;
                  var12Lifetime2Lifetime2++;
                  if (var15 == 0) {
                    continue;
                  }
                } else {
                  var11Lifetime1++;
                }
                break;
              }
              if (var15 == 0) {
                continue scanLoop4;
              }
              break;
            }
            stackIn_64_0 = var10;
            return stackIn_64_0;
          }
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var9 = decompiledCaughtException;
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) var9), "ui.B(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ',' + param6 + ',' + param7 + ',' + param8 + ')');
        }
    }

    final static boolean isFullscreenModeAvailable(int param0) {
        RuntimeException var1 = null;
        boolean stackIn_10_0 = false;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 > -100) {
            TextureMaterialProperties.createBeveledNineSliceSprites(-32, -26, -60, -33, 84, -75, 106, 100, 13);
          }
          stackIn_10_0 = (null != DiskCacheWorker.field_m) && (DiskCacheWorker.field_m.canUseAdaptiveSize(false));
          return stackIn_10_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) var1), "ui.E(" + param0 + ')');
        }
    }

    public static void clearSharedWidgetReferences(int param0) {
        if (param0 != 64) {
          return;
        }
        try {
          field_e = null;
          field_b = null;
        } catch (RuntimeException runtimeException) {
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) runtimeException), "ui.C(" + param0 + ')');
        }
    }

    final static void sendLobbyPlayerIdAction(long param0, int param1, byte param2) {
        RuntimeException runtimeException = null;
        BitPacketBuffer var4 = null;
        int var5 = 0;
        RuntimeException decompiledCaughtException = null;
        try {
          var4 = LobbyRoom.field_Wb;
          var4.writeCipheredByte(param1, 124);
          var4.position = var4.position + 1;
          var5 = var4.position;
          var4.writeByte(6, 88);
          if (param2 < 85) {
            field_b = (UiPanel) null;
          }
          var4.writeLong((byte) -117, param0);
          var4.patchByteLength((byte) 117, var4.position - var5);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) runtimeException), "ui.D(" + param0 + ',' + param1 + ',' + param2 + ')');
        }
    }

    final static String getActiveChatInputWarning(int param0) {
        String stackIn_59_0 = null;
        Object stackIn_105_0 = null;
        RuntimeException decompiledCaughtException = null;
        Object var1 = null;
        Object var2 = null;
        String var3 = null;
        String var4 = null;
        String var5 = null;
        int var6 = 0;
        int var7 = 0;
        String var8 = null;
        int var9 = 0;
        int var10 = 0;
        var10 = Vertigo2.field_L ? 1 : 0;
        try {
          var1 = null;
          var2 = null;
          if (field_g == 0 &&
            null != MultiplayerRejectionOverlayState.field_d) {
            var2 = VerticalGradientTextureFilter.field_E;
          }
          if (2 == field_g &&
            !ByteStorage.canMessagePrivateChatRecipient((byte) 127)) {
            if (!AccountNameLoginRequest.hasFriendWithName(ToggleOptionWidget.field_Kb, (byte) -125)) {
              var2 = Vertigo2.substituteIndexedPlaceholders(new String[]{GameOverlayResources.field_b}, RandomAccessCacheFile.field_b, param0 ^ 410);
              if (var10 != 0) {
                var2 = Vertigo2.substituteIndexedPlaceholders(new String[]{GameOverlayResources.field_b}, ShapeDrawingTextureFilter.field_E, 91);
              }
            } else {
              var2 = Vertigo2.substituteIndexedPlaceholders(new String[]{GameOverlayResources.field_b}, ShapeDrawingTextureFilter.field_E, 91);
            }
            if (BufferedSocket.field_a) {
              ByteStorage.postLocalChatMessage((byte) -114, (String) (var2), 2, (String) null, 0, (String) null);
              LobbyThemeAndLeaderboardSupport.dismissQuickChatMenu(9110);
            }
          }
          if (null == var2 &&
            !CrossPatternTextureFilter.field_z &&
            null == SpriteArchiveAndClientClock.field_c) {
            var2 = AgeValidator.field_l;
          }
          if (param0 != -485) {
            field_b = (UiPanel) null;
          }
          if (null != var2) {
            PacketDelayAndLobbyResources.setChatHeaderText((String) null, MatchSession.field_p, (String) (var2), 0, 0);
          } else {
            var3 = ValidationStatusWidget.field_V;
            var3 = ChatRankAndRasterSupport.prefixChatRankIcon(15709, var3);
            var4 = "";
            var5 = "|";
            var6 = field_g;
            var7 = 0;
            if (var6 == 2) {
              var4 = Vertigo2.substituteIndexedPlaceholders(new String[]{GameOverlayResources.field_b}, BoxBlurTextureFilter.field_B, -114);
              var8 = Vertigo2.substituteIndexedPlaceholders(new String[]{var3}, DateInputWidget.field_L, -128);
              var7 = -485 + (SharedPanelAndClientSettingsResources.field_d.field_Fb + field_b.field_Fb) - (-GameKeyHandler.field_f.stringWidth(var8) + GameKeyHandler.field_f.stringWidth(var4));
              if (var7 < 0) {
                var7 = 0;
              }
            } else {
              if (0 == var6) {
                if (BezierTexturePrimitive.field_j == null &&
                  IndexedSpriteState.field_i) {
                  var4 = "[" + SpriteState.field_A + "] ";
                }
                if (BezierTexturePrimitive.field_j != null) {
                  boolean decompiledSharedTail0 = (!(ViewportSizingController.field_t) ||
                    null == LoginCredentialRequest.field_a);
                  if (!decompiledSharedTail0) {
                    var4 = "[" + LoginCredentialRequest.field_a + "] ";
                    decompiledSharedTail0 = (var10 != 0);
                  }
                  if (decompiledSharedTail0) {
                    var4 = "[" + Vertigo2.substituteIndexedPlaceholders(new String[]{BezierTexturePrimitive.field_j.field_Nb}, VerticalScrollbar.field_Rb, param0 ^ 411) + "] ";
                  }
                  var6 = 1;
                }
              }
              if (ArchiveTextureSource.isChatComposerLayoutInstalled((byte) 118)) {
                stackIn_59_0 = ": ";
              } else {
                stackIn_59_0 = "<img=3>: ";
              }
              var8 = stackIn_59_0;
              var4 = var4 + var3 + var8;
              if (!MusicPatchNode.field_r) {
                if (AudioAndDisplayState.field_b) {
                  var4 = "<col=999999>" + var4 + MeshRasterAndLobbyResources.field_c + "</col>";
                  var5 = "";
                  if (var10 != 0) {
                    var5 = "";
                    var4 = "<col=999999>" + var4 + LocalizedGameText.field_k + "</col>";
                  }
                }
              } else {
                var5 = "";
                var4 = "<col=999999>" + var4 + LocalizedGameText.field_k + "</col>";
              }
              var9 = GameKeyHandler.field_f.stringWidth(var4);
              if (!ArchiveTextureSource.isChatComposerLayoutInstalled((byte) 122)) {
                if (SharedPanelAndClientSettingsResources.field_d.field_pb &&
                  var9 > (-SharedPanelAndClientSettingsResources.field_d.field_ob + PacketBuffer.field_n)) {
                  if (!MusicPatchNode.field_r) {
                    var1 = MeshRasterAndLobbyResources.field_c;
                  } else {
                    var1 = "Broken!";
                  }
                }
                if (SharedPanelAndClientSettingsResources.field_d.field_tb != 0 &&
                  SharedPanelAndClientSettingsResources.field_d.field_ub < var9 &&
                  !MusicPatchNode.field_r) {
                  FaceNormal.resetChatToPublicChannel((byte) -10);
                }
              }
            }
            PacketDelayAndLobbyResources.setChatHeaderText(var5, SamplePlaybackEntry.field_n[var6], var4 + BitmapFont.escapeMarkup(SpriteState.field_D.toString()), var7, 0);
            if (!MouseWheelInput.field_a) {
              field_b.field_pb = false;
            }
            if (field_b.field_pb) {
              var1 = Vertigo2.substituteIndexedPlaceholders(new String[]{var3, GameOverlayResources.field_b}, WhirlpoolHasher.field_g, -113);
            }
          }
          stackIn_105_0 = var1;
          return (String) (stackIn_105_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw RasterTextOverlay.wrapClientException((Throwable) (var1), "ui.A(" + param0 + ')');
        }
    }

    static {
        field_g = 0;
    }
}
