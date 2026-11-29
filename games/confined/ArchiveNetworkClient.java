/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class ArchiveNetworkClient {
    static String[] field_c;
    SecondaryNodeDeque field_o;
    static PacketBuffer field_b;
    static int field_k;
    SecondaryNodeDeque field_j;
    SecondaryNodeDeque field_g;
    SecondaryNodeDeque field_n;
    int field_l;
    PacketBuffer field_i;
    long field_h;
    volatile int field_a;
    byte field_d;
    PacketBuffer field_m;
    volatile int field_e;
    NetworkArchiveRequest field_f;

    final boolean isPriorityQueueFull(int param0) {
        int var2 = -97 % ((31 - param0) / 58);
        return this.getPriorityRequestCount(-28475) >= 20 ? true : false;
    }

    final int getPriorityRequestCount(int param0) {
        if (param0 == -28475) {
          return this.field_o.size(true) + this.field_j.size(true);
        }
        this.getPrefetchRequestCount((byte) -99);
        return this.field_o.size(true) + this.field_j.size(true);
    }

    public static void clearArchiveTransportStatics(byte param0) {
        if (param0 != -88) {
          ArchiveNetworkClient.drawStartupLogoFrame(97, -16, 45);
          field_b = null;
          field_c = null;
          return;
        }
        field_b = null;
        field_c = null;
    }

    final NetworkArchiveRequest enqueueRequest(int param0, boolean param1, int param2, int param3, byte param4) {
        NetworkArchiveRequest stackIn_2_0 = null;
        boolean stackIn_3_1 = false;
        long var6;
        NetworkArchiveRequest var8;
        var6 = (long)param3 + ((long)param0 << 32);
        var8 = new NetworkArchiveRequest();
        stackIn_2_0 = var8;
        stackIn_3_1 = (!param1) ? false : true;
        stackIn_2_0.field_t = stackIn_3_1;
        var8.field_r = var6;
        var8.field_z = param4;
        if (param2 != -1911606496) {
          ArchiveNetworkClient.createCenterOnlyNineSlice(-99, (byte) -57);
        }
        if (!param1) {
          if (this.getPrefetchRequestCount((byte) -5) >= 20) {
            throw new RuntimeException();
          }
          this.field_g.addLast(var8, (byte) -22);
          return var8;
        }
        if (this.getPriorityRequestCount(-28475) >= 20) {
          throw new RuntimeException();
        }
        this.field_o.addLast(var8, (byte) -118);
        return var8;
    }

    abstract void resetAfterValidationFailure(boolean param0);

    final boolean isPrefetchQueueFull(int param0) {
        if (param0 <= -123) {
          return this.getPrefetchRequestCount((byte) -5) >= 20 ? true : false;
        }
        this.field_n = (SecondaryNodeDeque) null;
        return this.getPrefetchRequestCount((byte) -5) >= 20 ? true : false;
    }

    final static void writeEncryptedCredentialPayload(PacketBuffer param0, java.math.BigInteger param1, PacketBuffer param2, int param3, java.math.BigInteger param4) {
        try {
          EnemyShip.writeRsaXteaEnvelope(param2, param1, 44, param3, param0.payload, param4, param0.position);
        } catch (RuntimeException runtimeException) {
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) runtimeException), "jf.M(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ',' + (param4 != null ? "{...}" : "null") + ')');
        }
    }

    final static QuickChatParameterType findQuickChatParameterType(byte param0, int param1) {
        int var3 = 0;
        QuickChatParameterType[] var2;
        int var4;
        QuickChatParameterType[] var5;
        var4 = Confined.field_J ? 1 : 0;
        var5 = AcceleratingProjectile.getQuickChatParameterTypes(20253);
        var2 = var5;
        if (param0 <= 123) {
          return (QuickChatParameterType) null;
        }
        for (var3 = 0; var5.length > var3; var3++) {
          if (param1 == var5[var3].field_e) {
            return var5[var3];
          }
        }
        return null;
    }

    abstract boolean pollNetwork(byte param0);

    final int getPrefetchRequestCount(byte param0) {
        if (param0 == -5) {
          return this.field_g.size(true) + this.field_n.size(true);
        }
        this.field_h = -5L;
        return this.field_g.size(true) + this.field_n.size(true);
    }

    abstract void attachSocket(boolean param0, Object param1, byte param2);

    final static void drawStartupLogoFrame(int param0, int param1, int param2) {
        int var6 = 0;
        int var7 = 0;
        int var8 = Confined.field_J ? 1 : 0;
        int var6Lifetime1;
        int var6Lifetime2;
        int var6Lifetime3;
        int var7Lifetime1;
        int var7Lifetime2;
        int var7Lifetime3;
        int var7Lifetime4;
        int var7Lifetime5;
        int var7Lifetime6;
        int var7Lifetime7;
        int var6Lifetime4;
        int var7Lifetime8;
        int var7Lifetime9;
        int var6Lifetime1Lifetime1;
        int var7Lifetime1Lifetime1;
        int var7Lifetime1Lifetime2;
        int var7Lifetime1Lifetime3;
        int var7Lifetime1Lifetime4;
        int var7Lifetime1Lifetime5;
        int var7Lifetime4Lifetime1;
        if (!(0 <= GuestPlayConfirmationForm.field_H)) {
          return;
        }
        int var3 = param1 - 135;
        int var4 = -35 + param2;
        int var5 = param0;
        if (GuestPlayConfirmationForm.field_H < 75) {
          var5 = (GuestPlayConfirmationForm.field_H << 8) / 75;
        }
        if (!(GuestPlayConfirmationForm.field_H <= 200)) {
          var5 = (-GuestPlayConfirmationForm.field_H + 250 << 8) / 50;
        }
        EnemyEnergyBolt.pushSpriteRasterTarget(ResourceArchive.field_a, -8409);
        TriangleRasterizer.useRasterClip();
        SoftwareRasterizer.clearRaster();
        StartupLogoAndDisplayOptions.drawStartupLogoMeshes(false);
        if (var5 < 256) {
          SoftwareRasterizer.fillRectangleAlpha(0, 0, SoftwareRasterizer.field_g, SoftwareRasterizer.field_l, 0, -var5 + 256);
          StripedProgressWidget.popSpriteRasterTarget(false);
          if (GuestPlayConfirmationForm.field_H < 150) {
            ResourceArchive.field_a.drawHalfSize(var3, var4);
          } else {
            ArchiveLoadingProgress.field_b.drawWithOpacity(var3 + 15, var4 + 10, var5);
          }
          var6 = GuestPlayConfirmationForm.field_H - 125;
          if (var6 <= 0) {
            var6 = GuestPlayConfirmationForm.field_H - 140;
            if (var6 > 0) {
              var7 = 256;
              if (var6 < 20) {
                var7 = 256 * var6 / 20;
              }
              BitLengthAndHudAssets.field_a.drawWithOpacity(var3 + 15, var4 + 10, var7 * var5 >> 8);
            }
            return;
          }
          if (50 > var6) {
            if (var6 < 20) {
              var7Lifetime8 = var6 * 256 / 20;
              KeyboardInput.field_c.drawAdditive(var3, var4, var7Lifetime8);
            } else {
              if (var6 >= 30) {
                var7Lifetime8 = (-var6 + 50) * 256 / 20;
                KeyboardInput.field_c.drawAdditive(var3, var4, var7Lifetime8);
              } else {
                KeyboardInput.field_c.drawAdditive(var3, var4, 256);
              }
            }
            var6 = GuestPlayConfirmationForm.field_H - 140;
            if (var6 > 0) {
              var7Lifetime8 = 256;
              if (var6 < 20) {
                var7Lifetime8 = 256 * var6 / 20;
              }
              BitLengthAndHudAssets.field_a.drawWithOpacity(var3 + 15, var4 + 10, var7Lifetime8 * var5 >> 8);
            }
            return;
          }
          var6Lifetime4 = GuestPlayConfirmationForm.field_H - 140;
          if (var6Lifetime4 > 0) {
            var7Lifetime9 = 256;
            if (var6Lifetime4 < 20) {
              var7Lifetime9 = 256 * var6Lifetime4 / 20;
            }
            BitLengthAndHudAssets.field_a.drawWithOpacity(var3 + 15, var4 + 10, var7Lifetime9 * var5 >> 8);
          }
          return;
        }
        StripedProgressWidget.popSpriteRasterTarget(false);
        if (GuestPlayConfirmationForm.field_H < 150) {
          ResourceArchive.field_a.drawHalfSize(var3, var4);
          var6Lifetime1 = GuestPlayConfirmationForm.field_H - 125;
          if (var6Lifetime1 <= 0) {
            var6Lifetime1 = GuestPlayConfirmationForm.field_H - 140;
            if (var6Lifetime1 > 0) {
              var7Lifetime1 = 256;
              if (var6Lifetime1 < 20) {
                var7Lifetime1 = 256 * var6Lifetime1 / 20;
              }
              BitLengthAndHudAssets.field_a.drawWithOpacity(var3 + 15, var4 + 10, var7Lifetime1 * var5 >> 8);
            }
            return;
          }
          if (50 <= var6Lifetime1) {
            var6Lifetime1 = GuestPlayConfirmationForm.field_H - 140;
            if (var6Lifetime1 > 0) {
              var7Lifetime1Lifetime1 = 256;
              if (var6Lifetime1 < 20) {
                var7Lifetime1Lifetime1 = 256 * var6Lifetime1 / 20;
              }
              BitLengthAndHudAssets.field_a.drawWithOpacity(var3 + 15, var4 + 10, var7Lifetime1Lifetime1 * var5 >> 8);
            }
            return;
          }
          if (var6Lifetime1 < 20) {
            var7Lifetime1Lifetime2 = var6Lifetime1 * 256 / 20;
            KeyboardInput.field_c.drawAdditive(var3, var4, var7Lifetime1Lifetime2);
            var6Lifetime1 = GuestPlayConfirmationForm.field_H - 140;
            if (var6Lifetime1 > 0) {
              var7Lifetime1Lifetime2 = 256;
              if (var6Lifetime1 < 20) {
                var7Lifetime1Lifetime2 = 256 * var6Lifetime1 / 20;
              }
              BitLengthAndHudAssets.field_a.drawWithOpacity(var3 + 15, var4 + 10, var7Lifetime1Lifetime2 * var5 >> 8);
            }
            return;
          }
          if (var6Lifetime1 < 30) {
            KeyboardInput.field_c.drawAdditive(var3, var4, 256);
            var6Lifetime1 = GuestPlayConfirmationForm.field_H - 140;
            if (var6Lifetime1 > 0) {
              var7Lifetime1Lifetime3 = 256;
              if (var6Lifetime1 < 20) {
                var7Lifetime1Lifetime3 = 256 * var6Lifetime1 / 20;
              }
              BitLengthAndHudAssets.field_a.drawWithOpacity(var3 + 15, var4 + 10, var7Lifetime1Lifetime3 * var5 >> 8);
            }
            return;
          }
          var7Lifetime1Lifetime4 = (-var6Lifetime1 + 50) * 256 / 20;
          KeyboardInput.field_c.drawAdditive(var3, var4, var7Lifetime1Lifetime4);
          var6Lifetime1Lifetime1 = GuestPlayConfirmationForm.field_H - 140;
          if (var6Lifetime1Lifetime1 > 0) {
            var7Lifetime1Lifetime5 = 256;
            if (var6Lifetime1Lifetime1 < 20) {
              var7Lifetime1Lifetime5 = 256 * var6Lifetime1Lifetime1 / 20;
            }
            BitLengthAndHudAssets.field_a.drawWithOpacity(var3 + 15, var4 + 10, var7Lifetime1Lifetime5 * var5 >> 8);
          }
          return;
        }
        ArchiveLoadingProgress.field_b.drawWithOpacity(var3 + 15, var4 + 10, var5);
        var6Lifetime2 = GuestPlayConfirmationForm.field_H - 125;
        if (var6Lifetime2 <= 0) {
          var6Lifetime2 = GuestPlayConfirmationForm.field_H - 140;
          if (var6Lifetime2 > 0) {
            var7Lifetime2 = 256;
            if (var6Lifetime2 < 20) {
              var7Lifetime2 = 256 * var6Lifetime2 / 20;
            }
            BitLengthAndHudAssets.field_a.drawWithOpacity(var3 + 15, var4 + 10, var7Lifetime2 * var5 >> 8);
          }
          return;
        }
        if (50 <= var6Lifetime2) {
          var6Lifetime2 = GuestPlayConfirmationForm.field_H - 140;
          if (var6Lifetime2 > 0) {
            var7Lifetime3 = 256;
            if (var6Lifetime2 < 20) {
              var7Lifetime3 = 256 * var6Lifetime2 / 20;
            }
            BitLengthAndHudAssets.field_a.drawWithOpacity(var3 + 15, var4 + 10, var7Lifetime3 * var5 >> 8);
          }
          return;
        }
        if (var6Lifetime2 < 20) {
          var7Lifetime4 = var6Lifetime2 * 256 / 20;
          KeyboardInput.field_c.drawAdditive(var3, var4, var7Lifetime4);
          var6Lifetime2 = GuestPlayConfirmationForm.field_H - 140;
          if (var6Lifetime2 > 0) {
            var7Lifetime4Lifetime1 = 256;
            if (var6Lifetime2 < 20) {
              var7Lifetime4Lifetime1 = 256 * var6Lifetime2 / 20;
            }
            BitLengthAndHudAssets.field_a.drawWithOpacity(var3 + 15, var4 + 10, var7Lifetime4Lifetime1 * var5 >> 8);
          }
          return;
        }
        if (var6Lifetime2 < 30) {
          KeyboardInput.field_c.drawAdditive(var3, var4, 256);
          var6Lifetime2 = GuestPlayConfirmationForm.field_H - 140;
          if (var6Lifetime2 > 0) {
            var7Lifetime5 = 256;
            if (var6Lifetime2 < 20) {
              var7Lifetime5 = 256 * var6Lifetime2 / 20;
            }
            BitLengthAndHudAssets.field_a.drawWithOpacity(var3 + 15, var4 + 10, var7Lifetime5 * var5 >> 8);
          }
          return;
        }
        var7Lifetime6 = (-var6Lifetime2 + 50) * 256 / 20;
        KeyboardInput.field_c.drawAdditive(var3, var4, var7Lifetime6);
        var6Lifetime3 = GuestPlayConfirmationForm.field_H - 140;
        if (var6Lifetime3 > 0) {
          var7Lifetime7 = 256;
          if (var6Lifetime3 < 20) {
            var7Lifetime7 = 256 * var6Lifetime3 / 20;
          }
          BitLengthAndHudAssets.field_a.drawWithOpacity(var3 + 15, var4 + 10, var7Lifetime7 * var5 >> 8);
        }
    }

    final static RgbSprite[] createCenterOnlyNineSlice(int param0, byte param1) {
        RgbSprite[] var3 = new RgbSprite[9];
        RgbSprite[] var2 = var3;
        if (param1 >= 2) {
          var3[4] = ChargeCannonProjectile.createSolidSquareSprite(64, true, param0);
          return var2;
        }
        return (RgbSprite[]) null;
    }

    abstract void close(int param0);

    ArchiveNetworkClient() {
        this.field_o = new SecondaryNodeDeque();
        this.field_j = new SecondaryNodeDeque();
        this.field_g = new SecondaryNodeDeque();
        this.field_n = new SecondaryNodeDeque();
        this.field_i = new PacketBuffer(6);
        this.field_d = (byte) 0;
        this.field_a = 0;
        this.field_e = 0;
        this.field_m = new PacketBuffer(10);
    }

    static {
        field_c = new String[]{"Pwn a Level<nbsp>3 boss", "Defeat the second boss", "Defeat the third boss", "Defeat the fourth boss", "Defeat the fifth boss", "Defeat the head of the FunOrb team", "Complete the game in hard mode", "Get five wing pods during Levels 13 to<nbsp>16", "Get five wing pods during Levels 9 to<nbsp>12", "Get five wing pods by Level<nbsp>8", "Die in a nuclear explosion", "Blow up every alien in the first level", "Blow up every alien in the first two levels", "Defeat one of the first three bosses without letting any of its pilots escape", "Don't let a boss ram you (and don't hit the tunnel)", "Nuke a rock field", "Finish the game with four nuclear missiles", "Reach Level<nbsp>20 using only missiles", "Complete the game using only missiles and lightning", "Lose your shield on Level<nbsp>13 or later and survive"};
    }
}
