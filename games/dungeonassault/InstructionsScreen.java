/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class InstructionsScreen extends DungeonAssaultScreen {
    static String field_t;
    static DungeonTooltip[] field_r;
    private TexturedTitleSprite[] field_w;
    private RgbSprite field_v;
    private DungeonModalDialog field_z;
    private TexturedTitleSprite field_A;
    private RgbSprite field_C;
    static ResourceArchive field_u;
    private FlickeringFlameEffect field_s;
    private int field_B;
    private int field_y;
    static String field_x;
    private FlickeringFlameEffect field_D;

    private final int getInstructionOptionRight(int param0, byte param1) {
        int var3 = 120;
        if (param1 != -93) {
          return -30;
        }
        int var4 = ProgressMessageDialog.field_Fb[param0];
        if (var4 == 27) {
          var3 = MusicPatchEnvelope.field_j.field_y;
        }
        return var3 + this.getInstructionOptionLeft((byte) -4, param0);
    }

    final static java.awt.Canvas getActiveCanvas(boolean param0) {
        if (param0) {
          String var2 = (String) null;
          InstructionsScreen.loadGuardianRoomSound(105, -61, (String) null, 118);
        }
        return RegistrationAgreementPane.field_R == null ? AwtRasterBuffer.field_h : (java.awt.Canvas) ((Object) RegistrationAgreementPane.field_R);
    }

    private final int getInstructionOptionTop(boolean param0, int param1) {
        int var3;
        if (param0) {
          return -14;
        }
        var3 = ProgressMessageDialog.field_Fb[param1];
        if (25 != var3 &&
          var3 != 24 &&
          var3 != 26) {
          if (var3 != 27) {
            return 439;
          }
          return 340;
        }
        return 260;
    }

    private final int findInstructionsMenuItemAt(int param0, byte param1, int param2) {
        int var4 = 0;
        int var5;
        int var6;
        var6 = DungeonAssault.field_K;
        for (var4 = 0; var4 < ProgressMessageDialog.field_Fb.length; var4++) {
          var5 = this.getInstructionOptionTop(false, var4);
          if (MouseWheelInput.isInstructionOptionEnabled(var4, (byte) -124) &&
            param2 >= this.getInstructionOptionLeft((byte) -4, var4) &&
            param2 < this.getInstructionOptionRight(var4, (byte) -93) &&
            param0 >= var5 &&
            param0 < this.getInstructionOptionHeight(param1 - 86, var4) + var5) {
            return var4;
          }
        }
        if (param1 != 116) {
          this.handleScreenKeyPress();
        }
        return -1;
    }

    private final void drawInstructionOptionLabel(boolean param0, int param1, int param2) {
        int[] stackIn_3_0 = null;
        int var4;
        String var5;
        int var6;
        int var7;
        int var8;
        int var9;
        int var10;
        int[] var11;
        int var12;
        int[] var13;
        int[] var14;
        var4 = ProgressMessageDialog.field_Fb[param1];
        var5 = this.getMenuActionLabel(-13, var4);
        var6 = IntrusiveNode.field_c.stringWidth(var5);
        var7 = this.getInstructionOptionLeft((byte) -4, param1);
        var8 = this.getInstructionOptionRight(param1, (byte) -93);
        var9 = this.getInstructionOptionTop(false, param1);
        var10 = var8 - (-var7 + var6) >> 1;
        if (!param0) {
          stackIn_3_0 = RegistrationAgreementPane.field_M;
        } else {
          stackIn_3_0 = RotatedInterfaceArtwork.field_b;
        }
        var14 = stackIn_3_0;
        var13 = var14;
        var11 = var13;
        if (null == this.field_w[param1] ||
          var5 != this.field_w[param1].field_f ||
          this.field_w[param1].field_h != var11) {
          this.field_w[param1] = new TexturedTitleSprite(IntrusiveNode.field_c, var5, var14);
        }
        MusicPatchEnvelope.field_j.draw(640 - MusicPatchEnvelope.field_j.field_y >> 1, var9 - 4);
        this.field_w[param1].drawAt(var9, 32, var10);
        if (param0) {
          if (param1 != this.field_y) {
            this.cacheHighlightedInstructionLabel(param1, -118);
          }
          this.field_v.drawAdditive(var10, var9, 64);
          var12 = (int)((1.0 + ProceduralTextureGenerator.sampleOctaveNoise1D(RaidActionResult.field_a)) * 128.0);
          if (0 > var12) {
            var12 = 0;
          }
          if (256 < var12) {
            var12 = 256;
          }
          this.field_C.drawAdditive(var10, var9, var12);
        }
        if (param2 != 0) {
          this.renderScreen(true);
        }
    }

    final void updateScreen(boolean param0) {
        int var3;
        var3 = DungeonAssault.field_K;
        super.updateScreen(param0);
        if (!AccountNameAvailabilityValidator.field_s ||
          !param0) {
          while (ProxySocketConnector.pollKeyboardEvent((byte) 47)) {
            if (ProgressUpdateRequest.field_t == 13) {
              DungeonImageButton.switchDungeonScreen(LoginCredentials.field_f, 0, LoginCredentials.field_f, false);
              continue;
            }
            this.handleScreenKeyPress();
            if (ProgressMessageDialog.field_Jb.field_b == -1) {
              continue;
            }
            this.activateInstructionOption(false, 240, ProgressMessageDialog.field_Jb.field_b);
          }
          ProgressMessageDialog.field_Jb.updatePointerSelection(-7734, this.findInstructionsMenuItemAt(AchievementIconEntry.field_k, (byte) 116, SoundCache.field_c), this.findInstructionsMenuItemAt(SpriteAnimation.field_h, (byte) 116, RaiderSelectionWidget.field_S));
          if (-1 != ProgressMessageDialog.field_Jb.field_b) {
            this.activateInstructionOption(true, 240, ProgressMessageDialog.field_Jb.field_b);
          }
        }
    }

    final void releaseScreenResources() {
        super.releaseScreenResources();
    }

    final void initializeScreen(boolean param0) {
        super.initializeScreen(param0);
        int var2 = ProgressMessageDialog.field_Jb.field_i <= 0 ? -1 : 1;
        if (ProgressMessageDialog.field_Jb.field_b != -1) {
          var2 = ProgressMessageDialog.field_Jb.field_b;
        }
        ProgressMessageDialog.field_Jb.initializeSelection(false, param0, var2, this.findInstructionsMenuItemAt(SpriteAnimation.field_h, (byte) 116, RaiderSelectionWidget.field_S));
        this.field_D = new FlickeringFlameEffect(58, 394, 80, 160, 255, 197376, 240);
        this.field_s = new FlickeringFlameEffect(580, 394, 80, 160, 255, 197376, 240);
        this.field_w = new TexturedTitleSprite[ProgressMessageDialog.field_Jb.field_i];
        this.field_z = new DungeonModalDialog();
        NormalMappedRenderTargetStack.pushNormalMappedRenderTarget(this.field_e);
        GlowingOrbAnimation.drawDecoratedInterfaceFrame(false, -128);
        ByteArrayPoolSupport.field_e = false;
        AwtRasterBuffer.drawHorizontalFrameTrim(0, 640, 0, (byte) 44);
        AwtRasterBuffer.drawHorizontalFrameTrim(0, 640, 40, (byte) 44);
        ArchiveRequest.drawVerticalFrameStrip(432, true, 33, 125, 48);
        ArchiveRequest.drawVerticalFrameStrip(432, true, 599, 117, 48);
        ArchiveRequest.drawVerticalFrameStrip(32, true, 164, -110, 8);
        ArchiveRequest.drawVerticalFrameStrip(32, true, 468, -2, 8);
        ByteStorage.drawHorizontalFrameStrip(41, (byte) -98, 558, 416, true);
        QuickChatParameterType.field_e.draw(41, 48);
        QuickChatParameterType.field_e.drawFlippedHorizontal(-QuickChatParameterType.field_e.field_d + 599, 48);
        QuickChatParameterType.field_e.drawFlippedBothAxes(164 - QuickChatParameterType.field_e.field_d, -QuickChatParameterType.field_e.field_b + 40);
        QuickChatParameterType.field_e.drawFlippedVertical(172, 40 - QuickChatParameterType.field_e.field_b);
        QuickChatParameterType.field_e.drawFlippedBothAxes(468 - QuickChatParameterType.field_e.field_d, 40 - QuickChatParameterType.field_e.field_b);
        QuickChatParameterType.field_e.drawFlippedVertical(476, -QuickChatParameterType.field_e.field_b + 40);
        NormalMappedRenderTargetStack.restoreRenderTarget();
    }

    private final int getInstructionOptionHeight(int param0, int param1) {
        if (param0 != 30) {
          return -57;
        }
        return 30;
    }

    final void renderScreen(boolean param0) {
        boolean stackIn_9_1 = false;
        int stackIn_22_1 = 0;
        int stackIn_22_2 = 0;
        Object stackIn_23_0;
        boolean stackIn_23_3;
        boolean stackIn_33_1 = false;
        int var2;
        Object var3;
        Object var4;
        int var5;
        int var6;
        int var7;
        int var8;
        int var9;
        int var10;
        int var2Lifetime1;
        int var2Lifetime2;
        var10 = DungeonAssault.field_K;
        super.renderScreen(param0);
        this.field_e.drawOpaque(0, 0);
        MenuFrameState.field_a.draw(320 - MenuFrameState.field_a.field_E / 2, 48);
        for (var2 = 0; var2 < -1 + ProgressMessageDialog.field_Jb.field_i; var2++) {
          if (MouseWheelInput.isInstructionOptionEnabled(var2, (byte) -124)) {
            stackIn_9_1 = (var2 == ProgressMessageDialog.field_Jb.field_b) && (!ByteArrayPoolSupport.field_e);
            this.drawInstructionOptionFrame(stackIn_9_1, -33, var2);
          }
        }
        ReflectionCheckRequest.field_m.draw(24, 383);
        ReflectionCheckRequest.field_m.drawFlippedHorizontal(560, 383);
        if (!ByteArrayPoolSupport.field_e) {
          InstructionsScreen.applyScreenLighting();
        }
        for (var2Lifetime1 = 0; var2Lifetime1 < -1 + ProgressMessageDialog.field_Jb.field_i; var2Lifetime1++) {
          if (MouseWheelInput.isInstructionOptionEnabled(var2Lifetime1, (byte) -124)) {
            stackIn_22_1 = 1;
            stackIn_22_2 = var2Lifetime1;
            if (ProgressMessageDialog.field_Jb.field_b == var2Lifetime1 &&
              !ByteArrayPoolSupport.field_e) {
              stackIn_23_0 = this;
              stackIn_23_3 = true;
            } else {
              stackIn_23_0 = this;
              stackIn_23_3 = false;
            }
            this.drawInstructionMenuOption(stackIn_22_1, stackIn_22_2, stackIn_23_3);
          }
        }
        SkinnedButtonRenderer.field_w.drawCentered(320, 25, 1699);
        if (this.field_A == null ||
          this.field_A.field_f != ButtonGroupLink.field_j[RaidActionResult.field_e]) {
          this.field_A = new TexturedTitleSprite(IntrusiveNode.field_c, ButtonGroupLink.field_j[RaidActionResult.field_e], MasteryOrbTheme.field_c);
        }
        this.field_A.drawAt(90, 32, 87);
        this.drawWrappedInstructionText(87, 3740, 200, DungeonTooltip.field_a[RaidActionResult.field_e], 446, 125);
        ArchiveLoadQueue.drawRightAlignedTexturedTitle(552, DropTargetWidgetContainer.formatMembershipSlideNumber(RaidActionResult.field_e, 77), IntrusiveNode.field_c, 366, MasteryOrbTheme.field_c, 31139);
        if (ByteArrayPoolSupport.field_e) {
          this.field_z.renderDialogBackgroundBuffer((byte) -64);
          var2Lifetime2 = ProgressMessageDialog.field_Jb.field_i - 1;
          InstructionsScreen.applyScreenLighting();
          this.field_z.drawDialog(106);
          stackIn_33_1 = (ProgressMessageDialog.field_Jb.field_b == var2Lifetime2);
          this.drawInstructionOptionLabel(stackIn_33_1, var2Lifetime2, 0);
          var3 = null;
          var4 = null;
          if (this.field_B == 2) {
            var4 = ValidationStatusWidget.toSentenceCase((byte) -65, this.getMenuActionLabel(-13, 26));
            var3 = GouraudTriangleDrawing.field_a;
          } else {
            if (1 != this.field_B) {
              if (this.field_B == 0) {
                var4 = ValidationStatusWidget.toSentenceCase((byte) -76, this.getMenuActionLabel(-13, 24));
                var3 = BoundedRandomSupport.field_b;
              }
            } else {
              var4 = ValidationStatusWidget.toSentenceCase((byte) -99, this.getMenuActionLabel(-13, 25));
              var3 = StateStyledWidget.field_D;
            }
          }
          var5 = IntrusiveNode.field_c.field_E + IntrusiveNode.field_c.field_H;
          if (this.field_B != 0) {
            var9 = 204;
            var7 = 169;
            var8 = 306;
            var6 = 167;
          } else {
            var7 = 119;
            var9 = 254;
            var6 = 77;
            var8 = 486;
          }
          WidgetStyle.drawStyledHeading(0, (String) (var4), RegistrationAgreementPane.field_M, 30 + var6, IntrusiveNode.field_c, var5 + var7);
          var7 = var7 + (5 + var5);
          ChatMessage.field_b.drawParagraph((String) (var3), 30 + var6, var7, var8 - 60, -30 + var9, 16777215, -1, 0, 0, ChatMessage.field_b.field_H + ChatMessage.field_b.field_E);
        }
        InsetIconLabelRenderer.drawHoveredTooltipOverlay((byte) 36);
        this.field_D.advanceTorchFlame();
        this.field_s.advanceTorchFlame();
    }

    private final void drawInstructionOptionFrame(boolean param0, int param1, int param2) {
        int stackIn_8_0 = 0;
        int var4;
        int var5;
        int var6;
        int var7;
        int var8;
        int var9;
        int var10;
        var4 = this.getInstructionOptionLeft((byte) -4, param2);
        var5 = this.getInstructionOptionRight(param2, (byte) -93);
        var6 = this.getInstructionOptionTop(false, param2);
        var7 = this.getInstructionOptionHeight(30, param2);
        SoftwareRasterizer.drawRectangleOutline(-4 + var4, -6 + var6, 8 + (var5 - var4), 8 + var7, 0);
        InstructionsScreen.blendFilledRectangleWithStoredAlpha(var4, var6 - 2, -var4 + var5, var7, 8421504, 128, 128);
        var9 = 106 % ((param1 - 71) / 37);
        var8 = ProgressMessageDialog.field_Fb[param2];
        if (var8 != 25) {
          if (var8 != 24) {
            stackIn_8_0 = (var8 == 26) ? 1 : 0;
          } else {
            stackIn_8_0 = 1;
          }
        } else {
          stackIn_8_0 = 1;
        }
        var10 = stackIn_8_0;
        if (var10 != 0) {
          ClientSecureRandomState.drawBeveledPanelBorder(4, -var4 + var5, (byte) 108, var4, var7, DialogMessagePane.field_V, -2 + var6);
        } else {
          ClientSecureRandomState.drawBeveledPanelBorder(4, var5 - var4, (byte) 108, var4, var7, DialogMessagePane.field_S, var6 - 2);
        }
        InstructionsScreen.drawInsetPanelShadow(var4, var6 - 2, var5 - var4, var7, 224, 64, 3, 128);
    }

    final static void loadGuardianRoomSound(int param0, int param1, String param2, int param3) {
        SoundEffect dupTemp$0 = null;
        int var5 = 99 % ((3 - param1) / 34);
        DungeonRoomType var4 = DungeonRoomDefinitions.field_i[param3];
        if (var4 == null) {
          return;
        }
        try {
          dupTemp$0 = BufferedRandomAccessFile.loadNamedSoundEffect(false, param0, "da_guardian_room_" + param2);
          var4.field_a = dupTemp$0;
          var4.field_x = dupTemp$0;
        } catch (RuntimeException runtimeException) {
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) runtimeException), "fi.D(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ')');
        }
    }

    private final void cacheHighlightedInstructionLabel(int param0, int param1) {
        int var3 = ProgressMessageDialog.field_Fb[param0];
        String var4 = this.getMenuActionLabel(-13, var3);
        int var5 = IntrusiveNode.field_c.stringWidth(var4);
        int var6 = IntrusiveNode.field_c.field_E + IntrusiveNode.field_c.field_H;
        if (param1 > -85) {
          return;
        }
        RgbSprite var7 = new RgbSprite(var5, var6);
        NormalMappedRenderTargetStack.pushColorRenderTarget(var7);
        IntrusiveNode.field_c.drawString(var4, 0, IntrusiveNode.field_c.field_H, 16760960, -1);
        NormalMappedRenderTargetStack.restoreRenderTarget();
        this.field_v = CheckboxWidget.createColoredSpriteOutline(8, var7, 16760960, (byte) 77);
        this.field_C = CheckboxWidget.createColoredSpriteOutline(16, var7, 6307840, (byte) -105);
        this.field_y = param0;
    }

    private final int getInstructionOptionLeft(byte param0, int param1) {
        if (param0 != -4) {
          this.drawInstructionOptionLabel(true, -67, -118);
        }
        int var3 = ProgressMessageDialog.field_Fb[param1];
        if (var3 == 27) {
          return 640 - MusicPatchEnvelope.field_j.field_y >> 1;
        }
        if (var3 == 25 ||
          24 == var3 ||
          var3 == 26) {
          param1 -= 3;
        }
        return 140 * param1 + 120;
    }

    final void handleScreenKeyPress() {
        int var1;
        int var2;
        int var1Lifetime1;
        int var1Lifetime2;
        int var1Lifetime2Lifetime1;
        var2 = DungeonAssault.field_K;
        if (!ProgressMessageDialog.field_Jb.isPointerHeld((byte) -84) &&
          !ByteArrayPoolSupport.field_e) {
          if (96 == ProgressUpdateRequest.field_t) {
            var1 = ProgressMessageDialog.field_Jb.field_b;
            while (true) {
              var1--;
              if (var1 < 0) {
                var1 = ProgressMessageDialog.field_Jb.field_i - 1;
              }
              if (!MouseWheelInput.isInstructionOptionEnabled(var1, (byte) -124)) {
                continue;
              }
              break;
            }
            ProgressMessageDialog.field_Jb.selectOption(var1, 3);
          }
          if (ProgressUpdateRequest.field_t == 97) {
            var1Lifetime1 = ProgressMessageDialog.field_Jb.field_b;
            while (true) {
              var1Lifetime1++;
              if (ProgressMessageDialog.field_Jb.field_i <= var1Lifetime1) {
                var1Lifetime1 = 0;
              }
              if (!MouseWheelInput.isInstructionOptionEnabled(var1Lifetime1, (byte) -124)) {
                continue;
              }
              break;
            }
            ProgressMessageDialog.field_Jb.selectOption(var1Lifetime1, 3);
          }
          if (6 == RaidActionResult.field_e) {
            if (98 == ProgressUpdateRequest.field_t) {
              var1Lifetime2 = ProgressMessageDialog.field_Jb.field_b;
              while (true) {
                var1Lifetime2 -= 3;
                if (var1Lifetime2 < 0) {
                  var1Lifetime2 = -1 + ProgressMessageDialog.field_Jb.field_i + var1Lifetime2;
                }
                if (!MouseWheelInput.isInstructionOptionEnabled(var1Lifetime2, (byte) -124)) {
                  continue;
                }
                break;
              }
              ProgressMessageDialog.field_Jb.selectOption(var1Lifetime2, 3);
            }
            if (ProgressUpdateRequest.field_t == 99) {
              var1Lifetime2Lifetime1 = ProgressMessageDialog.field_Jb.field_b;
              while (true) {
                var1Lifetime2Lifetime1 += 3;
                if (var1Lifetime2Lifetime1 == 6) {
                  var1Lifetime2Lifetime1 = 0;
                }
                if (var1Lifetime2Lifetime1 >= ProgressMessageDialog.field_Jb.field_i) {
                  var1Lifetime2Lifetime1 = var1Lifetime2Lifetime1 - (-1 + ProgressMessageDialog.field_Jb.field_i);
                }
                if (!MouseWheelInput.isInstructionOptionEnabled(var1Lifetime2Lifetime1, (byte) -124)) {
                  continue;
                }
                break;
              }
              ProgressMessageDialog.field_Jb.selectOption(var1Lifetime2Lifetime1, 3);
            }
          }
        }
        ProgressMessageDialog.field_Jb.captureCurrentKey(107);
        super.handleScreenKeyPress();
    }

    public static void clearStaticReferences(byte param0) {
        field_x = null;
        if (param0 > -99) {
          InstructionsScreen.clearStaticReferences((byte) 2);
        }
        field_r = null;
        field_t = null;
        field_u = null;
    }

    private final void drawWrappedInstructionText(int param0, int param1, int param2, String param3, int param4, int param5) {
        int var10 = 0;
        String[] var7 = null;
        int var8 = 0;
        String[] var9 = null;
        String var11 = null;
        int var12 = 0;
        RuntimeException stackIn_12_0 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var7_ref = null;
        var12 = DungeonAssault.field_K;
        try {
          var7 = DialControlRenderer.wrapTextToWidthLimits(param3, new int[]{param4}, param1 - 3847, ChatMessage.field_b);
          if (param1 != 3740) {
            return;
          }
          var8 = ChatMessage.field_b.field_H + param5;
          var9 = var7;
          for (var10 = 0; var9.length > var10; var10++) {
            var11 = var9[var10];
            if (param4 * 3 >> 2 <= ChatMessage.field_b.stringWidth(var11)) {
              ChatMessage.field_b.drawString(var11, param0, var8, 16777215, -1);
            } else {
              ChatMessage.field_b.drawString(var11, param0, var8, 16777215, -1);
            }
            var8 = var8 + (ChatMessage.field_b.field_E + ChatMessage.field_b.field_H);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7_ref = decompiledCaughtException;
          stackIn_12_0 = var7_ref;
          stackIn_12_1 = new StringBuilder().append("fi.Q(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',').append(param4).append(',').append(param5).append(')').toString());
        }
    }

    private final void activateInstructionOption(boolean param0, int param1, int param2) {
        int discarded$1 = 0;
        int var4;
        int var9;
        int var5;
        int var6;
        int var7;
        int var8;
        var9 = DungeonAssault.field_K;
        if (param1 != 240) {
          discarded$1 = this.getInstructionOptionTop(false, 31);
        }
        var4 = ProgressMessageDialog.field_Fb[param2];
        if (ProgressMessageDialog.field_Jb.isActivationRequested(param1 ^ 176) &&
          MouseWheelInput.isInstructionOptionEnabled(param2, (byte) -124)) {
          if (var4 == 27) {
            ByteArrayPoolSupport.field_e = false;
          }
          if (!ByteArrayPoolSupport.field_e) {
            if (var4 != 25 &&
              var4 != 24 &&
              26 != var4) {
              AchievementIconEntry.applyMenuChoiceAction(var4, param2, param0, param1 ^ -221);
            } else {
              if (var4 != 26) {
                if (var4 == 25) {
                  this.field_B = 1;
                } else {
                  if (24 == var4) {
                    this.field_B = 0;
                  }
                }
              } else {
                this.field_B = 2;
              }
              ByteArrayPoolSupport.field_e = true;
              if (!param0) {
                ProgressMessageDialog.field_Jb.field_b = 6;
              }
              if (this.field_B != 0) {
                var5 = 167;
                var6 = 154;
                var7 = 306;
                var8 = 204;
              } else {
                var6 = 104;
                var7 = 486;
                var8 = 254;
                var5 = 77;
              }
              this.field_z.setDialogBounds(var6, var7, var5, -23241, var8);
            }
          }
        }
    }

    private final void drawInstructionMenuOption(int param0, int param1, boolean param2) {
        int[] stackIn_5_0 = null;
        int var4;
        String var5;
        int var6;
        int var7;
        int var8;
        int var9;
        int var10;
        int[] var11;
        int var12;
        int[] var13;
        int[] var14;
        var4 = ProgressMessageDialog.field_Fb[param1];
        var5 = this.getMenuActionLabel(param0 ^ -14, var4);
        var6 = IntrusiveNode.field_c.stringWidth(var5);
        if (param0 != 1) {
          return;
        }
        var7 = this.getInstructionOptionLeft((byte) -4, param1);
        var8 = this.getInstructionOptionRight(param1, (byte) -93);
        var9 = this.getInstructionOptionTop(false, param1);
        var10 = -var6 + (var8 + var7) >> 1;
        if (param2) {
          stackIn_5_0 = RotatedInterfaceArtwork.field_b;
        } else {
          stackIn_5_0 = RegistrationAgreementPane.field_M;
        }
        var14 = stackIn_5_0;
        var13 = var14;
        var11 = var13;
        if (null == this.field_w[param1] ||
          var5 != this.field_w[param1].field_f ||
          this.field_w[param1].field_h != var11) {
          this.field_w[param1] = new TexturedTitleSprite(IntrusiveNode.field_c, var5, var14);
        }
        this.field_w[param1].drawAt(var9, param0 ^ 33, var10);
        if (param2) {
          if (this.field_y != param1) {
            this.cacheHighlightedInstructionLabel(param1, -114);
          }
          this.field_v.drawAdditive(var10, var9, 64);
          var12 = (int)(128.0 * (1.0 + ProceduralTextureGenerator.sampleOctaveNoise1D(RaidActionResult.field_a)));
          if (var12 < 0) {
            var12 = 0;
          }
          if (var12 > 256) {
            var12 = 256;
          }
          this.field_C.drawAdditive(var10, var9, var12);
        }
        return;
    }

    InstructionsScreen() {
        this.field_y = -1;
    }

    private final String getMenuActionLabel(int param0, int param1) {
        String var3 = DualLinkNode.field_m[param1];
        if (param1 == 10 &&
          (LoginCredentials.field_f == 0 || 0 == Bzip2State.field_z || LoginCredentials.field_f == 12 || Bzip2State.field_z == 12 || LoginCredentials.field_f == 1 || Bzip2State.field_z == 1)) {
          var3 = DualLinkNode.field_m[9];
        }
        if (param0 != -13) {
          return (String) null;
        }
        return var3;
    }

    static {
        field_t = "Disarmed";
        field_r = null;
        field_x = "Not yet achieved";
    }
}
