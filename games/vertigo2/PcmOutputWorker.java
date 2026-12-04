/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class PcmOutputWorker implements Runnable {
    volatile boolean field_b;
    volatile boolean field_a;
    static DomainValidationStatus field_e;
    static int[] field_f;
    PlatformTaskDispatcher field_c;
    volatile AudioOutput[] field_d;

    final static String[] splitStringOnCharacter(byte param0, char param1, String param2) {
        int var7 = 0;
        int incrementValue$1 = 0;
        int var3_int = 0;
        RuntimeException var3 = null;
        String[] var4 = null;
        int var5 = 0;
        int var6 = 0;
        int var8 = 0;
        int var9 = 0;
        CharSequence var10 = null;
        String[] stackIn_3_0 = null;
        String[] stackIn_11_0 = null;
        RuntimeException stackIn_14_0 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        RuntimeException decompiledCaughtException = null;
        var9 = Vertigo2.field_L ? 1 : 0;
        try {
          var10 = (CharSequence) ((Object) param2);
          var3_int = MenuProjectionAndPointerState.countCharacterOccurrences((byte) -49, param1, var10);
          if (param0 != -9) {
            stackIn_3_0 = (String[]) null;
            return stackIn_3_0;
          }
          var4 = new String[var3_int + 1];
          var5 = 0;
          var6 = 0;
          for (var7 = 0; var3_int > var7; var7++) {
            for (var8 = var6; param1 != param2.charAt(var8); var8++) {
            }
            incrementValue$1 = var5;
            var5++;
            var4[incrementValue$1] = param2.substring(var6, var8);
            var6 = var8 + 1;
          }
          var4[var3_int] = param2.substring(var6);
          stackIn_11_0 = var4;
          return stackIn_11_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_14_0 = var3;
          stackIn_14_1 = new StringBuilder().append("jr.C(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_14_0), ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(')').toString());
        }
    }

    public final void run() {
        int var1_int = 0;
        AudioOutput var2 = null;
        int var4 = Vertigo2.field_L ? 1 : 0;
        this.field_b = true;
        try {
          while (!this.field_a) {
            for (var1_int = 0; var1_int < 2; var1_int++) {
              var2 = this.field_d[var1_int];
              if (var2 == null) {
              } else {
                var2.serviceOutput();
              }
            }
            ArrayWidgetContainer.sleepMillis(true, 10L);
            Object var5 = (Object) null;
            WidgetAppearance.postAwtWakeupEvent(this.field_c, (Object) null, -29785);
          }
        } catch (Exception exception) {
          String var6 = (String) null;
          HuffmanCodec.reportClientError((Throwable) ((Object) exception), (String) null, 0);
        } finally {
          this.field_b = false;
        }
    }

    final static void resendQueuedCampaignProgress(int param0, int param1) {
        IntrusiveNode var2 = null;
        int var3 = 0;
        CampaignProgressUpdate var4 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2_ref = null;
        var3 = Vertigo2.field_L ? 1 : 0;
        try {
          var4 = (CampaignProgressUpdate) (RasterSpanAndClientResources.field_a.beginBackward((byte) 100));
          while (var4 != null) {
            UnderlinedLinkStyle.writeCampaignProgressPacket(-14499, param0, var4);
            var4 = (CampaignProgressUpdate) (RasterSpanAndClientResources.field_a.nextBackward(71));
          }
          var2 = LobbyAndChatMessages.field_h.beginBackward((byte) 100);
          while (var2 != null) {
            BumpLightingTextureFilter.sendCampaignProgressRequest(0, param0);
            var2 = LobbyAndChatMessages.field_h.nextBackward(41);
          }
          if (param1 != 2) {
            field_e = (DomainValidationStatus) null;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) var2_ref), "jr.D(" + param0 + ',' + param1 + ')');
        }
    }

    public static void clearStaticReferences(byte param0) {
        field_e = null;
        if (param0 > -55) {
          PcmOutputWorker.clearStaticReferences((byte) 3);
        }
        field_f = null;
    }

    final static void layoutLobbyAndGamePanels(int param0) {
        DraggableWidgetContainer.field_G = SoftwareRasterizer.field_e;
        PasswordFieldStyle.field_D = SoftwareRasterizer.field_j;
        CachedNoisePermutation.layoutSlidingLobbyPanels(202);
        ShapeDrawingTextureFilter.field_D.layoutLobbyTabsAndLists(0, 14017, LobbyLayoutAndPacketState.field_h.field_Fb, 0, -2 + (-40 + LobbyLayoutAndPacketState.field_h.field_db));
        LoginFlowResources.field_c.setBoundsAndResetScroll(86, MouseWheelInput.field_k.field_Fb, Archive.field_f, 0, 0);
        int var1 = 2 + Archive.field_f;
        BufferedRandomAccessFile.field_j.setBoundsAndResetScroll(94, MouseWheelInput.field_k.field_Fb, MouseWheelInput.field_k.field_db - (MidiPcmStream.field_S ? var1 : 0), !MidiPcmStream.field_S ? 0 : var1, 0);
        PauseMenuResources.layoutPauseMenuPanels((byte) -52);
        DirectByteStorage.field_j.setBoundsAndResetScroll(123, LobbyLayoutAndPacketState.field_h.field_Fb, 40, LobbyLayoutAndPacketState.field_h.field_db - 40, 0);
        EmailLocalPartValidation.field_s.setBoundsAndResetScroll(121, QuickChatCategoryDefinition.field_A.field_Fb, 30, 0, 0);
        LobbyTabAndPlayerListState.field_b.setBoundsAndResetScroll(115, QuickChatCategoryDefinition.field_A.field_Fb, -30 + (-2 + QuickChatCategoryDefinition.field_A.field_db - 40), 30, 0);
        PauseMenuResources.field_a.setBoundsAndResetScroll(72, 68, 30, 5, 5);
        ColorImageRowEntry.field_n.setBoundsAndResetScroll(82, 78, 30, 5, 75);
        QuickChatParameterType.field_f.setBoundsAndResetScroll(73, 48, 30, 5, 155);
        int var2 = 52 / ((param0 - 27) / 42);
        GamePanelPresentation.field_b.setBoundsAndResetScroll(78, 48, 30, 5, 205);
        int var3 = !MidiPcmStream.field_S ? 200 : 250;
        SocialListPlayerRow.field_Nb.setBoundsAndResetScroll(98, 363 - var3, 30, 5, var3 + 5);
        MouseInputHandler.field_b.setBoundsAndResetScroll(72, -365 + (-5 + (QuickChatCategoryDefinition.field_A.field_Fb - 5)), 30, 5, 370);
        CachedArchiveSource.field_v.setScrollPaneBounds(37, 2, GrowableIntArray.field_k, -5 + (LobbyTabAndPlayerListState.field_b.field_db - 5 - 32), 5, LobbyTabAndPlayerListState.field_b.field_Fb - 10, 3124);
        int var4 = (QuickChatCategoryDefinition.field_A.field_Fb + 2) / 2;
        PlayerContextMenu.field_h.setBoundsAndResetScroll(125, -2 + var4, 40, -40 + QuickChatCategoryDefinition.field_A.field_db, 0);
        if (!MidiPcmStream.field_S) {
          var4 = 0;
        }
        FixedCapacityNodeCache.field_f.setBoundsAndResetScroll(74, QuickChatCategoryDefinition.field_A.field_Fb - var4, 40, -40 + QuickChatCategoryDefinition.field_A.field_db, var4);
    }

    PcmOutputWorker() {
        this.field_d = new AudioOutput[2];
        this.field_a = false;
        this.field_b = false;
    }

    static {
        field_e = new DomainValidationStatus();
    }
}
