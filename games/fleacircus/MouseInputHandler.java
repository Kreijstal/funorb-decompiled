/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MouseInputHandler implements java.awt.event.MouseListener, java.awt.event.MouseMotionListener, java.awt.event.FocusListener {
    static RgbSprite field_e;
    static String field_b;
    static byte[][] field_a;
    static BufferedRandomAccessFile field_c;
    static int[] field_d;

    public static void clearStaticReferences(byte param0) {
        field_a = (byte[][]) null;
        field_e = null;
        field_c = null;
        int var1 = 35 / ((param0 - 30) / 43);
        field_d = null;
        field_b = null;
    }

    final static void writeLevelProgressRequest(int param0, LevelProgressRequest param1, byte param2) {
        BitPacketBuffer var3 = null;
        try {
          var3 = OutgoingPacketState.field_b;
          var3.writeCipheredByte(8, param0);
          if (param2 >= -97) {
            field_e = (RgbSprite) null;
          }
          var3.writeByte(-11, 2);
          var3.writeByte(-11, 0);
          var3.writeByte(-11, param1.field_i);
        } catch (RuntimeException runtimeException) {
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) runtimeException), "rd.C(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    public final void focusGained(java.awt.event.FocusEvent param0) {
    }

    final static void queueLevelProgressUpdate(LevelProgressUpdate param0, int param1, int param2) {
        LoginBufferState.field_d.addLast(false, param0);
        if (param1 < 57) {
          return;
        }
        try {
          LevelProgressRequests.writeLevelProgressUpdate(param2, (byte) 105, param0);
        } catch (RuntimeException runtimeException) {
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) runtimeException), "rd.B(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ')');
        }
    }

    public final void mouseClicked(java.awt.event.MouseEvent param0) {
        try {
          if (param0.isPopupTrigger()) {
            param0.consume();
          }
        } catch (RuntimeException runtimeException) {
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) runtimeException), "rd.mouseClicked(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    public final synchronized void mousePressed(java.awt.event.MouseEvent param0) {
        int var2_int = 0;
        RuntimeException var2 = null;
        RuntimeException stackIn_12_0 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (ChatMessage.field_i != null) {
            NoticeActionState.field_a = 0;
            ClientNoticeContent.field_b = param0.getX();
            CrossfadingMidiPcmStream.field_s = param0.getY();
            CorrectedClock.correctedCurrentTimeMillis((byte) -88);
            if (!javax.swing.SwingUtilities.isRightMouseButton(param0)) {
              CheckboxWidget.field_O = 1;
              StripedProgressWidget.field_J = 1;
            } else {
              CheckboxWidget.field_O = 2;
              StripedProgressWidget.field_J = 2;
            }
            var2_int = param0.getModifiers();
            WeightedLruCache.field_a = true;
            if ((var2_int & 4) != 0) {
            }
            if ((var2_int & 16) == 0) {
            }
            if (0 != (8 & var2_int)) {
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
          stackIn_12_0 = var2;
          stackIn_12_1 = new StringBuilder().append("rd.mousePressed(");
          if (param0 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(')').toString());
        }
    }

    public final synchronized void mouseEntered(java.awt.event.MouseEvent param0) {
        try {
          if (ChatMessage.field_i != null) {
            NoticeActionState.field_a = 0;
            MouseXState.field_a = param0.getX();
            AccountNameAvailabilityValidator.field_p = param0.getY();
            WeightedLruCache.field_a = true;
          }
        } catch (RuntimeException runtimeException) {
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) runtimeException), "rd.mouseEntered(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    public final synchronized void focusLost(java.awt.event.FocusEvent param0) {
        RuntimeException var2 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (ChatMessage.field_i == null) {
            return;
          }
          StripedProgressWidget.field_J = 0;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_6_0 = var2;
          stackIn_6_1 = new StringBuilder().append("rd.focusLost(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    public final synchronized void mouseMoved(java.awt.event.MouseEvent param0) {
        RuntimeException var2 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (ChatMessage.field_i == null) {
            return;
          }
          NoticeActionState.field_a = 0;
          MouseXState.field_a = param0.getX();
          AccountNameAvailabilityValidator.field_p = param0.getY();
          WeightedLruCache.field_a = true;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_6_0 = var2;
          stackIn_6_1 = new StringBuilder().append("rd.mouseMoved(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    public final synchronized void mouseExited(java.awt.event.MouseEvent param0) {
        RuntimeException var2 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (ChatMessage.field_i == null) {
            return;
          }
          NoticeActionState.field_a = 0;
          MouseXState.field_a = -1;
          AccountNameAvailabilityValidator.field_p = -1;
          WeightedLruCache.field_a = true;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_6_0 = var2;
          stackIn_6_1 = new StringBuilder().append("rd.mouseExited(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    public final synchronized void mouseDragged(java.awt.event.MouseEvent param0) {
        try {
          if (null != ChatMessage.field_i) {
            NoticeActionState.field_a = 0;
            MouseXState.field_a = param0.getX();
            AccountNameAvailabilityValidator.field_p = param0.getY();
            WeightedLruCache.field_a = true;
          }
        } catch (RuntimeException runtimeException) {
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) runtimeException), "rd.mouseDragged(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    public final synchronized void mouseReleased(java.awt.event.MouseEvent param0) {
        int var2_int = 0;
        RuntimeException var2 = null;
        RuntimeException stackIn_11_0 = null;
        StringBuilder stackIn_11_1 = null;
        String stackIn_12_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (ChatMessage.field_i != null) {
            NoticeActionState.field_a = 0;
            StripedProgressWidget.field_J = 0;
            WeightedLruCache.field_a = true;
            var2_int = param0.getModifiers();
            if (0 != (4 & var2_int)) {
            }
            if (0 != (8 & var2_int)) {
            }
            if ((16 & var2_int) == 0) {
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
          stackIn_11_0 = var2;
          stackIn_11_1 = new StringBuilder().append("rd.mouseReleased(");
          if (param0 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_11_0), ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(')').toString());
        }
    }

    static {
        field_b = "Creating a Jagex account is simple and free. Your account will remember your progress, highscores and achievements in every game. You can also use it to play some of our multiplayer games - and Jagex's other games!<br><br><col=2164A2>Please note - if you have a RuneScape account, you can click 'Go Back' and use your existing account to log in!</col>";
        field_a = new byte[1000][];
    }
}
