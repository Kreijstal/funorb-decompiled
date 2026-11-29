/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class StartupPresentation {
    static MidiPcmStream field_a;
    static int field_g;
    static long field_c;
    static long field_b;
    static String[] field_d;
    static String field_f;
    static boolean field_e;
    static String field_h;

    public static void clearStaticReferences(int param0) {
        try {
          field_f = null;
          field_h = null;
          field_a = null;
          field_d = null;
          if (param0 != 7) {
            StartupPresentation.initializeMenuOptionLabels((byte) -39);
          }
        } catch (RuntimeException runtimeException) {
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) runtimeException), "s.A(" + param0 + ')');
        }
    }

    final static void buildStartupLogoGlow(byte param0) {
        RuntimeException runtimeException = null;
        RgbSprite var1 = null;
        RgbSprite var2 = null;
        int var3 = 0;
        int var4 = 0;
        RuntimeException decompiledCaughtException = null;
        var4 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        try {
          var1 = new RgbSprite(540, 140);
          MouseInput.pushSpriteRasterTarget(var1, (byte) 127);
          RasterProjectionViewport.syncViewportToRasterClip();
          SoftwareRasterizer.clearRaster();
          HighscoreTableRequest.field_n = 0;
          DisplayNameSelectionPanel.drawStartupLogoMeshes((byte) -119);
          var2 = var1.copy();
          var3 = 0;
          do {
            if (var3 >= 15) {
              TextValidationStatus.field_f.bindAsRenderTarget();
              var1.drawHalfSize(0, 0);
              break;
            }
            var2.drawSilhouette(-2, -2, 16777215);
            SoftwareRasterizer.blurRectangle(4, 4, 0, 0, 540, 140);
            var3++;
          } while (var4 == 0);
          if (param0 <= 38) {
            field_c = -37L;
          }
          SocketArchiveNetworkClient.popRasterState((byte) -91);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) runtimeException), "s.B(" + param0 + ')');
        }
    }

    final static void configureStartupMenuPresentation(boolean param0, byte param1) {
        int var2_int = 0;
        int var3 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        var3 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        try {
          boolean decompiledFrameRemainder0 = true;
          if (CheckboxPainter.field_g > 0) {
            ArchiveSourceManager.field_l = DiskCacheWorker.createFullscreenCanvas(0, ResourceLoadingProgress.field_d, 640, 9764, 480, 0);
            if (ArchiveSourceManager.field_l != null) {
              var2_int = 2;
              StartupMeshMaterial.attachCanvasInputListeners(ArchiveSourceManager.field_l, (byte) 57);
              decompiledFrameRemainder0 = (var3 != 0);
            }
            if (decompiledFrameRemainder0) {
              var2_int = 3;
              if (var3 != 0) {
                if (GuestSessionSupport.isGuestSession(0)) {
                  var2_int = 0;
                  var2_int = 1;
                } else {
                  var2_int = 1;
                }
              }
            }
          } else {
            if (GuestSessionSupport.isGuestSession(0)) {
              var2_int = 0;
              if (var3 != 0) {
                var2_int = 1;
              }
            } else {
              var2_int = 1;
            }
          }
          InterfaceThemeAndRosterSupport.configureMenuThemeFromSprites(ScriptFontResources.field_b, ScriptFontResources.field_b.field_E, param0, 240, (byte) -38, EmailFormatValidator.field_q.field_E, 18, StatefulWidgetStyle.field_z, var2_int, RasterHighlightSupport.field_c, EmailFormatValidator.field_q.field_E, 320, 2, 8, EmailFormatValidator.field_q, 30);
          if (param1 >= -117) {
            StartupPresentation.projectMeshAndBucketFaces(false, (int[]) null, true, (int[]) null, true, (MutableModelMesh) null, -15);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) var2), "s.D(" + param0 + ',' + param1 + ')');
        }
    }

    final static void projectMeshAndBucketFaces(boolean param0, int[] param1, boolean param2, int[] param3, boolean param4, MutableModelMesh param5, int param6) {
        int stackIn_63_0 = 0;
        int stackIn_63_1 = 0;
        int stackIn_72_0 = 0;
        int stackIn_72_1 = 0;
        RuntimeException stackIn_77_0 = null;
        StringBuilder stackIn_77_1 = null;
        String stackIn_78_2 = null;
        StringBuilder stackIn_81_1 = null;
        String stackIn_82_2 = null;
        StringBuilder stackIn_85_1 = null;
        String stackIn_86_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var7_int = 0;
        RuntimeException var7 = null;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        int var15 = 0;
        int var16 = 0;
        int var17 = 0;
        int var18 = 0;
        int var19 = 0;
        int var20 = 0;
        int var21 = 0;
        int var22 = 0;
        int var23 = 0;
        int var24 = 0;
        int var25 = 0;
        int var26 = 0;
        int var27 = 0;
        int var28 = 0;
        int var29 = 0;
        int var30 = 0;
        int var31 = 0;
        int stackIn_63_0Lifetime1;
        int stackIn_63_1Lifetime1;
        int var21Lifetime1;
        int var21Lifetime2;
        int var22Lifetime1;
        int var22Lifetime2;
        int var23Lifetime1;
        int var23Lifetime2;
        int var24Lifetime1;
        int var25Lifetime1;
        int var26Lifetime1;
        int var27Lifetime1;
        int var28Lifetime1;
        int var29Lifetime1;
        int var24Lifetime1Lifetime1;
        int var25Lifetime1Lifetime1;
        int var26Lifetime1Lifetime1;
        var31 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        try {
          var7_int = 2147483647;
          var8 = -2147483648;
          var21 = param3[3] >> 2;
          var22 = param3[4] >> 2;
          var23 = param3[5] >> 2;
          var24 = param3[6] >> 2;
          var25 = param3[7] >> 2;
          var27 = -29 % ((param6 - 18) / 54);
          var26 = param3[8] >> 2;
          var28 = param3[9] >> 2;
          var29 = param3[10] >> 2;
          var12 = param1[3] * var21 + param1[4] * var22 + param1[5] * var23 >> 14;
          var13 = param1[3] * var24 + (var25 * param1[4] + param1[5] * var26) >> 14;
          var30 = param3[11] >> 2;
          var20 = var29 * param1[10] + (param1[9] * var28 + var30 * param1[11]) >> 14;
          var15 = var23 * param1[8] + param1[7] * var22 + var21 * param1[6] >> 14;
          var14 = param1[5] * var30 + (param1[4] * var29 + var28 * param1[3]) >> 14;
          var16 = var25 * param1[7] + var24 * param1[6] + param1[8] * var26 >> 14;
          var18 = param1[11] * var23 + var22 * param1[10] + param1[9] * var21 >> 14;
          var17 = var29 * param1[7] + param1[6] * var28 + param1[8] * var30 >> 14;
          var19 = var24 * param1[9] + param1[10] * var25 + param1[11] * var26 >> 14;
          var21Lifetime1 = -param3[0] + param1[0];
          var22Lifetime1 = -param3[1] + param1[1];
          var23Lifetime1 = -param3[2] + param1[2];
          var9 = var23Lifetime1 * param3[5] + (param3[3] * var21Lifetime1 + var22Lifetime1 * param3[4]) >> 16 - RankingQuery.field_m;
          var11 = var23Lifetime1 * param3[11] + param3[10] * var22Lifetime1 + param3[9] * var21Lifetime1 >> 16;
          var10 = param3[8] * var23Lifetime1 + param3[6] * var21Lifetime1 + param3[7] * var22Lifetime1 >> 16 - RankingQuery.field_m;
          var21Lifetime2 = RasterProjectionViewport.field_i;
          var22Lifetime2 = RasterProjectionViewport.field_c;
          var23Lifetime2 = 0;
          scanLoop1: while (true) {
            boolean decompiledFrameRemainder0 = true;
            if (param5.field_q > var23Lifetime2) {
              var24Lifetime1 = param5.field_J[var23Lifetime2];
              var25Lifetime1 = param5.field_w[var23Lifetime2];
              var26Lifetime1 = param5.field_P[var23Lifetime2];
              var27Lifetime1 = (var26Lifetime1 * var18 + var25Lifetime1 * var15 + var24Lifetime1 * var12 >> 16 - RankingQuery.field_m) + var9;
              var28Lifetime1 = (var19 * var26Lifetime1 + (var25Lifetime1 * var16 + var24Lifetime1 * var13) >> -RankingQuery.field_m + 16) + var10;
              var29Lifetime1 = (var20 * var26Lifetime1 + var14 * var24Lifetime1 + var17 * var25Lifetime1 >> 16) + var11;
              stackIn_63_0 = var29Lifetime1;
              stackIn_63_1 = 50;
              if (var31 != 0) {
                if (stackIn_63_0 < stackIn_63_1) {
                  stackIn_72_0 = var18;
                  stackIn_72_1 = NameSuggestionsPanel.field_L.length;
                  break scanLoop1;
                }
                decompiledFrameRemainder0 = false;
              }
              else {
                if (stackIn_63_0 < stackIn_63_1) {
                  MouseInput.field_b[var23Lifetime2] = -2147483648;
                } else {
                  ImageProducerRasterBuffer.field_j[var23Lifetime2] = var21Lifetime2 + var27Lifetime1 / var29Lifetime1;
                  LevelProjectile.field_p[var23Lifetime2] = var22Lifetime2 + var28Lifetime1 / var29Lifetime1;
                  if (var29Lifetime1 < var7_int) {
                    var7_int = var29Lifetime1;
                  }
                  if (var8 < var29Lifetime1) {
                    var8 = var29Lifetime1;
                  }
                  MouseInput.field_b[var23Lifetime2] = var29Lifetime1;
                }
                if (param2) {
                  DirectByteStorage.field_h[var23Lifetime2] = var27Lifetime1 >> RankingQuery.field_m;
                  ArchiveProvider.field_b[var23Lifetime2] = var28Lifetime1 >> RankingQuery.field_m;
                  ClientException.field_g[var23Lifetime2] = var29Lifetime1;
                }
                var23Lifetime2++;
                continue;
              }
            }
            if (decompiledFrameRemainder0) {
              boolean decompiledFrameCompleted0 = true;
              if (null != param5.field_b &&
                param5.field_r != null &&
                param5.field_o != null &&
                param5.field_u != null &&
                null != param5.field_y &&
                param5.field_x != null &&
                param5.field_p != null &&
                null != param5.field_c &&
                param5.field_i != null) {
                var23Lifetime2 = 0;
                while (!(var23Lifetime2 >= param5.field_m)) {
                  var24Lifetime1Lifetime1 = param5.field_b[var23Lifetime2];
                  var25Lifetime1Lifetime1 = param5.field_r[var23Lifetime2];
                  var26Lifetime1Lifetime1 = param5.field_o[var23Lifetime2];
                  PlayerSpawnAnimationAssets.field_a[var23Lifetime2] = (var25Lifetime1Lifetime1 * var15 + (var24Lifetime1Lifetime1 * var12 + var18 * var26Lifetime1Lifetime1) >> 16) + var9;
                  ProxySocketConnector.field_m[var23Lifetime2] = (var13 * var24Lifetime1Lifetime1 + (var16 * var25Lifetime1Lifetime1 + var26Lifetime1Lifetime1 * var19) >> 16) + var10;
                  InteractiveWidget.field_G[var23Lifetime2] = var11 + (var26Lifetime1Lifetime1 * var20 + (var24Lifetime1Lifetime1 * var14 + var17 * var25Lifetime1Lifetime1) >> 16);
                  var24Lifetime1Lifetime1 = param5.field_u[var23Lifetime2];
                  var25Lifetime1Lifetime1 = param5.field_y[var23Lifetime2];
                  var26Lifetime1Lifetime1 = param5.field_x[var23Lifetime2];
                  IsaacRandom.field_i[var23Lifetime2] = var9 + (var18 * var26Lifetime1Lifetime1 + var25Lifetime1Lifetime1 * var15 + var12 * var24Lifetime1Lifetime1 >> 16);
                  StrongCacheEntry.field_y[var23Lifetime2] = (var16 * var25Lifetime1Lifetime1 + (var13 * var24Lifetime1Lifetime1 + var26Lifetime1Lifetime1 * var19) >> 16) + var10;
                  TextFieldValidator.field_m[var23Lifetime2] = (var20 * var26Lifetime1Lifetime1 + var14 * var24Lifetime1Lifetime1 + var25Lifetime1Lifetime1 * var17 >> 16) + var11;
                  var24Lifetime1Lifetime1 = param5.field_p[var23Lifetime2];
                  var25Lifetime1Lifetime1 = param5.field_c[var23Lifetime2];
                  var26Lifetime1Lifetime1 = param5.field_i[var23Lifetime2];
                  KeyboardAndHudState.field_e[var23Lifetime2] = (var26Lifetime1Lifetime1 * var18 + var24Lifetime1Lifetime1 * var12 + var15 * var25Lifetime1Lifetime1 >> 16) + var9;
                  AchievementSubmission.field_k[var23Lifetime2] = (var13 * var24Lifetime1Lifetime1 + (var25Lifetime1Lifetime1 * var16 + var26Lifetime1Lifetime1 * var19) >> 16) + var10;
                  ParticleTrail.field_b[var23Lifetime2] = (var20 * var26Lifetime1Lifetime1 + var17 * var25Lifetime1Lifetime1 + var24Lifetime1Lifetime1 * var14 >> 16) + var11;
                  var23Lifetime2++;
                  if (var31 != 0) {
                    decompiledFrameCompleted0 = false;
                    break;
                  }
                }
              }
              if ((decompiledFrameCompleted0) &&
                (decompiledFrameRemainder0 = (param0))) {
                var9 = param1[3];
                var10 = param1[4];
                var11 = param1[5];
                var12 = param1[6];
                var13 = param1[7];
                var14 = param1[8];
                var15 = param1[9];
                var16 = param1[10];
                var17 = param1[11];
              }
              if (decompiledFrameRemainder0) {
                var18 = 0;
                while (true) {
                  stackIn_63_0Lifetime1 = ~param5.field_H;
                  stackIn_63_1Lifetime1 = ~var18;
                  if (stackIn_63_0Lifetime1 >= stackIn_63_1Lifetime1) {
                    break;
                  }
                  stackIn_72_0 = var18;
                  stackIn_72_1 = NameSuggestionsPanel.field_L.length;
                  if (var31 != 0) {
                    break scanLoop1;
                  }
                  if (stackIn_72_0 >= stackIn_72_1) {
                    break;
                  }
                  var19 = param5.field_k[var18];
                  var20 = param5.field_B[var18];
                  var21Lifetime2 = param5.field_E[var18];
                  NameSuggestionsPanel.field_L[var18] = var15 * var21Lifetime2 + var12 * var20 + var19 * var9 >> 16;
                  ModalDialogHost.field_I[var18] = var13 * var20 + (var19 * var10 + var21Lifetime2 * var16) >> 16;
                  EmailLoginCredentials.field_k[var18] = var14 * var20 + (var11 * var19 + var17 * var21Lifetime2) >> 16;
                  var18++;
                }
              }
            }
            stackIn_72_0 = var7_int;
            stackIn_72_1 = param4 ? 1 : 0;
            break;
          }
          WeightedCacheEntry.bucketAndDrawVisibleMeshFaces(stackIn_72_0, stackIn_72_1 != 0, (byte) 75, param5, var8);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7 = decompiledCaughtException;
          stackIn_77_0 = var7;
          stackIn_77_1 = new StringBuilder().append("s.C(").append(param0).append(',');
          if (param1 == null) {
            stackIn_78_2 = "null";
          } else {
            stackIn_78_2 = "{...}";
          }
          stackIn_81_1 = ((StringBuilder) (Object) stackIn_77_1).append(stackIn_78_2).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_82_2 = "null";
          } else {
            stackIn_82_2 = "{...}";
          }
          stackIn_85_1 = ((StringBuilder) (Object) stackIn_81_1).append(stackIn_82_2).append(',').append(param4).append(',');
          if (param5 == null) {
            stackIn_86_2 = "null";
          } else {
            stackIn_86_2 = "{...}";
          }
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_77_0), ((StringBuilder) (Object) stackIn_85_1).append(stackIn_86_2).append(',').append(param6).append(')').toString());
        }
    }

    final static boolean hasStartupLogoFinished(byte param0) {
        RuntimeException var1 = null;
        boolean stackIn_7_0 = false;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != -81) {
            field_f = (String) null;
          }
          stackIn_7_0 = !(HighscoreTableRequest.field_n <= 250);
          return stackIn_7_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) var1), "s.F(" + param0 + ')');
        }
    }

    final static void initializeMenuOptionLabels(byte param0) {
        SocialContact.field_ob[19] = GameplayHudResources.field_b;
        SocialContact.field_ob[1] = DrPhlogistonSavesTheEarth.field_L;
        SocialContact.field_ob[16] = LoginPacketMethod.field_g;
        SocialContact.field_ob[11] = SocketConnector.field_a;
        SocialContact.field_ob[18] = EmailValidationError.field_d;
        SocialContact.field_ob[6] = ButtonSpriteResources.field_c;
        SocialContact.field_ob[17] = DualLinkNode.field_q;
        SocialContact.field_ob[3] = FullscreenFocusCanvas.field_d;
        SocialContact.field_ob[10] = ClientOverlayState.field_d;
        SocialContact.field_ob[7] = StripedProgressWidget.field_L;
        SocialContact.field_ob[13] = AccountCreationResultPanel.field_Db;
        SocialContact.field_ob[2] = HighscoreSubmissionRequest.field_p;
        SocialContact.field_ob[0] = LevelProjectile.field_s;
        SocialContact.field_ob[4] = IndexedSpriteFrameLoader.field_c;
        SocialContact.field_ob[9] = DequeCursor.field_k;
        SocialContact.field_ob[14] = RegistrationAgreementPane.field_P;
        SocialContact.field_ob[5] = ButtonSpriteResources.field_c;
        SocialContact.field_ob[12] = DraggableWidgetContainer.field_W;
        if (param0 < 69) {
          return;
        }
        try {
          SocialContact.field_ob[15] = MutableModelMesh.field_f;
          SocialContact.field_ob[33] = ButtonSpriteResources.field_f;
          SocialContact.field_ob[21] = EmailFormatValidator.field_r[1];
          SocialContact.field_ob[22] = EmailFormatValidator.field_r[2];
          SocialContact.field_ob[29] = ButtonSpriteResources.field_f;
          SocialContact.field_ob[30] = ButtonSpriteResources.field_f;
          SocialContact.field_ob[37] = EmailFormatValidator.field_r[2];
          SocialContact.field_ob[34] = ButtonSpriteResources.field_f;
          SocialContact.field_ob[28] = ButtonSpriteResources.field_f;
          SocialContact.field_ob[20] = EmailFormatValidator.field_r[0];
          SocialContact.field_ob[26] = ButtonSpriteResources.field_f;
          SocialContact.field_ob[23] = RichTextLayout.field_n;
          SocialContact.field_ob[32] = ButtonSpriteResources.field_f;
          SocialContact.field_ob[35] = EmailFormatValidator.field_r[0];
          SocialContact.field_ob[31] = ButtonSpriteResources.field_f;
          CommonInterfaceResources.field_c = new String[3];
          SocialContact.field_ob[24] = LoginPacketMethod.field_g;
          SocialContact.field_ob[36] = EmailFormatValidator.field_r[1];
          SocialContact.field_ob[27] = ButtonSpriteResources.field_f;
          CommonInterfaceResources.field_c[1] = SectorCacheStore.field_h;
          CommonInterfaceResources.field_c[2] = AccountRegistrationPanel.field_U;
          CommonInterfaceResources.field_c[0] = StartupProgressState.field_h;
          field_d = new String[3];
          field_d[0] = BeveledTextFieldPainter.field_t;
          field_d[2] = CheckboxPainter.field_m;
          field_d[1] = DiskCacheWorker.field_f;
        } catch (RuntimeException runtimeException) {
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) runtimeException), "s.E(" + param0 + ')');
        }
    }

    static {
        field_f = "Unknown";
        field_h = "Members only";
        field_e = false;
    }
}
