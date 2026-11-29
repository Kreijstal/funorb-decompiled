/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ContactEntry extends WidgetStyleProperties {
    static String field_nb;
    static PcmSample field_mb;
    String field_ob;
    int field_lb;
    String field_kb;
    static String field_pb;

    public static void clearStaticReferences(int param0) {
        field_pb = null;
        if (param0 != 11148) {
          field_nb = (String) null;
          field_nb = null;
          field_mb = null;
          return;
        }
        field_nb = null;
        field_mb = null;
    }

    final static void ensureRankingWorkspace(int param0, int param1, byte param2) {
        int var3;
        if (null == FullscreenNoticeType.field_a ||
          !(FullscreenNoticeType.field_a.length >= param1)) {
          FullscreenNoticeType.field_a = new int[param1 * 2];
        }
        if (null == AchievementUnlockEvent.field_n) {
          AchievementUnlockEvent.field_n = new int[2 * param1];
          if (SingleChildWidgetContainer.field_I == null ||
            !(SingleChildWidgetContainer.field_I.length >= param1)) {
            SingleChildWidgetContainer.field_I = new int[param1 * 2];
          }
          var3 = -12 % ((param2 - 28) / 35);
          if (null == LoginCredentials.field_b ||
            !(LoginCredentials.field_b.length >= param1)) {
            LoginCredentials.field_b = new int[2 * param1];
          }
          if (IncomingChatMessage.field_m == null ||
            !(IncomingChatMessage.field_m.length >= param1)) {
            IncomingChatMessage.field_m = new int[2 * param1];
          }
          if (null == ClusterMissile.field_cb ||
            !(ClusterMissile.field_cb.length >= param1)) {
            ClusterMissile.field_cb = new int[param1 * 2];
          }
          if (ContentTransitionDialog.field_rb == null ||
            !(param0 + param1 <= ContentTransitionDialog.field_rb.length)) {
            ContentTransitionDialog.field_rb = new int[2 * (param1 + param0)];
          }
          if (null == ProgressAndSpriteArchiveSupport.field_a ||
            !(param1 <= ProgressAndSpriteArchiveSupport.field_a.length)) {
            ProgressAndSpriteArchiveSupport.field_a = new boolean[2 * param1];
          }
        } else {
          if (param1 > AchievementUnlockEvent.field_n.length) {
            AchievementUnlockEvent.field_n = new int[2 * param1];
            if (SingleChildWidgetContainer.field_I == null ||
              !(SingleChildWidgetContainer.field_I.length >= param1)) {
              SingleChildWidgetContainer.field_I = new int[param1 * 2];
            }
            var3 = -12 % ((param2 - 28) / 35);
            if (null == LoginCredentials.field_b ||
              !(LoginCredentials.field_b.length >= param1)) {
              LoginCredentials.field_b = new int[2 * param1];
            }
            if (IncomingChatMessage.field_m == null) {
              IncomingChatMessage.field_m = new int[2 * param1];
              if (null == ClusterMissile.field_cb ||
                !(ClusterMissile.field_cb.length >= param1)) {
                ClusterMissile.field_cb = new int[param1 * 2];
              }
              if (ContentTransitionDialog.field_rb == null ||
                !(param0 + param1 <= ContentTransitionDialog.field_rb.length)) {
                ContentTransitionDialog.field_rb = new int[2 * (param1 + param0)];
              }
              if (null == ProgressAndSpriteArchiveSupport.field_a ||
                !(param1 <= ProgressAndSpriteArchiveSupport.field_a.length)) {
                ProgressAndSpriteArchiveSupport.field_a = new boolean[2 * param1];
              }
            } else {
              if (IncomingChatMessage.field_m.length >= param1) {
                if (null == ClusterMissile.field_cb ||
                  !(ClusterMissile.field_cb.length >= param1)) {
                  ClusterMissile.field_cb = new int[param1 * 2];
                }
                if (ContentTransitionDialog.field_rb == null ||
                  !(param0 + param1 <= ContentTransitionDialog.field_rb.length)) {
                  ContentTransitionDialog.field_rb = new int[2 * (param1 + param0)];
                }
                if (null == ProgressAndSpriteArchiveSupport.field_a ||
                  !(param1 <= ProgressAndSpriteArchiveSupport.field_a.length)) {
                  ProgressAndSpriteArchiveSupport.field_a = new boolean[2 * param1];
                }
              } else {
                IncomingChatMessage.field_m = new int[2 * param1];
                if (null == ClusterMissile.field_cb ||
                  !(ClusterMissile.field_cb.length >= param1)) {
                  ClusterMissile.field_cb = new int[param1 * 2];
                }
                if (ContentTransitionDialog.field_rb == null ||
                  !(param0 + param1 <= ContentTransitionDialog.field_rb.length)) {
                  ContentTransitionDialog.field_rb = new int[2 * (param1 + param0)];
                }
                if (null == ProgressAndSpriteArchiveSupport.field_a ||
                  !(param1 <= ProgressAndSpriteArchiveSupport.field_a.length)) {
                  ProgressAndSpriteArchiveSupport.field_a = new boolean[2 * param1];
                }
              }
            }
          } else {
            if (SingleChildWidgetContainer.field_I == null) {
              SingleChildWidgetContainer.field_I = new int[param1 * 2];
              var3 = -12 % ((param2 - 28) / 35);
              if (null == LoginCredentials.field_b ||
                !(LoginCredentials.field_b.length >= param1)) {
                LoginCredentials.field_b = new int[2 * param1];
              }
              if (IncomingChatMessage.field_m == null) {
                IncomingChatMessage.field_m = new int[2 * param1];
                if (null == ClusterMissile.field_cb ||
                  !(ClusterMissile.field_cb.length >= param1)) {
                  ClusterMissile.field_cb = new int[param1 * 2];
                }
                if (ContentTransitionDialog.field_rb == null ||
                  !(param0 + param1 <= ContentTransitionDialog.field_rb.length)) {
                  ContentTransitionDialog.field_rb = new int[2 * (param1 + param0)];
                }
                if (null == ProgressAndSpriteArchiveSupport.field_a ||
                  !(param1 <= ProgressAndSpriteArchiveSupport.field_a.length)) {
                  ProgressAndSpriteArchiveSupport.field_a = new boolean[2 * param1];
                }
              } else {
                if (IncomingChatMessage.field_m.length >= param1) {
                  if (null == ClusterMissile.field_cb ||
                    !(ClusterMissile.field_cb.length >= param1)) {
                    ClusterMissile.field_cb = new int[param1 * 2];
                  }
                  if (ContentTransitionDialog.field_rb == null ||
                    !(param0 + param1 <= ContentTransitionDialog.field_rb.length)) {
                    ContentTransitionDialog.field_rb = new int[2 * (param1 + param0)];
                  }
                  if (null == ProgressAndSpriteArchiveSupport.field_a ||
                    !(param1 <= ProgressAndSpriteArchiveSupport.field_a.length)) {
                    ProgressAndSpriteArchiveSupport.field_a = new boolean[2 * param1];
                  }
                } else {
                  IncomingChatMessage.field_m = new int[2 * param1];
                  if (null == ClusterMissile.field_cb ||
                    !(ClusterMissile.field_cb.length >= param1)) {
                    ClusterMissile.field_cb = new int[param1 * 2];
                  }
                  if (ContentTransitionDialog.field_rb == null ||
                    !(param0 + param1 <= ContentTransitionDialog.field_rb.length)) {
                    ContentTransitionDialog.field_rb = new int[2 * (param1 + param0)];
                  }
                  if (null == ProgressAndSpriteArchiveSupport.field_a ||
                    !(param1 <= ProgressAndSpriteArchiveSupport.field_a.length)) {
                    ProgressAndSpriteArchiveSupport.field_a = new boolean[2 * param1];
                  }
                }
              }
            } else {
              if (SingleChildWidgetContainer.field_I.length >= param1) {
                var3 = -12 % ((param2 - 28) / 35);
                if (null == LoginCredentials.field_b ||
                  !(LoginCredentials.field_b.length >= param1)) {
                  LoginCredentials.field_b = new int[2 * param1];
                }
                if (IncomingChatMessage.field_m == null) {
                  IncomingChatMessage.field_m = new int[2 * param1];
                  if (null == ClusterMissile.field_cb ||
                    !(ClusterMissile.field_cb.length >= param1)) {
                    ClusterMissile.field_cb = new int[param1 * 2];
                  }
                  if (ContentTransitionDialog.field_rb == null ||
                    !(param0 + param1 <= ContentTransitionDialog.field_rb.length)) {
                    ContentTransitionDialog.field_rb = new int[2 * (param1 + param0)];
                  }
                  if (null == ProgressAndSpriteArchiveSupport.field_a ||
                    !(param1 <= ProgressAndSpriteArchiveSupport.field_a.length)) {
                    ProgressAndSpriteArchiveSupport.field_a = new boolean[2 * param1];
                  }
                } else {
                  if (IncomingChatMessage.field_m.length >= param1) {
                    if (null == ClusterMissile.field_cb ||
                      !(ClusterMissile.field_cb.length >= param1)) {
                      ClusterMissile.field_cb = new int[param1 * 2];
                    }
                    if (ContentTransitionDialog.field_rb == null ||
                      !(param0 + param1 <= ContentTransitionDialog.field_rb.length)) {
                      ContentTransitionDialog.field_rb = new int[2 * (param1 + param0)];
                    }
                    if (null == ProgressAndSpriteArchiveSupport.field_a ||
                      !(param1 <= ProgressAndSpriteArchiveSupport.field_a.length)) {
                      ProgressAndSpriteArchiveSupport.field_a = new boolean[2 * param1];
                    }
                  } else {
                    IncomingChatMessage.field_m = new int[2 * param1];
                    if (null == ClusterMissile.field_cb ||
                      !(ClusterMissile.field_cb.length >= param1)) {
                      ClusterMissile.field_cb = new int[param1 * 2];
                    }
                    if (ContentTransitionDialog.field_rb == null ||
                      !(param0 + param1 <= ContentTransitionDialog.field_rb.length)) {
                      ContentTransitionDialog.field_rb = new int[2 * (param1 + param0)];
                    }
                    if (null == ProgressAndSpriteArchiveSupport.field_a ||
                      !(param1 <= ProgressAndSpriteArchiveSupport.field_a.length)) {
                      ProgressAndSpriteArchiveSupport.field_a = new boolean[2 * param1];
                    }
                  }
                }
              } else {
                SingleChildWidgetContainer.field_I = new int[param1 * 2];
                var3 = -12 % ((param2 - 28) / 35);
                if (null == LoginCredentials.field_b ||
                  !(LoginCredentials.field_b.length >= param1)) {
                  LoginCredentials.field_b = new int[2 * param1];
                }
                if (IncomingChatMessage.field_m == null) {
                  IncomingChatMessage.field_m = new int[2 * param1];
                  if (null == ClusterMissile.field_cb ||
                    !(ClusterMissile.field_cb.length >= param1)) {
                    ClusterMissile.field_cb = new int[param1 * 2];
                  }
                  if (ContentTransitionDialog.field_rb == null ||
                    !(param0 + param1 <= ContentTransitionDialog.field_rb.length)) {
                    ContentTransitionDialog.field_rb = new int[2 * (param1 + param0)];
                  }
                  if (null == ProgressAndSpriteArchiveSupport.field_a ||
                    !(param1 <= ProgressAndSpriteArchiveSupport.field_a.length)) {
                    ProgressAndSpriteArchiveSupport.field_a = new boolean[2 * param1];
                  }
                } else {
                  if (IncomingChatMessage.field_m.length >= param1) {
                    if (null == ClusterMissile.field_cb ||
                      !(ClusterMissile.field_cb.length >= param1)) {
                      ClusterMissile.field_cb = new int[param1 * 2];
                    }
                    if (ContentTransitionDialog.field_rb == null ||
                      !(param0 + param1 <= ContentTransitionDialog.field_rb.length)) {
                      ContentTransitionDialog.field_rb = new int[2 * (param1 + param0)];
                    }
                    if (null == ProgressAndSpriteArchiveSupport.field_a ||
                      !(param1 <= ProgressAndSpriteArchiveSupport.field_a.length)) {
                      ProgressAndSpriteArchiveSupport.field_a = new boolean[2 * param1];
                    }
                  } else {
                    IncomingChatMessage.field_m = new int[2 * param1];
                    if (null == ClusterMissile.field_cb ||
                      !(ClusterMissile.field_cb.length >= param1)) {
                      ClusterMissile.field_cb = new int[param1 * 2];
                    }
                    if (ContentTransitionDialog.field_rb == null ||
                      !(param0 + param1 <= ContentTransitionDialog.field_rb.length)) {
                      ContentTransitionDialog.field_rb = new int[2 * (param1 + param0)];
                    }
                    if (null == ProgressAndSpriteArchiveSupport.field_a ||
                      !(param1 <= ProgressAndSpriteArchiveSupport.field_a.length)) {
                      ProgressAndSpriteArchiveSupport.field_a = new boolean[2 * param1];
                    }
                  }
                }
              }
            }
          }
        }
        AgeValidator.field_j = -2147483648;
        ExplosionEffect.field_P = -2147483648;
        KeyboardIdleAndMenuResources.field_f = 2147483647;
        ResourceArchive.field_f = 2147483647;
        RankingAndClientResources.field_c = 0;
    }

    ContactEntry() {
        super(0L, (WidgetStyleProperties) null);
    }

    static {
        field_nb = "SHIELD LOST";
        field_pb = "This password contains your Player Name, and would be easy to guess";
    }
}
