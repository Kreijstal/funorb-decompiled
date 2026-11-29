/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class RankingAndAccountDialogSupport {
    static AudioOutput field_e;
    static java.math.BigInteger field_c;
    static NineSliceFrame field_b;
    static String field_a;
    static int[] field_d;

    public static void clearStaticReferences(boolean param0) {
        field_d = null;
        field_b = null;
        field_c = null;
        if (param0) {
          field_a = null;
          field_e = null;
          return;
        }
        field_b = (NineSliceFrame) null;
        field_a = null;
        field_e = null;
    }

    final static String getPendingPolicyPagePath(int param0) {
        int var1 = 45 / ((0 - param0) / 42);
        return LeaderboardSubmissionAndLabels.field_a;
    }

    final static void prepareRankingWorkingArrays(byte param0, int param1, int param2) {
        if (null == MusicLoadAndRankingState.field_c ||
          !(param2 <= MusicLoadAndRankingState.field_c.length)) {
          MusicLoadAndRankingState.field_c = new int[2 * param2];
        }
        if (param0 <= 3) {
          field_e = (AudioOutput) null;
        }
        if (null == ConfirmedEmailAvailabilityValidator.field_n ||
          !(ConfirmedEmailAvailabilityValidator.field_n.length >= param2)) {
          ConfirmedEmailAvailabilityValidator.field_n = new int[param2 * 2];
        }
        if (ProxySocketConnector.field_h == null) {
          ProxySocketConnector.field_h = new int[2 * param2];
          if (TextLayout.field_b == null ||
            !(TextLayout.field_b.length >= param2)) {
            TextLayout.field_b = new int[param2 * 2];
          }
          if (null == AchievementQueueAndOverlayResources.field_c ||
            !(AchievementQueueAndOverlayResources.field_c.length >= param2)) {
            AchievementQueueAndOverlayResources.field_c = new int[2 * param2];
          }
          if (null == CheckboxRenderer.field_l ||
            !(param2 <= CheckboxRenderer.field_l.length)) {
            CheckboxRenderer.field_l = new int[2 * param2];
          }
          if (GameMenuScreen.field_c == null) {
            GameMenuScreen.field_c = new int[(param2 + param1) * 2];
            if (null == ClientExceptionFactory.field_a ||
              !(param2 <= ClientExceptionFactory.field_a.length)) {
              ClientExceptionFactory.field_a = new boolean[2 * param2];
            }
          } else {
            if (GameMenuScreen.field_c.length >= param2 + param1) {
              if (null == ClientExceptionFactory.field_a ||
                !(param2 <= ClientExceptionFactory.field_a.length)) {
                ClientExceptionFactory.field_a = new boolean[2 * param2];
              }
            } else {
              GameMenuScreen.field_c = new int[(param2 + param1) * 2];
              if (null == ClientExceptionFactory.field_a ||
                !(param2 <= ClientExceptionFactory.field_a.length)) {
                ClientExceptionFactory.field_a = new boolean[2 * param2];
              }
            }
          }
        } else {
          if (ProxySocketConnector.field_h.length < param2) {
            ProxySocketConnector.field_h = new int[2 * param2];
            if (TextLayout.field_b == null) {
              TextLayout.field_b = new int[param2 * 2];
              if (null == AchievementQueueAndOverlayResources.field_c ||
                !(AchievementQueueAndOverlayResources.field_c.length >= param2)) {
                AchievementQueueAndOverlayResources.field_c = new int[2 * param2];
              }
              if (null == CheckboxRenderer.field_l ||
                !(param2 <= CheckboxRenderer.field_l.length)) {
                CheckboxRenderer.field_l = new int[2 * param2];
              }
              if (GameMenuScreen.field_c == null ||
                !(GameMenuScreen.field_c.length >= param2 + param1)) {
                GameMenuScreen.field_c = new int[(param2 + param1) * 2];
              }
              if (null == ClientExceptionFactory.field_a ||
                !(param2 <= ClientExceptionFactory.field_a.length)) {
                ClientExceptionFactory.field_a = new boolean[2 * param2];
              }
            } else {
              if (TextLayout.field_b.length >= param2) {
                if (null == AchievementQueueAndOverlayResources.field_c ||
                  !(AchievementQueueAndOverlayResources.field_c.length >= param2)) {
                  AchievementQueueAndOverlayResources.field_c = new int[2 * param2];
                }
                if (null == CheckboxRenderer.field_l ||
                  !(param2 <= CheckboxRenderer.field_l.length)) {
                  CheckboxRenderer.field_l = new int[2 * param2];
                }
                if (GameMenuScreen.field_c == null ||
                  !(GameMenuScreen.field_c.length >= param2 + param1)) {
                  GameMenuScreen.field_c = new int[(param2 + param1) * 2];
                }
                if (null == ClientExceptionFactory.field_a ||
                  !(param2 <= ClientExceptionFactory.field_a.length)) {
                  ClientExceptionFactory.field_a = new boolean[2 * param2];
                }
              } else {
                TextLayout.field_b = new int[param2 * 2];
                if (null == AchievementQueueAndOverlayResources.field_c ||
                  !(AchievementQueueAndOverlayResources.field_c.length >= param2)) {
                  AchievementQueueAndOverlayResources.field_c = new int[2 * param2];
                }
                if (null == CheckboxRenderer.field_l ||
                  !(param2 <= CheckboxRenderer.field_l.length)) {
                  CheckboxRenderer.field_l = new int[2 * param2];
                }
                if (GameMenuScreen.field_c == null ||
                  !(GameMenuScreen.field_c.length >= param2 + param1)) {
                  GameMenuScreen.field_c = new int[(param2 + param1) * 2];
                }
                if (null == ClientExceptionFactory.field_a ||
                  !(param2 <= ClientExceptionFactory.field_a.length)) {
                  ClientExceptionFactory.field_a = new boolean[2 * param2];
                }
              }
            }
          } else {
            if (TextLayout.field_b == null) {
              TextLayout.field_b = new int[param2 * 2];
              if (null == AchievementQueueAndOverlayResources.field_c ||
                !(AchievementQueueAndOverlayResources.field_c.length >= param2)) {
                AchievementQueueAndOverlayResources.field_c = new int[2 * param2];
              }
              if (null == CheckboxRenderer.field_l ||
                !(param2 <= CheckboxRenderer.field_l.length)) {
                CheckboxRenderer.field_l = new int[2 * param2];
              }
              if (GameMenuScreen.field_c == null) {
                GameMenuScreen.field_c = new int[(param2 + param1) * 2];
                if (null == ClientExceptionFactory.field_a ||
                  !(param2 <= ClientExceptionFactory.field_a.length)) {
                  ClientExceptionFactory.field_a = new boolean[2 * param2];
                }
              } else {
                if (GameMenuScreen.field_c.length >= param2 + param1) {
                  if (null == ClientExceptionFactory.field_a ||
                    !(param2 <= ClientExceptionFactory.field_a.length)) {
                    ClientExceptionFactory.field_a = new boolean[2 * param2];
                  }
                } else {
                  GameMenuScreen.field_c = new int[(param2 + param1) * 2];
                  if (null == ClientExceptionFactory.field_a ||
                    !(param2 <= ClientExceptionFactory.field_a.length)) {
                    ClientExceptionFactory.field_a = new boolean[2 * param2];
                  }
                }
              }
            } else {
              if (TextLayout.field_b.length >= param2) {
                if (null == AchievementQueueAndOverlayResources.field_c ||
                  !(AchievementQueueAndOverlayResources.field_c.length >= param2)) {
                  AchievementQueueAndOverlayResources.field_c = new int[2 * param2];
                }
                if (null == CheckboxRenderer.field_l ||
                  !(param2 <= CheckboxRenderer.field_l.length)) {
                  CheckboxRenderer.field_l = new int[2 * param2];
                }
                if (GameMenuScreen.field_c == null) {
                  GameMenuScreen.field_c = new int[(param2 + param1) * 2];
                  if (null == ClientExceptionFactory.field_a ||
                    !(param2 <= ClientExceptionFactory.field_a.length)) {
                    ClientExceptionFactory.field_a = new boolean[2 * param2];
                  }
                } else {
                  if (GameMenuScreen.field_c.length >= param2 + param1) {
                    if (null == ClientExceptionFactory.field_a ||
                      !(param2 <= ClientExceptionFactory.field_a.length)) {
                      ClientExceptionFactory.field_a = new boolean[2 * param2];
                    }
                  } else {
                    GameMenuScreen.field_c = new int[(param2 + param1) * 2];
                    if (null == ClientExceptionFactory.field_a ||
                      !(param2 <= ClientExceptionFactory.field_a.length)) {
                      ClientExceptionFactory.field_a = new boolean[2 * param2];
                    }
                  }
                }
              } else {
                TextLayout.field_b = new int[param2 * 2];
                if (null == AchievementQueueAndOverlayResources.field_c ||
                  !(AchievementQueueAndOverlayResources.field_c.length >= param2)) {
                  AchievementQueueAndOverlayResources.field_c = new int[2 * param2];
                }
                if (null == CheckboxRenderer.field_l ||
                  !(param2 <= CheckboxRenderer.field_l.length)) {
                  CheckboxRenderer.field_l = new int[2 * param2];
                }
                if (GameMenuScreen.field_c == null) {
                  GameMenuScreen.field_c = new int[(param2 + param1) * 2];
                  if (null == ClientExceptionFactory.field_a ||
                    !(param2 <= ClientExceptionFactory.field_a.length)) {
                    ClientExceptionFactory.field_a = new boolean[2 * param2];
                  }
                } else {
                  if (GameMenuScreen.field_c.length >= param2 + param1) {
                    if (null == ClientExceptionFactory.field_a ||
                      !(param2 <= ClientExceptionFactory.field_a.length)) {
                      ClientExceptionFactory.field_a = new boolean[2 * param2];
                    }
                  } else {
                    GameMenuScreen.field_c = new int[(param2 + param1) * 2];
                    if (null == ClientExceptionFactory.field_a ||
                      !(param2 <= ClientExceptionFactory.field_a.length)) {
                      ClientExceptionFactory.field_a = new boolean[2 * param2];
                    }
                  }
                }
              }
            }
          }
        }
        TextHotspotBounds.field_h = 2147483647;
        PlayerStatsRequest.field_g = 2147483647;
        DirectByteArrayStore.field_f = 0;
        MusicLoadAndRankingState.field_d = -2147483648;
        NameSuggestionsPanel.field_F = -2147483648;
    }

    final static void refreshLoginScreenForReconnect(int param0) {
        if (param0 != 31668) {
          field_e = (AudioOutput) null;
          if (SecondaryLinkDeque.field_e == 10) {
            DebouncedFieldValidator.beginReconnectLogin(-128);
            SecondaryLinkDeque.field_e = 11;
            ValidationResultCode.field_b = true;
            return;
          }
          if (!NetworkGameClient.returnRequestedBoolean(true)) {
            DebouncedFieldValidator.beginReconnectLogin(-128);
            SecondaryLinkDeque.field_e = 11;
            ValidationResultCode.field_b = true;
            return;
          }
          ValidationResultCode.field_b = true;
          return;
        }
        if (SecondaryLinkDeque.field_e == 10) {
          DebouncedFieldValidator.beginReconnectLogin(-128);
          SecondaryLinkDeque.field_e = 11;
          ValidationResultCode.field_b = true;
          return;
        }
        if (!NetworkGameClient.returnRequestedBoolean(true)) {
          DebouncedFieldValidator.beginReconnectLogin(-128);
          SecondaryLinkDeque.field_e = 11;
          ValidationResultCode.field_b = true;
          return;
        }
        ValidationResultCode.field_b = true;
    }

    static {
        field_c = new java.math.BigInteger("65537");
        field_a = "Loading sound effects";
    }
}
