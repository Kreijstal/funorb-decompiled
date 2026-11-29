/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class NightmareMissionScript extends MissionScript {
    private MissionTextPrompt field_k;
    private GridPoint[] field_r;
    private MissionTextPrompt field_i;
    private MissionTextPrompt field_v;
    private MissionTextPrompt field_H;
    private GridPoint field_l;
    private MissionTextPrompt field_t;
    private GridPoint field_h;
    private GridPoint field_g;
    private GridPoint field_o;
    private MissionTextPrompt field_d;
    private GridPoint field_A;
    private MissionTextPrompt field_D;
    private MissionTextPrompt field_q;
    private MissionTextPrompt field_y;
    private WorldEntity field_x;
    private GridPoint field_u;
    private GridPoint field_z;
    private MissionTextPrompt field_p;
    private int field_f;
    private MissionTextPrompt field_w;
    private GridPoint field_j;
    static PacketBuffer field_s;
    static RgbSprite field_C;
    private GridPoint field_G;
    static boolean field_n;
    private MissionTextPrompt field_m;
    private GridPoint field_F;
    static int[] field_e;
    static String field_E;
    static IndexedSprite[] field_B;

    final void onMissionEnded(int param0) {
        int var2;
        int var3;
        int var4;
        var4 = HostileSpawn.field_I ? 1 : 0;
        var2 = 0;
        var3 = param0;
        while (var3 < ProxySocketFactory.field_j) {
          if (TextHotspotBounds.field_m[var3] != null &&
            TextHotspotBounds.field_m[var3].field_i == 27) {
            var2 = 1;
          } else {
            var3++;
            continue;
          }
          break;
        }
        if (var2 == 0) {
          LinkTextWidgetRenderer.unlockAchievement(229, (byte) -118, 26);
        }
        return;
    }

    final void updateMission(int param0) {
        int var3;
        GridPoint var4;
        var3 = HostileSpawn.field_I ? 1 : 0;
        var4 = TextHotspotBounds.field_m[0].field_j;
        if (0 == this.field_D.field_a) {
          if (VolumeRampingMidiPcmStream.field_Q[5]) {
            this.field_D.field_a = 2;
          } else {
            if (SocketArchiveNetworkClient.manhattanDistance(var4, (byte) -97, this.field_l) < 2) {
              this.field_D.field_a = 1;
            }
          }
        }
        if (null != this.field_x &&
          this.field_x.field_I <= 0) {
          this.field_D.field_a = 2;
          this.field_x = null;
          this.field_H.field_a = 2;
        }
        if (~this.field_H.field_a == param0 &&
          VolumeRampingMidiPcmStream.field_Q[5]) {
          this.field_H.field_a = 1;
        }
        if (this.field_q.field_a == 0 &&
          SocketArchiveNetworkClient.manhattanDistance(var4, (byte) -117, this.field_F) < 2) {
          this.field_q.field_a = 1;
        }
        if (this.field_v.field_a == 0 &&
          SocketArchiveNetworkClient.manhattanDistance(var4, (byte) -76, this.field_j) < 2) {
          this.field_v.field_a = 1;
        }
        if (this.field_m.field_a == 0 &&
          SocketArchiveNetworkClient.manhattanDistance(var4, (byte) -97, this.field_z) < 2) {
          this.field_m.field_a = 1;
        }
        if (this.field_t.field_a == 0 &&
          2 > SocketArchiveNetworkClient.manhattanDistance(var4, (byte) -125, this.field_u)) {
          this.field_t.field_a = 1;
          this.field_p.field_a = 1;
          if (!VolumeRampingMidiPcmStream.field_Q[5] &&
            !VolumeRampingMidiPcmStream.field_Q[7]) {
            this.field_t.field_a = 2;
          } else {
            this.field_p.field_a = 2;
          }
        }
        if (this.field_w.field_a == 0 &&
          SocketArchiveNetworkClient.manhattanDistance(var4, (byte) -73, this.field_g) < 2) {
          this.field_w.field_a = 1;
        }
        if (this.field_k.field_a == 0) {
          if (2 > SocketArchiveNetworkClient.manhattanDistance(var4, (byte) -127, this.field_r[0])) {
            this.field_k.field_a = 1;
            this.field_k.field_d = this.field_r[0].field_g * 24;
            this.field_k.field_l = 24 * (this.field_r[0].field_e + 2);
          } else {
            if (2 > SocketArchiveNetworkClient.manhattanDistance(var4, (byte) -107, this.field_r[1])) {
              this.field_k.field_l = -this.field_k.field_m + 24 * (-2 + this.field_r[1].field_e);
              this.field_k.field_a = 1;
              this.field_k.field_d = (this.field_r[1].field_g - 2) * 24 - this.field_k.field_h;
            }
          }
        }
        if (this.field_i.field_a == 0 &&
          2 > SocketArchiveNetworkClient.manhattanDistance(var4, (byte) -110, this.field_G)) {
          this.field_i.field_a = 1;
        }
        if (this.field_y.field_a == 0 &&
          SocketArchiveNetworkClient.manhattanDistance(var4, (byte) -88, this.field_h) < 2) {
          this.field_y.field_a = 1;
        }
        if ((ReflectionCheckRequest.field_u & 15) == 0 &&
          null != this.field_x) {
          this.placeAmmoPickupIfAbsent(this.field_A, -1);
        }
        super.updateMission(param0 ^ 0);
    }

    final static int getEmailAvailabilityReplySize(byte param0) {
        if (param0 > -19) {
          field_s = (PacketBuffer) null;
          return 1;
        }
        return 1;
    }

    final void onSecurityConsoleActivated(int param0, WorldEntity param1) {
        int var4 = 0;
        GridPoint var5 = null;
        RuntimeException stackIn_15_0 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var3_int = 0;
        RuntimeException var3 = null;
        var4 = HostileSpawn.field_I ? 1 : 0;
        try {
          this.field_f = this.field_f - 1;
          if (this.field_f == 1) {
            var5 = TextHotspotBounds.field_m[0].field_j;
            this.field_d.field_a = 1;
            if (var5.field_g < 40) {
              this.field_d.field_l = 1968;
              this.field_d.field_d = 552;
            } else {
              if (var5.field_e < 48) {
                this.field_d.field_l = 360;
                this.field_d.field_d = 1536;
              } else {
                this.field_d.field_l = 1776;
                this.field_d.field_d = 2136;
              }
            }
          }
          if (this.field_f == 0) {
            MissionTrackAndProjectileSupport.field_a = 0;
            MenuWidget.field_D = 500;
            TickedSliderWidget.field_N = MenuWidget.field_D;
          } else {
            MissionTrackAndProjectileSupport.field_a = 1;
            TextLineMetrics.field_d = TextLineMetrics.field_d - 7;
            TickedSliderWidget.field_N = 150;
          }
          var3_int = -76 % ((23 - param0) / 32);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_15_0 = var3;
          stackIn_15_1 = new StringBuilder().append("ob.J(").append(param0).append(',');
          if (param1 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(')').toString());
        }
    }

    final void initializeMission(int param0) {
        int[] var2;
        int var3;
        int var4;
        int[] var5;
        int[] var7;
        int[] var8;
        int var6;
        int var3Lifetime1;
        var4 = HostileSpawn.field_I ? 1 : 0;
        this.field_f = 3;
        var8 = AccountSessionSnapshot.field_a.field_v;
        var7 = var8;
        var5 = var7;
        var2 = var5;
        this.field_o = new GridPoint(var8[2], var8[3]);
        this.field_l = new GridPoint(var8[4], var8[5]);
        this.field_F = new GridPoint(var8[10], var8[11]);
        this.field_j = new GridPoint(var8[16], var8[17]);
        this.field_z = new GridPoint(var8[12], var8[13]);
        this.field_g = new GridPoint(var8[18], var8[19]);
        this.field_G = new GridPoint(var8[14], var8[15]);
        this.field_h = new GridPoint(var8[22], var8[23]);
        this.field_u = new GridPoint(var8[24], var8[25]);
        this.field_r[0] = new GridPoint(var8[28], var8[29]);
        this.field_r[1] = new GridPoint(var8[30], var8[31]);
        this.field_D = new MissionTextPrompt(BufferedSocket.field_p, 48 + 24 * this.field_l.field_e, -20 + 24 * (this.field_l.field_g - 3));
        this.field_H = new MissionTextPrompt(TileLightingAndMenuResources.field_e, 24 * var8[6], -30 + (-96 + var8[7] * 24), 150);
        this.field_q = new MissionTextPrompt(TileLightingAndMenuResources.field_b, 0, 48 + 24 * this.field_F.field_g);
        this.field_q.field_l = -this.field_q.field_m + (this.field_F.field_e - 3) * 24;
        this.field_v = new MissionTextPrompt(LogoMeshMaterial.field_b, 24 * this.field_j.field_e - 24, 48 + this.field_j.field_g * 24);
        this.field_m = new MissionTextPrompt(DebouncedFieldValidator.field_h, this.field_z.field_e * 24, -96 + this.field_z.field_g * 24 - 30);
        this.field_t = new MissionTextPrompt(DualLinkDeque.field_f, 0, this.field_u.field_g * 24);
        this.field_t.field_l = 48 + 24 * this.field_u.field_e;
        this.field_p = new MissionTextPrompt(PendingBinarySubmission.field_p, 0, this.field_u.field_g * 24);
        this.field_p.field_l = (2 + this.field_u.field_e) * 24;
        this.field_w = new MissionTextPrompt(PendingBinarySubmission.field_j, this.field_g.field_e * 24, 24 * this.field_g.field_g - 102);
        this.field_k = new MissionTextPrompt(InvalidFieldStatusAndEffectRendering.field_e, 0, 0);
        this.field_i = new MissionTextPrompt(MissionBriefingScreen.field_p, 0, 24 * (this.field_G.field_g + 2));
        this.field_i.field_l = 24 * (this.field_G.field_e + 2);
        this.field_y = new MissionTextPrompt(TileLightingAndSpriteDecoding.field_a, 0, (this.field_h.field_g + 2) * 24);
        this.field_y.field_l = 48 + 24 * this.field_h.field_e;
        if (VolumeRampingMidiPcmStream.field_Q[5]) {
          this.field_D.field_a = 2;
          this.field_H.field_a = 2;
        }
        this.field_A = new GridPoint();
        var3 = 0;
        while (AccountValidationError.field_a > var3) {
          if (DestructibleTileSupport.field_b[var3] != null &&
            DestructibleTileSupport.field_b[var3].field_i == 0 &&
            DestructibleTileSupport.field_b[var3].field_h == 4) {
            this.field_A.copyCoordinatesFrom((byte) 46, DestructibleTileSupport.field_b[var3].field_j);
          } else {
            var3++;
            continue;
          }
          break;
        }
        var6 = 0;
        var3Lifetime1 = var6;
        while (ProxySocketFactory.field_j > var6) {
          if (null != TextHotspotBounds.field_m[var6] &&
            TextHotspotBounds.field_m[var6].field_i == 20 &&
            SocketArchiveNetworkClient.manhattanDistance(TextHotspotBounds.field_m[var6].field_j, (byte) -87, this.field_l) < 8) {
            this.field_x = TextHotspotBounds.field_m[var6];
          } else {
            var6++;
            continue;
          }
          break;
        }
        this.field_d = new MissionTextPrompt(MembershipExpansionPanel.field_k, 0, 0);
        CrossfadingMidiPcmStream.selectObjectiveWaypoint(param0, param0 ^ 1);
        LabeledWidgetContainer.field_E.copyCoordinatesFrom((byte) 46, this.field_o);
        return;
    }

    final void drawMissionPrompts(byte param0) {
        int var3;
        GridPoint var4;
        var3 = -77 % ((param0 + 48) / 38);
        var4 = TextHotspotBounds.field_m[0].field_j;
        this.field_D.drawActivePromptOrMarkOffscreen(-115);
        this.field_H.drawActivePromptOrMarkOffscreen(-114);
        if (this.field_H.field_a == 1 &&
          this.field_H.field_d + this.field_H.field_h >= 24 * var4.field_g) {
          this.field_H.field_a = 2;
        }
        this.field_q.drawActivePromptOrMarkOffscreen(-126);
        if (this.field_q.field_a == 1 &&
          this.field_q.field_l + this.field_q.field_m > 24 * var4.field_e) {
          this.field_q.field_a = 2;
        }
        this.field_v.drawActivePromptOrMarkOffscreen(-119);
        this.field_i.drawActivePromptOrMarkOffscreen(-114);
        this.field_y.drawActivePromptOrMarkOffscreen(-111);
        this.field_m.drawActivePromptOrMarkOffscreen(-127);
        this.field_t.drawActivePromptOrMarkOffscreen(-128);
        this.field_p.drawActivePromptOrMarkOffscreen(-107);
        this.field_w.drawActivePromptOrMarkOffscreen(-106);
        this.field_k.drawActivePromptOrMarkOffscreen(-120);
        this.field_d.drawActivePromptOrMarkOffscreen(-125);
    }

    public static void clearStaticReferences(byte param0) {
        field_s = null;
        field_C = null;
        field_e = null;
        if (param0 > -80) {
          field_B = (IndexedSprite[]) null;
        }
        field_B = null;
        field_E = null;
    }

    final String getMissionBriefingText(boolean param0) {
        if (param0) {
          field_e = (int[]) null;
        }
        return DebouncedFieldValidator.field_i;
    }

    public NightmareMissionScript() {
        this.field_r = new GridPoint[2];
    }

    static {
        field_s = new PacketBuffer(256);
        field_e = new int[]{24, 27, 5};
        field_E = "Achievements";
    }
}
