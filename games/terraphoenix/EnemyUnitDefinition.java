/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class EnemyUnitDefinition {
    int[] field_c;
    static int field_f;
    int[] field_a;
    int[] field_e;
    int[] field_b;
    String field_d;
    int[] field_g;

    final static void drawLoadingDialog(float param0, boolean param1, String param2, int param3) {
        if (ProgressSubmission.field_n == null) {
          ProgressSubmission.field_n = new ProgressDialog(AlphaWidgetContainer.field_I, PcmResampler.field_e);
          AlphaWidgetContainer.field_I.showDialog((UiWidget) (ProgressSubmission.field_n), (byte) -1);
        }
        ProgressSubmission.field_n.setProgress((byte) 60, param1, param2, param0);
        SoftwareRasterizer.clearRaster();
        if (param3 <= 53) {
          return;
        }
        try {
          DialogMessagePane.drawClientDialogLayers(-22417, true);
        } catch (RuntimeException runtimeException) {
          throw WeightedObjectCache.wrapException((Throwable) ((Object) runtimeException), "pg.A(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ')');
        }
    }

    EnemyUnitDefinition(int param0) {
        int var2;
        this.field_c = new int[3];
        this.field_e = new int[3];
        this.field_a = new int[3];
        this.field_b = new int[3];
        this.field_g = new int[3];
        var2 = param0;
        if (var2 == 0) {
          this.field_c[0] = 30;
          this.field_d = GameAssetState.field_h;
          this.field_g[0] = 0;
          this.field_a[0] = 40;
          this.field_c[1] = 35;
          this.field_g[1] = 5;
          this.field_a[1] = 45;
          this.field_c[2] = 40;
          this.field_g[2] = 5;
          this.field_a[2] = 50;
          this.field_e[0] = 30;
          this.field_e[1] = 45;
        } else {
          if (var2 == 1) {
            this.field_d = GameAssetState.field_j;
            this.field_c[0] = 30;
            this.field_g[0] = 4;
            this.field_c[1] = 35;
            this.field_a[0] = 45;
            this.field_g[1] = 6;
            this.field_c[2] = 45;
            this.field_a[1] = 48;
            this.field_g[2] = 8;
            this.field_a[2] = 64;
            this.field_e[0] = 35;
            this.field_e[1] = 50;
            this.field_e[2] = 64;
            return;
          }
          if (2 == var2) {
            this.field_c[0] = 70;
            this.field_d = MembershipMenuHelpers.field_c;
            this.field_g[0] = 30;
            this.field_c[1] = 80;
            this.field_a[0] = 45;
            this.field_g[1] = 40;
            this.field_a[1] = 48;
            this.field_c[2] = 90;
            this.field_g[2] = 50;
            this.field_a[2] = 64;
            this.field_e[1] = 50;
            this.field_e[0] = 35;
            this.field_e[2] = 64;
            return;
          }
          if (var2 == 3) {
            this.field_d = MusicPatchEnvelope.field_a;
            this.field_c[0] = 45;
            this.field_g[0] = 10;
            this.field_a[0] = 50;
            this.field_c[1] = 50;
            this.field_g[1] = 20;
            this.field_c[2] = 60;
            this.field_a[1] = 53;
            this.field_g[2] = 40;
            this.field_b[1] = 40;
            this.field_b[0] = 40;
            this.field_a[2] = 70;
            this.field_b[2] = 40;
            this.field_e[1] = 55;
            this.field_e[0] = 40;
            this.field_e[2] = 70;
            return;
          }
          if (var2 == 4) {
            this.field_c[0] = 80;
            this.field_d = IsaacCipher.field_g;
            this.field_g[0] = 35;
            this.field_c[1] = 90;
            this.field_a[0] = 60;
            this.field_g[1] = 45;
            this.field_a[1] = 65;
            this.field_c[2] = 100;
            this.field_g[2] = 65;
            this.field_a[2] = 80;
            this.field_b[1] = 40;
            this.field_b[0] = 40;
            this.field_e[1] = 65;
            this.field_e[0] = 45;
            this.field_b[2] = 40;
            this.field_e[2] = 85;
            return;
          }
          if (var2 == 5) {
            this.field_d = Archive.field_c;
            this.field_c[0] = 55;
            this.field_g[0] = 35;
            this.field_a[0] = 55;
            this.field_c[1] = 60;
            this.field_g[1] = 45;
            this.field_c[2] = 70;
            this.field_a[1] = 58;
            this.field_g[2] = 65;
            this.field_b[1] = 40;
            this.field_b[0] = 40;
            this.field_a[2] = 74;
            this.field_b[2] = 40;
            this.field_e[1] = 75;
            this.field_e[0] = 50;
            this.field_e[2] = 80;
            return;
          }
          if (var2 == 6) {
            this.field_d = MusicPatch.field_j;
            this.field_c[0] = 60;
            this.field_g[0] = 30;
            this.field_a[0] = 60;
            this.field_c[1] = 65;
            this.field_g[1] = 50;
            this.field_a[1] = 65;
            this.field_c[2] = 70;
            this.field_g[2] = 80;
            this.field_a[2] = 80;
            this.field_b[1] = 40;
            this.field_b[0] = 40;
            this.field_b[2] = 40;
            this.field_e[0] = 55;
            this.field_e[1] = 80;
            this.field_e[2] = 90;
            return;
          }
          if (var2 == 7) {
            this.field_c[2] = 20;
            this.field_d = DualLinkNode.field_n;
            this.field_g[2] = 0;
            this.field_c[1] = 20;
            this.field_a[2] = 40;
            this.field_g[1] = 0;
            this.field_a[1] = 40;
            this.field_c[0] = 20;
            this.field_g[0] = 0;
            this.field_a[0] = 40;
            this.field_e[2] = 40;
            this.field_e[1] = 40;
            this.field_e[0] = 40;
            return;
          }
          if (var2 == 8) {
            this.field_d = WeightedObjectCache.field_g;
            this.field_c[0] = 120;
            this.field_g[0] = 100;
            this.field_c[1] = 110;
            this.field_a[0] = 100;
            this.field_g[1] = 90;
            this.field_c[2] = 100;
            this.field_a[1] = 100;
            this.field_g[2] = 80;
            this.field_e[0] = 100;
            this.field_e[1] = 90;
            this.field_a[2] = 100;
            this.field_e[2] = 80;
            return;
          }
          if (var2 != 9) {
            return;
          }
          this.field_d = CachedArchiveSource.field_x;
          this.field_c[0] = 10;
          this.field_g[0] = 0;
          this.field_c[1] = 10;
          this.field_a[0] = 30;
          this.field_g[1] = 0;
          this.field_c[2] = 10;
          this.field_a[1] = 45;
          this.field_g[2] = 0;
          this.field_a[2] = 60;
          this.field_e[1] = 45;
          this.field_e[0] = 30;
        }
        this.field_e[2] = 60;
    }

    static {
    }
}
