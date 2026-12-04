/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

abstract class TextLayout {
    static Calendar field_a;
    static String field_f;
    TextLineMetrics[] field_e;
    static String field_c;
    static int field_b;
    static String field_d;

    final int getTextOffsetAt(int param0, int param1, byte param2) {
        int var5 = 0;
        TextLineMetrics var6 = null;
        int var7 = 0;
        int var8 = DungeonAssault.field_K;
        if (null == this.field_e ||
          this.field_e.length == 0 ||
          param1 < this.field_e[0].field_m) {
          return -1;
        }
        if (this.field_e[-1 + this.field_e.length].field_c < param1) {
          return -1;
        }
        if (this.field_e.length == 1) {
          return this.field_e[0].findNearestCharacterIndex((byte) -117, param0);
        }
        int var4 = 0;
        if (param2 > -111) {
          field_a = (Calendar) null;
        }
        for (var5 = 0; var5 < this.field_e.length; var5++) {
          var6 = this.field_e[var5];
          if (var6.field_m <= param1 &&
            param1 <= var6.field_c) {
            var7 = var6.findNearestCharacterIndex((byte) -92, param0);
            if (var7 == -1) {
              return -1;
            }
            return var4 + var7;
          }
          var4 = var4 + (-1 + var6.field_k.length);
        }
        return -1;
    }

    final int getMaxLineRightX(int param0) {
        int var4 = 0;
        int var2;
        TextLineMetrics[] var3_ref_tg__;
        TextLineMetrics var5;
        int var7;
        int var3;
        int var6;
        var7 = DungeonAssault.field_K;
        var2 = -1;
        if (this.field_e != null) {
          var3_ref_tg__ = this.field_e;
          for (var4 = 0; var3_ref_tg__.length > var4; var4++) {
            var5 = var3_ref_tg__[var4];
            if (var5 != null) {
              var6 = var5.getRightX((byte) -90);
              if (var2 < var6) {
                var2 = var6;
              }
            }
          }
        }
        var3 = 119 / ((param0 - 43) / 53);
        return var2;
    }

    final static SoundEffectHandle registerSoundEffectStream(PcmSampleStream param0, int param1) {
        SoundEffectHandle var2 = null;
        RuntimeException var2_ref = null;
        String var3 = null;
        SoundEffectHandle stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var2 = new SoundEffectHandle(param0, param0);
          IntroSequenceScreen.field_v.addFirst(var2, false);
          IntrusiveNodeHashTable.field_j.addChildStream(param0);
          if (param1 != 0) {
            var3 = (String) null;
            TextLayout.createLoginCredentials((String) null, false, -33L, false, (String) null);
          }
          stackIn_3_0 = var2;
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          stackIn_6_0 = var2_ref;
          stackIn_6_1 = new StringBuilder().append("l.K(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(')').toString());
        }
    }

    final static AccountServiceResult createAccountSuccessResult(byte param0, boolean param1) {
        AccountServiceResult var2 = new AccountServiceResult(true);
        var2.field_f = param1 ? true : false;
        if (param0 != -49) {
          field_f = (String) null;
        }
        return var2;
    }

    final int computeJustificationStep(String param0, int param1, int param2, int param3) {
        int var8 = 0;
        int var5_int = 0;
        int var6 = 0;
        int var7 = 0;
        int var9 = 0;
        int var10 = 0;
        int stackIn_19_0 = 0;
        int stackIn_21_0 = 0;
        RuntimeException stackIn_24_0 = null;
        StringBuilder stackIn_24_1 = null;
        String stackIn_25_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var5 = null;
        var10 = DungeonAssault.field_K;
        try {
          var5_int = 0;
          var6 = 0;
          var7 = param0.length();
          for (var8 = param1; var8 < var7; var8++) {
            var9 = param0.charAt(var8);
            if (var9 == 60) {
              var6 = 1;
            } else {
              if (62 != var9) {
                if (var6 == 0 &&
                  var9 == 32) {
                  var5_int++;
                }
              } else {
                var6 = 0;
              }
            }
          }
          if (var5_int <= 0) {
            stackIn_21_0 = 0;
            return stackIn_21_0;
          }
          stackIn_19_0 = (-param2 + param3 << 8) / var5_int;
          return stackIn_19_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_24_0 = var5;
          stackIn_24_1 = new StringBuilder().append("l.F(");
          if (param0 == null) {
            stackIn_25_2 = "null";
          } else {
            stackIn_25_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_24_0), ((StringBuilder) (Object) stackIn_24_1).append(stackIn_25_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    final int getXForTextOffset(byte param0, int param1) {
        int var4 = 0;
        TextLineMetrics var6 = null;
        int var7 = DungeonAssault.field_K;
        TextLineMetrics[] var8 = this.field_e;
        TextLineMetrics[] var3 = var8;
        int var5 = 34 % ((-73 - param0) / 53);
        for (var4 = 0; var4 < var8.length; var4++) {
          var6 = var8[var4];
          if (!(var6.field_k.length <= param1)) {
            return var6.field_k[param1];
          }
          param1 = param1 - (var6.field_k.length - 1);
        }
        return 0;
    }

    final int getLineIndexForTextOffset(int param0, int param1) {
        int var3 = 0;
        TextLineMetrics var4 = null;
        int var5 = DungeonAssault.field_K;
        for (var3 = param0; var3 < this.field_e.length; var3++) {
          var4 = this.field_e[var3];
          if (!(param1 >= var4.field_k.length)) {
            return var3;
          }
          param1 = param1 - (var4.field_k.length - 1);
        }
        return this.field_e.length;
    }

    final static void copyCachedRandomSeed(boolean param0) {
        try {
          if (PcmOutputWorker.field_b != null) {
            try {
              PcmOutputWorker.field_b.seek(0L, -26296);
              PcmOutputWorker.field_b.write(IntHashTable.field_c.position, -79, 24, IntHashTable.field_c.payload);
            } catch (Exception exception) {
            }
          }
          if (param0) {
            return;
          }
          IntHashTable.field_c.position = IntHashTable.field_c.position + 24;
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    public static void clearTextLayoutStatics(byte param0) {
        field_c = null;
        field_f = null;
        field_d = null;
        if (param0 != -24) {
          TextLayout.pollNoticeMenuSelection(85);
        }
        field_a = null;
    }

    final static void showLoginAfterConnectionReset(int param0) {
        if (param0 != -1) {
          TextLayout.showLoginAfterConnectionReset(116);
        }
        if (AccountNameAvailabilityValidator.field_n == 10 ||
          !SecondaryNodeDeque.isStartupDisplayAllowed(false)) {
          IntroSlideshow.openStartupLoginDialog((byte) -86);
          AccountNameAvailabilityValidator.field_n = 11;
        }
        RaiderTypeImageButton.field_O = true;
    }

    final static LoginCredentials createLoginCredentials(String param0, boolean param1, long param2, boolean param3, String param4) {
        RuntimeException var6 = null;
        AlternateUsernameLoginCredentials stackIn_5_0 = null;
        EmailLoginCredentials stackIn_7_0 = null;
        UsernameLoginCredentials stackIn_11_0 = null;
        RuntimeException stackIn_14_0 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        StringBuilder stackIn_17_1 = null;
        String stackIn_18_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param2 == 0L &&
            param4 != null) {
            stackIn_7_0 = new EmailLoginCredentials(param4, param0);
            return (LoginCredentials) ((Object) stackIn_7_0);
          }
          if (param3) {
            stackIn_5_0 = new AlternateUsernameLoginCredentials(param2, param0);
            return (LoginCredentials) ((Object) stackIn_5_0);
          }
          if (param1) {
            field_a = (Calendar) null;
          }
          stackIn_11_0 = new UsernameLoginCredentials(param2, param0);
          return (LoginCredentials) ((Object) stackIn_11_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_14_0 = var6;
          stackIn_14_1 = new StringBuilder().append("l.M(");
          if (param0 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          stackIn_17_1 = ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_18_2 = "null";
          } else {
            stackIn_18_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_14_0), ((StringBuilder) (Object) stackIn_17_1).append(stackIn_18_2).append(')').toString());
        }
    }

    final static int pollNoticeMenuSelection(int param0) {
        int var1_int = 0;
        int var3 = 0;
        int stackIn_3_0 = 0;
        int stackIn_18_0 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        int var2 = 0;
        var3 = DungeonAssault.field_K;
        try {
          if (param0 != 4570) {
            stackIn_3_0 = -92;
            return stackIn_3_0;
          }
          var1_int = 0;
          while (ProxySocketConnector.pollKeyboardEvent((byte) 47)) {
            RaiderDefinition.field_h.handleVerticalNavigation(param0 - 4570);
            if (!RaiderDefinition.field_h.isActivationRequested(param0 - 4670)) {
              continue;
            }
            var1_int = 1;
          }
          RaiderDefinition.field_h.updatePointerSelection(-7734, ProgressDialog.findNoticeMenuItemAt(AchievementIconEntry.field_k, param0 ^ 2118074, SoundCache.field_c), ProgressDialog.findNoticeMenuItemAt(SpriteAnimation.field_h, 2113632, RaiderSelectionWidget.field_S));
          if (RaiderDefinition.field_h.isActivationRequested(param0 - 4689)) {
            var1_int = 1;
          }
          var2 = 0;
          if (var1_int != 0 &&
            0 <= RaiderDefinition.field_h.field_b) {
            var2 = AccountCreationService.field_c[RaiderDefinition.field_h.field_b];
            if (var2 == 2) {
              AccountServiceResult.closeClientMessageDialog((byte) -31);
            }
          }
          stackIn_18_0 = var2;
          return stackIn_18_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) var1), "l.I(" + param0 + ')');
        }
    }

    final int getLayoutHeight(int param0) {
        int stackIn_7_0 = 0;
        if (param0 != 263) {
          return -25;
        }
        if (null != this.field_e &&
          this.field_e.length > 0) {
          stackIn_7_0 = this.field_e[-1 + this.field_e.length].field_c - this.field_e[0].field_m;
        } else {
          stackIn_7_0 = 0;
        }
        return stackIn_7_0;
    }

    final static void registerDungeonRoomType(boolean param0, int param1, int param2, int param3, int param4, int param5, int param6, int param7, int param8, int[][] param9, int param10, boolean param11, int param12) {
        if (param8 != 0) {
          return;
        }
        try {
          DungeonRoomDefinitions.field_i[param3] = new DungeonRoomType(param3, param5, param7, param10, param6, param1, param2, param12, param4, param0, param11, param9);
        } catch (RuntimeException runtimeException) {
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) runtimeException), "l.E(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ',' + param6 + ',' + param7 + ',' + param8 + ',' + (param9 != null ? "{...}" : "null") + ',' + param10 + ',' + param11 + ',' + param12 + ')');
        }
    }

    final static boolean hasStartupLogoAnimationFinished(boolean param0) {
        if (!param0) {
          return false;
        }
        return MouseWheelInput.field_d > 250 ? true : false;
    }

    static {
        field_f = "All of your raiders escaped.";
        field_c = "You must gain the <%0> Achievement to earn the title of <%1>.";
        field_a = Calendar.getInstance(TimeZone.getTimeZone("GMT"));
        field_d = "MENU";
    }

    /* Full JVM integer arguments; original narrow signature preserved. */
    final static AccountServiceResult createAccountSuccessResultWithIntGuard(int param0, boolean param1) {
        AccountServiceResult var2 = new AccountServiceResult(true);
        var2.field_f = param1 ? true : false;
        if (param0 != -49) {
          field_f = (String) null;
        }
        return var2;
    }
}
