/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class DungeonRoomType {
    SoundEffect field_a;
    String field_o;
    int field_r;
    int field_c;
    int field_v;
    static int field_s;
    SoundEffect field_p;
    int field_j;
    SpriteAnimation field_d;
    boolean field_b;
    boolean field_C;
    private int[] field_e;
    int field_i;
    static NormalMappedSprite field_w;
    int field_k;
    static String field_h;
    SpriteAnimation field_u;
    private int[] field_q;
    static String field_f;
    int field_g;
    String field_z;
    static DungeonTileState field_n;
    SpriteAnimation field_m;
    static CipherPacketBuffer field_B;
    String field_t;
    static String field_D;
    static boolean field_l;
    int field_y;
    int field_A;
    SoundEffect field_x;

    final int getRoomModifierValue(int param0, int param1) {
        int var3 = 0;
        int var4 = DungeonAssault.field_K;
        for (var3 = param0; this.field_q.length > var3; var3++) {
          if (this.field_q[var3] == param1) {
            return this.field_e[var3];
          }
        }
        return 0;
    }

    final boolean hasRoomModifier(byte param0, int param1) {
        int var4 = DungeonAssault.field_K;
        int var3 = 0;
        if (param0 >= -43) {
          this.field_y = -25;
        }
        while (var3 < this.field_q.length) {
          if (this.field_q[var3] == param1) {
            return true;
          }
          var3++;
        }
        return false;
    }

    final static void requestNamedRaidTarget(String param0, int param1) {
        int var2_int = 0;
        try {
          if (ScrollableWidgetContainer.isOfflineMode(true)) {
            String var3 = (String) null;
            throw new RuntimeException((String) null);
          }
          if (SpriteAnimation.matchesLocalDisplayName(true, param0)) {
            String var4 = (String) null;
            throw new RuntimeException((String) null);
          }
          if (DungeonProfileState.field_d == null) {
            String var5 = (String) null;
            throw new RuntimeException((String) null);
          }
          if (param1 != 0) {
            field_n = (DungeonTileState) null;
          }
          if (!DungeonProfileState.field_d.field_H) {
            field_B.writeCipheredByte((byte) -99, 58);
          }
          field_B.writeCipheredByte((byte) -114, 60);
          field_B.position = field_B.position + 1;
          var2_int = field_B.position;
          field_B.writePrefixedString(param1 ^ 2, param0);
          field_B.backpatchByteLength(-var2_int + field_B.position, -1);
        } catch (RuntimeException runtimeException) {
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) runtimeException), "ac.B(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    public static void clearStaticReferences(int param0) {
        if (param0 != 19757) {
          field_f = (String) null;
        }
        field_D = null;
        field_n = null;
        field_f = null;
        field_h = null;
        field_w = null;
        field_B = null;
    }

    final static void preloadStartupLogoAudio(byte param0, ResourceArchive param1) {
        VorbisSample var2 = null;
        if (param0 != -125) {
          return;
        }
        try {
          VorbisSample.decodeSetup(param1.getFileByName("headers.packvorbis", "", (byte) -119));
          var2 = VorbisSample.loadByName(param1, "jagex logo2.packvorbis", "");
          var2.decodeAllToPcm();
        } catch (RuntimeException runtimeException) {
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) runtimeException), "ac.E(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    DungeonRoomType(int param0, int param1, int param2, int param3, int param4, int param5, int param6, int param7, int param8, boolean param9, boolean param10, int[][] param11) {
        int var14 = 0;
        boolean stackIn_4_1 = false;
        boolean stackIn_7_1 = false;
        RuntimeException stackIn_18_0 = null;
        StringBuilder stackIn_18_1 = null;
        String stackIn_19_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var13_int = 0;
        RuntimeException var13 = null;
        int[] var15 = null;
        try {
          this.field_k = param6;
          this.field_c = param2;
          stackIn_4_1 = (param10);
          this.field_b = stackIn_4_1;
          this.field_A = param5;
          this.field_v = param0;
          this.field_g = param1;
          this.field_r = param8;
          this.field_i = param3;
          this.field_j = param4;
          this.field_y = param7;
          stackIn_7_1 = (param9);
          this.field_C = stackIn_7_1;
          var13_int = param11.length;
          this.field_q = new int[var13_int];
          this.field_e = new int[var13_int];
          for (var14 = 0; var14 < var13_int; var14++) {
            var15 = param11[var14];
            if (var15.length != 1) {
              if (var15.length != 2) {
                throw new RuntimeException();
              }
              this.field_q[var14] = var15[0];
              this.field_e[var14] = var15[1];
            } else {
              this.field_q[var14] = var15[0];
              this.field_e[var14] = 1;
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var13 = decompiledCaughtException;
          stackIn_18_0 = var13;
          stackIn_18_1 = new StringBuilder().append("ac.<init>(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(',').append(param6).append(',').append(param7).append(',').append(param8).append(',').append(param9).append(',').append(param10).append(',');
          if (param11 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_18_0), ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(')').toString());
        }
    }

    static {
        field_h = "SUCCESS";
        field_f = "You must once have charged <%0> Orbs of Mastery at one time to earn the title of <%1>.";
        field_D = "An error has occurred retrieving the Renown Table.";
        field_n = null;
    }
}
