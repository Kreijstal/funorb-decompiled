/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class GameSocketAndScoreSupport {
    static String[] field_a;
    static int[][] field_c;
    static int[] field_b;

    final static void recordProgressScoreDelta(int param0, int param1, int param2) {
        int var3 = param1;
        IsaacPacketBuffer.field_x = IsaacPacketBuffer.field_x + var3;
        if (!PasswordValidator.field_p) {
          DequeWidgetContainer.field_B.addLast(new LevelResultSubmission(param0, var3, LoginAndClientSupport.field_d, HighscoreQuery.field_z, IsaacPacketBuffer.field_x, GameScreen.field_c + ArchiveIndex.field_o), -66);
        }
        GameScreen.field_c = GameScreen.field_c + var3;
        if (param2 == -7756) {
          return;
        }
        field_b = (int[]) null;
    }

    final static void openAppletRelativePage(String param0, java.applet.Applet param1, byte param2) {
        try {
          java.net.URL var3 = null;
          Exception var3_ref = null;
          RuntimeException var3_ref2 = null;
          RuntimeException stackIn_8_0 = null;
          StringBuilder stackIn_8_1 = null;
          String stackIn_9_2 = null;
          StringBuilder stackIn_11_1 = null;
          String stackIn_12_2 = null;
          Throwable decompiledCaughtException = null;
          try {
            try {
              var3 = new java.net.URL(param1.getCodeBase(), param0);
              if (param2 != 43) {
                field_a = (String[]) null;
              }
              var3 = CheckboxRenderer.applySessionOverridesToUrl(var3, param2 ^ -44, param1);
              SoundCache.openExternalUrl(param1, true, -107, var3.toString());
              return;
            } catch (java.lang.Exception decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var3_ref = (Exception) (Object) decompiledCaughtException;
              var3_ref.printStackTrace();
              return;
            }
          } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var3_ref2 = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_8_0 = var3_ref2;
            stackIn_8_1 = new StringBuilder().append("ob.C(");
            if (param0 == null) {
              stackIn_9_2 = "null";
            } else {
              stackIn_9_2 = "{...}";
            }
            stackIn_11_1 = ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',');
            if (param1 == null) {
              stackIn_12_2 = "null";
            } else {
              stackIn_12_2 = "{...}";
            }
            throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(',').append(param2).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    public static void clearStaticReferences(int param0) {
        field_b = null;
        if (param0 != 887316838) {
          return;
        }
        field_a = null;
        field_c = (int[][]) null;
    }

    final static void closeGameSocket(int param0) {
        if (param0 > -85) {
          return;
        }
        if (MenuFontResources.field_a != null) {
          MenuFontResources.field_a.close((byte) 94);
          MenuFontResources.field_a = null;
        }
    }

    final static void readPackedScoreRow(int param0, PacketBuffer param1) {
        int var2_int = 0;
        int var2_intLifetime1;
        int var2_intLifetime2;
        try {
          TextHotspotBounds.field_j = param1.readUnsignedShort(false) << 5;
          var2_int = param1.readUnsignedByte(-109);
          LogoMeshMaterial.field_e = 1835008 & var2_int << 18;
          if (param0 >= -30) {
            GameSocketAndScoreSupport.recordProgressScoreDelta(127, -50, -88);
          }
          TextHotspotBounds.field_j = TextHotspotBounds.field_j + (var2_int >> 3);
          LogoMeshMaterial.field_e = LogoMeshMaterial.field_e + (param1.readUnsignedShort(false) << 2);
          var2_intLifetime1 = param1.readUnsignedByte(-86);
          LogoMeshMaterial.field_e = LogoMeshMaterial.field_e + (var2_intLifetime1 >> 6);
          RadialSelectorWidget.field_U = var2_intLifetime1 << 15 & 2064384;
          RadialSelectorWidget.field_U = RadialSelectorWidget.field_U + (param1.readUnsignedByte(-126) << 7);
          var2_intLifetime2 = param1.readUnsignedByte(-123);
          StandardContentDialog.field_sb = var2_intLifetime2 << 16 & 65536;
          RadialSelectorWidget.field_U = RadialSelectorWidget.field_U + (var2_intLifetime2 >> 1);
          StandardContentDialog.field_sb = StandardContentDialog.field_sb + param1.readUnsignedShort(false);
        } catch (RuntimeException runtimeException) {
          throw LocalizedClientText.wrapException((Throwable) ((Object) runtimeException), "ob.B(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_a = new String[]{"Connecting to update server", "Verbinde mit Aktualisierungsserver", "Connexion au serveur de mise à jour", "Conectando ao servidor de atualização", "Met updateserver verbinden", "Connecting to update server (untranslated)"};
        field_b = new int[]{6, 433, 180, 39};
        field_c = new int[10][2];
    }
}
