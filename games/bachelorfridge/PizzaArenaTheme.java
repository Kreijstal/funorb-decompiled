/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class PizzaArenaTheme extends ArenaTheme {
    static String field_g;
    static Sprite field_h;
    static String field_j;
    static IntrusiveNodeHashTable field_i;

    PizzaArenaTheme(ResourceArchive param0) {
        try {
          this.field_b = RageSpecial.loadIndexedSpriteFramesByName(29611, "basic", "tiles_pizza", param0);
          this.buildArenaCornerSprites(128);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "id.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    final static void playAngryCreatureVoice(int param0, int param1) {
        EmailDomainAndSampleSupport.playSoundEffect(BattleVictoryWarningAndAssets.field_a[param1][DiveBomberAnimation.nextIntBelowBound(3, BattleSoundAndDisarmState.field_a, -2147483648)], true);
        if (param0 != 49) {
          PizzaArenaTheme.playAngryCreatureVoice(68, -5);
        }
    }

    final static void removeSoundFromMixer(int param0, ActiveSoundEffect param1) {
        try {
          int var2_int = -125 % ((-18 - param0) / 55);
          FridgeInterface.field_a.removeChildStream(param1.field_i);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "id.C(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    private final void buildArenaCornerSprites(int param0) {
        this.field_a = new Sprite[4];
        Sprite var6 = new Sprite(384, 192);
        Sprite var2 = var6;
        var6.bindAsRenderTarget();
        this.field_b[48].draw(64, 32);
        this.field_b[49].draw(0, 64);
        this.field_b[0].draw(128, 64);
        this.field_b[8].draw(64, 96);
        this.field_b[1].draw(192, 96);
        this.field_a[0] = var6;
        Sprite var3 = new Sprite(384, 192);
        var3.bindAsRenderTarget();
        this.field_b[49].draw(128, 0);
        this.field_b[49].draw(64, 32);
        this.field_b[13].draw(192, 32);
        this.field_b[50].draw(0, 64);
        this.field_b[14].draw(128, 64);
        this.field_b[40].draw(64, 96);
        this.field_b[24].draw(192, 96);
        this.field_b[41].draw(128, param0);
        this.field_a[1] = var3;
        Sprite var4 = new Sprite(384, 192);
        var4.bindAsRenderTarget();
        this.field_b[6].draw(64, 32);
        this.field_b[7].draw(128, 64);
        this.field_b[16].draw(64, 96);
        this.field_b[32].draw(192, 96);
        this.field_b[33].draw(128, 128);
        this.field_a[3] = var4;
        Sprite var5 = new Sprite(384, 192);
        var5.bindAsRenderTarget();
        this.field_b[29].draw(64, 32);
        this.field_b[21].draw(192, 32);
        this.field_b[42].draw(0, 64);
        this.field_b[22].draw(128, 64);
        this.field_b[34].draw(256, 64);
        this.field_b[42].draw(64, 96);
        this.field_b[34].draw(192, 96);
        this.field_b[35].draw(128, 128);
        this.field_a[2] = var5;
    }

    public static void releaseStatics(int param0) {
        field_i = null;
        field_g = null;
        if (param0 != 35) {
          field_i = (IntrusiveNodeHashTable) null;
        }
        field_h = null;
        field_j = null;
    }

    final static void preloadJagexLogoAudio(ResourceArchive param0, int param1) {
        VorbisSample var2 = null;
        try {
          VorbisSample.decodeSetup(param0.getFileByName((byte) 123, "", "headers.packvorbis"));
          if (param1 != 64) {
            PizzaArenaTheme.releaseStatics(-45);
          }
          var2 = VorbisSample.loadByName(param0, "jagex logo2.packvorbis", "");
          var2.decodeAllToPcm();
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "id.D(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final void drawArenaBorder(BoardView param0, int param1) {
        int var5 = 0;
        RuntimeException stackIn_38_0 = null;
        StringBuilder stackIn_38_1 = null;
        String stackIn_39_2 = null;
        RuntimeException decompiledCaughtException = null;
        IntPoint var3 = null;
        RuntimeException var3_ref = null;
        int var4 = 0;
        int var6 = 0;
        IntPoint var7 = null;
        IntPoint var8 = null;
        IntPoint var9 = null;
        IntPoint var10 = null;
        IntPoint var11 = null;
        IntPoint var12 = null;
        IntPoint var13 = null;
        IntPoint var14 = null;
        IntPoint var15 = null;
        int var4Lifetime1;
        int var4Lifetime2;
        var6 = BachelorFridge.field_y;
        try {
          var3 = new IntPoint(0, 0);
          for (var4 = -1; var4 < param0.field_a - 1; var4++) {
            var7 = param0.getTileScreenPosition(0, (byte) 70, var4);
            this.field_b[2 + var4 % 3].draw(var7.field_c + 128, var7.field_a);
            var8 = param0.getTileScreenPosition(param0.field_z, (byte) -128, var4);
            if (var4 > 0) {
              this.field_b[25 + var4 % 2].draw(var8.field_c, var8.field_a);
            }
            if (var4 >= 0) {
              this.field_b[42].draw(var8.field_c, 64 + var8.field_a);
            }
          }
          for (var4Lifetime1 = -1; -1 + param0.field_z > var4Lifetime1; var4Lifetime1++) {
            var9 = param0.getTileScreenPosition(var4Lifetime1, (byte) -104, 0);
            if ((param0.field_z - 2) > var4Lifetime1) {
              this.field_b[9 + var4Lifetime1 % 3 + 1].draw(var9.field_c - 128, var9.field_a);
            }
            if (var4Lifetime1 >= 0) {
              this.field_b[49].draw(-128 + var9.field_c, -64 + var9.field_a);
            }
            var10 = param0.getTileScreenPosition(var4Lifetime1, (byte) 47, param0.field_a);
            if (var4Lifetime1 > 0) {
              this.field_b[var4Lifetime1 % 3 + 17].draw(var10.field_c, var10.field_a);
            }
            if (var4Lifetime1 >= 0) {
              this.field_b[34].draw(var10.field_c, var10.field_a + 64);
            }
          }
          if (param1 != -13319) {
            PizzaArenaTheme.releaseStatics(-37);
          }
          for (var4Lifetime2 = -3; var4Lifetime2 > -8; var4Lifetime2--) {
            for (var5 = 0; 1 + param0.field_z > var5; var5++) {
              var11 = param0.getTileScreenPosition(var5, (byte) 72, var4Lifetime2);
              if (0 == var5) {
                this.field_b[48].draw(var11.field_c + 64, -32 + var11.field_a);
              }
              if (var5 == param0.field_z) {
                this.field_b[50].draw(var11.field_c - 64, 32 + var11.field_a);
              }
              this.field_b[49].draw(var11.field_c, var11.field_a);
            }
          }
          var12 = param0.getTileScreenPosition(0, (byte) -90, 0);
          this.field_a[0].draw(var12.field_c - 128, -128 + var12.field_a);
          var13 = param0.getTileScreenPosition(0, (byte) 98, param0.field_a);
          this.field_a[3].draw(var13.field_c - 64, -128 + (var13.field_a + 32));
          var14 = param0.getTileScreenPosition(param0.field_z, (byte) 35, param0.field_a);
          this.field_a[2].draw(-128 + var14.field_c, -64 + var14.field_a);
          var15 = param0.getTileScreenPosition(param0.field_z, (byte) -98, 0);
          this.field_a[1].draw(-192 + var15.field_c, 32 + (-128 + var15.field_a));
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_38_0 = var3_ref;
          stackIn_38_1 = new StringBuilder().append("id.B(");
          if (param0 == null) {
            stackIn_39_2 = "null";
          } else {
            stackIn_39_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_38_0), ((StringBuilder) (Object) stackIn_38_1).append(stackIn_39_2).append(',').append(param1).append(')').toString());
        }
    }

    static {
        field_g = "<col=ff0000>Failed!</col>";
        field_j = "Eating. Try dropping foods into your fridge.";
    }
}
