/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class NineSliceFrame {
    private Sprite[] field_a;
    static String field_b;
    static String field_c;

    final void drawFrame(int param0, int param1, int param2, int param3, int param4) {
        AlphaWidgetContainer.drawNineSliceFrame(this.field_a, param2, param4, param0, (byte) -123, param1);
        if (param3 != 0) {
          this.drawFrame(104, -42, -62, 0, 118);
        }
    }

    final static void showAccountProgressState(int param0) {
        RichTextWidget.showPostLoginMessageDialog(-24517);
        int var1 = -35 / ((-83 - param0) / 35);
        NineSliceFrame.setAccountWorkflowState(4, (byte) 1);
    }

    final static void setAccountWorkflowState(int param0, byte param1) {
        if (param1 != 1) {
          NineSliceFrame.setAccountWorkflowState(0, (byte) -88);
          SquadMemberProfile.field_c = param0;
          return;
        }
        SquadMemberProfile.field_c = param0;
    }

    final static void drawTileTargetMarker(int param0, int param1, byte param2) {
        SoftwareRasterizer.fillCircle(param1, param0, 16, 0);
        if (param2 >= 126) {
          SoftwareRasterizer.fillCircle(param1, param0, 12, 16777215);
          SoftwareRasterizer.fillCircle(param1, param0, 8, 0);
          return;
        }
    }

    final static ChatMessage decodeChatMessagePacket(boolean param0, int param1) {
        boolean stackIn_5_0 = false;
        int stackIn_11_0 = 0;
        int[] stackIn_24_0 = null;
        Throwable decompiledCaughtException = null;
        BitPacketBuffer var2 = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        Exception var6 = null;
        int var7 = 0;
        BitPacketBuffer var8 = null;
        QuickChatPhrase var9 = null;
        var7 = Terraphoenix.field_V;
        var8 = LevelEditor.field_j;
        var2 = var8;
        var3 = var8.readUnsignedByte(-16384);
        if (param1 != 0) {
          field_c = (String) null;
        }
        InputValidationStatus.field_c = 127 & var3;
        stackIn_5_0 = ((128 & var3) != 0);
        BeveledTextFieldStyle.field_s = stackIn_5_0;
        SoundCache.field_d = var8.readUnsignedByte(-16384);
        AccountRegistrationPanel.field_Q = var8.readLong((byte) 78);
        if (InputValidationStatus.field_c != 2) {
          ServiceLookupRequest.field_k = 0;
          ProxyAuthenticationRequiredException.field_c = 0;
        } else {
          ProxyAuthenticationRequiredException.field_c = var8.readUnsignedShort(-25578);
          ServiceLookupRequest.field_k = var8.readUnsignedMedium((byte) -114);
        }
        stackIn_11_0 = (var8.readUnsignedByte(-16384) != 1) ? 0 : 1;
        var4 = stackIn_11_0;
        CampaignScoreState.field_c = var8.readString(-1);
        if (var4 != 0) {
          DiskCacheWorker.field_a = var8.readString(-1);
        } else {
          DiskCacheWorker.field_a = CampaignScoreState.field_c;
        }
        if (InputValidationStatus.field_c == 1) {
          var8.readUnsignedShort(-25578);
          var8.readString(-1);
        } else {
          if (InputValidationStatus.field_c == 4) {
            var8.readUnsignedShort(-25578);
            var8.readString(-1);
          }
        }
        if (!param0) {
          CheckboxWidgetRenderer.field_n = AdminCheatOverlay.readHuffmanCompressedText(80, var8, param1 ^ -48);
          AdminCheatOverlay.field_e = null;
          return new ChatMessage(param0);
        }
        var5 = var8.readUnsignedShort(-25578);
        try {
          var9 = AccountNameResponse.field_c.getQuickChatPhrase(true, var5);
          CheckboxWidgetRenderer.field_n = var9.getPhrasePreviewText(false);
          if (!DiskCacheWorker.field_a.equals(CheckboxHighlightRenderer.field_f)) {
            stackIn_24_0 = var9.field_r;
          } else {
            stackIn_24_0 = null;
          }
          AdminCheatOverlay.field_e = stackIn_24_0;
        } catch (java.lang.Exception decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = (Exception) (Object) decompiledCaughtException;
          WidgetStyleLayer.reportClientError((Throwable) ((Object) var6), "CC1", -77);
          AdminCheatOverlay.field_e = null;
          CheckboxWidgetRenderer.field_n = null;
          return new ChatMessage(param0);
        }
        return new ChatMessage(param0);
    }

    NineSliceFrame(Sprite[] param0) {
        try {
          this.field_a = param0;
        } catch (RuntimeException runtimeException) {
          throw WeightedObjectCache.wrapException((Throwable) ((Object) runtimeException), "bm.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    final static ScoreSubmission queueAndSendScoreSubmission(int param0, int param1, int[] param2, int param3, byte param4, int param5, int param6, int param7, int param8) {
        ScoreSubmission var9 = null;
        RuntimeException var9_ref = null;
        ScoreSubmission stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param4 < 74) {
            field_b = (String) null;
          }
          var9 = new ScoreSubmission(param1, param5, param0, param6, param8, param7, param2);
          AchievementNotification.field_p.addFirst(var9, -16611);
          GameScoreAndAchievements.writeScoreSubmission(var9, param3, 0);
          stackIn_3_0 = var9;
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var9_ref = decompiledCaughtException;
          stackIn_6_0 = var9_ref;
          stackIn_6_1 = new StringBuilder().append("bm.C(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(',').append(param6).append(',').append(param7).append(',').append(param8).append(')').toString());
        }
    }

    public static void clearFrameSharedText(byte param0) {
        if (param0 <= 68) {
          NineSliceFrame.drawTileTargetMarker(36, -120, (byte) -40);
          field_b = null;
          field_c = null;
          return;
        }
        field_b = null;
        field_c = null;
    }

    static {
        field_b = "Left click to collect objective";
        field_c = "    Impassable Terrain";
    }
}
