/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class PointerAndAppletSupport {
    static java.awt.Image field_b;
    static int field_a;

    final static RememberedLoginMethod readRememberedLoginMethod(java.applet.Applet param0, byte param1) {
        int var5 = 0;
        String var2 = null;
        RuntimeException var2_ref = null;
        int var3 = 0;
        RememberedLoginMethod[] var4 = null;
        RememberedLoginMethod var6 = null;
        int var7 = 0;
        RememberedLoginMethod stackIn_4_0 = null;
        RememberedLoginMethod stackIn_10_0 = null;
        RememberedLoginMethod stackIn_13_0 = null;
        RuntimeException stackIn_16_0 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        RuntimeException decompiledCaughtException = null;
        var7 = MonkeyPuzzle2.field_F ? 1 : 0;
        try {
          var3 = 13 / ((param1 - 49) / 51);
          var2 = DualLinkNodeDeque.getCookieValue(param0, 14278, "jagex-last-login-method");
          if (var2 == null) {
            stackIn_4_0 = RasterStateSnapshot.field_k;
            return stackIn_4_0;
          }
          var4 = DiskArchiveRequest.getRememberedLoginMethods(0);
          for (var5 = 0; var5 < var4.length; var5++) {
            var6 = var4[var5];
            if (var6.matchesLoginMethod(var2, -1)) {
              stackIn_10_0 = var6;
              return stackIn_10_0;
            }
          }
          stackIn_13_0 = RasterStateSnapshot.field_k;
          return stackIn_13_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          stackIn_16_0 = var2_ref;
          stackIn_16_1 = new StringBuilder().append("ei.A(");
          if (param0 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) stackIn_16_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(',').append(param1).append(')').toString());
        }
    }

    public static void clearStaticReferences(int param0) {
        if (param0 != -22787) {
          SoundCache var2 = (SoundCache) null;
          PointerAndAppletSupport.loadTrackerMusicById((ResourceArchive) null, (byte) 11, (SoundCache) null, 44, -94);
        }
        field_b = null;
    }

    final static void flushReflectionCheckReplies(int param0) {
        int fieldTemp$0 = 0;
        RuntimeException decompiledCaughtException = null;
        GamePacketBuffer var1 = null;
        RuntimeException var1_ref = null;
        int var2 = 0;
        int var3 = 0;
        var3 = MonkeyPuzzle2.field_F ? 1 : 0;
        try {
          if (param0 != 8) {
            field_a = 33;
          }
          var1 = SectorCacheStore.field_c;
          while (ModalDialogHost.isFirstReflectionCheckReady(0)) {
            var1.writeCipheredByte(true, 8);
            fieldTemp$0 = var1.position + 1;
            var1.position = var1.position + 1;
            var2 = fieldTemp$0;
            ResizableModalDialog.writeReflectionCheckReply(param0 ^ -93, var1);
            SectorCacheStore.field_c.backpatchByteLength(var1.position - var2, (byte) 31);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1_ref = decompiledCaughtException;
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) var1_ref), "ei.B(" + param0 + ')');
        }
    }

    final static TrackerMusicModule loadTrackerMusicById(ResourceArchive param0, byte param1, SoundCache param2, int param3, int param4) {
        byte[] var5 = null;
        RuntimeException var5_ref = null;
        int var6 = 0;
        byte[] var7 = null;
        TrackerMusicModule stackIn_4_0 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var7 = param0.getFile(255, param3, param4);
          var5 = var7;
          var6 = 16 / ((param1 - 67) / 42);
          if (var7 == null) {
            return null;
          }
          stackIn_4_0 = new TrackerMusicModule(new PacketBuffer(var7), param2);
          return stackIn_4_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5_ref = decompiledCaughtException;
          stackIn_7_0 = var5_ref;
          stackIn_7_1 = new StringBuilder().append("ei.D(");
          if (param0 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          stackIn_10_1 = ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    static {
        field_a = 0;
    }
}
