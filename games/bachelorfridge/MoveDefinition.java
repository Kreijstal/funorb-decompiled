/*
 * Decompiled by CFR-JS 0.4.0.
 */
class MoveDefinition {
    int kind;
    String description;
    int field_b;
    static String field_e;
    int field_j;
    int field_l;
    static int field_i;
    String name;
    int field_c;
    int field_g;
    static String[] field_d;
    int field_h;

    public static void releaseStatics(int param0) {
        field_e = null;
        if (param0 != -256) {
          return;
        }
        field_d = null;
    }

    final boolean isSpecialMove(int param0) {
        int var2 = -107 % ((param0 + 79) / 38);
        return this.kind == 4 ? true : false;
    }

    final static void buildFridgeFoodList(byte param0) {
        int var3 = 0;
        int var1_int = 0;
        RuntimeException var1 = null;
        FridgeFoodGroup var2 = null;
        int var4 = 0;
        Sprite var5 = null;
        String var6 = null;
        int var7 = 0;
        FridgeFoodListTile var8 = null;
        int var9 = 0;
        RuntimeException decompiledCaughtException = null;
        var9 = BachelorFridge.field_y;
        try {
          FridgeFoodListState.field_b = new UiComponent();
          var1_int = 100;
          var2 = FridgeCreature.field_q[BananarangAnimation.field_Q];
          for (var3 = 0; var2.field_d > var3; var3++) {
            var4 = var2.field_a[var3].field_b;
            var5 = PerlinNoiseOperator.field_y[var4];
            var6 = var2.field_a[var3].field_h;
            var7 = var2.field_a[var3].field_f;
            var8 = new FridgeFoodListTile(var5, var4, var6, var7);
            var8.field_rb = var1_int * var3;
            var8.inheritComponentStyle(TimedCreaturePoseAnimation.field_m, param0 ^ -127);
            FridgeFoodListState.field_b.addChildComponent(param0 ^ 33, var8);
          }
          if (param0 == -34) {
            return;
          }
          MoveDefinition.buildFridgeFoodList((byte) -125);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) var1), "oha.B(" + param0 + ')');
        }
    }

    final String getMoveName(byte param0) {
        if (param0 != 37) {
          return (String) null;
        }
        return this.name;
    }

    final static void applyAccountDetailsValidationReply(String[] args, int param1, int param2, String param3) {
        String[] var4 = null;
        int var5 = 0;
        int stackIn_9_0 = 0;
        boolean stackIn_10_1 = false;
        RuntimeException stackIn_16_0 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        StringBuilder stackIn_19_1 = null;
        String stackIn_20_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var4_ref = null;
        String[] var6 = null;
        var5 = BachelorFridge.field_y;
        try {
          ReportAbusePanel.field_G = OhNoAnimation.field_w;
          if (param1 == 255) {
            stackIn_9_0 = 120;
            stackIn_10_1 = !(13 <= FloatingTileNumberEffect.field_f);
            TextureShape.field_d = ShieldAnimation.createAccountSuccessResultWithIntGuard(stackIn_9_0, stackIn_10_1);
            var6 = (String[]) null;
            ThresholdOperator.setAccountNameSuggestions((String[]) null, (byte) -38);
          } else {
            if (param1 < 100) {
              TextureShape.field_d = ValidationStatusIcon.createAccountErrorResult(param1, (byte) -56, param3);
            } else {
              if (param1 > 105) {
                TextureShape.field_d = ValidationStatusIcon.createAccountErrorResult(param1, (byte) -56, param3);
              } else {
                var4 = args;
                ThresholdOperator.setAccountNameSuggestions(var4, (byte) -38);
                TextureShape.field_d = LobbyChatHistoryState.createAccountSuggestionsResult(false, args);
              }
            }
          }
          if (param2 == 4) {
            return;
          }
          field_e = (String) null;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4_ref = decompiledCaughtException;
          stackIn_16_0 = var4_ref;
          stackIn_16_1 = new StringBuilder().append("oha.C(");
          if (args == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          stackIn_19_1 = ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_20_2 = "null";
          } else {
            stackIn_20_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_16_0), ((StringBuilder) (Object) stackIn_19_1).append(stackIn_20_2).append(')').toString());
        }
    }

    MoveDefinition(int param0, int param1, int param2, int param3, int param4, int param5) {
        this.kind = param0;
        this.field_l = param4;
        this.field_j = param1;
        this.field_g = param5;
        this.field_h = param2;
        this.field_b = param3;
    }

    MoveDefinition(int param0, String param1, String param2, int param3, int param4, int param5, int param6, int param7, int param8) {
        try {
          this.field_h = param6;
          this.description = param2;
          this.kind = param3;
          this.field_c = param4;
          this.name = param1;
          this.field_b = param7;
          this.field_j = param0;
          this.field_l = param5;
          this.field_g = param8;
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "oha.<init>(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ',' + param4 + ',' + param5 + ',' + param6 + ',' + param7 + ',' + param8 + ')');
        }
    }

    static {
        field_e = "Status";
        field_d = new String[]{"Movement is slowed.", "No special effects.", "This surface is slippery!", "No special effects.", "Don't stay here too long...", "No special effects", "Your stamina is increased.", "Your stamina is decreased.", "Your speed is increased.", "Your speed is decreased.", "Your fisticuffs is increased", "Your fisticuffs is decreased", "Your flingstuff is increased", "Your flingstuff is decreased", "Health is regenerated by 5 every turn you are on this square", "You are damaged by 5 every turn you remain on this square", "A random status effect will be inflicted upon you", "When this reaches 0, it'll explode!", "You are invincible! Nothing can touch you", "This tile has limited exits", "Capture this for victory!", "Don't fall in!", "You can't stand on this tile!", "", "", "", "", "Movement is slowed depending on how deep the snow is. Tread carefully!", "You can't stand on this tile, but you can destroy it!", "This milk is so sour that it's poisonous", "If you're caught in this, you won't be able to move until you've got rid of the stickiness...", "", "", "There's an invisible cloud of destructive radiation around here...", "I wouldn't hit this if I were you...", "When the timer reaches zero, don't be standing anywhere near here.", "Stand next to this for free healing.", "Clams are very volatile!", "Tasty pizza - or is it?", "Hit me!"};
        field_i = 250;
    }
}
