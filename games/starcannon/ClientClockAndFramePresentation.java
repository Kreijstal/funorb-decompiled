/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ClientClockAndFramePresentation {
    static AccountCreationPhaseAndText field_b;
    static PacketBuffer field_a;

    final synchronized static long correctedCurrentTimeMillis(int param0) {
        long var1 = System.currentTimeMillis();
        if (!(GuestPlayConfirmationForm.field_C <= var1)) {
          IterableNodeHashTable.field_d = IterableNodeHashTable.field_d + (-var1 + GuestPlayConfirmationForm.field_C);
        }
        if (param0 >= 55) {
          GuestPlayConfirmationForm.field_C = var1;
          return var1 + IterableNodeHashTable.field_d;
        }
        ClientClockAndFramePresentation.correctedCurrentTimeMillis(1);
        GuestPlayConfirmationForm.field_C = var1;
        return var1 + IterableNodeHashTable.field_d;
    }

    public static void clearStaticReferences(int param0) {
        field_a = null;
        if (param0 >= -54) {
          field_a = (PacketBuffer) null;
          field_b = null;
          return;
        }
        field_b = null;
    }

    final static void drawRasterToCanvas(java.awt.Canvas param0, int param1, int param2, int param3) {
        java.awt.Graphics var4 = null;
        Exception var4_ref = null;
        RuntimeException var4_ref2 = null;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        Throwable decompiledCaughtException = null;
        try {
          if (param3 != -23466) {
            return;
          }
          try {
            var4 = param0.getGraphics();
            DisplayNameSelectionPanel.field_y.drawImage(param2, param1, var4, 19291);
            var4.dispose();
            return;
          } catch (java.lang.Exception decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var4_ref = (Exception) (Object) decompiledCaughtException;
            param0.repaint();
            return;
          }
        } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
          decompiledCaughtException = decompiledCaughtParameter1;
          var4_ref2 = (RuntimeException) (Object) decompiledCaughtException;
          stackIn_8_0 = var4_ref2;
          stackIn_8_1 = new StringBuilder().append("dd.B(");
          if (param0 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    final static boolean isActiveAppletStartupMarked(byte param0) {
        if (param0 <= 25) {
          ClientClockAndFramePresentation.isActiveAppletStartupMarked((byte) 121);
          return AccountSessionAndAchievementIconState.isAppletStartupMarkerSet(DelayedPacketAndLoginHelpers.getActiveApplet(116), true);
        }
        return AccountSessionAndAchievementIconState.isAppletStartupMarkerSet(DelayedPacketAndLoginHelpers.getActiveApplet(116), true);
    }

    static {
        field_b = new AccountCreationPhaseAndText();
    }
}
