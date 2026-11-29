/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class HighscorePlayerNameEntry {
    static String field_b;
    static int field_f;
    String field_c;
    String field_d;
    static String field_a;
    boolean field_e;

    final static void updateLevelHoverState(int param0, int param1) {
        int stackIn_175_0 = 0;
        int var2;
        int var3;
        int var2Lifetime1;
        int var2Lifetime2;
        var3 = Torquing.field_u;
        IntrusiveNode.field_d = IntrusiveNode.field_d + 1;
        if (param1 != AccountNameAvailabilityValidator.field_l) {
          if (OutgoingPacketState.field_f) {
            var2 = 0;
            if (param1 != -1) {
              if (OutgoingPacketState.field_f) {
                IntrusiveNode.field_d = TranslucentSpriteLayer.field_h;
                RandomAccessCacheFile.field_h = QuickChatParameterKind.field_e;
                SpriteSampleTextureOperation.field_w = NoisePermutationEntry.field_t;
                if (-1 == param1) {
                  if (var2 != 0) {
                    OutgoingPacketState.field_f = true;
                  }
                } else {
                  OutgoingPacketState.field_f = false;
                }
                AccountNameAvailabilityValidator.field_l = param1;
                if (param0 != -1) {
                  return;
                }
                if (!OutgoingPacketState.field_f &&
                  IntrusiveNode.field_d < TranslucentSpriteLayer.field_h &&
                  LoginMethod.field_a) {
                  SpriteSampleTextureOperation.field_w = NoisePermutationEntry.field_t;
                  RandomAccessCacheFile.field_h = QuickChatParameterKind.field_e;
                  IntrusiveNode.field_d = 0;
                }
                if (OutgoingPacketState.field_f &&
                  IntrusiveNode.field_d == QuickChatPhrase.field_u) {
                  OutgoingPacketState.field_f = false;
                  IntrusiveNode.field_d = 0;
                }
                return;
              }
              if (var2 != 0) {
                IntrusiveNode.field_d = TranslucentSpriteLayer.field_h;
                RandomAccessCacheFile.field_h = QuickChatParameterKind.field_e;
                SpriteSampleTextureOperation.field_w = NoisePermutationEntry.field_t;
                if (-1 == param1) {
                  OutgoingPacketState.field_f = true;
                } else {
                  OutgoingPacketState.field_f = false;
                }
                AccountNameAvailabilityValidator.field_l = param1;
                if (param0 != -1) {
                  return;
                }
                if (!OutgoingPacketState.field_f &&
                  IntrusiveNode.field_d < TranslucentSpriteLayer.field_h &&
                  LoginMethod.field_a) {
                  SpriteSampleTextureOperation.field_w = NoisePermutationEntry.field_t;
                  RandomAccessCacheFile.field_h = QuickChatParameterKind.field_e;
                  IntrusiveNode.field_d = 0;
                }
                if (OutgoingPacketState.field_f &&
                  IntrusiveNode.field_d == QuickChatPhrase.field_u) {
                  OutgoingPacketState.field_f = false;
                  IntrusiveNode.field_d = 0;
                }
                return;
              }
            }
            IntrusiveNode.field_d = 0;
            RandomAccessCacheFile.field_h = QuickChatParameterKind.field_e;
            SpriteSampleTextureOperation.field_w = NoisePermutationEntry.field_t;
            if (-1 != param1) {
              OutgoingPacketState.field_f = false;
              AccountNameAvailabilityValidator.field_l = param1;
              if (param0 != -1) {
                return;
              }
              if (!OutgoingPacketState.field_f &&
                IntrusiveNode.field_d < TranslucentSpriteLayer.field_h &&
                LoginMethod.field_a) {
                SpriteSampleTextureOperation.field_w = NoisePermutationEntry.field_t;
                RandomAccessCacheFile.field_h = QuickChatParameterKind.field_e;
                IntrusiveNode.field_d = 0;
              }
              if (OutgoingPacketState.field_f &&
                IntrusiveNode.field_d == QuickChatPhrase.field_u) {
                OutgoingPacketState.field_f = false;
                IntrusiveNode.field_d = 0;
              }
              return;
            }
            if (var2 == 0) {
              AccountNameAvailabilityValidator.field_l = param1;
              if (param0 != -1) {
                return;
              }
              if (!OutgoingPacketState.field_f &&
                IntrusiveNode.field_d < TranslucentSpriteLayer.field_h &&
                LoginMethod.field_a) {
                SpriteSampleTextureOperation.field_w = NoisePermutationEntry.field_t;
                RandomAccessCacheFile.field_h = QuickChatParameterKind.field_e;
                IntrusiveNode.field_d = 0;
              }
              if (OutgoingPacketState.field_f &&
                IntrusiveNode.field_d == QuickChatPhrase.field_u) {
                OutgoingPacketState.field_f = false;
                IntrusiveNode.field_d = 0;
              }
              return;
            }
            OutgoingPacketState.field_f = true;
            AccountNameAvailabilityValidator.field_l = param1;
            if (param0 != -1) {
              return;
            }
            if (!OutgoingPacketState.field_f &&
              IntrusiveNode.field_d < TranslucentSpriteLayer.field_h &&
              LoginMethod.field_a) {
              SpriteSampleTextureOperation.field_w = NoisePermutationEntry.field_t;
              RandomAccessCacheFile.field_h = QuickChatParameterKind.field_e;
              IntrusiveNode.field_d = 0;
              if (OutgoingPacketState.field_f &&
                IntrusiveNode.field_d == QuickChatPhrase.field_u) {
                OutgoingPacketState.field_f = false;
                IntrusiveNode.field_d = 0;
              }
              return;
            }
            if (!OutgoingPacketState.field_f) {
              return;
            }
            if (IntrusiveNode.field_d != QuickChatPhrase.field_u) {
              return;
            }
            OutgoingPacketState.field_f = false;
            IntrusiveNode.field_d = 0;
            return;
          }
          if (IntrusiveNode.field_d < TranslucentSpriteLayer.field_h) {
            var2Lifetime1 = 0;
            if (param1 != -1) {
              if (OutgoingPacketState.field_f) {
                IntrusiveNode.field_d = TranslucentSpriteLayer.field_h;
                RandomAccessCacheFile.field_h = QuickChatParameterKind.field_e;
                SpriteSampleTextureOperation.field_w = NoisePermutationEntry.field_t;
                if (-1 == param1) {
                  if (var2Lifetime1 != 0) {
                    OutgoingPacketState.field_f = true;
                  }
                } else {
                  OutgoingPacketState.field_f = false;
                }
                AccountNameAvailabilityValidator.field_l = param1;
                if (param0 != -1) {
                  return;
                }
                if (!OutgoingPacketState.field_f &&
                  IntrusiveNode.field_d < TranslucentSpriteLayer.field_h &&
                  LoginMethod.field_a) {
                  SpriteSampleTextureOperation.field_w = NoisePermutationEntry.field_t;
                  RandomAccessCacheFile.field_h = QuickChatParameterKind.field_e;
                  IntrusiveNode.field_d = 0;
                }
                if (OutgoingPacketState.field_f &&
                  IntrusiveNode.field_d == QuickChatPhrase.field_u) {
                  OutgoingPacketState.field_f = false;
                  IntrusiveNode.field_d = 0;
                }
                return;
              }
              if (var2Lifetime1 != 0) {
                IntrusiveNode.field_d = TranslucentSpriteLayer.field_h;
                RandomAccessCacheFile.field_h = QuickChatParameterKind.field_e;
                SpriteSampleTextureOperation.field_w = NoisePermutationEntry.field_t;
                if (-1 == param1) {
                  OutgoingPacketState.field_f = true;
                } else {
                  OutgoingPacketState.field_f = false;
                }
                AccountNameAvailabilityValidator.field_l = param1;
                if (param0 != -1) {
                  return;
                }
                if (!OutgoingPacketState.field_f &&
                  IntrusiveNode.field_d < TranslucentSpriteLayer.field_h &&
                  LoginMethod.field_a) {
                  SpriteSampleTextureOperation.field_w = NoisePermutationEntry.field_t;
                  RandomAccessCacheFile.field_h = QuickChatParameterKind.field_e;
                  IntrusiveNode.field_d = 0;
                }
                if (OutgoingPacketState.field_f &&
                  IntrusiveNode.field_d == QuickChatPhrase.field_u) {
                  OutgoingPacketState.field_f = false;
                  IntrusiveNode.field_d = 0;
                }
                return;
              }
            }
            IntrusiveNode.field_d = 0;
            RandomAccessCacheFile.field_h = QuickChatParameterKind.field_e;
            SpriteSampleTextureOperation.field_w = NoisePermutationEntry.field_t;
            if (-1 != param1) {
              OutgoingPacketState.field_f = false;
              AccountNameAvailabilityValidator.field_l = param1;
              if (param0 != -1) {
                return;
              }
              if (!OutgoingPacketState.field_f &&
                IntrusiveNode.field_d < TranslucentSpriteLayer.field_h &&
                LoginMethod.field_a) {
                SpriteSampleTextureOperation.field_w = NoisePermutationEntry.field_t;
                RandomAccessCacheFile.field_h = QuickChatParameterKind.field_e;
                IntrusiveNode.field_d = 0;
              }
              if (OutgoingPacketState.field_f &&
                IntrusiveNode.field_d == QuickChatPhrase.field_u) {
                OutgoingPacketState.field_f = false;
                IntrusiveNode.field_d = 0;
              }
              return;
            }
            if (var2Lifetime1 == 0) {
              AccountNameAvailabilityValidator.field_l = param1;
              if (param0 != -1) {
                return;
              }
              if (!OutgoingPacketState.field_f &&
                IntrusiveNode.field_d < TranslucentSpriteLayer.field_h &&
                LoginMethod.field_a) {
                SpriteSampleTextureOperation.field_w = NoisePermutationEntry.field_t;
                RandomAccessCacheFile.field_h = QuickChatParameterKind.field_e;
                IntrusiveNode.field_d = 0;
              }
              if (OutgoingPacketState.field_f &&
                IntrusiveNode.field_d == QuickChatPhrase.field_u) {
                OutgoingPacketState.field_f = false;
                IntrusiveNode.field_d = 0;
              }
              return;
            }
            OutgoingPacketState.field_f = true;
            AccountNameAvailabilityValidator.field_l = param1;
            if (param0 != -1) {
              return;
            }
            if (!OutgoingPacketState.field_f &&
              IntrusiveNode.field_d < TranslucentSpriteLayer.field_h &&
              LoginMethod.field_a) {
              SpriteSampleTextureOperation.field_w = NoisePermutationEntry.field_t;
              RandomAccessCacheFile.field_h = QuickChatParameterKind.field_e;
              IntrusiveNode.field_d = 0;
              if (OutgoingPacketState.field_f &&
                IntrusiveNode.field_d == QuickChatPhrase.field_u) {
                OutgoingPacketState.field_f = false;
                IntrusiveNode.field_d = 0;
              }
              return;
            }
            if (OutgoingPacketState.field_f &&
              IntrusiveNode.field_d == QuickChatPhrase.field_u) {
              OutgoingPacketState.field_f = false;
              IntrusiveNode.field_d = 0;
              return;
            }
            return;
          }
          stackIn_175_0 = (LruNodeCache.field_e + TranslucentSpriteLayer.field_h <= IntrusiveNode.field_d) ? 0 : 1;
          var2Lifetime2 = stackIn_175_0;
          if (param1 != -1) {
            if (OutgoingPacketState.field_f) {
              IntrusiveNode.field_d = TranslucentSpriteLayer.field_h;
              RandomAccessCacheFile.field_h = QuickChatParameterKind.field_e;
              SpriteSampleTextureOperation.field_w = NoisePermutationEntry.field_t;
              if (-1 == param1) {
                if (var2Lifetime2 != 0) {
                  OutgoingPacketState.field_f = true;
                }
              } else {
                OutgoingPacketState.field_f = false;
              }
              AccountNameAvailabilityValidator.field_l = param1;
              if (param0 != -1) {
                return;
              }
              if (!OutgoingPacketState.field_f &&
                IntrusiveNode.field_d < TranslucentSpriteLayer.field_h &&
                LoginMethod.field_a) {
                SpriteSampleTextureOperation.field_w = NoisePermutationEntry.field_t;
                RandomAccessCacheFile.field_h = QuickChatParameterKind.field_e;
                IntrusiveNode.field_d = 0;
              }
              if (OutgoingPacketState.field_f &&
                IntrusiveNode.field_d == QuickChatPhrase.field_u) {
                OutgoingPacketState.field_f = false;
                IntrusiveNode.field_d = 0;
              }
              return;
            }
            if (var2Lifetime2 != 0) {
              IntrusiveNode.field_d = TranslucentSpriteLayer.field_h;
              RandomAccessCacheFile.field_h = QuickChatParameterKind.field_e;
              SpriteSampleTextureOperation.field_w = NoisePermutationEntry.field_t;
              if (-1 == param1) {
                OutgoingPacketState.field_f = true;
              } else {
                OutgoingPacketState.field_f = false;
              }
              AccountNameAvailabilityValidator.field_l = param1;
              if (param0 != -1) {
                return;
              }
              if (!OutgoingPacketState.field_f &&
                IntrusiveNode.field_d < TranslucentSpriteLayer.field_h &&
                LoginMethod.field_a) {
                SpriteSampleTextureOperation.field_w = NoisePermutationEntry.field_t;
                RandomAccessCacheFile.field_h = QuickChatParameterKind.field_e;
                IntrusiveNode.field_d = 0;
              }
              if (!OutgoingPacketState.field_f) {
                return;
              }
              if (IntrusiveNode.field_d != QuickChatPhrase.field_u) {
                return;
              }
              OutgoingPacketState.field_f = false;
              IntrusiveNode.field_d = 0;
              return;
            }
          }
          IntrusiveNode.field_d = 0;
          RandomAccessCacheFile.field_h = QuickChatParameterKind.field_e;
          SpriteSampleTextureOperation.field_w = NoisePermutationEntry.field_t;
          if (-1 != param1) {
            OutgoingPacketState.field_f = false;
            AccountNameAvailabilityValidator.field_l = param1;
            if (param0 != -1) {
              return;
            }
            if (!OutgoingPacketState.field_f &&
              IntrusiveNode.field_d < TranslucentSpriteLayer.field_h &&
              LoginMethod.field_a) {
              SpriteSampleTextureOperation.field_w = NoisePermutationEntry.field_t;
              RandomAccessCacheFile.field_h = QuickChatParameterKind.field_e;
              IntrusiveNode.field_d = 0;
              if (OutgoingPacketState.field_f &&
                IntrusiveNode.field_d == QuickChatPhrase.field_u) {
                OutgoingPacketState.field_f = false;
                IntrusiveNode.field_d = 0;
              }
              return;
            }
            if (OutgoingPacketState.field_f &&
              IntrusiveNode.field_d == QuickChatPhrase.field_u) {
              OutgoingPacketState.field_f = false;
              IntrusiveNode.field_d = 0;
              return;
            }
            return;
          }
          if (var2Lifetime2 == 0) {
            AccountNameAvailabilityValidator.field_l = param1;
            if (param0 != -1) {
              return;
            }
            if (!OutgoingPacketState.field_f &&
              IntrusiveNode.field_d < TranslucentSpriteLayer.field_h &&
              LoginMethod.field_a) {
              SpriteSampleTextureOperation.field_w = NoisePermutationEntry.field_t;
              RandomAccessCacheFile.field_h = QuickChatParameterKind.field_e;
              IntrusiveNode.field_d = 0;
            }
            if (OutgoingPacketState.field_f &&
              IntrusiveNode.field_d == QuickChatPhrase.field_u) {
              OutgoingPacketState.field_f = false;
              IntrusiveNode.field_d = 0;
              return;
            }
            return;
          }
          OutgoingPacketState.field_f = true;
        }
        AccountNameAvailabilityValidator.field_l = param1;
        if (param0 != -1) {
          return;
        }
        if (!OutgoingPacketState.field_f &&
          IntrusiveNode.field_d < TranslucentSpriteLayer.field_h &&
          LoginMethod.field_a) {
          SpriteSampleTextureOperation.field_w = NoisePermutationEntry.field_t;
          RandomAccessCacheFile.field_h = QuickChatParameterKind.field_e;
          IntrusiveNode.field_d = 0;
        }
        if (OutgoingPacketState.field_f &&
          IntrusiveNode.field_d == QuickChatPhrase.field_u) {
          OutgoingPacketState.field_f = false;
          IntrusiveNode.field_d = 0;
          return;
        }
    }

    final static void playDelayedGameSound(int param0, int param1, int param2, PcmSample param3) {
        try {
          TextHotspotBounds.field_l.playSampleWithDelay(param3, 100, MenuBackdropState.field_c * param2 / 160, param0);
          if (param1 != -5205) {
            field_b = (String) null;
          }
        } catch (RuntimeException runtimeException) {
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) runtimeException), "qj.B(" + param0 + ',' + param1 + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ')');
        }
    }

    public static void clearStaticReferences(boolean param0) {
        field_b = null;
        if (param0) {
          HighscorePlayerNameEntry.clearStaticReferences(false);
          field_a = null;
          return;
        }
        field_a = null;
    }

    static {
        field_f = 640;
        field_b = "World <%0> Level <%1>";
        field_a = "No adverts";
    }
}
