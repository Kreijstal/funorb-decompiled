/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class DebouncedFieldValidator implements FieldValidator {
    static String field_e;
    static Sprite[] field_i;
    static boolean field_b;
    static MenuSelectionInput field_c;
    private long field_a;
    static String[] field_h;
    static int[] field_f;
    static String field_g;
    static String field_d;

    public final void recordInputChange(boolean param0) {
        if (!param0) {
          this.getValidationStatus(66);
        }
        this.field_a = ClientTimingAndPlayback.correctedCurrentTimeMillis(256);
    }

    public static void clearStaticReferences(byte param0) {
        if (param0 >= -120) {
          field_e = (String) null;
        }
        field_i = null;
        field_c = null;
        field_g = null;
        field_f = null;
        field_d = null;
        field_e = null;
        field_h = null;
    }

    abstract FieldValidationStatus evaluateValidationStatus(byte param0);

    public final String getValidationMessage(byte param0) {
        if (param0 != -10) {
          this.getValidationMessage((byte) 50);
        }
        if (this.hasMissingInput(6650)) {
          return null;
        }
        if (ClientTimingAndPlayback.correctedCurrentTimeMillis(256) < 350L + this.field_a) {
          return null;
        }
        return this.evaluateValidationMessage(5);
    }

    final static short[] readPackedShortArray(IsaacPacketBuffer param0, int param1, short[] param2, int param3) {
        int var4_int = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        short[] stackIn_18_0 = null;
        RuntimeException stackIn_21_0 = null;
        StringBuilder stackIn_21_1 = null;
        String stackIn_22_2 = null;
        StringBuilder stackIn_24_1 = null;
        String stackIn_25_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var4 = null;
        var8 = TorChallenge.field_F ? 1 : 0;
        try {
          if (param1 > -91) {
            DebouncedFieldValidator.clearStaticReferences((byte) -111);
          }
          var4_int = param0.readBits(param3, -126);
          if (0 == var4_int) {
            return null;
          }
          if (param2 == null ||
            param2.length != var4_int) {
            param2 = new short[var4_int];
          }
          var5 = param0.readBits(4, -13);
          var6 = (short)param0.readBits(16, 107);
          if (var5 <= 0) {
            for (var7 = 0; var7 < var4_int; var7++) {
              param2[var7] = (short)var6;
            }
          } else {
            for (var7 = 0; var4_int > var7; var7++) {
              param2[var7] = (short)(var6 + param0.readBits(var5, -32));
            }
          }
          stackIn_18_0 = (short[]) (param2);
          return stackIn_18_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_21_0 = var4;
          stackIn_21_1 = new StringBuilder().append("ui.S(");
          if (param0 == null) {
            stackIn_22_2 = "null";
          } else {
            stackIn_22_2 = "{...}";
          }
          stackIn_24_1 = ((StringBuilder) (Object) stackIn_21_1).append(stackIn_22_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_25_2 = "null";
          } else {
            stackIn_25_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_21_0), ((StringBuilder) (Object) stackIn_24_1).append(stackIn_25_2).append(',').append(param3).append(')').toString());
        }
    }

    abstract String evaluateValidationMessage(int param0);

    final static void configureInlineKeySprites(int param0) {
        int var1_int = 0;
        int[] array$0 = null;
        int var2 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        int var3 = 0;
        var3 = TorChallenge.field_F ? 1 : 0;
        try {
          MenuFontResources.field_e = new IndexedSprite[8];
          MenuFontResources.field_e[1] = TextLayoutAndKeySprites.field_d[1];
          MenuFontResources.field_e[0] = TextLayoutAndKeySprites.field_d[0];
          MenuFontResources.field_e[3] = TextLayoutAndKeySprites.field_d[3];
          MenuFontResources.field_e[2] = TextLayoutAndKeySprites.field_d[2];
          MenuFontResources.field_e[4] = TextLayoutAndKeySprites.field_d[5];
          MenuFontResources.field_e[7] = TextLayoutAndKeySprites.field_d[4];
          MenuFontResources.field_e[5] = EditableTextField.field_V[0];
          SoundEffectPlayback.field_p = new int[8][];
          RankingAndTowerRenderState.field_d = new int[8];
          MenuFontResources.field_e[6] = EditableTextField.field_V[1];
          for (var1_int = 0; var1_int < 8; var1_int++) {
            RankingAndTowerRenderState.field_d[var1_int] = MenuFontResources.field_e[var1_int].field_d;
            if (var1_int == 0 ||
              var1_int == 5) {
              array$0 = new int[MenuFontResources.field_e[var1_int].field_l.length];
              SoundEffectPlayback.field_p[var1_int] = array$0;
              for (var2 = 0; var2 < SoundEffectPlayback.field_p[var1_int].length; var2++) {
                SoundEffectPlayback.field_p[var1_int][var2] = MenuFontResources.field_e[var1_int].field_l[var2];
              }
            }
          }
          SecondaryNodeDequeIterator.field_e.setInlineSprites(MenuFontResources.field_e, RankingAndTowerRenderState.field_d);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var1), "ui.R(" + param0 + ')');
        }
    }

    public final FieldValidationStatus getValidationStatus(int param0) {
        if (this.hasMissingInput(6650)) {
          return AssetAndAccountSupport.field_b;
        }
        if (ClientTimingAndPlayback.correctedCurrentTimeMillis(256) < this.field_a + 350L) {
          return MarkerSliderWidget.field_S;
        }
        int var2 = -47 / ((param0 - 33) / 61);
        return this.evaluateValidationStatus((byte) 109);
    }

    static {
        field_e = "Loading music";
        field_h = new String[]{"Jan", "Feb", "Mar", "Apr", "May", "Jun", "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"};
        field_c = new MenuSelectionInput(1);
        field_f = new int[4];
        field_g = "Instructions";
        field_d = "Skip";
    }
}
