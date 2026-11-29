/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AccountNameAvailabilityValidator extends TextFieldValidator {
    static String field_n;
    static LoginCredentials field_o;
    private boolean nameAvailable;
    private String checkedName;

    public static void clearDeclaredStaticReferences(byte param0) {
        int var1 = -80 / ((0 - param0) / 46);
        field_n = null;
        field_o = null;
    }

    AccountNameAvailabilityValidator(EditableTextField param0) {
        super(param0);
        this.nameAvailable = false;
    }

    final OverlayAndLoadingStatus getValidationStatus(int param0, String param1) {
        AccountServiceResult var3 = null;
        RuntimeException var3_ref = null;
        CharSequence var4 = null;
        OverlayAndLoadingStatus stackIn_3_0 = null;
        OverlayAndLoadingStatus stackIn_6_0 = null;
        OverlayAndLoadingStatus stackIn_13_0 = null;
        OverlayAndLoadingStatus stackIn_18_0 = null;
        RuntimeException stackIn_21_0 = null;
        StringBuilder stackIn_21_1 = null;
        String stackIn_22_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var4 = (CharSequence) ((Object) param1);
          if (!LeaderboardAndDisplayNameSupport.isValidDisplayNameCandidate(43, var4)) {
            stackIn_3_0 = StartupLogoModels.field_b;
            return stackIn_3_0;
          }
          if (param0 > -106) {
            stackIn_6_0 = (OverlayAndLoadingStatus) null;
            return stackIn_6_0;
          }
          if (!param1.equals(this.checkedName)) {
            var3 = PendingReflectionCheck.pollAccountNameCheck(param1, 63);
            if (var3 != null &&
              null == var3.message) {
              this.checkedName = param1;
              this.nameAvailable = var3.success;
            } else {
              stackIn_13_0 = AsyncRequest.field_t;
              return stackIn_13_0;
            }
          }
          if (this.nameAvailable) {
            stackIn_18_0 = TrackController.field_G;
          } else {
            stackIn_18_0 = StartupLogoModels.field_b;
          }
          return stackIn_18_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_21_0 = var3_ref;
          stackIn_21_1 = new StringBuilder().append("af.F(").append(param0).append(',');
          if (param1 == null) {
            stackIn_22_2 = "null";
          } else {
            stackIn_22_2 = "{...}";
          }
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_21_0), ((StringBuilder) (Object) stackIn_21_1).append(stackIn_22_2).append(')').toString());
        }
    }

    final static void openQuitPage(java.applet.Applet param0, byte param1) {
        try {
          java.net.URL var2 = null;
          RuntimeException stackIn_8_0 = null;
          StringBuilder stackIn_8_1 = null;
          String stackIn_9_2 = null;
          Throwable decompiledCaughtException = null;
          Exception var2_ref = null;
          RuntimeException var2_ref2 = null;
          try {
            if (param1 != -9) {
              return;
            }
            try {
              var2 = new java.net.URL(param0.getCodeBase(), "quit.ws");
              param0.getAppletContext().showDocument(AlternateBase37LoginCredentials.applySessionOverridesToUrl(param0, var2, false), "_top");
            } catch (java.lang.Exception decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var2_ref = (Exception) (Object) decompiledCaughtException;
              var2_ref.printStackTrace();
            }
            return;
          } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var2_ref2 = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_8_0 = var2_ref2;
            stackIn_8_1 = new StringBuilder().append("af.A(");
            if (param0 == null) {
              stackIn_9_2 = "null";
            } else {
              stackIn_9_2 = "{...}";
            }
            throw LevelGrid.toClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param1).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final static void handleGameLoginResult(int param0, int param1, String param2) {
        int var3_int = 0;
        RuntimeException stackIn_25_0 = null;
        StringBuilder stackIn_25_1 = null;
        String stackIn_26_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3 = null;
        try {
          RotarySelectorRenderer.field_k = false;
          TrackAnimationParticle.field_i = false;
          if (GamePacketAndLoginState.field_a != null &&
            GamePacketAndLoginState.field_a.field_E) {
            var3_int = 1;
            if (param1 == 8) {
              if (SavedRasterState.field_o) {
                param2 = GzipDecompressor.field_e;
              } else {
                param2 = GameServiceMode.field_d;
              }
              param1 = 2;
              LevelView.field_y.setAccountAndClearPassword((byte) 114, ChatHistoryUpdates.field_c);
            }
            if (param1 == 10) {
              LeaderboardAndDisplayNameSupport.showDisplayNameSelection(0);
              var3_int = 0;
            }
            if (var3_int != 0) {
              if (TrackAnimationParticle.field_i) {
                param2 = PendingProgressSubmission.substituteIndexedPlaceholders((byte) -73, new String[]{param2}, CameraDepthAndAccountState.field_b);
              }
              if (ArchiveIndex.field_h) {
                param2 = MouseInputHandler.field_a;
              }
              GamePacketAndLoginState.field_a.showResult(param1, param2, -10);
            }
            if (param1 != 256 &&
              10 != param1 &&
              !SavedRasterState.field_o) {
              LevelView.field_y.clearCredentials((byte) 121);
            }
          }
          if (param0 >= -60) {
            field_n = (String) null;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_25_0 = var3;
          stackIn_25_1 = new StringBuilder().append("af.G(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_26_2 = "null";
          } else {
            stackIn_26_2 = "{...}";
          }
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_25_0), ((StringBuilder) (Object) stackIn_25_1).append(stackIn_26_2).append(')').toString());
        }
    }

    final String getValidationMessage(String param0, int param1) {
        String var3 = null;
        RuntimeException var3_ref = null;
        AccountServiceResult var4 = null;
        CharSequence var5 = null;
        String stackIn_2_0 = null;
        String stackIn_15_0 = null;
        String stackIn_17_0 = null;
        RuntimeException stackIn_20_0 = null;
        StringBuilder stackIn_20_1 = null;
        String stackIn_21_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var5 = (CharSequence) ((Object) param0);
          var3 = BufferedCacheFile.getDisplayNameValidationError(-67, var5);
          if (var3 != null) {
            stackIn_2_0 = var3;
            return stackIn_2_0;
          }
          if (!param0.equals(this.checkedName)) {
            var4 = PendingReflectionCheck.pollAccountNameCheck(param0, 63);
            if (var4 == null) {
              return null;
            }
            if (var4.message != null) {
              return null;
            }
            this.checkedName = param0;
            this.nameAvailable = var4.success;
          }
          if (param1 != 426) {
            this.checkedName = (String) null;
          }
          if (this.nameAvailable) {
            stackIn_17_0 = SliderWidget.field_K;
            return stackIn_17_0;
          }
          stackIn_15_0 = IterableNodeHashTable.field_f;
          return stackIn_15_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_20_0 = var3_ref;
          stackIn_20_1 = new StringBuilder().append("af.B(");
          if (param0 == null) {
            stackIn_21_2 = "null";
          } else {
            stackIn_21_2 = "{...}";
          }
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_20_0), ((StringBuilder) (Object) stackIn_20_1).append(stackIn_21_2).append(',').append(param1).append(')').toString());
        }
    }

    final static boolean isAppletStartupMarkerSet(int param0, java.applet.Applet param1) {
        try {
          int var5 = 0;
          String var2 = null;
          String var3 = null;
          String[] var4 = null;
          int var6 = 0;
          int var7 = 0;
          boolean stackIn_19_0 = false;
          RuntimeException stackIn_22_0 = null;
          StringBuilder stackIn_22_1 = null;
          String stackIn_23_2 = null;
          Throwable decompiledCaughtException = null;
          Throwable var2_ref = null;
          RuntimeException var2_ref2 = null;
          var7 = TrackController.field_F ? 1 : 0;
          try {
            if (ResizableModalDialog.field_R) {
              return true;
            }
            if (param0 != 9819) {
              AccountNameAvailabilityValidator.clearDeclaredStaticReferences((byte) 51);
            }
            try {
              var2 = "tuhstatbut";
              var3 = (String) (JavaScriptBridge.callWithoutArguments((byte) -29, "getcookies", param1));
              var4 = DelegatingCanvas.splitStringOnCharacter(var3, ';', (byte) -46);
              for (var5 = 0; var5 < var4.length; var5++) {
                var6 = var4[var5].indexOf('=');
                if (0 <= var6 &&
                  var4[var5].substring(0, var6).trim().equals(var2)) {
                  return true;
                }
              }
            } catch (java.lang.Throwable decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var2_ref = decompiledCaughtException;
            }
            stackIn_19_0 = (param1.getParameter("tuhstatbut") != null);
            return stackIn_19_0;
          } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var2_ref2 = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_22_0 = var2_ref2;
            stackIn_22_1 = new StringBuilder().append("af.D(").append(param0).append(',');
            if (param1 == null) {
              stackIn_23_2 = "null";
            } else {
              stackIn_23_2 = "{...}";
            }
            throw LevelGrid.toClientException((Throwable) ((Object) stackIn_22_0), ((StringBuilder) (Object) stackIn_22_1).append(stackIn_23_2).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final void invalidateCheckedName(boolean param0) {
        if (param0) {
          this.invalidateCheckedName(true);
        }
        this.checkedName = null;
    }

    static {
        field_n = "Highscores";
        field_o = null;
    }
}
