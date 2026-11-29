/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MineResultsProcessor {
    static int[] field_c;
    static String field_b;
    static PacketBuffer field_a;

    final static void processMineResultsAndAchievements(byte param0) {
        int fieldTemp$13 = 0;
        int fieldTemp$14 = 0;
        int fieldTemp$10 = 0;
        int fieldTemp$11 = 0;
        int fieldTemp$12 = 0;
        int fieldTemp$8 = 0;
        int fieldTemp$9 = 0;
        int fieldTemp$5 = 0;
        int fieldTemp$6 = 0;
        int fieldTemp$7 = 0;
        int fieldTemp$3 = 0;
        int fieldTemp$4 = 0;
        int fieldTemp$0 = 0;
        int fieldTemp$1 = 0;
        int fieldTemp$2 = 0;
        if (IncomingGamePacketState.isGuestSession(false)) {
          if (!InteractiveWidget.field_D &&
            null != FullscreenNoticeType.field_d &&
            FullscreenNoticeType.field_d.field_o) {
            PlaceDiamondOreEditorTool.field_c = FullscreenNoticeType.field_d.field_p;
            LoginMethodPreference.field_d = new int[PlaceDiamondOreEditorTool.field_c.length];
            MidiPcmStream.field_x = new int[PlaceDiamondOreEditorTool.field_c.length];
            LoginMethodPreference.field_d = PlaceDiamondOreEditorTool.mergeAchievementFlags(-111, PlaceDiamondOreEditorTool.field_c, LoginMethodPreference.field_d);
            MidiPcmStream.field_x = BufferedRandomAccessFile.removeAchievementFlags(8, MidiPcmStream.field_x, PlaceDiamondOreEditorTool.field_c);
            InteractiveWidget.field_D = true;
            AccountServiceResult.flushDeferredAchievementSubmissions(4);
          }
          if (param0 > -94) {
            field_c = (int[]) null;
            if (null != MineAchievementMenu.field_a.beginForward(108)) {
              fieldTemp$13 = FullscreenFrameDisposer.field_a + 1;
              FullscreenFrameDisposer.field_a = FullscreenFrameDisposer.field_a + 1;
              if (fieldTemp$13 == 370) {
                FullscreenFrameDisposer.field_a = 0;
                MineAchievementMenu.field_a.removeFirst(63854);
              }
            }
            fieldTemp$14 = TitleMusicAndTextSupport.field_c;
            TitleMusicAndTextSupport.field_c = TitleMusicAndTextSupport.field_c + 1;
            if (0 == (fieldTemp$14 & 3)) {
              if (0 <= DialogFadeOutState.field_e &&
                0 > CheckboxWidgetRenderer.field_c) {
                return;
              }
              CheckboxWidgetRenderer.field_c = CheckboxWidgetRenderer.field_c + 1;
              if (DialogFadeOutState.field_e < 0) {
                if (DialogFadeOutState.field_e < 0 &&
                  CheckboxWidgetRenderer.field_c == 5) {
                  CheckboxWidgetRenderer.field_c = 2;
                }
              } else {
                if (10 == CheckboxWidgetRenderer.field_c) {
                  CheckboxWidgetRenderer.field_c = -1;
                }
              }
            }
            return;
          }
          if (null != MineAchievementMenu.field_a.beginForward(108)) {
            fieldTemp$10 = FullscreenFrameDisposer.field_a + 1;
            FullscreenFrameDisposer.field_a = FullscreenFrameDisposer.field_a + 1;
            if (fieldTemp$10 == 370) {
              FullscreenFrameDisposer.field_a = 0;
              MineAchievementMenu.field_a.removeFirst(63854);
              fieldTemp$11 = TitleMusicAndTextSupport.field_c;
              TitleMusicAndTextSupport.field_c = TitleMusicAndTextSupport.field_c + 1;
              if (0 == (fieldTemp$11 & 3)) {
                if (0 <= DialogFadeOutState.field_e &&
                  0 > CheckboxWidgetRenderer.field_c) {
                  return;
                }
                CheckboxWidgetRenderer.field_c = CheckboxWidgetRenderer.field_c + 1;
                if (DialogFadeOutState.field_e < 0) {
                  if (DialogFadeOutState.field_e < 0 &&
                    CheckboxWidgetRenderer.field_c == 5) {
                    CheckboxWidgetRenderer.field_c = 2;
                  }
                } else {
                  if (10 == CheckboxWidgetRenderer.field_c) {
                    CheckboxWidgetRenderer.field_c = -1;
                  }
                }
              }
              return;
            }
          }
          fieldTemp$12 = TitleMusicAndTextSupport.field_c;
          TitleMusicAndTextSupport.field_c = TitleMusicAndTextSupport.field_c + 1;
          if (0 == (fieldTemp$12 & 3)) {
            if (0 > DialogFadeOutState.field_e) {
              CheckboxWidgetRenderer.field_c = CheckboxWidgetRenderer.field_c + 1;
              if (DialogFadeOutState.field_e >= 0) {
                if (10 != CheckboxWidgetRenderer.field_c) {
                  return;
                }
                CheckboxWidgetRenderer.field_c = -1;
                return;
              }
              if (DialogFadeOutState.field_e < 0 &&
                CheckboxWidgetRenderer.field_c == 5) {
                CheckboxWidgetRenderer.field_c = 2;
                return;
              }
            } else {
              if (0 <= CheckboxWidgetRenderer.field_c) {
                CheckboxWidgetRenderer.field_c = CheckboxWidgetRenderer.field_c + 1;
                if (DialogFadeOutState.field_e < 0) {
                  if (DialogFadeOutState.field_e < 0 &&
                    CheckboxWidgetRenderer.field_c == 5) {
                    CheckboxWidgetRenderer.field_c = 2;
                  }
                } else {
                  if (10 == CheckboxWidgetRenderer.field_c) {
                    CheckboxWidgetRenderer.field_c = -1;
                  }
                }
                return;
              }
            }
          }
          return;
        }
        if (null == FullscreenNoticeType.field_d) {
          FullscreenNoticeType.field_d = GradientBorderTextRenderer.requestAchievementFlags(4, 1);
        }
        if (InteractiveWidget.field_D) {
          if (param0 > -94) {
            field_c = (int[]) null;
            if (null != MineAchievementMenu.field_a.beginForward(108)) {
              fieldTemp$8 = FullscreenFrameDisposer.field_a + 1;
              FullscreenFrameDisposer.field_a = FullscreenFrameDisposer.field_a + 1;
              if (fieldTemp$8 == 370) {
                FullscreenFrameDisposer.field_a = 0;
                MineAchievementMenu.field_a.removeFirst(63854);
              }
            }
            fieldTemp$9 = TitleMusicAndTextSupport.field_c;
            TitleMusicAndTextSupport.field_c = TitleMusicAndTextSupport.field_c + 1;
            if (0 == (fieldTemp$9 & 3)) {
              if (0 <= DialogFadeOutState.field_e &&
                0 > CheckboxWidgetRenderer.field_c) {
                return;
              }
              CheckboxWidgetRenderer.field_c = CheckboxWidgetRenderer.field_c + 1;
              if (DialogFadeOutState.field_e < 0) {
                if (DialogFadeOutState.field_e < 0 &&
                  CheckboxWidgetRenderer.field_c == 5) {
                  CheckboxWidgetRenderer.field_c = 2;
                }
              } else {
                if (10 == CheckboxWidgetRenderer.field_c) {
                  CheckboxWidgetRenderer.field_c = -1;
                }
              }
            }
            return;
          }
          if (null != MineAchievementMenu.field_a.beginForward(108)) {
            fieldTemp$5 = FullscreenFrameDisposer.field_a + 1;
            FullscreenFrameDisposer.field_a = FullscreenFrameDisposer.field_a + 1;
            if (fieldTemp$5 == 370) {
              FullscreenFrameDisposer.field_a = 0;
              MineAchievementMenu.field_a.removeFirst(63854);
              fieldTemp$6 = TitleMusicAndTextSupport.field_c;
              TitleMusicAndTextSupport.field_c = TitleMusicAndTextSupport.field_c + 1;
              if (0 == (fieldTemp$6 & 3)) {
                if (0 <= DialogFadeOutState.field_e &&
                  0 > CheckboxWidgetRenderer.field_c) {
                  return;
                }
                CheckboxWidgetRenderer.field_c = CheckboxWidgetRenderer.field_c + 1;
                if (DialogFadeOutState.field_e < 0) {
                  if (DialogFadeOutState.field_e < 0 &&
                    CheckboxWidgetRenderer.field_c == 5) {
                    CheckboxWidgetRenderer.field_c = 2;
                  }
                } else {
                  if (10 == CheckboxWidgetRenderer.field_c) {
                    CheckboxWidgetRenderer.field_c = -1;
                  }
                }
              }
              return;
            }
          }
          fieldTemp$7 = TitleMusicAndTextSupport.field_c;
          TitleMusicAndTextSupport.field_c = TitleMusicAndTextSupport.field_c + 1;
          if (0 != (fieldTemp$7 & 3)) {
            return;
          }
          if (0 > DialogFadeOutState.field_e) {
            CheckboxWidgetRenderer.field_c = CheckboxWidgetRenderer.field_c + 1;
            if (DialogFadeOutState.field_e >= 0) {
              if (10 != CheckboxWidgetRenderer.field_c) {
                return;
              }
              CheckboxWidgetRenderer.field_c = -1;
              return;
            }
            if (DialogFadeOutState.field_e < 0 &&
              CheckboxWidgetRenderer.field_c == 5) {
              CheckboxWidgetRenderer.field_c = 2;
              return;
            }
            return;
          }
          if (0 > CheckboxWidgetRenderer.field_c) {
            return;
          }
          CheckboxWidgetRenderer.field_c = CheckboxWidgetRenderer.field_c + 1;
          if (DialogFadeOutState.field_e < 0) {
            if (DialogFadeOutState.field_e < 0 &&
              CheckboxWidgetRenderer.field_c == 5) {
              CheckboxWidgetRenderer.field_c = 2;
            }
          } else {
            if (10 == CheckboxWidgetRenderer.field_c) {
              CheckboxWidgetRenderer.field_c = -1;
            }
          }
          return;
        }
        if (null != FullscreenNoticeType.field_d &&
          FullscreenNoticeType.field_d.field_o) {
          PlaceDiamondOreEditorTool.field_c = FullscreenNoticeType.field_d.field_p;
          LoginMethodPreference.field_d = new int[PlaceDiamondOreEditorTool.field_c.length];
          MidiPcmStream.field_x = new int[PlaceDiamondOreEditorTool.field_c.length];
          LoginMethodPreference.field_d = PlaceDiamondOreEditorTool.mergeAchievementFlags(-111, PlaceDiamondOreEditorTool.field_c, LoginMethodPreference.field_d);
          MidiPcmStream.field_x = BufferedRandomAccessFile.removeAchievementFlags(8, MidiPcmStream.field_x, PlaceDiamondOreEditorTool.field_c);
          InteractiveWidget.field_D = true;
          AccountServiceResult.flushDeferredAchievementSubmissions(4);
        }
        if (param0 > -94) {
          field_c = (int[]) null;
          if (null != MineAchievementMenu.field_a.beginForward(108)) {
            fieldTemp$3 = FullscreenFrameDisposer.field_a + 1;
            FullscreenFrameDisposer.field_a = FullscreenFrameDisposer.field_a + 1;
            if (fieldTemp$3 == 370) {
              FullscreenFrameDisposer.field_a = 0;
              MineAchievementMenu.field_a.removeFirst(63854);
            }
          }
          fieldTemp$4 = TitleMusicAndTextSupport.field_c;
          TitleMusicAndTextSupport.field_c = TitleMusicAndTextSupport.field_c + 1;
          if (0 == (fieldTemp$4 & 3)) {
            if (0 <= DialogFadeOutState.field_e &&
              0 > CheckboxWidgetRenderer.field_c) {
              return;
            }
            CheckboxWidgetRenderer.field_c = CheckboxWidgetRenderer.field_c + 1;
            if (DialogFadeOutState.field_e < 0) {
              if (DialogFadeOutState.field_e < 0 &&
                CheckboxWidgetRenderer.field_c == 5) {
                CheckboxWidgetRenderer.field_c = 2;
              }
            } else {
              if (10 == CheckboxWidgetRenderer.field_c) {
                CheckboxWidgetRenderer.field_c = -1;
              }
            }
          }
          return;
        }
        if (null != MineAchievementMenu.field_a.beginForward(108)) {
          fieldTemp$0 = FullscreenFrameDisposer.field_a + 1;
          FullscreenFrameDisposer.field_a = FullscreenFrameDisposer.field_a + 1;
          if (fieldTemp$0 == 370) {
            FullscreenFrameDisposer.field_a = 0;
            MineAchievementMenu.field_a.removeFirst(63854);
            fieldTemp$1 = TitleMusicAndTextSupport.field_c;
            TitleMusicAndTextSupport.field_c = TitleMusicAndTextSupport.field_c + 1;
            if (0 == (fieldTemp$1 & 3)) {
              if (0 <= DialogFadeOutState.field_e &&
                0 > CheckboxWidgetRenderer.field_c) {
                return;
              }
              CheckboxWidgetRenderer.field_c = CheckboxWidgetRenderer.field_c + 1;
              if (DialogFadeOutState.field_e >= 0) {
                if (10 != CheckboxWidgetRenderer.field_c) {
                  return;
                }
                CheckboxWidgetRenderer.field_c = -1;
                return;
              }
              if (DialogFadeOutState.field_e < 0 &&
                CheckboxWidgetRenderer.field_c == 5) {
                CheckboxWidgetRenderer.field_c = 2;
                return;
              }
            }
            return;
          }
        }
        fieldTemp$2 = TitleMusicAndTextSupport.field_c;
        TitleMusicAndTextSupport.field_c = TitleMusicAndTextSupport.field_c + 1;
        if (0 != (fieldTemp$2 & 3)) {
          return;
        }
        if (0 <= DialogFadeOutState.field_e &&
          0 > CheckboxWidgetRenderer.field_c) {
          return;
        }
        CheckboxWidgetRenderer.field_c = CheckboxWidgetRenderer.field_c + 1;
        if (DialogFadeOutState.field_e >= 0) {
          if (10 != CheckboxWidgetRenderer.field_c) {
            return;
          }
          CheckboxWidgetRenderer.field_c = -1;
          return;
        }
        if (DialogFadeOutState.field_e < 0 &&
          CheckboxWidgetRenderer.field_c == 5) {
          CheckboxWidgetRenderer.field_c = 2;
          return;
        }
        return;
    }

    public static void clearStaticReferences(byte param0) {
        field_b = null;
        if (param0 > -1) {
          field_b = (String) null;
          field_c = null;
          field_a = null;
          return;
        }
        field_c = null;
        field_a = null;
    }

    static int bitwiseAnd(int param0, int param1) {
        return param0 & param1;
    }

    static {
        field_b = "Email is valid";
    }
}
