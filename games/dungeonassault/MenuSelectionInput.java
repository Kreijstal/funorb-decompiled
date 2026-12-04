/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MenuSelectionInput {
    private int field_k;
    static String[] field_a;
    static String field_h;
    private int field_d;
    int field_i;
    int field_b;
    private int field_j;
    private boolean field_f;
    private int field_g;
    static String field_c;
    static String field_e;

    final void handleVerticalNavigation(int param0) {
        this.field_d = 0;
        this.field_k = 0;
        if (this.field_g == 0 &&
          ProgressUpdateRequest.field_t == 98) {
          if (0 >= this.field_b) {
            this.field_b = this.field_i;
          }
          this.field_b = this.field_b - 1;
          this.field_f = false;
        }
        if (this.field_g == 0) {
          this.field_d = ProgressUpdateRequest.field_t;
        }
        if (param0 == this.field_g &&
          99 == ProgressUpdateRequest.field_t) {
          this.field_b = this.field_b + 1;
          if (this.field_b >= this.field_i) {
            this.field_b = 0;
          }
          this.field_f = false;
        }
    }

    final boolean isHomePressed(int param0) {
        if (param0 != -1) {
          this.field_k = -104;
        }
        return this.field_d == 102 ? true : false;
    }

    public static void clearStaticReferences(byte param0) {
        field_h = null;
        if (param0 != -4) {
          return;
        }
        field_e = null;
        field_c = null;
        field_a = null;
    }

    final static void selectLocalizedLoadingText(int param0, int param1) {
        ClientOverlayActionSupport.field_g = ResizableModalDialog.field_cb[param0];
        if (param1 != -5) {
          return;
        }
        PacketBuffer.field_r = SoundCache.field_k[param0];
        DisplayMode.field_c = TriangleMesh.field_R[param0];
    }

    final void handleArrowNavigation(int param0, byte param1) {
        this.field_d = 0;
        this.field_k = 0;
        if (this.field_g == 0 &&
          ProgressUpdateRequest.field_t == 96) {
          if (this.field_b <= 0) {
            this.field_b = this.field_i;
          }
          this.field_f = false;
          this.field_b = this.field_b - 1;
        }
        if (this.field_g == 0) {
          this.field_d = ProgressUpdateRequest.field_t;
        }
        if (this.field_g == 0 &&
          ProgressUpdateRequest.field_t == 97) {
          this.field_b = this.field_b + 1;
          if (this.field_i <= this.field_b) {
            this.field_b = 0;
          }
          this.field_f = false;
        }
        if (param1 != -107) {
          return;
        }
        if (this.field_g == 0 && (98 == ProgressUpdateRequest.field_t ||
          ProgressUpdateRequest.field_t == 99)) {
          if (this.field_b < 0) {
            this.field_b = param0;
          }
          this.field_f = false;
        }
    }

    final boolean isPointerHeld(byte param0) {
        int var2 = -93 / ((param0 - 59) / 62);
        return this.field_g != 0 ? true : false;
    }

    final boolean isRightPressed(byte param0) {
        int var2 = -70 % ((param0 + 30) / 56);
        return this.field_d == 97 ? true : false;
    }

    final boolean isLeftPressed(int param0) {
        if (param0 != 0) {
          this.handleVerticalNavigation(43);
        }
        return this.field_d == 96 ? true : false;
    }

    final void initializeSelection(boolean param0, boolean param1, int param2, int param3) {
        this.field_f = param1 ? true : false;
        this.field_g = 0;
        if (this.field_f) {
          this.field_b = param3;
        } else {
          this.field_b = param2;
        }
        if (param0) {
          this.isRightPressed((byte) 33);
        }
    }

    final boolean isEndPressed(boolean param0) {
        if (param0) {
          MenuSelectionInput.selectLocalizedLoadingText(53, 54);
        }
        return this.field_d == 103 ? true : false;
    }

    final void selectOption(int param0, int param1) {
        if (param1 != 3) {
          field_e = (String) null;
        }
        if (this.field_g == 0) {
          this.field_b = param0;
          this.field_f = false;
        }
    }

    final static void openMenuDialog(boolean param0, int param1, int param2) {
        int stackIn_32_0 = 0;
        int stackIn_35_0 = 0;
        String[] stackIn_42_0 = null;
        int stackIn_42_1 = 0;
        String stackIn_43_2 = null;
        String[] stackIn_47_0 = null;
        int stackIn_47_1 = 0;
        int stackIn_47_2 = 0;
        int stackIn_47_3 = 0;
        String stackIn_50_2 = null;
        boolean stackIn_93_0 = false;
        int stackIn_114_0 = 0;
        int stackIn_115_1 = 0;
        RuntimeException decompiledCaughtException = null;
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        String[] var4_ref_String__ = null;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        String[] var10 = null;
        String var11 = null;
        String var12 = null;
        String[] var4_ref_String__Lifetime1;
        int var5Lifetime1;
        int var5Lifetime2;
        int var5Lifetime3;
        int var6Lifetime1;
        int var8Lifetime1;
        int var3_intLifetime1;
        int var4Lifetime1;
        int var4Lifetime2;
        int var4Lifetime3;
        int var7Lifetime1;
        int var7Lifetime2;
        int var8Lifetime2;
        int var8Lifetime3;
        int var5Lifetime2Lifetime1;
        int var7Lifetime1Lifetime1;
        var9 = DungeonAssault.field_K;
        try {
          ProgressMessageDialog.field_Hb = true;
          AccountNameAvailabilityValidator.field_t = param1;
          if (AccountNameAvailabilityValidator.field_t == 0) {
            var3_int = KeyboardInput.wrapBalancedText(OverlayActionState.field_c, (byte) 96, DungeonRoomPreviewState.field_e, IntrusiveNodeHashTable.field_l, DelegatingCanvas.field_k);
            var4 = var3_int + 3;
            DungeonRaidScreen.field_A = new String[var4];
            ClientOverlayActionSupport.field_c = new int[var4];
            for (var5 = 0; var5 < var4; var5++) {
              ClientOverlayActionSupport.field_c[var5] = -1;
            }
            OverlayActionState.field_g = new int[2];
            for (var5 = 0; var3_int > var5; var5++) {
              DungeonRaidScreen.field_A[var5] = DungeonRoomPreviewState.field_e[var5];
            }
            DungeonRaidScreen.field_A[var4 - 3] = "";
            DungeonRaidScreen.field_A[var4 - 2] = ClientScreenTransitionState.field_a;
            ClientOverlayActionSupport.field_c[var4 - 2] = 0;
            OverlayActionState.field_g[0] = 4;
            DungeonRaidScreen.field_A[-1 + var4] = GameSocketState.field_b;
            ClientOverlayActionSupport.field_c[var4 - 1] = 1;
            OverlayActionState.field_g[1] = 5;
          } else if (AccountNameAvailabilityValidator.field_t == 1) {
            var3_int = KeyboardInput.wrapBalancedText(OverlayActionState.field_c, (byte) -114, DungeonRoomPreviewState.field_e, IntrusiveNodeHashTable.field_l, DelegatingCanvas.field_k);
            var4 = var3_int + 2;
            ClientOverlayActionSupport.field_c = new int[var4];
            DungeonRaidScreen.field_A = new String[var4];
            for (var5 = 0; var4 > var5; var5++) {
              ClientOverlayActionSupport.field_c[var5] = -1;
            }
            OverlayActionState.field_g = new int[1];
            for (var5 = 0; var5 < var3_int; var5++) {
              DungeonRaidScreen.field_A[var5] = DungeonRoomPreviewState.field_e[var5];
            }
            DungeonRaidScreen.field_A[-2 + var4] = "";
            DungeonRaidScreen.field_A[var4 - 1] = GameSocketState.field_b;
            ClientOverlayActionSupport.field_c[var4 - 1] = 0;
            OverlayActionState.field_g[0] = 5;
          } else if (AccountNameAvailabilityValidator.field_t != 2) {
            if (AccountNameAvailabilityValidator.field_t == 3) {
              if (SavedRasterState.field_A.privilegedTasksEnabled) {
                var3_int = KeyboardInput.wrapBalancedText(OverlayActionState.field_c, (byte) 120, DungeonRoomPreviewState.field_e, IntrusiveNodeHashTable.field_l, NanoFrameTimer.field_g);
              } else {
                var3_int = KeyboardInput.wrapBalancedText(OverlayActionState.field_c, (byte) -46, DungeonRoomPreviewState.field_e, IntrusiveNodeHashTable.field_l, InsetIconLabelRenderer.field_a);
              }
              var4 = 2 + var3_int;
              DungeonRaidScreen.field_A = new String[var4];
              ClientOverlayActionSupport.field_c = new int[var4];
              for (var5 = 0; var5 < var4; var5++) {
                ClientOverlayActionSupport.field_c[var5] = -1;
              }
              OverlayActionState.field_g = new int[1];
              for (var5 = 0; var3_int > var5; var5++) {
                DungeonRaidScreen.field_A[var5] = DungeonRoomPreviewState.field_e[var5];
              }
              DungeonRaidScreen.field_A[var4 - 2] = "";
              DungeonRaidScreen.field_A[-1 + var4] = GameSocketState.field_b;
              ClientOverlayActionSupport.field_c[-1 + var4] = 0;
              OverlayActionState.field_g[0] = 5;
            } else if (AccountNameAvailabilityValidator.field_t == 4) {
              var3_int = KeyboardInput.wrapBalancedText(OverlayActionState.field_c, (byte) 101, DungeonRoomPreviewState.field_e, IntrusiveNodeHashTable.field_l, FixedPointCosineLookup.field_b);
              var4 = var3_int + 2;
              ClientOverlayActionSupport.field_c = new int[var4];
              DungeonRaidScreen.field_A = new String[var4];
              for (var5 = 0; var5 < var4; var5++) {
                ClientOverlayActionSupport.field_c[var5] = -1;
              }
              OverlayActionState.field_g = new int[1];
              for (var5 = 0; var5 < var3_int; var5++) {
                DungeonRaidScreen.field_A[var5] = DungeonRoomPreviewState.field_e[var5];
              }
              DungeonRaidScreen.field_A[var4 - 2] = "";
              DungeonRaidScreen.field_A[var4 - 1] = GameSocketState.field_b;
              ClientOverlayActionSupport.field_c[var4 - 1] = 0;
              OverlayActionState.field_g[0] = 5;
            } else {
              if (AccountNameAvailabilityValidator.field_t != 5) {
                throw new IllegalArgumentException();
              }
              var3_int = KeyboardInput.wrapBalancedText(OverlayActionState.field_c, (byte) -68, DungeonRoomPreviewState.field_e, IntrusiveNodeHashTable.field_l, SecondaryNodeDequeIterator.field_g);
              var4 = 3 + var3_int;
              ClientOverlayActionSupport.field_c = new int[var4];
              DungeonRaidScreen.field_A = new String[var4];
              for (var5 = 0; var4 > var5; var5++) {
                ClientOverlayActionSupport.field_c[var5] = -1;
              }
              OverlayActionState.field_g = new int[2];
              for (var5 = 0; var3_int > var5; var5++) {
                DungeonRaidScreen.field_A[var5] = DungeonRoomPreviewState.field_e[var5];
              }
              DungeonRaidScreen.field_A[var4 - 3] = "";
              DungeonRaidScreen.field_A[-2 + var4] = RaiderDetailsTooltip.field_j;
              ClientOverlayActionSupport.field_c[var4 - 2] = 0;
              OverlayActionState.field_g[0] = 3;
              DungeonRaidScreen.field_A[-1 + var4] = GameSocketState.field_b;
              ClientOverlayActionSupport.field_c[-1 + var4] = 1;
              OverlayActionState.field_g[1] = 5;
            }
          } else {
            var3_int = KeyboardInput.wrapBalancedText(OverlayActionState.field_c, (byte) 125, DungeonRoomPreviewState.field_e, IntrusiveNodeHashTable.field_l, StandardContentDialog.substituteIndexedPlaceholders(new String[]{"<br><%0><br>"}, ConnectionStage.field_b, param2 ^ -30497));
            var4 = -1;
            for (var5 = 0; var3_int > var5; var5++) {
              if (!"<%0>".equals(DungeonRoomPreviewState.field_e[var5])) {
                continue;
              }
              var4 = var5;
              break;
            }
            if (var4 == -1) {
              throw new IllegalStateException();
            }
            DungeonFrameDrawing.field_a = new String[var4];
            ArrayBlockSupport.copyObjectRange(DungeonRoomPreviewState.field_e, 0, DungeonFrameDrawing.field_a, 0, var4);
            RoomConstructionOptionWidget.field_Q = new String[-1 + (-var4 + var3_int)];
            ArrayBlockSupport.copyObjectRange(DungeonRoomPreviewState.field_e, var4 + 1, RoomConstructionOptionWidget.field_Q, 0, var3_int - var4 - 1);
            var4 = -1;
            var3_int = KeyboardInput.wrapBalancedText(OverlayActionState.field_c, (byte) 84, DungeonRoomPreviewState.field_e, IntrusiveNodeHashTable.field_l, StandardContentDialog.substituteIndexedPlaceholders(new String[]{"<br><%0><br>"}, ViewportSizingController.field_i, param2 ^ -30497));
            for (var5 = 0; var5 < var3_int; var5++) {
              if (!"<%0>".equals(DungeonRoomPreviewState.field_e[var5])) {
                continue;
              }
              var4 = var5;
              break;
            }
            if (var4 == -1) {
              throw new IllegalStateException();
            }
            RaidActionResult.field_g = new String[var4];
            ArrayBlockSupport.copyObjectRange(DungeonRoomPreviewState.field_e, 0, RaidActionResult.field_g, 0, var4);
            LoginRequestType.field_b = new String[-1 - var4 + var3_int];
            ArrayBlockSupport.copyObjectRange(DungeonRoomPreviewState.field_e, var4 + 1, LoginRequestType.field_b, 0, -1 + var3_int - var4);
            if (DungeonFrameDrawing.field_a.length < RaidActionResult.field_g.length) {
              stackIn_32_0 = RaidActionResult.field_g.length;
            } else {
              stackIn_32_0 = DungeonFrameDrawing.field_a.length;
            }
            var5 = stackIn_32_0;
            if (RoomConstructionOptionWidget.field_Q.length < LoginRequestType.field_b.length) {
              stackIn_35_0 = LoginRequestType.field_b.length;
            } else {
              stackIn_35_0 = RoomConstructionOptionWidget.field_Q.length;
            }
            var6 = stackIn_35_0;
            var7 = var6 + (7 + var5);
            DungeonRaidScreen.field_A = new String[var7];
            ClientOverlayActionSupport.field_c = new int[var7];
            for (var8 = 0; var7 > var8; var8++) {
              ClientOverlayActionSupport.field_c[var8] = -1;
            }
            ClientOverlayActionSupport.field_c[1] = 0;
            DungeonRaidScreen.field_A[0] = HighscorePlayerNameRecord.field_b;
            OverlayActionState.field_g = new int[2];
            DungeonRaidScreen.field_A[1] = IndexedParticleEmitter.field_l;
            DungeonRaidScreen.field_A[5] = "";
            OverlayActionState.field_g[0] = 5;
            DungeonRaidScreen.field_A[2] = ConnectionStage.field_c;
            ClientOverlayActionSupport.field_c[3] = 1;
            DungeonRaidScreen.field_A[3] = FixedPointCosineLookup.field_d;
            OverlayActionState.field_g[1] = 2;
            DungeonRaidScreen.field_A[4] = BoundedRandomAccessFile.field_e;
            for (var8Lifetime2 = 0; var8Lifetime2 < var5; var8Lifetime2++) {
              stackIn_42_0 = DungeonRaidScreen.field_A;
              stackIn_42_1 = var8Lifetime2 + 6;
              if (RaidActionResult.field_g.length + (var8Lifetime2 - var5) >= 0) {
                stackIn_43_2 = RaidActionResult.field_g[RaidActionResult.field_g.length + var8Lifetime2 - var5];
              } else {
                stackIn_43_2 = "";
              }
              stackIn_42_0[stackIn_42_1] = stackIn_43_2;
            }
            DungeonRaidScreen.field_A[6 + var5] = null;
            ClientOverlayActionSupport.field_c[6 + var5] = -2;
            for (var8Lifetime3 = 0; var6 > var8Lifetime3; var8Lifetime3++) {
              stackIn_47_0 = DungeonRaidScreen.field_A;
              stackIn_47_1 = 7 - (-var5 - var8Lifetime3);
              stackIn_47_2 = LoginRequestType.field_b.length;
              stackIn_47_3 = var8Lifetime3;
              if (stackIn_47_2 <= stackIn_47_3) {
                stackIn_50_2 = "";
              } else {
                stackIn_50_2 = LoginRequestType.field_b[var8Lifetime3];
              }
              stackIn_47_0[stackIn_47_1] = stackIn_50_2;
            }
            GameAppletShell.field_d = DungeonAssetInitialization.correctedCurrentTimeMillis(-2456);
          }
          DungeonLocalizationResources.field_g.field_i = OverlayActionState.field_g.length;
          var3_intLifetime1 = 0;
          var4Lifetime1 = 0;
          if (param2 != -1) {
            field_e = (String) null;
          }
          while (var4Lifetime1 < DungeonRaidScreen.field_A.length) {
            stackIn_93_0 = !(ClientOverlayActionSupport.field_c[var4Lifetime1] < 0);
            var5Lifetime1 = KeyboardInput.measureMenuTextWidth(stackIn_93_0, DungeonRaidScreen.field_A[var4Lifetime1], param2 ^ 30632);
            if (var5Lifetime1 > var3_intLifetime1) {
              var3_intLifetime1 = var5Lifetime1;
            }
            var4Lifetime1++;
          }
          if (AccountNameAvailabilityValidator.field_t == 2) {
            var10 = DungeonFrameDrawing.field_a;
            var4_ref_String__ = var10;
            for (var5Lifetime2 = 0; var10.length > var5Lifetime2; var5Lifetime2++) {
              var11 = var10[var5Lifetime2];
              var7Lifetime1 = KeyboardInput.measureMenuTextWidth(false, var11, param2 - 30632);
              if (var7Lifetime1 > var3_intLifetime1) {
                var3_intLifetime1 = var7Lifetime1;
              }
            }
            var4_ref_String__Lifetime1 = RoomConstructionOptionWidget.field_Q;
            for (var5Lifetime2Lifetime1 = 0; var5Lifetime2Lifetime1 < var4_ref_String__Lifetime1.length; var5Lifetime2Lifetime1++) {
              var12 = var4_ref_String__Lifetime1[var5Lifetime2Lifetime1];
              var7Lifetime1Lifetime1 = KeyboardInput.measureMenuTextWidth(false, var12, -30633);
              if (var3_intLifetime1 < var7Lifetime1Lifetime1) {
                var3_intLifetime1 = var7Lifetime1Lifetime1;
              }
            }
          }
          DungeonLocalizationResources.field_e = PasswordValidator.field_r - (-var3_intLifetime1 + (var3_intLifetime1 >> 1));
          DialControlRenderer.field_d = (TextHotspotBounds.field_j + RaiderDefinition.field_q << 1) * DungeonLocalizationResources.field_g.field_i;
          GlowingOrbAnimation.field_b = -(var3_intLifetime1 >> 1) + PasswordValidator.field_r;
          for (var4Lifetime2 = 0; DungeonRaidScreen.field_A.length > var4Lifetime2; var4Lifetime2++) {
            stackIn_114_0 = DialControlRenderer.field_d;
            if (ClientOverlayActionSupport.field_c[var4Lifetime2] < 0) {
              stackIn_115_1 = MasteryOrbTheme.field_a;
            } else {
              stackIn_115_1 = HighscorePlayerNameRecord.field_g;
            }
            DialControlRenderer.field_d = stackIn_114_0 + stackIn_115_1;
          }
          ClientSocialListSupport.field_c = -(DialControlRenderer.field_d >> 1) + ArchiveLoadStep.field_p;
          LabeledWidgetContainer.field_L = new int[DungeonRaidScreen.field_A.length][];
          var4Lifetime3 = 0;
          var5Lifetime3 = ClientSocialListSupport.field_c;
          while (DungeonRaidScreen.field_A.length > var4Lifetime3) {
            var6Lifetime1 = ClientOverlayActionSupport.field_c[var4Lifetime3];
            if (0 <= var6Lifetime1) {
              var7Lifetime2 = KeyboardInput.measureMenuTextWidth(true, DungeonRaidScreen.field_A[var4Lifetime3], param2 ^ 30632);
              var8Lifetime1 = -(var7Lifetime2 >> 1) + PasswordValidator.field_r;
              var5Lifetime3 = var5Lifetime3 + TextHotspotBounds.field_j;
              LabeledWidgetContainer.field_L[var4Lifetime3] = new int[4];
              LabeledWidgetContainer.field_L[var4Lifetime3][0] = -InsetIconLabelRenderer.field_t + var8Lifetime1;
              LabeledWidgetContainer.field_L[var4Lifetime3][1] = var5Lifetime3;
              LabeledWidgetContainer.field_L[var4Lifetime3][2] = var7Lifetime2 + (InsetIconLabelRenderer.field_t << 1);
              var5Lifetime3 = var5Lifetime3 + (HighscorePlayerNameRecord.field_g + ((RaiderDefinition.field_q << 1) + TextHotspotBounds.field_j));
              LabeledWidgetContainer.field_L[var4Lifetime3][3] = (RaiderDefinition.field_q << 1) + HighscorePlayerNameRecord.field_g;
            } else {
              var5Lifetime3 = var5Lifetime3 + MasteryOrbTheme.field_a;
            }
            var4Lifetime3++;
          }
          if (AccountNameAvailabilityValidator.field_t == 2) {
            DungeonLocalizationResources.field_g.initializeSelection(false, param0, -1, -1);
          } else {
            DungeonLocalizationResources.field_g.initializeSelection(false, param0, 0, EmailValidationError.findMenuActionAt(-776726687, RaiderSelectionWidget.field_S, SpriteAnimation.field_h));
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) var3), "ae.D(" + param0 + ',' + param1 + ',' + param2 + ')');
        }
    }

    final void captureCurrentKey(int param0) {
        this.field_d = 0;
        if (param0 < 88) {
          this.field_g = -80;
        }
        this.field_k = 0;
        if (this.field_g == 0) {
          this.field_d = ProgressUpdateRequest.field_t;
        }
    }

    final void updatePointerSelection(int param0, int param1, int param2) {
        if (param2 >= this.field_i) {
          throw new IllegalArgumentException();
        }
        if (param0 != -7734) {
          this.field_f = true;
        }
        if (this.field_i <= param1) {
          throw new IllegalArgumentException();
        }
        this.field_d = 0;
        this.field_k = 0;
        if (0 != ClientTooltipState.field_d) {
          this.field_g = ClientTooltipState.field_d;
          this.field_f = true;
          this.field_b = param1;
          this.field_k = ClientTooltipState.field_d;
          this.field_j = PlainTextTooltip.field_e;
        }
        if (this.field_g != 0 &&
          ChatMessage.field_g != 0) {
          if (this.field_j <= 0) {
            this.field_j = FullscreenNoticeType.field_c;
          }
          this.field_j = this.field_j - 1;
        }
        if (ClientTooltipState.field_d == 0 &&
          ChatMessage.field_g == 0) {
          this.field_g = 0;
        }
        if (this.field_g == 0 &&
          (this.field_f ||
          RoomConstructionOptionWidget.field_U)) {
          if (param2 >= 0) {
            if (this.field_b == param2) {
            }
            this.field_f = true;
            this.field_b = param2;
          } else {
            if (this.field_f) {
              this.field_b = -1;
            }
          }
        }

    }

    final boolean isActivationRequested(int param0) {
        int var2;
        boolean stackIn_6_0 = false;
        var2 = -24 / ((param0 + 29) / 40);
        stackIn_6_0 = (this.field_k != 0) || (this.field_d == 84) || (83 == this.field_d);
        return stackIn_6_0;
    }

    MenuSelectionInput(int param0) {
        this.field_b = 0;
        this.field_f = false;
        this.field_i = param0;
    }

    static {
        field_h = "By clicking Create, you agree to the <%0><hotspot=0>Terms of Use</hotspot><%1> and <%0><hotspot=1>Privacy Policy</hotspot><%1>.";
        field_c = "Dwarf Renegade";
        field_e = "HEAL";
    }
}
