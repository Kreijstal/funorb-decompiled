/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

abstract class MouseWheelInput {
    static byte[][] field_a;
    static String field_c;
    static IntrusiveDeque field_b;

    abstract void detach(int param0, java.awt.Component param1);

    abstract int pollRotation(int param0);

    abstract void attach(java.awt.Component param0, int param1);

    final static void reportClientError(byte param0, Throwable param1, String param2) {
        try {
          PlatformTaskDispatcher stackIn_17_0;
          java.net.URL stackIn_17_1;
          java.net.URL stackIn_17_2;
          java.net.URL stackIn_17_3;
          StringBuilder stackIn_17_4;
          java.net.URL stackIn_18_1;
          java.net.URL stackIn_18_2;
          String stackIn_18_5;
          Throwable decompiledCaughtException = null;
          String var3 = null;
          Exception var3_ref = null;
          PlatformTask var4 = null;
          DataInputStream var5 = null;
          int var6 = 0;
          String var7 = null;
          String var8 = null;
          String var9 = null;
          String var10 = null;
          var6 = OrbDefence.field_D ? 1 : 0;
          try {
            if (param0 != -13) {
              field_c = (String) null;
            }
            var3 = "";
            if (param1 != null) {
              var3 = EditableTextField.formatCompactExceptionTrace(41, param1);
            }
            if (param2 != null) {
              if (param1 != null) {
                var3 = var3 + " | ";
              }
              var3 = var3 + param2;
            }
            AccountCreationAgeState.printClientError(var3, param0 ^ -111);
            var7 = AccountNameAndMenuTextSupport.replaceTextOccurrences(var3, "%3a", ":", (byte) -36);
            var8 = AccountNameAndMenuTextSupport.replaceTextOccurrences(var7, "%40", "@", (byte) -67);
            var9 = AccountNameAndMenuTextSupport.replaceTextOccurrences(var8, "%26", "&", (byte) -61);
            var10 = AccountNameAndMenuTextSupport.replaceTextOccurrences(var9, "%23", "#", (byte) -34);
            if (null == TilePathMinHeap.field_f) {
              return;
            }
            stackIn_17_0 = RememberedLoginMethod.field_e;
            stackIn_17_1 = null;
            stackIn_17_2 = null;
            stackIn_17_3 = TilePathMinHeap.field_f.getCodeBase();
            stackIn_17_4 = new StringBuilder().append("clienterror.ws?c=").append(SharedInterfaceResources.field_d).append("&u=");
            if (null != GameSocketAndNoticeTextSupport.field_b) {
              stackIn_18_1 = null;
              stackIn_18_2 = null;
              stackIn_18_5 = GameSocketAndNoticeTextSupport.field_b;
            } else {
              stackIn_18_1 = null;
              stackIn_18_2 = null;
              stackIn_18_5 = "" + DisplayNameSelectionPanel.field_F;
            }
            var4 = ((PlatformTaskDispatcher) (Object) stackIn_17_0).requestUrlStream(new java.net.URL(stackIn_17_3, ((StringBuilder) (Object) stackIn_17_4).append(stackIn_18_5).append("&v1=").append(PlatformTaskDispatcher.field_s).append("&v2=").append(PlatformTaskDispatcher.field_j).append("&e=").append(var10).toString()), (byte) -49);
            while (var4.status == 0) {
              LookupResponseEntry.sleepMillis(1L, 110);
            }
            if (var4.status != 1) {
              return;
            }
            var5 = (DataInputStream) (var4.result);
            var5.read();
            var5.close();
            return;
          } catch (java.lang.Exception decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var3_ref = (Exception) (Object) decompiledCaughtException;
            return;
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    public static void clearStaticReferences(int param0) {
        field_a = (byte[][]) null;
        field_b = null;
        if (param0 <= 105) {
          MouseWheelInput.clearStaticReferences(119);
          field_c = null;
          return;
        }
        field_c = null;
    }

    static {
        field_c = "Suggested names: ";
        field_a = new byte[250][];
        field_b = new IntrusiveDeque();
    }
}
