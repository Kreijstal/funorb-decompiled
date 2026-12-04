/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class ChatHistoryAndClientUi {
    static Random field_b;
    static String field_a;
    static String field_e;
    static String field_d;
    static String field_f;
    static int[] field_c;

    public static void clearStaticReferences(int param0) {
        field_c = null;
        field_b = null;
        field_e = null;
        field_a = null;
        field_f = null;
        field_d = null;
        if (param0 != 0) {
          field_f = (String) null;
        }
    }

    final static String getActiveLoginPassword(byte param0) {
        if (param0 != 86) {
          return (String) null;
        }
        if (ContactNamePrompt.field_Hb == LoginFlowResources.field_b) {
          return DateInputWidget.field_H;
        }
        return SecondaryNodeHashTable.field_e;
    }

    final static void updateLobbyPanelsAndLists(boolean param0, boolean param1, int param2, boolean param3, boolean param4, int param5, int param6, int param7, byte param8, boolean param9) {
        int var11;
        var11 = Vertigo2.field_L ? 1 : 0;
        if (!param9 && (DraggableWidgetContainer.field_G != SoftwareRasterizer.field_e ||
          SoftwareRasterizer.field_j != PasswordFieldStyle.field_D) && (SoftwareRasterizer.field_j == TextLayout.field_g.field_d &&
          TextLayout.field_g.field_i == SoftwareRasterizer.field_e)) {
          if (null != BezierTexturePrimitive.field_j) {
            BlastDebrisBatch.layoutLobbyPanels(param8 ^ -66, false);
          } else {
            if (MultiplayerRejectionOverlayState.field_d != null) {
              BlastDebrisBatch.layoutLobbyPanels(0, true);
            } else {
              PcmOutputWorker.layoutLobbyAndGamePanels(-127);
            }
          }
        }
        if (!param9) {
          TextFieldStyle.field_w = (DraggableWidgetContainer.field_G - 640) / 2;
        } else {
          TextFieldStyle.field_w = LobbyThemeAndLeaderboardSupport.field_c;
        }
        ColorImageRowEntry.advanceLobbyPanelTransitions(param9, -127);
        if (ArchiveRequest.field_y > 0) {
          ClientException.updateLobbyMatchButtons(0, param5, param9, param3);
        }
        if (param8 != -66) {
          ChatHistoryAndClientUi.resendPendingValueRequests((byte) -46, -104);
        }
        ColorImageRowCache.field_f.field_R = RichTextWidget.field_N.field_R;
        ColorImageRowCache.field_f.field_O = 1;
        if (NumericDateInputWidget.field_P > 0) {
          AnimatedMenuBackdrop.updateRatedMatchmakingPanel(param9, -86, param3, param5);
        }
        if (NineSliceFrame.field_b > 0) {
          MaskBlendTextureFilter.updateRoomSetupPanel(param0, param5, param9, param8 ^ -66, param3);
        }
        if (BufferedRandomAccessFile.field_g &&
          BezierTexturePrimitive.field_j.field_Qb >= BezierTexturePrimitive.field_j.field_uc) {
          BufferedRandomAccessFile.field_j.field_lb = false;
          LobbyTabAndPlayerListState.field_f.field_Lb.field_S = ProgressDialog.field_db;
          DelegatingCanvas.clearChildWidgetInputState(0, LobbyTabAndPlayerListState.field_f.field_Nb);
        } else {
          BufferedRandomAccessFile.field_j.field_lb = true;
          LobbyTabAndPlayerListState.field_f.field_Lb.field_S = null;
          ClientException.updateLobbyPlayerListRows((byte) -86, LobbyTabAndPlayerListState.field_f, param1, param6, param5);
        }
        QuickChatCategoryArchive.updateLobbyRoomListRows(param7, param2, param5, param1, param4, param6, 0);
        ClientException.updateLobbyPlayerListRows((byte) -121, RoomPlayerListAndSpriteSupport.field_d, param1, param6, param5);
        WeightedObjectCache.field_d = WeightedObjectCache.field_d + 1;
    }

    final static void resendPendingValueRequests(byte param0, int param1) {
        int var3 = 0;
        int var4 = 0;
        LevelScoreSubmission var5 = null;
        PendingIntegerArrayRequest var6 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        var4 = Vertigo2.field_L ? 1 : 0;
        try {
          var5 = (LevelScoreSubmission) (LoginPanel.field_Q.beginBackward((byte) 100));
          while (var5 != null) {
            ProceduralTextureGraph.writeQueuedResultSubmission(param1, var5, -27011);
            var5 = (LevelScoreSubmission) (LoginPanel.field_Q.nextBackward(113));
          }
          var3 = 52 % ((-5 - param0) / 37);
          var6 = (PendingIntegerArrayRequest) (AnimationSkeleton.field_v.beginBackward((byte) 100));
          while (var6 != null) {
            WavePatternTextureFilter.sendIntegerArrayRequest(param1, (byte) 122, var6);
            var6 = (PendingIntegerArrayRequest) (AnimationSkeleton.field_v.nextBackward(45));
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) var2), "in.C(" + param0 + ',' + param1 + ')');
        }
    }

    final static void appendBoundedChatHistory(ChatMessage param0, int param1) {
        int dupTemp$3 = 0;
        int dupTemp$0 = 0;
        int var3 = 0;
        int incrementValue$2 = 0;
        int fieldTemp$1 = 0;
        RuntimeException stackIn_24_0 = null;
        StringBuilder stackIn_24_1 = null;
        String stackIn_25_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var4 = 0;
        int var5 = 0;
        int var2_intLifetime1;
        int var2_intLifetime2;
        var5 = Vertigo2.field_L ? 1 : 0;
        try {
          if (param1 != 640) {
            field_b = (Random) null;
          }
          for (var2_int = 0; var2_int < 3; var2_int++) {
            AlphaWidgetContainer.field_I[var2_int] = 0;
          }
          for (var2_intLifetime1 = 0; MultiplayerLobbyState.field_d > var2_intLifetime1; var2_intLifetime1++) {
            if (param0.field_s == RetryAndFullscreenState.field_l[var2_intLifetime1].field_s) {
              dupTemp$3 = RetryAndFullscreenState.field_l[var2_intLifetime1].getChatRetentionPriority((byte) -128);
              AlphaWidgetContainer.field_I[dupTemp$3] = AlphaWidgetContainer.field_I[dupTemp$3] + 1;
            }
          }
          dupTemp$0 = param0.getChatRetentionPriority((byte) 110);
          AlphaWidgetContainer.field_I[dupTemp$0] = AlphaWidgetContainer.field_I[dupTemp$0] + 1;
          var2_intLifetime2 = 0;
          for (var3 = 0; MultiplayerLobbyState.field_d > var3; var3++) {
            boolean decompiledFrameRemainder0 = true;
            if (RetryAndFullscreenState.field_l[var3].field_s == param0.field_s) {
              var4 = RetryAndFullscreenState.field_l[var3].getChatRetentionPriority((byte) 77);
              if (AlphaWidgetContainer.field_I[var4] > FullscreenNoticeType.field_b) {
                AlphaWidgetContainer.field_I[var4] = AlphaWidgetContainer.field_I[var4] - 1;
                decompiledFrameRemainder0 = false;
              }
            }
            if (decompiledFrameRemainder0) {
              incrementValue$2 = var2_intLifetime2;
              var2_intLifetime2++;
              RetryAndFullscreenState.field_l[incrementValue$2] = RetryAndFullscreenState.field_l[var3];
            }
          }
          MultiplayerLobbyState.field_d = var2_intLifetime2;
          fieldTemp$1 = MultiplayerLobbyState.field_d;
          MultiplayerLobbyState.field_d = MultiplayerLobbyState.field_d + 1;
          RetryAndFullscreenState.field_l[fieldTemp$1] = param0;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_24_0 = var2;
          stackIn_24_1 = new StringBuilder().append("in.D(");
          if (param0 == null) {
            stackIn_25_2 = "null";
          } else {
            stackIn_25_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_24_0), ((StringBuilder) (Object) stackIn_24_1).append(stackIn_25_2).append(',').append(param1).append(')').toString());
        }
    }

    final static String decodeCp1252Bytes(int param0, byte[] param1) {
        RuntimeException var2 = null;
        String stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != 0) {
            field_d = (String) null;
          }
          stackIn_3_0 = LobbyInitializationAndMath.decodeCp1252String(-106, param1, 0, param1.length);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_6_0 = var2;
          stackIn_6_1 = new StringBuilder().append("in.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    final static void resendQueuedValuePairRequests(int param0, int param1) {
        int var3 = 0;
        EmailLocalPartValidation var4 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        var3 = Vertigo2.field_L ? 1 : 0;
        try {
          var4 = (EmailLocalPartValidation) (ConstantColorTextureFilter.field_z.beginBackward((byte) 100));
          while (var4 != null) {
            RichTextWidget.writeQueuedValuePairPacket(param1, (byte) -4, var4);
            var4 = (EmailLocalPartValidation) (ConstantColorTextureFilter.field_z.nextBackward(42));
          }
          if (param0 >= -97) {
            field_a = (String) null;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) var2), "in.B(" + param0 + ',' + param1 + ')');
        }
    }

    static {
        field_b = new Random();
        field_a = "Restart Level";
        field_d = "The '<%0>' setting needs to be changed.";
        field_f = "Allow spectators?";
        field_e = "No spectators";
    }
}
