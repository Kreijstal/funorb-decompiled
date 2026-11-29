/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class SoundCache {
    static byte[] field_c;
    private ResourceArchive field_d;
    static String field_f;
    private ResourceArchive field_a;
    static String field_b;
    private IntrusiveNodeHashTable field_e;
    private IntrusiveNodeHashTable field_g;

    final static void setAppletStartupMarker(byte param0, java.applet.Applet param1) {
        RuntimeException runtimeException = null;
        String var2 = null;
        String var3 = null;
        long var4 = 0L;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 >= -101) {
            return;
          }
          MenuSelectionInput.field_q = true;
          var2 = "tuhstatbut";
          var3 = "rvnadlm";
          var4 = -1L;
          DefaultTextWidgetRenderer.writeBrowserCookie(var2, 87, var3, var4, param1);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_7_0 = runtimeException;
          stackIn_7_1 = new StringBuilder().append("ri.C(").append(param0).append(',');
          if (param1 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(')').toString());
        }
    }

    final static String formatElapsedTime(byte param0) {
        int var1_int = 0;
        RuntimeException var1 = null;
        int var2 = 0;
        int var3 = 0;
        String var4 = null;
        int var5 = 0;
        String stackIn_3_0 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var1_int = MidiPcmStream.getLongestExplosionFreeStreak(true);
          var2 = var1_int / 50;
          var3 = -(var2 * 1000) + var1_int * 1000 / 50;
          var5 = 73 % ((param0 - 56) / 53);
          var4 = "0";
          if (1 <= var3 / 100) {
            var4 = "" + var3 / 100;
          }
          stackIn_3_0 = var2 + "." + var4;
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) var1), "ri.D(" + param0 + ')');
        }
    }

    final PcmSample loadMusicSampleById(int param0, int[] param1, int param2) {
        RuntimeException var4 = null;
        PcmSample stackIn_7_0 = null;
        PcmSample stackIn_12_0 = null;
        RuntimeException stackIn_17_0 = null;
        StringBuilder stackIn_17_1 = null;
        String stackIn_18_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != -26575) {
            field_c = (byte[]) null;
          }
          if (1 == this.field_a.getGroupCapacity((byte) -71)) {
            stackIn_7_0 = this.loadMusicSample(-31093, 0, param2, param1);
            return stackIn_7_0;
          }
          if (this.field_a.getFileCapacity(param2, -26727) != 1) {
            throw new RuntimeException();
          }
          stackIn_12_0 = this.loadMusicSample(param0 ^ 7866, param2, 0, param1);
          return stackIn_12_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_17_0 = var4;
          stackIn_17_1 = new StringBuilder().append("ri.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_18_2 = "null";
          } else {
            stackIn_18_2 = "{...}";
          }
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_17_0), ((StringBuilder) (Object) stackIn_17_1).append(stackIn_18_2).append(',').append(param2).append(')').toString());
        }
    }

    final static void bucketVisibleMeshFacesByDepth(boolean param0, int param1, int param2, SoftwareMesh param3, int param4) {
        byte dupTemp$0 = 0;
        boolean stackIn_10_0 = false;
        int stackIn_28_0 = 0;
        int stackIn_38_0 = 0;
        int stackIn_38_1 = 0;
        int stackIn_48_0 = 0;
        RuntimeException stackIn_64_0 = null;
        StringBuilder stackIn_64_1 = null;
        String stackIn_65_2 = null;
        RuntimeException decompiledCaughtException = null;
        boolean stackOut_9_0;
        int var5_int = 0;
        RuntimeException var5 = null;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        int var15 = 0;
        int var16 = 0;
        int var17 = 0;
        int var18 = 0;
        int var19 = 0;
        int stackIn_38_0Lifetime1;
        int stackIn_38_1Lifetime1;
        int var8Lifetime1;
        int var9Lifetime1;
        int var10Lifetime1;
        int var12Lifetime1;
        int var13Lifetime1;
        var19 = MinerDisturbance.field_ab;
        try {
          var5_int = HintAndKeyboardSupport.bitLength((param2 - param1) * 3, -31479);
          var6 = param1 * 3;
          CanvasSupport.clearFaceDepthBucketCounts(-20707);
          var7 = var5_int - 10;
          if (param3.field_E > 0 &&
            null != param3.field_x) {
            GameCanvasState.clearFacePriorityCounts(-24322);
          }
          AccountRegistrationPanel.field_T = param4;
          var8 = 0;
          boolean decompiledNaturalLoopExit0 = false;
          while (!(decompiledNaturalLoopExit0 = (!(var8 < param3.field_I)))) {
            var9 = param3.field_e[var8];
            var10 = param3.field_O[var8];
            var11 = param3.field_F[var8];
            stackOut_9_0 = param0;
            stackIn_48_0 = stackOut_9_0 ? 1 : 0;
            stackIn_10_0 = stackOut_9_0;
            if (var19 == 0) {
              if (stackIn_10_0) {
                var12 = SecondaryNodeQueue.field_d[var9];
                var13 = CheckboxWidget.field_O[var9];
                var14 = SecondaryNodeQueue.field_d[var10] - var12;
                var15 = SecondaryNodeQueue.field_d[var11] - var12;
                var16 = CheckboxWidget.field_O[var10] - var13;
                var17 = CheckboxWidget.field_O[var11] - var13;
              }
              if (!stackIn_10_0 ||
                !(var17 * var14 - var16 * var15 >= 0)) {
                var12Lifetime1 = EmailLoginCredentials.field_l[var9];
                if (var12Lifetime1 != -2147483648) {
                  var13Lifetime1 = EmailLoginCredentials.field_l[var10];
                  if (var13Lifetime1 != -2147483648) {
                    var14 = EmailLoginCredentials.field_l[var11];
                    if (-2147483648 != var14) {
                      var15 = -var6 + (var14 + var13Lifetime1 + var12Lifetime1);
                      if (var7 < 0) {
                        stackIn_28_0 = var15 << -var7;
                      } else {
                        stackIn_28_0 = var15 >> var7;
                      }
                      var16 = -stackIn_28_0 + (TextLineMetrics.field_e.length - 1);
                      var17 = TextLineMetrics.field_e[var16];
                      while (true) {
                        if (var17 >> 4 != 0) {
                          var16--;
                          stackIn_38_0 = ~var16;
                          stackIn_38_1 = -1;
                          if (stackIn_38_0 > stackIn_38_1) {
                            System.err.println("Out of range!");
                            break;
                          }
                          var17 = TextLineMetrics.field_e[var16];
                          continue;
                        }
                        stackIn_38_0Lifetime1 = var17;
                        stackIn_38_1Lifetime1 = var16 << 4;
                        var18 = stackIn_38_0Lifetime1 + stackIn_38_1Lifetime1;
                        IntrusiveDeque.field_d[var18] = var8;
                        TextLineMetrics.field_e[var16] = 1 + var17;
                        if (0 < param3.field_E &&
                          param3.field_x != null) {
                          dupTemp$0 = param3.field_x[var8];
                          MidiPcmStream.field_V[dupTemp$0] = MidiPcmStream.field_V[dupTemp$0] + 1;
                        }
                        AccountRegistrationPanel.field_T = AccountRegistrationPanel.field_T + 1;
                        break;
                      }
                    }
                  }
                }
              }
              var8++;
              continue;
            }
            break;
          }
          if (decompiledNaturalLoopExit0) {
            stackIn_48_0 = 0;
          }
          if (stackIn_48_0 < param3.field_E &&
            null != param3.field_x) {
            var8Lifetime1 = 0;
            var9Lifetime1 = 0;
            while (!(MidiPcmStream.field_V.length <= var9Lifetime1)) {
              var10Lifetime1 = MidiPcmStream.field_V[var9Lifetime1];
              MidiPcmStream.field_V[var9Lifetime1] = var8Lifetime1;
              var8Lifetime1 = var8Lifetime1 + var10Lifetime1;
              var9Lifetime1++;
              if (var19 != 0) {
                return;
              }
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_64_0 = var5;
          stackIn_64_1 = new StringBuilder().append("ri.B(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_65_2 = "null";
          } else {
            stackIn_65_2 = "{...}";
          }
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_64_0), ((StringBuilder) (Object) stackIn_64_1).append(stackIn_65_2).append(',').append(param4).append(')').toString());
        }
    }

    final static void handleSessionFlagResetPacket(boolean param0) {
        try {
          AccountRequestState.field_b = false;
          IncomingGamePacketState.field_a.readUnsignedByte((byte) -54);
          if (!param0) {
            SoundCache.bucketVisibleMeshFacesByDepth(true, 81, 23, (SoftwareMesh) null, -39);
          }
        } catch (RuntimeException runtimeException) {
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) runtimeException), "ri.G(" + param0 + ')');
        }
    }

    private final PcmSample loadSoundEffect(int[] param0, byte param1, int param2, int param3) {
        int var5_int = 0;
        RuntimeException var5 = null;
        long var6 = 0L;
        PcmSample var8 = null;
        SynthesizedSoundEffect var9 = null;
        PcmSample stackIn_2_0 = null;
        Object stackIn_10_0 = null;
        Object stackIn_15_0 = null;
        PcmSample stackIn_18_0 = null;
        PcmSample stackIn_23_0 = null;
        RuntimeException stackIn_27_0 = null;
        StringBuilder stackIn_27_1 = null;
        String stackIn_28_2 = null;
        RuntimeException decompiledCaughtException = null;
        PcmSample var8Lifetime1;
        try {
          var5_int = param2 ^ (param3 >>> 12 | param3 << 4 & 65532);
          var5_int = var5_int | param3 << 16;
          var6 = (long)var5_int;
          var8 = (PcmSample) (this.field_g.findByKey(var6, -27109));
          if (var8 != null) {
            stackIn_2_0 = var8;
            return stackIn_2_0;
          }
          if (param0 != null &&
            0 >= param0[0]) {
            stackIn_10_0 = null;
            return (PcmSample) (stackIn_10_0);
          }
          var9 = SynthesizedSoundEffect.load(this.field_d, param3, param2);
          if (var9 == null) {
            stackIn_15_0 = null;
            return (PcmSample) (stackIn_15_0);
          }
          var8Lifetime1 = var9.toPcmSample();
          this.field_g.put(param1 ^ -72, var6, var8Lifetime1);
          if (param1 != -72) {
            stackIn_18_0 = (PcmSample) null;
            return stackIn_18_0;
          }
          if (null != param0) {
            param0[0] = param0[0] - var8Lifetime1.field_r.length;
          }
          stackIn_23_0 = var8Lifetime1;
          return stackIn_23_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_27_0 = var5;
          stackIn_27_1 = new StringBuilder().append("ri.I(");
          if (param0 == null) {
            stackIn_28_2 = "null";
          } else {
            stackIn_28_2 = "{...}";
          }
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_27_0), ((StringBuilder) (Object) stackIn_27_1).append(stackIn_28_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    final PcmSample loadSoundEffectById(int param0, int[] param1, byte param2) {
        RuntimeException var4 = null;
        PcmSample stackIn_2_0 = null;
        PcmSample stackIn_5_0 = null;
        RuntimeException stackIn_13_0 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (this.field_d.getGroupCapacity((byte) -71) == 1) {
            stackIn_2_0 = this.loadSoundEffect(param1, (byte) -72, param0, 0);
            return stackIn_2_0;
          }
          if (this.field_d.getFileCapacity(param0, -26727) == 1) {
            stackIn_5_0 = this.loadSoundEffect(param1, (byte) -72, 0, param0);
            return stackIn_5_0;
          }
          if (param2 < 57) {
            this.field_d = (ResourceArchive) null;
          }
          throw new RuntimeException();
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_13_0 = var4;
          stackIn_13_1 = new StringBuilder().append("ri.E(").append(param0).append(',');
          if (param1 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',').append(param2).append(')').toString());
        }
    }

    public static void clearStaticReferences(byte param0) {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        try {
          field_c = null;
          if (param0 != -25) {
            SoundCache.setAppletStartupMarker((byte) -4, (java.applet.Applet) null);
          }
          field_f = null;
          field_b = null;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) var1), "ri.F(" + param0 + ')');
        }
    }

    final static boolean isRankingRowBefore(int param0, boolean param1, int param2, int param3) {
        RuntimeException decompiledCaughtException = null;
        int var4_int = 0;
        RuntimeException var4 = null;
        int var5 = 0;
        try {
          if (param1) {
            if (IntrusiveNode.field_h[param2] < IntrusiveNode.field_h[param3]) {
              return true;
            }
            if (IntrusiveNode.field_h[param2] > IntrusiveNode.field_h[param3]) {
              return false;
            }
            if (ModalDialog.field_L[param3] > ModalDialog.field_L[param2]) {
              return true;
            }
            if (ModalDialog.field_L[param3] < ModalDialog.field_L[param2]) {
              return false;
            }
          } else {
            if (ModalDialog.field_L[param2] < ModalDialog.field_L[param3]) {
              return true;
            }
            if (ModalDialog.field_L[param3] < ModalDialog.field_L[param2]) {
              return false;
            }
            if (IntrusiveNode.field_h[param2] < IntrusiveNode.field_h[param3]) {
              return true;
            }
            if (IntrusiveNode.field_h[param2] > IntrusiveNode.field_h[param3]) {
              return false;
            }
          }
          var4_int = ContentTransitionDialog.field_db[param2] + ClientPlatformState.field_c[param2] + ToggleEndGameScreenAction.field_a[param2];
          var5 = ClientPlatformState.field_c[param3] + ContentTransitionDialog.field_db[param3] + ToggleEndGameScreenAction.field_a[param3];
          if (var4_int < var5) {
            return true;
          }
          if (param0 != 20021) {
            SoundCache.setAppletStartupMarker((byte) -80, (java.applet.Applet) null);
          }
          if (var5 < var4_int) {
            return false;
          }
          return !(param3 <= param2);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) var4), "ri.J(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ')');
        }
    }

    private final PcmSample loadMusicSample(int param0, int param1, int param2, int[] param3) {
        PcmSample stackIn_2_0 = null;
        PcmSample stackIn_5_0 = null;
        Object stackIn_13_0 = null;
        Object stackIn_19_0 = null;
        Object stackIn_23_0 = null;
        PcmSample stackIn_25_0 = null;
        RuntimeException stackIn_29_0 = null;
        StringBuilder stackIn_29_1 = null;
        String stackIn_30_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var5_int = 0;
        RuntimeException var5 = null;
        long var6 = 0L;
        PcmSample var8 = null;
        VorbisSample var9 = null;
        PcmSample var8Lifetime1;
        try {
          var5_int = param2 ^ ((param1 & -1610608641) << 4 | param1 >>> 12);
          var5_int = var5_int | param1 << 16;
          var6 = 4294967296L ^ (long)var5_int;
          if (param0 != -31093) {
            stackIn_2_0 = (PcmSample) null;
            return stackIn_2_0;
          }
          var8 = (PcmSample) (this.field_g.findByKey(var6, -27109));
          if (null != var8) {
            stackIn_5_0 = var8;
            return stackIn_5_0;
          }
          if (param3 != null &&
            param3[0] <= 0) {
            stackIn_13_0 = null;
            return (PcmSample) (stackIn_13_0);
          }
          var9 = (VorbisSample) (this.field_e.findByKey(var6, param0 + 3984));
          if (var9 == null) {
            var9 = VorbisSample.load(this.field_a, param1, param2);
            if (null == var9) {
              stackIn_19_0 = null;
              return (PcmSample) (stackIn_19_0);
            }
            this.field_e.put(0, var6, var9);
          }
          var8Lifetime1 = var9.decodeToPcm(param3);
          if (var8Lifetime1 == null) {
            stackIn_23_0 = null;
            return (PcmSample) (stackIn_23_0);
          }
          var9.unlink(34);
          this.field_g.put(0, var6, var8Lifetime1);
          stackIn_25_0 = var8Lifetime1;
          return stackIn_25_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_29_0 = var5;
          stackIn_29_1 = new StringBuilder().append("ri.H(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_30_2 = "null";
          } else {
            stackIn_30_2 = "{...}";
          }
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_29_0), ((StringBuilder) (Object) stackIn_29_1).append(stackIn_30_2).append(')').toString());
        }
    }

    SoundCache(ResourceArchive param0, ResourceArchive param1) {
        RuntimeException runtimeException = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        this.field_e = new IntrusiveNodeHashTable(256);
        this.field_g = new IntrusiveNodeHashTable(256);
        try {
          this.field_a = param1;
          this.field_d = param0;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_6_0 = runtimeException;
          stackIn_6_1 = new StringBuilder().append("ri.<init>(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          stackIn_10_1 = ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',');
          if (param1 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(')').toString());
        }
    }

    static {
        field_c = new byte[520];
        field_f = "Unfortunately there was a focus problem while setting fullscreen mode. You could try disabling any multiple monitor drivers or window enhancements, if you have any enabled.";
        field_b = "Mine the Volcano";
    }
}
