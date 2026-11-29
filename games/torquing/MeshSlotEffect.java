/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MeshSlotEffect {
    private SceneMeshBatch field_d;
    private int field_b;
    static AchievementStateRequest field_c;
    LitModelMesh field_a;

    final static boolean pollSimulatedPacketDelay(int[] param0, byte param1) {
        int var5_int = 0;
        int var6 = 0;
        int stackIn_20_0 = 0;
        RuntimeException stackIn_41_0 = null;
        StringBuilder stackIn_41_1 = null;
        String stackIn_42_2 = null;
        RuntimeException decompiledCaughtException = null;
        long var2_long = 0L;
        RuntimeException var2 = null;
        DelayedIncomingPacket var4_ref_ai = null;
        int var4 = 0;
        DelayedIncomingPacket var5 = null;
        int var7 = 0;
        var7 = Torquing.field_u;
        try {
          if (Cp1252ExtensionTable.field_a != InheritedWidgetStyle.field_cb) {
            return false;
          }
          var2_long = ClientClock.correctedCurrentTimeMillis(-1);
          if (param1 != 21) {
            return false;
          }
          if (NormalMapTextureOperation.field_x != 0 &&
            ResizableModalDialog.field_E < 0) {
            var4_ref_ai = (DelayedIncomingPacket) (DelayedPacketQueue.field_c.beginBackward(param1 - 21));
            if (var4_ref_ai != null &&
              var4_ref_ai.field_n < var2_long) {
              var4_ref_ai.unlink(0);
              PacketReceiveState.field_a = var4_ref_ai.field_k.length;
              ScaledVectorShape.field_d.position = 0;
              for (var5_int = 0; var5_int < PacketReceiveState.field_a; var5_int++) {
                ScaledVectorShape.field_d.payload[var5_int] = var4_ref_ai.field_k[var5_int];
              }
              UrlRequest.field_d = IntrusiveNodeHashTable.field_f;
              IntrusiveNodeHashTable.field_f = ProceduralTextureArchive.field_h;
              ProceduralTextureArchive.field_h = AchievementUnlockState.field_e;
              AchievementUnlockState.field_e = var4_ref_ai.field_j;
              return true;
            }
          }
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_41_0 = var2;
          stackIn_41_1 = new StringBuilder().append("kg.C(");
          if (param0 == null) {
            stackIn_42_2 = "null";
          } else {
            stackIn_42_2 = "{...}";
          }
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_41_0), ((StringBuilder) (Object) stackIn_41_1).append(stackIn_42_2).append(',').append(param1).append(')').toString());
        }
        stackIn_20_0 = ResizableModalDialog.field_E;
        try {
          while (true) {
            if (stackIn_20_0 < 0) {
              ScaledVectorShape.field_d.position = 0;
              if (!BufferedSocket.pollPacketBytes(1, param1 - 21)) {
                return false;
              }
              ResizableModalDialog.field_E = ScaledVectorShape.field_d.readCipheredOpcode(true);
              ScaledVectorShape.field_d.position = 0;
              PacketReceiveState.field_a = param0[ResizableModalDialog.field_E];
            }
            if (!IncomingPacketSupport.isIncomingPayloadReady(param1 ^ 23)) {
              return false;
            }
            if (NormalMapTextureOperation.field_x == 0) {
              UrlRequest.field_d = IntrusiveNodeHashTable.field_f;
              IntrusiveNodeHashTable.field_f = ProceduralTextureArchive.field_h;
              ProceduralTextureArchive.field_h = AchievementUnlockState.field_e;
              AchievementUnlockState.field_e = ResizableModalDialog.field_E;
              ResizableModalDialog.field_E = -1;
              return true;
            }
            var4 = NormalMapTextureOperation.field_x;
            if (0.0 != ConstantMonochromeTextureOperation.field_s) {
              var4 = (int)((double)var4 + AudioService.field_d.nextGaussian() * ConstantMonochromeTextureOperation.field_s);
              if (var4 < 0) {
                var4 = 0;
              }
            }
            var5 = new DelayedIncomingPacket((long)var4 + var2_long, ResizableModalDialog.field_E, new byte[PacketReceiveState.field_a]);
            for (var6 = 0; PacketReceiveState.field_a > var6; var6++) {
              var5.field_k[var6] = ScaledVectorShape.field_d.payload[var6];
            }
            DelayedPacketQueue.field_c.addFirst((byte) 54, var5);
            ResizableModalDialog.field_E = -1;
            stackIn_20_0 = ResizableModalDialog.field_E;
          }
        } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
          decompiledCaughtException = decompiledCaughtParameter1;
          var2 = decompiledCaughtException;
          stackIn_41_0 = var2;
          stackIn_41_1 = new StringBuilder().append("kg.C(");
          if (param0 == null) {
            stackIn_42_2 = "null";
          } else {
            stackIn_42_2 = "{...}";
          }
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_41_0), ((StringBuilder) (Object) stackIn_41_1).append(stackIn_42_2).append(',').append(param1).append(')').toString());
        }
    }

    final static void resetMouseInputQueue(int param0) {
        MouseInputHandler.field_e = new IntrusiveDeque();
        if (param0 < 81) {
          field_c = (AchievementStateRequest) null;
        }
    }

    final void advanceAndExpireMeshEffect(boolean param0) {
        short dupTemp$0 = 0;
        if (this.field_a != null) {
          dupTemp$0 = (short)(this.field_a.field_z[0] + 1);
          this.field_a.field_z[0] = dupTemp$0;
          if (dupTemp$0 % 16 == 0) {
            this.field_a = null;
            this.field_d.disableMeshSlot(this.field_b);
          }
        }
        if (!param0) {
          field_c = (AchievementStateRequest) null;
        }
    }

    MeshSlotEffect(SceneMeshBatch param0, int param1, int param2) {
        MeshGeometry var4 = null;
        Model var5 = null;
        try {
          this.field_b = param1;
          this.field_d = param0;
          var4 = new MeshGeometry(1, 1, 0);
          var4.findOrAddVertex(0, 0, 0);
          var4.addFace(0, 0, 0, (byte) 0, (byte) 0, (short)param2, (short) -1);
          this.field_a = (LitModelMesh) (var4.createModel(80, 1365, -1, -12, 12));
          this.field_a.field_z[0] = (short)param2;
          var5 = new Model();
          var5.field_k = this.field_a;
          param0.setMeshSlotModel(param1, var5);
        } catch (RuntimeException runtimeException) {
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) runtimeException), "kg.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ')');
        }
    }

    final static int getStartupArchiveProgress(byte param0) {
        if (HashNoiseTextureOperation.field_x < 2) {
          return 0;
        }
        if (0 == ImageProducerRasterBuffer.field_i) {
          if (!AppletHostSupport.field_a.ensureIndexLoaded(-12749)) {
            return 20;
          }
          if (!AppletHostSupport.field_a.tryLoadGroupByName(true, "commonui")) {
            return 40;
          }
          if (!CrossGradientTextureOperation.field_v.ensureIndexLoaded(-12749)) {
            return 50;
          }
          if (!CrossGradientTextureOperation.field_v.tryLoadGroupByName(true, "commonui")) {
            return 60;
          }
          if (!DottedFocusRenderer.field_a.ensureIndexLoaded(-12749)) {
            return 70;
          }
          if (!DottedFocusRenderer.field_a.tryLoadAllGroups(-19375)) {
            return 80;
          }
        } else {
          if (UnderlinedTextRenderer.field_f != null) {
            if (!UnderlinedTextRenderer.field_f.ensureIndexLoaded(-12749)) {
              return 14;
            }
            if (!UnderlinedTextRenderer.field_f.hasGroupName((byte) -37, "")) {
              return 29;
            }
            if (!UnderlinedTextRenderer.field_f.tryLoadGroupByName(true, "")) {
              return 29;
            }
          }
          if (!AppletHostSupport.field_a.ensureIndexLoaded(-12749)) {
            return 43;
          }
          if (!AppletHostSupport.field_a.tryLoadGroupByName(true, "commonui")) {
            return 57;
          }
          if (!CrossGradientTextureOperation.field_v.ensureIndexLoaded(-12749)) {
            return 71;
          }
          if (!CrossGradientTextureOperation.field_v.tryLoadGroupByName(true, "commonui")) {
            return 80;
          }
          if (!DottedFocusRenderer.field_a.ensureIndexLoaded(-12749)) {
            return 82;
          }
          if (!DottedFocusRenderer.field_a.tryLoadAllGroups(param0 - 19424)) {
            return 86;
          }
        }
        if (param0 != 49) {
          MeshSlotEffect.resetMouseInputQueue(49);
        }
        return 100;
    }

    public static void clearStaticReferences(byte param0) {
        if (param0 != -64) {
          int[] var2 = (int[]) null;
          MeshSlotEffect.pollSimulatedPacketDelay((int[]) null, (byte) 104);
        }
        field_c = null;
    }

    static {
    }
}
