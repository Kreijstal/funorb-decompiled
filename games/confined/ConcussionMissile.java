/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ConcussionMissile extends AcceleratingProjectile {
    static String[] field_eb;
    static String field_fb;
    private DynamicLight field_db;
    static PcmSample field_bb;
    static volatile boolean field_cb;

    ConcussionMissile(GameSession param0, PlayerShip param1) {
        super(param0, param1, 0.4, 0.02, 64.0, AccountRegistrationPanel.field_cb);
        this.field_db = new DynamicLight((TunnelEntity) (this));
        try {
          AudioAndDisplayResourceSupport.playEntitySoundEffect(SocketConnector.field_a, 96, param1);
        } catch (RuntimeException runtimeException) {
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) runtimeException), "th.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    ConcussionMissile(GameSession param0, MovingTunnelEntity param1, double[] param2, double param3, double param4, double param5) {
        super(param0, param1, 0.4, 0.02, 8.0, param2, param3, param4, param5, AccountRegistrationPanel.field_cb);
        this.field_db = new DynamicLight((TunnelEntity) (this));
        try {
          AudioAndDisplayResourceSupport.playEntitySoundEffect(SocketConnector.field_a, 96, param1);
        } catch (RuntimeException runtimeException) {
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) runtimeException), "th.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ',' + param4 + ',' + param5 + ')');
        }
    }

    public static void clearDeclaredStaticReferences(int param0) {
        if (param0 == 256) {
          field_eb = null;
          field_bb = null;
          field_fb = null;
          return;
        }
        ConcussionMissile.clearDeclaredStaticReferences(97);
        field_eb = null;
        field_bb = null;
        field_fb = null;
    }

    final void drawInTunnel(PrimaryNodeDeque param0, double param1, int param2, TunnelCamera param3, DynamicLight param4) {
        int stackIn_8_0 = 0;
        RuntimeException stackIn_16_0 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        StringBuilder stackIn_19_1 = null;
        String stackIn_20_2 = null;
        StringBuilder stackIn_22_1 = null;
        String stackIn_23_2 = null;
        RuntimeException decompiledCaughtException = null;
        double[] var7 = null;
        RuntimeException var7_ref = null;
        double var8 = 0.0;
        double var10 = 0.0;
        double var12 = 0.0;
        int var14 = 0;
        double[] var15 = null;
        double[] var16 = null;
        double[] var17 = null;
        try {
          if (this.field_N) {
            return;
          }
          var17 = new double[12];
          var16 = var17;
          var15 = var16;
          var7 = var15;
          this.field_ab.writeRotationMatrix((byte) 91, var17);
          var8 = var17[9];
          if (param2 >= -5) {
            field_bb = (PcmSample) null;
          }
          var10 = var17[10];
          var12 = var17[11];
          stackIn_8_0 = (!(param3.field_N * var12 + (var10 * param3.field_H + param3.field_P * var8) > 0.0)) ? 0 : 1;
          var14 = stackIn_8_0;
          if (var14 != 0) {
            this.drawLitEntityModel(QuickChatParameterType.field_a, this.field_ab, param4, (byte) 64, param1, param0, param3, 512);
          }
          ProjectedSpriteSupport.drawProjectedAdditiveSprite(-(this.field_C * var8) + this.field_E, 0.2 * this.field_C, (byte) -11, 256, this.field_D - this.field_C * var12, -(this.field_C * var10) + this.field_t, InterfaceTextAndLoadingSupport.field_a, param1, param3);
          if (var14 != 0) {
            return;
          }
          this.drawLitEntityModel(QuickChatParameterType.field_a, this.field_ab, param4, (byte) 64, param1, param0, param3, 512);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7_ref = decompiledCaughtException;
          stackIn_16_0 = var7_ref;
          stackIn_16_1 = new StringBuilder().append("th.QA(");
          if (param0 == null) {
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
          stackIn_22_1 = ((StringBuilder) (Object) stackIn_19_1).append(stackIn_20_2).append(',');
          if (param4 == null) {
            stackIn_23_2 = "null";
          } else {
            stackIn_23_2 = "{...}";
          }
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) stackIn_16_0), ((StringBuilder) (Object) stackIn_22_1).append(stackIn_23_2).append(')').toString());
        }
    }

    final void collectEntityLights(PrimaryNodeDeque param0, byte param1) {
        double[] var13 = null;
        double[] var12 = null;
        double[] var11 = null;
        double var4 = 0.0;
        double var7 = 0.0;
        double var9 = 0.0;
        try {
          var13 = new double[12];
          var12 = var13;
          var11 = var12;
          double[] var3 = var11;
          this.field_ab.writeRotationMatrix((byte) 42, var13);
          var4 = var13[9];
          int var6 = -29 / ((param1 + 2) / 62);
          var7 = var13[10];
          var9 = var13[11];
          this.field_db.field_t = this.field_E - var4 * this.field_C;
          this.field_db.field_o = this.field_t - this.field_C * var7;
          this.field_db.field_u = 15.0;
          this.field_db.field_m = -var4;
          this.field_db.field_x = -var7;
          this.field_db.field_w = true;
          this.field_db.field_v = -var9;
          this.field_db.field_p = this.field_D - this.field_C * var9;
          param0.addLast((IntrusiveNode) (this.field_db), (byte) 125);
        } catch (RuntimeException runtimeException) {
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) runtimeException), "th.OA(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final void handleDestruction(int param0) {
        if (param0 == 26402) {
          ArchiveTimeoutAndEffectSupport.setEffectExtent(this.spawnExpandingBlast(param0 - 28786, AccountTextValue.field_b, 1.5, 0.002, 0.5), 4);
          return;
        }
        field_fb = (String) null;
        ArchiveTimeoutAndEffectSupport.setEffectExtent(this.spawnExpandingBlast(param0 - 28786, AccountTextValue.field_b, 1.5, 0.002, 0.5), 4);
    }

    static {
        field_eb = new String[]{"Loading text", "Lade Text", "Chargement du texte", "Carregando textos", "Tekst laden", "Cargando texto"};
        field_fb = "Name is available";
        field_cb = false;
    }
}
