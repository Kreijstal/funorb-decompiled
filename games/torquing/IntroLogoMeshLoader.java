/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class IntroLogoMeshLoader {
    final static void loadIntroLogoMeshes(int param0, ResourceArchive param1) {
        int var3 = 0;
        int var4 = 0;
        VertexMesh var5 = null;
        int[] var6 = null;
        int var7 = 0;
        LevelCompletionUpdate var8 = null;
        IsaacPacketBuffer var9 = null;
        int var10 = 0;
        IsaacPacketBuffer var11 = null;
        RuntimeException stackIn_12_0 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        int var4Lifetime1;
        var7 = Torquing.field_u;
        try {
          var9 = new IsaacPacketBuffer(param1.getFileByName(-125, "", "logo.fo3d"));
          var11 = var9;
          var3 = var11.readUnsignedByte((byte) -101);
          var11.beginBitAccess((byte) -100);
          FrameTimer.field_d = LoginPanel.decodeStartupLogoMaterials((byte) -59, var11);
          MenuSelectionInput.field_a = new VertexMesh[var3];
          MembershipTextResources.field_d = new int[var3][];
          for (var4 = 0; var4 < var3; var4++) {
            MenuSelectionInput.field_a[var4] = MenuScreen.decodePackedVertexMesh(255, var9);
          }
          var11.endBitAccess(-128);
          if (param0 != 6) {
            var8 = (LevelCompletionUpdate) null;
            IntroLogoMeshLoader.queueLevelCompletionUpdate((byte) -43, -40, (LevelCompletionUpdate) null);
          }
          var10 = 0;
          var4Lifetime1 = var10;
          while (var10 < var3) {
            var5 = MenuSelectionInput.field_a[var10];
            var5.scaleVertices(1, 6, 6, 6, (byte) -123);
            var5.computeBounds(32767);
            var6 = new int[]{var5.field_g + var5.field_A >> 1, var5.field_H + var5.field_x >> 1, var5.field_p + var5.field_e >> 1};
            MembershipTextResources.field_d[var10] = var6;
            var5.translate(-var6[2], (byte) -6, -var6[0], -var6[1]);
            var10++;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_12_0 = var2;
          stackIn_12_1 = new StringBuilder().append("le.B(").append(param0).append(',');
          if (param1 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(')').toString());
        }
    }

    final static void queueLevelCompletionUpdate(byte param0, int param1, LevelCompletionUpdate param2) {
        if (param0 < 82) {
          return;
        }
        try {
          ToneCurveTextureOperation.field_z.addFirst((byte) 54, param2);
          LongArrayPoolEntry.sendLevelCompletionUpdate(32, param1, param2);
        } catch (RuntimeException runtimeException) {
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) runtimeException), "le.A(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    static {
    }
}
