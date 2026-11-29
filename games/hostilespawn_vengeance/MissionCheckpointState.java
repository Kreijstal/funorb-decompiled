/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MissionCheckpointState {
    static int[] field_i;
    static int field_h;
    static String field_k;
    private int[] field_c;
    static RgbSprite field_e;
    private boolean field_f;
    static RgbSprite[] field_l;
    private int field_a;
    private int field_g;
    private int field_j;
    private int[] field_d;
    private boolean[] field_b;

    final static boolean isAccountNameLookupPending(int param0) {
        if (param0 != 32674) {
          field_k = (String) null;
        }
        return LinkTextWidgetRenderer.field_b == StartupProgressAndStatusResources.field_f ? true : false;
    }

    final boolean matchesMission(int param0, int param1, int param2) {
        boolean stackIn_6_0 = false;
        if (param1 != -28) {
          field_k = (String) null;
        }
        stackIn_6_0 = (param2 == this.field_g) && (param0 == this.field_a);
        return stackIn_6_0;
    }

    final void restoreCheckpoint(int param0) {
        ArrayBlockSupport.copyIntRange(this.field_c, 0, VolumeRampingMidiPcmStream.field_ib, 0, VolumeRampingMidiPcmStream.field_ib.length);
        ArrayBlockSupport.copyIntRange(this.field_d, 0, VolumeRampingMidiPcmStream.field_U, 0, VolumeRampingMidiPcmStream.field_U.length);
        ArrayBlockSupport.copyBooleanArrayRange(this.field_b, 0, VolumeRampingMidiPcmStream.field_Q, 0, VolumeRampingMidiPcmStream.field_Q.length);
        if (param0 != 64) {
          field_k = (String) null;
        }
        ImageProducerRasterBuffer.field_p = this.field_j;
        InvasionMissionScript.field_s = 0;
        MedicalMissionScript.field_h = this.field_f;
        AccountNameAvailabilityValidator.field_s = 0;
        RasterAndMixerState.field_g = StripedProgressWidget.getRankPressureLimit((byte) 113);
        MidiPcmStream.field_r = 0;
    }

    final static String reverseString(String param0, int param1) {
        int var5 = 0;
        int var2_int = 0;
        RuntimeException var2 = null;
        char[] var3 = null;
        int var4 = 0;
        int var6 = 0;
        String stackIn_5_0 = null;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        var6 = HostileSpawn.field_I ? 1 : 0;
        try {
          var2_int = param0.length();
          var3 = new char[var2_int];
          var4 = -98 % ((param1 - 85) / 38);
          for (var5 = 0; var2_int > var5; var5++) {
            var3[-var5 - 1 + var2_int] = param0.charAt(var5);
          }
          stackIn_5_0 = new String(var3);
          return stackIn_5_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_8_0 = var2;
          stackIn_8_1 = new StringBuilder().append("ia.F(");
          if (param0 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param1).append(')').toString());
        }
    }

    final static void updateAreaBlastEffect(WorldObject param0, int[] param1, int param2) {
        int var8 = 0;
        int dupTemp$0 = 0;
        int stackIn_30_0 = 0;
        RuntimeException stackIn_61_0 = null;
        StringBuilder stackIn_61_1 = null;
        String stackIn_62_2 = null;
        StringBuilder stackIn_64_1 = null;
        String stackIn_65_2 = null;
        RuntimeException decompiledCaughtException = null;
        double var3_double = 0.0;
        RuntimeException var3 = null;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        WorldEntity var9 = null;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        int[] var15 = null;
        int var6Lifetime1;
        int var7Lifetime1;
        var14 = HostileSpawn.field_I ? 1 : 0;
        try {
          var3_double = (double)(-param0.field_e + 100) / 15.0;
          var5 = 5;
          var3_double = var3_double / (double)var5;
          if (param2 != -14808) {
            var15 = (int[]) null;
            MissionCheckpointState.updateAreaBlastEffect((WorldObject) null, (int[]) null, 42);
          }
          for (var6 = 0; var6 < var5; var6++) {
            boolean decompiledFrameRemainder0 = true;
            param0.field_l.offsetAlongHeading(var3_double, param0.field_c, 98);
            param0.normalizeGridCoordinates(8573);
            var7 = param0.field_j.getClampedTileIndex(param2 ^ 14804);
            if (param1[var7] == 2) {
              param0.field_l.offsetAlongHeading(-var3_double, param0.field_c, 126);
              param0.normalizeGridCoordinates(8573);
              if (param1[-AccountSessionSnapshot.field_a.field_d + var7] != 2 &&
                64.0 <= param0.field_c &&
                192.0 >= param0.field_c) {
                param0.field_c = -param0.field_c + 128.0;
                param0.field_e = (int)(-((double)(-param0.field_e + 100) / 1.5) + 100.0);
              } else {
                if (param1[AccountSessionSnapshot.field_a.field_d + var7] != 2 && (!(64.0 <= param0.field_c) ||
                  !(param0.field_c <= 192.0))) {
                  param0.field_e = (int)(-((double)(-param0.field_e + 100) / 1.5) + 100.0);
                  param0.field_c = -param0.field_c + 128.0;
                  decompiledFrameRemainder0 = false;
                }
                else {
                  if (param1[-1 + var7] != 2 &&
                    128.0 <= param0.field_c) {
                    param0.field_c = -param0.field_c + 256.0;
                    param0.field_e = (int)(-((double)(100 - param0.field_e) / 1.5) + 100.0);
                  } else {
                    if (param1[var7 + 1] != 2 &&
                      128.0 > param0.field_c) {
                      param0.field_e = (int)(100.0 - (double)(100 - param0.field_e) / 1.5);
                      param0.field_c = 256.0 - param0.field_c;
                    }
                  }
                }
              }
            }
          }
          param0.field_e = param0.field_e + 2;
          var6Lifetime1 = param0.field_j.field_e;
          var7Lifetime1 = param0.field_j.field_g;
          for (var8 = 0; var8 < HuffmanDecoder.field_e; var8++) {
            var9 = GameMenuController.field_n[var8];
            stackIn_30_0 = (var9.field_I <= 0) ? 0 : 1;
            var10 = stackIn_30_0;
            var11 = var9.field_I;
            if (var9.field_i == 0) {
              var11 = RasterAndMixerState.field_g;
            }
            var12 = var9.field_j.field_e - var6Lifetime1;
            var13 = var9.field_j.field_g - var7Lifetime1;
            if (var12 < 0) {
              var12 = -var12;
            }
            if (var13 < 0) {
              var13 = -var13;
            }
            if (2 > var12 &&
              var13 < 2) {
              param0.field_e = param0.field_e + 20;
              var11--;
              if (0 >= var11 &&
                var9.field_i != 0 &&
                var10 != 0 &&
                var9.field_b &&
                var9.field_i != 27) {
                dupTemp$0 = ValidationStatusWidget.field_U[2] + 1;
                ValidationStatusWidget.field_U[2] = dupTemp$0;
                if (dupTemp$0 == 30) {
                  LinkTextWidgetRenderer.unlockAchievement(248, (byte) 43, 7);
                }
              }
            }
            if (var9.field_i != 0) {
              if (var9.canTakeDamageFrom(31, -108)) {
                var9.field_I = var11;
              }
            } else {
              if (param0.field_i != 35 &&
                param0.field_e < 40 &&
                var11 < RasterAndMixerState.field_g) {
                MouseInput.applyPlayerPressureEffect(-var11 + RasterAndMixerState.field_g, 125);
              }
            }
          }
          if (param0.field_e >= 100) {
            param0.field_i = -1;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_61_0 = var3;
          stackIn_61_1 = new StringBuilder().append("ia.C(");
          if (param0 == null) {
            stackIn_62_2 = "null";
          } else {
            stackIn_62_2 = "{...}";
          }
          stackIn_64_1 = ((StringBuilder) (Object) stackIn_61_1).append(stackIn_62_2).append(',');
          if (param1 == null) {
            stackIn_65_2 = "null";
          } else {
            stackIn_65_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_61_0), ((StringBuilder) (Object) stackIn_64_1).append(stackIn_65_2).append(',').append(param2).append(')').toString());
        }
    }

    final void saveCheckpoint(int param0) {
        this.field_a = FieldValidationStatus.field_c;
        this.field_g = MissionSelectionAndResourceAccess.field_c;
        ArrayBlockSupport.copyIntRange(VolumeRampingMidiPcmStream.field_ib, 0, this.field_c, 0, VolumeRampingMidiPcmStream.field_ib.length);
        ArrayBlockSupport.copyIntRange(VolumeRampingMidiPcmStream.field_U, 0, this.field_d, 0, VolumeRampingMidiPcmStream.field_U.length);
        if (param0 != -32238) {
          return;
        }
        ArrayBlockSupport.copyBooleanArrayRange(VolumeRampingMidiPcmStream.field_Q, 0, this.field_b, 0, VolumeRampingMidiPcmStream.field_Q.length);
        this.field_f = MedicalMissionScript.field_h;
        this.field_j = ImageProducerRasterBuffer.field_p;
    }

    public static void clearStaticReferences(byte param0) {
        field_k = null;
        field_i = null;
        int var1 = -105 / ((param0 - 39) / 35);
        field_l = null;
        field_e = null;
    }

    final void invalidateCheckpoint(int param0) {
        this.field_g = -1;
        if (param0 != 0) {
          String var3 = (String) null;
          MissionCheckpointState.reverseString((String) null, 69);
        }
    }

    MissionCheckpointState() {
        this.field_c = new int[VolumeRampingMidiPcmStream.field_ib.length];
        this.field_d = new int[VolumeRampingMidiPcmStream.field_U.length];
        this.field_b = new boolean[VolumeRampingMidiPcmStream.field_Q.length];
        this.field_g = -1;
    }

    static {
        field_l = new RgbSprite[222];
        field_k = "Switch level set";
        field_i = new int[4];
    }
}
