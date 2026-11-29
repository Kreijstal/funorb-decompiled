/*
 * Decompiled by CFR-JS 0.4.0.
 */
public final class StarCannon extends NetworkGameClient {
    private int field_D;
    static int[] field_y;
    static String field_C;
    static int field_z;
    private int field_B;
    static char field_E;
    public static int field_A;

    private final void reopenAssetArchives(int param0) {
        if (null != ChatRecordAndNameSuggestionText.field_g) {
          MatchingFieldValidator.loadLocalizedGameText(ChatRecordAndNameSuggestionText.field_g, 30962);
          ChatRecordAndNameSuggestionText.field_g = null;
          ModalDialogHost.resetFrameTimingHistory(param0 ^ -23491);
        }
        RegistrationAndArchiveErrorText.field_h = HuffmanDecoder.openGameAssetArchive(false, 1);
        AccountNameAvailabilityValidator.field_p = HuffmanDecoder.openGameAssetArchive(false, 2);
        if (param0 != -23523) {
          return;
        }
        RichTextLayout.field_l = HuffmanDecoder.openGameAssetArchive(false, 3);
        ValidationStatusIcon.field_F = HuffmanDecoder.openGameAssetArchive(false, 4);
        BoundedRandomAccessFile.field_c = HuffmanDecoder.openGameAssetArchive(false, 5);
        StrongCacheEntry.setInterfaceResourceArchives(FrameTimer.field_f, ProgressDialog.field_eb, param0 + 23396);
    }

    private final void renderPlayfield(int param0, int param1) {
        IndexedSprite dupTemp$2 = null;
        IndexedSprite dupTemp$3 = null;
        PlayfieldEffect stackIn_3_0 = null;
        PlayfieldEffect stackIn_14_0 = null;
        Object stackIn_27_0 = null;
        PlayfieldEffect stackIn_27_1 = null;
        PlayfieldEffect stackIn_37_0 = null;
        Object stackIn_48_0 = null;
        PlayfieldEffect stackIn_48_1 = null;
        int stackIn_71_0 = 0;
        int stackIn_71_1 = 0;
        int stackIn_77_0 = 0;
        int stackIn_77_1 = 0;
        int stackIn_124_0 = 0;
        int stackIn_124_1 = 0;
        int stackIn_133_0 = 0;
        int stackIn_133_1 = 0;
        PlayfieldEffect stackIn_147_0 = null;
        Object stackIn_152_0 = null;
        PlayfieldEffect stackIn_152_1 = null;
        PlayfieldEffect stackIn_158_0 = null;
        Object stackIn_163_0 = null;
        PlayfieldEffect stackIn_163_1 = null;
        int statePc = 0;
        int var3 = 0;
        String var4_ref_String = null;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        IndexedSprite[] var10_ref_id__ = null;
        String var10_ref_String = null;
        int var10 = 0;
        int var11 = 0;
        int var13 = 0;
        IndexedSprite[] var14 = null;
        PlayfieldEntity var15 = null;
        String var16 = null;
        String var17 = null;
        int[] var21 = null;
        scanLoop1: while (true) {
            switch (statePc) {
                case 0: {
                    var13 = field_A;
                    var3 = 0;
                    statePc = 1;
                    continue scanLoop1;
                }
                case 1: {
                    if (var3 >= 4000) {
                        /* Inlined CFG state: 8. */
                        {
                            param0 = 100 - param0 >> 2;
                            if (FullscreenFocusCanvas.field_d < 1) {
                                /* Inlined CFG state: 11. */
                                {
                                    var3 = 0;
                                    statePc = 12;
                                    continue scanLoop1;
                                }
                            } else {
                                /* Inlined CFG state: 9. */
                                {
                                    LoginFieldRenderer.field_q.drawScaledAlpha(0, EmailLoginCredentials.field_j, 640, 480, 128);
                                    LoginFieldRenderer.field_q.drawScaledAlpha(0, -480 + EmailLoginCredentials.field_j, 640, 480, 128);
                                    statePc = 19;
                                    continue scanLoop1;
                                }
                            }
                        }
                    } else {
                        /* Inlined CFG state: 2. */
                        {
                            stackIn_147_0 = FullscreenFocusCanvas.field_c[var3];
                            stackIn_3_0 = stackIn_147_0;
                            if (false) {
                                statePc = 147;
                                continue scanLoop1;
                            } else {
                                /* Inlined CFG state: 3. */
                                {
                                    if (stackIn_3_0 == null) {
                                        statePc = 7;
                                        continue scanLoop1;
                                    } else {
                                        /* Inlined CFG state: 4. */
                                        {
                                            if (FullscreenFocusCanvas.field_c[var3].field_h == 4) {
                                                /* Inlined CFG state: 6. */
                                                {
                                                    FullscreenFocusCanvas.field_c[var3].drawPlayfieldEffect(320 - FrameTimer.field_e.field_f, 123);
                                                    statePc = 7;
                                                    continue scanLoop1;
                                                }
                                            } else {
                                                statePc = 7;
                                                continue scanLoop1;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                case 7: {
                    var3++;
                    statePc = 1;
                    continue scanLoop1;
                }
                case 12: {
                    if (var3 >= 4000) {
                        statePc = 19;
                        continue scanLoop1;
                    } else {
                        /* Inlined CFG state: 13. */
                        {
                            stackIn_147_0 = FullscreenFocusCanvas.field_c[var3];
                            stackIn_14_0 = stackIn_147_0;
                            if (false) {
                                statePc = 147;
                                continue scanLoop1;
                            } else {
                                /* Inlined CFG state: 14. */
                                {
                                    if (stackIn_14_0 == null) {
                                        statePc = 18;
                                        continue scanLoop1;
                                    } else {
                                        /* Inlined CFG state: 15. */
                                        {
                                            if (FullscreenFocusCanvas.field_c[var3].field_h == 3) {
                                                /* Inlined CFG state: 17. */
                                                {
                                                    FullscreenFocusCanvas.field_c[var3].drawPlayfieldEffect(320 - FrameTimer.field_e.field_f, -91);
                                                    statePc = 18;
                                                    continue scanLoop1;
                                                }
                                            } else {
                                                statePc = 18;
                                                continue scanLoop1;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                case 18: {
                    var3++;
                    statePc = 12;
                    continue scanLoop1;
                }
                case 19: {
                    if (param1 == 7306) {
                        /* Inlined CFG state: 21. */
                        {
                            var15 = (PlayfieldEntity) (AccountRegistrationPanel.field_y.beginForward(-3905));
                            statePc = 22;
                            continue scanLoop1;
                        }
                    } else {
                        /* Inlined CFG state: 20. */
                        {
                            return;
                        }
                    }
                }
                case 22: {
                    if (var15 == null) {
                        /* Inlined CFG state: 24. */
                        {
                            var3 = 0;
                            statePc = 25;
                            continue scanLoop1;
                        }
                    } else {
                        /* Inlined CFG state: 23. */
                        {
                            var15.drawPlayfieldEntity(65535, 320 - FrameTimer.field_e.field_f);
                            var15 = (PlayfieldEntity) (AccountRegistrationPanel.field_y.nextForward(-16913));
                            statePc = 22;
                            continue scanLoop1;
                        }
                    }
                }
                case 25: {
                    if (var3 >= 4000) {
                        /* Inlined CFG state: 34. */
                        {
                            var3 = 0;
                            statePc = 35;
                            continue scanLoop1;
                        }
                    } else {
                        /* Inlined CFG state: 26. */
                        {
                            stackIn_163_0 = null;
                            stackIn_27_0 = stackIn_163_0;
                            stackIn_163_1 = FullscreenFocusCanvas.field_c[var3];
                            stackIn_27_1 = stackIn_163_1;
                            if (false) {
                                statePc = 163;
                                continue scanLoop1;
                            } else {
                                /* Inlined CFG state: 27. */
                                {
                                    if (stackIn_27_0 == stackIn_27_1) {
                                        statePc = 33;
                                        continue scanLoop1;
                                    } else {
                                        /* Inlined CFG state: 28. */
                                        {
                                            if (FullscreenFocusCanvas.field_c[var3].field_h == 2) {
                                                statePc = 33;
                                                continue scanLoop1;
                                            } else {
                                                /* Inlined CFG state: 29. */
                                                {
                                                    if (FullscreenFocusCanvas.field_c[var3].field_h == 3) {
                                                        statePc = 33;
                                                    } else {
                                                        statePc = 30;
                                                    }
                                                    continue scanLoop1;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                case 30: {
                    if (FullscreenFocusCanvas.field_c[var3].field_h != 4) {
                        /* Inlined CFG state: 32. */
                        {
                            FullscreenFocusCanvas.field_c[var3].drawPlayfieldEffect(-FrameTimer.field_e.field_f + 320, 54);
                            statePc = 33;
                            continue scanLoop1;
                        }
                    } else {
                        statePc = 33;
                        continue scanLoop1;
                    }
                }
                case 33: {
                    var3++;
                    statePc = 25;
                    continue scanLoop1;
                }
                case 35: {
                    if (var3 >= 4000) {
                        /* Inlined CFG state: 42. */
                        {
                            if (FullscreenFocusCanvas.field_d == 2) {
                                /* Inlined CFG state: 44. */
                                {
                                    HighscoreAndBackdropResources.drawPlayfieldGlow(param1 - 7302);
                                    statePc = 45;
                                    continue scanLoop1;
                                }
                            } else {
                                statePc = 45;
                                continue scanLoop1;
                            }
                        }
                    } else {
                        /* Inlined CFG state: 36. */
                        {
                            stackIn_147_0 = FullscreenFocusCanvas.field_c[var3];
                            stackIn_37_0 = stackIn_147_0;
                            if (false) {
                                statePc = 147;
                                continue scanLoop1;
                            } else {
                                /* Inlined CFG state: 37. */
                                {
                                    if (stackIn_37_0 == null) {
                                        statePc = 41;
                                        continue scanLoop1;
                                    } else {
                                        /* Inlined CFG state: 38. */
                                        {
                                            if (FullscreenFocusCanvas.field_c[var3].field_h == 2) {
                                                /* Inlined CFG state: 40. */
                                                {
                                                    FullscreenFocusCanvas.field_c[var3].drawMovingParticleMarker(-FrameTimer.field_e.field_f + 320, 128);
                                                    FullscreenFocusCanvas.field_c[var3].drawPlayfieldEffect(-FrameTimer.field_e.field_f + 320, param1 ^ 7322);
                                                    statePc = 41;
                                                    continue scanLoop1;
                                                }
                                            } else {
                                                statePc = 41;
                                                continue scanLoop1;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                case 41: {
                    var3++;
                    statePc = 35;
                    continue scanLoop1;
                }
                case 45: {
                    var3 = 0;
                    statePc = 46;
                    continue scanLoop1;
                }
                case 46: {
                    if (var3 >= 4000) {
                        statePc = 53;
                        continue scanLoop1;
                    } else {
                        /* Inlined CFG state: 47. */
                        {
                            /* Sequential CFG blocks: 47, 48. */
                            {
                                stackIn_48_0 = null;
                                stackIn_48_1 = FullscreenFocusCanvas.field_c[var3];
                            }
                            {
                                if (stackIn_48_0 == stackIn_48_1) {
                                    statePc = 52;
                                    continue scanLoop1;
                                } else {
                                    /* Inlined CFG state: 49. */
                                    {
                                        if (2 == FullscreenFocusCanvas.field_c[var3].field_h) {
                                            /* Inlined CFG state: 51. */
                                            {
                                                FullscreenFocusCanvas.field_c[var3].drawMovingParticleMarker(-FrameTimer.field_e.field_f + 320, param1 ^ 7178);
                                                FullscreenFocusCanvas.field_c[var3].drawPlayfieldEffect(320 - FrameTimer.field_e.field_f, -56);
                                                statePc = 52;
                                                continue scanLoop1;
                                            }
                                        } else {
                                            statePc = 52;
                                            continue scanLoop1;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                case 52: {
                    var3++;
                    statePc = 46;
                    continue scanLoop1;
                }
                case 53: {
                    if (MouseWheelSource.field_c > -1) {
                        /* Inlined CFG state: 55. */
                        {
                            var3 = DropTargetWidgetContainer.field_y.stringWidth(DequeWidgetContainer.field_w);
                            IntrusiveDequeIterator.drawNineSliceFrame(24, SpriteButtonRenderer.field_v, (byte) -127, -var3 + 604 - 17, 17 + var3, 455 + param0);
                            LogoMeshAndSoftwareDrawing.drawNineSliceFrameWithOpacity(param0 + 455, (byte) 122, var3 + 17, LoginIdentifier.field_e, -17 - var3 + 604, 128, 24);
                            DropTargetWidgetContainer.field_y.drawRightAligned(DequeWidgetContainer.field_w, 596, 472 + param0, 16777215, -1);
                            IntrusiveDequeIterator.drawNineSliceFrame(24, LoginIdentifier.field_a, (byte) 21, 604, 35, 455 + param0);
                            LogoMeshAndSoftwareDrawing.drawNineSliceFrameWithOpacity(455 + param0, (byte) 122, 35, UtcCalendarAndPacketHelpers.field_a, 604, 128, 24);
                            MatchingFieldValidator.field_l.draw(609, param0 + 460);
                            DropTargetWidgetContainer.field_y.drawString(Integer.toString(MouseWheelSource.field_c), 626, 472 + param0, 16777215, -1);
                            var4_ref_String = PulsePowerAndExclusiveText.field_b;
                            var5 = 65535;
                            var6 = 32896;
                            if (AccountValidationResult.field_e != 1) {
                                statePc = 57;
                                continue scanLoop1;
                            } else {
                                /* Inlined CFG state: 56. */
                                {
                                    var5 = 65280;
                                    var6 = 32768;
                                    var4_ref_String = HuffmanDecoder.field_d;
                                    statePc = 57;
                                    continue scanLoop1;
                                }
                            }
                        }
                    } else {
                        statePc = 116;
                        continue scanLoop1;
                    }
                }
                case 57: {
                    if (AccountValidationResult.field_e == 2) {
                        /* Inlined CFG state: 59. */
                        {
                            var4_ref_String = GrowableIntArray.field_g;
                            var5 = 16776960;
                            var6 = 16711680;
                            statePc = 60;
                            continue scanLoop1;
                        }
                    } else {
                        statePc = 60;
                        continue scanLoop1;
                    }
                }
                case 60: {
                    var7 = 6;
                    if (PendingAchievementStatusRequest.field_h != 1) {
                        statePc = 62;
                        continue scanLoop1;
                    } else {
                        /* Inlined CFG state: 61. */
                        {
                            var7 = 10;
                            statePc = 62;
                            continue scanLoop1;
                        }
                    }
                }
                case 62: {
                    if (PendingAchievementStatusRequest.field_h == 2) {
                        /* Inlined CFG state: 64. */
                        {
                            var7 = 16;
                            statePc = 65;
                            continue scanLoop1;
                        }
                    } else {
                        statePc = 65;
                        continue scanLoop1;
                    }
                }
                case 65: {
                    if (3 == PendingAchievementStatusRequest.field_h) {
                        /* Inlined CFG state: 67. */
                        {
                            var7 = 17;
                            statePc = 68;
                            continue scanLoop1;
                        }
                    } else {
                        statePc = 68;
                        continue scanLoop1;
                    }
                }
                case 68: {
                    var3 = DropTargetWidgetContainer.field_y.stringWidth(var4_ref_String);
                    IntrusiveDequeIterator.drawNineSliceFrame(24, SpriteButtonRenderer.field_v, (byte) -122, 1, var3 + 17, 455 + param0);
                    LogoMeshAndSoftwareDrawing.drawNineSliceFrameWithOpacity(param0 + 455, (byte) 122, var3 + 17, LoginIdentifier.field_e, 1, 128, 24);
                    DropTargetWidgetContainer.field_y.drawString(var4_ref_String, 10, 472 + param0, 16777215, -1);
                    var8 = 23 + var3;
                    IntrusiveDequeIterator.drawNineSliceFrame(24, LoginIdentifier.field_a, (byte) -115, var8 - 5, 10 + var7 * 5, param0 + 455);
                    LogoMeshAndSoftwareDrawing.drawNineSliceFrameWithOpacity(param0 + 455, (byte) 122, 10 + var7 * 5, UtcCalendarAndPacketHelpers.field_a, var8 - 5, 128, 24);
                    var9 = 0;
                    statePc = 69;
                    continue scanLoop1;
                }
                case 69: {
                    if (var7 <= var9) {
                        /* Inlined CFG state: 76. */
                        {
                            stackIn_77_0 = ~AlphaWidgetContainer.field_C;
                            stackIn_77_1 = -1;
                            statePc = 77;
                            continue scanLoop1;
                        }
                    } else {
                        /* Inlined CFG state: 70. */
                        {
                            stackIn_77_0 = ~var9;
                            stackIn_71_0 = stackIn_77_0;
                            stackIn_77_1 = ~ClientExceptionSupport.field_c;
                            stackIn_71_1 = stackIn_77_1;
                            if (false) {
                                statePc = 77;
                                continue scanLoop1;
                            } else {
                                /* Inlined CFG state: 71. */
                                {
                                    if (stackIn_71_0 <= stackIn_71_1) {
                                        /* Inlined CFG state: 74. */
                                        {
                                            SoftwareRasterizer.fillRectangle(var8, 465 + param0, 4, 4, var5);
                                            statePc = 75;
                                            continue scanLoop1;
                                        }
                                    } else {
                                        /* Inlined CFG state: 72. */
                                        {
                                            SoftwareRasterizer.fillRectangle(var8, 460 + param0, 4, 14, var5);
                                            statePc = 75;
                                            continue scanLoop1;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                case 75: {
                    var8 += 5;
                    var9++;
                    statePc = 69;
                    continue scanLoop1;
                }
                case 77: {
                    if (stackIn_77_0 >= stackIn_77_1) {
                        statePc = 79;
                        continue scanLoop1;
                    } else {
                        /* Inlined CFG state: 78. */
                        {
                            var9 = -(DropTargetWidgetContainer.field_y.field_p / 2) + DropTargetWidgetContainer.field_w[16 + AccountValidationResult.field_e].field_e - 16;
                            dupTemp$2 = DropTargetWidgetContainer.field_w[AccountValidationResult.field_e + 16];
                            dupTemp$2.field_f = dupTemp$2.field_f + var9;
                            var16 = WeaponInstructionsAndLoginMethod.field_e;
                            var14 = new IndexedSprite[1];
                            var10_ref_id__ = var14;
                            var14[0] = DropTargetWidgetContainer.field_w[16 + AccountValidationResult.field_e];
                            DropTargetWidgetContainer.field_y.setInlineSprites(var10_ref_id__, (int[]) null);
                            DropTargetWidgetContainer.field_y.drawCentredAlpha(var16, 319, 48, var6, -1, 256 - param0 * 10);
                            DropTargetWidgetContainer.field_y.drawCentredAlpha(var16, 321, 48, var5, -1, -(param0 * 10) + 256);
                            DropTargetWidgetContainer.field_y.drawCentredAlpha(var16, 320, 47, var5, -1, -(10 * param0) + 256);
                            DropTargetWidgetContainer.field_y.drawCentredAlpha(var16, 320, 49, var6, -1, -(param0 * 10) + 256);
                            DropTargetWidgetContainer.field_y.drawCentredAlpha(var16, 320, 48, 16777215, -1, -(param0 * 10) + 256);
                            dupTemp$3 = DropTargetWidgetContainer.field_w[AccountValidationResult.field_e + 16];
                            dupTemp$3.field_f = dupTemp$3.field_f - var9;
                            statePc = 79;
                            continue scanLoop1;
                        }
                    }
                }
                case 79: {
                    var9 = 10 * BitPacketBuffer.field_k;
                    if (WhirlpoolHasher.field_l == 0) {
                        /* Inlined CFG state: 81. */
                        {
                            var9 = var9 >> 2;
                            statePc = 82;
                            continue scanLoop1;
                        }
                    } else {
                        statePc = 82;
                        continue scanLoop1;
                    }
                }
                case 82: {
                    if (WhirlpoolHasher.field_l == 2) {
                        /* Inlined CFG state: 84. */
                        {
                            var9 = var9 << 1;
                            statePc = 85;
                            continue scanLoop1;
                        }
                    } else {
                        statePc = 85;
                        continue scanLoop1;
                    }
                }
                case 85: {
                    if (!PowerupDescriptionsAndTypes.field_a) {
                        /* Inlined CFG state: 87. */
                        {
                            var3 = DropTargetWidgetContainer.field_y.stringWidth(BaseMenuWidgetStyle.field_o);
                            IntrusiveDequeIterator.drawNineSliceFrame(24, SpriteButtonRenderer.field_v, (byte) -118, -var3 + 311, 17 + var3, -param0 + 1);
                            LogoMeshAndSoftwareDrawing.drawNineSliceFrameWithOpacity(1 - param0, (byte) 122, var3 + 17, LoginIdentifier.field_e, 311 - var3, 128, 24);
                            DropTargetWidgetContainer.field_y.drawRightAligned(BaseMenuWidgetStyle.field_o, 320, -param0 + 18, 16777215, -1);
                            var17 = Integer.toString(var9);
                            var3 = 11 + DropTargetWidgetContainer.field_y.stringWidth(var17);
                            var11 = 5 - var3 % 5;
                            if (var11 < 5) {
                                /* Inlined CFG state: 89. */
                                {
                                    var3 = var3 + var11;
                                    statePc = 90;
                                    continue scanLoop1;
                                }
                            } else {
                                statePc = 90;
                                continue scanLoop1;
                            }
                        }
                    } else {
                        statePc = 91;
                        continue scanLoop1;
                    }
                }
                case 90: {
                    IntrusiveDequeIterator.drawNineSliceFrame(24, LoginIdentifier.field_a, (byte) -113, 328, var3, -param0 + 1);
                    LogoMeshAndSoftwareDrawing.drawNineSliceFrameWithOpacity(-param0 + 1, (byte) 122, var3, UtcCalendarAndPacketHelpers.field_a, 328, 128, 24);
                    DropTargetWidgetContainer.field_y.drawString(var17, 333, -param0 + 18, 16777215, -1);
                    statePc = 91;
                    continue scanLoop1;
                }
                case 91: {
                    if (Windows1252AndPowerupState.field_c >= -2) {
                        statePc = 116;
                        continue scanLoop1;
                    } else {
                        /* Inlined CFG state: 92. */
                        {
                            if (MouseWheelSource.field_c != 0) {
                                statePc = 95;
                                continue scanLoop1;
                            } else {
                                /* Inlined CFG state: 93. */
                                {
                                    if (FrameTimer.field_e.field_k != 0) {
                                        statePc = 95;
                                    } else {
                                        statePc = 116;
                                    }
                                    continue scanLoop1;
                                }
                            }
                        }
                    }
                }
                case 95: {
                    var10_ref_String = "";
                    if (PendingAchievementStatusRequest.field_h == 0) {
                        /* Inlined CFG state: 97. */
                        {
                            var10_ref_String = RotarySelectorRenderer.field_i;
                            statePc = 98;
                            continue scanLoop1;
                        }
                    } else {
                        statePc = 98;
                        continue scanLoop1;
                    }
                }
                case 98: {
                    if (PendingAchievementStatusRequest.field_h == 1) {
                        /* Inlined CFG state: 100. */
                        {
                            var10_ref_String = AccountServiceResult.field_c;
                            statePc = 101;
                            continue scanLoop1;
                        }
                    } else {
                        statePc = 101;
                        continue scanLoop1;
                    }
                }
                case 101: {
                    if (2 == PendingAchievementStatusRequest.field_h) {
                        /* Inlined CFG state: 103. */
                        {
                            var10_ref_String = FullscreenFocusCanvas.field_a;
                            statePc = 104;
                            continue scanLoop1;
                        }
                    } else {
                        statePc = 104;
                        continue scanLoop1;
                    }
                }
                case 104: {
                    if (3 != PendingAchievementStatusRequest.field_h) {
                        statePc = 107;
                        continue scanLoop1;
                    } else {
                        /* Inlined CFG state: 105. */
                        {
                            if (WhirlpoolHasher.field_l != 2) {
                                statePc = 107;
                                continue scanLoop1;
                            } else {
                                /* Inlined CFG state: 106. */
                                {
                                    var10_ref_String = LevelFourAndEmailValidation.field_a;
                                    statePc = 107;
                                    continue scanLoop1;
                                }
                            }
                        }
                    }
                }
                case 107: {
                    if (PendingAchievementStatusRequest.field_h != 4) {
                        statePc = 115;
                        continue scanLoop1;
                    } else {
                        /* Inlined CFG state: 108. */
                        {
                            if (AccountMenuAndOfferState.field_d <= 0) {
                                /* Inlined CFG state: 114. */
                                {
                                    var10_ref_String = ScoreSubmissionAndVictoryText.field_l + var9 + BufferedSocket.field_o;
                                    statePc = 115;
                                    continue scanLoop1;
                                }
                            } else {
                                /* Inlined CFG state: 109. */
                                {
                                    if (WhirlpoolHasher.field_l == 0) {
                                        /* Inlined CFG state: 113. */
                                        {
                                            var10_ref_String = PlayfieldEffect.field_n + var9 + MediumDifficultyPromptAndScratchBuffer.field_b;
                                            statePc = 115;
                                            continue scanLoop1;
                                        }
                                    } else {
                                        /* Inlined CFG state: 110. */
                                        {
                                            if (1 == WhirlpoolHasher.field_l) {
                                                /* Inlined CFG state: 112. */
                                                {
                                                    var10_ref_String = PlayfieldEffect.field_n + var9 + ArchiveNetworkClient.field_c;
                                                    statePc = 115;
                                                    continue scanLoop1;
                                                }
                                            } else {
                                                /* Inlined CFG state: 111. */
                                                {
                                                    var10_ref_String = ValidationStatusIcon.field_I + var9;
                                                    statePc = 115;
                                                    continue scanLoop1;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                case 115: {
                    DropTargetWidgetContainer.field_y.drawParagraphAlpha(var10_ref_String, 0, 0, 640, 480, 16777215, -1, -(10 * param0) + 256, 1, 1, DropTargetWidgetContainer.field_y.field_p);
                    statePc = 116;
                    continue scanLoop1;
                }
                case 116: {
                    if (DraggableWidgetContainer.field_C > 0) {
                        /* Inlined CFG state: 118. */
                        {
                            var3 = 255 * IntHashTable.field_a / DraggableWidgetContainer.field_C;
                            var4 = 0;
                            var5 = 0;
                            var6 = 0;
                            if (var3 >= 128) {
                                /* Inlined CFG state: 120. */
                                {
                                    var5 = 255;
                                    var4 = -(var3 * 2) + 256 + 255;
                                    statePc = 121;
                                    continue scanLoop1;
                                }
                            } else {
                                /* Inlined CFG state: 119. */
                                {
                                    var4 = 255;
                                    var5 = var3 * 2;
                                    statePc = 121;
                                    continue scanLoop1;
                                }
                            }
                        }
                    } else {
                        statePc = 132;
                        continue scanLoop1;
                    }
                }
                case 121: {
                    var6 = (var4 << 16) + (var5 << 8);
                    var7 = 0;
                    statePc = 122;
                    continue scanLoop1;
                }
                case 122: {
                    if (var7 >= var3) {
                        /* Inlined CFG state: 131. */
                        {
                            DropTargetWidgetContainer.field_y.drawCentredAlpha(LoginCredentialType.field_h, 319, 38, 0, -1, var3);
                            DropTargetWidgetContainer.field_y.drawCentredAlpha(LoginCredentialType.field_h, 321, 38, 0, -1, var3);
                            DropTargetWidgetContainer.field_y.drawCentredAlpha(LoginCredentialType.field_h, 320, 37, 0, -1, var3);
                            DropTargetWidgetContainer.field_y.drawCentredAlpha(LoginCredentialType.field_h, 320, 39, 0, -1, var3);
                            DropTargetWidgetContainer.field_y.drawCentredAlpha(LoginCredentialType.field_h, 320, 38, 16777215, -1, var3);
                            statePc = 132;
                            continue scanLoop1;
                        }
                    } else {
                        /* Inlined CFG state: 123. */
                        {
                            stackIn_133_0 = ~var7;
                            stackIn_124_0 = stackIn_133_0;
                            stackIn_133_1 = -11;
                            stackIn_124_1 = stackIn_133_1;
                            if (false) {
                                statePc = 133;
                                continue scanLoop1;
                            } else {
                                /* Inlined CFG state: 124. */
                                {
                                    if (stackIn_124_0 > stackIn_124_1) {
                                        statePc = 129;
                                        continue scanLoop1;
                                    } else {
                                        /* Inlined CFG state: 125. */
                                        {
                                            if (var7 > -10 + var3) {
                                                statePc = 129;
                                                continue scanLoop1;
                                            } else {
                                                /* Inlined CFG state: 126. */
                                                {
                                                    if (10 != var7) {
                                                        statePc = 130;
                                                    } else {
                                                        statePc = 127;
                                                    }
                                                    continue scanLoop1;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                case 127: {
                    SoftwareRasterizer.fillRectangle(-(var3 >> 1) + (320 + var7) - 5, 27, 10 + (var3 - 20), 11, var6);
                    statePc = 130;
                    continue scanLoop1;
                }
                case 129: {
                    SoftwareRasterizer.fillCircleAlpha(320 + (var7 - (var3 >> 1)), 32, 5, var6, 255 - Math.abs(var7 - (var3 >> 1)));
                    statePc = 130;
                    continue scanLoop1;
                }
                case 130: {
                    var7++;
                    statePc = 122;
                    continue scanLoop1;
                }
                case 132: {
                    stackIn_133_0 = 0;
                    stackIn_133_1 = FrameTimer.field_e.field_k;
                    statePc = 133;
                    continue scanLoop1;
                }
                case 133: {
                    if (stackIn_133_0 != stackIn_133_1) {
                        statePc = 144;
                        continue scanLoop1;
                    } else {
                        /* Inlined CFG state: 134. */
                        {
                            if (MouseWheelSource.field_c != 0) {
                                statePc = 144;
                                continue scanLoop1;
                            } else {
                                /* Inlined CFG state: 135. */
                                {
                                    if (FrameTimer.field_e.field_r >= 25) {
                                        /* Inlined CFG state: 137. */
                                        {
                                            if (165 >= FrameTimer.field_e.field_r) {
                                                /* Inlined CFG state: 139. */
                                                {
                                                    var3 = 100;
                                                    statePc = 140;
                                                    continue scanLoop1;
                                                }
                                            } else {
                                                /* Inlined CFG state: 138. */
                                                {
                                                    var3 = 190 - FrameTimer.field_e.field_r << 2;
                                                    statePc = 140;
                                                    continue scanLoop1;
                                                }
                                            }
                                        }
                                    } else {
                                        /* Inlined CFG state: 136. */
                                        {
                                            var3 = FrameTimer.field_e.field_r << 2;
                                            statePc = 140;
                                            continue scanLoop1;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                case 140: {
                    var4 = PowerupDescriptionsAndTypes.field_b.stringWidth(IndexedSpriteState.field_i);
                    var5 = -60 + (-var4 + 640) >> 1;
                    var6 = -var5 + 640;
                    var7 = var6 - var5;
                    var8 = 210;
                    var9 = 270;
                    var10 = var9 + var8 >> 1;
                    var9 = (var10 * (-var3 + 100) + var3 * var9) / 100;
                    var8 = (var8 * var3 + var10 * (100 - var3)) / 100;
                    var11 = var9 + (-var8 + 5);
                    if (var11 <= 0) {
                        statePc = 144;
                        continue scanLoop1;
                    } else {
                        /* Inlined CFG state: 141. */
                        {
                            var21 = new int[4];
                            SoftwareRasterizer.saveClip(var21);
                            SoftwareRasterizer.intersectClip(var5, var8, var5 + var7, var8 + var11);
                            SoftwareRasterizer.fillRectangleAlpha(var5 + 19, 14 + var8, var7 - 38, -28 + var11, 0, 128);
                            IntrusiveDequeIterator.drawNineSliceFrame(var11, BaseMenuWidgetStyle.field_p, (byte) 115, var5, var7, var8);
                            BufferedSocket.fillMatchingPixelsWithVerticalGradient(true, var7, 10596798, 0, var8, 16711680, var5, var11 >> 1);
                            BufferedSocket.fillMatchingPixelsWithVerticalGradient(true, var7, 0, 10596798, (var11 >> 1) + var8, 16711680, var5, -(var11 >> 1) + var11);
                            SoftwareRasterizer.intersectClip(var5 + 19, var8 + 14, var7 + (var5 - 19), -14 + (var11 + var8));
                            PowerupDescriptionsAndTypes.field_b.drawCentred(IndexedSpriteState.field_i, 320, (PowerupDescriptionsAndTypes.field_b.field_p - PowerupDescriptionsAndTypes.field_b.field_q >> 1) + 240, 16777215, -1);
                            SoftwareRasterizer.restoreClip(var21);
                            statePc = 144;
                            continue scanLoop1;
                        }
                    }
                }
                case 144: {
                    return;
                }
                case 147: {
                    ((PlayfieldEffect) (Object) stackIn_147_0).drawPlayfieldEffect(320 - FrameTimer.field_e.field_f, -56);
                    statePc = 151;
                    continue scanLoop1;
                }
                case 148: {
                    FullscreenFocusCanvas.field_c[var3].drawMovingParticleMarker(-FrameTimer.field_e.field_f + 320, param1 ^ 7178);
                    stackIn_147_0 = FullscreenFocusCanvas.field_c[var3];
                    statePc = 147;
                    continue scanLoop1;
                }
                case 149: {
                    if (2 == FullscreenFocusCanvas.field_c[var3].field_h) {
                        statePc = 148;
                    } else {
                        statePc = 151;
                    }
                    continue scanLoop1;
                }
                case 151: {
                    /* Sequential CFG blocks: 151, 155. */
                    {
                        var3++;
                    }
                    {
                        if (var3 >= 4000) {
                            statePc = 53;
                            continue scanLoop1;
                        } else {
                            /* Inlined CFG state: 154. */
                            {
                                stackIn_152_0 = null;
                                stackIn_152_1 = FullscreenFocusCanvas.field_c[var3];
                                statePc = 152;
                                continue scanLoop1;
                            }
                        }
                    }
                }
                case 152: {
                    if (stackIn_152_0 == stackIn_152_1) {
                        statePc = 151;
                    } else {
                        statePc = 149;
                    }
                    continue scanLoop1;
                }
                case 158: {
                    ((PlayfieldEffect) (Object) stackIn_158_0).drawPlayfieldEffect(320 - FrameTimer.field_e.field_f, -56);
                    statePc = 162;
                    continue scanLoop1;
                }
                case 159: {
                    FullscreenFocusCanvas.field_c[var3].drawMovingParticleMarker(-FrameTimer.field_e.field_f + 320, param1 ^ 7178);
                    stackIn_158_0 = FullscreenFocusCanvas.field_c[var3];
                    statePc = 158;
                    continue scanLoop1;
                }
                case 160: {
                    if (2 == FullscreenFocusCanvas.field_c[var3].field_h) {
                        statePc = 159;
                    } else {
                        statePc = 162;
                    }
                    continue scanLoop1;
                }
                case 162: {
                    /* Sequential CFG blocks: 162, 166. */
                    {
                        var3++;
                    }
                    {
                        if (var3 >= 4000) {
                            statePc = 53;
                            continue scanLoop1;
                        } else {
                            /* Inlined CFG state: 165. */
                            {
                                stackIn_163_0 = null;
                                stackIn_163_1 = FullscreenFocusCanvas.field_c[var3];
                                statePc = 163;
                                continue scanLoop1;
                            }
                        }
                    }
                }
                case 163: {
                    if (stackIn_163_0 == stackIn_163_1) {
                        statePc = 162;
                    } else {
                        statePc = 160;
                    }
                    continue scanLoop1;
                }
                default: throw new IllegalStateException("invalid CFG state " + statePc);
            }
        }
    }

    final void startOrAdvanceGameplayPhase(boolean param0) {
        MouseWheelSource.field_c = MouseWheelSource.field_c + 1;
        FullscreenCountdownAndTooltipState.field_l = 0;
        LoginMethodCookie.playSoundEffect(96, 12, 0, 23, 100);
        LoginMethodCookie.playSoundEffect(255, 12, 1200, 45, 100);
        if (!param0) {
          this.upgradeCentralCompanion(-66);
        }
    }

    final static String getSaveResultsRequirementLine(boolean param0, boolean param1, boolean param2, boolean param3) {
        int var4 = 0;
        if (param1) {
          var4 += 4;
        }
        if (param3) {
          var4 += 2;
        }
        if (param0) {
          field_E = 'B';
        }
        if (param2) {
          var4++;
        }
        return RadialSelectorWidget.field_A[var4];
    }

    final void upgradePairedCompanions(int param0) {
        int var3;
        var3 = field_A;
        if (UtcCalendarAndPacketHelpers.field_c != 0) {
          if (UtcCalendarAndPacketHelpers.field_c == 1) {
            AccountRequestState.field_d = AccountRequestState.field_d + 1;
            FullscreenCountdownAndTooltipState.field_l = 0;
            UtcCalendarAndPacketHelpers.field_c = 2;
            LoginMethodCookie.playSoundEffect(96, 12, 0, 31, 100);
            LoginMethodCookie.playSoundEffect(255, 12, 1200, 36, 100);
          } else {
            if (1 < UtcCalendarAndPacketHelpers.field_c) {
              UtcCalendarAndPacketHelpers.field_c = UtcCalendarAndPacketHelpers.field_c + 1;
              AccountRequestState.field_d = AccountRequestState.field_d + 1;
              if (UtcCalendarAndPacketHelpers.field_c == 5) {
                SpriteAlignmentAndEntityQueue.insertPlayfieldCompanion(-115, new PlayfieldEntity(0, -128, -40, 14));
                SpriteAlignmentAndEntityQueue.insertPlayfieldCompanion(-126, new PlayfieldEntity(0, -128, 40, 14));
                if (LoginCredentials.field_c == 1) {
                  ProgressMessageDialog.unlockAchievement(249, false, 6);
                }
              }
              FullscreenCountdownAndTooltipState.field_l = 0;
              LoginMethodCookie.playSoundEffect(96, param0 + 12, 0, 31, 100);
              LoginMethodCookie.playSoundEffect(255, 12, 1200, 36, 100);
            }
          }
        } else {
          AccountRequestState.field_d = AccountRequestState.field_d + 1;
          UtcCalendarAndPacketHelpers.field_c = 1;
          SpriteAlignmentAndEntityQueue.insertPlayfieldCompanion(-119, new PlayfieldEntity(0, -128, -24, 6));
          SpriteAlignmentAndEntityQueue.insertPlayfieldCompanion(param0 ^ -124, new PlayfieldEntity(0, -128, 24, 6));
          FullscreenCountdownAndTooltipState.field_l = 0;
          LoginMethodCookie.playSoundEffect(96, 12, 0, 31, 100);
          LoginMethodCookie.playSoundEffect(255, 12, 1200, 36, 100);
        }
        if (param0 != 0) {
          field_E = 'ﾌ';
        }
    }

    final void upgradeCentralCompanion(int param0) {
        int var3;
        ResourceArchive var4;
        var3 = field_A;
        if (param0 != -19049) {
          var4 = (ResourceArchive) null;
          StarCannon.initializeAccountInterface((ResourceArchive) null, false, 0, (ResourceArchive) null, (ResourceArchive) null);
        }
        if (PlayfieldEntity.field_w != 0) {
          if (PlayfieldEntity.field_w != 1) {
            if (PlayfieldEntity.field_w >= 4) {
              if (LoginCredentials.field_c == 0) {
                LoginCredentials.field_c = 1;
                SpriteAlignmentAndEntityQueue.insertPlayfieldCompanion(param0 ^ 18960, new PlayfieldEntity(0, -128, 0, 13));
                FullscreenCountdownAndTooltipState.field_l = 0;
                LoginMethodCookie.playSoundEffect(96, 12, 0, 46, 100);
                LoginMethodCookie.playSoundEffect(255, param0 ^ -19045, 1200, 38, 100);
                if (UtcCalendarAndPacketHelpers.field_c == 5) {
                  ProgressMessageDialog.unlockAchievement(249, false, 6);
                }
              }
            } else {
              PlayfieldEntity.field_w = PlayfieldEntity.field_w + 1;
              FullscreenCountdownAndTooltipState.field_l = 0;
              AccountRequestState.field_d = AccountRequestState.field_d + 1;
              LoginMethodCookie.playSoundEffect(96, 12, 0, 29, 100);
              LoginMethodCookie.playSoundEffect(255, 12, 1200, 40, 100);
            }
          } else {
            PlayfieldEntity.field_w = 2;
            FullscreenCountdownAndTooltipState.field_l = 0;
            AccountRequestState.field_d = AccountRequestState.field_d + 1;
            LoginMethodCookie.playSoundEffect(96, 12, 0, 29, 100);
            LoginMethodCookie.playSoundEffect(255, 12, 1200, 40, 100);
          }
        } else {
          PlayfieldEntity.field_w = 1;
          AccountRequestState.field_d = AccountRequestState.field_d + 1;
          SpriteAlignmentAndEntityQueue.insertPlayfieldCompanion(-121, new PlayfieldEntity(0, -128, 0, 8));
          FullscreenCountdownAndTooltipState.field_l = 0;
          LoginMethodCookie.playSoundEffect(96, 12, 0, 29, 100);
          LoginMethodCookie.playSoundEffect(255, param0 ^ -19045, 1200, 40, 100);
        }
    }

    public final void init() {
        this.startWithDefaultSize(-15028, 10, "starcannon");
    }

    private final void spawnWaveForModeThree(int param0) {
        PlayfieldEntity stackIn_43_0 = null;
        boolean stackIn_44_1 = false;
        PlayfieldEntity stackIn_53_0 = null;
        boolean stackIn_54_1 = false;
        PlayfieldEntity stackIn_63_0 = null;
        boolean stackIn_64_1 = false;
        PlayfieldEntity stackIn_71_0 = null;
        boolean stackIn_72_1 = false;
        int var2;
        int var3;
        int var4;
        Object var5;
        PlayfieldEntity var6;
        int var7;
        PlayfieldEntity var7_ref_bf;
        PlayfieldEntity var8;
        int var9;
        PlayfieldEntity var7_ref_bfLifetime1;
        var9 = field_A;
        var2 = Windows1252AndPowerupState.field_c + 5;
        if ((5 + ResourceArchive.field_c[PendingAchievementStatusRequest.field_h]) < var2 &&
          ResourceArchive.field_c[PendingAchievementStatusRequest.field_h] >= Windows1252AndPowerupState.field_c) {
          var2 = 5 + ResourceArchive.field_c[PendingAchievementStatusRequest.field_h];
        }
        regionExit1: {
          var3 = FullscreenNoticeResources.nextGameplayRandomInt(-126, 640);
          var4 = -64 + FrameTimer.field_e.field_f + FullscreenNoticeResources.nextGameplayRandomInt(38, 128);
          var5 = null;
          var7 = var2;
          if (var7 != 1 &&
            var7 != 2 &&
            var7 != 3) {
            if (4 == var7) {
              WhirlpoolHasher.field_e = var2 * 25 + 75;
              AccountRegistrationPanel.field_y.addLast(122, new PlayfieldEntity(var3, -64, var4, 4));
            } else {
              if (var7 == 5) {
                WhirlpoolHasher.field_e = 0;
                var4 = FullscreenNoticeResources.nextGameplayRandomInt(param0 + 129, 128) + (var3 - 64);
                for (var7 = 0; var7 < 5; var7++) {
                  var8 = new PlayfieldEntity(var3, 64 * -var7 - 64, var4, 2);
                  var8.field_h = (PlayfieldEntity) (var5);
                  stackIn_43_0 = var8;
                  stackIn_44_1 = (var7 != 1) && (var7 != 4);
                  stackIn_43_0.field_p = stackIn_44_1;
                  if (var7 == 0) {
                    var5 = var8;
                  }
                  AccountRegistrationPanel.field_y.addLast(param0 ^ -138, var8);
                }
              } else if (9 != var7 &&
                11 != var7) {
                if (var7 == 6) {
                  WhirlpoolHasher.field_e = WhirlpoolHasher.field_e + 250;
                  var7_ref_bf = new PlayfieldEntity(320, -256, var4, 11);
                  AccountRegistrationPanel.field_y.addLast(param0 ^ -170, var7_ref_bf);
                  FullscreenCountdownAndTooltipState.field_l = 0;
                  Windows1252AndPowerupState.field_c = 2;
                  LoginMethodCookie.playSoundEffect(255, 12, 0, 41, 100);
                  ArchiveProvider.field_f.removeOwnedListener(ResizableModalDialog.field_P);
                  ResizableModalDialog.field_P.resetWhileDetached();
                  ResizableModalDialog.field_P = ProxySocketConnector.field_h;
                  ArchiveProvider.field_f.addListener(ResizableModalDialog.field_P);
                  ResizableModalDialog.field_P.setTrackerPlaybackGain(ByteArrayPoolSupport.field_b);
                  break regionExit1;
                }
                if (var7 == 10) {
                  WhirlpoolHasher.field_e = WhirlpoolHasher.field_e + 250;
                  var7_ref_bfLifetime1 = new PlayfieldEntity(320, -256, var4, 15);
                  AccountRegistrationPanel.field_y.addLast(69, var7_ref_bfLifetime1);
                  FullscreenCountdownAndTooltipState.field_l = 0;
                  Windows1252AndPowerupState.field_c = 6;
                  LoginMethodCookie.playSoundEffect(255, 12, 0, 41, 100);
                  ArchiveProvider.field_f.removeOwnedListener(ResizableModalDialog.field_P);
                  ResizableModalDialog.field_P.resetWhileDetached();
                  ResizableModalDialog.field_P = ProxySocketConnector.field_h;
                  ArchiveProvider.field_f.addListener(ResizableModalDialog.field_P);
                  ResizableModalDialog.field_P.setTrackerPlaybackGain(ByteArrayPoolSupport.field_b);
                  break regionExit1;
                }
                if (7 == var7) {
                  WhirlpoolHasher.field_e = 0;
                  for (var7 = 0; var7 < 5; var7++) {
                    var8 = new PlayfieldEntity(var3, 64 * -var7 - 64, var4, 1);
                    stackIn_63_0 = var8;
                    stackIn_64_1 = (var7 != 1) && (var7 != 4);
                    stackIn_63_0.field_p = stackIn_64_1;
                    AccountRegistrationPanel.field_y.addLast(101, var8);
                  }
                  break regionExit1;
                }
                if (var7 != 8 &&
                  var7 != 13) {
                  if (var7 != 12 &&
                    14 != var7) {
                    if ((var7 == 15)) {
                      var6 = new PlayfieldEntity(320, -256, var4, 16);
                      AccountRegistrationPanel.field_y.addLast(97, var6);
                      DraggableWidgetContainer.field_C = var6.field_k;
                      Windows1252AndPowerupState.field_c = 1 + ResourceArchive.field_c[PendingAchievementStatusRequest.field_h];
                      FullscreenCountdownAndTooltipState.field_l = 0;
                      AccountRequestState.field_d = AccountRequestState.field_d + 1;
                      LoginMethodCookie.playSoundEffect(255, param0 ^ -244, 0, 41, 100);
                      ArchiveProvider.field_f.removeOwnedListener(ResizableModalDialog.field_P);
                      ResizableModalDialog.field_P.resetWhileDetached();
                      ResizableModalDialog.field_P = ProxySocketConnector.field_h;
                      ArchiveProvider.field_f.addListener(ResizableModalDialog.field_P);
                      ResizableModalDialog.field_P.setTrackerPlaybackGain(ByteArrayPoolSupport.field_b);
                    }
                  } else {
                    WhirlpoolHasher.field_e = 175;
                    AccountRegistrationPanel.field_y.addLast(82, new PlayfieldEntity(var3, -64, var4, 4));
                  }
                  break regionExit1;
                }
                WhirlpoolHasher.field_e = 0;
                var4 = FullscreenNoticeResources.nextGameplayRandomInt(-128, 128) + (var3 - 64);
                for (var7 = 0; 5 > var7; var7++) {
                  var8 = new PlayfieldEntity(var3, 64 * -var7 - 64, var4, 2);
                  stackIn_71_0 = var8;
                  stackIn_72_1 = (1 != var7) && (var7 != 4);
                  stackIn_71_0.field_p = stackIn_72_1;
                  var8.field_h = (PlayfieldEntity) (var5);
                  if (var7 == 0) {
                    var5 = var8;
                  }
                  AccountRegistrationPanel.field_y.addLast(param0 ^ -145, var8);
                }
              } else {
                WhirlpoolHasher.field_e = 0;
                for (var7 = -8; var7 < 8; var7++) {
                  var8 = new PlayfieldEntity(var7 * 24 + 320, -Math.abs(-64 + var7 * 64), 320 + var7 * 24, 1);
                  stackIn_53_0 = var8;
                  stackIn_54_1 = (1 != var7) && (var7 != 4);
                  stackIn_53_0.field_p = stackIn_54_1;
                  AccountRegistrationPanel.field_y.addLast(123, var8);
                }
                break regionExit1;
              }
            }
            break regionExit1;
          }
          WhirlpoolHasher.field_e = var2 * 25 + 75;
          AccountRegistrationPanel.field_y.addLast(122, new PlayfieldEntity(var3, -64, var4, 4));
        }
        if (param0 != -256) {
          field_y = (int[]) null;
        }
    }

    private final void spawnWaveForModeZero(int param0) {
        int stackIn_50_0 = 0;
        int stackIn_51_1 = 0;
        int stackIn_70_0 = 0;
        int stackIn_71_1 = 0;
        int stackIn_82_0 = 0;
        int stackIn_83_1 = 0;
        int var2;
        int var3;
        int var4;
        Object var5;
        PlayfieldEntity var6;
        int var7;
        Object var7_ref;
        PlayfieldEntity var8;
        int var8_int;
        PlayfieldEntity var9;
        int var10;
        int var7Lifetime1;
        int var8_intLifetime1;
        Object var7_refLifetime1;
        PlayfieldEntity var8Lifetime1;
        PlayfieldEntity var9Lifetime1;
        PlayfieldEntity var8Lifetime2;
        var10 = field_A;
        var2 = FullscreenNoticeResources.nextGameplayRandomInt(-128, 3) + Windows1252AndPowerupState.field_c;
        if (ResourceArchive.field_c[PendingAchievementStatusRequest.field_h] < var2 &&
          ResourceArchive.field_c[PendingAchievementStatusRequest.field_h] >= Windows1252AndPowerupState.field_c) {
          var2 = ResourceArchive.field_c[PendingAchievementStatusRequest.field_h];
        }
        if (param0 != 0) {
          field_C = (String) null;
        }
        var3 = FullscreenNoticeResources.nextGameplayRandomInt(-126, 640);
        var4 = -64 + (FrameTimer.field_e.field_f + FullscreenNoticeResources.nextGameplayRandomInt(91, 128));
        if (var2 == 6 &&
          HighscoreAndBackdropResources.field_g) {
          var2 = 12;
        }
        boolean decompiledFrameRemainder0 = true;
        boolean decompiledFrameCompleted0 = true;
        var7 = var2;
        if (0 == var7) {
          var4 = var3;
        } else {
          if (var7 != 1) {
            boolean decompiledFrameCompleted1 = true;
            if (var7 != 2 &&
              var7 != 5) {
              if (var7 != 3 &&
                var7 != 9 &&
                var7 != 11) {
                if (4 != var7 &&
                  10 != var7) {
                  if (var7 == 6) {
                    WhirlpoolHasher.field_e = 100;
                    var7_ref = null;
                    var8_int = 0;
                    while (true) {
                      stackIn_70_0 = var8_int;
                      if (WhirlpoolHasher.field_l == 2) {
                        stackIn_71_1 = 2;
                      } else {
                        stackIn_71_1 = 1;
                      }
                      if (stackIn_70_0 >= stackIn_71_1) {
                        decompiledFrameCompleted1 = false;
                        break;
                      }
                      var9 = new PlayfieldEntity(var3, -var8_int * 64 - 64, FullscreenNoticeResources.nextGameplayRandomInt(param0 + 76, 128) - 64, 5);
                      var9.field_h = (PlayfieldEntity) (var7_ref);
                      var9.field_p = true;
                      AccountRegistrationPanel.field_y.addLast(125, var9);
                      var7_ref = var9;
                      var8_int++;
                    }
                  }
                  if (decompiledFrameCompleted1) {
                    if (var7 == 7) {
                      WhirlpoolHasher.field_e = 0;
                      for (var7 = 0; var7 < 5; var7++) {
                        AccountRegistrationPanel.field_y.addLast(126, new PlayfieldEntity(var3, -64 + 64 * -var7, var4, 1));
                      }
                      decompiledFrameRemainder0 = false;
                    }
                    else {
                      if (var7 != 8 &&
                        var7 != 13) {
                        if (var7 != 12 &&
                          var7 != 14) {
                          if ((var7 == 15)) {
                            var6 = new PlayfieldEntity(320, -256, var4, 11);
                            AccountRegistrationPanel.field_y.addLast(101, var6);
                            DraggableWidgetContainer.field_C = var6.field_k;
                            Windows1252AndPowerupState.field_c = 1 + ResourceArchive.field_c[PendingAchievementStatusRequest.field_h];
                            AccountRequestState.field_d = AccountRequestState.field_d + 1;
                            FullscreenCountdownAndTooltipState.field_l = 0;
                            LoginMethodCookie.playSoundEffect(255, 12, 0, 41, 100);
                            ArchiveProvider.field_f.removeOwnedListener(ResizableModalDialog.field_P);
                            ResizableModalDialog.field_P.resetWhileDetached();
                            ResizableModalDialog.field_P = ProxySocketConnector.field_h;
                            ArchiveProvider.field_f.addListener(ResizableModalDialog.field_P);
                            ResizableModalDialog.field_P.setTrackerPlaybackGain(ByteArrayPoolSupport.field_b);
                          }
                        } else {
                          WhirlpoolHasher.field_e = 175;
                          AccountRegistrationPanel.field_y.addLast(77, new PlayfieldEntity(var3, -64, var4, 4));
                        }
                        decompiledFrameRemainder0 = false;
                      }
                      else {
                        var5 = null;
                        WhirlpoolHasher.field_e = 0;
                        var4 = -64 + var3 + FullscreenNoticeResources.nextGameplayRandomInt(-127, 128);
                        var7 = 0;
                        while (true) {
                          stackIn_82_0 = ~var7;
                          if (2 == WhirlpoolHasher.field_l) {
                            stackIn_83_1 = 10;
                          } else {
                            stackIn_83_1 = 5;
                          }
                          if (stackIn_82_0 <= ~stackIn_83_1) {
                            decompiledFrameCompleted0 = false;
                            break;
                          }
                          var8 = new PlayfieldEntity(var3, -var7 * 64 - 64, var4, 2);
                          var8.field_h = (PlayfieldEntity) (var5);
                          if (var7 == 0) {
                            var5 = var8;
                          }
                          AccountRegistrationPanel.field_y.addLast(param0 + 69, var8);
                          var7++;
                        }
                      }
                    }
                  }
                }
                if ((decompiledFrameRemainder0) &&
                  (decompiledFrameCompleted1) &&
                  (decompiledFrameCompleted0)) {
                  WhirlpoolHasher.field_e = 0;
                  for (var7 = 0; var7 < 5; var7++) {
                    AccountRegistrationPanel.field_y.addLast(param0 ^ 74, new PlayfieldEntity(var3, -var7 * 64 - 64, var3, 1));
                  }
                }
              } else {
                WhirlpoolHasher.field_e = 0;
                for (var7 = -8; var7 < 8; var7++) {
                  var8Lifetime2 = new PlayfieldEntity(var7 * 24 + 320, -Math.abs(-64 + var7 * 64), 320 + var7 * 24, 1);
                  var8Lifetime2.field_p = true;
                  AccountRegistrationPanel.field_y.addLast(107, var8Lifetime2);
                }
              }
              if ((decompiledFrameRemainder0) &&
                (decompiledFrameCompleted1)) {
                decompiledFrameRemainder0 = !(decompiledFrameCompleted0);
              }
            }
            if ((decompiledFrameRemainder0) &&
              (decompiledFrameCompleted1) &&
              (decompiledFrameCompleted0)) {
              WhirlpoolHasher.field_e = 0;
              var7_refLifetime1 = null;
              var8_intLifetime1 = 0;
              while (true) {
                stackIn_50_0 = ~var8_intLifetime1;
                if (WhirlpoolHasher.field_l == 2) {
                  stackIn_51_1 = 10;
                } else {
                  stackIn_51_1 = 5;
                }
                if (stackIn_50_0 <= ~stackIn_51_1) {
                  break;
                }
                var9Lifetime1 = new PlayfieldEntity(var3, -var8_intLifetime1 * 64 - 64, var4, 2);
                var9Lifetime1.field_h = (PlayfieldEntity) (var7_refLifetime1);
                var9Lifetime1.field_p = true;
                AccountRegistrationPanel.field_y.addLast(param0 ^ 102, var9Lifetime1);
                if (var8_intLifetime1 == 0) {
                  var7_refLifetime1 = var9Lifetime1;
                }
                var8_intLifetime1++;
              }
            }
            if (decompiledFrameRemainder0) {
              decompiledFrameRemainder0 = !(decompiledFrameCompleted0);
            }
          }
        }
        if ((decompiledFrameRemainder0) &&
          (decompiledFrameCompleted0)) {
          WhirlpoolHasher.field_e = 0;
          for (var7Lifetime1 = 0; var7Lifetime1 < 5; var7Lifetime1++) {
            var8Lifetime1 = new PlayfieldEntity(var3, -64 + 64 * -var7Lifetime1, var4, 1);
            var8Lifetime1.field_p = true;
            AccountRegistrationPanel.field_y.addLast(65, var8Lifetime1);
          }
        }

    }

    final void updateClient(int param0) {
        boolean stackIn_6_1 = false;
        boolean stackIn_39_1 = false;
        int var2;
        int var3;
        int var4;
        Object var5;
        PendingAchievementSubmission var5_ref;
        int var2Lifetime1;
        var5 = null;
        var4 = field_A;
        LogoMeshAndSoftwareDrawing.field_f.serviceOutput();
        EventQueueAndGameDataSupport.field_d.serviceOutput();
        if (null != MenuSelectionInput.field_a &&
          MenuSelectionInput.field_a.focusLost) {
          PendingHighscoreSubmission.exitFullscreenAndRestoreCanvas(0);
          ProxyAuthenticationRequiredException.dismissSessionMenu(-36);
        }
        stackIn_6_1 = (MenuSelectionInput.field_a != null);
        this.serviceFramework(stackIn_6_1, -1);
        if (param0 != 320) {
          this.disposeClient(-100);
        }
        if (StripedProgressWidget.field_E) {
          this.reopenAssetArchives(-23523);
          StripedProgressWidget.field_E = false;
        }
        if (ProxyAuthenticationRequiredException.shouldShowClientLoadingView(4)) {
          this.updateLoginFlow((byte) -90);
          if (ProxyAuthenticationRequiredException.shouldShowClientLoadingView(4)) {
            if (!NodeHashTableWithCursor.isLoadingViewReady((byte) -78)) {
              return;
            }
            this.loadGameAssetsAndInitialize(false, -1444);
            return;
          }
        }
        if (!ContactListEntry.field_ib) {
          this.loadGameAssetsAndInitialize(true, param0 ^ -1252);
        } else {
          if (null != RankedRowsAndReconnectState.field_a) {
            if (RankedRowsAndReconnectState.field_a.field_n) {
              BenefitsScreenResources.field_c = BenefitsScreenResources.field_c | RankedRowsAndReconnectState.field_a.field_k;
              ValidationStatusIcon.field_H = ValidationStatusIcon.field_H & ~RankedRowsAndReconnectState.field_a.field_k;
              RankedRowsAndReconnectState.field_a = null;
              RegistrationAgreementPane.settleAccountDialogAnimations(122);
              ConfirmedEmailAvailabilityValidator.initializeGameMenuScreens((byte) -117);
              if (field_z == 5 &&
                ValidationStatusIcon.field_H == 0) {
                field_z = 2;
                UsernameLoginCredentials.transitionToMenu(param0 ^ -312, 2, false);
              }
            }
          } else {
            if (!CheckBoxWidget.isSessionMenuActive(-23093)) {
              if (BoundedRandomAccessFile.refreshSessionRetryAndCheckLoginStage(false)) {
                stackIn_39_1 = (null != MenuSelectionInput.field_a);
                var2 = AccountMenuAndOfferState.pollAccountMenuActions((NetworkGameClient) (this), stackIn_39_1, (byte) 112);
                if (var2 == 1) {
                  PendingHighscoreSubmission.exitFullscreenAndRestoreCanvas(0);
                }
                if (var2 == 2) {
                  if (null != MenuSelectionInput.field_a) {
                    PendingHighscoreSubmission.exitFullscreenAndRestoreCanvas(0);
                  }
                  TextLineMetrics.openQuitPage(DelayedPacketAndLoginHelpers.getActiveApplet(72), 337033697);
                }
                if (2364824 == var2) {
                  AlphaWidgetContainer.clearStaticReferences(-1);
                }
              } else {
                this.updateMenuBackground(true);
              }
            } else {
              if (TextLineMetrics.field_e != 0) {
                this.updateMenuBackground(true);
              } else {
                var2 = TextLayout.pollMenuAction(31380);
                if (var2 == 2) {
                  PendingHighscoreSubmission.exitFullscreenAndRestoreCanvas(0);
                }
                if (var2 == 3) {
                  NanoFrameTimer.applyAccountOverlayTheme(240, 12, 22, DisplayMode.field_f, 18, 320, DisplayMode.field_f, 12, PowerupDescriptionsAndTypes.field_b, param0 - 331, 12, true);
                }
                if (var2 == 4) {
                  PendingRankingTableRequest.beginAccountMenuFade(0, (byte) 60, 0);
                }
                if (!CheckBoxWidget.isSessionMenuActive(param0 - 23413)) {
                  IndexedSpriteLoadingAndMenuGraphics.field_a[field_z].initializeMenuSelection(true, 0);
                }
              }
            }
          }
        }
        if (!MouseInput.isOfflineMode(34)) {
          while (true) {
            var5_ref = (PendingAchievementSubmission) (SecondaryNodeDeque.field_e.removeFirst((byte) 39));
            if (var5_ref == null) {
              break;
            }
            BufferedSocket.enqueueAchievementSubmission(4, (byte) -41, var5_ref);
          }
        }
        WhirlpoolHasher.flushPendingGamePackets(0, (byte) 95);
        while (DelayedPacketAndLoginHelpers.pollIncomingGamePacket(LoginCredentialType.field_k, (byte) -99)) {
          this.dispatchCommonPacket(true);
        }
        var2Lifetime1 = 0;
        if (RichTextLayout.isOnlineLoginStageDisconnected((byte) -91)) {
          var3 = this.reconnectAndResendRequests((byte) 58);
          if (var3 == 2) {
            var2Lifetime1 = 1;
          }
        }
        if (var2Lifetime1 != 0) {
          NodeHashTableWithCursor.requestLeaderboardReconnect(10, (Sprite[]) null, 240, DropTargetWidgetContainer.field_y.field_r, (Sprite[]) null, PowerupDescriptionsAndTypes.field_b.field_q + PowerupDescriptionsAndTypes.field_b.field_r, PowerupDescriptionsAndTypes.field_b, 10, DropTargetWidgetContainer.field_y, 320, 10, DropTargetWidgetContainer.field_y.field_q + DropTargetWidgetContainer.field_y.field_r, 25574, PowerupDescriptionsAndTypes.field_b.field_r);
        }
    }

    private final void loadGameAssetsAndInitialize(boolean param0, int param1) {
        Sprite dupTemp$0 = null;
        int var8 = 0;
        int var7 = 0;
        Object var3;
        SoundCache var3_ref;
        int var4_int;
        Sprite[] var4;
        IndexedSprite[] var4_array;
        int var5_int;
        Sprite var5;
        Object var5_ref;
        Sprite var6_ref_hl;
        int var6;
        Sprite var7_ref_hl;
        Sprite var8_ref_hl;
        int[] var10;
        int var11;
        int var12;
        int var13;
        int var14;
        Sprite[] var15;
        Sprite[] var16;
        Sprite var17;
        Sprite[] var18;
        int[] var19;
        Sprite[] var20;
        Sprite var21;
        Sprite[] var22;
        Sprite var23;
        int[] var24;
        int var4_intLifetime1;
        int var4_intLifetime2;
        int var5_intLifetime1;
        int var11Lifetime1;
        var12 = field_A;
        if (param1 != -1444) {
          this.updateClient(66);
        }
        PowerupType.initializeMenuLabels(false);
        if (param0) {
          IndexedSpriteState.updateAccountDialogInput(MusicTrackData.field_I, 150);
        }
        if (null == PulseLaserAndInputState.field_c) {
          if (RegistrationAndArchiveErrorText.field_h.ensureIndexLoaded((byte) 118) &&
            RegistrationAndArchiveErrorText.field_h.tryLoadAllGroups(param1 + 31185)) {
            if (AccountNameAvailabilityValidator.field_p.ensureIndexLoaded((byte) 95) &&
              AccountNameAvailabilityValidator.field_p.tryLoadAllGroups(29741)) {
              if (RichTextLayout.field_l.ensureIndexLoaded((byte) 109) &&
                RichTextLayout.field_l.tryLoadAllGroups(29741)) {
                if (ValidationStatusIcon.field_F.ensureIndexLoaded((byte) 119) &&
                  ValidationStatusIcon.field_F.tryLoadAllGroups(29741)) {
                  if (BoundedRandomAccessFile.field_c.ensureIndexLoaded((byte) 127) &&
                    BoundedRandomAccessFile.field_c.tryLoadAllGroups(29741)) {
                    if (FrameTimer.field_f.ensureIndexLoaded((byte) 103) &&
                      FrameTimer.field_f.tryLoadGroupByName("basic", -9883)) {
                      LoginIdentifier.setLoadingProgress(StripedProgressWidget.field_z, -13923, 70.0f);
                      this.renderClientFrame((byte) 22);
                      if (!param0) {
                        return;
                      }
                      RegistrationAgreementPane.settleAccountDialogAnimations(param1 ^ -1478);
                      PulseLaserAndInputState.field_c = new PcmSample[48];
                      PulseLaserAndInputState.field_c[0] = SynthesizedSoundEffect.loadByName(RegistrationAndArchiveErrorText.field_h, "", "SC_bossdamage").toPcmSample();
                      PulseLaserAndInputState.field_c[1] = SynthesizedSoundEffect.loadByName(RegistrationAndArchiveErrorText.field_h, "", "SC_bossdestroy").toPcmSample();
                      PulseLaserAndInputState.field_c[2] = SynthesizedSoundEffect.loadByName(RegistrationAndArchiveErrorText.field_h, "", "SC_collect1").toPcmSample();
                      PulseLaserAndInputState.field_c[7] = SynthesizedSoundEffect.loadByName(RegistrationAndArchiveErrorText.field_h, "", "SC_enemydamage2").toPcmSample();
                      PulseLaserAndInputState.field_c[8] = SynthesizedSoundEffect.loadByName(RegistrationAndArchiveErrorText.field_h, "", "SC_enemydamage3").toPcmSample();
                      PulseLaserAndInputState.field_c[9] = SynthesizedSoundEffect.loadByName(RegistrationAndArchiveErrorText.field_h, "", "SC_enemydestroy3").toPcmSample();
                      PulseLaserAndInputState.field_c[10] = SynthesizedSoundEffect.loadByName(RegistrationAndArchiveErrorText.field_h, "", "SC_enemydestroy4").toPcmSample();
                      PulseLaserAndInputState.field_c[3] = SynthesizedSoundEffect.loadByName(RegistrationAndArchiveErrorText.field_h, "", "SC_enemyfire1").toPcmSample();
                      PulseLaserAndInputState.field_c[4] = SynthesizedSoundEffect.loadByName(RegistrationAndArchiveErrorText.field_h, "", "SC_enemyfire2").toPcmSample();
                      PulseLaserAndInputState.field_c[5] = SynthesizedSoundEffect.loadByName(RegistrationAndArchiveErrorText.field_h, "", "SC_enemyfire3").toPcmSample();
                      PulseLaserAndInputState.field_c[6] = SynthesizedSoundEffect.loadByName(RegistrationAndArchiveErrorText.field_h, "", "SC_enemyfire4").toPcmSample();
                      PulseLaserAndInputState.field_c[19] = SynthesizedSoundEffect.loadByName(RegistrationAndArchiveErrorText.field_h, "", "SC_playerdestroy").toPcmSample();
                      PulseLaserAndInputState.field_c[20] = SynthesizedSoundEffect.loadByName(RegistrationAndArchiveErrorText.field_h, "", "SC_backcannon").toPcmSample();
                      PulseLaserAndInputState.field_c[21] = SynthesizedSoundEffect.loadByName(RegistrationAndArchiveErrorText.field_h, "", "SC_FOLLOWERFIRE").toPcmSample();
                      PulseLaserAndInputState.field_c[11] = SynthesizedSoundEffect.loadByName(RegistrationAndArchiveErrorText.field_h, "", "SC_playerfire1").toPcmSample();
                      PulseLaserAndInputState.field_c[12] = SynthesizedSoundEffect.loadByName(RegistrationAndArchiveErrorText.field_h, "", "SC_playerfire2").toPcmSample();
                      PulseLaserAndInputState.field_c[13] = SynthesizedSoundEffect.loadByName(RegistrationAndArchiveErrorText.field_h, "", "SC_helix_1").toPcmSample();
                      PulseLaserAndInputState.field_c[14] = SynthesizedSoundEffect.loadByName(RegistrationAndArchiveErrorText.field_h, "", "SC_helix_2").toPcmSample();
                      PulseLaserAndInputState.field_c[15] = SynthesizedSoundEffect.loadByName(RegistrationAndArchiveErrorText.field_h, "", "SC_helix_3").toPcmSample();
                      PulseLaserAndInputState.field_c[16] = SynthesizedSoundEffect.loadByName(RegistrationAndArchiveErrorText.field_h, "", "SC_lance_1").toPcmSample();
                      PulseLaserAndInputState.field_c[17] = SynthesizedSoundEffect.loadByName(RegistrationAndArchiveErrorText.field_h, "", "SC_lance_2").toPcmSample();
                      PulseLaserAndInputState.field_c[18] = SynthesizedSoundEffect.loadByName(RegistrationAndArchiveErrorText.field_h, "", "SC_lance_3").toPcmSample();
                      PulseLaserAndInputState.field_c[22] = SynthesizedSoundEffect.loadByName(RegistrationAndArchiveErrorText.field_h, "", "SC_rewind_activated_part1").toPcmSample();
                      PulseLaserAndInputState.field_c[23] = SynthesizedSoundEffect.loadByName(RegistrationAndArchiveErrorText.field_h, "", "SC_rewind_installed").toPcmSample();
                      PulseLaserAndInputState.field_c[24] = SynthesizedSoundEffect.loadByName(RegistrationAndArchiveErrorText.field_h, "", "SC_seekermine_explode").toPcmSample();
                      PulseLaserAndInputState.field_c[25] = SynthesizedSoundEffect.loadByName(RegistrationAndArchiveErrorText.field_h, "", "SC_shield_discharged").toPcmSample();
                      PulseLaserAndInputState.field_c[26] = SynthesizedSoundEffect.loadByName(RegistrationAndArchiveErrorText.field_h, "", "SC_shield_rearm").toPcmSample();
                      PulseLaserAndInputState.field_c[27] = SynthesizedSoundEffect.loadByName(RegistrationAndArchiveErrorText.field_h, "", "SC_shieldburst").toPcmSample();
                      PulseLaserAndInputState.field_c[28] = SynthesizedSoundEffect.loadByName(RegistrationAndArchiveErrorText.field_h, "", "SC_thruster_upgrade").toPcmSample();
                      PulseLaserAndInputState.field_c[29] = SynthesizedSoundEffect.loadByName(RegistrationAndArchiveErrorText.field_h, "", "SC_rearcannon_upgrade").toPcmSample();
                      PulseLaserAndInputState.field_c[30] = SynthesizedSoundEffect.loadByName(RegistrationAndArchiveErrorText.field_h, "", "SC_shield_upgraded").toPcmSample();
                      PulseLaserAndInputState.field_c[31] = SynthesizedSoundEffect.loadByName(RegistrationAndArchiveErrorText.field_h, "", "SC_sidecannons_upgrade").toPcmSample();
                      PulseLaserAndInputState.field_c[46] = SynthesizedSoundEffect.loadByName(RegistrationAndArchiveErrorText.field_h, "", "SC_xenon_operational").toPcmSample();
                      PulseLaserAndInputState.field_c[47] = SynthesizedSoundEffect.loadByName(RegistrationAndArchiveErrorText.field_h, "", "SC_xenonbeamshot").toPcmSample();
                      PulseLaserAndInputState.field_c[32] = VorbisSample.loadByName(AccountNameAvailabilityValidator.field_p, "", "SC_systems malfunction").decodeAllToPcm();
                      PulseLaserAndInputState.field_c[39] = VorbisSample.loadByName(AccountNameAvailabilityValidator.field_p, "", "SC_VOC_54321").decodeAllToPcm();
                      PulseLaserAndInputState.field_c[40] = VorbisSample.loadByName(AccountNameAvailabilityValidator.field_p, "", "SC_VOC_back cannons upgraded").decodeAllToPcm();
                      PulseLaserAndInputState.field_c[41] = VorbisSample.loadByName(AccountNameAvailabilityValidator.field_p, "", "SC_VOC_hostile mothership approaching").decodeAllToPcm();
                      PulseLaserAndInputState.field_c[42] = VorbisSample.loadByName(AccountNameAvailabilityValidator.field_p, "", "SC_VOC_powerup collected").decodeAllToPcm();
                      PulseLaserAndInputState.field_c[43] = VorbisSample.loadByName(AccountNameAvailabilityValidator.field_p, "", "SC_VOC_returning to normal space").decodeAllToPcm();
                      PulseLaserAndInputState.field_c[44] = VorbisSample.loadByName(AccountNameAvailabilityValidator.field_p, "", "SC_VOC_rewind module activated").decodeAllToPcm();
                      PulseLaserAndInputState.field_c[45] = VorbisSample.loadByName(AccountNameAvailabilityValidator.field_p, "", "SC_VOC_rewind module installed").decodeAllToPcm();
                      PulseLaserAndInputState.field_c[33] = VorbisSample.loadByName(AccountNameAvailabilityValidator.field_p, "", "SC_VOC_shield discharged").decodeAllToPcm();
                      PulseLaserAndInputState.field_c[34] = VorbisSample.loadByName(AccountNameAvailabilityValidator.field_p, "", "SC_VOC_shield rearmed").decodeAllToPcm();
                      PulseLaserAndInputState.field_c[35] = VorbisSample.loadByName(AccountNameAvailabilityValidator.field_p, "", "SC_VOC_shields upgraded").decodeAllToPcm();
                      PulseLaserAndInputState.field_c[36] = VorbisSample.loadByName(AccountNameAvailabilityValidator.field_p, "", "SC_VOC_side cannons upgraded").decodeAllToPcm();
                      PulseLaserAndInputState.field_c[37] = VorbisSample.loadByName(AccountNameAvailabilityValidator.field_p, "", "SC_VOC_thrusters upgraded").decodeAllToPcm();
                      PulseLaserAndInputState.field_c[38] = VorbisSample.loadByName(AccountNameAvailabilityValidator.field_p, "", "SC_VOC_zenon beam operational").decodeAllToPcm();
                      AccountNameAvailabilityValidator.cropSoundSampleSegment(272, -3763, 3278, 39);
                      AccountNameAvailabilityValidator.cropSoundSampleSegment(0, -3763, 300, 11);
                      AccountNameAvailabilityValidator.cropSoundSampleSegment(0, -3763, 300, 12);
                      AccountNameAvailabilityValidator.cropSoundSampleSegment(50, -3763, 300, 16);
                      AccountNameAvailabilityValidator.cropSoundSampleSegment(0, param1 - 2319, 100, 17);
                      AccountNameAvailabilityValidator.cropSoundSampleSegment(0, param1 ^ 2833, 100, 18);
                      ModalDialogHost.resetFrameTimingHistory(param1 ^ -1412);
                      return;
                    }
                    LoginIdentifier.setLoadingProgress(SecondaryNodeDeque.formatArchiveGroupLoadingProgress(MenuSelectionInput.field_f, FrameTimer.field_f, (byte) -38, FullscreenNoticeType.field_a, "basic"), -13923, 60.0f);
                    return;
                  }
                  LoginIdentifier.setLoadingProgress(SecondaryNodeDeque.formatArchiveGroupLoadingProgress(LoginCredentialType.field_g, BoundedRandomAccessFile.field_c, (byte) -38, SliderWidget.field_D, ""), -13923, 50.0f);
                  return;
                }
                LoginIdentifier.setLoadingProgress(SecondaryNodeDeque.formatArchiveGroupLoadingProgress(MenuSelectionInput.field_f, ValidationStatusIcon.field_F, (byte) -38, FullscreenNoticeType.field_a, ""), param1 - 12479, 40.0f);
                return;
              }
              LoginIdentifier.setLoadingProgress(SecondaryNodeDeque.formatArchiveGroupLoadingProgress(ResizableModalDialog.field_U, RichTextLayout.field_l, (byte) -38, BitPacketBuffer.field_l, ""), -13923, 30.0f);
              return;
            }
            LoginIdentifier.setLoadingProgress(SecondaryNodeDeque.formatArchiveGroupLoadingProgress(StandardContentDialog.field_ib, AccountNameAvailabilityValidator.field_p, (byte) -38, TextLayout.field_g, ""), -13923, 20.0f);
            return;
          }
          LoginIdentifier.setLoadingProgress(SecondaryNodeDeque.formatArchiveGroupLoadingProgress(StandardContentDialog.field_ib, RegistrationAndArchiveErrorText.field_h, (byte) -38, TextLayout.field_g, ""), param1 ^ 13249, 10.0f);
          return;
        }
        if (null != RichTextLayout.field_l) {
          LoginIdentifier.setLoadingProgress(GzipDecompressor.field_d, -13923, 75.0f);
          this.renderClientFrame((byte) 22);
          var3_ref = new SoundCache(RegistrationAndArchiveErrorText.field_h, AccountNameAvailabilityValidator.field_p);
          ChatRecordAndNameSuggestionText.field_t = IntHashTable.loadMusicTrackByName(var3_ref, (byte) 84, "music/star cannon level 1 final", "", RichTextLayout.field_l);
          TextFieldValidator.field_i = IntHashTable.loadMusicTrackByName(var3_ref, (byte) 66, "music/star cannon level 2 final", "", RichTextLayout.field_l);
          BossMusicAndConnectionState.field_b = IntHashTable.loadMusicTrackByName(var3_ref, (byte) -82, "music/star cannon boss final", "", RichTextLayout.field_l);
          AccountNameAvailabilityValidator.field_p = null;
          RichTextLayout.field_l = null;
          RegistrationAndArchiveErrorText.field_h = null;
          ModalDialogHost.resetFrameTimingHistory(32);
          return;
        }
        if (ProxySocketConnector.field_f == null) {
          LoginIdentifier.setLoadingProgress(SliderWidget.field_C, -13923, 80.0f);
          this.renderClientFrame((byte) 22);
          AsyncUrlDownload.field_f = SecondaryNodeDequeIterator.loadNamedSpriteFrames("smlships", 126, "", ValidationStatusIcon.field_F);
          AccountNameAvailabilityValidator.field_j = SecondaryNodeDequeIterator.loadNamedSpriteFrames("destroyer", -121, "", ValidationStatusIcon.field_F);
          FullscreenFocusCanvas.field_e = SecondaryNodeDequeIterator.loadNamedSpriteFrames("cruiser", param1 ^ -1484, "", ValidationStatusIcon.field_F);
          PulseLaserAndInputState.field_a = SecondaryNodeDequeIterator.loadNamedSpriteFrames("cannoneer", 116, "", ValidationStatusIcon.field_F);
          IntHashTable.field_c = SecondaryNodeDequeIterator.loadNamedSpriteFrames("playership", param1 + 1407, "", ValidationStatusIcon.field_F);
          PendingRankingTableRequest.field_m = SecondaryNodeDequeIterator.loadNamedSpriteFrames("addons", 126, "", ValidationStatusIcon.field_F);
          SecondaryNodeDequeIterator.loadNamedSpriteFrames("glows", 118, "", ValidationStatusIcon.field_F);
          SliderWidget.field_E = SecondaryNodeDequeIterator.loadNamedSpriteFrames("boss", -36, "", ValidationStatusIcon.field_F);
          IndexedSpriteLoadingAndMenuGraphics.field_c = SecondaryNodeDequeIterator.loadNamedSpriteFrames("boss2", param1 ^ 1474, "", ValidationStatusIcon.field_F);
          BossSpritesAndAccountHints.field_d = SecondaryNodeDequeIterator.loadNamedSpriteFrames("boss3", 95, "", ValidationStatusIcon.field_F);
          DropTargetWidgetContainer.field_w = IndexedSpriteLoadingAndMenuGraphics.loadIndexedSpriteFramesByName(ValidationStatusIcon.field_F, "powerorbs", "", false);
          var15 = SecondaryNodeDequeIterator.loadNamedSpriteFrames("shots", -75, "", ValidationStatusIcon.field_F);
          for (var4_int = 0; 5 > var4_int; var4_int++) {
            ValidationStatusIcon.field_C[var4_int] = var15[var4_int];
          }
          var16 = SecondaryNodeDequeIterator.loadNamedSpriteFrames("shots2", -120, "", ValidationStatusIcon.field_F);
          for (var4_intLifetime1 = 0; var4_intLifetime1 < 5; var4_intLifetime1++) {
            ValidationStatusIcon.field_C[var4_intLifetime1 + 5] = var16[var4_intLifetime1];
          }
          var3 = null;
          AlphaWidgetContainer.field_B = SecondaryNodeDequeIterator.loadNamedSpriteFrames("explosion", 120, "", ValidationStatusIcon.field_F);
          LabeledWidgetContainer.field_z = SecondaryNodeDequeIterator.loadNamedSpriteFrames("explosionb", -63, "", ValidationStatusIcon.field_F);
          RankedRowsAndReconnectState.field_d = SecondaryNodeDequeIterator.loadNamedSpriteFrames("explosionc", -105, "", ValidationStatusIcon.field_F);
          RadialSelectorWidget.field_H = new Sprite[5];
          for (var4_intLifetime2 = 0; var4_intLifetime2 < 5; var4_intLifetime2++) {
            dupTemp$0 = new Sprite(32, 32);
            RadialSelectorWidget.field_H[var4_intLifetime2] = dupTemp$0;
            var17 = dupTemp$0;
            var17.bindAsRenderTarget();
            AsyncUrlDownload.field_f[-var4_intLifetime2 + 24].drawFlippedVertical(0, 0);
            var17.trimTransparentBorders();
          }
          DisplayNameSelectionPanel.field_y.setAsRasterTarget(param1 + 1333);
          ProxySocketConnector.field_f = SecondaryNodeDequeIterator.loadNamedSpriteFrames("debris", 96, "", ValidationStatusIcon.field_F);
          var4 = new Sprite[40];
          for (var5_int = 0; var5_int < 4; var5_int++) {
            var4[36 + var5_int] = ProxySocketConnector.field_f[var5_int + 12];
          }
          var13 = 0;
          var5_intLifetime1 = var13;
          while (var13 < 12) {
            var4[var13] = ProxySocketConnector.field_f[var13];
            var4[12 + var13] = ProxySocketConnector.field_f[var13].copy();
            var4[12 + var13].rotateClockwise();
            var4[24 + var13] = ProxySocketConnector.field_f[var13].copy();
            var4[24 + var13].rotateCounterclockwise();
            var13++;
          }
          ProxySocketConnector.field_f = var4;
          LoginIdentifier.field_e = SecondaryNodeDequeIterator.loadNamedSpriteFrames("fr_thin_sqr_in", -49, "", ValidationStatusIcon.field_F);
          SpriteButtonRenderer.field_v = SecondaryNodeDequeIterator.loadNamedSpriteFrames("fr_thin_sqr_ex", 119, "", ValidationStatusIcon.field_F);
          UtcCalendarAndPacketHelpers.field_a = SecondaryNodeDequeIterator.loadNamedSpriteFrames("fr_grid_sql_in", 119, "", ValidationStatusIcon.field_F);
          LoginIdentifier.field_a = SecondaryNodeDequeIterator.loadNamedSpriteFrames("fr_grid_sql_ex", 119, "", ValidationStatusIcon.field_F);
          var5 = LoginIdentifier.field_a[6];
          var6_ref_hl = LoginIdentifier.field_a[7];
          LoginIdentifier.field_a[8].field_q = 4;
          var6_ref_hl.field_q = 4;
          var5.field_q = 4;
          var7_ref_hl = UtcCalendarAndPacketHelpers.field_a[6];
          UtcCalendarAndPacketHelpers.field_a[8].field_q = 4;
          var8_ref_hl = UtcCalendarAndPacketHelpers.field_a[7];
          var8_ref_hl.field_q = 4;
          var7_ref_hl.field_q = 4;
          MatchingFieldValidator.field_l = DequeWidgetContainer.loadNamedSprite("", param1 ^ -1534, "life_icon", ValidationStatusIcon.field_F);
          PasswordErrorAndFrameResources.field_e = DequeWidgetContainer.loadNamedSprite("", 41, "main_border", ValidationStatusIcon.field_F);
          NanoFrameTimer.field_i = DequeWidgetContainer.loadNamedSprite("", 45, "main_inner", ValidationStatusIcon.field_F);
          BaseMenuWidgetStyle.field_p = SecondaryNodeDequeIterator.loadNamedSpriteFrames("menu_border", param1 ^ -1532, "", ValidationStatusIcon.field_F);
          DisplayMode.field_f = SecondaryNodeDequeIterator.loadNamedSpriteFrames("menu_innerborder", 98, "", ValidationStatusIcon.field_F);
          var18 = SecondaryNodeDequeIterator.loadNamedSpriteFrames("headers", 117, "", ValidationStatusIcon.field_F);
          LoginFieldRenderer.field_r[0] = var18[0];
          LoginFieldRenderer.field_r[3] = var18[3];
          LoginFieldRenderer.field_r[4] = var18[4];
          LoginFieldRenderer.field_r[2] = var18[2];
          LoginFieldRenderer.field_r[1] = var18[1];
          LoginFieldRenderer.field_r[5] = var18[5];
          var24 = new int[256];
          var19 = var24;
          var10 = var19;
          for (var11 = 0; 256 > var11; var11++) {
            var10[var11] = StatefulWidgetTheme.bitwiseAnd(var11 << 7, 65303) + var11;
          }
          var14 = 0;
          var11Lifetime1 = var14;
          while (var14 < 8) {
            if (LoginFieldRenderer.field_r[var14] != null) {
              ReflectionReplyAndUiResources.field_f[var14] = AlternateUsernameLoginCredentials.createSpriteGlow(5, LoginFieldRenderer.field_r[var14], true, false, var24, 255);
            }
            var14++;
          }
          ModalDialogHost.resetFrameTimingHistory(param1 + 1476);
          return;
        }
        if (null == DialogMessagePane.field_y[3]) {
          LoginIdentifier.setLoadingProgress(SliderWidget.field_C, -13923, 90.0f);
          this.renderClientFrame((byte) 22);
          DequeWidgetContainer.loadNamedSprite("", 93, "mainmenubar", ValidationStatusIcon.field_F);
          AlphaWidgetContainer.field_A = SecondaryNodeDequeIterator.loadNamedSpriteFrames("zenon", 102, "", ValidationStatusIcon.field_F);
          DequeWidgetContainer.loadNamedSprite("", 120, "moon", ValidationStatusIcon.field_F);
          DequeWidgetContainer.loadNamedSprite("", param1 ^ -1487, "stars", ValidationStatusIcon.field_F);
          LoginFieldRenderer.field_q = DequeWidgetContainer.loadNamedSprite("", param1 + 1531, "nebula", ValidationStatusIcon.field_F);
          MouseWheelSource.field_e = DequeWidgetContainer.loadNamedSprite("", 125, "titlepic", ValidationStatusIcon.field_F);
          SpriteButtonRenderer.field_r = DequeWidgetContainer.loadNamedSprite("", 91, "title2", ValidationStatusIcon.field_F);
          EventQueueAndGameDataSupport.field_b[0] = DequeWidgetContainer.loadNamedSprite("", 54, "sp0", ValidationStatusIcon.field_F);
          EventQueueAndGameDataSupport.field_b[1] = DequeWidgetContainer.loadNamedSprite("", 116, "sp1", ValidationStatusIcon.field_F);
          EventQueueAndGameDataSupport.field_b[2] = DequeWidgetContainer.loadNamedSprite("", 52, "sp2", ValidationStatusIcon.field_F);
          EventQueueAndGameDataSupport.field_b[3] = DequeWidgetContainer.loadNamedSprite("", param1 + 1531, "sp3", ValidationStatusIcon.field_F);
          EventQueueAndGameDataSupport.field_b[4] = DequeWidgetContainer.loadNamedSprite("", 43, "sp4", ValidationStatusIcon.field_F);
          EventQueueAndGameDataSupport.field_b[5] = DequeWidgetContainer.loadNamedSprite("", 44, "sp5", ValidationStatusIcon.field_F);
          EventQueueAndGameDataSupport.field_b[6] = DequeWidgetContainer.loadNamedSprite("", 93, "sp6", ValidationStatusIcon.field_F);
          EventQueueAndGameDataSupport.field_b[7] = DequeWidgetContainer.loadNamedSprite("", param1 + 1497, "sp7", ValidationStatusIcon.field_F);
          EventQueueAndGameDataSupport.field_b[8] = DequeWidgetContainer.loadNamedSprite("", 36, "sp8", ValidationStatusIcon.field_F);
          BenefitsScreenResources.field_b[0] = DequeWidgetContainer.loadNamedSprite("", 47, "s0", ValidationStatusIcon.field_F);
          BenefitsScreenResources.field_b[1] = DequeWidgetContainer.loadNamedSprite("", 107, "s1", ValidationStatusIcon.field_F);
          BenefitsScreenResources.field_b[2] = DequeWidgetContainer.loadNamedSprite("", 86, "s2", ValidationStatusIcon.field_F);
          BenefitsScreenResources.field_b[3] = DequeWidgetContainer.loadNamedSprite("", 23, "s3", ValidationStatusIcon.field_F);
          BenefitsScreenResources.field_b[4] = DequeWidgetContainer.loadNamedSprite("", 20, "s4", ValidationStatusIcon.field_F);
          BenefitsScreenResources.field_b[5] = DequeWidgetContainer.loadNamedSprite("", 82, "s5", ValidationStatusIcon.field_F);
          BenefitsScreenResources.field_b[6] = DequeWidgetContainer.loadNamedSprite("", FullscreenCountdownAndTooltipState.bitwiseXor(param1, -1506), "s6", ValidationStatusIcon.field_F);
          BenefitsScreenResources.field_b[7] = DequeWidgetContainer.loadNamedSprite("", FullscreenCountdownAndTooltipState.bitwiseXor(param1, -1419), "s7", ValidationStatusIcon.field_F);
          BenefitsScreenResources.field_b[8] = DequeWidgetContainer.loadNamedSprite("", FullscreenCountdownAndTooltipState.bitwiseXor(param1, -1423), "s8", ValidationStatusIcon.field_F);
          BenefitsScreenResources.field_b[9] = DequeWidgetContainer.loadNamedSprite("", 124, "s9", ValidationStatusIcon.field_F);
          BenefitsScreenResources.field_b[10] = DequeWidgetContainer.loadNamedSprite("", param1 + 1532, "s10", ValidationStatusIcon.field_F);
          BenefitsScreenResources.field_b[11] = DequeWidgetContainer.loadNamedSprite("", 21, "s11", ValidationStatusIcon.field_F);
          BenefitsScreenResources.field_b[12] = DequeWidgetContainer.loadNamedSprite("", FullscreenCountdownAndTooltipState.bitwiseXor(param1, -1478), "s12", ValidationStatusIcon.field_F);
          BenefitsScreenResources.field_b[13] = DequeWidgetContainer.loadNamedSprite("", param1 + 1523, "s13", ValidationStatusIcon.field_F);
          DialogMessagePane.field_y[0] = DequeWidgetContainer.loadNamedSprite("", 76, "ap0", ValidationStatusIcon.field_F);
          DialogMessagePane.field_y[1] = DequeWidgetContainer.loadNamedSprite("", 69, "ap1", ValidationStatusIcon.field_F);
          DialogMessagePane.field_y[2] = DequeWidgetContainer.loadNamedSprite("", FullscreenCountdownAndTooltipState.bitwiseXor(param1, -1497), "ap2", ValidationStatusIcon.field_F);
          DialogMessagePane.field_y[3] = DequeWidgetContainer.loadNamedSprite("", 100, "ap3", ValidationStatusIcon.field_F);
          ModalDialogHost.resetFrameTimingHistory(32);
          return;
        }
        LoginIdentifier.setLoadingProgress(SliderWidget.field_C, -13923, 95.0f);
        this.renderClientFrame((byte) 22);
        DropTargetWidgetContainer.field_y = UsernameLoginCredentials.loadBitmapFontByName("", ValidationStatusIcon.field_F, "b12", param1 + 1443, BoundedRandomAccessFile.field_c);
        PowerupDescriptionsAndTypes.field_b = UsernameLoginCredentials.loadBitmapFontByName("", ValidationStatusIcon.field_F, "font", -1, BoundedRandomAccessFile.field_c);
        var20 = SecondaryNodeDequeIterator.loadNamedSpriteFrames("screenshots", -105, "", ValidationStatusIcon.field_F);
        ByteStorage.setMembershipPanelArtworkAndText(DequeWidgetContainer.loadNamedSprite("", 59, "mbfg", ValidationStatusIcon.field_F), -60, GameTitleAndFullscreenText.field_g);
        QuickChatDefinitionCache.setMembershipLogoSprite(DequeWidgetContainer.loadNamedSprite("", param1 ^ -1510, "mb_logo", ValidationStatusIcon.field_F), param1 + 1319);
        DelayedPcmStream.configureProgressDialogStyle(0, 125, 123, PowerupDescriptionsAndTypes.field_b, 1500, -52, 9, 9, 16777215, 0, DequeWidgetContainer.loadNamedSprite("", 60, "mbpb", ValidationStatusIcon.field_F));
        NameValidationAndMenuSelection.setSlideshowSprites(126, var20);
        ProgressDialog.field_eb = null;
        var4_array = new IndexedSprite[1];
        var4_array[0] = DropTargetWidgetContainer.field_w[16 + AccountValidationResult.field_e];
        DropTargetWidgetContainer.field_y.setInlineSprites(var4_array, (int[]) null);
        ProgressDialog.field_V = DequeWidgetContainer.loadNamedSprite("basic", 111, "unachieved", FrameTimer.field_f);
        SpriteAlignmentAndEntityQueue.padSpriteToFourPixelAlignment(ProgressDialog.field_V, (byte) -100);
        AccountSessionAndAchievementIconState.field_a = DequeWidgetContainer.loadNamedSprite("basic", param1 ^ -1517, "locked", FrameTimer.field_f);
        SpriteAlignmentAndEntityQueue.padSpriteToFourPixelAlignment(AccountSessionAndAchievementIconState.field_a, (byte) -100);
        var21 = DequeWidgetContainer.loadNamedSprite("basic", 104, "orbcoin", FrameTimer.field_f);
        var6 = PowerupDescriptionsAndTypes.field_b.field_p + PowerupDescriptionsAndTypes.field_b.field_q;
        RadialSelectorWidget.field_J = new Sprite(var6, var6);
        RadialSelectorWidget.field_J.bindAsRenderTarget();
        var21.drawDownscaledAreaAveraged(0, 0, var6, var6);
        LoadingTextAndAchievementArtwork.field_c = SecondaryNodeDequeIterator.loadNamedSpriteFrames("achievements_lrg", param1 + 1366, "", ValidationStatusIcon.field_F);
        var5_ref = null;
        var22 = LoadingTextAndAchievementArtwork.field_c;
        for (var8 = 0; var8 < var22.length; var8++) {
          var23 = var22[var8];
          SpriteAlignmentAndEntityQueue.padSpriteToFourPixelAlignment(var23, (byte) -100);
        }
        DisplayNameSelectionPanel.field_y.setAsRasterTarget(-83);
        MenuScreen.field_j = 5;
        FrameTimer.field_f = null;
        BitPacketBuffer.field_k = 0;
        ValidationStatusIcon.field_F = null;
        DiskArchiveRequest.field_y = 10;
        DraggableWidgetContainer.field_G = 0;
        AccountRequestState.field_d = 1;
        PlayfieldEntity.field_w = 0;
        UtcCalendarAndPacketHelpers.field_c = 0;
        MouseWheelSource.field_c = -1;
        DisplayMode.field_j = 0;
        RotarySelectorRenderer.field_l = 128;
        Windows1252AndPowerupState.field_c = -2;
        UtcCalendarAndPacketHelpers.field_d = 0;
        MatchingFieldValidator.field_m = 1;
        StartupAssetLoadingSequence.field_e = 0;
        SpriteState.field_p = 0;
        NameSuggestionsPanel.field_C = -1;
        FrameTimer.field_e = new PlayfieldEntity(256, 256, 256, 0);
        FrameTimer.field_e.field_r = 256;
        FrameTimer.field_e.field_k = 0;
        AccountRegistrationPanel.field_y.addFirst(-71, FrameTimer.field_e);
        AccountMenuAndOfferState.field_b = 0;
        DelayedPcmStream.field_n = 0;
        AccountServiceResult.field_h = 0;
        ClientErrorReportingAndSignupText.field_c = 0;
        WhirlpoolHasher.field_e = 0;
        RotarySelectorRenderer.field_f = new TrackerMusicPlayer(ChatRecordAndNameSuggestionText.field_t);
        WeightedObjectCache.field_a = new TrackerMusicPlayer(TextFieldValidator.field_i);
        ProxySocketConnector.field_h = new TrackerMusicPlayer(BossMusicAndConnectionState.field_b);
        ResizableModalDialog.field_P = RotarySelectorRenderer.field_f;
        ResizableModalDialog.field_P.setTrackerPlaybackGain(ByteArrayPoolSupport.field_b);
        ArchiveProvider.field_f.addListener(ResizableModalDialog.field_P);
        IndexedSpriteState.setSlideshowTimingScale(50, 39);
        ModalDialog.setTargetFrameRate(1, 50);
        IndexedSpriteLoadingAndMenuGraphics.field_a = new MenuScreen[8];
        PasswordHintAndPopupResources.initializeMainMenuActionLayouts(-5695);
        for (var7 = 0; var7 < 8; var7++) {
          IndexedSpriteLoadingAndMenuGraphics.field_a[var7] = new MenuScreen(var7);
        }
        if (!MouseInput.isOfflineMode(45)) {
          RankedRowsAndReconnectState.field_a = FullscreenAndMenuSpriteState.queueAchievementQuery(4, (byte) 113);
        }
        ContactListEntry.field_ib = true;
        ModalDialogHost.resetFrameTimingHistory(param1 + 1476);
        return;
    }

    private final void updateGameplayTick(byte param0) {
        PcmSampleStream dupTemp$0 = null;
        int stackIn_103_0 = 0;
        int stackIn_103_1 = 0;
        PlayfieldEntity stackIn_106_0 = null;
        PlayfieldEntity stackIn_106_1 = null;
        int stackIn_154_0 = 0;
        int stackIn_157_0 = 0;
        int stackIn_159_0 = 0;
        int stackIn_159_1 = 0;
        boolean stackIn_348_0 = false;
        int stackIn_353_0 = 0;
        int stackIn_460_0 = 0;
        int stackIn_513_0 = 0;
        int stackIn_513_1 = 0;
        int stackIn_549_0 = 0;
        int stackIn_549_1 = 0;
        boolean stackOut_347_0;
        Object var2;
        int var2_int;
        PlayfieldEntity var2_ref;
        int var3;
        PlayfieldEntity var3_ref_bf;
        int var4;
        PlayfieldEntity var4_ref_bf;
        int var5_int;
        PlayfieldEntity var5;
        int var6_int;
        PlayfieldEntity var6;
        int var7;
        int var8;
        PlayfieldEntity var9;
        PlayfieldEntity var10;
        PcmSample var11;
        PcmSampleStream var12;
        PlayfieldEntity var13;
        PlayfieldEntity var35;
        int[] var78;
        int[] var79;
        int[] var80;
        int[] var81;
        int[] var82;
        int[] var83;
        int[] var84;
        int[] var85;
        int[] var86;
        int[] var87;
        int[] var88;
        int[] var89;
        int[] var90;
        int[] var91;
        int[] var92;
        int[] var93;
        int[] var94;
        int[] var95;
        int[] var96;
        int[] var97;
        int[] var98;
        int var2_intLifetime1;
        int var3Lifetime1;
        int var3Lifetime2;
        int var3Lifetime3;
        int var3Lifetime4;
        int var3Lifetime5;
        int var3Lifetime6;
        int var3Lifetime7;
        int var4Lifetime1;
        int var4Lifetime2;
        int var5_intLifetime1;
        int var4Lifetime3;
        int var5_intLifetime2;
        int var3Lifetime1Lifetime1;
        int var3Lifetime1Lifetime2;
        int var3Lifetime1Lifetime3;
        int var3Lifetime5Lifetime1;
        int var4Lifetime1Lifetime1;
        int var4Lifetime1Lifetime2;
        int var5_intLifetime1Lifetime1;
        PlayfieldEntity stackIn_106_0Lifetime1;
        PlayfieldEntity stackIn_106_1Lifetime1;
        PlayfieldEntity var2_refLifetime1;
        PlayfieldEntity var3_ref_bfLifetime1;
        PlayfieldEntity var5Lifetime1;
        int stackIn_103_0Lifetime1;
        int stackIn_103_1Lifetime1;
        int stackIn_159_0Lifetime1;
        int stackIn_159_1Lifetime1;
        int stackIn_353_0Lifetime1;
        int stackIn_513_0Lifetime1;
        int stackIn_513_1Lifetime1;
        int stackIn_549_0Lifetime1;
        int stackIn_549_1Lifetime1;
        int var3Lifetime1Lifetime1Lifetime1;
        int var3Lifetime1Lifetime1Lifetime2;
        int var3Lifetime1Lifetime2Lifetime1;
        int var3Lifetime1Lifetime2Lifetime2;
        int var4Lifetime1Lifetime1Lifetime1;
        var2 = null;
        var8 = field_A;
        if (AlphaWidgetContainer.field_C > 0) {
          AlphaWidgetContainer.field_C = AlphaWidgetContainer.field_C - 1;
        }
        if (MouseWheelSource.field_c == -1) {
          var2_int = 0;
          if (0 == BitPacketBuffer.field_k &&
            0 != ValidationStatusIcon.field_H) {
          }
          if (!MouseInput.isOfflineMode(86)) {
            if (0 >= ValidationStatusIcon.field_H) {
              if (0 < NameSuggestionsPanel.field_C) {
                var2_int = 2;
              }
            } else {
              var2_int = 5;
            }
          } else {
            if (!(BitPacketBuffer.field_k <= 0) ||
              !(ValidationStatusIcon.field_H <= 0)) {
              var2_int = 6;
            }
          }
          UsernameLoginCredentials.transitionToMenu(-126, var2_int, false);
        }
        if (DraggableWidgetContainer.field_G > 0) {
          FrameTimer.field_e.field_k = 1;
          UtcCalendarAndPacketHelpers.field_d = 0;
          SpriteState.field_p = RotarySelectorRenderer.field_l - 32;
          DraggableWidgetContainer.field_G = DraggableWidgetContainer.field_G - 1;
          if (0 >= DraggableWidgetContainer.field_G) {
            SpriteState.field_p = 0;
            LoginMethodCookie.playSoundEffect(255, 12, 0, 43, 100);
          }
        }
        if (FrameTimer.field_e.field_k <= 0) {
          if (MouseWheelSource.field_c < 0) {
            for (var2_intLifetime1 = 0; var2_intLifetime1 < 4000; var2_intLifetime1++) {
              FullscreenFocusCanvas.field_c[var2_intLifetime1] = null;
            }
            var2_ref = (PlayfieldEntity) (AccountRegistrationPanel.field_y.beginForward(-3905));
            while (var2_ref != null) {
              stackIn_106_0 = FrameTimer.field_e;
              stackIn_106_1 = var2_ref;
              if (stackIn_106_0 != stackIn_106_1) {
                var2_ref.unlink(4);
              }
              var2_ref = (PlayfieldEntity) (AccountRegistrationPanel.field_y.nextForward(-16913));
            }
          }
        } else {
          if (HighscoreAndBackdropResources.field_g &&
            2 <= Windows1252AndPowerupState.field_c &&
            PendingAchievementStatusRequest.field_h == 0) {
            BitPacketBuffer.field_k = BitPacketBuffer.field_k + 1;
            DialogFrameAndLogoTiming.field_e = DialogFrameAndLogoTiming.field_e + 2;
          }
          if (SpriteState.field_p > 0) {
            SpriteState.field_p = SpriteState.field_p + 8;
            if (SpriteState.field_p > RotarySelectorRenderer.field_l) {
              FullscreenCountdownAndTooltipState.field_l = 0;
              SpriteState.field_p = 0;
              LoginMethodCookie.playSoundEffect(96, 12, 0, 25, 100);
              LoginMethodCookie.playSoundEffect(255, 12, 0, 33, 100);
            }
            for (var2_intLifetime1 = 0; var2_intLifetime1 < 4000; var2_intLifetime1++) {
              if (FullscreenFocusCanvas.field_c[var2_intLifetime1] != null &&
                FullscreenFocusCanvas.field_c[var2_intLifetime1].field_h == 2) {
                var3 = FullscreenFocusCanvas.field_c[var2_intLifetime1].field_d - FrameTimer.field_e.field_f;
                var4 = FullscreenFocusCanvas.field_c[var2_intLifetime1].field_q - FrameTimer.field_e.field_u;
                var5_int = (int)Math.sqrt((double)(var4 * var4 + var3 * var3));
                if (var5_int < SpriteState.field_p) {
                  FullscreenFocusCanvas.field_c[var2_intLifetime1].field_h = 0;
                  FullscreenFocusCanvas.field_c[var2_intLifetime1].field_p = 64;
                }
              }
            }
            var2_ref = (PlayfieldEntity) (AccountRegistrationPanel.field_y.beginForward(-3905));
            while (var2_ref != null) {
              stackIn_106_0 = FrameTimer.field_e;
              stackIn_106_1 = var2_ref;
              if (stackIn_106_0 != stackIn_106_1) {
                var3 = var2_ref.field_f - FrameTimer.field_e.field_f;
                var4Lifetime3 = -FrameTimer.field_e.field_u + var2_ref.field_u;
                var5_intLifetime2 = (int)Math.sqrt((double)(var4Lifetime3 * var4Lifetime3 + var3 * var3));
                for (var6_int = 0; SpriteState.field_p > var6_int; var6_int++) {
                  stackIn_103_0 = var6_int;
                  stackIn_103_1 = var5_intLifetime2;
                  if (stackIn_103_0 > stackIn_103_1 &&
                    var2_ref.field_q != 10 && (var2_ref.field_q != 22 ||
                    !(var2_ref.field_l >= 36) ||
                    !(39 >= var2_ref.field_l))) {
                    if (var3 < 0) {
                      var2_ref.field_f = var2_ref.field_f - 1;
                    }
                    if (0 < var3) {
                      var2_ref.field_f = var2_ref.field_f + 1;
                    }
                    if (var4Lifetime3 < 0) {
                      var2_ref.field_u = var2_ref.field_u - 1;
                    }
                    if (0 < var4Lifetime3) {
                      var2_ref.field_u = var2_ref.field_u + 1;
                    }
                  }
                }
              }
              var2_ref = (PlayfieldEntity) (AccountRegistrationPanel.field_y.nextForward(-16913));
            }
          } else {
            if (UtcCalendarAndPacketHelpers.field_d > 0) {
              var2_intLifetime1 = MatchingFieldValidator.field_m + 1;
              if (4 == MatchingFieldValidator.field_m) {
                var2_intLifetime1++;
              }
              if (MatchingFieldValidator.field_m == 5) {
                var2_intLifetime1 += 2;
              }
              UtcCalendarAndPacketHelpers.field_d = UtcCalendarAndPacketHelpers.field_d - var2_intLifetime1;
              if (null == QuickChatHelpAndProjection.field_a &&
                MatchingFieldValidator.field_m < 4) {
                var3 = 0;
                if (MatchingFieldValidator.field_m == 2) {
                  var3 = 28665;
                }
                if (3 == MatchingFieldValidator.field_m) {
                  var3 = 42997;
                }
                var11 = PulseLaserAndInputState.field_c[39];
                dupTemp$0 = PcmSampleStream.createForPlaybackRate(var11, 100, 255 * LogoMeshAndSoftwareDrawing.field_g / 100);
                var12 = dupTemp$0;
                QuickChatHelpAndProjection.field_a = dupTemp$0;
                var12.setSamplePosition(var3);
                var6_int = (var2_intLifetime1 + UtcCalendarAndPacketHelpers.field_d - 1) / var2_intLifetime1;
                var7 = -300 + (var6_int * 20 - (var11.field_i.length - var3) * 1000 / var11.field_j);
                if (var7 > 0) {
                  AccountCreationResultPanel.field_tb = RotarySelectorRenderer.createDelayedPcmStream(29723, var7, QuickChatHelpAndProjection.field_a);
                  DisplayMode.field_k.addChildStream(AccountCreationResultPanel.field_tb);
                } else {
                  DisplayMode.field_k.addChildStream(QuickChatHelpAndProjection.field_a);
                }
              }
              if (UtcCalendarAndPacketHelpers.field_d <= 0) {
                UtcCalendarAndPacketHelpers.field_d = 0;
                FullscreenCountdownAndTooltipState.field_l = 0;
                LoginMethodCookie.playSoundEffect(255, 12, 0, 34, 100);
                LoginMethodCookie.playSoundEffect(96, 12, 0, 26, 100);
                AccountCreationResultPanel.field_tb = null;
                QuickChatHelpAndProjection.field_a = null;
              }
            }
          }
        }
        var2_refLifetime1 = FrameTimer.field_e;
        stackIn_103_0Lifetime1 = 10;
        stackIn_103_1Lifetime1 = AccountMenuAndOfferState.field_b;
        if (stackIn_103_0Lifetime1 < stackIn_103_1Lifetime1) {
          AccountMenuAndOfferState.field_b = 0;
          stackIn_106_0Lifetime1 = var2_refLifetime1;
          stackIn_106_1Lifetime1 = var2_refLifetime1;
          stackIn_106_0Lifetime1.field_k = stackIn_106_1Lifetime1.field_k + 1;
        }
        if (0 > var2_refLifetime1.field_f) {
          var2_refLifetime1.field_f = 0;
          var2_refLifetime1.field_n = 50;
        }
        if (AccountMenuAndOfferState.field_b < -100) {
          AccountMenuAndOfferState.field_b = -100;
        }
        if (var2_refLifetime1.field_f > 640) {
          var2_refLifetime1.field_f = 640;
          var2_refLifetime1.field_n = -50;
        }
        if (var2_refLifetime1.field_u < 0) {
          var2_refLifetime1.field_z = 50;
          var2_refLifetime1.field_u = 0;
        }
        if (var2_refLifetime1.field_u > 448) {
          var2_refLifetime1.field_z = -50;
          var2_refLifetime1.field_u = 448;
        }
        if (AccountServiceResult.field_h > 8) {
          AccountServiceResult.field_h = FullscreenNoticeResources.nextGameplayRandomInt(-6, 4);
        }
        EmailLoginCredentials.field_j = EmailLoginCredentials.field_j + 3;
        ClientErrorReportingAndSignupText.field_c = ClientErrorReportingAndSignupText.field_c + 1;
        DelayedPcmStream.field_n = DelayedPcmStream.field_n + 1;
        if (AccountCreationPhaseAndText.field_c[0] == 2 ||
          AccountCreationPhaseAndText.field_c[0] == 7 ||
          AccountCreationPhaseAndText.field_c[0] == 12 ||
          !(Windows1252AndPowerupState.field_c >= -2)) {
          EmailLoginCredentials.field_j = EmailLoginCredentials.field_j + 9;
          ClientErrorReportingAndSignupText.field_c = ClientErrorReportingAndSignupText.field_c + 3;
          if (Windows1252AndPowerupState.field_c < -2) {
            ClientErrorReportingAndSignupText.field_c = ClientErrorReportingAndSignupText.field_c + 3;
            DelayedPcmStream.field_n = DelayedPcmStream.field_n + 2;
            EmailLoginCredentials.field_j = EmailLoginCredentials.field_j + 9;
          }
        }
        if (DelayedPcmStream.field_n > 1028) {
          if (Windows1252AndPowerupState.field_c < ResourceArchive.field_c[PendingAchievementStatusRequest.field_h]) {
            Windows1252AndPowerupState.field_c = Windows1252AndPowerupState.field_c + 1;
            if (Windows1252AndPowerupState.field_c == 9) {
              var3_ref_bf = new PlayfieldEntity(FrameTimer.field_e.field_f, -32, FrameTimer.field_e.field_f, 10);
              var3_ref_bf.field_l = 5;
              AccountRegistrationPanel.field_y.addLast(97, var3_ref_bf);
            }
            if (PendingAchievementStatusRequest.field_h == 0) {
              WhirlpoolHasher.field_e = -50;
              if (10 == Windows1252AndPowerupState.field_c ||
                Windows1252AndPowerupState.field_c == 12) {
                var3Lifetime1 = FullscreenNoticeResources.nextGameplayRandomInt(113, 640);
                var4Lifetime1 = -64 + (FrameTimer.field_e.field_f + FullscreenNoticeResources.nextGameplayRandomInt(-126, 128));
                for (var5_intLifetime1 = 0; var5_intLifetime1 < 5; var5_intLifetime1++) {
                  var6 = new PlayfieldEntity(var3Lifetime1, -var5_intLifetime1 * 64 - 64, var4Lifetime1, 17);
                  var6.field_o = FullscreenNoticeResources.nextGameplayRandomInt(-127, 32);
                  AccountRegistrationPanel.field_y.addLast(114, var6);
                }
              }
            }
            if (PendingAchievementStatusRequest.field_h == 1) {
              if (Windows1252AndPowerupState.field_c == 4) {
                for (var3Lifetime1Lifetime1 = 36; var3Lifetime1Lifetime1 < 40; var3Lifetime1Lifetime1++) {
                  stackIn_159_0 = -1;
                  stackIn_159_1 = ~(1 & var3Lifetime1Lifetime1);
                  stackIn_154_0 = (stackIn_159_0 != stackIn_159_1) ? 424 : 296;
                  var4Lifetime1Lifetime1 = stackIn_154_0;
                  stackIn_157_0 = (var3Lifetime1Lifetime1 >= 38) ? -128 : -256;
                  var5_intLifetime1Lifetime1 = stackIn_157_0;
                  var13 = new PlayfieldEntity(var4Lifetime1Lifetime1, var5_intLifetime1Lifetime1, var4Lifetime1Lifetime1, 22);
                  SpriteAlignmentAndEntityQueue.insertPlayfieldCompanion(-126, var13);
                  var13.field_l = var3Lifetime1Lifetime1;
                  var13.field_n = 0;
                  var13.field_z = 32;
                }
              }
              stackIn_159_0Lifetime1 = 5;
              stackIn_159_1Lifetime1 = Windows1252AndPowerupState.field_c;
              if (stackIn_159_0Lifetime1 == stackIn_159_1Lifetime1 ||
                Windows1252AndPowerupState.field_c == 15) {
                WhirlpoolHasher.field_e = -250;
                for (var3Lifetime1Lifetime1Lifetime1 = 0; 25 > var3Lifetime1Lifetime1Lifetime1; var3Lifetime1Lifetime1Lifetime1++) {
                  AccountRegistrationPanel.field_y.addLast(99, new PlayfieldEntity(FullscreenNoticeResources.nextGameplayRandomInt(-128, 640), -var3Lifetime1Lifetime1Lifetime1 * 25 - 128, FullscreenNoticeResources.nextGameplayRandomInt(60, 128) + FrameTimer.field_e.field_f - 64, 18));
                }
              }
              if (4 == Windows1252AndPowerupState.field_c ||
                Windows1252AndPowerupState.field_c == 6 ||
                Windows1252AndPowerupState.field_c == 8 ||
                Windows1252AndPowerupState.field_c == 10 ||
                Windows1252AndPowerupState.field_c == 12 ||
                Windows1252AndPowerupState.field_c == 14) {
                var3Lifetime1Lifetime1Lifetime2 = -300 + (900 * FullscreenNoticeResources.nextGameplayRandomInt(45, 2) + 320);
                for (var4Lifetime1Lifetime1Lifetime1 = 0; var4Lifetime1Lifetime1Lifetime1 < 5; var4Lifetime1Lifetime1Lifetime1++) {
                  var5 = new PlayfieldEntity(var3Lifetime1Lifetime1Lifetime2, 64 * -var4Lifetime1Lifetime1Lifetime1 - 64, var3Lifetime1Lifetime1Lifetime2, 17);
                  var5.field_o = FullscreenNoticeResources.nextGameplayRandomInt(-127, 32);
                  AccountRegistrationPanel.field_y.addLast(121, var5);
                }
              }
            }
            if (2 == PendingAchievementStatusRequest.field_h) {
              if (Windows1252AndPowerupState.field_c == 5 ||
                10 == Windows1252AndPowerupState.field_c ||
                Windows1252AndPowerupState.field_c == 15) {
                WhirlpoolHasher.field_e = -150;
                for (var3Lifetime1Lifetime2 = 0; 25 > var3Lifetime1Lifetime2; var3Lifetime1Lifetime2++) {
                  AccountRegistrationPanel.field_y.addLast(119, new PlayfieldEntity(FullscreenNoticeResources.nextGameplayRandomInt(76, 640), -128 + -var3Lifetime1Lifetime2 * 25, -64 + FullscreenNoticeResources.nextGameplayRandomInt(-30, 128) + FrameTimer.field_e.field_f, 18));
                }
              }
              if (Windows1252AndPowerupState.field_c == 16) {
                for (var3Lifetime1Lifetime2Lifetime1 = 48; var3Lifetime1Lifetime2Lifetime1 < 640; var3Lifetime1Lifetime2Lifetime1 += 96) {
                  var4_ref_bf = new PlayfieldEntity(var3Lifetime1Lifetime2Lifetime1, -64 - Math.abs(-320 + var3Lifetime1Lifetime2Lifetime1), var3Lifetime1Lifetime2Lifetime1, 21);
                  var4_ref_bf.field_o = FullscreenNoticeResources.nextGameplayRandomInt(-127, 32);
                  AccountRegistrationPanel.field_y.addLast(57, var4_ref_bf);
                }
              }
              if (Windows1252AndPowerupState.field_c >= 4 &&
                Windows1252AndPowerupState.field_c <= 14 &&
                0 == (Windows1252AndPowerupState.field_c & 1)) {
                var3Lifetime1Lifetime2Lifetime2 = FullscreenNoticeResources.nextGameplayRandomInt(-128, 2) * 900 + 20;
                for (var4Lifetime1Lifetime2 = 0; var4Lifetime1Lifetime2 < 5; var4Lifetime1Lifetime2++) {
                  var5Lifetime1 = new PlayfieldEntity(var3Lifetime1Lifetime2Lifetime2, -var4Lifetime1Lifetime2 * 64 - 64, var3Lifetime1Lifetime2Lifetime2, 17);
                  var5Lifetime1.field_o = FullscreenNoticeResources.nextGameplayRandomInt(-126, 32);
                  AccountRegistrationPanel.field_y.addLast(89, var5Lifetime1);
                }
              }
            }
            if (3 == PendingAchievementStatusRequest.field_h && (Windows1252AndPowerupState.field_c == 5 ||
              Windows1252AndPowerupState.field_c == 10)) {
              for (var3Lifetime1Lifetime3 = 0; var3Lifetime1Lifetime3 < 25; var3Lifetime1Lifetime3++) {
                AccountRegistrationPanel.field_y.addLast(115, new PlayfieldEntity(FullscreenNoticeResources.nextGameplayRandomInt(-126, 640), -128 + 25 * -var3Lifetime1Lifetime3, FullscreenNoticeResources.nextGameplayRandomInt(8, 128) - (-FrameTimer.field_e.field_f + 64), 18));
              }
            }
            if (Windows1252AndPowerupState.field_c == -2 &&
              PendingAchievementStatusRequest.field_h > 0) {
              FullscreenCountdownAndTooltipState.field_l = 0;
              LoginMethodCookie.playSoundEffect(255, 12, 0, 43, 100);
            }
          }
          DelayedPcmStream.field_n = FullscreenNoticeResources.nextGameplayRandomInt(64, 640);
          if (0 == PendingAchievementStatusRequest.field_h ||
            PendingAchievementStatusRequest.field_h == 3) {
            if (Windows1252AndPowerupState.field_c <= 0) {
              if (2 == AccountCreationPhaseAndText.field_c[0]) {
                var78 = AccountCreationPhaseAndText.field_c;
                AccountCreationPhaseAndText.field_c[1] = 1;
                var78[0] = 1;
              }
              if (AccountCreationPhaseAndText.field_c[0] == 7) {
                AccountCreationPhaseAndText.field_c[1] = 6;
                var79 = AccountCreationPhaseAndText.field_c;
                var79[0] = 6;
              }
              if (12 == AccountCreationPhaseAndText.field_c[0]) {
                AccountCreationPhaseAndText.field_c[1] = 11;
                var80 = AccountCreationPhaseAndText.field_c;
                var80[0] = 11;
              }
            }
            if (0 <= Windows1252AndPowerupState.field_c &&
              Windows1252AndPowerupState.field_c <= 12 &&
              (1 & Windows1252AndPowerupState.field_c) == 0) {
              WeightedObjectCache.field_d = (Windows1252AndPowerupState.field_c >> 1) + 2;
              BossSpritesAndAccountHints.insertPlayfieldEffect(new PlayfieldEffect(FullscreenNoticeResources.nextGameplayRandomInt(-127, 640), -156, 0, 128 + FullscreenNoticeResources.nextGameplayRandomInt(-127, 256), 16777215, 4), -4001);
            }
            if (Windows1252AndPowerupState.field_c == 12) {
              AccountCreationPhaseAndText.field_c[1] = 3;
              var81 = AccountCreationPhaseAndText.field_c;
              var81[0] = 3;
            }
            if (13 == Windows1252AndPowerupState.field_c) {
              AccountCreationPhaseAndText.field_c[1] = 1;
              var82 = AccountCreationPhaseAndText.field_c;
              var82[0] = 1;
            }
          }
          if (PendingAchievementStatusRequest.field_h == 1) {
            if (Windows1252AndPowerupState.field_c <= 0) {
              if (AccountCreationPhaseAndText.field_c[0] == 2) {
                var83 = AccountCreationPhaseAndText.field_c;
                AccountCreationPhaseAndText.field_c[1] = 1;
                var83[0] = 1;
              }
              if (AccountCreationPhaseAndText.field_c[0] == 7) {
                AccountCreationPhaseAndText.field_c[1] = 6;
                var84 = AccountCreationPhaseAndText.field_c;
                var84[0] = 6;
              }
              if (AccountCreationPhaseAndText.field_c[0] == 12) {
                var85 = AccountCreationPhaseAndText.field_c;
                AccountCreationPhaseAndText.field_c[1] = 11;
                var85[0] = 11;
              }
            }
            if (1 == Windows1252AndPowerupState.field_c) {
              AccountCreationPhaseAndText.field_c[0] = 4;
            }
            if (3 == Windows1252AndPowerupState.field_c) {
              var86 = AccountCreationPhaseAndText.field_c;
              AccountCreationPhaseAndText.field_c[1] = 3;
              var86[0] = 3;
            }
            if (Windows1252AndPowerupState.field_c == 6) {
              AccountCreationPhaseAndText.field_c[1] = 1;
              var87 = AccountCreationPhaseAndText.field_c;
              var87[0] = 1;
            }
            if (Windows1252AndPowerupState.field_c == 8) {
              AccountCreationPhaseAndText.field_c[1] = 5;
            }
            if (9 == Windows1252AndPowerupState.field_c) {
              var88 = AccountCreationPhaseAndText.field_c;
              AccountCreationPhaseAndText.field_c[1] = 13;
              var88[0] = 13;
            }
            if (Windows1252AndPowerupState.field_c == 12) {
              AccountCreationPhaseAndText.field_c[1] = 11;
              var89 = AccountCreationPhaseAndText.field_c;
              var89[0] = 11;
            }
            if (Windows1252AndPowerupState.field_c == 14) {
              AccountCreationPhaseAndText.field_c[1] = 9;
            }
            if (Windows1252AndPowerupState.field_c == 15) {
              AccountCreationPhaseAndText.field_c[1] = 8;
              var90 = AccountCreationPhaseAndText.field_c;
              var90[0] = 8;
            }
            if (Windows1252AndPowerupState.field_c == 18) {
              AccountCreationPhaseAndText.field_c[1] = 6;
              var91 = AccountCreationPhaseAndText.field_c;
              var91[0] = 6;
            }
            if (Windows1252AndPowerupState.field_c == 20) {
              AccountCreationPhaseAndText.field_c[0] = 10;
            }
          }
          if (PendingAchievementStatusRequest.field_h == 2) {
            if (0 >= Windows1252AndPowerupState.field_c) {
              if (2 == AccountCreationPhaseAndText.field_c[0]) {
                AccountCreationPhaseAndText.field_c[1] = 1;
                var92 = AccountCreationPhaseAndText.field_c;
                var92[0] = 1;
              }
              if (7 == AccountCreationPhaseAndText.field_c[0]) {
                var93 = AccountCreationPhaseAndText.field_c;
                AccountCreationPhaseAndText.field_c[1] = 6;
                var93[0] = 6;
              }
              if (AccountCreationPhaseAndText.field_c[0] == 12) {
                AccountCreationPhaseAndText.field_c[1] = 11;
                var94 = AccountCreationPhaseAndText.field_c;
                var94[0] = 11;
              }
            }
            if (4 == Windows1252AndPowerupState.field_c) {
              WeightedObjectCache.field_d = 9;
              BossSpritesAndAccountHints.insertPlayfieldEffect(new PlayfieldEffect(FullscreenNoticeResources.nextGameplayRandomInt(-128, 640), -156, 0, FullscreenNoticeResources.nextGameplayRandomInt(107, 256) + 128, 16777215, 4), -4001);
            }
            if (Windows1252AndPowerupState.field_c == 5) {
              AccountCreationPhaseAndText.field_c[1] = 8;
              var95 = AccountCreationPhaseAndText.field_c;
              var95[0] = 8;
            }
            if (Windows1252AndPowerupState.field_c == 9) {
              var96 = AccountCreationPhaseAndText.field_c;
              AccountCreationPhaseAndText.field_c[1] = 6;
              var96[0] = 6;
            }
            if (Windows1252AndPowerupState.field_c == 10) {
              WeightedObjectCache.field_d = 10;
              BossSpritesAndAccountHints.insertPlayfieldEffect(new PlayfieldEffect(FullscreenNoticeResources.nextGameplayRandomInt(8, 640), -156, 0, FullscreenNoticeResources.nextGameplayRandomInt(-128, 256) + 128, 16777215, 4), -4001);
            }
            if (Windows1252AndPowerupState.field_c == 11) {
              var97 = AccountCreationPhaseAndText.field_c;
              AccountCreationPhaseAndText.field_c[1] = 13;
              var97[0] = 13;
            }
            if (Windows1252AndPowerupState.field_c == 15) {
              var98 = AccountCreationPhaseAndText.field_c;
              AccountCreationPhaseAndText.field_c[1] = 11;
              var98[0] = 11;
            }
            if (Windows1252AndPowerupState.field_c == 16) {
              WeightedObjectCache.field_d = 11;
              BossSpritesAndAccountHints.insertPlayfieldEffect(new PlayfieldEffect(FullscreenNoticeResources.nextGameplayRandomInt(-8, 640), -156, 0, FullscreenNoticeResources.nextGameplayRandomInt(118, 256) + 128, 16777215, 4), -4001);
            }
            if (19 == Windows1252AndPowerupState.field_c) {
              WeightedObjectCache.field_d = 12;
              BossSpritesAndAccountHints.insertPlayfieldEffect(new PlayfieldEffect(FullscreenNoticeResources.nextGameplayRandomInt(-128, 640), -156, 0, 128 + FullscreenNoticeResources.nextGameplayRandomInt(2, 256), 16777215, 4), -4001);
            }
          }
        }
        if (PulseLaserAndInputState.field_b > 0 &&
          PendingAchievementStatusRequest.field_h < 3) {
          ByteStorage.field_d = ByteStorage.field_d - 1;
          if (ByteStorage.field_d <= 0) {
            ByteStorage.field_d = 50;
            PulseLaserAndInputState.field_b = PulseLaserAndInputState.field_b - 1;
            var3_ref_bfLifetime1 = new PlayfieldEntity(FrameTimer.field_e.field_f, -32, FrameTimer.field_e.field_f, 10);
            if (PulseLaserAndInputState.field_b == 0) {
              var3_ref_bfLifetime1.field_l = 4;
            }
            if (PulseLaserAndInputState.field_b == 1) {
              var3_ref_bfLifetime1.field_l = 0;
            }
            AccountRegistrationPanel.field_y.addLast(69, var3_ref_bfLifetime1);
          }
        }
        if (BitPacketBuffer.field_k >= DiskArchiveRequest.field_y) {
          if (DiskArchiveRequest.field_y < 1000) {
            if (DiskArchiveRequest.field_y <= 0) {
              var3Lifetime2 = DiskArchiveRequest.field_y + 10;
            } else {
              var3Lifetime2 = DiskArchiveRequest.field_y + (DiskArchiveRequest.field_y << 1) / 3;
            }
          } else {
            var3Lifetime2 = 500 + DiskArchiveRequest.field_y;
          }
          var4Lifetime2 = FullscreenNoticeResources.nextGameplayRandomInt(-128, 640);
          DiskArchiveRequest.field_y = var3Lifetime2;
          AccountRegistrationPanel.field_y.addLast(60, new PlayfieldEntity(var4Lifetime2, -32, var4Lifetime2, 10));
        }
        if ((PendingAchievementStatusRequest.field_h == 2 ||
          PendingAchievementStatusRequest.field_h == 3) &&
          0 >= AccountMenuAndOfferState.field_d) {
          SpriteBackedWidgetStyle.field_i = SpriteBackedWidgetStyle.field_i + (PendingAchievementStatusRequest.field_h - 4);
          PendingAchievementStatusRequest.field_h = 4;
        }
        if (PendingAchievementStatusRequest.field_h == 3 &&
          WhirlpoolHasher.field_l < 2) {
          SpriteBackedWidgetStyle.field_i = SpriteBackedWidgetStyle.field_i + (-4 + PendingAchievementStatusRequest.field_h);
          PendingAchievementStatusRequest.field_h = 4;
        }
        if (Windows1252AndPowerupState.field_c <= ResourceArchive.field_c[PendingAchievementStatusRequest.field_h] &&
          FrameTimer.field_e.field_k > 0) {
          WhirlpoolHasher.field_e = WhirlpoolHasher.field_e + 2;
        }
        if (WhirlpoolHasher.field_e > 200) {
          if (PendingAchievementStatusRequest.field_h == 0) {
            this.spawnWaveForModeZero(0);
          }
          if (PendingAchievementStatusRequest.field_h == 1) {
            this.spawnWaveForModeOne((byte) 91);
          }
          if (2 == PendingAchievementStatusRequest.field_h) {
            this.spawnWaveForModeTwo((byte) 104);
          }
          if (PendingAchievementStatusRequest.field_h == 3) {
            this.spawnWaveForModeThree(-256);
          }
        }
        if (FullscreenCountdownAndTooltipState.field_l < 96) {
          FullscreenCountdownAndTooltipState.field_l = FullscreenCountdownAndTooltipState.field_l + 1;
        }
        IntHashTable.field_a = 0;
        var3Lifetime3 = -64 / ((38 - param0) / 48);
        var9 = (PlayfieldEntity) (AccountRegistrationPanel.field_y.beginForward(-3905));
        while (var9 != null) {
          stackOut_347_0 = var9.updatePlayfieldEntity(FullscreenFocusCanvas.field_c, this, 114);
          stackIn_353_0 = stackOut_347_0 ? 1 : 0;
          stackIn_348_0 = stackOut_347_0;
          if (!stackIn_348_0) {
            var9.unlink(4);
          }
          var9 = (PlayfieldEntity) (AccountRegistrationPanel.field_y.nextForward(-16913));
        }
        stackIn_353_0Lifetime1 = -1;
        if (stackIn_353_0Lifetime1 > ~DraggableWidgetContainer.field_G) {
          FrameTimer.field_e.field_k = 1;
        }
        for (var3Lifetime4 = 0; 4000 > var3Lifetime4; var3Lifetime4++) {
          if (null != FullscreenFocusCanvas.field_c[var3Lifetime4] &&
            null == FullscreenFocusCanvas.field_c[var3Lifetime4].updatePlayfieldEffect((byte) 108)) {
            FullscreenFocusCanvas.field_c[var3Lifetime4] = null;
            if (var3Lifetime4 < FrameTimer.field_d) {
              FrameTimer.field_d = var3Lifetime4;
            }
          }
        }
        if (MatchingFieldValidator.field_m > 0) {
          var35 = FrameTimer.field_e;
          if (PendingAchievementStatusRequest.field_h < 4) {
            if (FrameTimer.field_e.field_k > 0) {
              if (GameTitleAndFullscreenText.field_c[96]) {
                var35.field_n = var35.field_n - (MenuScreen.field_j + 3);
                if (var35.field_n < -250) {
                  var35.field_n = -250;
                }
                if (var35.field_n > 0) {
                  var35.field_n = var35.field_n * 95 / 100;
                }
              }
              if (GameTitleAndFullscreenText.field_c[98]) {
                var35.field_z = var35.field_z - (MenuScreen.field_j + 3);
                if (var35.field_z < -250) {
                  var35.field_z = -250;
                }
                if (0 < var35.field_z) {
                  var35.field_z = -(var35.field_z * 95) / 100;
                }
              }
              if (GameTitleAndFullscreenText.field_c[97]) {
                var35.field_n = var35.field_n + (3 + MenuScreen.field_j);
                if (var35.field_n > 250) {
                  var35.field_n = 250;
                }
                if (var35.field_n < 0) {
                  var35.field_n = 95 * var35.field_n / 100;
                }
              }
              if (!GameTitleAndFullscreenText.field_c[96] &&
                !GameTitleAndFullscreenText.field_c[97]) {
                var35.field_n = 90 * var35.field_n / 100;
              }
              if (GameTitleAndFullscreenText.field_c[99]) {
                var35.field_z = var35.field_z + (3 + MenuScreen.field_j);
                if (var35.field_z > 120) {
                  var35.field_z = 120;
                }
                if (0 > var35.field_z) {
                  var35.field_z = 95 * var35.field_z / 100;
                }
              }
              if ((GameTitleAndFullscreenText.field_c[82] ||
                GameTitleAndFullscreenText.field_c[83]) &&
                var35.field_j == 0) {
                HighscoreAndBackdropResources.field_g = false;
                AccountMenuAndOfferState.field_b = AccountMenuAndOfferState.field_b - 2;
                var35.field_j = 1;
              }
              if (!GameTitleAndFullscreenText.field_c[98] &&
                !GameTitleAndFullscreenText.field_c[99]) {
                var35.field_z = var35.field_z * 90 / 100;
              }
            }
          } else {
            var35.field_z = var35.field_z - (MenuScreen.field_j + 3);
            if (var35.field_z < -250) {
              var35.field_z = -250;
            }
            var35.field_f = (9 * var35.field_f + 320) / 10;
            if (var35.field_z > 0) {
              var35.field_z = -(95 * var35.field_z) / 100;
            }
            if (this.field_D < 250) {
              this.field_D = this.field_D + 1;
              var35.field_u = (320 + var35.field_u * 9) / 10;
              var35.field_z = 0;
            }
            if (this.field_D >= 250 &&
              64 > var35.field_u) {
              DraggableWidgetContainer.field_G = 0;
              MouseWheelSource.field_c = -1;
              SpriteBackedWidgetStyle.field_i = SpriteBackedWidgetStyle.field_i + PendingAchievementStatusRequest.field_h;
              var35.field_k = -1;
              this.field_D = 0;
              PendingAchievementStatusRequest.field_h = 0;
              if (field_z == -1) {
                for (var3Lifetime5 = 0; var3Lifetime5 < 4000; var3Lifetime5++) {
                  FullscreenFocusCanvas.field_c[var3Lifetime5] = null;
                }
                var10 = (PlayfieldEntity) (AccountRegistrationPanel.field_y.beginForward(-3905));
                while (var10 != null) {
                  if (FrameTimer.field_e != var10) {
                    var10.unlink(4);
                  }
                  var10 = (PlayfieldEntity) (AccountRegistrationPanel.field_y.nextForward(-16913));
                }
                if (NameSuggestionsPanel.field_C == 0 &&
                  ValidationStatusIcon.field_H == 0) {
                }
                LoginCredentials.field_c = 0;
                PlayfieldEntity.field_w = 0;
                UtcCalendarAndPacketHelpers.field_c = 0;
                MenuScreen.field_j = 5;
                MatchingFieldValidator.field_m = 2;
                var3Lifetime5Lifetime1 = 0;
                if (MouseInput.isOfflineMode(108)) {
                  if (!(NameSuggestionsPanel.field_C <= 0) ||
                    !(0 >= ValidationStatusIcon.field_H)) {
                    var3Lifetime5Lifetime1 = 6;
                  }
                } else {
                  ScoreMilestoneState.unlockScoreMilestoneAchievements(true, (byte) -121);
                  HighscoreAndAccountCharacterSupport.submitHighscoreForRun(WhirlpoolHasher.field_l + ScoreAndInputEventState.field_a * 3, 23820);
                  DialogFrameAndLogoTiming.field_e = DialogFrameAndLogoTiming.field_e - (BitPacketBuffer.field_k << 1);
                  BitPacketBuffer.field_k = 0;
                  if (ValidationStatusIcon.field_H <= 0) {
                    if (NameSuggestionsPanel.field_C > 0) {
                      var3Lifetime5Lifetime1 = 2;
                    }
                  } else {
                    var3Lifetime5Lifetime1 = 5;
                  }
                }
                UsernameLoginCredentials.transitionToMenu(-106, var3Lifetime5Lifetime1, false);
              }
            }
          }
        }
        if (!(DraggableWidgetContainer.field_G > 1000) ||
          !(RichTextLayout.field_m > 2)) {
          if ((2 == RichTextLayout.field_m) &&
            (Windows1252AndPowerupState.field_c == 20)) {
            DraggableWidgetContainer.field_G = 0;
            ClientErrorReportingAndSignupText.field_e = "hahahah";
          }
        } else {
          DraggableWidgetContainer.field_G = 0;
          ClientErrorReportingAndSignupText.field_e = "hahahah";
        }
        while (LabeledWidgetContainer.pollKeyEvent((byte) 103)) {
          stackIn_513_0 = ~field_E;
          stackIn_513_1 = -1;
          if (stackIn_513_0 < stackIn_513_1) {
            ClientErrorReportingAndSignupText.field_e = ClientErrorReportingAndSignupText.field_e.substring(1) + field_E;
            if ((!(RichTextLayout.field_m >= 2) ||
              !(Windows1252AndPowerupState.field_c >= 20) &&
              2 == RichTextLayout.field_m) && 2 <= LabeledWidgetContainer.field_y) {
              stackIn_460_0 = (!PowerupDescriptionsAndTypes.field_a) ? 0 : 1;
              var3Lifetime6 = stackIn_460_0;
              if (ClientErrorReportingAndSignupText.field_e.equalsIgnoreCase("thunder")) {
                StartupAssetLoadingSequence.field_e = 7;
                PowerupDescriptionsAndTypes.field_a = true;
              }
              if (ClientErrorReportingAndSignupText.field_e.equalsIgnoreCase("beeswax")) {
                DraggableWidgetContainer.field_G = 10000;
                PowerupDescriptionsAndTypes.field_a = true;
              }
              if (ClientErrorReportingAndSignupText.field_e.equalsIgnoreCase("diewell")) {
                Windows1252AndPowerupState.field_c = -1 + ResourceArchive.field_c[PendingAchievementStatusRequest.field_h];
                PowerupDescriptionsAndTypes.field_a = true;
                ClientErrorReportingAndSignupText.field_e = "hahahah";
              }
              if (ClientErrorReportingAndSignupText.field_e.equalsIgnoreCase("donefor")) {
                AccountRequestState.field_d = 1000;
                PowerupDescriptionsAndTypes.field_a = true;
                DisplayMode.field_j = 0;
              }
              if (ClientErrorReportingAndSignupText.field_e.equalsIgnoreCase("xebeams")) {
                LoginCredentials.field_c = 1;
                AccountRegistrationPanel.field_y.addLast(70, new PlayfieldEntity(0, -128, 0, 13));
                PowerupDescriptionsAndTypes.field_a = true;
              }
              if (ClientErrorReportingAndSignupText.field_e.equalsIgnoreCase("levskip")) {
                SpriteBackedWidgetStyle.field_i = SpriteBackedWidgetStyle.field_i + (PendingAchievementStatusRequest.field_h - 2);
                AccountMenuAndOfferState.field_d = 1;
                PendingAchievementStatusRequest.field_h = 2;
                PowerupDescriptionsAndTypes.field_a = true;
                ClientErrorReportingAndSignupText.field_e = "hahahah";
              }
              if (PowerupDescriptionsAndTypes.field_a &&
                var3Lifetime6 == 0) {
                DialogFrameAndLogoTiming.field_e = DialogFrameAndLogoTiming.field_e + 1;
                SpriteBackedWidgetStyle.field_i = SpriteBackedWidgetStyle.field_i + 1;
              }
            }
          }
          if (13 == MeshVertexData.field_B) {
            if (PendingAchievementStatusRequest.field_h != 4) {
              if (FrameTimer.field_e.field_k == 0 &&
                MouseWheelSource.field_c == 0) {
                if (25 > FrameTimer.field_e.field_r) {
                  FrameTimer.field_e.field_r = -FrameTimer.field_e.field_r + 192;
                } else if (!(FrameTimer.field_e.field_r >= 167)) {
                  FrameTimer.field_e.field_r = 167;
                }
              } else {
                UsernameLoginCredentials.transitionToMenu(-99, 1, false);
              }
              ScoreMilestoneState.unlockScoreMilestoneAchievements(true, (byte) -87);
              return;
            }
            FrameTimer.field_e.field_u = 32;
          }
          if (LabeledWidgetContainer.field_y >= 2) {
            if (MeshVertexData.field_B == 32) {
              if (AccountValidationResult.field_e != 0) {
                ClientExceptionSupport.field_c = 0;
                AccountValidationResult.field_e = 0;
              } else {
                ClientExceptionSupport.field_c = ClientExceptionSupport.field_c + 1;
              }
            }
            if (MeshVertexData.field_B == 33) {
              if (AccountValidationResult.field_e != 1) {
                ClientExceptionSupport.field_c = 0;
                AccountValidationResult.field_e = 1;
              } else {
                ClientExceptionSupport.field_c = ClientExceptionSupport.field_c + 1;
              }
            }
            if (MeshVertexData.field_B == 34) {
              if (2 == AccountValidationResult.field_e) {
                ClientExceptionSupport.field_c = ClientExceptionSupport.field_c + 1;
              } else {
                ClientExceptionSupport.field_c = 0;
                AccountValidationResult.field_e = 2;
              }
            }
          }
          if (MouseWheelSource.field_c != -1) {
            continue;
          }
          ClientErrorReportingAndSignupText.field_e = "hahahah";
          StartupAssetLoadingSequence.field_e = 0;
        }
        ClientErrorReportingAndSignupText.field_c = ClientErrorReportingAndSignupText.field_c + 1;
        EmailLoginCredentials.field_j = EmailLoginCredentials.field_j + 3;
        stackIn_513_0Lifetime1 = 2;
        stackIn_513_1Lifetime1 = LabeledWidgetContainer.field_y;
        if (stackIn_513_0Lifetime1 <= stackIn_513_1Lifetime1 &&
          StartupAssetLoadingSequence.field_e == 7) {
          MenuScreen.field_j = 20;
          SpriteBackedWidgetStyle.field_i = SpriteBackedWidgetStyle.field_i + 1;
          DialogFrameAndLogoTiming.field_e = DialogFrameAndLogoTiming.field_e + 1;
          MatchingFieldValidator.field_m = 20;
          PowerupDescriptionsAndTypes.field_a = true;
        }
        if (ClientErrorReportingAndSignupText.field_c > 240) {
          ModalDialog.field_E[2] = ModalDialog.field_E[1];
          ClientErrorReportingAndSignupText.field_c = ClientErrorReportingAndSignupText.field_c - 240;
          ModalDialog.field_E[1] = ModalDialog.field_E[0];
          ModalDialog.field_E[0] = AccountCreationPhaseAndText.field_c[0];
          ModalDialog.field_E[5] = ModalDialog.field_E[4];
          ModalDialog.field_E[4] = ModalDialog.field_E[3];
          ModalDialog.field_E[3] = AccountCreationPhaseAndText.field_c[1];
          for (var3Lifetime7 = 0; var3Lifetime7 < 2; var3Lifetime7++) {
            stackIn_549_0 = AccountCreationPhaseAndText.field_c[var3Lifetime7];
            stackIn_549_1 = 1;
            if (stackIn_549_0 == stackIn_549_1) {
              AccountCreationPhaseAndText.field_c[var3Lifetime7] = 0;
            }
            if (AccountCreationPhaseAndText.field_c[var3Lifetime7] == 3) {
              AccountCreationPhaseAndText.field_c[var3Lifetime7] = 2;
            }
            if (AccountCreationPhaseAndText.field_c[var3Lifetime7] == 4) {
              AccountCreationPhaseAndText.field_c[var3Lifetime7] = 0;
            }
            if (AccountCreationPhaseAndText.field_c[var3Lifetime7] == 5) {
              AccountCreationPhaseAndText.field_c[var3Lifetime7] = 0;
            }
            if (AccountCreationPhaseAndText.field_c[var3Lifetime7] == 6) {
              AccountCreationPhaseAndText.field_c[var3Lifetime7] = 0;
            }
            if (8 == AccountCreationPhaseAndText.field_c[var3Lifetime7]) {
              AccountCreationPhaseAndText.field_c[var3Lifetime7] = 7;
            }
            if (AccountCreationPhaseAndText.field_c[var3Lifetime7] == 9) {
              AccountCreationPhaseAndText.field_c[var3Lifetime7] = 0;
            }
            if (10 == AccountCreationPhaseAndText.field_c[var3Lifetime7]) {
              AccountCreationPhaseAndText.field_c[var3Lifetime7] = 0;
            }
            if (AccountCreationPhaseAndText.field_c[var3Lifetime7] == 11) {
              AccountCreationPhaseAndText.field_c[var3Lifetime7] = 0;
            }
            if (AccountCreationPhaseAndText.field_c[var3Lifetime7] == 13) {
              AccountCreationPhaseAndText.field_c[var3Lifetime7] = 12;
            }
          }
        }
        stackIn_549_0Lifetime1 = EmailLoginCredentials.field_j;
        stackIn_549_1Lifetime1 = 480;
        if (stackIn_549_0Lifetime1 > stackIn_549_1Lifetime1) {
          EmailLoginCredentials.field_j = EmailLoginCredentials.field_j - 480;
        }
        if (0 > MouseWheelSource.field_c &&
          !KeyboardAndBackdropState.field_b) {
          StandardContentDialog.field_gb = StandardContentDialog.field_gb + 1;
          if (1280 < StandardContentDialog.field_gb) {
            StandardContentDialog.field_gb = -640;
          }
        }
        ScoreMilestoneState.unlockScoreMilestoneAchievements(true, (byte) -104);
        return;
    }

    final void increaseShotAcceleration(int param0) {
        MenuScreen.field_j = MenuScreen.field_j + 5;
        FullscreenCountdownAndTooltipState.field_l = 0;
        LoginMethodCookie.playSoundEffect(96, 12, 0, 28, 100);
        if (param0 != -9) {
          return;
        }
        LoginMethodCookie.playSoundEffect(255, 12, 1200, 37, 100);
    }

    final void increaseWeaponLevel(int param0) {
        MatchingFieldValidator.field_m = MatchingFieldValidator.field_m + 1;
        FullscreenCountdownAndTooltipState.field_l = 0;
        LoginMethodCookie.playSoundEffect(96, param0 - 88, 0, 30, 100);
        LoginMethodCookie.playSoundEffect(255, param0 ^ 104, 1200, 35, param0);
    }

    private final void spawnWaveForModeOne(byte param0) {
        int stackIn_47_0 = 0;
        int stackIn_60_0 = 0;
        PlayfieldEntity stackIn_65_0 = null;
        boolean stackIn_66_1 = false;
        int stackIn_77_0 = 0;
        int stackIn_78_1 = 0;
        PlayfieldEntity stackIn_82_0 = null;
        boolean stackIn_83_1 = false;
        int stackIn_106_0 = 0;
        int stackIn_107_1 = 0;
        int var2;
        int var3;
        int var4;
        Object var5;
        int var6;
        int var7;
        int var8;
        PlayfieldEntity var9;
        int var10;
        PlayfieldEntity var11;
        int var11_int;
        int var12;
        PlayfieldEntity var13;
        PlayfieldEntity var14;
        PlayfieldEntity var15;
        var12 = field_A;
        var2 = FullscreenNoticeResources.nextGameplayRandomInt(param0 - 31, 3) + Windows1252AndPowerupState.field_c;
        if (var2 > ResourceArchive.field_c[PendingAchievementStatusRequest.field_h] &&
          Windows1252AndPowerupState.field_c <= ResourceArchive.field_c[PendingAchievementStatusRequest.field_h]) {
          var2 = ResourceArchive.field_c[PendingAchievementStatusRequest.field_h];
        }
        if (param0 != 91) {
          this.spawnWaveForModeOne((byte) 51);
        }
        regionExit1: {
          var3 = FullscreenNoticeResources.nextGameplayRandomInt(35, 640);
          var4 = -64 + FrameTimer.field_e.field_f + FullscreenNoticeResources.nextGameplayRandomInt(param0 ^ -39, 128);
          var5 = null;
          var10 = var2;
          if (var10 != 0 &&
            1 != var10 &&
            var10 != 4) {
            if (var10 == 5) {
              WhirlpoolHasher.field_e = 0;
              for (var10 = 0; var10 < 5; var10++) {
                AccountRegistrationPanel.field_y.addLast(108, new PlayfieldEntity(var3, 64 * -var10 - 64, var4, 1));
              }
            } else {
              boolean decompiledFrameCompleted0 = true;
              if (2 != var10 &&
                var10 != 6 &&
                var10 != 11 &&
                var10 != 13) {
                if (var10 != 3 &&
                  var10 != 16) {
                  if (var10 == 8) {
                    WhirlpoolHasher.field_e = 0;
                    for (var10 = -8; var10 <= 8; var10++) {
                      AccountRegistrationPanel.field_y.addLast(86, new PlayfieldEntity(320 + var10 * 24, -Math.abs(-64 + 64 * var10), 320 + 24 * var10, 1));
                    }
                  } else {
                    if (var10 == 18) {
                      var6 = -64;
                      WhirlpoolHasher.field_e = 0;
                      if (FullscreenNoticeResources.nextGameplayRandomInt(param0 + 31, 2) == 0) {
                        var8 = 24;
                        var7 = 80;
                      } else {
                        var7 = 560;
                        var8 = -24;
                      }
                      for (var10 = -10; var10 <= 10; var10++) {
                        var11 = new PlayfieldEntity(var7, var6, 640 - var7, 17);
                        var11.field_p = true;
                        var7 = var7 + var8;
                        var6 -= 16;
                        AccountRegistrationPanel.field_y.addLast(param0 ^ 29, var11);
                      }
                    } else {
                      if (7 != var10 &&
                        var10 != 15 &&
                        var10 != 19) {
                        if (var10 != 9 &&
                          var10 != 14) {
                          if (10 == var10) {
                            WhirlpoolHasher.field_e = 50;
                            var10 = 0;
                            while (true) {
                              stackIn_106_0 = var10;
                              if (WhirlpoolHasher.field_l == 2) {
                                stackIn_107_1 = 10;
                              } else {
                                stackIn_107_1 = 5;
                              }
                              if (stackIn_106_0 >= stackIn_107_1) {
                                break regionExit1;
                              }
                              AccountRegistrationPanel.field_y.addLast(70, new PlayfieldEntity(var3, -64 + -var10 * 64, var4, 4));
                              var10++;
                            }
                          }
                          switch (var10) {
                            case 12:
                              WhirlpoolHasher.field_e = -50;
                              AccountRegistrationPanel.field_y.addLast(78, new PlayfieldEntity(var3, -64, var3, 12));
                              break regionExit1;
                            case 17:
                              WhirlpoolHasher.field_e = -50;
                              AccountRegistrationPanel.field_y.addLast(61, new PlayfieldEntity(32, -64, 32, 12));
                              AccountRegistrationPanel.field_y.addLast(84, new PlayfieldEntity(608, -64, 608, 12));
                              break regionExit1;
                            default:
                              break regionExit1;
                            case 20:
                              var9 = new PlayfieldEntity(320, -256, var4, 15);
                              AccountRegistrationPanel.field_y.addLast(param0 - 7, var9);
                              DraggableWidgetContainer.field_C = var9.field_k;
                              Windows1252AndPowerupState.field_c = ResourceArchive.field_c[PendingAchievementStatusRequest.field_h] + 1;
                              AccountRequestState.field_d = AccountRequestState.field_d + 1;
                              FullscreenCountdownAndTooltipState.field_l = 0;
                              LoginMethodCookie.playSoundEffect(255, 12, 0, 41, 100);
                              ArchiveProvider.field_f.removeOwnedListener(ResizableModalDialog.field_P);
                              ResizableModalDialog.field_P.resetWhileDetached();
                              ResizableModalDialog.field_P = ProxySocketConnector.field_h;
                              ArchiveProvider.field_f.addListener(ResizableModalDialog.field_P);
                              ResizableModalDialog.field_P.setTrackerPlaybackGain(ByteArrayPoolSupport.field_b);
                              break regionExit1;
                          }
                        }
                        WhirlpoolHasher.field_e = 0;
                        for (var10 = 0; var10 < 5; var10++) {
                          AccountRegistrationPanel.field_y.addLast(95, new PlayfieldEntity(var3, -64 + -var10 * 64, var4, 1));
                          AccountRegistrationPanel.field_y.addLast(94, new PlayfieldEntity(-var3 + 640, 64 * -var10 - 64, -var4 + 640, 1));
                        }
                      } else {
                        WhirlpoolHasher.field_e = 150;
                        AccountRegistrationPanel.field_y.addLast(81, new PlayfieldEntity(var3, -64, var4, 3));
                      }
                    }
                  }
                  break regionExit1;
                }
                WhirlpoolHasher.field_e = 100;
                var10 = 0;
                while (true) {
                  stackIn_77_0 = ~var10;
                  if (2 == WhirlpoolHasher.field_l) {
                    stackIn_78_1 = 2;
                  } else {
                    stackIn_78_1 = 1;
                  }
                  if (stackIn_77_0 <= ~stackIn_78_1) {
                    decompiledFrameCompleted0 = false;
                    break;
                  }
                  var11 = new PlayfieldEntity(var3, -64 + -var10 * 64, FullscreenNoticeResources.nextGameplayRandomInt(77, 128) - 64, 5);
                  var11.field_h = (PlayfieldEntity) (var5);
                  if (3 == var2) {
                    stackIn_82_0 = var11;
                    stackIn_83_1 = (WhirlpoolHasher.field_l != 2);
                    stackIn_82_0.field_p = stackIn_83_1;
                  }
                  var5 = var11;
                  AccountRegistrationPanel.field_y.addLast(59, var11);
                  var10++;
                }
              }
              if (decompiledFrameCompleted0) {
                WhirlpoolHasher.field_e = 0;
                var10 = 0;
                while (true) {
                  stackIn_60_0 = (2 == WhirlpoolHasher.field_l) ? 10 : 5;
                  if (stackIn_60_0 <= var10) {
                    break;
                  }
                  var15 = new PlayfieldEntity(var3, -64 + -var10 * 64, var4, 2);
                  if (2 == var2) {
                    stackIn_65_0 = var15;
                    stackIn_66_1 = (WhirlpoolHasher.field_l != 2);
                    stackIn_65_0.field_p = stackIn_66_1;
                  }
                  var15.field_h = (PlayfieldEntity) (var5);
                  if (var10 == 0) {
                    var5 = var15;
                  }
                  if (!var15.field_p) {
                    var15.field_i = -64 + (var3 + FullscreenNoticeResources.nextGameplayRandomInt(-127, 128));
                  }
                  AccountRegistrationPanel.field_y.addLast(param0 ^ 22, var15);
                  var10++;
                }
              }
            }
            break regionExit1;
          }
          if (Windows1252AndPowerupState.field_c >= 4) {
            WhirlpoolHasher.field_e = 0;
            for (var10 = -3; var10 < 4; var10++) {
              AccountRegistrationPanel.field_y.addLast(param0 ^ 5, new PlayfieldEntity(24 * var10 + 320, -Math.abs(var10 * 64 - 64), var10 * 7680, 1));
            }
          } else {
            var13 = new PlayfieldEntity(var3, -64, var4, 22);
            SpriteAlignmentAndEntityQueue.insertPlayfieldCompanion(param0 - 207, var13);
            var13.field_n = FullscreenNoticeResources.nextGameplayRandomInt(-128, 16) - 8;
            var13.field_z = FullscreenNoticeResources.nextGameplayRandomInt(-127, 64) + 32;
            var13.field_l = FullscreenNoticeResources.nextGameplayRandomInt(param0 - 219, 36);
            if (FullscreenNoticeResources.nextGameplayRandomInt(26, 2) != 0) {
              stackIn_47_0 = 640 - FullscreenNoticeResources.nextGameplayRandomInt(-128, 128);
            } else {
              stackIn_47_0 = FullscreenNoticeResources.nextGameplayRandomInt(param0 - 217, 128);
            }
            var11_int = stackIn_47_0;
            var14 = new PlayfieldEntity(var11_int, -128, var4, 22);
            SpriteAlignmentAndEntityQueue.insertPlayfieldCompanion(-120, var14);
            var14.field_n = FullscreenNoticeResources.nextGameplayRandomInt(51, 16) - 8;
            var14.field_z = FullscreenNoticeResources.nextGameplayRandomInt(-126, 64) + 32;
            var14.field_l = FullscreenNoticeResources.nextGameplayRandomInt(-126, 36);
            WhirlpoolHasher.field_e = var2 * 30 - (-25 - 50 * WhirlpoolHasher.field_l);
            AccountRegistrationPanel.field_y.addLast(param0 + 3, new PlayfieldEntity(128 + FullscreenNoticeResources.nextGameplayRandomInt(11, 384), -128, FrameTimer.field_e.field_f, 1));
          }
        }
    }

    final void clearClientResources(byte param0) {
        StarCannon.clearStaticReferences(122);
        AccountTextComparisonAndLayout.resetStaticState(-1);
        BenefitsScreenResources.clearBenefitsAndRegistrationText(true);
        IncomingChatAndAccountDialog.clearStaticReferences(91);
        BaseMenuWidgetStyle.clearStaticReferences(-29826);
        KeyboardInput.clearStaticReferences(-115);
        RegistrationAndArchiveErrorText.clearStaticReferences(87);
        PasswordHintAndPopupResources.clearStaticReferences(-76);
        NetworkGameClient.clearStaticReferences((byte) 39);
        ClientException.clearStaticReferences((byte) 70);
        GameApplet.clearAppletShellReferences(1719);
        AsyncUrlDownload.clearStaticReferences((byte) 121);
        MouseInput.clearStaticReferences(true);
        MouseWheelSource.clearStaticReferences(15686);
        SoftwareRasterizer.clearStaticReferences();
        ResourceArchive.clearStaticReferences(0);
        BitmapFont.clearStaticReferences();
        RankedRowsAndReconnectState.clearStaticReferences(-1);
        SignupAndLowGraphicsResources.clearStaticReferences(82);
        PacketBuffer.clearStaticReferences((byte) -59);
        ClientClockAndFramePresentation.clearStaticReferences(-121);
        LoadingTextAndDialogState.clearStaticReferences(-5504);
        CanvasAndAudioSetup.clearStaticReferences(23675);
        LoginDialogAndElapsedTime.clearStaticReferences((byte) 103);
        BossMusicAndConnectionState.resetStaticState(-76);
        PowerupAndPendingRequests.clearStaticReferences(30518);
        LoadingTextAndAchievementArtwork.clearStaticReferences(-3);
        ArchiveFactoryAndPlayerNameState.clearStaticReferences(-15552);
        ChatRecordAndNameSuggestionText.clearStaticReferences(-113);
        LogoMeshAndSoftwareDrawing.clearStaticReferences(572996488);
        PasswordErrorAndFrameResources.clearStaticReferences(4);
        TooltipAndIndexedSpriteSupport.clearStaticReferences(0);
        LevelFourAndEmailValidation.clearStaticReferences(false);
        FrameTimer.clearStartupResourceReferences(0);
        AwtRasterBuffer.clearDeclaredStaticReferences(-124);
        StartupAssetLoadingSequence.clearStaticReferences(89);
        FullscreenFocusCanvas.clearStaticReferences(-1);
        ViewportSizingController.clearStaticReferences(2);
        PlayfieldEntity.resetStaticState(15415);
        PlayfieldEffect.clearEffectSupportReferences(32);
        MenuScreen.clearStaticReferences(0);
        StartupAndTriangleRenderingSupport.clearStartupAndRasterReferences(-98);
        MusicTrackData.clearTrackClassReferences((byte) -113);
        TrackerMusicPlayer.clearStaticReferences();
        AudioOutput.clearStaticReferences();
        ArchiveNetworkClient.clearArchiveClientReferences((byte) 101);
        DiskCacheWorker.resetStaticState((byte) 27);
        BufferedRandomAccessFile.clearStaticReferences(-12539);
        BufferedSocket.resetStaticState(105);
        DelayedPcmStream.clearStaticReferences((byte) -61);
        IntrusiveNode.clearDeclaredStaticReferences(false);
        SpriteState.clearSpriteStateReferences((byte) -80);
        DualLinkNode.clearStaticReferences((byte) -115);
        AccountNameNormalization.clearStaticReferences(-27240);
        int var2 = 82 / ((param0 + 63) / 62);
        MenuSelectionInput.clearStaticReferences(0);
        HighscoreAndBackdropResources.clearHighscoreAndRenderReferences(640);
        GameTitleAndFullscreenText.clearStaticReferences(-1);
        KeyboardAndBackdropState.clearBackdropSupportReferences(0);
        PcmOutputWorker.clearStaticReferences(false);
        PulseLaserAndInputState.clearStaticReferences((byte) -126);
        ClientExceptionSupport.resetStaticState(false);
        AccountSessionAndAchievementIconState.clearStaticReferences(0);
        BrowserCookieAndGameResources.clearStaticReferences((byte) -117);
        PulsePowerAndExclusiveText.clearStaticReferences(20342);
        ModalDialogHost.clearStaticReferences(-14528);
        AccountCreationResultPanel.clearStaticReferences((byte) -90);
        ProgressDialog.clearStaticReferences(false);
        StandardContentDialog.clearContentDialogReferences(-11147);
        ProgressMessageDialog.clearDeclaredStaticReferences(-1);
        AccountRegistrationPanel.clearStaticReferences((byte) 126);
        GuestPlayConfirmationForm.clearStaticReferences(-117);
        LoginPanel.clearStaticReferences(-128);
        DisplayNameSelectionPanel.clearStaticReferences(false);
        LoginIdentifier.clearStaticReferences((byte) 67);
        WidgetThemeAndAccountAlphabet.clearStaticReferences(false);
        CalendarAndArchiveResources.clearStaticReferences(-12837);
        ArchiveIndex.clearStaticReferences((byte) 94);
        GzipDecompressor.clearStaticReferences((byte) 59);
        ArchiveProvider.clearArchiveProviderReferences((byte) 13);
        SynthesizerVoice.clearStaticReferences();
        VorbisSample.clearStaticReferences();
        VorbisFloor.clearStaticReferences();
        SoundCache.clearStaticReferences((byte) 80);
        IntrusiveNodeHashTable.clearStaticReferences((byte) -125);
        MediumDifficultyPromptAndScratchBuffer.clearDifficultyPromptSupport(true);
        Windows1252AndPowerupState.clearStaticReferences(128);
        IndexedSpriteState.clearStaticReferences(-109);
        BitPacketBuffer.clearStaticReferences(36);
        DialogFrameAndLogoTiming.resetStaticState(20811);
        AccountMenuAndOfferState.resetStaticState(2);
        ClientErrorReportingAndSignupText.clearErrorReporterReferences(false);
        HighscoreAndAccountCharacterSupport.clearStaticReferences(30334);
        BossSpritesAndAccountHints.clearStaticReferences((byte) -63);
        LoginCredentialType.clearStaticReferences((byte) -104);
        LoginCredentials.clearCredentialClassReferences((byte) -22);
        SocketArchiveNetworkClient.clearStaticReferences((byte) -98);
        SecondaryNodeQueueWithCursor.clearLoginAndLeaderboardReferences(126);
        NetworkArchiveRequest.clearDeclaredStaticReferences((byte) 108);
        DiskArchiveRequest.clearDeclaredStaticReferences(-64);
        CachedArchiveSource.clearStaticReferences((byte) 113);
        BoundedRandomAccessFile.clearStaticReferences(0);
        PowerupGuideAndOverlaySupport.clearStaticReferences((byte) 1);
        ArchiveRequest.clearStaticReferences(0);
        IsaacRandom.clearStaticReferences(-730625660);
        AccountFeedbackMessages.resetStaticState((byte) 98);
        FullscreenStatusDialog.resetStaticState(true);
        IndexedSpriteLoadingAndMenuGraphics.clearStaticReferences((byte) 6);
        DefaultTextWidgetRenderer.resetStaticState((byte) 125);
        RasterProjectionTables.clearStaticReferences();
        GraphicsAndResumeMenuLabels.clearStaticReferences(-12241);
        MeshMaterial.clearStaticReferences(21367);
        MeshVertexData.clearStaticReferences((byte) -49);
        DelayedPacketAndLoginHelpers.clearStaticReferences(-1);
        CharacterEncodingAndFrameState.clearStaticReferences((byte) 79);
        EmailValidationAndDialogState.clearStaticReferences(64);
        LoginScreenState.clearLoginScreenReferences(-29584);
        PowerOrbAndMembershipResources.clearStaticReferences((byte) -77);
        PowerupDescriptionsAndTypes.clearPowerupSupportReferences(-1);
        AgeAndAchievementMenuResources.clearStaticReferences((byte) 93);
        InheritableWidgetStyle.clearStaticReferences(true);
        NodeHashTableWithCursor.clearStaticReferences(0);
        DelegatingCanvas.clearStaticReferences((byte) 56);
        NameValidationAndMenuSelection.clearNameValidationReferences(-1);
        IntHashTable.clearStaticReferences(true);
        ByteStorage.resetStaticState((byte) 63);
        Bzip2Decompressor.clearStaticReferences();
        Bzip2State.clearStaticReferences(-4918);
        ReflectionCheckRequest.clearStaticReferences((byte) 80);
        ByteArrayPoolSupport.clearBytePoolAndTextReferences((byte) 40);
        EventQueueAndGameDataSupport.clearStaticReferences((byte) 48);
        CheckBoxRenderer.clearStaticReferences(-81);
        StatefulWidgetTheme.clearStaticReferences(3);
        RotarySelectorRenderer.clearStaticReferences((byte) -118);
        SliderTrackRenderer.clearStaticReferences(-124);
        TextLayout.clearStaticReferences((byte) -74);
        UiWidget.clearWidgetClassReference((byte) -44);
        InteractiveWidget.clearStaticReferences(-115);
        SingleChildWidgetContainer.resetStaticState(0);
        ResizableModalDialog.releaseDeclaredStaticReferences(false);
        ModalDialog.clearDeclaredStaticReferences((byte) -37);
        DequeWidgetContainer.clearContainerStaticReferences((byte) 73);
        IntrusiveDequeIterator.clearStaticReferences(125);
        ArchiveConnectionAndLogoAudioSupport.clearStaticReferences((byte) -107);
        ScoreAndInputEventState.resetStaticState(426388817);
        QuickChatPhraseDefinition.clearStaticReferences(-75);
        UsernameAndConfirmationResources.clearStaticReferences((byte) -14);
        QuickChatDefinitionCache.resetStaticState(-32769);
        WeightedObjectCache.clearStaticReferences((byte) 123);
        UtcCalendarAndPacketHelpers.clearStaticReferences((byte) -62);
        HuffmanDecoder.clearStaticReferences(true);
        AppletWindowAndBenefitsState.clearStaticReferences((byte) -120);
        LoginAccountCreationResources.clearAccountArtworkReferences(false);
        SocketConnector.clearSocketConnectorReferences(12);
        ProxyAuthenticationRequiredException.clearStaticReferences(-11434);
        NanoFrameTimer.clearTimerClassSpriteReference(-22720);
        ImageProducerRasterBuffer.clearStaticReferences(0);
        DisplayMode.clearStaticReferences(-124);
        WhirlpoolHasher.clearStaticReferences(-109);
        LabeledWidgetContainer.clearStaticReferences((byte) -95);
        EditableTextField.clearStaticReferences((byte) 73);
        ContentTransitionDialog.clearStaticReferences(-102);
        StripedProgressWidget.clearStaticReferences(1851621384);
        NameSuggestionsPanel.clearStaticReferences(-16);
        RichTextWidget.clearDeclaredStaticReferences((byte) 119);
        ValidationStatusIcon.clearArchiveAndUiReferences(934716193);
        ValidationStatusWidget.clearTextWidgetReferences(-200);
        CheckBoxWidget.resetStaticState(13329);
        TextFieldValidator.clearValidatorClassReference((byte) 100);
        InstructionsAndAchievementResources.clearStaticReferences(-117);
        RegistrationAgreementPane.clearStaticReferences(0);
        RadialSelectorWidget.clearStaticReferences((byte) 115);
        SliderWidget.clearStaticReferences((byte) 126);
        SoundFilter.clearStaticReferences();
        SpriteAlignmentAndEntityQueue.clearStaticReferences(-23);
        RichTextLayout.clearDeclaredStaticReferences((byte) -2);
        DirectByteStorage.clearStaticReferences(20756);
        GrowableIntArray.resetStaticState(32729);
        DraggableWidgetContainer.clearStaticReferences(-123);
        DropTargetWidgetContainer.resetDeclaredStaticState(9392);
        PowerupType.clearStaticReferences(4432);
        IterableNodeHashTable.clearStaticReferences(false);
        SecondaryNodeDeque.clearStaticReferences(-110);
        WeightedCacheEntry.clearStaticReferences(1);
        StrongCacheEntry.clearDeclaredStaticReferences(99);
        ProxySocketConnector.clearStaticReferences(115);
        MeshProjectionAndWidgetDefaults.clearStaticReferences(8192);
        NodeHashTableIterator.clearHashIteratorClassReference(true);
        SecondaryNodeDequeIterator.clearStaticReferences(-18147);
        ReflectionReplyAndUiResources.clearStaticReferences(false);
        SpriteButtonRenderer.clearStaticReferences(122);
        LoginFieldRenderer.clearStaticReferences((byte) -46);
        FullscreenNoticeResources.clearFullscreenNoticeReferences(4);
        CheckMarkBoxRenderer.clearStaticReferences(18172);
        AlphaWidgetContainer.clearAccountUiReferences(24288);
        PendingRankingTableRequest.clearStaticReferences((byte) 35);
        PendingHighscoreSubmission.clearStaticReferences(0);
        LeaderboardFilterAndInputState.resetStaticState((byte) -45);
        ContactListEntry.clearDeclaredStaticReferences(8240);
        SolidSpriteFactoryAndAppletState.clearAppletAndSpriteSupportReferences(-113);
        QuickChatHelpAndProjection.clearStaticReferences(-91);
        PendingAchievementStatusRequest.clearStaticReferences(-1);
        PendingAchievementSubmission.clearAchievementStaticReferences(9681);
        AccountRequestState.releaseStatics(true);
        AccountServiceResult.clearStaticReferences(-1);
        AccountValidationResult.resetStaticState(-115);
        AccountCreationPhaseAndText.clearAccountPhaseResources(45);
        DelayedIncomingPacket.clearStaticReferences((byte) 119);
        DialogMessagePane.clearStaticReferences(0);
        LoginMethodCookie.clearStaticReferences(true);
        UsernameLoginCredentials.clearStaticReferences(83);
        AlternateUsernameLoginCredentials.clearStaticReferences((byte) 121);
        EmailLoginCredentials.clearStaticReferences(32);
        FullscreenNoticeType.clearStaticReferences((byte) 64);
        ScoreSubmissionAndVictoryText.clearStaticReferences((byte) -128);
        AccountIdentifierAndBytePoolState.clearAccountAndBytePoolReferences((byte) 95);
        FullscreenCountdownAndTooltipState.clearStaticReferences(124);
        ArchiveDataAndUnreadMessageState.clearStaticReferences(true);
        SpriteBackedWidgetStyle.clearStaticReferences(2147483647);
        TextLineMetrics.resetStaticState(false);
        AccountNameAvailabilityValidator.resetStaticState(0);
        PasswordValidator.clearStaticReferences((byte) -98);
        ConfirmedEmailAvailabilityValidator.clearDeclaredStaticReferences(1);
        AgeValidator.clearDeclaredStaticReferences(24979);
        MatchingFieldValidator.clearGameTextAndSpriteReferences((byte) 114);
        FullscreenAndMenuSpriteState.clearStaticReferences((byte) 92);
        TextHotspotBounds.clearTooltipAndInputReferences(false);
        WeaponInstructionsAndLoginMethod.clearStaticReferences(11);
        DebouncedFieldValidator.clearStaticReferences(1);
        PasswordRuleResultAndLinePainter.clearValidationClassReferences(false);
        this.field_u = null;
    }

    final void renderClientFrame(byte param0) {
        Object stackIn_3_0 = null;
        int stackIn_7_0 = 0;
        Object stackIn_7_1 = null;
        boolean stackIn_8_2 = false;
        boolean stackIn_88_0 = false;
        Object var2;
        int var3_int;
        AchievementUnlockNotice var3;
        int var4;
        int var5;
        int var6;
        int var3_intLifetime1;
        int var4Lifetime1;
        int var3_intLifetime1Lifetime1;
        var6 = field_A;
        if (MenuSelectionInput.field_a != null) {
          stackIn_3_0 = MenuSelectionInput.field_a;
        } else {
          stackIn_3_0 = DialogMessagePane.field_E;
        }
        var2 = stackIn_3_0;
        if (ProxyAuthenticationRequiredException.shouldShowClientLoadingView(4)) {
          stackIn_7_0 = 320;
          stackIn_7_1 = var2;
          if (MenuSelectionInput.field_a != null) {
            stackIn_8_2 = true;
          } else {
            stackIn_8_2 = IntHashTable.field_d;
          }
          CharacterEncodingAndFrameState.drawStartupOrMenuFrame(stackIn_7_0, (java.awt.Canvas) (stackIn_7_1), stackIn_8_2);
          return;
        }
        if (param0 != 22) {
          this.spawnWaveForModeOne((byte) -102);
        }
        if (!ContactListEntry.field_ib) {
          TextHotspotBounds.drawLoadingDialogToCanvas((java.awt.Canvas) (var2), (byte) -128);
          return;
        }
        if (RankedRowsAndReconnectState.field_a != null) {
          LoginIdentifier.setLoadingProgress(DelayedIncomingPacket.field_i, -13923, 100.0f);
          TextHotspotBounds.drawLoadingDialogToCanvas((java.awt.Canvas) (var2), (byte) 72);
          return;
        }
        if (FullscreenFocusCanvas.field_d == 0) {
          SoftwareRasterizer.clearRaster();
        } else {
          var3_int = (320 - FrameTimer.field_e.field_f) / 48;
          BenefitsScreenResources.field_b[ModalDialog.field_E[2]].drawScaled(var3_int, 240 + ClientErrorReportingAndSignupText.field_c, 320, 240);
          BenefitsScreenResources.field_b[ModalDialog.field_E[1]].drawScaled(var3_int, ClientErrorReportingAndSignupText.field_c, 320, 240);
          BenefitsScreenResources.field_b[ModalDialog.field_E[0]].drawScaled(var3_int, -240 + ClientErrorReportingAndSignupText.field_c, 320, 240);
          var3_int += 320;
          BenefitsScreenResources.field_b[ModalDialog.field_E[5]].drawScaled(var3_int, ClientErrorReportingAndSignupText.field_c + 240, 320, 240);
          BenefitsScreenResources.field_b[ModalDialog.field_E[4]].drawScaled(var3_int, ClientErrorReportingAndSignupText.field_c, 320, 240);
          BenefitsScreenResources.field_b[ModalDialog.field_E[3]].drawScaled(var3_int, -240 + ClientErrorReportingAndSignupText.field_c, 320, 240);
          var3_int += 320;
          BenefitsScreenResources.field_b[ModalDialog.field_E[2]].drawScaled(var3_int, 240 + ClientErrorReportingAndSignupText.field_c, 320, 240);
          BenefitsScreenResources.field_b[ModalDialog.field_E[1]].drawScaled(var3_int, ClientErrorReportingAndSignupText.field_c, 320, 240);
          BenefitsScreenResources.field_b[ModalDialog.field_E[0]].drawScaled(var3_int, -240 + ClientErrorReportingAndSignupText.field_c, 320, 240);
          var3_int -= 960;
          BenefitsScreenResources.field_b[ModalDialog.field_E[5]].drawScaled(var3_int, 240 + ClientErrorReportingAndSignupText.field_c, 320, 240);
          BenefitsScreenResources.field_b[ModalDialog.field_E[4]].drawScaled(var3_int, ClientErrorReportingAndSignupText.field_c, 320, 240);
          BenefitsScreenResources.field_b[ModalDialog.field_E[3]].drawScaled(var3_int, -240 + ClientErrorReportingAndSignupText.field_c, 320, 240);
        }
        if (MouseWheelSource.field_c == -1) {
          if (50 <= MeshProjectionAndWidgetDefaults.field_c) {
            SpriteButtonRenderer.field_r.drawOpaque(-SpriteButtonRenderer.field_r.field_x + 640 >> 1, 0);
          } else {
            MouseWheelSource.field_e.drawOpaque(-MouseWheelSource.field_e.field_x + 640 >> 1, 0);
            if (25 >= MeshProjectionAndWidgetDefaults.field_c &&
              field_z != -2) {
              SpriteButtonRenderer.field_r.drawWithOpacity(640 - SpriteButtonRenderer.field_r.field_x >> 1, 0, -(MeshProjectionAndWidgetDefaults.field_c * 10) + 250);
            }
            if (MeshProjectionAndWidgetDefaults.field_c > 25) {
              SpriteButtonRenderer.field_r.drawWithOpacity(-SpriteButtonRenderer.field_r.field_x + 640 >> 1, 0, -250 + 10 * MeshProjectionAndWidgetDefaults.field_c);
            }
          }
        }
        if (ValidationStatusWidget.field_L != field_z) {
          if (MeshProjectionAndWidgetDefaults.field_c <= 25) {
            var3_intLifetime1 = -MeshProjectionAndWidgetDefaults.field_c + 25 << 2;
            if (-1 == field_z) {
              this.renderPlayfield(var3_intLifetime1, 7306);
            }
            if (ValidationStatusWidget.field_L == -1) {
              this.renderPlayfield(-var3_intLifetime1 + 100, 7306);
            }
            if (3 == ValidationStatusWidget.field_L &&
              1 == field_z) {
              this.renderPlayfield(0, 7306);
            }
            if (ValidationStatusWidget.field_L == 1 &&
              field_z == 3) {
              this.renderPlayfield(0, param0 + 7284);
            }
            if (field_z >= 0) {
              IndexedSpriteLoadingAndMenuGraphics.field_a[field_z].drawMenuTransition(320, var3_intLifetime1);
            }
          }
          if (MeshProjectionAndWidgetDefaults.field_c > 25 &&
            ValidationStatusWidget.field_L >= 0) {
            var3_intLifetime1Lifetime1 = -25 + MeshProjectionAndWidgetDefaults.field_c << 2;
            if (ValidationStatusWidget.field_L == -1) {
              this.renderPlayfield(var3_intLifetime1Lifetime1, 7306);
            }
            if (field_z == -1) {
              this.renderPlayfield(-var3_intLifetime1Lifetime1 + 100, 7306);
            }
            if (ValidationStatusWidget.field_L == 3 &&
              field_z == 1) {
              this.renderPlayfield(0, 7306);
            }
            if (1 == ValidationStatusWidget.field_L &&
              3 == field_z) {
              this.renderPlayfield(0, 7306);
            }
            IndexedSpriteLoadingAndMenuGraphics.field_a[ValidationStatusWidget.field_L].drawMenuTransition(320, var3_intLifetime1Lifetime1);
          }
        } else {
          if (field_z == -1) {
            this.renderPlayfield(100, 7306);
          } else {
            if (field_z == 1) {
              this.renderPlayfield(0, 7306);
            }
            if (3 == field_z &&
              ProgressDialog.field_cb == 1) {
              this.renderPlayfield(0, 7306);
            }
            IndexedSpriteLoadingAndMenuGraphics.field_a[field_z].drawMenuTransition(320, 100);
          }
        }
        var3 = (AchievementUnlockNotice) (PasswordErrorAndFrameResources.field_a.beginForward(-3905));
        if (var3 != null) {
          var5 = this.field_B;
          if (80 <= var5) {
            if (230 <= var5) {
              var4 = -(var5 / 2) + 123;
            } else {
              var4 = 8;
            }
          } else {
            var4 = var5 / 2 - 32;
          }
          LoadingTextAndAchievementArtwork.field_c[var3.field_g].drawQuarterSizeAveraged(8, var4);
          DropTargetWidgetContainer.field_y.drawString(AgeValidator.field_j[var3.field_g], 48, var4 + DropTargetWidgetContainer.field_y.field_p, 65535, -1);
        }
        if (TextLineMetrics.field_e != 0) {
          var4Lifetime1 = 256 * IsaacRandom.field_e / 50;
          if (0 < var4Lifetime1) {
            SoftwareRasterizer.fillRectangleAlpha(0, 0, SoftwareRasterizer.field_j, SoftwareRasterizer.field_f, 0, var4Lifetime1);
          }
        }
        if (CheckBoxWidget.isSessionMenuActive(-23093)) {
          SoftwareRasterizer.fillRectangleAlpha(0, 0, 640, 480, 0, 128);
          SoftwareRasterizer.fillRectangle(-12 + (-(ClientException.getOverlayContentWidth(6940) / 2) + 320), -12 - GameTitleAndFullscreenText.getOverlayContentHeight(20) / 2 + 240, 24 + ClientException.getOverlayContentWidth(6940), 24 + GameTitleAndFullscreenText.getOverlayContentHeight(20), 0);
          IndexedSpriteLoadingAndMenuGraphics.setMenuFrameStyle(32513, DisplayMode.field_f, 12, 12);
        }
        if (BoundedRandomAccessFile.refreshSessionRetryAndCheckLoginStage(false) &&
          !CheckBoxWidget.isSessionMenuActive(param0 ^ -23075)) {
          stackIn_88_0 = (MenuSelectionInput.field_a != null);
          MediumDifficultyPromptAndScratchBuffer.drawDimmedLoadingOverlay(stackIn_88_0, param0 ^ 106);
        }
        ClientClockAndFramePresentation.drawRasterToCanvas((java.awt.Canvas) (var2), 0, 0, -23466);
        return;
    }

    final void initializeClient(int param0) {
        int var2;
        int var3;
        int var2Lifetime1;
        var3 = field_A;
        this.initializeFramework(9, 9, 0, 8, true, 6, false, 7);
        LoginCredentials.field_b = new Sprite[9];
        for (var2 = 0; var2 < 9; var2++) {
          LoginCredentials.field_b[var2] = new Sprite(1, 1);
          LoginCredentials.field_b[var2].field_B[0] = 65535;
        }
        var2Lifetime1 = 60 % ((param0 + 23) / 47);
        BufferedSocket.field_m = 33023;
        LoginCredentials.field_b[4] = null;
        AccountServiceResult.field_b = 16777215;
        ClientExceptionSupport.field_a = 33023;
        AudioOutput.configureAudio(22050, false, 10);
        LogoMeshAndSoftwareDrawing.field_f = AudioOutput.createOutput(LogoMeshAndSoftwareDrawing.field_e, (java.awt.Component) ((Object) DialogMessagePane.field_E), 0, 512);
        EventQueueAndGameDataSupport.field_d = AudioOutput.createOutput(LogoMeshAndSoftwareDrawing.field_e, (java.awt.Component) ((Object) DialogMessagePane.field_E), 1, 22050);
        DisplayMode.field_k = new PcmStreamMixer();
        ArchiveProvider.field_f = new PcmStreamMixer();
        LogoMeshAndSoftwareDrawing.field_f.setRootStream(DisplayMode.field_k);
        EventQueueAndGameDataSupport.field_d.setRootStream(ArchiveProvider.field_f);
        RichTextLayout.field_m = 0;
        KeyboardAndBackdropState.field_b = false;
        ByteArrayPoolSupport.field_b = 128;
        FullscreenCountdownAndTooltipState.field_l = 0;
        LogoMeshAndSoftwareDrawing.field_g = 64;
        StandardContentDialog.field_gb = -2048;
        WhirlpoolHasher.field_l = 0;
        Windows1252AndPowerupState.field_c = -2;
        FullscreenFocusCanvas.field_d = 2;
        this.configurePacketTypes(false, false, false, true, -752);
        HyperlinkRendererAndOfferParameters.readMembershipOfferParameters(0, -75, 16777215, 0, PendingAchievementStatusRequest.field_l, (java.applet.Applet) (this));
    }

    final void disposeClient(int param0) {
        if (MenuSelectionInput.field_a != null) {
          PendingHighscoreSubmission.exitFullscreenAndRestoreCanvas(param0 ^ -25109);
        }
        if (null != LogoMeshAndSoftwareDrawing.field_f) {
          LogoMeshAndSoftwareDrawing.field_f.dispose();
        }
        if (null != EventQueueAndGameDataSupport.field_d) {
          EventQueueAndGameDataSupport.field_d.dispose();
        }
        PowerupGuideAndOverlaySupport.shutDownGameClient(2);
        if (param0 != -25109) {
          this.updateGameplayTick((byte) 25);
        }
    }

    public static void clearStaticReferences(int param0) {
        field_C = null;
        if (param0 <= 121) {
          return;
        }
        field_y = null;
    }

    private final void updateMenuBackground(boolean param0) {
        int fieldTemp$0 = 0;
        int var3;
        var3 = field_A;
        SocketConnector.field_a = SocketConnector.field_a - 1;
        SoundCache.field_d = SoundCache.field_d + 1;
        if (LoginDialogAndElapsedTime.field_a != 0) {
          ScoreAndInputEventState.field_d = ScoreAndInputEventState.field_d + DialogFrameAndLogoTiming.field_e;
          SpriteBackedWidgetStyle.field_i = SpriteBackedWidgetStyle.field_i + 2;
          SocketConnector.field_a = SocketConnector.field_a + 1;
          SoundCache.field_d = SoundCache.field_d + 1;
          DialogFrameAndLogoTiming.field_e = DialogFrameAndLogoTiming.field_e - MenuScreen.field_d * DialogFrameAndLogoTiming.field_e;
        }
        if (GameTitleAndFullscreenText.field_c[98]) {
          MenuScreen.field_d = MenuScreen.field_d + AgeAndAchievementMenuResources.field_d;
          SoundCache.field_d = SoundCache.field_d + 5;
          SocketConnector.field_a = SocketConnector.field_a + 5;
          SpriteBackedWidgetStyle.field_i = SpriteBackedWidgetStyle.field_i + 10;
          DialogFrameAndLogoTiming.field_e = DialogFrameAndLogoTiming.field_e - AgeAndAchievementMenuResources.field_d * ScoreAndInputEventState.field_d;
        }
        if (GameTitleAndFullscreenText.field_c[99]) {
          SocketConnector.field_a = SocketConnector.field_a + 3;
          ScoreAndInputEventState.field_d = ScoreAndInputEventState.field_d - ResizableModalDialog.field_Q;
          DialogFrameAndLogoTiming.field_e = DialogFrameAndLogoTiming.field_e + MenuScreen.field_d * ResizableModalDialog.field_Q;
          SoundCache.field_d = SoundCache.field_d + 7;
          SpriteBackedWidgetStyle.field_i = SpriteBackedWidgetStyle.field_i + 10;
        }
        if (GameTitleAndFullscreenText.field_c[84]) {
          DialogFrameAndLogoTiming.field_e = DialogFrameAndLogoTiming.field_e - ScoreAndInputEventState.field_d;
          MenuScreen.field_d = MenuScreen.field_d + 1;
          SocketConnector.field_a = SocketConnector.field_a + 10;
          SoundCache.field_d = SoundCache.field_d - 10;
        }
        ReflectionCheckRequest.field_f = ReflectionCheckRequest.field_f + 1;
        RichTextLayout.field_u = 256;
        if (5 < ReflectionCheckRequest.field_f) {
          ReflectionCheckRequest.field_f = ReflectionCheckRequest.field_f - 5;
          AccountFeedbackMessages.field_a = AccountFeedbackMessages.field_a + 1;
          if (AccountFeedbackMessages.field_a >= 5) {
            AccountFeedbackMessages.field_a = AccountFeedbackMessages.field_a - 5;
          }
        }
        if (null != PasswordErrorAndFrameResources.field_a.beginForward(-3905)) {
          fieldTemp$0 = this.field_B + 1;
          this.field_B = this.field_B + 1;
          if (fieldTemp$0 == 335) {
            this.field_B = 0;
            PasswordErrorAndFrameResources.field_a.removeFirst((byte) 39);
          }
        }
        if (TextLineMetrics.field_e != 0) {
          if (1 == TextLineMetrics.field_e) {
            IsaacRandom.field_e = IsaacRandom.field_e + 1;
            if (IsaacRandom.field_e == 50) {
              if (!CheckBoxWidget.isSessionMenuActive(-23093)) {
                PasswordErrorAndFrameResources.openOfflineLoginPanelAtStage(0);
              } else {
                CanvasAndAudioSetup.startOfflineAccountLogin((byte) -58);
              }
              TextLineMetrics.field_e = 2;
            }
          } else {
            if (TextLineMetrics.field_e != 2) {
              IsaacRandom.field_e = IsaacRandom.field_e - 1;
              if (IsaacRandom.field_e == 0) {
                TextLineMetrics.field_e = 0;
              }
            } else {
              if (MouseInput.isOfflineMode(77)) {
                field_z = FullscreenStatusDialog.field_ab;
              } else {
                RankedRowsAndReconnectState.field_a = FullscreenAndMenuSpriteState.queueAchievementQuery(4, (byte) 113);
                HighscoreAndAccountCharacterSupport.submitHighscoreForRun(WhirlpoolHasher.field_l + ScoreAndInputEventState.field_a * 3, 23820);
                field_z = QuickChatPhraseDefinition.field_o;
              }
              if (CheckBoxWidget.isSessionMenuActive(-23093)) {
                NanoFrameTimer.applyAccountOverlayTheme(240, 12, 22, DisplayMode.field_f, 18, 320, DisplayMode.field_f, 12, PowerupDescriptionsAndTypes.field_b, -11, 12, false);
              }
              TextLineMetrics.field_e = 3;
              ValidationStatusWidget.field_L = field_z;
            }
          }
        } else {
          if (ValidationStatusWidget.field_L == field_z) {
            if (field_z != -1) {
              IndexedSpriteLoadingAndMenuGraphics.field_a[field_z].updateMenuInput(0);
            } else {
              this.updateGameplayTick((byte) 110);
            }
          } else {
            MeshProjectionAndWidgetDefaults.field_c = MeshProjectionAndWidgetDefaults.field_c + 1;
            if (25 <= MeshProjectionAndWidgetDefaults.field_c &&
              -1 == ValidationStatusWidget.field_L) {
              MeshProjectionAndWidgetDefaults.field_c = 50;
            }
            if (MeshProjectionAndWidgetDefaults.field_c >= 50) {
              field_z = ValidationStatusWidget.field_L;
            }
          }
        }
        if (!param0) {
          this.reopenAssetArchives(-117);
        }
    }

    public StarCannon() {
        this.field_D = 0;
        this.field_B = 0;
    }

    final static void initializeAccountInterface(ResourceArchive param0, boolean param1, int param2, ResourceArchive param3, ResourceArchive param4) {
        try {
          LoadingTextAndDialogState.field_a = SectorCacheStore.createAccountValidationState("", 15);
          if (param2 != -20169) {
            field_E = 's';
          }
          LoadingTextAndDialogState.field_a.recordValidationResponse(false, false);
          DialogFrameAndLogoTiming.loadCommonUiResources(param0, param4, (byte) 95, param3);
          BufferedRandomAccessFile.initializeAccountDialogHost(30000);
          AlphaWidgetContainer.field_x = AlternateUsernameLoginCredentials.field_k;
          DualLinkNode.field_k = AlternateUsernameLoginCredentials.field_k;
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "StarCannon.V(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ',' + (param4 != null ? "{...}" : "null") + ')');
        }
    }

    private final void spawnWaveForModeTwo(byte param0) {
        int stackIn_58_0 = 0;
        int stackIn_59_1 = 0;
        int stackIn_67_0 = 0;
        int stackIn_68_1 = 0;
        int stackIn_104_0 = 0;
        int var2;
        int var3;
        int var4;
        Object var5;
        PlayfieldEntity var6;
        int var7;
        int var8;
        PlayfieldEntity var8_ref_bf;
        int var9;
        int var10;
        PlayfieldEntity var11;
        int var12;
        int var7Lifetime1;
        int var8Lifetime1;
        int var9Lifetime1;
        int var10Lifetime1;
        PlayfieldEntity var11Lifetime1;
        int var8Lifetime1Lifetime1;
        var12 = field_A;
        var2 = FullscreenNoticeResources.nextGameplayRandomInt(-127, 3) + Windows1252AndPowerupState.field_c;
        if (ResourceArchive.field_c[PendingAchievementStatusRequest.field_h] < var2 &&
          Windows1252AndPowerupState.field_c <= ResourceArchive.field_c[PendingAchievementStatusRequest.field_h]) {
          var2 = ResourceArchive.field_c[PendingAchievementStatusRequest.field_h];
        }
        boolean decompiledFrameRemainder0 = true;
        boolean decompiledFrameCompleted2 = true;
        boolean decompiledFrameCompleted1 = true;
        boolean decompiledFrameCompleted0 = true;
        var3 = FullscreenNoticeResources.nextGameplayRandomInt(-126, 640);
        var4 = -64 + FrameTimer.field_e.field_f + FullscreenNoticeResources.nextGameplayRandomInt(-127, 128);
        var5 = null;
        var7 = var2;
        if (var7 != 0 &&
          3 != var7) {
          if (var7 == 10) {
            WhirlpoolHasher.field_e = 0;
            var7 = -64;
            if (FullscreenNoticeResources.nextGameplayRandomInt(-126, 2) == 0) {
              var8 = 80;
              var9 = 24;
            } else {
              var9 = -24;
              var8 = 560;
            }
            for (var10 = -10; 10 >= var10; var10++) {
              var11 = new PlayfieldEntity(var8, var7, 640 - var8, 17);
              var7 -= 16;
              var11.field_p = true;
              var8 = var8 + var9;
              AccountRegistrationPanel.field_y.addLast(107, var11);
            }
            decompiledFrameRemainder0 = false;
          }
          else {
            if (var7 != 1 &&
              11 != var7 &&
              var7 != 5) {
              if (2 != var7 &&
                var7 != 9) {
                if (var7 != 4 &&
                  var7 != 15) {
                  if (var7 != 6 &&
                    19 != var7) {
                    if (7 == var7) {
                      WhirlpoolHasher.field_e = 0;
                      AccountRegistrationPanel.field_y.addLast(73, new PlayfieldEntity(var3, -64, var4, 3));
                      AccountRegistrationPanel.field_y.addLast(64, new PlayfieldEntity(640 - var3, -64, 640 - var3, 21));
                    } else {
                      if (var7 != 8 &&
                        var7 != 14) {
                        if (var7 != 12 &&
                          var7 != 16) {
                          if (13 == var7) {
                            WhirlpoolHasher.field_e = -50;
                            var7 = FullscreenNoticeResources.nextGameplayRandomInt(-126, 180) + 32;
                            AccountRegistrationPanel.field_y.addLast(74, new PlayfieldEntity(var7, -64, var7, 12));
                            var7 = 608 - FullscreenNoticeResources.nextGameplayRandomInt(-128, 180);
                            AccountRegistrationPanel.field_y.addLast(56, new PlayfieldEntity(var7, -64, var7, 12));
                          } else {
                            if (var7 == 17) {
                              WhirlpoolHasher.field_e = -50;
                              AccountRegistrationPanel.field_y.addLast(82, new PlayfieldEntity(32, -64, 32, 21));
                              if (FullscreenNoticeResources.nextGameplayRandomInt(34, 2) == 0) {
                                AccountRegistrationPanel.field_y.addLast(91, new PlayfieldEntity(320, -32, 320, 18));
                                AccountRegistrationPanel.field_y.addLast(67, new PlayfieldEntity(320, -96, 320, 18));
                                AccountRegistrationPanel.field_y.addLast(79, new PlayfieldEntity(320, -160, 320, 18));
                              } else {
                                AccountRegistrationPanel.field_y.addLast(69, new PlayfieldEntity(320, -96, 320, 21));
                              }
                              AccountRegistrationPanel.field_y.addLast(106, new PlayfieldEntity(608, -64, 608, 21));
                            } else {
                              if (18 == var7) {
                                WhirlpoolHasher.field_e = 150;
                                AccountRegistrationPanel.field_y.addLast(76, new PlayfieldEntity(var3, -64, var4, 3));
                                var7 = 0;
                                while (true) {
                                  stackIn_104_0 = (2 == WhirlpoolHasher.field_l) ? 2 : 1;
                                  if (stackIn_104_0 <= var7) {
                                    AccountRegistrationPanel.field_y.addLast(107, new PlayfieldEntity(-var3 + 640, -64, 640 - var4, 3));
                                    decompiledFrameCompleted2 = false;
                                    break;
                                  }
                                  AccountRegistrationPanel.field_y.addLast(112, new PlayfieldEntity(320, 64 * -var7 - 128, 320, 3));
                                  var7++;
                                }
                              }
                              if ((decompiledFrameCompleted2) &&
                                ((20 == var7))) {
                                var6 = new PlayfieldEntity(320, -256, var4, 16);
                                AccountRegistrationPanel.field_y.addLast(88, var6);
                                DraggableWidgetContainer.field_C = var6.field_k;
                                Windows1252AndPowerupState.field_c = 1 + ResourceArchive.field_c[PendingAchievementStatusRequest.field_h];
                                AccountRequestState.field_d = AccountRequestState.field_d + 1;
                                FullscreenCountdownAndTooltipState.field_l = 0;
                                LoginMethodCookie.playSoundEffect(255, 12, 0, 41, 100);
                                ArchiveProvider.field_f.removeOwnedListener(ResizableModalDialog.field_P);
                                ResizableModalDialog.field_P.resetWhileDetached();
                                ResizableModalDialog.field_P = ProxySocketConnector.field_h;
                                ArchiveProvider.field_f.addListener(ResizableModalDialog.field_P);
                                ResizableModalDialog.field_P.setTrackerPlaybackGain(ByteArrayPoolSupport.field_b);
                              }
                            }
                          }
                        } else {
                          WhirlpoolHasher.field_e = 100;
                          AccountRegistrationPanel.field_y.addLast(75, new PlayfieldEntity(var3, -64, -64 + FullscreenNoticeResources.nextGameplayRandomInt(-1, 128), 5));
                        }
                      } else {
                        WhirlpoolHasher.field_e = 0;
                        var7 = 0;
                        if (FullscreenNoticeResources.nextGameplayRandomInt(62, 2) != 0) {
                          var9Lifetime1 = -24;
                          var8Lifetime1 = 560;
                        } else {
                          var8Lifetime1 = 80;
                          var9Lifetime1 = 24;
                        }
                        for (var10Lifetime1 = -10; var10Lifetime1 <= 10; var10Lifetime1++) {
                          var11Lifetime1 = new PlayfieldEntity(var8Lifetime1, var7, 640 - var8Lifetime1, 17);
                          var7 -= 16;
                          var11Lifetime1.field_p = true;
                          var8Lifetime1 = var8Lifetime1 + var9Lifetime1;
                          AccountRegistrationPanel.field_y.addLast(100, var11Lifetime1);
                        }
                        var8Lifetime1Lifetime1 = 64 + FullscreenNoticeResources.nextGameplayRandomInt(100, 512);
                        AccountRegistrationPanel.field_y.addLast(95, new PlayfieldEntity(var8Lifetime1Lifetime1, -96, var8Lifetime1Lifetime1, 21));
                      }
                    }
                  } else {
                    WhirlpoolHasher.field_e = 0;
                    for (var7 = 0; 5 > var7; var7++) {
                      AccountRegistrationPanel.field_y.addLast(117, new PlayfieldEntity(var3, -64 + -var7 * 64, var4, 1));
                    }
                    AccountRegistrationPanel.field_y.addLast(122, new PlayfieldEntity(-var3 + 640, -64, -var3 + 640, 21));
                  }
                } else {
                  WhirlpoolHasher.field_e = 0;
                  for (var7 = 0; 5 > var7; var7++) {
                    AccountRegistrationPanel.field_y.addLast(81, new PlayfieldEntity(var3, -64 + -var7 * 64, var4, 1));
                  }
                  AccountRegistrationPanel.field_y.addLast(57, new PlayfieldEntity(640 - var3, -64, -var4 + 640, 3));
                }
                decompiledFrameRemainder0 = !(decompiledFrameCompleted2);
              }
              if ((decompiledFrameRemainder0) &&
                (decompiledFrameCompleted2)) {
                WhirlpoolHasher.field_e = 175;
                var7 = 0;
                while (true) {
                  stackIn_67_0 = var7;
                  if (2 != WhirlpoolHasher.field_l) {
                    stackIn_68_1 = 5;
                  } else {
                    stackIn_68_1 = 10;
                  }
                  if (stackIn_67_0 >= stackIn_68_1) {
                    decompiledFrameCompleted1 = false;
                    break;
                  }
                  AccountRegistrationPanel.field_y.addLast(63, new PlayfieldEntity(var3, -64 + 64 * -var7, var4, 4));
                  var7++;
                }
              }
            }
            if ((decompiledFrameRemainder0) &&
              (decompiledFrameCompleted2) &&
              (decompiledFrameCompleted1)) {
              WhirlpoolHasher.field_e = 0;
              var4 = var3 + FullscreenNoticeResources.nextGameplayRandomInt(-24, 128) - 64;
              var7 = 0;
              while (true) {
                stackIn_58_0 = ~var7;
                if (WhirlpoolHasher.field_l == 2) {
                  stackIn_59_1 = 10;
                } else {
                  stackIn_59_1 = 5;
                }
                if (stackIn_58_0 <= ~stackIn_59_1) {
                  decompiledFrameCompleted0 = false;
                  break;
                }
                var8_ref_bf = new PlayfieldEntity(var3, -64 + 64 * -var7, var4, 2);
                var8_ref_bf.field_h = (PlayfieldEntity) (var5);
                AccountRegistrationPanel.field_y.addLast(115, var8_ref_bf);
                if (var7 == 0) {
                  var5 = var8_ref_bf;
                }
                var7++;
              }
            }
          }
        }
        if ((decompiledFrameRemainder0) &&
          (decompiledFrameCompleted2) &&
          (decompiledFrameCompleted1) &&
          (decompiledFrameCompleted0)) {
          WhirlpoolHasher.field_e = 0;
          for (var7Lifetime1 = -8; var7Lifetime1 < 8; var7Lifetime1++) {
            AccountRegistrationPanel.field_y.addLast(88, new PlayfieldEntity(320 + var7Lifetime1 * 24, -Math.abs(-64 + var7Lifetime1 * 64), 24 * var7Lifetime1 + 320, 1));
          }
        }
        if (param0 < 79) {
          this.spawnWaveForModeZero(112);
        }
    }

    static {
        field_y = new int[8192];
        field_C = "Menu";
        field_z = -2;
    }
}
