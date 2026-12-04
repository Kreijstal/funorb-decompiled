/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LobbyEntryStyleAndIconState {
    static UiComponent field_a;
    static IndexedSprite[] field_b;

    final static void configureTooltipFontsAndLayout(int param0, boolean param1, BitmapFont param2, BitmapFont param3) {
        FullHealEvent.field_s = param0;
        CachedArchiveSource.field_f = param2;
        CreaturePoseAnimation.field_o = param3;
        if (param1) {
          return;
        }
        try {
          FoodBasketItemList.setTooltipAnchor(SoftwareRasterizer.field_c / 2, SoftwareRasterizer.field_i / 2, (byte) -98);
          StampedeSpecial.configureOverlayTextColors(param3.field_v, param2.field_v, 3, param3.field_B + param3.field_v, param2.field_v + param2.field_B);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "iw.D(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ',' + (param3 != null ? "{...}" : "null") + ')');
        }
    }

    final static void ensureParallelLayoutArrays(int param0, int param1, int param2) {
        if (param1 != -10410) {
          return;
        }
        if (MusicPatchEnvelope.field_a == null ||
          !(param2 <= MusicPatchEnvelope.field_a.length)) {
          MusicPatchEnvelope.field_a = new int[2 * param2];
        }
        if (ChatComposerState.field_a == null) {
          ChatComposerState.field_a = new int[2 * param2];
          if (CartoonExplosionSprites.field_a == null ||
            !(param2 <= CartoonExplosionSprites.field_a.length)) {
            CartoonExplosionSprites.field_a = new int[param2 * 2];
          }
          if (null == BattleResultsTutorialLesson.field_o ||
            !(BattleResultsTutorialLesson.field_o.length >= param2)) {
            BattleResultsTutorialLesson.field_o = new int[2 * param2];
          }
          if (ContentTransitionDialog.field_X == null) {
            ContentTransitionDialog.field_X = new int[2 * param2];
            if (BacteriumTimedPoseAnimation.field_k == null ||
              !(BacteriumTimedPoseAnimation.field_k.length >= param2)) {
              BacteriumTimedPoseAnimation.field_k = new int[param2 * 2];
            }
            if (EmbossOperator.field_k == null ||
              !(param0 + param2 <= EmbossOperator.field_k.length)) {
              EmbossOperator.field_k = new int[(param0 + param2) * 2];
            }
            if (null == MusicVolumeAndLocalizedStartupState.field_c ||
              !(MusicVolumeAndLocalizedStartupState.field_c.length >= param2)) {
              MusicVolumeAndLocalizedStartupState.field_c = new boolean[param2 * 2];
            }
          } else {
            if (param2 > ContentTransitionDialog.field_X.length) {
              ContentTransitionDialog.field_X = new int[2 * param2];
              if (BacteriumTimedPoseAnimation.field_k == null ||
                !(BacteriumTimedPoseAnimation.field_k.length >= param2)) {
                BacteriumTimedPoseAnimation.field_k = new int[param2 * 2];
              }
              if (EmbossOperator.field_k == null ||
                !(param0 + param2 <= EmbossOperator.field_k.length)) {
                EmbossOperator.field_k = new int[(param0 + param2) * 2];
              }
              if (null == MusicVolumeAndLocalizedStartupState.field_c ||
                !(MusicVolumeAndLocalizedStartupState.field_c.length >= param2)) {
                MusicVolumeAndLocalizedStartupState.field_c = new boolean[param2 * 2];
              }
            } else {
              if (BacteriumTimedPoseAnimation.field_k == null) {
                BacteriumTimedPoseAnimation.field_k = new int[param2 * 2];
                if (EmbossOperator.field_k == null ||
                  !(param0 + param2 <= EmbossOperator.field_k.length)) {
                  EmbossOperator.field_k = new int[(param0 + param2) * 2];
                }
                if (null == MusicVolumeAndLocalizedStartupState.field_c ||
                  !(MusicVolumeAndLocalizedStartupState.field_c.length >= param2)) {
                  MusicVolumeAndLocalizedStartupState.field_c = new boolean[param2 * 2];
                }
              } else {
                if (BacteriumTimedPoseAnimation.field_k.length < param2) {
                  BacteriumTimedPoseAnimation.field_k = new int[param2 * 2];
                  if (EmbossOperator.field_k == null ||
                    !(param0 + param2 <= EmbossOperator.field_k.length)) {
                    EmbossOperator.field_k = new int[(param0 + param2) * 2];
                  }
                  if (null == MusicVolumeAndLocalizedStartupState.field_c ||
                    !(MusicVolumeAndLocalizedStartupState.field_c.length >= param2)) {
                    MusicVolumeAndLocalizedStartupState.field_c = new boolean[param2 * 2];
                  }
                } else {
                  if (EmbossOperator.field_k == null) {
                    EmbossOperator.field_k = new int[(param0 + param2) * 2];
                    if (null == MusicVolumeAndLocalizedStartupState.field_c ||
                      !(MusicVolumeAndLocalizedStartupState.field_c.length >= param2)) {
                      MusicVolumeAndLocalizedStartupState.field_c = new boolean[param2 * 2];
                    }
                  } else {
                    if (param0 + param2 <= EmbossOperator.field_k.length) {
                      if (null == MusicVolumeAndLocalizedStartupState.field_c ||
                        !(MusicVolumeAndLocalizedStartupState.field_c.length >= param2)) {
                        MusicVolumeAndLocalizedStartupState.field_c = new boolean[param2 * 2];
                      }
                    } else {
                      EmbossOperator.field_k = new int[(param0 + param2) * 2];
                      if (null == MusicVolumeAndLocalizedStartupState.field_c ||
                        !(MusicVolumeAndLocalizedStartupState.field_c.length >= param2)) {
                        MusicVolumeAndLocalizedStartupState.field_c = new boolean[param2 * 2];
                      }
                    }
                  }
                }
              }
            }
          }
        } else {
          if (ChatComposerState.field_a.length >= param2) {
            if (CartoonExplosionSprites.field_a == null ||
              !(param2 <= CartoonExplosionSprites.field_a.length)) {
              CartoonExplosionSprites.field_a = new int[param2 * 2];
            }
            if (null == BattleResultsTutorialLesson.field_o ||
              !(BattleResultsTutorialLesson.field_o.length >= param2)) {
              BattleResultsTutorialLesson.field_o = new int[2 * param2];
            }
            if (ContentTransitionDialog.field_X == null) {
              ContentTransitionDialog.field_X = new int[2 * param2];
              if (BacteriumTimedPoseAnimation.field_k == null ||
                !(BacteriumTimedPoseAnimation.field_k.length >= param2)) {
                BacteriumTimedPoseAnimation.field_k = new int[param2 * 2];
              }
              if (EmbossOperator.field_k == null ||
                !(param0 + param2 <= EmbossOperator.field_k.length)) {
                EmbossOperator.field_k = new int[(param0 + param2) * 2];
              }
              if (null == MusicVolumeAndLocalizedStartupState.field_c ||
                !(MusicVolumeAndLocalizedStartupState.field_c.length >= param2)) {
                MusicVolumeAndLocalizedStartupState.field_c = new boolean[param2 * 2];
              }
            } else {
              if (param2 > ContentTransitionDialog.field_X.length) {
                ContentTransitionDialog.field_X = new int[2 * param2];
                if (BacteriumTimedPoseAnimation.field_k == null ||
                  !(BacteriumTimedPoseAnimation.field_k.length >= param2)) {
                  BacteriumTimedPoseAnimation.field_k = new int[param2 * 2];
                }
                if (EmbossOperator.field_k == null ||
                  !(param0 + param2 <= EmbossOperator.field_k.length)) {
                  EmbossOperator.field_k = new int[(param0 + param2) * 2];
                }
                if (null == MusicVolumeAndLocalizedStartupState.field_c ||
                  !(MusicVolumeAndLocalizedStartupState.field_c.length >= param2)) {
                  MusicVolumeAndLocalizedStartupState.field_c = new boolean[param2 * 2];
                }
              } else {
                if (BacteriumTimedPoseAnimation.field_k == null) {
                  BacteriumTimedPoseAnimation.field_k = new int[param2 * 2];
                  if (EmbossOperator.field_k == null ||
                    !(param0 + param2 <= EmbossOperator.field_k.length)) {
                    EmbossOperator.field_k = new int[(param0 + param2) * 2];
                  }
                  if (null == MusicVolumeAndLocalizedStartupState.field_c ||
                    !(MusicVolumeAndLocalizedStartupState.field_c.length >= param2)) {
                    MusicVolumeAndLocalizedStartupState.field_c = new boolean[param2 * 2];
                  }
                } else {
                  if (BacteriumTimedPoseAnimation.field_k.length < param2) {
                    BacteriumTimedPoseAnimation.field_k = new int[param2 * 2];
                    if (EmbossOperator.field_k == null ||
                      !(param0 + param2 <= EmbossOperator.field_k.length)) {
                      EmbossOperator.field_k = new int[(param0 + param2) * 2];
                    }
                    if (null == MusicVolumeAndLocalizedStartupState.field_c ||
                      !(MusicVolumeAndLocalizedStartupState.field_c.length >= param2)) {
                      MusicVolumeAndLocalizedStartupState.field_c = new boolean[param2 * 2];
                    }
                  } else {
                    if (EmbossOperator.field_k == null) {
                      EmbossOperator.field_k = new int[(param0 + param2) * 2];
                      if (null == MusicVolumeAndLocalizedStartupState.field_c ||
                        !(MusicVolumeAndLocalizedStartupState.field_c.length >= param2)) {
                        MusicVolumeAndLocalizedStartupState.field_c = new boolean[param2 * 2];
                      }
                    } else {
                      if (param0 + param2 <= EmbossOperator.field_k.length) {
                        if (null == MusicVolumeAndLocalizedStartupState.field_c ||
                          !(MusicVolumeAndLocalizedStartupState.field_c.length >= param2)) {
                          MusicVolumeAndLocalizedStartupState.field_c = new boolean[param2 * 2];
                        }
                      } else {
                        EmbossOperator.field_k = new int[(param0 + param2) * 2];
                        if (null == MusicVolumeAndLocalizedStartupState.field_c ||
                          !(MusicVolumeAndLocalizedStartupState.field_c.length >= param2)) {
                          MusicVolumeAndLocalizedStartupState.field_c = new boolean[param2 * 2];
                        }
                      }
                    }
                  }
                }
              }
            }
          } else {
            ChatComposerState.field_a = new int[2 * param2];
            if (CartoonExplosionSprites.field_a == null ||
              !(param2 <= CartoonExplosionSprites.field_a.length)) {
              CartoonExplosionSprites.field_a = new int[param2 * 2];
            }
            if (null == BattleResultsTutorialLesson.field_o ||
              !(BattleResultsTutorialLesson.field_o.length >= param2)) {
              BattleResultsTutorialLesson.field_o = new int[2 * param2];
            }
            if (ContentTransitionDialog.field_X == null) {
              ContentTransitionDialog.field_X = new int[2 * param2];
              if (BacteriumTimedPoseAnimation.field_k == null ||
                !(BacteriumTimedPoseAnimation.field_k.length >= param2)) {
                BacteriumTimedPoseAnimation.field_k = new int[param2 * 2];
              }
              if (EmbossOperator.field_k == null) {
                EmbossOperator.field_k = new int[(param0 + param2) * 2];
                if (null == MusicVolumeAndLocalizedStartupState.field_c ||
                  !(MusicVolumeAndLocalizedStartupState.field_c.length >= param2)) {
                  MusicVolumeAndLocalizedStartupState.field_c = new boolean[param2 * 2];
                }
              } else {
                if (param0 + param2 <= EmbossOperator.field_k.length) {
                  if (null == MusicVolumeAndLocalizedStartupState.field_c ||
                    !(MusicVolumeAndLocalizedStartupState.field_c.length >= param2)) {
                    MusicVolumeAndLocalizedStartupState.field_c = new boolean[param2 * 2];
                  }
                } else {
                  EmbossOperator.field_k = new int[(param0 + param2) * 2];
                  if (null == MusicVolumeAndLocalizedStartupState.field_c ||
                    !(MusicVolumeAndLocalizedStartupState.field_c.length >= param2)) {
                    MusicVolumeAndLocalizedStartupState.field_c = new boolean[param2 * 2];
                  }
                }
              }
            } else {
              if (param2 > ContentTransitionDialog.field_X.length) {
                ContentTransitionDialog.field_X = new int[2 * param2];
                if (BacteriumTimedPoseAnimation.field_k == null ||
                  !(BacteriumTimedPoseAnimation.field_k.length >= param2)) {
                  BacteriumTimedPoseAnimation.field_k = new int[param2 * 2];
                }
                if (EmbossOperator.field_k == null ||
                  !(param0 + param2 <= EmbossOperator.field_k.length)) {
                  EmbossOperator.field_k = new int[(param0 + param2) * 2];
                }
                if (null == MusicVolumeAndLocalizedStartupState.field_c ||
                  !(MusicVolumeAndLocalizedStartupState.field_c.length >= param2)) {
                  MusicVolumeAndLocalizedStartupState.field_c = new boolean[param2 * 2];
                }
              } else {
                if (BacteriumTimedPoseAnimation.field_k == null) {
                  BacteriumTimedPoseAnimation.field_k = new int[param2 * 2];
                  if (EmbossOperator.field_k == null) {
                    EmbossOperator.field_k = new int[(param0 + param2) * 2];
                    if (null == MusicVolumeAndLocalizedStartupState.field_c ||
                      !(MusicVolumeAndLocalizedStartupState.field_c.length >= param2)) {
                      MusicVolumeAndLocalizedStartupState.field_c = new boolean[param2 * 2];
                    }
                  } else {
                    if (param0 + param2 <= EmbossOperator.field_k.length) {
                      if (null == MusicVolumeAndLocalizedStartupState.field_c ||
                        !(MusicVolumeAndLocalizedStartupState.field_c.length >= param2)) {
                        MusicVolumeAndLocalizedStartupState.field_c = new boolean[param2 * 2];
                      }
                    } else {
                      EmbossOperator.field_k = new int[(param0 + param2) * 2];
                      if (null == MusicVolumeAndLocalizedStartupState.field_c ||
                        !(MusicVolumeAndLocalizedStartupState.field_c.length >= param2)) {
                        MusicVolumeAndLocalizedStartupState.field_c = new boolean[param2 * 2];
                      }
                    }
                  }
                } else {
                  if (BacteriumTimedPoseAnimation.field_k.length >= param2) {
                    if (EmbossOperator.field_k == null) {
                      EmbossOperator.field_k = new int[(param0 + param2) * 2];
                      if (null == MusicVolumeAndLocalizedStartupState.field_c ||
                        !(MusicVolumeAndLocalizedStartupState.field_c.length >= param2)) {
                        MusicVolumeAndLocalizedStartupState.field_c = new boolean[param2 * 2];
                      }
                    } else {
                      if (param0 + param2 <= EmbossOperator.field_k.length) {
                        if (null == MusicVolumeAndLocalizedStartupState.field_c ||
                          !(MusicVolumeAndLocalizedStartupState.field_c.length >= param2)) {
                          MusicVolumeAndLocalizedStartupState.field_c = new boolean[param2 * 2];
                        }
                      } else {
                        EmbossOperator.field_k = new int[(param0 + param2) * 2];
                        if (null == MusicVolumeAndLocalizedStartupState.field_c ||
                          !(MusicVolumeAndLocalizedStartupState.field_c.length >= param2)) {
                          MusicVolumeAndLocalizedStartupState.field_c = new boolean[param2 * 2];
                        }
                      }
                    }
                  } else {
                    BacteriumTimedPoseAnimation.field_k = new int[param2 * 2];
                    if (EmbossOperator.field_k == null) {
                      EmbossOperator.field_k = new int[(param0 + param2) * 2];
                      if (null == MusicVolumeAndLocalizedStartupState.field_c ||
                        !(MusicVolumeAndLocalizedStartupState.field_c.length >= param2)) {
                        MusicVolumeAndLocalizedStartupState.field_c = new boolean[param2 * 2];
                      }
                    } else {
                      if (param0 + param2 <= EmbossOperator.field_k.length) {
                        if (null == MusicVolumeAndLocalizedStartupState.field_c ||
                          !(MusicVolumeAndLocalizedStartupState.field_c.length >= param2)) {
                          MusicVolumeAndLocalizedStartupState.field_c = new boolean[param2 * 2];
                        }
                      } else {
                        EmbossOperator.field_k = new int[(param0 + param2) * 2];
                        if (null == MusicVolumeAndLocalizedStartupState.field_c ||
                          !(MusicVolumeAndLocalizedStartupState.field_c.length >= param2)) {
                          MusicVolumeAndLocalizedStartupState.field_c = new boolean[param2 * 2];
                        }
                      }
                    }
                  }
                }
              }
            }
          }
        }
        DirectionalCreatureParticleSweep.field_l = 0;
        HslAdjustOperator.field_u = -2147483648;
        AccountRequestState.field_c = -2147483648;
        StatisticsBoundsAndArchiveErrors.field_a = 2147483647;
        ScavengerSpecial.field_r = 2147483647;
    }

    final static void initializeLobbyChatHistory(int param0, byte param1) {
        if (param1 < -8) {
          ProceduralTextureGraph.field_t = param0;
          LobbyChatHistoryState.field_k = new LobbyChatEntry[15 * param0];
          ChatDisplayGroupCounts.field_a = new int[3];
          CreatureArtworkAndCatalogState.field_n = 0;
          return;
        }
        field_a = (UiComponent) null;
        ProceduralTextureGraph.field_t = param0;
        LobbyChatHistoryState.field_k = new LobbyChatEntry[15 * param0];
        ChatDisplayGroupCounts.field_a = new int[3];
        CreatureArtworkAndCatalogState.field_n = 0;
    }

    public static void releaseStatics(int param0) {
        field_a = null;
        if (param0 >= -101) {
          return;
        }
        field_b = null;
    }

    final static int lookupWrappedSine(int param0, int param1) {
        if (param1 != 2047) {
          field_b = (IndexedSprite[]) null;
          return TriangleRasterizer.field_p[2047 & param0];
        }
        return TriangleRasterizer.field_p[2047 & param0];
    }

    static {
    }
}
