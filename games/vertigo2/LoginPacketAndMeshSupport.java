/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LoginPacketAndMeshSupport {
    final static void writeGameLoginRequest(boolean param0, boolean param1, byte param2, int param3, LoginCredentialRequest param4) {
        RuntimeException stackIn_27_0 = null;
        StringBuilder stackIn_27_1 = null;
        String stackIn_28_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var5_int = 0;
        RuntimeException var5 = null;
        int var6 = 0;
        String var7 = null;
        int var8 = 0;
        try {
          ProceduralTextureGraph.field_u[0] = IncomingGamePacketReader.field_r.nextInt();
          ProceduralTextureGraph.field_u[1] = IncomingGamePacketReader.field_r.nextInt();
          ProceduralTextureGraph.field_u[2] = (int)(CellularNoiseTextureFilter.field_F >> 32);
          UiWidget.field_x.position = 0;
          ProceduralTextureGraph.field_u[3] = (int)CellularNoiseTextureFilter.field_F;
          UiWidget.field_x.writeInt(ProceduralTextureGraph.field_u[0], 0);
          UiWidget.field_x.writeInt(ProceduralTextureGraph.field_u[1], 0);
          UiWidget.field_x.writeInt(ProceduralTextureGraph.field_u[2], 0);
          UiWidget.field_x.writeInt(ProceduralTextureGraph.field_u[3], 0);
          LevelCamera.writeRandomDatBytes(UiWidget.field_x, 117);
          UiWidget.field_x.writeShort(param3, -1783);
          param4.writeCredentials(UiWidget.field_x, 47);
          LobbyRoom.field_Wb.position = 0;
          if (param0) {
            LobbyRoom.field_Wb.writeByte(18, 95);
          }
          if (!param0 ||
            Vertigo2.field_L) {
            LobbyRoom.field_Wb.writeByte(16, 78);
          }
          LobbyRoom.field_Wb.position = LobbyRoom.field_Wb.position + 2;
          var5_int = LobbyRoom.field_Wb.position;
          LobbyRoom.field_Wb.writeInt(MeshMaterialDecoder.field_c, 0);
          LobbyRoom.field_Wb.writeLong((byte) -116, ArchiveIndex.field_d);
          var6 = 0;
          if (EllipseTexturePrimitive.field_i) {
            var6 = var6 | 1;
          }
          if (IrregularBrickTextureFilter.field_G) {
            var6 = var6 | 4;
          }
          if (param1) {
            var6 = var6 | 8;
          }
          if (CharacterAnimationSequence.field_g != null) {
            var6 = var6 | 16;
          }
          LobbyRoom.field_Wb.writeByte(var6, -127);
          var7 = Bzip2State.readSavedAppletSettings(LoginPanel.getActiveApplet((byte) 66), (byte) 114);
          if (null == var7) {
            var7 = "";
          }
          LobbyRoom.field_Wb.writeString((byte) 0, var7);
          if (CharacterAnimationSequence.field_g != null) {
            LobbyRoom.field_Wb.writeCircumfixedString(684868900, CharacterAnimationSequence.field_g);
          }
          var8 = -1 % ((param2 - 22) / 34);
          StatefulWidgetRenderer.appendEncryptedPacketPayload(ColorGradientTextureFilter.field_H, LobbyRoom.field_Wb, ConstantMonochromeTextureFilter.field_E, 12, UiWidget.field_x);
          LobbyRoom.field_Wb.patchShortLength((byte) -116, LobbyRoom.field_Wb.position - var5_int);
          HorizontalGradientTextureFilter.flushGamePacketsAndSendKeepalive(50, -1);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_27_0 = var5;
          stackIn_27_1 = new StringBuilder().append("wl.A(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_28_2 = "null";
          } else {
            stackIn_28_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_27_0), ((StringBuilder) (Object) stackIn_27_1).append(stackIn_28_2).append(')').toString());
        }
    }

    final static void bucketVisibleMeshFacesByDepth(SoftwareMesh param0, boolean param1, int param2, int param3, int param4) {
        byte dupTemp$0 = 0;
        boolean stackIn_13_0 = false;
        int stackIn_24_0 = 0;
        int stackIn_34_0 = 0;
        int stackIn_34_1 = 0;
        int stackIn_44_0 = 0;
        RuntimeException stackIn_58_0 = null;
        StringBuilder stackIn_58_1 = null;
        String stackIn_59_2 = null;
        RuntimeException decompiledCaughtException = null;
        boolean stackOut_12_0;
        int var5_int = 0;
        RuntimeException var5 = null;
        int var6 = 0;
        int var7 = 0;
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
        int stackIn_34_0Lifetime1;
        int stackIn_34_1Lifetime1;
        int var8Lifetime1;
        int var9Lifetime1;
        int var10Lifetime1;
        int var12Lifetime1;
        int var13Lifetime1;
        var19 = Vertigo2.field_L ? 1 : 0;
        try {
          if (param3 < 49) {
            return;
          }
          var5_int = InteractiveWidget.bitLength(-110, 3 * (-param2 + param4));
          var6 = param2 * 3;
          var7 = -10 + var5_int;
          Bzip2State.clearMeshDepthBucketCounts(256);
          if (param0.field_G > 0 &&
            null != param0.field_x) {
            CharacterAnimationSequence.clearMeshPriorityBucketCounts(59);
          }
          LobbyTabAndPlayerListState.field_a = 0;
          var8 = 0;
          boolean decompiledNaturalLoopExit0 = false;
          while (!(decompiledNaturalLoopExit0 = (!(param0.field_w > var8)))) {
            var9 = param0.field_p[var8];
            var10 = param0.field_L[var8];
            var11 = param0.field_c[var8];
            stackOut_12_0 = param1;
            stackIn_44_0 = stackOut_12_0 ? 1 : 0;
            stackIn_13_0 = stackOut_12_0;
            if (var19 == 0) {
              if (stackIn_13_0) {
                var12 = IntrusiveDeque.field_a[var9];
                var13 = TextFieldStyle.field_t[var9];
                var14 = IntrusiveDeque.field_a[var10] - var12;
                var15 = -var12 + IntrusiveDeque.field_a[var11];
                var16 = -var13 + TextFieldStyle.field_t[var10];
                var17 = TextFieldStyle.field_t[var11] - var13;
              }
              if (!stackIn_13_0 ||
                -(var15 * var16) + var14 * var17 < 0) {
                var12Lifetime1 = TextHotspotBounds.field_v[var9];
                if (-2147483648 != var12Lifetime1) {
                  var13Lifetime1 = TextHotspotBounds.field_v[var10];
                  if (-2147483648 != var13Lifetime1) {
                    var14 = TextHotspotBounds.field_v[var11];
                    if (var14 != -2147483648) {
                      var15 = -var6 + (var13Lifetime1 + var12Lifetime1 + var14);
                      if (var7 < 0) {
                        stackIn_24_0 = var15 << -var7;
                      } else {
                        stackIn_24_0 = var15 >> var7;
                      }
                      var16 = -stackIn_24_0 + LoginDialogState.field_g.length - 1;
                      var17 = LoginDialogState.field_g[var16];
                      while (true) {
                        if (var17 >> 4 != 0) {
                          var16--;
                          stackIn_34_0 = ~var16;
                          stackIn_34_1 = -1;
                          if (stackIn_34_0 > stackIn_34_1) {
                            System.err.println("Out of range!");
                            break;
                          }
                          var17 = LoginDialogState.field_g[var16];
                          continue;
                        }
                        stackIn_34_0Lifetime1 = var16 << 4;
                        stackIn_34_1Lifetime1 = -var17;
                        var18 = stackIn_34_0Lifetime1 - stackIn_34_1Lifetime1;
                        DropTargetWidgetContainer.field_K[var18] = var8;
                        LoginDialogState.field_g[var16] = var17 + 1;
                        if (param0.field_G > 0 &&
                          param0.field_x != null) {
                          dupTemp$0 = param0.field_x[var8];
                          StrongCacheEntry.field_F[dupTemp$0] = StrongCacheEntry.field_F[dupTemp$0] + 1;
                        }
                        LobbyTabAndPlayerListState.field_a = LobbyTabAndPlayerListState.field_a + 1;
                        break;
                      }
                    }
                  }
                }
              }
              var8++;
              continue;
            }
            break;
          }
          if (decompiledNaturalLoopExit0) {
            stackIn_44_0 = param0.field_G;
          }
          if (stackIn_44_0 > 0 &&
            null != param0.field_x) {
            var8Lifetime1 = 0;
            var9Lifetime1 = 0;
            while (!(StrongCacheEntry.field_F.length <= var9Lifetime1)) {
              var10Lifetime1 = StrongCacheEntry.field_F[var9Lifetime1];
              StrongCacheEntry.field_F[var9Lifetime1] = var8Lifetime1;
              var8Lifetime1 = var8Lifetime1 + var10Lifetime1;
              var9Lifetime1++;
              if (var19 != 0) {
                return;
              }
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_58_0 = var5;
          stackIn_58_1 = new StringBuilder().append("wl.B(");
          if (param0 == null) {
            stackIn_59_2 = "null";
          } else {
            stackIn_59_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_58_0), ((StringBuilder) (Object) stackIn_58_1).append(stackIn_59_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    static {
    }
}
