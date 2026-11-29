/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class PendingServiceAcknowledgement extends IntrusiveNode {
    static String endGameLabel;
    static String skipRoundPrompt;

    public static void clearStaticReferences(byte param0) {
        if (param0 < 12) {
          PendingServiceAcknowledgement.resetAccountDialogState((byte) 57);
          skipRoundPrompt = null;
          endGameLabel = null;
          return;
        }
        skipRoundPrompt = null;
        endGameLabel = null;
    }

    final static void handleAccountCreationResult(String[] args, byte param1, String param2, int param3) {
        String[] var4 = null;
        int var5 = 0;
        boolean stackIn_12_0 = false;
        RuntimeException stackIn_16_0 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        StringBuilder stackIn_19_1 = null;
        String stackIn_20_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var4_ref = null;
        String[] var6 = null;
        var5 = Transmogrify.field_A ? 1 : 0;
        try {
          if (param1 <= 75) {
            return;
          }
          IntHashTable.field_a = AchievementNotice.field_l;
          if (255 == param3) {
            stackIn_12_0 = !(WidgetStateStyle.field_j >= 13);
            SharedTextAndAccountResults.field_a = SharedTextAndAccountResults.createAccountSuccessResult(stackIn_12_0, (byte) -116);
            var6 = (String[]) null;
            ByteStorage.updateNameSuggestions(false, (String[]) null);
          } else {
            if (param3 < 100) {
              SharedTextAndAccountResults.field_a = ModalDialog.createAccountErrorResult(242763393, param2, param3);
            } else {
              if (param3 > 105) {
                SharedTextAndAccountResults.field_a = ModalDialog.createAccountErrorResult(242763393, param2, param3);
              } else {
                var4 = args;
                ByteStorage.updateNameSuggestions(false, var4);
                SharedTextAndAccountResults.field_a = ValidationStatusIcon.createAccountSuggestionsResult(args, (byte) -128);
              }
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4_ref = decompiledCaughtException;
          stackIn_16_0 = var4_ref;
          stackIn_16_1 = new StringBuilder().append("he.C(");
          if (args == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          stackIn_19_1 = ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_20_2 = "null";
          } else {
            stackIn_20_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_16_0), ((StringBuilder) (Object) stackIn_19_1).append(stackIn_20_2).append(',').append(param3).append(')').toString());
        }
    }

    final static void prepareLeaderboardWorkingArrays(int param0, int param1, int param2) {
        if (ReflectionCheckRequest.field_q == null ||
          !(ReflectionCheckRequest.field_q.length >= param1)) {
          ReflectionCheckRequest.field_q = new int[2 * param1];
        }
        if (null == ArchiveSourceManager.field_k) {
          ArchiveSourceManager.field_k = new int[param1 * 2];
          if (null == WeekdayNamesAndMenuAssets.field_a ||
            !(param1 <= WeekdayNamesAndMenuAssets.field_a.length)) {
            WeekdayNamesAndMenuAssets.field_a = new int[param1 * 2];
          }
          if (null == AccountRequestState.field_a ||
            !(AccountRequestState.field_a.length >= param1)) {
            AccountRequestState.field_a = new int[2 * param1];
          }
          if (null != PasswordValidator.field_j &&
            PasswordValidator.field_j.length >= param1) {
            if (param2 != 24070) {
              PendingServiceAcknowledgement.resetAccountDialogState((byte) -97);
              if (LoginPacketAndOverlayResources.field_d == null ||
                !(LoginPacketAndOverlayResources.field_d.length >= param1)) {
                LoginPacketAndOverlayResources.field_d = new int[param1 * 2];
              }
              if (ClientClockAndArchiveSupport.field_d == null ||
                !(ClientClockAndArchiveSupport.field_d.length >= param1 + param0)) {
                ClientClockAndArchiveSupport.field_d = new int[(param1 + param0) * 2];
              }
              if (DialRenderer.field_h == null ||
                !(DialRenderer.field_h.length >= param1)) {
                DialRenderer.field_h = new boolean[2 * param1];
              }
            } else {
              if (LoginPacketAndOverlayResources.field_d == null) {
                LoginPacketAndOverlayResources.field_d = new int[param1 * 2];
                if (ClientClockAndArchiveSupport.field_d == null ||
                  !(ClientClockAndArchiveSupport.field_d.length >= param1 + param0)) {
                  ClientClockAndArchiveSupport.field_d = new int[(param1 + param0) * 2];
                }
                if (DialRenderer.field_h == null ||
                  !(DialRenderer.field_h.length >= param1)) {
                  DialRenderer.field_h = new boolean[2 * param1];
                }
              } else {
                if (LoginPacketAndOverlayResources.field_d.length < param1) {
                  LoginPacketAndOverlayResources.field_d = new int[param1 * 2];
                  if (ClientClockAndArchiveSupport.field_d == null ||
                    !(ClientClockAndArchiveSupport.field_d.length >= param1 + param0)) {
                    ClientClockAndArchiveSupport.field_d = new int[(param1 + param0) * 2];
                  }
                  if (DialRenderer.field_h == null ||
                    !(DialRenderer.field_h.length >= param1)) {
                    DialRenderer.field_h = new boolean[2 * param1];
                  }
                } else {
                  if (ClientClockAndArchiveSupport.field_d == null) {
                    ClientClockAndArchiveSupport.field_d = new int[(param1 + param0) * 2];
                    if (DialRenderer.field_h == null ||
                      !(DialRenderer.field_h.length >= param1)) {
                      DialRenderer.field_h = new boolean[2 * param1];
                    }
                  } else {
                    if (ClientClockAndArchiveSupport.field_d.length >= param1 + param0) {
                      if (DialRenderer.field_h == null ||
                        !(DialRenderer.field_h.length >= param1)) {
                        DialRenderer.field_h = new boolean[2 * param1];
                      }
                    } else {
                      ClientClockAndArchiveSupport.field_d = new int[(param1 + param0) * 2];
                      if (DialRenderer.field_h == null ||
                        !(DialRenderer.field_h.length >= param1)) {
                        DialRenderer.field_h = new boolean[2 * param1];
                      }
                    }
                  }
                }
              }
            }
            InputValidationIssue.field_c = -2147483648;
            TextLayout.field_a = 2147483647;
            TileLayoutAndRequestSupport.field_d = 2147483647;
            MatchingFieldValidator.field_l = 0;
            MenuPageTransitions.field_a = -2147483648;
            return;
          }
          PasswordValidator.field_j = new int[param1 * 2];
          if (param2 != 24070) {
            PendingServiceAcknowledgement.resetAccountDialogState((byte) -97);
          }
          if (LoginPacketAndOverlayResources.field_d == null ||
            !(LoginPacketAndOverlayResources.field_d.length >= param1)) {
            LoginPacketAndOverlayResources.field_d = new int[param1 * 2];
          }
          if (ClientClockAndArchiveSupport.field_d == null ||
            !(ClientClockAndArchiveSupport.field_d.length >= param1 + param0)) {
            ClientClockAndArchiveSupport.field_d = new int[(param1 + param0) * 2];
          }
          if (DialRenderer.field_h == null ||
            !(DialRenderer.field_h.length >= param1)) {
            DialRenderer.field_h = new boolean[2 * param1];
          }
        } else {
          if (ArchiveSourceManager.field_k.length < param1) {
            ArchiveSourceManager.field_k = new int[param1 * 2];
            if (null == WeekdayNamesAndMenuAssets.field_a ||
              !(param1 <= WeekdayNamesAndMenuAssets.field_a.length)) {
              WeekdayNamesAndMenuAssets.field_a = new int[param1 * 2];
            }
            if (null == AccountRequestState.field_a ||
              !(AccountRequestState.field_a.length >= param1)) {
              AccountRequestState.field_a = new int[2 * param1];
            }
            if (null != PasswordValidator.field_j &&
              PasswordValidator.field_j.length >= param1) {
              if (param2 != 24070) {
                PendingServiceAcknowledgement.resetAccountDialogState((byte) -97);
                if (LoginPacketAndOverlayResources.field_d == null ||
                  !(LoginPacketAndOverlayResources.field_d.length >= param1)) {
                  LoginPacketAndOverlayResources.field_d = new int[param1 * 2];
                }
                if (ClientClockAndArchiveSupport.field_d == null ||
                  !(ClientClockAndArchiveSupport.field_d.length >= param1 + param0)) {
                  ClientClockAndArchiveSupport.field_d = new int[(param1 + param0) * 2];
                }
                if (DialRenderer.field_h == null ||
                  !(DialRenderer.field_h.length >= param1)) {
                  DialRenderer.field_h = new boolean[2 * param1];
                }
              } else {
                if (LoginPacketAndOverlayResources.field_d == null) {
                  LoginPacketAndOverlayResources.field_d = new int[param1 * 2];
                  if (ClientClockAndArchiveSupport.field_d == null ||
                    !(ClientClockAndArchiveSupport.field_d.length >= param1 + param0)) {
                    ClientClockAndArchiveSupport.field_d = new int[(param1 + param0) * 2];
                  }
                  if (DialRenderer.field_h == null ||
                    !(DialRenderer.field_h.length >= param1)) {
                    DialRenderer.field_h = new boolean[2 * param1];
                  }
                } else {
                  if (LoginPacketAndOverlayResources.field_d.length < param1) {
                    LoginPacketAndOverlayResources.field_d = new int[param1 * 2];
                    if (ClientClockAndArchiveSupport.field_d == null ||
                      !(ClientClockAndArchiveSupport.field_d.length >= param1 + param0)) {
                      ClientClockAndArchiveSupport.field_d = new int[(param1 + param0) * 2];
                    }
                    if (DialRenderer.field_h == null ||
                      !(DialRenderer.field_h.length >= param1)) {
                      DialRenderer.field_h = new boolean[2 * param1];
                    }
                  } else {
                    if (ClientClockAndArchiveSupport.field_d == null) {
                      ClientClockAndArchiveSupport.field_d = new int[(param1 + param0) * 2];
                      if (DialRenderer.field_h == null ||
                        !(DialRenderer.field_h.length >= param1)) {
                        DialRenderer.field_h = new boolean[2 * param1];
                      }
                    } else {
                      if (ClientClockAndArchiveSupport.field_d.length >= param1 + param0) {
                        if (DialRenderer.field_h == null ||
                          !(DialRenderer.field_h.length >= param1)) {
                          DialRenderer.field_h = new boolean[2 * param1];
                        }
                      } else {
                        ClientClockAndArchiveSupport.field_d = new int[(param1 + param0) * 2];
                        if (DialRenderer.field_h == null ||
                          !(DialRenderer.field_h.length >= param1)) {
                          DialRenderer.field_h = new boolean[2 * param1];
                        }
                      }
                    }
                  }
                }
              }
              InputValidationIssue.field_c = -2147483648;
              TextLayout.field_a = 2147483647;
              TileLayoutAndRequestSupport.field_d = 2147483647;
              MatchingFieldValidator.field_l = 0;
              MenuPageTransitions.field_a = -2147483648;
              return;
            }
            PasswordValidator.field_j = new int[param1 * 2];
            if (param2 != 24070) {
              PendingServiceAcknowledgement.resetAccountDialogState((byte) -97);
            }
            if (LoginPacketAndOverlayResources.field_d == null ||
              !(LoginPacketAndOverlayResources.field_d.length >= param1)) {
              LoginPacketAndOverlayResources.field_d = new int[param1 * 2];
            }
            if (ClientClockAndArchiveSupport.field_d == null ||
              !(ClientClockAndArchiveSupport.field_d.length >= param1 + param0)) {
              ClientClockAndArchiveSupport.field_d = new int[(param1 + param0) * 2];
            }
            if (DialRenderer.field_h == null ||
              !(DialRenderer.field_h.length >= param1)) {
              DialRenderer.field_h = new boolean[2 * param1];
            }
          } else {
            if (null == WeekdayNamesAndMenuAssets.field_a ||
              !(param1 <= WeekdayNamesAndMenuAssets.field_a.length)) {
              WeekdayNamesAndMenuAssets.field_a = new int[param1 * 2];
            }
            if (null == AccountRequestState.field_a ||
              !(AccountRequestState.field_a.length >= param1)) {
              AccountRequestState.field_a = new int[2 * param1];
            }
            if (null != PasswordValidator.field_j &&
              PasswordValidator.field_j.length >= param1) {
              if (param2 != 24070) {
                PendingServiceAcknowledgement.resetAccountDialogState((byte) -97);
                if (LoginPacketAndOverlayResources.field_d == null ||
                  !(LoginPacketAndOverlayResources.field_d.length >= param1)) {
                  LoginPacketAndOverlayResources.field_d = new int[param1 * 2];
                }
                if (ClientClockAndArchiveSupport.field_d == null) {
                  ClientClockAndArchiveSupport.field_d = new int[(param1 + param0) * 2];
                  if (DialRenderer.field_h == null ||
                    !(DialRenderer.field_h.length >= param1)) {
                    DialRenderer.field_h = new boolean[2 * param1];
                  }
                } else {
                  if (ClientClockAndArchiveSupport.field_d.length >= param1 + param0) {
                    if (DialRenderer.field_h == null ||
                      !(DialRenderer.field_h.length >= param1)) {
                      DialRenderer.field_h = new boolean[2 * param1];
                    }
                  } else {
                    ClientClockAndArchiveSupport.field_d = new int[(param1 + param0) * 2];
                    if (DialRenderer.field_h == null ||
                      !(DialRenderer.field_h.length >= param1)) {
                      DialRenderer.field_h = new boolean[2 * param1];
                    }
                  }
                }
              } else {
                if (LoginPacketAndOverlayResources.field_d == null) {
                  LoginPacketAndOverlayResources.field_d = new int[param1 * 2];
                  if (ClientClockAndArchiveSupport.field_d == null) {
                    ClientClockAndArchiveSupport.field_d = new int[(param1 + param0) * 2];
                    if (DialRenderer.field_h == null ||
                      !(DialRenderer.field_h.length >= param1)) {
                      DialRenderer.field_h = new boolean[2 * param1];
                    }
                  } else {
                    if (ClientClockAndArchiveSupport.field_d.length >= param1 + param0) {
                      if (DialRenderer.field_h == null ||
                        !(DialRenderer.field_h.length >= param1)) {
                        DialRenderer.field_h = new boolean[2 * param1];
                      }
                    } else {
                      ClientClockAndArchiveSupport.field_d = new int[(param1 + param0) * 2];
                      if (DialRenderer.field_h == null ||
                        !(DialRenderer.field_h.length >= param1)) {
                        DialRenderer.field_h = new boolean[2 * param1];
                      }
                    }
                  }
                } else {
                  if (LoginPacketAndOverlayResources.field_d.length >= param1) {
                    if (ClientClockAndArchiveSupport.field_d == null) {
                      ClientClockAndArchiveSupport.field_d = new int[(param1 + param0) * 2];
                      if (DialRenderer.field_h == null ||
                        !(DialRenderer.field_h.length >= param1)) {
                        DialRenderer.field_h = new boolean[2 * param1];
                      }
                    } else {
                      if (ClientClockAndArchiveSupport.field_d.length >= param1 + param0) {
                        if (DialRenderer.field_h == null ||
                          !(DialRenderer.field_h.length >= param1)) {
                          DialRenderer.field_h = new boolean[2 * param1];
                        }
                      } else {
                        ClientClockAndArchiveSupport.field_d = new int[(param1 + param0) * 2];
                        if (DialRenderer.field_h == null ||
                          !(DialRenderer.field_h.length >= param1)) {
                          DialRenderer.field_h = new boolean[2 * param1];
                        }
                      }
                    }
                  } else {
                    LoginPacketAndOverlayResources.field_d = new int[param1 * 2];
                    if (ClientClockAndArchiveSupport.field_d == null) {
                      ClientClockAndArchiveSupport.field_d = new int[(param1 + param0) * 2];
                      if (DialRenderer.field_h == null ||
                        !(DialRenderer.field_h.length >= param1)) {
                        DialRenderer.field_h = new boolean[2 * param1];
                      }
                    } else {
                      if (ClientClockAndArchiveSupport.field_d.length >= param1 + param0) {
                        if (DialRenderer.field_h == null ||
                          !(DialRenderer.field_h.length >= param1)) {
                          DialRenderer.field_h = new boolean[2 * param1];
                        }
                      } else {
                        ClientClockAndArchiveSupport.field_d = new int[(param1 + param0) * 2];
                        if (DialRenderer.field_h == null ||
                          !(DialRenderer.field_h.length >= param1)) {
                          DialRenderer.field_h = new boolean[2 * param1];
                        }
                      }
                    }
                  }
                }
              }
              InputValidationIssue.field_c = -2147483648;
              TextLayout.field_a = 2147483647;
              TileLayoutAndRequestSupport.field_d = 2147483647;
              MatchingFieldValidator.field_l = 0;
              MenuPageTransitions.field_a = -2147483648;
              return;
            }
            PasswordValidator.field_j = new int[param1 * 2];
            if (param2 != 24070) {
              PendingServiceAcknowledgement.resetAccountDialogState((byte) -97);
            }
            if (LoginPacketAndOverlayResources.field_d == null ||
              !(LoginPacketAndOverlayResources.field_d.length >= param1)) {
              LoginPacketAndOverlayResources.field_d = new int[param1 * 2];
            }
            if (ClientClockAndArchiveSupport.field_d == null ||
              !(ClientClockAndArchiveSupport.field_d.length >= param1 + param0)) {
              ClientClockAndArchiveSupport.field_d = new int[(param1 + param0) * 2];
            }
            if (DialRenderer.field_h == null ||
              !(DialRenderer.field_h.length >= param1)) {
              DialRenderer.field_h = new boolean[2 * param1];
            }
          }
        }
        InputValidationIssue.field_c = -2147483648;
        TextLayout.field_a = 2147483647;
        TileLayoutAndRequestSupport.field_d = 2147483647;
        MatchingFieldValidator.field_l = 0;
        MenuPageTransitions.field_a = -2147483648;
    }

    final static void drawTintedMaskClipped(Sprite param0, int param1, int param2, byte param3, int param4) {
        RuntimeException stackIn_18_0 = null;
        StringBuilder stackIn_18_1 = null;
        String stackIn_19_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var5_int = 0;
        RuntimeException var5 = null;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        Sprite var12 = null;
        int var11Lifetime1;
        int var11Lifetime2;
        try {
          param2 = param2 + param0.field_u;
          param4 = param4 + param0.field_l;
          var5_int = param2 + SoftwareRasterizer.field_c * param4;
          var6 = 0;
          var7 = param0.field_m;
          if (param3 <= 55) {
            var12 = (Sprite) null;
            PendingServiceAcknowledgement.drawTintedMaskClipped((Sprite) null, 10, 5, (byte) -107, 1);
          }
          var8 = param0.field_n;
          var9 = -var8 + SoftwareRasterizer.field_c;
          var10 = 0;
          if (param4 < SoftwareRasterizer.field_e) {
            var11 = SoftwareRasterizer.field_e - param4;
            var5_int = var5_int + SoftwareRasterizer.field_c * var11;
            var6 = var6 + var11 * var8;
            var7 = var7 - var11;
            param4 = SoftwareRasterizer.field_e;
          }
          if (param4 + var7 > SoftwareRasterizer.field_f) {
            var7 = var7 - (param4 + var7 - SoftwareRasterizer.field_f);
          }
          if (SoftwareRasterizer.field_d > param2) {
            var11Lifetime1 = SoftwareRasterizer.field_d - param2;
            var8 = var8 - var11Lifetime1;
            var5_int = var5_int + var11Lifetime1;
            var10 = var10 + var11Lifetime1;
            var6 = var6 + var11Lifetime1;
            var9 = var9 + var11Lifetime1;
            param2 = SoftwareRasterizer.field_d;
          }
          if (SoftwareRasterizer.field_b < param2 + var8) {
            var11Lifetime2 = var8 + param2 - SoftwareRasterizer.field_b;
            var9 = var9 + var11Lifetime2;
            var10 = var10 + var11Lifetime2;
            var8 = var8 - var11Lifetime2;
          }
          if (var8 > 0 &&
            var7 > 0) {
            BufferedRandomAccessFile.blendColoredMaskIntoRaster(var6, param1, var7, param0.field_w, var10, var9, var8, 0, SoftwareRasterizer.field_h, (byte) -53, var5_int);
            return;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_18_0 = var5;
          stackIn_18_1 = new StringBuilder().append("he.D(");
          if (param0 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_18_0), ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    private PendingServiceAcknowledgement() throws Throwable {
        throw new Error();
    }

    final static void resetAccountDialogState(byte param0) {
        AccountAndGraphicsLoadingResources.field_g = false;
        AccountInputAndLoginState.field_d = false;
        ReflectionCheckRequest.setPendingDialogAction(121, -1);
        int var1 = -100 % ((44 - param0) / 47);
        ArchiveRequest.field_v = RichTextLayout.field_n;
        IntHashTable.field_a = RichTextLayout.field_n;
    }

    static {
        endGameLabel = "End Game";
        skipRoundPrompt = "Are you sure you want to skip this round, scoring 0 for it?";
    }
}
