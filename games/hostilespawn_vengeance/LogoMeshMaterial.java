/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LogoMeshMaterial {
    static DisplayModeEnumerator field_d;
    static String field_c;
    int field_i;
    static String field_g;
    static int field_e;
    static String field_a;
    static String field_j;
    static String[] field_f;
    static RgbSprite field_h;
    static String field_b;

    public static void clearStaticReferences(boolean param0) {
        field_a = null;
        field_f = null;
        field_g = null;
        field_c = null;
        field_d = null;
        if (param0) {
          field_b = null;
          field_j = null;
          field_h = null;
          return;
        }
    }

    final static void updateLinkedEntityMovement(GridPoint param0, GridPoint param1, int param2, int param3) {
        RuntimeException var4 = null;
        RuntimeException stackIn_12_0 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (!ActiveMissionAndAudioState.field_g.suppressSpecialEntityUpdates((byte) -117)) {
            EntityMovementAndScoreRequests.updateMissionEntityMovement(-114, param2, param0, param1);
            AchievementNotification.updateSegmentedEnemyChain(param3 - 19706);
            if (null != PacketBuffer.field_p[0] &&
              8 == PacketBuffer.field_p[0].field_i &&
              PacketBuffer.field_p[0].field_I > 0) {
              if (!PacketBuffer.field_p[0].field_n) {
                MissionSelectAndCp1252Support.field_b = 180;
              } else {
                MissionSelectAndCp1252Support.field_b = 256;
              }
            }
          }
          if (param3 == 0) {
            return;
          }
          LogoMeshMaterial.clearStaticReferences(true);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_12_0 = var4;
          stackIn_12_1 = new StringBuilder().append("u.B(");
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
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    final static void spawnRadialEffects(int param0, GridPoint param1, boolean param2, int param3, SubtilePosition param4, int param5) {
        int var8 = 0;
        int var6_int = 0;
        RuntimeException var6 = null;
        int var7 = 0;
        int var9 = 0;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        var9 = HostileSpawn.field_I ? 1 : 0;
        try {
          var6_int = 256 / param3;
          var7 = (int)((double)var6_int * Math.random());
          for (var8 = 0; var8 < 256; var8 = var8 + var6_int) {
            AlphaWidgetContainer.field_F[LoginPanelAndScoreState.field_c].field_c = (double)(var7 + var8);
            AlphaWidgetContainer.field_F[LoginPanelAndScoreState.field_c].field_j.copyCoordinatesFrom((byte) 46, param1);
            AlphaWidgetContainer.field_F[LoginPanelAndScoreState.field_c].field_l.copyFrom(param4, -28860);
            AlphaWidgetContainer.field_F[LoginPanelAndScoreState.field_c].field_l.offsetAlongHeading(12.0, (double)var8, 118);
            AlphaWidgetContainer.field_F[LoginPanelAndScoreState.field_c].normalizeSubtilePosition((byte) 117);
            AlphaWidgetContainer.field_F[LoginPanelAndScoreState.field_c].field_e = 0;
            AlphaWidgetContainer.field_F[LoginPanelAndScoreState.field_c].field_h = 0;
            AlphaWidgetContainer.field_F[LoginPanelAndScoreState.field_c].field_i = param5;
            LoginPanelAndScoreState.field_c = LoginPanelAndScoreState.field_c + 1;
            AlphaWidgetContainer.field_F[LoginPanelAndScoreState.field_c].field_c = (double)(var8 + var7);
            AlphaWidgetContainer.field_F[LoginPanelAndScoreState.field_c].field_j.copyCoordinatesFrom((byte) 46, param1);
            AlphaWidgetContainer.field_F[LoginPanelAndScoreState.field_c].field_l.copyFrom(param4, -28860);
            AlphaWidgetContainer.field_F[LoginPanelAndScoreState.field_c].field_l.offsetAlongHeading(12.0, (double)var8, 126);
            AlphaWidgetContainer.field_F[LoginPanelAndScoreState.field_c].normalizeSubtilePosition((byte) 117);
            AlphaWidgetContainer.field_F[LoginPanelAndScoreState.field_c].field_e = 0;
            AlphaWidgetContainer.field_F[LoginPanelAndScoreState.field_c].field_h = 0;
            AlphaWidgetContainer.field_F[LoginPanelAndScoreState.field_c].field_i = param0;
            LoginPanelAndScoreState.field_c = LoginPanelAndScoreState.field_c + 1;
          }
          if (param2) {
            return;
          }
          LogoMeshMaterial.clearStaticReferences(true);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_9_0 = var6;
          stackIn_9_1 = new StringBuilder().append("u.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          stackIn_12_1 = ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',').append(param5).append(')').toString());
        }
    }

    static {
        field_c = "Opens the pause console, which also provides you with a map.";
        field_d = new DisplayModeEnumerator();
        field_g = "Enter the name you'd prefer. This is the name displayed to other players.";
        RgbSprite discarded$0 = new RgbSprite(640, 480);
        field_a = "Create a free account to start using this feature";
        field_e = 0;
        field_b = "More eggs. I might have to do something about these.";
    }
}
