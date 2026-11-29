/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class LevelEntity {
    int field_c;
    ShadowCasterShape field_d;
    SceneMeshBatch field_h;
    int[] field_f;
    static LoginCredentials field_i;
    static IntrusiveDeque field_b;
    double[] field_g;
    Level field_a;
    static String field_e;

    LevelEntity() {
        this(0.0, 0.0, 0.0);
    }

    final static void closeValidationAndSetDialogMode(byte param0) {
        if (param0 != 90) {
          field_b = (IntrusiveDeque) null;
          ValidatedTextField.showLoadingProgressDialog((byte) -34);
          TextureSampleOperation.setPendingAccountAction(128, 4);
          return;
        }
        ValidatedTextField.showLoadingProgressDialog((byte) -34);
        TextureSampleOperation.setPendingAccountAction(128, 4);
    }

    public static void clearDeclaredStaticReferences(byte param0) {
        field_b = null;
        int var1 = 125 % ((param0 - 14) / 44);
        field_i = null;
        field_e = null;
    }

    abstract ShadowCasterShape createShadowCasterShape(byte param0);

    final void refreshShadowCasterShape(int param0) {
        ShadowCasterShape var2;
        var2 = this.createShadowCasterShape((byte) -57);
        if (this.field_d == null) {
          this.field_h.addTerrainShadowCaster(var2);
        } else {
          if (!this.field_d.matchesShape(var2)) {
            this.field_h.removeTerrainShadowCaster(this.field_d);
            this.field_h.addTerrainShadowCaster(var2);
          }
        }
        this.field_d = var2;
        if (param0 == 1) {
          return;
        }
        field_i = (LoginCredentials) null;
    }

    final static void drawBenefitsButtonFrame(int param0, int param1, int param2, boolean param3) {
        int var4;
        int var4Lifetime1;
        if (param2 == 0) {
          ThresholdTextureOperation.field_t.draw(param1, param0);
          if (!param3) {
            return;
          }
          var4 = RankingMetricSupport.field_c % ThresholdTextureOperation.field_t.field_s * 2;
          if (ThresholdTextureOperation.field_t.field_s <= var4) {
            var4 = -var4 + ThresholdTextureOperation.field_t.field_s + ThresholdTextureOperation.field_t.field_s;
          }
          if (var4 < 10) {
            var4 = 10;
          } else {
            if (ThresholdTextureOperation.field_t.field_s - 40 < var4) {
              var4 = ThresholdTextureOperation.field_t.field_s - 40;
            }
          }
          DebouncedFieldValidator.drawClippedAdditiveOutline(ThresholdTextureOperation.field_t, 0, 1, var4, param1, param0, 80, 0, 30);
          return;
        }
        LevelEntity.clearDeclaredStaticReferences((byte) -115);
        ThresholdTextureOperation.field_t.draw(param1, param0);
        if (!param3) {
          return;
        }
        var4Lifetime1 = RankingMetricSupport.field_c % ThresholdTextureOperation.field_t.field_s * 2;
        if (ThresholdTextureOperation.field_t.field_s <= var4Lifetime1) {
          var4Lifetime1 = -var4Lifetime1 + ThresholdTextureOperation.field_t.field_s + ThresholdTextureOperation.field_t.field_s;
        }
        if (var4Lifetime1 < 10) {
          var4Lifetime1 = 10;
        } else {
          if (ThresholdTextureOperation.field_t.field_s - 40 < var4Lifetime1) {
            var4Lifetime1 = ThresholdTextureOperation.field_t.field_s - 40;
          }
        }
        DebouncedFieldValidator.drawClippedAdditiveOutline(ThresholdTextureOperation.field_t, 0, 1, var4Lifetime1, param1, param0, 80, 0, 30);
    }

    LevelEntity(double param0, double param1, double param2) {
        this.field_g = new double[13];
        this.field_f = new int[]{0, 0, 0, 65536, 0, 0, 0, 65536, 0, 0, 0, 65536};
        this.field_g[2] = param2;
        this.field_g[6] = 1.0;
        this.field_g[1] = param1;
        this.field_g[0] = param0;
    }

    final void removeFromScene(int param0) {
        if (this.field_c < 0) {
          return;
        }
        if (param0 == 80) {
          this.field_h.disableMeshSlot(this.field_c);
          this.field_h.removeTerrainShadowCaster(this.field_d);
          return;
        }
        this.field_a = (Level) null;
        this.field_h.disableMeshSlot(this.field_c);
        this.field_h.removeTerrainShadowCaster(this.field_d);
    }

    final void updateMeshTransformFromPose(int param0) {
        IntrusiveDeque.field_c.field_e = this.field_g[9];
        IntrusiveDeque.field_c.field_b = this.field_g[8];
        IntrusiveDeque.field_c.field_d = this.field_g[7];
        this.field_f[param0] = (int)(0.5 + this.field_g[0]);
        IntrusiveDeque.field_c.field_a = this.field_g[6];
        this.field_f[2] = (int)(0.5 + this.field_g[2]);
        this.field_f[1] = (int)(this.field_g[1] + 0.5);
        IntrusiveDeque.field_c.normalize((byte) -127);
        this.field_g[7] = IntrusiveDeque.field_c.field_d;
        this.field_g[9] = IntrusiveDeque.field_c.field_e;
        this.field_g[8] = IntrusiveDeque.field_c.field_b;
        this.field_g[6] = IntrusiveDeque.field_c.field_a;
        IntrusiveDeque.field_c.writeFixedPointRotationMatrix(this.field_f, (byte) 118);
        this.field_h.setMeshSlotPosition(this.field_c, this.field_f[0], this.field_f[1], this.field_f[2]);
    }

    static {
        field_i = null;
        field_e = "Members' Benefits";
    }
}
