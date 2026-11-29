/*
 * Decompiled by CFR-JS 0.4.0.
 */
class AccountIdCredentials extends LoginCredentials {
    private String field_k;
    private long field_h;
    static FieldValidationState field_g;
    static int[] field_j;
    static String field_f;
    static String field_e;
    static AccountRequestState field_i;

    final static void drawBackgroundTileReveal(int param0, byte param1) {
        int var3 = 0;
        int var2_int = 0;
        int var6 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        int var4 = 0;
        int var5 = 0;
        String var7 = null;
        var6 = MonkeyPuzzle2.field_F ? 1 : 0;
        try {
          var2_int = param0 * 16 / 50;
          for (var3 = 0; var3 < 300; var3++) {
            if (var2_int > ArchiveShutdownAndResponseSupport.field_h[var3]) {
              var4 = var3 / 20;
              var5 = 32 * (var3 - var4 * 20);
              var4 = var4 * 32;
              SoftwareRasterizer.setClip(var5, var4, var5 + 32, var4 + 32);
              AchievementNoticeAndErrorSupport.field_i.drawOpaque(0, 0);
            }
          }
          SoftwareRasterizer.resetClip();
          if (param1 <= 69) {
            var7 = (String) null;
            AccountIdCredentials.matchesLocalDisplayName(-43, (String) null);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) var2), "f.F(" + param0 + ',' + param1 + ')');
        }
    }

    final static boolean matchesLocalDisplayName(int param0, String param1) {
        RuntimeException var2 = null;
        String var3 = null;
        CharSequence var4 = null;
        boolean stackIn_3_0 = false;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != -15189) {
            var3 = (String) null;
            AccountIdCredentials.matchesLocalDisplayName(-28, (String) null);
          }
          var4 = (CharSequence) ((Object) param1);
          stackIn_3_0 = DiskCacheWorker.field_f.equals(BoundedRandomAccessFile.normalizeAccountName((byte) 104, var4));
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_6_0 = var2;
          stackIn_6_1 = new StringBuilder().append("f.J(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    LoginCredentialKind getCredentialKind(boolean param0) {
        if (param0) {
          AccountIdCredentials.writeProgressMarker(57, -11);
        }
        return ModelMesh.field_g;
    }

    public static void clearAccountIdSupportReferences(byte param0) {
        field_e = null;
        field_j = null;
        field_g = null;
        field_f = null;
        if (param0 != -77) {
          String var2 = (String) null;
          AccountIdCredentials.matchesLocalDisplayName(-123, (String) null);
        }
        field_i = null;
    }

    final static void writeProgressMarker(int param0, int param1) {
        GamePacketBuffer var2 = SectorCacheStore.field_c;
        var2.writeCipheredByte(true, param0);
        if (param1 != 22492) {
          field_i = (AccountRequestState) null;
        }
        var2.writeByte(1, param1 - 71644);
        var2.writeByte(2, param1 - 71644);
    }

    AccountIdCredentials(long param0, String param1) {
        try {
          this.field_h = param0;
          this.field_k = param1;
        } catch (RuntimeException runtimeException) {
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) runtimeException), "f.<init>(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final void writeCredentials(int param0, PacketBuffer param1) {
        try {
          param1.writeLong(this.field_h, (byte) 117);
          int var3_int = 37 / ((-34 - param0) / 53);
          param1.writeBase38String(this.field_k, (byte) 90);
        } catch (RuntimeException runtimeException) {
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) runtimeException), "f.E(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_g = new FieldValidationState();
        field_j = new int[]{5, 5, 3, 1, 2, 3, 3, 1, 2, 3};
        field_e = "Quit";
        field_f = "You are not currently logged in to the<nbsp>game.";
        field_i = new AccountRequestState();
    }
}
