/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ByteArrayPoolSupport {
    static int field_b;
    static byte[] field_g;
    static int field_h;
    static String field_d;
    static int field_c;
    static String field_a;
    static String field_i;
    static int field_f;
    static int[] field_j;
    static String field_e;

    public static void clearBytePoolAndTextReferences(byte param0) {
        if (param0 != 40) {
          String var2 = (String) null;
          ByteArrayPoolSupport.matchesLocalDisplayName((String) null, 80);
        }
        field_a = null;
        field_d = null;
        field_e = null;
        field_j = null;
        field_i = null;
        field_g = null;
    }

    final static boolean matchesLocalDisplayName(String param0, int param1) {
        RuntimeException var2 = null;
        CharSequence var3 = null;
        boolean stackIn_3_0 = false;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 != 0) {
            field_d = (String) null;
          }
          var3 = (CharSequence) ((Object) param0);
          stackIn_3_0 = IntrusiveDequeIterator.field_e.equals(CheckBoxRenderer.normalizeAccountName(125, var3));
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_6_0 = var2;
          stackIn_6_1 = new StringBuilder().append("mc.C(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(')').toString());
        }
    }

    final synchronized static byte[] acquireByteArray(int param0, int param1) {
        int fieldTemp$3 = 0;
        int fieldTemp$4 = 0;
        int fieldTemp$5 = 0;
        int var2 = 0;
        int dupTemp$6 = 0;
        byte[][] arrayValue$7 = null;
        byte[] var2_ref_byte__;
        byte[] var3;
        byte[] var2_ref_byte__Lifetime1;
        byte[] var2_ref_byte__Lifetime2;
        if (100 == param1 &&
          CheckBoxRenderer.field_k > 0) {
          fieldTemp$3 = CheckBoxRenderer.field_k - 1;
          CheckBoxRenderer.field_k = CheckBoxRenderer.field_k - 1;
          var2_ref_byte__ = SpriteAlignmentAndEntityQueue.field_a[fieldTemp$3];
          SpriteAlignmentAndEntityQueue.field_a[CheckBoxRenderer.field_k] = null;
          return var2_ref_byte__;
        }
        if (param0 != 65536) {
          ByteArrayPoolSupport.clearBytePoolAndTextReferences((byte) 100);
        }
        if (5000 == param1 &&
          WidgetThemeAndAccountAlphabet.field_q > 0) {
          fieldTemp$4 = WidgetThemeAndAccountAlphabet.field_q - 1;
          WidgetThemeAndAccountAlphabet.field_q = WidgetThemeAndAccountAlphabet.field_q - 1;
          var2_ref_byte__Lifetime1 = AccountIdentifierAndBytePoolState.field_h[fieldTemp$4];
          AccountIdentifierAndBytePoolState.field_h[WidgetThemeAndAccountAlphabet.field_q] = null;
          return var2_ref_byte__Lifetime1;
        }
        if (param1 == 30000 &&
          ScoreMilestoneState.field_f > 0) {
          fieldTemp$5 = ScoreMilestoneState.field_f - 1;
          ScoreMilestoneState.field_f = ScoreMilestoneState.field_f - 1;
          var2_ref_byte__Lifetime2 = SliderWidget.field_B[fieldTemp$5];
          SliderWidget.field_B[ScoreMilestoneState.field_f] = null;
          return var2_ref_byte__Lifetime2;
        }
        if (null != ResizableModalDialog.field_O) {
          for (var2 = 0; var2 < ProxySocketConnector.field_e.length; var2++) {
            if (ProxySocketConnector.field_e[var2] == param1 &&
              WhirlpoolHasher.field_i[var2] > 0) {
              dupTemp$6 = WhirlpoolHasher.field_i[var2] - 1;
              arrayValue$7 = ResizableModalDialog.field_O[var2];
              WhirlpoolHasher.field_i[var2] = dupTemp$6;
              var3 = arrayValue$7[dupTemp$6];
              ResizableModalDialog.field_O[var2][WhirlpoolHasher.field_i[var2]] = null;
              return var3;
            }
          }
        }
        return new byte[param1];
    }

    final static void drawTintedHorizontalThreeSlice(int param0, Sprite[] param1, int param2, int param3, int param4, int param5) {
        RuntimeException stackIn_13_0 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var6_int = 0;
        RuntimeException var6 = null;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        var11 = StarCannon.field_A;
        try {
          if (param1 != null &&
            param2 > 0) {
            var6_int = param1[0].field_x;
            var7 = param1[2].field_x;
            var8 = param1[1].field_x;
            if (param0 != 100) {
              ByteArrayPoolSupport.clearBytePoolAndTextReferences((byte) 61);
            }
            param1[0].drawTintedGray(param3, param5, param4);
            param1[2].drawTintedGray(param2 + (param3 - var7), param5, param4);
            SoftwareRasterizer.saveClip(PulsePowerAndExclusiveText.field_c);
            SoftwareRasterizer.intersectClip(var6_int + param3, param5, -var7 + (param3 + param2), param1[1].field_q + param5);
            var9 = var6_int + param3;
            var10 = param3 + (param2 - var7);
            for (param3 = var9; param3 < var10; param3 = param3 + var8) {
              param1[1].drawTintedGray(param3, param5, param4);
            }
            SoftwareRasterizer.restoreClip(PulsePowerAndExclusiveText.field_c);
            return;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_13_0 = var6;
          stackIn_13_1 = new StringBuilder().append("mc.D(").append(param0).append(',');
          if (param1 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(')').toString());
        }
    }

    static {
        field_d = "Confirm Password: ";
        field_a = "Fullscreen mode was cancelled after a delay of 10 seconds. If you were unable to accept fullscreen mode during this time, there may be a problem with your configuration. You could try restarting your browser and trying again.";
        field_i = "HELIX LASER - Switches the Nova Ray to use the defensive burst of the helix laser.";
        field_g = new byte[65536];
        field_e = "Close";
        ArrayBlockSupport.fillByteArrayRange(field_g, 0, 65536, (byte) -128);
    }
}
