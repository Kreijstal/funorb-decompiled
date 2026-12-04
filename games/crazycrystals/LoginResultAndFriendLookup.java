/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LoginResultAndFriendLookup {
    static String field_b;
    static String field_c;
    static int[] field_a;

    final static ContactListEntry findFriendByName(String param0, byte param1) {
        String var2 = null;
        ContactListEntry var3 = null;
        int var4 = 0;
        String var5 = null;
        int var6 = 0;
        CharSequence var7 = null;
        CharSequence var8 = null;
        Object stackIn_7_0 = null;
        ContactListEntry stackIn_17_0 = null;
        RuntimeException stackIn_22_0 = null;
        StringBuilder stackIn_22_1 = null;
        String stackIn_23_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2_ref = null;
        var6 = CrazyCrystals.field_B;
        try {
          if (AccountErrorAndReportState.field_f == null) {
            return null;
          }
          if (param0 == null) {
            return null;
          }
          if (param0.length() == 0) {
            stackIn_7_0 = null;
            return (ContactListEntry) (stackIn_7_0);
          }
          var7 = (CharSequence) ((Object) param0);
          var2 = LevelLostExitPhase.normalizeDisplayName(60136, var7);
          if (var2 == null) {
            return null;
          }
          var3 = (ContactListEntry) (AccountErrorAndReportState.field_f.findFirstByKey((long)var2.hashCode(), true));
          var4 = -77 % ((-63 - param1) / 52);
          while (var3 != null) {
            var8 = (CharSequence) ((Object) var3.field_fb);
            var5 = LevelLostExitPhase.normalizeDisplayName(60136, var8);
            if (var5.equals(var2)) {
              stackIn_17_0 = var3;
              return stackIn_17_0;
            }
            var3 = (ContactListEntry) (AccountErrorAndReportState.field_f.findNextByKey(50));
          }
          return null;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          stackIn_22_0 = var2_ref;
          stackIn_22_1 = new StringBuilder().append("rg.C(");
          if (param0 == null) {
            stackIn_23_2 = "null";
          } else {
            stackIn_23_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_22_0), ((StringBuilder) (Object) stackIn_22_1).append(stackIn_23_2).append(',').append(param1).append(')').toString());
        }
    }

    public static void clearStaticReferences(int param0) {
        field_a = null;
        field_c = null;
        field_b = null;
        if (param0 != -1) {
          field_a = (int[]) null;
        }
    }

    final static void handleGameLoginResult(String param0, int param1, int param2) {
        int var3_int = 0;
        InheritableUiStyle.field_t = false;
        if (param2 != -257) {
          return;
        }
        try {
          StrongCacheEntry.field_q = false;
          if (SectorCacheStore.field_a != null &&
            SectorCacheStore.field_a.field_C) {
            if (param1 != 8) {
            } else {
              param1 = 2;
              if (NameCheckAndPixelEffects.field_d) {
                param0 = TeleportTile.field_r;
              } else {
                param0 = DisplayMode.field_d;
              }
              GameConnectionStage.field_b.setAccountAndClearPassword(DialogMessagePane.field_G, (byte) 61);
            }
            var3_int = 1;
            if (param1 == 10) {
              var3_int = 0;
              BouncyBall.showDisplayNameSelection((byte) -10);
            }
            if (var3_int != 0) {
              if (StrongCacheEntry.field_q) {
                param0 = AgeValidator.substituteIndexedPlaceholders(new String[]{param0}, SpatialSoundEffect.field_a, param2 + 260);
              }
              if (ContentTransitionDialog.field_U) {
                param0 = SecondaryNodeDeque.field_a;
              }
              SectorCacheStore.field_a.showResult(param1, 1833, param0);
            }
            if (param1 != 256 &&
              param1 != 10) {
              if (NameCheckAndPixelEffects.field_d) {
                return;
              }
              GameConnectionStage.field_b.clearCredentials((byte) 86);
            }
          }
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "rg.B(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ')');
        }
    }

    static {
        field_b = "If you do nothing the game will revert to normal view in <%0> second.";
        field_c = "This password is part of your Player Name, and would be easy to guess";
        field_a = new int[]{-1, -1, -1, -1, -1, -1, -1, -1, 85, 80, 84, -1, 91, -1, -1, -1, 81, 82, 86, -1, -1, -1, -1, -1, -1, -1, -1, 13, -1, -1, -1, -1, 83, 104, 105, 103, 102, 96, 98, 97, 99, -1, -1, -1, -1, -1, -1, -1, 25, 16, 17, 18, 19, 20, 21, 22, 23, 24, -1, -1, -1, -1, -1, -1, -1, 48, 68, 66, 50, 34, 51, 52, 53, 39, 54, 55, 56, 70, 69, 40, 41, 32, 35, 49, 36, 38, 67, 33, 65, 37, 64, -1, -1, -1, -1, -1, 228, 231, 227, 233, 224, 219, 225, 230, 226, 232, 89, 87, -1, 88, 229, 90, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, -1, -1, -1, 101, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 100, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};
    }
}
