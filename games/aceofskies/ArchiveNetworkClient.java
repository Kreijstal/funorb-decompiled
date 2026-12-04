/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class ArchiveNetworkClient {
    static String field_q;
    SecondaryNodeDeque field_b;
    static int field_c;
    SecondaryNodeDeque field_g;
    static TextureCombineSource field_i;
    SecondaryNodeDeque field_d;
    SecondaryNodeDeque field_n;
    static FullscreenNoticeType field_o;
    long field_m;
    int field_p;
    PacketBuffer field_l;
    byte field_k;
    volatile int field_j;
    static RenderStateStack field_f;
    PacketBuffer field_h;
    volatile int field_e;
    NetworkArchiveRequest field_a;

    final static int getMenuContentHeight(int param0) {
        if (param0 > -70) {
          ArchiveNetworkClient.showReconnectLoginDialog(116);
          return OpenGlIndexBuffer.field_q;
        }
        return OpenGlIndexBuffer.field_q;
    }

    public static void clearArchiveNetworkSharedReferences(int param0) {
        field_f = null;
        field_i = null;
        field_q = null;
        if (param0 != 6) {
          ArchiveNetworkClient.getMenuContentHeight(26);
          field_o = null;
          return;
        }
        field_o = null;
    }

    static long bitwiseXor(long param0, long param1) {
        return param0 ^ param1;
    }

    abstract boolean pollNetwork(int param0);

    final int getPriorityRequestCount(int param0) {
        if (param0 == -1048142560) {
          return this.field_b.countWithOffset(0) + this.field_g.countWithOffset(0);
        }
        this.field_b = (SecondaryNodeDeque) null;
        return this.field_b.countWithOffset(0) + this.field_g.countWithOffset(0);
    }

    final NetworkArchiveRequest enqueueRequest(int param0, int param1, int param2, boolean param3, byte param4) {
        long var6 = (long)param1 + ((long)param0 << 32);
        NetworkArchiveRequest var8 = new NetworkArchiveRequest();
        NetworkArchiveRequest stackIn_2_0 = var8;
        boolean stackIn_3_1 = (!param3) ? false : true;
        stackIn_2_0.field_q = stackIn_3_1;
        var8.secondaryKey = var6;
        var8.field_z = param4;
        if (param2 != -21) {
          this.field_d = (SecondaryNodeDeque) null;
        }
        if (!param3) {
          if (20 <= this.getPrefetchRequestCount(-116)) {
            throw new RuntimeException();
          }
          this.field_d.addLast(2, var8);
          return var8;
        }
        if (this.getPriorityRequestCount(-1048142560) >= 20) {
          throw new RuntimeException();
        }
        this.field_b.addLast(2, var8);
        return var8;
    }

    final boolean isPriorityQueueFull(boolean param0) {
        if (!param0) {
          return this.getPriorityRequestCount(-1048142560) >= 20 ? true : false;
        }
        this.getPrefetchRequestCount(53);
        return this.getPriorityRequestCount(-1048142560) >= 20 ? true : false;
    }

    abstract void resetAfterValidationFailure(byte param0);

    final static void showReconnectLoginDialog(int param0) {
        if (!TextureCoordinateGenerationMode.field_a) {
          throw new IllegalStateException();
        }
        if (InstrumentPatch.field_m != null) {
          InstrumentPatch.field_m.closeDialog((byte) 9);
          String var2 = ClientConnectionAndThemeState.getLoginIdentifierPrefill(param0 ^ 118);
          if (param0 != -21) {
            field_i = (TextureCombineSource) null;
            OpenGlMaterialEffectManager.field_b = new LoginPanel(var2, (String) null, true, false, false);
            AgeValidator.field_f.showDialog(ClientException.field_d, 0);
            ClientException.field_d.replaceContent(OpenGlMaterialEffectManager.field_b, -30244);
            ClientException.field_d.finishResize((byte) 85);
            return;
          }
          OpenGlMaterialEffectManager.field_b = new LoginPanel(var2, (String) null, true, false, false);
          AgeValidator.field_f.showDialog(ClientException.field_d, 0);
          ClientException.field_d.replaceContent(OpenGlMaterialEffectManager.field_b, -30244);
          ClientException.field_d.finishResize((byte) 85);
          return;
        }
        String var3 = ClientConnectionAndThemeState.getLoginIdentifierPrefill(param0 ^ 118);
        if (param0 == -21) {
          OpenGlMaterialEffectManager.field_b = new LoginPanel(var3, (String) null, true, false, false);
          AgeValidator.field_f.showDialog(ClientException.field_d, 0);
          ClientException.field_d.replaceContent(OpenGlMaterialEffectManager.field_b, -30244);
          ClientException.field_d.finishResize((byte) 85);
          return;
        }
        field_i = (TextureCombineSource) null;
        OpenGlMaterialEffectManager.field_b = new LoginPanel(var3, (String) null, true, false, false);
        AgeValidator.field_f.showDialog(ClientException.field_d, 0);
        ClientException.field_d.replaceContent(OpenGlMaterialEffectManager.field_b, -30244);
        ClientException.field_d.finishResize((byte) 85);
    }

    abstract void close(byte param0);

    final boolean isPrefetchQueueFull(byte param0) {
        int var2 = -97 % ((param0 + 51) / 52);
        return this.getPrefetchRequestCount(-95) >= 20 ? true : false;
    }

    abstract void attachSocket(int param0, boolean param1, Object param2);

    final int getPrefetchRequestCount(int param0) {
        if (param0 <= -69) {
          return this.field_d.countWithOffset(0) + this.field_n.countWithOffset(0);
        }
        field_c = 121;
        return this.field_d.countWithOffset(0) + this.field_n.countWithOffset(0);
    }

    ArchiveNetworkClient() {
        this.field_b = new SecondaryNodeDeque();
        this.field_g = new SecondaryNodeDeque();
        this.field_d = new SecondaryNodeDeque();
        this.field_n = new SecondaryNodeDeque();
        this.field_l = new PacketBuffer(6);
        this.field_j = 0;
        this.field_k = (byte) 0;
        this.field_e = 0;
        this.field_h = new PacketBuffer(10);
    }

    static {
        field_q = "radar_sweep_oneshot";
        field_i = new TextureCombineSource();
        field_o = new FullscreenNoticeType();
        field_f = null;
    }
}
