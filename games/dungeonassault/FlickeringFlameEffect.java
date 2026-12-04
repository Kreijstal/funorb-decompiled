/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class FlickeringFlameEffect {
    int field_g;
    private RgbSprite field_d;
    private int field_c;
    int field_a;
    int field_h;
    int field_b;
    int field_e;
    private int field_f;

    final void advanceWithoutFuel() {
        this.propagateAndDrawFlames();
    }

    final void igniteSpriteSilhouette(RgbSprite param0, int param1, int param2) {
        int var4;
        int var5;
        int var6;
        int var7;
        int var8;
        int var9;
        int var10;
        int var11;
        var4 = (int)(32.0 * (1.0 + ProceduralTextureGenerator.sampleOctaveNoise1D(RaidActionResult.field_a << 4)));
        if (var4 < 0) {
          var4 = 0;
        }
        if (var4 > 64) {
          var4 = 64;
        }
        param1 = param1 + param0.field_w;
        param2 = param2 + param0.field_A;
        var5 = param1 + param2 * this.field_c;
        var6 = 0;
        var7 = param0.field_v;
        var8 = param0.field_y;
        var9 = this.field_c - var8;
        var10 = 0;
        if (param2 < 0) {
          var7 = var7 + param2;
          var6 = var6 - param2 * var8;
          var5 = var5 - param2 * this.field_c;
          param2 = 0;
        }
        if (param2 + var7 > this.field_f) {
          var7 = var7 - (param2 + var7 - this.field_f);
        }
        if (param1 < 0) {
          var8 = var8 + param1;
          var6 = var6 - param1;
          var5 = var5 - param1;
          var10 = var10 - param1;
          var9 = var9 - param1;
          param1 = 0;
        }
        if (param1 + var8 > this.field_c) {
          var11 = param1 + var8 - this.field_c;
          var8 = var8 - var11;
          var10 = var10 + var11;
          var9 = var9 + var11;
        }
        if (var8 > 0 &&
          var7 > 0) {
          param2 = -var7;
          while (param2 < 0) {
            param1 = -var8;
            while (param1 < 0) {
              if (param0.field_B[var6] != 0) {
                this.field_d.field_B[var5] = this.field_e + DraggableWidgetContainer.nextDungeonRandomInt(0, var4 + 1) * this.field_h;
              }
              param1++;
              var5++;
              var6++;
            }
            param2++;
            var5 = var5 + var9;
            var6 = var6 + var10;
          }
          this.propagateAndDrawFlames();
          return;
        }
    }

    final void advanceRoomFlame() {
        int var2 = 0;
        int var1 = (int)(32.0 * (1.0 + ProceduralTextureGenerator.sampleOctaveNoise1D(RaidActionResult.field_a << 4)));
        if (var1 < 0) {
          var1 = 0;
        }
        if (var1 > 64) {
          var1 = 64;
        }
        for (var2 = 0; var2 < 2; var2++) {
          this.field_d.field_B[this.field_c * this.field_f - this.field_c - (this.field_c >> 1) - 1 + var2] = this.field_e + DraggableWidgetContainer.nextDungeonRandomInt(0, var1 + 1) * this.field_h;
          this.field_d.field_B[this.field_c * this.field_f - (this.field_c >> 1) - 1 + var2] = this.field_e + DraggableWidgetContainer.nextDungeonRandomInt(0, var1 + 1) * this.field_h;
        }
        this.propagateAndDrawFlames();
    }

    private final void propagateAndDrawFlames() {
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int[] var14 = this.field_d.field_B;
        int[] var13 = var14;
        int[] var1 = var13;
        int var3 = this.field_d.field_y;
        int var4 = this.field_d.field_v;
        int var2 = var3 + 1;
        int var5Lifetime1;
        int var6Lifetime1;
        int var7Lifetime1;
        for (var5 = 2 - var4; var5 < 0; var5++) {
          var6 = var1[var2 - 1];
          var7 = var14[var2];
          var8 = var1[var2 + 1];
          for (var9 = 2 - var3; var9 < 0; var9++) {
            var10 = var1[var2 - var3];
            var11 = (var10 & 65280) + (var6 & 65280) + (var7 & 65280) + (var8 & 65280) >> 2;
            var12 = (var10 & 16711935) + (var6 & 16711935) + (var7 & 16711935) + (var8 & 16711935) >> 2;
            var1[var2 - var3] = (var11 & 65280) + (var12 & 16711935);
            var2++;
            var6 = var7;
            var7 = var8;
            var8 = var1[var2 + 1];
          }
          var2 += 2;
        }
        for (var5Lifetime1 = var14.length - 1; var5Lifetime1 >= 0; var5Lifetime1--) {
          var6Lifetime1 = var14[var5Lifetime1];
          var7Lifetime1 = var6Lifetime1 & 65280;
          var6Lifetime1 = var6Lifetime1 & 16711935;
          var6Lifetime1 = var6Lifetime1 * this.field_a;
          var7Lifetime1 = var7Lifetime1 * this.field_a;
          var1[var5Lifetime1] = (var6Lifetime1 & -16711936 | var7Lifetime1 & 16711680) >>> 8;
        }
        this.field_d.drawAdditive(this.field_g - (this.field_c >> 1), this.field_b - this.field_f, 256);
        this.field_d.drawAdditive(this.field_g - (this.field_c >> 1), this.field_b - this.field_f, 256);
    }

    final void advanceTorchFlame() {
        int var2 = 0;
        int var1 = (int)(32.0 * (1.0 + ProceduralTextureGenerator.sampleOctaveNoise1D(RaidActionResult.field_a << 4)));
        if (var1 < 0) {
          var1 = 0;
        }
        if (var1 > 64) {
          var1 = 64;
        }
        for (var2 = 0; var2 < 3; var2++) {
          this.field_d.field_B[this.field_c * this.field_f - this.field_c - (this.field_c >> 1) - 1 + var2] = this.field_e + DraggableWidgetContainer.nextDungeonRandomInt(0, var1 + 1) * this.field_h;
        }
        this.propagateAndDrawFlames();
    }

    final void drawFlames() {
        this.field_d.drawAdditive(this.field_g - (this.field_c >> 1), this.field_b - this.field_f, 256);
        this.field_d.drawAdditive(this.field_g - (this.field_c >> 1), this.field_b - this.field_f, 256);
    }

    FlickeringFlameEffect(int param0, int param1, int param2, int param3, int param4, int param5, int param6) {
        this.field_g = param0;
        this.field_b = param1;
        this.field_c = param2;
        this.field_f = param3;
        this.field_d = new RgbSprite(this.field_c, this.field_f);
        this.field_e = param4;
        this.field_h = param5;
        this.field_a = param6;
    }
}
