/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class HighscoreSummaryRow {
    static String field_g;
    static int[][] field_e;
    static Model[][] field_a;
    static String field_b;
    String field_i;
    boolean field_m;
    static int field_k;
    static String field_h;
    static int field_c;
    static boolean[] field_j;
    String field_l;
    static String field_f;
    static String field_d;

    final static void clearStaticReferencesIfRequested(int param0) {
        if (param0 != 2147483647) {
          HighscoreSummaryRow.clearStaticReferences((byte) 56);
        }
    }

    final static IndexedSprite loadIndexedSpriteByName(int param0, String param1, Archive param2, String param3) {
        int var4_int = 0;
        RuntimeException var4 = null;
        int var5 = 0;
        IndexedSprite stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var4_int = param2.getGroupIdByName((byte) 123, param1);
          if (param0 != 0) {
            field_b = (String) null;
          }
          var5 = param2.getFileIdByName(var4_int, param3, 126);
          stackIn_3_0 = SpriteImageTextureFilter.loadFirstIndexedSpriteById(param2, 4080, var5, var4_int);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_6_0 = var4;
          stackIn_6_1 = new StringBuilder().append("vl.F(").append(param0).append(',');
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
          stackIn_12_1 = ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',');
          if (param3 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(')').toString());
        }
    }

    final static void ensureRankingWorkspace(int param0, int param1, int param2) {
        if (ProxySocketConnector.field_f == null ||
          !(param1 <= ProxySocketConnector.field_f.length)) {
          ProxySocketConnector.field_f = new int[param1 * 2];
        }
        if (param2 != -26418) {
          field_h = (String) null;
        }
        if (LobbyThemeAndLeaderboardSupport.field_e == null) {
          LobbyThemeAndLeaderboardSupport.field_e = new int[param1 * 2];
          if (IntrusiveNode.field_g == null ||
            !(param1 <= IntrusiveNode.field_g.length)) {
            IntrusiveNode.field_g = new int[2 * param1];
          }
          if (null != LevelScoreSubmission.field_p &&
            param1 <= LevelScoreSubmission.field_p.length) {
            if (null == TickMarkSlider.field_N) {
              TickMarkSlider.field_N = new int[param1 * 2];
              if (null == BumpLightingTextureFilter.field_A ||
                !(BumpLightingTextureFilter.field_A.length >= param1)) {
                BumpLightingTextureFilter.field_A = new int[param1 * 2];
              }
              if (null == DropTargetWidgetContainer.field_I ||
                !(param1 + param0 <= DropTargetWidgetContainer.field_I.length)) {
                DropTargetWidgetContainer.field_I = new int[2 * (param0 + param1)];
              }
              if (null == RichTextLayout.field_m ||
                !(param1 <= RichTextLayout.field_m.length)) {
                RichTextLayout.field_m = new boolean[2 * param1];
              }
            } else {
              if (TickMarkSlider.field_N.length < param1) {
                TickMarkSlider.field_N = new int[param1 * 2];
                if (null == BumpLightingTextureFilter.field_A ||
                  !(BumpLightingTextureFilter.field_A.length >= param1)) {
                  BumpLightingTextureFilter.field_A = new int[param1 * 2];
                }
                if (null == DropTargetWidgetContainer.field_I ||
                  !(param1 + param0 <= DropTargetWidgetContainer.field_I.length)) {
                  DropTargetWidgetContainer.field_I = new int[2 * (param0 + param1)];
                }
                if (null == RichTextLayout.field_m ||
                  !(param1 <= RichTextLayout.field_m.length)) {
                  RichTextLayout.field_m = new boolean[2 * param1];
                }
              } else {
                if (null == BumpLightingTextureFilter.field_A) {
                  BumpLightingTextureFilter.field_A = new int[param1 * 2];
                  if (null == DropTargetWidgetContainer.field_I ||
                    !(param1 + param0 <= DropTargetWidgetContainer.field_I.length)) {
                    DropTargetWidgetContainer.field_I = new int[2 * (param0 + param1)];
                  }
                  if (null == RichTextLayout.field_m ||
                    !(param1 <= RichTextLayout.field_m.length)) {
                    RichTextLayout.field_m = new boolean[2 * param1];
                  }
                } else {
                  if (BumpLightingTextureFilter.field_A.length < param1) {
                    BumpLightingTextureFilter.field_A = new int[param1 * 2];
                    if (null == DropTargetWidgetContainer.field_I ||
                      !(param1 + param0 <= DropTargetWidgetContainer.field_I.length)) {
                      DropTargetWidgetContainer.field_I = new int[2 * (param0 + param1)];
                    }
                    if (null == RichTextLayout.field_m ||
                      !(param1 <= RichTextLayout.field_m.length)) {
                      RichTextLayout.field_m = new boolean[2 * param1];
                    }
                  } else {
                    if (null == DropTargetWidgetContainer.field_I ||
                      !(param1 + param0 <= DropTargetWidgetContainer.field_I.length)) {
                      DropTargetWidgetContainer.field_I = new int[2 * (param0 + param1)];
                    }
                    if (null == RichTextLayout.field_m) {
                      RichTextLayout.field_m = new boolean[2 * param1];
                    } else {
                      if (param1 > RichTextLayout.field_m.length) {
                        RichTextLayout.field_m = new boolean[2 * param1];
                      }
                    }
                  }
                }
              }
            }
            SoundCache.field_d = -2147483648;
            FrameTimer.field_b = -2147483648;
            BlastEffectRenderer.field_i = 0;
            QuickChatPhraseDefinition.field_x = 2147483647;
            RangeMaskTextureFilter.field_y = 2147483647;
            return;
          }
          LevelScoreSubmission.field_p = new int[2 * param1];
          if (null == TickMarkSlider.field_N ||
            !(TickMarkSlider.field_N.length >= param1)) {
            TickMarkSlider.field_N = new int[param1 * 2];
          }
          if (null == BumpLightingTextureFilter.field_A ||
            !(BumpLightingTextureFilter.field_A.length >= param1)) {
            BumpLightingTextureFilter.field_A = new int[param1 * 2];
          }
          if (null == DropTargetWidgetContainer.field_I ||
            !(param1 + param0 <= DropTargetWidgetContainer.field_I.length)) {
            DropTargetWidgetContainer.field_I = new int[2 * (param0 + param1)];
          }
          if (null == RichTextLayout.field_m ||
            !(param1 <= RichTextLayout.field_m.length)) {
            RichTextLayout.field_m = new boolean[2 * param1];
          }
        } else {
          if (param1 <= LobbyThemeAndLeaderboardSupport.field_e.length) {
            if (IntrusiveNode.field_g == null ||
              !(param1 <= IntrusiveNode.field_g.length)) {
              IntrusiveNode.field_g = new int[2 * param1];
            }
            if (null != LevelScoreSubmission.field_p &&
              param1 <= LevelScoreSubmission.field_p.length) {
              if (null == TickMarkSlider.field_N) {
                TickMarkSlider.field_N = new int[param1 * 2];
                if (null == BumpLightingTextureFilter.field_A ||
                  !(BumpLightingTextureFilter.field_A.length >= param1)) {
                  BumpLightingTextureFilter.field_A = new int[param1 * 2];
                }
                if (null == DropTargetWidgetContainer.field_I ||
                  !(param1 + param0 <= DropTargetWidgetContainer.field_I.length)) {
                  DropTargetWidgetContainer.field_I = new int[2 * (param0 + param1)];
                }
                if (null == RichTextLayout.field_m ||
                  !(param1 <= RichTextLayout.field_m.length)) {
                  RichTextLayout.field_m = new boolean[2 * param1];
                }
              } else {
                if (TickMarkSlider.field_N.length < param1) {
                  TickMarkSlider.field_N = new int[param1 * 2];
                  if (null == BumpLightingTextureFilter.field_A ||
                    !(BumpLightingTextureFilter.field_A.length >= param1)) {
                    BumpLightingTextureFilter.field_A = new int[param1 * 2];
                  }
                  if (null == DropTargetWidgetContainer.field_I ||
                    !(param1 + param0 <= DropTargetWidgetContainer.field_I.length)) {
                    DropTargetWidgetContainer.field_I = new int[2 * (param0 + param1)];
                  }
                  if (null == RichTextLayout.field_m ||
                    !(param1 <= RichTextLayout.field_m.length)) {
                    RichTextLayout.field_m = new boolean[2 * param1];
                  }
                } else {
                  if (null == BumpLightingTextureFilter.field_A) {
                    BumpLightingTextureFilter.field_A = new int[param1 * 2];
                    if (null == DropTargetWidgetContainer.field_I ||
                      !(param1 + param0 <= DropTargetWidgetContainer.field_I.length)) {
                      DropTargetWidgetContainer.field_I = new int[2 * (param0 + param1)];
                    }
                    if (null == RichTextLayout.field_m ||
                      !(param1 <= RichTextLayout.field_m.length)) {
                      RichTextLayout.field_m = new boolean[2 * param1];
                    }
                  } else {
                    if (BumpLightingTextureFilter.field_A.length < param1) {
                      BumpLightingTextureFilter.field_A = new int[param1 * 2];
                      if (null == DropTargetWidgetContainer.field_I ||
                        !(param1 + param0 <= DropTargetWidgetContainer.field_I.length)) {
                        DropTargetWidgetContainer.field_I = new int[2 * (param0 + param1)];
                      }
                      if (null == RichTextLayout.field_m ||
                        !(param1 <= RichTextLayout.field_m.length)) {
                        RichTextLayout.field_m = new boolean[2 * param1];
                      }
                    } else {
                      if (null == DropTargetWidgetContainer.field_I ||
                        !(param1 + param0 <= DropTargetWidgetContainer.field_I.length)) {
                        DropTargetWidgetContainer.field_I = new int[2 * (param0 + param1)];
                      }
                      if (null == RichTextLayout.field_m) {
                        RichTextLayout.field_m = new boolean[2 * param1];
                      } else {
                        if (param1 > RichTextLayout.field_m.length) {
                          RichTextLayout.field_m = new boolean[2 * param1];
                        }
                      }
                    }
                  }
                }
              }
              SoundCache.field_d = -2147483648;
              FrameTimer.field_b = -2147483648;
              BlastEffectRenderer.field_i = 0;
              QuickChatPhraseDefinition.field_x = 2147483647;
              RangeMaskTextureFilter.field_y = 2147483647;
              return;
            }
            LevelScoreSubmission.field_p = new int[2 * param1];
            if (null == TickMarkSlider.field_N ||
              !(TickMarkSlider.field_N.length >= param1)) {
              TickMarkSlider.field_N = new int[param1 * 2];
            }
            if (null == BumpLightingTextureFilter.field_A ||
              !(BumpLightingTextureFilter.field_A.length >= param1)) {
              BumpLightingTextureFilter.field_A = new int[param1 * 2];
            }
            if (null == DropTargetWidgetContainer.field_I ||
              !(param1 + param0 <= DropTargetWidgetContainer.field_I.length)) {
              DropTargetWidgetContainer.field_I = new int[2 * (param0 + param1)];
            }
            if (null == RichTextLayout.field_m ||
              !(param1 <= RichTextLayout.field_m.length)) {
              RichTextLayout.field_m = new boolean[2 * param1];
            }
          } else {
            LobbyThemeAndLeaderboardSupport.field_e = new int[param1 * 2];
            if (IntrusiveNode.field_g == null ||
              !(param1 <= IntrusiveNode.field_g.length)) {
              IntrusiveNode.field_g = new int[2 * param1];
            }
            if (null != LevelScoreSubmission.field_p &&
              param1 <= LevelScoreSubmission.field_p.length) {
              if (null == TickMarkSlider.field_N) {
                TickMarkSlider.field_N = new int[param1 * 2];
                if (null == BumpLightingTextureFilter.field_A) {
                  BumpLightingTextureFilter.field_A = new int[param1 * 2];
                  if (null == DropTargetWidgetContainer.field_I ||
                    !(param1 + param0 <= DropTargetWidgetContainer.field_I.length)) {
                    DropTargetWidgetContainer.field_I = new int[2 * (param0 + param1)];
                  }
                  if (null == RichTextLayout.field_m ||
                    !(param1 <= RichTextLayout.field_m.length)) {
                    RichTextLayout.field_m = new boolean[2 * param1];
                  }
                } else {
                  if (BumpLightingTextureFilter.field_A.length < param1) {
                    BumpLightingTextureFilter.field_A = new int[param1 * 2];
                    if (null == DropTargetWidgetContainer.field_I ||
                      !(param1 + param0 <= DropTargetWidgetContainer.field_I.length)) {
                      DropTargetWidgetContainer.field_I = new int[2 * (param0 + param1)];
                    }
                    if (null == RichTextLayout.field_m ||
                      !(param1 <= RichTextLayout.field_m.length)) {
                      RichTextLayout.field_m = new boolean[2 * param1];
                    }
                  } else {
                    if (null == DropTargetWidgetContainer.field_I ||
                      !(param1 + param0 <= DropTargetWidgetContainer.field_I.length)) {
                      DropTargetWidgetContainer.field_I = new int[2 * (param0 + param1)];
                    }
                    if (null == RichTextLayout.field_m) {
                      RichTextLayout.field_m = new boolean[2 * param1];
                    } else {
                      if (param1 > RichTextLayout.field_m.length) {
                        RichTextLayout.field_m = new boolean[2 * param1];
                      }
                    }
                  }
                }
              } else {
                if (TickMarkSlider.field_N.length < param1) {
                  TickMarkSlider.field_N = new int[param1 * 2];
                  if (null == BumpLightingTextureFilter.field_A ||
                    !(BumpLightingTextureFilter.field_A.length >= param1)) {
                    BumpLightingTextureFilter.field_A = new int[param1 * 2];
                  }
                  if (null == DropTargetWidgetContainer.field_I ||
                    !(param1 + param0 <= DropTargetWidgetContainer.field_I.length)) {
                    DropTargetWidgetContainer.field_I = new int[2 * (param0 + param1)];
                  }
                } else {
                  if (null == BumpLightingTextureFilter.field_A) {
                    BumpLightingTextureFilter.field_A = new int[param1 * 2];
                    if (null == DropTargetWidgetContainer.field_I ||
                      !(param1 + param0 <= DropTargetWidgetContainer.field_I.length)) {
                      DropTargetWidgetContainer.field_I = new int[2 * (param0 + param1)];
                    }
                  } else {
                    if (BumpLightingTextureFilter.field_A.length >= param1) {
                      if (null == DropTargetWidgetContainer.field_I ||
                        !(param1 + param0 <= DropTargetWidgetContainer.field_I.length)) {
                        DropTargetWidgetContainer.field_I = new int[2 * (param0 + param1)];
                      }
                    } else {
                      BumpLightingTextureFilter.field_A = new int[param1 * 2];
                      if (null == DropTargetWidgetContainer.field_I ||
                        !(param1 + param0 <= DropTargetWidgetContainer.field_I.length)) {
                        DropTargetWidgetContainer.field_I = new int[2 * (param0 + param1)];
                      }
                    }
                  }
                }
                if (null == RichTextLayout.field_m) {
                  RichTextLayout.field_m = new boolean[2 * param1];
                } else {
                  if (param1 > RichTextLayout.field_m.length) {
                    RichTextLayout.field_m = new boolean[2 * param1];
                  }
                }
              }
              SoundCache.field_d = -2147483648;
              FrameTimer.field_b = -2147483648;
              BlastEffectRenderer.field_i = 0;
              QuickChatPhraseDefinition.field_x = 2147483647;
              RangeMaskTextureFilter.field_y = 2147483647;
              return;
            }
            LevelScoreSubmission.field_p = new int[2 * param1];
            if (null == TickMarkSlider.field_N ||
              !(TickMarkSlider.field_N.length >= param1)) {
              TickMarkSlider.field_N = new int[param1 * 2];
            }
            if (null == BumpLightingTextureFilter.field_A ||
              !(BumpLightingTextureFilter.field_A.length >= param1)) {
              BumpLightingTextureFilter.field_A = new int[param1 * 2];
            }
            if (null == DropTargetWidgetContainer.field_I ||
              !(param1 + param0 <= DropTargetWidgetContainer.field_I.length)) {
              DropTargetWidgetContainer.field_I = new int[2 * (param0 + param1)];
            }
            if (null != RichTextLayout.field_m &&
              param1 <= RichTextLayout.field_m.length) {
              SoundCache.field_d = -2147483648;
              FrameTimer.field_b = -2147483648;
              BlastEffectRenderer.field_i = 0;
              QuickChatPhraseDefinition.field_x = 2147483647;
              RangeMaskTextureFilter.field_y = 2147483647;
              return;
            }
            RichTextLayout.field_m = new boolean[2 * param1];
          }
        }
        SoundCache.field_d = -2147483648;
        FrameTimer.field_b = -2147483648;
        BlastEffectRenderer.field_i = 0;
        QuickChatPhraseDefinition.field_x = 2147483647;
        RangeMaskTextureFilter.field_y = 2147483647;
    }

    public static void clearStaticReferences(byte param0) {
        field_j = null;
        field_b = null;
        field_a = (Model[][]) null;
        field_f = null;
        field_e = (int[][]) null;
        field_d = null;
        field_h = null;
        if (param0 <= -10) {
          field_g = null;
          return;
        }
    }

    final static void dismissChatComposerOnSessionTransition(int param0) {
        if (param0 > -101) {
          field_b = (String) null;
          MeshProjectionAndLobbyResources.closeChatComposerForTransition(-95);
          return;
        }
        MeshProjectionAndLobbyResources.closeChatComposerForTransition(-95);
    }

    final static Sprite[] createGradientNineSliceFrame(int param0, int param1, int param2, int param3, int param4, int param5) {
        Sprite var16 = null;
        int[] var18 = SoftwareRasterizer.field_l;
        int[] var17 = var18;
        int[] var15 = var17;
        int[] var6 = var15;
        int var7 = SoftwareRasterizer.field_e;
        int var8 = SoftwareRasterizer.field_j;
        Sprite var9 = new Sprite(param1, param0 - param1 * 2);
        var9.bindAsRenderTarget();
        SoftwareRasterizer.fillRectangleVerticalGradient(0, param2, param1, -(param1 * 2) + param0, param4, param5);
        Sprite var10 = new Sprite(param1, param1);
        var10.bindAsRenderTarget();
        SoftwareRasterizer.fillRectangle(0, 0, param1, param1, param4);
        Sprite var11 = new Sprite(16, param1);
        var11.bindAsRenderTarget();
        SoftwareRasterizer.fillRectangle(0, 0, 16, param1, param4);
        Sprite var12 = new Sprite(param1, param1);
        var12.bindAsRenderTarget();
        SoftwareRasterizer.fillRectangle(0, 0, param1, param1, param5);
        Sprite var13 = new Sprite(16, param1);
        var13.bindAsRenderTarget();
        SoftwareRasterizer.fillRectangle(0, 0, 16, param1, param5);
        Object var14 = null;
        if (param3 > 0) {
          var16 = new Sprite(16, 16);
          var14 = var16;
          var16.bindAsRenderTarget();
          SoftwareRasterizer.fillRectangle(0, 0, 16, 16, param3);
        }
        SoftwareRasterizer.setRasterBuffer(var18, var7, var8);
        return new Sprite[]{var10, var11, var10, var9, (Sprite) (var14), var9, var12, var13, var12};
    }

    static {
        field_b = "Email address is unavailable";
        field_f = "Orb coins: ";
        field_g = "<img=2> / <img=10><br><img=1> / <img=12><br><img=3> / <img=11><br><img=4> / <img=9><br><img=5> / <img=7><br><img=15> / <img=17><br><img=14> / <img=16><br><img=8>";
        field_a = new Model[13][2];
        field_h = "Password is valid";
        field_d = "Create unrated game";
    }
}
