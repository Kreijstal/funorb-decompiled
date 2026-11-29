/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class GameSessionPacketDecoder {
    static String[] field_a;

    public static void clearUpdateConnectionMessages(byte param0) {
        field_a = null;
        if (param0 < 11) {
          GameSessionPacketDecoder.decodeGameSessionPacket(true, (byte) -35);
        }
    }

    final static GameSessionSummary decodeGameSessionPacket(boolean param0, byte param1) {
        boolean stackIn_3_0 = false;
        int stackIn_11_0 = 0;
        int[] stackIn_25_0 = null;
        Throwable decompiledCaughtException = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        Exception var6 = null;
        int var7 = 0;
        BitPacketBuffer var8 = null;
        GameScenarioDefinition var9 = null;
        var7 = Transmogrify.field_A ? 1 : 0;
        var8 = WordLanguage.field_l;
        var3 = var8.readUnsignedByte((byte) 95);
        CheckboxStyle.field_a = 127 & var3;
        stackIn_3_0 = ((128 & var3) != 0);
        ContentTransitionDialog.field_bb = stackIn_3_0;
        FullscreenNoticeType.field_b = var8.readUnsignedByte((byte) 106);
        LetterTile.field_m = var8.readLong((byte) -51);
        if (CheckboxStyle.field_a != 2) {
          ProxyAuthenticationRequiredException.field_b = 0;
          StartupLogoAndArchiveText.field_d = 0;
        } else {
          StartupLogoAndArchiveText.field_d = var8.readUnsignedShort((byte) -108);
          ProxyAuthenticationRequiredException.field_b = var8.readUnsignedMedium((byte) 124);
        }
        if (param1 != 9) {
          GameSessionPacketDecoder.decodeGameSessionPacket(true, (byte) -86);
        }
        stackIn_11_0 = (var8.readUnsignedByte((byte) 92) != 1) ? 0 : 1;
        var4 = stackIn_11_0;
        WidgetStyleNodeBase.field_o = var8.readString(12248);
        if (var4 != 0) {
          MenuPageLayouts.field_i = var8.readString(param1 ^ 12241);
        } else {
          MenuPageLayouts.field_i = WidgetStyleNodeBase.field_o;
        }
        if (CheckboxStyle.field_a == 1) {
          var8.readUnsignedShort((byte) -90);
          var8.readString(12248);
        } else {
          if (CheckboxStyle.field_a == 4) {
            var8.readUnsignedShort((byte) -90);
            var8.readString(12248);
          }
        }
        if (!param0) {
          LogoPoseCalculator.field_c = StartupLogoAndArchiveText.readHuffmanCompressedText(false, 80, var8);
          ContentTransitionDialog.field_T = null;
          return new GameSessionSummary(param0);
        }
        var5 = var8.readUnsignedShort((byte) -110);
        try {
          var9 = DraggableWidgetContainer.field_C.loadScenario(1, var5);
          LogoPoseCalculator.field_c = var9.joinScenarioText((byte) -127);
          if (!MenuPageLayouts.field_i.equals(NodeHashTableIterator.field_a)) {
            stackIn_25_0 = var9.field_m;
          } else {
            stackIn_25_0 = null;
          }
          ContentTransitionDialog.field_T = stackIn_25_0;
        } catch (java.lang.Exception decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = (Exception) (Object) decompiledCaughtException;
          ClientErrorReporter.reportClientError((Throwable) ((Object) var6), -120, "CC1");
          ContentTransitionDialog.field_T = null;
          LogoPoseCalculator.field_c = null;
          return new GameSessionSummary(param0);
        }
        return new GameSessionSummary(param0);
    }

    static {
        field_a = new String[]{"Connecting to update server", "Verbinde mit Aktualisierungsserver", "Connexion au serveur de mise à jour", "Conectando ao servidor de atualização", "Met updateserver verbinden", "Connecting to update server (untranslated)"};
    }
}
