/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class KeyboardIconAndPasswordTextState {
    static SpriteData[] keySpriteData;
    static ConnectionStage field_b;
    static String field_c;

    public static void clearStaticReferences(int param0) {
        if (param0 == -7) {
          field_c = null;
          field_b = null;
          keySpriteData = null;
          return;
        }
        keySpriteData = (SpriteData[]) null;
        field_c = null;
        field_b = null;
        keySpriteData = null;
    }

    final static void drawSessionOverlayRows(int param0) {
        int stackIn_21_0 = 0;
        int stackIn_24_0 = 0;
        String stackIn_30_0 = null;
        String stackIn_37_0 = null;
        SoftwareViewportPanel stackIn_47_0 = null;
        int var5 = 0;
        int var10 = AceOfSkies.obfuscationControl ? 1 : 0;
        try {
          int var1_int = AccountValidationOutcome.field_a;
          int var2 = 0;
          if (2 == SeededGradientNoiseSampler.field_c) {
            long var3_long = MonotonicClientClock.correctedCurrentTimeMillis(-71) - PacketBuffer.field_e;
            var2 = (int)((10999L - var3_long) / 1000L);
            if (var2 < 0) {
              var2 = 0;
            }
          }
          for (int var3 = 0; OpenGlReflectionCubeMapEffect.field_g.length > var3; var3++) {
            int var4 = PlayerNameLengthWarningState.field_a[var3];
            if (var4 < 0) {
              var5 = SpriteState.field_t;
            } else if (var4 != MenuInputAndCaptionState.field_b.selectedIndex) {
              var5 = AchievementsAndPreviousLabels.field_b;
            } else {
              var5 = AchievementDescriptionsAndLogoMeshes.field_a;
            }
            String var6 = OpenGlReflectionCubeMapEffect.field_g[var3];
            if (SeededGradientNoiseSampler.field_c == 2 &&
              var2 == 1) {
              if (SecondaryKeyHashTable.field_a.length >= RadialSelectorWidget.field_z.length) {
                stackIn_21_0 = SecondaryKeyHashTable.field_a.length;
              } else {
                stackIn_21_0 = RadialSelectorWidget.field_z.length;
              }
              int var7 = stackIn_21_0;
              if (JaggrabDownloader.field_b.length < NetworkArchiveRequest.field_v.length) {
                stackIn_24_0 = NetworkArchiveRequest.field_v.length;
              } else {
                stackIn_24_0 = JaggrabDownloader.field_b.length;
              }
              int var8 = stackIn_24_0;
              if (var3 >= 6 &&
                6 + var7 > var3) {
                if (var3 - (6 - SecondaryKeyHashTable.field_a.length) - var7 >= 0) {
                  stackIn_30_0 = SecondaryKeyHashTable.field_a[var3 - 6 - (-SecondaryKeyHashTable.field_a.length + var7)];
                } else {
                  stackIn_30_0 = "";
                }
                var6 = stackIn_30_0;
              }
              if (var7 + 7 <= var3 &&
                var8 + (7 + var7) > var3) {
                if (JaggrabDownloader.field_b.length <= -var7 + (var3 - 7)) {
                  stackIn_37_0 = "";
                } else {
                  stackIn_37_0 = JaggrabDownloader.field_b[-var7 + var3 - 7];
                }
                var6 = stackIn_37_0;
              }
            }
            if (-2 == var4) {
              var6 = Integer.toString(var2);
            }
            boolean stackIn_42_0 = true;
            String stackIn_42_1 = var6;
            boolean stackIn_43_2 = !(0 > var4);
            int var7Lifetime1 = IntrusiveDeque.measureOverlayText(stackIn_42_0, stackIn_42_1, stackIn_43_2);
            int var8Lifetime1 = -(var7Lifetime1 >> 1) + TooltipCenterXState.field_a;
            if (var4 >= 0) {
              var1_int = var1_int + TextLayout.field_a;
              if (MenuInputAndCaptionState.field_b.selectedIndex != var4) {
                stackIn_47_0 = QuickChatParameterType.field_a;
              } else {
                stackIn_47_0 = HardwareAnimatedVolumeEffect.field_g;
              }
              SoftwareViewportPanel var9 = stackIn_47_0;
              if (var9 != null) {
                var9.drawTiledPanelFrame(-652, (ProceduralTextureNode.field_g << 1) + var7Lifetime1, FramePresentationException.field_h + (OpenGlTextureCombineMode.field_c << 1), var1_int, -ProceduralTextureNode.field_g + var8Lifetime1);
              }
              var1_int = var1_int + OpenGlTextureCombineMode.field_c;
            }
            if (var4 >= 0) {
              FlightSession.field_e.drawText(var6, var8Lifetime1, TextureFilter.field_b + var1_int, var5, -1);
              var1_int = var1_int + (TextLayout.field_a + OpenGlTextureCombineMode.field_c + FramePresentationException.field_h);
            } else {
              AccountInputAndTooltipState.field_c.drawText(var6, var8Lifetime1, FrameTimer.field_b + var1_int, var5, -1);
              var1_int = var1_int + LoginPanel.field_u;
            }
          }
          if (param0 > -25) {
            KeyboardIconAndPasswordTextState.clearStaticReferences(-84);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var1 = decompiledCaughtException;
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) var1), "qa.C(" + param0 + ')');
        }
    }

    final static void drawStartupLogoAnimation(int param0, byte param1, int param2) {
        int var7Lifetime1;
        int var7Lifetime10;
        int var7Lifetime2Lifetime2;
        int var8 = AceOfSkies.obfuscationControl ? 1 : 0;
        if (0 > SoftwareRendererThreadContext.field_c) {
          return;
        }
        int var3 = -135 + param2;
        int var4 = -35 + param0;
        int var5 = 256;
        if (SoftwareRendererThreadContext.field_c < 75) {
          var5 = (SoftwareRendererThreadContext.field_c << 8) / 75;
        }
        if (SoftwareRendererThreadContext.field_c > 200) {
          var5 = (250 - SoftwareRendererThreadContext.field_c << 8) / 50;
        }
        ProxySocketConnector.bindSpriteAsRasterTarget(AccountRegistrationPanel.field_v, -14492);
        TriangleRasterViewport.syncViewportFromRasterClip();
        SoftwareRasterizer.clearFramebuffer();
        OpenGlFramebuffer.drawStartupLogoMeshes((byte) -124);
        if (var5 < 256) {
          SoftwareRasterizer.fillRectangleAlpha(0, 0, SoftwareRasterizer.stride, SoftwareRasterizer.framebufferHeight, 0, -var5 + 256);
          FramedTextFieldPainter.popSoftwareRasterState(2765);
          if (SoftwareRendererThreadContext.field_c < 150) {
            AccountRegistrationPanel.field_v.drawHalfSize(var3, var4);
          } else {
            HighscoreNameEntry.field_d.drawWithOpacity(var3 + 15, var4 + 10, var5);
          }
          if (param1 != -4) {
            KeyboardIconAndPasswordTextState.drawSessionOverlayRows(109);
          }
          int var6 = SoftwareRendererThreadContext.field_c - 125;
          if (0 < var6) {
            if (var6 >= 50) {
              var6 = -140 + SoftwareRendererThreadContext.field_c;
              if (var6 > 0) {
                int var7 = 256;
                if (var6 < 20) {
                  var7 = 256 * var6 / 20;
                }
                OpenGlPbuffer.field_o.drawWithOpacity(15 + var3, 10 + var4, var5 * var7 >> 8);
              }
              return;
            }
            if (20 > var6) {
              var7Lifetime10 = var6 * 256 / 20;
              ProgressMessageDialog.field_W.drawAdditive(var3, var4, var7Lifetime10);
            } else if (var6 < 30) {
              ProgressMessageDialog.field_W.drawAdditive(var3, var4, 256);
            } else {
              var7Lifetime10 = (12800 - var6 * 256) / 20;
              ProgressMessageDialog.field_W.drawAdditive(var3, var4, var7Lifetime10);
            }
          }
          int var6Lifetime5 = -140 + SoftwareRendererThreadContext.field_c;
          if (var6Lifetime5 > 0) {
            int var7Lifetime9 = 256;
            if (var6Lifetime5 < 20) {
              var7Lifetime9 = 256 * var6Lifetime5 / 20;
            }
            OpenGlPbuffer.field_o.drawWithOpacity(15 + var3, 10 + var4, var5 * var7Lifetime9 >> 8);
          }
          return;
        }
        FramedTextFieldPainter.popSoftwareRasterState(2765);
        if (SoftwareRendererThreadContext.field_c >= 150) {
          HighscoreNameEntry.field_d.drawWithOpacity(var3 + 15, var4 + 10, var5);
          if (param1 != -4) {
            KeyboardIconAndPasswordTextState.drawSessionOverlayRows(109);
          }
          int var6Lifetime1 = SoftwareRendererThreadContext.field_c - 125;
          if (0 < var6Lifetime1 &&
            var6Lifetime1 < 50) {
            if (20 > var6Lifetime1) {
              var7Lifetime1 = var6Lifetime1 * 256 / 20;
              ProgressMessageDialog.field_W.drawAdditive(var3, var4, var7Lifetime1);
            } else if (var6Lifetime1 < 30) {
              ProgressMessageDialog.field_W.drawAdditive(var3, var4, 256);
            } else {
              var7Lifetime1 = (12800 - var6Lifetime1 * 256) / 20;
              ProgressMessageDialog.field_W.drawAdditive(var3, var4, var7Lifetime1);
            }
          }
          int var6Lifetime1Lifetime1 = -140 + SoftwareRendererThreadContext.field_c;
          if (var6Lifetime1Lifetime1 > 0) {
            int var7Lifetime1Lifetime1 = 256;
            if (var6Lifetime1Lifetime1 < 20) {
              var7Lifetime1Lifetime1 = 256 * var6Lifetime1Lifetime1 / 20;
            }
            OpenGlPbuffer.field_o.drawWithOpacity(15 + var3, 10 + var4, var5 * var7Lifetime1Lifetime1 >> 8);
          }
          return;
        }
        AccountRegistrationPanel.field_v.drawHalfSize(var3, var4);
        if (param1 == -4) {
          int var6Lifetime2 = SoftwareRendererThreadContext.field_c - 125;
          if (0 < var6Lifetime2) {
            if (var6Lifetime2 >= 50) {
              var6Lifetime2 = -140 + SoftwareRendererThreadContext.field_c;
              if (var6Lifetime2 > 0) {
                int var7Lifetime2 = 256;
                if (var6Lifetime2 < 20) {
                  var7Lifetime2 = 256 * var6Lifetime2 / 20;
                }
                OpenGlPbuffer.field_o.drawWithOpacity(15 + var3, 10 + var4, var5 * var7Lifetime2 >> 8);
              }
              return;
            }
            if (20 > var6Lifetime2) {
              var7Lifetime2Lifetime2 = var6Lifetime2 * 256 / 20;
              ProgressMessageDialog.field_W.drawAdditive(var3, var4, var7Lifetime2Lifetime2);
            } else if (var6Lifetime2 < 30) {
              ProgressMessageDialog.field_W.drawAdditive(var3, var4, 256);
            } else {
              var7Lifetime2Lifetime2 = (12800 - var6Lifetime2 * 256) / 20;
              ProgressMessageDialog.field_W.drawAdditive(var3, var4, var7Lifetime2Lifetime2);
            }
          }
          int var6Lifetime2Lifetime1 = -140 + SoftwareRendererThreadContext.field_c;
          if (var6Lifetime2Lifetime1 > 0) {
            int var7Lifetime2Lifetime1 = 256;
            if (var6Lifetime2Lifetime1 < 20) {
              var7Lifetime2Lifetime1 = 256 * var6Lifetime2Lifetime1 / 20;
            }
            OpenGlPbuffer.field_o.drawWithOpacity(15 + var3, 10 + var4, var5 * var7Lifetime2Lifetime1 >> 8);
          }
          return;
        }
        KeyboardIconAndPasswordTextState.drawSessionOverlayRows(109);
        int var6Lifetime3 = SoftwareRendererThreadContext.field_c - 125;
        if (0 >= var6Lifetime3) {
          var6Lifetime3 = -140 + SoftwareRendererThreadContext.field_c;
          if (var6Lifetime3 > 0) {
            int var7Lifetime3 = 256;
            if (var6Lifetime3 < 20) {
              var7Lifetime3 = 256 * var6Lifetime3 / 20;
            }
            OpenGlPbuffer.field_o.drawWithOpacity(15 + var3, 10 + var4, var5 * var7Lifetime3 >> 8);
          }
          return;
        }
        if (var6Lifetime3 >= 50) {
          var6Lifetime3 = -140 + SoftwareRendererThreadContext.field_c;
          if (var6Lifetime3 > 0) {
            int var7Lifetime4 = 256;
            if (var6Lifetime3 < 20) {
              var7Lifetime4 = 256 * var6Lifetime3 / 20;
            }
            OpenGlPbuffer.field_o.drawWithOpacity(15 + var3, 10 + var4, var5 * var7Lifetime4 >> 8);
          }
          return;
        }
        if (20 > var6Lifetime3) {
          int var7Lifetime5 = var6Lifetime3 * 256 / 20;
          ProgressMessageDialog.field_W.drawAdditive(var3, var4, var7Lifetime5);
          var6Lifetime3 = -140 + SoftwareRendererThreadContext.field_c;
          if (var6Lifetime3 > 0) {
            int var7Lifetime5Lifetime1 = 256;
            if (var6Lifetime3 < 20) {
              var7Lifetime5Lifetime1 = 256 * var6Lifetime3 / 20;
            }
            OpenGlPbuffer.field_o.drawWithOpacity(15 + var3, 10 + var4, var5 * var7Lifetime5Lifetime1 >> 8);
          }
          return;
        }
        if (var6Lifetime3 < 30) {
          ProgressMessageDialog.field_W.drawAdditive(var3, var4, 256);
          var6Lifetime3 = -140 + SoftwareRendererThreadContext.field_c;
          if (var6Lifetime3 > 0) {
            int var7Lifetime6 = 256;
            if (var6Lifetime3 < 20) {
              var7Lifetime6 = 256 * var6Lifetime3 / 20;
            }
            OpenGlPbuffer.field_o.drawWithOpacity(15 + var3, 10 + var4, var5 * var7Lifetime6 >> 8);
          }
          return;
        }
        int var7Lifetime7 = (12800 - var6Lifetime3 * 256) / 20;
        ProgressMessageDialog.field_W.drawAdditive(var3, var4, var7Lifetime7);
        int var6Lifetime4 = -140 + SoftwareRendererThreadContext.field_c;
        if (var6Lifetime4 > 0) {
          int var7Lifetime8 = 256;
          if (var6Lifetime4 < 20) {
            var7Lifetime8 = 256 * var6Lifetime4 / 20;
          }
          OpenGlPbuffer.field_o.drawWithOpacity(15 + var3, 10 + var4, var5 * var7Lifetime8 >> 8);
        }
        return;
    }

    static {
        field_b = new ConnectionStage();
        field_c = "This password is part of your Player Name, and would be easy to guess";
    }
}
