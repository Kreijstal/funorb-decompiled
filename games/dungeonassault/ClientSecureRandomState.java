/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ClientSecureRandomState {
    static ConnectionStage field_d;
    static byte[][] field_c;
    static String[] field_b;
    static String field_a;
    static java.security.SecureRandom field_g;
    static String[] field_f;
    static String field_h;
    static int[] field_e;

    final static boolean isAllowedAsciiDisplayNameCharacter(char param0, byte param1) {
        if (Character.isISOControl(param0)) {
          return false;
        }
        if (MultiStateSpriteButton.isAsciiLetterOrDigit(-111, param0)) {
          return true;
        }
        if (param0 != 45 &&
          param0 != 160 &&
          param0 != 32 &&
          param0 != 95) {
          if (param1 < -102) {
            return false;
          }
          field_f = (String[]) null;
          return false;
        }
        return true;
    }

    final static void drawBeveledPanelBorder(int param0, int param1, byte param2, int param3, int param4, int[][] param5, int param6) {
        int var7_int = 0;
        int var8 = 0;
        RuntimeException stackIn_12_0 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var7 = null;
        int var7_intLifetime1;
        var8 = DungeonAssault.field_K;
        try {
          NormalMappedRenderTargetStack.pushColorRenderTarget(NormalMappedRenderTargetStack.field_l);
          if (param2 != 108) {
            return;
          }
          for (var7_int = 0; var7_int < param5.length / param0 + 1; var7_int++) {
            SoftwareRasterizer.drawHorizontalLine(-1 + (-var7_int + param3), param6 - (1 + var7_int), param1 + 2 * var7_int + 2, 59416);
            SoftwareRasterizer.drawVerticalLine(param3 + (-var7_int - 1), param6 - var7_int, param4 + var7_int * 2, 15204376);
            SoftwareRasterizer.drawHorizontalLine(-1 + (param3 - var7_int), param4 + (param6 + var7_int), 2 + (param1 + var7_int * 2), 6168);
            SoftwareRasterizer.drawVerticalLine(var7_int + param3 + param1, -var7_int + param6, 2 * var7_int + param4, 1572888);
          }
          NormalMappedRenderTargetStack.restoreRenderTarget();
          var7_intLifetime1 = 0;
          while (var7_intLifetime1 < param5.length) {
            ProceduralTextureGenerator.drawHorizontalNoiseLine(-1 + param3, param6 - 1, 2 + param1, param5[var7_intLifetime1]);
            ProceduralTextureGenerator.drawVerticalNoiseLine(-1 + param3, param6, param4, param5[var7_intLifetime1]);
            ProceduralTextureGenerator.drawHorizontalNoiseLine(param3 - 1, param6 + param4, 2 + param1, param5[var7_intLifetime1]);
            ProceduralTextureGenerator.drawVerticalNoiseLine(param1 + param3, param6, param4, param5[var7_intLifetime1]);
            var7_intLifetime1 = var7_intLifetime1 + param0;
            param6--;
            param4 += 2;
            param3--;
            param1 += 2;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7 = decompiledCaughtException;
          stackIn_12_0 = var7;
          stackIn_12_1 = new StringBuilder().append("rp.D(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',');
          if (param5 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',').append(param6).append(')').toString());
        }
    }

    final static void openAccountNameSelection(byte param0) {
        if (null != IntegerListNode.field_n) {
          IntegerListNode.field_n.closeDialog((byte) 73);
        }
        if (param0 > -33) {
          String var2 = (String) null;
          ClientSecureRandomState.readNamedGameTextBytes((String) null, -9);
        }
        CombatState.field_c = new DisplayNameSelectionPanel();
        GameRequestBuffers.field_a.replaceContent(1, CombatState.field_c);
    }

    final static boolean isDungeonOverviewActionEnabled(int param0, int param1) {
        boolean stackIn_9_0 = false;
        boolean stackIn_15_0 = false;
        if (param0 != 15204376) {
          ClientSecureRandomState.isDungeonOverviewActionEnabled(-31, -32);
        }
        if (4 != param1 &&
          3 != param1) {
          if (22 != param1) {
            if (23 == param1) {
              return MusicPatchEnvelope.field_k;
            }
            return true;
          }
          stackIn_15_0 = (DungeonProfileState.field_d.field_m >= AchievementSubmission.field_o[0]) && (!MusicPatchEnvelope.field_k);
          return stackIn_15_0;
        }
        stackIn_9_0 = (null != DungeonProfileState.field_d) && (DungeonProfileState.field_d.field_K != 0);
        return stackIn_9_0;
    }

    final static byte[] readNamedGameTextBytes(String param0, int param1) {
        RuntimeException var2 = null;
        byte[] stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 < 39) {
            ClientSecureRandomState.drawBeveledPanelBorder(-93, 97, (byte) -14, 21, 98, (int[][]) null, 14);
          }
          stackIn_3_0 = ArchiveNetworkClient.field_b.getFileByName("", param0, (byte) -113);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_6_0 = var2;
          stackIn_6_1 = new StringBuilder().append("rp.E(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(')').toString());
        }
    }

    public static void clearStaticReferences(byte param0) {
        field_g = null;
        field_h = null;
        field_d = null;
        field_f = null;
        if (param0 != -68) {
          ClientSecureRandomState.openAccountNameSelection((byte) 9);
        }
        field_c = (byte[][]) null;
        field_a = null;
        field_b = null;
        field_e = null;
    }

    static {
        field_d = new ConnectionStage();
        field_c = new byte[250][];
        field_b = new String[]{"Gift of the Trees", "Double target <%sneak> in the next room. (Single use)"};
        field_a = "Your <col=FF8000><%0></col> was caught and eaten.";
        field_f = new String[]{"Revive", "Return a killed raider to your stable. (Single use)"};
        field_h = "Members' Benefits";
        field_e = new int[4];
    }
}
