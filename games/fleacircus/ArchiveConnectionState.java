/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

class ArchiveConnectionState extends DualLinkNode {
    static int field_r;
    static String field_s;
    static String field_q;
    static int[] field_v;
    static RgbSprite field_t;
    static int field_u;

    final static void writeClientRandomSeed(PacketBuffer param0, byte param1) {
        try {
          int var4 = 0;
          byte[] var2 = null;
          int var3_int = 0;
          Exception var3 = null;
          int var5 = 0;
          byte[] var6 = null;
          byte[] var7 = null;
          byte[] var8 = null;
          byte[] var9 = null;
          byte[] var10 = null;
          RuntimeException stackIn_21_0 = null;
          StringBuilder stackIn_21_1 = null;
          String stackIn_22_2 = null;
          Throwable decompiledCaughtException = null;
          RuntimeException var2_ref = null;
          var5 = fleas.field_A ? 1 : 0;
          try {
            var9 = new byte[24];
            var7 = var9;
            var6 = var7;
            var10 = var6;
            var8 = var10;
            var2 = var8;
            if (null != FleaHorizontalMotionState.field_d) {
              try {
                FleaHorizontalMotionState.field_d.seek(param1 ^ 14, 0L);
                FleaHorizontalMotionState.field_d.readFully(631, var9);
                for (var3_int = 0; var3_int < 24; var3_int++) {
                  if (var10[var3_int] == 0) {
                    continue;
                  }
                  break;
                }
                if (var3_int >= 24) {
                  throw new IOException();
                }
              } catch (java.lang.Exception decompiledCaughtParameter0) {
                decompiledCaughtException = decompiledCaughtParameter0;
                var3 = (Exception) (Object) decompiledCaughtException;
                for (var4 = 0; var4 < 24; var4++) {
                  var2[var4] = (byte)-1;
                }
              }
            }
            param0.writeBytes(var10, 24, 0, 0);
            if (param1 != -113) {
              ArchiveConnectionState.clearStaticReferences((byte) -96);
            }
            return;
          } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var2_ref = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_21_0 = var2_ref;
            stackIn_21_1 = new StringBuilder().append("lc.D(");
            if (param0 == null) {
              stackIn_22_2 = "null";
            } else {
              stackIn_22_2 = "{...}";
            }
            throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_21_0), ((StringBuilder) (Object) stackIn_21_1).append(stackIn_22_2).append(',').append(param1).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    ArchiveConnectionState() {
    }

    final static String getLoginPasswordText(int param0) {
        if (MenuControl.field_f == WeightedCacheEntry.field_v) {
          return UsernameLoginCredentials.field_j;
        }
        if (param0 != 0) {
          return (String) null;
        }
        return ProxySocketConnector.field_j;
    }

    public static void clearStaticReferences(byte param0) {
        field_s = null;
        field_q = null;
        if (param0 != 99) {
          return;
        }
        field_t = null;
        field_v = null;
    }

    final static BinaryBitmapFont buildDecodedBinaryBitmapFont(byte[] param0, boolean param1) {
        BinaryBitmapFont var2 = null;
        RuntimeException var2_ref = null;
        Object stackIn_2_0 = null;
        BinaryBitmapFont stackIn_6_0 = null;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 == null) {
            stackIn_2_0 = null;
            return (BinaryBitmapFont) (stackIn_2_0);
          }
          var2 = new BinaryBitmapFont(param0, BeveledMenuButton.field_I, PlayerDisplayNameState.field_b, NameSuggestionsPanel.field_H, EmailValidationError.field_a, ArchiveLoadProgress.field_d);
          EditableTextField.clearDecodedSpriteSheetBuffers(-28210);
          if (param1) {
            ArchiveConnectionState.getLoginPasswordText(105);
          }
          stackIn_6_0 = var2;
          return stackIn_6_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          stackIn_9_0 = var2_ref;
          stackIn_9_1 = new StringBuilder().append("lc.F(");
          if (param0 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param1).append(')').toString());
        }
    }

    static {
        field_q = "Account created successfully!";
        field_s = "Suggested names: ";
        field_v = new int[5];
    }
}
