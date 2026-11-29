/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AccountInputValue {
    static int field_b;
    static int field_h;
    static boolean[] field_i;
    static Sprite[] field_e;
    static String field_c;
    private String field_j;
    static int field_a;
    static String field_d;
    private boolean field_k;
    static int field_f;
    static AchievementStateRequest field_g;

    final static IndexedSprite copyIndexedSpriteWithPalette(int[] param0, int param1, IndexedSprite param2) {
        IndexedSprite var3 = null;
        RuntimeException var3_ref = null;
        LevelEntity var4 = null;
        IndexedSprite stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var3 = new IndexedSprite(0, 0, 0);
          var3.field_f = param2.field_f;
          var3.field_e = param2.field_e;
          var3.field_d = param2.field_d;
          var3.field_b = param2.field_b;
          var3.field_g = param2.field_g;
          var3.field_k = param2.field_k;
          var3.field_l = param0;
          var3.field_a = param2.field_a;
          if (param1 != -1) {
            var4 = (LevelEntity) null;
            AccountInputValue.playRateLimitedPositionalSound(2, -104, 38, (LevelEntity) null, 16, -8, 43, -66, -92, -17);
          }
          stackIn_3_0 = var3;
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_6_0 = var3_ref;
          stackIn_6_1 = new StringBuilder().append("qa.C(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          stackIn_9_1 = ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(')').toString());
        }
    }

    final static String joinAllText(int param0, CharSequence[] param1) {
        RuntimeException var2 = null;
        MusicTrack var3 = null;
        String stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 < 110) {
            var3 = (MusicTrack) null;
            AccountInputValue.switchToMusicTrack(-22, (MusicTrack) null);
          }
          stackIn_3_0 = AccountInputValue.joinTextRange(param1.length, 0, param1, 0);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_6_0 = var2;
          stackIn_6_1 = new StringBuilder().append("qa.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    final static void switchToMusicTrack(int param0, MusicTrack param1) {
        try {
          TextLayout.switchMusicTrackAtDefaultVolume(true, (byte) -79, param1);
          if (param0 <= 44) {
            CharSequence[] var3 = (CharSequence[]) null;
            AccountInputValue.joinAllText(-28, (CharSequence[]) null);
          }
        } catch (RuntimeException runtimeException) {
          throw LocalizedClientText.wrapException((Throwable) ((Object) runtimeException), "qa.H(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final static void playRateLimitedPositionalSound(int param0, int param1, int param2, LevelEntity param3, int param4, int param5, int param6, int param7, int param8, int param9) {
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var10 = null;
        try {
          if (param3.field_x > param8) {
            param3.field_x = param8;
          }
          if (~param3.field_x > param5) {
            CheckboxWidget.playPositionalSoundEffect(54, param1, param9, param6, param7, param2, param4, param0);
            param3.field_x = param8;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var10 = decompiledCaughtException;
          stackIn_8_0 = var10;
          stackIn_8_1 = new StringBuilder().append("qa.D(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param4).append(',').append(param5).append(',').append(param6).append(',').append(param7).append(',').append(param8).append(',').append(param9).append(')').toString());
        }
    }

    AccountInputValue(String param0) {
        this(param0, false);
    }

    private final static String joinTextRange(int param0, int param1, CharSequence[] param2, int param3) {
        int var6_int = 0;
        int var7 = 0;
        StringBuilder discarded$3 = null;
        StringBuilder discarded$4 = null;
        CharSequence var4 = null;
        int var4_int = 0;
        RuntimeException var4_ref = null;
        int var5 = 0;
        StringBuilder var6 = null;
        CharSequence var7_ref_CharSequence = null;
        CharSequence var8 = null;
        int var9 = 0;
        CharSequence var10 = null;
        String stackIn_4_0 = null;
        String stackIn_10_0 = null;
        String stackIn_24_0 = null;
        RuntimeException stackIn_27_0 = null;
        StringBuilder stackIn_27_1 = null;
        String stackIn_28_2 = null;
        RuntimeException decompiledCaughtException = null;
        var9 = TorChallenge.field_F ? 1 : 0;
        try {
          if (param0 == 0) {
            stackIn_4_0 = "";
            return stackIn_4_0;
          }
          if (param0 == 1) {
            var10 = param2[param1];
            var4 = var10;
            if (var4 != null) {
              return var10.toString();
            }
            stackIn_10_0 = "null";
            return stackIn_10_0;
          }
          var4_int = param1 + param0;
          var5 = param3;
          for (var6_int = param1; var6_int < var4_int; var6_int++) {
            var7_ref_CharSequence = param2[var6_int];
            if (var7_ref_CharSequence == null) {
              var5 += 4;
            } else {
              var5 = var5 + var7_ref_CharSequence.length();
            }
          }
          var6 = new StringBuilder(var5);
          for (var7 = param1; var7 < var4_int; var7++) {
            var8 = param2[var7];
            if (var8 != null) {
              discarded$3 = var6.append(var8);
            } else {
              discarded$4 = var6.append("null");
            }
          }
          stackIn_24_0 = var6.toString();
          return stackIn_24_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4_ref = decompiledCaughtException;
          stackIn_27_0 = var4_ref;
          stackIn_27_1 = new StringBuilder().append("qa.E(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_28_2 = "null";
          } else {
            stackIn_28_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_27_0), ((StringBuilder) (Object) stackIn_27_1).append(stackIn_28_2).append(',').append(param3).append(')').toString());
        }
    }

    public static void clearAccountInputStatics(int param0) {
        field_g = null;
        if (param0 != -1) {
          LevelEntity var2 = (LevelEntity) null;
          AccountInputValue.playRateLimitedPositionalSound(36, -77, 17, (LevelEntity) null, -32, 109, -70, -100, 87, -49);
        }
        field_i = null;
        field_d = null;
        field_e = null;
        field_c = null;
    }

    final boolean shouldSubmitValue(byte param0) {
        if (param0 != -29) {
          field_a = -55;
        }
        return this.field_k;
    }

    AccountInputValue(String param0, boolean param1) {
        RuntimeException runtimeException = null;
        boolean stackIn_4_1 = false;
        RuntimeException stackIn_11_0 = null;
        StringBuilder stackIn_11_1 = null;
        String stackIn_12_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          this.field_j = param0;
          stackIn_4_1 = (param1);
          this.field_k = stackIn_4_1;
          if (this.field_j == null) {
            this.field_j = "";
          }
          if (this.field_j.length() == 0) {
            this.field_k = false;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_11_0 = runtimeException;
          stackIn_11_1 = new StringBuilder().append("qa.<init>(");
          if (param0 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_11_0), ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(',').append(param1).append(')').toString());
        }
    }

    final String getText(byte param0) {
        if (param0 <= 37) {
          field_c = (String) null;
        }
        return this.field_j;
    }

    static {
        field_h = 0;
        field_d = "This game has been updated! Please reload this page.";
        field_c = "Updates will sent to the email address you've given";
        field_a = 0;
    }
}
