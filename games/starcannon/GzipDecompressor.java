/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class GzipDecompressor {
    static Random field_c;
    static String field_e;
    static String field_d;
    static String field_a;
    private java.util.zip.Inflater field_b;

    final static void drawStartupLogoMeshes(int param0) {
        int var15 = 0;
        int var17_int = 0;
        int var18 = 0;
        int var1_int = 0;
        int[] var2 = null;
        int var3 = 0;
        MeshVertexData var4_ref_lb = null;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10_int = 0;
        double var10 = 0.0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        int var16 = 0;
        MeshVertexData var17 = null;
        int var19 = 0;
        int[] var20 = null;
        int[] var21 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        int var3Lifetime1;
        int var5Lifetime1;
        int var6Lifetime1;
        int var7Lifetime1;
        int var8Lifetime1;
        int var9Lifetime1;
        double var10Lifetime1;
        int var12Lifetime1;
        int var13Lifetime1;
        var19 = StarCannon.field_A;
        try {
          ChatRecordAndNameSuggestionText.field_l = new int[]{0, 0, -8144, 65536, 0, 0, 0, -65536, 0, 0, 0, 65536};
          if (param0 != -1196777214) {
            return;
          }
          var1_int = SliderTrackRenderer.field_g.length;
          var21 = new int[var1_int];
          var20 = var21;
          var2 = var20;
          for (var3 = 0; var3 < var1_int; var3++) {
            var4_ref_lb = SliderTrackRenderer.field_g[var3];
            var4_ref_lb.ensureBounds((byte) -3);
            RegistrationAndArchiveErrorText.updateLogoRotationTransform(var3, 8710);
            var5 = var4_ref_lb.field_p + var4_ref_lb.field_M >> 1;
            var6 = var4_ref_lb.field_w + var4_ref_lb.field_F >> 1;
            var7 = var4_ref_lb.field_k + var4_ref_lb.field_v >> 1;
            var8 = ChatRecordAndNameSuggestionText.field_l[9] >> 2;
            var9 = ChatRecordAndNameSuggestionText.field_l[10] >> 2;
            var10_int = ChatRecordAndNameSuggestionText.field_l[11] >> 2;
            var11 = var10_int * PowerupGuideAndOverlaySupport.field_d[5] + (var9 * PowerupGuideAndOverlaySupport.field_d[4] + var8 * PowerupGuideAndOverlaySupport.field_d[3]) >> 14;
            var12 = var10_int * PowerupGuideAndOverlaySupport.field_d[8] + (PowerupGuideAndOverlaySupport.field_d[7] * var9 + var8 * PowerupGuideAndOverlaySupport.field_d[6]) >> 14;
            var13 = PowerupGuideAndOverlaySupport.field_d[11] * var10_int + (var8 * PowerupGuideAndOverlaySupport.field_d[9] + var9 * PowerupGuideAndOverlaySupport.field_d[10]) >> 14;
            var2[var3] = var5 * var11 + var6 * var12 + var7 * var13 >> 16;
          }
          var3Lifetime1 = ChatRecordAndNameSuggestionText.field_l[9] >> 8;
          var4 = ChatRecordAndNameSuggestionText.field_l[10] >> 8;
          var5Lifetime1 = ChatRecordAndNameSuggestionText.field_l[11] >> 8;
          var6Lifetime1 = AccountValidationResult.field_h << 4;
          var7Lifetime1 = 0;
          var8Lifetime1 = TextFieldValidator.sampleFixedPointSine(var6Lifetime1, (byte) -112) >> 8;
          var9Lifetime1 = ResourceArchive.cosineFixed16(var6Lifetime1, param0 ^ -1196777089) >> 8;
          if (AgeAndAchievementMenuResources.field_d != -1 &&
            PowerupGuideAndOverlaySupport.field_c != -1) {
            var9Lifetime1 = -128;
            var8Lifetime1 = 240 - PowerupGuideAndOverlaySupport.field_c;
            var7Lifetime1 = -320 + AgeAndAchievementMenuResources.field_d;
          }
          var10 = 256.0 / Math.sqrt((double)(var7Lifetime1 * var7Lifetime1 + var8Lifetime1 * var8Lifetime1 + var9Lifetime1 * var9Lifetime1));
          var9Lifetime1 = (int)((double)var9Lifetime1 * var10);
          var8Lifetime1 = (int)((double)var8Lifetime1 * var10);
          var7Lifetime1 = (int)((double)var7Lifetime1 * var10);
          var12Lifetime1 = -var3Lifetime1 + var7Lifetime1;
          var13Lifetime1 = var8Lifetime1 - var4;
          var14 = -var5Lifetime1 + var9Lifetime1;
          var10Lifetime1 = 256.0 / Math.sqrt((double)(var13Lifetime1 * var13Lifetime1 + var12Lifetime1 * var12Lifetime1 + var14 * var14));
          var13Lifetime1 = (int)((double)var13Lifetime1 * var10Lifetime1);
          var14 = (int)((double)var14 * var10Lifetime1);
          var12Lifetime1 = (int)((double)var12Lifetime1 * var10Lifetime1);
          for (var15 = 0; SliderTrackRenderer.field_g.length > var15; var15++) {
            var16 = 0;
            for (var17_int = 1; SliderTrackRenderer.field_g.length > var17_int; var17_int++) {
              if (var21[var16] < var21[var17_int]) {
                var16 = var17_int;
              }
            }
            var21[var16] = -2147483648;
            var17 = SliderTrackRenderer.field_g[var16];
            RegistrationAndArchiveErrorText.updateLogoRotationTransform(var16, 8710);
            for (var18 = 0; var18 < 3; var18++) {
              PowerupGuideAndOverlaySupport.field_d[var18] = PowerupGuideAndOverlaySupport.field_d[var18] + PcmOutputWorker.field_h[var15][var18];
            }
            FullscreenNoticeResources.projectMeshAndBucketFaces(false, false, 88, PowerupGuideAndOverlaySupport.field_d, var17, ChatRecordAndNameSuggestionText.field_l, true);
            CommonUiAndMeshRenderingSupport.drawLitMeshFaces(var9Lifetime1, param0 ^ -1196711933, var12Lifetime1, var17, var14, var8Lifetime1, var7Lifetime1, var13Lifetime1);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) var1), "nc.F(" + param0 + ')');
        }
    }

    public GzipDecompressor() {
        this(-1, 1000000, 1000000);
    }

    final static IndexedSprite copyIndexedSpriteWithPalette(byte param0, IndexedSprite param1, int[] param2) {
        IndexedSprite var3 = null;
        RuntimeException var3_ref = null;
        IndexedSprite stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var3 = new IndexedSprite(0, 0, 0);
          var3.field_b = param1.field_b;
          var3.field_k = param1.field_k;
          var3.field_m = param2;
          var3.field_g = param1.field_g;
          if (param0 >= -60) {
            GzipDecompressor.updateMembershipSlides(false, -94);
          }
          var3.field_e = param1.field_e;
          var3.field_f = param1.field_f;
          var3.field_h = param1.field_h;
          var3.field_n = param1.field_n;
          stackIn_3_0 = var3;
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_6_0 = var3_ref;
          stackIn_6_1 = new StringBuilder().append("nc.D(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          stackIn_9_1 = ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',');
          if (param2 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(')').toString());
        }
    }

    final void decompress(PacketBuffer param0, boolean param1, byte[] param2) {
        try {
          Exception exception = null;
          RuntimeException runtimeException = null;
          RuntimeException stackIn_15_0 = null;
          StringBuilder stackIn_15_1 = null;
          String stackIn_16_2 = null;
          StringBuilder stackIn_18_1 = null;
          String stackIn_19_2 = null;
          Throwable decompiledCaughtException = null;
          try {
            if (param0.payload[param0.position] == 31 &&
              -117 == param0.payload[1 + param0.position]) {
              if (null == this.field_b) {
                this.field_b = new java.util.zip.Inflater(true);
              }
              try {
                this.field_b.setInput(param0.payload, 10 + param0.position, -10 + (-param0.position - (8 - param0.payload.length)));
                this.field_b.inflate(param2);
                if (!param1) {
                  field_a = (String) null;
                }
              } catch (java.lang.Exception decompiledCaughtParameter0) {
                decompiledCaughtException = decompiledCaughtParameter0;
                exception = (Exception) (Object) decompiledCaughtException;
                this.field_b.reset();
                throw new RuntimeException("");
              }
              this.field_b.reset();
              return;
            }
            throw new RuntimeException("");
          } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            runtimeException = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_15_0 = runtimeException;
            stackIn_15_1 = new StringBuilder().append("nc.C(");
            if (param0 == null) {
              stackIn_16_2 = "null";
            } else {
              stackIn_16_2 = "{...}";
            }
            stackIn_18_1 = ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',').append(param1).append(',');
            if (param2 == null) {
              stackIn_19_2 = "null";
            } else {
              stackIn_19_2 = "{...}";
            }
            throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final static int updateMembershipSlides(boolean param0, int param1) {
        int stackIn_62_0 = 0;
        int stackIn_66_0 = 0;
        int stackIn_73_0 = 0;
        int stackIn_77_0 = 0;
        int stackIn_81_0 = 0;
        int stackIn_83_0 = 0;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        var5 = StarCannon.field_A;
        try {
          PcmOutputWorker.field_f = PcmOutputWorker.field_f + 65536;
          while (Bzip2State.multiplyFixed16(PcmOutputWorker.field_f, ByteStorage.field_e, (byte) -117) >= 65536) {
            Bzip2State.field_a = Bzip2State.field_a + 1;
            PcmOutputWorker.field_f = PcmOutputWorker.field_f - ByteStorage.field_e;
          }
          var2_int = -1;
          if (FullscreenAndMenuSpriteState.field_d == null) {
            if (null != ValidationStatusWidget.field_I) {
              var2_int = ValidationStatusWidget.field_I.length;
            }
          } else {
            var2_int = FullscreenAndMenuSpriteState.field_d.length;
          }
          if (param1 != ~var2_int) {
            boolean decompiledFrameRemainder0 = true;
            if (IntrusiveDeque.field_a < ByteStorage.field_c) {
              IntrusiveDeque.field_a = IntrusiveDeque.field_a + 1;
              if (ByteStorage.field_a < IntrusiveDeque.field_a && (null == FullscreenAndMenuSpriteState.field_d ||
                null == FullscreenAndMenuSpriteState.field_d[NetworkGameClient.field_o])) {
                IntrusiveDeque.field_a = IntrusiveDeque.field_a - 1;
                decompiledFrameRemainder0 = false;
              }
              else {
                if (ByteStorage.field_c <= IntrusiveDeque.field_a &&
                  null == FullscreenAndMenuSpriteState.field_d[(NetworkGameClient.field_o + 1) % var2_int]) {
                  IntrusiveDeque.field_a = IntrusiveDeque.field_a - 1;
                }
              }
            }
            if (IntrusiveDeque.field_a >= ByteStorage.field_c) {
              UsernameLoginCredentials.field_i = NetworkGameClient.field_o;
              IntrusiveDeque.field_a = IntrusiveDeque.field_a - ByteStorage.field_c;
              if (PasswordValidator.field_j) {
                NetworkGameClient.field_o = NetworkGameClient.field_o + 1;
                if (var2_int <= NetworkGameClient.field_o) {
                  NetworkGameClient.field_o = NetworkGameClient.field_o - var2_int;
                }
              } else {
                NetworkGameClient.field_o = NetworkGameClient.field_o - 1;
                if (0 > NetworkGameClient.field_o) {
                  NetworkGameClient.field_o = NetworkGameClient.field_o + var2_int;
                }
              }
            }
            if (IntrusiveDeque.field_a > ByteStorage.field_a) {
              PasswordValidator.field_j = true;
            }
          }
          if (AccountCreationPhaseAndText.field_b != null) {
            var3 = -(AccountCreationPhaseAndText.field_b.field_q / 2) + 357;
            var4 = 0;
            if (LoginDialogAndElapsedTime.field_a != 0 &&
              var3 < ResizableModalDialog.field_Q &&
              AccountCreationPhaseAndText.field_b.field_v + var3 > ResizableModalDialog.field_Q) {
              if (269 - AccountCreationPhaseAndText.field_b.field_u < LoginPanel.field_B &&
                LoginPanel.field_B < 269) {
                PasswordValidator.field_j = false;
                var4 = 1;
                IntrusiveDeque.field_a = ByteStorage.field_c;
              }
              if (LoginPanel.field_B > 586 &&
                LoginPanel.field_B < 586 + AccountCreationPhaseAndText.field_b.field_u) {
                PasswordValidator.field_j = true;
                IntrusiveDeque.field_a = ByteStorage.field_c;
                var4 = 1;
              }
            }
            if (var4 == 0 &&
              ByteStorage.field_a < IntrusiveDeque.field_a &&
              var3 < PowerupGuideAndOverlaySupport.field_c &&
              PowerupGuideAndOverlaySupport.field_c < var3 + AccountCreationPhaseAndText.field_b.field_v) {
              if (269 - AccountCreationPhaseAndText.field_b.field_u < AgeAndAchievementMenuResources.field_d &&
                269 > AgeAndAchievementMenuResources.field_d) {
                IntrusiveDeque.field_a = ByteStorage.field_a;
              }
              if (AgeAndAchievementMenuResources.field_d > 586 &&
                586 + AccountCreationPhaseAndText.field_b.field_u > AgeAndAchievementMenuResources.field_d) {
                IntrusiveDeque.field_a = ByteStorage.field_a;
              }
            }
          }
          if (param0) {
            EventQueueAndGameDataSupport.field_a.updatePointerSelection(BufferedRandomAccessFile.findMembershipSlideshowActionAt(LoginPanel.field_B, ResizableModalDialog.field_Q, true), BufferedRandomAccessFile.findMembershipSlideshowActionAt(AgeAndAchievementMenuResources.field_d, PowerupGuideAndOverlaySupport.field_c, true), -104);
            if (EventQueueAndGameDataSupport.field_a.isClickOrConfirmRequested(0)) {
              if (EventQueueAndGameDataSupport.field_a.field_k == 0) {
                stackIn_62_0 = 3;
                return stackIn_62_0;
              }
              if (1 == EventQueueAndGameDataSupport.field_a.field_k) {
                stackIn_66_0 = 2;
                return stackIn_66_0;
              }
            }
            while (LabeledWidgetContainer.pollKeyEvent((byte) 93)) {
              EventQueueAndGameDataSupport.field_a.handleArrowNavigation(0, param1 - 101);
              if (EventQueueAndGameDataSupport.field_a.isClickOrConfirmRequested(0)) {
                if (EventQueueAndGameDataSupport.field_a.field_k == 0) {
                  stackIn_73_0 = 3;
                  return stackIn_73_0;
                }
                if (EventQueueAndGameDataSupport.field_a.field_k == 1) {
                  stackIn_77_0 = 1;
                  return stackIn_77_0;
                }
              }
              if (MeshVertexData.field_B != 13) {
                continue;
              }
              stackIn_81_0 = 1;
              return stackIn_81_0;
            }
          }
          stackIn_83_0 = 0;
          return stackIn_83_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) var2), "nc.G(" + param0 + ',' + param1 + ')');
        }
    }

    final static boolean hasUniformCharacters(int param0, String param1) {
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        RuntimeException stackIn_12_0 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var3Lifetime1;
        var4 = StarCannon.field_A;
        try {
          var2_int = param1.charAt(0);
          for (var3 = 1; param1.length() > var3; var3++) {
            if (~var2_int != ~param1.charAt(var3)) {
              return false;
            }
          }
          var3Lifetime1 = -5 / ((param0 - 19) / 63);
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_12_0 = var2;
          stackIn_12_1 = new StringBuilder().append("nc.E(").append(param0).append(',');
          if (param1 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(')').toString());
        }
    }

    public static void clearStaticReferences(byte param0) {
        field_e = null;
        field_d = null;
        int var1 = -4 % ((param0 + 55) / 54);
        field_c = null;
        field_a = null;
    }

    final static void drawSessionMenuOverlay(byte param0) {
        if (param0 < 45) {
          return;
        }
        int var1 = ClientException.getOverlayContentWidth(6940);
        int var2 = GameTitleAndFullscreenText.getOverlayContentHeight(20);
        AccountMenuAndOfferState.field_c.drawFrame(-TextFieldValidator.field_g + WeaponInstructionsAndLoginMethod.field_g, (TextFieldValidator.field_g << 1) + var1, 122, AccountNameAvailabilityValidator.field_m - FullscreenFocusCanvas.field_g, var2 + (FullscreenFocusCanvas.field_g << 1));
        KeyboardInput.drawMenuChoices(1000);
    }

    private GzipDecompressor(int param0, int param1, int param2) {
    }

    static {
        field_a = "Password is valid";
        field_d = "Unpacking music";
        field_e = "Fullscreen";
        field_c = new Random();
    }
}
