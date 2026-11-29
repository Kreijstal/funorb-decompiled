/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class HudTextAndScoreLookupSupport {
    static RgbSprite field_c;
    static int field_a;
    static RawPcmStream field_b;
    static byte[] field_d;

    final static int countSetBits(int[] param0, byte param1) {
        int var3 = 0;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var4 = 0;
        int stackIn_7_0 = 0;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        var4 = HostileSpawn.field_I ? 1 : 0;
        try {
          var2_int = 0;
          for (var3 = 0; var3 < param0.length; var3++) {
            var2_int = var2_int + LockdownMissionScript.countSetBits((byte) -19, param0[var3]);
          }
          if (param1 != 19) {
            field_d = (byte[]) null;
          }
          stackIn_7_0 = var2_int;
          return stackIn_7_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_10_0 = var2;
          stackIn_10_1 = new StringBuilder().append("ec.E(");
          if (param0 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param1).append(')').toString());
        }
    }

    final static void drawRightAlignedFixedAdvanceText(int param0, int param1, boolean param2, BitmapFont param3, int param4, int param5, String param6) {
        int var7_int = 0;
        int var8 = 0;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        StringBuilder stackIn_11_1 = null;
        String stackIn_12_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var7 = null;
        var8 = HostileSpawn.field_I ? 1 : 0;
        try {
          var7_int = -1 + param6.length();
          if (param2) {
            return;
          }
          while (var7_int >= 0) {
            param4 = param4 - param0;
            param3.drawCharacter(param6.charAt(var7_int), param4, param1, param5);
            var7_int--;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7 = decompiledCaughtException;
          stackIn_8_0 = var7;
          stackIn_8_1 = new StringBuilder().append("ec.A(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          stackIn_11_1 = ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param4).append(',').append(param5).append(',');
          if (param6 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(')').toString());
        }
    }

    final static void setAlternateMovementKeys(byte param0, boolean param1) {
        SavedRasterState.field_q = param1 ? true : false;
        if (param0 != -123) {
          return;
        }
        if (!SavedRasterState.field_q) {
          FullscreenStatusDialog.field_fb = ResourceArchive.field_b;
          DualLinkNodeDeque.field_b = 97;
          BitWidthAndAppletSessionSupport.field_a = MenuSelectionInput.field_i;
          VerticalScrollbar.field_Jb = 99;
          AccountSessionSnapshot.field_q = 98;
          TextIdentifierCredentials.field_g = MissionScript.field_c;
          StatefulWidgetRenderer.field_v = 96;
          VerticalScrollbar.field_Ob = PendingBinarySubmission.field_h;
        } else {
          FullscreenStatusDialog.field_fb = 99;
          TextIdentifierCredentials.field_g = 98;
          BitWidthAndAppletSessionSupport.field_a = 96;
          VerticalScrollbar.field_Ob = 97;
          AccountSessionSnapshot.field_q = MissionScript.field_c;
          VerticalScrollbar.field_Jb = ResourceArchive.field_b;
          StatefulWidgetRenderer.field_v = MenuSelectionInput.field_i;
          DualLinkNodeDeque.field_b = PendingBinarySubmission.field_h;
        }
    }

    final static PendingAchievementScoreLookup queueScoreLookup(int param0, int param1, boolean param2, int param3, int param4, int param5, int param6, int param7) {
        PendingAchievementScoreLookup var8 = new PendingAchievementScoreLookup(param7, param5, param6, param0, param4, param1);
        SocketArchiveNetworkClient.field_x.addLast(var8, 119);
        MouseInput.writeAchievementScoreLookup(param3, 2, var8);
        if (!param2) {
          field_d = (byte[]) null;
        }
        return var8;
    }

    public static void clearStaticReferences(int param0) {
        field_d = null;
        field_b = null;
        field_c = null;
        if (param0 != 99) {
          field_c = (RgbSprite) null;
        }
    }

    final static void clearDeclaredStaticReferences(int param0) {
        if (param0 != -21931) {
          field_b = (RawPcmStream) null;
        }
    }

    static {
        field_a = 0;
        field_b = null;
        field_d = new byte[520];
    }

    /* Full JVM integer arguments; original narrow signature preserved. */
    final static void setAlternateMovementKeysWithIntGuard(int param0, boolean param1) {
        SavedRasterState.field_q = param1 ? true : false;
        if (param0 != -123) {
          return;
        }
        if (!SavedRasterState.field_q) {
          FullscreenStatusDialog.field_fb = ResourceArchive.field_b;
          DualLinkNodeDeque.field_b = 97;
          BitWidthAndAppletSessionSupport.field_a = MenuSelectionInput.field_i;
          VerticalScrollbar.field_Jb = 99;
          AccountSessionSnapshot.field_q = 98;
          TextIdentifierCredentials.field_g = MissionScript.field_c;
          StatefulWidgetRenderer.field_v = 96;
          VerticalScrollbar.field_Ob = PendingBinarySubmission.field_h;
        } else {
          FullscreenStatusDialog.field_fb = 99;
          TextIdentifierCredentials.field_g = 98;
          BitWidthAndAppletSessionSupport.field_a = 96;
          VerticalScrollbar.field_Ob = 97;
          AccountSessionSnapshot.field_q = MissionScript.field_c;
          VerticalScrollbar.field_Jb = ResourceArchive.field_b;
          StatefulWidgetRenderer.field_v = MenuSelectionInput.field_i;
          DualLinkNodeDeque.field_b = PendingBinarySubmission.field_h;
        }
    }
}
