/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class IntHashTable {
    static int[] field_e;
    private int[] field_c;
    static int field_d;
    static AccountRequestState field_a;
    static String[] field_b;
    static String field_f;

    final static void postAwtWakeupEvent(PlatformTaskDispatcher param0, Object param1, int param2) {
        int var3_int = 0;
        RuntimeException stackIn_19_0 = null;
        StringBuilder stackIn_19_1 = null;
        String stackIn_20_2 = null;
        StringBuilder stackIn_22_1 = null;
        String stackIn_23_2 = null;
        Throwable decompiledCaughtException = null;
        Exception var3 = null;
        RuntimeException var3_ref = null;
        int var4 = 0;
        var4 = Transmogrify.field_A ? 1 : 0;
        try {
          if (null == param0.field_m) {
            return;
          }
          if (param2 > -29) {
            field_e = (int[]) null;
          }
          for (var3_int = 0; var3_int < 50; var3_int++) {
            if (null != param0.field_m.peekEvent()) {
              NineSliceSpriteRenderer.sleepMillis(1L, -101);
              continue;
            }
            break;
          }
          try {
            if (param1 != null) {
              param0.field_m.postEvent((java.awt.AWTEvent) ((Object) new java.awt.event.ActionEvent(param1, 1001, "dummy")));
            }
          } catch (java.lang.Exception decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var3 = (Exception) (Object) decompiledCaughtException;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
          decompiledCaughtException = decompiledCaughtParameter1;
          var3_ref = (RuntimeException) (Object) decompiledCaughtException;
          stackIn_19_0 = var3_ref;
          stackIn_19_1 = new StringBuilder().append("db.C(");
          if (param0 == null) {
            stackIn_20_2 = "null";
          } else {
            stackIn_20_2 = "{...}";
          }
          stackIn_22_1 = ((StringBuilder) (Object) stackIn_19_1).append(stackIn_20_2).append(',');
          if (param1 == null) {
            stackIn_23_2 = "null";
          } else {
            stackIn_23_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_19_0), ((StringBuilder) (Object) stackIn_22_1).append(stackIn_23_2).append(',').append(param2).append(')').toString());
        }
    }

    final int findIndex(int param0, boolean param1) {
        int var3;
        int var4;
        int var5;
        if (param1) {
          this.findIndex(4, true);
        }
        var3 = -1 + (this.field_c.length >> 1);
        var4 = var3 & param0;
        while (true) {
          var5 = this.field_c[var4 + var4 + 1];
          if (var5 == -1) {
            return -1;
          }
          if (param0 == this.field_c[var4 + var4]) {
            return var5;
          }
          var4 = var4 + 1 & var3;
        }
    }

    IntHashTable(int[] param0) {
        int var2_int = 0;
        int var3 = 0;
        int var4 = 0;
        RuntimeException stackIn_16_0 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        int var3Lifetime1;
        try {
          var2_int = 1;
          while ((param0.length >> 1) + param0.length >= var2_int) {
            var2_int = var2_int << 1;
          }
          this.field_c = new int[var2_int + var2_int];
          for (var3 = 0; var3 < var2_int + var2_int; var3++) {
            this.field_c[var3] = -1;
          }
          for (var3Lifetime1 = 0; var3Lifetime1 < param0.length; var3Lifetime1++) {
            var4 = -1 + var2_int & param0[var3Lifetime1];
            while (this.field_c[1 + (var4 + var4)] != -1) {
              var4 = var2_int - 1 & var4 + 1;
            }
            this.field_c[var4 + var4] = param0[var3Lifetime1];
            this.field_c[var4 + (var4 + 1)] = var3Lifetime1;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_16_0 = var2;
          stackIn_16_1 = new StringBuilder().append("db.<init>(");
          if (param0 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_16_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(')').toString());
        }
    }

    public static void clearStaticReferences(int param0) {
        field_f = null;
        field_e = null;
        field_a = null;
        field_b = null;
        if (param0 != 8192) {
          Object var2 = (Object) null;
          IntHashTable.postAwtWakeupEvent((PlatformTaskDispatcher) null, (Object) null, -100);
        }
    }

    static {
        field_e = new int[8192];
        field_f = "Unpacking music";
        field_b = new String[]{"Your aim in Transmogrify is to make a series of words from your collection of letter tiles.<br><br>There are 10 rounds: in each, you will keep the tiles from the previous word and get a new set of tiles in addition.<br><br>The tiles look like this: <img=1>", "You can move the tiles by dragging them, or by double-clicking them to add them to your proposed word.<br><br>Alternatively, you can use the keyboard. In this case, the 'UP' arrow key will assemble the word from the previous round and the 'DOWN' arrow key will clear the scoring rack.", "You cannot submit the same word twice in a single game.<br><br>If you really cannot make a word, you can skip a round, scoring 0 for it.<br><br>Tiles that are harder to use are worth more and reusing tiles causes their value to rise. The value is shown in the corner of the tile.", "Each of the 10 rounds has a bonus tile, which doubles the score for that word if it is used. This bonus does not carry through to the next round.<br><br>Bonus tiles look like this: <img=2>", "On top of points from the words themselves, there are two other bonuses available.<br><br>Make words quickly to get a large time bonus or make words radically different from previous words to get a large variety bonus. Once you've had some practice, try getting both.", "The dictionaries used by Transmogrify have been compiled from multiple independent sources.<br><br>Certain words that may offend some players have been omitted."};
    }
}
