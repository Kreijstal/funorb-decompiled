/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class DefenceGameView {
    private int field_u;
    static MouseInputListener field_q;
    private int[] field_d;
    private int field_o;
    private int field_n;
    private int field_h;
    private int field_m;
    private IntrusiveDeque field_v;
    private boolean field_g;
    private int field_p;
    static char[] field_r;
    private boolean field_j;
    private int field_e;
    private int field_t;
    private DefencePlayerState field_s;
    private int field_a;
    int field_b;
    private int field_f;
    int field_i;
    static GameConnectionPhase field_w;
    private int field_c;
    private int field_x;
    private boolean field_k;
    private int field_l;

    final void drawDefenceGame(int param0, boolean param1) {
        String[] array$0 = null;
        int stackIn_109_1 = 0;
        int stackIn_130_0 = 0;
        int stackIn_138_0 = 0;
        int stackIn_138_1 = 0;
        String[] stackIn_140_0 = null;
        String[] stackIn_140_1 = null;
        int stackIn_140_2 = 0;
        String stackIn_141_3 = null;
        int stackIn_144_0 = 0;
        int stackIn_162_0 = 0;
        int stackIn_162_1 = 0;
        int stackIn_236_0 = 0;
        int stackIn_236_1 = 0;
        int stackIn_243_0 = 0;
        int stackIn_434_0 = 0;
        int stackIn_437_0 = 0;
        int stackIn_443_0 = 0;
        int stackIn_446_0 = 0;
        int stackIn_458_0 = 0;
        int stackIn_461_0 = 0;
        int stackIn_473_0 = 0;
        int stackIn_473_1 = 0;
        int var3_int = 0;
        Turret var3 = null;
        int var4 = 0;
        EnemyOrb var4_ref_pd = null;
        String[] var4_ref_String__ = null;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        Turret var8_ref_kb = null;
        int var9 = 0;
        String var9_ref_String = null;
        int var10 = 0;
        int var11 = 0;
        int[] var11_ref_int__ = null;
        int var12 = 0;
        int var13 = 0;
        RgbSprite var13_ref_hj = null;
        int var14_int = 0;
        String var14 = null;
        int var15 = 0;
        Object var15_ref = null;
        String var15_ref_String = null;
        int var16 = 0;
        int var17 = 0;
        int var18 = 0;
        int var19 = 0;
        int var20 = 0;
        Object var21 = null;
        Object var22 = null;
        Object var23 = null;
        Object var24 = null;
        Turret var25 = null;
        RgbSprite var26 = null;
        int[] var27 = null;
        String var28 = null;
        RgbSprite var29 = null;
        RgbSprite var30 = null;
        String[][] var31 = null;
        String var32 = null;
        int[] var33 = null;
        EnemyOrb var34 = null;
        EnemyOrb var35 = null;
        WorldParticle var36 = null;
        ResourceOrb var37 = null;
        var21 = null;
        var22 = null;
        var23 = null;
        var24 = null;
        var20 = OrbDefence.field_D ? 1 : 0;
        ActiveDefenceRunState.field_c.field_f.drawVisibleTileLayer(this.field_h, -32, this.field_t, false);
        ActiveDefenceRunState.field_c.field_f.drawVisibleTileLayer(this.field_h, 121, this.field_t, true);
        var34 = (EnemyOrb) (this.field_v.beginForward((byte) 115));
        scanLoop1: while (true) {
          if (var34 != null) {
            var34.drawEnemyOrb(this.field_t, (byte) 100, this.field_h);
            var34 = (EnemyOrb) (this.field_v.nextForward(param0 ^ 855));
            if (var20 == 0) {
              continue;
            }
          } else {
            if (3 < this.field_b) {
              if (200 >= this.field_u) {
                break scanLoop1;
              }
              SoftwareRasterizer.fillRectangleAlpha(0, 0, 640, 480, 0, this.field_u - 200);
              if (var20 == 0) {
                break scanLoop1;
              }
            }
          }
          if (this.field_u > 0) {
            SoftwareRasterizer.fillRectangleAlpha(0, 0, 640, 480, 0, this.field_u);
          }
          break;
        }
        var3_int = -this.field_t + DualLinkDequeIterator.field_e * SectorCacheStore.field_a + (320 - DualLinkDequeIterator.field_e / 2);
        var4 = LoginPasswordSupport.field_b * DualLinkDequeIterator.field_e + 240 - DualLinkDequeIterator.field_e / 2 - this.field_h;
        var5 = SectorCacheStore.field_a + ActiveDefenceRunState.field_c.field_f.field_c * LoginPasswordSupport.field_b;
        var6 = 16724787;
        var7 = ResourceOrb.getTurretFootprintSize((byte) 47, this.field_f);
        if (var5 >= 0 &&
          ActiveDefenceRunState.field_c.field_f.field_i > var5) {
          if (this.canPlaceTurretAtTile(var7, param0 + 22725, var5) && (6 != this.field_f ||
            this.packDirectionalTurretPlacementLengths(var5, var7, (byte) -40) != 0)) {
            var6 = 65399;
            if ((var20 != 0) &&
              (ActiveDefenceRunState.field_c.field_f.field_o[var5] == 7)) {
              var6 = 16777011;
            }
          } else {
            if (ActiveDefenceRunState.field_c.field_f.field_o[var5] == 7) {
              var6 = 16777011;
            }
          }
        }
        var8 = 0;
        if (var6 == 65399) {
          if (ActiveDefenceRunState.field_c.field_e[0].getAvailableResources(true) >= ContextualClientException.field_a[this.field_f][0]) {
            if (this.field_f == 0) {
              var8 = 10;
            }
            if (this.field_f == 1) {
              var8 = 8;
            }
            if (this.field_f == 2) {
              var8 = 20;
            }
            if (this.field_f == 3) {
              var8 = 6;
            }
            if (this.field_f == 4) {
              var8 = 30;
            }
            if (5 == this.field_f) {
              var8 = 6;
              if (var20 != 0) {
                var6 = 16724787;
              }
            }
          } else {
            var6 = 16724787;
          }
        }
        if (var6 == 16777011) {
          var25 = ActiveDefenceRunState.field_c.findTurretAtTile(var5, param0 ^ 123);
          if (var25 != null &&
            6 != var25.field_C) {
            var4 = -(DualLinkDequeIterator.field_e / 2) + DualLinkDequeIterator.field_e * var25.field_h + (240 - this.field_h);
            var3_int = -(DualLinkDequeIterator.field_e / 2) + DualLinkDequeIterator.field_e * var25.field_g + 320 - this.field_t;
            var8 = var25.field_l;
            var5 = ActiveDefenceRunState.field_c.field_f.field_c * var25.field_h + var25.field_g;
            var7 = ResourceOrb.getTurretFootprintSize((byte) 47, var25.field_C);
          }
        }
        var26 = new RgbSprite(64, 64);
        var26.bindAsRenderTarget();
        if (this.field_f == 0) {
          TrackedSoundEffect.field_g[0].drawRotated(32 + DualLinkDequeIterator.field_e / 2, 27 + DualLinkDequeIterator.field_e / 2, 0, 1300);
        }
        if (this.field_f == 1) {
          TrackedSoundEffect.field_g[7].drawRotated(32 + DualLinkDequeIterator.field_e, DualLinkDequeIterator.field_e + 27, 0, 1950);
        }
        if (this.field_f == 2) {
          TrackedSoundEffect.field_g[14].drawRotated(32 + DualLinkDequeIterator.field_e, DualLinkDequeIterator.field_e + 27, 0, 1950);
        }
        if (3 == this.field_f) {
          TrackedSoundEffect.field_g[21].drawRotated(DualLinkDequeIterator.field_e / 2 + 32, 27 + DualLinkDequeIterator.field_e / 2, 0, 1300);
        }
        if (4 == this.field_f) {
          TrackedSoundEffect.field_g[28].drawRotated(32 + DualLinkDequeIterator.field_e * 3 / 2, 27 + 3 * DualLinkDequeIterator.field_e / 2, 0, 2600);
        }
        if (this.field_f == 5) {
          TrackedSoundEffect.field_g[35].drawRotated(DualLinkDequeIterator.field_e + 32, DualLinkDequeIterator.field_e + 27, 0, 1950);
        }
        if (6 == this.field_f) {
          TrackedSoundEffect.field_g[42].drawRotated(DualLinkDequeIterator.field_e / 2 + 32, DualLinkDequeIterator.field_e / 2 + 27, 0, 1300);
        }
        var10 = 0;
        do {
          if (!(var10 < var26.field_v.length)) {
            BufferedSocket.field_a.setAsRasterTarget(-40);
            break;
          }
          var11 = var26.field_v[var10];
          var12 = 255 & var11 | (var11 & 65280) >> 8 | var11 >> 16 & 255;
          var26.field_v[var10] = EditableTextField.bitwiseAnd(16711680, var12 * EditableTextField.bitwiseAnd(var6, 16711680) / 255) + (EditableTextField.bitwiseAnd(var12 * EditableTextField.bitwiseAnd(65280, var6) / 255, 65280) + EditableTextField.bitwiseAnd(255, var12 * EditableTextField.bitwiseAnd(255, var6) / 255));
          var10++;
        } while (var20 == 0);
        if (16777011 != var6) {
          var26.draw(var3_int - 32, -32 + var4);
          if (this.field_f == 6 &&
            this.canPlaceTurretAtTile(var7, 22727, var5)) {
            var10 = this.packDirectionalTurretPlacementLengths(var5, var7, (byte) -64);
            var11 = 255 & var10;
            if (0 < var11) {
              var12 = 320 + (DualLinkDequeIterator.field_e * (var11 + SectorCacheStore.field_a) + (-(DualLinkDequeIterator.field_e / 2) - this.field_t));
              var13 = -this.field_h + (DualLinkDequeIterator.field_e * LoginPasswordSupport.field_b + (240 - DualLinkDequeIterator.field_e / 2));
              var26.draw(-32 + var12, var13 - 32);
            }
            var12 = (65280 & var10) >> 8;
            if (var12 > 0) {
              var13 = (-var12 + SectorCacheStore.field_a) * DualLinkDequeIterator.field_e + (320 - (DualLinkDequeIterator.field_e / 2 + this.field_t));
              var14_int = -this.field_h + (-(DualLinkDequeIterator.field_e / 2) + 240 + LoginPasswordSupport.field_b * DualLinkDequeIterator.field_e);
              var26.draw(-32 + var13, var14_int - 32);
            }
            var13 = var10 >> 16 & 255;
            if (var13 > 0) {
              var14_int = -this.field_t + (-(DualLinkDequeIterator.field_e / 2) + DualLinkDequeIterator.field_e * SectorCacheStore.field_a) + 320;
              var15 = -this.field_h + ((var13 + LoginPasswordSupport.field_b) * DualLinkDequeIterator.field_e + 240) - DualLinkDequeIterator.field_e / 2;
              var26.draw(-32 + var14_int, -32 + var15);
            }
            var14_int = (var10 & -16777216) >> 24;
            if (var14_int > 0) {
              var15 = DualLinkDequeIterator.field_e * SectorCacheStore.field_a + 320 - DualLinkDequeIterator.field_e / 2 - this.field_t;
              var16 = -this.field_h + 240 + ((-var14_int + LoginPasswordSupport.field_b) * DualLinkDequeIterator.field_e - DualLinkDequeIterator.field_e / 2);
              var26.draw(-32 + var15, -32 + var16);
            }
          }
        }
        boolean decompiledFrameCompleted2 = true;
        if (var8 > 0) {
          var10 = DualLinkDequeIterator.field_e;
          var12 = 0;
          while (var12 < 16) {
            var12++;
            if (var20 != 0) {
              decompiledFrameCompleted2 = false;
              break;
            }
          }
          if (decompiledFrameCompleted2) {
            var33 = new int[256];
            var27 = var33;
            var11_ref_int__ = var27;
            var4 = var4 + (var7 - 1) * var10;
            var12 = 0;
            while (true) {
              if (var12 < 4) {
                var11_ref_int__[4 - var12] = -(var12 * 4112) - (-32896 - 2097152 * (4 - var12));
                var11_ref_int__[4 + var12] = 32896 - (4112 * var12 + var12 * 2097152 - 8388608);
                var12++;
                if (var20 == 0) {
                  continue;
                }
              } else {
                var3_int = var3_int + var10 * (var7 - 1);
              }
              break;
            }
            SoftwareRasterizer.addRadialGlow(var3_int << 4, var4 << 4, var10 * var8 << 4, 32, var33);
          }
        }
        var3 = (Turret) (ActiveDefenceRunState.field_c.field_o.beginForward((byte) 116));
        do {
          if (var3 == null) {
            var3 = (Turret) (ActiveDefenceRunState.field_c.field_o.beginForward((byte) 122));
            break;
          }
          var3.drawTurret(this.field_t, this.field_h, param0 - 10);
          var3 = (Turret) (ActiveDefenceRunState.field_c.field_o.nextForward(param0 + 851));
        } while (var20 == 0);
        scanLoop2: while (true) {
          boolean decompiledFrameCompleted0 = true;
          boolean decompiledFrameCompleted1 = true;
          if (var3 != null) {
            stackIn_473_0 = -7;
            stackIn_473_1 = ~var3.field_C;
            if (var20 != 0) {
              while (true) {
                if (stackIn_473_0 == stackIn_473_1) {
                  var4 = var3.getPendingShotCount(100);
                  if (var4 > 0) {
                    var5 = DualLinkDequeIterator.field_e / 2 - this.field_t + var3.field_g * DualLinkDequeIterator.field_e + 320;
                    var6 = -24 + DualLinkDequeIterator.field_e * var3.field_h + (-this.field_h + 240);
                    RegistrationAgreementPane.field_I.drawCentred(Integer.toString(var4), var5, var6, 16777215, 0);
                    var3.drawPendingShots(this.field_t, (byte) -108, this.field_h);
                  }
                }
                var3 = (Turret) (ActiveDefenceRunState.field_c.field_o.nextForward(853));
                decompiledFrameCompleted1 = false;
                break;
              }
            }
            if (decompiledFrameCompleted1) {
              if (stackIn_473_0 == stackIn_473_1) {
                var4 = -this.field_t + var3.field_g * DualLinkDequeIterator.field_e + 320;
                var5 = 240 + DualLinkDequeIterator.field_e * var3.field_h - this.field_h;
                TrackedSoundEffect.field_g[1 + 7 * var3.field_C].drawRotated(var4, var5 - 5, 0, 1300);
              }
              var3 = (Turret) (ActiveDefenceRunState.field_c.field_o.nextForward(853));
              if (var20 == 0) {
                continue;
              }
            }
          }
          if (decompiledFrameCompleted1) {
            var35 = (EnemyOrb) (ActiveDefenceRunState.field_c.field_r.beginForward((byte) 127));
            while (var35 != null) {
              var35.drawEnemyOrb(this.field_t, (byte) 86, this.field_h);
              var35 = (EnemyOrb) (ActiveDefenceRunState.field_c.field_r.nextForward(853));
              if (var20 != 0) {
                decompiledFrameCompleted0 = false;
                break;
              }
            }
            if (decompiledFrameCompleted0) {
              var3 = (Turret) (ActiveDefenceRunState.field_c.field_o.beginForward((byte) 114));
              while (var3 != null) {
                stackIn_130_0 = ~var3.field_C;
                if (var20 != 0) {
                  break scanLoop2;
                }
                stackIn_109_1 = -6;
                if (stackIn_130_0 == stackIn_109_1) {
                  var4 = var3.getPendingShotCount(100);
                  if (var4 > 0) {
                    var5 = DualLinkDequeIterator.field_e / 2 - this.field_t + var3.field_g * DualLinkDequeIterator.field_e + 320;
                    var6 = -24 + DualLinkDequeIterator.field_e * var3.field_h + (-this.field_h + 240);
                    RegistrationAgreementPane.field_I.drawCentred(Integer.toString(var4), var5, var6, 16777215, 0);
                    var3.drawPendingShots(this.field_t, (byte) -108, this.field_h);
                  }
                }
                var3 = (Turret) (ActiveDefenceRunState.field_c.field_o.nextForward(853));
              }
            }
          }
          if (decompiledFrameCompleted0) {
            var36 = (WorldParticle) (ActiveDefenceRunState.field_c.field_h.beginForward((byte) 114));
            while (true) {
              if (var36 != null) {
                var36.drawParticle(this.field_t, this.field_h, (byte) 102);
                var36 = (WorldParticle) (ActiveDefenceRunState.field_c.field_h.nextForward(853));
                if (var20 == 0) {
                  continue;
                }
              } else {
                if (StagedArchiveLoader.field_c <= 0) {
                  break;
                }
              }
              var3_int = 16711680;
              if ((4 & StagedArchiveLoader.field_c) == 0) {
                var3_int = 16729156;
              }
              var4 = 8 + ClientFontResources.field_c.stringWidth(ArchiveIndex.field_j);
              if ((var4 / 2) > LockedLevelAndStartupSupport.field_a) {
                LockedLevelAndStartupSupport.field_a = var4 / 2;
              }
              if ((-(var4 / 2) + 640) < LockedLevelAndStartupSupport.field_a) {
                LockedLevelAndStartupSupport.field_a = -(var4 / 2) + 640;
              }
              SoftwareRasterizer.drawRectangleOutlineAlpha(-8 + LockedLevelAndStartupSupport.field_a - var4 / 2, ProxySocketConnector.field_f - 16, 16 + var4, 24, 16777215, 192);
              SoftwareRasterizer.fillRectangleAlpha(LockedLevelAndStartupSupport.field_a - (var4 / 2 + 8), ProxySocketConnector.field_f - 16, var4 + 16, 24, 0, 192);
              ClientFontResources.field_c.drawCentred(ArchiveIndex.field_j, -1 + LockedLevelAndStartupSupport.field_a, ProxySocketConnector.field_f, 0, 0);
              ClientFontResources.field_c.drawCentred(ArchiveIndex.field_j, LockedLevelAndStartupSupport.field_a, ProxySocketConnector.field_f - 1, 0, 0);
              ClientFontResources.field_c.drawCentred(ArchiveIndex.field_j, LockedLevelAndStartupSupport.field_a, ProxySocketConnector.field_f, var3_int, -1);
              break;
            }
          }
          stackIn_130_0 = 0;
          break;
        }
        var3_int = stackIn_130_0;
        var4_ref_pd = (EnemyOrb) (ActiveDefenceRunState.field_c.field_r.beginForward((byte) -18));
        boolean decompiledNaturalLoopExit2 = false;
        while (!(decompiledNaturalLoopExit2 = (var4_ref_pd == null))) {
          stackIn_138_0 = -1;
          stackIn_138_1 = ~var4_ref_pd.field_o;
          if (var20 == 0) {
            if (stackIn_138_0 > stackIn_138_1) {
              var3_int = var3_int + var4_ref_pd.field_o;
            }
            var4_ref_pd = (EnemyOrb) (ActiveDefenceRunState.field_c.field_r.nextForward(param0 + 851));
            continue;
          }
          break;
        }
        if (decompiledNaturalLoopExit2) {
          PasswordValidator.drawPlayfieldGlow((byte) 67);
          FullscreenNoticeType.field_a.drawOpaque(0, 0);
          TimedIncomingPacket.field_i.drawOpaque(0, 358);
          SoftwareRasterizer.setClip(0, 0, param0, 480);
          SoftwareRasterizer.fillRectangleVerticalGradient(0, 0, 640, 480, 11184810, 4605510);
          SoftwareRasterizer.setClip(638, 0, 640, 480);
          SoftwareRasterizer.fillRectangleVerticalGradient(0, 0, 640, 480, 11184810, 4605510);
          SoftwareRasterizer.resetClip();
          stackIn_138_0 = 2;
          stackIn_138_1 = 2;
        }
        SoftwareRasterizer.drawRectangleOutline(stackIn_138_0, stackIn_138_1, 636, 476, 0);
        array$0 = new String[13];
        stackIn_140_0 = array$0;
        stackIn_140_1 = array$0;
        stackIn_140_2 = 7;
        if (!PendingTurretShot.isFeatureFlagSet(0, false)) {
          stackIn_141_3 = LoginPasswordSupport.field_c;
        } else {
          stackIn_141_3 = ArchiveProvider.field_f;
        }
        stackIn_140_1[stackIn_140_2] = stackIn_141_3;
        stackIn_140_0[8] = ProxyAuthenticationRequiredException.field_b;
        stackIn_140_0[9] = SecondaryNodeHashTable.field_a;
        stackIn_140_0[10] = SpritePaletteDecodeState.field_a;
        stackIn_140_0[11] = SpritePaletteDecodeState.field_a;
        stackIn_140_0[12] = MenuOrbAnimation.field_a;
        var4_ref_String__ = stackIn_140_0;
        SoftwareRasterizer.setClip(177, 0, 462, 480);
        var5 = -79 + 79 * ActiveDefenceRunState.field_c.field_x;
        stackIn_144_0 = (ActiveDefenceRunState.field_c.field_x <= 0) ? 0 : 1;
        var6 = stackIn_144_0;
        if (0 < ActiveDefenceRunState.field_c.field_y) {
          var5 = var5 - ActiveDefenceRunState.field_c.field_y * 79 / 50;
          var6 = 0;
        }
        if (var3_int == 0) {
          var6 = 0;
        }
        var7 = 39;
        ArchiveLoadStage.field_e.draw(-var7 - var5 % ArchiveLoadStage.field_e.field_s, 358);
        ArchiveLoadStage.field_e.draw(-(var5 % ArchiveLoadStage.field_e.field_s) - (var7 - ArchiveLoadStage.field_e.field_s), 358);
        if (var6 != 0) {
          var8 = 276;
          var9 = 358;
          var10 = 79;
          var11 = 33;
          SoftwareRasterizer.fillRoundedRectangleAlpha(var8 - 8, var9 - 8, var10 + 16, var11 + 16, 8, 16776960, 64);
          SoftwareRasterizer.fillRoundedRectangleAlpha(var8 - 7, -7 + var9, 14 + var10, var11 + 14, 8, 16776960, 64);
          SoftwareRasterizer.fillRoundedRectangleAlpha(var8 - 6, -6 + var9, 12 + var10, 12 + var11, 8, 16776960, 64);
          SoftwareRasterizer.fillRoundedRectangleAlpha(-5 + var8, var9 - 5, var10 + 10, 10 + var11, 8, 16776960, 64);
          if (ActiveDefenceRunState.field_c.field_x % 11 != 0) {
            SoftwareRasterizer.fillRectangleVerticalGradient(var8, var9, var10, var11, 8947848, 65280);
            if (var20 != 0) {
              SoftwareRasterizer.fillRectangleVerticalGradient(var8, var9, var10, var11, 8947848, 16711680);
            }
          } else {
            SoftwareRasterizer.fillRectangleVerticalGradient(var8, var9, var10, var11, 8947848, 16711680);
          }
          MouseInputListener.field_a.drawScaledAdditive(var8, var9, var10, var11, 64);
          var8--;
          var11 += 2;
          var10 += 2;
          var9--;
          SoftwareRasterizer.drawRectangleOutline(var8, var9, var10, var11, 0);
          var10 += 2;
          var8--;
          var11 += 2;
          var9--;
          SoftwareRasterizer.drawRectangleOutline(var8, var9, var10, var11, 11184810);
          var9--;
          var11 += 2;
          var8--;
          var10 += 2;
          SoftwareRasterizer.drawRectangleOutline(var8, var9, var10, var11, 0);
        }
        var8 = 0;
        boolean decompiledNaturalLoopExit1 = false;
        while (!(decompiledNaturalLoopExit1 = (var8 >= 99))) {
          var28 = var4_ref_String__[DefaultTextWidgetRenderer.field_f[this.field_b][var8]];
          var9_ref_String = var28;
          stackIn_162_0 = 10;
          stackIn_162_1 = var8 % 11;
          if (var20 == 0) {
            if (stackIn_162_0 == stackIn_162_1) {
              var9_ref_String = CrossfadingMidiPcmStream.substituteIndexedPlaceholders(-415993727, new String[]{var28}, IndexedSpriteState.field_e);
            }
            TextHotspotBounds.field_t.drawCentredAlpha(Integer.toString(var8 + 1), -4 - var5 + (320 + 79 * var8), 387, 0, -1, 128);
            RegistrationAgreementPane.field_I.drawParagraph(var9_ref_String, -4 - var5 + (320 + 79 * var8) - 39 - 1, 358, 76, 33, 0, 0, 1, 1, 12);
            RegistrationAgreementPane.field_I.drawParagraph(var9_ref_String, -39 + 79 * var8 + (-var5 + 320) - 4, 357, 76, 33, 0, 0, 1, 1, 12);
            RegistrationAgreementPane.field_I.drawParagraph(var9_ref_String, -43 + (79 * var8 - var5 + 320), 358, 76, 33, 16777215, -1, 1, 1, 12);
            var8++;
            continue;
          }
          break;
        }
        if (decompiledNaturalLoopExit1) {
          SoftwareRasterizer.resetClip();
          RegistrationAgreementPane.field_I.drawCentred(Integer.toString(ActiveDefenceRunState.field_c.field_x), 111, 29, 0, 0);
          RegistrationAgreementPane.field_I.drawCentred(Integer.toString(ActiveDefenceRunState.field_c.field_x), 110, 30, 0, 0);
          RegistrationAgreementPane.field_I.drawCentred(Integer.toString(ActiveDefenceRunState.field_c.field_x), 111, 30, 16777215, -1);
          stackIn_162_0 = -ActiveDefenceRunState.field_c.field_i + ActiveDefenceRunState.field_c.field_g;
          stackIn_162_1 = 50;
        }
        var4 = stackIn_162_0 / stackIn_162_1;
        if (var4 < 0) {
          var4 = 0;
        }
        RegistrationAgreementPane.field_I.drawRightAligned(Integer.toString(var4), 200, 24, 16777215, -1);
        boolean decompiledSharedTail3 = !(0 < ActiveDefenceRunState.field_c.field_e[0].field_f);
        if (!decompiledSharedTail3) {
          RegistrationAgreementPane.field_I.drawString(CrossfadingMidiPcmStream.substituteIndexedPlaceholders(-415993727, new String[]{Integer.toString(ActiveDefenceRunState.field_c.field_e[0].field_d)}, AppletBrowserSupport.field_a), 400, 32, 16777215, -1);
          var4 = 32;
          var5 = 526;
          if (ArchiveRequest.field_m == 1) {
            var5 = 465;
            var4 = 48;
          }
          ClientFontResources.field_c.drawString(CrossfadingMidiPcmStream.substituteIndexedPlaceholders(-415993727, new String[]{Integer.toString(ActiveDefenceRunState.field_c.field_e[0].field_f)}, MembershipArtworkSupport.field_d), var5, var4, 16777215, -1);
          decompiledSharedTail3 = (var20 != 0);
        }
        if (decompiledSharedTail3) {
          RegistrationAgreementPane.field_I.drawString(CrossfadingMidiPcmStream.substituteIndexedPlaceholders(-415993727, new String[]{Integer.toString(ActiveDefenceRunState.field_c.field_e[0].field_d)}, AppletBrowserSupport.field_a), 400, 32, 16777215, -1);
        }
        var31 = new String[][]{new String[]{MusicPatchPcmStream.field_l, MusicPatchPcmStream.field_l + " I", MusicPatchPcmStream.field_l + " II", MusicPatchPcmStream.field_l + " III", WhirlpoolLookupTables.field_f, RegistrationAgreementPane.field_L}, new String[]{ClientResourceSupport.field_g, ClientResourceSupport.field_g + " I", ClientResourceSupport.field_g + " II", ClientResourceSupport.field_g + " III", GameSocketState.field_e, DefenceTileMap.field_b}, new String[]{ResourceOrb.field_o, ResourceOrb.field_o + " I", ResourceOrb.field_o + " II", ResourceOrb.field_o + " III", MatchingFieldValidator.field_o, NetworkArchiveRequest.field_r}, new String[]{ClientInputAndNoticeResources.field_g, ClientInputAndNoticeResources.field_g + " I", ClientInputAndNoticeResources.field_g + " II", ClientInputAndNoticeResources.field_g + " III", ConfirmedEmailAvailabilityValidator.field_q, AccountNameAndSpriteSupport.field_b}, new String[]{ByteArrayPoolSupport.field_c, ByteArrayPoolSupport.field_c + " I", ByteArrayPoolSupport.field_c + " II", ByteArrayPoolSupport.field_c + " III", MidiPcmStream.field_B, RegistrationAgreementPane.field_E}, new String[]{AchievementNotification.field_l, AchievementNotification.field_l + " I", AchievementNotification.field_l + " II", AchievementNotification.field_l + " III", CanvasRenderingSupport.field_c, AccountNameAndSpriteSupport.field_d}, new String[]{BoundedRandomAccessFile.field_c, BoundedRandomAccessFile.field_c, BoundedRandomAccessFile.field_c + " II", BoundedRandomAccessFile.field_c + " III", MidiPcmStream.field_B, RegistrationAgreementPane.field_E}};
        var5 = this.field_f;
        var6 = 0;
        var7 = LoginPasswordSupport.field_b * ActiveDefenceRunState.field_c.field_f.field_c + SectorCacheStore.field_a;
        if (var7 >= 0 &&
          var7 < ActiveDefenceRunState.field_c.field_f.field_i &&
          ActiveDefenceRunState.field_c.field_f.field_o[var7] == 7) {
          var8_ref_kb = ActiveDefenceRunState.field_c.findTurretAtTile(var7, 126);
          if (var8_ref_kb != null) {
            var6 = var8_ref_kb.field_F + 1;
            var5 = var8_ref_kb.field_C;
          }
        }
        var7 = 0;
        boolean decompiledNaturalLoopExit0 = false;
        while (!(decompiledNaturalLoopExit0 = (var7 >= 5))) {
          var8 = var7;
          stackIn_236_0 = 3;
          stackIn_236_1 = this.field_b;
          if (var20 == 0) {
            boolean decompiledFrameRemainder2 = true;
            if (stackIn_236_0 < stackIn_236_1) {
              if (var7 != 3) {
                if ((var7 == 4)) {
                  var8 = 6;
                }
                decompiledFrameRemainder2 = false;
              }
              else {
                var8 = 5;
              }
            }
            var9 = 56;
            var10 = TickSliderPainter.field_c[0].field_s;
            var11 = 320 - var10 / 2 - (var9 * 2 - var9 * var7);
            var12 = 405;
            if (ViewportSizingController.field_j[var8] >= 0) {
              TickSliderPainter.field_c[1].draw(var11, var12);
              if (~this.field_f == ~var8) {
                SoftwareRasterizer.drawRectangleBorderAlpha(var11, var12, var10, var10, 3, 16777215, 128);
              }
              if (!(AccountNameAndSpriteSupport.field_a < var11) &&
                !(var12 > DiskCacheWorker.field_d) &&
                !(AccountNameAndSpriteSupport.field_a >= var10 + var11) &&
                !(DiskCacheWorker.field_d >= (var12 + var10))) {
                SoftwareRasterizer.fillRectangleAlpha(var11 + 6, var12 + 6, var10 - 12, var10 - 12, 16777215, 128);
                var6 = 0;
                var5 = var8;
                if (CheckboxWidget.field_G == 1 &&
                  var8 != this.field_f) {
                  this.field_f = var8;
                  MouseInputListener.playSoundEffect(IntrusiveNodeHashTable.field_a[2], (byte) -11);
                }
              }
            } else {
              TickSliderPainter.field_c[0].draw(var11, var12);
            }
            SoftwareRasterizer.setClip(var11 + 6, var12, var11 + 46, 46 + var12);
            if (ViewportSizingController.field_j[var8] >= 3) {
              var12 += 10;
              var11 += 10;
              TrackedSoundEffect.field_g[0 + 7 * var8].drawHalfSize(var11, var12);
              if (var8 <= 3) {
                var12 += 4;
              }
              if (3 == var8) {
                var12 -= 4;
              }
              if (var8 == 5) {
                var29 = TrackedSoundEffect.field_g[7 * var8 + 6];
                var13_ref_hj = var29;
                var13_ref_hj.drawRotatedAboutNearest(var29.field_s << 3, var29.field_t << 3, 16 + var11 << 4, 10 + var12 << 4, ActiveDefenceRunState.field_c.field_i * 1000, 2048);
              } else {
                TrackedSoundEffect.field_g[7 * var8 + 6].drawRotatedAboutNearest(512, 128, var11 + 16 << 4, var12 + 6 << 4, (int)(Math.sin(0.1 * (double)ActiveDefenceRunState.field_c.field_i + (double)var8) * 10000.0), 2048);
              }
              if (var8 == 5) {
                var12 -= 2;
              }
              if (var8 <= 3) {
                var12 -= 4;
              }
              if (var8 == 2) {
                var12 -= 4;
              }
              if (var8 == 3) {
                var12 -= 2;
              }
              if (var8 == 4) {
                var12 -= 8;
              }
              TrackedSoundEffect.field_g[7 * var8 + 1].drawHalfSize(var11, var12);
            } else if (0 > ViewportSizingController.field_j[var8]) {
              DelegatingCanvas.field_d.drawQuarterSizeAveraged(10 + var11, var12 + 10);
            } else {
              var11 += 10;
              var12 += 10;
              TrackedSoundEffect.field_g[var8 * 7 + 0].drawHalfSize(var11, var12);
              if (var8 != 5) {
                TrackedSoundEffect.field_g[var8 * 7 + 2].drawRotatedAboutNearest(512, 256, 16 + var11 << 4, 6 + var12 << 4, (int)(Math.sin(0.1 * (double)ActiveDefenceRunState.field_c.field_i + (double)var8) * 10000.0), 2048);
              } else {
                var30 = TrackedSoundEffect.field_g[2 + 7 * var8];
                var13_ref_hj = var30;
                var13_ref_hj.drawRotatedAboutNearest(var30.field_s << 3, var30.field_t << 3, var11 + 16 << 4, var12 + 10 << 4, ActiveDefenceRunState.field_c.field_i * 1000, 2048);
              }
              if (var8 == 2) {
                var12 -= 4;
              }
              if (3 == var8) {
                var12 -= 6;
              }
              if (4 == var8) {
                var12 -= 8;
              }
              TrackedSoundEffect.field_g[var8 * 7 + 1].drawHalfSize(var11, var12);
            }
            SoftwareRasterizer.resetClip();
            var7++;
            continue;
          }
          break;
        }
        if (decompiledNaturalLoopExit0) {
          RegistrationAgreementPane.field_I.drawCentred(var31[var5][var6], 549, 380, 16777215, -1);
          stackIn_236_0 = 0;
          stackIn_236_1 = var5;
        }
        if (stackIn_236_0 != stackIn_236_1 &&
          var5 != 1 &&
          var5 != 4) {
          if (var5 == 3) {
            stackIn_243_0 = 2;
          } else {
            stackIn_243_0 = 1;
          }
        } else {
          stackIn_243_0 = 0;
        }
        var7 = stackIn_243_0;
        if (var5 == 6) {
          var7 = 3;
        }
        if (5 == var5) {
          var7 = 0;
        }
        var8 = 1;
        var9 = 5;
        var10 = 25;
        var11 = 40;
        var12 = 30;
        var13 = 0;
        switch (var5) {
          case 4:
            var12 = 30;
            var13 = -10;
            var11 = 45;
          default:
            break;
          case 5:
            var12 = 24;
            var13 = 0;
            var11 = 37;
            if (var20 == 0) {
              break;
            }
          case 3:
            var12 = 20;
            var13 = -10;
            if (var20 == 0) {
              break;
            }
          case 2:
            var12 = 25;
            var13 = -10;
            break;
        }
        switch (var5) {
          case 0:
            var8 = 5;
            var9 = 30;
            if (var6 != 2) {
              if (var6 == 3) {
                var8 = 20;
                if (var20 == 0) {
                  break;
                }
              }
              if (var6 != 4) {
                if (var6 != 5) {
                  break;
                }
                var8 = 40;
                if (var20 == 0) {
                  break;
                }
              }
              var8 = 25;
              if (var20 == 0) {
                break;
              }
            }
            var8 = 10;
            break;
          case 1:
            var8 = 12;
            var9 = 8;
            if (var6 != 2) {
              if (var6 == 3) {
                var9 = 12;
                var8 = 22;
                if (var20 == 0) {
                  break;
                }
              }
              if (4 != var6) {
                if (var6 != 5) {
                  break;
                }
                var9 = 16;
                var8 = 64;
                if (var20 == 0) {
                  break;
                }
              }
              var9 = 14;
              var8 = 32;
              if (var20 == 0) {
                break;
              }
            }
            var9 = 10;
            var8 = 16;
            break;
          case 4:
            var8 = 200;
            var9 = 30;
            if (var6 == 2) {
              var8 = 250;
              if (var20 == 0) {
                break;
              }
            }
            if (var6 != 3) {
              if (var6 == 4) {
                var8 = 500;
                if (var20 == 0) {
                  break;
                }
              }
              if (var6 != 5) {
                break;
              }
              var8 = 1000;
              if (var20 == 0) {
                break;
              }
            }
            var8 = 333;
          default:
            break;
          case 5:
            var8 = 5;
            var10 = 25;
            var9 = 6;
            if (var6 != 2) {
              if (3 != var6) {
                if (var6 != 4) {
                  if (var6 != 5) {
                    break;
                  }
                  var10 = 125;
                  var8 = 80;
                  if (var20 == 0) {
                    break;
                  }
                }
                var10 = 100;
                var8 = 40;
                if (var20 == 0) {
                  break;
                }
              }
              var8 = 20;
              var10 = 75;
              if (var20 == 0) {
                break;
              }
            }
            var10 = 50;
            var8 = 10;
            if (var20 == 0) {
              break;
            }
          case 3:
            var9 = 6;
            var8 = 1;
            if (var6 == 2) {
              var8 = 2;
              if (var20 == 0) {
                break;
              }
            }
            if (var6 != 3) {
              if (4 == var6) {
                var8 = 4;
                if (var20 == 0) {
                  break;
                }
              }
              if (5 != var6) {
                break;
              }
              var8 = 5;
              if (var20 == 0) {
                break;
              }
            }
            var8 = 3;
            if (var20 == 0) {
              break;
            }
          case 2:
            var9 = 20;
            var8 = 40;
            if (var6 != 2) {
              if (var6 != 3) {
                if (var6 == 4) {
                  var8 = 80;
                  var9 = 25;
                  if (var20 == 0) {
                    break;
                  }
                }
                if (var6 != 5) {
                  break;
                }
                var8 = 100;
                var9 = 30;
                if (var20 == 0) {
                  break;
                }
              }
              var8 = 70;
              if (var20 == 0) {
                break;
              }
            }
            var8 = 50;
            break;
        }
        TrackedSoundEffect.field_g[7 * var5].draw(469, 405);
        if (var5 != 6) {
          var14_int = 4000;
          if (var5 == 5) {
            var14_int = 102100;
          }
          var15 = var6 + var5 * 7 + 1;
          if (var6 == 0) {
            var15++;
          }
          var16 = var11 + 465;
          var17 = 405 + var12;
          TrackedSoundEffect.field_g[var15].drawRotated(-85, var16, var17, var14_int, 4096);
        }
        TrackedSoundEffect.field_g[7 * var5 + 1].draw(469, 405 + var13);
        if (var5 != 6) {
          if (var7 == 0) {
            ClientFontResources.field_c.drawString(AccountInterfaceSupport.field_d, 530, 420, 16777215, 0);
          }
          if (1 == var7) {
            ClientFontResources.field_c.drawString(MembershipScreenshotPreview.field_b, 530, 420, 16777215, 0);
          }
          if (var7 == 2) {
            ClientFontResources.field_c.drawString(CrossfadingMidiPcmStream.field_k, 530, 420, 16777215, 0);
          }
          ClientFontResources.field_c.drawRightAligned(Integer.toString(var8), 625, 420, 16777215, 0);
          if (var5 == 5) {
            ClientFontResources.field_c.drawString(IntrusiveNode.field_a, 530, 440, 16777215, 0);
            ClientFontResources.field_c.drawRightAligned(Integer.toString(var10), 625, 440, 16777215, 0);
            if (var20 != 0) {
              ClientFontResources.field_c.drawString(TextLineMetrics.field_e, 530, 440, 16777215, 0);
              ClientFontResources.field_c.drawRightAligned(Integer.toString(var9), 625, 440, 16777215, 0);
              ClientFontResources.field_c.drawString(EmailFormatValidator.field_n, 530, 420, 16777215, 0);
              ClientFontResources.field_c.drawString(TextLineMetrics.field_d, 530, 440, 16777215, 0);
            }
          } else {
            ClientFontResources.field_c.drawString(TextLineMetrics.field_e, 530, 440, 16777215, 0);
            ClientFontResources.field_c.drawRightAligned(Integer.toString(var9), 625, 440, 16777215, 0);
            if (var20 != 0) {
              ClientFontResources.field_c.drawString(EmailFormatValidator.field_n, 530, 420, 16777215, 0);
              ClientFontResources.field_c.drawString(TextLineMetrics.field_d, 530, 440, 16777215, 0);
            }
          }
        } else {
          ClientFontResources.field_c.drawString(EmailFormatValidator.field_n, 530, 420, 16777215, 0);
          ClientFontResources.field_c.drawString(TextLineMetrics.field_d, 530, 440, 16777215, 0);
        }
        if (var6 <= ViewportSizingController.field_j[var5]) {
          var14_int = 16777215;
          if (ActiveDefenceRunState.field_c.field_e[0].getAvailableResources(true) < ContextualClientException.field_a[var5][var6]) {
            var14_int = 16711680;
          }
          ClientFontResources.field_c.drawRightAligned(Integer.toString(ContextualClientException.field_a[var5][var6]), 625, 460, var14_int, 0);
          ClientFontResources.field_c.drawString(MenuPageTransitionSupport.field_a, 530, 460, var14_int, 0);
        }
        if (var6 >= 5) {
        }
        boolean decompiledFrameRemainder1 = true;
        if (ActiveDefenceRunState.field_c.field_x > 0) {
          var14_int = -1;
          if (1 <= ActiveDefenceRunState.field_c.field_x &&
            ActiveDefenceRunState.field_c.field_x < 100) {
            var14_int = DefaultTextWidgetRenderer.field_f[this.field_b][ActiveDefenceRunState.field_c.field_x - 1];
          }
          SoftwareRasterizer.setClip(8, 363, 172, 473);
          if (0 <= this.field_a &&
            this.field_a <= 11) {
            var15 = PacketBuffer.getLevelBannerSpriteIndex(this.field_a, (byte) -114);
            CircularSliderPainter.field_g[var15 * 12 + Bzip2State.field_b / 10 % SpriteFrameWidths.field_a[var15]].draw(TextFieldValidator.field_m + 43, 363);
          }
          var15_ref = null;
          if (var3_int > 0) {
            var15_ref_String = CrossfadingMidiPcmStream.substituteIndexedPlaceholders(param0 - 415993729, new String[]{Integer.toString(var3_int)}, PendingRankingRequest.field_h);
            if (this.field_a != var14_int) {
              if (TextFieldValidator.field_m == 0) {
                MouseInputListener.playSoundEffect(IntrusiveNodeHashTable.field_a[47], (byte) -11);
              }
              if (TextFieldValidator.field_m >= 0) {
                TextFieldValidator.field_m = TextFieldValidator.field_m + 10;
              }
              if (TextFieldValidator.field_m < 0 &&
                TextFieldValidator.field_m > -150) {
                TextFieldValidator.field_m = TextFieldValidator.field_m - 10;
              }
              if (TextFieldValidator.field_m > 150) {
                TextFieldValidator.field_m = -150;
              }
              if (!(TextFieldValidator.field_m > -150)) {
                MouseInputListener.playSoundEffect(IntrusiveNodeHashTable.field_a[46], (byte) -11);
                this.field_a = var14_int;
                if (var20 != 0) {
                  if (TextFieldValidator.field_m < 0) {
                    TextFieldValidator.field_m = TextFieldValidator.field_m + 10;
                  }
                  if (0 < TextFieldValidator.field_m) {
                    TextFieldValidator.field_m = TextFieldValidator.field_m - 10;
                  }
                }
              }
            } else {
              if (TextFieldValidator.field_m < 0) {
                TextFieldValidator.field_m = TextFieldValidator.field_m + 10;
              }
              if (0 < TextFieldValidator.field_m) {
                TextFieldValidator.field_m = TextFieldValidator.field_m - 10;
              }
            }
          } else {
            var15_ref_String = HandshakeAndMouseInputState.field_c;
            if (TextFieldValidator.field_m == 0) {
              MouseInputListener.playSoundEffect(IntrusiveNodeHashTable.field_a[47], (byte) -11);
            }
            if (TextFieldValidator.field_m >= 0) {
              TextFieldValidator.field_m = TextFieldValidator.field_m + 10;
            }
            if (TextFieldValidator.field_m < 0 &&
              TextFieldValidator.field_m > -150) {
              TextFieldValidator.field_m = TextFieldValidator.field_m - 10;
            }
            if (TextFieldValidator.field_m > 150) {
              TextFieldValidator.field_m = -150;
            }
          }
          RegistrationAgreementPane.field_I.drawParagraph(var15_ref_String, 14, 362, 158, 105, 0, 0, 1, 2, 18);
          RegistrationAgreementPane.field_I.drawParagraph(var15_ref_String, 13, 363, 158, 105, 0, 0, 1, 2, 18);
          RegistrationAgreementPane.field_I.drawParagraph(var15_ref_String, 14, 363, 158, 105, 16777215, -1, 1, 2, 18);
          var16 = (ActiveDefenceRunState.field_c.field_g - ActiveDefenceRunState.field_c.field_i) / 50;
          if (var16 < 0) {
            var16 = 0;
          }
          var15_ref_String = CrossfadingMidiPcmStream.substituteIndexedPlaceholders(param0 ^ -415993725, new String[]{Integer.toString(var16)}, AgeValidator.field_p);
          if (TextFieldValidator.field_m == -150 && (ActiveDefenceRunState.field_c.field_x % 11 != 0 &&
            0 < ActiveDefenceRunState.field_c.field_x ||
            ActiveDefenceRunState.field_c.field_x == 0 ||
            ActiveDefenceRunState.field_c.field_r.isEmpty(param0 ^ -3086) &&
            !(ActiveDefenceRunState.field_c.field_e[0].field_f <= 0))) {
            var15_ref_String = GameSocketState.field_b;
            RegistrationAgreementPane.field_I.drawParagraph(var15_ref_String, 14, Math.abs(TextFieldValidator.field_m) / 4 + 327, 158, 105, 0, 0, 1, 0, 16);
            RegistrationAgreementPane.field_I.drawParagraph(var15_ref_String, 13, 328 + Math.abs(TextFieldValidator.field_m) / 4, 158, 105, 0, 0, 1, 0, 16);
            RegistrationAgreementPane.field_I.drawParagraph(var15_ref_String, 14, Math.abs(TextFieldValidator.field_m) / 4 + 328, 158, 105, 16777215, -1, 1, 0, 16);
          }
          SoftwareRasterizer.resetClip();
          decompiledFrameRemainder1 = (var20 != 0);
        }
        if (decompiledFrameRemainder1) {
          var32 = ClientNoticeArtwork.field_c;
          var14 = var32;
          var14 = var32;
          RegistrationAgreementPane.field_I.drawParagraph(var32, 14, 332, 158, 105, 0, 0, 1, 2, 18);
          RegistrationAgreementPane.field_I.drawParagraph(var32, 13, 333, 158, 105, 0, 0, 1, 2, 18);
          RegistrationAgreementPane.field_I.drawParagraph(var32, 14, 333, 158, 105, 16777215, -1, 1, 2, 18);
          var15 = (ActiveDefenceRunState.field_c.field_g - ActiveDefenceRunState.field_c.field_i) / 50;
          if (0 > var15) {
            var15 = 0;
          }
          var14 = CrossfadingMidiPcmStream.substituteIndexedPlaceholders(param0 - 415993729, new String[]{Integer.toString(var15)}, AgeValidator.field_p);
        }
        var37 = (ResourceOrb) (ActiveDefenceRunState.field_c.field_b.beginForward((byte) 126));
        while (var37 != null) {
          var37.drawResourceOrb((byte) 54, this.field_t, this.field_h);
          var37 = (ResourceOrb) (ActiveDefenceRunState.field_c.field_b.nextForward(param0 ^ 855));
          if (var20 == 0) {
            continue;
          }
          break;
        }
        var14 = "";
        if (ActiveDefenceRunState.field_c.field_e[0].getAvailableResources(true) < 1000) {
          var14 = Integer.toString(ActiveDefenceRunState.field_c.field_e[0].getAvailableResources(true));
          if (var20 != 0) {
            if (ActiveDefenceRunState.field_c.field_e[0].getAvailableResources(true) >= 9999) {
              var14 = CrossCheckboxPainter.field_m;
              var14 = CrossfadingMidiPcmStream.substituteIndexedPlaceholders(-415993727, new String[]{Integer.toString(ActiveDefenceRunState.field_c.field_e[0].getAvailableResources(true) / 1000), Integer.toString(ActiveDefenceRunState.field_c.field_e[0].getAvailableResources(true) / 100 % 10)}, AccountRegistrationPanel.field_H);
            } else {
              var14 = CrossfadingMidiPcmStream.substituteIndexedPlaceholders(-415993727, new String[]{Integer.toString(ActiveDefenceRunState.field_c.field_e[0].getAvailableResources(true) / 1000), Integer.toString(ActiveDefenceRunState.field_c.field_e[0].getAvailableResources(true) / 100 % 10)}, AccountRegistrationPanel.field_H);
            }
          }
        } else {
          boolean decompiledSharedTail2 = !(ActiveDefenceRunState.field_c.field_e[0].getAvailableResources(true) >= 9999);
          if (!decompiledSharedTail2) {
            var14 = CrossCheckboxPainter.field_m;
            decompiledSharedTail2 = (var20 != 0);
          }
          if (decompiledSharedTail2) {
            var14 = CrossfadingMidiPcmStream.substituteIndexedPlaceholders(-415993727, new String[]{Integer.toString(ActiveDefenceRunState.field_c.field_e[0].getAvailableResources(true) / 1000), Integer.toString(ActiveDefenceRunState.field_c.field_e[0].getAvailableResources(true) / 100 % 10)}, AccountRegistrationPanel.field_H);
          }
        }
        RegistrationAgreementPane.field_I.drawCentred(var14, 362, 30, 0, 0);
        RegistrationAgreementPane.field_I.drawCentred(var14, 363, 29, 0, 0);
        RegistrationAgreementPane.field_I.drawCentred(var14, 363, 30, 16777215, -1);
        if (0 == this.field_b ||
          this.field_b > 3) {
          DelegatingCanvas.field_d.drawQuarterSizeAveraged(598, 10);
          if (!RememberedLoginMethod.field_f) {
            SoftwareRasterizer.fillCircleAlpha(614, 26, 16, 0, 128);
          }
          if (AccountNameAndSpriteSupport.field_a >= 598 &&
            DiskCacheWorker.field_d >= 10 &&
            AccountNameAndSpriteSupport.field_a <= 630 &&
            DiskCacheWorker.field_d <= 42) {
            RegistrationAgreementPane.field_I.drawRightAligned(MusicPatchPcmStream.field_n[25], 635, 49, 0, 0);
            RegistrationAgreementPane.field_I.drawRightAligned(MusicPatchPcmStream.field_n[25], 634, 50, 0, 0);
            RegistrationAgreementPane.field_I.drawRightAligned(MusicPatchPcmStream.field_n[25], 635, 50, 16777215, -1);
          }
        }
        if (1 != CheckboxWidget.field_G) {
          this.field_j = false;
        }
        if (this.field_m != -1) {
          boolean decompiledSharedTail1 = (!(RememberedLoginMethod.field_f) || (this.field_b != 0 &&
            !(this.field_m >= 16)));
          if (!decompiledSharedTail1) {
            var15 = 300;
            var16 = ClientFontResources.field_c.textHeight(WidgetStyleLayer.field_d[this.field_m], var15, 16);
            var17 = -var15 + 640;
            var18 = -var16 + 480 - 120;
            var19 = 8;
            MatchingFieldValidator.drawGameplayPanelFrame(101, -(2 * var19) + var18, -(2 * var19) + var17, var16 + 2 * var19, var15 + var19 * 2);
            ClientFontResources.field_c.drawParagraph(WidgetStyleLayer.field_d[this.field_m], var17 - var19, -var19 + var18, var15, var16, 16777215, 0, 0, 1, 16);
            if (AccountNameAndSpriteSupport.field_a >= var17 - 2 * var19 &&
              DiskCacheWorker.field_d >= (-(var19 * 2) + var18) &&
              AccountNameAndSpriteSupport.field_a < (var15 + var17) &&
              var16 + var18 > DiskCacheWorker.field_d) {
              this.field_j = true;
            }
            decompiledSharedTail1 = (var20 != 0);
          }
          if (decompiledSharedTail1) {
            RegistrationAgreementPane.field_I.drawCentred(GuestLoginAndTutorialState.field_a[this.field_m], 320, 339, 0, 0);
            RegistrationAgreementPane.field_I.drawCentred(GuestLoginAndTutorialState.field_a[this.field_m], 319, 340, 0, 0);
            RegistrationAgreementPane.field_I.drawCentred(GuestLoginAndTutorialState.field_a[this.field_m], 320, 340, 16777215, -1);
          }
        }
        if (this.field_o > 0) {
          boolean decompiledFrameRemainder0 = true;
          boolean decompiledSharedTail0 = !(ActiveDefenceRunState.field_c.field_f.field_k > 0);
          if (!decompiledSharedTail0) {
            if (ActiveDefenceRunState.field_c.field_x >= 90) {
              if (this.field_o >= 50) {
                stackIn_434_0 = 255;
              } else {
                stackIn_434_0 = 5 * this.field_o;
              }
              var15 = stackIn_434_0;
              if (this.field_o < 100) {
                stackIn_437_0 = 5 * this.field_o - 250;
              } else {
                stackIn_437_0 = 255;
              }
              var16 = stackIn_437_0;
              if (var16 < 0) {
                var16 = 0;
              }
              UiWidget.field_u[0].drawWithVerticalOpacityGradient(0, 0, var15, var16);
              decompiledFrameRemainder0 = (var20 != 0);
            }
            if (decompiledFrameRemainder0) {
              if (50 > this.field_o) {
                stackIn_443_0 = 5 * this.field_o;
              } else {
                stackIn_443_0 = 255;
              }
              var15 = stackIn_443_0;
              if (this.field_o < 100) {
                stackIn_446_0 = -250 + this.field_o * 5;
              } else {
                stackIn_446_0 = 255;
              }
              var16 = stackIn_446_0;
              if (0 > var16) {
                var16 = 0;
              }
              UiWidget.field_u[2].drawWithVerticalOpacityGradient(0, 0, var15, var16);
              if (this.field_o <= 300) {
                RegistrationAgreementPane.field_I.drawParagraph(WidgetTooltipState.field_Z, 149, -this.field_o + 500, 340, 200, 0, 0, 1, 1, 14);
                RegistrationAgreementPane.field_I.drawParagraph(WidgetTooltipState.field_Z, 150, -this.field_o + 499, 340, 200, 0, 0, 1, 1, 14);
                RegistrationAgreementPane.field_I.drawParagraph(WidgetTooltipState.field_Z, 150, -this.field_o + 500, 340, 200, 16777215, -1, 1, 1, 14);
              }
              if (this.field_o > 300) {
                RegistrationAgreementPane.field_I.drawParagraph(WidgetTooltipState.field_Z, 149, 200, 340, 200, 0, 0, 1, 1, 14);
                RegistrationAgreementPane.field_I.drawParagraph(WidgetTooltipState.field_Z, 150, 199, 340, 200, 0, 0, 1, 1, 14);
                RegistrationAgreementPane.field_I.drawParagraph(WidgetTooltipState.field_Z, 150, 200, 340, 200, 16777215, -1, 1, 1, 14);
                RegistrationAgreementPane.field_I.drawCentred(SavedAchievementState.field_d, 319, 450, 0, 0);
                RegistrationAgreementPane.field_I.drawCentred(SavedAchievementState.field_d, 320, 449, 0, 0);
                RegistrationAgreementPane.field_I.drawCentred(SavedAchievementState.field_d, 320, 450, 16777215, -1);
              }
              decompiledSharedTail0 = (var20 != 0);
            }
          }
          if ((decompiledFrameRemainder0) &&
            (decompiledSharedTail0)) {
            if (this.field_o >= 50) {
              stackIn_458_0 = 255;
            } else {
              stackIn_458_0 = this.field_o * 5;
            }
            var15 = stackIn_458_0;
            if (this.field_o >= 100) {
              stackIn_461_0 = 255;
            } else {
              stackIn_461_0 = 5 * this.field_o - 250;
            }
            var16 = stackIn_461_0;
            if (var16 < 0) {
              var16 = 0;
            }
            UiWidget.field_u[1].drawWithVerticalOpacityGradient(0, 0, var15, var16);
          }
          if (400 < this.field_o) {
            SoftwareRasterizer.fillRectangleAlpha(0, 0, 640, 480, 0, (this.field_o * 250 - 100000) / 100);
          }
        }
        return;
    }

    private final boolean canPlaceTurretAtTile(int param0, int param1, int param2) {
        int stackIn_2_0 = 0;
        int stackIn_2_1 = 0;
        int stackIn_17_0 = 0;
        int stackIn_20_0 = 0;
        int stackIn_34_0 = 0;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var4Lifetime1;
        int var6Lifetime1;
        var7 = OrbDefence.field_D ? 1 : 0;
        var5 = 0;
        while (true) {
          stackIn_2_0 = ~param0;
          stackIn_2_1 = ~var5;
          boolean decompiledFrameRemainder0 = true;
          if (stackIn_2_0 < stackIn_2_1) {
            stackIn_17_0 = 0;
            decompiledFrameRemainder0 = (var7 == 0);
            if (decompiledFrameRemainder0) {
              var6 = stackIn_17_0;
              while (param0 > var6) {
                var4 = ActiveDefenceRunState.field_c.field_f.field_c * var6 + var5 + param2;
                stackIn_2_0 = -1;
                stackIn_2_1 = ~var4;
                if (stackIn_2_0 >= stackIn_2_1 &&
                  var4 < ActiveDefenceRunState.field_c.field_f.field_i) {
                  if (ActiveDefenceRunState.field_c.field_f.field_o[var4] != 1 &&
                    ActiveDefenceRunState.field_c.field_f.field_o[var4] != 9) {
                    return false;
                  }
                  var6++;
                  continue;
                } else {
                  return false;
                }
              }
              var5++;
              continue;
            }
          }
          if (decompiledFrameRemainder0) {
            var5 = -1;
            stackIn_17_0 = param1;
          }
          if (stackIn_17_0 != 22727) {
            this.field_t = 89;
          }
          scanLoop1: while (true) {
            stackIn_20_0 = ~(1 + param0);
            if (stackIn_20_0 < ~var5) {
              stackIn_34_0 = -1;
              if (var7 != 0) {
                return stackIn_34_0 != 0;
              }
              var6Lifetime1 = stackIn_34_0;
              while ((1 + param0) > var6Lifetime1) {
                var4Lifetime1 = ActiveDefenceRunState.field_c.field_f.field_c * var6Lifetime1 + param2 + var5;
                stackIn_20_0 = var4Lifetime1;
                if (stackIn_20_0 < 0) {
                  return false;
                }
                if (ActiveDefenceRunState.field_c.field_f.field_i <= var4Lifetime1) {
                  return false;
                }
                if (ActiveDefenceRunState.field_c.field_f.field_o[var4Lifetime1] == 7) {
                  return false;
                }
                var6Lifetime1++;
              }
              var5++;
              continue scanLoop1;
            }
            break;
          }
          return true;
        }
    }

    private final int packDirectionalTurretPlacementLengths(int param0, int param1, byte param2) {
        int stackIn_2_0 = 0;
        int stackIn_9_0 = 0;
        int stackIn_9_1 = 0;
        int stackIn_24_0 = 0;
        int stackIn_26_0 = 0;
        int stackIn_26_1 = 0;
        int stackIn_49_0 = 0;
        int stackIn_49_1 = 0;
        int stackIn_57_0 = 0;
        int stackIn_63_0 = 0;
        int stackIn_63_1 = 0;
        int stackIn_78_0 = 0;
        int stackIn_80_0 = 0;
        int stackIn_80_1 = 0;
        int stackIn_103_0 = 0;
        int stackIn_103_1 = 0;
        int stackIn_116_0 = 0;
        int stackIn_131_0 = 0;
        int stackIn_133_0 = 0;
        int stackIn_133_1 = 0;
        int stackIn_157_0 = 0;
        int stackIn_159_0 = 0;
        int stackIn_171_0 = 0;
        int stackIn_171_1 = 0;
        int stackIn_187_0 = 0;
        int stackIn_189_0 = 0;
        int stackIn_213_0 = 0;
        int stackIn_215_0 = 0;
        int var4 = 0;
        int var5 = 0;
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
        int stackIn_24_0Lifetime1;
        int stackIn_78_0Lifetime1;
        int stackIn_131_0Lifetime1;
        int stackIn_157_0Lifetime1;
        int stackIn_187_0Lifetime1;
        int stackIn_213_0Lifetime1;
        int var4Lifetime1;
        int var13Lifetime1;
        int var14Lifetime1;
        int var15Lifetime1;
        int var13Lifetime2;
        int var14Lifetime2;
        int var15Lifetime2;
        int var13Lifetime1Lifetime1;
        int var13Lifetime1Lifetime2;
        int var14Lifetime1Lifetime1;
        int var14Lifetime1Lifetime2;
        int var15Lifetime1Lifetime1;
        int var15Lifetime1Lifetime2;
        var16 = OrbDefence.field_D ? 1 : 0;
        var4 = 0;
        var5 = 0;
        var6 = 0;
        var7 = 0;
        var8 = 0;
        var9 = 0;
        var10 = 0;
        var11 = param0 + 16;
        var12 = param0 + 1;
        while (true) {
          stackIn_2_0 = ~var11;
          boolean decompiledFrameRemainder1 = true;
          regionExit1: {
            if (stackIn_2_0 < ~var12) {
              stackIn_49_0 = -1;
              stackIn_49_1 = ~(var12 % ActiveDefenceRunState.field_c.field_f.field_c);
              decompiledFrameRemainder1 = (var16 == 0);
              if (decompiledFrameRemainder1) {
                if (stackIn_49_0 == stackIn_49_1) {
                  var5 = 0;
                } else {
                  var14 = -1;
                  scanLoop2: while (true) {
                    stackIn_9_0 = var14;
                    stackIn_9_1 = 1 + param1;
                    if (stackIn_9_0 < stackIn_9_1) {
                      stackIn_24_0 = -1;
                      var15 = stackIn_24_0;
                      while (1 + param1 > var15) {
                        var13 = var14 + (var12 + ActiveDefenceRunState.field_c.field_f.field_c * var15);
                        stackIn_9_0 = 0;
                        stackIn_9_1 = var13;
                        if (stackIn_9_0 > stackIn_9_1 ||
                          !(var13 < ActiveDefenceRunState.field_c.field_f.field_i)) {
                          var5 = 0;
                          break regionExit1;
                        }
                        if (ActiveDefenceRunState.field_c.field_f.field_o[var13] == 7) {
                          var5 = 0;
                          break regionExit1;
                        }
                        var15++;
                      }
                      var14++;
                      continue scanLoop2;
                    }
                    break;
                  }
                  stackIn_24_0Lifetime1 = 0;
                  var14Lifetime2 = stackIn_24_0Lifetime1;
                  scanLoop3: while (true) {
                    stackIn_26_0 = param1;
                    stackIn_26_1 = var14Lifetime2;
                    if (stackIn_26_0 > stackIn_26_1) {
                      stackIn_2_0 = 0;
                      var15Lifetime2 = stackIn_2_0;
                      while (var15Lifetime2 < param1) {
                        var13Lifetime2 = var14Lifetime2 + var12 + ActiveDefenceRunState.field_c.field_f.field_c * var15Lifetime2;
                        stackIn_26_0 = 0;
                        stackIn_26_1 = var13Lifetime2;
                        if (stackIn_26_0 > stackIn_26_1 ||
                          !(ActiveDefenceRunState.field_c.field_f.field_i > var13Lifetime2)) {
                          var5 = 0;
                          break regionExit1;
                        }
                        if (ActiveDefenceRunState.field_c.field_f.field_o[var13Lifetime2] != 0) {
                          var10 = 0;
                        } else {
                          if (var9 != 0 &&
                            var10 == 0) {
                            var5 = 0;
                            break regionExit1;
                          }
                          var9 = 1;
                          var10 = 1;
                        }
                        if (ActiveDefenceRunState.field_c.field_f.field_o[var13Lifetime2] == 1) {
                          break regionExit1;
                        }
                        if (ActiveDefenceRunState.field_c.field_f.field_o[var13Lifetime2] == 9) {
                          break regionExit1;
                        }
                        var15Lifetime2++;
                      }
                      var14Lifetime2++;
                      continue scanLoop3;
                    }
                    break;
                  }
                  var5++;
                  var12++;
                  continue;
                }
              }
            }
          }
          if (decompiledFrameRemainder1) {
            stackIn_49_0 = ~var5;
            stackIn_49_1 = -1;
          }
          if (stackIn_49_0 < stackIn_49_1) {
            var5++;
          }
          if (16 == var5 ||
            var9 == 0) {
            var5 = 0;
          }
          var10 = 0;
          var9 = 0;
          var12 = -1 + param0;
          while (true) {
            stackIn_57_0 = var12;
            boolean decompiledFrameRemainder0 = true;
            regionExit4: {
              if (stackIn_57_0 > -16 + param0) {
                stackIn_103_0 = -1;
                stackIn_103_1 = ~(var12 % ActiveDefenceRunState.field_c.field_f.field_c);
                decompiledFrameRemainder0 = (var16 == 0);
                if (decompiledFrameRemainder0) {
                  if (stackIn_103_0 == stackIn_103_1) {
                    var6 = 0;
                  } else {
                    var14Lifetime1 = -1;
                    scanLoop5: while (true) {
                      stackIn_63_0 = var14Lifetime1;
                      stackIn_63_1 = 1 + param1;
                      if (stackIn_63_0 < stackIn_63_1) {
                        stackIn_78_0 = -1;
                        var15Lifetime1 = stackIn_78_0;
                        while ((1 + param1) > var15Lifetime1) {
                          var13Lifetime1 = var12 + var14Lifetime1 + var15Lifetime1 * ActiveDefenceRunState.field_c.field_f.field_c;
                          stackIn_63_0 = -1;
                          stackIn_63_1 = ~var13Lifetime1;
                          if (stackIn_63_0 < stackIn_63_1 ||
                            !(var13Lifetime1 < ActiveDefenceRunState.field_c.field_f.field_i)) {
                            var6 = 0;
                            break regionExit4;
                          }
                          if (ActiveDefenceRunState.field_c.field_f.field_o[var13Lifetime1] == 7) {
                            var6 = 0;
                            break regionExit4;
                          }
                          var15Lifetime1++;
                        }
                        var14Lifetime1++;
                        continue scanLoop5;
                      }
                      break;
                    }
                    stackIn_78_0Lifetime1 = 0;
                    var14Lifetime1 = stackIn_78_0Lifetime1;
                    scanLoop6: while (true) {
                      stackIn_80_0 = ~param1;
                      stackIn_80_1 = ~var14Lifetime1;
                      if (stackIn_80_0 < stackIn_80_1) {
                        stackIn_57_0 = 0;
                        var15Lifetime1 = stackIn_57_0;
                        while (var15Lifetime1 < param1) {
                          var13Lifetime1 = ActiveDefenceRunState.field_c.field_f.field_c * var15Lifetime1 + (var14Lifetime1 + var12);
                          stackIn_80_0 = ~var13Lifetime1;
                          stackIn_80_1 = -1;
                          if (stackIn_80_0 > stackIn_80_1 ||
                            !(var13Lifetime1 < ActiveDefenceRunState.field_c.field_f.field_i)) {
                            var6 = 0;
                            break regionExit4;
                          }
                          if (ActiveDefenceRunState.field_c.field_f.field_o[var13Lifetime1] != 0) {
                            var10 = 0;
                          } else {
                            if (var9 != 0 &&
                              var10 == 0) {
                              var6 = 0;
                              break regionExit4;
                            }
                            var10 = 1;
                            var9 = 1;
                          }
                          if (ActiveDefenceRunState.field_c.field_f.field_o[var13Lifetime1] == 1) {
                            break regionExit4;
                          }
                          if (ActiveDefenceRunState.field_c.field_f.field_o[var13Lifetime1] == 9) {
                            break regionExit4;
                          }
                          var15Lifetime1++;
                        }
                        var14Lifetime1++;
                        continue scanLoop6;
                      }
                      break;
                    }
                    var6++;
                    var12--;
                    continue;
                  }
                }
              }
            }
            if (decompiledFrameRemainder0) {
              stackIn_103_0 = 0;
              stackIn_103_1 = var6;
            }
            if (stackIn_103_0 < stackIn_103_1) {
              var6++;
            }
            if (var6 == 16 ||
              var9 == 0) {
              var6 = 0;
            }
            var9 = 0;
            var10 = 0;
            if (param2 >= -13) {
              this.field_l = -57;
            }
            var12 = param0 + ActiveDefenceRunState.field_c.field_f.field_c;
            scanLoop7: while (true) {
              regionExit8: {
                if (var12 < (param0 + 16 * ActiveDefenceRunState.field_c.field_f.field_c)) {
                  stackIn_159_0 = -1;
                  if (var16 != 0) {
                    break scanLoop7;
                  }
                  var14Lifetime1Lifetime1 = stackIn_159_0;
                  scanLoop9: while (true) {
                    stackIn_116_0 = var14Lifetime1Lifetime1;
                    if (stackIn_116_0 < param1 + 1) {
                      stackIn_131_0 = -1;
                      var15Lifetime1Lifetime1 = stackIn_131_0;
                      while (var15Lifetime1Lifetime1 < 1 + param1) {
                        var13Lifetime1Lifetime1 = ActiveDefenceRunState.field_c.field_f.field_c * var15Lifetime1Lifetime1 + (var14Lifetime1Lifetime1 + var12);
                        stackIn_116_0 = var13Lifetime1Lifetime1;
                        if (stackIn_116_0 < 0 ||
                          !(var13Lifetime1Lifetime1 < ActiveDefenceRunState.field_c.field_f.field_i)) {
                          var7 = 0;
                          break regionExit8;
                        }
                        if (7 == ActiveDefenceRunState.field_c.field_f.field_o[var13Lifetime1Lifetime1]) {
                          var7 = 0;
                          break regionExit8;
                        }
                        var15Lifetime1Lifetime1++;
                      }
                      var14Lifetime1Lifetime1++;
                      continue scanLoop9;
                    }
                    break;
                  }
                  stackIn_131_0Lifetime1 = 0;
                  var14Lifetime1Lifetime1 = stackIn_131_0Lifetime1;
                  scanLoop10: while (true) {
                    stackIn_133_0 = ~var14Lifetime1Lifetime1;
                    stackIn_133_1 = ~param1;
                    if (stackIn_133_0 > stackIn_133_1) {
                      stackIn_157_0 = 0;
                      var15Lifetime1Lifetime1 = stackIn_157_0;
                      while (var15Lifetime1Lifetime1 < param1) {
                        var13Lifetime1Lifetime1 = ActiveDefenceRunState.field_c.field_f.field_c * var15Lifetime1Lifetime1 + var12 + var14Lifetime1Lifetime1;
                        stackIn_133_0 = ~var13Lifetime1Lifetime1;
                        stackIn_133_1 = -1;
                        if (stackIn_133_0 > stackIn_133_1 ||
                          !(var13Lifetime1Lifetime1 < ActiveDefenceRunState.field_c.field_f.field_i)) {
                          var7 = 0;
                          break regionExit8;
                        }
                        if (ActiveDefenceRunState.field_c.field_f.field_o[var13Lifetime1Lifetime1] == 0) {
                          if (var9 != 0 &&
                            var10 == 0) {
                            var7 = 0;
                            break regionExit8;
                          }
                          var10 = 1;
                          var9 = 1;
                        } else {
                          var10 = 0;
                        }
                        if (ActiveDefenceRunState.field_c.field_f.field_o[var13Lifetime1Lifetime1] == 1) {
                          break regionExit8;
                        }
                        if (9 == ActiveDefenceRunState.field_c.field_f.field_o[var13Lifetime1Lifetime1] &&
                          var16 == 0) {
                          break regionExit8;
                        }
                        var15Lifetime1Lifetime1++;
                      }
                      var14Lifetime1Lifetime1++;
                      continue scanLoop10;
                    }
                    break;
                  }
                  var7++;
                  stackIn_157_0Lifetime1 = var12 + ActiveDefenceRunState.field_c.field_f.field_c;
                  var12 = stackIn_157_0Lifetime1;
                  continue scanLoop7;
                }
              }
              stackIn_159_0 = 0;
              break;
            }
            if (stackIn_159_0 < var7) {
              var7++;
            }
            if (var7 == 16 ||
              var9 == 0) {
              var7 = 0;
            }
            var9 = 0;
            var10 = 0;
            var12 = param0 - ActiveDefenceRunState.field_c.field_f.field_c;
            scanLoop11: while (true) {
              regionExit12: {
                if ((param0 - 16 * ActiveDefenceRunState.field_c.field_f.field_c) < var12) {
                  stackIn_215_0 = -1;
                  if (var16 != 0) {
                    break scanLoop11;
                  }
                  var14Lifetime1Lifetime2 = stackIn_215_0;
                  scanLoop13: while (true) {
                    stackIn_171_0 = ~var14Lifetime1Lifetime2;
                    stackIn_171_1 = ~(param1 + 1);
                    if (stackIn_171_0 > stackIn_171_1) {
                      stackIn_187_0 = -1;
                      var15Lifetime1Lifetime2 = stackIn_187_0;
                      while (var15Lifetime1Lifetime2 < (1 + param1)) {
                        var13Lifetime1Lifetime2 = var14Lifetime1Lifetime2 + (var12 + var15Lifetime1Lifetime2 * ActiveDefenceRunState.field_c.field_f.field_c);
                        stackIn_171_0 = -1;
                        stackIn_171_1 = ~var13Lifetime1Lifetime2;
                        if (stackIn_171_0 < stackIn_171_1 ||
                          !(var13Lifetime1Lifetime2 < ActiveDefenceRunState.field_c.field_f.field_i)) {
                          var8 = 0;
                          break regionExit12;
                        }
                        if (ActiveDefenceRunState.field_c.field_f.field_o[var13Lifetime1Lifetime2] == 7) {
                          var8 = 0;
                          break regionExit12;
                        }
                        var15Lifetime1Lifetime2++;
                      }
                      var14Lifetime1Lifetime2++;
                      continue scanLoop13;
                    }
                    break;
                  }
                  stackIn_187_0Lifetime1 = 0;
                  var14Lifetime1Lifetime2 = stackIn_187_0Lifetime1;
                  scanLoop14: while (true) {
                    stackIn_189_0 = param1;
                    if (stackIn_189_0 > var14Lifetime1Lifetime2) {
                      stackIn_213_0 = 0;
                      var15Lifetime1Lifetime2 = stackIn_213_0;
                      while (var15Lifetime1Lifetime2 < param1) {
                        var13Lifetime1Lifetime2 = ActiveDefenceRunState.field_c.field_f.field_c * var15Lifetime1Lifetime2 + (var12 + var14Lifetime1Lifetime2);
                        stackIn_189_0 = var13Lifetime1Lifetime2;
                        if (stackIn_189_0 < 0 ||
                          !(ActiveDefenceRunState.field_c.field_f.field_i > var13Lifetime1Lifetime2)) {
                          var8 = 0;
                          break regionExit12;
                        }
                        if (0 != ActiveDefenceRunState.field_c.field_f.field_o[var13Lifetime1Lifetime2]) {
                          var10 = 0;
                        } else {
                          if (var9 != 0 &&
                            var10 == 0) {
                            var8 = 0;
                            break regionExit12;
                          }
                          var9 = 1;
                          var10 = 1;
                        }
                        if (1 == ActiveDefenceRunState.field_c.field_f.field_o[var13Lifetime1Lifetime2]) {
                          break regionExit12;
                        }
                        if (ActiveDefenceRunState.field_c.field_f.field_o[var13Lifetime1Lifetime2] == 9 &&
                          var16 == 0) {
                          break regionExit12;
                        }
                        var15Lifetime1Lifetime2++;
                      }
                      var14Lifetime1Lifetime2++;
                      continue scanLoop14;
                    }
                    break;
                  }
                  var8++;
                  stackIn_213_0Lifetime1 = var12 - ActiveDefenceRunState.field_c.field_f.field_c;
                  var12 = stackIn_213_0Lifetime1;
                  continue scanLoop11;
                }
              }
              stackIn_215_0 = 0;
              break;
            }
            if (stackIn_215_0 < var8) {
              var8++;
            }
            if (var8 == 16 ||
              var9 == 0) {
              var8 = 0;
            }
            var4Lifetime1 = var5 + ((var8 << 24) + (var7 << 16)) + (var6 << 8);
            return var4Lifetime1;
          }
        }
    }

    final void tickDefenceGameView(int param0, boolean param1) {
        int stackIn_37_0 = 0;
        int stackIn_37_1 = 0;
        boolean stackIn_48_0 = false;
        int stackIn_110_0 = 0;
        boolean stackIn_276_0 = false;
        int stackIn_284_0 = 0;
        int stackIn_291_0 = 0;
        int stackIn_291_1 = 0;
        int stackIn_409_0 = 0;
        int stackIn_422_0 = 0;
        int stackIn_436_0 = 0;
        int stackIn_450_0 = 0;
        int stackIn_461_0 = 0;
        Turret stackIn_498_0 = null;
        DefenceRun stackIn_531_0 = null;
        int stackIn_532_0 = 0;
        int stackIn_532_1 = 0;
        int stackIn_546_0 = 0;
        int stackIn_546_1 = 0;
        int stackIn_553_0 = 0;
        boolean stackOut_275_0;
        int var3 = 0;
        EnemyOrb var3_ref_pd = null;
        int var4 = 0;
        EnemyOrb var4_ref_pd = null;
        int var5 = 0;
        EnemyOrb var6_ref_pd = null;
        int var6 = 0;
        int var7_int = 0;
        DefencePlayerState var7 = null;
        int var8 = 0;
        Turret var9_ref_kb = null;
        int var9 = 0;
        int var10_int = 0;
        int[] var10 = null;
        Turret var11_ref_kb = null;
        int var11 = 0;
        int var12 = 0;
        IntrusiveDeque var12_ref_im = null;
        int var13_int = 0;
        Object var13 = null;
        int var14_int = 0;
        Object var14 = null;
        int var15_int = 0;
        Turret var15 = null;
        Object var15_ref = null;
        int var16 = 0;
        Turret var16_ref_kb = null;
        int var17_int = 0;
        Turret var17 = null;
        int var18 = 0;
        int var19 = 0;
        DefencePlayerState[] var21 = null;
        EnemyOrb var22 = null;
        Turret var23 = null;
        Object var24 = null;
        Turret var24_ref = null;
        Object var25 = null;
        Turret var25_ref = null;
        Turret var26 = null;
        Object var27 = null;
        Turret var27_ref = null;
        IntrusiveDeque var28 = null;
        Object var29 = null;
        Turret var29_ref = null;
        Object var14Lifetime1;
        Turret var15Lifetime1;
        Object var14Lifetime2;
        int stackIn_532_0Lifetime1;
        int stackIn_532_1Lifetime1;
        int stackIn_546_0Lifetime1;
        int stackIn_546_1Lifetime1;
        int var3Lifetime1;
        int var3Lifetime2;
        int var4Lifetime1;
        int var4Lifetime2;
        int var4Lifetime3;
        int var5Lifetime1;
        int var6Lifetime1;
        int var6Lifetime2;
        int var7_intLifetime1;
        int var8Lifetime1;
        int var10_intLifetime1;
        int var12Lifetime1;
        int var13_intLifetime1;
        int var17_intLifetime1;
        int stackIn_532_0Lifetime2;
        int stackIn_532_1Lifetime2;
        int var3Lifetime3;
        int var4Lifetime4;
        int var5Lifetime2;
        int var10_intLifetime2;
        int var10_intLifetime3;
        int var10_intLifetime4;
        int var12Lifetime2;
        int var4Lifetime3Lifetime1;
        int var4Lifetime3Lifetime2;
        int var5Lifetime1Lifetime1;
        int var7_intLifetime1Lifetime1;
        int var8Lifetime1Lifetime1;
        var24 = null;
        var25 = null;
        var27 = null;
        var29 = null;
        var19 = OrbDefence.field_D ? 1 : 0;
        if (AccountRequestState.field_d >= 2) {
          if (IterableNodeHashTable.field_a[12]) {
            RegistrationAgreementPane.field_F = true;
          }
          if (IterableNodeHashTable.field_a[11]) {
            RegistrationAgreementPane.field_F = false;
          }
        }
        boolean decompiledFrameCompleted6 = true;
        if (0 >= this.field_n) {
          this.field_n = 10;
          if (!(ActiveDefenceRunState.field_c.field_x >= 99) && (0 != ActiveDefenceRunState.field_c.field_x % 11 ||
            ActiveDefenceRunState.field_c.field_r.isEmpty(-3088))) {
            var3 = ActiveDefenceRunState.field_c.field_f.field_s[ActiveDefenceRunState.field_c.field_x % ActiveDefenceRunState.field_c.field_f.field_s.length];
            var4 = var3 % ActiveDefenceRunState.field_c.field_f.field_c;
            var5 = var3 / ActiveDefenceRunState.field_c.field_f.field_c;
            var22 = new EnemyOrb(var4, var5, ActiveDefenceRunState.field_c, 12, 1);
            var22 = var22;
            var22.field_o = 1;
            this.field_v.addLast(-118, var22);
            if (DefaultTextWidgetRenderer.field_f[this.field_b][ActiveDefenceRunState.field_c.field_x] == 1) {
              var7_int = 1;
              if (ActiveDefenceRunState.field_c.field_x % 11 == 10) {
                var7_int = 3;
              }
              var8 = 1;
              while (var8 <= var7_int) {
                var3Lifetime3 = ActiveDefenceRunState.field_c.field_f.field_s[(var8 + ActiveDefenceRunState.field_c.field_x) % ActiveDefenceRunState.field_c.field_f.field_s.length];
                var5Lifetime2 = var3Lifetime3 / ActiveDefenceRunState.field_c.field_f.field_c;
                var4Lifetime4 = var3Lifetime3 % ActiveDefenceRunState.field_c.field_f.field_c;
                var6_ref_pd = new EnemyOrb(var4Lifetime4, var5Lifetime2, ActiveDefenceRunState.field_c, 12, 1);
                var6_ref_pd.field_o = 1;
                this.field_v.addLast(-81, var6_ref_pd);
                var8++;
                if (var19 != 0) {
                  decompiledFrameCompleted6 = false;
                  break;
                }
              }
            }
            if ((decompiledFrameCompleted6) &&
              (var19 != 0)) {
              this.field_n = this.field_n - 1;
            }
          }
        } else {
          this.field_n = this.field_n - 1;
        }
        var3_ref_pd = (EnemyOrb) (this.field_v.beginForward((byte) -39));
        scanLoop1: while (true) {
          if (var3_ref_pd != null) {
            var3_ref_pd.tickEnemyOrb(1);
            stackIn_37_0 = 6;
            stackIn_37_1 = ActiveDefenceRunState.field_c.field_f.field_o[var3_ref_pd.field_t];
            if (var19 == 0) {
              if (stackIn_37_0 == stackIn_37_1) {
                var3_ref_pd.field_o = 0;
              }
              var3_ref_pd = (EnemyOrb) (this.field_v.nextForward(param0 - 27950));
              continue;
            }
          } else {
            var3_ref_pd = (EnemyOrb) (this.field_v.beginBackward((byte) -122));
            while (var3_ref_pd != null) {
              stackIn_37_0 = ~var3_ref_pd.field_o;
              stackIn_37_1 = -1;
              if (var19 != 0) {
                break scanLoop1;
              }
              if (stackIn_37_0 >= stackIn_37_1) {
                var3_ref_pd.unlink(57);
              }
              var3_ref_pd = (EnemyOrb) (this.field_v.nextBackward(10708));
            }
            stackIn_37_0 = ~this.field_b;
            stackIn_37_1 = -1;
          }
          break;
        }
        if ((stackIn_37_0 == stackIn_37_1 ||
          3 < this.field_b) &&
          (AccountNameAndSpriteSupport.field_a >= 598 &&
          DiskCacheWorker.field_d >= 10 &&
          AccountNameAndSpriteSupport.field_a <= 630 &&
          DiskCacheWorker.field_d <= 42 &&
          1 == ChatAndAccountNameSupport.field_e)) {
          stackIn_48_0 = !(RememberedLoginMethod.field_f);
          RememberedLoginMethod.field_f = stackIn_48_0;
          MouseInputListener.playSoundEffect(IntrusiveNodeHashTable.field_a[2], (byte) -11);
        }
        boolean decompiledFrameRemainder3 = true;
        if (this.field_u > 0) {
          this.field_u = this.field_u - 1;
          ActiveDefenceRunState.field_c.field_i = 0;
          if (this.field_b <= 3) {
            if (this.field_u <= 100) {
              this.field_t = -3 + (63 * this.field_t + 320) / 64;
              decompiledFrameRemainder3 = (var19 != 0);
            }
            if (decompiledFrameRemainder3) {
              this.field_t = (-320 + 63 * this.field_t + DualLinkDequeIterator.field_e * (ActiveDefenceRunState.field_c.field_f.field_c - 1)) / 64 + 3;
              decompiledFrameRemainder3 = (var19 != 0);
            }
          }
          if (decompiledFrameRemainder3) {
            if (this.field_u <= 300) {
              if (this.field_u > 200) {
                this.field_h = (-120 + this.field_h * 63 + DualLinkDequeIterator.field_e * (-1 + ActiveDefenceRunState.field_c.field_f.field_t)) / 64 + 3;
                decompiledFrameRemainder3 = (var19 != 0);
              }
              if (decompiledFrameRemainder3) {
                if (this.field_u > 100) {
                  this.field_t = (320 + 63 * this.field_t) / 64 - 3;
                  if (var19 != 0) {
                    this.field_h = -3 + (120 + this.field_h * 63) / 64;
                    this.field_t = (-320 + DualLinkDequeIterator.field_e * (-1 + ActiveDefenceRunState.field_c.field_f.field_c) + this.field_t * 63) / 64 + 3;
                  }
                } else {
                  this.field_h = -3 + (120 + this.field_h * 63) / 64;
                  if (var19 != 0) {
                    this.field_t = (-320 + DualLinkDequeIterator.field_e * (-1 + ActiveDefenceRunState.field_c.field_f.field_c) + this.field_t * 63) / 64 + 3;
                  }
                }
              }
            } else {
              this.field_t = (-320 + DualLinkDequeIterator.field_e * (-1 + ActiveDefenceRunState.field_c.field_f.field_c) + this.field_t * 63) / 64 + 3;
            }
          }
        }
        if (ActiveDefenceRunState.field_c.field_f.field_k == 0) {
          ActiveDefenceRunState.field_c.field_k = true;
        }
        if (StagedArchiveLoader.field_c > 0) {
          StagedArchiveLoader.field_c = StagedArchiveLoader.field_c - 1;
        }
        if (ActiveDefenceRunState.field_c.field_k) {
          if (this.field_o == 0) {
            TextFieldValidator.switchMidiTrack(AccountLookupText.field_b[14], 2, false, 1, false, 2);
            if (ActiveDefenceRunState.field_c.field_f.field_k > 0 &&
              ActiveDefenceRunState.field_c.field_x > 44) {
              ActiveDefenceRunState.field_c.field_x = ActiveDefenceRunState.field_c.field_f.field_k / 25 + 99;
              if (this.field_b == 0) {
                DefenceRun.unlockAchievement(6, 249, (byte) -25);
              }
              if (0 == this.field_b &&
                ActiveDefenceRunState.field_c.field_f.field_k >= 125) {
                DefenceRun.unlockAchievement(7, 248, (byte) -25);
              }
              if (3 == this.field_b) {
                DefenceRun.unlockAchievement(8, 247, (byte) -25);
              }
              if (ActiveDefenceRunState.field_c.field_s == 0 &&
                this.field_b == 0) {
                DefenceRun.unlockAchievement(16, 239, (byte) -25);
              }
            }
          }
          this.field_o = this.field_o + 1;
          if (this.field_o == 400 &&
            0 < ActiveDefenceRunState.field_c.field_f.field_k &&
            44 >= ActiveDefenceRunState.field_c.field_x &&
            CheckboxWidget.field_G == 0 &&
            !IterableNodeHashTable.field_a[13]) {
            this.field_o = 399;
          }
          if (this.field_o <= 500) {
            return;
          }
          if (GuestPlayState.isGuestPlay((byte) 93)) {
            MenuPageTransitionSupport.transitionToMenuPage((byte) -91, 6, true);
            if (var19 != 0) {
              SecondaryNodeDeque.field_f.queueRunHighscore(-1);
              SingleChildWidgetContainer.field_x = null;
              if (TextLayout.field_f != 0) {
                MenuPageTransitionSupport.transitionToMenuPage((byte) 113, 5, true);
                MenuPageTransitionSupport.transitionToMenuPage((byte) -45, 2, true);
              } else {
                MenuPageTransitionSupport.transitionToMenuPage((byte) -45, 2, true);
              }
            }
          } else {
            SecondaryNodeDeque.field_f.queueRunHighscore(-1);
            SingleChildWidgetContainer.field_x = null;
            if (TextLayout.field_f != 0) {
              MenuPageTransitionSupport.transitionToMenuPage((byte) 113, 5, true);
              if (var19 != 0) {
                MenuPageTransitionSupport.transitionToMenuPage((byte) -45, 2, true);
              }
            } else {
              MenuPageTransitionSupport.transitionToMenuPage((byte) -45, 2, true);
            }
          }
          stackIn_110_0 = (StartupMeshAndSettingsSupport.field_b > 0) ? 0 : 7;
          ProxyAuthenticationRequiredException.field_e = stackIn_110_0;
          return;
        }
        Bzip2State.field_b = Bzip2State.field_b + 1;
        if ((!RememberedLoginMethod.field_f ||
          this.field_b != 0 &&
          this.field_m < 16) && this.field_m != -1) {
          this.field_c = this.field_c + 1;
          if (this.field_c > 250) {
            this.field_c = 0;
            this.field_m = -1;
          }
        }
        if (0 == this.field_b) {
          if (0 == GuestPlayConfirmationForm.field_C &&
            ActiveDefenceRunState.field_c.field_i == 0 &&
            this.field_c == 0 &&
            !this.field_k &&
            this.field_m == -1) {
            this.field_m = 0;
            this.field_c = 0;
          }
          boolean decompiledFrameRemainder2 = true;
          if ((GuestPlayConfirmationForm.field_C == 0 &&
            ActiveDefenceRunState.field_c.field_o.size((byte) 52) < 10 &&
            ActiveDefenceRunState.field_c.field_e[0].getAvailableResources(true) > 30 &&
            ActiveDefenceRunState.field_c.field_b.isEmpty(-3088)) &&
            (decompiledFrameRemainder2 = (this.field_m == -1))) {
            this.field_m = 1;
            this.field_c = 0;
            decompiledFrameRemainder2 = (var19 != 0);
          }
          if ((decompiledFrameRemainder2) &&
            (GuestPlayConfirmationForm.field_C == 0)) {
            if (this.field_m != 2) {
              if ((ActiveDefenceRunState.field_c.field_o.size((byte) 52) > 3 &&
                ActiveDefenceRunState.field_c.field_e[0].getAvailableResources(true) <= 30 ||
                !(ActiveDefenceRunState.field_c.field_o.size((byte) 52) < 10)) && (ActiveDefenceRunState.field_c.field_b.isEmpty(-3088))) {
                if (this.field_m == -1 ||
                  this.field_m == 1) {
                  this.field_m = 2;
                  this.field_c = 0;
                }
                if (this.field_j &&
                  ChatAndAccountNameSupport.field_e == 1) {
                  GuestPlayConfirmationForm.field_C = 1;
                  this.field_m = -1;
                }
              }
            } else {
              if (this.field_m == -1 ||
                this.field_m == 1) {
                this.field_m = 2;
                this.field_c = 0;
              }
              if (this.field_j &&
                ChatAndAccountNameSupport.field_e == 1) {
                GuestPlayConfirmationForm.field_C = 1;
                this.field_m = -1;
              }
            }
          }
          if (GuestPlayConfirmationForm.field_C == 1) {
            this.field_c = 0;
            this.field_m = 3;
            if (ActiveDefenceRunState.field_c.field_x > 1) {
              GuestPlayConfirmationForm.field_C = 2;
              this.field_m = -1;
            }
          }
          if (2 == GuestPlayConfirmationForm.field_C) {
            if (this.field_j &&
              ChatAndAccountNameSupport.field_e == 1) {
              this.field_m = -1;
            }
            if (ActiveDefenceRunState.field_c.field_x == 2) {
              GuestPlayConfirmationForm.field_C = 3;
              this.field_m = 15;
              this.field_c = 0;
            }
          }
          if (GuestPlayConfirmationForm.field_C == 3) {
            if (this.field_j &&
              ChatAndAccountNameSupport.field_e == 1) {
              this.field_m = -1;
            }
            if (ActiveDefenceRunState.field_c.field_x == 5) {
              this.field_m = 5;
              GuestPlayConfirmationForm.field_C = 4;
              this.field_c = 0;
            }
          }
          if (GuestPlayConfirmationForm.field_C == 4) {
            if (this.field_j &&
              1 == ChatAndAccountNameSupport.field_e) {
              this.field_m = -1;
            }
            if (ActiveDefenceRunState.field_c.field_x == 10 &&
              ClientInputAndNoticeResources.field_b < 500 + ActiveDefenceRunState.field_c.field_i ||
              !(ActiveDefenceRunState.field_c.field_x < 11)) {
              this.field_m = 4;
              this.field_c = 0;
              GuestPlayConfirmationForm.field_C = 5;
            }
          }
          if (this.field_m == -1 &&
            !(ActiveDefenceRunState.field_c.field_f.field_k >= 125) &&
            !this.field_g) {
            this.field_g = true;
            this.field_c = 0;
            this.field_m = 6;
            if (var19 != 0 && (this.field_b > 3 &&
              GuestPlayConfirmationForm.field_C == 0 &&
              0 == ActiveDefenceRunState.field_c.field_i &&
              0 == this.field_c &&
              !this.field_k &&
              this.field_m == -1)) {
              this.field_m = 18;
              this.field_c = 0;
            }
          }
        } else {
          if (this.field_b > 3 &&
            GuestPlayConfirmationForm.field_C == 0 &&
            0 == ActiveDefenceRunState.field_c.field_i &&
            0 == this.field_c &&
            !this.field_k &&
            this.field_m == -1) {
            this.field_m = 18;
            this.field_c = 0;
          }
        }
        if (this.field_m == -1 && (ActiveDefenceRunState.field_c.field_r.isEmpty(-3088) ||
          0 != ActiveDefenceRunState.field_c.field_x % 11) && ActiveDefenceRunState.field_c.field_f.field_k > 0) {
          boolean decompiledFrameRemainder1 = true;
          if (!(ActiveDefenceRunState.field_c.field_x >= 11) ||
            !(ViewportSizingController.field_j[2] < 2)) {
            if (this.field_b >= 4 ||
              !(ActiveDefenceRunState.field_c.field_x >= 22) ||
              !(2 > ViewportSizingController.field_j[3])) {
              if (this.field_b < 4 &&
                ActiveDefenceRunState.field_c.field_x >= 33 &&
                2 > ViewportSizingController.field_j[4]) {
                ViewportSizingController.field_j[4] = 2;
                this.field_m = 9;
                decompiledFrameRemainder1 = (var19 != 0);
              }
              if (decompiledFrameRemainder1) {
                if (4 <= this.field_b &&
                  ActiveDefenceRunState.field_c.field_x >= 22 &&
                  ViewportSizingController.field_j[5] < 2) {
                  ViewportSizingController.field_j[5] = 2;
                  this.field_m = 16;
                  decompiledFrameRemainder1 = (var19 != 0);
                }
                if (decompiledFrameRemainder1) {
                  if (ActiveDefenceRunState.field_c.field_x >= 44 &&
                    ViewportSizingController.field_j[0] < 4) {
                    this.field_m = 10;
                    ViewportSizingController.field_j[0] = 4;
                    decompiledFrameRemainder1 = (var19 != 0);
                  }
                  if (decompiledFrameRemainder1) {
                    if (!(ActiveDefenceRunState.field_c.field_x >= 55) ||
                      !(ViewportSizingController.field_j[1] < 4)) {
                      if (ActiveDefenceRunState.field_c.field_x >= 66 &&
                        ViewportSizingController.field_j[2] < 4) {
                        this.field_m = 12;
                        ViewportSizingController.field_j[2] = 4;
                        decompiledFrameRemainder1 = (var19 != 0);
                      }
                      if (decompiledFrameRemainder1) {
                        if (this.field_b >= 4 ||
                          !(77 <= ActiveDefenceRunState.field_c.field_x) ||
                          !(ViewportSizingController.field_j[3] < 4)) {
                          if (this.field_b < 4 &&
                            ActiveDefenceRunState.field_c.field_x >= 88 &&
                            ViewportSizingController.field_j[4] < 4) {
                            ViewportSizingController.field_j[4] = 4;
                            this.field_m = 14;
                            decompiledFrameRemainder1 = (var19 != 0);
                          }
                          if ((decompiledFrameRemainder1) &&
                            (decompiledFrameRemainder1 = !(4 > this.field_b)) &&
                            (decompiledFrameRemainder1 = !(ActiveDefenceRunState.field_c.field_x < 77)) &&
                            (decompiledFrameRemainder1 = !(ViewportSizingController.field_j[5] >= 4))) {
                            this.field_m = 17;
                            ViewportSizingController.field_j[5] = 4;
                            decompiledFrameRemainder1 = (var19 != 0);
                          }
                        }
                        if (decompiledFrameRemainder1) {
                          ViewportSizingController.field_j[3] = 4;
                          this.field_m = 13;
                          if (var19 != 0) {
                            this.field_m = 11;
                            ViewportSizingController.field_j[1] = 4;
                            this.field_m = 8;
                            ViewportSizingController.field_j[3] = 2;
                            ViewportSizingController.field_j[2] = 2;
                            this.field_m = 7;
                          }
                        }
                      }
                    } else {
                      this.field_m = 11;
                      ViewportSizingController.field_j[1] = 4;
                      if (var19 != 0) {
                        this.field_m = 8;
                        ViewportSizingController.field_j[3] = 2;
                        ViewportSizingController.field_j[2] = 2;
                        this.field_m = 7;
                      }
                    }
                  }
                }
              }
            } else {
              this.field_m = 8;
              ViewportSizingController.field_j[3] = 2;
              if (var19 != 0) {
                ViewportSizingController.field_j[2] = 2;
                this.field_m = 7;
              }
            }
          } else {
            ViewportSizingController.field_j[2] = 2;
            this.field_m = 7;
          }
          if (-1 != this.field_m) {
            this.field_c = 0;
          }
        }
        QuickChatPhraseLoader.field_b = QuickChatPhraseLoader.field_b + 1;
        DropTargetWidgetContainer.field_C = DropTargetWidgetContainer.field_C + 1;
        if ((4 <= this.field_m ||
          0 == this.field_m) && (this.field_j &&
          ChatAndAccountNameSupport.field_e == 1)) {
          this.field_k = true;
          this.field_m = -1;
        }
        if (IterableNodeHashTable.field_a[56] &&
          2 <= AccountRequestState.field_d) {
          var3Lifetime1 = 0;
          while (true) {
            if (ViewportSizingController.field_j.length > var3Lifetime1) {
              ViewportSizingController.field_j[var3Lifetime1] = 4;
              var3Lifetime1++;
              if (var19 == 0) {
                continue;
              }
            } else {
              ViewportSizingController.field_j[-1 + ViewportSizingController.field_j.length] = 0;
              DirectByteStorage.field_d = true;
              this.field_s.adjustAvailableResources((byte) -6, 1000);
            }
            break;
          }
          MouseInputListener.playSoundEffect(IntrusiveNodeHashTable.field_a[1], (byte) -11);
        }
        if (!this.field_s.hasConsistentResources(-59)) {
          DirectByteStorage.field_d = true;
        }
        var3Lifetime2 = 0;
        if (param0 != 28803) {
          this.field_v = (IntrusiveDeque) null;
        }
        var4_ref_pd = (EnemyOrb) (ActiveDefenceRunState.field_c.field_r.beginForward((byte) -85));
        boolean decompiledNaturalLoopExit0 = false;
        while (!(decompiledNaturalLoopExit0 = (var4_ref_pd == null))) {
          stackOut_275_0 = IterableNodeHashTable.field_a[55];
          stackIn_284_0 = stackOut_275_0 ? 1 : 0;
          stackIn_276_0 = stackOut_275_0;
          if (var19 == 0) {
            if (stackIn_276_0 &&
              AccountRequestState.field_d >= 2) {
              DirectByteStorage.field_d = true;
              var4_ref_pd.field_o = 0;
            }
            if (var4_ref_pd.field_o > 0) {
              var3Lifetime2 = var3Lifetime2 + var4_ref_pd.field_o;
            }
            var4_ref_pd = (EnemyOrb) (ActiveDefenceRunState.field_c.field_r.nextForward(param0 ^ 29654));
            continue;
          }
          break;
        }
        if (decompiledNaturalLoopExit0) {
          stackIn_284_0 = 0;
        }
        var4Lifetime1 = stackIn_284_0;
        while (true) {
          if (-1 + this.field_d.length <= var4Lifetime1) {
            this.field_d[-1 + this.field_d.length] = var3Lifetime2;
            this.field_x = this.field_x - 1;
            AccountNameAvailabilityValidator.field_r = AccountNameAvailabilityValidator.field_r + this.field_x;
            SocketArchiveNetworkClient.field_r = SocketArchiveNetworkClient.field_r + this.field_x;
            stackIn_291_0 = -1;
            stackIn_291_1 = ~(ActiveDefenceRunState.field_c.field_x % 11);
            break;
          }
          this.field_d[var4Lifetime1] = this.field_d[var4Lifetime1 + 1];
          stackIn_291_0 = this.field_d[var4Lifetime1];
          stackIn_291_1 = this.field_x;
          if (var19 == 0) {
            if (stackIn_291_0 > stackIn_291_1) {
              this.field_x = this.field_d[var4Lifetime1];
            }
            var4Lifetime1++;
            continue;
          }
          break;
        }
        boolean decompiledFrameRemainder4 = true;
        if (stackIn_291_0 == stackIn_291_1 &&
          var3Lifetime2 == 0 &&
          0 < ActiveDefenceRunState.field_c.field_x) {
          this.playWaveMusic(-106);
          decompiledFrameRemainder4 = (var19 != 0);
        }
        if (decompiledFrameRemainder4) {
          if (0 == var3Lifetime2) {
            var4Lifetime2 = this.getWaveMusicGroup((byte) -127);
            if (var4Lifetime2 != WidgetTheme.field_p) {
              TextFieldValidator.switchMidiTrack(AccountLookupText.field_b[var4Lifetime2], 2, false, 1, true, 2);
            }
            WidgetTheme.field_p = var4Lifetime2;
            if (var19 != 0) {
              var4Lifetime2 = 1 + this.getWaveMusicGroup((byte) 98);
              if (ActiveDefenceRunState.field_c.field_x % 11 == 0) {
                var4Lifetime2++;
              }
              if (~var4Lifetime2 != ~WidgetTheme.field_p) {
                TextFieldValidator.switchMidiTrack(AccountLookupText.field_b[var4Lifetime2], 2, false, 1, true, 2);
              }
              WidgetTheme.field_p = var4Lifetime2;
            }
          } else {
            var4Lifetime2 = 1 + this.getWaveMusicGroup((byte) 98);
            if (ActiveDefenceRunState.field_c.field_x % 11 == 0) {
              var4Lifetime2++;
            }
            if (~var4Lifetime2 != ~WidgetTheme.field_p) {
              TextFieldValidator.switchMidiTrack(AccountLookupText.field_b[var4Lifetime2], 2, false, 1, true, 2);
            }
            WidgetTheme.field_p = var4Lifetime2;
          }
        }
        DropTargetWidgetContainer.field_C = DropTargetWidgetContainer.field_C - (DiskCacheWorker.field_d - AccountNameAndSpriteSupport.field_a);
        AccountNameAvailabilityValidator.field_r = AccountNameAvailabilityValidator.field_r - AccountNameAndSpriteSupport.field_a;
        SocketArchiveNetworkClient.field_r = SocketArchiveNetworkClient.field_r - DiskCacheWorker.field_d;
        if (param1) {
          while (WeightedCacheEntry.pollKeyboardEvent(32722)) {
            this.handleGameplayKey(true);
            if (var19 != 0) {
              return;
            }
          }
          if (!IndexedSpriteState.hasGameplayInputOverlay(param0 ^ 28803)) {
            if (this.field_s == null) {
              return;
            }
            if (IterableNodeHashTable.field_a[96]) {
              this.field_t = this.field_t - 16;
              this.cancelCameraPanAndSnap(94);
            }
            if (IterableNodeHashTable.field_a[97]) {
              this.field_t = this.field_t + 16;
              this.cancelCameraPanAndSnap(125);
            }
            if (IterableNodeHashTable.field_a[98]) {
              this.field_h = this.field_h - 16;
              this.cancelCameraPanAndSnap(74);
            }
            if (IterableNodeHashTable.field_a[99]) {
              this.field_h = this.field_h + 16;
              this.cancelCameraPanAndSnap(83);
            }
            if ((LoginPacketSupport.field_a & 4) != 0) {
              var4Lifetime3 = (-AccountNameAndSpriteSupport.field_a + this.field_e) / 4;
              var5Lifetime1 = (-DiskCacheWorker.field_d + this.field_p) / 4;
              var6 = var4Lifetime3 * 4;
              var7_intLifetime1 = var5Lifetime1 * 4;
              if (var4Lifetime3 != 0 ||
                var5Lifetime1 != 0) {
                this.field_p = this.field_p - var7_intLifetime1;
                this.field_e = this.field_e - var6;
                this.field_h = this.field_h + var7_intLifetime1;
                this.field_t = this.field_t + var6;
              }
              this.cancelCameraPanAndSnap(param0 - 28713);
              if (var19 != 0) {
                this.field_p = DiskCacheWorker.field_d;
                this.field_e = AccountNameAndSpriteSupport.field_a;
              }
            } else {
              this.field_p = DiskCacheWorker.field_d;
              this.field_e = AccountNameAndSpriteSupport.field_a;
            }
            BufferedSocket.field_a.setAsRasterTarget(param0 - 28843);
            if (this.field_h < 192) {
              this.field_h = 192;
            }
            if (this.field_t < 320) {
              this.field_t = 320;
            }
            if ((-128 + (-1 + ActiveDefenceRunState.field_c.field_f.field_t) * DualLinkDequeIterator.field_e) < this.field_h) {
              this.field_h = -128 + (ActiveDefenceRunState.field_c.field_f.field_t - 1) * DualLinkDequeIterator.field_e;
            }
            if ((DualLinkDequeIterator.field_e * (ActiveDefenceRunState.field_c.field_f.field_c - 1) - 320) < this.field_t) {
              this.field_t = DualLinkDequeIterator.field_e * (ActiveDefenceRunState.field_c.field_f.field_c - 1) - 320;
            }
            boolean decompiledFrameCompleted0 = true;
            if (null != this.field_s) {
              SectorCacheStore.field_a = (-320 + (AccountNameAndSpriteSupport.field_a + DualLinkDequeIterator.field_e / 2 + this.field_t)) / DualLinkDequeIterator.field_e;
              LoginPasswordSupport.field_b = (this.field_h + (DualLinkDequeIterator.field_e / 2 + (DiskCacheWorker.field_d - 240))) / DualLinkDequeIterator.field_e;
              if (ChatAndAccountNameSupport.field_e == 2 &&
                !this.field_j &&
                null != this.field_s) {
                var4Lifetime3Lifetime1 = SectorCacheStore.field_a + LoginPasswordSupport.field_b * ActiveDefenceRunState.field_c.field_f.field_c;
                if (var4Lifetime3Lifetime1 >= 0 &&
                  var4Lifetime3Lifetime1 < ActiveDefenceRunState.field_c.field_f.field_i &&
                  ActiveDefenceRunState.field_c.field_f.field_o[var4Lifetime3Lifetime1] == 7) {
                  StagedArchiveLoader.field_c = -1;
                  var23 = ActiveDefenceRunState.field_c.findTurretAtTile(var4Lifetime3Lifetime1, param0 - 28908);
                  SectorCacheStore.field_a = var23.field_g;
                  LoginPasswordSupport.field_b = var23.field_h;
                  if (var23 != null) {
                  }
                  if (var23.field_p == this.field_s) {
                    MouseInputListener.playSoundEffect(IntrusiveNodeHashTable.field_a[3], (byte) -11);
                    var23.clearTurretFootprint(param0 ^ 28810);
                    ActiveDefenceRunState.field_c.reconcileTurretsWithMap(-1);
                  }
                }
              }
              if (CheckboxWidget.field_G == 1 &&
                !this.field_j &&
                DiskCacheWorker.field_d < 360 &&
                DiskCacheWorker.field_d > 60) {
                this.cancelCameraPanAndSnap(85);
                if (null != this.field_s) {
                  boolean decompiledFrameCompleted1 = true;
                  regionExit2: {
                    regionExit3: {
                      boolean decompiledFrameRemainder0 = true;
                      var4Lifetime3Lifetime1 = SectorCacheStore.field_a + ActiveDefenceRunState.field_c.field_f.field_c * LoginPasswordSupport.field_b;
                      var5Lifetime1Lifetime1 = this.field_s.getAvailableResources(true);
                      var6Lifetime1 = ContextualClientException.field_a[this.field_f][0];
                      var7_intLifetime1Lifetime1 = ResourceOrb.getTurretFootprintSize((byte) 47, this.field_f);
                      var8Lifetime1 = 0;
                      if (var4Lifetime3Lifetime1 >= 0 &&
                        var4Lifetime3Lifetime1 < ActiveDefenceRunState.field_c.field_f.field_i &&
                        ViewportSizingController.field_j[this.field_f] >= 0) {
                        if ((!this.canPlaceTurretAtTile(var7_intLifetime1Lifetime1, param0 - 6076, var4Lifetime3Lifetime1) ||
                          this.field_f == 6 &&
                          this.packDirectionalTurretPlacementLengths(var4Lifetime3Lifetime1, var7_intLifetime1Lifetime1, (byte) -126) == 0) &&
                          (decompiledFrameRemainder0 = (ChatAndAccountNameSupport.field_e == 1)) &&
                          (decompiledFrameRemainder0 = !(!this.canFitTurretBorder(var4Lifetime3Lifetime1, var7_intLifetime1Lifetime1, 1)))) {
                          LockedLevelAndStartupSupport.field_a = AccountNameAndSpriteSupport.field_a;
                          if (this.field_f != 6) {
                            ArchiveIndex.field_j = FrameTimer.field_a;
                            if (var19 != 0) {
                              ArchiveIndex.field_j = TickSliderWidget.field_J;
                            }
                          } else {
                            ArchiveIndex.field_j = TickSliderWidget.field_J;
                          }
                          ProxySocketConnector.field_f = DiskCacheWorker.field_d;
                          if (LockedLevelAndStartupSupport.field_a < 128) {
                            LockedLevelAndStartupSupport.field_a = 128;
                          }
                          if (LockedLevelAndStartupSupport.field_a > 512) {
                            LockedLevelAndStartupSupport.field_a = 512;
                          }
                          StagedArchiveLoader.field_c = 100;
                          decompiledFrameRemainder0 = (var19 != 0);
                        }
                        if (decompiledFrameRemainder0) {
                          if ((var5Lifetime1Lifetime1 < var6Lifetime1) &&
                            (decompiledFrameRemainder0 = (ChatAndAccountNameSupport.field_e == 1))) {
                            ProxySocketConnector.field_f = DiskCacheWorker.field_d;
                            LockedLevelAndStartupSupport.field_a = AccountNameAndSpriteSupport.field_a;
                            ArchiveIndex.field_j = LoadingDialogSupport.field_b;
                            if (LockedLevelAndStartupSupport.field_a < 128) {
                              LockedLevelAndStartupSupport.field_a = 128;
                            }
                            StagedArchiveLoader.field_c = 100;
                            decompiledFrameRemainder0 = !(LockedLevelAndStartupSupport.field_a <= 512);
                            if (decompiledFrameRemainder0) {
                              LockedLevelAndStartupSupport.field_a = 512;
                            }
                          }
                          if ((decompiledFrameRemainder0) &&
                            (!(var5Lifetime1Lifetime1 < var6Lifetime1) ||
                            var19 != 0)) {
                            StagedArchiveLoader.field_c = -1;
                            var9_ref_kb = ActiveDefenceRunState.field_c.findTurretAtTile(var4Lifetime3Lifetime1, -116);
                            var5Lifetime1Lifetime1 = var5Lifetime1Lifetime1 - var6Lifetime1;
                            if (var9_ref_kb != null) {
                              System.out.println("Oops");
                            }
                            boolean decompiledFrameCompleted2 = true;
                            var11_ref_kb = new Turret(SectorCacheStore.field_a, LoginPasswordSupport.field_b, this.field_f, 0, this.field_s, ActiveDefenceRunState.field_c);
                            if (this.field_f == 6) {
                              boolean decompiledFrameCompleted5 = true;
                              var12 = this.packDirectionalTurretPlacementLengths(var4Lifetime3Lifetime1, var7_intLifetime1Lifetime1, (byte) -74);
                              var13_int = var12 & 255;
                              if (var13_int > 0) {
                                var14_int = 0;
                                while (var14_int < var7_intLifetime1Lifetime1) {
                                  stackIn_409_0 = 0;
                                  if (var19 != 0) {
                                    decompiledFrameCompleted5 = false;
                                    break;
                                  }
                                  var15_int = stackIn_409_0;
                                  while (var7_intLifetime1Lifetime1 > var15_int) {
                                    var10_int = ActiveDefenceRunState.field_c.field_f.field_c * var15_int + var4Lifetime3Lifetime1 + var13_int + var14_int;
                                    ActiveDefenceRunState.field_c.field_f.field_o[var10_int] = 7;
                                    ActiveDefenceRunState.field_c.field_f.field_j[var10_int] = 29;
                                    var15_int++;
                                  }
                                  var14_int++;
                                }
                                if (decompiledFrameCompleted5) {
                                  var14 = new Turret(var13_int + SectorCacheStore.field_a, LoginPasswordSupport.field_b, this.field_f, 0, this.field_s, ActiveDefenceRunState.field_c);
                                  ((Turret) (var14)).field_s = var11_ref_kb;
                                  ActiveDefenceRunState.field_c.field_o.addLast(-96, (IntrusiveNode) (var14));
                                }
                              }
                              if (decompiledFrameCompleted5) {
                                var14_int = 255 & var12 >> 8;
                                stackIn_409_0 = 0;
                              }
                              boolean decompiledFrameCompleted4 = true;
                              if (stackIn_409_0 < var14_int) {
                                var15_int = 0;
                                while (var7_intLifetime1Lifetime1 > var15_int) {
                                  stackIn_422_0 = 0;
                                  if (var19 != 0) {
                                    decompiledFrameCompleted4 = false;
                                    break;
                                  }
                                  var16 = stackIn_422_0;
                                  while (var16 < var7_intLifetime1Lifetime1) {
                                    var10_intLifetime2 = -var14_int + (var15_int + var4Lifetime3Lifetime1 + var16 * ActiveDefenceRunState.field_c.field_f.field_c);
                                    ActiveDefenceRunState.field_c.field_f.field_o[var10_intLifetime2] = 7;
                                    ActiveDefenceRunState.field_c.field_f.field_j[var10_intLifetime2] = 29;
                                    var16++;
                                  }
                                  var15_int++;
                                }
                                if (decompiledFrameCompleted4) {
                                  var15 = new Turret(SectorCacheStore.field_a - var14_int, LoginPasswordSupport.field_b, this.field_f, 0, this.field_s, ActiveDefenceRunState.field_c);
                                  var15.field_s = var11_ref_kb;
                                  ActiveDefenceRunState.field_c.field_o.addLast(param0 - 28887, var15);
                                }
                              }
                              if (decompiledFrameCompleted4) {
                                var15_int = var12 >> 16 & 255;
                                stackIn_422_0 = var15_int;
                              }
                              boolean decompiledFrameCompleted3 = true;
                              if (stackIn_422_0 > 0) {
                                var16 = 0;
                                while (var7_intLifetime1Lifetime1 > var16) {
                                  stackIn_436_0 = 0;
                                  if (var19 != 0) {
                                    decompiledFrameCompleted3 = false;
                                    break;
                                  }
                                  var17_int = stackIn_436_0;
                                  while (var7_intLifetime1Lifetime1 > var17_int) {
                                    var10_intLifetime3 = ActiveDefenceRunState.field_c.field_f.field_c * (var17_int + var15_int) + var16 + var4Lifetime3Lifetime1;
                                    ActiveDefenceRunState.field_c.field_f.field_o[var10_intLifetime3] = 7;
                                    ActiveDefenceRunState.field_c.field_f.field_j[var10_intLifetime3] = 29;
                                    var17_int++;
                                  }
                                  var16++;
                                }
                                if (decompiledFrameCompleted3) {
                                  var16_ref_kb = new Turret(SectorCacheStore.field_a, LoginPasswordSupport.field_b + var15_int, this.field_f, 0, this.field_s, ActiveDefenceRunState.field_c);
                                  var16_ref_kb.field_s = var11_ref_kb;
                                  ActiveDefenceRunState.field_c.field_o.addLast(-128, var16_ref_kb);
                                }
                              }
                              if (decompiledFrameCompleted3) {
                                var16 = (var12 & -16777216) >> 24;
                                stackIn_436_0 = ~var16;
                              }
                              if (stackIn_436_0 < -1) {
                                var17_intLifetime1 = 0;
                                while (var7_intLifetime1Lifetime1 > var17_intLifetime1) {
                                  stackIn_450_0 = 0;
                                  if (var19 != 0) {
                                    decompiledFrameCompleted2 = false;
                                    break;
                                  }
                                  var18 = stackIn_450_0;
                                  while (var18 < var7_intLifetime1Lifetime1) {
                                    var10_intLifetime4 = var17_intLifetime1 + var4Lifetime3Lifetime1 + (var18 - var16) * ActiveDefenceRunState.field_c.field_f.field_c;
                                    ActiveDefenceRunState.field_c.field_f.field_o[var10_intLifetime4] = 7;
                                    ActiveDefenceRunState.field_c.field_f.field_j[var10_intLifetime4] = 29;
                                    var18++;
                                  }
                                  var17_intLifetime1++;
                                }
                                if (decompiledFrameCompleted2) {
                                  var17 = new Turret(SectorCacheStore.field_a, LoginPasswordSupport.field_b - var16, this.field_f, 0, this.field_s, ActiveDefenceRunState.field_c);
                                  var17.field_s = var11_ref_kb;
                                  ActiveDefenceRunState.field_c.field_o.addLast(param0 ^ -28908, var17);
                                }
                              }
                            }
                            if (decompiledFrameCompleted2) {
                              stackIn_450_0 = 0;
                            }
                            var12Lifetime2 = stackIn_450_0;
                            scanLoop4: while (true) {
                              if (var12Lifetime2 < var7_intLifetime1Lifetime1) {
                                stackIn_461_0 = 0;
                                if (var19 != 0) {
                                  break scanLoop4;
                                }
                                var13_intLifetime1 = stackIn_461_0;
                                while (var7_intLifetime1Lifetime1 > var13_intLifetime1) {
                                  var10_intLifetime1 = var13_intLifetime1 * ActiveDefenceRunState.field_c.field_f.field_c + var12Lifetime2 + var4Lifetime3Lifetime1;
                                  ActiveDefenceRunState.field_c.field_f.field_o[var10_intLifetime1] = 7;
                                  ActiveDefenceRunState.field_c.field_f.field_j[var10_intLifetime1] = 29;
                                  var13_intLifetime1++;
                                }
                                var12Lifetime2++;
                                continue;
                              }
                              stackIn_461_0 = 3;
                              break;
                            }
                            if (stackIn_461_0 == this.field_f) {
                              ActiveDefenceRunState.field_c.field_s = ActiveDefenceRunState.field_c.field_s + 1;
                            }
                            if (this.field_f != 6) {
                              MouseInputListener.playSoundEffect(IntrusiveNodeHashTable.field_a[1], (byte) -11);
                              if (var19 != 0) {
                                FullscreenFocusCanvas.playSoundEffectAtRate(param0 - 28749, IntrusiveNodeHashTable.field_a[56], 800);
                              }
                            } else {
                              FullscreenFocusCanvas.playSoundEffectAtRate(param0 - 28749, IntrusiveNodeHashTable.field_a[56], 800);
                            }
                            ActiveDefenceRunState.field_c.field_o.addLast(-117, var11_ref_kb);
                            var12_ref_im = new IntrusiveDeque();
                            while (true) {
                              if (!ActiveDefenceRunState.field_c.field_o.isEmpty(-3088)) {
                                var24_ref = (Turret) (ActiveDefenceRunState.field_c.field_o.beginForward((byte) -74));
                                var24_ref.unlink(param0 ^ 28858);
                                var12_ref_im.addLast(-98, var24_ref);
                                if (var19 == 0) {
                                  continue;
                                }
                              } else {
                                while (!var12_ref_im.isEmpty(-3088)) {
                                  var25_ref = (Turret) (var12_ref_im.beginForward((byte) -78));
                                  var13 = var25_ref;
                                  stackIn_498_0 = (Turret) (ActiveDefenceRunState.field_c.field_o.beginForward((byte) -29));
                                  if (var19 != 0) {
                                    break regionExit3;
                                  }
                                  var14Lifetime2 = stackIn_498_0;
                                  while (var14Lifetime2 != null) {
                                    stackIn_532_0 = ((Turret) (var14Lifetime2)).field_h;
                                    stackIn_532_1 = var25_ref.field_h;
                                    if (stackIn_532_0 <= stackIn_532_1 && (!(var25_ref.field_g < ((Turret) (var14Lifetime2)).field_g) ||
                                      ~((Turret) (var14Lifetime2)).field_h != ~var25_ref.field_h)) {
                                      var14Lifetime2 = (Turret) (ActiveDefenceRunState.field_c.field_o.nextForward(853));
                                      continue;
                                    }
                                    ThreeSliceButtonPainter.insertAdjacentNodeWithIntGuard(var25_ref, -65, (IntrusiveNode) (var14Lifetime2));
                                    var14Lifetime2 = null;
                                    var13 = null;
                                    break;
                                  }
                                  if (var13 != null) {
                                    ActiveDefenceRunState.field_c.field_o.addLast(param0 - 28907, (IntrusiveNode) (var13));
                                  }
                                }
                              }
                              break;
                            }
                            var8Lifetime1 = 1;
                          }
                        }
                      }
                      if (var8Lifetime1 != 0) {
                        break regionExit2;
                      }
                      if (var4Lifetime3Lifetime1 < 0) {
                        break regionExit2;
                      }
                      if (ActiveDefenceRunState.field_c.field_f.field_i <= var4Lifetime3Lifetime1) {
                        break regionExit2;
                      }
                      if (ChatAndAccountNameSupport.field_e != 1) {
                        if (CheckboxWidget.field_G != 1) {
                          break regionExit2;
                        }
                        if (!IterableNodeHashTable.field_a[81]) {
                          break regionExit2;
                        }
                      }
                      if (var5Lifetime1Lifetime1 <= 0) {
                        break regionExit2;
                      }
                      if (ActiveDefenceRunState.field_c.field_f.field_o[var4Lifetime3Lifetime1] != 7) {
                        break regionExit2;
                      }
                      StagedArchiveLoader.field_c = -1;
                      var26 = ActiveDefenceRunState.field_c.findTurretAtTile(var4Lifetime3Lifetime1, -120);
                      var9_ref_kb = var26;
                      LoginPasswordSupport.field_b = var26.field_h;
                      stackIn_498_0 = var26;
                    }
                    SectorCacheStore.field_a = stackIn_498_0.field_g;
                    if (this.field_s == var9_ref_kb.field_p &&
                      var9_ref_kb.field_F < ViewportSizingController.field_j[var9_ref_kb.field_C]) {
                      var10 = ContextualClientException.field_a[var9_ref_kb.field_C];
                      var11 = var10.length;
                      var12Lifetime1 = var9_ref_kb.field_F + 1;
                      if (var12Lifetime1 < var11 &&
                        var5Lifetime1Lifetime1 >= var10[var12Lifetime1]) {
                        var5Lifetime1Lifetime1 = var5Lifetime1Lifetime1 - var10[var12Lifetime1];
                        MouseInputListener.playSoundEffect(IntrusiveNodeHashTable.field_a[3], (byte) -11);
                        ActiveDefenceRunState.field_c.field_o.addLast(-125, new Turret(SectorCacheStore.field_a, LoginPasswordSupport.field_b, var9_ref_kb.field_C, var12Lifetime1, this.field_s, ActiveDefenceRunState.field_c));
                        var9_ref_kb.field_C = -1;
                        var28 = new IntrusiveDeque();
                        while (!ActiveDefenceRunState.field_c.field_o.isEmpty(-3088)) {
                          var27_ref = (Turret) (ActiveDefenceRunState.field_c.field_o.beginForward((byte) -85));
                          var27_ref.unlink(57);
                          var28.addLast(param0 - 28917, var27_ref);
                          if (var19 != 0) {
                            decompiledFrameCompleted1 = false;
                            break;
                          }
                        }
                        if (decompiledFrameCompleted1) {
                          while (!var28.isEmpty(-3088)) {
                            var29_ref = (Turret) (var28.beginForward((byte) 119));
                            var14Lifetime1 = var29_ref;
                            stackIn_531_0 = ActiveDefenceRunState.field_c;
                            if (var19 != 0) {
                              decompiledFrameCompleted0 = false;
                              break;
                            }
                            var15Lifetime1 = (Turret) (((IntrusiveDeque) (Object) stackIn_531_0.field_o).beginForward((byte) 124));
                            while (var15Lifetime1 != null) {
                              stackIn_532_0Lifetime2 = var15Lifetime1.field_h;
                              stackIn_532_1Lifetime2 = var29_ref.field_h;
                              if (stackIn_532_0Lifetime2 <= stackIn_532_1Lifetime2 && (!(var29_ref.field_g < var15Lifetime1.field_g) ||
                                ~var29_ref.field_h != ~var15Lifetime1.field_h)) {
                                var15Lifetime1 = (Turret) (ActiveDefenceRunState.field_c.field_o.nextForward(853));
                                continue;
                              }
                              ThreeSliceButtonPainter.insertAdjacentNodeWithIntGuard(var29_ref, -65, var15Lifetime1);
                              var14Lifetime1 = null;
                              var15_ref = null;
                              break;
                            }
                            if (var14Lifetime1 != null) {
                              ActiveDefenceRunState.field_c.field_o.addLast(-83, (IntrusiveNode) (var14Lifetime1));
                            }
                          }
                        }
                      }
                    }
                  }
                  if ((decompiledFrameCompleted1) &&
                    (decompiledFrameCompleted0)) {
                    this.field_s.resetAvailableResources(false);
                  }
                  if (decompiledFrameCompleted0) {
                    this.field_s.adjustAvailableResources((byte) -6, var5Lifetime1Lifetime1);
                  }
                }
              }
            }
            if (decompiledFrameCompleted0) {
              if (RememberedLoginMethod.field_f &&
                -1 != this.field_m) {
                if (this.field_b == 0) {
                  return;
                }
                if (this.field_m >= 16) {
                  return;
                }
              }
              ActiveDefenceRunState.field_c.tickDefenceSimulation((byte) 98);
              stackIn_531_0 = ActiveDefenceRunState.field_c;
            }
            ((DefenceRun) (Object) stackIn_531_0).tickDefenceVisualEffects((byte) 104);
            RememberedLoginMethod.field_g = RememberedLoginMethod.field_g + 1;
            stackIn_532_0Lifetime1 = ~RememberedLoginMethod.field_g;
            stackIn_532_1Lifetime1 = -1001;
            if (stackIn_532_0Lifetime1 < stackIn_532_1Lifetime1) {
              var4Lifetime3Lifetime2 = RememberedLoginMethod.field_g / 1000;
              var21 = ActiveDefenceRunState.field_c.field_e;
              var6Lifetime2 = 0;
              scanLoop5: while (true) {
                if (var6Lifetime2 < var21.length) {
                  var7 = var21[var6Lifetime2];
                  var8Lifetime1Lifetime1 = 0;
                  stackIn_553_0 = 0;
                  if (var19 != 0) {
                    break scanLoop5;
                  }
                  var9 = stackIn_553_0;
                  while (ActiveDefenceRunState.field_c.field_f.field_o.length > var9) {
                    stackIn_546_0 = ActiveDefenceRunState.field_c.field_f.field_o[var9];
                    stackIn_546_1 = 6;
                    if (stackIn_546_0 == stackIn_546_1) {
                      ActiveDefenceRunState.field_c.field_b.addLast(-123, new ResourceOrb(var9 % ActiveDefenceRunState.field_c.field_f.field_c, var9 / ActiveDefenceRunState.field_c.field_f.field_c, var7, var9 / ActiveDefenceRunState.field_c.field_f.field_c + var9 % ActiveDefenceRunState.field_c.field_f.field_c, var4Lifetime3Lifetime2));
                      if ((var9 % ActiveDefenceRunState.field_c.field_f.field_c) > var8Lifetime1Lifetime1) {
                        var8Lifetime1Lifetime1 = var9 % ActiveDefenceRunState.field_c.field_f.field_c;
                      }
                    }
                    var9++;
                  }
                  stackIn_546_0Lifetime1 = -1;
                  stackIn_546_1Lifetime1 = ~var8Lifetime1Lifetime1;
                  if (stackIn_546_0Lifetime1 > stackIn_546_1Lifetime1 &&
                    var8Lifetime1Lifetime1 < 64 &&
                    33 < ActiveDefenceRunState.field_c.field_x &&
                    ActiveDefenceRunState.field_c.field_a) {
                    DefenceRun.unlockAchievement(17, 238, (byte) -25);
                  }
                  var6Lifetime2++;
                  continue;
                }
                stackIn_553_0 = RememberedLoginMethod.field_g - 1000 * var4Lifetime3Lifetime2;
                break;
              }
              RememberedLoginMethod.field_g = stackIn_553_0;
              return;
            }
          }
          return;
        }
        return;
    }

    private final void handleGameplayKey(boolean param0) {
        DefencePlayerState dupTemp$0 = null;
        int stackIn_5_0 = 0;
        int var2;
        int var3;
        if (RegistrationAgreementPane.field_K == 13 &&
          this.field_o == 0) {
          var2 = 1;
          MouseInputListener.playSoundEffect(IntrusiveNodeHashTable.field_a[45], (byte) -11);
          var3 = var2;
          stackIn_5_0 = (!FriendListAndLoginState.isGuestOrMembershipUnavailable((byte) 123)) ? 0 : 7;
          DualLinkNode.selectMenuPageWithReturnTarget(stackIn_5_0, 2, false, var3);
          return;
        }
        if (!param0) {
          return;
        }
        if (RegistrationAgreementPane.field_K == 83) {
          if (ActiveDefenceRunState.field_c.field_g > (10 + ActiveDefenceRunState.field_c.field_i) && (ActiveDefenceRunState.field_c.field_x % 11 != 0 &&
            0 < ActiveDefenceRunState.field_c.field_x ||
            0 == ActiveDefenceRunState.field_c.field_x ||
            ActiveDefenceRunState.field_c.field_r.isEmpty(-3088) &&
            !(ActiveDefenceRunState.field_c.field_e[0].field_f <= 0))) {
            dupTemp$0 = ActiveDefenceRunState.field_c.field_e[0];
            dupTemp$0.field_f = dupTemp$0.field_f + (-ActiveDefenceRunState.field_c.field_i + ActiveDefenceRunState.field_c.field_g);
            ActiveDefenceRunState.field_c.field_g = 10 + ActiveDefenceRunState.field_c.field_i;
          }
          if (1 == GuestPlayConfirmationForm.field_C) {
            GuestPlayConfirmationForm.field_C = 2;
            this.field_m = -1;
          }
        }
        if (16 == RegistrationAgreementPane.field_K &&
          this.field_f != 0 &&
          ViewportSizingController.field_j[0] >= 0) {
          this.field_f = 0;
          MouseInputListener.playSoundEffect(IntrusiveNodeHashTable.field_a[2], (byte) -11);
        }
        if (RegistrationAgreementPane.field_K == 17 &&
          this.field_f != 1 &&
          ViewportSizingController.field_j[1] >= 0) {
          this.field_f = 1;
          MouseInputListener.playSoundEffect(IntrusiveNodeHashTable.field_a[2], (byte) -11);
        }
        if (RegistrationAgreementPane.field_K == 18 &&
          this.field_f != 2 &&
          0 <= ViewportSizingController.field_j[2]) {
          this.field_f = 2;
          MouseInputListener.playSoundEffect(IntrusiveNodeHashTable.field_a[2], (byte) -11);
        }
        if (19 == RegistrationAgreementPane.field_K &&
          this.field_b < 4 &&
          this.field_f != 3 &&
          ViewportSizingController.field_j[3] >= 0) {
          this.field_f = 3;
          MouseInputListener.playSoundEffect(IntrusiveNodeHashTable.field_a[2], (byte) -11);
        }
        if (RegistrationAgreementPane.field_K == 20 &&
          this.field_b < 4 &&
          this.field_f != 4 &&
          ViewportSizingController.field_j[4] >= 0) {
          this.field_f = 4;
          MouseInputListener.playSoundEffect(IntrusiveNodeHashTable.field_a[2], (byte) -11);
        }
        if (RegistrationAgreementPane.field_K == 19 &&
          this.field_b >= 4 &&
          this.field_f != 5 &&
          ViewportSizingController.field_j[5] >= 0) {
          this.field_f = 5;
          MouseInputListener.playSoundEffect(IntrusiveNodeHashTable.field_a[2], (byte) -11);
        }
        if (20 == RegistrationAgreementPane.field_K &&
          this.field_b >= 4 &&
          this.field_f != 6 && !(ViewportSizingController.field_j[6] < 0)) {
          this.field_f = 6;
          MouseInputListener.playSoundEffect(IntrusiveNodeHashTable.field_a[2], (byte) -11);
        }
    }

    private final boolean canFitTurretBorder(int param0, int param1, int param2) {
        int discarded$1 = 0;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int stackIn_4_0 = 0;
        int stackIn_4_1 = 0;
        int stackIn_19_0 = 0;
        var7 = OrbDefence.field_D ? 1 : 0;
        if (param2 != 1) {
          discarded$1 = this.packDirectionalTurretPlacementLengths(79, -127, (byte) -25);
        }
        var5 = -1;
        scanLoop1: while (true) {
          stackIn_4_0 = ~var5;
          stackIn_4_1 = ~(1 + param1);
          if (stackIn_4_0 > stackIn_4_1) {
            stackIn_19_0 = -1;
            if (var7 != 0) {
              return stackIn_19_0 != 0;
            }
            var6 = stackIn_19_0;
            while ((1 + param1) > var6) {
              var4 = ActiveDefenceRunState.field_c.field_f.field_c * var6 + (var5 + param0);
              stackIn_4_0 = ~var4;
              stackIn_4_1 = -1;
              if (stackIn_4_0 <= stackIn_4_1 &&
                ActiveDefenceRunState.field_c.field_f.field_i > var4) {
                if (ActiveDefenceRunState.field_c.field_f.field_o[var4] == 7) {
                  return false;
                }
                var6++;
                continue;
              } else {
                return false;
              }
            }
            var5++;
            continue scanLoop1;
          }
          break;
        }
        return true;
    }

    final void queueRunHighscore(int param0) {
        if (DropTargetWidgetContainer.field_A == null &&
          ActiveDefenceRunState.field_c.field_e[0].field_d > 0 &&
          !DirectByteStorage.field_d) {
          if (0 == this.field_b) {
            DropTargetWidgetContainer.field_A = new HighscoreSubmission(0, 65535, AccountNameAvailabilityValidator.field_r, DropTargetWidgetContainer.field_C, SocketArchiveNetworkClient.field_r, QuickChatPhraseLoader.field_b, new int[]{ActiveDefenceRunState.field_c.field_x + ActiveDefenceRunState.field_c.field_e[0].field_d * 105});
          }
          if (1 == this.field_b) {
            DropTargetWidgetContainer.field_A = new HighscoreSubmission(1, 65534, AccountNameAvailabilityValidator.field_r, DropTargetWidgetContainer.field_C, SocketArchiveNetworkClient.field_r, QuickChatPhraseLoader.field_b, new int[]{105 * ActiveDefenceRunState.field_c.field_e[0].field_d + ActiveDefenceRunState.field_c.field_x});
          }
          if (this.field_b == 2) {
            DropTargetWidgetContainer.field_A = new HighscoreSubmission(2, 65533, AccountNameAvailabilityValidator.field_r, DropTargetWidgetContainer.field_C, SocketArchiveNetworkClient.field_r, QuickChatPhraseLoader.field_b, new int[]{ActiveDefenceRunState.field_c.field_e[0].field_d * 105 + ActiveDefenceRunState.field_c.field_x});
          }
          if (this.field_b == 3) {
            DropTargetWidgetContainer.field_A = new HighscoreSubmission(3, 65532, AccountNameAvailabilityValidator.field_r, DropTargetWidgetContainer.field_C, SocketArchiveNetworkClient.field_r, QuickChatPhraseLoader.field_b, new int[]{ActiveDefenceRunState.field_c.field_x + ActiveDefenceRunState.field_c.field_e[0].field_d * 105});
          }
          if (this.field_b == 4) {
            DropTargetWidgetContainer.field_A = new HighscoreSubmission(4, 65531, AccountNameAvailabilityValidator.field_r, DropTargetWidgetContainer.field_C, SocketArchiveNetworkClient.field_r, QuickChatPhraseLoader.field_b, new int[]{ActiveDefenceRunState.field_c.field_e[0].field_d * 105 + ActiveDefenceRunState.field_c.field_x});
          }
          if (5 == this.field_b) {
            DropTargetWidgetContainer.field_A = new HighscoreSubmission(5, 65530, AccountNameAvailabilityValidator.field_r, DropTargetWidgetContainer.field_C, SocketArchiveNetworkClient.field_r, QuickChatPhraseLoader.field_b, new int[]{ActiveDefenceRunState.field_c.field_e[0].field_d * 105 + ActiveDefenceRunState.field_c.field_x});
          }
          if (!GuestPlayState.isGuestPlay((byte) 31)) {
            DiskCacheWorker.queueHighscoreSubmission(3, 10, DropTargetWidgetContainer.field_A);
          }
        }
        if (param0 != -1) {
          this.field_e = -41;
        }
    }

    final static void writeValueRequest(int param0, PendingValueRequest param1, int param2) {
        BitPacketBuffer var3 = null;
        try {
          var3 = GameOutputPacketState.field_b;
          var3.writeCipheredByte(param0, param2 ^ 108);
          if (param2 != 14) {
            field_r = (char[]) null;
          }
          var3.writeByte(param1.field_g, -68);
          var3.writeShort((byte) -60, param1.field_h);
        } catch (RuntimeException runtimeException) {
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) runtimeException), "nk.H(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    private final void playWaveMusic(int param0) {
        int discarded$1 = 0;
        int var2;
        var2 = this.getWaveMusicGroup((byte) 111);
        TextFieldValidator.switchMidiTrack(AccountLookupText.field_b[var2], 2, false, 1, true, 2);
        if (param0 > -80) {
          discarded$1 = this.getWaveMusicGroup((byte) -48);
        }
        WidgetTheme.field_p = var2;
        if (0 != ActiveDefenceRunState.field_c.field_x &&
          ActiveDefenceRunState.field_c.field_g < ActiveDefenceRunState.field_c.field_i + 50 &&
          !ActiveDefenceRunState.field_c.field_r.isEmpty(-3088)) {
          ActiveDefenceRunState.field_c.field_g = 50 + ActiveDefenceRunState.field_c.field_i;
        }
    }

    public static void clearStaticReferences(byte param0) {
        if (param0 != 15) {
          field_q = (MouseInputListener) null;
        }
        field_w = null;
        field_q = null;
        field_r = null;
    }

    final static int pollAccountDialogInput(byte param0) {
        int var1_int = 0;
        RuntimeException var1 = null;
        int var2 = 0;
        int stackIn_8_0 = 0;
        int stackIn_14_0 = 0;
        int stackIn_17_0 = 0;
        int stackIn_21_0 = 0;
        int stackIn_24_0 = 0;
        int stackIn_26_0 = 0;
        RuntimeException decompiledCaughtException = null;
        var2 = OrbDefence.field_D ? 1 : 0;
        try {
          AccountModalState.field_d.processPointerInput(PasswordValidator.field_o, false, true, AppletBrowserSupport.field_b);
          AccountModalState.field_d.advanceDialogs(123);
          do {
            if (!WeightedCacheEntry.pollKeyboardEvent(32722)) {
              if (MidiNoteMask.field_g != -1) {
                var1_int = MidiNoteMask.field_g;
                SecondaryNodeDeque.queueAccountDialogAction(-1, 0);
                stackIn_8_0 = var1_int;
                return stackIn_8_0;
              }
              break;
            }
            AccountModalState.field_d.processKeyInput(MenuOrbAnimation.field_k, true, RegistrationAgreementPane.field_K);
          } while (var2 == 0);
          if (param0 >= -93) {
            field_w = (GameConnectionPhase) null;
          }
          if (QuickChatPhrase.field_p) {
            stackIn_14_0 = 3;
            return stackIn_14_0;
          }
          if (PacketBuffer.field_m == FriendLookupAndAwardSupport.field_c) {
            stackIn_17_0 = 1;
            return stackIn_17_0;
          }
          if (!RichTextLayout.field_u.hasValidationResponse(false)) {
            stackIn_21_0 = 1;
            return stackIn_21_0;
          }
          if (PacketBuffer.field_m != ParagraphTextPainter.field_g) {
            stackIn_26_0 = -1;
            return stackIn_26_0;
          }
          stackIn_24_0 = 2;
          return stackIn_24_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) var1), "nk.D(" + param0 + ')');
        }
    }

    private final void cancelCameraPanAndSnap(int param0) {
        if (param0 < 69) {
          return;
        }
        if (this.field_u > 0) {
          this.field_u = 0;
          this.field_t = this.field_t / 4 * 4;
          this.field_h = 4 * (this.field_h / 4);
        }
    }

    private final int getWaveMusicGroup(byte param0) {
        int var5 = 0;
        int var3 = 86 % ((-68 - param0) / 57);
        int var2 = 0;
        if (33 <= ActiveDefenceRunState.field_c.field_x) {
          var2 = 3;
        }
        if (66 <= ActiveDefenceRunState.field_c.field_x) {
          var2 = 6;
        }
        int var4 = ActiveDefenceRunState.field_c.field_x / 11 * 11 + 11;
        if (!(var4 > DefaultTextWidgetRenderer.field_f[ActiveDefenceRunState.field_c.field_m].length)) {
          var5 = DefaultTextWidgetRenderer.field_f[ActiveDefenceRunState.field_c.field_m][var4 - 1];
          if (var5 == 9 ||
            var5 == 10) {
            var2 = 9;
          }
        }
        return var2;
    }

    DefenceGameView(int param0) {
        this.field_h = 192;
        this.field_d = new int[1500];
        this.field_t = 320;
        this.field_e = 0;
        this.field_p = 0;
        this.field_f = 0;
        this.field_g = false;
        this.field_i = 0;
        this.field_u = 200;
        this.field_a = -1;
        this.field_x = 1;
        GuestPlayState.field_a = param0;
        this.field_b = param0;
        this.field_k = false;
        if (param0 > 3) {
          this.field_u = 400;
        }
        this.field_v = new IntrusiveDeque();
        this.field_i = 0;
        this.field_m = -1;
        AccountNameAvailabilityValidator.field_r = 0;
        this.field_o = 0;
        TextLayout.field_f = 0;
        DropTargetWidgetContainer.field_C = 0;
        ViewportSizingController.field_j = new int[]{2, 2, -1, -1, -1, -1, 0};
        SocketArchiveNetworkClient.field_r = 0;
        QuickChatPhraseLoader.field_b = 0;
        this.field_c = 0;
        RememberedLoginMethod.field_g = 1000;
        ActiveDefenceRunState.field_c = new DefenceRun(param0);
        this.field_s = this.field_l < 0 ? null : ActiveDefenceRunState.field_c.field_e[this.field_l];
        ActiveDefenceRunState.field_c.runGameSessionSetupStub((byte) -4, 0, 0);
        GuestPlayConfirmationForm.field_C = 0;
        this.playWaveMusic(-97);
    }

    static {
        field_q = new MouseInputListener();
        field_r = new char[]{(char)95, (char)97, (char)98, (char)99, (char)100, (char)101, (char)102, (char)103, (char)104, (char)105, (char)106, (char)107, (char)108, (char)109, (char)110, (char)111, (char)112, (char)113, (char)114, (char)115, (char)116, (char)117, (char)118, (char)119, (char)120, (char)121, (char)122, (char)48, (char)49, (char)50, (char)51, (char)52, (char)53, (char)54, (char)55, (char)56, (char)57};
        field_w = new GameConnectionPhase();
    }
}
