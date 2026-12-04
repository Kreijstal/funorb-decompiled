/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ClientException extends RuntimeException {
    Throwable cause;
    static String field_c;
    String field_e;
    static String field_d;
    static int[] field_f;
    static String field_b;

    final static void updateLobbyMatchButtons(int param0, int param1, boolean param2, boolean param3) {
        UiPanel stackIn_9_0 = null;
        int stackIn_9_1 = 0;
        boolean stackIn_10_2 = false;
        UiPanel stackIn_16_0 = null;
        int stackIn_16_1 = 0;
        boolean stackIn_17_2 = false;
        UiPanel stackIn_21_0 = null;
        int stackIn_21_1 = 0;
        boolean stackIn_22_2 = false;
        CachedNoisePermutation.layoutSlidingLobbyPanels(202);
        if (SpriteTextureMeshRenderer.field_a >= 0) {
          LoginFlowResources.field_c.field_S = Vertigo2.substituteIndexedPlaceholders(new String[]{Integer.toString(SpriteTextureMeshRenderer.field_a)}, IntrusiveNode.field_b, 126);
        } else {
          LoginFlowResources.field_c.field_S = null;
        }
        stackIn_9_0 = LobbyLayoutAndPacketState.field_h;
        stackIn_9_1 = param0 ^ 0;
        stackIn_10_2 = (param3) && (!param2) && (!DisplayNameAndLobbySupport.field_c) && (null == BezierTexturePrimitive.field_j) && (MultiplayerRejectionOverlayState.field_d == null);
        ((UiPanel) (Object) stackIn_9_0).layoutWidgetInRaster(stackIn_9_1, stackIn_10_2);
        stackIn_16_0 = QuickChatCategoryDefinition.field_A;
        stackIn_16_1 = 0;
        stackIn_17_2 = (param3) && (!param2) && (!DisplayNameAndLobbySupport.field_c) && (BezierTexturePrimitive.field_j == null) && (null == MultiplayerRejectionOverlayState.field_d);
        ((UiPanel) (Object) stackIn_16_0).layoutWidgetInRaster(stackIn_16_1, stackIn_17_2);
        stackIn_21_0 = ReflectionCheckRequest.field_v;
        stackIn_21_1 = 0;
        stackIn_22_2 = (param3) && (!param2) && (DisplayNameAndLobbySupport.field_c);
        ((UiPanel) (Object) stackIn_21_0).layoutWidgetInRaster(stackIn_21_1, stackIn_22_2);
        ShapeDrawingTextureFilter.field_D.field_b.updateTabSelection(0);
        if (0 != DirectByteStorage.field_j.field_tb) {
          LevelCamera.field_v = true;
        }
        if (0 != PlayerContextMenu.field_h.field_tb && (DirectByteStorage.field_g ||
          !(QuickChatPhraseDefinition.field_y <= 0) ||
          !(HashNoiseTextureFilter.field_z < 2) &&
          UiPanel.field_eb[12])) {
          LocalizedGameText.sendRatedGameSearchRequest((byte) -50, param1);
        }
        if (FixedCapacityNodeCache.field_f.field_tb != 0) {
          if (PlayerNameAndMenuSupport.field_a.length == 1 &&
            VerticalGradientTextureFilter.field_z != PlayerNameAndMenuSupport.field_a[0]) {
            VerticalGradientTextureFilter.field_z = PlayerNameAndMenuSupport.field_a[0];
          }
          PasswordValidator.sendCreateLobbyRoomRequest(SecondaryNodeHashTable.field_c, VerticalGradientTextureFilter.field_z, param1, param0 - 101, true, 0);
        }
        if (param0 != MenuProjectionAndPointerState.field_c.field_tb) {
          DisplayNameAndLobbySupport.field_c = false;
        }
    }

    ClientException(Throwable param0, String param1) {
        this.field_e = param1;
        this.cause = param0;
    }

    public static void clearStaticReferences(int param0) {
        if (param0 != 0) {
          field_b = (String) null;
        }
        field_f = null;
        field_b = null;
        field_d = null;
        field_c = null;
    }

    final static void updateLobbyPlayerListRows(byte param0, ScrollableWidgetPane param1, boolean param2, int param3, int param4) {
        int var28_int = 0;
        ScrollableWidgetPane stackIn_42_0;
        int stackIn_42_1;
        int stackIn_42_2;
        boolean stackIn_42_3;
        boolean stackIn_43_4 = false;
        int stackIn_46_0 = 0;
        int stackIn_57_0 = 0;
        UiPanel stackIn_93_0 = null;
        int stackIn_93_1 = 0;
        int stackIn_94_2 = 0;
        RuntimeException stackIn_218_0 = null;
        StringBuilder stackIn_218_1 = null;
        String stackIn_219_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var5_int = 0;
        RuntimeException var5 = null;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10_int = 0;
        IntrusiveDeque var10 = null;
        int var11_int = 0;
        Object var11 = null;
        int var12 = 0;
        LobbyPlayerRow var13 = null;
        int var14 = 0;
        UiPanel var15 = null;
        UiPanel var16 = null;
        UiPanel var17 = null;
        UiPanel var18 = null;
        UiPanel var19 = null;
        int var20 = 0;
        String var21 = null;
        int var22 = 0;
        int var23 = 0;
        int var24_int = 0;
        String var24 = null;
        int var25_int = 0;
        Object var25 = null;
        int var26_int = 0;
        Object var26 = null;
        int var27 = 0;
        String var28 = null;
        int var29 = 0;
        int var30 = 0;
        Object var31 = null;
        String var31_ref = null;
        int var31_int = 0;
        int var32 = 0;
        String var33 = null;
        String var34 = null;
        String var35 = null;
        Object var25Lifetime1;
        Object var25Lifetime2;
        Object var31Lifetime1;
        String var31_refLifetime1;
        String var31_refLifetime2;
        Object var31Lifetime1Lifetime1;
        int var9Lifetime1;
        int var11_intLifetime1;
        int var25_intLifetime1;
        int var27Lifetime1;
        int var31_intLifetime1;
        int var27Lifetime2;
        var32 = Vertigo2.field_L ? 1 : 0;
        try {
          var5_int = 0;
          var6 = 0;
          var7 = 0;
          var8 = 0;
          if (BezierTexturePrimitive.field_j != null && (null != MedalTimeAndNameStatus.field_f ||
            ConstantColorTextureFilter.field_D != null ||
            null != SectorCacheStore.field_e ||
            MouseWheelInput.field_b != null)) {
            for (var9 = 0; BrickPatternTextureFilter.field_A > var9; var9++) {
              var10_int = BezierTexturePrimitive.field_j.field_fc[var9] & 255;
              if (MedalTimeAndNameStatus.field_f != null &&
                MedalTimeAndNameStatus.field_f[var9] != null &&
                MedalTimeAndNameStatus.field_f[var9][var10_int]) {
                var5_int = 1;
              }
              if (ConstantColorTextureFilter.field_D != null &&
                null != ConstantColorTextureFilter.field_D[var9]) {
                var11_int = ConstantColorTextureFilter.field_D[var9][var10_int];
                if (var6 < var11_int) {
                  var6 = var11_int;
                }
                if (var11_int != 0 &&
                  !DirectByteStorage.field_g) {
                  var5_int = 1;
                }
              }
              if (null != SectorCacheStore.field_e &&
                null != SectorCacheStore.field_e[var9]) {
                var11_intLifetime1 = SectorCacheStore.field_e[var9][var10_int];
                if (var7 < var11_intLifetime1) {
                  var7 = var11_intLifetime1;
                }
                if (0 != var11_intLifetime1 &&
                  !DirectByteStorage.field_g) {
                  var5_int = 1;
                }
              }
              if (null != MouseWheelInput.field_b &&
                MouseWheelInput.field_b[var9] != null) {
                var8 = var8 | MouseWheelInput.field_b[var9][var10_int];
              }
            }
          }
          stackIn_42_0 = (ScrollableWidgetPane) (param1);
          stackIn_42_1 = param3 * (Archive.field_f + 2) * 4;
          stackIn_42_2 = 2;
          stackIn_42_3 = param2;
          stackIn_43_4 = (AlphaWidgetContainer.field_M == param1);
          stackIn_46_0 = (!((ScrollableWidgetPane) (Object) stackIn_42_0).layoutContentAndPollScroll(stackIn_42_1, stackIn_42_2, stackIn_42_3, stackIn_43_4, -55, Archive.field_f * 2 + 4)) ? 0 : 1;
          var9Lifetime1 = stackIn_46_0;
          var12 = 58 % ((param0 + 19) / 46);
          var10 = param1.field_Nb.field_M;
          var11 = null;
          var13 = (LobbyPlayerRow) (var10.beginBackward((byte) 100));
          while (var13 != null) {
            var14 = 0;
            if (null == var13.field_M) {
              var13.field_Sb = new UiPanel(0L, IterableNodeHashTable.field_b);
              var13.addChildWidget(var13.field_Sb, 125);
              var13.field_Nb = new UiPanel(0L, PlayerListAndMusicLoadingResources.field_b);
              if (MidiPcmStream.field_S) {
                var13.addChildWidget(var13.field_Nb, 120);
              }
              var13.field_Nb.field_O = 2;
              var13.field_Qb = new UiPanel(0L, AccountRequestState.field_b);
              var13.addChildWidget(var13.field_Qb, 122);
              var13.inheritParentDrawStateInChildren(-2147483648);
              var13.field_Tb = new UiPanel(0L, YawTransformConfiguration.field_c);
              var13.addChildWidget(var13.field_Tb, 123);
              var13.field_Lb = new UiPanel(0L, ChatMenuActions.field_b);
              var13.addChildWidget(var13.field_Lb, 122);
              var14 = 1;
            }
            var13.field_Sb.field_S = null;
            var15 = var13.field_Sb;
            var13.field_Sb.field_db = 0;
            var15.field_Fb = 0;
            var13.field_Nb.field_S = null;
            var13.field_Nb.field_db = 0;
            var16 = var13.field_Nb;
            var13.field_Tb.field_S = null;
            var16.field_Fb = 0;
            var17 = var13.field_Tb;
            var13.field_Tb.field_db = 0;
            var17.field_Fb = 0;
            var13.field_Lb.field_S = null;
            var18 = var13.field_Lb;
            var13.field_Lb.field_db = 0;
            var18.field_Fb = 0;
            var13.field_Qb.field_S = null;
            var19 = var13.field_Qb;
            var13.field_Qb.field_db = 0;
            var19.field_Fb = 0;
            var13.field_Fb = param1.field_Nb.field_Fb;
            var20 = 0;
            var33 = var13.field_Wb;
            var22 = 72;
            if (LobbyTabAndPlayerListState.field_f == param1) {
              var22 += 42;
            }
            var34 = BitmapFont.truncateWithEllipsis(var13.field_Sb.field_z, var33, var22);
            var21 = var34;
            stackIn_57_0 = (var34.equals(var13.field_Wb)) ? 0 : 1;
            var23 = stackIn_57_0;
            if (var13.field_Ib >= 4) {
              var21 = "<img=" + (-4 + (var13.field_Ib + FixedPointTrigAndRasterSupport.field_e)) + ">" + var34;
            } else {
              if (var13.field_Ib > 0) {
                var21 = "<img=" + (-1 + var13.field_Ib) + ">" + var34;
              }
            }
            boolean decompiledFrameRemainder0 = true;
            var13.field_Sb.field_S = var21;
            if (!var13.isLobbyActionUnavailable(15)) {
              var24_int = 16764006;
              var25_int = 16777215;
              if (var5_int != 0 &&
                !var13.field_Zb ||
                (!(var6 <= var13.field_Rb) ||
                !(var7 <= var13.field_Mb) ||
                !(0 >= (var8 & ~var13.field_Kb)))) {
                var24_int = 8414771;
                var25_int = 8421504;
              }
              var13.field_Tb.field_A = var24_int;
              var13.field_Nb.field_A = var24_int;
              var13.field_Sb.field_A = var24_int;
              var13.field_Sb.field_K = var25_int;
              var13.field_Sb.field_H = var25_int;
              var13.field_Sb.field_B = var25_int;
              var13.field_Nb.field_K = var25_int;
              var13.field_Nb.field_H = var25_int;
              var13.field_Nb.field_B = var25_int;
              var13.field_Tb.field_K = var25_int;
              var13.field_Tb.field_H = var25_int;
              var13.field_Tb.field_B = var25_int;
              if (RoomPlayerListAndSpriteSupport.field_d == param1) {
                if (!BezierTexturePrimitive.field_j.field_kc) {
                  var13.field_Lb.field_S = LevelSimulation.field_F;
                }
              } else {
                if (!var13.field_Yb) {
                  if (var13.field_Ob) {
                    var13.field_Sb.field_S = Vertigo2.substituteIndexedPlaceholders(new String[]{var21}, StripedProgressWidget.field_N, -114);
                    var13.field_Tb.field_S = ImageProducerRasterBuffer.field_k;
                    var13.field_Lb.field_S = LobbyPlayerRow.field_ac;
                  } else {
                    var13.field_Tb.field_S = MeshProjectionAndLobbyResources.field_a;
                  }
                } else {
                  var13.field_Sb.field_S = Vertigo2.substituteIndexedPlaceholders(new String[]{var21}, SpriteArchiveAndClientClock.field_b, 112);
                  var13.field_Lb.field_S = NineSliceFrame.field_c;
                }
              }
              var26_int = 0;
              if (BezierTexturePrimitive.field_j != null &&
                LevelCamera.isLocalPlayerLobbyHost(false) &&
                RadialSelectorWidget.field_N != var13.field_Pb) {
                if (var13.field_Tb.field_S != null) {
                  var27 = var13.field_Tb.measurePreferredWidth(-21391) + NetworkArchiveRequest.field_G * 2;
                  var13.field_Tb.setBoundsAndResetScroll(113, var27, Archive.field_f, var20, var26_int);
                  var26_int = var26_int + var27;
                }
                if (var13.field_Lb.field_S != null) {
                  if (param1 != RoomPlayerListAndSpriteSupport.field_d) {
                    var27Lifetime2 = var13.field_Lb.measurePreferredWidth(-21391) + NetworkArchiveRequest.field_G * 2;
                  } else {
                    var27Lifetime2 = 40;
                  }
                  var13.field_Lb.setBoundsAndResetScroll(106, var27Lifetime2, Archive.field_f, var20, var26_int);
                  var26_int = var26_int + var27Lifetime2;
                }
              }
              stackIn_93_0 = var13.field_Sb;
              stackIn_93_1 = 110;
              if (!MidiPcmStream.field_S) {
                stackIn_94_2 = 0;
              } else {
                stackIn_94_2 = 42;
              }
              ((UiPanel) (Object) stackIn_93_0).setBoundsAndResetScroll(stackIn_93_1, -stackIn_94_2 + var13.field_Fb - var26_int, Archive.field_f, var20, var26_int);
              var13.field_Nb.field_S = Integer.toString(var13.field_Rb);
              var13.field_Nb.setBoundsAndResetScroll(91, 40, Archive.field_f, var20, -40 + var13.field_Fb);
              var20 = var20 + Archive.field_f;
              if (var13.field_Sb.field_pb &&
                var23 != 0) {
                NumericDateInputWidget.field_S = var13.field_Wb;
                if (((AnimationSkeleton.field_t != null)) &&
                  ((AnimationSkeleton.field_t[var13.field_Ib] != null))) {
                  NumericDateInputWidget.field_S = NumericDateInputWidget.field_S + " - " + AnimationSkeleton.field_t[var13.field_Ib];
                }
                decompiledFrameRemainder0 = false;
              }
              else {
                if (var13.field_Sb.field_pb &&
                  null != AnimationSkeleton.field_t &&
                  AnimationSkeleton.field_t[var13.field_Ib] != null) {
                  NumericDateInputWidget.field_S = AnimationSkeleton.field_t[var13.field_Ib];
                }
              }
            }
            var24 = AnimatedMenuBackdrop.formatLobbyGameClosureMessage((byte) -1, var21, var13.field_Hb);
            var25 = var24;
            var31 = var25;
            var26 = var31;
            var25Lifetime1 = var24;
            if (var24 != null) {
              var25_intLifetime1 = var13.field_Qb.field_z.lineCount(var24, var13.field_Fb + (-NetworkArchiveRequest.field_G - NetworkArchiveRequest.field_G));
              var13.field_Qb.field_U = var13.field_Ub * 256 / ConstantMonochromeTextureFilter.field_D;
              var13.field_Qb.field_S = var24;
              var13.field_Qb.setBoundsAndResetScroll(125, -(NetworkArchiveRequest.field_G * 2) + var13.field_Fb, Archive.field_f * var25_intLifetime1, var20, NetworkArchiveRequest.field_G);
              var20 = var20 + Archive.field_f * var25_intLifetime1;
            }
            if (var9Lifetime1 == 0) {
              var13.field_kb = -var13.field_db + var20;
            }
            if (var14 != 0) {
              param1.field_Nb.positionWidgetBelow((byte) 8, (UiPanel) (var11), var13, 2);
            }
            if (0 != var13.field_tb &&
              !var13.isLobbyActionUnavailable(15)) {
              if (var13.field_Tb.field_tb == 0) {
                if (var13.field_Lb.field_tb != 0) {
                  PacketBuffer.writeLongPayloadPacket(var13.field_Pb, param4, (byte) -128);
                } else {
                  ConnectionPhase.openLobbyPlayerContextMenu(ModalDialogHost.field_N, 0, param1, var13, false, 0, MultiplayerLobbyState.field_e);
                }
              } else {
                TextureMaterialProperties.sendLobbyPlayerIdAction(var13.field_Pb, param4, (byte) 99);
              }
            }
            var11 = var13;
            if (var13.field_G) {
              if (var13.isLobbyActionUnavailable(15)) {
                var13 = (LobbyPlayerRow) (var10.nextBackward(84));
                continue;
              }
              var25Lifetime2 = null;
              if (var13.field_Pb != RadialSelectorWidget.field_N) {
                if (var5_int != 0 &&
                  !var13.field_Zb) {
                  var25Lifetime2 = Vertigo2.substituteIndexedPlaceholders(new String[]{var21}, SpriteTextureMeshRenderer.field_b, 49);
                  var31Lifetime1 = var25Lifetime2;
                  var26 = var31Lifetime1;
                  var25Lifetime2 = var26;
                  var31Lifetime1Lifetime1 = var25Lifetime2;
                  var26 = var31Lifetime1Lifetime1;
                } else {
                  if (var7 <= var13.field_Mb) {
                    if (var6 > var13.field_Rb) {
                      var25Lifetime2 = Vertigo2.substituteIndexedPlaceholders(new String[]{var21, Integer.toString(var6)}, QuickChatCategoryDefinition.field_t, 62);
                    } else {
                      if (0 != (~var13.field_Kb & var8)) {
                        var26_int = BitAndTextureDimensions.highestOneBit(var8 & ~var13.field_Kb, (byte) 79);
                        var25Lifetime2 = Vertigo2.substituteIndexedPlaceholders(new String[]{var21}, EmailLocalPartValidation.field_o, -22);
                        if (0 < var26_int &&
                          ToggleButton.field_H != null &&
                          ToggleButton.field_H.length >= var26_int &&
                          null != ToggleButton.field_H[var26_int - 1]) {
                          var25Lifetime2 = Vertigo2.substituteIndexedPlaceholders(new String[]{var21}, ToggleButton.field_H[-1 + var26_int][2], 49);
                        }
                      }
                    }
                  } else {
                    var26_int = -var13.field_Mb + var7;
                    if (var26_int == 1) {
                      var25Lifetime2 = Vertigo2.substituteIndexedPlaceholders(new String[]{var21}, UnderlinedLinkStyle.field_c, 4);
                    }
                    var25Lifetime2 = Vertigo2.substituteIndexedPlaceholders(new String[]{var21, Integer.toString(var26_int)}, QueuedPlayerSlot.field_p, -15);
                  }
                }
              } else {
                if (var5_int != 0 &&
                  !var13.field_Zb) {
                  var25Lifetime2 = PacketBuffer.field_r;
                } else {
                  if (var13.field_Mb < var7) {
                    var26_int = var7 - var13.field_Mb;
                    if (1 == var26_int) {
                      var25Lifetime2 = DualLinkNodeDeque.field_c;
                    }
                    var25Lifetime2 = Vertigo2.substituteIndexedPlaceholders(new String[]{null, Integer.toString(var26_int)}, DelegatingCanvas.field_d, -116);
                  } else {
                    if (var6 <= var13.field_Rb) {
                      if (0 != (var8 & ~var13.field_Kb)) {
                        var26_int = BitAndTextureDimensions.highestOneBit(~var13.field_Kb & var8, (byte) 79);
                        var25Lifetime2 = ChatPanelSetup.field_f;
                        if (var26_int > 0 &&
                          null != ToggleButton.field_H &&
                          ToggleButton.field_H.length >= var26_int &&
                          ToggleButton.field_H[var26_int - 1] != null) {
                          var25Lifetime2 = ToggleButton.field_H[var26_int - 1][1];
                        }
                      }
                    } else {
                      var25Lifetime2 = Vertigo2.substituteIndexedPlaceholders(new String[]{null, Integer.toString(var6)}, MeshMaterial.field_c, -126);
                    }
                  }
                }
              }
              if (var25Lifetime2 != null) {
                var35 = "<col=A00000>" + (String) (var25Lifetime2);
                var31_ref = var35;
                var26 = var31_ref;
                var25Lifetime2 = var26;
                var31_refLifetime1 = var35;
                var26 = var31_refLifetime1;
                var26 = null;
                var27Lifetime1 = 0;
                for (var28_int = 0; BrickPatternTextureFilter.field_A > var28_int; var28_int++) {
                  var29 = BezierTexturePrimitive.field_j.field_fc[var28_int] & 255;
                  var30 = 0;
                  if (MedalTimeAndNameStatus.field_f != null &&
                    MedalTimeAndNameStatus.field_f[var28_int] != null &&
                    MedalTimeAndNameStatus.field_f[var28_int][var29] &&
                    !var13.field_Zb) {
                    var30 = 1;
                  }
                  if (ConstantColorTextureFilter.field_D != null &&
                    ConstantColorTextureFilter.field_D[var28_int] != null) {
                    var31_int = ConstantColorTextureFilter.field_D[var28_int][var29];
                    if (var31_int != 0 &&
                      !DirectByteStorage.field_g &&
                      !var13.field_Zb) {
                      var30 = 1;
                    }
                    if (var13.field_Rb < var31_int) {
                      var30 = 1;
                    }
                  }
                  if (SectorCacheStore.field_e != null &&
                    null != SectorCacheStore.field_e[var28_int]) {
                    var31_intLifetime1 = SectorCacheStore.field_e[var28_int][var29];
                    if (var31_intLifetime1 != 0 &&
                      !DirectByteStorage.field_g &&
                      !var13.field_Zb) {
                      var30 = 1;
                    }
                    if (var31_intLifetime1 > var13.field_Mb) {
                      var30 = 1;
                    }
                  }
                  if (null != MouseWheelInput.field_b &&
                    null != MouseWheelInput.field_b[var28_int] &&
                    (~var13.field_Kb & MouseWheelInput.field_b[var28_int][var29]) != 0) {
                    var30 = 1;
                  }
                  if (var30 != 0) {
                    var31_refLifetime2 = "<col=A00000>" + RandomLineTextureFilter.field_C[var28_int] + "</col>";
                    var26 = var31_refLifetime2;
                    var25Lifetime2 = var26;
                    var26 = var31_refLifetime2;
                    if (var26 == null) {
                      var26 = var31_refLifetime2;
                      var25Lifetime2 = var26;
                      var25Lifetime2 = var26;
                    } else {
                      var26 = (String) (var26) + ", " + var31_refLifetime2;
                      var27Lifetime1 = 1;
                    }
                  }
                }
                if (RoomPlayerListAndSpriteSupport.field_d == param1 &&
                  LevelCamera.isLocalPlayerLobbyHost(false)) {
                  if (var27Lifetime1 == 0) {
                    var25Lifetime2 = var35 + "<br>" + Vertigo2.substituteIndexedPlaceholders(new String[]{(String) (var26)}, StatefulWidgetRenderer.field_u, 38);
                  } else {
                    var25Lifetime2 = var35 + "<br>" + LobbyTabLayout.field_f + (String) (var26);
                  }
                } else {
                  if (var27Lifetime1 != 0) {
                    var25Lifetime2 = var35 + "<br>" + LabeledWidgetContainer.field_G + (String) (var26);
                  } else {
                    var25Lifetime2 = var35 + "<br>" + Vertigo2.substituteIndexedPlaceholders(new String[]{(String) (var26)}, ChatHistoryAndClientUi.field_d, -114);
                  }
                }
                if (RoomPlayerListAndSpriteSupport.field_d == param1 &&
                  !LevelCamera.isLocalPlayerLobbyHost(false)) {
                  var28 = BezierTexturePrimitive.field_j.field_Nb;
                  var25Lifetime2 = (String) (var25Lifetime2) + "<br>" + Vertigo2.substituteIndexedPlaceholders(new String[]{var28}, DropTargetWidgetContainer.field_J, -119);
                }
                NumericDateInputWidget.field_S = (String) (var25Lifetime2);
              }
            }
            var13 = (LobbyPlayerRow) (var10.nextBackward(84));
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_218_0 = var5;
          stackIn_218_1 = new StringBuilder().append("dg.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_219_2 = "null";
          } else {
            stackIn_219_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_218_0), ((StringBuilder) (Object) stackIn_218_1).append(stackIn_219_2).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    static {
        field_c = "Highscores";
        field_b = "Time Attack Level <%0>";
    }
}
