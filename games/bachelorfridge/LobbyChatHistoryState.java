/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class LobbyChatHistoryState extends TileEffect {
    private int field_l;
    static MusicCrossfadeStream field_j;
    private int field_h;
    static int field_f;
    static String field_m;
    static String field_g;
    private int field_i;
    static LobbyChatEntry[] field_k;
    private boolean field_o;
    static String field_n;

    final static void setChatComposerActive(boolean param0) {
        ChatComposerState.field_d = 0;
        CreatureSpriteRenderer.field_q = param0 ? true : false;
    }

    final static AccountServiceResult createAccountSuggestionsResult(boolean param0, String[] param1) {
        AccountServiceResult var2 = null;
        RuntimeException var2_ref = null;
        AccountServiceResult stackIn_1_0 = null;
        RuntimeException stackIn_4_0 = null;
        StringBuilder stackIn_4_1 = null;
        String stackIn_5_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var2 = new AccountServiceResult(param0);
          var2.suggestions = param1;
          stackIn_1_0 = var2;
          return stackIn_1_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          stackIn_4_0 = var2_ref;
          stackIn_4_1 = new StringBuilder().append("kw.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_5_2 = "null";
          } else {
            stackIn_5_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_4_0), ((StringBuilder) (Object) stackIn_4_1).append(stackIn_5_2).append(')').toString());
        }
    }

    final boolean advanceTileEffect(int param0) {
        int fieldTemp$0 = 0;
        int fieldTemp$1 = 0;
        int fieldTemp$3 = 0;
        int fieldTemp$2 = 0;
        if (this.field_l != 60) {
          if (param0 >= 21) {
            fieldTemp$0 = this.field_l - 1;
            this.field_l = this.field_l - 1;
            if (fieldTemp$0 >= 0) {
              return false;
            }
            if (this.field_o) {
              this.field_e.field_h.setTerrain((byte) -126, 28, this.field_d, this.field_c);
            }
            MusicPatchPcmStream.playBattleSampleWithGain(64, -1, 24);
            return true;
          }
          this.advanceTileEffect(-88);
          fieldTemp$1 = this.field_l - 1;
          this.field_l = this.field_l - 1;
          if (fieldTemp$1 >= 0) {
            return false;
          }
          if (this.field_o) {
            this.field_e.field_h.setTerrain((byte) -126, 28, this.field_d, this.field_c);
          }
          MusicPatchPcmStream.playBattleSampleWithGain(64, -1, 24);
          return true;
        }
        MusicPatchPcmStream.playBattleSampleWithGain(192, -1, 25);
        if (param0 >= 21) {
          fieldTemp$3 = this.field_l - 1;
          this.field_l = this.field_l - 1;
          if (fieldTemp$3 >= 0) {
            return false;
          }
          if (this.field_o) {
            this.field_e.field_h.setTerrain((byte) -126, 28, this.field_d, this.field_c);
          }
          MusicPatchPcmStream.playBattleSampleWithGain(64, -1, 24);
          return true;
        }
        this.advanceTileEffect(-88);
        fieldTemp$2 = this.field_l - 1;
        this.field_l = this.field_l - 1;
        if (fieldTemp$2 >= 0) {
          return false;
        }
        if (this.field_o) {
          this.field_e.field_h.setTerrain((byte) -126, 28, this.field_d, this.field_c);
        }
        MusicPatchPcmStream.playBattleSampleWithGain(64, -1, 24);
        return true;
    }

    final void drawTileEffectOverlay(int param0, boolean param1, int param2) {
        if (!param1) {
          this.advanceTileEffect(-84);
        }
    }

    LobbyChatHistoryState(BattleScreen param0, int param1, int param2, int param3, int param4, boolean param5) {
        super(param0, param1, param2);
        try {
          this.field_o = param5 ? true : false;
          this.field_l = 80;
          this.field_i = -64 + DiveBomberAnimation.nextIntBelowBound(129, BattleSoundAndDisarmState.field_a, -2147483648) + param3;
          this.field_h = DiveBomberAnimation.nextIntBelowBound(65, BattleSoundAndDisarmState.field_a, -2147483648) + param4 - 32;
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "kw.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ')');
        }
    }

    public static void releaseStatics(byte param0) {
        field_k = null;
        if (param0 >= 75) {
          field_g = null;
          field_j = null;
          field_n = null;
          field_m = null;
          return;
        }
        field_m = (String) null;
        field_g = null;
        field_j = null;
        field_n = null;
        field_m = null;
    }

    final void drawTileEffectUnderlay(int param0, int param1, int param2) {
        int var4 = 0;
        IndexedSprite var5 = null;
        int var6 = 0;
        int var7 = 0;
        if (param1 == 0) {
          var4 = this.field_l * (((80 - this.field_l) * 655360 >> 16) + 400) / 80;
          var5 = ClientSurfaceAndLobbyLabels.field_f;
          var6 = param2 - this.field_i * this.field_l / 80;
          var7 = param0 - var4 - this.field_l * this.field_h / 80;
          var5.draw(var6, var7 - 64);
          return;
        }
    }

    static {
        field_f = 4;
        field_g = "Refreshed!";
        field_m = "All arena achievements must be gained in rated games";
        field_n = "Game drawn";
    }
}
