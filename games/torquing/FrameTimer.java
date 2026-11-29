/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class FrameTimer {
    static GameKeyHandler field_b;
    static ContactImpulseSolver[] field_d;
    static String field_c;
    static int field_a;
    static int field_e;

    public static void clearStaticReferences(int param0) {
        field_b = null;
        if (param0 >= -127) {
          return;
        }
        field_d = null;
        field_c = null;
    }

    abstract long getDelayMillis(int param0);

    abstract int advanceTicks(long param0, boolean param1);

    abstract void resetTiming(int param0);

    final static boolean sortsAfterContact(byte param0, ContactRosterEntry param1, ContactRosterEntry param2) {
        int var3_int = 0;
        int var4 = 0;
        RuntimeException stackIn_18_0 = null;
        StringBuilder stackIn_18_1 = null;
        String stackIn_19_2 = null;
        StringBuilder stackIn_21_1 = null;
        String stackIn_22_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3 = null;
        var4 = Torquing.field_u;
        try {
          var3_int = param1.field_kb - param2.field_kb;
          if (param1.field_jb == RankingRequest.field_m) {
            var3_int -= 200;
          } else {
            if (param1.field_jb == null) {
              var3_int += 200;
            }
          }
          if (param0 <= 66) {
            FrameTimer.clearStaticReferences(-19);
          }
          if (param2.field_jb != RankingRequest.field_m) {
            if (null == param2.field_jb) {
              var3_int -= 200;
            }
          } else {
            var3_int += 200;
          }
          return !(var3_int <= 0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_18_0 = var3;
          stackIn_18_1 = new StringBuilder().append("ha.J(").append(param0).append(',');
          if (param1 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          stackIn_21_1 = ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(',');
          if (param2 == null) {
            stackIn_22_2 = "null";
          } else {
            stackIn_22_2 = "{...}";
          }
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_18_0), ((StringBuilder) (Object) stackIn_21_1).append(stackIn_22_2).append(')').toString());
        }
    }

    final int waitAndCountTicks(byte param0, long param1) {
        long var4 = this.getDelayMillis(20520);
        if (param0 >= -97) {
          return 126;
        }
        if (var4 > 0L) {
          ValidationStatusIcon.sleepMillis(1976, var4);
        }
        return this.advanceTicks(param1, true);
    }

    final static void fillClippedShapeRectangle(int param0, int param1, int param2, int param3, int param4, int param5) {
        int var10 = 0;
        int var6_int = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var11 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var6 = null;
        var11 = Torquing.field_u;
        try {
          var6_int = ModalDialogHost.clampInt(LevelCompletionUpdate.field_p, Bzip2State.field_q, param4, 91);
          var7 = ModalDialogHost.clampInt(LevelCompletionUpdate.field_p, Bzip2State.field_q, param5, 97);
          var8 = ModalDialogHost.clampInt(VoronoiTextureOperation.field_z, RasterBuffer.field_e, param0, 81);
          var9 = ModalDialogHost.clampInt(VoronoiTextureOperation.field_z, RasterBuffer.field_e, param3, 81);
          if (param2 > -45) {
            field_c = (String) null;
          }
          for (var10 = var6_int; var10 <= var7; var10++) {
            IndexedSpriteLayer.fillShapeSpan(var8, (byte) -113, param1, ShapeRasterState.field_a[var10], var9);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) var6), "ha.K(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ')');
        }
    }

    static {
        field_c = "Just play";
        field_a = -1;
        field_b = new GameKeyHandler();
    }
}
