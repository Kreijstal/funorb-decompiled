/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class StartupResourceLoadTracker {
    static int field_d;
    private int field_a;
    private int field_g;
    private StartupProgressAndMeshMaterials[] field_j;
    static byte[][] field_e;
    private int field_i;
    String field_b;
    static int field_c;
    static int[] field_h;
    float field_f;

    public static void clearStartupLoadTrackerStatics(int param0) {
        field_e = (byte[][]) null;
        field_h = null;
        if (param0 == 26) {
          return;
        }
        MusicTrack var2 = (MusicTrack) null;
        StartupResourceLoadTracker.clearTrackReferencesAndPlay((byte) -91, (MusicTrack) null, false);
    }

    final static void clearTrackReferencesAndPlay(byte param0, MusicTrack param1, boolean param2) {
        try {
          if (StatefulWidgetRenderer.field_w.field_p == param1) {
            StatefulWidgetRenderer.field_w.field_p = null;
          }
          if (StatefulWidgetRenderer.field_w.field_u == param1) {
            StatefulWidgetRenderer.field_w.field_u = null;
          }
          PasswordValidator.playTrackAtVolume(true, 256, param1);
          int var3_int = -47 % ((param0 + 45) / 56);
        } catch (RuntimeException runtimeException) {
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) runtimeException), "ja.F(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    final boolean pollStartupResourcesLoaded(byte param0) {
        int var3;
        StartupProgressAndMeshMaterials var4;
        var3 = HostileSpawn.field_I ? 1 : 0;
        if (param0 > -32) {
          this.field_i = -29;
        }
        while (this.field_a > this.field_i) {
          var4 = this.field_j[this.field_i];
          if (!var4.field_a.ensureIndexLoaded(-15879)) {
            this.updateStartupTaskProgress(0, 20467, var4);
            return false;
          }
          if (var4.field_f >= 0 &&
            !var4.field_a.tryLoadGroup(var4.field_f, (byte) 8)) {
            this.updateStartupTaskProgress(var4.field_a.getGroupLoadPercent(-8102, var4.field_f), 20467, var4);
            return false;
          }
          if (null != var4.field_c &&
            !var4.field_a.tryLoadGroupByName(-8088, var4.field_c)) {
            this.updateStartupTaskProgress(var4.field_a.getGroupLoadPercentByName(-113, var4.field_c), 20467, var4);
            return false;
          }
          if (var4.field_f < 0 &&
            null == var4.field_c &&
            var4.field_g != null &&
            !var4.field_a.tryLoadAllGroups(0)) {
            this.updateStartupTaskProgress(var4.field_a.getArchiveLoadPercent(0), 20467, var4);
            return false;
          }
          this.field_i = this.field_i + 1;
        }
        return true;
    }

    final static boolean meetsPasswordContentRules(String param0, String param1, int param2) {
        RuntimeException var3 = null;
        RuntimeException stackIn_30_0 = null;
        StringBuilder stackIn_30_1 = null;
        String stackIn_31_2 = null;
        StringBuilder stackIn_33_1 = null;
        String stackIn_34_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (MusicPatch.containsNonAsciiAlphanumeric(param0, param2 ^ -29205)) {
            return false;
          }
          if (AxisScrollbar.hasUniformCharacters(param2 ^ 17032, param0)) {
            return false;
          }
          if (AccountTextAndPasswordRules.hasInvalidPasswordLength(true, param0)) {
            return false;
          }
          if (param1.length() == 0) {
            return true;
          }
          if (ClientContextException.containsTextOrReverse(param0, true, param1)) {
            return false;
          }
          if (param2 != 0) {
            field_d = -123;
          }
          if (NineSliceFrame.containsTextOrReverseIgnoringUnderscores(param1, param2 ^ 29360, param0)) {
            return false;
          }
          if (!MissionBriefingScreen.containsNameOrReversedName(false, param1, param0)) {
            return true;
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_30_0 = var3;
          stackIn_30_1 = new StringBuilder().append("ja.B(");
          if (param0 == null) {
            stackIn_31_2 = "null";
          } else {
            stackIn_31_2 = "{...}";
          }
          stackIn_33_1 = ((StringBuilder) (Object) stackIn_30_1).append(stackIn_31_2).append(',');
          if (param1 == null) {
            stackIn_34_2 = "null";
          } else {
            stackIn_34_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_30_0), ((StringBuilder) (Object) stackIn_33_1).append(stackIn_34_2).append(',').append(param2).append(')').toString());
        }
    }

    private final void updateStartupTaskProgress(int param0, int param1, StartupProgressAndMeshMaterials param2) {
        float var4_float = 0.0f;
        try {
          if (param1 != 20467) {
            this.field_j = (StartupProgressAndMeshMaterials[]) null;
          }
          var4_float = (float)(this.field_i + 1) + (float)param0 / 100.0f;
          if (param0 == 0) {
            this.field_b = param2.field_e;
          } else {
            this.field_b = param2.field_g + " - " + param0 + "%";
          }
          this.field_f = (float)this.field_g * var4_float / (float)(1 + this.field_a);
        } catch (RuntimeException runtimeException) {
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) runtimeException), "ja.G(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    final static void advanceTimedEnemySpawn(WorldEntity param0, byte param1, GridPoint param2) {
        RuntimeException var3 = null;
        RuntimeException stackIn_13_0 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0.field_F > 1) {
            param0.field_F = param0.field_F - 1;
          }
          if (param0.field_F > 0 &&
            param0.field_F < 220 &&
            param0.field_I > 0) {
            param0.field_e = param0.field_e + 1;
            if (1000 < param0.field_e) {
              param0.field_I = param0.field_I - 1;
              param0.field_e = 0;
              TextHotspotBounds.field_m[ProxySocketFactory.field_j] = new WorldEntity(param2, 1, MissionSelectionAndResourceAccess.field_c);
              TextHotspotBounds.field_m[ProxySocketFactory.field_j].field_F = 1;
              ProxySocketFactory.field_j = ProxySocketFactory.field_j + 1;
            }
          }
          if (param1 == 113) {
            return;
          }
          field_c = -3;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_13_0 = var3;
          stackIn_13_1 = new StringBuilder().append("ja.E(");
          if (param0 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          stackIn_16_1 = ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(')').toString());
        }
    }

    final static int alignLengthToEightBytes(int param0, int param1) {
        int var2 = 0;
        if ((param0 & param1) != 0) {
          var2 = -(7 & param1) + 8;
        }
        int var3 = var2 + param1;
        return var3;
    }

    private StartupResourceLoadTracker() throws Throwable {
        throw new Error();
    }

    static {
        field_d = 0;
        field_h = new int[]{32, 26};
    }
}
