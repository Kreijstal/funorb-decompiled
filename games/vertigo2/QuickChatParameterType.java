/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class QuickChatParameterType {
    static MenuSelectionCursor field_d;
    int field_e;
    int field_c;
    static int field_a;
    static UiPanel field_f;
    static String field_b;

    final static TextureOperator decodeTextureOperator(byte param0, PacketBuffer param1) {
        int var6 = 0;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        TextureOperator var4 = null;
        int var5 = 0;
        int var7 = 0;
        int var8 = 0;
        TextureOperator stackIn_5_0 = null;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        var8 = Vertigo2.field_L ? 1 : 0;
        try {
          var2_int = -50 % ((-39 - param0) / 41);
          param1.readUnsignedByte(-11);
          var3 = param1.readUnsignedByte(-11);
          var4 = TextureFilterFactory.createTextureFilterByOpcode(-39, var3);
          var4.field_t = param1.readUnsignedByte(-11);
          var5 = param1.readUnsignedByte(-11);
          for (var6 = 0; var6 < var5; var6++) {
            var7 = param1.readUnsignedByte(-11);
            var4.decodeTextureParameter((byte) 110, var7, param1);
          }
          var4.finishTextureConfiguration(-107);
          stackIn_5_0 = var4;
          return stackIn_5_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_8_0 = var2;
          stackIn_8_1 = new StringBuilder().append("ve.C(").append(param0).append(',');
          if (param1 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(')').toString());
        }
    }

    public final String toString() {
        throw new IllegalStateException();
    }

    final static void openLobbyRoomContextMenu(byte param0, LobbyRoom param1, String param2, boolean param3) {
        RuntimeException stackIn_15_0 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        StringBuilder stackIn_18_1 = null;
        String stackIn_19_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var4 = null;
        int var5 = 0;
        int var6 = 0;
        PlayerContextMenu var8 = null;
        String var9 = null;
        PlayerContextMenu var10 = null;
        String var11 = null;
        PlayerContextMenu var12 = null;
        String var13 = null;
        PlayerContextMenu var14 = null;
        try {
          StrongCacheEntry.openClientContextMenu(CachedArchiveSource.field_v, -1, 4462, param1.getLobbyRoomId((byte) -38), (String) null, (int[]) null, param1, 0L, (String) null);
          if (param1.field_kc && (param1.field_xc == 2 ||
            !(HashNoiseTextureFilter.field_z < 2))) {
            var8 = ContactNamePrompt.field_Lb;
            var9 = Vertigo2.substituteIndexedPlaceholders(new String[]{param2}, AccountServiceResult.field_g, param0 - 243);
            var8.field_n.addTextMenuAction(var9, 10, param0 - 117);
          }
          ContactNamePrompt.field_Lb.addLobbyRoomActions(param0 ^ 119);
          if (param3) {
            if (ValidatedTextField.field_Q == ContactNamePrompt.field_Lb.field_j) {
              var12 = ContactNamePrompt.field_Lb;
              var13 = Vertigo2.substituteIndexedPlaceholders(new String[]{param2}, PendingIntegerArrayRequest.field_s, param0 ^ 60);
              var12.field_n.addTextMenuAction(var13, 16, 0);
            } else {
              var10 = ContactNamePrompt.field_Lb;
              var11 = Vertigo2.substituteIndexedPlaceholders(new String[]{param2}, PlayerContextMenuResources.field_f, -113);
              var10.field_n.addTextMenuAction(var11, 15, 0);
            }
          }
          var14 = ContactNamePrompt.field_Lb;
          if (param0 != 117) {
            field_b = (String) null;
          }
          var5 = ModalDialogHost.field_N;
          var6 = MultiplayerLobbyState.field_e;
          var14.field_n.layoutPopupAtAnchor(0, var6, -1220, var5, 0);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_15_0 = var4;
          stackIn_15_1 = new StringBuilder().append("ve.A(").append(param0).append(',');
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
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(',').append(param3).append(')').toString());
        }
    }

    final static boolean updateLobbyModalInput(int param0, int param1, int param2, int param3, boolean param4, int param5, int param6) {
        if (ChatPacketAndOverlaySupport.hasActiveChatOverlay((byte) 45)) {
          BrickPatternTextureFilter.updateContextAndQuickChatMenus(param1, param4, param6, 74);
          if (ContactNamePrompt.field_Lb != null &&
            ContactNamePrompt.field_Lb.dispatchSelectedMenuAction(param2, param4, param6, param5, 2)) {
            param4 = false;
            BirthDateChatEnableForm.closeClientContextMenu(113);
          }
          SpriteWidthsAndLobbySetup.applyContactListPromptAction(param4, (byte) -73, param6);
          IncomingPlayerInputBatch.processAbuseReportDialogResult(param3 ^ -21953, param4, param0);
          param4 = false;
        }
        if (param3 != 21911) {
          QuickChatParameterType.clearStaticReferences((byte) 13);
        }
        return param4;
    }

    QuickChatParameterType(int param0, int param1, int param2, int param3) {
        this.field_e = param0;
        this.field_c = param3;
    }

    public static void clearStaticReferences(byte param0) {
        field_b = null;
        field_f = null;
        field_d = null;
        if (param0 > -124) {
          QuickChatParameterType.clearStaticReferences((byte) -20);
        }
    }

    static {
        field_d = new MenuSelectionCursor(1);
        field_a = 34;
        field_b = "Similar rating";
    }
}
