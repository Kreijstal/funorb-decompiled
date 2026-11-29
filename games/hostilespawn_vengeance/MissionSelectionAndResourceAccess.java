/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MissionSelectionAndResourceAccess {
    static String field_a;
    static RgbSprite field_d;
    static int field_c;
    static int field_b;

    public static void clearStaticReferences(int param0) {
        field_a = null;
        if (param0 != 719371458) {
          field_d = (RgbSprite) null;
          field_d = null;
          return;
        }
        field_d = null;
    }

    final static void setStrokeClipBounds(int param0, int param1, int param2, int param3, int param4, int param5, int param6) {
        int stackIn_3_0 = 0;
        int stackIn_6_0 = 0;
        int stackIn_9_0 = 0;
        int stackIn_12_0 = 0;
        PendingBinarySubmission.field_q = param5;
        MissionMapEditor.field_e = param3;
        EntityTypeAndRenderSupport.field_f = param6;
        PositionalAmbientSoundLoop.field_n = param4;
        if (-param2 + MissionMapEditor.field_e > -param1 + PositionalAmbientSoundLoop.field_n) {
          stackIn_3_0 = -param1 + PositionalAmbientSoundLoop.field_n;
        } else {
          stackIn_3_0 = MissionMapEditor.field_e - param2;
        }
        MissionTextPrompt.field_g = stackIn_3_0;
        if (PendingBinarySubmission.field_q + param1 <= param2 + EntityTypeAndRenderSupport.field_f) {
          stackIn_6_0 = param2 + EntityTypeAndRenderSupport.field_f;
        } else {
          stackIn_6_0 = PendingBinarySubmission.field_q + param1;
        }
        DefaultTextWidgetRenderer.field_r = stackIn_6_0;
        if (PositionalAmbientSoundLoop.field_n + param1 <= param2 + MissionMapEditor.field_e) {
          stackIn_9_0 = param2 + MissionMapEditor.field_e;
        } else {
          stackIn_9_0 = param1 + PositionalAmbientSoundLoop.field_n;
        }
        BufferedRandomAccessFile.field_p = stackIn_9_0;
        if (-param1 + PendingBinarySubmission.field_q >= EntityTypeAndRenderSupport.field_f - param2) {
          stackIn_12_0 = -param2 + EntityTypeAndRenderSupport.field_f;
        } else {
          stackIn_12_0 = PendingBinarySubmission.field_q - param1;
        }
        PlanetsideMissionScript.field_m = stackIn_12_0;
        if (SoftwareRasterizer.field_j << 2 > MissionTextPrompt.field_g) {
          if (SoftwareRasterizer.field_j << 2 > BufferedRandomAccessFile.field_p) {
            BufferedRandomAccessFile.field_p = SoftwareRasterizer.field_j << 2;
          }
          MissionTextPrompt.field_g = SoftwareRasterizer.field_j << 2;
        }
        if (BufferedRandomAccessFile.field_p > SoftwareRasterizer.field_a << 2) {
          BufferedRandomAccessFile.field_p = SoftwareRasterizer.field_a << 2;
          if (MissionTextPrompt.field_g > SoftwareRasterizer.field_a << 2) {
            MissionTextPrompt.field_g = SoftwareRasterizer.field_a << 2;
          }
        }
        if (SoftwareRasterizer.field_b << 2 > PlanetsideMissionScript.field_m) {
          if (DefaultTextWidgetRenderer.field_r < SoftwareRasterizer.field_b << 2) {
            DefaultTextWidgetRenderer.field_r = SoftwareRasterizer.field_b << 2;
          }
          PlanetsideMissionScript.field_m = SoftwareRasterizer.field_b << 2;
        }
        if (param0 != -19104) {
          return;
        }
        if (DefaultTextWidgetRenderer.field_r > SoftwareRasterizer.field_l << 2) {
          if (SoftwareRasterizer.field_l << 2 < PlanetsideMissionScript.field_m) {
            PlanetsideMissionScript.field_m = SoftwareRasterizer.field_l << 2;
          }
          DefaultTextWidgetRenderer.field_r = SoftwareRasterizer.field_l << 2;
        }
    }

    final static void writeLeaderboardRequest(int param0, PendingHighscoreLookup param1, int param2) {
        CipherPacketBuffer var3 = null;
        try {
          var3 = AccountRequestIdentifier.field_b;
          var3.writeCipheredByte(19319, param0);
          if (param2 != 746037954) {
            MissionSelectionAndResourceAccess.clearStaticReferences(40);
          }
          var3.writeByte(103, 5);
          var3.writeByte(122, 0);
          var3.writeShort((byte) -118, param1.field_j);
          var3.writeByte(param2 - 746037849, param1.field_q);
          var3.writeByte(80, param1.field_h);
        } catch (RuntimeException runtimeException) {
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) runtimeException), "rl.B(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    final static boolean decodeSpriteSheetFromArchive(int param0, ResourceArchive param1, int param2, int param3) {
        byte[] var4 = null;
        RuntimeException var4_ref = null;
        PendingHighscoreLookup var5 = null;
        byte[] var6 = null;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != 2884) {
            var5 = (PendingHighscoreLookup) null;
            MissionSelectionAndResourceAccess.writeLeaderboardRequest(79, (PendingHighscoreLookup) null, 36);
          }
          var6 = param1.getFile(false, param3, param2);
          var4 = var6;
          if (var6 == null) {
            return false;
          }
          FullscreenStatusDialog.decodeIndexedSpriteSheet(-26869, var6);
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4_ref = decompiledCaughtException;
          stackIn_9_0 = var4_ref;
          stackIn_9_1 = new StringBuilder().append("rl.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    static {
        field_a = "Use the function<nbsp>keys or ctrl<nbsp>+<nbsp>number to<nbsp>select your secondary weapon, or right-click on the weapon in your HUD.";
        field_c = 0;
    }
}
