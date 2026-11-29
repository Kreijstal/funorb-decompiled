/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class BattleMessage {
    static String field_e;
    int field_a;
    String field_b;
    BattleMessage field_f;
    static String[] field_c;
    boolean field_h;
    static GameKeyHandler field_g;
    int field_d;
    static Sprite field_i;

    final static void appendRankingRow(int param0, int param1, int param2, int param3, int param4, int param5) {
        LoginPrefillAndInputSupport.field_a[RasterSnapshotPool.field_b] = param0;
        InstructionPanelArtwork.field_b[RasterSnapshotPool.field_b] = RasterSnapshotPool.field_b;
        ClientSharedState.field_c[RasterSnapshotPool.field_b] = param4;
        if (!(param4 >= StripedProgressWidget.field_L)) {
          WidgetStyleLayer.field_a = param4;
        }
        if (!(param4 <= AchievementProgressRequest.field_j)) {
          ClientException.field_d = param4;
        }
        EmailValidationError.field_a[RasterSnapshotPool.field_b] = param3;
        EmailValidationError.field_c[RasterSnapshotPool.field_b] = param5;
        ValidationStatusIcon.field_L[RasterSnapshotPool.field_b] = param2;
        int var6 = param5 + param3 + param2;
        int var7 = param1 == ~var6 ? 0 : 1000 * param3 / var6;
        ContentTransitionDialog.field_bb[RasterSnapshotPool.field_b] = var7;
        if (var7 < WidgetStyleLayer.field_a) {
          WidgetStyleLayer.field_a = var7;
          RasterSnapshotPool.field_b = RasterSnapshotPool.field_b + 1;
          if (var7 > ClientException.field_d) {
            ClientException.field_d = var7;
            return;
          }
          return;
        }
        RasterSnapshotPool.field_b = RasterSnapshotPool.field_b + 1;
        if (var7 <= ClientException.field_d) {
          return;
        }
        ClientException.field_d = var7;
    }

    final static void compactFaceDepthBuckets(boolean param0) {
        int var2 = 0;
        int var1_int = 0;
        RuntimeException var1 = null;
        int var3 = 0;
        int var4 = 0;
        RuntimeException decompiledCaughtException = null;
        var4 = Terraphoenix.field_V;
        try {
          var1_int = GrowableIntArray.field_e[0];
          for (var2 = 1; GrowableIntArray.field_e.length > var2; var2++) {
            var3 = GrowableIntArray.field_e[var2];
            ArrayBlockSupport.copyIntRange(IncomingPacketState.field_c, var2 << 4, IncomingPacketState.field_c, var1_int, var3);
            var1_int = var1_int + var3;
          }
          if (param0) {
            return;
          }
          BattleMessage.appendRankingRow(-28, 48, 126, -100, 80, 111);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw WeightedObjectCache.wrapException((Throwable) ((Object) var1), "th.A(" + param0 + ')');
        }
    }

    public static void clearStaticReferences(int param0) {
        field_c = null;
        field_g = null;
        field_e = null;
        if (param0 <= 74) {
          field_g = (GameKeyHandler) null;
          field_i = null;
          return;
        }
        field_i = null;
    }

    BattleMessage(int param0, String param1, BattleMessage param2) {
        try {
          this.field_b = param1;
          this.field_a = param0;
          this.field_f = param2;
          this.field_d = 0;
          this.field_h = false;
          if (this.field_a == -1) {
            this.field_d = 250;
          }
        } catch (RuntimeException runtimeException) {
          throw WeightedObjectCache.wrapException((Throwable) ((Object) runtimeException), "th.<init>(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_e = "ASM-C";
        field_c = new String[]{"Connecting to update server", "Verbinde mit Aktualisierungsserver", "Connexion au serveur de mise à jour", "Conectando ao servidor de atualização", "Met updateserver verbinden", "Connecting to update server (untranslated)"};
        field_g = new GameKeyHandler();
    }
}
