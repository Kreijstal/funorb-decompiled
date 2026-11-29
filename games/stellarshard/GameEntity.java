/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class GameEntity {
    int field_j;
    static int field_e;
    int kind;
    int field_i;
    int mass;
    double y;
    private Sprite[] field_f;
    int heading;
    static boolean field_o;
    double velocityX;
    int field_c;
    private int field_b;
    double velocityY;
    int field_g;
    double x;

    final static int pollAccountCreation(String param0, boolean param1, boolean param2, String param3, int param4, String param5, int param6) {
        LoginIdentifier var7 = null;
        RuntimeException var7_ref = null;
        LoginIdentifier var8 = null;
        Throwable var9 = null;
        int stackIn_3_0 = 0;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var7 = new LoginIdentifier(param0);
          if (!param2) {
            var9 = (Throwable) null;
            GameEntity.reportClientError(-90, (String) null, (Throwable) null);
          }
          var8 = new LoginIdentifier(param3);
          stackIn_3_0 = SoundCache.pollAccountCreationOrNameCheck(param4, param1, var7, param5, param6, var8, false);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7_ref = decompiledCaughtException;
          stackIn_6_0 = var7_ref;
          stackIn_6_1 = new StringBuilder().append("qe.G(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          stackIn_9_1 = ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          stackIn_12_1 = ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param4).append(',');
          if (param5 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw SavedRasterState.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',').append(param6).append(')').toString());
        }
    }

    private final static void drawUpperDistortionScanline(int param0, int param1, int param2, int param3, int param4, int param5, int param6, int param7, int param8, int param9, int param10, int param11, int param12, int param13) {
        int incrementValue$1 = 0;
        int var14;
        int var15;
        int var16;
        int var17;
        int var18;
        int var19;
        int var20;
        int var21;
        int var22;
        int var23;
        int var24;
        int var25;
        int var26;
        int var15Lifetime1;
        int var16Lifetime1;
        int var17Lifetime1;
        int var18Lifetime1;
        int var19Lifetime1;
        int var20Lifetime1;
        int var21Lifetime1;
        int var22Lifetime1;
        int var23Lifetime1;
        int var24Lifetime1;
        int var25Lifetime1;
        int var26Lifetime1;
        int var24Lifetime2;
        int var24Lifetime1Lifetime1;
        var14 = (param0 << 4) - param13;
        var15 = param11;
        var16 = param1;
        var17 = param2;
        for (var18 = param8; var18 < param9; var18++) {
          if (var16 < param5) {
            var19 = (var18 << 4) - param12;
            var20 = (var16 << param4) / param6;
            var21 = StartupUiState.field_f[var20] * param10 >> 15;
            var22 = var18 + (var19 * var21 + 131072 >> 18);
            if (var22 > 639) {
              var22 = 639;
            }
            var23 = param0 + (var14 * var21 + 131072 >> 18);
            if (var23 < 0) {
              var23 = 0;
            }
            var24 = SoftwareRasterizer.field_a[var23 * 640 + var22];
            var25 = 64 + (StartupUiState.field_c[var20] * param10 >> 17);
            if (var25 < 0) {
              var25 = -var25;
            }
            var26 = (var24 & 16711935) * var25;
            var25 = (var24 & 65280) * var25;
            var24Lifetime2 = (var26 & 1069563840) + (var25 & 4177920);
            var26 = (var26 & -1073692672) + (var25 & 12582912);
            var26 = (var26 | var26 >>> 1) & 1077952512;
            incrementValue$1 = var15;
            var15++;
            SoftwareRasterizer.field_a[incrementValue$1] = (var24Lifetime2 | var26 - (var26 >>> 8)) >>> 6;
            var16 = var16 + var17;
            var17 = var17 + param3;
            continue;
          }
          break;
        }
        var15Lifetime1 = param11;
        var16Lifetime1 = param1;
        var17Lifetime1 = param2;
        for (var18Lifetime1 = param8 - 1; var18Lifetime1 >= param7; var18Lifetime1--) {
          var17Lifetime1 = var17Lifetime1 - param3;
          var16Lifetime1 = var16Lifetime1 - var17Lifetime1;
          if (var16Lifetime1 >= param5) {
            return;
          }
          var19Lifetime1 = (var18Lifetime1 << 4) - param12;
          var20Lifetime1 = (var16Lifetime1 << param4) / param6;
          var21Lifetime1 = StartupUiState.field_f[var20Lifetime1] * param10 >> 15;
          var22Lifetime1 = var18Lifetime1 + (var19Lifetime1 * var21Lifetime1 + 131072 >> 18);
          if (var22Lifetime1 < 0) {
            var22Lifetime1 = 0;
          }
          var23Lifetime1 = param0 + (var14 * var21Lifetime1 + 131072 >> 18);
          if (var23Lifetime1 < 0) {
            var23Lifetime1 = 0;
          }
          var24Lifetime1 = SoftwareRasterizer.field_a[var23Lifetime1 * 640 + var22Lifetime1];
          var25Lifetime1 = 64 + (StartupUiState.field_c[var20Lifetime1] * param10 >> 17);
          if (var25Lifetime1 < 0) {
            var25Lifetime1 = -var25Lifetime1;
          }
          var26Lifetime1 = (var24Lifetime1 & 16711935) * var25Lifetime1;
          var25Lifetime1 = (var24Lifetime1 & 65280) * var25Lifetime1;
          var24Lifetime1Lifetime1 = (var26Lifetime1 & 1069563840) + (var25Lifetime1 & 4177920);
          var26Lifetime1 = (var26Lifetime1 & -1073692672) + (var25Lifetime1 & 12582912);
          var26Lifetime1 = (var26Lifetime1 | var26Lifetime1 >>> 1) & 1077952512;
          var15Lifetime1--;
          SoftwareRasterizer.field_a[var15Lifetime1] = (var24Lifetime1Lifetime1 | var26Lifetime1 - (var26Lifetime1 >>> 8)) >>> 6;
        }
    }

    final GameEntity tickEntity(int param0) {
        Object stackIn_195_0 = null;
        GameEntity stackIn_195_1 = null;
        double var2_double;
        int var2;
        int var3_int;
        ProjectileAndImpactEffect var3;
        double var4;
        int var4_int;
        int var6;
        double var6_double;
        double var7;
        double var8;
        ProjectileAndImpactEffect var9;
        int var10;
        GameEntity var11;
        ProjectileAndImpactEffect var12;
        ProjectileAndImpactEffect var13;
        ProjectileAndImpactEffect var14;
        ProjectileAndImpactEffect var15;
        ProjectileAndImpactEffect var16;
        double var2_doubleLifetime1;
        double var2_doubleLifetime2;
        double var2_doubleLifetime3;
        double var2_doubleLifetime4;
        double var2_doubleLifetime5;
        int var2Lifetime1;
        double var4Lifetime1;
        double var4Lifetime2;
        double var4Lifetime3;
        double var4Lifetime4;
        double var4Lifetime5;
        double var4Lifetime6;
        int var6Lifetime1;
        int var6Lifetime2;
        int var6Lifetime3;
        int var6Lifetime4;
        int var6Lifetime5;
        double var6_doubleLifetime1;
        double var2_doubleLifetime6;
        int var2Lifetime2;
        int var3_intLifetime1;
        double var4Lifetime7;
        int var6Lifetime6;
        double var6_doubleLifetime2;
        double var8Lifetime1;
        double var2_doubleLifetime4Lifetime1;
        double var2_doubleLifetime5Lifetime1;
        double var4Lifetime3Lifetime1;
        double var4Lifetime3Lifetime2;
        double var4Lifetime4Lifetime1;
        double var4Lifetime5Lifetime1;
        int var6Lifetime5Lifetime1;
        double var2_doubleLifetime6Lifetime1;
        double var4Lifetime7Lifetime1;
        var10 = stellarshard.field_B;
        this.integrateMovementAndWrap((byte) 124);
        if (this.kind == 11) {
          this.velocityY = this.velocityY * 0.99;
          this.velocityX = this.velocityX * 0.99;
        }
        if (this.kind == -1) {
          AlternateBase37LoginCredentials.field_k = AlternateBase37LoginCredentials.field_k + 16;
          if (this.field_j > 0) {
            this.field_j = this.field_j - 1;
          }
          if (AlternateBase37LoginCredentials.field_k > 256) {
            AlternateBase37LoginCredentials.field_k = 0;
          }
          if (DiskArchiveRequest.field_I > 0) {
            DiskArchiveRequest.field_I = DiskArchiveRequest.field_I - 1;
          }
          if (0 > this.field_j) {
            this.field_j = this.field_j + 1;
          }
          if (this.field_j > 0) {
            this.field_j = this.field_j - 1;
          }
          if (this.field_j < 0) {
            this.field_j = this.field_j + 1;
          }
          if (this.field_j > 0) {
            this.field_j = this.field_j - 1;
          }
          if (0 > this.field_j) {
            this.field_j = this.field_j + 1;
          }
          if (StripedProgressWidget.field_H != 0) {
          }
          if (3 != StripedProgressWidget.field_H) {
          }
          if (0 < this.field_i) {
            this.field_i = this.field_i - 1;
          }
          if (StripedProgressWidget.field_H == 1) {
          }
        }
        if (12 == this.kind &&
          DisplayMode.entities[0] != null) {
          this.field_i = this.field_i + 1;
          this.field_j = 0;
          if (this.field_i > 50) {
            var2_double = DisplayMode.entities[0].x - this.x;
            var4 = DisplayMode.entities[0].y - this.y;
            var6 = (int)(Math.atan2(var4, -var2_double) * 128.0 / 3.141592653589793);
            var6 = var6 - this.heading;
            if (var6 < -128) {
              var6 += 256;
            }
            if (var6 > 128) {
              var6 -= 256;
            }
            this.heading = this.heading + var6 / 10;
          } else {
            if (this.heading > 128) {
              this.heading = this.heading - 256;
            }
            this.heading = this.heading * 9 / 10;
            if (this.heading < 0) {
              this.heading = this.heading + 256;
            }
          }
          if (this.field_i > 100 &&
            null != DisplayMode.entities[0]) {
            var2_doubleLifetime6 = this.x - DisplayMode.entities[0].x;
            var4Lifetime7 = -DisplayMode.entities[0].y + this.y;
            var6Lifetime6 = 128;
            if (var2_doubleLifetime6 != 0.0 ||
              var4Lifetime7 != 0.0) {
              var6Lifetime6 = (int)(2560.0 / Math.sqrt(var2_doubleLifetime6 * var2_doubleLifetime6 + var4Lifetime7 * var4Lifetime7));
            }
            if (var6Lifetime6 > 128) {
              var6Lifetime6 = 128;
            }
            if (MouseWheelInput.field_e) {
              TextLinkRenderer.field_c.playSample(DualLinkHashTable.field_e[8], 100, var6Lifetime6 * SessionInputState.field_h / 78);
            }
            this.field_i = 0;
            var4Lifetime7Lifetime1 = DisplayMode.entities[0].y - this.y;
            var2_doubleLifetime6Lifetime1 = DisplayMode.entities[0].x - this.x;
            var7 = Math.sqrt(var4Lifetime7Lifetime1 * var4Lifetime7Lifetime1 + var2_doubleLifetime6Lifetime1 * var2_doubleLifetime6Lifetime1);
            var9 = new ProjectileAndImpactEffect(3, this);
            var9.field_a = var4Lifetime7Lifetime1 * 4.0 / var7;
            var9.field_j = var2_doubleLifetime6Lifetime1 * 4.0 / var7;
            var9.field_c = this.x + 8.0 * var9.field_j;
            var9.field_k = this.y + var9.field_a * 8.0;
            QuickChatPhraseLoader.field_b[RankingRequestState.findFreeParticleSlot(-79)] = var9;
          }
        }
        if (this.kind == 7 &&
          DisplayMode.entities[0] != null) {
          this.field_j = 5;
          this.field_i = this.field_i + 1;
          if (this.field_i > 100) {
            this.field_i = this.field_i - 100;
          }
          if (0 == this.field_i % 10) {
            var2_doubleLifetime1 = -DisplayMode.entities[0].x + this.x;
            var4Lifetime1 = -DisplayMode.entities[0].y + this.y;
            var6Lifetime1 = 128;
            if (var2_doubleLifetime1 != 0.0 ||
              var4Lifetime1 != 0.0) {
              var6Lifetime1 = (int)(2560.0 / Math.sqrt(var2_doubleLifetime1 * var2_doubleLifetime1 + var4Lifetime1 * var4Lifetime1));
            }
            if (var6Lifetime1 > 128) {
              var6Lifetime1 = 128;
            }
            if (MouseWheelInput.field_e) {
              TextLinkRenderer.field_c.playSample(DualLinkHashTable.field_e[5], 100, var6Lifetime1 * SessionInputState.field_h / 78);
            }
          }
        }
        if (this.kind == 6 &&
          DisplayMode.entities[0] != null) {
          this.field_j = 5;
          this.field_i = this.field_i + 1;
          if (100 < this.field_i) {
            this.field_i = this.field_i - 100;
          }
          if (this.field_i % 10 == 0) {
            var2_doubleLifetime2 = this.x - DisplayMode.entities[0].x;
            var4Lifetime2 = -DisplayMode.entities[0].y + this.y;
            var6Lifetime2 = 128;
            if (0.0 != var2_doubleLifetime2 ||
              0.0 != var4Lifetime2) {
              var6Lifetime2 = (int)(2560.0 / Math.sqrt(var4Lifetime2 * var4Lifetime2 + var2_doubleLifetime2 * var2_doubleLifetime2));
            }
            if (var6Lifetime2 > 128) {
              var6Lifetime2 = 128;
            }
            if (MouseWheelInput.field_e) {
              TextLinkRenderer.field_c.playSample(DualLinkHashTable.field_e[6], 100, var6Lifetime2 * SessionInputState.field_h / 78);
            }
          }
        }
        if (this.kind == 14 &&
          null != DisplayMode.entities[0]) {
          this.velocityY = this.velocityY * 0.99;
          this.velocityX = this.velocityX * 0.99;
          this.field_j = this.field_i / 50;
          for (var2 = 0; var2 < 1000; var2++) {
            if (null != DisplayMode.entities[var2] &&
              DisplayMode.entities[var2].kind != 14) {
              var11 = DisplayMode.entities[var2];
              var4Lifetime3 = this.x - var11.x;
              if (480.0 < var4Lifetime3) {
                var4Lifetime3 = var4Lifetime3 - 960.0;
              }
              var6_double = this.y - var11.y;
              if (-480.0 > var4Lifetime3) {
                var4Lifetime3 = var4Lifetime3 + 960.0;
              }
              if (var6_double > 480.0) {
                var6_double = var6_double - 960.0;
              }
              if (var6_double < -480.0) {
                var6_double = var6_double + 960.0;
              }
              if (var4Lifetime3 != 0.0 ||
                var6_double != 0.0) {
                var8 = Math.sqrt(var6_double * var6_double + var4Lifetime3 * var4Lifetime3);
                var11.velocityY = var11.velocityY + 1.28 * ((double)this.field_i * var6_double) / (var8 * var8) / 1000.0;
                var11.velocityX = var11.velocityX + 1.28 * (var4Lifetime3 * (double)this.field_i) / (var8 * var8) / 1000.0;
              }
            }
          }
          for (var2Lifetime2 = 0; var2Lifetime2 < 3000; var2Lifetime2++) {
            if (null != QuickChatPhraseLoader.field_b[var2Lifetime2]) {
              var12 = QuickChatPhraseLoader.field_b[var2Lifetime2];
              var4Lifetime3Lifetime1 = -var12.field_c + this.x;
              if (480.0 < var4Lifetime3Lifetime1) {
                var4Lifetime3Lifetime1 = var4Lifetime3Lifetime1 - 960.0;
              }
              var6_doubleLifetime2 = -var12.field_k + this.y;
              if (-480.0 > var4Lifetime3Lifetime1) {
                var4Lifetime3Lifetime1 = var4Lifetime3Lifetime1 + 960.0;
              }
              if (var6_doubleLifetime2 > 480.0) {
                var6_doubleLifetime2 = var6_doubleLifetime2 - 960.0;
              }
              if (-480.0 > var6_doubleLifetime2) {
                var6_doubleLifetime2 = var6_doubleLifetime2 + 960.0;
              }
              if (var4Lifetime3Lifetime1 != 0.0 ||
                var6_doubleLifetime2 != 0.0) {
                var8Lifetime1 = Math.sqrt(var6_doubleLifetime2 * var6_doubleLifetime2 + var4Lifetime3Lifetime1 * var4Lifetime3Lifetime1);
                var12.field_j = var12.field_j + (double)this.field_i * var4Lifetime3Lifetime1 * 1.28 / (var8Lifetime1 * var8Lifetime1) / 1000.0;
                var12.field_a = var12.field_a + var6_doubleLifetime2 * (double)this.field_i * 1.28 / (var8Lifetime1 * var8Lifetime1) / 1000.0;
              }
            }
          }
          this.field_i = this.field_i + 1;
          if (200.0 * Math.random() * 60.0 < (double)this.field_i) {
            var13 = new ProjectileAndImpactEffect(1, this);
            var13.field_q = 16711680;
            var13.field_c = this.x + 64.0 * Math.random() - 32.0;
            var13.field_k = this.y + Math.random() * 64.0 - 32.0;
            var13.field_a = (-var13.field_c + this.x) / 100.0;
            var13.field_j = (this.y - var13.field_k) / 100.0;
            var3_int = RankingRequestState.findFreeParticleSlot(-88);
            if (-1 != var3_int) {
              QuickChatPhraseLoader.field_b[var3_int] = var13;
            }
          }
          if (this.field_i < 3000 &&
            50 > this.field_g) {
            this.field_i = this.field_i + (250 - this.field_g * 5);
            this.field_g = 50;
          }
          if (this.field_i > 12000) {
            if (MouseWheelInput.field_e) {
              TextLinkRenderer.field_c.playSample(DualLinkHashTable.field_e[28], 100, 2 * SessionInputState.field_h);
            }
            for (var3_intLifetime1 = 0; var3_intLifetime1 < 256; var3_intLifetime1++) {
              var14 = new ProjectileAndImpactEffect(3, this);
              var14.field_j = var14.field_j - Math.sin(2.0 * (3.141592653589793 * (double)var3_intLifetime1) / 256.0) * 4.0;
              var14.field_a = var14.field_a - Math.cos(2.0 * (3.141592653589793 * (double)var3_intLifetime1) / 256.0) * 4.0;
              var14.field_c = 2.0 * var14.field_j + this.x;
              var14.field_k = 2.0 * var14.field_a + this.y;
              var4_int = RankingRequestState.findFreeParticleSlot(-101);
              if (var4_int != -1) {
                QuickChatPhraseLoader.field_b[var4_int] = var14;
              }
            }
            return null;
          }
          if (this.field_i % 10 != 0) {
            if ((this.field_i % 5 == 0) &&
              (!(7500 >= this.field_i))) {
              var2_doubleLifetime3 = -DisplayMode.entities[0].x + this.x;
              var4Lifetime3Lifetime2 = this.y - DisplayMode.entities[0].y;
              var6Lifetime3 = 128;
              if (var2_doubleLifetime3 != 0.0 ||
                var4Lifetime3Lifetime2 != 0.0) {
                var6Lifetime3 = (int)(2560.0 / Math.sqrt(var2_doubleLifetime3 * var2_doubleLifetime3 + var4Lifetime3Lifetime2 * var4Lifetime3Lifetime2));
              }
              if (var6Lifetime3 > 128) {
                var6Lifetime3 = 128;
              }
              if (MouseWheelInput.field_e) {
                TextLinkRenderer.field_c.playSample(DualLinkHashTable.field_e[26], 100, SessionInputState.field_h * var6Lifetime3 / 78);
              }
            }
          } else {
            var2_doubleLifetime3 = -DisplayMode.entities[0].x + this.x;
            var4Lifetime3Lifetime2 = this.y - DisplayMode.entities[0].y;
            var6Lifetime3 = 128;
            if (var2_doubleLifetime3 != 0.0 ||
              var4Lifetime3Lifetime2 != 0.0) {
              var6Lifetime3 = (int)(2560.0 / Math.sqrt(var2_doubleLifetime3 * var2_doubleLifetime3 + var4Lifetime3Lifetime2 * var4Lifetime3Lifetime2));
            }
            if (var6Lifetime3 > 128) {
              var6Lifetime3 = 128;
            }
            if (MouseWheelInput.field_e) {
              TextLinkRenderer.field_c.playSample(DualLinkHashTable.field_e[26], 100, SessionInputState.field_h * var6Lifetime3 / 78);
            }
          }
        }
        if (this.kind == 13 &&
          DisplayMode.entities[0] != null) {
          this.field_i = this.field_i + 1;
          this.field_j = 16;
          if (0 == this.field_i % 10) {
            var2_doubleLifetime4 = -DisplayMode.entities[0].x + this.x;
            var4Lifetime4 = this.y - DisplayMode.entities[0].y;
            var6Lifetime4 = 128;
            if (0.0 != var2_doubleLifetime4 ||
              0.0 != var4Lifetime4) {
              var6Lifetime4 = (int)(2560.0 / Math.sqrt(var4Lifetime4 * var4Lifetime4 + var2_doubleLifetime4 * var2_doubleLifetime4));
            }
            if (128 < var6Lifetime4) {
              var6Lifetime4 = 128;
            }
            if (MouseWheelInput.field_e) {
              TextLinkRenderer.field_c.playSample(DualLinkHashTable.field_e[23], 100, SessionInputState.field_h * var6Lifetime4 / 78);
            }
          }
          if (this.field_i > 100) {
            var2_doubleLifetime4Lifetime1 = -this.x + DisplayMode.entities[0].x;
            var4Lifetime4Lifetime1 = DisplayMode.entities[0].y - this.y;
            var6_doubleLifetime1 = Math.sqrt(var4Lifetime4Lifetime1 * var4Lifetime4Lifetime1 + var2_doubleLifetime4Lifetime1 * var2_doubleLifetime4Lifetime1);
            this.velocityY = this.velocityY + var4Lifetime4Lifetime1 * 0.1 / var6_doubleLifetime1;
            if (this.field_i > 150) {
              this.field_i = 0;
            }
            this.velocityX = this.velocityX + var2_doubleLifetime4Lifetime1 * 0.1 / var6_doubleLifetime1;
          }
        }
        if (15 == this.kind) {
          this.field_i = this.field_i + 1;
          if (this.field_i > 100) {
            this.field_j = this.field_j + 1;
            if (this.field_i % 10 == 0) {
              stackIn_195_0 = null;
              stackIn_195_1 = DisplayMode.entities[0];
              if (stackIn_195_0 != stackIn_195_1) {
                var2_doubleLifetime5 = this.x - DisplayMode.entities[0].x;
                var4Lifetime5 = this.y - DisplayMode.entities[0].y;
                var6Lifetime5 = 128;
                if (0.0 != var2_doubleLifetime5 ||
                  var4Lifetime5 != 0.0) {
                  var6Lifetime5 = (int)(2560.0 / Math.sqrt(var2_doubleLifetime5 * var2_doubleLifetime5 + var4Lifetime5 * var4Lifetime5));
                }
                if (var6Lifetime5 > 128) {
                  var6Lifetime5 = 128;
                }
                if (MouseWheelInput.field_e) {
                  TextLinkRenderer.field_c.playSample(DualLinkHashTable.field_e[8], 100, SessionInputState.field_h * var6Lifetime5 / 78);
                }
                var15 = new ProjectileAndImpactEffect(3, this);
                var15.field_j = 4.0 * Math.cos(2.0 * (3.141592653589793 * (double)this.heading) / 256.0);
                var15.field_a = 4.0 * -Math.sin((double)this.heading * 3.141592653589793 * 2.0 / 256.0);
                var15.field_k = this.y + var15.field_a * 4.0 - 4.0 * var15.field_j;
                var15.field_c = var15.field_a * 4.0 + (var15.field_j * 4.0 + this.x);
                var15.field_j = var15.field_j + this.velocityX;
                var15.field_a = var15.field_a + this.velocityY;
                QuickChatPhraseLoader.field_b[RankingRequestState.findFreeParticleSlot(-88)] = var15;
              }
            }
            if (this.field_i % 10 == 5 &&
              DisplayMode.entities[0] != null) {
              var2_doubleLifetime5Lifetime1 = this.x - DisplayMode.entities[0].x;
              var4Lifetime5Lifetime1 = -DisplayMode.entities[0].y + this.y;
              var6Lifetime5Lifetime1 = 128;
              if (var2_doubleLifetime5Lifetime1 != 0.0 ||
                var4Lifetime5Lifetime1 != 0.0) {
                var6Lifetime5Lifetime1 = (int)(2560.0 / Math.sqrt(var2_doubleLifetime5Lifetime1 * var2_doubleLifetime5Lifetime1 + var4Lifetime5Lifetime1 * var4Lifetime5Lifetime1));
              }
              if (var6Lifetime5Lifetime1 > 128) {
                var6Lifetime5Lifetime1 = 128;
              }
              if (MouseWheelInput.field_e) {
                TextLinkRenderer.field_c.playSample(DualLinkHashTable.field_e[8], 100, var6Lifetime5Lifetime1 * SessionInputState.field_h / 78);
              }
              var16 = new ProjectileAndImpactEffect(3, this);
              var16.field_j = 4.0 * Math.cos((double)(this.heading + 128) * 3.141592653589793 * 2.0 / 256.0);
              var16.field_a = 4.0 * -Math.sin(3.141592653589793 * (double)(this.heading + 128) * 2.0 / 256.0);
              var16.field_k = -(var16.field_j * 4.0) + (var16.field_a * 4.0 + this.y);
              var16.field_c = var16.field_a * 4.0 + (4.0 * var16.field_j + this.x);
              var16.field_a = var16.field_a + this.velocityY;
              var16.field_j = var16.field_j + this.velocityX;
              QuickChatPhraseLoader.field_b[RankingRequestState.findFreeParticleSlot(-56)] = var16;
            }
            if (200 < this.field_i) {
              this.field_i = 0;
            }
          } else {
            if (0 < this.field_j) {
              this.field_j = this.field_j - 1;
            }
            if (this.field_j < 0) {
              this.field_j = this.field_j + 1;
            }
          }
        }
        if (param0 >= -81) {
          this.field_g = 109;
        }
        if (-1 == this.kind &&
          StripedProgressWidget.field_H == 3) {
          this.field_g = 1;
        }
        if (this.kind == -1 &&
          StripedProgressWidget.field_H == 4) {
          this.field_g = 1;
        }
        boolean decompiledFrameRemainder0 = true;
        if (this.field_g <= 0) {
          if ((this.kind == -1) &&
            (decompiledFrameRemainder0 = (StripedProgressWidget.field_H != 1)) &&
            (decompiledFrameRemainder0 = (StripedProgressWidget.field_H != 2)) &&
            (decompiledFrameRemainder0 = (StripedProgressWidget.field_H != 3))) {
            decompiledFrameRemainder0 = (StripedProgressWidget.field_H != 4);
          }
          if (decompiledFrameRemainder0) {
            if (this.kind != -1) {
              this.handleEntityDestruction(8);
              return null;
            }
            this.velocityY = this.velocityY - Math.cos(3.141592653589793 * (double)this.heading * 2.0 / 256.0) * 0.1;
            this.velocityX = this.velocityX - Math.sin(2.0 * ((double)this.heading * 3.141592653589793) / 256.0) * 0.1;
            if (MouseWheelInput.field_e &&
              ProxySocketConnectorFactory.field_a <= 0) {
              TextLinkRenderer.field_c.playSample(DualLinkHashTable.field_e[35], 100, SessionInputState.field_h);
              ProxySocketConnectorFactory.field_a = 7;
            }
            for (var2Lifetime1 = 0; var2Lifetime1 > this.field_g; var2Lifetime1 -= 10) {
              var3 = new ProjectileAndImpactEffect(1, this);
              var3.field_a = 0.0;
              var3.field_q = 16711680;
              var3.field_j = 0.0;
              var4Lifetime6 = 6.28 * Math.random();
              var3.field_c = this.x + (double)(int)(16.0 * Math.random() * Math.sin(var4Lifetime6));
              var3.field_k = this.y + (double)(int)(16.0 * Math.random() * Math.cos(var4Lifetime6));
              QuickChatPhraseLoader.field_b[RankingRequestState.findFreeParticleSlot(-90)] = var3;
            }
            this.field_g = this.field_g - 1;
            if (this.field_g < -200 &&
              IndexedSpriteState.field_j == 0) {
              this.handleEntityDestruction(-107);
              return null;
            }
          }
        }
        if (this.kind != -1 &&
          this.kind != 11 ||
          2 != StripedProgressWidget.field_H &&
          StripedProgressWidget.field_H != 4) {
          this.resolveEntityCollisions(-22);
        }
        return this;
    }

    final static void reportClientError(int param0, String param1, Throwable param2) {
        try {
          PlatformTaskDispatcher stackIn_13_0;
          int stackIn_13_1;
          java.net.URL stackIn_13_2;
          java.net.URL stackIn_13_3;
          java.net.URL stackIn_13_4;
          StringBuilder stackIn_13_5;
          java.net.URL stackIn_14_2;
          java.net.URL stackIn_14_3;
          String stackIn_14_6;
          Throwable decompiledCaughtException = null;
          String var3 = null;
          Exception var3_ref = null;
          PlatformTask var4 = null;
          int var5 = 0;
          DataInputStream var6 = null;
          int var7 = 0;
          String var8 = null;
          var7 = stellarshard.field_B;
          try {
            var3 = "";
            if (param2 != null) {
              var3 = IndexedSpriteState.formatCompactExceptionTrace(1, param2);
            }
            if (param1 != null) {
              if (param2 != null) {
                var3 = var3 + " | ";
              }
              var3 = var3 + param1;
            }
            ResourceArchive.printDecodedError(17651, var3);
            var3 = IntrusiveNode.replaceLiteralText(var3, "%3a", ":", 85);
            var3 = IntrusiveNode.replaceLiteralText(var3, "%40", "@", 85);
            var3 = IntrusiveNode.replaceLiteralText(var3, "%26", "&", 71);
            var8 = IntrusiveNode.replaceLiteralText(var3, "%23", "#", 63);
            if (StatefulSpriteWidgetRenderer.field_u == null) {
              return;
            }
            stackIn_13_0 = ArchiveNetworkClient.field_d;
            stackIn_13_1 = 5284;
            stackIn_13_2 = null;
            stackIn_13_3 = null;
            stackIn_13_4 = StatefulSpriteWidgetRenderer.field_u.getCodeBase();
            stackIn_13_5 = new StringBuilder().append("clienterror.ws?c=").append(AccountTextCharacterCheck.field_d).append("&u=");
            if (BoundedRandomAccessFile.field_c != null) {
              stackIn_14_2 = null;
              stackIn_14_3 = null;
              stackIn_14_6 = BoundedRandomAccessFile.field_c;
            } else {
              stackIn_14_2 = null;
              stackIn_14_3 = null;
              stackIn_14_6 = "" + SecondaryNodeQueue.field_b;
            }
            var4 = ((PlatformTaskDispatcher) (Object) stackIn_13_0).requestUrlStream(stackIn_13_1, new java.net.URL(stackIn_13_4, ((StringBuilder) (Object) stackIn_13_5).append(stackIn_14_6).append("&v1=").append(PlatformTaskDispatcher.field_g).append("&v2=").append(PlatformTaskDispatcher.field_r).append("&e=").append(var8).toString()));
            var5 = -92 / ((param0 + 65) / 38);
            while (var4.status == 0) {
              MusicTrackDefinition.sleepMillis((byte) -120, 1L);
            }
            if (1 == var4.status) {
              var6 = (DataInputStream) (var4.result);
              var6.read();
              var6.close();
            }
          } catch (java.lang.Exception decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var3_ref = (Exception) (Object) decompiledCaughtException;
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final static void setOverlayFontMetrics(int param0, int param1, int param2, int param3, int param4) {
        RadialSelectorWidget.field_M = param0;
        RadixParsingSupport.field_a = param3;
        if (param1 != -29770) {
          String var6 = (String) null;
          GameEntity.measureSelectedFontTextWidthWithIntGuard(-45, (String) null, false);
        }
        FaceNormal.field_e = param2;
        IsaacRandom.field_a = param4;
    }

    private final static void drawLowerDistortionScanline(int param0, int param1, int param2, int param3, int param4, int param5, int param6, int param7, int param8, int param9, int param10, int param11, int param12, int param13) {
        int incrementValue$1 = 0;
        int var14;
        int var15;
        int var16;
        int var17;
        int var18;
        int var19;
        int var20;
        int var21;
        int var22;
        int var23;
        int var24;
        int var25;
        int var26;
        int var15Lifetime1;
        int var16Lifetime1;
        int var17Lifetime1;
        int var18Lifetime1;
        int var19Lifetime1;
        int var20Lifetime1;
        int var21Lifetime1;
        int var22Lifetime1;
        int var23Lifetime1;
        int var24Lifetime1;
        int var25Lifetime1;
        int var26Lifetime1;
        int var24Lifetime2;
        int var24Lifetime1Lifetime1;
        var14 = (param0 << 4) - param13;
        var15 = param11;
        var16 = param1;
        var17 = param2;
        for (var18 = param8; var18 < param9; var18++) {
          if (var16 < param5) {
            var19 = (var18 << 4) - param12;
            var20 = (var16 << param4) / param6;
            var21 = StartupUiState.field_f[var20] * param10 >> 15;
            var22 = var18 + (var19 * var21 + 131072 >> 18);
            if (var22 > 639) {
              var22 = 639;
            }
            var23 = param0 + (var14 * var21 + 131072 >> 18);
            if (var23 > 479) {
              var23 = 479;
            }
            var24 = SoftwareRasterizer.field_a[var23 * 640 + var22];
            var25 = 64 + (StartupUiState.field_c[var20] * param10 >> 17);
            if (var25 < 0) {
              throw new Error();
            }
            var26 = (var24 & 16711935) * var25;
            var25 = (var24 & 65280) * var25;
            var24Lifetime2 = (var26 & 1069563840) + (var25 & 4177920);
            var26 = (var26 & -1073692672) + (var25 & 12582912);
            var26 = (var26 | var26 >>> 1) & 1077952512;
            incrementValue$1 = var15;
            var15++;
            SoftwareRasterizer.field_a[incrementValue$1] = (var24Lifetime2 | var26 - (var26 >>> 8)) >>> 6;
            var16 = var16 + var17;
            var17 = var17 + param3;
            continue;
          }
          break;
        }
        var15Lifetime1 = param11;
        var16Lifetime1 = param1;
        var17Lifetime1 = param2;
        for (var18Lifetime1 = param8 - 1; var18Lifetime1 >= param7; var18Lifetime1--) {
          var17Lifetime1 = var17Lifetime1 - param3;
          var16Lifetime1 = var16Lifetime1 - var17Lifetime1;
          if (var16Lifetime1 >= param5) {
            return;
          }
          var19Lifetime1 = (var18Lifetime1 << 4) - param12;
          var20Lifetime1 = (var16Lifetime1 << param4) / param6;
          var21Lifetime1 = StartupUiState.field_f[var20Lifetime1] * param10 >> 15;
          var22Lifetime1 = var18Lifetime1 + (var19Lifetime1 * var21Lifetime1 + 131072 >> 18);
          if (var22Lifetime1 < 0) {
            var22Lifetime1 = 0;
          }
          var23Lifetime1 = param0 + (var14 * var21Lifetime1 + 131072 >> 18);
          if (var23Lifetime1 > 479) {
            var23Lifetime1 = 479;
          }
          var24Lifetime1 = SoftwareRasterizer.field_a[var23Lifetime1 * 640 + var22Lifetime1];
          var25Lifetime1 = 64 + (StartupUiState.field_c[var20Lifetime1] * param10 >> 17);
          if (var25Lifetime1 < 0) {
            var25Lifetime1 = -var25Lifetime1;
          }
          var26Lifetime1 = (var24Lifetime1 & 16711935) * var25Lifetime1;
          var25Lifetime1 = (var24Lifetime1 & 65280) * var25Lifetime1;
          var24Lifetime1Lifetime1 = (var26Lifetime1 & 1069563840) + (var25Lifetime1 & 4177920);
          var26Lifetime1 = (var26Lifetime1 & -1073692672) + (var25Lifetime1 & 12582912);
          var26Lifetime1 = (var26Lifetime1 | var26Lifetime1 >>> 1) & 1077952512;
          var15Lifetime1--;
          SoftwareRasterizer.field_a[var15Lifetime1] = (var24Lifetime1Lifetime1 | var26Lifetime1 - (var26Lifetime1 >>> 8)) >>> 6;
        }
    }

    final void drawEntity(int param0) {
        int stackIn_66_0 = 0;
        int stackIn_69_0 = 0;
        BinaryBitmapFont stackIn_176_0;
        String stackIn_176_1;
        int stackIn_176_2;
        int stackIn_176_3;
        int stackIn_177_4;
        BinaryBitmapFont stackIn_184_0;
        String stackIn_184_1;
        int stackIn_184_2;
        int stackIn_184_3;
        int stackIn_185_4;
        BinaryBitmapFont stackIn_197_0;
        String stackIn_197_1;
        int stackIn_197_2;
        int stackIn_197_3;
        int stackIn_198_4;
        BinaryBitmapFont stackIn_206_0;
        String stackIn_206_1;
        int stackIn_206_2;
        int stackIn_206_3;
        int stackIn_207_4;
        BinaryBitmapFont stackIn_215_0;
        String stackIn_215_1;
        int stackIn_215_2;
        int stackIn_215_3;
        int stackIn_216_4;
        BinaryBitmapFont stackIn_223_0;
        String stackIn_223_1;
        int stackIn_223_2;
        int stackIn_223_3;
        int stackIn_224_4;
        BinaryBitmapFont stackIn_230_0;
        String stackIn_230_1;
        int stackIn_230_2;
        int stackIn_230_3;
        int stackIn_231_4;
        int var2;
        int var3;
        int var4;
        Sprite var4_ref_pb;
        int var5;
        int var6;
        int var7;
        int var8;
        int var9;
        PerspectiveModel var9_ref_bj;
        int var10;
        int var11;
        int var12;
        int var13_int;
        int[] var13;
        int var14_int;
        int[] var14;
        int var15;
        int var16;
        int var17;
        int var18;
        int var19;
        int var20;
        int var21;
        int var22;
        int var23;
        int var24;
        int var25;
        int var26;
        int var27;
        int var28;
        int var29;
        int var30;
        int var31;
        int var32;
        int var33;
        Sprite var34;
        Sprite var35;
        Sprite var36;
        int[] var37;
        int[] var38;
        int var20Lifetime1;
        int var21Lifetime1;
        int var22Lifetime1;
        int var23Lifetime1;
        int var24Lifetime1;
        int var25Lifetime1;
        int var26Lifetime1;
        int var27Lifetime1;
        int var28Lifetime1;
        int var29Lifetime1;
        int var30Lifetime1;
        int var31Lifetime1;
        int var32Lifetime1;
        int var29Lifetime2;
        int var30Lifetime2;
        int var31Lifetime2;
        int var32Lifetime2;
        int var29Lifetime1Lifetime1;
        int var30Lifetime1Lifetime1;
        int var31Lifetime1Lifetime1;
        int var32Lifetime1Lifetime1;
        var33 = stellarshard.field_B;
        var2 = (int)(this.x + 320.0 - 48.0);
        var3 = (int)(this.y + 240.0 - 48.0);
        if (this.kind != -1) {
          if (this.kind == 14) {
            var4 = var2 + 48 << 4;
            var5 = var3 + 48 << 4;
            var6 = 2048;
            var7 = this.field_i;
            if (1000 > var7) {
              var7 = 1000;
            }
            var8 = var6 * var6;
            var9 = var4 - var6 >> 4;
            var10 = 15 + var4 >> 4;
            var11 = var4 + (var6 + 15) >> 4;
            var12 = -var6 + var5 >> 4;
            var13_int = 15 + var5 >> 4;
            var14_int = 15 + var5 + var6 >> 4;
            if (640 < var11) {
              var11 = 640;
            }
            if (var9 < 0) {
              var9 = 0;
            }
            if (var12 < 0) {
              var12 = 0;
            }
            if (var14_int > 480) {
              var14_int = 480;
            }
            if (var10 < 0) {
              var10 = 0;
            }
            if (var13_int < 0) {
              var13_int = 0;
            }
            if (var10 > 640) {
              var10 = 640;
            }
            if (var13_int > 480) {
              var13_int = 480;
            }
            var15 = -var4 + (var10 << 4);
            var15 = var15 * var15;
            var16 = -var4 + (var10 + 1 << 4);
            var16 = var16 * var16;
            var17 = (var10 + 2 << 4) - var4;
            var17 = var17 * var17;
            var18 = -var15 + var16;
            var19 = var17 - var16;
            var20 = var19 - var18;
            var21 = -var5 + (var13_int << 4);
            var21 = var21 * var21;
            var22 = -var5 + (1 + var13_int << 4);
            var22 = var22 * var22;
            var23 = (2 + var13_int << 4) - var5;
            var23 = var23 * var23;
            var24 = var22 - var21;
            var25 = var23 - var22;
            var26 = var25 - var24;
            var27 = 16;
            var28 = var8;
            while (var8 > 2147483647 >>> var27) {
              var27--;
              var28 = 1 + var28 >>> 1;
            }
            var29 = var10 + 640 * var13_int;
            var30 = var15 + var21;
            var31 = var24;
            for (var32 = var13_int; var14_int > var32; var32++) {
              GameEntity.drawLowerDistortionScanline(var32, var30, var18, var20, var27, var8, var28, var9, var10, var11, var7, var29, var4, var5);
              var30 = var30 + var31;
              var31 = var31 + var26;
              var29 += 640;
            }
            var31Lifetime2 = var24;
            var29Lifetime2 = var10 + 640 * var13_int;
            var30Lifetime2 = var21 + var15;
            for (var32Lifetime2 = var13_int - 1; var12 <= var32Lifetime2; var32Lifetime2--) {
              var31Lifetime2 = var31Lifetime2 - var26;
              var30Lifetime2 = var30Lifetime2 - var31Lifetime2;
              var29Lifetime2 -= 640;
              GameEntity.drawUpperDistortionScanline(var32Lifetime2, var30Lifetime2, var18, var20, var27, var8, var28, var9, var10, var11, var7, var29Lifetime2, var4, var5);
            }
          }
          if (4 != this.kind &&
            10 != this.kind &&
            this.kind != 5) {
            if (!this.isSpecialPickup((byte) -51)) {
              this.currentSprite(640).draw(var2, var3);
            } else {
              var4 = 48 + var2 << 4;
              var5 = 48 + var3 << 4;
              var6 = 512;
              var7 = 10000;
              var8 = var6 * var6;
              var9 = -var6 + var4 >> 4;
              var10 = 15 + var4 >> 4;
              var11 = 15 + (var6 + var4) >> 4;
              var12 = -var6 + var5 >> 4;
              var13_int = var5 + 15 >> 4;
              if (var12 < 0) {
                var12 = 0;
              }
              var14_int = 15 + var6 + var5 >> 4;
              if (0 > var9) {
                var9 = 0;
              }
              if (var11 > 640) {
                var11 = 640;
              }
              if (var10 < 0) {
                var10 = 0;
              }
              if (var14_int > 480) {
                var14_int = 480;
              }
              if (0 > var13_int) {
                var13_int = 0;
              }
              if (var10 > 640) {
                var10 = 640;
              }
              if (var13_int > 480) {
                var13_int = 480;
              }
              var15 = (var10 << 4) - var4;
              var15 = var15 * var15;
              var16 = -var4 + (1 + var10 << 4);
              var16 = var16 * var16;
              var17 = -var4 + (2 + var10 << 4);
              var17 = var17 * var17;
              var18 = var16 - var15;
              var19 = var17 - var16;
              var20Lifetime1 = var19 - var18;
              var21Lifetime1 = -var5 + (var13_int << 4);
              var21Lifetime1 = var21Lifetime1 * var21Lifetime1;
              var22Lifetime1 = -var5 + (1 + var13_int << 4);
              var22Lifetime1 = var22Lifetime1 * var22Lifetime1;
              var23Lifetime1 = -var5 + (var13_int + 2 << 4);
              var23Lifetime1 = var23Lifetime1 * var23Lifetime1;
              var24Lifetime1 = var22Lifetime1 - var21Lifetime1;
              var25Lifetime1 = -var22Lifetime1 + var23Lifetime1;
              var26Lifetime1 = -var24Lifetime1 + var25Lifetime1;
              var27Lifetime1 = 16;
              var28Lifetime1 = var8;
              while (var8 > 2147483647 >>> var27Lifetime1) {
                var28Lifetime1 = var28Lifetime1 + 1 >>> 1;
                var27Lifetime1--;
              }
              var29Lifetime1 = var10 + 640 * var13_int;
              var30Lifetime1 = var15 + var21Lifetime1;
              var31Lifetime1 = var24Lifetime1;
              for (var32Lifetime1 = var13_int; var32Lifetime1 < var14_int; var32Lifetime1++) {
                GameEntity.drawLowerDistortionScanline(var32Lifetime1, var30Lifetime1, var18, var20Lifetime1, var27Lifetime1, var8, var28Lifetime1, var9, var10, var11, var7, var29Lifetime1, var4, var5);
                var30Lifetime1 = var30Lifetime1 + var31Lifetime1;
                var29Lifetime1 += 640;
                var31Lifetime1 = var31Lifetime1 + var26Lifetime1;
              }
              var29Lifetime1Lifetime1 = var10 + var13_int * 640;
              var30Lifetime1Lifetime1 = var21Lifetime1 + var15;
              var31Lifetime1Lifetime1 = var24Lifetime1;
              for (var32Lifetime1Lifetime1 = var13_int - 1; var12 <= var32Lifetime1Lifetime1; var32Lifetime1Lifetime1--) {
                var31Lifetime1Lifetime1 = var31Lifetime1Lifetime1 - var26Lifetime1;
                var30Lifetime1Lifetime1 = var30Lifetime1Lifetime1 - var31Lifetime1Lifetime1;
                var29Lifetime1Lifetime1 -= 640;
                GameEntity.drawUpperDistortionScanline(var32Lifetime1Lifetime1, var30Lifetime1Lifetime1, var18, var20Lifetime1, var27Lifetime1, var8, var28Lifetime1, var9, var10, var11, var7, var29Lifetime1Lifetime1, var4, var5);
              }
            }
          } else {
            var4_ref_pb = this.currentSprite(640);
            var5 = var2;
            var5 = var5 + var4_ref_pb.field_t;
            var6 = var3;
            var6 = var6 + var4_ref_pb.field_s;
            var7 = var5 + SoftwareRasterizer.field_i * var6;
            var8 = 0;
            var9 = var4_ref_pb.field_y;
            var10 = var4_ref_pb.field_v;
            var11 = SoftwareRasterizer.field_i - var10;
            var12 = 0;
            if (var6 < SoftwareRasterizer.field_f) {
              var13_int = -var6 + SoftwareRasterizer.field_f;
              var9 = var9 - var13_int;
              var7 = var7 + SoftwareRasterizer.field_i * var13_int;
              var8 = var8 + var13_int * var10;
              var6 = SoftwareRasterizer.field_f;
            }
            if (SoftwareRasterizer.field_l < var9 + var6) {
              var9 = var9 - (-SoftwareRasterizer.field_l + var6 + var9);
            }
            if (var5 < SoftwareRasterizer.field_e) {
              var13_int = -var5 + SoftwareRasterizer.field_e;
              var7 = var7 + var13_int;
              var12 = var12 + var13_int;
              var8 = var8 + var13_int;
              var11 = var11 + var13_int;
              var10 = var10 - var13_int;
              var5 = SoftwareRasterizer.field_e;
            }
            if (SoftwareRasterizer.field_c < var10 + var5) {
              var13_int = var10 + (var5 - SoftwareRasterizer.field_c);
              var12 = var12 + var13_int;
              var11 = var11 + var13_int;
              var10 = var10 - var13_int;
            }
            if (var10 > 0 &&
              0 < var9) {
              var38 = SoftwareRasterizer.field_a;
              var37 = var38;
              var13 = var37;
              var14 = var4_ref_pb.field_z;
              var17 = -(var10 >> 2);
              var10 = -(3 & var10);
              for (var21Lifetime1 = -var9; var21Lifetime1 < 0; var21Lifetime1++) {
                for (var22Lifetime1 = var17 * 4 + var10; 0 > var22Lifetime1; var22Lifetime1++) {
                  var16 = var14[var8++];
                  var15 = var16 & 255;
                  if (var15 != 0) {
                    var18 = (var38[var7] & 16711680) >> 16;
                    var19 = (var38[var7] & 65280) >> 8;
                    var20Lifetime1 = 255 & var38[var7];
                    var20Lifetime1 = (256 - var15) * var20Lifetime1 + var15 * 255 >> 9;
                    var18 = (-var15 + 256) * var18 >> 9;
                    var19 = var19 * (256 - var15) + var15 * 255 >> 9;
                    var13[var7] = var20Lifetime1 + ((var19 << 8) + (var18 << 16)) + DirectByteStorage.bitwiseAnd(var16 >> 1, 8355711);
                  }
                  var7++;
                }
                var8 = var8 + var12;
                var7 = var7 + var11;
              }
            }
          }
          if (this.kind == 11 &&
            16 != this.field_c &&
            GameTickState.level == 1 &&
            null == IsaacRandom.field_j) {
            SoftwareRasterizer.drawRectangleOutline(24 + var2 - ArchiveRequest.field_s / 2, -(ArchiveRequest.field_s / 2) + var3 + 24, ArchiveRequest.field_s + 48, 48 + ArchiveRequest.field_s, 65535);
            stackIn_176_0 = GameFontResources.field_a;
            stackIn_176_1 = ValidationStatusWidget.field_P;
            stackIn_176_2 = 48 + var2;
            stackIn_176_3 = 24 + var3;
            stackIn_177_4 = (ArchiveRequest.field_s >= 5) ? 65535 : 16777215;
            ((BinaryBitmapFont) (Object) stackIn_176_0).drawCentred(stackIn_176_1, stackIn_176_2, stackIn_176_3, stackIn_177_4, 0);
          }
          if (this.kind == 13 &&
            4 == GameTickState.level &&
            IsaacRandom.field_j == null) {
            SoftwareRasterizer.drawRectangleOutline(24 + (var2 - ArchiveRequest.field_s / 2), -(ArchiveRequest.field_s / 2) + 24 + var3, 48 + ArchiveRequest.field_s, ArchiveRequest.field_s + 48, 16711680);
            stackIn_184_0 = GameFontResources.field_a;
            stackIn_184_1 = FrameTimer.field_d;
            stackIn_184_2 = 48 + var2;
            stackIn_184_3 = 24 + var3;
            stackIn_185_4 = (ArchiveRequest.field_s >= 5) ? 16711680 : 16777215;
            ((BinaryBitmapFont) (Object) stackIn_184_0).drawCentred(stackIn_184_1, stackIn_184_2, stackIn_184_3, stackIn_185_4, 0);
          }
          if (this.kind == 12 &&
            null == IsaacRandom.field_j) {
            if (50 < this.field_i) {
              var4 = -(int)(8.0 * (Math.cos(3.141592653589793 * (double)this.heading / 128.0) * (double)(-50 + this.field_i)) / 25.0);
              var5 = (int)(8.0 * (Math.sin(3.141592653589793 * (double)this.heading / 128.0) * (double)(-50 + this.field_i)) / 25.0);
              SoftwareRasterizer.addRadialGlow(var4 + 48 + var2 << 4, var5 + var3 + 48 << 4, (this.field_i - 50) / 10 + 5 << 4, 255, AccountServiceResult.field_c);
            }
            if (GameTickState.level == 5 &&
              null == IsaacRandom.field_j) {
              SoftwareRasterizer.drawRectangleOutline(var2 - (-24 + ArchiveRequest.field_s / 2), -(ArchiveRequest.field_s / 2) + (24 + var3), 48 + ArchiveRequest.field_s, 48 + ArchiveRequest.field_s, 16711680);
              stackIn_197_0 = GameFontResources.field_a;
              stackIn_197_1 = RadixParsingSupport.field_b;
              stackIn_197_2 = var2 + 48;
              stackIn_197_3 = var3 + 24;
              stackIn_198_4 = (5 > ArchiveRequest.field_s) ? 16777215 : 16711680;
              ((BinaryBitmapFont) (Object) stackIn_197_0).drawCentred(stackIn_197_1, stackIn_197_2, stackIn_197_3, stackIn_198_4, 0);
            }
          }
          if (this.kind == 15 &&
            7 == GameTickState.level &&
            null == IsaacRandom.field_j) {
            SoftwareRasterizer.drawRectangleOutline(var2 + 24 - ArchiveRequest.field_s / 2, -(ArchiveRequest.field_s / 2) + var3 + 24, 48 + ArchiveRequest.field_s, 48 + ArchiveRequest.field_s, 16711680);
            stackIn_206_0 = GameFontResources.field_a;
            stackIn_206_1 = PendingProgressReply.field_k;
            stackIn_206_2 = 48 + var2;
            stackIn_206_3 = var3 + 24;
            stackIn_207_4 = (ArchiveRequest.field_s < 5) ? 16777215 : 16711680;
            ((BinaryBitmapFont) (Object) stackIn_206_0).drawCentred(stackIn_206_1, stackIn_206_2, stackIn_206_3, stackIn_207_4, 0);
          }
          if (this.kind == 7 &&
            GameTickState.level == 8 &&
            null == IsaacRandom.field_j) {
            SoftwareRasterizer.drawRectangleOutline(-(ArchiveRequest.field_s / 2) + var2, var3 - ArchiveRequest.field_s / 2, 96 + ArchiveRequest.field_s, 96 + ArchiveRequest.field_s, 16711680);
            stackIn_215_0 = GameFontResources.field_a;
            stackIn_215_1 = WidgetThemeAndTooltipStyle.field_h;
            stackIn_215_2 = var2 + 48;
            stackIn_215_3 = var3;
            stackIn_216_4 = (5 <= ArchiveRequest.field_s) ? 16711680 : 16777215;
            ((BinaryBitmapFont) (Object) stackIn_215_0).drawCentred(stackIn_215_1, stackIn_215_2, stackIn_215_3, stackIn_216_4, 0);
          }
          if (this.kind == 6 &&
            GameTickState.level == 9 &&
            IsaacRandom.field_j == null) {
            SoftwareRasterizer.drawRectangleOutline(-(ArchiveRequest.field_s / 2) + var2, var3 - ArchiveRequest.field_s / 2, 96 + ArchiveRequest.field_s, 96 + ArchiveRequest.field_s, 16711680);
            stackIn_223_0 = GameFontResources.field_a;
            stackIn_223_1 = WidgetThemeAndTooltipStyle.field_h;
            stackIn_223_2 = var2 + 48;
            stackIn_223_3 = var3;
            stackIn_224_4 = (ArchiveRequest.field_s < 5) ? 16777215 : 16711680;
            ((BinaryBitmapFont) (Object) stackIn_223_0).drawCentred(stackIn_223_1, stackIn_223_2, stackIn_223_3, stackIn_224_4, 0);
          }
          if (this.kind == 14 &&
            GameTickState.level == 10 &&
            null == IsaacRandom.field_j) {
            SoftwareRasterizer.drawRectangleOutline(-(ArchiveRequest.field_s / 2) + var2, var3 - ArchiveRequest.field_s / 2, ArchiveRequest.field_s + 96, 96 + ArchiveRequest.field_s, 16711680);
            stackIn_230_0 = GameFontResources.field_a;
            stackIn_230_1 = AchievementNotification.field_l;
            stackIn_230_2 = 48 + var2;
            stackIn_230_3 = var3;
            stackIn_231_4 = (ArchiveRequest.field_s < 5) ? 16777215 : 16711680;
            ((BinaryBitmapFont) (Object) stackIn_230_0).drawCentred(stackIn_230_1, stackIn_230_2, stackIn_230_3, stackIn_231_4, 0);
          }
        } else {
          if (ClientFrameRateSupport.field_c == null) {
            ClientFrameRateSupport.field_c = new MeshData[7];
            ProjectileAndImpactEffect.field_r = new PerspectiveModel[7];
            for (var4 = 0; var4 < 7; var4++) {
              ClientFrameRateSupport.field_c[var4] = new MeshData(MeshDepthBuckets.field_b, false, false, false, false);
              ClientFrameRateSupport.field_c[var4].transformVertices(new int[]{0, 0, 0, -65536, 0, 0, 0, -65536, 0, 0, 0, 65536});
              ClientFrameRateSupport.field_c[var4].transformVertices(new int[]{0, 0, 0, 65536, 0, 0, 0, 0, -65536, 0, 65536, 0});
              var5 = (int)(65536.0 * Math.cos(3.141592653589793 * (double)(16 * (-3 + var4)) / 256.0));
              var6 = (int)(Math.sin(3.141592653589793 * (double)((-3 + var4) * 16) / 256.0) * 65536.0);
              ClientFrameRateSupport.field_c[var4].transformVertices(new int[]{0, 0, 0, var5, 0, -var6, 0, 65536, 0, var6, 0, var5});
              var7 = 50;
              var8 = 50;
              var9 = -50;
              ProjectileAndImpactEffect.field_r[var4] = ClientFrameRateSupport.field_c[var4].createModel(32, 346, var7, var8, var9);
              ClientFrameRateSupport.field_c[var4] = null;
            }
          }
          var4 = 0;
          var5 = 0;
          var6 = this.heading << 3 & 2045;
          var7 = 0;
          var8 = 3;
          if (this.field_j < -5) {
            var8 = 2;
          }
          if (this.field_j < -20) {
            var8 = 1;
          }
          if (-50 > this.field_j) {
            var8 = 0;
          }
          if (5 < this.field_j) {
            var8 = 4;
          }
          if (this.field_j > 20) {
            var8 = 5;
          }
          if (this.field_j > 50) {
            var8 = 6;
          }
          var9_ref_bj = ProjectileAndImpactEffect.field_r[var8];
          this.currentSprite(640).bindAsRenderTarget();
          SoftwareRasterizer.fillRectangle(0, 0, 96, 96, 0);
          TriangleRasterizer.useRasterClip();
          var9_ref_bj.drawPerspective(var4, var5, var6, var7, 0, 0, 3000, -1L);
          RichTextLayout.field_h.setAsRasterTarget((byte) -107);
          if (0 == StripedProgressWidget.field_H) {
            if (DiskArchiveRequest.field_I > 0 &&
              (15 & DiskArchiveRequest.field_I) >= 7) {
              this.currentSprite(640).drawSilhouette(var2, var3, 16777215);
            } else {
              this.currentSprite(640).draw(var2, var3);
            }
          } else {
            if (StripedProgressWidget.field_H == 1) {
              var10 = 16777215;
              if (5 < ClientInputTiming.field_b) {
                ClientInputTiming.field_b = 5;
              }
              if (ClientInputTiming.field_b == 4) {
                var10 = 8454143;
              }
              if (ClientInputTiming.field_b == 3) {
                var10 = 8421631;
              }
              if (ClientInputTiming.field_b == 2) {
                var10 = 16744703;
              }
              if (ClientInputTiming.field_b == 1) {
                var10 = 16744576;
              }
              CheckboxWidget.drawRadialColorGlow(128, var3 + 48, var10, 48 + var2, (byte) -54, 32);
              if (DiskArchiveRequest.field_I > 0 &&
                7 <= (DiskArchiveRequest.field_I & 15)) {
                this.currentSprite(640).drawSilhouette(var2, var3, 16777215);
              } else {
                this.currentSprite(640).draw(var2, var3);
              }
            } else {
              if (StripedProgressWidget.field_H == 2) {
                if (ClientInputTiming.field_b <= 50 &&
                  ClientInputTiming.field_b % 10 >= 5) {
                  this.currentSprite(640).draw(var2, var3);
                } else {
                  var35 = this.currentSprite(640);
                  var35.bindAsRenderTarget();
                  for (var11 = -(3 & ClientInputTiming.field_b); var11 < var35.field_x; var11 += 3) {
                    SoftwareRasterizer.drawHorizontalLine(0, var11, var35.field_w, 0);
                  }
                  RichTextLayout.field_h.setAsRasterTarget((byte) -107);
                  if ((ClientInputTiming.field_b & 48) <= 0) {
                    var35.draw(var2, var3);
                  } else {
                    var35.drawScaled(-(int)(Math.random() * 5.0) + var2, -(int)(5.0 * Math.random()) + var3, var35.field_w + (int)(Math.random() * 10.0), var35.field_x + (int)(10.0 * Math.random()));
                  }
                }
              }
            }
          }
          if (StripedProgressWidget.field_H == 3) {
            CheckboxWidget.drawRadialColorGlow(128, var3 + 48, 16777215, 48 + var2, (byte) -79, 32);
            if (!(ClientInputTiming.field_b <= 50) ||
              !(5 <= ClientInputTiming.field_b % 10)) {
              var34 = this.currentSprite(640);
              var36 = var34;
              var11 = var2;
              var11 = var11 + var36.field_t;
              var12 = var3;
              var12 = var12 + var36.field_s;
              for (var13_int = 0; var13_int < var36.field_y; var13_int++) {
                var14_int = var11;
                var15 = var13_int * var36.field_v;
                var16 = 640 * (var13_int + var12) + var14_int;
                if (var14_int >= 0) {
                  stackIn_66_0 = 0;
                } else {
                  stackIn_66_0 = -var14_int;
                }
                var17 = stackIn_66_0;
                if (var36.field_v + var14_int > 640) {
                  stackIn_69_0 = -var14_int + 640;
                } else {
                  stackIn_69_0 = var36.field_v;
                }
                var18 = stackIn_69_0;
                for (var19 = var17; var19 < var18; var19++) {
                  if (var34.field_z[var19 + var15] != 0) {
                    SoftwareRasterizer.field_a[var19 + var16 - 1] = 16777215;
                    SoftwareRasterizer.field_a[1 + var19 + var16] = 16777215;
                    SoftwareRasterizer.field_a[-640 + (var19 + var16)] = 16777215;
                    SoftwareRasterizer.field_a[640 + (var19 + var16)] = 16777215;
                    SoftwareRasterizer.field_a[var19 + var16 - 640 - 1] = 16777215;
                    SoftwareRasterizer.field_a[var19 + (var16 + 639)] = 16777215;
                    SoftwareRasterizer.field_a[var16 + var19 - 640 + 1] = 16777215;
                    SoftwareRasterizer.field_a[var16 - (-var19 - 640 - 1)] = 16777215;
                  }
                }
              }
            }
            this.currentSprite(640).drawWithOpacity(var2, var3, 128);
          }
          if (4 == StripedProgressWidget.field_H) {
            this.currentSprite(640).draw(var2, var3);
          }
        }
        if (NetworkArchiveRequest.field_D >= 2 &&
          this.kind != -1 &&
          !this.isSpecialPickup((byte) -59)) {
          GameFontResources.field_a.drawCentred("" + this.field_g, var2 + 30, 34 + var3, 16711680, -1);
        }
        if (param0 <= 96) {
          return;
        }
        if (NetworkArchiveRequest.field_D >= 2 &&
          this.kind == 14) {
          GameFontResources.field_a.drawCentred("" + this.field_i, var2 + 30, 50 + var3, 255, -1);
        }
    }

    final void drawMinimapMarker(boolean param0) {
        int var2;
        int var3;
        int var4;
        boolean decompiledFrameRemainder0 = true;
        var4 = stellarshard.field_B;
        var2 = 1 + 64 * (int)(this.x + 256.0 + 320.0) / 496;
        var3 = 352 + (int)(this.y + 256.0 + 240.0) * 64 / 496;
        if (-1 == this.kind) {
          SoftwareRasterizer.fillCircle(var2, var3, 4, 16777215);
          SoftwareRasterizer.drawCircleOutline(var2, var3, 4, 0);
        } else {
          if (this.kind == 0) {
            SoftwareRasterizer.fillCircleAlpha(var2, var3, 4, 65280, 64);
            SoftwareRasterizer.drawCircleOutline(var2, var3, 4, 0);
          } else {
            if (this.kind != 1) {
              if (2 != this.kind) {
                if (3 == this.kind) {
                  SoftwareRasterizer.fillCircleAlpha(var2, var3, 5, 65280, 64);
                  SoftwareRasterizer.drawCircleOutline(var2, var3, 5, 0);
                } else {
                  if (4 != this.kind) {
                    if (this.kind != 5) {
                      if (6 != this.kind &&
                        this.kind != 14 &&
                        this.kind != 7) {
                        if (8 == this.kind) {
                          SoftwareRasterizer.fillCircleAlpha(var2, var3, 3, 65280, 64);
                          SoftwareRasterizer.drawCircleOutline(var2, var3, 3, 0);
                        } else {
                          if (this.kind == 9) {
                            SoftwareRasterizer.fillCircleAlpha(var2, var3, 3, 65280, 64);
                            SoftwareRasterizer.drawCircleOutline(var2, var3, 3, 0);
                          } else {
                            if (this.kind == 10) {
                              SoftwareRasterizer.fillCircleAlpha(var2, var3, 2, 65280, 64);
                              SoftwareRasterizer.drawCircleOutline(var2, var3, 2, 0);
                            } else {
                              if (this.kind == 11 &&
                                16 != this.field_c) {
                                SoftwareRasterizer.fillCircleAlpha(var2, var3, 3, 16777215, 192);
                                SoftwareRasterizer.drawCircleOutline(var2, var3, 3, 0);
                              } else {
                                if ((this.kind == 12 ||
                                  this.kind == 13 ||
                                  this.kind == 15)) {
                                  SoftwareRasterizer.fillCircleAlpha(var2, var3, 4, 16711680, 192);
                                  SoftwareRasterizer.drawCircleOutline(var2, var3, 4, 0);
                                }
                              }
                            }
                          }
                        }
                        decompiledFrameRemainder0 = false;
                      }
                      else {
                        SoftwareRasterizer.fillCircleAlpha(var2, var3, 5, 16711680, 192);
                        SoftwareRasterizer.drawCircleOutline(var2, var3, 5, 0);
                      }
                    } else {
                      SoftwareRasterizer.fillCircleAlpha(var2, var3, 5, 65280, 64);
                      SoftwareRasterizer.drawCircleOutline(var2, var3, 5, 0);
                    }
                  } else {
                    SoftwareRasterizer.fillCircleAlpha(var2, var3, 4, 65280, 64);
                    SoftwareRasterizer.drawCircleOutline(var2, var3, 4, 0);
                  }
                }
              } else {
                SoftwareRasterizer.fillCircleAlpha(var2, var3, 4, 65280, 64);
                SoftwareRasterizer.drawCircleOutline(var2, var3, 4, 0);
              }
            } else {
              SoftwareRasterizer.fillCircleAlpha(var2, var3, 5, 65280, 64);
              SoftwareRasterizer.drawCircleOutline(var2, var3, 5, 0);
            }
          }
        }
        if (param0) {
          this.isSpecialPickup((byte) -62);
        }
    }

    final boolean isSpecialPickup(byte param0) {
        boolean stackIn_6_0 = false;
        if (param0 > -36) {
          return true;
        }
        stackIn_6_0 = (this.kind == 11) && (this.field_c == 16);
        return stackIn_6_0;
    }

    private final void resolveEntityCollisions(int param0) {
        int var2 = 0;
        GameEntity var3;
        double var4;
        double var6;
        double var8;
        double var10;
        double var12;
        double var14;
        double var16;
        double var18;
        double var20;
        double var22;
        double var24;
        double var26;
        double var28;
        int var30;
        double var26Lifetime1;
        double var28Lifetime1;
        var30 = stellarshard.field_B;
        for (var2 = 0; var2 < 1000; var2++) {
          boolean decompiledFrameRemainder0 = true;
          if (DisplayMode.entities[var2] != null && (!DisplayMode.entities[var2].isSpecialPickup((byte) -109) ||
            this.kind == -1) && (!this.isSpecialPickup((byte) -48) ||
            DisplayMode.entities[var2].kind == -1) && ObjectCacheEntry.entitySpriteBoundsOverlap(DisplayMode.entities[var2], 0, false, this)) {
            if ((DisplayMode.entities[var2].kind == -1) &&
              (decompiledFrameRemainder0 = !(DisplayMode.entities[var2].field_g <= 0)) &&
              (decompiledFrameRemainder0 = (StripedProgressWidget.field_H != 2))) {
              decompiledFrameRemainder0 = (4 != StripedProgressWidget.field_H);
            }
            if (decompiledFrameRemainder0) {
              var3 = DisplayMode.entities[var2];
              var4 = -var3.x + this.x;
              var6 = -var3.y + this.y;
              if (var4 != 0.0 ||
                0.0 != var6) {
                var8 = Math.sqrt(var4 * var4 + var6 * var6);
                var10 = var4 / var8;
                var12 = var6 / var8;
                var14 = -(var10 * this.velocityY) + var12 * this.velocityX;
                var16 = -(var3.velocityY * var10) + var12 * var3.velocityX;
                var18 = var12 * this.velocityY + var10 * this.velocityX;
                var20 = var3.velocityY * var12 + var3.velocityX * var10;
                if (var20 > var18) {
                  if (!this.isSpecialPickup((byte) -113) &&
                    !DisplayMode.entities[var2].isSpecialPickup((byte) -41)) {
                    this.playCollisionSound(100, this.kind);
                    this.playCollisionSound(100, DisplayMode.entities[var2].kind);
                    var22 = (double)var3.mass * var20 + (double)this.mass * var18;
                    var24 = var18 + -var20;
                    var26 = 0.0;
                    var26Lifetime1 = (-(var24 * (double)var3.mass) + var22) / (double)(this.mass + var3.mass);
                    var28 = 0.0;
                    var28Lifetime1 = var26Lifetime1 + var24;
                    if (0.0 == var12) {
                      var12 = 0.00001;
                    }
                    if (0.0 == var10) {
                      var10 = 0.00001;
                    }
                    this.velocityY = (-var14 + var26Lifetime1 / var10 * var12) / (var12 * var12 / var10 + var10);
                    this.velocityX = (-(var12 * this.velocityY) + var26Lifetime1) / var10;
                    var3.velocityY = (var28Lifetime1 / var10 * var12 - var16) / (var12 * var12 / var10 + var10);
                    var3.velocityX = (-(var3.velocityY * var12) + var28Lifetime1) / var10;
                    if (var3.kind != 11 && (this.kind == -1 ||
                      var3.kind == 14)) {
                      if (14 == var3.kind) {
                        var3.field_i = var3.field_i + 50;
                      }
                      if (this.kind != -1 ||
                        !(0 < DiskArchiveRequest.field_I)) {
                        this.field_g = this.field_g - 1;
                        if (this.kind == -1) {
                          DiskArchiveRequest.field_I = 50;
                        }
                      }
                    }
                    if (this.kind != 11 && (var3.kind == -1 ||
                      this.kind == 14)) {
                      if (this.kind == 14) {
                        this.field_i = this.field_i + 50;
                      }
                      if (var3.kind != -1 ||
                        !(0 < DiskArchiveRequest.field_I)) {
                        var3.field_g = var3.field_g - 1;
                        if (var3.kind == -1) {
                          DiskArchiveRequest.field_I = 50;
                        }
                      }
                    }
                  }
                  if (11 == this.kind &&
                    -1 == var3.kind &&
                    var3.field_g >= 0) {
                    IndexedSpriteState.collectPowerup(this, false);
                  }
                  if (-1 == this.kind &&
                    var3.kind == 11 &&
                    0 <= this.field_g) {
                    IndexedSpriteState.collectPowerup(var3, false);
                  }
                  if (!this.isSpecialPickup((byte) -85) &&
                    !DisplayMode.entities[var2].isSpecialPickup((byte) -105)) {
                    if (0.0 < var14) {
                      this.field_j = this.field_j - 1;
                    }
                    if (0.0 > var14) {
                      this.field_j = this.field_j + 1;
                    }
                    if (0.0 < var16) {
                      var3.field_j = var3.field_j - 1;
                    }
                    if (0.0 > var16) {
                      var3.field_j = var3.field_j + 1;
                    }
                  }
                }
              }
            }
          }
        }
        if (param0 > -18) {
          this.getCollisionHalfExtent((byte) 74);
        }
    }

    final Sprite currentSprite(int param0) {
        int var2 = 0;
        if (this.kind == 11) {
          var2 = this.field_c;
          if (var2 >= TooltipState.field_g.length) {
            var2 = -1 + TooltipState.field_g.length;
          }
          return TooltipState.field_g[var2];
        }
        if (this.heading < 0) {
          this.heading = this.heading + 256;
        }
        if (256 <= this.heading) {
          this.heading = this.heading - 256;
        }
        if (this.kind == -1) {
          return this.field_f[this.heading / 4];
        }
        if (this.getCollisionHalfExtent((byte) 84) == 32) {
          return this.field_f[this.heading / 8];
        }
        if (this.getCollisionHalfExtent((byte) 65) == 48) {
          return this.field_f[this.heading / 2];
        }
        if (param0 != 640) {
          return (Sprite) null;
        }
        return this.field_f[0];
    }

    private final void integrateMovementAndWrap(byte param0) {
        int stackIn_5_0 = 0;
        int stackIn_5_1 = 0;
        int stackIn_13_0 = 0;
        int stackIn_13_1 = 0;
        int var2;
        int var3;
        int var2Lifetime1;
        int var2Lifetime2;
        var3 = stellarshard.field_B;
        this.y = this.y + this.velocityY;
        this.x = this.x + this.velocityX;
        this.field_b = this.field_b + this.field_j;
        while (true) {
          if (this.field_b > 20) {
            stackIn_5_0 = ~this.field_b;
            stackIn_5_1 = -21;
            if (stackIn_5_0 < stackIn_5_1) {
              this.heading = this.heading + 1;
              this.field_b = this.field_b - 20;
              if (256 <= this.heading) {
                this.heading = this.heading - 256;
              }
            }
            if (-20 <= this.field_b) {
              continue;
            }
            this.field_b = this.field_b + 20;
            this.heading = this.heading - 1;
            if (this.heading >= 0) {
              continue;
            }
            this.heading = this.heading + 256;
            continue;
          }
          if (-20 > this.field_b) {
            stackIn_13_0 = ~this.field_b;
            stackIn_13_1 = -21;
            if (stackIn_13_0 < stackIn_13_1) {
              this.heading = this.heading + 1;
              this.field_b = this.field_b - 20;
              if (256 <= this.heading) {
                this.heading = this.heading - 256;
              }
            }
            if (-20 <= this.field_b) {
              continue;
            }
            this.field_b = this.field_b + 20;
            this.heading = this.heading - 1;
            if (this.heading >= 0) {
              continue;
            }
            this.heading = this.heading + 256;
            continue;
          }
          break;
        }
        var2 = 64;
        if (this.kind == 14) {
          var2Lifetime1 = 128;
        }
        var2Lifetime2 = 256;
        if (this.x < (double)(-var2Lifetime2 - 320)) {
          this.x = this.x + (double)(640 + 2 * var2Lifetime2);
        }
        if (param0 != 124) {
          return;
        }
        if (this.x > (double)(var2Lifetime2 + 320)) {
          this.x = this.x - (double)(640 + 2 * var2Lifetime2);
        }
        if ((double)(-var2Lifetime2 - 240) > this.y) {
          this.y = this.y + (double)(480 + 2 * var2Lifetime2);
        }
        if ((double)(240 + var2Lifetime2) < this.y) {
          this.y = this.y - (double)(2 * var2Lifetime2 + 480);
        }
        return;
    }

    private final void handleEntityDestruction(int param0) {
        int fieldTemp$0 = 0;
        int fieldTemp$1 = 0;
        int fieldTemp$2 = 0;
        int fieldTemp$3 = 0;
        ScorePopup dupTemp$4 = null;
        int var10_int = 0;
        int var11 = 0;
        GameEntity stackIn_147_0 = null;
        int var2;
        int var3;
        int var4;
        int var5;
        int var6;
        ProjectileAndImpactEffect var7_ref_vl;
        ScorePopup var7_ref_sd;
        int var7_int;
        double var7;
        int var8;
        GameEntity var8_ref_qe;
        int var9_int;
        double var9;
        GameEntity var10;
        GameEntity var12;
        int var13;
        ProjectileAndImpactEffect var14;
        ScorePopup var15;
        var13 = stellarshard.field_B;
        var2 = 0;
        var3 = 0;
        var4 = 0;
        var5 = 16777215;
        if (1 == this.kind) {
          var5 = 8947848;
          if (MouseWheelInput.field_e) {
            TextLinkRenderer.field_c.playSample(DualLinkHashTable.field_e[9], 100, SessionInputState.field_h * 2);
          }
          var4 = 80;
          stellarshard.field_U[0] = stellarshard.field_U[0] + 1;
        }
        if (this.kind == 3) {
          if (MouseWheelInput.field_e) {
            TextLinkRenderer.field_c.playSample(DualLinkHashTable.field_e[16], 100, 2 * SessionInputState.field_h);
          }
          var5 = 16777215;
          var4 = 100;
          stellarshard.field_U[1] = stellarshard.field_U[1] + 1;
        }
        if (this.kind == 5) {
          if (MouseWheelInput.field_e) {
            TextLinkRenderer.field_c.playSample(DualLinkHashTable.field_e[13], 100, SessionInputState.field_h * 2);
          }
          var4 = 150;
          var5 = 8947967;
          stellarshard.field_U[3] = stellarshard.field_U[3] + 1;
        }
        if (0 == this.kind) {
          if (MouseWheelInput.field_e) {
            TextLinkRenderer.field_c.playSample(DualLinkHashTable.field_e[10], 100, SessionInputState.field_h * 2);
          }
          var5 = 8947848;
          var4 = 50;
        }
        if (this.kind == 2) {
          var4 = 50;
          if (MouseWheelInput.field_e) {
            TextLinkRenderer.field_c.playSample(DualLinkHashTable.field_e[17], 100, 2 * SessionInputState.field_h);
          }
          var5 = 16777215;
        }
        if (this.kind == 4) {
          if (MouseWheelInput.field_e) {
            TextLinkRenderer.field_c.playSample(DualLinkHashTable.field_e[14], 100, 2 * SessionInputState.field_h);
          }
          var5 = 8947967;
          var4 = 50;
        }
        if (this.kind == 8) {
          if (MouseWheelInput.field_e) {
            TextLinkRenderer.field_c.playSample(DualLinkHashTable.field_e[11], 100, SessionInputState.field_h * 2);
          }
          var5 = 8947848;
          var4 = 10;
        }
        if (9 == this.kind) {
          if (MouseWheelInput.field_e) {
            TextLinkRenderer.field_c.playSample(DualLinkHashTable.field_e[18], 100, SessionInputState.field_h * 2);
          }
          var5 = 16777215;
          var4 = 10;
        }
        if (this.kind == 10) {
          var4 = 10;
          var5 = 8947967;
          if (MouseWheelInput.field_e) {
            TextLinkRenderer.field_c.playSample(DualLinkHashTable.field_e[15], 100, SessionInputState.field_h * 2);
          }
        }
        if (this.kind == 13) {
          fieldTemp$0 = PendingRankingListRequest.field_p;
          PendingRankingListRequest.field_p = PendingRankingListRequest.field_p + 1;
          if (fieldTemp$0 == 20) {
            AchievementRecorder.recordAchievementEarned(244, 11, 1);
          }
          var5 = 16711680;
          if (MouseWheelInput.field_e) {
            TextLinkRenderer.field_c.playSample(DualLinkHashTable.field_e[12], 100, 2 * SessionInputState.field_h);
          }
          var4 = 100;
          stellarshard.field_U[4] = stellarshard.field_U[4] + 1;
        }
        if (this.kind == 12) {
          fieldTemp$1 = PendingRankingListRequest.field_p;
          PendingRankingListRequest.field_p = PendingRankingListRequest.field_p + 1;
          if (fieldTemp$1 == 20) {
            AchievementRecorder.recordAchievementEarned(244, 11, 1);
          }
          if (MouseWheelInput.field_e) {
            TextLinkRenderer.field_c.playSample(DualLinkHashTable.field_e[12], 100, 2 * SessionInputState.field_h);
          }
          var4 = 100;
          var5 = 16711680;
          stellarshard.field_U[5] = stellarshard.field_U[5] + 1;
        }
        if (14 == this.kind) {
          fieldTemp$2 = PendingRankingListRequest.field_p;
          PendingRankingListRequest.field_p = PendingRankingListRequest.field_p + 1;
          if (fieldTemp$2 == 20) {
            AchievementRecorder.recordAchievementEarned(244, 11, 1);
          }
          if (MouseWheelInput.field_e) {
            TextLinkRenderer.field_c.playSample(DualLinkHashTable.field_e[12], 100, 2 * SessionInputState.field_h);
          }
          var4 = 1000;
          var5 = 16711680;
          stellarshard.field_U[9] = stellarshard.field_U[9] + 1;
        }
        var6 = -40 / ((param0 - 63) / 34);
        if (this.kind == 15) {
          fieldTemp$3 = ScorePopup.field_b;
          ScorePopup.field_b = ScorePopup.field_b + 1;
          if (fieldTemp$3 == 10) {
            AchievementRecorder.recordAchievementEarned(243, 12, 1);
          }
          var4 = 250;
          var5 = 16711680;
          if (MouseWheelInput.field_e) {
            TextLinkRenderer.field_c.playSample(DualLinkHashTable.field_e[12], 100, 2 * SessionInputState.field_h);
          }
          stellarshard.field_U[9] = stellarshard.field_U[9] + 1;
        }
        if (this.kind == 7) {
          var4 = 250;
          if (MouseWheelInput.field_e) {
            TextLinkRenderer.field_c.playSample(DualLinkHashTable.field_e[12], 100, 2 * SessionInputState.field_h);
          }
          var5 = 16711680;
        }
        if (6 == this.kind) {
          if (MouseWheelInput.field_e) {
            TextLinkRenderer.field_c.playSample(DualLinkHashTable.field_e[12], 100, SessionInputState.field_h * 2);
          }
          var4 = 250;
          var5 = 16711680;
        }
        if (this.kind == 1) {
          var3 = 3;
          var2 = 0;
        }
        if (this.kind == 0) {
          var2 = 8;
          var3 = 4;
        }
        if (this.kind == 3) {
          var3 = 2;
          var2 = 2;
        }
        if (2 == this.kind) {
          var3 = 2;
          var2 = 9;
        }
        if (this.kind == 5) {
          var2 = 4;
          var3 = 2;
        }
        if (4 == this.kind) {
          var3 = 10;
          var2 = 10;
        }
        if (this.kind >= 0 &&
          8 >= this.kind &&
          7 == this.kind) {
          var3 = 4;
          var2 = 13;
        }
        if (this.kind == 6) {
          var2 = 12;
          var3 = 4;
        }
        if (!this.isSpecialPickup((byte) -91)) {
          var14 = new ProjectileAndImpactEffect(2, this);
          var7_ref_vl = var14;
          var7_ref_vl.field_j = 0.0;
          var7_ref_vl.field_k = this.y;
          var7_ref_vl.field_a = 0.0;
          var7_ref_vl.field_c = this.x;
          var14.field_q = 16711680;
          QuickChatPhraseLoader.field_b[RankingRequestState.findFreeParticleSlot(-71)] = var14;
        }
        if (var4 > 0) {
          dupTemp$4 = new ScorePopup(var4, this, var5);
          var15 = dupTemp$4;
          var7_ref_sd = dupTemp$4;
          EmailLoginCredentials.field_e[CipheredBitPacketBuffer.findFreeScorePopupSlot(-1001)] = var15;
          if (4 == StripedProgressWidget.field_H &&
            ResizableModalDialog.field_K < 1000) {
            ResizableModalDialog.field_K = ResizableModalDialog.field_K + var4;
            if (ResizableModalDialog.field_K >= 1000) {
              AchievementRecorder.recordAchievementEarned(254, 1, 1);
            }
          }
        }
        boolean decompiledFrameRemainder0 = true;
        if (this.kind != 11 &&
          this.kind != -1 &&
          StripedProgressWidget.field_H != 4) {
          var7_int = RewardAndProjectileSupport.consumeCollectedRewardComponents(-118);
          if (var7_int <= -1) {
            if (SessionInputState.isSessionFlagSet(-12663, 0)) {
              if ((GameTickState.level < MembershipPreviewState.field_a) &&
                (decompiledFrameRemainder0 = !(NetworkArchiveRequest.field_D < 2))) {
                decompiledFrameRemainder0 = !(!WidgetStyleProperties.field_jb[52]);
              }
              if (decompiledFrameRemainder0) {
                var8 = 1;
                var9_int = 0;
                for (var10_int = 0; var10_int < 1000; var10_int++) {
                  if (DisplayMode.entities[var10_int] != null) {
                    var9_int++;
                    if (DisplayMode.entities[var10_int].isSpecialPickup((byte) -55)) {
                      var8 = 0;
                    }
                  }
                }
                if (var8 != 0) {
                  if (var9_int <= 30) {
                    if ((!(NetworkArchiveRequest.field_D < 2)) &&
                      (WidgetStyleProperties.field_jb[52])) {
                      MembershipPreviewState.field_a = MembershipPreviewState.field_a + 1;
                      stackIn_147_0 = new GameEntity(11);
                      var10 = stackIn_147_0;
                      var10.field_c = 16;
                      var10.y = this.y;
                      var10.x = this.x;
                      DisplayMode.entities[ValidatedTextField.findFreeGameEntitySlot((byte) 63)] = var10;
                    }
                  } else {
                    MembershipPreviewState.field_a = MembershipPreviewState.field_a + 1;
                    stackIn_147_0 = new GameEntity(11);
                    var10 = stackIn_147_0;
                    var10.field_c = 16;
                    var10.y = this.y;
                    var10.x = this.x;
                    DisplayMode.entities[ValidatedTextField.findFreeGameEntitySlot((byte) 63)] = var10;
                  }
                }
              }
            }
          } else {
            var8_ref_qe = new GameEntity(11);
            var8_ref_qe.field_c = var7_int;
            var8_ref_qe.y = this.y;
            var8_ref_qe.x = this.x;
            if (var8_ref_qe.field_c == TooltipState.field_e) {
              SpriteButtonRenderer.recordCollectedComponent(var8_ref_qe.field_c, 6);
              var8_ref_qe.field_c = 8;
            }
            DisplayMode.entities[ValidatedTextField.findFreeGameEntitySlot((byte) 63)] = var8_ref_qe;
          }
        }
        if (var3 > 0) {
          var7 = 0.0;
          var9 = 0.0;
          for (var11 = 0; var11 < var3; var11++) {
            var12 = new GameEntity(var2);
            var12.y = this.y;
            var12.x = this.x;
            if (var3 - 1 <= var11 &&
              var2 != 10) {
              var12.velocityX = -var7;
              var12.velocityY = -var9;
            } else {
              var9 = var9 + var12.velocityY;
              var7 = var7 + var12.velocityX;
            }
            var12.velocityX = var12.velocityX + (double)this.mass * this.velocityX / (double)(var3 * var12.mass);
            var12.velocityY = var12.velocityY + this.velocityY * (double)this.mass / (double)(var3 * var12.mass);
            DisplayMode.entities[ValidatedTextField.findFreeGameEntitySlot((byte) 63)] = var12;
          }
        }
    }

    private final void playCollisionSound(int param0, int param1) {
        double var3;
        double var5;
        int var7;
        if (param0 != 100) {
          this.velocityX = 0.12426570427502562;
        }
        if (MouseWheelInput.field_e &&
          DisplayMode.entities[0] != null) {
          var3 = this.x - DisplayMode.entities[0].x;
          var5 = -DisplayMode.entities[0].y + this.y;
          var7 = 128;
          if (var3 != 0.0 ||
            var5 != 0.0) {
            var7 = (int)(2560.0 / Math.sqrt(var5 * var5 + var3 * var3));
          }
          if (var7 > 128) {
            var7 = 128;
          }
          if (param1 == 0 ||
            param1 == 1 ||
            param1 == 8) {
            TextLinkRenderer.field_c.playSample(DualLinkHashTable.field_e[2], 100, var7 * SessionInputState.field_h / 50);
          }
          if (param1 == 2 ||
            param1 == 3 ||
            param1 == 9) {
            TextLinkRenderer.field_c.playSample(DualLinkHashTable.field_e[4], 100, var7 * SessionInputState.field_h / 50);
          }
          if (param1 == 4 ||
            5 == param1 ||
            10 == param1) {
            TextLinkRenderer.field_c.playSample(DualLinkHashTable.field_e[3], 100, SessionInputState.field_h * var7 / 50);
          }
          if (param1 == -1) {
            TextLinkRenderer.field_c.playSample(DualLinkHashTable.field_e[40], 100, SessionInputState.field_h);
          }
        }
    }

    final int getCollisionHalfExtent(byte param0) {
        if (param0 <= 34) {
          this.field_j = 36;
        }
        if (this.kind >= 0 &&
          this.kind < 8) {
          return 48;
        }
        return 32;
    }

    final void offsetForCameraScroll(byte param0, int param1, int param2) {
        this.y = this.y - (double)param2;
        this.x = this.x - (double)param1;
        if (param0 > -102) {
          this.y = 1.4581035574663785;
        }
    }

    final static int measureSelectedFontTextWidth(byte param0, String param1, boolean param2) {
        RuntimeException var3 = null;
        int stackIn_2_0 = 0;
        int stackIn_5_0 = 0;
        int stackIn_7_0 = 0;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 > -10) {
            stackIn_2_0 = -37;
            return stackIn_2_0;
          }
          if (!param2) {
            stackIn_7_0 = LoginInterfaceSupport.field_c.stringWidth(param1);
            return stackIn_7_0;
          }
          stackIn_5_0 = AccountRegistrationPanel.field_E.stringWidth(param1);
          return stackIn_5_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_10_0 = var3;
          stackIn_10_1 = new StringBuilder().append("qe.Q(").append(param0).append(',');
          if (param1 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw SavedRasterState.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param2).append(')').toString());
        }
    }

    final static boolean readPendingGameSocketBytes(int param0, int param1) {
        try {
          int var2_int = 0;
          String var3 = null;
          Throwable decompiledCaughtException = null;
          IOException var2 = null;
          if (param1 <= EditableTextField.field_N.position) {
            return true;
          }
          if (null == GameSocketState.field_b) {
            return false;
          }
          try {
            var2_int = GameSocketState.field_b.availableBytes(-111);
            if (param0 != 64) {
              var3 = (String) null;
              GameEntity.measureSelectedFontTextWidthWithIntGuard(101, (String) null, false);
            }
            if (var2_int > 0) {
              if (-EditableTextField.field_N.position + param1 < var2_int) {
                var2_int = -EditableTextField.field_N.position + param1;
              }
              GameSocketState.field_b.readFully(EditableTextField.field_N.position, (byte) -64, EditableTextField.field_N.payload, var2_int);
              PacketBuffer.field_o = ClientClock.correctedCurrentTimeMillis((byte) -98);
              EditableTextField.field_N.position = EditableTextField.field_N.position + var2_int;
              if (EditableTextField.field_N.position < param1) {
                return false;
              }
              EditableTextField.field_N.position = 0;
              return true;
            }
            if (var2_int >= 0 &&
              MembershipOfferUi.getLoginElapsedMillis(param0 + 61) <= 30000L) {
              return false;
            }
            IntrusiveDeque.closeGameSocket(-2290);
          } catch (java.io.IOException decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var2 = (IOException) (Object) decompiledCaughtException;
            IntrusiveDeque.closeGameSocket(-2290);
          }
          return false;
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    GameEntity(int param0) {
        int stackIn_3_1 = 0;
        int stackIn_9_1 = 0;
        int stackIn_14_1 = 0;
        int stackIn_19_1 = 0;
        int stackIn_24_1 = 0;
        int stackIn_29_1 = 0;
        int stackIn_34_1 = 0;
        int stackIn_39_1 = 0;
        double var2;
        double var4;
        this.field_j = 0;
        this.kind = param0;
        this.field_i = 0;
        this.field_b = 0;
        this.field_c = 0;
        this.heading = (int)(Math.random() * 256.0);
        this.y = 0.0;
        this.velocityX = 0.0;
        this.x = 0.0;
        this.mass = 100;
        this.velocityY = 0.0;
        var2 = 2.0 * (3.141592653589793 * Math.random());
        var4 = 100.0 * (Math.random() * 0.5 + 0.5);
        if (GameTickState.level >= 2) {
          stackIn_3_1 = 2;
        } else {
          stackIn_3_1 = GameTickState.level;
        }
        this.field_g = stackIn_3_1;
        if (param0 == -1) {
          this.field_g = 1;
        }
        if (param0 == 0) {
          if (GameTickState.level >= 6) {
            stackIn_9_1 = 6;
          } else {
            stackIn_9_1 = GameTickState.level;
          }
          this.field_g = stackIn_9_1;
        }
        if (2 == param0) {
          if (GameTickState.level < 8) {
            stackIn_14_1 = GameTickState.level;
          } else {
            stackIn_14_1 = 8;
          }
          this.field_g = stackIn_14_1;
        }
        if (4 == param0) {
          if (4 > GameTickState.level) {
            stackIn_19_1 = GameTickState.level;
          } else {
            stackIn_19_1 = 4;
          }
          this.field_g = stackIn_19_1;
        }
        if (param0 == 1) {
          if (GameTickState.level >= 8) {
            stackIn_24_1 = 8;
          } else {
            stackIn_24_1 = GameTickState.level;
          }
          this.field_g = stackIn_24_1;
        }
        if (param0 == 3) {
          if (8 <= GameTickState.level) {
            stackIn_29_1 = 16;
          } else {
            stackIn_29_1 = 2 * GameTickState.level;
          }
          this.field_g = stackIn_29_1;
        }
        if (param0 == 5) {
          if (6 <= GameTickState.level) {
            stackIn_34_1 = 6;
          } else {
            stackIn_34_1 = GameTickState.level;
          }
          this.field_g = stackIn_34_1;
        }
        if (param0 == 9) {
          if (GameTickState.level >= 4) {
            stackIn_39_1 = 4;
          } else {
            stackIn_39_1 = GameTickState.level;
          }
          this.field_g = stackIn_39_1;
        }
        if (param0 == 10) {
          this.field_g = 1;
        }
        if (param0 == 11) {
          this.field_g = 50;
        }
        if (param0 == 14) {
          this.field_g = 50;
          this.mass = 1000;
        }
        if (param0 == 12) {
          this.mass = 200;
          this.field_g = 1 + GameTickState.level / 6;
          this.heading = (int)(Math.random() * 256.0);
        }
        if (param0 == 13) {
          this.mass = 200;
          this.field_g = GameTickState.level / 6 + 1;
          this.heading = (int)(Math.random() * 256.0);
        }
        if (param0 == 15) {
          this.field_g = GameTickState.level / 6 + 3;
          this.mass = 100;
          this.heading = (int)(256.0 * Math.random());
        }
        if (param0 == 6) {
          this.field_g = 10 + GameTickState.level / 5;
          this.mass = 150;
          this.heading = (int)(256.0 * Math.random());
        }
        if (param0 == 7) {
          this.field_g = 10 + GameTickState.level / 5;
          this.mass = 150;
          this.heading = (int)(Math.random() * 256.0);
        }
        if (param0 < 0) {
          this.field_f = FlightControlTextAndShipSprites.field_d;
        }
        if (0 <= param0 &&
          param0 < 8) {
          this.field_f = MouseWheelInput.field_d[param0];
        }
        if (8 <= param0) {
          this.field_f = AccountPasswordRules.field_a[-8 + param0];
        }
        if (param0 == 0 ||
          param0 == 2 ||
          4 == param0) {
          this.field_j = 5;
          this.heading = (int)(Math.random() * 256.0);
          this.mass = 100;
        }
        if (param0 == 8 ||
          9 == param0) {
          this.field_j = 7;
          this.heading = (int)(256.0 * Math.random());
          this.mass = 50;
        }
        if (param0 == 1 ||
          param0 == 3 ||
          param0 == 5) {
          this.field_j = 3;
          this.heading = (int)(256.0 * Math.random());
          this.mass = 200;
        }
        if (param0 == 10) {
          this.field_j = 10;
          this.heading = (int)(Math.random() * 256.0);
          this.mass = 25;
        }
        if (param0 < 0) {
          this.velocityY = 0.0;
          this.x = 0.0;
          this.velocityX = 0.0;
          this.y = 0.0;
        } else {
          this.velocityX = var4 * Math.sin(var2) / (double)this.mass;
          this.velocityY = Math.cos(var2) * var4 / (double)this.mass;
          if (!(Math.random() < 0.5)) {
            this.y = 0.0;
            this.x = Math.random() * 1152.0;
          } else {
            this.x = 0.0;
            this.y = Math.random() * 992.0;
          }
          this.x = this.x + (double)(1152 * (int)(2.0 * Math.random()) - 576);
          this.y = this.y + (double)(-496 + 992 * (int)(Math.random() * 2.0));
        }
    }

    static {
    }

    /* Full JVM integer arguments; original narrow signature preserved. */
    final static int measureSelectedFontTextWidthWithIntGuard(int param0, String param1, boolean param2) {
        RuntimeException var3 = null;
        int stackIn_2_0 = 0;
        int stackIn_5_0 = 0;
        int stackIn_7_0 = 0;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 > -10) {
            stackIn_2_0 = -37;
            return stackIn_2_0;
          }
          if (!param2) {
            stackIn_7_0 = LoginInterfaceSupport.field_c.stringWidth(param1);
            return stackIn_7_0;
          }
          stackIn_5_0 = AccountRegistrationPanel.field_E.stringWidth(param1);
          return stackIn_5_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_10_0 = var3;
          stackIn_10_1 = new StringBuilder().append("qe.Q(").append(param0).append(',');
          if (param1 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw SavedRasterState.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param2).append(')').toString());
        }
    }
}
