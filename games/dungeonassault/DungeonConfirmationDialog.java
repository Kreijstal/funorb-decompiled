/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class DungeonConfirmationDialog extends DungeonModalDialog {
    boolean field_r;
    private MultiStateSpriteButton field_n;
    static RgbSprite field_o;
    int field_u;
    static String field_q;
    private String field_p;
    private String field_m;
    private MultiStateSpriteButton field_s;
    static int field_t;

    DungeonConfirmationDialog(String param0, String param1, int param2) {
        this(param0, param1, ClientSoundAndTextSupport.field_e.toUpperCase(), SocketConnector.field_d.toUpperCase(), param2);
    }

    public static void clearConfirmationDialogReferences(int param0) {
        if (param0 <= 84) {
          DungeonConfirmationDialog.handleAchievementServiceReply(-81);
          field_o = null;
          field_q = null;
          return;
        }
        field_o = null;
        field_q = null;
    }

    final static void beginLoginWithSelectedDisplayName(int param0, String param1) {
        try {
          DungeonTileState.setPendingLoginPlayerName(param1, 14);
          DungeonRoomDefinitions.showLoginProgressDialog(23321, MembershipStartupResources.field_a, false);
          if (param0 >= -1) {
            DungeonConfirmationDialog.handleAchievementServiceReply(79);
          }
        } catch (RuntimeException runtimeException) {
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) runtimeException), "pk.C(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final static void handleAchievementServiceReply(int param0) {
        int var8 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        int var2 = 0;
        int var3 = 0;
        int[] var4 = null;
        int[] var5 = null;
        CipherPacketBuffer var6 = null;
        int var7 = 0;
        int var9 = 0;
        int[] var10 = null;
        int[] var11 = null;
        AchievementSubmission var12 = null;
        QueuedAchievementQuery var13 = null;
        QueuedAchievementQuery var14 = null;
        CipherPacketBuffer var15 = null;
        var9 = DungeonAssault.field_K;
        try {
          var15 = IntHashTable.field_c;
          var3 = -99 % ((72 - param0) / 50);
          var2 = var15.readUnsignedByte(true);
          if (var2 == 0) {
            var11 = IntrusiveNodeHashTable.createEightSlotWorkArray(-1);
            var4 = var11;
            var10 = var11;
            var5 = var10;
            var6 = var15;
            var7 = ((PacketBuffer) ((Object) var6)).readUnsignedByte(true);
            for (var8 = 0; var7 > var8; var8++) {
              var10[var8] = ((PacketBuffer) ((Object) var6)).readInt(-111);
            }
            var13 = (QueuedAchievementQuery) (OverheadDungeonViewport.field_c.beginBackward(-24172));
            if (var13 != null) {
              var13.unlink(false);
              return;
            }
            AsyncUrlDownload.closeGameSocket(111);
            return;
          }
          if (1 == var2) {
            var12 = (AchievementSubmission) (InsetIconLabelRenderer.field_j.beginBackward(-24172));
            if (var12 != null) {
              var12.unlink(false);
              return;
            }
            AsyncUrlDownload.closeGameSocket(-110);
            return;
          }
          if (var2 != 2) {
            LogoMeshMaterial.reportClientError((Throwable) null, 1, "A1: " + ResizableModalDialog.formatGamePacketDiagnostics(192));
            AsyncUrlDownload.closeGameSocket(-16);
            return;
          }
          var14 = (QueuedAchievementQuery) (OverheadDungeonViewport.field_c.beginBackward(-24172));
          if (var14 == null) {
            AsyncUrlDownload.closeGameSocket(-43);
            return;
          }
          IntrusiveNodeHashTable.createEightSlotWorkArray(-1);
          var14.unlink(false);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) var1), "pk.E(" + param0 + ')');
        }
    }

    final void drawDialog(int param0) {
        super.drawDialog(-81);
        int var2 = 78 / ((41 - param0) / 63);
        int var3 = 60 + this.field_j;
        ChatMessage.field_b.drawParagraph(this.field_m, 40 + this.field_k, var3, -80 + this.field_a, -16 + this.field_i + (this.field_j - var3 - (ClientSocialListSupport.field_i.field_v >> 1)), 16777215, -1, 1, 1, ChatMessage.field_b.field_H);
    }

    final void buildDialogBackground(byte param0) {
        int var3_int = 0;
        NormalMappedSprite var16 = null;
        RgbSprite var14 = null;
        RgbSprite var15 = null;
        int var9 = DungeonAssault.field_K;
        int[] var10 = new int[64];
        int[] var2 = var10;
        for (var3_int = 0; 64 > var3_int; var3_int++) {
          var10[var3_int] = ClientSoundAndTextSupport.bitwiseOr((24 + var3_int) * 65793, -2147483648);
        }
        RgbSprite var3 = ProceduralTextureGenerator.buildNoiseTexture(-32 + this.field_a, this.field_i - 28, var10, 16, 8, 0.125);
        int[] var4 = ProceduralTextureGenerator.buildNoiseNormalMap(-32 + this.field_a, -28 + this.field_i, 0.125);
        RgbSprite var5 = new RgbSprite(0, 0);
        if (param0 == 37) {
          var5.field_y = -32 + this.field_a;
          var5.field_v = this.field_i - 28;
          var5.field_B = var4;
          var16 = new NormalMappedSprite(var3, var5);
          var14 = new RgbSprite(this.field_a, this.field_i);
          var15 = new RgbSprite(this.field_a, this.field_i);
          this.field_l = new NormalMappedSprite(var14, var15);
          NormalMappedRenderTargetStack.pushNormalMappedRenderTarget(this.field_l);
          var16.drawOpaque(16, 16);
          DungeonAssaultScreen.drawInsetPanelShadow(23, 13, -46 + this.field_a, this.field_i - 34, 256, 32, 8, 128);
          DecodedSpriteMetrics.drawVerticalFrameTrim(-26 + this.field_i, 16, 14, 1, 2, 1);
          DecodedSpriteMetrics.drawVerticalFrameTrim(-26 + this.field_i, this.field_a - 24, 14, 1, 2, 1);
          RaidTargetSelectionState.drawTiledHorizontalFrame(-16 + this.field_a, 2, -14561, 2, 8, 0);
          RaidTargetSelectionState.drawTiledHorizontalFrame(this.field_a, 2, -14561, 2, 0, 6);
          RaidTargetSelectionState.drawTiledHorizontalFrame(this.field_a, 2, param0 ^ -14534, 2, 0, 54);
          RaidTargetSelectionState.drawTiledHorizontalFrame(this.field_a - 16, 2, param0 ^ -14534, 2, 8, this.field_i - 16);
          RaidTargetSelectionState.drawTiledHorizontalFrame(this.field_a, 2, -14561, 2, 0, -22 + this.field_i);
          DecodedSpriteMetrics.drawVerticalFrameTrim(40, 80, 14, 1, 2, 1);
          DecodedSpriteMetrics.drawVerticalFrameTrim(40, -88 + this.field_a, 14, 1, 2, 1);
          ReflectionCheckRequest.field_m.draw(8, 21);
          ReflectionCheckRequest.field_m.drawFlippedHorizontal(-63 + this.field_a, 21);
          QuickChatParameterType.field_e.drawFlippedVertical(23, -38 + this.field_i);
          QuickChatParameterType.field_e.drawFlippedBothAxes(this.field_a - 39, this.field_i - 38);
          SingleChildWidgetContainer.drawCenteredTexturedTitle(this.field_p, RegistrationAgreementPane.field_M, this.field_a >> 1, 1917623617, (36 + IntrusiveNode.field_c.field_H >> 1) + 14, IntrusiveNode.field_c);
          NormalMappedRenderTargetStack.restoreRenderTarget();
          return;
        }
        field_q = (String) null;
        var5.field_y = -32 + this.field_a;
        var5.field_v = this.field_i - 28;
        var5.field_B = var4;
        NormalMappedSprite var13 = new NormalMappedSprite(var3, var5);
        RgbSprite var11 = new RgbSprite(this.field_a, this.field_i);
        RgbSprite var12 = new RgbSprite(this.field_a, this.field_i);
        this.field_l = new NormalMappedSprite(var11, var12);
        NormalMappedRenderTargetStack.pushNormalMappedRenderTarget(this.field_l);
        var13.drawOpaque(16, 16);
        DungeonAssaultScreen.drawInsetPanelShadow(23, 13, -46 + this.field_a, this.field_i - 34, 256, 32, 8, 128);
        DecodedSpriteMetrics.drawVerticalFrameTrim(-26 + this.field_i, 16, 14, 1, 2, 1);
        DecodedSpriteMetrics.drawVerticalFrameTrim(-26 + this.field_i, this.field_a - 24, 14, 1, 2, 1);
        RaidTargetSelectionState.drawTiledHorizontalFrame(-16 + this.field_a, 2, -14561, 2, 8, 0);
        RaidTargetSelectionState.drawTiledHorizontalFrame(this.field_a, 2, -14561, 2, 0, 6);
        RaidTargetSelectionState.drawTiledHorizontalFrame(this.field_a, 2, param0 ^ -14534, 2, 0, 54);
        RaidTargetSelectionState.drawTiledHorizontalFrame(this.field_a - 16, 2, param0 ^ -14534, 2, 8, this.field_i - 16);
        RaidTargetSelectionState.drawTiledHorizontalFrame(this.field_a, 2, -14561, 2, 0, -22 + this.field_i);
        DecodedSpriteMetrics.drawVerticalFrameTrim(40, 80, 14, 1, 2, 1);
        DecodedSpriteMetrics.drawVerticalFrameTrim(40, -88 + this.field_a, 14, 1, 2, 1);
        ReflectionCheckRequest.field_m.draw(8, 21);
        ReflectionCheckRequest.field_m.drawFlippedHorizontal(-63 + this.field_a, 21);
        QuickChatParameterType.field_e.drawFlippedVertical(23, -38 + this.field_i);
        QuickChatParameterType.field_e.drawFlippedBothAxes(this.field_a - 39, this.field_i - 38);
        SingleChildWidgetContainer.drawCenteredTexturedTitle(this.field_p, RegistrationAgreementPane.field_M, this.field_a >> 1, 1917623617, (36 + IntrusiveNode.field_c.field_H >> 1) + 14, IntrusiveNode.field_c);
        NormalMappedRenderTargetStack.restoreRenderTarget();
    }

    DungeonConfirmationDialog(String param0, String param1, String param2, String param3, int param4) {
        RuntimeException stackIn_5_0 = null;
        StringBuilder stackIn_5_1 = null;
        String stackIn_6_2 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        StringBuilder stackIn_11_1 = null;
        String stackIn_12_2 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var6_int = 0;
        RuntimeException var6 = null;
        try {
          this.field_p = param0;
          this.field_u = param4;
          this.field_m = param1;
          var6_int = 78 + (ClientSocialListSupport.field_i.field_v + MenuTextAndBackdropSupport.countWrappedTextLines(this.field_m, -1, new int[]{300}, ChatMessage.field_b) * ChatMessage.field_b.field_H);
          this.centerDialogInGameArea(450, 0, var6_int);
          this.field_d = false;
          this.field_n = ValidationStatusWidget.createLabeledMenuButton(-ClientSocialListSupport.field_i.field_y + (-10 + (this.field_a >> 1)) + this.field_k, this.field_i + (this.field_j - 16) - (ClientSocialListSupport.field_i.field_v >> 1), IntrusiveNode.field_c, ClientSocialListSupport.field_i, -67, param2);
          this.field_s = ValidationStatusWidget.createLabeledMenuButton(this.field_k - (-(this.field_a >> 1) - 10), -(ClientSocialListSupport.field_i.field_v >> 1) - 16 + (this.field_j + this.field_i), IntrusiveNode.field_c, ClientSocialListSupport.field_i, -93, param3);
          this.field_f.addFirst(this.field_n, false);
          this.field_f.addFirst(this.field_s, false);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_5_0 = var6;
          stackIn_5_1 = new StringBuilder().append("pk.<init>(");
          if (param0 == null) {
            stackIn_6_2 = "null";
          } else {
            stackIn_6_2 = "{...}";
          }
          stackIn_8_1 = ((StringBuilder) (Object) stackIn_5_1).append(stackIn_6_2).append(',');
          if (param1 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          stackIn_11_1 = ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',');
          if (param2 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          stackIn_14_1 = ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(',');
          if (param3 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_5_0), ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(',').append(param4).append(')').toString());
        }
    }

    final void processDialogPointerInput(boolean param0) {
        if (!param0) {
          super.processDialogPointerInput(param0);
          if (DefaultTextWidgetRenderer.field_s != null) {
            this.field_d = true;
            this.field_r = this.field_n == DefaultTextWidgetRenderer.field_s ? true : false;
          }
          return;
        }
        field_o = (RgbSprite) null;
        super.processDialogPointerInput(param0);
        if (DefaultTextWidgetRenderer.field_s != null) {
          this.field_d = true;
          this.field_r = this.field_n == DefaultTextWidgetRenderer.field_s ? true : false;
        }
    }

    static {
        field_q = "Swinging his morningstar wildly, the zealot has been fighting constantly for his cause so long he is no longer sure what it was.";
        field_t = 0;
    }
}
