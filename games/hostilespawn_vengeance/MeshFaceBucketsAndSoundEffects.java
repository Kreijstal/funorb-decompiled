/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MeshFaceBucketsAndSoundEffects {
    static MouseInput field_b;
    static String field_e;
    static PcmSample[] field_c;
    static String field_d;
    static RgbSprite field_a;

    public static void clearStaticReferences(byte param0) {
        field_a = null;
        field_d = null;
        field_e = null;
        field_b = null;
        field_c = null;
        if (param0 == 89) {
          return;
        }
        MeshFaceBucketsAndSoundEffects.clearStaticReferences((byte) 73);
    }

    final static void groupFacesByPriority(int[] param0, int param1, int param2, byte[] param3, int param4) {
        int incrementValue$0 = 0;
        int incrementValue$1 = 0;
        byte dupTemp$2 = 0;
        int dupTemp$3 = 0;
        RuntimeException stackIn_12_0 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var5_int = 0;
        RuntimeException var5 = null;
        int var6 = 0;
        int var7 = 0;
        var7 = HostileSpawn.field_I ? 1 : 0;
        try {
          var5_int = 0;
          while (true) {
            if (AudioChannelLevels.field_a.length <= var5_int) {
              if (param4 == 8965) {
                return;
              }
              field_c = (PcmSample[]) null;
              return;
            }
            param1 = AudioChannelLevels.field_a[var5_int];
            var6 = var5_int << 4;
            while (true) {
              incrementValue$0 = param1;
              param1--;
              if (incrementValue$0 == 0) {
                var5_int++;
                break;
              }
              incrementValue$1 = var6;
              var6++;
              param2 = AchievementPagesAndMeshScratch.field_d[incrementValue$1];
              dupTemp$2 = param3[param2];
              dupTemp$3 = param0[dupTemp$2];
              param0[dupTemp$2] = dupTemp$3 + 1;
              AchievementPagesAndMeshScratch.field_d[dupTemp$3] = param2;
            }
          }
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_12_0 = var5;
          stackIn_12_1 = new StringBuilder().append("jc.E(");
          if (param0 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          stackIn_15_1 = ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',').append(param4).append(')').toString());
        }
    }

    final static RgbSprite loadFirstRgbSprite(ResourceArchive param0, int param1, int param2, int param3) {
        RuntimeException var4 = null;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 != 65) {
            field_c = (PcmSample[]) null;
          }
          if (MissionSelectionAndResourceAccess.decodeSpriteSheetFromArchive(2884, param0, param3, param2)) {
            return LabeledCheckboxRenderer.buildFirstDecodedRgbSprite(-58);
          }
          return null;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_8_0 = var4;
          stackIn_8_1 = new StringBuilder().append("jc.D(");
          if (param0 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    final static void compactFaceDepthBuckets(int param0) {
        int var1_int = 0;
        int var2 = 0;
        int var3 = 0;
        int var4 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        var4 = HostileSpawn.field_I ? 1 : 0;
        try {
          var1_int = AudioChannelLevels.field_a[0];
          var2 = 1;
          if (param0 >= -94) {
            field_c = (PcmSample[]) null;
          }
          while (AudioChannelLevels.field_a.length > var2) {
            var3 = AudioChannelLevels.field_a[var2];
            ArrayBlockSupport.copyIntRange(AchievementPagesAndMeshScratch.field_d, var2 << 4, AchievementPagesAndMeshScratch.field_d, var1_int, var3);
            var1_int = var1_int + var3;
            var2++;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) var1), "jc.A(" + param0 + ')');
        }
    }

    final static AccountServiceResult pollAccountCreationResult(boolean param0) {
        if (DropTargetWidgetContainer.field_I == MembershipExpansionPanel.field_q) {
          throw new IllegalStateException();
        }
        if (param0) {
          field_a = (RgbSprite) null;
          if (DropTargetWidgetContainer.field_I == BoundedRandomAccessFile.field_b) {
            DropTargetWidgetContainer.field_I = MembershipExpansionPanel.field_q;
            return ValidationStatusIcon.field_H;
          }
          return null;
        }
        if (DropTargetWidgetContainer.field_I == BoundedRandomAccessFile.field_b) {
          DropTargetWidgetContainer.field_I = MembershipExpansionPanel.field_q;
          return ValidationStatusIcon.field_H;
        }
        return null;
    }

    static {
        field_e = "This password contains your Player Name, and would be easy to guess";
        field_d = "If you do nothing the game will revert to normal view in <%0> seconds.";
        field_c = new PcmSample[65];
        field_b = new MouseInput();
    }
}
