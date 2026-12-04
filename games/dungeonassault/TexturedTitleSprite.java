/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class TexturedTitleSprite {
    private RgbSprite field_c;
    int[] field_h;
    String field_f;
    private RgbSprite field_b;
    int field_i;
    private int field_d;
    private BitmapFont field_a;
    static boolean[] field_e;
    static int[] field_k;
    static String field_g;
    static RgbSprite field_j;

    final static boolean pollStartupAssetInitialization(java.applet.Applet param0, int param1) {
        RuntimeException stackIn_25_0 = null;
        StringBuilder stackIn_25_1 = null;
        String stackIn_26_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        try {
          if (param1 != 1041792321) {
            return false;
          }
          if (GuestPlayConfirmationForm.field_W != null) {
            InteractiveWidget.closeStartupAccountDialogs(-116);
            SocketArchiveNetworkClient.setLoadingStatus(10, 75.0f, SavedRasterState.field_s);
            RaidPresentationResources.drawStartupLoadingScreen(InstructionsScreen.getActiveCanvas(false), param1 - 1041774190);
            IntHashTable.loadDungeonAudioEffects(9);
            GuestPlayConfirmationForm.field_W = null;
            QuickChatPhraseDefinition.resetFrameTimingHistory(0);
            return false;
          }
          if (null != DualLinkNode.field_r) {
            SocketArchiveNetworkClient.setLoadingStatus(param1 - 1041792311, 75.0f, SavedRasterState.field_s);
            RaidPresentationResources.drawStartupLoadingScreen(InstructionsScreen.getActiveCanvas(false), param1 ^ 1041775506);
            DualLinkNode.field_r = null;
            QuickChatPhraseDefinition.resetFrameTimingHistory(0);
            return false;
          }
          if (null != ArchiveLoadStep.field_t) {
            SocketArchiveNetworkClient.setLoadingStatus(10, 80.0f, CurrentRaidView.field_a);
            RaidPresentationResources.drawStartupLoadingScreen(InstructionsScreen.getActiveCanvas(false), 18131);
            DungeonMusicAndMenuResources.loadDungeonMusicTracks(-114);
            AsyncUrlDownload.field_k = null;
            ArchiveLoadStep.field_t = null;
            QuickChatPhraseDefinition.resetFrameTimingHistory(0);
            return false;
          }
          if (null != DungeonWidgetContainer.field_A) {
            SocketArchiveNetworkClient.setLoadingStatus(param1 ^ 1041792331, 84.0f, DungeonGridDimensions.field_i);
            RaidPresentationResources.drawStartupLoadingScreen(InstructionsScreen.getActiveCanvas(false), 18131);
            MembershipStartupResources.initializeMembershipStartupResources((byte) -97, param0);
            ArchiveLoadStep.loadMainMenuGraphicsAndFonts((byte) -101);
            DungeonRoomDefinitions.field_c = null;
            DungeonWidgetContainer.field_A = null;
            QuickChatPhraseDefinition.resetFrameTimingHistory(param1 - 1041792321);
            return false;
          }
          if (ImageProducerRasterBuffer.field_p != null) {
            SocketArchiveNetworkClient.setLoadingStatus(param1 ^ 1041792331, 92.0f, AgeValidator.field_n);
            RaidPresentationResources.drawStartupLoadingScreen(InstructionsScreen.getActiveCanvas(false), param1 ^ 1041775506);
            ArchiveRequest.loadRaiderAnimationResources((byte) 117);
            ImageProducerRasterBuffer.field_p = null;
            QuickChatPhraseDefinition.resetFrameTimingHistory(0);
            return false;
          }
          if (SecondaryNodeDequeIterator.field_i == null) {
            return true;
          }
          LogoMeshDecoder.setChatHuffmanCodec((byte) 11, new HuffmanDecoder(SecondaryNodeDequeIterator.field_i.getFileByName("", "huffman", (byte) -110)));
          SecondaryNodeDequeIterator.field_i = null;
          QuickChatPhraseDefinition.resetFrameTimingHistory(0);
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_25_0 = var2;
          stackIn_25_1 = new StringBuilder().append("tf.B(");
          if (param0 == null) {
            stackIn_26_2 = "null";
          } else {
            stackIn_26_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_25_0), ((StringBuilder) (Object) stackIn_25_1).append(stackIn_26_2).append(',').append(param1).append(')').toString());
        }
    }

    final void drawAt(int param0, int param1, int param2) {
        GrowableIntArray.drawClippedDarkeningMask(param0, this.field_c, param2, (byte) 99);
        this.field_b.draw(param2, param0);
        if (param1 != 32) {
          java.applet.Applet var5 = (java.applet.Applet) null;
          TexturedTitleSprite.pollStartupAssetInitialization((java.applet.Applet) null, -18);
        }
    }

    final void drawCentered(int param0, int param1, int param2) {
        if (param2 != 1699) {
          this.field_f = (String) null;
        }
        this.drawAt(param1 - (this.field_d >> 1), param2 ^ 1667, param0 - (this.field_i >> 1));
    }

    TexturedTitleSprite(BitmapFont param0, String param1, int[] param2) {
        int var5 = 0;
        RuntimeException stackIn_12_0 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        StringBuilder stackIn_18_1 = null;
        String stackIn_19_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var4 = null;
        RgbSprite var7 = null;
        RgbSprite var8 = null;
        try {
          this.field_f = param1;
          this.field_a = param0;
          this.field_h = param2;
          NormalMappedRenderTargetStack.saveRenderTarget();
          this.field_i = this.field_a.stringWidth(this.field_f);
          this.field_d = this.field_a.field_H + this.field_a.field_E;
          var7 = new RgbSprite(this.field_i, this.field_d);
          var8 = var7;
          var8.bindAsRenderTarget();
          this.field_a.drawString(this.field_f, 0, this.field_a.field_H, 16777215, -1);
          this.field_b = ProceduralTextureGenerator.buildNoiseTexture(this.field_i, this.field_d, this.field_h, 32, 32, 0.125);
          for (var5 = 0; var5 < this.field_b.field_B.length; var5++) {
            if (var7.field_B[var5] != 0) {
              if (this.field_b.field_B[var5] == 0) {
                this.field_b.field_B[var5] = 65793;
              }
            } else {
              this.field_b.field_B[var5] = 0;
            }
          }
          this.field_c = HorizontalScrollbar.createSpriteOutlineMask((byte) -112, 4, var8);
          NormalMappedRenderTargetStack.restoreRenderTarget();
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_12_0 = var4;
          stackIn_12_1 = new StringBuilder().append("tf.<init>(");
          if (param0 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          stackIn_15_1 = ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',');
          if (param1 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          stackIn_18_1 = ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',');
          if (param2 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(')').toString());
        }
    }

    public static void clearStaticReferences(int param0) {
        field_g = null;
        field_k = null;
        if (param0 != -1) {
          java.applet.Applet var2 = (java.applet.Applet) null;
          TexturedTitleSprite.pollStartupAssetInitialization((java.applet.Applet) null, 12);
        }
        field_j = null;
        field_e = null;
    }

    static {
        field_k = CheckboxWidget.buildColorRamp(8421504, 4210752, 64);
        field_g = "CLOSE";
    }
}
