/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class DialogAndOverlayRendering {
    static Sprite field_b;
    static int field_e;
    static DynamicTextParameterType field_d;
    static CoverageBitmapFont field_a;
    static String[] field_c;

    public static void clearStaticReferences(boolean param0) {
        field_d = null;
        field_c = null;
        field_a = null;
        if (param0) {
          return;
        }
        field_b = null;
    }

    final static int handleUpdateConnectionFailure(int param0, int param1) {
        int var3 = Transmogrify.field_A ? 1 : 0;
        DiskArchiveRequest.field_A = 0;
        Bzip2State.field_y = null;
        UsernameLoginCredentials.field_j = null;
        int var2 = RasterClipAndTutorialResources.field_b;
        RasterClipAndTutorialResources.field_b = LanguageLoadingAndAchievementSupport.field_b;
        if (param1 == 51) {
          GameLoadRequest.field_h.field_k = 2;
          LanguageLoadingAndAchievementSupport.field_b = var2;
          GameLoadRequest.field_h.field_p = GameLoadRequest.field_h.field_p + 1;
          if (GameLoadRequest.field_h.field_p < 2) {
            if (GameLoadRequest.field_h.field_p < param0) {
              if (4 > GameLoadRequest.field_h.field_p) {
                return -1;
              }
              return 1;
            }
            if (param1 != 50) {
              if (4 <= GameLoadRequest.field_h.field_p) {
                return 1;
              }
              return -1;
            }
            return 5;
          }
          if (param1 == 51) {
            return 2;
          }
          if (GameLoadRequest.field_h.field_p < param0) {
            if (4 <= GameLoadRequest.field_h.field_p) {
              return 1;
            }
            return -1;
          }
          if (param1 == 50) {
            return 5;
          }
          if (4 <= GameLoadRequest.field_h.field_p) {
            return 1;
          }
          return -1;
        }
        if (param1 == 50) {
          GameLoadRequest.field_h.field_k = 5;
          LanguageLoadingAndAchievementSupport.field_b = var2;
          GameLoadRequest.field_h.field_p = GameLoadRequest.field_h.field_p + 1;
          if (GameLoadRequest.field_h.field_p >= 2) {
            if (param1 != 51) {
              if (GameLoadRequest.field_h.field_p >= param0 &&
                param1 == 50) {
                return 5;
              }
              if (4 <= GameLoadRequest.field_h.field_p) {
                return 1;
              }
              return -1;
            }
            return 2;
          }
          if (GameLoadRequest.field_h.field_p >= param0 &&
            param1 == 50) {
            return 5;
          }
          if (4 <= GameLoadRequest.field_h.field_p) {
            return 1;
          }
          return -1;
        }
        GameLoadRequest.field_h.field_k = 1;
        LanguageLoadingAndAchievementSupport.field_b = var2;
        GameLoadRequest.field_h.field_p = GameLoadRequest.field_h.field_p + 1;
        if (GameLoadRequest.field_h.field_p >= 2) {
          if (param1 != 51) {
            if (GameLoadRequest.field_h.field_p >= param0 &&
              param1 == 50) {
              return 5;
            }
            if (4 <= GameLoadRequest.field_h.field_p) {
              return 1;
            }
            return -1;
          }
          return 2;
        }
        if (GameLoadRequest.field_h.field_p >= param0 &&
          param1 == 50) {
          return 5;
        }
        if (4 <= GameLoadRequest.field_h.field_p) {
          return 1;
        }
        return -1;
    }

    final static void pushRasterState(byte param0) {
        RasterStateSnapshot var1 = null;
        if (param0 > 3) {
          var1 = (RasterStateSnapshot) (LoginCredentials.field_f.removeLast(-9424));
          if (var1 == null) {
            var1 = new RasterStateSnapshot();
          }
          var1.captureRasterState(SoftwareRasterizer.field_g, SoftwareRasterizer.field_b, SoftwareRasterizer.field_f, SoftwareRasterizer.field_d, SoftwareRasterizer.field_c, SoftwareRasterizer.field_e, 6, SoftwareRasterizer.field_h);
          AccountServiceResult.field_c.addLast(var1, -109);
          return;
        }
    }

    final static void drawOverlayPanel(boolean param0) {
        int var1 = GuestPlayConfirmationForm.getOverlayContentWidth(-889);
        int var2 = ReflectionCheckRequest.getOverlayContentHeight((byte) 101);
        NanoFrameTimer.field_i.drawNineSlice(var1 + (SocketArchiveNetworkClient.field_y << 1), ActionButtonRenderer.field_u - FullscreenFocusCanvas.field_b, -SocketArchiveNetworkClient.field_y + SoundPlaybackAndDrawingState.field_b, (byte) 110, (FullscreenFocusCanvas.field_b << 1) + var2);
        OverlayTextAndLoginSupport.drawOverlayRows((byte) 8);
        if (!param0) {
          return;
        }
        field_e = 33;
    }

    static {
        field_e = -1;
        field_c = new String[]{null, "to discard it and<nbsp>continue.", "to discard it and<nbsp>continue.", "to discard them and<nbsp>continue.", "to discard them and<nbsp>continue.", "to discard them and<nbsp>continue.", "to discard them and<nbsp>continue.", "to discard them and<nbsp>continue."};
        field_d = new DynamicTextParameterType(1, 2, 2, 0);
    }
}
