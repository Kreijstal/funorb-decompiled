/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class EnemyEnergyBolt extends HomingProjectile {
    static PcmSample field_cb;
    static String field_ab;
    private int field_db;
    private static long[] field_fb;
    private DynamicLight field_eb;
    static String field_bb;

    final void drawInTunnel(PrimaryNodeDeque param0, double param1, int param2, TunnelCamera param3, DynamicLight param4) {
        try {
          if (param2 >= -5) {
            field_ab = (String) null;
          }
          this.drawAdditiveEntitySprite(89, DraggableWidgetContainer.field_O[(15 & this.field_db) >> 2], param1, param3);
        } catch (RuntimeException runtimeException) {
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) runtimeException), "vm.QA(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ',' + (param4 != null ? "{...}" : "null") + ')');
        }
    }

    final static void pushSpriteRasterTarget(RgbSprite param0, int param1) {
        try {
          AlternateNameLoginCredentials.pushRasterState(128);
          if (param1 != -8409) {
            EnemyEnergyBolt.readIncomingChatMessage(72, false);
          }
          SoftwareRasterizer.setRasterBuffer(param0.field_z, param0.field_t, param0.field_x);
        } catch (RuntimeException runtimeException) {
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) runtimeException), "vm.J(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final void handleDestruction(int param0) {
        if (param0 != 26402) {
          DynamicLight var3 = (DynamicLight) null;
          this.drawInTunnel((PrimaryNodeDeque) null, -0.40409225463452153, 117, (TunnelCamera) null, (DynamicLight) null);
        }
        this.spawnExplosionEffect((byte) -120, FrameTimer.field_e, 3.0);
    }

    final void updateForTunnelSegment(int param0, int param1) {
        this.field_db = this.field_db + 1;
        super.updateForTunnelSegment(param0, param1);
        if (this.field_A.field_x.field_r[this.field_A.field_x.field_a - 1] <= this.field_D) {
          this.field_z = true;
          this.field_s = 2;
        }
    }

    final void collectEntityLights(PrimaryNodeDeque param0, byte param1) {
        try {
          int var3_int = 68 % ((-2 - param1) / 62);
          this.field_eb.field_p = this.field_D;
          this.field_eb.field_u = 0.5;
          this.field_eb.field_t = this.field_E;
          this.field_eb.field_o = this.field_t;
          param0.addLast((IntrusiveNode) (this.field_eb), (byte) -93);
        } catch (RuntimeException runtimeException) {
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) runtimeException), "vm.OA(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final static void closeArchiveAndCacheServices(byte param0) {
        try {
          int var1_int = 0;
          IOException iOException = null;
          int var3 = 0;
          Throwable decompiledCaughtException = null;
          RuntimeException var1 = null;
          IOException var2 = null;
          var3 = Confined.field_J ? 1 : 0;
          try {
            if (IntRecordWriteRequest.field_s != null) {
              IntRecordWriteRequest.field_s.close(-121);
            }
            if (null != IncomingChatMessage.field_l) {
              IncomingChatMessage.field_l.shutdown((byte) -104);
            }
            if (null != ProgressMarkerRequest.field_q) {
              try {
                ProgressMarkerRequest.field_q.close(-102);
              } catch (java.io.IOException decompiledCaughtParameter0) {
                decompiledCaughtException = decompiledCaughtParameter0;
                iOException = (IOException) (Object) decompiledCaughtException;
              }
            }
            if (CursorNodeHashTable.field_e != null) {
              for (var1_int = 0; CursorNodeHashTable.field_e.length > var1_int; var1_int++) {
                if (CursorNodeHashTable.field_e[var1_int] != null) {
                  try {
                    CursorNodeHashTable.field_e[var1_int].close(-96);
                  } catch (java.io.IOException decompiledCaughtParameter1) {
                    decompiledCaughtException = decompiledCaughtParameter1;
                    var2 = (IOException) (Object) decompiledCaughtException;
                  }
                }
              }
            }
            if (param0 != 37) {
              field_cb = (PcmSample) null;
            }
            return;
          } catch (java.lang.RuntimeException decompiledCaughtParameter2) {
            decompiledCaughtException = decompiledCaughtParameter2;
            var1 = (RuntimeException) (Object) decompiledCaughtException;
            throw TextLineMetrics.wrapClientException((Throwable) ((Object) var1), "vm.K(" + param0 + ')');
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    EnemyEnergyBolt(GameSession param0, MovingTunnelEntity param1, double[] param2, double param3, double param4, double param5, double param6, boolean param7) {
        super(param0, param1.field_E, param1.field_t, param1.field_D, 0.1, 0.01, param1, 4.0, 0.004);
        double[] var42 = null;
        double[] var40 = null;
        double[] var39 = null;
        double var14 = 0.0;
        double var16 = 0.0;
        double var18 = 0.0;
        double var20 = 0.0;
        double var22 = 0.0;
        double var24 = 0.0;
        double[] var45 = null;
        double var27 = 0.0;
        double var29 = 0.0;
        double var31 = 0.0;
        double var33 = 0.0;
        double var35 = 0.0;
        double var37 = 0.0;
        this.field_db = 0;
        this.field_eb = new DynamicLight((TunnelEntity) (this));
        try {
          this.field_t = this.field_t + (param5 * param2[10] + (param4 * param2[7] + param3 * param2[4]));
          this.field_D = this.field_D + (param2[11] * param5 + (param3 * param2[5] + param2[8] * param4));
          this.field_E = this.field_E + (param5 * param2[9] + (param4 * param2[6] + param3 * param2[3]));
          var42 = param0.field_B.getPositionAndVelocity(3008);
          var40 = var42;
          var39 = var40;
          double[] var13 = var39;
          var14 = -this.field_E + var42[0];
          var16 = var42[1] - this.field_t;
          var18 = var42[2] - this.field_D;
          var20 = var42[3];
          var22 = var42[4];
          var24 = var42[5];
          var45 = new double[12];
          param0.field_B.field_jb.writeRotationMatrix((byte) 55, var45);
          var27 = var45[9] * var20 + var22 * var45[10] + var24 * var45[11];
          var22 = var22 - var45[10] * var27;
          var24 = var24 - var45[11] * var27;
          var20 = var20 - var45[9] * var27;
          var20 = var20 * param6;
          var24 = var24 * param6;
          var22 = var22 * param6;
          var20 = var20 + var27 * var45[9];
          var24 = var24 + var45[11] * var27;
          var22 = var22 + var45[10] * var27;
          var29 = -0.05 + (var24 * var24 + (var22 * var22 + var20 * var20));
          var31 = var18 * var24 + (var20 * var14 + var22 * var16);
          var33 = var18 * var18 + (var14 * var14 + var16 * var16);
          var35 = -(var33 * var29) + var31 * var31;
          if (0.0 > var35) {
            var35 = 0.0;
          } else {
            var35 = Math.sqrt(var35);
          }
          var37 = (-var31 - var35) / var29;
          if (0.0 > var37) {
            var37 = (-var31 + var35) / var29;
          }
          this.field_Y = 0.004;
          this.field_G = var22 + var16 / var37;
          if (param7) {
            this.field_W = (TunnelEntity) ((Object) param0.field_B);
          }
          this.field_L = var24 + var18 / var37;
          this.field_K = var14 / var37 + var20;
          AudioAndDisplayResourceSupport.playEntitySoundEffect(ProgressPromptAndTextSupport.field_e, 96, param1);
          new SpatialSoundSource((TunnelEntity) (this), ProjectileRay.field_fb).field_w = 0.1;
        } catch (RuntimeException runtimeException) {
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) runtimeException), "vm.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ',' + param4 + ',' + param5 + ',' + param6 + ',' + param7 + ')');
        }
    }

    final static IncomingChatMessage readIncomingChatMessage(int param0, boolean param1) {
        boolean stackIn_3_0 = false;
        int stackIn_9_0 = 0;
        int[] stackIn_22_0 = null;
        Throwable decompiledCaughtException = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        Exception var6 = null;
        int var7 = 0;
        CipherPacketBuffer var8 = null;
        QuickChatPhraseDefinition var9 = null;
        var7 = Confined.field_J ? 1 : 0;
        var8 = QuickChatParameterType.field_c;
        var3 = var8.readUnsignedByte(32);
        stackIn_3_0 = ((128 & var3) != 0);
        AccountAndLogoSupport.field_c = stackIn_3_0;
        MatchStatisticsRequest.field_m = var3 & 127;
        AccountRequestState.field_h = var8.readUnsignedByte(32);
        ArchiveRequest.field_x = var8.readLong((byte) -68);
        if (MatchStatisticsRequest.field_m == 2) {
          HighscoreGroup.field_e = var8.readUnsignedShort((byte) 25);
          TextAndHitTestSupport.field_d = var8.readUnsignedMedium(-112);
        } else {
          TextAndHitTestSupport.field_d = 0;
          HighscoreGroup.field_e = 0;
        }
        stackIn_9_0 = (param0 != var8.readUnsignedByte(32)) ? 0 : 1;
        var4 = stackIn_9_0;
        CipherPacketBuffer.field_v = var8.readString(true);
        if (var4 != 0) {
          AccountConnectionPhase.field_d = var8.readString(true);
        } else {
          AccountConnectionPhase.field_d = CipherPacketBuffer.field_v;
        }
        if (MatchStatisticsRequest.field_m == 1 ||
          4 == MatchStatisticsRequest.field_m) {
          var8.readUnsignedShort((byte) 25);
          var8.readString(true);
        }
        if (param1) {
          var5 = var8.readUnsignedShort((byte) 25);
          try {
            var9 = BossShip.field_Ub.getPhrase(1, var5);
            NanoFrameTimer.field_j = var9.getPhraseDisplayText((byte) -114);
            if (!AccountConnectionPhase.field_d.equals(ConfirmedEmailAvailabilityValidator.field_m)) {
              stackIn_22_0 = var9.field_s;
            } else {
              stackIn_22_0 = null;
            }
            AccountConnectionState.field_b = stackIn_22_0;
          } catch (java.lang.Exception decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var6 = (Exception) (Object) decompiledCaughtException;
            ShockwaveBlast.reportClientError("CC1", true, (Throwable) ((Object) var6));
            NanoFrameTimer.field_j = null;
            AccountConnectionState.field_b = null;
          }
        } else {
          NanoFrameTimer.field_j = PacketAndAccountNameSupport.readHuffmanCompressedText(80, var8, param0 - 119);
          AccountConnectionState.field_b = null;
        }
        return new IncomingChatMessage(param1);
    }

    public static void clearStaticReferences(boolean param0) {
        if (!param0) {
          field_ab = (String) null;
        }
        field_bb = null;
        field_fb = null;
        field_cb = null;
        field_ab = null;
    }

    static {
        int var2 = 0;
        int var3 = 0;
        long var0;
        field_ab = "Shield upgrade";
        field_fb = new long[256];
        field_bb = "Passwords must be between 5 and 20 characters long";
        for (var2 = 0; var2 < 256; var2++) {
          var0 = (long)var2;
          for (var3 = 0; var3 < 8; var3++) {
            if ((1L & var0) == 1L) {
              var0 = var0 >>> 1 ^ -3932672073523589310L;
            } else {
              var0 = var0 >>> 1;
            }
          }
          field_fb[var2] = var0;
        }
    }
}
