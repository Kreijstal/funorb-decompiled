/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class PendingRankingRequest extends IntrusiveNode {
    int field_i;
    static boolean field_g;
    static boolean field_k;
    static String field_h;
    static int field_j;
    int field_f;

    final static void snapAccountDialogsToRest(byte param0) {
        if (param0 <= -31) {
          if (AccountModalState.field_d != null) {
            AccountModalState.field_d.snapAndPruneDialogs(-113);
          }
          if (AccountDialogAndAgeSupport.field_c != null) {
            AccountDialogAndAgeSupport.field_c.freezeNormalProgressAnimation(1);
          }
          NineSliceFrame.resetTooltipTracking(104);
          return;
        }
    }

    final static int pollArchiveConnectionHandshake(byte param0) {
        try {
          int stackIn_17_0 = 0;
          int stackIn_26_0 = 0;
          int stackIn_30_0 = 0;
          int stackIn_34_0 = 0;
          int stackIn_36_0 = 0;
          Throwable decompiledCaughtException = null;
          int var1_int = 0;
          IOException var1 = null;
          PacketBuffer var2 = null;
          if (param0 > -86) {
            return 21;
          }
          if (AchievementNotification.field_h.field_b >= 4) {
            if (-1 == AchievementNotification.field_h.field_n) {
              return 3;
            }
            if (-2 == AchievementNotification.field_h.field_n) {
              return 4;
            }
            return 1;
          }
          try {
            if (MidiNoteMask.field_j == 0) {
              HuffmanDecoder.field_a = AppletSessionCookieSupport.field_b.requestDirectSocket(DequeWidgetContainer.field_z, 0, MembershipBenefitsScreen.field_c);
              MidiNoteMask.field_j = MidiNoteMask.field_j + 1;
            }
            if (MidiNoteMask.field_j == 1) {
              if (HuffmanDecoder.field_a.status == 2) {
                stackIn_17_0 = ValidationStatusWidget.recordArchiveConnectionFailure(-30179, -1);
                return stackIn_17_0;
              }
              if (1 == HuffmanDecoder.field_a.status) {
                MidiNoteMask.field_j = MidiNoteMask.field_j + 1;
              }
            }
            if (2 == MidiNoteMask.field_j) {
              DraggableWidgetContainer.field_A = new BufferedSocket((java.net.Socket) (HuffmanDecoder.field_a.result), AppletSessionCookieSupport.field_b);
              var2 = new PacketBuffer(13);
              HandshakeAndMouseInputState.writeConnectionHandshakeHeader(20994, TimedIncomingPacket.field_f, SpriteGeometry.field_m, var2, InteractiveWidget.field_x);
              var2.writeByte(15, -49);
              var2.writeInt(FullscreenAndDialogSupport.field_b, -1);
              DraggableWidgetContainer.field_A.queueWrite((byte) 30, var2.payload, 0, 13);
              MidiNoteMask.field_j = MidiNoteMask.field_j + 1;
              GuestPlayState.field_b = 30000L + ClientClockAndIntroState.correctedCurrentTimeMillis(-75);
            }
            if (MidiNoteMask.field_j == 3) {
              if (DraggableWidgetContainer.field_A.availableBytes((byte) 101) > 0) {
                var1_int = DraggableWidgetContainer.field_A.readSingleByte(true);
                if (var1_int != 0) {
                  stackIn_30_0 = ValidationStatusWidget.recordArchiveConnectionFailure(-30179, var1_int);
                  return stackIn_30_0;
                }
                MidiNoteMask.field_j = MidiNoteMask.field_j + 1;
              } else {
                if (ClientClockAndIntroState.correctedCurrentTimeMillis(103) > GuestPlayState.field_b) {
                  stackIn_26_0 = ValidationStatusWidget.recordArchiveConnectionFailure(-30179, -2);
                  return stackIn_26_0;
                }
              }
            }
            if (4 != MidiNoteMask.field_j) {
              stackIn_36_0 = -1;
              return stackIn_36_0;
            }
            AchievementNotification.field_h.attachSocket(DraggableWidgetContainer.field_A, 20, SecondaryNodeDeque.field_a);
            DraggableWidgetContainer.field_A = null;
            HuffmanDecoder.field_a = null;
            MidiNoteMask.field_j = 0;
            stackIn_34_0 = 0;
            return stackIn_34_0;
          } catch (java.io.IOException decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var1 = (IOException) (Object) decompiledCaughtException;
            return ValidationStatusWidget.recordArchiveConnectionFailure(-30179, -3);
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    public static void clearStaticReferences(byte param0) {
        if (param0 >= -117) {
          return;
        }
        field_h = null;
    }

    final static void showAccountRegistrationForm(byte param0) {
        TickSliderPainter.field_j = new AccountRegistrationPanel();
        AchievementNotification.field_j.replaceContent(false, TickSliderPainter.field_j);
        if (param0 >= -65) {
          field_h = (String) null;
        }
    }

    private PendingRankingRequest() throws Throwable {
        throw new Error();
    }

    static {
        field_g = false;
        field_h = "Norb Strength<br><%0>";
        field_k = true;
    }
}
