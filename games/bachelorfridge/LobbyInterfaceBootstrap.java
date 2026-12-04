/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LobbyInterfaceBootstrap {
    final static void initializeLobbyInterface(IndexedSprite[] param0, int param1, ResourceArchive param2, String[][] param3, String[] param4, String[][] param5, boolean param6, Sprite[][] param7, String[] param8, boolean param9, ResourceArchive param10, int[] param11, int param12, byte[] param13, int[] param14, String[] param15, ResourceArchive param16, Sprite[][] param17, byte[] param18, int param19) {
        Sprite[][] stackIn_4_0;
        int stackIn_4_1;
        ResourceArchive stackIn_4_2;
        int stackIn_4_3;
        String[] stackIn_4_4;
        byte[] stackIn_4_5;
        byte[] stackIn_4_6;
        String[][] stackIn_4_7;
        String[] stackIn_4_8;
        boolean stackIn_5_9;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        StringBuilder stackIn_18_1 = null;
        String stackIn_19_2 = null;
        StringBuilder stackIn_21_1 = null;
        String stackIn_22_2 = null;
        StringBuilder stackIn_24_1 = null;
        String stackIn_25_2 = null;
        StringBuilder stackIn_27_1 = null;
        String stackIn_28_2 = null;
        StringBuilder stackIn_30_1 = null;
        String stackIn_31_2 = null;
        StringBuilder stackIn_33_1 = null;
        String stackIn_34_2 = null;
        StringBuilder stackIn_36_1 = null;
        String stackIn_37_2 = null;
        StringBuilder stackIn_39_1 = null;
        String stackIn_40_2 = null;
        StringBuilder stackIn_42_1 = null;
        String stackIn_43_2 = null;
        StringBuilder stackIn_45_1 = null;
        String stackIn_46_2 = null;
        StringBuilder stackIn_48_1 = null;
        String stackIn_49_2 = null;
        StringBuilder stackIn_51_1 = null;
        String stackIn_52_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var20 = null;
        try {
          GasCloudAnimation.loadLobbyInterfaceArtwork(30869, param0, param16, param2, param14);
          AirstrikeSpecial.initializeLobbyRosterWidgets(-12238, param16);
          if (param9) {
            return;
          }
          stackIn_4_0 = (Sprite[][]) (param17);
          stackIn_4_1 = param1;
          stackIn_4_2 = (ResourceArchive) (param16);
          stackIn_4_3 = param12;
          stackIn_4_4 = (String[]) (param8);
          stackIn_4_5 = (byte[]) (param13);
          stackIn_4_6 = (byte[]) (param18);
          stackIn_4_7 = (String[][]) (param5);
          stackIn_4_8 = (String[]) (param15);
          stackIn_5_9 = !(param9);
          LobbyActionMenu.configureLobbyScreens(stackIn_4_0, stackIn_4_1, stackIn_4_2, stackIn_4_3, stackIn_4_4, stackIn_4_5, stackIn_4_6, stackIn_4_7, stackIn_4_8, stackIn_5_9, param19, param4, param7, param11, param3);
          RefreshingAnimation.initializeLobbyChatResources(param10, true, param6, param16);
          RageSpecial.initializeReportReasonLabels((byte) 13);
          ManifestFileEntry.initializeLobbyTabContents(2048);
          CreatureStatusVisual.updateChatPanelTransition((byte) 124);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var20 = decompiledCaughtException;
          stackIn_9_0 = var20;
          stackIn_9_1 = new StringBuilder().append("ei.A(");
          if (param0 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          stackIn_12_1 = ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          stackIn_15_1 = ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',');
          if (param3 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          stackIn_18_1 = ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',');
          if (param4 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          stackIn_21_1 = ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(',');
          if (param5 == null) {
            stackIn_22_2 = "null";
          } else {
            stackIn_22_2 = "{...}";
          }
          stackIn_24_1 = ((StringBuilder) (Object) stackIn_21_1).append(stackIn_22_2).append(',').append(param6).append(',');
          if (param7 == null) {
            stackIn_25_2 = "null";
          } else {
            stackIn_25_2 = "{...}";
          }
          stackIn_27_1 = ((StringBuilder) (Object) stackIn_24_1).append(stackIn_25_2).append(',');
          if (param8 == null) {
            stackIn_28_2 = "null";
          } else {
            stackIn_28_2 = "{...}";
          }
          stackIn_30_1 = ((StringBuilder) (Object) stackIn_27_1).append(stackIn_28_2).append(',').append(param9).append(',');
          if (param10 == null) {
            stackIn_31_2 = "null";
          } else {
            stackIn_31_2 = "{...}";
          }
          stackIn_33_1 = ((StringBuilder) (Object) stackIn_30_1).append(stackIn_31_2).append(',');
          if (param11 == null) {
            stackIn_34_2 = "null";
          } else {
            stackIn_34_2 = "{...}";
          }
          stackIn_36_1 = ((StringBuilder) (Object) stackIn_33_1).append(stackIn_34_2).append(',').append(param12).append(',');
          if (param13 == null) {
            stackIn_37_2 = "null";
          } else {
            stackIn_37_2 = "{...}";
          }
          stackIn_39_1 = ((StringBuilder) (Object) stackIn_36_1).append(stackIn_37_2).append(',');
          if (param14 == null) {
            stackIn_40_2 = "null";
          } else {
            stackIn_40_2 = "{...}";
          }
          stackIn_42_1 = ((StringBuilder) (Object) stackIn_39_1).append(stackIn_40_2).append(',');
          if (param15 == null) {
            stackIn_43_2 = "null";
          } else {
            stackIn_43_2 = "{...}";
          }
          stackIn_45_1 = ((StringBuilder) (Object) stackIn_42_1).append(stackIn_43_2).append(',');
          if (param16 == null) {
            stackIn_46_2 = "null";
          } else {
            stackIn_46_2 = "{...}";
          }
          stackIn_48_1 = ((StringBuilder) (Object) stackIn_45_1).append(stackIn_46_2).append(',');
          if (param17 == null) {
            stackIn_49_2 = "null";
          } else {
            stackIn_49_2 = "{...}";
          }
          stackIn_51_1 = ((StringBuilder) (Object) stackIn_48_1).append(stackIn_49_2).append(',');
          if (param18 == null) {
            stackIn_52_2 = "null";
          } else {
            stackIn_52_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_51_1).append(stackIn_52_2).append(',').append(param19).append(')').toString());
        }
    }

    final static void writeChatFilterRequest(int param0, int param1) {
        BitPacketBuffer var2 = StandardContentDialog.field_fb;
        var2.writeCipheredByte(param1, (byte) 122);
        var2.writeByte(2, 0);
        var2.writeByte(param0, 0);
        var2.writeByte(DamageAmountLabelState.packChatFilterSettings(false), 0);
    }

    final static void advanceStartupLogoFrame(byte param0) {
        if (-CreatureHitFlashAnimation.field_l + 0 == WhirlpoolDigest.field_d) {
          WhirlpoolDigest.field_d = WhirlpoolDigest.field_d + 1;
          if (param0 == -34) {
            return;
          }
          LobbyInterfaceBootstrap.writeChatFilterRequest(126, 17);
          return;
        }
        if (WhirlpoolDigest.field_d != -CreatureHitFlashAnimation.field_l + 250) {
          WhirlpoolDigest.field_d = WhirlpoolDigest.field_d + 1;
          if (param0 == -34) {
            return;
          }
          LobbyInterfaceBootstrap.writeChatFilterRequest(126, 17);
          return;
        }
        WhirlpoolDigest.field_d = WhirlpoolDigest.field_d + 1;
        if (param0 == -34) {
          return;
        }
        LobbyInterfaceBootstrap.writeChatFilterRequest(126, 17);
    }

    static {
    }
}
