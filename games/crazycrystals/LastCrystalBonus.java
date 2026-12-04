/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class LastCrystalBonus extends ScoreModifier {
    static String field_h;
    static ModalDialogHost field_g;

    public static void clearStaticReferences(int param0) {
        if (param0 == 17659) {
          field_h = null;
          field_g = null;
          return;
        }
        java.applet.Applet var2 = (java.applet.Applet) null;
        LastCrystalBonus.reloadAppletPage(-128, (java.applet.Applet) null);
        field_h = null;
        field_g = null;
    }

    LastCrystalBonus(String param0, int param1, int param2, int param3) {
        super(param0, param1, param2, param3);
    }

    final static String replaceCharacter(byte param0, char param1, String param2, String param3) {
        StringBuilder discarded$0 = null;
        StringBuilder discarded$1 = null;
        StringBuilder discarded$2 = null;
        int var4_int = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8_int = 0;
        int var11 = 0;
        String stackIn_12_0 = null;
        RuntimeException stackIn_15_0 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        StringBuilder stackIn_18_1 = null;
        String stackIn_19_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var4 = null;
        StringBuilder var8 = null;
        int var9 = 0;
        int var10 = 0;
        var11 = CrazyCrystals.field_B;
        try {
          if (param0 != 36) {
            LastCrystalBonus.clearStaticReferences(10);
          }
          var4_int = param2.length();
          var5 = param3.length();
          var6 = var4_int;
          var7 = -1 + var5;
          if (0 != var7) {
            var8_int = 0;
            while (true) {
              var8_int = param2.indexOf((int) param1, var8_int);
              if (var8_int < 0) {
                break;
              }
              var8_int++;
              var6 = var6 + var7;
            }
          }
          var8 = new StringBuilder(var6);
          var9 = 0;
          while (true) {
            var10 = param2.indexOf((int) param1, var9);
            if (var10 < 0) {
              discarded$0 = var8.append(param2.substring(var9));
              stackIn_12_0 = var8.toString();
              return stackIn_12_0;
            }
            discarded$1 = var8.append(param2.substring(var9, var10));
            var9 = var10 + 1;
            discarded$2 = var8.append(param3);
          }
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_15_0 = var4;
          stackIn_15_1 = new StringBuilder().append("qe.D(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          stackIn_18_1 = ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',');
          if (param3 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(')').toString());
        }
    }

    final int countPlayerApplications(int param0, byte param1) {
        int var3 = 59 % ((55 - param1) / 50);
        if (1 >= this.field_c) {
          return 0;
        }
        if ((FirstCrystalTallyStep.field_h & 1 << param0) != 0) {
          return 1;
        }
        return 0;
    }

    final static void reloadAppletPage(int param0, java.applet.Applet param1) {
        try {
          String var2 = null;
          Exception var2_ref = null;
          RuntimeException var2_ref2 = null;
          int var3 = 0;
          String var4 = null;
          java.net.URL var5 = null;
          RuntimeException stackIn_8_0 = null;
          StringBuilder stackIn_8_1 = null;
          String stackIn_9_2 = null;
          Throwable decompiledCaughtException = null;
          String var4Lifetime1;
          String var4Lifetime2;
          try {
            try {
              var2 = param1.getDocumentBase().getFile();
              var4 = var2;
              var4Lifetime1 = var2;
              var3 = var2.indexOf('?');
              var4Lifetime2 = "reload.ws";
              if (var3 >= param0) {
                var4Lifetime2 = var4Lifetime2 + var2.substring(var3);
              }
              var5 = new java.net.URL(param1.getCodeBase(), var4Lifetime2);
              param1.getAppletContext().showDocument(BouncyBall.buildAppletNavigationUrl(param1, var5, (byte) 67), "_self");
              return;
            } catch (java.lang.Exception decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var2_ref = (Exception) (Object) decompiledCaughtException;
              var2_ref.printStackTrace();
              return;
            }
          } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var2_ref2 = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_8_0 = var2_ref2;
            stackIn_8_1 = new StringBuilder().append("qe.E(").append(param0).append(',');
            if (param1 == null) {
              stackIn_9_2 = "null";
            } else {
              stackIn_9_2 = "{...}";
            }
            throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final static void initializeGameConnectionState(byte param0, boolean param1, int param2, PlatformTaskDispatcher param3, int param4, int param5, int param6, long param7, int param8, int param9, String param10, boolean param11, int param12, int param13) {
        try {
          RuntimeException stackIn_15_0 = null;
          StringBuilder stackIn_15_1 = null;
          String stackIn_16_2 = null;
          StringBuilder stackIn_18_1 = null;
          String stackIn_19_2 = null;
          Throwable decompiledCaughtException = null;
          IOException var15 = null;
          RuntimeException var15_ref = null;
          try {
            ConfirmedEmailAvailabilityValidator.field_n = new CipherPacketBuffer(param6);
            HighScoreNameEntry.field_f = new CipherPacketBuffer(param4);
            ScoreTallyRevealPhase.field_l = param13;
            ClientServicesAndAudioState.field_b = param3;
            ProgressDialog.field_T = param8;
            GuestAccountMenu.field_f = param9;
            if (param0 > -70) {
              return;
            }
            LevelLostExitPhase.field_j = param2;
            SpiderSpritesAndMenuText.field_b = param1;
            ContactSortAndLevelState.field_a = param10;
            LogTile.field_m = param7;
            ByteStorageAndMenuSupport.field_d = param11;
            SpriteGeometry.field_r = param5;
            TextLayout.field_g = param12;
            if (null == ClientServicesAndAudioState.field_b.field_s) {
              return;
            }
            try {
              SaveResultsAndMembershipSupport.field_e = new BufferedRandomAccessFile(ClientServicesAndAudioState.field_b.field_s, 64, 0);
              return;
            } catch (java.io.IOException decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var15 = (IOException) (Object) decompiledCaughtException;
              throw new RuntimeException(var15.toString());
            }
          } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var15_ref = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_15_0 = var15_ref;
            stackIn_15_1 = new StringBuilder().append("qe.B(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
            if (param3 == null) {
              stackIn_16_2 = "null";
            } else {
              stackIn_16_2 = "{...}";
            }
            stackIn_18_1 = ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',').append(param4).append(',').append(param5).append(',').append(param6).append(',').append(param7).append(',').append(param8).append(',').append(param9).append(',');
            if (param10 == null) {
              stackIn_19_2 = "null";
            } else {
              stackIn_19_2 = "{...}";
            }
            throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(',').append(param11).append(',').append(param12).append(',').append(param13).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    static {
        field_h = "Visit the Account Management section on the main site to view.";
    }
}
