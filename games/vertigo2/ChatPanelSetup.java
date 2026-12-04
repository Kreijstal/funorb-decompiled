/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ChatPanelSetup {
    static String field_h;
    static UiPanel field_e;
    static IntrusiveDeque field_b;
    static String field_c;
    static String field_a;
    static int field_d;
    static Sprite field_g;
    static String field_f;

    public static void clearArtworkAndInterfaceReferences(byte param0) {
        field_h = null;
        if (param0 != 72) {
          return;
        }
        try {
          field_b = null;
          field_g = null;
          field_a = null;
          field_c = null;
          field_e = null;
          field_f = null;
        } catch (RuntimeException runtimeException) {
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) runtimeException), "fm.A(" + param0 + ')');
        }
    }

    final static void initializeChatWidgets(UiPanel param0, UiPanel param1, UiPanel param2, VerticalScrollbar param3, int param4, BitmapFont param5, UiPanel param6, boolean param7, UiPanel param8, UiPanel param9, UiPanel param10, UiPanel param11) {
        String stackIn_16_0 = null;
        int stackIn_34_0 = 0;
        RuntimeException stackIn_44_0 = null;
        StringBuilder stackIn_44_1 = null;
        String stackIn_45_2 = null;
        StringBuilder stackIn_48_1 = null;
        String stackIn_49_2 = null;
        StringBuilder stackIn_52_1 = null;
        String stackIn_53_2 = null;
        StringBuilder stackIn_56_1 = null;
        String stackIn_57_2 = null;
        StringBuilder stackIn_60_1 = null;
        String stackIn_61_2 = null;
        StringBuilder stackIn_64_1 = null;
        String stackIn_65_2 = null;
        StringBuilder stackIn_68_1 = null;
        String stackIn_69_2 = null;
        StringBuilder stackIn_72_1 = null;
        String stackIn_73_2 = null;
        StringBuilder stackIn_76_1 = null;
        String stackIn_77_2 = null;
        StringBuilder stackIn_80_1 = null;
        String stackIn_81_2 = null;
        RuntimeException decompiledCaughtException = null;
        Sprite var12 = null;
        RuntimeException var12_ref = null;
        int[] var13 = null;
        int[] var14 = null;
        int[] var15 = null;
        Sprite[] var16 = null;
        UiPanel var17 = null;
        int var18 = 0;
        String var19 = null;
        int var20 = 0;
        var20 = Vertigo2.field_L ? 1 : 0;
        try {
          SamplePlaybackEntry.field_n[0] = 16764000;
          SamplePlaybackEntry.field_n[1] = 6356832;
          SamplePlaybackEntry.field_n[3] = 16736511;
          SamplePlaybackEntry.field_n[2] = 9474303;
          IndexedSpriteState.field_i = param7;
          SamplePlaybackEntry.field_n[4] = 16711935;
          QuickChatHelpPanel.field_Ib = param9;
          GameKeyHandler.field_f = param5;
          PasswordValidator.field_q[3] = 16736511;
          PasswordValidator.field_q[1] = 6356832;
          PasswordValidator.field_q[0] = 16764000;
          SamplePlaybackEntry.field_n[4] = 16711935;
          MatchSession.field_p = 8421504;
          PasswordValidator.field_q[2] = 16736352;
          var12 = new Sprite(4, 4);
          var13 = var12.field_F;
          var14 = var12.field_F;
          var12.field_F[15] = 7368816;
          var15 = var12.field_F;
          var15[8] = 7368816;
          var13[2] = 7368816;
          var14[5] = 7368816;
          var16 = new Sprite[9];
          if (param4 != 12895) {
            ChatPanelSetup.initializeChatWidgets((UiPanel) null, (UiPanel) null, (UiPanel) null, (VerticalScrollbar) null, -50, (BitmapFont) null, (UiPanel) null, false, (UiPanel) null, (UiPanel) null, (UiPanel) null, (UiPanel) null);
          }
          var16[4] = var12;
          DialWidgetStyle.field_c = new UiPanel(0L, param6);
          MultiplayerStatusMessages.field_f = new UiPanel(0L, param0);
          DialWidgetStyle.field_c.addChildWidget(MultiplayerStatusMessages.field_f, param4 - 12771);
          var17 = new UiPanel(0L, (UiPanel) null);
          var17.field_M = new IntrusiveDeque();
          LabeledWidgetContainer.field_R = new ScrollableWidgetPane(0L, var17, param1, param3);
          MultiplayerStatusMessages.field_f.addChildWidget(LabeledWidgetContainer.field_R, 119);
          DisplacementTextureFilter.field_C = new UiPanel(0L, param11);
          MultiplayerStatusMessages.field_f.addChildWidget(DisplacementTextureFilter.field_C, 125);
          SharedPanelAndClientSettingsResources.field_d = new UiPanel(0L, param8);
          SharedPanelAndClientSettingsResources.field_d.field_z = GameKeyHandler.field_f;
          DisplacementTextureFilter.field_C.addChildWidget(SharedPanelAndClientSettingsResources.field_d, 120);
          DisplacementTextureFilter.field_C.inheritParentDrawStateInChildren(-2147483648);
          TextureMaterialProperties.field_b = new UiPanel(0L, (UiPanel) null);
          TextureMaterialProperties.field_b.field_Bb = var16;
          DisplacementTextureFilter.field_C.addChildWidget(TextureMaterialProperties.field_b, 121);
          DelayedIncomingPacket.field_q = new UiPanel[5];
          VerticalGradientTextureFilter.field_C = new UiPanel[5];
          ChatMenuActions.field_d = new UiPanel[5];
          LabeledWidgetContainer.field_M = new UiPanel[5];
          var18 = 0;
          boolean decompiledNaturalLoopExit0 = false;
          while (!(decompiledNaturalLoopExit0 = (5 <= var18))) {
            stackIn_34_0 = ~var18;
            if (var20 == 0) {
              boolean decompiledFrameRemainder0 = true;
              if (stackIn_34_0 == -1) {
                if (!IndexedSpriteState.field_i) {
                  stackIn_16_0 = LobbyStyleAndMessageResources.field_f;
                } else {
                  stackIn_16_0 = SpriteState.field_A;
                }
                var19 = stackIn_16_0;
              } else if (var18 != 1 ||
                !IndexedSpriteState.field_i) {
                decompiledFrameRemainder0 = (var18 == 2);
                if (decompiledFrameRemainder0) {
                  var19 = TextureOperator.field_q;
                }
              } else {
                var19 = RotationQuaternion.field_k;
              }
              if (decompiledFrameRemainder0) {
                DelayedIncomingPacket.field_q[var18] = new UiPanel(0L, param2);
                ChatMenuActions.field_d[var18] = new UiPanel(0L, QuickChatHelpPanel.field_Ib, var19);
                VerticalGradientTextureFilter.field_C[var18] = new UiPanel(0L, (UiPanel) null);
                VerticalGradientTextureFilter.field_C[var18].field_ab = 1;
                LabeledWidgetContainer.field_M[var18] = new UiPanel(0L, QuickChatHelpPanel.field_Ib);
                LabeledWidgetContainer.field_M[var18].field_ab = 1;
                DelayedIncomingPacket.field_q[var18].addChildWidget(ChatMenuActions.field_d[var18], 125);
                DelayedIncomingPacket.field_q[var18].addChildWidget(VerticalGradientTextureFilter.field_C[var18], param4 ^ 12837);
                DelayedIncomingPacket.field_q[var18].addChildWidget(LabeledWidgetContainer.field_M[var18], 120);
                DelayedIncomingPacket.field_q[var18].inheritParentDrawStateInChildren(-2147483648);
                DialWidgetStyle.field_c.addChildWidget(DelayedIncomingPacket.field_q[var18], param4 ^ 12834);
                ModalDialogHost.field_L = ModalDialogHost.field_L + 1;
              }
              var18++;
              continue;
            }
            break;
          }
          if (decompiledNaturalLoopExit0) {
            GameOverlayResources.field_c = new UiPanel(0L, param10);
            GameOverlayResources.field_c.field_S = MultiplayerStatusMessages.field_c;
            DialWidgetStyle.field_c.addChildWidget(GameOverlayResources.field_c, param4 - 12774);
            stackIn_34_0 = AccountCreationResultPanel.isGameConnectionInActiveState(76) ? 1 : 0;
          }
          if (stackIn_34_0 != 0 &&
            !MusicPatchNode.field_r) {
            return;
          }
          TextLineMetrics.field_a = new BirthDateChatEnableForm(0, 0, 0, 0);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var12_ref = decompiledCaughtException;
          stackIn_44_0 = var12_ref;
          stackIn_44_1 = new StringBuilder().append("fm.B(");
          if (param0 == null) {
            stackIn_45_2 = "null";
          } else {
            stackIn_45_2 = "{...}";
          }
          stackIn_48_1 = ((StringBuilder) (Object) stackIn_44_1).append(stackIn_45_2).append(',');
          if (param1 == null) {
            stackIn_49_2 = "null";
          } else {
            stackIn_49_2 = "{...}";
          }
          stackIn_52_1 = ((StringBuilder) (Object) stackIn_48_1).append(stackIn_49_2).append(',');
          if (param2 == null) {
            stackIn_53_2 = "null";
          } else {
            stackIn_53_2 = "{...}";
          }
          stackIn_56_1 = ((StringBuilder) (Object) stackIn_52_1).append(stackIn_53_2).append(',');
          if (param3 == null) {
            stackIn_57_2 = "null";
          } else {
            stackIn_57_2 = "{...}";
          }
          stackIn_60_1 = ((StringBuilder) (Object) stackIn_56_1).append(stackIn_57_2).append(',').append(param4).append(',');
          if (param5 == null) {
            stackIn_61_2 = "null";
          } else {
            stackIn_61_2 = "{...}";
          }
          stackIn_64_1 = ((StringBuilder) (Object) stackIn_60_1).append(stackIn_61_2).append(',');
          if (param6 == null) {
            stackIn_65_2 = "null";
          } else {
            stackIn_65_2 = "{...}";
          }
          stackIn_68_1 = ((StringBuilder) (Object) stackIn_64_1).append(stackIn_65_2).append(',').append(param7).append(',');
          if (param8 == null) {
            stackIn_69_2 = "null";
          } else {
            stackIn_69_2 = "{...}";
          }
          stackIn_72_1 = ((StringBuilder) (Object) stackIn_68_1).append(stackIn_69_2).append(',');
          if (param9 == null) {
            stackIn_73_2 = "null";
          } else {
            stackIn_73_2 = "{...}";
          }
          stackIn_76_1 = ((StringBuilder) (Object) stackIn_72_1).append(stackIn_73_2).append(',');
          if (param10 == null) {
            stackIn_77_2 = "null";
          } else {
            stackIn_77_2 = "{...}";
          }
          stackIn_80_1 = ((StringBuilder) (Object) stackIn_76_1).append(stackIn_77_2).append(',');
          if (param11 == null) {
            stackIn_81_2 = "null";
          } else {
            stackIn_81_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_44_0), ((StringBuilder) (Object) stackIn_80_1).append(stackIn_81_2).append(')').toString());
        }
    }

    static {
        field_h = "Warning: if you quit, you will lose any game you are in the middle of!";
        field_c = "Open in popup window";
        field_a = "Elapsed time";
        field_d = -1;
        field_b = new IntrusiveDeque();
        field_f = "You have not yet unlocked this option for use.";
    }
}
