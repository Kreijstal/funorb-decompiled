/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class StartupLogoMesh {
    short[] field_E;
    short[] field_l;
    int field_k;
    short[] field_r;
    short field_n;
    int[] field_A;
    short[] field_P;
    private boolean field_p;
    short[] field_z;
    int[] field_j;
    short[] field_a;
    short[] field_c;
    int field_G;
    int[] field_J;
    short[] field_e;
    int[] field_B;
    static int field_d;
    int[] field_o;
    short[] field_b;
    int field_t;
    int field_u;
    short[] field_m;
    int[] field_O;
    int field_x;
    short[] field_I;
    short[] field_s;
    int[] field_y;
    int field_F;
    static WidgetThemeAndTooltipStyle field_i;
    int[] field_q;
    static int field_L;
    short[] field_f;
    short[] field_H;
    short field_D;
    byte field_N;
    short field_C;
    short[] field_v;
    short[] field_K;
    byte[] field_g;
    int[] field_w;
    short[] field_M;
    short[] field_h;

    final static void drawStartupLogoAnimation(int param0, byte param1, int param2) {
        RuntimeException decompiledCaughtException = null;
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var6Lifetime1;
        int var7Lifetime1;
        var8 = stellarshard.field_B;
        try {
          if (StartupUiState.field_d < 0) {
            return;
          }
          var3_int = -135 + param2;
          var4 = -35 + param0;
          var5 = 256;
          if (StartupUiState.field_d < 75) {
            var5 = (StartupUiState.field_d << 8) / 75;
          }
          if (200 < StartupUiState.field_d) {
            var5 = (250 - StartupUiState.field_d << 8) / 50;
          }
          AchievementRecorder.pushSpriteRasterTarget(PendingRankingRequest.field_m, 1);
          TriangleRasterizer.useRasterClip();
          SoftwareRasterizer.clearRaster();
          TextHotspotBounds.drawStartupLogoMeshes(param1 + 45);
          if (var5 < 256) {
            SoftwareRasterizer.fillRectangleAlpha(0, 0, SoftwareRasterizer.field_i, SoftwareRasterizer.field_b, 0, -var5 + 256);
          }
          if (param1 != -41) {
            return;
          }
          DefaultTextWidgetRenderer.restoreSavedRasterState((byte) -58);
          if (StartupUiState.field_d < 150) {
            PendingRankingRequest.field_m.drawHalfSize(var3_int, var4);
            if (var8 != 0) {
              MeshFaceMaterial.field_a.drawWithOpacity(var3_int + 15, var4 + 10, var5);
            }
          } else {
            MeshFaceMaterial.field_a.drawWithOpacity(var3_int + 15, var4 + 10, var5);
          }
          var6 = StartupUiState.field_d - 125;
          if (0 < var6 &&
            var6 < 50) {
            if (var6 >= 20) {
              if (30 <= var6) {
                var7 = (-var6 + 50) * 256 / 20;
                RichTextLayout.field_s.drawAdditive(var3_int, var4, var7);
                if (var8 != 0) {
                  RichTextLayout.field_s.drawAdditive(var3_int, var4, 256);
                  var7 = 256 * var6 / 20;
                  RichTextLayout.field_s.drawAdditive(var3_int, var4, var7);
                }
              } else {
                RichTextLayout.field_s.drawAdditive(var3_int, var4, 256);
                if (var8 != 0) {
                  var7 = 256 * var6 / 20;
                  RichTextLayout.field_s.drawAdditive(var3_int, var4, var7);
                }
              }
            } else {
              var7 = 256 * var6 / 20;
              RichTextLayout.field_s.drawAdditive(var3_int, var4, var7);
            }
          }
          var6Lifetime1 = StartupUiState.field_d - 140;
          if (var6Lifetime1 > 0) {
            var7Lifetime1 = 256;
            if (var6Lifetime1 < 20) {
              var7Lifetime1 = 256 * var6Lifetime1 / 20;
            }
            ArchiveNetworkClient.field_h.drawWithOpacity(15 + var3_int, var4 + 10, var7Lifetime1 * var5 >> 8);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw SavedRasterState.wrapClientException((Throwable) ((Object) var3), "n.G(" + param0 + ',' + param1 + ',' + param2 + ')');
        }
    }

    final void ensureMeshBounds(byte param0) {
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        var12 = stellarshard.field_B;
        try {
          if (this.field_p) {
            return;
          }
          this.field_p = true;
          var2_int = 32767;
          var3 = 32767;
          var4 = 32767;
          var5 = -32768;
          var6 = -32768;
          var7 = -32768;
          if (param0 != -53) {
            this.field_s = (short[]) null;
          }
          var8 = 0;
          while (var8 < this.field_n) {
            var9 = this.field_f[var8];
            var10 = this.field_b[var8];
            var11 = this.field_a[var8];
            if (var12 != 0) {
              return;
            }
            if (var9 > var5) {
              var5 = var9;
            }
            if (var2_int > var9) {
              var2_int = var9;
            }
            if (var3 > var10) {
              var3 = var10;
            }
            if (var6 < var10) {
              var6 = var10;
            }
            if (var11 > var7) {
              var7 = var11;
            }
            if (var4 > var11) {
              var4 = var11;
            }
            var8++;
          }
          this.field_k = var7;
          this.field_x = var3;
          this.field_u = var4;
          this.field_t = var5;
          this.field_F = var2_int;
          this.field_G = var6;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw SavedRasterState.wrapClientException((Throwable) ((Object) var2), "n.D(" + param0 + ')');
        }
    }

    private final void invalidateMeshBounds(byte param0) {
        try {
          int var2_int = -17 / ((param0 + 40) / 34);
          this.field_p = false;
        } catch (RuntimeException runtimeException) {
          throw SavedRasterState.wrapClientException((Throwable) ((Object) runtimeException), "n.F(" + param0 + ')');
        }
    }

    final void scaleVertices(int param0, int param1, int param2, int param3, int param4) {
        RuntimeException runtimeException = null;
        int var6_int = 0;
        int var7 = 0;
        RuntimeException decompiledCaughtException = null;
        var7 = stellarshard.field_B;
        try {
          var6_int = 0;
          while (this.field_n > var6_int) {
            this.field_f[var6_int] = (short)(param4 * this.field_f[var6_int] / param2);
            this.field_b[var6_int] = (short)(this.field_b[var6_int] * param3 / param2);
            this.field_a[var6_int] = (short)(this.field_a[var6_int] * param1 / param2);
            var6_int++;
            if (var7 != 0) {
              return;
            }
          }
          if (param0 != -12966) {
            this.field_A = (int[]) null;
          }
          this.invalidateMeshBounds((byte) -93);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          throw SavedRasterState.wrapClientException((Throwable) ((Object) runtimeException), "n.H(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ')');
        }
    }

    final static Sprite decodePalettePackedSprite(Sprite param0, byte param1, boolean param2) {
        int incrementValue$0 = 0;
        int incrementValue$1 = 0;
        int incrementValue$2 = 0;
        Sprite stackIn_6_0 = null;
        int stackIn_12_0 = 0;
        int stackIn_29_0 = 0;
        Sprite stackIn_40_0 = null;
        RuntimeException stackIn_44_0 = null;
        StringBuilder stackIn_44_1 = null;
        String stackIn_45_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8_int = 0;
        int[] var8 = null;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        Sprite var15 = null;
        int var16 = 0;
        int var17 = 0;
        int var18 = 0;
        int var19 = 0;
        int var20 = 0;
        int var9Lifetime1;
        int var12Lifetime1;
        var20 = stellarshard.field_B;
        try {
          param0.normalizeCanvas();
          var3_int = NanoFrameTimer.packSpriteBlueGreenNibbles((byte) -61, param0.field_z[0]);
          var4 = var3_int >> 2 & 63;
          if (var4 > 0) {
            throw new IllegalArgumentException();
          }
          var5 = 3 & var3_int;
          var6 = 1;
          var7 = 1;
          if (param1 > -30) {
            stackIn_6_0 = (Sprite) null;
            return stackIn_6_0;
          }
          var8_int = 0;
          var9 = 1;
          boolean decompiledNaturalLoopExit0 = false;
          while (!(decompiledNaturalLoopExit0 = (var8_int > var5))) {
            incrementValue$0 = var6;
            var6++;
            var7 = var7 + var9 * NanoFrameTimer.packSpriteBlueGreenNibbles((byte) -61, param0.field_z[incrementValue$0]);
            stackIn_12_0 = var9 * 255;
            if (var20 == 0) {
              var9 = stackIn_12_0;
              var8_int++;
              continue;
            }
            break;
          }
          if (decompiledNaturalLoopExit0) {
            stackIn_12_0 = var7;
          }
          var8 = new int[stackIn_12_0];
          var9Lifetime1 = 0;
          scanLoop1: while (true) {
            if (var7 > var9Lifetime1) {
              var10 = 0;
              var11 = 0;
              stackIn_29_0 = 1;
              if (var20 != 0) {
                break scanLoop1;
              }
              var12 = stackIn_29_0;
              while (var11 < 4) {
                incrementValue$1 = var6;
                var6++;
                var10 = var10 + NanoFrameTimer.packSpriteBlueGreenNibbles((byte) -61, param0.field_z[incrementValue$1]) * var12;
                var12 = var12 * 255;
                var11++;
              }
              if (param2 &&
                0 == var10) {
                var10 = 16711935;
              }
              var8[var9Lifetime1] = var10;
              var9Lifetime1++;
              continue scanLoop1;
            }
            var9Lifetime1 = 255 * NanoFrameTimer.packSpriteBlueGreenNibbles((byte) -61, param0.field_z[var6]) + NanoFrameTimer.packSpriteBlueGreenNibbles((byte) -61, param0.field_z[var6 + 1]);
            var6 += 2;
            var10 = 255 * NanoFrameTimer.packSpriteBlueGreenNibbles((byte) -61, param0.field_z[var6]) + NanoFrameTimer.packSpriteBlueGreenNibbles((byte) -61, param0.field_z[var6 + 1]);
            var6 += 2;
            var11 = 255 * NanoFrameTimer.packSpriteBlueGreenNibbles((byte) -61, param0.field_z[var6]) + NanoFrameTimer.packSpriteBlueGreenNibbles((byte) -61, param0.field_z[1 + var6]);
            var6 += 2;
            stackIn_29_0 = NanoFrameTimer.packSpriteBlueGreenNibbles((byte) -61, param0.field_z[var6]) * 255 + NanoFrameTimer.packSpriteBlueGreenNibbles((byte) -61, param0.field_z[1 + var6]);
            break;
          }
          var12Lifetime1 = stackIn_29_0;
          var6 += 2;
          var13 = NanoFrameTimer.packSpriteBlueGreenNibbles((byte) -61, param0.field_z[var6]) * 255 + NanoFrameTimer.packSpriteBlueGreenNibbles((byte) -61, param0.field_z[1 + var6]);
          var6 += 2;
          var14 = NanoFrameTimer.packSpriteBlueGreenNibbles((byte) -61, param0.field_z[var6]) * 255 + NanoFrameTimer.packSpriteBlueGreenNibbles((byte) -61, param0.field_z[var6 + 1]);
          var6 += 2;
          var15 = new Sprite(var13, var14);
          var15.field_t = var9Lifetime1;
          var15.field_s = var10;
          var15.field_w = var11;
          var15.field_x = var12Lifetime1;
          var16 = 0;
          scanLoop2: while (var16 < var15.field_z.length) {
            var17 = 0;
            var18 = 0;
            var19 = 1;
            while (true) {
              if (var5 >= var18) {
                incrementValue$2 = var6;
                var6++;
                var17 = var17 + var19 * NanoFrameTimer.packSpriteBlueGreenNibbles((byte) -61, param0.field_z[incrementValue$2]);
                var19 = var19 * 255;
                var18++;
                if (var20 == 0) {
                  continue;
                }
              } else {
                var15.field_z[var16] = var8[var17];
                var16++;
              }
              break;
            }
            if (var20 == 0) {
              continue scanLoop2;
            }
            break;
          }
          stackIn_40_0 = var15;
          return stackIn_40_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_44_0 = var3;
          stackIn_44_1 = new StringBuilder().append("n.E(");
          if (param0 == null) {
            stackIn_45_2 = "null";
          } else {
            stackIn_45_2 = "{...}";
          }
          throw SavedRasterState.wrapClientException((Throwable) ((Object) stackIn_44_0), ((StringBuilder) (Object) stackIn_44_1).append(stackIn_45_2).append(',').append(param1).append(',').append(param2).append(')').toString());
        }
    }

    final static void handleContactListPacket(byte param0) {
        int fieldTemp$1 = 0;
        int fieldTemp$0 = 0;
        int stackIn_12_0 = 0;
        boolean stackIn_54_0 = false;
        int stackIn_61_0 = 0;
        RuntimeException decompiledCaughtException = null;
        boolean stackOut_53_0;
        CipheredBitPacketBuffer var1 = null;
        RuntimeException var1_ref = null;
        int var2 = 0;
        Object var3 = null;
        int var3_int = 0;
        String var4_ref_String = null;
        int var4 = 0;
        String var5 = null;
        PrimaryContactEntry var5_ref = null;
        PrimaryContactEntry var6 = null;
        String var6_ref = null;
        PrimaryContactEntry var7 = null;
        String var7_ref = null;
        int var8 = 0;
        Object var3Lifetime1;
        String var4_ref_StringLifetime1;
        var8 = stellarshard.field_B;
        try {
          var1 = EditableTextField.field_N;
          var2 = var1.readUnsignedByte(4);
          if (var2 == 0) {
            if (GameApplet.field_n == null) {
              GameApplet.field_n = new DualLinkHashTable(128);
              stellarshard.field_T = 0;
            }
            stackIn_12_0 = (var1.readUnsignedByte(4) != 1) ? 0 : 1;
            var3_int = stackIn_12_0;
            var4_ref_String = var1.readString((byte) 121);
            if (var3_int != 0) {
              var1.readString((byte) 106);
            }
            var5_ref = ByteArrayPoolSupport.findPrimaryContactByName(var4_ref_String, (byte) -98);
            var6_ref = var1.readString((byte) 83);
            var7_ref = Base37LoginCredentials.normalizeAccountName((CharSequence) ((Object) var4_ref_String), false);
            if (null == var7_ref) {
              var7_ref = var4_ref_String;
            }
            if (var5_ref == null) {
              var5_ref = ByteArrayPoolSupport.findPrimaryContactByName(var6_ref, (byte) -98);
              if (var5_ref != null) {
                GameApplet.field_n.put(var5_ref, (long)var7_ref.hashCode(), 1);
              }
            }
            if (null == var5_ref) {
              var5_ref = new PrimaryContactEntry();
              GameApplet.field_n.put(var5_ref, (long)var7_ref.hashCode(), 1);
              fieldTemp$1 = stellarshard.field_T;
              stellarshard.field_T = stellarshard.field_T + 1;
              var5_ref.field_ob = fieldTemp$1;
              LoginPanel.field_I.addLast(-51, var5_ref);
            }
            var5_ref.field_rb = var4_ref_String;
            return;
          }
          if (var2 != 1) {
            if (param0 != 4) {
              field_L = 19;
            }
            if (var2 == 2) {
              if (ClientRecordNode.field_r == 1) {
                ClientRecordNode.field_r = 2;
              }
              return;
            }
            if (var2 == 3) {
              if (2 == ClientRecordNode.field_r) {
                ClientRecordNode.field_r = 1;
              }
              return;
            }
            if (var2 != 4) {
              GameEntity.reportClientError(106, "F1: " + LoginMethodPreference.formatInboundPacketDebug((byte) -108), (Throwable) null);
              IntrusiveDeque.closeGameSocket(-2290);
              return;
            }
            ClientRecordNode.field_r = 1;
            var3 = var1.readString((byte) 117);
            HighscorePlayerInfo.field_f = ((String) (var3)).intern();
            var4 = var1.readUnsignedByte(4);
            ValidatedTextField.applyPackedSocialSettings((byte) 105, var4);
            return;
          }
          if (GameApplet.field_k == null) {
            GameApplet.field_k = new DualLinkHashTable(128);
            ProxySocketConnector.field_i = 0;
          }
          var3Lifetime1 = var1.readString((byte) 83);
          if (((String) (var3Lifetime1)).equals("")) {
            var3Lifetime1 = null;
          }
          var4_ref_StringLifetime1 = var1.readString((byte) 93);
          var5 = var1.readString((byte) 98);
          var6 = ProgressMessageDialog.findSecondaryContactByName(true, var4_ref_StringLifetime1);
          if (var6 == null) {
            var6 = ProgressMessageDialog.findSecondaryContactByName(true, var5);
            if (var6 != null) {
              GameApplet.field_k.put(var6, (long)Base37LoginCredentials.normalizeAccountName((CharSequence) ((Object) var4_ref_StringLifetime1), false).hashCode(), 1);
            }
          }
          if (null == var6) {
            var6 = new PrimaryContactEntry();
            GameApplet.field_k.put(var6, (long)Base37LoginCredentials.normalizeAccountName((CharSequence) ((Object) var4_ref_StringLifetime1), false).hashCode(), 1);
            fieldTemp$0 = ProxySocketConnector.field_i;
            ProxySocketConnector.field_i = ProxySocketConnector.field_i + 1;
            var6.field_ob = fieldTemp$0;
            FlightControlTextAndShipSprites.field_c.addLast(-99, var6);
          }
          if (null != var3Lifetime1) {
            var3Lifetime1 = ((String) (var3Lifetime1)).intern();
          }
          var6.field_pb = (String) (var3Lifetime1);
          var6.field_rb = var4_ref_StringLifetime1;
          var6.unlink(param0 ^ 16);
          var7 = (PrimaryContactEntry) (FlightControlTextAndShipSprites.field_c.beginForward(param0 - 95));
          scanLoop1: while (true) {
            boolean decompiledFrameRemainder0 = true;
            if (var7 != null) {
              stackOut_53_0 = IntrusiveNodeHashTable.sortsAfterContact(var7, 200, var6);
              stackIn_61_0 = stackOut_53_0 ? 1 : 0;
              stackIn_54_0 = stackOut_53_0;
              decompiledFrameRemainder0 = (var8 == 0);
              if ((decompiledFrameRemainder0) &&
                (stackIn_54_0)) {
                var7 = (PrimaryContactEntry) (FlightControlTextAndShipSprites.field_c.nextForward((byte) -35));
                continue;
              }
            }
            if (decompiledFrameRemainder0) {
              if (null == var7) {
                break scanLoop1;
              }
              stackIn_61_0 = param0 + 108;
            }
            AgeValidator.insertNodeBefore(stackIn_61_0, var6, var7);
            if (var8 == 0) {
              return;
            }
            break;
          }
          FlightControlTextAndShipSprites.field_c.addLast(param0 - 85, var6);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1_ref = decompiledCaughtException;
          throw SavedRasterState.wrapClientException((Throwable) ((Object) var1_ref), "n.I(" + param0 + ')');
        }
    }

    public static void clearLogoMeshSupportReferences(byte param0) {
        if (param0 > -1) {
          return;
        }
        try {
          field_i = null;
        } catch (RuntimeException runtimeException) {
          throw SavedRasterState.wrapClientException((Throwable) ((Object) runtimeException), "n.C(" + param0 + ')');
        }
    }

    final void translateVertices(byte param0, int param1, int param2, int param3) {
        int var5_int = 0;
        int var6 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var5 = null;
        var6 = stellarshard.field_B;
        try {
          if (param0 != 108) {
            this.field_s = (short[]) null;
          }
          var5_int = 0;
          while (this.field_n > var5_int) {
            this.field_f[var5_int] = (short)(this.field_f[var5_int] + param3);
            this.field_b[var5_int] = (short)(this.field_b[var5_int] + param1);
            this.field_a[var5_int] = (short)(this.field_a[var5_int] + param2);
            var5_int++;
            if (var6 != 0) {
              return;
            }
          }
          this.invalidateMeshBounds((byte) -94);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          throw SavedRasterState.wrapClientException((Throwable) ((Object) var5), "n.B(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ')');
        }
    }

    final static LoginIdentifier buildAccountNameLookupIdentifier(int param0) {
        String var1 = null;
        RuntimeException var1_ref = null;
        LoginIdentifier stackIn_9_0 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != 20) {
            field_d = 56;
          }
          var1 = StatefulSpriteWidgetRenderer.getAccountLoginIdentifier(-5);
          if (null != var1 &&
            var1.indexOf('@') >= 0) {
            var1 = "";
          }
          stackIn_9_0 = new LoginIdentifier(StatefulSpriteWidgetRenderer.getAccountLoginIdentifier(-5), DirectByteStorage.isAccountNameCheckRequested((byte) 105));
          return stackIn_9_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1_ref = decompiledCaughtException;
          throw SavedRasterState.wrapClientException((Throwable) ((Object) var1_ref), "n.A(" + param0 + ')');
        }
    }

    StartupLogoMesh() {
        this.field_N = (byte) 0;
        this.field_p = false;
    }

    static {
    }
}
