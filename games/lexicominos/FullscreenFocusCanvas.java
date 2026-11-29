/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class FullscreenFocusCanvas extends java.awt.Canvas implements java.awt.event.FocusListener {
    volatile boolean focusLost;
    static BitmapFont field_c;
    static byte[] field_a;
    java.awt.Frame fullscreenFrame;

    final static void drawStartupLogoSequence(int param0, int param1, int param2) {
        int var3;
        int var4;
        int var5;
        int var6;
        int var7;
        int var8;
        int var6Lifetime1;
        int var6Lifetime2;
        int var6Lifetime3;
        int var7Lifetime1;
        int var7Lifetime2;
        int var7Lifetime3;
        int var7Lifetime4;
        int var7Lifetime5;
        int var7Lifetime6;
        int var7Lifetime7;
        int var6Lifetime4;
        int var7Lifetime8;
        int var6Lifetime1Lifetime1;
        int var7Lifetime1Lifetime1;
        int var7Lifetime4Lifetime1;
        int var7Lifetime9;
        var8 = Lexicominos.field_L ? 1 : 0;
        if (0 > PendingIntArrayQuery.field_k) {
          return;
        }
        var3 = -135 + param0;
        var4 = -35 + param2;
        var5 = 256;
        if (PendingIntArrayQuery.field_k < 75) {
          var5 = (PendingIntArrayQuery.field_k << 8) / 75;
        }
        if (PendingIntArrayQuery.field_k > 200) {
          var5 = (250 - PendingIntArrayQuery.field_k << 8) / 50;
        }
        ClientRuntimeException.pushSpriteRasterTarget(BufferedRandomAccessFile.field_d, param1 ^ 144);
        MeshRasterState.syncViewportToRasterClip();
        SoftwareRasterizer.clearRaster();
        StartupLogoRenderer.drawStartupLogoMeshes(0);
        if (var5 < 256) {
          SoftwareRasterizer.fillRectangleAlpha(0, 0, SoftwareRasterizer.field_f, SoftwareRasterizer.field_a, 0, -var5 + 256);
          ReflectionCheckRequest.popRasterState(param1 ^ -22835);
          if (param1 <= PendingIntArrayQuery.field_k) {
            PendingHighScoreSubmission.field_n.drawWithOpacity(var3 + 15, var4 + 10, var5);
          } else {
            BufferedRandomAccessFile.field_d.drawHalfSize(var3, var4);
          }
          var6 = PendingIntArrayQuery.field_k - 125;
          if (var6 > 0) {
            if (var6 >= 50) {
              var6 = PendingIntArrayQuery.field_k - 140;
              if (var6 > 0) {
                var7 = 256;
                if (var6 < 20) {
                  var7 = 256 * var6 / 20;
                }
                ConfirmedEmailAvailabilityValidator.field_m.drawWithOpacity(var3 + 15, var4 + 10, var5 * var7 >> 8);
              }
              return;
            }
            if (var6 >= 20) {
              if (30 > var6) {
                StartupLogoSprite.field_a.drawAdditive(var3, var4, 256);
              } else {
                var7Lifetime9 = 256 * (50 - var6) / 20;
                StartupLogoSprite.field_a.drawAdditive(var3, var4, var7Lifetime9);
              }
            } else {
              var7Lifetime9 = var6 * 256 / 20;
              StartupLogoSprite.field_a.drawAdditive(var3, var4, var7Lifetime9);
            }
          }
          var6Lifetime4 = PendingIntArrayQuery.field_k - 140;
          if (var6Lifetime4 > 0) {
            var7Lifetime8 = 256;
            if (var6Lifetime4 < 20) {
              var7Lifetime8 = 256 * var6Lifetime4 / 20;
            }
            ConfirmedEmailAvailabilityValidator.field_m.drawWithOpacity(var3 + 15, var4 + 10, var5 * var7Lifetime8 >> 8);
          }
          return;
        }
        ReflectionCheckRequest.popRasterState(param1 ^ -22835);
        if (param1 > PendingIntArrayQuery.field_k) {
          BufferedRandomAccessFile.field_d.drawHalfSize(var3, var4);
          var6Lifetime1 = PendingIntArrayQuery.field_k - 125;
          if (var6Lifetime1 > 0 &&
            var6Lifetime1 < 50) {
            if (var6Lifetime1 >= 20) {
              if (30 > var6Lifetime1) {
                StartupLogoSprite.field_a.drawAdditive(var3, var4, 256);
              } else {
                var7Lifetime1 = 256 * (50 - var6Lifetime1) / 20;
                StartupLogoSprite.field_a.drawAdditive(var3, var4, var7Lifetime1);
              }
            } else {
              var7Lifetime1 = var6Lifetime1 * 256 / 20;
              StartupLogoSprite.field_a.drawAdditive(var3, var4, var7Lifetime1);
            }
          }
          var6Lifetime1Lifetime1 = PendingIntArrayQuery.field_k - 140;
          if (var6Lifetime1Lifetime1 > 0) {
            var7Lifetime1Lifetime1 = 256;
            if (var6Lifetime1Lifetime1 < 20) {
              var7Lifetime1Lifetime1 = 256 * var6Lifetime1Lifetime1 / 20;
            }
            ConfirmedEmailAvailabilityValidator.field_m.drawWithOpacity(var3 + 15, var4 + 10, var5 * var7Lifetime1Lifetime1 >> 8);
          }
          return;
        }
        PendingHighScoreSubmission.field_n.drawWithOpacity(var3 + 15, var4 + 10, var5);
        var6Lifetime2 = PendingIntArrayQuery.field_k - 125;
        if (var6Lifetime2 <= 0) {
          var6Lifetime2 = PendingIntArrayQuery.field_k - 140;
          if (var6Lifetime2 > 0) {
            var7Lifetime2 = 256;
            if (var6Lifetime2 < 20) {
              var7Lifetime2 = 256 * var6Lifetime2 / 20;
            }
            ConfirmedEmailAvailabilityValidator.field_m.drawWithOpacity(var3 + 15, var4 + 10, var5 * var7Lifetime2 >> 8);
          }
          return;
        }
        if (var6Lifetime2 >= 50) {
          var6Lifetime2 = PendingIntArrayQuery.field_k - 140;
          if (var6Lifetime2 > 0) {
            var7Lifetime3 = 256;
            if (var6Lifetime2 < 20) {
              var7Lifetime3 = 256 * var6Lifetime2 / 20;
            }
            ConfirmedEmailAvailabilityValidator.field_m.drawWithOpacity(var3 + 15, var4 + 10, var5 * var7Lifetime3 >> 8);
          }
          return;
        }
        if (var6Lifetime2 < 20) {
          var7Lifetime4 = var6Lifetime2 * 256 / 20;
          StartupLogoSprite.field_a.drawAdditive(var3, var4, var7Lifetime4);
          var6Lifetime2 = PendingIntArrayQuery.field_k - 140;
          if (var6Lifetime2 > 0) {
            var7Lifetime4Lifetime1 = 256;
            if (var6Lifetime2 < 20) {
              var7Lifetime4Lifetime1 = 256 * var6Lifetime2 / 20;
            }
            ConfirmedEmailAvailabilityValidator.field_m.drawWithOpacity(var3 + 15, var4 + 10, var5 * var7Lifetime4Lifetime1 >> 8);
          }
          return;
        }
        if (30 > var6Lifetime2) {
          StartupLogoSprite.field_a.drawAdditive(var3, var4, 256);
          var6Lifetime2 = PendingIntArrayQuery.field_k - 140;
          if (var6Lifetime2 > 0) {
            var7Lifetime5 = 256;
            if (var6Lifetime2 < 20) {
              var7Lifetime5 = 256 * var6Lifetime2 / 20;
            }
            ConfirmedEmailAvailabilityValidator.field_m.drawWithOpacity(var3 + 15, var4 + 10, var5 * var7Lifetime5 >> 8);
          }
          return;
        }
        var7Lifetime6 = 256 * (50 - var6Lifetime2) / 20;
        StartupLogoSprite.field_a.drawAdditive(var3, var4, var7Lifetime6);
        var6Lifetime3 = PendingIntArrayQuery.field_k - 140;
        if (var6Lifetime3 > 0) {
          var7Lifetime7 = 256;
          if (var6Lifetime3 < 20) {
            var7Lifetime7 = 256 * var6Lifetime3 / 20;
          }
          ConfirmedEmailAvailabilityValidator.field_m.drawWithOpacity(var3 + 15, var4 + 10, var5 * var7Lifetime7 >> 8);
        }
        return;
    }

    public static void clearFullscreenCanvasSupportReferences(int param0) {
        field_a = null;
        if (param0 != 20) {
          FullscreenFocusCanvas.isGameOverlayOpen(0);
          field_c = null;
          return;
        }
        field_c = null;
    }

    final void exitFullscreen(boolean param0, PlatformTaskDispatcher param1) {
        try {
          DualLinkNode.exitFullscreenFrame(param1, 15232, this.fullscreenFrame);
          if (param0) {
            this.fullscreenFrame = (java.awt.Frame) null;
          }
        } catch (RuntimeException runtimeException) {
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) runtimeException), "ra.D(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    public final void focusGained(java.awt.event.FocusEvent param0) {
    }

    public final void update(java.awt.Graphics param0) {
    }

    final static void addRankingRow(int param0, int param1, int param2, int param3, int param4, int param5) {
        int stackIn_7_0 = 0;
        int stackIn_23_0 = 0;
        int var6;
        int var7;
        int var6Lifetime1;
        int var7Lifetime1;
        PayloadRequestWriter.field_d[AlternateBase37LoginCredentials.field_o] = param4;
        LitMeshRenderer.field_a[AlternateBase37LoginCredentials.field_o] = AlternateBase37LoginCredentials.field_o;
        DisplayMode.field_g[AlternateBase37LoginCredentials.field_o] = param2;
        if (DialogTransitionPhase.field_a >= param2) {
          if (param2 < DisplayNameSelectionPanel.field_D) {
            TextLayout.field_d = param2;
          }
          DropTargetWidgetContainer.field_D[AlternateBase37LoginCredentials.field_o] = param5;
          FullscreenNoticeType.field_a[AlternateBase37LoginCredentials.field_o] = param0;
          MidiPcmStream.field_N[AlternateBase37LoginCredentials.field_o] = param3;
          var6 = param3 + (param0 + param5);
          if (param1 == var6) {
            stackIn_23_0 = 0;
          } else {
            stackIn_23_0 = 1000 * param5 / var6;
          }
          var7 = stackIn_23_0;
          WordBoardDictionary.field_j[AlternateBase37LoginCredentials.field_o] = var7;
          if (TextLayout.field_d > var7) {
            TextLayout.field_d = var7;
          }
          if (var7 > DropTargetWidgetContainer.field_G) {
            DropTargetWidgetContainer.field_G = var7;
          }
          AlternateBase37LoginCredentials.field_o = AlternateBase37LoginCredentials.field_o + 1;
          return;
        }
        DropTargetWidgetContainer.field_G = param2;
        if (param2 < DisplayNameSelectionPanel.field_D) {
          TextLayout.field_d = param2;
        }
        DropTargetWidgetContainer.field_D[AlternateBase37LoginCredentials.field_o] = param5;
        FullscreenNoticeType.field_a[AlternateBase37LoginCredentials.field_o] = param0;
        MidiPcmStream.field_N[AlternateBase37LoginCredentials.field_o] = param3;
        var6Lifetime1 = param3 + (param0 + param5);
        if (param1 == var6Lifetime1) {
          stackIn_7_0 = 0;
        } else {
          stackIn_7_0 = 1000 * param5 / var6Lifetime1;
        }
        var7Lifetime1 = stackIn_7_0;
        WordBoardDictionary.field_j[AlternateBase37LoginCredentials.field_o] = var7Lifetime1;
        if (TextLayout.field_d > var7Lifetime1) {
          TextLayout.field_d = var7Lifetime1;
        }
        if (var7Lifetime1 > DropTargetWidgetContainer.field_G) {
          DropTargetWidgetContainer.field_G = var7Lifetime1;
        }
        AlternateBase37LoginCredentials.field_o = AlternateBase37LoginCredentials.field_o + 1;
    }

    final static boolean isGameOverlayOpen(int param0) {
        if (param0 != -17977) {
          field_c = (BitmapFont) null;
          return FieldValidationState.field_e;
        }
        return FieldValidationState.field_e;
    }

    public final void focusLost(java.awt.event.FocusEvent param0) {
        try {
          this.focusLost = true;
        } catch (RuntimeException runtimeException) {
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) runtimeException), "ra.focusLost(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    public final void paint(java.awt.Graphics param0) {
    }

    FullscreenFocusCanvas() {
    }

    static {
        field_a = new byte[520];
    }
}
