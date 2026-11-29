/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class CampaignSaveQueue {
    static IndexedSprite field_c;
    static IntrusiveDeque field_a;
    static Sprite[] field_f;
    static String field_d;
    static DefaultTextWidgetRenderer field_b;
    static DialogFadePhase field_h;
    static String field_e;
    static int field_g;

    final static IndexedSprite loadNamedIndexedSprite(String param0, byte param1, String param2, Archive param3) {
        int var4_int = 0;
        RuntimeException var4 = null;
        int var5 = 0;
        IndexedSprite stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 != -36) {
            CampaignSaveQueue.isAllowedAccountNameCharacter('ﾓ', (byte) -10);
          }
          var4_int = param3.getGroupIdByName(-1, param2);
          var5 = param3.getFileIdByName(param1 - 90, var4_int, param0);
          stackIn_3_0 = IntrusiveDeque.loadFirstIndexedSpriteById(param3, var5, (byte) 18, var4_int);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_6_0 = var4;
          stackIn_6_1 = new StringBuilder().append("qb.B(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          stackIn_9_1 = ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          stackIn_12_1 = ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',');
          if (param3 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(')').toString());
        }
    }

    public static void clearStaticReferences(int param0) {
        field_d = null;
        if (param0 > -31) {
          return;
        }
        field_b = null;
        field_e = null;
        field_f = null;
        field_a = null;
        field_h = null;
        field_c = null;
    }

    final static boolean isAllowedAccountNameCharacter(char param0, byte param1) {
        if (Character.isISOControl(param0)) {
          return false;
        }
        if (AccountServiceResult.isAsciiLetterOrDigit(75, param0)) {
          return true;
        }
        int var2 = -119 % ((param1 - 0) / 56);
        if (param0 != 45 &&
          160 != param0 &&
          param0 != 32 &&
          param0 != 95) {
          return false;
        }
        return true;
    }

    final static void handleRankingResponsePacket(int param0) {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        int var2 = 0;
        ClientScreenState var3 = null;
        int var4 = 0;
        int var5 = 0;
        int var6_int = 0;
        String[][] var6 = null;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        BitPacketBuffer var13 = null;
        int var14 = 0;
        BitPacketBuffer var15 = null;
        int[][] var19 = null;
        int var6_intLifetime1;
        int var9Lifetime1;
        int var10Lifetime1;
        int var11Lifetime1;
        var12 = Terraphoenix.field_V;
        try {
          if (param0 != 0) {
            return;
          }
          var13 = LevelEditor.field_j;
          var15 = var13;
          var2 = var15.readUnsignedByte(param0 ^ -16384);
          var3 = (ClientScreenState) (MusicPatchPcmStream.field_l.beginBackward(9272));
          while (var3 != null) {
            if (var3.field_o != var2) {
              var3 = (ClientScreenState) (MusicPatchPcmStream.field_l.nextBackward((byte) -119));
              continue;
            }
            break;
          }
          if (var3 == null) {
            WidgetContainer.closeAccountConnection(-17464);
            return;
          }
          var4 = var15.readUnsignedByte(-16384);
          if (var4 != 0) {
            GameApplet.field_k[0] = CheckboxHighlightRenderer.field_f;
            var5 = var3.field_k;
            for (var6_int = 1; var6_int < var4; var6_int++) {
              GameApplet.field_k[var6_int] = var13.readString(param0 - 1);
            }
            AgeValidator.allocateRankingRowBuffers(var4, var5, false);
            for (var6_intLifetime1 = 0; var6_intLifetime1 < var4; var6_intLifetime1++) {
              ScoreSubmission.decodePackedRankingMetrics(-20936, var15);
              if (0 != var6_intLifetime1) {
                BattleMessage.appendRankingRow(var6_intLifetime1, -1, SingleChildWidgetContainer.field_D, NumericNameCredentials.field_j, ChatMessage.field_a, EquipmentCategoryLabels.field_d);
              } else {
                BattleMessage.appendRankingRow(var6_intLifetime1, -1, SingleChildWidgetContainer.field_D, NumericNameCredentials.field_j, ChatMessage.field_a, EquipmentCategoryLabels.field_d);
              }
            }
            ToggleWidget.sortAndLimitRankingRows(param0 + 0, var5);
            var6 = new String[2][var5];
            var19 = new int[2][4 * var5];
            var8 = RasterSnapshotPool.field_b;
            var9 = 0;
            var10 = 0;
            while (var8 > var9) {
              var11 = InstructionPanelArtwork.field_b[var9];
              var6[0][var10] = GameApplet.field_k[var11];
              var19[0][4 * var10] = ClientSharedState.field_c[var11];
              var19[0][var10 * 4 + 1] = EmailValidationError.field_a[var11];
              var19[0][2 + var10 * 4] = EmailValidationError.field_c[var11];
              var19[0][3 + 4 * var10] = ValidationStatusIcon.field_L[var11];
              if (IntegerRecordRequest.matchesLocalDisplayName(122, GameApplet.field_k[var11]) &&
                ValidationStatusIcon.field_L[var11] + EmailValidationError.field_a[var11] + EmailValidationError.field_c[var11] == 0) {
                var6[0][var10] = null;
                var10--;
              }
              var9++;
              var10++;
            }
            var9Lifetime1 = 0;
            var14 = 0;
            var10Lifetime1 = var14;
            while (var8 > var9Lifetime1) {
              var11Lifetime1 = InstructionPanelArtwork.field_b[var9Lifetime1 + var5];
              var6[1][var14] = GameApplet.field_k[var11Lifetime1];
              var19[1][4 * var14] = ClientSharedState.field_c[var11Lifetime1];
              var19[1][1 + var14 * 4] = EmailValidationError.field_a[var11Lifetime1];
              var19[1][2 + var14 * 4] = EmailValidationError.field_c[var11Lifetime1];
              var19[1][3 + var14 * 4] = ValidationStatusIcon.field_L[var11Lifetime1];
              if (IntegerRecordRequest.matchesLocalDisplayName(-88, GameApplet.field_k[var11Lifetime1]) &&
                0 == EmailValidationError.field_c[var11Lifetime1] + (EmailValidationError.field_a[var11Lifetime1] + ValidationStatusIcon.field_L[var11Lifetime1])) {
                var6[1][var14] = null;
                var14--;
              }
              var14++;
              var9Lifetime1++;
            }
            var3.unlink((byte) 12);
            return;
          }
          var3.unlink((byte) 12);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw WeightedObjectCache.wrapException((Throwable) ((Object) var1), "qb.A(" + param0 + ')');
        }
    }

    static {
        field_d = "Music: ";
        field_a = new IntrusiveDeque();
        field_h = new DialogFadePhase();
        field_g = 64;
    }
}
