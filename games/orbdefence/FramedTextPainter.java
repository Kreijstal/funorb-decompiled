/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

class FramedTextPainter extends DefaultTextWidgetRenderer {
    static int field_u;

    public final void paintWidget(int param0, int param1, UiWidget param2, int param3, boolean param4) {
        try {
          if (param4) {
            GameConnectionPhase.drawBeveledWidgetFrame(param2.field_r, param2.field_n + param0, param2.field_s + param1, param2.field_m, param3 ^ 4459);
          }
          super.paintWidget(param0, param1, param2, param3, param4);
        } catch (RuntimeException runtimeException) {
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) runtimeException), "fg.A(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ',' + param4 + ')');
        }
    }

    final static boolean pollGameSocketConnection(boolean param0, int param1) {
        try {
          long dupTemp$0 = 0L;
          int stackIn_13_0 = 0;
          Throwable decompiledCaughtException = null;
          IOException var2 = null;
          BitPacketBuffer var4 = null;
          BitPacketBuffer var5 = null;
          if (null == IndexedSpriteState.field_f) {
            IndexedSpriteState.field_f = PendingServiceRequest.field_i.requestDirectSocket(PasswordTextPainter.field_v, 0, ArchiveProvider.field_e);
          }
          if (IndexedSpriteState.field_f.status == 0) {
            return false;
          }
          dupTemp$0 = ClientClockAndIntroState.correctedCurrentTimeMillis(-85);
          GameSocketState.field_a = dupTemp$0;
          CheckboxWidget.field_L = dupTemp$0;
          if (IndexedSpriteState.field_f.status != 1) {
            ProgressMessageDialog.field_bb = MatchingFieldValidator.field_p;
          } else {
            try {
              GameSocketState.field_d = new BufferedSocket((java.net.Socket) (IndexedSpriteState.field_f.result), PendingServiceRequest.field_i);
              var4 = NetworkArchiveRequest.field_t;
              var5 = var4;
              GameOutputPacketState.field_b.position = 0;
              stackIn_13_0 = (param0) ? -2 : -1;
              AppletSessionCookieSupport.field_c = stackIn_13_0;
              GameReadinessSupport.field_b = stackIn_13_0;
              GamePacketAndEffectsSupport.field_d = stackIn_13_0;
              ProgressMessageDialog.field_bb = ModalDialogHost.field_E;
              var5.position = 0;
              HandshakeAndMouseInputState.writeConnectionHandshakeHeader(20994, ChatAndAccountNameSupport.field_a, SocialContactEntry.field_eb, GameOutputPacketState.field_b, LogoRotationSupport.field_a);
              ClientNetworkPump.flushOutgoingGamePackets(-1, -1);
            } catch (java.io.IOException decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var2 = (IOException) (Object) decompiledCaughtException;
              ProgressMessageDialog.field_bb = MatchingFieldValidator.field_p;
              if (param1 > -14) {
                return true;
              }
              IndexedSpriteState.field_f = null;
              return true;
            }
          }
          if (param1 > -14) {
            return true;
          }
          IndexedSpriteState.field_f = null;
          return true;
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final static void initializeGameAudioOutputs(int param0, int param1, int param2, java.awt.Component param3, PlatformTaskDispatcher param4, boolean param5, MidiPcmStream param6, boolean param7) {
        try {
          AudioOutput.configureAudio(param2, param7, 10);
          NetworkArchiveRequest.field_w = AudioOutput.createOutput(param4, param3, 0, param0);
          ActiveDefenceRunState.field_b = AudioOutput.createOutput(param4, param3, 1, param1);
          PendingBinarySubmission.field_f = new PcmStreamMixer();
          LabeledWidgetContainer.field_H = param1 * 1000 / param2;
          ActiveDefenceRunState.field_b.setRootStream(PendingBinarySubmission.field_f);
          MenuSelectionInput.field_c = param6;
          MenuSelectionInput.field_c.setMasterVolume(ImageProducerRasterBuffer.field_g, 106);
          if (!param5) {
            field_u = -24;
          }
          NetworkArchiveRequest.field_w.setRootStream(MenuSelectionInput.field_c);
        } catch (RuntimeException runtimeException) {
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) runtimeException), "fg.BA(" + param0 + ',' + param1 + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ',' + (param4 != null ? "{...}" : "null") + ',' + param5 + ',' + (param6 != null ? "{...}" : "null") + ',' + param7 + ')');
        }
    }

    final static void detachKeyboardListeners(byte param0, java.awt.Component param1) {
        try {
          param1.removeKeyListener(ArchiveLoadStage.field_b);
          param1.removeFocusListener(ArchiveLoadStage.field_b);
          EmailFormatValidator.field_p = -1;
          if (param0 != 51) {
            MidiPcmStream var3 = (MidiPcmStream) null;
            FramedTextPainter.initializeGameAudioOutputs(127, -79, -7, (java.awt.Component) null, (PlatformTaskDispatcher) null, false, (MidiPcmStream) null, false);
          }
        } catch (RuntimeException runtimeException) {
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) runtimeException), "fg.W(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final static void updateTooltipState(int param0, String param1) {
        int stackIn_17_0 = 0;
        RuntimeException stackIn_42_0 = null;
        StringBuilder stackIn_42_1 = null;
        String stackIn_43_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        var3 = OrbDefence.field_D ? 1 : 0;
        try {
          AccountInterfaceSupport.field_g = AccountInterfaceSupport.field_g + 1;
          if (MenuPageState.field_e == -1 &&
            SharedInterfaceResources.field_a == -1) {
            MenuPageState.field_e = AccountNameAndSpriteSupport.field_a;
            SharedInterfaceResources.field_a = DiskCacheWorker.field_d;
          }
          boolean decompiledFrameRemainder0 = true;
          if (param1 != null) {
            decompiledFrameRemainder0 = !(param1.equals(GamePacketAndEffectsSupport.field_c));
          } else {
            decompiledFrameRemainder0 = (GamePacketAndEffectsSupport.field_c == null);
          }
          if (decompiledFrameRemainder0) {
            if (!AccountModalState.field_e) {
              if (AccountInterfaceSupport.field_g >= MouseInputListener.field_b) {
                stackIn_17_0 = (MouseInputListener.field_b + RememberedLoginMethod.field_i > AccountInterfaceSupport.field_g) ? 1 : 0;
              } else {
                stackIn_17_0 = 0;
              }
            } else {
              stackIn_17_0 = 0;
            }
            var2_int = stackIn_17_0;
            if (param1 == null) {
              AccountInterfaceSupport.field_g = 0;
            } else {
              if (AccountModalState.field_e) {
                AccountInterfaceSupport.field_g = MouseInputListener.field_b;
              } else {
                if (var2_int == 0) {
                  AccountInterfaceSupport.field_g = 0;
                } else {
                  AccountInterfaceSupport.field_g = MouseInputListener.field_b;
                }
              }
            }
            GameOutputPacketState.field_c = MenuPageState.field_e;
            if (param1 == null) {
              if (var2_int != 0) {
                AccountModalState.field_e = true;
              }
            } else {
              AccountModalState.field_e = false;
            }
            WidgetTooltipState.field_ab = SharedInterfaceResources.field_a;
          }
          if (!AccountModalState.field_e &&
            MouseInputListener.field_b > AccountInterfaceSupport.field_g &&
            DefenceTileMap.field_d) {
            AccountInterfaceSupport.field_g = 0;
            WidgetTooltipState.field_ab = SharedInterfaceResources.field_a;
            GameOutputPacketState.field_c = MenuPageState.field_e;
          }
          GamePacketAndEffectsSupport.field_c = param1;
          SharedInterfaceResources.field_a = -1;
          MenuPageState.field_e = -1;
          if (AccountModalState.field_e &&
            ValidationStatusIcon.field_H == AccountInterfaceSupport.field_g) {
            AccountInterfaceSupport.field_g = 0;
            AccountModalState.field_e = false;
          }
          if (param0 > 53) {
            return;
          }
          field_u = -91;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_42_0 = var2;
          stackIn_42_1 = new StringBuilder().append("fg.AA(").append(param0).append(',');
          if (param1 == null) {
            stackIn_43_2 = "null";
          } else {
            stackIn_43_2 = "{...}";
          }
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) stackIn_42_0), ((StringBuilder) (Object) stackIn_42_1).append(stackIn_43_2).append(')').toString());
        }
    }

    final static void drawModalOverlay(byte param0, boolean param1) {
        CrossfadingMidiPcmStream.drawAccountDialogBackdrop(param1, true, true);
        if (param0 < 58) {
          field_u = -67;
        }
    }

    final static void compactFaceDepthBuckets(byte param0) {
        int var2 = 0;
        int var1_int = 0;
        int var3 = 0;
        int var4 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        var4 = OrbDefence.field_D ? 1 : 0;
        try {
          var1_int = LoginFormAndWidgetSupport.field_a[0];
          if (param0 != 88) {
            return;
          }
          for (var2 = 1; LoginFormAndWidgetSupport.field_a.length > var2; var2++) {
            var3 = LoginFormAndWidgetSupport.field_a[var2];
            ArrayBlockSupport.copyIntRange(TextLayout.field_g, var2 << 4, TextLayout.field_g, var1_int, var3);
            var1_int = var1_int + var3;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) var1), "fg.DA(" + param0 + ')');
        }
    }

    FramedTextPainter(int param0) {
        this(SharedInterfaceResources.field_f, param0);
    }

    FramedTextPainter(BitmapFont param0, int param1) {
        super(param0, 4, 2, 2, 2, param1, -1, 0, 1, param0.field_H, -1, 2147483647, false);
    }

    static {
        field_u = 0;
    }

    /* Full JVM integer arguments; original narrow signature preserved. */
    final static void drawModalOverlayWithIntGuard(int param0, boolean param1) {
        CrossfadingMidiPcmStream.drawAccountDialogBackdrop(param1, true, true);
        if (param0 < 58) {
          field_u = -67;
        }
    }
}
