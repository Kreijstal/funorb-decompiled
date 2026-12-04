/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class FieldValidationState {
    static String field_c;
    static String field_a;
    static String[] field_b;

    final static boolean handleTutorialPanelInput(byte param0) {
        int fieldTemp$14 = 0;
        int fieldTemp$15 = 0;
        int fieldTemp$18 = 0;
        int fieldTemp$19 = 0;
        int fieldTemp$17 = 0;
        int fieldTemp$16 = 0;
        int fieldTemp$8 = 0;
        int fieldTemp$9 = 0;
        int fieldTemp$12 = 0;
        int fieldTemp$13 = 0;
        int fieldTemp$11 = 0;
        int fieldTemp$10 = 0;
        int fieldTemp$2 = 0;
        int fieldTemp$3 = 0;
        int fieldTemp$1 = 0;
        int fieldTemp$0 = 0;
        int fieldTemp$5 = 0;
        int fieldTemp$4 = 0;
        int fieldTemp$7 = 0;
        int fieldTemp$6 = 0;
        int var1;
        int var2;
        int var3;
        TutorialMessagePage var4;
        int var1Lifetime1;
        int var1Lifetime2;
        int var2Lifetime1;
        int var2Lifetime2;
        TutorialMessagePage var4Lifetime1;
        TutorialMessagePage var4Lifetime2;
        TutorialMessagePage var4Lifetime3;
        TutorialMessagePage var4Lifetime4;
        TutorialMessagePage var4Lifetime5;
        TutorialMessagePage var4Lifetime6;
        TutorialMessagePage var4Lifetime1Lifetime1;
        TutorialMessagePage var4Lifetime1Lifetime2;
        TutorialMessagePage var4Lifetime2Lifetime1;
        var3 = DungeonAssault.field_K;
        if (null != DisplayNameSelectionPanel.field_L) {
          if (ChatMessage.field_g == 0) {
            DequeWidgetContainer.field_G = -1;
            IntegerListNode.field_i = -1;
          } else {
            if (DequeWidgetContainer.field_G != -1) {
              var1 = -DequeWidgetContainer.field_G + RaiderSelectionWidget.field_S;
              var2 = SpriteAnimation.field_h - IntegerListNode.field_i;
              DefaultTextWidgetRenderer.field_p = DefaultTextWidgetRenderer.field_p + var1;
              ScrollableWidgetContainer.field_P = ScrollableWidgetContainer.field_P + var2;
              if (DefaultTextWidgetRenderer.field_p < 0) {
                DefaultTextWidgetRenderer.field_p = 0;
              }
              if (DefaultTextWidgetRenderer.field_p > 640) {
                DefaultTextWidgetRenderer.field_p = 640;
              }
              if (ScrollableWidgetContainer.field_P < 0) {
                ScrollableWidgetContainer.field_P = 0;
              }
              DequeWidgetContainer.field_G = RaiderSelectionWidget.field_S;
              if (480 < ScrollableWidgetContainer.field_P) {
                ScrollableWidgetContainer.field_P = 480;
              }
              IntegerListNode.field_i = SpriteAnimation.field_h;
            } else {
              DequeWidgetContainer.field_G = -1;
              IntegerListNode.field_i = -1;
            }
          }
          if (!VerticalScrollbar.isPointerInsideTutorialPanel(SpriteAnimation.field_h, RaiderSelectionWidget.field_S, (byte) 120)) {
            return false;
          }
          if (ClientTooltipState.field_d != 0 &&
            -1 == DequeWidgetContainer.field_G) {
            DequeWidgetContainer.field_G = SoundCache.field_c;
            IntegerListNode.field_i = AchievementIconEntry.field_k;
            if (param0 > -50) {
              field_b = (String[]) null;
            }
            WeightedLruCache.processWidgetPointerInput(MultiStateSpriteButton.field_K, true);
            if (PacketBuffer.field_n != DefaultTextWidgetRenderer.field_s) {
              if (IntroSlideshow.field_k != DefaultTextWidgetRenderer.field_s) {
                if (CachedArchiveSource.field_A != DefaultTextWidgetRenderer.field_s) {
                  return true;
                }
                var4 = (TutorialMessagePage) null;
                KeyboardInput.selectTutorialMessagePage(false, 0, (TutorialMessagePage) null);
                return true;
              }
              fieldTemp$14 = RaiderDetailsTooltip.field_d - 1;
              RaiderDetailsTooltip.field_d = RaiderDetailsTooltip.field_d - 1;
              if (0 > fieldTemp$14) {
                RaiderDetailsTooltip.field_d = -1 + CachedResourceArchiveFactory.field_f.length;
              }
              KeyboardInput.selectTutorialMessagePage(true, 0, CachedResourceArchiveFactory.field_f[RaiderDetailsTooltip.field_d]);
            } else {
              fieldTemp$15 = RaiderDetailsTooltip.field_d + 1;
              RaiderDetailsTooltip.field_d = RaiderDetailsTooltip.field_d + 1;
              if (fieldTemp$15 >= CachedResourceArchiveFactory.field_f.length) {
                RaiderDetailsTooltip.field_d = 0;
              }
              KeyboardInput.selectTutorialMessagePage(false, 0, CachedResourceArchiveFactory.field_f[RaiderDetailsTooltip.field_d]);
            }
            return true;
          }
          if (param0 > -50) {
            field_b = (String[]) null;
            WeightedLruCache.processWidgetPointerInput(MultiStateSpriteButton.field_K, true);
            if (PacketBuffer.field_n != DefaultTextWidgetRenderer.field_s) {
              if (IntroSlideshow.field_k != DefaultTextWidgetRenderer.field_s) {
                if (CachedArchiveSource.field_A == DefaultTextWidgetRenderer.field_s) {
                  var4Lifetime5 = (TutorialMessagePage) null;
                  KeyboardInput.selectTutorialMessagePage(false, 0, (TutorialMessagePage) null);
                }
              } else {
                fieldTemp$18 = RaiderDetailsTooltip.field_d - 1;
                RaiderDetailsTooltip.field_d = RaiderDetailsTooltip.field_d - 1;
                if (0 > fieldTemp$18) {
                  RaiderDetailsTooltip.field_d = -1 + CachedResourceArchiveFactory.field_f.length;
                }
                KeyboardInput.selectTutorialMessagePage(true, 0, CachedResourceArchiveFactory.field_f[RaiderDetailsTooltip.field_d]);
              }
            } else {
              fieldTemp$19 = RaiderDetailsTooltip.field_d + 1;
              RaiderDetailsTooltip.field_d = RaiderDetailsTooltip.field_d + 1;
              if (fieldTemp$19 >= CachedResourceArchiveFactory.field_f.length) {
                RaiderDetailsTooltip.field_d = 0;
              }
              KeyboardInput.selectTutorialMessagePage(false, 0, CachedResourceArchiveFactory.field_f[RaiderDetailsTooltip.field_d]);
            }
            return true;
          }
          WeightedLruCache.processWidgetPointerInput(MultiStateSpriteButton.field_K, true);
          if (PacketBuffer.field_n == DefaultTextWidgetRenderer.field_s) {
            fieldTemp$17 = RaiderDetailsTooltip.field_d + 1;
            RaiderDetailsTooltip.field_d = RaiderDetailsTooltip.field_d + 1;
            if (fieldTemp$17 >= CachedResourceArchiveFactory.field_f.length) {
              RaiderDetailsTooltip.field_d = 0;
            }
            KeyboardInput.selectTutorialMessagePage(false, 0, CachedResourceArchiveFactory.field_f[RaiderDetailsTooltip.field_d]);
            return true;
          }
          if (IntroSlideshow.field_k != DefaultTextWidgetRenderer.field_s) {
            if (CachedArchiveSource.field_A != DefaultTextWidgetRenderer.field_s) {
              return true;
            }
            var4Lifetime6 = (TutorialMessagePage) null;
            KeyboardInput.selectTutorialMessagePage(false, 0, (TutorialMessagePage) null);
            return true;
          }
          fieldTemp$16 = RaiderDetailsTooltip.field_d - 1;
          RaiderDetailsTooltip.field_d = RaiderDetailsTooltip.field_d - 1;
          if (0 > fieldTemp$16) {
            RaiderDetailsTooltip.field_d = -1 + CachedResourceArchiveFactory.field_f.length;
          }
          KeyboardInput.selectTutorialMessagePage(true, 0, CachedResourceArchiveFactory.field_f[RaiderDetailsTooltip.field_d]);
          return true;
        }
        if (null != DialControlRenderer.field_l) {
          if (ChatMessage.field_g == 0) {
            DequeWidgetContainer.field_G = -1;
            IntegerListNode.field_i = -1;
          } else {
            if (DequeWidgetContainer.field_G != -1) {
              var1Lifetime1 = -DequeWidgetContainer.field_G + RaiderSelectionWidget.field_S;
              var2Lifetime1 = SpriteAnimation.field_h - IntegerListNode.field_i;
              DefaultTextWidgetRenderer.field_p = DefaultTextWidgetRenderer.field_p + var1Lifetime1;
              ScrollableWidgetContainer.field_P = ScrollableWidgetContainer.field_P + var2Lifetime1;
              if (DefaultTextWidgetRenderer.field_p < 0) {
                DefaultTextWidgetRenderer.field_p = 0;
              }
              if (DefaultTextWidgetRenderer.field_p > 640) {
                DefaultTextWidgetRenderer.field_p = 640;
              }
              if (ScrollableWidgetContainer.field_P < 0) {
                ScrollableWidgetContainer.field_P = 0;
              }
              DequeWidgetContainer.field_G = RaiderSelectionWidget.field_S;
              if (480 < ScrollableWidgetContainer.field_P) {
                ScrollableWidgetContainer.field_P = 480;
              }
              IntegerListNode.field_i = SpriteAnimation.field_h;
            } else {
              DequeWidgetContainer.field_G = -1;
              IntegerListNode.field_i = -1;
            }
          }
          if (!VerticalScrollbar.isPointerInsideTutorialPanel(SpriteAnimation.field_h, RaiderSelectionWidget.field_S, (byte) 120)) {
            return false;
          }
          if (ClientTooltipState.field_d != 0 &&
            -1 == DequeWidgetContainer.field_G) {
            DequeWidgetContainer.field_G = SoundCache.field_c;
            IntegerListNode.field_i = AchievementIconEntry.field_k;
            if (param0 > -50) {
              field_b = (String[]) null;
            }
            WeightedLruCache.processWidgetPointerInput(MultiStateSpriteButton.field_K, true);
            if (PacketBuffer.field_n != DefaultTextWidgetRenderer.field_s) {
              if (IntroSlideshow.field_k != DefaultTextWidgetRenderer.field_s) {
                if (CachedArchiveSource.field_A == DefaultTextWidgetRenderer.field_s) {
                  var4Lifetime1 = (TutorialMessagePage) null;
                  KeyboardInput.selectTutorialMessagePage(false, 0, (TutorialMessagePage) null);
                }
              } else {
                fieldTemp$8 = RaiderDetailsTooltip.field_d - 1;
                RaiderDetailsTooltip.field_d = RaiderDetailsTooltip.field_d - 1;
                if (0 > fieldTemp$8) {
                  RaiderDetailsTooltip.field_d = -1 + CachedResourceArchiveFactory.field_f.length;
                }
                KeyboardInput.selectTutorialMessagePage(true, 0, CachedResourceArchiveFactory.field_f[RaiderDetailsTooltip.field_d]);
              }
            } else {
              fieldTemp$9 = RaiderDetailsTooltip.field_d + 1;
              RaiderDetailsTooltip.field_d = RaiderDetailsTooltip.field_d + 1;
              if (fieldTemp$9 >= CachedResourceArchiveFactory.field_f.length) {
                RaiderDetailsTooltip.field_d = 0;
              }
              KeyboardInput.selectTutorialMessagePage(false, 0, CachedResourceArchiveFactory.field_f[RaiderDetailsTooltip.field_d]);
            }
            return true;
          }
          if (param0 > -50) {
            field_b = (String[]) null;
            WeightedLruCache.processWidgetPointerInput(MultiStateSpriteButton.field_K, true);
            if (PacketBuffer.field_n != DefaultTextWidgetRenderer.field_s) {
              if (IntroSlideshow.field_k != DefaultTextWidgetRenderer.field_s) {
                if (CachedArchiveSource.field_A == DefaultTextWidgetRenderer.field_s) {
                  var4Lifetime1Lifetime1 = (TutorialMessagePage) null;
                  KeyboardInput.selectTutorialMessagePage(false, 0, (TutorialMessagePage) null);
                }
              } else {
                fieldTemp$12 = RaiderDetailsTooltip.field_d - 1;
                RaiderDetailsTooltip.field_d = RaiderDetailsTooltip.field_d - 1;
                if (0 > fieldTemp$12) {
                  RaiderDetailsTooltip.field_d = -1 + CachedResourceArchiveFactory.field_f.length;
                }
                KeyboardInput.selectTutorialMessagePage(true, 0, CachedResourceArchiveFactory.field_f[RaiderDetailsTooltip.field_d]);
              }
            } else {
              fieldTemp$13 = RaiderDetailsTooltip.field_d + 1;
              RaiderDetailsTooltip.field_d = RaiderDetailsTooltip.field_d + 1;
              if (fieldTemp$13 >= CachedResourceArchiveFactory.field_f.length) {
                RaiderDetailsTooltip.field_d = 0;
              }
              KeyboardInput.selectTutorialMessagePage(false, 0, CachedResourceArchiveFactory.field_f[RaiderDetailsTooltip.field_d]);
            }
            return true;
          }
          WeightedLruCache.processWidgetPointerInput(MultiStateSpriteButton.field_K, true);
          if (PacketBuffer.field_n == DefaultTextWidgetRenderer.field_s) {
            fieldTemp$11 = RaiderDetailsTooltip.field_d + 1;
            RaiderDetailsTooltip.field_d = RaiderDetailsTooltip.field_d + 1;
            if (fieldTemp$11 >= CachedResourceArchiveFactory.field_f.length) {
              RaiderDetailsTooltip.field_d = 0;
            }
            KeyboardInput.selectTutorialMessagePage(false, 0, CachedResourceArchiveFactory.field_f[RaiderDetailsTooltip.field_d]);
            return true;
          }
          if (IntroSlideshow.field_k != DefaultTextWidgetRenderer.field_s) {
            if (CachedArchiveSource.field_A != DefaultTextWidgetRenderer.field_s) {
              return true;
            }
            var4Lifetime1Lifetime2 = (TutorialMessagePage) null;
            KeyboardInput.selectTutorialMessagePage(false, 0, (TutorialMessagePage) null);
            return true;
          }
          fieldTemp$10 = RaiderDetailsTooltip.field_d - 1;
          RaiderDetailsTooltip.field_d = RaiderDetailsTooltip.field_d - 1;
          if (0 > fieldTemp$10) {
            RaiderDetailsTooltip.field_d = -1 + CachedResourceArchiveFactory.field_f.length;
          }
          KeyboardInput.selectTutorialMessagePage(true, 0, CachedResourceArchiveFactory.field_f[RaiderDetailsTooltip.field_d]);
          return true;
        }
        if (ClientTooltipState.field_d != 0) {
          if (!VerticalScrollbar.isPointerInsideTutorialPanel(AchievementIconEntry.field_k, SoundCache.field_c, (byte) 67)) {
            return false;
          }
          KeyboardInput.selectTutorialMessagePage(false, 0, CachedResourceArchiveFactory.field_f[RaiderDetailsTooltip.field_d]);
          return true;
        }
        if (ChatMessage.field_g == 0) {
          DequeWidgetContainer.field_G = -1;
          IntegerListNode.field_i = -1;
        } else {
          if (DequeWidgetContainer.field_G != -1) {
            var1Lifetime2 = -DequeWidgetContainer.field_G + RaiderSelectionWidget.field_S;
            var2Lifetime2 = SpriteAnimation.field_h - IntegerListNode.field_i;
            DefaultTextWidgetRenderer.field_p = DefaultTextWidgetRenderer.field_p + var1Lifetime2;
            ScrollableWidgetContainer.field_P = ScrollableWidgetContainer.field_P + var2Lifetime2;
            if (DefaultTextWidgetRenderer.field_p < 0) {
              DefaultTextWidgetRenderer.field_p = 0;
            }
            if (DefaultTextWidgetRenderer.field_p > 640) {
              DefaultTextWidgetRenderer.field_p = 640;
            }
            if (ScrollableWidgetContainer.field_P < 0) {
              ScrollableWidgetContainer.field_P = 0;
            }
            DequeWidgetContainer.field_G = RaiderSelectionWidget.field_S;
            if (480 < ScrollableWidgetContainer.field_P) {
              ScrollableWidgetContainer.field_P = 480;
            }
            IntegerListNode.field_i = SpriteAnimation.field_h;
          } else {
            DequeWidgetContainer.field_G = -1;
            IntegerListNode.field_i = -1;
          }
        }
        if (!VerticalScrollbar.isPointerInsideTutorialPanel(SpriteAnimation.field_h, RaiderSelectionWidget.field_S, (byte) 120)) {
          return false;
        }
        if (ClientTooltipState.field_d != 0 &&
          -1 == DequeWidgetContainer.field_G) {
          DequeWidgetContainer.field_G = SoundCache.field_c;
          IntegerListNode.field_i = AchievementIconEntry.field_k;
          if (param0 > -50) {
            field_b = (String[]) null;
            WeightedLruCache.processWidgetPointerInput(MultiStateSpriteButton.field_K, true);
            if (PacketBuffer.field_n != DefaultTextWidgetRenderer.field_s) {
              if (IntroSlideshow.field_k != DefaultTextWidgetRenderer.field_s) {
                if (CachedArchiveSource.field_A == DefaultTextWidgetRenderer.field_s) {
                  var4Lifetime2 = (TutorialMessagePage) null;
                  KeyboardInput.selectTutorialMessagePage(false, 0, (TutorialMessagePage) null);
                }
              } else {
                fieldTemp$2 = RaiderDetailsTooltip.field_d - 1;
                RaiderDetailsTooltip.field_d = RaiderDetailsTooltip.field_d - 1;
                if (0 > fieldTemp$2) {
                  RaiderDetailsTooltip.field_d = -1 + CachedResourceArchiveFactory.field_f.length;
                }
                KeyboardInput.selectTutorialMessagePage(true, 0, CachedResourceArchiveFactory.field_f[RaiderDetailsTooltip.field_d]);
              }
            } else {
              fieldTemp$3 = RaiderDetailsTooltip.field_d + 1;
              RaiderDetailsTooltip.field_d = RaiderDetailsTooltip.field_d + 1;
              if (fieldTemp$3 >= CachedResourceArchiveFactory.field_f.length) {
                RaiderDetailsTooltip.field_d = 0;
              }
              KeyboardInput.selectTutorialMessagePage(false, 0, CachedResourceArchiveFactory.field_f[RaiderDetailsTooltip.field_d]);
            }
            return true;
          }
          WeightedLruCache.processWidgetPointerInput(MultiStateSpriteButton.field_K, true);
          if (PacketBuffer.field_n == DefaultTextWidgetRenderer.field_s) {
            fieldTemp$1 = RaiderDetailsTooltip.field_d + 1;
            RaiderDetailsTooltip.field_d = RaiderDetailsTooltip.field_d + 1;
            if (fieldTemp$1 >= CachedResourceArchiveFactory.field_f.length) {
              RaiderDetailsTooltip.field_d = 0;
            }
            KeyboardInput.selectTutorialMessagePage(false, 0, CachedResourceArchiveFactory.field_f[RaiderDetailsTooltip.field_d]);
            return true;
          }
          if (IntroSlideshow.field_k != DefaultTextWidgetRenderer.field_s) {
            if (CachedArchiveSource.field_A != DefaultTextWidgetRenderer.field_s) {
              return true;
            }
            var4Lifetime2Lifetime1 = (TutorialMessagePage) null;
            KeyboardInput.selectTutorialMessagePage(false, 0, (TutorialMessagePage) null);
            return true;
          }
          fieldTemp$0 = RaiderDetailsTooltip.field_d - 1;
          RaiderDetailsTooltip.field_d = RaiderDetailsTooltip.field_d - 1;
          if (0 > fieldTemp$0) {
            RaiderDetailsTooltip.field_d = -1 + CachedResourceArchiveFactory.field_f.length;
          }
          KeyboardInput.selectTutorialMessagePage(true, 0, CachedResourceArchiveFactory.field_f[RaiderDetailsTooltip.field_d]);
          return true;
        }
        if (param0 <= -50) {
          WeightedLruCache.processWidgetPointerInput(MultiStateSpriteButton.field_K, true);
          if (PacketBuffer.field_n == DefaultTextWidgetRenderer.field_s) {
            fieldTemp$5 = RaiderDetailsTooltip.field_d + 1;
            RaiderDetailsTooltip.field_d = RaiderDetailsTooltip.field_d + 1;
            if (fieldTemp$5 >= CachedResourceArchiveFactory.field_f.length) {
              RaiderDetailsTooltip.field_d = 0;
            }
            KeyboardInput.selectTutorialMessagePage(false, 0, CachedResourceArchiveFactory.field_f[RaiderDetailsTooltip.field_d]);
            return true;
          }
          if (IntroSlideshow.field_k != DefaultTextWidgetRenderer.field_s) {
            if (CachedArchiveSource.field_A != DefaultTextWidgetRenderer.field_s) {
              return true;
            }
            var4Lifetime3 = (TutorialMessagePage) null;
            KeyboardInput.selectTutorialMessagePage(false, 0, (TutorialMessagePage) null);
            return true;
          }
          fieldTemp$4 = RaiderDetailsTooltip.field_d - 1;
          RaiderDetailsTooltip.field_d = RaiderDetailsTooltip.field_d - 1;
          if (0 > fieldTemp$4) {
            RaiderDetailsTooltip.field_d = -1 + CachedResourceArchiveFactory.field_f.length;
          }
          KeyboardInput.selectTutorialMessagePage(true, 0, CachedResourceArchiveFactory.field_f[RaiderDetailsTooltip.field_d]);
          return true;
        }
        field_b = (String[]) null;
        WeightedLruCache.processWidgetPointerInput(MultiStateSpriteButton.field_K, true);
        if (PacketBuffer.field_n == DefaultTextWidgetRenderer.field_s) {
          fieldTemp$7 = RaiderDetailsTooltip.field_d + 1;
          RaiderDetailsTooltip.field_d = RaiderDetailsTooltip.field_d + 1;
          if (fieldTemp$7 >= CachedResourceArchiveFactory.field_f.length) {
            RaiderDetailsTooltip.field_d = 0;
          }
          KeyboardInput.selectTutorialMessagePage(false, 0, CachedResourceArchiveFactory.field_f[RaiderDetailsTooltip.field_d]);
          return true;
        }
        if (IntroSlideshow.field_k != DefaultTextWidgetRenderer.field_s) {
          if (CachedArchiveSource.field_A != DefaultTextWidgetRenderer.field_s) {
            return true;
          }
          var4Lifetime4 = (TutorialMessagePage) null;
          KeyboardInput.selectTutorialMessagePage(false, 0, (TutorialMessagePage) null);
          return true;
        }
        fieldTemp$6 = RaiderDetailsTooltip.field_d - 1;
        RaiderDetailsTooltip.field_d = RaiderDetailsTooltip.field_d - 1;
        if (0 > fieldTemp$6) {
          RaiderDetailsTooltip.field_d = -1 + CachedResourceArchiveFactory.field_f.length;
        }
        KeyboardInput.selectTutorialMessagePage(true, 0, CachedResourceArchiveFactory.field_f[RaiderDetailsTooltip.field_d]);
        return true;
    }

    public static void clearStaticReferences(byte param0) {
        field_c = null;
        field_b = null;
        if (param0 < 81) {
          return;
        }
        field_a = null;
    }

    public final String toString() {
        throw new IllegalStateException();
    }

    static {
        field_a = "This is the active raider.";
        field_c = "<col=FF8000><%0></col> of your raiders were caught and eaten.";
        field_b = new String[]{"<%0> the Warrior", "<%0> the Veteran", "<%0> the Elder", "<%0> the Venerated", "<%0> the Ancient", "<%0> the Immortal"};
    }
}
