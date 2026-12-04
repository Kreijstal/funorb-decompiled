/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class IndexedParticleEmitter {
    private int field_c;
    private Random field_o;
    static String field_s;
    private int[] field_i;
    private int[] field_k;
    private int[] field_g;
    private int[] field_q;
    private int field_y;
    int field_j;
    private int field_f;
    static QuickChatParameterType field_n;
    private int[] field_p;
    static String[] field_d;
    private int field_b;
    static HighscorePlayerNameRecord[] field_x;
    private int field_a;
    private int field_B;
    static String field_r;
    static String field_e;
    int field_t;
    private int field_z;
    static RgbSprite field_u;
    static String field_m;
    IndexedSprite field_v;
    static String field_l;
    private int field_A;
    static ModalDialogHost field_w;
    static String field_h;

    final void advanceParticles(int param0, boolean param1) {
        int var3 = 0;
        int var4;
        RgbSprite var5;
        var4 = DungeonAssault.field_K;
        for (var3 = -1 + this.field_g.length; var3 >= 0; var3--) {
          if (this.field_k[var3] <= 0) {
            param0--;
            if (0 <= param0) {
              this.field_g[var3] = this.field_t + BoundedRandomSupport.nextBoundedRandomInt(this.field_o, 37, this.field_f);
              this.field_i[var3] = this.field_j + BoundedRandomSupport.nextBoundedRandomInt(this.field_o, 37, this.field_B);
              this.field_q[var3] = this.field_b + BoundedRandomSupport.nextBoundedRandomInt(this.field_o, 37, this.field_y);
              this.field_p[var3] = this.field_A + BoundedRandomSupport.nextBoundedRandomInt(this.field_o, 37, this.field_z);
              this.field_k[var3] = 50;
            }
          } else {
            this.field_k[var3] = this.field_k[var3] - 1;
            this.field_g[var3] = this.field_g[var3] + this.field_q[var3];
            this.field_i[var3] = this.field_i[var3] + this.field_p[var3];
            this.field_q[var3] = this.field_q[var3] + this.field_c;
            this.field_p[var3] = this.field_p[var3] + this.field_a;
          }
        }
        if (param1) {
          var5 = (RgbSprite) null;
          IndexedParticleEmitter.drawSpriteWithHorizontalAlphaGradient(54, -127, 107, -64, -29, (RgbSprite) null);
        }
    }

    final static char decodeCp1252Byte(byte param0, int param1) {
        int var3 = 0;
        int var2 = param0 & 255;
        if (var2 == 0) {
          throw new IllegalArgumentException("" + Integer.toString(var2, 16));
        }
        if (128 <= var2 &&
          var2 < 160) {
          var3 = MouseInput.field_d[-128 + var2];
          if (0 == var3) {
            var3 = 63;
          }
          var2 = var3;
        }
        if (param1 <= 92) {
          IndexedParticleEmitter.consumeGameServiceReply(-80);
        }
        return (char)var2;
    }

    final void rasterizeParticles(int param0) {
        int var5 = 0;
        int var2;
        int var3;
        byte[] var4;
        int var10;
        byte[] var11;
        byte[] var12;
        int var6;
        int var7;
        int var8;
        int var9;
        var10 = DungeonAssault.field_K;
        var2 = this.field_v.field_h;
        var3 = this.field_v.field_e;
        this.field_v.clearPixels();
        var12 = this.field_v.field_j;
        var11 = var12;
        var4 = var11;
        if (param0 != 486513968) {
          this.field_o = (Random) null;
        }
        for (var5 = -1 + this.field_g.length; 0 <= var5; var5--) {
          if (this.field_k[var5] > 0) {
            var6 = this.field_g[var5] >> 16;
            var7 = this.field_i[var5] >> 16;
            if (var6 >= 0 &&
              var2 > var6 &&
              var7 >= 0 &&
              var3 > var7) {
              var8 = var6 + var2 * var7;
              var9 = (this.field_k[var5] >> 2) + var12[var8];
              if (var9 > 255) {
                var9 = 255;
              }
              var4[var8] = (byte)var9;
            }
          }
        }
    }

    final static void consumeGameServiceReply(int param0) {
        QueuedGameServiceRequest var1 = (QueuedGameServiceRequest) (GameRequestBuffers.field_f.beginBackward(-24172));
        if (var1 == null) {
          AsyncUrlDownload.closeGameSocket(-63);
          return;
        }
        CipherPacketBuffer var2 = IntHashTable.field_c;
        var2.readInt(-125);
        var2.readInt(-122);
        var2.readInt(-38);
        var2.readInt(-39);
        int var3 = 71 / ((33 - param0) / 33);
        var1.unlink(false);
    }

    public static void clearStaticReferences(boolean param0) {
        field_n = null;
        field_w = null;
        field_h = null;
        field_l = null;
        field_s = null;
        field_e = null;
        field_r = null;
        field_x = null;
        field_d = null;
        field_u = null;
        field_m = null;
        if (!param0) {
          field_l = (String) null;
        }
    }

    final static void loadTrapRoomSound(int param0, int param1, String param2, int param3) {
        SoundEffect dupTemp$0 = null;
        if (param0 != 63) {
          IndexedParticleEmitter.decodeCp1252Byte((byte) 23, 52);
        }
        DungeonRoomType var4 = DungeonRoomDefinitions.field_i[param3];
        if (var4 == null) {
          return;
        }
        try {
          dupTemp$0 = BufferedRandomAccessFile.loadNamedSoundEffect(false, param1, "da_trap_" + param2);
          var4.field_a = dupTemp$0;
          var4.field_x = dupTemp$0;
        } catch (RuntimeException runtimeException) {
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) runtimeException), "lg.F(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ')');
        }
    }

    final static void drawSpriteWithHorizontalAlphaGradient(int param0, int param1, int param2, int param3, int param4, RgbSprite param5) {
        int incrementValue$0 = 0;
        RuntimeException stackIn_34_0 = null;
        StringBuilder stackIn_34_1 = null;
        String stackIn_35_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var6_int = 0;
        RuntimeException var6 = null;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        int var15 = 0;
        int var16 = 0;
        int var17 = 0;
        int var18 = 0;
        int var19 = 0;
        int var20 = 0;
        int var14Lifetime1;
        int var14Lifetime2;
        int var14Lifetime3;
        var20 = DungeonAssault.field_K;
        try {
          var6_int = (-param2 + param0 << 8) / param5.field_E;
          param3 = param3 + param5.field_A;
          if (param1 != 65280) {
            IndexedParticleEmitter.clearStaticReferences(false);
          }
          var7 = var6_int * param5.field_w + (param2 << 8);
          param4 = param4 + param5.field_w;
          var8 = param4 + param3 * SoftwareRasterizer.field_i;
          var9 = 0;
          var10 = param5.field_v;
          var11 = param5.field_y;
          var12 = -var11 + SoftwareRasterizer.field_i;
          var13 = 0;
          if (param3 < SoftwareRasterizer.field_f) {
            var14 = SoftwareRasterizer.field_f - param3;
            param3 = SoftwareRasterizer.field_f;
            var8 = var8 + SoftwareRasterizer.field_i * var14;
            var10 = var10 - var14;
            var9 = var9 + var14 * var11;
          }
          if (param3 + var10 > SoftwareRasterizer.field_e) {
            var10 = var10 - (-SoftwareRasterizer.field_e + param3 + var10);
          }
          if (SoftwareRasterizer.field_j > param4) {
            var14Lifetime1 = SoftwareRasterizer.field_j - param4;
            var12 = var12 + var14Lifetime1;
            param4 = SoftwareRasterizer.field_j;
            var7 = var7 + var6_int * var14Lifetime1;
            var13 = var13 + var14Lifetime1;
            var8 = var8 + var14Lifetime1;
            var9 = var9 + var14Lifetime1;
            var11 = var11 - var14Lifetime1;
          }
          if (SoftwareRasterizer.field_h < param4 + var11) {
            var14Lifetime2 = -SoftwareRasterizer.field_h + (param4 + var11);
            var13 = var13 + var14Lifetime2;
            var12 = var12 + var14Lifetime2;
            var11 = var11 - var14Lifetime2;
          }
          if (var11 > 0 &&
            var10 > 0) {
            for (param3 = -var10; 0 > param3; param3++) {
              var14Lifetime3 = var7;
              for (param4 = -var11; param4 < 0; param4++) {
                var15 = var14Lifetime3 >> 8;
                var16 = -var15 + 256;
                var14Lifetime3 = var14Lifetime3 + var6_int;
                if (var15 >= 0) {
                  incrementValue$0 = var9;
                  var9++;
                  var17 = param5.field_B[incrementValue$0];
                  if (var17 != 0) {
                    if (var15 <= 255) {
                      var18 = SoftwareRasterizer.field_b[var8];
                      var19 = 16711935 & var15 * (16711935 & var17) + var16 * (var18 & 16711935) >> 8;
                      SoftwareRasterizer.field_b[var8] = (ChatMessageBuffer.bitwiseAnd(16711772, ChatMessageBuffer.bitwiseAnd(var17, 65280) * var15 + ChatMessageBuffer.bitwiseAnd(65280, var18) * var16) >> 8) + var19;
                    } else {
                      SoftwareRasterizer.field_b[var8] = var17;
                    }
                  }
                  var8++;
                } else {
                  var8++;
                  var9++;
                }
              }
              var8 = var8 + var12;
              var9 = var9 + var13;
            }
            return;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_34_0 = var6;
          stackIn_34_1 = new StringBuilder().append("lg.A(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',');
          if (param5 == null) {
            stackIn_35_2 = "null";
          } else {
            stackIn_35_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_34_0), ((StringBuilder) (Object) stackIn_34_1).append(stackIn_35_2).append(')').toString());
        }
    }

    IndexedParticleEmitter(int param0, int param1, int param2, int param3, int param4, int param5, int param6, int param7, int param8, int param9, int param10, int param11) {
        this.field_B = param3;
        this.field_k = new int[10000];
        this.field_f = param2;
        this.field_c = param8;
        this.field_p = new int[10000];
        this.field_t = param0;
        this.field_g = new int[10000];
        this.field_q = new int[10000];
        this.field_z = param7;
        this.field_i = new int[10000];
        this.field_y = param6;
        this.field_a = param9;
        this.field_A = param5;
        this.field_b = param4;
        this.field_j = param1;
        this.field_o = new Random(100L);
        this.field_v = new IndexedSprite(param10, param11, 256);
    }

    static {
        int var0 = 0;
        field_s = "<col=FF0000>Lethal</col>";
        field_n = new QuickChatParameterType(15, 0, 1, 0);
        field_x = new HighscorePlayerNameRecord[255];
        field_r = "Found openly only in the courts of some of the more power-hungry human nobles, the dark spells of the necromancer grant her the ability to tackle a variety of situations.";
        field_e = "<%col_detect>Detect +2</col> in adjacent rooms.";
        field_d = new String[]{"Offering", "In a desperate barter with the spirits of his tribal elders, should the <%0> be about to die or be otherwise incapacitated, he can send another orc or goblin into the afterlife and gain another chance at life. (Multiple use)"};
        field_l = "Accept";
        for (var0 = 0; field_x.length > var0; var0++) {
          field_x[var0] = new HighscorePlayerNameRecord();
        }
        field_h = "RAIDER RECRUITMENT";
    }
}
