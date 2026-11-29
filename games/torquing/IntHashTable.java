/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class IntHashTable {
    static IntrusiveDeque field_f;
    static java.awt.Font field_d;
    static LitModelMesh[] field_c;
    private int[] field_a;
    static String field_e;
    static String field_b;

    final static int pollGameLogin(String param0, String param1, byte param2, boolean param3, boolean param4, int param5) {
        try {
          int stackIn_9_0 = 0;
          int stackIn_51_0 = 0;
          boolean stackIn_71_0 = false;
          boolean stackIn_75_0 = false;
          int stackIn_118_0 = 0;
          int stackIn_135_0 = 0;
          int stackIn_137_0 = 0;
          int stackIn_152_0 = 0;
          int stackIn_154_0 = 0;
          RuntimeException stackIn_158_0 = null;
          StringBuilder stackIn_158_1 = null;
          String stackIn_159_2 = null;
          StringBuilder stackIn_162_1 = null;
          String stackIn_163_2 = null;
          int decompiledRegionSelector0 = 0;
          Throwable decompiledCaughtException = null;
          int var6_int = 0;
          String var6 = null;
          RuntimeException var6_ref = null;
          int var7 = 0;
          int var8 = 0;
          Throwable var8_ref_Throwable = null;
          int var9 = 0;
          int var6_intLifetime1;
          int var6_intLifetime2;
          int var6_intLifetime3;
          var9 = Torquing.field_u;
          try {
            if (param2 != 27) {
              field_b = (String) null;
            }
            if (null == CrossedWaveMaskTextureOperation.field_E) {
              var6_int = HslAdjustTextureOperation.pollLobbySocketConnection(269, param3) ? 1 : 0;
              if (var6_int == 0) {
                stackIn_9_0 = -1;
                return stackIn_9_0;
              }
            }
            if (Cp1252ExtensionTable.field_a == TextHotspotBounds.field_o) {
              if (!param3) {
                LevelEntity.field_i = AgeValidator.createCredentialsFromLoginInput(param1, param0, 130, false);
              }
              if (param3 ||
                var9 != 0) {
                LevelEntity.field_i = MonochromeRowCache.createLoginCredentials((byte) -51, false, param0, (String) null, ShapeRasterState.field_e);
              }
              OutgoingPacketState.field_d.position = 0;
              OutgoingPacketState.field_d.writeByte(90, 14);
              OutgoingPacketState.field_d.writeByte(90, LevelEntity.field_i.getCredentialKind(false).field_a);
              DropTargetWidgetContainer.flushOutgoingClientPackets((byte) -122, -1);
              Cp1252ExtensionTable.field_a = StrongCacheEntry.field_v;
            }
            if (StrongCacheEntry.field_v == Cp1252ExtensionTable.field_a &&
              BufferedSocket.pollPacketBytes(1, 0)) {
              var6_intLifetime1 = ScaledVectorShape.field_d.readUnsignedByte((byte) -101);
              if (0 != var6_intLifetime1) {
                PacketReceiveState.field_a = -1;
                Cp1252ExtensionTable.field_a = DialWidgetRenderer.field_e;
                AchievementUnlockState.field_e = var6_intLifetime1;
              }
              if (0 == var6_intLifetime1 ||
                var9 != 0) {
                Cp1252ExtensionTable.field_a = ContentTransitionDialog.field_U;
              }
              ScaledVectorShape.field_d.position = 0;
            }
            if (ContentTransitionDialog.field_U == Cp1252ExtensionTable.field_a &&
              BufferedSocket.pollPacketBytes(8, 0)) {
              PasswordValidator.field_l = ScaledVectorShape.field_d.readLong(48);
              ScaledVectorShape.field_d.position = 0;
              LoginRequestBuilder.buildLoginRequest(LevelEntity.field_i, param5, param3, 19, param4);
              Cp1252ExtensionTable.field_a = PointerAndAccountState.field_a;
            }
            if (Cp1252ExtensionTable.field_a == PointerAndAccountState.field_a &&
              BufferedSocket.pollPacketBytes(1, 0)) {
              var6_intLifetime2 = ScaledVectorShape.field_d.readUnsignedByte((byte) -101);
              AchievementUnlockState.field_e = var6_intLifetime2;
              ScaledVectorShape.field_d.position = 0;
              NormalMapTextureOperation.field_u = null;
              if (var6_intLifetime2 != 0 &&
                1 != var6_intLifetime2) {
                if (8 == var6_intLifetime2) {
                  TrackerModuleArchiveAccess.closeAccountSocket(true);
                  TrackerModule.field_J = false;
                  stackIn_51_0 = var6_intLifetime2;
                  return stackIn_51_0;
                }
                Cp1252ExtensionTable.field_a = DialWidgetRenderer.field_e;
                PacketReceiveState.field_a = -1;
                if (var9 != 0) {
                  Cp1252ExtensionTable.field_a = QuickChatPhrase.field_t;
                  PacketReceiveState.field_a = -1;
                }
              } else {
                Cp1252ExtensionTable.field_a = QuickChatPhrase.field_t;
                PacketReceiveState.field_a = -1;
              }
            }
            if (QuickChatPhrase.field_t == Cp1252ExtensionTable.field_a &&
              IncomingPacketSupport.isIncomingPayloadReady(2)) {
              ShapeRasterState.field_e = ScaledVectorShape.field_d.readLong(param2 + 44);
              MarkerSliderWidget.field_E = ScaledVectorShape.field_d.readUnsignedByte((byte) -101);
              ScaledVectorShape.field_d.readUnsignedByte((byte) -101);
              StripePatternTextureOperation.field_w = ScaledVectorShape.field_d.readUnsignedShort(7088);
              var6 = ScaledVectorShape.field_d.readNullableString(param2 - 8);
              var7 = ScaledVectorShape.field_d.readUnsignedByte((byte) -101);
              if (0 != (1 & var7)) {
                DefaultTextWidgetRenderer.storeReceivedClientSeed(false);
              }
              if (!param3) {
                stackIn_71_0 = (0 != (4 & var7));
                PacketBuffer.field_l = stackIn_71_0;
                stackIn_75_0 = ((var7 & 8) != 0);
                PointerAndAccountState.field_c = stackIn_75_0;
                if (!PointerAndAccountState.field_c) {
                }
              }
              boolean decompiledFrameCompleted0 = true;
              if (MaskBlendTextureOperation.field_t) {
                ScaledVectorShape.field_d.readUnsignedByte((byte) -101);
                ScaledVectorShape.field_d.readUnsignedByte((byte) -101);
                ScaledVectorShape.field_d.readInt((byte) -85);
                RangeRemapTextureOperation.field_w = ScaledVectorShape.field_d.readUnsignedShort(param2 ^ 7083);
                TooltipPanel.field_n = new byte[RangeRemapTextureOperation.field_w];
                var8 = 0;
                while (!(RangeRemapTextureOperation.field_w <= var8)) {
                  TooltipPanel.field_n[var8] = ScaledVectorShape.field_d.readByte((byte) 111);
                  var8++;
                  if (var9 != 0) {
                    decompiledFrameCompleted0 = false;
                    break;
                  }
                }
              }
              if (decompiledFrameCompleted0) {
                IntrusiveDequeCursor.field_e = ScaledVectorShape.field_d.readString((byte) 126);
                AchievementUnlockEvent.field_j = AccountNameNormalizer.normalizeAccountName((CharSequence) ((Object) IntrusiveDequeCursor.field_e), param2 + 82);
                MeshDataBase.field_c = ScaledVectorShape.field_d.readUnsignedByte((byte) -101);
                Cp1252ExtensionTable.field_a = InheritedWidgetStyle.field_cb;
              }
              if (LevelEntity.field_i.getCredentialKind(false) != ResizableModalDialog.field_J) {
                if (LevelEntity.field_i.getCredentialKind(false) == TorquingTextResources.field_f) {
                  IntArrayReadRequest.field_l.rememberLoginMethod(AppletContextSupport.getCurrentApplet(param2 ^ 18), false);
                  if (var9 != 0) {
                    RangeRemapTextureOperation.field_u.rememberLoginMethod(AppletContextSupport.getCurrentApplet(param2 - 18), false);
                  }
                }
              } else {
                RangeRemapTextureOperation.field_u.rememberLoginMethod(AppletContextSupport.getCurrentApplet(param2 - 18), false);
              }
              TrackerModule.field_J = false;
              if (null != var6) {
                ColorRowCache.writeAppletSettingsCookie((byte) -75, var6, AppletContextSupport.getCurrentApplet(9));
              }
              regionExit1: {
                if (!(StripePatternTextureOperation.field_w <= 0) ||
                  PacketBuffer.field_l) {
                  try {
                    JavaScriptBridge.callWithArguments(AppletContextSupport.getCurrentApplet(param2 - 18), new Object[]{TextLineMetrics.decodeBase37DisplayName((byte) -87, ShapeRasterState.field_e)}, 28989, "zap");
                    decompiledRegionSelector0 = 0;
                  } catch (java.lang.Throwable decompiledCaughtParameter0) {
                    decompiledCaughtException = decompiledCaughtParameter0;
                    var8_ref_Throwable = decompiledCaughtException;
                    if (var9 == 0) {
                      decompiledRegionSelector0 = 0;
                    } else {
                      decompiledRegionSelector0 = 1;
                    }
                  }
                  if (decompiledRegionSelector0 == 0) {
                    break regionExit1;
                  }
                }
                try {
                  JavaScriptBridge.callWithoutArguments(AppletContextSupport.getCurrentApplet(9), (byte) -85, "unzap");
                } catch (java.lang.Throwable decompiledCaughtParameter1) {
                  decompiledCaughtException = decompiledCaughtParameter1;
                  var8_ref_Throwable = decompiledCaughtException;
                }
              }
              if (StripePatternTextureOperation.field_w > 0) {
                SocketConnector.field_b = true;
              }
              OutgoingPacketState.field_d.setCipherSeed((byte) -111, TextureSampleOperation.field_s);
              var8 = 0;
              do {
                if (var8 >= 4) {
                  ScaledVectorShape.field_d.setCipherSeed((byte) -114, TextureSampleOperation.field_s);
                  break;
                }
                TextureSampleOperation.field_s[var8] = TextureSampleOperation.field_s[var8] + 50;
                var8++;
              } while (var9 == 0);
              stackIn_118_0 = AchievementUnlockState.field_e;
              return stackIn_118_0;
            }
            if (DialWidgetRenderer.field_e == Cp1252ExtensionTable.field_a &&
              IncomingPacketSupport.isIncomingPayloadReady(2)) {
              TrackerModuleArchiveAccess.closeAccountSocket(true);
              if (7 == AchievementUnlockState.field_e &&
                !TrackerModule.field_J) {
                TrackerModule.field_J = true;
                stackIn_137_0 = -1;
                return stackIn_137_0;
              }
              if (AchievementUnlockState.field_e == 7) {
                AchievementUnlockState.field_e = 3;
              }
              ColorToGrayscaleTextureOperation.field_u = ScaledVectorShape.field_d.readString((byte) 125);
              TrackerModule.field_J = false;
              stackIn_135_0 = AchievementUnlockState.field_e;
              return stackIn_135_0;
            }
            boolean decompiledFrameRemainder0 = true;
            if (null == CrossedWaveMaskTextureOperation.field_E) {
              if (!TrackerModule.field_J) {
                var6_intLifetime3 = InvertTextureOperation.field_t;
                InvertTextureOperation.field_t = DisplayMode.field_a;
                TrackerModule.field_J = true;
                DisplayMode.field_a = var6_intLifetime3;
                decompiledFrameRemainder0 = (var9 != 0);
              }
              if (decompiledFrameRemainder0) {
                if (TiledSpriteTextureOperation.getAccountRequestElapsedMillis((byte) -76) > 30000L) {
                  ColorToGrayscaleTextureOperation.field_u = IntrusiveNodeHashTable.field_h;
                  if (var9 != 0) {
                    ColorToGrayscaleTextureOperation.field_u = GrowableIntArray.field_e;
                  }
                } else {
                  ColorToGrayscaleTextureOperation.field_u = GrowableIntArray.field_e;
                }
                TrackerModule.field_J = false;
                stackIn_152_0 = 3;
                return stackIn_152_0;
              }
            }
            stackIn_154_0 = -1;
            return stackIn_154_0;
          } catch (java.lang.RuntimeException decompiledCaughtParameter2) {
            decompiledCaughtException = decompiledCaughtParameter2;
            var6_ref = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_158_0 = var6_ref;
            stackIn_158_1 = new StringBuilder().append("vb.B(");
            if (param0 == null) {
              stackIn_159_2 = "null";
            } else {
              stackIn_159_2 = "{...}";
            }
            stackIn_162_1 = ((StringBuilder) (Object) stackIn_158_1).append(stackIn_159_2).append(',');
            if (param1 == null) {
              stackIn_163_2 = "null";
            } else {
              stackIn_163_2 = "{...}";
            }
            throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_158_0), ((StringBuilder) (Object) stackIn_162_1).append(stackIn_163_2).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final static EmailValidationError getNumericEmailDomainLabelError(int param0, String param1) {
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        Object stackIn_11_0 = null;
        int stackIn_14_0 = 0;
        int stackIn_14_1 = 0;
        EmailValidationError stackIn_18_0 = null;
        RuntimeException stackIn_22_0 = null;
        StringBuilder stackIn_22_1 = null;
        String stackIn_23_2 = null;
        RuntimeException decompiledCaughtException = null;
        var5 = Torquing.field_u;
        try {
          var2_int = param1.length();
          var3 = 0;
          scanLoop1: while (true) {
            if (var3 < var2_int) {
              var4 = param1.charAt(var3);
              stackIn_14_0 = 48;
              stackIn_14_1 = var4;
              if (var5 != 0) {
                break scanLoop1;
              }
              if (stackIn_14_0 <= stackIn_14_1 &&
                var4 <= 57) {
                var3++;
                continue;
              } else {
                stackIn_11_0 = null;
                return (EmailValidationError) (stackIn_11_0);
              }
            }
            stackIn_14_0 = param0;
            stackIn_14_1 = 4;
            break;
          }
          if (stackIn_14_0 != stackIn_14_1) {
            field_d = (java.awt.Font) null;
          }
          stackIn_18_0 = RadialSelectorWidget.field_H;
          return stackIn_18_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_22_0 = var2;
          stackIn_22_1 = new StringBuilder().append("vb.F(").append(param0).append(',');
          if (param1 == null) {
            stackIn_23_2 = "null";
          } else {
            stackIn_23_2 = "{...}";
          }
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_22_0), ((StringBuilder) (Object) stackIn_22_1).append(stackIn_23_2).append(')').toString());
        }
    }

    static long bitXorLong(long param0, long param1) {
        long stackIn_1_0 = 0L;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var4 = null;
        try {
          stackIn_1_0 = param0 ^ param1;
          return stackIn_1_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) var4), "vb.C(" + param0 + ',' + param1 + ')');
        }
    }

    final static void projectMeshAndBucketFaces(VertexMesh param0, byte param1, boolean param2, int[] param3, int[] param4, boolean param5, boolean param6) {
        int stackIn_62_0 = 0;
        int stackIn_62_1 = 0;
        RuntimeException stackIn_72_0 = null;
        StringBuilder stackIn_72_1 = null;
        String stackIn_73_2 = null;
        StringBuilder stackIn_76_1 = null;
        String stackIn_77_2 = null;
        StringBuilder stackIn_80_1 = null;
        String stackIn_81_2 = null;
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
        var30 = Torquing.field_u;
        try {
          var7_int = 2147483647;
          var8 = -2147483648;
          var21 = param3[3] >> 2;
          var22 = param3[4] >> 2;
          var23 = param3[5] >> 2;
          var24 = param3[6] >> 2;
          var25 = param3[7] >> 2;
          var26 = param3[8] >> 2;
          var27 = param3[9] >> 2;
          var28 = param3[10] >> 2;
          var29 = param3[11] >> 2;
          var13 = var24 * param4[3] - (-(param4[4] * var25) - param4[5] * var26) >> 14;
          var12 = var23 * param4[5] + var22 * param4[4] + var21 * param4[3] >> 14;
          var19 = var26 * param4[11] + param4[10] * var25 + param4[9] * var24 >> 14;
          var18 = var22 * param4[10] + var21 * param4[9] + param4[11] * var23 >> 14;
          var20 = var27 * param4[9] + (param4[10] * var28 + param4[11] * var29) >> 14;
          var16 = var26 * param4[8] + var25 * param4[7] + param4[6] * var24 >> 14;
          var17 = param4[8] * var29 + (var28 * param4[7] + var27 * param4[6]) >> 14;
          var14 = param4[4] * var28 + (var27 * param4[3] + param4[5] * var29) >> 14;
          var15 = var22 * param4[7] + var21 * param4[6] + var23 * param4[8] >> 14;
          var21 = -param3[0] + param4[0];
          var22 = param4[1] - param3[1];
          var23 = -param3[2] + param4[2];
          var9 = var23 * param3[5] + (var21 * param3[3] + param3[4] * var22) >> -FrameTimingSupport.field_b + 16;
          var10 = param3[8] * var23 + (param3[7] * var22 + param3[6] * var21) >> -FrameTimingSupport.field_b + 16;
          var11 = param3[9] * var21 - (-(var22 * param3[10]) - var23 * param3[11]) >> 16;
          if (param1 != -77) {
            IntHashTable.clearIntHashTableStatics(96);
          }
          var21 = TriangleRasterizer.field_g;
          var22 = TriangleRasterizer.field_b;
          var23 = 0;
          scanLoop1: while (true) {
            if (param0.vertexCount > var23) {
              var24 = param0.vertexX[var23];
              var25 = param0.vertexY[var23];
              var26 = param0.vertexZ[var23];
              var27 = var9 + (var15 * var25 + var12 * var24 + var26 * var18 >> 16 - FrameTimingSupport.field_b);
              var28 = var10 + (var25 * var16 + (var24 * var13 + var19 * var26) >> 16 - FrameTimingSupport.field_b);
              var29 = (var26 * var20 + var25 * var17 + var14 * var24 >> 16) + var11;
              stackIn_62_0 = var29;
              stackIn_62_1 = 50;
              if (var30 != 0) {
                if (stackIn_62_0 > stackIn_62_1) {
                  if (ViewportSizingController.field_c.length <= var18) {
                    break scanLoop1;
                  }
                  var19 = param0.field_q[var18];
                  var20 = param0.field_P[var18];
                  var21 = param0.field_a[var18];
                  ViewportSizingController.field_c[var18] = var20 * var12 + (var9 * var19 + var15 * var21) >> 16;
                  ReflectionCheckRequest.field_s[var18] = var13 * var20 + var19 * var10 + var21 * var16 >> 16;
                  GzipDecompressor.field_e[var18] = var21 * var17 + var11 * var19 + var14 * var20 >> 16;
                  var18++;
                  break scanLoop1;
                }
                break scanLoop1;
              }
              if (stackIn_62_0 >= stackIn_62_1) {
                Model.field_m[var23] = var27 / var29 + var21;
                ConstantMonochromeTextureOperation.field_w[var23] = var28 / var29 + var22;
                if (var7_int > var29) {
                  var7_int = var29;
                }
                LevelPhysicsIntegrator.field_b[var23] = var29;
                if (var29 > var8) {
                  var8 = var29;
                }
              } else {
                LevelPhysicsIntegrator.field_b[var23] = -2147483648;
              }
              if (param6) {
                MeshTextureMappingSupport.field_c[var23] = var27 >> FrameTimingSupport.field_b;
                MeshScalingSupport.field_a[var23] = var28 >> FrameTimingSupport.field_b;
                ShadowMaskContribution.field_k[var23] = var29;
              }
              var23++;
              continue;
            }
            boolean decompiledFrameCompleted0 = true;
            if (null != param0.field_N &&
              null != param0.field_v &&
              param0.field_w != null &&
              param0.field_L != null &&
              param0.field_k != null &&
              null != param0.field_h &&
              param0.field_K != null &&
              null != param0.field_D &&
              param0.field_n != null) {
              var23 = 0;
              while (!(var23 >= param0.field_R)) {
                var24 = param0.field_N[var23];
                var25 = param0.field_v[var23];
                var26 = param0.field_w[var23];
                GameConnectionSetup.field_b[var23] = (var18 * var26 + var12 * var24 + var25 * var15 >> 16) + var9;
                PasswordFieldRenderer.field_s[var23] = var10 + (var19 * var26 + (var25 * var16 + var13 * var24) >> 16);
                CrossedWaveMaskTextureOperation.field_z[var23] = var11 + (var24 * var14 + var25 * var17 + var26 * var20 >> 16);
                var24 = param0.field_L[var23];
                var25 = param0.field_k[var23];
                var26 = param0.field_h[var23];
                DefaultTextWidgetRenderer.field_d[var23] = (var26 * var18 + (var24 * var12 + var15 * var25) >> 16) + var9;
                BufferedSocket.field_j[var23] = (var16 * var25 + (var24 * var13 + var19 * var26) >> 16) + var10;
                EmailAvailabilityRequest.field_b[var23] = var11 + (var20 * var26 + var25 * var17 + var14 * var24 >> 16);
                var24 = param0.field_K[var23];
                var25 = param0.field_D[var23];
                var26 = param0.field_n[var23];
                CheckboxWidget.field_D[var23] = var9 + (var18 * var26 + (var12 * var24 + var15 * var25) >> 16);
                ColorGradientTextureOperation.field_s[var23] = var10 + (var16 * var25 + (var24 * var13 + var19 * var26) >> 16);
                TooltipPanel.field_r[var23] = (var26 * var20 + var25 * var17 + var14 * var24 >> 16) + var11;
                var23++;
                if (var30 != 0) {
                  decompiledFrameCompleted0 = false;
                  break;
                }
              }
            }
            if (decompiledFrameCompleted0) {
              if (!param5) {
                break scanLoop1;
              }
              var9 = param4[3];
              var10 = param4[4];
              var11 = param4[5];
              var12 = param4[6];
              var13 = param4[7];
              var14 = param4[8];
              var15 = param4[9];
              var16 = param4[10];
              var17 = param4[11];
            }
            var18 = 0;
            do {
              stackIn_62_0 = ~var18;
              stackIn_62_1 = ~param0.field_C;
              if (stackIn_62_0 <= stackIn_62_1) {
                break;
              }
              if (ViewportSizingController.field_c.length <= var18) {
                break;
              }
              var19 = param0.field_q[var18];
              var20 = param0.field_P[var18];
              var21 = param0.field_a[var18];
              ViewportSizingController.field_c[var18] = var20 * var12 + (var9 * var19 + var15 * var21) >> 16;
              ReflectionCheckRequest.field_s[var18] = var13 * var20 + var19 * var10 + var21 * var16 >> 16;
              GzipDecompressor.field_e[var18] = var21 * var17 + var11 * var19 + var14 * var20 >> 16;
              var18++;
            } while (var30 == 0);
            break;
          }
          ArchiveLoadProgress.bucketVisibleFacesByDepth(param0, var7_int, var8, param2, (byte) 120);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7 = decompiledCaughtException;
          stackIn_72_0 = var7;
          stackIn_72_1 = new StringBuilder().append("vb.D(");
          if (param0 == null) {
            stackIn_73_2 = "null";
          } else {
            stackIn_73_2 = "{...}";
          }
          stackIn_76_1 = ((StringBuilder) (Object) stackIn_72_1).append(stackIn_73_2).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_77_2 = "null";
          } else {
            stackIn_77_2 = "{...}";
          }
          stackIn_80_1 = ((StringBuilder) (Object) stackIn_76_1).append(stackIn_77_2).append(',');
          if (param4 == null) {
            stackIn_81_2 = "null";
          } else {
            stackIn_81_2 = "{...}";
          }
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_72_0), ((StringBuilder) (Object) stackIn_80_1).append(stackIn_81_2).append(',').append(param5).append(',').append(param6).append(')').toString());
        }
    }

    final int findIndex(int param0, int param1) {
        int var3_int = 0;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int stackIn_7_0 = 0;
        int stackIn_8_0 = 0;
        int stackIn_10_0 = 0;
        int stackIn_14_0 = 0;
        int statePc = 0;
        Throwable caughtException = null;
        RuntimeException var3 = null;
        scanLoop1: while (true) {
            switch (statePc) {
                case 0: {
                    var6 = Torquing.field_u;
                    statePc = 1;
                    continue scanLoop1;
                }
                case 1: {
                    try {
                        if (param1 == -485) {
                            statePc = 4;
                            continue scanLoop1;
                        } else {
                            /* Inlined CFG state: 2. */
                            {
                                field_e = (String) null;
                                statePc = 4;
                                continue scanLoop1;
                            }
                        }
                    } catch (Throwable stateCaught_1) {
                        statePc = ((Object) stateCaught_1 instanceof RuntimeException ? 16 : -1);
                        if (statePc == -1) {
                            throw IntHashTable.<RuntimeException>throwUnchecked(stateCaught_1);
                        }
                        caughtException = stateCaught_1;
                        continue scanLoop1;
                    }
                }
                case 4: {
                    try {
                        var3_int = (this.field_a.length >> 1) - 1;
                        var4 = param0 & var3_int;
                        statePc = 5;
                        continue scanLoop1;
                    } catch (Throwable stateCaught_4) {
                        statePc = ((Object) stateCaught_4 instanceof RuntimeException ? 16 : -1);
                        if (statePc == -1) {
                            throw IntHashTable.<RuntimeException>throwUnchecked(stateCaught_4);
                        }
                        caughtException = stateCaught_4;
                        continue scanLoop1;
                    }
                }
                case 5: {
                    try {
                        var5 = this.field_a[var4 + (var4 + 1)];
                        if (var5 != -1) {
                            /* Inlined CFG state: 9. */
                            {
                                stackIn_10_0 = param0;
                                statePc = 10;
                                continue scanLoop1;
                            }
                        } else {
                            /* Inlined CFG state: 6. */
                            {
                                stackIn_7_0 = -1;
                                statePc = 7;
                                continue scanLoop1;
                            }
                        }
                    } catch (Throwable stateCaught_5) {
                        statePc = ((Object) stateCaught_5 instanceof RuntimeException ? 16 : -1);
                        if (statePc == -1) {
                            throw IntHashTable.<RuntimeException>throwUnchecked(stateCaught_5);
                        }
                        caughtException = stateCaught_5;
                        continue scanLoop1;
                    }
                }
                case 7: {
                    stackIn_10_0 = stackIn_7_0;
                    stackIn_8_0 = stackIn_10_0;
                    if (var6 != 0) {
                        statePc = 10;
                        continue scanLoop1;
                    } else {
                        /* Inlined CFG state: 8. */
                        {
                            return stackIn_8_0;
                        }
                    }
                }
                case 10: {
                    try {
                        if (stackIn_10_0 == this.field_a[var4 + var4]) {
                            /* Inlined CFG state: 13. */
                            {
                                stackIn_14_0 = var5;
                                statePc = 14;
                                continue scanLoop1;
                            }
                        } else {
                            /* Inlined CFG state: 11. */
                            {
                                /* Sequential CFG blocks: 11, 15. */
                                {
                                }
                                {
                                    var4 = 1 + var4 & var3_int;
                                    statePc = 5;
                                    continue scanLoop1;
                                }
                            }
                        }
                    } catch (Throwable stateCaught_10) {
                        statePc = ((Object) stateCaught_10 instanceof RuntimeException ? 16 : -1);
                        if (statePc == -1) {
                            throw IntHashTable.<RuntimeException>throwUnchecked(stateCaught_10);
                        }
                        caughtException = stateCaught_10;
                        continue scanLoop1;
                    }
                }
                case 14: {
                    return stackIn_14_0;
                }
                case 16: {
                    var3 = (RuntimeException) ((Object) caughtException);
                    throw RichTextWidget.wrapThrowable((Throwable) ((Object) var3), "vb.E(" + param0 + ',' + param1 + ')');
                }
                default: throw new IllegalStateException("invalid CFG state " + statePc);
            }
        }
    }

    final static void showLoginForm(boolean param0, String param1, boolean param2, int param3) {
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var4 = null;
        try {
          ClientClock.resetAccountFlowState(30);
          DialogHostState.field_a.closeAllDialogs(63);
          TextureMetadata.field_k = new LoginPanel(MembershipTextResources.field_a, (String) null, LocalizedTextFormatter.field_a, param0, param2);
          if (param3 != 4805) {
            IntHashTable.projectMeshAndBucketFaces((VertexMesh) null, (byte) 25, false, (int[]) null, (int[]) null, false, true);
          }
          MandelbrotTextureOperation.field_x = new StandardContentDialog(DialogHostState.field_a, TextureMetadata.field_k);
          DialogHostState.field_a.showDialog(MandelbrotTextureOperation.field_x, (byte) 113);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_8_0 = var4;
          stackIn_8_1 = new StringBuilder().append("vb.H(").append(param0).append(',');
          if (param1 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    public static void clearIntHashTableStatics(int param0) {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        try {
          field_f = null;
          if (param0 <= 3) {
            IntHashTable.getNumericEmailDomainLabelError(56, (String) null);
          }
          field_e = null;
          field_d = null;
          field_b = null;
          field_c = null;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) var1), "vb.G(" + param0 + ')');
        }
    }

    final static int pollAccountAction(int param0, int param1, boolean param2, int param3) {
        RuntimeException var4 = null;
        int stackIn_4_0 = 0;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param3 != 32) {
            IntHashTable.pollGameLogin((String) null, (String) null, (byte) -26, false, true, 109);
          }
          stackIn_4_0 = AccountDialogInput.pollAccountDialogResult(0);
          return stackIn_4_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) var4), "vb.A(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ')');
        }
    }

    IntHashTable(int[] param0) {
        RuntimeException stackIn_31_0 = null;
        StringBuilder stackIn_31_1 = null;
        String stackIn_32_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        var5 = Torquing.field_u;
        try {
          var2_int = 1;
          do {
            if (var2_int > param0.length + (param0.length >> 1)) {
              this.field_a = new int[var2_int + var2_int];
              break;
            }
            var2_int = var2_int << 1;
          } while (var5 == 0);
          var3 = 0;
          do {
            if (var3 >= (var2_int + var2_int)) {
              var3 = 0;
              break;
            }
            this.field_a[var3] = -1;
            var3++;
          } while (var5 == 0);
          while (param0.length > var3) {
            if (var5 != 0) {
              return;
            }
            var4 = var2_int - 1 & param0[var3];
            while (this.field_a[1 + (var4 + var4)] != -1) {
              var4 = -1 + var2_int & var4 + 1;
            }
            this.field_a[var4 + var4] = param0[var3];
            this.field_a[var4 + (var4 + 1)] = var3;
            var3++;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_31_0 = var2;
          stackIn_31_1 = new StringBuilder().append("vb.<init>(");
          if (param0 == null) {
            stackIn_32_2 = "null";
          } else {
            stackIn_32_2 = "{...}";
          }
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_31_0), ((StringBuilder) (Object) stackIn_31_1).append(stackIn_32_2).append(')').toString());
        }
    }

    static {
        field_c = new LitModelMesh[32];
        field_f = new IntrusiveDeque();
        field_e = "SOUND:";
        field_b = "Click";
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> RuntimeException throwUnchecked(Throwable throwable) throws T {
        throw (T) throwable;
    }
}
