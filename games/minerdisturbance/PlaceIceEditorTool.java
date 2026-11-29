/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class PlaceIceEditorTool implements MineEditorAction {
    static MenuSelectionInput field_a;
    static IndexedSprite field_c;
    static String field_f;
    static int field_b;
    static String field_d;
    static int field_e;

    public final String getEditorActionLabel(byte param0) {
        int var2 = 1 % ((param0 + 33) / 62);
        return "Make Rock Ice";
    }

    final static void ensureRankingWorkspace(int param0, int param1, int param2) {
        if (null == CheckboxWidget.field_I ||
          !(CheckboxWidget.field_I.length >= param0)) {
          CheckboxWidget.field_I = new int[param0 * 2];
        }
        if (null == IntrusiveNode.field_h) {
          IntrusiveNode.field_h = new int[2 * param0];
          if (ContentTransitionDialog.field_db == null ||
            !(ContentTransitionDialog.field_db.length >= param0)) {
            ContentTransitionDialog.field_db = new int[2 * param0];
          }
          if (null == ClientPlatformState.field_c ||
            !(ClientPlatformState.field_c.length >= param0)) {
            ClientPlatformState.field_c = new int[2 * param0];
          }
          if (null == ToggleEndGameScreenAction.field_a) {
            ToggleEndGameScreenAction.field_a = new int[2 * param0];
            if (ModalDialog.field_L == null ||
              !(param0 <= ModalDialog.field_L.length)) {
              ModalDialog.field_L = new int[param0 * 2];
            }
            if (BoundedRandomAccessFile.field_a == null ||
              !(param0 + param2 <= BoundedRandomAccessFile.field_a.length)) {
              BoundedRandomAccessFile.field_a = new int[2 * (param0 + param2)];
            }
            if (null == ProgressMessageDialog.field_ub ||
              !(param0 <= ProgressMessageDialog.field_ub.length)) {
              ProgressMessageDialog.field_ub = new boolean[2 * param0];
            }
          } else {
            if (ToggleEndGameScreenAction.field_a.length < param0) {
              ToggleEndGameScreenAction.field_a = new int[2 * param0];
              if (ModalDialog.field_L == null ||
                !(param0 <= ModalDialog.field_L.length)) {
                ModalDialog.field_L = new int[param0 * 2];
              }
              if (BoundedRandomAccessFile.field_a == null ||
                !(param0 + param2 <= BoundedRandomAccessFile.field_a.length)) {
                BoundedRandomAccessFile.field_a = new int[2 * (param0 + param2)];
              }
              if (null == ProgressMessageDialog.field_ub ||
                !(param0 <= ProgressMessageDialog.field_ub.length)) {
                ProgressMessageDialog.field_ub = new boolean[2 * param0];
              }
            } else {
              if (ModalDialog.field_L == null) {
                ModalDialog.field_L = new int[param0 * 2];
                if (BoundedRandomAccessFile.field_a == null ||
                  !(param0 + param2 <= BoundedRandomAccessFile.field_a.length)) {
                  BoundedRandomAccessFile.field_a = new int[2 * (param0 + param2)];
                }
                if (null == ProgressMessageDialog.field_ub ||
                  !(param0 <= ProgressMessageDialog.field_ub.length)) {
                  ProgressMessageDialog.field_ub = new boolean[2 * param0];
                }
              } else {
                if (param0 > ModalDialog.field_L.length) {
                  ModalDialog.field_L = new int[param0 * 2];
                  if (BoundedRandomAccessFile.field_a == null ||
                    !(param0 + param2 <= BoundedRandomAccessFile.field_a.length)) {
                    BoundedRandomAccessFile.field_a = new int[2 * (param0 + param2)];
                  }
                  if (null == ProgressMessageDialog.field_ub ||
                    !(param0 <= ProgressMessageDialog.field_ub.length)) {
                    ProgressMessageDialog.field_ub = new boolean[2 * param0];
                  }
                } else {
                  if (BoundedRandomAccessFile.field_a == null ||
                    !(param0 + param2 <= BoundedRandomAccessFile.field_a.length)) {
                    BoundedRandomAccessFile.field_a = new int[2 * (param0 + param2)];
                  }
                  if (null == ProgressMessageDialog.field_ub) {
                    ProgressMessageDialog.field_ub = new boolean[2 * param0];
                  } else {
                    if (param0 > ProgressMessageDialog.field_ub.length) {
                      ProgressMessageDialog.field_ub = new boolean[2 * param0];
                    }
                  }
                }
              }
            }
          }
        } else {
          if (param0 > IntrusiveNode.field_h.length) {
            IntrusiveNode.field_h = new int[2 * param0];
            if (ContentTransitionDialog.field_db == null ||
              !(ContentTransitionDialog.field_db.length >= param0)) {
              ContentTransitionDialog.field_db = new int[2 * param0];
            }
            if (null == ClientPlatformState.field_c ||
              !(ClientPlatformState.field_c.length >= param0)) {
              ClientPlatformState.field_c = new int[2 * param0];
            }
            if (null == ToggleEndGameScreenAction.field_a) {
              ToggleEndGameScreenAction.field_a = new int[2 * param0];
              if (ModalDialog.field_L == null ||
                !(param0 <= ModalDialog.field_L.length)) {
                ModalDialog.field_L = new int[param0 * 2];
              }
              if (BoundedRandomAccessFile.field_a == null ||
                !(param0 + param2 <= BoundedRandomAccessFile.field_a.length)) {
                BoundedRandomAccessFile.field_a = new int[2 * (param0 + param2)];
              }
              if (null == ProgressMessageDialog.field_ub ||
                !(param0 <= ProgressMessageDialog.field_ub.length)) {
                ProgressMessageDialog.field_ub = new boolean[2 * param0];
              }
            } else {
              if (ToggleEndGameScreenAction.field_a.length < param0) {
                ToggleEndGameScreenAction.field_a = new int[2 * param0];
                if (ModalDialog.field_L == null ||
                  !(param0 <= ModalDialog.field_L.length)) {
                  ModalDialog.field_L = new int[param0 * 2];
                }
                if (BoundedRandomAccessFile.field_a == null ||
                  !(param0 + param2 <= BoundedRandomAccessFile.field_a.length)) {
                  BoundedRandomAccessFile.field_a = new int[2 * (param0 + param2)];
                }
                if (null == ProgressMessageDialog.field_ub ||
                  !(param0 <= ProgressMessageDialog.field_ub.length)) {
                  ProgressMessageDialog.field_ub = new boolean[2 * param0];
                }
              } else {
                if (ModalDialog.field_L == null) {
                  ModalDialog.field_L = new int[param0 * 2];
                  if (BoundedRandomAccessFile.field_a == null ||
                    !(param0 + param2 <= BoundedRandomAccessFile.field_a.length)) {
                    BoundedRandomAccessFile.field_a = new int[2 * (param0 + param2)];
                  }
                  if (null == ProgressMessageDialog.field_ub ||
                    !(param0 <= ProgressMessageDialog.field_ub.length)) {
                    ProgressMessageDialog.field_ub = new boolean[2 * param0];
                  }
                } else {
                  if (param0 > ModalDialog.field_L.length) {
                    ModalDialog.field_L = new int[param0 * 2];
                    if (BoundedRandomAccessFile.field_a == null ||
                      !(param0 + param2 <= BoundedRandomAccessFile.field_a.length)) {
                      BoundedRandomAccessFile.field_a = new int[2 * (param0 + param2)];
                    }
                    if (null == ProgressMessageDialog.field_ub ||
                      !(param0 <= ProgressMessageDialog.field_ub.length)) {
                      ProgressMessageDialog.field_ub = new boolean[2 * param0];
                    }
                  } else {
                    if (BoundedRandomAccessFile.field_a == null ||
                      !(param0 + param2 <= BoundedRandomAccessFile.field_a.length)) {
                      BoundedRandomAccessFile.field_a = new int[2 * (param0 + param2)];
                    }
                    if (null == ProgressMessageDialog.field_ub) {
                      ProgressMessageDialog.field_ub = new boolean[2 * param0];
                    } else {
                      if (param0 > ProgressMessageDialog.field_ub.length) {
                        ProgressMessageDialog.field_ub = new boolean[2 * param0];
                      }
                    }
                  }
                }
              }
            }
          } else {
            if (ContentTransitionDialog.field_db == null ||
              !(ContentTransitionDialog.field_db.length >= param0)) {
              ContentTransitionDialog.field_db = new int[2 * param0];
            }
            if (null == ClientPlatformState.field_c ||
              !(ClientPlatformState.field_c.length >= param0)) {
              ClientPlatformState.field_c = new int[2 * param0];
            }
            if (null == ToggleEndGameScreenAction.field_a) {
              ToggleEndGameScreenAction.field_a = new int[2 * param0];
              if (ModalDialog.field_L == null ||
                !(param0 <= ModalDialog.field_L.length)) {
                ModalDialog.field_L = new int[param0 * 2];
              }
              if (BoundedRandomAccessFile.field_a == null ||
                !(param0 + param2 <= BoundedRandomAccessFile.field_a.length)) {
                BoundedRandomAccessFile.field_a = new int[2 * (param0 + param2)];
              }
              if (null == ProgressMessageDialog.field_ub) {
                ProgressMessageDialog.field_ub = new boolean[2 * param0];
              } else {
                if (param0 > ProgressMessageDialog.field_ub.length) {
                  ProgressMessageDialog.field_ub = new boolean[2 * param0];
                }
              }
            } else {
              if (ToggleEndGameScreenAction.field_a.length < param0) {
                ToggleEndGameScreenAction.field_a = new int[2 * param0];
                if (ModalDialog.field_L == null ||
                  !(param0 <= ModalDialog.field_L.length)) {
                  ModalDialog.field_L = new int[param0 * 2];
                }
                if (BoundedRandomAccessFile.field_a == null ||
                  !(param0 + param2 <= BoundedRandomAccessFile.field_a.length)) {
                  BoundedRandomAccessFile.field_a = new int[2 * (param0 + param2)];
                }
                if (null == ProgressMessageDialog.field_ub ||
                  !(param0 <= ProgressMessageDialog.field_ub.length)) {
                  ProgressMessageDialog.field_ub = new boolean[2 * param0];
                }
              } else {
                if (ModalDialog.field_L == null) {
                  ModalDialog.field_L = new int[param0 * 2];
                  if (BoundedRandomAccessFile.field_a == null ||
                    !(param0 + param2 <= BoundedRandomAccessFile.field_a.length)) {
                    BoundedRandomAccessFile.field_a = new int[2 * (param0 + param2)];
                  }
                } else {
                  if (param0 <= ModalDialog.field_L.length) {
                    if (BoundedRandomAccessFile.field_a == null ||
                      !(param0 + param2 <= BoundedRandomAccessFile.field_a.length)) {
                      BoundedRandomAccessFile.field_a = new int[2 * (param0 + param2)];
                    }
                  } else {
                    ModalDialog.field_L = new int[param0 * 2];
                    if (BoundedRandomAccessFile.field_a == null ||
                      !(param0 + param2 <= BoundedRandomAccessFile.field_a.length)) {
                      BoundedRandomAccessFile.field_a = new int[2 * (param0 + param2)];
                    }
                  }
                }
                if (null == ProgressMessageDialog.field_ub) {
                  ProgressMessageDialog.field_ub = new boolean[2 * param0];
                } else {
                  if (param0 > ProgressMessageDialog.field_ub.length) {
                    ProgressMessageDialog.field_ub = new boolean[2 * param0];
                  }
                }
              }
            }
          }
        }
        SecondaryNodeDequeIterator.field_d = 2147483647;
        MineAchievementDescriptions.field_c = 0;
        AccountRequestState.field_g = -2147483648;
        AccountStatusText.field_e = 2147483647;
        if (param1 != 11760) {
          return;
        }
        PlaceBonesEditorTool.field_c = -2147483648;
    }

    final static void increaseSoundEffectVolume(int param0) {
        int var1 = 0;
        if (EmailLoginCredentials.field_f < 224) {
          var1 = EmailLoginCredentials.field_f % 32;
          DraggableWidgetContainer.setSoundEffectVolume(param0 - 181, 32 + EmailLoginCredentials.field_f - var1);
          if (param0 != 60) {
            PlaceIceEditorTool.ensureRankingWorkspace(-31, -49, 109);
            return;
          }
          return;
        }
        DraggableWidgetContainer.setSoundEffectVolume(-121, 256);
        if (param0 != 60) {
          PlaceIceEditorTool.ensureRankingWorkspace(-31, -49, 109);
          return;
        }
    }

    final static void drawKeyboardShortcutOverlay(byte param0) {
        RuntimeException decompiledCaughtException = null;
        int var1_int = 0;
        RuntimeException var1 = null;
        int var2 = 0;
        int var3 = 0;
        int var4 = 0;
        MineEditorShortcut var5 = null;
        Object var6 = null;
        int var7 = 0;
        int var8 = 0;
        var8 = MinerDisturbance.field_ab;
        try {
          if (!DelimitedTextRecord.field_o) {
            return;
          }
          if (param0 != -17) {
            field_d = (String) null;
          }
          SoftwareRasterizer.fillRectangleAlpha(40, 40, 560, 400, 1, 164);
          SoftwareRasterizer.drawRectangleOutline(40, 40, 560, 400, 16777215);
          var1_int = 16;
          var2 = 60;
          var3 = 60;
          TintedButtonRenderer.field_A.drawString("Press 'H' to close this screen", var3, var2, 16777215, -1);
          var2 = var2 + var1_int;
          var4 = var2;
          var5 = (MineEditorShortcut) (ClientSoundAndShortcutSupport.field_b.beginForward(80));
          while (var5 != null) {
            var7 = var5.field_q;
            if (var7 == 2) {
              var6 = "F" + var5.field_w + "+ALT";
            } else {
              if (1 == var7) {
                var6 = "F" + var5.field_w + "+CTRL";
              } else {
                if (var7 == 3) {
                  var6 = "F" + var5.field_w + "+CTRL+ALT";
                } else {
                  if (0 != var7) {
                    var6 = null;
                  } else {
                    var6 = "F" + var5.field_w;
                  }
                }
              }
            }
            SoftwareRasterizer.fillRectangleAlpha(-10 + var3, -10 + var2, 50, 20 + var1_int, 65330, 120);
            TintedButtonRenderer.field_A.drawParagraph((String) (var6), -10 + var3, var2 - 10, 50, var1_int + 20, 16777215, 5592405, 1, 1, 0);
            TintedButtonRenderer.field_A.drawParagraph(var5.field_n, var3 - 10 + 60, var2 - 10, 140, var1_int + 20, 16777215, -1, 0, 1, 0);
            var2 = var2 + (var1_int + 24);
            if (var2 > 420) {
              var3 += 220;
              var2 = var4;
            }
            var5 = (MineEditorShortcut) (ClientSoundAndShortcutSupport.field_b.nextForward((byte) 56));
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) var1), "pn.E(" + param0 + ')');
        }
    }

    public static void clearRankingAndMenuReferences(int param0) {
        field_d = null;
        field_c = null;
        field_a = null;
        field_f = null;
        if (param0 != 16777215) {
          PlaceIceEditorTool.ensureRankingWorkspace(-105, -121, -58);
        }
    }

    public final void activateEditorAction(boolean param0) {
        if (param0) {
          field_c = (IndexedSprite) null;
          PlaceGoldOreEditorTool.field_a = 2;
          SecondaryNodeDequeIterator.field_a = 3;
          return;
        }
        PlaceGoldOreEditorTool.field_a = 2;
        SecondaryNodeDequeIterator.field_a = 3;
    }

    static {
        field_f = "Connection restored.";
        field_a = new MenuSelectionInput(1);
        field_d = "Unfortunately your configuration doesn't support fullscreen mode. You could try restarting your browser and using the signed applet.";
    }
}
