/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class HostileRevenantMissionScript extends MissionScript {
    private WorldEntity field_i;
    private int field_h;
    static int field_l;
    private MissionTextPrompt field_u;
    private GridPoint field_k;
    private GridPoint field_p;
    private GridPoint field_r;
    private GridPoint field_j;
    private GridPoint field_q;
    static int field_f;
    private boolean field_s;
    private SceneryObject field_n;
    private GridPoint field_t;
    private int field_e;
    private GridPoint[] field_d;
    private SceneryObject field_o;
    private int field_g;
    private MissionTextPrompt field_m;

    final boolean suppressSpecialEntityUpdates(byte param0) {
        int var2;
        if (!this.field_s &&
          StatefulWidgetRenderer.field_t == 3) {
          var2 = -24 % ((57 - param0) / 47);
          return true;
        }
        return false;
    }

    final void updateMission(int param0) {
        int fieldTemp$0 = 0;
        int fieldTemp$1 = 0;
        int fieldTemp$2 = 0;
        int fieldTemp$3 = 0;
        GridPoint stackIn_36_0 = null;
        int stackIn_36_1 = 0;
        int stackIn_36_2 = 0;
        int stackIn_37_3;
        GridPoint var3;
        int var4;
        int var5;
        WorldEntity var5_ref_oj;
        int var6;
        WorldEntity var7;
        int var8;
        WorldEntity var9;
        WorldEntity var10;
        WorldEntity var11;
        WorldObject var12;
        GridPoint var13;
        int var4Lifetime1;
        int var4Lifetime2;
        int var4Lifetime3;
        int var4Lifetime4;
        int var4Lifetime5;
        int var5Lifetime1;
        int var5Lifetime2;
        int var6Lifetime1;
        int var6Lifetime2;
        int var4Lifetime1Lifetime1;
        int var4Lifetime5Lifetime1;
        var8 = HostileSpawn.field_I ? 1 : 0;
        var11 = TextHotspotBounds.field_m[0];
        var3 = var11.field_j;
        if (this.field_o != null) {
          this.field_o.field_j.copyCoordinatesFrom((byte) 46, var3);
          this.field_o.field_l.setCoordinates(var11.field_l.field_a - 0.5, var11.field_l.field_f - 0.5, param0 + 2);
          this.field_o.field_c = var11.field_c;
          if (!(32.0 > var11.field_c) &&
            !(var11.field_c > 224.0)) {
            if (var11.field_c < 96.0) {
              this.field_o.field_c = 64.0;
            } else if (!(var11.field_c < 160.0)) {
              this.field_o.field_c = 192.0;
            } else {
              this.field_o.field_c = 128.0;
            }
          } else {
            this.field_o.field_c = 0.0;
          }
          this.field_o.field_l.offsetAlongHeading(25, (byte) 94, var11.field_c);
          this.field_o.normalizeSubtilePosition((byte) 117);
        }
        if (StatefulWidgetRenderer.field_t == 3 &&
          !this.field_s) {
          this.field_i.field_n = false;
          var4 = -this.field_k.field_e + var3.field_e;
          var5 = var3.field_g - this.field_k.field_g;
          if (var4 > -2 &&
            var4 < 2 &&
            var5 < 0) {
            this.field_s = true;
            this.field_i.field_n = true;
            LabeledWidgetContainer.field_E.setCoordinates(-1, 8360, -1);
            this.field_k.field_g = this.field_k.field_g + 1;
            var6 = this.field_k.getClampedTileIndex(-4);
            AccountSessionSnapshot.field_a.field_c[var6] = 4;
            AccountSessionSnapshot.field_a.field_c[var6 - 1] = 4;
            AccountSessionSnapshot.field_a.field_c[var6 + 1] = 4;
            fieldTemp$0 = DualLinkNode.field_o;
            DualLinkNode.field_o = DualLinkNode.field_o + 1;
            InvasionMissionScript.field_w[fieldTemp$0] = new SceneryObject(AccountSessionSnapshot.field_a, this.field_k, 145, MissionSelectionAndResourceAccess.field_c, 0, false);
            TickedSliderWidget.field_N = 150;
            StartupAudioAndSamplePlayback.playSoundEffect(1, MeshFaceBucketsAndSoundEffects.field_c, 31, true);
          } else {
            LabeledWidgetContainer.field_E.copyCoordinatesFrom((byte) 46, this.field_i.field_j);
          }
        }
        if (this.field_s) {
          if (0 == (15 & ReflectionCheckRequest.field_u) &&
            null != this.field_d) {
            var4Lifetime1 = 3 & ReflectionCheckRequest.field_u / 16;
            if (!ClientContextException.isMarkedTileNearPlayer((byte) -127, this.field_d[var4Lifetime1])) {
              var9 = new WorldEntity(this.field_d[var4Lifetime1], 18, MissionSelectionAndResourceAccess.field_c);
              var5_ref_oj = var9;
              var5_ref_oj.field_M = 0;
              fieldTemp$1 = ProxySocketFactory.field_j;
              ProxySocketFactory.field_j = ProxySocketFactory.field_j + 1;
              TextHotspotBounds.field_m[fieldTemp$1] = var9;
            }
          }
          if (!(this.field_i.field_I > 0) ||
            this.field_i.field_i != 8) {
            ScoreLookupAndRoutefindingState.removeNearbySceneryItem(this.field_k, false);
            var4Lifetime1Lifetime1 = this.field_k.getClampedTileIndex(-4);
            AccountSessionSnapshot.field_a.field_c[var4Lifetime1Lifetime1] = 0;
            AccountSessionSnapshot.field_a.field_c[var4Lifetime1Lifetime1 - 1] = 0;
            AccountSessionSnapshot.field_a.field_c[1 + var4Lifetime1Lifetime1] = 0;
            if (0 < ImageProducerRasterBuffer.field_p) {
              CrossfadingMidiPcmStream.selectObjectiveWaypoint(16, 1);
              LabeledWidgetContainer.field_E.copyCoordinatesFrom((byte) 46, this.field_p);
            } else {
              CrossfadingMidiPcmStream.selectObjectiveWaypoint(17, param0 + 2);
              LabeledWidgetContainer.field_E.copyCoordinatesFrom((byte) 46, this.field_r);
            }
            MenuWidget.field_D = 9000;
            this.field_h = 500;
            TickedSliderWidget.field_N = MenuWidget.field_D;
            LinkTextWidgetRenderer.unlockAchievement(235, (byte) 86, 20);
            this.field_s = false;
            if (TextLineMetrics.field_h &&
              this.field_j != null &&
              this.field_j.field_e > 18) {
              var5Lifetime1 = this.field_j.getClampedTileIndex(-4);
              AccountSessionSnapshot.field_a.field_c[var5Lifetime1] = 0;
              AccountSessionSnapshot.field_a.field_c[var5Lifetime1 + 1] = 0;
              stackIn_36_0 = this.field_j;
              stackIn_36_1 = 18;
              stackIn_36_2 = 8360;
              if (AccountNameNormalizationSupport.field_b) {
                stackIn_37_3 = 237;
              } else {
                stackIn_37_3 = -1;
              }
              ((GridPoint) (Object) stackIn_36_0).setCoordinates(stackIn_36_1, stackIn_36_2, stackIn_37_3);
            }
          }
        }
        if (StatefulWidgetRenderer.field_t == 16 &&
          null == this.field_o &&
          0 > this.field_g) {
          var4Lifetime2 = SocketArchiveNetworkClient.manhattanDistance(var3, (byte) -90, this.field_p);
          if (4 > var4Lifetime2) {
            LoginCredentials.startScriptedPlayerSequence((double)(this.field_p.field_e + 1), 0, (double)(this.field_p.field_g + 3), true, 0);
            this.field_o = new SceneryObject(AccountSessionSnapshot.field_a, var3, 230, MissionSelectionAndResourceAccess.field_c, 0, false);
            this.field_o.field_c = var11.field_c;
            fieldTemp$2 = DualLinkNode.field_o;
            DualLinkNode.field_o = DualLinkNode.field_o + 1;
            InvasionMissionScript.field_w[fieldTemp$2] = this.field_o;
          }
        }
        if (null != this.field_o &&
          WeightedObjectCache.field_i != ClientLookupTables.field_d) {
          this.field_n = this.field_o;
          this.field_g = 1000;
          this.field_o = null;
          CrossfadingMidiPcmStream.selectObjectiveWaypoint(17, param0 + 2);
          LabeledWidgetContainer.field_E.setCoordinates(-1, 8360, -1);
        }
        if (0 <= this.field_g) {
          this.field_g = this.field_g - 1;
          if (this.field_g == 0) {
            ScoreLookupAndRoutefindingState.removeNearbySceneryItem(this.field_p, false);
            this.field_n.field_u = null;
            this.field_n.field_i = -1;
            CrossfadingMidiPcmStream.selectObjectiveWaypoint(14, 1);
            LabeledWidgetContainer.field_E.copyCoordinatesFrom((byte) 46, this.field_q);
            var4Lifetime3 = this.field_p.getClampedTileIndex(-4);
            AccountSessionSnapshot.field_a.field_c[var4Lifetime3] = 0;
            AccountSessionSnapshot.field_a.field_c[var4Lifetime3 + 1] = 0;
            AccountSessionSnapshot.field_a.field_c[var4Lifetime3 - AccountSessionSnapshot.field_a.field_d] = 0;
            AccountSessionSnapshot.field_a.field_c[-AccountSessionSnapshot.field_a.field_d + var4Lifetime3 + 1] = 0;
            if (PendingByteArrayRead.field_l == 1 &&
              ArchiveNetworkClient.tryAcquireSoundEffectCooldown((byte) 86)) {
              RasterAndMixerState.field_c.playSample(NetworkArchiveRequest.field_A[17], 100, EncodedNameCredentials.field_i);
            }
            for (var5Lifetime2 = 1; var5Lifetime2 < 5; var5Lifetime2++) {
              for (var6Lifetime1 = 0; 256 >= var6Lifetime1; var6Lifetime1 += 16) {
                var12 = AlphaWidgetContainer.field_F[LoginPanelAndScoreState.field_c];
                var12.field_c = (double)var6Lifetime1;
                var12.field_j.copyCoordinatesFrom((byte) 46, this.field_n.field_j);
                var12.field_l.setCoordinates(0.0, 0.0, 1);
                var12.field_i = 8;
                var12.field_h = var5Lifetime2;
                var12.field_e = 0;
                var12.field_l.offsetAlongHeading(4 * var5Lifetime2, (byte) 94, var12.field_c);
                var12.turnTowardHeading(225, -10.0 + (var12.field_c + Math.random() * 20.0), 50);
                LoginPanelAndScoreState.field_c = LoginPanelAndScoreState.field_c + 1;
              }
            }
          }
        }
        if (param0 != -1) {
          return;
        }
        if (StatefulWidgetRenderer.field_t == 17 &&
          var3.field_e >= this.field_r.field_e - 7 &&
          this.field_r.field_e + 4 > var3.field_e) {
          var4Lifetime4 = 24 * (this.field_r.field_g - 5);
          if (PendingByteArrayRead.field_p.field_g < var4Lifetime4) {
            PendingByteArrayRead.field_p.field_g = var4Lifetime4;
          }
          if (!MusicPatchPcmStream.field_l &&
            var3.field_g <= 5 + this.field_r.field_g) {
            MusicPatchPcmStream.field_l = true;
            LabeledWidgetContainer.field_E.setCoordinates(-1, param0 ^ -8361, -1);
            this.field_e = 300;
          }
          if (-10 + this.field_r.field_g > var3.field_g) {
            var3.field_g = this.field_r.field_g - 10;
          }
          if (MusicPatchPcmStream.field_l &&
            var3.field_e < this.field_r.field_e) {
            var11.field_l.field_f = var11.field_l.field_f + 0.2;
          } else {
            if (MusicPatchPcmStream.field_l &&
              this.field_r.field_e < var3.field_e) {
              var11.field_l.field_f = var11.field_l.field_f - 0.2;
            }
          }
          if (MusicPatchPcmStream.field_l) {
            if (this.field_e <= 0) {
              AccountNameAndAchievementSupport.awardMissionAchievement(false, 3);
            } else {
              this.field_e = this.field_e - 1;
            }
          }
          if (MusicPatchPcmStream.field_l &&
            (7 & 300 - this.field_e) == 0) {
            var13 = new GridPoint(this.field_t);
            var13.field_e = var13.field_e + ((int)(4.0 * Math.random()) - 1);
            var13.field_g = var13.field_g + (-2 + (int)(4.0 * Math.random()));
            var6Lifetime2 = 18;
            if (this.field_e != 300) {
              if (Math.random() < 0.4) {
                var6Lifetime2 = 1;
              }
            } else {
              var13.copyCoordinatesFrom((byte) 46, this.field_t);
              var6Lifetime2 = 27;
              var13.field_g = var13.field_g - 4;
            }
            var10 = new WorldEntity(var13, var6Lifetime2, MissionSelectionAndResourceAccess.field_c);
            var7 = var10;
            if (var6Lifetime2 == 1) {
              var7.field_B = 100;
            }
            fieldTemp$3 = ProxySocketFactory.field_j;
            ProxySocketFactory.field_j = ProxySocketFactory.field_j + 1;
            TextHotspotBounds.field_m[fieldTemp$3] = var10;
          }
        }
        if (StatefulWidgetRenderer.field_t == 14) {
          if (var3.field_g < this.field_q.field_g + 7 &&
            this.field_q.field_e + 10 > var3.field_e) {
            var4Lifetime5 = -640 + 24 * (this.field_q.field_e + 10);
            if (PendingByteArrayRead.field_p.field_e > var4Lifetime5) {
              PendingByteArrayRead.field_p.field_e = var4Lifetime5;
            }
          }
          var4Lifetime5Lifetime1 = SocketArchiveNetworkClient.manhattanDistance(this.field_q, (byte) -127, var3);
          if (var4Lifetime5Lifetime1 < 3) {
            ReflectionCheckRequest.field_k = true;
            AccountNameAndAchievementSupport.awardMissionAchievement(false, 3);
            LinkTextWidgetRenderer.unlockAchievement(225, (byte) -110, 30);
          }
        }
        if (0 < this.field_h) {
          this.field_h = this.field_h - 1;
        }
        if (TextLineMetrics.field_h &&
          AccountNameNormalizationSupport.field_b &&
          this.field_j != null &&
          AccountSessionSnapshot.field_a.field_g[var3.getClampedTileIndex(-4)] == 2) {
          LinkTextWidgetRenderer.unlockAchievement(this.field_j.field_g, (byte) -111, this.field_j.field_e);
          this.field_j = null;
          this.field_u.field_a = 1;
        }
    }

    final void drawMissionPrompts(byte param0) {
        if (17 == StatefulWidgetRenderer.field_t &&
          0 < this.field_h) {
          this.field_m.field_d = -this.field_m.field_h + (480 + PendingByteArrayRead.field_p.field_g - 50);
          this.field_m.field_l = (-this.field_m.field_m + 640) / 2 + PendingByteArrayRead.field_p.field_e;
          this.field_m.drawIfVisible((byte) -76);
        }
        if (this.field_u.field_a == 1) {
          this.field_u.drawIfVisible((byte) -127);
        }
        int var2 = 76 % ((-48 - param0) / 38);
    }

    final void initializeMission(int param0) {
        int[] var2;
        int var3;
        int var4;
        int[] var5;
        int var6;
        int[] var7;
        int[] var8;
        int[] var9;
        int[] var10;
        int var3Lifetime1;
        var4 = HostileSpawn.field_I ? 1 : 0;
        var9 = AccountSessionSnapshot.field_a.field_v;
        var7 = var9;
        var5 = var7;
        var10 = var5;
        var8 = var10;
        var2 = var8;
        this.field_i = PacketBuffer.field_p[param0];
        if (var9.length < 12) {
          this.field_k = new GridPoint();
          this.field_p = new GridPoint();
          this.field_r = new GridPoint();
          this.field_q = new GridPoint();
          this.field_t = new GridPoint();
        } else {
          this.field_k = new GridPoint(var9[2], var9[3]);
          this.field_p = new GridPoint(var9[4], var9[5]);
          this.field_r = new GridPoint(var9[6], var9[7]);
          this.field_q = new GridPoint(var9[8], var9[9]);
          this.field_t = new GridPoint(var9[10], var9[11]);
        }
        if (var10.length >= 20) {
          for (var3 = 0; 4 > var3; var3++) {
            this.field_d[var3] = new GridPoint(var2[2 * var3 + 12], var2[1 + 2 * var3 + 12]);
          }
        } else {
          this.field_d = null;
        }
        this.field_m = new MissionTextPrompt(DisplayModeEnumerator.field_b, 24 * this.field_k.field_e, 24 + this.field_k.field_g * 24);
        CrossfadingMidiPcmStream.selectObjectiveWaypoint(3, 1);
        this.field_g = -1;
        this.field_s = false;
        if (TextLineMetrics.field_h &&
          var10.length > 20) {
          this.field_j = new GridPoint(var10[20], var10[21]);
        }
        if (22 < var10.length) {
          this.field_u = new MissionTextPrompt(MissionMapEditor.field_c, 24 * var10[22], 24 * var10[23]);
        }
        if (!AccountNameNormalizationSupport.field_b) {
          var6 = 0;
          var3Lifetime1 = var6;
          while (AccountSessionSnapshot.field_a.field_g.length > var6) {
            if (2 == AccountSessionSnapshot.field_a.field_g[var6]) {
              if (4 != AccountSessionSnapshot.field_a.field_c[var6]) {
                if (2 == AccountSessionSnapshot.field_a.field_c[var6]) {
                  AccountSessionSnapshot.field_a.field_c[var6] = 4;
                }
              } else {
                AccountSessionSnapshot.field_a.field_c[var6] = 0;
              }
            }
            var6++;
          }
        }
    }

    final static void drawAlternatingScanlines(int param0, int param1, int param2, int param3, int param4) {
        int var6 = 0;
        int var5_int = 0;
        int var7 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var5 = null;
        var7 = HostileSpawn.field_I ? 1 : 0;
        try {
          var5_int = param1 + param0;
          for (var6 = (param0 & 1) + param0; var6 < var5_int; var6 += 2) {
            SoftwareRasterizer.drawHorizontalLineAlpha(param3, var6, param4, 65793, 96);
          }
          if (param2 != 11992) {
            HostileRevenantMissionScript.segmentsIntersectStrictly(0.5819263259193922, (byte) 31, 0.515826981495636, 0.17239172967428718, 0.7326247205058647, 1.0288611625496324, -0.6530990291171533, 1.5894862770774536, 1.0324946007427929);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) var5), "fb.A(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ')');
        }
    }

    final void onMissionEnded(int param0) {
        if (param0 != 0) {
          return;
        }
        if (!AccountNameNormalizationSupport.field_b) {
          LinkTextWidgetRenderer.unlockAchievement(224, (byte) 40, 31);
        } else {
          LinkTextWidgetRenderer.unlockAchievement(214, (byte) -114, 41);
        }
    }

    final String getMissionBriefingText(boolean param0) {
        if (3 != StatefulWidgetRenderer.field_t) {
          return RichTextWidget.field_K;
        }
        if (this.field_s) {
          return CipherPacketBuffer.field_v;
        }
        if (param0) {
          this.drawMissionPrompts((byte) 80);
        }
        return TormentMissionScript.field_l;
    }

    final boolean isAlternateMusicRegion(GridPoint param0, boolean param1, byte param2) {
        RuntimeException var4 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param2 == 109) {
            return true;
          }
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_7_0 = var4;
          stackIn_7_1 = new StringBuilder().append("fb.BA(");
          if (param0 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param1).append(',').append(param2).append(')').toString());
        }
    }

    final static boolean segmentsIntersectStrictly(double param0, byte param1, double param2, double param3, double param4, double param5, double param6, double param7, double param8) {
        double var17 = -param8 + param3;
        double var19 = -param5 + param7;
        double var21 = -param4 + param3;
        double var23 = -param0 + param7;
        if (param1 != 43) {
          return false;
        }
        double var25 = -param6 + param3;
        double var27 = param7 - param2;
        if ((-(var25 * var19) + var27 * var17) * (-(var19 * var21) + var23 * var17) >= 0.0) {
          return false;
        }
        var21 = -param8 + param6;
        var27 = -param7 + param2;
        var23 = param2 - param5;
        var25 = -param3 + param6;
        var19 = -param0 + param2;
        var17 = -param4 + param6;
        if (0.0 <= (-(var25 * var19) + var27 * var17) * (var23 * var17 - var19 * var21)) {
          return false;
        }
        return true;
    }

    public HostileRevenantMissionScript() {
        this.field_d = new GridPoint[4];
    }

    static {
        field_f = 480;
        field_l = 0;
    }
}
