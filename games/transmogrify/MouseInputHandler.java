/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MouseInputHandler implements java.awt.event.MouseListener, java.awt.event.MouseMotionListener, java.awt.event.FocusListener {
    static WordLanguage field_c;
    static PlatformTaskDispatcher field_a;
    static int field_d;
    static String field_b;

    public final void focusGained(java.awt.event.FocusEvent param0) {
    }

    public final void mouseClicked(java.awt.event.MouseEvent param0) {
        RuntimeException var2 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (!param0.isPopupTrigger()) {
            return;
          }
          param0.consume();
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_6_0 = var2;
          stackIn_6_1 = new StringBuilder().append("qi.mouseClicked(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    public final synchronized void mouseExited(java.awt.event.MouseEvent param0) {
        try {
          if (ClientConnectionState.field_e != null) {
            BufferedSocket.field_l = 0;
            AccountNameValidationResult.field_g = -1;
            AccountServiceResult.field_i = -1;
            AccountNameAvailabilityValidator.field_j = true;
          }
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) runtimeException), "qi.mouseExited(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    public final synchronized void focusLost(java.awt.event.FocusEvent param0) {
        RuntimeException var2 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (null == ClientConnectionState.field_e) {
            return;
          }
          MatchingFieldValidator.field_k = 0;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_6_0 = var2;
          stackIn_6_1 = new StringBuilder().append("qi.focusLost(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    public final synchronized void mousePressed(java.awt.event.MouseEvent param0) {
        int var2_int = 0;
        RuntimeException var2 = null;
        RuntimeException stackIn_13_0 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (null != ClientConnectionState.field_e) {
            BufferedSocket.field_l = 0;
            NameSuggestionsPanel.field_w = param0.getX();
            StartupLogoAndLoginPreferences.field_b = param0.getY();
            ClientClockAndArchiveSupport.correctedCurrentTimeMillis(0);
            if (javax.swing.SwingUtilities.isRightMouseButton(param0)) {
              WordDictionary.field_b = 2;
              MatchingFieldValidator.field_k = 2;
            } else {
              WordDictionary.field_b = 1;
              MatchingFieldValidator.field_k = 1;
            }
            var2_int = param0.getModifiers();
            if (0 == (var2_int & 8)) {
            }
            if ((16 & var2_int) != 0) {
            }
            AccountNameAvailabilityValidator.field_j = true;
            if ((var2_int & 4) == 0) {
            }
          }
          if (!param0.isPopupTrigger()) {
            return;
          }
          param0.consume();
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_13_0 = var2;
          stackIn_13_1 = new StringBuilder().append("qi.mousePressed(");
          if (param0 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(')').toString());
        }
    }

    public final synchronized void mouseMoved(java.awt.event.MouseEvent param0) {
        try {
          if (ClientConnectionState.field_e != null) {
            BufferedSocket.field_l = 0;
            AccountNameValidationResult.field_g = param0.getX();
            AccountServiceResult.field_i = param0.getY();
            AccountNameAvailabilityValidator.field_j = true;
          }
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) runtimeException), "qi.mouseMoved(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    public final synchronized void mouseDragged(java.awt.event.MouseEvent param0) {
        try {
          if (null != ClientConnectionState.field_e) {
            BufferedSocket.field_l = 0;
            AccountNameValidationResult.field_g = param0.getX();
            AccountServiceResult.field_i = param0.getY();
            AccountNameAvailabilityValidator.field_j = true;
          }
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) runtimeException), "qi.mouseDragged(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    public final synchronized void mouseEntered(java.awt.event.MouseEvent param0) {
        RuntimeException var2 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (null == ClientConnectionState.field_e) {
            return;
          }
          BufferedSocket.field_l = 0;
          AccountNameValidationResult.field_g = param0.getX();
          AccountServiceResult.field_i = param0.getY();
          AccountNameAvailabilityValidator.field_j = true;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_6_0 = var2;
          stackIn_6_1 = new StringBuilder().append("qi.mouseEntered(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    public final synchronized void mouseReleased(java.awt.event.MouseEvent param0) {
        int var2_int = 0;
        RuntimeException var2 = null;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (null != ClientConnectionState.field_e) {
            BufferedSocket.field_l = 0;
            MatchingFieldValidator.field_k = 0;
            AccountNameAvailabilityValidator.field_j = true;
            var2_int = param0.getModifiers();
            if ((var2_int & 8) == 0) {
            }
            if ((4 & var2_int) == 0) {
            }
            if ((16 & var2_int) != 0) {
            }
          }
          if (!param0.isPopupTrigger()) {
            return;
          }
          param0.consume();
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_10_0 = var2;
          stackIn_10_1 = new StringBuilder().append("qi.mouseReleased(");
          if (param0 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(')').toString());
        }
    }

    final static void dropDraggedTileOnRack(byte param0) {
        int stackIn_34_0 = 0;
        RuntimeException decompiledCaughtException = null;
        Object var1 = null;
        int var2 = 0;
        int var3 = 0;
        LetterTile var4 = null;
        int var4_int = 0;
        int var5 = 0;
        int var3Lifetime1;
        int var4_intLifetime1;
        var5 = Transmogrify.field_A ? 1 : 0;
        try {
          var1 = null;
          if (null == SoundPlaybackNode.submissionRack.tiles[11] &&
            PacketBuffer.field_j >= 34 &&
            PacketBuffer.field_j < 34 + AccountRegistrationPanel.field_K.field_n * 12 &&
            SecondaryLinkDeque.field_a >= 114 &&
            AccountRegistrationPanel.field_K.field_m + 114 > SecondaryLinkDeque.field_a) {
            var1 = SoundPlaybackNode.submissionRack;
            var2 = (-34 + PacketBuffer.field_j) / AccountRegistrationPanel.field_K.field_n;
          } else {
            var2 = (PacketBuffer.field_j - 34) / AccountRegistrationPanel.field_K.field_n;
            if (var2 >= 0 &&
              var2 < 12 &&
              DialogTransitionState.carryoverRack.tiles[var2] == null &&
              SecondaryLinkDeque.field_a >= 190 &&
              SecondaryLinkDeque.field_a < 190 + AccountRegistrationPanel.field_K.field_m) {
              var1 = DialogTransitionState.carryoverRack;
            } else {
              var2 = (-161 + PacketBuffer.field_j) / AccountRegistrationPanel.field_K.field_n;
              if (var2 >= 0 &&
                var2 < 8 &&
                null == MusicPatch.newRack.tiles[var2] &&
                SecondaryLinkDeque.field_a >= 247 &&
                AccountRegistrationPanel.field_K.field_m + 247 > SecondaryLinkDeque.field_a) {
                var1 = MusicPatch.newRack;
              } else {
                var2 = -1;
              }
            }
          }
          if (param0 <= 44) {
            return;
          }
          boolean decompiledFrameRemainder0 = true;
          boolean decompiledFrameCompleted1 = true;
          boolean decompiledFrameCompleted0 = true;
          if (SoundPlaybackNode.submissionRack == var1) {
            while (0 < var2) {
              if (SoundPlaybackNode.submissionRack.tiles[-1 + var2] == null) {
                var2--;
                continue;
              }
              break;
            }
            if (SoundPlaybackNode.submissionRack == GameSessionSummary.field_d.rack &&
              null == SoundPlaybackNode.submissionRack.tiles[var2]) {
              var2--;
            }
            if (GameSessionSummary.field_d.rack == SoundPlaybackNode.submissionRack) {
              stackIn_34_0 = GameSessionSummary.field_d.slot;
            } else {
              stackIn_34_0 = 12;
            }
            var3 = stackIn_34_0;
            if (var3 > var2) {
              for (var4_int = var3 - 1; var2 <= var4_int; var4_int--) {
                if (SoundPlaybackNode.submissionRack.tiles[var4_int] != null) {
                  SoundPlaybackNode.submissionRack.tiles[var4_int].moveToRack(var4_int + 1, 28, SoundPlaybackNode.submissionRack);
                }
              }
              GameSessionSummary.field_d.moveToRack(var2, 28, SoundPlaybackNode.submissionRack);
            } else {
              for (var4_intLifetime1 = 1 + var3; var2 >= var4_intLifetime1; var4_intLifetime1++) {
                if (null != SoundPlaybackNode.submissionRack.tiles[var4_intLifetime1]) {
                  SoundPlaybackNode.submissionRack.tiles[var4_intLifetime1].moveToRack(-1 + var4_intLifetime1, 28, SoundPlaybackNode.submissionRack);
                }
              }
              GameSessionSummary.field_d.moveToRack(var2, 28, SoundPlaybackNode.submissionRack);
            }
            decompiledFrameRemainder0 = false;
          }
          else {
            if (var1 != null) {
              if (GameSessionSummary.field_d.rack == SoundPlaybackNode.submissionRack) {
                var3Lifetime1 = GameSessionSummary.field_d.slot + 1;
                while (12 > var3Lifetime1) {
                  if (SoundPlaybackNode.submissionRack.tiles[var3Lifetime1] != null) {
                    SoundPlaybackNode.submissionRack.tiles[var3Lifetime1].moveToRack(-1 + var3Lifetime1, 28, SoundPlaybackNode.submissionRack);
                    var3Lifetime1++;
                    continue;
                  }
                  GameSessionSummary.field_d.moveToRack(var2, 28, (TileRack) (var1));
                  decompiledFrameCompleted1 = false;
                  break;
                }
              }
              if (decompiledFrameCompleted1) {
                GameSessionSummary.field_d.moveToRack(var2, 28, (TileRack) (var1));
              }
            } else {
              if (GameSessionSummary.field_d.rack == SoundPlaybackNode.submissionRack) {
                for (var3Lifetime1 = 0; var3Lifetime1 < 12; var3Lifetime1++) {
                  var4 = SoundPlaybackNode.submissionRack.tiles[var3Lifetime1];
                  if (var4 == null) {
                    decompiledFrameCompleted0 = false;
                    break;
                  }
                  var4.moveToRack(var4.slot, 28, var4.rack);
                }
                decompiledFrameRemainder0 = !(decompiledFrameCompleted0);
              }
              if ((decompiledFrameRemainder0) &&
                (decompiledFrameCompleted0)) {
                GameSessionSummary.field_d.moveToRack(GameSessionSummary.field_d.slot, 28, GameSessionSummary.field_d.rack);
              }
            }
          }
          GameSessionSummary.field_d = null;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw ClientExceptionFactory.wrapClientException((Throwable) (var1), "qi.A(" + param0 + ')');
        }
    }

    public static void clearStaticReferences(int param0) {
        int var1 = 1 / ((-44 - param0) / 56);
        field_b = null;
        field_a = null;
        field_c = null;
    }

    static {
        field_d = -1;
        field_b = "Fullscreen play is an option available to subscribing members only. For more details see the website.";
    }
}
