/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class SpriteToggleButton extends MenuControl {
    static AccountCreationStage field_w;
    private IndexedSprite field_r;
    int field_z;
    private String field_q;
    int field_y;
    private IndexedSprite field_v;
    boolean field_t;
    static int field_s;
    static int[] field_u;
    BitmapFont field_x;

    final static int getStartupAudioBufferMillis(int param0) {
        if (param0 != 24089) {
          return 10;
        }
        return SoundCache.field_c;
    }

    public static void clearStaticReferences(int param0) {
        field_w = null;
        field_u = null;
        if (param0 <= 107) {
          field_u = (int[]) null;
        }
    }

    final void updateToggleInput(int param0) {
        if (param0 <= 8) {
          String var3 = (String) null;
          SpriteToggleButton.reverseString((String) null, 32);
        }
        if (!this.field_k) {
          this.field_c = false;
          return;
        }
        if (!this.containsPointer((byte) 122)) {
          return;
        }
        if (!this.field_c &&
          LoginCredentials.field_f == 1) {
          this.field_t = !this.field_t ? true : false;
        }
        this.field_c = LoginCredentials.field_f == 1 ? true : false;
    }

    final void drawSpriteToggle(byte param0) {
        SoftwareRasterizer.saveClip(AwardListRequest.field_q);
        SoftwareRasterizer.setClip(this.field_l, this.field_a, this.field_n + this.field_l, this.field_a + this.field_d);
        IndexedSprite var2 = this.field_t ? this.field_r : this.field_v;
        var2.draw(this.field_l, this.field_a);
        if (param0 >= -17) {
          String var3 = (String) null;
          SpriteToggleButton.reverseString((String) null, -66);
        }
        if (null != this.field_x) {
          this.field_x.drawString(this.field_q, this.field_l + var2.field_c + 5, this.field_x.field_N / 2 + (this.field_a + var2.field_a / 2), this.field_y, this.field_z);
        }
        SoftwareRasterizer.restoreClip(AwardListRequest.field_q);
    }

    final static String reverseString(String param0, int param1) {
        int var4 = 0;
        int var2_int = 0;
        RuntimeException var2 = null;
        char[] var3 = null;
        int var5 = 0;
        String stackIn_7_0 = null;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        var5 = fleas.field_A ? 1 : 0;
        try {
          var2_int = param0.length();
          var3 = new char[var2_int];
          for (var4 = 0; var4 < var2_int; var4++) {
            var3[-var4 + (-1 + var2_int)] = param0.charAt(var4);
          }
          if (param1 != 5) {
            field_w = (AccountCreationStage) null;
          }
          stackIn_7_0 = new String(var3);
          return stackIn_7_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_10_0 = var2;
          stackIn_10_1 = new StringBuilder().append("rk.C(");
          if (param0 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param1).append(')').toString());
        }
    }

    SpriteToggleButton(int param0, int param1, IndexedSprite param2, IndexedSprite param3, String param4, BitmapFont param5) {
        this.field_t = false;
        try {
          this.field_q = param4;
          this.field_x = param5;
          this.field_r = param3;
          this.field_l = param0;
          this.field_v = param2;
          this.field_a = param1;
          this.field_n = this.field_r.field_c + 5 + this.field_x.stringWidth(this.field_q);
          this.field_d = this.field_r.field_a;
        } catch (RuntimeException runtimeException) {
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) runtimeException), "rk.<init>(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ',' + (param3 != null ? "{...}" : "null") + ',' + (param4 != null ? "{...}" : "null") + ',' + (param5 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_w = new AccountCreationStage();
        field_u = new int[5];
    }
}
