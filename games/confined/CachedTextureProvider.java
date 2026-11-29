/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class CachedTextureProvider implements TextureProvider {
    static String[] field_h;
    static String field_b;
    private Texture[] field_e;
    private PrimaryNodeDeque field_f;
    private ResourceArchive field_a;
    private int field_g;
    private int field_c;
    private int field_d;

    public final int[] getTexturePixels(float param0, int param1, int param2) {
        Texture var8 = null;
        int var4 = -107 / ((param1 + 35) / 50);
        Texture var5 = this.field_e[param2];
        Texture var7 = var5;
        var7 = var5;
        if (var5 == null) {
          return null;
        }
        if (var5.field_t != null) {
          if (param0 == var5.field_o) {
            this.field_f.addFirst(var5, -1);
            return var5.field_t;
          }
          var5.unlink(true);
          var5.releaseTexturePixels();
          this.field_c = this.field_c + 1;
        }
        if (!var5.buildTexturePixels(param0, this.field_g, this.field_a)) {
          return null;
        }
        if (this.field_c == 0) {
          var8 = (Texture) (this.field_f.removeLast((byte) 101));
          var8.releaseTexturePixels();
          this.field_f.addFirst(var5, -1);
          return var5.field_t;
        }
        this.field_c = this.field_c - 1;
        this.field_f.addFirst(var5, -1);
        return var5.field_t;
    }

    final static void consumeFourWordAccountReply(int param0) {
        LoginFactoryAndRuntimeSupport var1 = (LoginFactoryAndRuntimeSupport) (IsaacRandom.field_a.beginForward(-115));
        if (var1 == null) {
          ProjectedBeam.closeAccountConnection(120);
          return;
        }
        CipherPacketBuffer var2 = QuickChatParameterType.field_c;
        var2.readInt((byte) 72);
        var2.readInt((byte) 40);
        var2.readInt((byte) 100);
        var2.readInt((byte) 80);
        var1.unlink(true);
        if (param0 != -251) {
          CachedTextureProvider.clearStaticReferences(-118);
          return;
        }
    }

    public final boolean hasTexture(int param0, int param1) {
        if (param1 != 1) {
          this.field_d = -103;
          return true;
        }
        return true;
    }

    final static void clearSharedMouseHandler(byte param0) {
        Object var1 = null;
        Throwable var2 = null;
        Throwable decompiledCaughtException = null;
        if (param0 != -58) {
          CachedTextureProvider.hasStartupLogoFinished((byte) -7);
        }
        if (null == EntityMotionSnapshot.field_p) {
          return;
        }
        var1 = EntityMotionSnapshot.field_p;
        synchronized (var1) {
          EntityMotionSnapshot.field_p = null;
        }
    }

    final static boolean hasStartupLogoFinished(byte param0) {
        if (param0 != 27) {
          field_b = (String) null;
          return GuestPlayConfirmationForm.field_H > 250 ? true : false;
        }
        return GuestPlayConfirmationForm.field_H > 250 ? true : false;
    }

    public final boolean isTextureSize64(boolean param0, int param1) {
        if (param0) {
          this.hasTexture(51, -31);
          return this.field_g == 64 ? true : false;
        }
        return this.field_g == 64 ? true : false;
    }

    public final int getAverageTextureColor(int param0, int param1) {
        if (param0 != 0) {
          this.field_a = (ResourceArchive) null;
          if (this.field_e[param1] != null) {
            return this.field_e[param1].field_s;
          }
          return 0;
        }
        if (this.field_e[param1] != null) {
          return this.field_e[param1].field_s;
        }
        return 0;
    }

    public final int getTextureAlphaMode(int param0, byte param1) {
        if (param1 != -85) {
          return 80;
        }
        if (this.field_e[param0].field_r) {
          return 0;
        }
        return 1;
    }

    public static void clearStaticReferences(int param0) {
        if (param0 != 0) {
          field_b = (String) null;
          field_h = null;
          field_b = null;
          return;
        }
        field_h = null;
        field_b = null;
    }

    CachedTextureProvider(ResourceArchive param0, ResourceArchive param1, int param2, int param3) {
        int var7 = 0;
        int[] var5 = null;
        int var6 = 0;
        PacketBuffer var8 = null;
        int[] var10 = null;
        int[] var11 = null;
        int[] var12 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var5_ref = null;
        this.field_f = new PrimaryNodeDeque();
        this.field_g = 128;
        this.field_c = 0;
        try {
          this.field_a = param1;
          this.field_d = param2;
          this.field_c = this.field_d;
          this.field_g = param3;
          var12 = param0.getFileIds((byte) -65, 0);
          var11 = var12;
          var10 = var11;
          var5 = var10;
          var6 = var12.length;
          this.field_e = new Texture[param0.getFileCapacity(0, (byte) -73)];
          for (var7 = 0; var7 < var6; var7++) {
            var8 = new PacketBuffer(param0.getFile((byte) -2, 0, var12[var7]));
            this.field_e[var12[var7]] = new Texture(var8);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5_ref = decompiledCaughtException;
          stackIn_7_0 = var5_ref;
          stackIn_7_1 = new StringBuilder().append("hl.<init>(");
          if (param0 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          stackIn_10_1 = ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',');
          if (param1 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    static {
        field_b = "This page will be unlocked when you get the following achievement:";
        field_h = new String[]{null, "Or click", "Or click", "Or click", "Or click", "Or click", "Or click", "Or click"};
    }
}
