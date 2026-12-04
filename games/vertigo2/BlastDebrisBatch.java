/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class BlastDebrisBatch {
    static String field_a;
    static int[] field_e;
    int field_b;
    byte field_h;
    int field_c;
    int field_j;
    static String field_d;
    static String field_i;
    byte field_g;
    int[][] field_f;

    final static void openStartupLogin(int param0) {
        if (!LobbyRosterAndAchievementLabels.field_c) {
          throw new IllegalStateException();
        }
        LabeledWidgetContainer.field_O = true;
        int var1 = 47 / ((3 - param0) / 46);
        BufferedSocket.showLoginPanelForSession((byte) 52, false);
        PendingConnectionRequest.field_w = 0;
    }

    final static void refreshSocialListPanels(int param0, boolean param1, int param2) {
        PlayerContextMenu var4 = null;
        String var5_ref_String = null;
        int var5 = 0;
        int var6 = 0;
        SocialListPlayerRow var3 = ContactListInput.updateFriendListRows(false, param1, param2);
        PlayerContextMenu var4Lifetime1;
        if (var3 != null) {
          ContactNamePrompt.field_Lb.addPlayerRoomActions(0, false);
          var4 = ContactNamePrompt.field_Lb;
          var5_ref_String = CampaignProgressUpdate.field_o;
          var4.field_n.addTextMenuAction(var5_ref_String, 5, param0 ^ 24285);
          var4Lifetime1 = ContactNamePrompt.field_Lb;
          var5 = ModalDialogHost.field_N;
          var6 = MultiplayerLobbyState.field_e;
          var4Lifetime1.field_n.layoutPopupAtAnchor(0, var6, -1220, var5, 0);
        }
        if (param0 != 24285) {
          field_i = (String) null;
        }
        BirthDateChatEnableForm.updateIgnoreListRows(param1, -127, param2);
    }

    final void addDebrisModel(int param0, int param1, int param2, int param3, int param4) {
        if (this.field_g < this.field_f.length) {
          this.field_f[this.field_g][0] = param3;
          this.field_f[this.field_g][1] = param0;
          this.field_f[this.field_g][2] = param1;
          this.field_f[this.field_g][3] = param2;
          this.field_g = (byte)(this.field_g + 1);
        }
        if (param4 != -30439) {
          field_i = (String) null;
        }
    }

    final static void layoutLobbyPanels(int param0, boolean param1) {
        int var6 = 0;
        UiPanel dupTemp$0 = null;
        int var11 = 0;
        int stackIn_4_0 = 0;
        UiPanel stackIn_6_0 = null;
        int stackIn_6_1 = 0;
        int stackIn_7_2 = 0;
        int stackIn_48_0 = 0;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        UiPanel var7 = null;
        int var7_int = 0;
        int var8 = 0;
        UiPanel var8_ref_cr = null;
        IconLabelWidget var9 = null;
        int var9_int = 0;
        int var10 = 0;
        IconLabelWidget var10_ref_nk = null;
        int var12 = 0;
        int var13 = 0;
        UiPanel var14 = null;
        var13 = Vertigo2.field_L ? 1 : 0;
        try {
          PasswordFieldStyle.field_D = SoftwareRasterizer.field_j;
          DraggableWidgetContainer.field_G = SoftwareRasterizer.field_e;
          if (param1) {
            stackIn_4_0 = NumericDateInputWidget.field_P;
          } else {
            stackIn_4_0 = NineSliceFrame.field_b;
          }
          SpriteSheetLoader.layoutSlidingLobbyPanels(stackIn_4_0, -127);
          IterableNodeHashTable.field_e.layoutLobbyTabsAndLists(0, 14017, AccountNameAvailabilityValidator.field_o.field_Fb, 0, -2 + (-40 + AccountNameAvailabilityValidator.field_o.field_db));
          CrossPatternTextureFilter.field_D.setBoundsAndResetScroll(param0 ^ 108, DebouncedFieldValidator.field_g.field_Fb, Archive.field_f, 0, 0);
          stackIn_6_0 = StartupLogoLightingResources.field_a;
          stackIn_6_1 = param0 + 83;
          if (MidiPcmStream.field_S) {
            stackIn_7_2 = 40 + GrowableIntArray.field_k + 4;
          } else {
            stackIn_7_2 = 0;
          }
          ((UiPanel) (Object) stackIn_6_0).setBoundsAndResetScroll(stackIn_6_1, -stackIn_7_2 + DebouncedFieldValidator.field_g.field_Fb, 18, 2 + Archive.field_f, 0);
          ClampTextureFilter.field_z.setBoundsAndResetScroll(param0 + 95, GrowableIntArray.field_k + 42, 18, 2 + Archive.field_f, -40 + (-GrowableIntArray.field_k + (DebouncedFieldValidator.field_g.field_Fb - 2)));
          RoomPlayerListAndSpriteSupport.field_d.setScrollPaneBounds(2 + Archive.field_f + 20, 2, GrowableIntArray.field_k, -22 + (DebouncedFieldValidator.field_g.field_db - Archive.field_f), 0, DebouncedFieldValidator.field_g.field_Fb, 3124);
          DisplayNameSelectionPanel.field_G.setBoundsAndResetScroll(76, AccountNameAvailabilityValidator.field_o.field_Fb, 40, -40 + AccountNameAvailabilityValidator.field_o.field_db, param0);
          QuickChatCategoryDefinition.field_x.setBoundsAndResetScroll(76, LobbyTabLayout.field_c.field_Fb, 30, 0, 0);
          PixelCacheSlot.field_s.setBoundsAndResetScroll(108, LobbyTabLayout.field_c.field_Fb, -2 + (LobbyTabLayout.field_c.field_db - 70), 30, 0);
          var2_int = 3 + BrickPatternTextureFilter.field_A;
          if (PlayerNameAndMenuSupport.field_a.length < 2) {
            var2_int--;
          }
          if (param1) {
            var2_int--;
          }
          var3 = (-10 + (-5 + (-5 + (PixelCacheSlot.field_s.field_db + 2) + (var2_int + 1) / 2))) / (var2_int + 1) - 2;
          if (var3 > 30) {
            var3 = 30;
          }
          var4 = PixelCacheSlot.field_s.field_db - 5 - 5 - (2 + var3) * var2_int;
          if (40 < var4) {
            var4 = 40;
          }
          SpriteOffsetsAndLobbyNotice.field_b.setBoundsAndResetScroll(84, -5 + (-5 + PixelCacheSlot.field_s.field_Fb), var4, 5, 5);
          var5 = 7 + var4;
          for (var6 = 0; 4 + BrickPatternTextureFilter.field_A > var6; var6++) {
            if ((1 != var6 ||
              !(PlayerNameAndMenuSupport.field_a.length < 2)) && (var6 != 3 ||
              !(ResizableModalDialog.field_O <= 1))) {
              if (!param1 &&
                var6 == 3) {
                dupTemp$0 = IterableNodeHashTable.field_h[var6];
                var14 = dupTemp$0;
                var7 = dupTemp$0;
                IterableNodeHashTable.field_h[var6].field_db = 0;
                var14.field_Fb = 0;
                for (var8 = 0; LabeledWidgetContainer.field_S[var6].length > var8; var8++) {
                  if (LabeledWidgetContainer.field_S[var6][var8] != null) {
                    var9 = LabeledWidgetContainer.field_S[var6][var8];
                    LabeledWidgetContainer.field_S[var6][var8].field_db = 0;
                    var9.field_Fb = 0;
                  }
                }
              } else if (param1 &&
                0 == var6) {
                var7 = IterableNodeHashTable.field_h[var6];
                IterableNodeHashTable.field_h[var6].field_db = 0;
                var7.field_Fb = 0;
                for (var8 = 0; var8 < LabeledWidgetContainer.field_S[var6].length; var8++) {
                  if (LabeledWidgetContainer.field_S[var6][var8] != null) {
                    var9 = LabeledWidgetContainer.field_S[var6][var8];
                    LabeledWidgetContainer.field_S[var6][var8].field_db = 0;
                    var9.field_Fb = 0;
                  }
                }
              } else {
                if (param1) {
                  if (var6 >= 4) {
                    if (null != MouseClickAndLobbyFrameState.field_d) {
                      stackIn_48_0 = (MouseClickAndLobbyFrameState.field_d[-4 + var6]) ? 1 : 0;
                    } else {
                      stackIn_48_0 = 0;
                    }
                  } else {
                    stackIn_48_0 = 0;
                  }
                } else {
                  stackIn_48_0 = 0;
                }
                var7_int = stackIn_48_0;
                if (var7_int != 0) {
                  var8_ref_cr = IterableNodeHashTable.field_h[var6];
                  IterableNodeHashTable.field_h[var6].field_db = 0;
                  var8_ref_cr.field_Fb = 0;
                  for (var9_int = 0; var9_int < LabeledWidgetContainer.field_S[var6].length; var9_int++) {
                    if (null != LabeledWidgetContainer.field_S[var6][var9_int]) {
                      var10_ref_nk = LabeledWidgetContainer.field_S[var6][var9_int];
                      LabeledWidgetContainer.field_S[var6][var9_int].field_db = 0;
                      var10_ref_nk.field_Fb = 0;
                    }
                  }
                } else {
                  IterableNodeHashTable.field_h[var6].setBoundsAndResetScroll(param0 ^ 123, 103, var3, var5, 5);
                  var8 = 110;
                  if (param1) {
                    LabeledWidgetContainer.field_S[var6][0].setIconLabelRowBounds(var5, 38, Archive.field_j, var3, 2, param0 + 1, var8);
                    var8 += 40;
                  } else {
                    if (LabeledWidgetContainer.field_S[var6][0] != null) {
                      var9 = LabeledWidgetContainer.field_S[var6][0];
                      LabeledWidgetContainer.field_S[var6][0].field_db = 0;
                      var9.field_Fb = 0;
                    }
                  }
                  var9_int = LobbyTabLayout.field_c.field_Fb - 5 - (var8 - 2);
                  var10 = -1 + LabeledWidgetContainer.field_S[var6].length;
                  for (var11 = 0; var10 > var11; var11++) {
                    var12 = var11 * var9_int / var10;
                    LabeledWidgetContainer.field_S[var6][1 + var11].setIconLabelRowBounds(var5, -var12 + ((var11 + 1) * var9_int / var10 - 2), Archive.field_j, var3, 2, param0 ^ 1, var12 + var8);
                  }
                  var5 = var5 + (2 + var3);
                }
              }
            }
          }
          PasswordValidator.field_m.setBoundsAndResetScroll(param0 ^ 81, 360, -20 + (-124 + SoftwareRasterizer.field_j), 10, SoftwareRasterizer.field_e - 360 >> 1);
          ProceduralTextureGraph.field_x.setBoundsAndResetScroll(77, PasswordValidator.field_m.field_Fb, 24, 0, 0);
          ValidationStatusIcon.field_P.setBoundsAndResetScroll(116, PasswordValidator.field_m.field_Fb, -24 + PasswordValidator.field_m.field_db, 24, 0);
          ValidationStatusIcon.field_P.field_Bb = HighscoreSummaryRow.createGradientNineSliceFrame(ValidationStatusIcon.field_P.field_db, 3, 0, 1, 11579568, 8421504);
          BufferedRandomAccessFile.field_j.setBoundsAndResetScroll(99, ValidationStatusIcon.field_P.field_Fb - 10, -2 + (ValidationStatusIcon.field_P.field_db - 34), 5, 5);
          Vertigo2.field_M.setBoundsAndResetScroll(74, 80, 24, -5 + (ValidationStatusIcon.field_P.field_db - 24), (-80 + ValidationStatusIcon.field_P.field_Fb) / 2);
          PauseMenuResources.layoutPauseMenuPanels((byte) -52);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) var2), "ho.C(" + param0 + ',' + param1 + ')');
        }
    }

    final void clearDebrisModels(int param0) {
        int var2 = 0;
        int var3 = Vertigo2.field_L ? 1 : 0;
        for (var2 = 0; var2 < this.field_f.length; var2++) {
          this.field_f[var2][0] = -1;
        }
        this.field_g = (byte) 0;
        if (param0 != -28233) {
          this.field_f = (int[][]) null;
        }
    }

    BlastDebrisBatch() {
        int var1 = 0;
        this.field_f = new int[9][4];
        this.field_h = (byte) -1;
        for (var1 = 0; var1 < this.field_f.length; var1++) {
          this.field_f[var1][0] = -1;
        }
        this.field_g = (byte) 0;
    }

    public static void clearBlastDebrisBatchGlobals(int param0) {
        field_i = null;
        field_a = null;
        if (param0 != 11579568) {
          BlastDebrisBatch.openStartupLogin(68);
        }
        field_e = null;
        field_d = null;
    }

    static {
        field_e = new int[]{2};
        field_a = "Cancel rematch";
        field_d = "Enter the name you'd prefer. This is the name displayed to other players.";
        field_i = "Location";
    }
}
