/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class DiskArchiveRequest extends ArchiveRequest {
    SectorCacheStore field_B;
    static RgbSprite field_x;
    static RgbSprite field_C;
    static int field_A;
    byte[] field_y;
    int field_E;
    static DraggableWidgetContainer field_D;
    static RgbSprite field_z;

    final int getProgressPercent(int param0) {
        if (param0 >= -72) {
          DiskArchiveRequest.isDoorSegmentType(-71, false);
        }
        if (this.field_v) {
          return 0;
        }
        return 100;
    }

    public static void clearStaticReferences(int param0) {
        field_C = null;
        field_x = null;
        field_D = null;
        if (param0 != 6) {
          field_z = (RgbSprite) null;
        }
        field_z = null;
    }

    final static boolean isDoorSegmentType(int param0, boolean param1) {
        int var2;
        int var3;
        var3 = HostileSpawn.field_I ? 1 : 0;
        if (!param1) {
          field_z = (RgbSprite) null;
        }
        var2 = param0;
        if (var2 == 10) {
          return true;
        }
        if (var2 != 129 &&
          var2 != 131 &&
          var2 != 133) {
          return false;
        }
        return true;
    }

    final static void drawFullscreenMenuRows(byte param0) {
        int var4 = 0;
        int stackIn_17_0 = 0;
        String stackIn_23_0 = null;
        int stackIn_27_0 = 0;
        String stackIn_32_0 = null;
        int stackIn_37_0 = 0;
        boolean stackIn_38_1 = false;
        NineSliceFrame stackIn_43_0 = null;
        RuntimeException decompiledCaughtException = null;
        int var1_int = 0;
        RuntimeException var1 = null;
        int var2 = 0;
        long var3_long = 0L;
        int var3 = 0;
        int var5 = 0;
        int var6 = 0;
        String var7 = null;
        int var8 = 0;
        int var9 = 0;
        NineSliceFrame var10 = null;
        int var11 = 0;
        int var8Lifetime1;
        int var9Lifetime1;
        var11 = HostileSpawn.field_I ? 1 : 0;
        try {
          var1_int = AccountRequestIdentifier.field_g;
          var2 = 0;
          if (2 == MenuSelectionInput.field_e) {
            var3_long = -VerticalScrollbar.field_Rb + CorrectedClientClock.correctedCurrentTimeMillis((byte) 80);
            var2 = (int)((10999L - var3_long) / 1000L);
            if (0 > var2) {
              var2 = 0;
            }
          }
          var3 = -94 / ((-2 - param0) / 60);
          for (var4 = 0; var4 < ByteArrayPoolSupport.field_d.length; var4++) {
            var5 = FullscreenNoticeType.field_b[var4];
            if (0 > var5) {
              var6 = TextLayout.field_c;
            } else {
              if (NameSuggestionsPanel.field_F.field_f != var5) {
                var6 = MusicPatch.field_m;
              } else {
                var6 = OverlayMenuAndArchiveSetup.field_e;
              }
            }
            var7 = ByteArrayPoolSupport.field_d[var4];
            if (2 == MenuSelectionInput.field_e &&
              var2 == 1) {
              if (ModalDialogHost.field_D.length <= EmailFormatValidator.field_o.length) {
                stackIn_17_0 = EmailFormatValidator.field_o.length;
              } else {
                stackIn_17_0 = ModalDialogHost.field_D.length;
              }
              var8 = stackIn_17_0;
              if (var4 >= 6 &&
                6 + var8 > var4) {
                if (0 <= -var8 + (var4 - 6 + EmailFormatValidator.field_o.length)) {
                  stackIn_23_0 = EmailFormatValidator.field_o[EmailFormatValidator.field_o.length + (var4 - (6 + var8))];
                } else {
                  stackIn_23_0 = "";
                }
                var7 = stackIn_23_0;
              }
              if (EncodedNameCredentials.field_j.length > WorldObject.field_k.length) {
                stackIn_27_0 = EncodedNameCredentials.field_j.length;
              } else {
                stackIn_27_0 = WorldObject.field_k.length;
              }
              var9 = stackIn_27_0;
              if (var4 >= 7 + var8 &&
                var4 < var9 + var8 + 7) {
                if (var4 - (7 + var8) >= WorldObject.field_k.length) {
                  stackIn_32_0 = "";
                } else {
                  stackIn_32_0 = WorldObject.field_k[-7 + (var4 - var8)];
                }
                var7 = stackIn_32_0;
              }
            }
            if (var5 == -2) {
              var7 = Integer.toString(var2);
            }
            stackIn_37_0 = 91;
            stackIn_38_1 = !(var5 < 0);
            var8Lifetime1 = ResizableModalDialog.measureMenuTextWidth(stackIn_37_0, stackIn_38_1, var7);
            var9Lifetime1 = BinarySubmissionAndPickupResources.field_c - (var8Lifetime1 >> 1);
            if (var5 >= 0) {
              var1_int = var1_int + PendingServerRequest.field_l;
              if (NameSuggestionsPanel.field_F.field_f == var5) {
                stackIn_43_0 = ValidationStatusWidget.field_N;
              } else {
                stackIn_43_0 = StartupAudioAndSamplePlayback.field_c;
              }
              var10 = stackIn_43_0;
              if (var10 != null) {
                var10.drawFrame((PendingScoreSubmission.field_l << 1) + var8Lifetime1, var1_int, RasterAndMixerState.field_d + (ProxyAuthenticationRequiredException.field_b << 1), -PendingScoreSubmission.field_l + var9Lifetime1, 5);
              }
              var1_int = var1_int + ProxyAuthenticationRequiredException.field_b;
            }
            if (var5 < 0) {
              WeightedCacheEntry.field_u.drawString(var7, var9Lifetime1, EmailFormatValidator.field_q + var1_int, var6, -1);
              var1_int = var1_int + MouseWheelInput.field_d;
            } else {
              WidgetTheme.field_c.drawString(var7, var9Lifetime1, PanelTextWidgetRenderer.field_s + var1_int, var6, -1);
              var1_int = var1_int + (RasterAndMixerState.field_d + ProxyAuthenticationRequiredException.field_b + PendingServerRequest.field_l);
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) var1), "rh.N(" + param0 + ')');
        }
    }

    DiskArchiveRequest() {
    }

    final byte[] getData(byte param0) {
        if (this.field_v) {
          throw new RuntimeException();
        }
        if (param0 != 127) {
          return (byte[]) null;
        }
        return this.field_y;
    }

    static {
    }
}
