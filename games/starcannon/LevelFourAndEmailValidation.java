/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class LevelFourAndEmailValidation {
    static boolean field_b;
    static String field_a;

    final static PasswordRuleResultAndLinePainter rejectNumericEmailDomainLabel(String param0, byte param1) {
        int var3 = 0;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var4 = 0;
        int var5 = 0;
        PacketBuffer var6 = null;
        PasswordRuleResultAndLinePainter stackIn_13_0 = null;
        RuntimeException stackIn_16_0 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        RuntimeException decompiledCaughtException = null;
        var5 = StarCannon.field_A;
        try {
          var2_int = param0.length();
          for (var3 = 0; var2_int > var3; var3++) {
            var4 = param0.charAt(var3);
            if (var4 < 48) {
              return null;
            }
            if (var4 > 57) {
              return null;
            }
          }
          if (param1 >= -13) {
            var6 = (PacketBuffer) null;
            LevelFourAndEmailValidation.readByteEqualsOne((PacketBuffer) null, -44);
          }
          stackIn_13_0 = NetworkArchiveRequest.field_t;
          return stackIn_13_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_16_0 = var2;
          stackIn_16_1 = new StringBuilder().append("vf.B(");
          if (param0 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_16_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(',').append(param1).append(')').toString());
        }
    }

    final static void closeArchiveConnections(int param0) {
        try {
          int var1_int = 0;
          IOException iOException = null;
          int var3 = 0;
          String var4 = null;
          Throwable decompiledCaughtException = null;
          RuntimeException var1 = null;
          IOException var2 = null;
          var3 = StarCannon.field_A;
          try {
            if (null != LoginAndLeaderboardMenuState.field_b) {
              LoginAndLeaderboardMenuState.field_b.close(-4628);
            }
            if (ScoreSubmissionAndVictoryText.field_j != null) {
              ScoreSubmissionAndVictoryText.field_j.shutdown(6843);
            }
            if (param0 < 52) {
              var4 = (String) null;
              LevelFourAndEmailValidation.rejectNumericEmailDomainLabel((String) null, (byte) -52);
            }
            if (null != IndexedSpriteState.field_l) {
              try {
                IndexedSpriteState.field_l.close(40);
              } catch (java.io.IOException decompiledCaughtParameter0) {
                decompiledCaughtException = decompiledCaughtParameter0;
                iOException = (IOException) (Object) decompiledCaughtException;
              }
            }
            if (EditableTextField.field_J != null) {
              for (var1_int = 0; var1_int < EditableTextField.field_J.length; var1_int++) {
                if (EditableTextField.field_J[var1_int] != null) {
                  try {
                    EditableTextField.field_J[var1_int].close(49);
                  } catch (java.io.IOException decompiledCaughtParameter1) {
                    decompiledCaughtException = decompiledCaughtParameter1;
                    var2 = (IOException) (Object) decompiledCaughtException;
                  }
                }
              }
              return;
            }
            return;
          } catch (java.lang.RuntimeException decompiledCaughtParameter2) {
            decompiledCaughtException = decompiledCaughtParameter2;
            var1 = (RuntimeException) (Object) decompiledCaughtException;
            throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) var1), "vf.D(" + param0 + ')');
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    public static void clearStaticReferences(boolean param0) {
        field_a = null;
        if (param0) {
          LevelFourAndEmailValidation.clearStaticReferences(false);
        }
    }

    final static boolean readByteEqualsOne(PacketBuffer param0, int param1) {
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int stackIn_5_0 = 0;
        int stackIn_6_0 = 0;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 != 0) {
            field_a = (String) null;
          }
          var2_int = param0.readUnsignedByte(7909);
          stackIn_5_0 = (var2_int == 1) ? 1 : 0;
          var3 = stackIn_5_0;
          stackIn_6_0 = var3;
          return stackIn_6_0 != 0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_9_0 = var2;
          stackIn_9_1 = new StringBuilder().append("vf.C(");
          if (param0 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param1).append(')').toString());
        }
    }

    static {
        field_b = true;
        field_a = "Paragulan homeworld destroyed<br><br>Level 4<br>Earth is under attack<br>Defeat the Paragulan revenge fleet";
    }
}
