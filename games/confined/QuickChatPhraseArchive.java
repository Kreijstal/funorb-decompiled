/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class QuickChatPhraseArchive {
    static MeshData[] field_c;
    private WeightedObjectCache field_d;
    private ResourceArchive field_a;
    private ResourceArchive field_b;

    final static void notifyBrowserOfResize(int param0, boolean param1) {
        try {
          Throwable decompiledCaughtException = null;
          Throwable var2 = null;
          try {
            JavaScriptBridge.callWithArguments((byte) 53, "resizing", EmailLoginCredentials.getActiveApplet(param1), new Object[]{new Integer(param0)});
          } catch (java.lang.Throwable decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var2 = decompiledCaughtException;
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final static void updateStartupLogoMeshRotation(int param0, int param1) {
        int var2;
        int var3;
        int var4;
        int var5;
        int var6;
        int var7;
        int var3Lifetime1;
        int var5Lifetime1;
        int var5Lifetime2;
        int var5Lifetime3;
        int var6Lifetime1;
        int var6Lifetime2;
        int var6Lifetime3;
        var7 = Confined.field_J ? 1 : 0;
        var2 = -5 / ((-36 - param1) / 52);
        var3 = 0;
        var4 = GuestPlayConfirmationForm.field_H;
        if (var4 < 5) {
          var3 = var4 * var4 * 8192 / 1100;
          var5 = 1;
          var6 = 0;
          if (param0 == 1) {
            var6 = 1;
          }
          if (param0 == 3) {
            var5 = -1;
          }
          if (param0 == 4) {
            var5 = 1;
            var6 = 1;
          }
          if (param0 == 5) {
            var5 = -1;
            var6 = 1;
          }
          if (6 == param0) {
            var5 = 1;
            var6 = -1;
          }
          if (7 == param0) {
            var5 = -1;
            var6 = -1;
          } else {
            if (8 == param0) {
              var5 = -1;
              var6 = -1;
            }
          }
          if (11 == param0) {
            var5 = -1;
          }
          if (12 == param0) {
            var6 = -1;
            var5 = -1;
          }
          if (param0 == 13) {
            var6 = -1;
            var5 = 1;
          }
          if (param0 == 14) {
            var6 = 1;
            var5 = -1;
          }
          if (15 == param0) {
            var5 = 1;
            var6 = 1;
          }
          ProgressMarkerRequest.field_m = UiWidget.createPitchYawTransform(var3 * var5, (byte) 122, var3 * var6);
          return;
        }
        if (var4 < 105) {
          var3 = (-40960 + var4 * 16384) / 220;
          var5Lifetime1 = 1;
          var6Lifetime1 = 0;
          if (param0 == 1) {
            var6Lifetime1 = 1;
          }
          if (param0 == 3) {
            var5Lifetime1 = -1;
          }
          if (param0 == 4) {
            var5Lifetime1 = 1;
            var6Lifetime1 = 1;
          }
          if (param0 == 5) {
            var5Lifetime1 = -1;
            var6Lifetime1 = 1;
          }
          if (6 == param0) {
            var5Lifetime1 = 1;
            var6Lifetime1 = -1;
          }
          if (7 == param0) {
            var5Lifetime1 = -1;
            var6Lifetime1 = -1;
          } else {
            if (8 == param0) {
              var5Lifetime1 = -1;
              var6Lifetime1 = -1;
            }
          }
          if (11 == param0) {
            var5Lifetime1 = -1;
          }
          if (12 == param0) {
            var6Lifetime1 = -1;
            var5Lifetime1 = -1;
          }
          if (param0 == 13) {
            var6Lifetime1 = -1;
            var5Lifetime1 = 1;
          }
          if (param0 == 14) {
            var6Lifetime1 = 1;
            var5Lifetime1 = -1;
          }
          if (15 == param0) {
            var5Lifetime1 = 1;
            var6Lifetime1 = 1;
          }
          ProgressMarkerRequest.field_m = UiWidget.createPitchYawTransform(var3 * var5Lifetime1, (byte) 122, var3 * var6Lifetime1);
          return;
        }
        if (var4 >= 120) {
          var5Lifetime2 = 1;
          var6Lifetime2 = 0;
          if (param0 == 1) {
            var6Lifetime2 = 1;
          }
          if (param0 == 3) {
            var5Lifetime2 = -1;
          }
          if (param0 == 4) {
            var5Lifetime2 = 1;
            var6Lifetime2 = 1;
          }
          if (param0 == 5) {
            var5Lifetime2 = -1;
            var6Lifetime2 = 1;
          }
          if (6 == param0) {
            var5Lifetime2 = 1;
            var6Lifetime2 = -1;
          }
          if (7 == param0) {
            var5Lifetime2 = -1;
            var6Lifetime2 = -1;
          } else {
            if (8 == param0) {
              var5Lifetime2 = -1;
              var6Lifetime2 = -1;
            }
          }
          if (11 == param0) {
            var5Lifetime2 = -1;
          }
          if (12 == param0) {
            var6Lifetime2 = -1;
            var5Lifetime2 = -1;
          }
          if (param0 == 13) {
            var6Lifetime2 = -1;
            var5Lifetime2 = 1;
          }
          if (param0 == 14) {
            var6Lifetime2 = 1;
            var5Lifetime2 = -1;
          }
          if (15 == param0) {
            var5Lifetime2 = 1;
            var6Lifetime2 = 1;
          }
          ProgressMarkerRequest.field_m = UiWidget.createPitchYawTransform(var3 * var5Lifetime2, (byte) 122, var3 * var6Lifetime2);
          return;
        }
        var4 = -var4 + 120;
        var3Lifetime1 = -(8192 * (var4 * var4) / 3300) + 8192;
        var5Lifetime3 = 1;
        var6Lifetime3 = 0;
        if (param0 == 1) {
          var6Lifetime3 = 1;
        }
        if (param0 == 3) {
          var5Lifetime3 = -1;
        }
        if (param0 == 4) {
          var5Lifetime3 = 1;
          var6Lifetime3 = 1;
        }
        if (param0 == 5) {
          var5Lifetime3 = -1;
          var6Lifetime3 = 1;
        }
        if (6 == param0) {
          var5Lifetime3 = 1;
          var6Lifetime3 = -1;
        }
        if (7 == param0) {
          var5Lifetime3 = -1;
          var6Lifetime3 = -1;
        } else {
          if (8 == param0) {
            var5Lifetime3 = -1;
            var6Lifetime3 = -1;
          }
        }
        if (11 == param0) {
          var5Lifetime3 = -1;
        }
        if (12 == param0) {
          var6Lifetime3 = -1;
          var5Lifetime3 = -1;
        }
        if (param0 == 13) {
          var6Lifetime3 = -1;
          var5Lifetime3 = 1;
        }
        if (param0 == 14) {
          var6Lifetime3 = 1;
          var5Lifetime3 = -1;
        }
        if (15 == param0) {
          var5Lifetime3 = 1;
          var6Lifetime3 = 1;
        }
        ProgressMarkerRequest.field_m = UiWidget.createPitchYawTransform(var3Lifetime1 * var5Lifetime3, (byte) 122, var3Lifetime1 * var6Lifetime3);
        return;
    }

    final QuickChatPhraseDefinition getPhrase(int param0, int param1) {
        byte[] var4 = null;
        QuickChatPhraseDefinition var3 = (QuickChatPhraseDefinition) (this.field_d.get(param0 ^ param0, (long)param1));
        if (var3 != null) {
          return var3;
        }
        if (param1 < 32768) {
          var4 = this.field_a.getFile((byte) -2, 1, param1);
        } else {
          var4 = this.field_b.getFile((byte) -2, 1, 32767 & param1);
        }
        var3 = new QuickChatPhraseDefinition();
        if (var4 != null) {
          var3.decodePhraseDefinition(-119, new PacketBuffer(var4));
        }
        if (param1 >= 32768) {
          var3.markExtendedPhraseLinks(0);
        }
        this.field_d.put((byte) -2, (long)param1, var3);
        return var3;
    }

    final static void initializeAccountDialogs(byte param0) {
        KeyboardInput.field_d = DisplayMode.getSharedUiTheme(4314);
        TunnelCamera.field_Z = new ModalDialogHost();
        if (param0 <= -29) {
          GrowableIntArray.showLoginDialog(-106, true, true);
          return;
        }
        QuickChatPhraseArchive.clearStaticReferences(54);
        GrowableIntArray.showLoginDialog(-106, true, true);
    }

    final static int alignLengthToEightBytes(byte param0, int param1) {
        int var2 = 0;
        int var4 = -29 / ((param0 - 87) / 36);
        if ((param1 & 7) != 0) {
          var2 = 8 - (7 & param1);
        }
        int var3 = param1 + var2;
        return var3;
    }

    final static RgbSprite buildFirstDecodedRgbSprite(int param0) {
        int var4_int = 0;
        RgbSprite var4 = null;
        int var5 = Confined.field_J ? 1 : 0;
        int var1 = TextLineMetrics.field_f[0] * InteractiveWidget.field_I[0];
        byte[] var2 = AccountReconnectAndClientResources.field_f[0];
        int[] var3 = new int[var1];
        for (var4_int = 0; var1 > var4_int; var4_int++) {
          var3[var4_int] = AchievementUnlockEvent.field_p[EmailValidationError.bitwiseAnd(255, (int) var2[var4_int])];
        }
        if (param0 == 255) {
          var4 = new RgbSprite(IndexedSpriteLoader.field_a, LoginCredentials.field_e, DualLinkNode.field_p[0], SkeletalAnimationRig.field_r[0], InteractiveWidget.field_I[0], TextLineMetrics.field_f[0], var3);
          StageDirector.clearIndexedSpriteDecodeBuffers(false);
          return var4;
        }
        return (RgbSprite) null;
    }

    public static void clearStaticReferences(int param0) {
        if (param0 >= -72) {
          return;
        }
        field_c = null;
    }

    private QuickChatPhraseArchive() throws Throwable {
        throw new Error();
    }

    static {
        field_c = new MeshData[13];
    }
}
