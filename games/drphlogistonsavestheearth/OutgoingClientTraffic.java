/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class OutgoingClientTraffic {
    static IndexedSprite[] field_a;
    static EmailValidationError field_e;
    static QuickChatParameterType field_b;
    static int[] field_d;
    static int field_c;
    static IndexedSprite field_f;

    final static void attachKeyboardListeners(int param0, java.awt.Component param1) {
        try {
          param1.setFocusTraversalKeysEnabled(false);
          param1.addKeyListener(KeyboardAndHudState.field_c);
          param1.addFocusListener(KeyboardAndHudState.field_c);
          if (param0 >= -18) {
            field_f = (IndexedSprite) null;
          }
        } catch (RuntimeException runtimeException) {
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) runtimeException), "qj.F(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final static Boolean takeEmailAvailabilityResult(int param0) {
        Boolean var1 = ClientInterfaceState.field_a;
        ClientInterfaceState.field_a = null;
        if (param0 != -11) {
          return (Boolean) null;
        }
        return var1;
    }

    final static void drawMembershipButtonHighlight(boolean param0, int param1, int param2, boolean param3) {
        int var4 = 0;
        DualLinkNode.field_r.draw(param2, param1);
        if (!param0) {
        } else {
          var4 = ModalDialogHost.field_L % DualLinkNode.field_r.field_y * 2;
          if (!(var4 < DualLinkNode.field_r.field_y)) {
            var4 = DualLinkNode.field_r.field_y - var4 + DualLinkNode.field_r.field_y;
          }
          if (var4 < 10) {
            var4 = 10;
          } else {
            if (var4 > -40 + DualLinkNode.field_r.field_y) {
              var4 = DualLinkNode.field_r.field_y - 40;
            }
          }
          RasterHighlightSupport.drawAdditiveSpriteHighlightBand(80, 0, param1, param2, -99, 0, 30, var4, DualLinkNode.field_r);
        }
        if (!param3) {
          OutgoingClientTraffic.flushOutgoingClientPackets(-67, -81);
        }
    }

    final static void flushOutgoingClientPackets(int param0, int param1) {
        try {
          IOException iOException = null;
          Throwable decompiledCaughtException = null;
          if (null != PendingPayloadRequest.field_j && (param0 < 0 ||
            MarkerSliderWidget.field_O == SectorCacheStore.field_d)) {
            if (param1 != 14656) {
              field_b = (QuickChatParameterType) null;
            }
            if (WhirlpoolHasher.field_p.position == 0 &&
              InterfaceThemeAndRosterSupport.correctedCurrentTimeMillis(false) > 10000L + ParticleTrail.field_e) {
              WhirlpoolHasher.field_p.writeCipheredByte(param0, param1 ^ -32408);
            }
            if (WhirlpoolHasher.field_p.position > 0) {
              try {
                PendingPayloadRequest.field_j.queueWrite(WhirlpoolHasher.field_p.position, -30537, WhirlpoolHasher.field_p.payload, 0);
                ParticleTrail.field_e = InterfaceThemeAndRosterSupport.correctedCurrentTimeMillis(false);
              } catch (java.io.IOException decompiledCaughtParameter0) {
                decompiledCaughtException = decompiledCaughtParameter0;
                iOException = (IOException) (Object) decompiledCaughtException;
                ClientSocketSupport.closeClientSocket((byte) 126);
              }
              WhirlpoolHasher.field_p.position = 0;
            }
            return;
          }
          WhirlpoolHasher.field_p.position = 0;
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    public static void clearStaticReferences(byte param0) {
        field_d = null;
        field_b = null;
        field_f = null;
        field_e = null;
        field_a = null;
        int var1 = 105 % ((param0 + 20) / 48);
    }

    final static String repeatCharacter(int param0, char param1, int param2) {
        int var4 = 0;
        int var5 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        char[] var6 = new char[param0];
        char[] var3 = var6;
        if (param2 >= -29) {
          return (String) null;
        }
        for (var4 = 0; var4 < param0; var4++) {
          var6[var4] = param1;
        }
        return new String(var6);
    }

    static {
        field_e = new EmailValidationError();
        field_b = new QuickChatParameterType(7, 0, 1, 1);
        field_c = 0;
    }
}
