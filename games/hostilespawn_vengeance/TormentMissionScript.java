/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class TormentMissionScript extends MissionScript {
    private GridPoint[] field_h;
    private GridPoint field_m;
    static String field_l;
    private MissionTextPrompt field_d;
    static String field_j;
    private GridPoint field_i;
    static AwtRasterBuffer field_n;
    private ObjectiveWaypointIndicator[] field_f;
    static RgbSprite field_g;
    static boolean field_e;
    private MissionTextPrompt field_k;

    public static void clearStaticReferences(int param0) {
        field_n = null;
        field_l = null;
        field_g = null;
        field_j = null;
        int var1 = -82 / ((-63 - param0) / 43);
    }

    final static void reloadAppletPage(byte param0, java.applet.Applet param1) {
        try {
          int var2_int = 0;
          String var3 = null;
          String var5 = null;
          int var4 = 0;
          java.net.URL var6 = null;
          String var5Lifetime1;
          String var5Lifetime2;
          var2_int = 67 / ((param0 - 27) / 42);
          try {
            var3 = param1.getDocumentBase().getFile();
            var5 = var3;
            var5Lifetime1 = var3;
            var4 = var3.indexOf('?');
            var5Lifetime2 = "reload.ws";
            if (var4 >= 0) {
              var5Lifetime2 = var5Lifetime2 + var3.substring(var4);
            }
            var6 = new java.net.URL(param1.getCodeBase(), var5Lifetime2);
            param1.getAppletContext().showDocument(ByteStorage.addUpdatedSessionParameters(param1, true, var6), "_self");
          } catch (Exception exception) {
            exception.printStackTrace();
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final boolean drawMarkersAndAllowDefaultOverlay(int param0) {
        int var4 = 0;
        ObjectiveWaypointIndicator[] var2;
        int var3;
        ObjectiveWaypointIndicator var5;
        int var6;
        ObjectiveWaypointIndicator[] var7;
        var6 = HostileSpawn.field_I ? 1 : 0;
        var3 = 118 % ((38 - param0) / 53);
        var7 = this.field_f;
        var2 = var7;
        for (var4 = 0; var4 < var7.length; var4++) {
          var5 = var7[var4];
          if (var5.field_d.field_e >= 0) {
            var5.drawWaypoint((byte) -46);
          }
        }
        return false;
    }

    final void initializeMission(int param0) {
        int var3 = 0;
        int var4 = HostileSpawn.field_I ? 1 : 0;
        int[] var7 = AccountSessionSnapshot.field_a.field_v;
        int[] var6 = var7;
        int[] var5 = var6;
        int[] var2 = var5;
        this.field_i = new GridPoint(var7[4], var7[5]);
        this.field_m = new GridPoint(var7[8], var7[9]);
        this.field_h[0] = new GridPoint(var7[10], var7[11]);
        this.field_h[1] = new GridPoint(var7[12], var7[13]);
        for (var3 = param0; var3 < this.field_f.length; var3++) {
          this.field_f[var3] = new ObjectiveWaypointIndicator(this.field_h[var3]);
        }
        this.field_d = new MissionTextPrompt(ObjectiveWaypointIndicator.field_h, 0, 0, 140);
        this.field_d.field_l = (this.field_i.field_e + 4) * 24;
        this.field_d.field_d = (this.field_i.field_g - 1) * 24;
        this.field_k = new MissionTextPrompt(AudioPresetFader.field_f, this.field_m.field_e * 24, (this.field_m.field_g + 2) * 24);
        CrossfadingMidiPcmStream.selectObjectiveWaypoint(14, param0 ^ 1);
        LabeledWidgetContainer.field_E.setCoordinates(-1, param0 + 8360, -1);
    }

    final void onMissionEnded(int param0) {
        int var2;
        int var3;
        int var4;
        var4 = HostileSpawn.field_I ? 1 : 0;
        var2 = 0;
        var3 = param0;
        scanLoop1: while (true) {
          if (ProxySocketFactory.field_j > var3) {
            if (TextHotspotBounds.field_m[var3] != null &&
              TextHotspotBounds.field_m[var3].field_I > 0 && (TextHotspotBounds.field_m[var3].field_i == 4 ||
              24 == TextHotspotBounds.field_m[var3].field_i)) {
              var2 = 1;
              break scanLoop1;
            }
            var3++;
            continue;
          }
          break;
        }
        if (var2 == 0) {
          LinkTextWidgetRenderer.unlockAchievement(227, (byte) 113, 28);
        }
        return;
    }

    final void updateMission(int param0) {
        int var2 = 0;
        GridPoint var3 = TextHotspotBounds.field_m[0].field_j;
        int var2Lifetime1;
        if (param0 == ~this.field_d.field_a) {
          var2 = SocketArchiveNetworkClient.manhattanDistance(var3, (byte) -126, this.field_i);
          if (var2 < 2) {
            this.field_d.field_a = 1;
          }
        }
        if (this.field_k.field_a == 0) {
          var2Lifetime1 = SocketArchiveNetworkClient.manhattanDistance(var3, (byte) -101, this.field_m);
          if (var2Lifetime1 < 2) {
            this.field_h[1].field_e = -1;
            this.field_k.field_a = 1;
          }
        }
        if (this.field_h[0].field_g - 4 <= var3.field_g &&
          this.field_h[0].field_g + 5 >= var3.field_g &&
          var3.field_e > -2 + this.field_h[0].field_e &&
          var3.field_e < 6 + this.field_h[0].field_e) {
          AccountNameAndAchievementSupport.awardMissionAchievement(false, 2);
        }
    }

    final void drawMissionPrompts(byte param0) {
        int var3 = 0;
        int var4 = HostileSpawn.field_I ? 1 : 0;
        GridPoint var2 = TextHotspotBounds.field_m[0].field_j;
        if (this.field_d.field_a == 1) {
          if (4 + this.field_i.field_e <= var2.field_e) {
            this.field_d.field_a = 2;
          } else {
            this.field_d.drawActivePromptOrMarkOffscreen(-111);
          }
        }
        if (1 != this.field_k.field_a) {
          var3 = -18 / ((-48 - param0) / 38);
        } else {
          if (this.field_k.field_d > var2.field_g * 24) {
            this.field_k.drawActivePromptOrMarkOffscreen(-116);
          } else {
            this.field_k.field_a = 2;
          }
          var3 = -18 / ((-48 - param0) / 38);
        }
    }

    final String getMissionBriefingText(boolean param0) {
        if (param0) {
          field_e = false;
        }
        return MembershipExpansionPanel.field_m;
    }

    public TormentMissionScript() {
        this.field_h = new GridPoint[2];
        this.field_f = new ObjectiveWaypointIndicator[2];
    }

    static {
        field_l = "Find and destroy the spawn queen.";
        field_j = "Score: <%0>";
        field_e = true;
    }
}
