/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ViewportSizingController {
    private boolean field_b;
    private int field_g;
    private int field_c;
    static String field_l;
    private int field_i;
    private int field_d;
    private int field_a;
    private int field_n;
    private int field_o;
    private int field_j;
    static int field_t;
    private int field_q;
    private ViewportResizeListener field_h;
    private int field_r;
    private int field_s;
    private int field_f;
    private int field_p;
    private int field_e;
    static int[] field_k;
    private int field_u;
    private float field_m;

    final static void drawTranslucentCornerBrackets(int param0, int param1, int param2, int param3, int param4, byte param5) {
        int var6_int = 0;
        int var7 = 0;
        PacketBuffer var8 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var6 = null;
        var7 = HostileSpawn.field_I ? 1 : 0;
        try {
          for (var6_int = 1; var6_int < 3; var6_int++) {
            SoftwareRasterizer.drawHorizontalLineAlpha(var6_int + param2, param0 + var6_int, 9 - var6_int, 16776960, param3);
            SoftwareRasterizer.drawVerticalLineAlpha(param2 + var6_int, param0 + var6_int, -var6_int + 9, 16776960, param3);
            SoftwareRasterizer.drawHorizontalLineAlpha(-9 + param1, var6_int + param0, 9 - var6_int, 16776960, param3);
            SoftwareRasterizer.drawVerticalLineAlpha(param1 - var6_int, param0 + var6_int, 9 - var6_int, 16776960, param3);
            SoftwareRasterizer.drawHorizontalLineAlpha(param2 + var6_int, -var6_int + param4, 9 - var6_int, 16776960, param3);
            SoftwareRasterizer.drawVerticalLineAlpha(var6_int + param2, -9 + param4, 9 - var6_int, 16776960, param3);
            SoftwareRasterizer.drawHorizontalLineAlpha(-9 + param1, param4 - var6_int, 1 - var6_int + 9, 16776960, param3);
            SoftwareRasterizer.drawVerticalLineAlpha(-var6_int + param1, param4 - 9, -var6_int + 9, 16776960, param3);
          }
          if (param5 <= 69) {
            var8 = (PacketBuffer) null;
            ViewportSizingController.readAccountResponseFlag(10, (PacketBuffer) null);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) var6), "gn.F(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ')');
        }
    }

    public static void clearStaticReferences(int param0) {
        int var1 = -52 % ((param0 - 23) / 50);
        field_l = null;
        field_k = null;
    }

    final void updateViewport(boolean param0) {
        int fieldTemp$1 = 0;
        if (null != ImageProducerRasterBuffer.field_q) {
          return;
        }
        if (0 >= ResizableModalDialog.field_S) {
          this.field_b = false;
        }
        if (this.field_b) {
          if (!param0) {
            ViewportSizingController.clearStaticReferences(-27);
          }
          fieldTemp$1 = this.field_o - 1;
          this.field_o = this.field_o - 1;
          if (fieldTemp$1 > 0) {
            return;
          }
          this.field_o = this.field_n;
          if (LoginCredentials.field_d >= this.field_q) {
            this.applyAdaptiveSize((byte) -97);
          } else {
            this.field_b = false;
          }
          return;
        }
        if (ByteArrayPoolSupport.field_h >= this.field_c) {
          if (0 < this.field_c) {
            ArchiveSourceManager.field_a = 0;
          }
        } else {
          ArchiveSourceManager.field_a = (this.field_c - ByteArrayPoolSupport.field_h) / 2;
        }
        if (ByteArrayPoolSupport.field_h != this.field_i ||
          SpriteGeometry.field_s != this.field_u) {
          this.field_h.resizeViewport((byte) -123, this.field_u, this.field_i);
        }
    }

    final static boolean readAccountResponseFlag(int param0, PacketBuffer param1) {
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int stackIn_5_0 = 0;
        int stackIn_6_0 = 0;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != 0) {
            field_t = 102;
          }
          var2_int = param1.readUnsignedByte(32270);
          stackIn_5_0 = (1 == var2_int) ? 1 : 0;
          var3 = stackIn_5_0;
          stackIn_6_0 = var3;
          return stackIn_6_0 != 0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_9_0 = var2;
          stackIn_9_1 = new StringBuilder().append("gn.I(").append(param0).append(',');
          if (param1 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(')').toString());
        }
    }

    final FullscreenFocusCanvas enterFullscreen(int param0) {
        this.field_d = ByteArrayPoolSupport.field_h;
        this.field_f = SpriteGeometry.field_s;
        if (param0 != 16776960) {
          this.enterFullscreen(47);
        }
        this.field_h.resizeViewport((byte) -125, this.field_p, this.field_s);
        SocketArchiveNetworkClient.field_s = false;
        FullscreenFocusCanvas var2 = KeyboardInput.createFullscreenCanvas(this.field_s, (byte) -61, GamePacketDiagnostics.field_b, 0, this.field_p, 0);
        if (var2 == null) {
          this.restoreWindowedSize(115);
        }
        return var2;
    }

    final static AccountValidationError validateTopLevelDomain(String param0, boolean param1) {
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        AccountValidationError stackIn_3_0 = null;
        AccountValidationError stackIn_12_0 = null;
        RuntimeException stackIn_15_0 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        RuntimeException decompiledCaughtException = null;
        var5 = HostileSpawn.field_I ? 1 : 0;
        try {
          var2_int = param0.length();
          var3 = 0;
          if (param1) {
            stackIn_3_0 = (AccountValidationError) null;
            return stackIn_3_0;
          }
          while (var3 < var2_int) {
            var4 = param0.charAt(var3);
            if (48 > var4) {
              return null;
            }
            if (var4 > 57) {
              return null;
            }
            var3++;
          }
          stackIn_12_0 = ObjectiveWaypointIndicator.field_g;
          return stackIn_12_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_15_0 = var2;
          stackIn_15_1 = new StringBuilder().append("gn.K(");
          if (param0 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',').append(param1).append(')').toString());
        }
    }

    final boolean canUseAdaptiveSize(int param0) {
        boolean stackIn_6_0 = false;
        if (param0 != 28433) {
          return true;
        }
        stackIn_6_0 = (this.field_q <= LoginCredentials.field_d) && (ResizableModalDialog.field_S > 0);
        return stackIn_6_0;
    }

    final static void drawHighlightedMapMarkers(int param0, int param1, int param2, int param3, int param4, boolean[] param5, boolean[] param6) {
        int var9 = 0;
        RuntimeException stackIn_61_0 = null;
        StringBuilder stackIn_61_1 = null;
        String stackIn_62_2 = null;
        StringBuilder stackIn_64_1 = null;
        String stackIn_65_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var7 = null;
        int var8 = 0;
        WorldObject var10 = null;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        RgbSprite var14 = null;
        var13 = HostileSpawn.field_I ? 1 : 0;
        try {
          var8 = 46 / ((9 - param3) / 50);
          var14 = new RgbSprite(64, 64);
          for (var9 = 0; var9 < AccountValidationError.field_a; var9++) {
            boolean decompiledFrameRemainder0 = true;
            var10 = DestructibleTileSupport.field_b[var9];
            param1 = -12 - param2 + (int)(24.0 * ((double)var10.field_j.field_e + var10.field_l.field_f));
            param4 = (int)(((double)var10.field_j.field_g + var10.field_l.field_a) * 24.0) - param0 + 12;
            if (-96 <= param1 &&
              param4 >= -96 &&
              736 >= param1 &&
              576 >= param4) {
              var11 = var10.field_j.getClampedTileIndex(-4);
              if (param6[var11]) {
                var10.field_n = true;
              }
              var12 = var10.field_i;
              if (var12 == 0) {
                LogoMesh.clearIntArray(var14.field_D, false);
                TileLightingAndSpriteDecoding.field_g[var10.field_h + 1].drawRotatedAroundCenter(true, 128, (int)var10.field_c, param1, param4);
                var14.bindAsRenderTarget();
                TileLightingAndSpriteDecoding.field_g[1 + var10.field_h].drawRotatedAroundCenter(true, 128, (int)var10.field_c, 32, 32);
                TormentMissionScript.field_n.setAsRasterTarget((byte) 117);
                for (var12 = 0; var14.field_D.length > var12; var12++) {
                  if (var14.field_D[var12] != 0) {
                    var14.field_D[var12] = 16711680;
                  }
                }
                var12 = TickCounterAndSoundEffects.field_c % 80;
                var12 = (int)(100.0 * (1.0 + Math.sin(3.141592653589793 * (double)var12 / 40.0)));
                var14.drawWithOpacity(param1 - 32, -32 + param4, var12 / 2);
                if (((param5[var11])) &&
                  (!(param1 - 24 > MousePositionAndCp1252Input.field_c)) &&
                  (!(-24 + param4 > CachedArchiveSource.field_m)) &&
                  (!(param1 + 24 < MousePositionAndCp1252Input.field_c)) &&
                  (!(CachedArchiveSource.field_m > 24 + param4))) {
                  if (var10.field_h >= 0 &&
                    var10.field_h < LabeledCheckboxRenderer.field_s.length) {
                    LogoMesh.field_I = LabeledCheckboxRenderer.field_s[var10.field_h];
                  } else {
                    LogoMesh.field_I = LabeledCheckboxRenderer.field_s[0];
                  }
                  SpriteBase.field_d = 8 + param4;
                  AchievementPagesAndMeshScratch.field_a = param1;
                }
                decompiledFrameRemainder0 = false;
              }
              else {
                if (var12 == 1) {
                  LogoMesh.clearIntArray(var14.field_D, false);
                  OverlayMenuAndArchiveSetup.field_a[var10.field_h].drawRotatedAroundCenter(true, 128, (int)var10.field_c, param1, param4);
                  var14.bindAsRenderTarget();
                  OverlayMenuAndArchiveSetup.field_a[var10.field_h].drawRotatedAroundCenter(true, 128, (int)var10.field_c, 32, 32);
                  TormentMissionScript.field_n.setAsRasterTarget((byte) 110);
                  for (var12 = 0; var14.field_D.length > var12; var12++) {
                    if (var14.field_D[var12] != 0) {
                      var14.field_D[var12] = 16711680;
                    }
                  }
                  var12 = TickCounterAndSoundEffects.field_c % 80;
                  var12 = (int)(100.0 * (1.0 + Math.sin((double)var12 * 3.141592653589793 / 40.0)));
                  var14.drawWithOpacity(-32 + param1, -32 + param4, var12 / 2);
                  if (((param5[var11])) &&
                    (!(MousePositionAndCp1252Input.field_c < param1 - 24)) &&
                    (!(CachedArchiveSource.field_m < -24 + param4)) &&
                    (!(MousePositionAndCp1252Input.field_c > param1 + 24)) &&
                    (!(CachedArchiveSource.field_m > 24 + param4))) {
                    LogoMesh.field_I = NanoFrameTimer.field_n[var10.field_h];
                    AchievementPagesAndMeshScratch.field_a = param1;
                    SpriteBase.field_d = param4 + 8;
                  }
                  decompiledFrameRemainder0 = false;
                }
                else {
                  if (var12 == 2) {
                    LogoMesh.clearIntArray(var14.field_D, false);
                    BinarySubmissionAndPickupResources.field_b[var10.field_h].drawRotatedAroundCenter(true, 128, (int)var10.field_c, param1, param4);
                    var14.bindAsRenderTarget();
                    BinarySubmissionAndPickupResources.field_b[var10.field_h].drawRotatedAroundCenter(true, 128, (int)var10.field_c, 32, 32);
                    TormentMissionScript.field_n.setAsRasterTarget((byte) -88);
                    for (var12 = 0; var14.field_D.length > var12; var12++) {
                      if (var14.field_D[var12] != 0) {
                        var14.field_D[var12] = 16711680;
                      }
                    }
                    var12 = TickCounterAndSoundEffects.field_c % 80;
                    var12 = (int)(100.0 * (1.0 + Math.sin((double)var12 * 3.141592653589793 / 40.0)));
                    var14.drawWithOpacity(-32 + param1, param4 - 32, var12 / 2);
                    if (param5[var11] &&
                      !(param1 - 24 > MousePositionAndCp1252Input.field_c) &&
                      !(-24 + param4 > CachedArchiveSource.field_m) &&
                      !(param1 + 24 < MousePositionAndCp1252Input.field_c) &&
                      !(CachedArchiveSource.field_m > 24 + param4)) {
                      LogoMesh.field_I = FieldValidationStatus.field_e[var10.field_h];
                      AchievementPagesAndMeshScratch.field_a = param1;
                      SpriteBase.field_d = 8 + param4;
                    }
                  }
                }
              }
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7 = decompiledCaughtException;
          stackIn_61_0 = var7;
          stackIn_61_1 = new StringBuilder().append("gn.D(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',');
          if (param5 == null) {
            stackIn_62_2 = "null";
          } else {
            stackIn_62_2 = "{...}";
          }
          stackIn_64_1 = ((StringBuilder) (Object) stackIn_61_1).append(stackIn_62_2).append(',');
          if (param6 == null) {
            stackIn_65_2 = "null";
          } else {
            stackIn_65_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_61_0), ((StringBuilder) (Object) stackIn_64_1).append(stackIn_65_2).append(')').toString());
        }
    }

    final void setRequestedSize(int param0, int param1, int param2) {
        this.field_c = param2;
        if (param1 != 1) {
          this.updateViewport(true);
        }
        this.field_e = param0;
    }

    private final void applyAdaptiveSize(byte param0) {
        int var2;
        int var3;
        int var4;
        int var5;
        var5 = HostileSpawn.field_I ? 1 : 0;
        var2 = this.field_c;
        var3 = this.field_e;
        if (param0 >= -26) {
          this.field_d = 123;
        }
        if (!this.canUseAdaptiveSize(28433)) {
          this.field_b = false;
          return;
        }
        if (var3 <= this.field_j) {
          if (this.field_a > var3) {
            var3 = this.field_a;
          }
        } else {
          var3 = this.field_j;
        }
        if (this.field_r >= var2) {
          if (this.field_g > var2) {
            var2 = this.field_g;
          }
        } else {
          var2 = this.field_r;
        }
        if (0.0f < this.field_m) {
          var4 = (int)((float)var3 * this.field_m + 0.5f);
          if (var2 < var4) {
            var3 = (int)((float)var2 / this.field_m);
          } else {
            if (var2 > var4) {
              var2 = var4;
            }
          }
        }
        if (var2 != ByteArrayPoolSupport.field_h ||
          SpriteGeometry.field_s != var3) {
          this.field_h.resizeViewport((byte) -120, var3, var2);
        }
        if (this.field_c > 0) {
          ArchiveSourceManager.field_a = (-ByteArrayPoolSupport.field_h + this.field_c) / 2;
        }
    }

    final void restoreWindowedSize(int param0) {
        if (param0 <= 67) {
          this.applyAdaptiveSize((byte) -115);
        }
        this.field_h.resizeViewport((byte) -119, this.field_f, this.field_d);
    }

    private ViewportSizingController() throws Throwable {
        throw new Error();
    }

    static {
        field_t = 0;
        field_l = "Start mission";
        field_k = new int[]{0, 0};
    }
}
