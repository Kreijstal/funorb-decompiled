/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class tj extends IntrusiveNode {
    static int[] field_m;
    static String field_j;
    int field_k;
    static Sprite[] field_n;
    static int field_l;

    public static void clearStaticReferences(int param0) {
        if (param0 == -36) {
          field_j = null;
          field_n = null;
          field_m = null;
          return;
        }
        tj.clearStaticReferences(-48);
        field_j = null;
        field_n = null;
        field_m = null;
    }

    tj(int param0) {
        this.field_k = param0;
    }

    final static TextureOperation createTextureOperation(int param0, int param1) {
        int var2;
        int var3;
        var3 = Torquing.field_u;
        var2 = param0;
        if (0 == var2) {
          return (TextureOperation) ((Object) new u());
        }
        if (1 == var2) {
          return (TextureOperation) ((Object) new po());
        }
        if (var2 == 2) {
          return (TextureOperation) ((Object) new wn());
        }
        if (var2 == 3) {
          return (TextureOperation) ((Object) new so());
        }
        if (var2 == 4) {
          return (TextureOperation) ((Object) new qn());
        }
        if (var2 == 5) {
          return (TextureOperation) ((Object) new te());
        }
        if (var2 == 6) {
          return (TextureOperation) ((Object) new qo());
        }
        if (7 == var2) {
          return (TextureOperation) ((Object) new ee());
        }
        if (var2 == 8) {
          return (TextureOperation) ((Object) new kc());
        }
        if (9 == var2) {
          return (TextureOperation) ((Object) new nb());
        }
        if (var2 == 10) {
          return (TextureOperation) ((Object) new hm());
        }
        if (11 == var2) {
          return (TextureOperation) ((Object) new lk());
        }
        if (12 == var2) {
          return (TextureOperation) ((Object) new sd());
        }
        if (var2 == 13) {
          return (TextureOperation) ((Object) new b());
        }
        if (var2 == 14) {
          return (TextureOperation) ((Object) new eg());
        }
        if (var2 == 15) {
          return (TextureOperation) ((Object) new qg());
        }
        if (var2 == 16) {
          return (TextureOperation) ((Object) new bd());
        }
        if (var2 == 17) {
          return (TextureOperation) ((Object) new mo());
        }
        if (var2 == 18) {
          return (TextureOperation) ((Object) new lc());
        }
        if (var2 == 19) {
          return (TextureOperation) ((Object) new mi());
        }
        if (var2 == 20) {
          return (TextureOperation) ((Object) new go());
        }
        if (var2 == 21) {
          return (TextureOperation) ((Object) new ql());
        }
        if (var2 == 22) {
          return (TextureOperation) ((Object) new ea());
        }
        if (var2 == 23) {
          return (TextureOperation) ((Object) new ch());
        }
        if (var2 == 24) {
          return (TextureOperation) ((Object) new pl());
        }
        if (25 == var2) {
          return (TextureOperation) ((Object) new cq());
        }
        if (var2 == 26) {
          return (TextureOperation) ((Object) new jg());
        }
        if (var2 == 27) {
          return (TextureOperation) ((Object) new wp());
        }
        if (28 == var2) {
          return (TextureOperation) ((Object) new rg());
        }
        if (29 == var2) {
          return (TextureOperation) ((Object) new s());
        }
        if (var2 == 30) {
          return (TextureOperation) ((Object) new mf());
        }
        if (var2 == 31) {
          return (TextureOperation) ((Object) new hb());
        }
        if (var2 == 32) {
          return (TextureOperation) ((Object) new nl());
        }
        if (var2 == 33) {
          return (TextureOperation) ((Object) new wh());
        }
        if (var2 == 34) {
          return (TextureOperation) ((Object) new rj());
        }
        if (var2 == 35) {
          return (TextureOperation) ((Object) new wb());
        }
        if (36 == var2) {
          return (TextureOperation) ((Object) new od());
        }
        if (37 == var2) {
          return (TextureOperation) ((Object) new vk());
        }
        if (var2 == 38) {
          return (TextureOperation) ((Object) new rd());
        }
        if (var2 == 39) {
          return (TextureOperation) ((Object) new ro());
        }
        if (param1 == 37) {
          return null;
        }
        return (TextureOperation) null;
    }

    static {
        field_m = new int[4];
    }
}
