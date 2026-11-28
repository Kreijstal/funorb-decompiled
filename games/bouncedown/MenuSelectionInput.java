/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MenuSelectionInput {
    private int field_a;
    int field_f;
    static LoginPacketWriter field_c;
    private boolean field_g;
    int field_b;
    static boolean field_j;
    static String field_e;
    private int field_h;
    private int field_d;
    private int field_i;
    static RgbSprite field_k;

    final void updatePointerSelection(int param0, int param1, int param2) {
        LeaderboardSubmission var5;
        LeaderboardSubmission var5Lifetime1;
        LeaderboardSubmission var5Lifetime2;
        if (param0 >= this.field_f) {
          throw new IllegalArgumentException();
        }
        if (this.field_f <= param1) {
          throw new IllegalArgumentException();
        }
        this.field_a = 0;
        this.field_h = 0;
        if (SectorCacheStore.field_e != 0) {
          this.field_d = CheckboxStyle.field_b;
          this.field_b = param1;
          this.field_g = true;
          this.field_i = SectorCacheStore.field_e;
          this.field_h = SectorCacheStore.field_e;
        }
        if (this.field_i == 0) {
          if (param2 != -798) {
            var5 = (LeaderboardSubmission) null;
            MenuSelectionInput.writeLeaderboardSubmissionPacket(-29, -13, (LeaderboardSubmission) null);
            if (0 == SectorCacheStore.field_e &&
              RasterStateSnapshot.field_m == 0) {
              this.field_i = 0;
            }
            if (this.field_i != 0) {
              return;
            }
            if (!this.field_g &&
              !field_j) {
              return;
            }
            if (param0 < 0) {
              if (this.field_g) {
                this.field_b = -1;
              }
            } else {
              if (this.field_b != param0) {
                this.field_g = true;
                this.field_b = param0;
              } else {
                this.field_g = true;
                this.field_b = param0;
              }
            }
            return;
          }
          if (0 == SectorCacheStore.field_e &&
            RasterStateSnapshot.field_m == 0) {
            this.field_i = 0;
            if (this.field_i != 0) {
              return;
            }
            if (!this.field_g &&
              !field_j) {
              return;
            }
            if (param0 < 0) {
              if (this.field_g) {
                this.field_b = -1;
              }
            } else {
              if (this.field_b != param0) {
                this.field_g = true;
                this.field_b = param0;
              } else {
                this.field_g = true;
                this.field_b = param0;
              }
            }
            return;
          }
          if (this.field_i != 0) {
            return;
          }
          if (this.field_g) {
            if (param0 < 0) {
              if (!this.field_g) {
                return;
              }
              this.field_b = -1;
              return;
            }
            if (this.field_b != param0) {
            }
            this.field_g = true;
            this.field_b = param0;
            return;
          }
          if (!field_j) {
            return;
          }
          if (param0 < 0) {
            if (this.field_g) {
              this.field_b = -1;
            }
          } else {
            if (this.field_b != param0) {
            }
            this.field_g = true;
            this.field_b = param0;
          }
          return;
        }
        if (RasterStateSnapshot.field_m == 0) {
          if (param2 != -798) {
            var5Lifetime1 = (LeaderboardSubmission) null;
            MenuSelectionInput.writeLeaderboardSubmissionPacket(-29, -13, (LeaderboardSubmission) null);
            if (0 == SectorCacheStore.field_e &&
              RasterStateSnapshot.field_m == 0) {
              this.field_i = 0;
            }
            if (this.field_i != 0) {
              return;
            }
            if (!this.field_g &&
              !field_j) {
              return;
            }
            if (param0 < 0) {
              if (this.field_g) {
                this.field_b = -1;
              }
            } else {
              if (this.field_b != param0) {
                this.field_g = true;
                this.field_b = param0;
              } else {
                this.field_g = true;
                this.field_b = param0;
              }
            }
            return;
          }
          if (0 == SectorCacheStore.field_e &&
            RasterStateSnapshot.field_m == 0) {
            this.field_i = 0;
            if (this.field_i != 0) {
              return;
            }
            if (!this.field_g &&
              !field_j) {
              return;
            }
            if (param0 < 0) {
              if (this.field_g) {
                this.field_b = -1;
              }
            } else {
              if (this.field_b != param0) {
                this.field_g = true;
                this.field_b = param0;
              } else {
                this.field_g = true;
                this.field_b = param0;
              }
            }
            return;
          }
          if (this.field_i != 0) {
            return;
          }
          if (this.field_g) {
            if (param0 < 0) {
              if (!this.field_g) {
                return;
              }
              this.field_b = -1;
              return;
            }
            if (this.field_b != param0) {
            }
            this.field_g = true;
            this.field_b = param0;
            return;
          }
          if (!field_j) {
            return;
          }
          if (param0 < 0) {
            if (this.field_g) {
              this.field_b = -1;
            }
          } else {
            if (this.field_b != param0) {
            }
            this.field_g = true;
            this.field_b = param0;
          }
          return;
        }
        if (this.field_d <= 0) {
          this.field_d = LoginFlowState.field_a;
        }
        this.field_d = this.field_d - 1;
        if (param2 == -798) {
          if (0 == SectorCacheStore.field_e &&
            RasterStateSnapshot.field_m == 0) {
            this.field_i = 0;
            if (this.field_i != 0) {
              return;
            }
            if (!this.field_g &&
              !field_j) {
              return;
            }
            if (param0 >= 0) {
              if (this.field_b != param0) {
                this.field_g = true;
                this.field_b = param0;
                return;
              }
              this.field_g = true;
              this.field_b = param0;
              return;
            }
            if (this.field_g) {
              this.field_b = -1;
              return;
            }
            return;
          }
          if (this.field_i != 0) {
            return;
          }
          if (this.field_g) {
            if (param0 >= 0) {
              if (this.field_b != param0) {
              }
              this.field_g = true;
              this.field_b = param0;
              return;
            }
            if (this.field_g) {
              this.field_b = -1;
              return;
            }
          } else {
            if (field_j) {
              if (param0 < 0) {
                if (!this.field_g) {
                  return;
                }
                this.field_b = -1;
                return;
              }
              if (this.field_b != param0) {
              }
              this.field_g = true;
              this.field_b = param0;
              return;
            }
          }
          return;
        }
        var5Lifetime2 = (LeaderboardSubmission) null;
        MenuSelectionInput.writeLeaderboardSubmissionPacket(-29, -13, (LeaderboardSubmission) null);
        if (0 != SectorCacheStore.field_e) {
          if (this.field_i != 0) {
            return;
          }
          if (!this.field_g &&
            !field_j) {
            return;
          }
          if (param0 < 0) {
            if (this.field_g) {
              this.field_b = -1;
            }
          } else {
            if (this.field_b != param0) {
              this.field_g = true;
              this.field_b = param0;
            } else {
              this.field_g = true;
              this.field_b = param0;
            }
          }
          return;
        }
        if (RasterStateSnapshot.field_m != 0) {
          if (this.field_i != 0) {
            return;
          }
          if (!this.field_g &&
            !field_j) {
            return;
          }
          if (param0 < 0) {
            if (this.field_g) {
              this.field_b = -1;
            }
          } else {
            if (this.field_b != param0) {
              this.field_g = true;
              this.field_b = param0;
            } else {
              this.field_g = true;
              this.field_b = param0;
            }
          }
          return;
        }
        this.field_i = 0;
        if (this.field_i != 0) {
          return;
        }
        if (!this.field_g &&
          !field_j) {
          return;
        }
        if (param0 < 0) {
          if (this.field_g) {
            this.field_b = -1;
          }
        } else {
          if (this.field_b != param0) {
            this.field_g = true;
            this.field_b = param0;
          } else {
            this.field_g = true;
            this.field_b = param0;
          }
        }
        return;
    }

    final void resetMenuSelection(boolean param0, int param1, int param2, int param3) {
        this.field_i = 0;
        int var5 = 53 % ((param1 + 13) / 62);
        this.field_g = param0 ? true : false;
        if (!this.field_g) {
          this.field_b = param3;
        } else {
          this.field_b = param2;
          return;
        }
    }

    final static int reverseLowBits(int param0, byte param1, int param2) {
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        int stackIn_3_0 = 0;
        int stackIn_7_0 = 0;
        RuntimeException decompiledCaughtException = null;
        var4 = Bounce.field_N;
        try {
          var3_int = 0;
          if (param1 != 122) {
            stackIn_3_0 = -76;
            return stackIn_3_0;
          }
          while (param0 > 0) {
            var3_int = 1 & param2 | var3_int << 1;
            param2 = param2 >>> 1;
            param0--;
          }
          stackIn_7_0 = var3_int;
          return stackIn_7_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) var3), "mi.B(" + param0 + ',' + param1 + ',' + param2 + ')');
        }
    }

    public static void clearStaticReferences(byte param0) {
        field_k = null;
        field_e = null;
        if (param0 >= -71) {
          field_e = (String) null;
          field_c = null;
          return;
        }
        field_c = null;
    }

    final static void writeLeaderboardSubmissionPacket(int param0, int param1, LeaderboardSubmission param2) {
        CipherPacketBuffer var7 = null;
        CipherPacketBuffer var8 = null;
        int var4 = 0;
        int var5 = 0;
        int var6 = Bounce.field_N;
        try {
          var7 = ReflectionCheck.field_p;
          var8 = var7;
          var8.writeCipheredByte(true, param0);
          var8.position = var8.position + 1;
          var4 = var8.position;
          var8.writeByte(1, (byte) 126);
          var8.writeShort(-750655096, param2.field_j);
          var8.writeShort(-750655096, param2.field_m);
          var8.writeShort(-750655096, param2.field_r);
          var8.writeInt(param2.field_s, (byte) 57);
          var8.writeInt(param2.field_h, (byte) 49);
          var8.writeInt(param2.field_q, (byte) 92);
          var8.writeInt(param2.field_t, (byte) -50);
          var8.writeByte(param2.field_g.length, (byte) 50);
          for (var5 = 0; param2.field_g.length > var5; var5++) {
            var7.writeInt(param2.field_g[var5], (byte) -59);
          }
          if (param1 >= -58) {
            MenuSelectionInput.clearStaticReferences((byte) -128);
          }
          var8.appendCrc32(var4, -1);
          var8.backpatchByteLength(-var4 + var8.position, true);
        } catch (RuntimeException runtimeException) {
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) runtimeException), "mi.E(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    final void handleMenuSelectionKey(byte param0) {
        this.field_a = 0;
        this.field_h = 0;
        if (0 == this.field_i &&
          98 == ArchiveLoadStep.field_f) {
          if (this.field_b <= 0) {
            this.field_b = this.field_f;
          }
          this.field_g = false;
          this.field_b = this.field_b - 1;
        }
        if (0 == this.field_i) {
          this.field_a = ArchiveLoadStep.field_f;
        }
        if (param0 < 58) {
          field_k = (RgbSprite) null;
        }
        if (this.field_i != 0) {
          return;
        }
        if (ArchiveLoadStep.field_f == 99) {
          this.field_b = this.field_b + 1;
          if (this.field_b >= this.field_f) {
            this.field_b = 0;
          }
          this.field_g = false;
        }
    }

    final boolean hasSelectionActivationInput(int param0) {
        if (param0 != -1) {
          MenuSelectionInput.reverseLowBits(30, (byte) -44, -106);
          if (this.field_h != 0) {
            return true;
          }
          if (this.field_a != 84) {
            return this.field_a == 83 ? true : false;
          }
          return true;
        }
        if (this.field_h != 0) {
          return true;
        }
        if (this.field_a == 84) {
          return true;
        }
        if (this.field_a != 83) {
          return false;
        }
        return true;
    }

    MenuSelectionInput(int param0) {
        this.field_g = false;
        this.field_b = 0;
        this.field_f = param0;
    }

    static {
        field_e = "Warning: if you quit, you will lose any game you are in the middle of!";
        field_j = false;
        field_c = new LoginPacketWriter();
    }
}
