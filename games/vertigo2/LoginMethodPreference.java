/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LoginMethodPreference {
    static String field_a;
    static String field_c;
    int field_b;
    static String field_d;

    final static void rasterizeClippedSolidCircle(int param0, int param1, int param2, int param3, boolean param4) {
        RuntimeException decompiledCaughtException = null;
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
        java.applet.Applet var16 = null;
        int var11Lifetime1;
        int var12Lifetime1;
        int var13Lifetime1;
        int var14Lifetime1;
        var15 = Vertigo2.field_L ? 1 : 0;
        try {
          var5_int = 0;
          var6 = param1;
          if (param4) {
            var16 = (java.applet.Applet) null;
            LoginMethodPreference.checkAppletUsernameParameter(true, (java.applet.Applet) null);
          }
          var7 = -param1;
          var8 = -1;
          var9 = TextHotspotBounds.clampToRange((byte) -14, BitAndTextureDimensions.field_a, param0 + param1, CanvasInputAndMusicPatchSupport.field_e);
          var10 = TextHotspotBounds.clampToRange((byte) -14, BitAndTextureDimensions.field_a, param0 - param1, CanvasInputAndMusicPatchSupport.field_e);
          RasterSpanAndClientResources.fillRasterSpan(-110, var10, HighscoreSummaryRow.field_e[param2], var9, param3);
          while (var6 > var5_int) {
            var8 += 2;
            var7 = var7 + var8;
            if (var7 > 0) {
              var6--;
              var7 = var7 - (var6 << 1);
              var11 = param2 - var6;
              var12 = param2 + var6;
              if (var12 >= LobbyStyleAndMessageResources.field_e &&
                WidgetContainer.field_D >= var11) {
                var13 = TextHotspotBounds.clampToRange((byte) -14, BitAndTextureDimensions.field_a, param0 + var5_int, CanvasInputAndMusicPatchSupport.field_e);
                var14 = TextHotspotBounds.clampToRange((byte) -14, BitAndTextureDimensions.field_a, param0 - var5_int, CanvasInputAndMusicPatchSupport.field_e);
                if (var12 <= WidgetContainer.field_D) {
                  RasterSpanAndClientResources.fillRasterSpan(-123, var14, HighscoreSummaryRow.field_e[var12], var13, param3);
                }
                if (LobbyStyleAndMessageResources.field_e <= var11) {
                  RasterSpanAndClientResources.fillRasterSpan(-86, var14, HighscoreSummaryRow.field_e[var11], var13, param3);
                }
              }
            }
            var5_int++;
            var11Lifetime1 = -var5_int + param2;
            var12Lifetime1 = var5_int + param2;
            if (var12Lifetime1 < LobbyStyleAndMessageResources.field_e) {
              continue;
            }
            if (var11Lifetime1 > WidgetContainer.field_D) {
              continue;
            }
            var13Lifetime1 = TextHotspotBounds.clampToRange((byte) -14, BitAndTextureDimensions.field_a, var6 + param0, CanvasInputAndMusicPatchSupport.field_e);
            var14Lifetime1 = TextHotspotBounds.clampToRange((byte) -14, BitAndTextureDimensions.field_a, -var6 + param0, CanvasInputAndMusicPatchSupport.field_e);
            if (WidgetContainer.field_D >= var12Lifetime1) {
              RasterSpanAndClientResources.fillRasterSpan(-88, var14Lifetime1, HighscoreSummaryRow.field_e[var12Lifetime1], var13Lifetime1, param3);
            }
            if (var11Lifetime1 < LobbyStyleAndMessageResources.field_e) {
              continue;
            }
            RasterSpanAndClientResources.fillRasterSpan(-97, var14Lifetime1, HighscoreSummaryRow.field_e[var11Lifetime1], var13Lifetime1, param3);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) var5), "tq.A(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ')');
        }
    }

    final static void readLobbyStateUpdate(byte param0) {
        int stackIn_47_0 = 0;
        LobbyPlayerRow stackIn_53_0 = null;
        boolean stackIn_54_1 = false;
        LobbyPlayerRow stackIn_102_0 = null;
        boolean stackIn_103_1 = false;
        RuntimeException decompiledCaughtException = null;
        BitPacketBuffer var1 = null;
        RuntimeException var1_ref = null;
        int var2 = 0;
        int var3 = 0;
        long var3_long = 0L;
        LobbyPlayerRow var3_ref_bs = null;
        LobbyRoom var4 = null;
        int var4_int = 0;
        int var5 = 0;
        LobbyRoom var6 = null;
        LobbyPlayerRow var7 = null;
        int var8 = 0;
        LobbyPlayerRow var8_ref_bs = null;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        LobbyRoom var13 = null;
        LobbyPlayerRow var14 = null;
        LobbyRoom var15 = null;
        Object var16 = null;
        Object var17 = null;
        Object var18 = null;
        LobbyRoom var18_ref = null;
        String var19 = null;
        String var20 = null;
        String var21 = null;
        LobbyPlayerRow var22 = null;
        LobbyPlayerRow var23 = null;
        LobbyRoom var24 = null;
        LobbyPlayerRow var25 = null;
        String var26 = null;
        String var27 = null;
        LobbyPlayerRow var28 = null;
        LobbyPlayerRow var29 = null;
        Object var30 = null;
        LobbyRoom var31 = null;
        LobbyRoom var32 = null;
        LobbyPlayerRow var33 = null;
        LobbyPlayerRow var3_ref_bsLifetime1;
        int var3Lifetime1;
        int var3Lifetime2;
        int var3Lifetime3;
        long var3_longLifetime1;
        long var3_longLifetime2;
        int var4_intLifetime1;
        int var5Lifetime1;
        int var3Lifetime4;
        int var3Lifetime5;
        int var3Lifetime6;
        long var3_longLifetime2Lifetime1;
        int var5Lifetime1Lifetime1;
        var18 = null;
        var16 = null;
        var30 = null;
        var17 = null;
        var11 = Vertigo2.field_L ? 1 : 0;
        try {
          var1 = SoundCache.field_f;
          if (param0 != -66) {
            return;
          }
          var2 = ((PacketBuffer) ((Object) var1)).readUnsignedByte(-11);
          if (var2 != 0 &&
            var2 != 1 &&
            var2 != 2 &&
            var2 != 3 &&
            var2 != 4) {
            if (5 == var2) {
              var3_long = ((PacketBuffer) ((Object) var1)).readLong(param0 - 30950);
              var20 = ((PacketBuffer) ((Object) var1)).readString(128);
              var19 = ((PacketBuffer) ((Object) var1)).readString(128);
              var21 = ((PacketBuffer) ((Object) var1)).readString(128);
              var22 = LevelTile.findLobbyPlayerById(var3_long, -126);
              var8_ref_bs = var22;
              stackIn_47_0 = (var19.equals("")) ? 0 : 1;
              var9 = stackIn_47_0;
              if (var22 != null) {
                if (var9 != 0) {
                  var22.setLobbyPlayerNames(1, var21, var20);
                }
              } else {
                var8_ref_bs = new LobbyPlayerRow(var20, var21, var3_long);
                GameShell.field_l.put(var8_ref_bs, var3_long, 61);
              }
              var8_ref_bs.field_Jb = SpriteArchiveAndClientClock.correctedCurrentTimeMillis(53) - (long)((PacketBuffer) ((Object) var1)).readInt(true);
              var8_ref_bs.field_Rb = ((PacketBuffer) ((Object) var1)).readUnsignedShort((byte) -11);
              var10 = ((PacketBuffer) ((Object) var1)).readVarInt(false);
              var8_ref_bs.field_Mb = var10 >> 1;
              stackIn_53_0 = var8_ref_bs;
              stackIn_54_1 = ((var10 & 1) != 0);
              stackIn_53_0.field_Zb = stackIn_54_1;
              var8_ref_bs.field_Ib = ((PacketBuffer) ((Object) var1)).readUnsignedByte(param0 + 55);
              var8_ref_bs.field_Kb = ((PacketBuffer) ((Object) var1)).readUnsignedByte(-11);
              NetworkArchiveRequest.insertSortedLobbyPlayer((byte) 77, var8_ref_bs);
              return;
            }
            if (var2 == 6) {
              var3_longLifetime1 = ((PacketBuffer) ((Object) var1)).readLong(-31016);
              var5 = ((PacketBuffer) ((Object) var1)).readUnsignedByte(-11);
              var23 = LevelTile.findLobbyPlayerById(var3_longLifetime1, 86);
              if (var23 == null) {
                return;
              }
              if (var23.field_Ob) {
                var23.field_Ob = false;
                ColorImageRowCache.field_j = ColorImageRowCache.field_j - 1;
              }
              if (var5 != 0) {
                var23.field_Hb = var5;
                var23.field_Ub = ConstantMonochromeTextureFilter.field_D;
              } else {
                var23.unlink(param0 ^ -68);
              }
              var23.unlinkSecondary(-124);
              return;
            }
            if (var2 == 7) {
              var33 = (LobbyPlayerRow) (AccountRegistrationPanel.field_J.beginBackward((byte) 100));
              while (var33 != null) {
                var33.unlink(2);
                var33.unlinkSecondary(param0 - 59);
                var33 = (LobbyPlayerRow) (AccountRegistrationPanel.field_J.nextBackward(88));
              }
              ColorImageRowCache.field_j = 0;
              return;
            }
            if (var2 == 8) {
              var3 = ((PacketBuffer) ((Object) var1)).readUnsignedShort((byte) -11);
              var4 = (LobbyRoom) (LobbyConnectionState.field_b.get(3661, (long)var3));
              if (var4 == null) {
                var4 = new LobbyRoom(BrickPatternTextureFilter.field_A);
                LobbyConnectionState.field_b.put(var4, (long)var3, 45);
              }
              MidiNoteMask.decodeLobbyRoomOptions(var4, true, var1, true);
              DisplayNameAndLobbySupport.insertSortedLobbyRoom(true, var4);
              return;
            }
            if (9 == var2) {
              var3Lifetime4 = ((PacketBuffer) ((Object) var1)).readUnsignedShort((byte) -11);
              var4_int = ((PacketBuffer) ((Object) var1)).readUnsignedByte(-11);
              var32 = (LobbyRoom) (LobbyConnectionState.field_b.get(3661, (long)var3Lifetime4));
              if (var32 == null) {
                return;
              }
              if (var4_int != 0) {
                var32.field_Lb = var4_int;
                var32.field_ic = ConstantMonochromeTextureFilter.field_D;
              } else {
                var32.unlink(2);
              }
              var32.unlinkSecondary(-108);
              return;
            }
            if (var2 == 10) {
              var31 = (LobbyRoom) (CachedMaterialTextureSource.field_p.beginBackward((byte) 100));
              while (var31 != null) {
                var31.unlink(2);
                var31.unlinkSecondary(-103);
                var31 = (LobbyRoom) (CachedMaterialTextureSource.field_p.nextBackward(49));
              }
              return;
            }
            if (var2 != 11 &&
              var2 != 12) {
              if (var2 == 13) {
                var3Lifetime5 = ((PacketBuffer) ((Object) var1)).readUnsignedShort((byte) -11);
                var4_intLifetime1 = ((PacketBuffer) ((Object) var1)).readUnsignedByte(-11);
                var15 = (LobbyRoom) (LobbyConnectionState.field_b.get(3661, (long)var3Lifetime5));
                if (var15 == null) {
                  return;
                }
                var15.field_qc = false;
                var13 = var15;
                var6 = var13;
                var13.field_Sb = false;
                if (0 != var4_intLifetime1) {
                  var15.field_ic = ConstantMonochromeTextureFilter.field_D;
                  var15.field_Lb = var4_intLifetime1;
                }
                DisplayNameAndLobbySupport.insertSortedLobbyRoom(true, var15);
                return;
              }
              if (var2 != 14 &&
                var2 != 16) {
                if (var2 != 15 &&
                  var2 != 17) {
                  if (var2 == 18) {
                    var3_longLifetime2 = ((PacketBuffer) ((Object) var1)).readLong(-31016);
                    var26 = ((PacketBuffer) ((Object) var1)).readString(128);
                    var27 = ((PacketBuffer) ((Object) var1)).readString(128);
                    var7 = ClampTextureFilter.findLobbyPlayerRowById(var3_longLifetime2, (byte) 89);
                    if (var7 == null) {
                      var7 = new LobbyPlayerRow(var26, var27, var3_longLifetime2);
                      ToggleButton.field_I.put(var7, var3_longLifetime2, param0 - 1);
                      BezierTexturePrimitive.field_j.field_Qb = BezierTexturePrimitive.field_j.field_Qb + 1;
                    }
                    var7.field_Rb = ((PacketBuffer) ((Object) var1)).readUnsignedShort((byte) -11);
                    var8 = ((PacketBuffer) ((Object) var1)).readVarInt(false);
                    stackIn_102_0 = var7;
                    stackIn_103_1 = ((var8 & 1) != 0);
                    stackIn_102_0.field_Zb = stackIn_103_1;
                    var7.field_Mb = var8 >> 1;
                    var7.field_Ib = ((PacketBuffer) ((Object) var1)).readUnsignedByte(-11);
                    var7.field_Kb = ((PacketBuffer) ((Object) var1)).readUnsignedByte(-11);
                    ContextMenuWidget.field_Rb.addFirst(var7, false);
                    return;
                  }
                  if (var2 == 19) {
                    var3_longLifetime2 = ((PacketBuffer) ((Object) var1)).readLong(-31016);
                    var5Lifetime1 = ((PacketBuffer) ((Object) var1)).readUnsignedByte(-11);
                    var14 = ClampTextureFilter.findLobbyPlayerRowById(var3_longLifetime2, (byte) 127);
                    var28 = var14;
                    if (var14 == null) {
                      return;
                    }
                    if (var5Lifetime1 == 0) {
                      var28.unlink(param0 ^ -68);
                    } else {
                      var14.field_Ub = ConstantMonochromeTextureFilter.field_D;
                      var14.field_Hb = var5Lifetime1;
                    }
                    var28.unlinkSecondary(param0 ^ 58);
                    BezierTexturePrimitive.field_j.field_Qb = BezierTexturePrimitive.field_j.field_Qb - 1;
                    return;
                  }
                  if (var2 == 20) {
                    MidiNoteMask.decodeLobbyRoomOptions(BezierTexturePrimitive.field_j, true, var1, false);
                    return;
                  }
                  if (var2 == 21) {
                    var3Lifetime5 = ((PacketBuffer) ((Object) var1)).readUnsignedShort((byte) -11);
                    if (var3Lifetime5 == 0) {
                      Archive.field_h = 0L;
                      return;
                    }
                    Archive.field_h = (long)var3Lifetime5 + SpriteArchiveAndClientClock.correctedCurrentTimeMillis(102);
                    return;
                  }
                  if (var2 == 22) {
                    SpriteTextureMeshRenderer.field_a = ((PacketBuffer) ((Object) var1)).readUnsignedShort((byte) -11);
                    EmailLocalPartValidation.field_w = ((PacketBuffer) ((Object) var1)).readVarInt(false);
                    return;
                  }
                  if (var2 == 23) {
                    RadialSelectorWidget.field_N = ((PacketBuffer) ((Object) var1)).readLong(param0 ^ 31078);
                    return;
                  }
                  HuffmanCodec.reportClientError((Throwable) null, "L1: " + RotationQuaternion.formatIncomingPacketDiagnostics(param0 + 181), 0);
                  TileTextureFilter.closeGameServiceSocket((byte) -115);
                  return;
                }
                var3_longLifetime2 = ((PacketBuffer) ((Object) var1)).readLong(-31016);
                var5Lifetime1Lifetime1 = ((PacketBuffer) ((Object) var1)).readUnsignedByte(-11);
                var25 = LevelTile.findLobbyPlayerById(var3_longLifetime2, -126);
                if (var25 != null) {
                  if (var5Lifetime1Lifetime1 != 0) {
                    var25.field_Ub = ConstantMonochromeTextureFilter.field_D;
                    var25.field_Hb = var5Lifetime1Lifetime1;
                  }
                  if (15 == var2) {
                    var25.field_Yb = false;
                  } else {
                    if (var25.field_Ob) {
                      var25.field_Ob = false;
                      ColorImageRowCache.field_j = ColorImageRowCache.field_j - 1;
                    }
                  }
                  NetworkArchiveRequest.insertSortedLobbyPlayer((byte) 77, var25);
                }
                return;
              }
              var3_longLifetime2Lifetime1 = ((PacketBuffer) ((Object) var1)).readLong(-31016);
              var29 = LevelTile.findLobbyPlayerById(var3_longLifetime2Lifetime1, -8);
              if (var29 != null) {
                if (var2 != 14) {
                  if (!var29.field_Ob) {
                    var29.field_Ob = true;
                    ColorImageRowCache.field_j = ColorImageRowCache.field_j + 1;
                  }
                } else {
                  var29.field_Yb = true;
                }
                NetworkArchiveRequest.insertSortedLobbyPlayer((byte) 77, var29);
              }
              return;
            }
            var3Lifetime6 = ((PacketBuffer) ((Object) var1)).readUnsignedShort((byte) -11);
            var18_ref = (LobbyRoom) (LobbyConnectionState.field_b.get(param0 ^ -3597, (long)var3Lifetime6));
            var24 = var18_ref;
            if (var24 != null) {
              if (var2 != 11) {
                var24.field_qc = true;
              } else {
                var24.field_Sb = true;
              }
              DisplayNameAndLobbySupport.insertSortedLobbyRoom(true, var24);
            }
            return;
          }
          var3_ref_bs = (LobbyPlayerRow) (ContextMenuWidget.field_Rb.beginBackward((byte) 100));
          while (var3_ref_bs != null) {
            var3_ref_bs.unlink(2);
            var3_ref_bs.unlinkSecondary(-117);
            var3_ref_bs = (LobbyPlayerRow) (ContextMenuWidget.field_Rb.nextBackward(param0 + 181));
          }
          var3_ref_bsLifetime1 = (LobbyPlayerRow) (GameShell.field_l.first(-128));
          while (var3_ref_bsLifetime1 != null) {
            if (var3_ref_bsLifetime1.field_Yb ||
              var3_ref_bsLifetime1.field_Ob) {
              if (var3_ref_bsLifetime1.field_Ob) {
                ColorImageRowCache.field_j = ColorImageRowCache.field_j - 1;
                var3_ref_bsLifetime1.field_Ob = false;
              }
              var3_ref_bsLifetime1.field_Yb = false;
              NetworkArchiveRequest.insertSortedLobbyPlayer((byte) 77, var3_ref_bsLifetime1);
            }
            var3_ref_bsLifetime1 = (LobbyPlayerRow) (GameShell.field_l.next((byte) -60));
          }
          if (var2 == 1 &&
            BezierTexturePrimitive.field_j != null) {
            CachedMaterialTextureSource.field_q = BezierTexturePrimitive.field_j.field_Nb;
          }
          if (4 == var2) {
            var3Lifetime1 = ((PacketBuffer) ((Object) var1)).readUnsignedShort((byte) -11);
            BezierTexturePrimitive.field_j = new LobbyRoom(BrickPatternTextureFilter.field_A);
            BezierTexturePrimitive.field_j.setSecondaryKey(-1, (long)var3Lifetime1);
            MidiNoteMask.decodeLobbyRoomOptions(BezierTexturePrimitive.field_j, true, var1, false);
            Archive.field_h = 0L;
          } else {
            BezierTexturePrimitive.field_j = null;
          }
          if (var2 != 2 &&
            var2 != 3) {
            MultiplayerRejectionOverlayState.field_d = null;
          } else {
            if (MultiplayerRejectionOverlayState.field_d == null) {
              MultiplayerRejectionOverlayState.field_d = new LobbyRoom(BrickPatternTextureFilter.field_A);
            }
          }
          if (var2 != 3) {
            EmailLocalPartValidation.field_q = false;
            return;
          }
          EmailLocalPartValidation.field_q = true;
          for (var3Lifetime2 = 0; WeightedCacheEntry.field_w.length > var3Lifetime2; var3Lifetime2++) {
            WeightedCacheEntry.field_w[var3Lifetime2] = ((PacketBuffer) ((Object) var1)).readSignedByte(114);
          }
          LobbyStyleAndMessageResources.field_a = ((PacketBuffer) ((Object) var1)).readUnsignedByte(-11);
          FractalNoiseTextureFilter.field_y = ((PacketBuffer) ((Object) var1)).readUnsignedByte(param0 ^ 75);
          for (var3Lifetime3 = 0; var3Lifetime3 < SharedPanelAndClientSettingsResources.field_a.length; var3Lifetime3++) {
            SharedPanelAndClientSettingsResources.field_a[var3Lifetime3] = ((PacketBuffer) ((Object) var1)).readSignedByte(90);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1_ref = decompiledCaughtException;
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) var1_ref), "tq.D(" + param0 + ')');
        }
    }

    final static void initializeLoginPanel(byte param0) {
        LoginDialogState.field_c = QuickChatCategoryArchive.getLoginWidgetTheme(107);
        AccountServiceResult.field_e = new ModalDialogHost();
        if (param0 != 44) {
          String var2 = (String) null;
          LoginMethodPreference.drawStartupProgressBar((java.awt.Color) null, false, (String) null, (byte) 8, 11);
        }
        DualLinkNodeDeque.showLoginPanel(true, true, 3);
    }

    public static void clearStaticReferences(int param0) {
        field_a = null;
        field_c = null;
        field_d = null;
        if (param0 != 13597) {
          field_d = (String) null;
        }
    }

    final static void drawStartupProgressBar(java.awt.Color param0, boolean param1, String param2, byte param3, int param4) {
        RuntimeException stackIn_21_0 = null;
        StringBuilder stackIn_21_1 = null;
        String stackIn_22_2 = null;
        StringBuilder stackIn_24_1 = null;
        String stackIn_25_2 = null;
        Throwable decompiledCaughtException = null;
        Exception var5 = null;
        RuntimeException var5_ref = null;
        Exception var6 = null;
        int var7 = 0;
        int var8 = 0;
        java.awt.Graphics var9 = null;
        java.awt.Graphics var10 = null;
        try {
          try {
            var9 = DisplayNameSelectionPanel.field_F.getGraphics();
            if (null == StatusMessageDialogSupport.field_t) {
              StatusMessageDialogSupport.field_t = new java.awt.Font("Helvetica", 1, 13);
            }
            if (param1) {
              var9.setColor(java.awt.Color.black);
              var9.fillRect(0, 0, ControlGuideIconResources.field_c, ChatMenuActions.field_a);
            }
            if (param0 == null) {
              param0 = new java.awt.Color(140, 17, 17);
            }
            try {
              if (null == FrameTimer.field_c) {
                FrameTimer.field_c = DisplayNameSelectionPanel.field_F.createImage(304, 34);
              }
              var10 = FrameTimer.field_c.getGraphics();
              var10.setColor(param0);
              var10.drawRect(0, 0, 303, 33);
              var10.fillRect(2, 2, param4 * 3, 30);
              var10.setColor(java.awt.Color.black);
              var10.drawRect(1, 1, 301, 31);
              var10.fillRect(2 + 3 * param4, 2, -(param4 * 3) + 300, 30);
              var10.setFont(StatusMessageDialogSupport.field_t);
              var10.setColor(java.awt.Color.white);
              var10.drawString(param2, (304 - param2.length() * 6) / 2, 22);
              var9.drawImage(FrameTimer.field_c, -152 + ControlGuideIconResources.field_c / 2, -18 + ChatMenuActions.field_a / 2, (java.awt.image.ImageObserver) null);
            } catch (java.lang.Exception decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var6 = (Exception) (Object) decompiledCaughtException;
              var7 = -152 + ControlGuideIconResources.field_c / 2;
              var8 = -18 + ChatMenuActions.field_a / 2;
              var9.setColor(param0);
              var9.drawRect(var7, var8, 303, 33);
              var9.fillRect(var7 + 2, var8 + 2, param4 * 3, 30);
              var9.setColor(java.awt.Color.black);
              var9.drawRect(1 + var7, var8 + 1, 301, 31);
              var9.fillRect(2 + var7 + param4 * 3, 2 + var8, 300 - param4 * 3, 30);
              var9.setFont(StatusMessageDialogSupport.field_t);
              var9.setColor(java.awt.Color.white);
              var9.drawString(param2, var7 + (304 - param2.length() * 6) / 2, 22 + var8);
            }
            if (param3 > -125) {
              field_c = (String) null;
            }
            if (ControlGuideIconResources.field_a != null) {
              var9.setFont(StatusMessageDialogSupport.field_t);
              var9.setColor(java.awt.Color.white);
              var9.drawString(ControlGuideIconResources.field_a, ControlGuideIconResources.field_c / 2 - 6 * ControlGuideIconResources.field_a.length() / 2, -26 + ChatMenuActions.field_a / 2);
            }
          } catch (java.lang.Exception decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var5 = (Exception) (Object) decompiledCaughtException;
            DisplayNameSelectionPanel.field_F.repaint();
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter2) {
          decompiledCaughtException = decompiledCaughtParameter2;
          var5_ref = (RuntimeException) (Object) decompiledCaughtException;
          stackIn_21_0 = var5_ref;
          stackIn_21_1 = new StringBuilder().append("tq.E(");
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
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_21_0), ((StringBuilder) (Object) stackIn_24_1).append(stackIn_25_2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    public final String toString() {
        throw new IllegalStateException();
    }

    LoginMethodPreference(int param0) {
        this.field_b = param0;
    }

    final static void checkAppletUsernameParameter(boolean param0, java.applet.Applet param1) {
        String var2 = null;
        RuntimeException var2_ref = null;
        CharSequence var3 = null;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var2 = param1.getParameter("username");
          if (param0) {
            field_c = (String) null;
          }
          if (var2 != null) {
            var3 = (CharSequence) ((Object) var2);
            if (ContextMenuWidget.encodeBase37AccountName((byte) 123, var3) != 0L) {
              return;
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          stackIn_8_0 = var2_ref;
          stackIn_8_1 = new StringBuilder().append("tq.C(").append(param0).append(',');
          if (param1 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(')').toString());
        }
    }

    static {
        field_c = "Move left:<br>Move right:<br>Move back:<br>Move forward:<br>Jump:<br>Rotate camera left:<br>Rotate camera right:<br>Raise camera up:";
        field_a = "<%0> is not on your friend list.";
        field_d = "Data server full or too many connections from your address. Please try again in a few minutes.";
    }
}
