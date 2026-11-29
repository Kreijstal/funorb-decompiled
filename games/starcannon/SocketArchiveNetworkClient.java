/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class SocketArchiveNetworkClient extends ArchiveNetworkClient {
    static String field_s;
    static int field_t;
    static int field_q;
    private BufferedSocket field_r;

    final static MeshVertexData decodeMeshVertexData(BitPacketBuffer param0, int param1) {
        int stackIn_31_0 = 0;
        int stackIn_31_1 = 0;
        MeshVertexData stackIn_38_0 = null;
        RuntimeException stackIn_42_0 = null;
        StringBuilder stackIn_42_1 = null;
        String stackIn_43_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        MeshVertexData var5 = null;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        var8 = StarCannon.field_A;
        try {
          var2_int = param0.readBits(8, 8);
          if (var2_int > 0) {
            throw new IllegalStateException("" + var2_int);
          }
          if (param1 < 85) {
            SocketArchiveNetworkClient.clearStaticReferences((byte) 12);
          }
          var3 = UsernameLoginCredentials.readBooleanBit(-2, param0) ? 1 : 0;
          var4 = UsernameLoginCredentials.readBooleanBit(-2, param0) ? 1 : 0;
          var5 = new MeshVertexData();
          var5.field_R = (short)param0.readBits(8, 16);
          var5.field_J = GraphicsAndResumeMenuLabels.readPackedShortArray(16, var5.field_J, -39, param0);
          var5.field_x = GraphicsAndResumeMenuLabels.readPackedShortArray(16, var5.field_x, -118, param0);
          var5.field_q = GraphicsAndResumeMenuLabels.readPackedShortArray(16, var5.field_q, 110, param0);
          var5.field_P = (short)param0.readBits(8, 16);
          var5.field_z = GraphicsAndResumeMenuLabels.readPackedShortArray(16, var5.field_z, 117, param0);
          var5.field_c = GraphicsAndResumeMenuLabels.readPackedShortArray(16, var5.field_c, 123, param0);
          var5.field_y = GraphicsAndResumeMenuLabels.readPackedShortArray(16, var5.field_y, -108, param0);
          if (var3 != 0) {
            var5.field_s = (short)param0.readBits(8, 16);
            var5.field_N = GraphicsAndResumeMenuLabels.readPackedShortArray(16, var5.field_N, -56, param0);
            var5.field_a = GraphicsAndResumeMenuLabels.readPackedShortArray(16, var5.field_a, -97, param0);
            var5.field_o = GraphicsAndResumeMenuLabels.readPackedShortArray(16, var5.field_o, 89, param0);
            var5.field_Q = GraphicsAndResumeMenuLabels.readPackedShortArray(16, var5.field_Q, 106, param0);
            var5.field_e = GraphicsAndResumeMenuLabels.readPackedShortArray(16, var5.field_e, 100, param0);
            var5.field_m = GraphicsAndResumeMenuLabels.readPackedShortArray(16, var5.field_m, -25, param0);
          }
          if (var4 != 0) {
            param0.readBits(8, 16);
            var5.field_A = GraphicsAndResumeMenuLabels.readPackedShortArray(16, var5.field_A, 116, param0);
            var5.field_b = GraphicsAndResumeMenuLabels.readPackedShortArray(16, var5.field_b, 104, param0);
            var5.field_D = GraphicsAndResumeMenuLabels.readPackedShortArray(16, var5.field_D, -45, param0);
            var5.field_G = GraphicsAndResumeMenuLabels.readPackedShortArray(16, var5.field_G, -119, param0);
            var5.field_I = GraphicsAndResumeMenuLabels.readPackedShortArray(16, var5.field_I, 89, param0);
          }
          if (UsernameLoginCredentials.readBooleanBit(-2, param0)) {
            var5.field_K = GraphicsAndResumeMenuLabels.readPackedShortArray(16, var5.field_K, -82, param0);
          }
          if (UsernameLoginCredentials.readBooleanBit(-2, param0)) {
            var5.field_u = ChatRecordAndNameSuggestionText.readPackedByteArray(16, var5.field_u, param0, true);
            var6 = 0;
            var7 = 0;
            while (true) {
              if (var5.field_u.length > var7) {
                stackIn_31_0 = var6;
                stackIn_31_1 = var5.field_u[var7] & 255;
                if (var8 == 0) {
                  if (stackIn_31_0 < stackIn_31_1) {
                    var6 = var5.field_u[var7] & 255;
                  }
                  var7++;
                  continue;
                }
              } else {
                stackIn_31_0 = ~var6;
                stackIn_31_1 = -1;
              }
              if (stackIn_31_0 != stackIn_31_1) {
                var5.field_O = (byte)(var6 + 1);
                if (var8 == 0) {
                  break;
                }
              }
              var5.field_u = null;
              break;
            }
          }
          stackIn_38_0 = var5;
          return stackIn_38_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_42_0 = var2;
          stackIn_42_1 = new StringBuilder().append("vh.R(");
          if (param0 == null) {
            stackIn_43_2 = "null";
          } else {
            stackIn_43_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_42_0), ((StringBuilder) (Object) stackIn_42_1).append(stackIn_43_2).append(',').append(param1).append(')').toString());
        }
    }

    private final void sendConnectionState(byte param0, boolean param1) {
        try {
          PacketBuffer stackIn_9_0 = null;
          int stackIn_10_1 = 0;
          Throwable decompiledCaughtException = null;
          IOException var3 = null;
          RuntimeException var3_ref = null;
          Exception var4 = null;
          try {
            if (null == this.field_r) {
              return;
            }
            try {
              if (param0 != -100) {
                SocketArchiveNetworkClient.bucketVisibleMeshFacesByDepth(0, false, (MeshVertexData) null, -73, 33);
              }
              this.field_g.position = 0;
              stackIn_9_0 = this.field_g;
              if (!param1) {
                stackIn_10_1 = 3;
              } else {
                stackIn_10_1 = 2;
              }
              ((PacketBuffer) (Object) stackIn_9_0).writeByte(stackIn_10_1, -125);
              this.field_g.writeLong40((byte) -116, 0L);
              this.field_r.enqueueWrite(0, this.field_g.payload, (byte) 87, this.field_g.payload.length);
            } catch (java.io.IOException decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var3 = (IOException) (Object) decompiledCaughtException;
              try {
                this.field_r.close((byte) -45);
              } catch (java.lang.Exception decompiledCaughtParameter1) {
                decompiledCaughtException = decompiledCaughtParameter1;
                var4 = (Exception) (Object) decompiledCaughtException;
              }
              this.field_p = this.field_p + 1;
              this.field_d = -2;
              this.field_r = null;
            }
            return;
          } catch (java.lang.RuntimeException decompiledCaughtParameter2) {
            decompiledCaughtException = decompiledCaughtParameter2;
            var3_ref = (RuntimeException) (Object) decompiledCaughtException;
            throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) var3_ref), "vh.S(" + param0 + ',' + param1 + ')');
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final static void writeHighscoreSubmissionPacket(int param0, PendingHighscoreSubmission param1, int param2) {
        RuntimeException stackIn_12_0 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        BitPacketBuffer var3 = null;
        RuntimeException var3_ref = null;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        var6 = StarCannon.field_A;
        try {
          var3 = PlayfieldEffect.field_b;
          var3.writeCipheredByte((byte) 81, param0);
          var3.position = var3.position + 1;
          var4 = var3.position;
          var3.writeByte(1, -65);
          var3.writeShort(param1.field_g, -306);
          var3.writeShort(param1.field_n, -306);
          var3.writeShort(param1.field_h, -306);
          var3.writeInt((byte) -70, param1.field_i);
          var3.writeInt((byte) -119, param1.field_m);
          var3.writeInt((byte) -116, param1.field_p);
          var3.writeInt((byte) -97, param1.field_j);
          var3.writeByte(param1.field_o.length, -91);
          var5 = param2;
          while (param1.field_o.length > var5) {
            var3.writeInt((byte) -117, param1.field_o[var5]);
            var5++;
            if (var6 != 0) {
              return;
            }
          }
          var3.appendCrc32((byte) -75, var4);
          var3.backpatchByteLength(var3.position - var4, 31700);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_12_0 = var3_ref;
          stackIn_12_1 = new StringBuilder().append("vh.Q(").append(param0).append(',');
          if (param1 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',').append(param2).append(')').toString());
        }
    }

    final void close(int param0) {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        try {
          if (this.field_r != null) {
            this.field_r.close((byte) -106);
          }
          if (param0 != -4628) {
            this.field_r = (BufferedSocket) null;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) var2), "vh.H(" + param0 + ')');
        }
    }

    final void attachSocket(Object param0, int param1, boolean param2) {
        try {
          RuntimeException stackIn_41_0 = null;
          StringBuilder stackIn_41_1 = null;
          String stackIn_42_2 = null;
          Throwable decompiledCaughtException = null;
          Exception var4 = null;
          NetworkArchiveRequest var4_ref = null;
          IOException var4_ref2 = null;
          RuntimeException var4_ref3 = null;
          Exception var5 = null;
          int var6 = 0;
          NetworkArchiveRequest var4_refLifetime1;
          var6 = StarCannon.field_A;
          try {
            if (null != this.field_r) {
              try {
                this.field_r.close((byte) -71);
              } catch (java.lang.Exception decompiledCaughtParameter0) {
                decompiledCaughtException = decompiledCaughtParameter0;
                var4 = (Exception) (Object) decompiledCaughtException;
              }
              this.field_r = null;
            }
            this.field_r = (BufferedSocket) (param0);
            this.sendProtocolSetup((byte) 100);
            this.sendConnectionState((byte) -100, param2);
            this.field_a = null;
            this.field_f.position = 0;
            scanLoop1: while (true) {
              var4_ref = (NetworkArchiveRequest) (this.field_i.removeFirst(8));
              if (var4_ref == null) {
                if (var6 == 0) {
                  break scanLoop1;
                }
              } else {
                this.field_m.addLast(22197, var4_ref);
              }
              if (var6 == 0) {
                continue;
              }
              break;
            }
            scanLoop2: while (true) {
              var4_refLifetime1 = (NetworkArchiveRequest) (this.field_k.removeFirst(8));
              if (null == var4_refLifetime1) {
                if (var6 == 0) {
                  break scanLoop2;
                }
              } else {
                this.field_o.addLast(22197, var4_refLifetime1);
              }
              if (var6 == 0) {
                continue;
              }
              break;
            }
            if (param1 <= 17) {
              this.field_r = (BufferedSocket) null;
            }
            if (this.field_b != 0) {
              try {
                this.field_g.position = 0;
                this.field_g.writeByte(4, -125);
                this.field_g.writeByte((int) this.field_b, -87);
                this.field_g.writeInt((byte) -85, 0);
                this.field_r.enqueueWrite(0, this.field_g.payload, (byte) 87, this.field_g.payload.length);
              } catch (java.io.IOException decompiledCaughtParameter1) {
                decompiledCaughtException = decompiledCaughtParameter1;
                var4_ref2 = (IOException) (Object) decompiledCaughtException;
                try {
                  this.field_r.close((byte) -43);
                } catch (java.lang.Exception decompiledCaughtParameter2) {
                  decompiledCaughtException = decompiledCaughtParameter2;
                  var5 = (Exception) (Object) decompiledCaughtException;
                }
                this.field_r = null;
                this.field_d = -2;
                this.field_p = this.field_p + 1;
              }
            }
            this.field_l = 0;
            this.field_e = ClientClockAndFramePresentation.correctedCurrentTimeMillis(121);
            return;
          } catch (java.lang.RuntimeException decompiledCaughtParameter3) {
            decompiledCaughtException = decompiledCaughtParameter3;
            var4_ref3 = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_41_0 = var4_ref3;
            stackIn_41_1 = new StringBuilder().append("vh.C(");
            if (param0 == null) {
              stackIn_42_2 = "null";
            } else {
              stackIn_42_2 = "{...}";
            }
            throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_41_0), ((StringBuilder) (Object) stackIn_41_1).append(stackIn_42_2).append(',').append(param1).append(',').append(param2).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    public static void clearStaticReferences(byte param0) {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        try {
          if (param0 != -98) {
            field_t = -12;
          }
          field_s = null;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) var1), "vh.T(" + param0 + ')');
        }
    }

    final static void bucketVisibleMeshFacesByDepth(int param0, boolean param1, MeshVertexData param2, int param3, int param4) {
        byte dupTemp$0 = 0;
        boolean stackIn_14_0 = false;
        int stackIn_30_0 = 0;
        int stackIn_30_1 = 0;
        int stackIn_31_2 = 0;
        int stackIn_42_0 = 0;
        int stackIn_42_1 = 0;
        int stackIn_51_0 = 0;
        RuntimeException stackIn_65_0 = null;
        StringBuilder stackIn_65_1 = null;
        String stackIn_66_2 = null;
        RuntimeException decompiledCaughtException = null;
        boolean stackOut_13_0;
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
        int stackIn_42_0Lifetime1;
        int stackIn_42_1Lifetime1;
        int var8Lifetime1;
        int var9Lifetime1;
        int var10Lifetime1;
        int var12Lifetime1;
        int var13Lifetime1;
        var19 = StarCannon.field_A;
        try {
          var5_int = BufferedRandomAccessFile.bitLength(3 * (-param0 + param4), (byte) 41);
          if (param3 != -6787) {
            SocketArchiveNetworkClient.decodeMeshVertexData((BitPacketBuffer) null, -87);
          }
          var6 = 3 * param0;
          var7 = var5_int - 10;
          DelayedPcmStream.clearMeshPriorityCounts(-121);
          if (param2.field_O > 0 &&
            param2.field_u != null) {
            FullscreenNoticeType.clearFaceDepthBucketOffsets(-5607);
          }
          LoginAccountCreationResources.field_e = 0;
          var8 = 0;
          boolean decompiledNaturalLoopExit0 = false;
          while (!(decompiledNaturalLoopExit0 = (!(var8 < param2.field_P)))) {
            var9 = param2.field_z[var8];
            var10 = param2.field_c[var8];
            var11 = param2.field_y[var8];
            stackOut_13_0 = param1;
            stackIn_51_0 = stackOut_13_0 ? 1 : 0;
            stackIn_14_0 = stackOut_13_0;
            if (var19 == 0) {
              if (stackIn_14_0) {
                var12 = SecondaryNodeDeque.field_c[var9];
                var13 = ArchiveFactoryAndPlayerNameState.field_a[var9];
                var14 = SecondaryNodeDeque.field_c[var10] - var12;
                var15 = -var12 + SecondaryNodeDeque.field_c[var11];
                var16 = ArchiveFactoryAndPlayerNameState.field_a[var10] - var13;
                var17 = -var13 + ArchiveFactoryAndPlayerNameState.field_a[var11];
              }
              if (!stackIn_14_0 ||
                !(-(var16 * var15) + var14 * var17 >= 0)) {
                var12Lifetime1 = AccountSessionAndAchievementIconState.field_d[var9];
                if (-2147483648 != var12Lifetime1) {
                  var13Lifetime1 = AccountSessionAndAchievementIconState.field_d[var10];
                  if (-2147483648 != var13Lifetime1) {
                    var14 = AccountSessionAndAchievementIconState.field_d[var11];
                    if (var14 != -2147483648) {
                      var15 = var14 + (var13Lifetime1 + var12Lifetime1) - var6;
                      stackIn_30_0 = -1;
                      stackIn_30_1 = MediumDifficultyPromptAndScratchBuffer.field_a.length;
                      if (var7 < 0) {
                        stackIn_31_2 = var15 << -var7;
                      } else {
                        stackIn_31_2 = var15 >> var7;
                      }
                      var16 = stackIn_30_0 + (stackIn_30_1 - stackIn_31_2);
                      var17 = MediumDifficultyPromptAndScratchBuffer.field_a[var16];
                      while (true) {
                        if (0 != var17 >> 4) {
                          var16--;
                          stackIn_42_0 = -1;
                          stackIn_42_1 = ~var16;
                          if (stackIn_42_0 < stackIn_42_1) {
                            System.err.println("Out of range!");
                            break;
                          }
                          var17 = MediumDifficultyPromptAndScratchBuffer.field_a[var16];
                          continue;
                        }
                        stackIn_42_0Lifetime1 = var16 << 4;
                        stackIn_42_1Lifetime1 = -var17;
                        var18 = stackIn_42_0Lifetime1 - stackIn_42_1Lifetime1;
                        IntrusiveNodeHashTable.field_d[var18] = var8;
                        MediumDifficultyPromptAndScratchBuffer.field_a[var16] = 1 + var17;
                        if (0 < param2.field_O &&
                          null != param2.field_u) {
                          dupTemp$0 = param2.field_u[var8];
                          IsaacRandom.field_h[dupTemp$0] = IsaacRandom.field_h[dupTemp$0] + 1;
                        }
                        LoginAccountCreationResources.field_e = LoginAccountCreationResources.field_e + 1;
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
            stackIn_51_0 = -1;
          }
          if (stackIn_51_0 > ~param2.field_O &&
            param2.field_u != null) {
            var8Lifetime1 = 0;
            var9Lifetime1 = 0;
            while (!(var9Lifetime1 >= IsaacRandom.field_h.length)) {
              var10Lifetime1 = IsaacRandom.field_h[var9Lifetime1];
              IsaacRandom.field_h[var9Lifetime1] = var8Lifetime1;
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
          stackIn_65_0 = var5;
          stackIn_65_1 = new StringBuilder().append("vh.O(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_66_2 = "null";
          } else {
            stackIn_66_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_65_0), ((StringBuilder) (Object) stackIn_65_1).append(stackIn_66_2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    private final void sendProtocolSetup(byte param0) {
        try {
          Throwable decompiledCaughtException = null;
          IOException var2 = null;
          RuntimeException var2_ref = null;
          Exception var3 = null;
          try {
            if (param0 <= 34) {
              this.field_r = (BufferedSocket) null;
            }
            if (null == this.field_r) {
              return;
            }
            try {
              this.field_g.position = 0;
              this.field_g.writeByte(6, -67);
              this.field_g.writeMedium(3, (byte) -39);
              this.field_g.writeShort(0, -306);
              this.field_r.enqueueWrite(0, this.field_g.payload, (byte) 87, this.field_g.payload.length);
            } catch (java.io.IOException decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var2 = (IOException) (Object) decompiledCaughtException;
              try {
                this.field_r.close((byte) -110);
              } catch (java.lang.Exception decompiledCaughtParameter1) {
                decompiledCaughtException = decompiledCaughtParameter1;
                var3 = (Exception) (Object) decompiledCaughtException;
              }
              this.field_d = -2;
              this.field_p = this.field_p + 1;
              this.field_r = null;
            }
            return;
          } catch (java.lang.RuntimeException decompiledCaughtParameter2) {
            decompiledCaughtException = decompiledCaughtParameter2;
            var2_ref = (RuntimeException) (Object) decompiledCaughtException;
            throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) var2_ref), "vh.P(" + param0 + ')');
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final boolean pollNetwork(byte param0) {
        try {
          int stackIn_80_0 = 0;
          int stackIn_105_0 = 0;
          int stackIn_109_0 = 0;
          int stackIn_151_0 = 0;
          Throwable decompiledCaughtException = null;
          long var2_long = 0L;
          NetworkArchiveRequest var2 = null;
          int var2_int = 0;
          IOException var2_ref = null;
          RuntimeException var2_ref2 = null;
          int var3_int = 0;
          Exception var3 = null;
          int var4 = 0;
          Exception var5_ref_Exception = null;
          int var5 = 0;
          int var6 = 0;
          int var7 = 0;
          int var8 = 0;
          int var9 = 0;
          int var10 = 0;
          int var11 = 0;
          long var12 = 0L;
          Object var14 = null;
          NetworkArchiveRequest var14_ref = null;
          int var15 = 0;
          int var16 = 0;
          int var5Lifetime1;
          int var6Lifetime1;
          int var7Lifetime1;
          int var6Lifetime2;
          var16 = StarCannon.field_A;
          try {
            if (null != this.field_r) {
              var2_long = ClientClockAndFramePresentation.correctedCurrentTimeMillis(82);
              var4 = (int)(-this.field_e + var2_long);
              if (var4 > 200) {
                var4 = 200;
              }
              this.field_e = var2_long;
              this.field_l = this.field_l + var4;
              if (this.field_l > 30000) {
                try {
                  this.field_r.close((byte) -66);
                } catch (java.lang.Exception decompiledCaughtParameter0) {
                  decompiledCaughtException = decompiledCaughtParameter0;
                  var5_ref_Exception = (Exception) (Object) decompiledCaughtException;
                }
                this.field_r = null;
              }
            }
            if (this.field_r == null) {
              if (0 == this.getPriorityRequestCount((byte) -22) &&
                this.getPrefetchRequestCount((byte) -79) == 0) {
                return true;
              }
              return false;
            }
            try {
              this.field_r.checkWriteError((byte) 126);
              var2 = (NetworkArchiveRequest) (this.field_m.beginForward((byte) 127));
              scanLoop1: while (true) {
                if (var2 != null) {
                  this.field_g.position = 0;
                  this.field_g.writeByte(1, -97);
                  this.field_g.writeLong40((byte) -50, var2.field_j);
                  this.field_r.enqueueWrite(0, this.field_g.payload, (byte) 87, this.field_g.payload.length);
                  this.field_i.addLast(22197, var2);
                  var2 = (NetworkArchiveRequest) (this.field_m.nextForward(-99));
                  if (var16 != 0) {
                    break scanLoop1;
                  }
                  if (var16 == 0) {
                    continue;
                  }
                }
                var2 = (NetworkArchiveRequest) (this.field_o.beginForward((byte) 120));
                break;
              }
              scanLoop2: while (true) {
                if (null != var2) {
                  this.field_g.position = 0;
                  this.field_g.writeByte(0, param0 - 55);
                  this.field_g.writeLong40((byte) -78, var2.field_j);
                  this.field_r.enqueueWrite(0, this.field_g.payload, (byte) 87, this.field_g.payload.length);
                  this.field_k.addLast(22197, var2);
                  var2 = (NetworkArchiveRequest) (this.field_o.nextForward(-88));
                  if (var16 != 0) {
                    break scanLoop2;
                  }
                  if (var16 == 0) {
                    continue;
                  }
                }
                if (param0 != -62) {
                  this.field_r = (BufferedSocket) null;
                }
                break;
              }
              var2_int = 0;
              scanLoop3: while (true) {
                if (var2_int < 100) {
                  var3_int = this.field_r.availableBytes(66);
                  stackIn_151_0 = ~var3_int;
                  if (var16 != 0) {
                    break scanLoop3;
                  }
                  if (stackIn_151_0 > -1) {
                    throw new IOException();
                  }
                  if (var3_int != 0) {
                    this.field_l = 0;
                    var4 = 0;
                    if (null != this.field_a) {
                      if (this.field_a.field_v == 0) {
                        var4 = 1;
                        if (var16 != 0) {
                          var4 = 10;
                        }
                      }
                    } else {
                      var4 = 10;
                    }
                    boolean decompiledFrameRemainder1 = true;
                    if (var4 > 0) {
                      var5 = -this.field_f.position + var4;
                      if (var5 > var3_int) {
                        var5 = var3_int;
                      }
                      boolean decompiledFrameCompleted4 = true;
                      this.field_r.readFully(this.field_f.position, 32498, var5, this.field_f.payload);
                      if (0 != this.field_b) {
                        var6 = 0;
                        while (var6 < var5) {
                          this.field_f.payload[var6 + this.field_f.position] = (byte)FullscreenCountdownAndTooltipState.bitwiseXor((int) this.field_f.payload[var6 + this.field_f.position], (int) this.field_b);
                          var6++;
                          if (var16 != 0) {
                            decompiledFrameCompleted4 = false;
                            break;
                          }
                          if (var16 == 0) {
                            continue;
                          }
                          break;
                        }
                      }
                      if (decompiledFrameCompleted4) {
                        this.field_f.position = this.field_f.position + var5;
                      }
                      decompiledFrameRemainder1 = (!(this.field_f.position < var4) ||
                        var16 != 0);
                      if (decompiledFrameRemainder1) {
                        if (this.field_a == null) {
                          this.field_f.position = 0;
                          var6Lifetime2 = this.field_f.readUnsignedByte(param0 ^ -7897);
                          var7 = this.field_f.readInt((byte) -114);
                          var8 = this.field_f.readUnsignedByte(7909);
                          var9 = this.field_f.readInt((byte) -114);
                          var10 = 127 & var8;
                          stackIn_80_0 = ((128 & var8) == 0) ? 0 : 1;
                          boolean decompiledFrameCompleted3 = true;
                          boolean decompiledFrameCompleted1 = true;
                          boolean decompiledFrameRemainder0 = true;
                          boolean decompiledFrameCompleted2 = true;
                          var11 = stackIn_80_0;
                          var12 = (long)var7 + ((long)var6Lifetime2 << 32);
                          var14 = null;
                          if (var11 == 0) {
                            var14_ref = (NetworkArchiveRequest) (this.field_i.beginForward((byte) 125));
                            while (var14_ref != null) {
                              stackIn_105_0 = compareLongs(var14_ref.field_j, var12);
                              if (var16 != 0) {
                                decompiledFrameCompleted3 = false;
                                break;
                              }
                              if (stackIn_105_0 == 0 &&
                                var16 == 0) {
                                decompiledFrameCompleted2 = false;
                                break;
                              }
                              var14_ref = (NetworkArchiveRequest) (this.field_i.nextForward(-112));
                            }
                            if (decompiledFrameCompleted3) {
                              decompiledFrameRemainder0 = !(decompiledFrameCompleted2);
                            }
                          }
                          if ((decompiledFrameRemainder0) &&
                            (decompiledFrameCompleted3) &&
                            (decompiledFrameCompleted2)) {
                            var14_ref = (NetworkArchiveRequest) (this.field_k.beginForward((byte) 124));
                            while (var14_ref != null) {
                              stackIn_105_0 = compareLongs(var12, var14_ref.field_j);
                              if (var16 != 0) {
                                decompiledFrameCompleted1 = false;
                                break;
                              }
                              if (stackIn_105_0 == 0) {
                                break;
                              }
                              var14_ref = (NetworkArchiveRequest) (this.field_k.nextForward(-93));
                              if (var16 == 0) {
                                continue;
                              }
                              break;
                            }
                          }
                          if ((decompiledFrameCompleted3) &&
                            (decompiledFrameCompleted1)) {
                            if (var14_ref == null) {
                              throw new IOException();
                            }
                            stackIn_105_0 = var10;
                          }
                          stackIn_109_0 = (stackIn_105_0 == 0) ? 5 : 9;
                          var15 = stackIn_109_0;
                          this.field_a = var14_ref;
                          this.field_a.field_u = new PacketBuffer(var9 + var15 + this.field_a.field_w);
                          this.field_a.field_u.writeByte(var10, -96);
                          this.field_a.field_u.writeInt((byte) -105, var9);
                          this.field_f.position = 0;
                          this.field_a.field_v = 10;
                          decompiledFrameRemainder1 = (var16 != 0);
                        }
                        if (decompiledFrameRemainder1) {
                          if (0 == this.field_a.field_v) {
                            if (-1 != this.field_f.payload[0]) {
                              this.field_a = null;
                              decompiledFrameRemainder1 = (var16 != 0);
                            }
                            if (decompiledFrameRemainder1) {
                              this.field_a.field_v = 1;
                              this.field_f.position = 0;
                              decompiledFrameRemainder1 = (var16 != 0);
                            }
                          }
                          if (decompiledFrameRemainder1) {
                            throw new IOException();
                          }
                        }
                      }
                    }
                    if (decompiledFrameRemainder1) {
                      var5Lifetime1 = this.field_a.field_u.payload.length - this.field_a.field_w;
                      var6Lifetime1 = -this.field_a.field_v + 512;
                      if (var6Lifetime1 > -this.field_a.field_u.position + var5Lifetime1) {
                        var6Lifetime1 = var5Lifetime1 - this.field_a.field_u.position;
                      }
                      if (var3_int < var6Lifetime1) {
                        var6Lifetime1 = var3_int;
                      }
                      boolean decompiledFrameCompleted0 = true;
                      this.field_r.readFully(this.field_a.field_u.position, 32498, var6Lifetime1, this.field_a.field_u.payload);
                      if (0 != this.field_b) {
                        var7Lifetime1 = 0;
                        while (var6Lifetime1 > var7Lifetime1) {
                          this.field_a.field_u.payload[var7Lifetime1 + this.field_a.field_u.position] = (byte)FullscreenCountdownAndTooltipState.bitwiseXor((int) this.field_a.field_u.payload[var7Lifetime1 + this.field_a.field_u.position], (int) this.field_b);
                          var7Lifetime1++;
                          if (var16 != 0) {
                            decompiledFrameCompleted0 = false;
                            break;
                          }
                          if (var16 == 0) {
                            continue;
                          }
                          break;
                        }
                      }
                      if (decompiledFrameCompleted0) {
                        this.field_a.field_u.position = this.field_a.field_u.position + var6Lifetime1;
                        this.field_a.field_v = this.field_a.field_v + var6Lifetime1;
                      }
                      if (var5Lifetime1 != this.field_a.field_u.position) {
                        if (512 == this.field_a.field_v) {
                          this.field_a.field_v = 0;
                          if (var16 != 0) {
                            this.field_a.unlinkSecondary(param0 - 6180);
                            this.field_a.field_r = false;
                            this.field_a = null;
                          }
                        }
                      } else {
                        this.field_a.unlinkSecondary(param0 - 6180);
                        this.field_a.field_r = false;
                        this.field_a = null;
                      }
                    }
                    var2_int++;
                    if (var16 == 0) {
                      continue;
                    }
                  }
                }
                stackIn_151_0 = 1;
                break;
              }
              return stackIn_151_0 != 0;
            } catch (java.io.IOException decompiledCaughtParameter1) {
              decompiledCaughtException = decompiledCaughtParameter1;
              var2_ref = (IOException) (Object) decompiledCaughtException;
              try {
                this.field_r.close((byte) -41);
              } catch (java.lang.Exception decompiledCaughtParameter2) {
                decompiledCaughtException = decompiledCaughtParameter2;
                var3 = (Exception) (Object) decompiledCaughtException;
              }
              this.field_d = -2;
              this.field_r = null;
              this.field_p = this.field_p + 1;
              if (this.getPriorityRequestCount((byte) -61) == 0 &&
                this.getPrefetchRequestCount((byte) -79) == 0) {
                return true;
              }
              return false;
            }
          } catch (java.lang.RuntimeException decompiledCaughtParameter3) {
            decompiledCaughtException = decompiledCaughtParameter3;
            var2_ref2 = (RuntimeException) (Object) decompiledCaughtException;
            throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) var2_ref2), "vh.F(" + param0 + ')');
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    public SocketArchiveNetworkClient() {
    }

    final static String reverseString(String param0, int param1) {
        int var2_int = 0;
        RuntimeException var2 = null;
        char[] var3 = null;
        int var4 = 0;
        int var5 = 0;
        String stackIn_5_0 = null;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        var5 = StarCannon.field_A;
        try {
          var2_int = param0.length();
          var3 = new char[var2_int];
          var4 = param1;
          while (var2_int > var4) {
            var3[var2_int + (-1 - var4)] = param0.charAt(var4);
            var4++;
            if (var5 == 0) {
              continue;
            }
            break;
          }
          stackIn_5_0 = new String(var3);
          return stackIn_5_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_9_0 = var2;
          stackIn_9_1 = new StringBuilder().append("vh.N(");
          if (param0 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param1).append(')').toString());
        }
    }

    final void resetAfterValidationFailure(byte param0) {
        if (param0 <= 118) {
          field_s = (String) null;
        }
        try {
          this.field_r.close((byte) -105);
        } catch (Exception exception) {
        }
        this.field_p = this.field_p + 1;
        this.field_r = null;
        this.field_d = -1;
        this.field_b = (byte)(int)(1.0 + Math.random() * 255.0);
    }

    static {
        field_s = "This password contains your email address, and would be easy to guess";
        field_t = -1;
    }

    private static int compareLongs(long left, long right) {
        return left < right ? -1 : (left == right ? 0 : 1);
    }
}
