/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AccountPayloadAndStartupSupport {
    static String[] field_b;
    static String[] field_a;
    static IntrusiveDeque field_c;
    static int field_d;

    final static void writeEncryptedCredentialBlocks(int param0, int param1, java.math.BigInteger param2, PacketBuffer param3, int param4, java.math.BigInteger param5, byte[] param6) {
        RuntimeException stackIn_24_0 = null;
        StringBuilder stackIn_24_1 = null;
        String stackIn_25_2 = null;
        StringBuilder stackIn_27_1 = null;
        String stackIn_28_2 = null;
        StringBuilder stackIn_30_1 = null;
        String stackIn_31_2 = null;
        StringBuilder stackIn_33_1 = null;
        String stackIn_34_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var7_int = 0;
        RuntimeException var7 = null;
        int[] var8 = null;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int[] var12 = null;
        int[] var13 = null;
        int var9Lifetime1;
        var10 = Chess.field_G;
        try {
          var7_int = AccountNameAvailabilityValidator.roundUpToEightBytes(false, param1);
          if (null == ClientContextException.field_j) {
            ClientContextException.field_j = new java.security.SecureRandom();
          }
          var13 = new int[4];
          var12 = var13;
          var8 = var12;
          if (param4 != -21105) {
            return;
          }
          for (var9 = 0; var9 < 4; var9++) {
            var8[var9] = ClientContextException.field_j.nextInt();
          }
          if (LoginBootstrapSupport.field_g == null ||
            !(var7_int <= LoginBootstrapSupport.field_g.data.length)) {
            LoginBootstrapSupport.field_g = new PacketBuffer(var7_int);
          }
          LoginBootstrapSupport.field_g.position = 0;
          LoginBootstrapSupport.field_g.writeBytes(param6, (byte) -45, param0, param1);
          LoginBootstrapSupport.field_g.padZerosTo((byte) -54, var7_int);
          LoginBootstrapSupport.field_g.encryptXtea(var13, 12246);
          if (AccountRequestText.field_c == null ||
            !(AccountRequestText.field_c.data.length >= 100)) {
            AccountRequestText.field_c = new PacketBuffer(100);
          }
          AccountRequestText.field_c.position = 0;
          AccountRequestText.field_c.writeByte(10, (byte) 94);
          var11 = 0;
          var9Lifetime1 = var11;
          while (4 > var11) {
            AccountRequestText.field_c.writeInt(var13[var11], (byte) -81);
            var11++;
          }
          AccountRequestText.field_c.writeShort(param1, 94);
          AccountRequestText.field_c.applyRsa(param2, param5, (byte) 76);
          param3.writeBytes(AccountRequestText.field_c.data, (byte) -45, 0, AccountRequestText.field_c.position);
          param3.writeBytes(LoginBootstrapSupport.field_g.data, (byte) -45, 0, LoginBootstrapSupport.field_g.position);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7 = decompiledCaughtException;
          stackIn_24_0 = var7;
          stackIn_24_1 = new StringBuilder().append("ni.A(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_25_2 = "null";
          } else {
            stackIn_25_2 = "{...}";
          }
          stackIn_27_1 = ((StringBuilder) (Object) stackIn_24_1).append(stackIn_25_2).append(',');
          if (param3 == null) {
            stackIn_28_2 = "null";
          } else {
            stackIn_28_2 = "{...}";
          }
          stackIn_30_1 = ((StringBuilder) (Object) stackIn_27_1).append(stackIn_28_2).append(',').append(param4).append(',');
          if (param5 == null) {
            stackIn_31_2 = "null";
          } else {
            stackIn_31_2 = "{...}";
          }
          stackIn_33_1 = ((StringBuilder) (Object) stackIn_30_1).append(stackIn_31_2).append(',');
          if (param6 == null) {
            stackIn_34_2 = "null";
          } else {
            stackIn_34_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_24_0), ((StringBuilder) (Object) stackIn_33_1).append(stackIn_34_2).append(')').toString());
        }
    }

    final static void advanceStartupLogoAtCompletion(int param0) {
        if (LobbyActionAndBoardResources.field_a != param0 - BoundedRandomAccessFile.field_i &&
          LobbyActionAndBoardResources.field_a == -BoundedRandomAccessFile.field_i + 250) {
        }
        LobbyActionAndBoardResources.field_a = LobbyActionAndBoardResources.field_a + 1;
    }

    public static void clearStaticReferences(int param0) {
        field_c = null;
        field_b = null;
        if (param0 != 0) {
          return;
        }
        field_a = null;
    }

    static {
        field_a = new String[]{"£3.20", "€4.25", "US$ 5.00", "Can$ 4.95", "Aus$ 6.50", "Krn 29.95", "", "Rp 160", "Rng 17.95", "NZ$ 7.95", "SG$ 6.95", "Krn 44.95", "R$ 7,00"};
        field_b = new String[]{null, "to discard it and<nbsp>continue.", "to discard it and<nbsp>continue.", "to discard them and<nbsp>continue.", "to discard them and<nbsp>continue.", "to discard them and<nbsp>continue.", "to discard them and<nbsp>continue.", "to discard them and<nbsp>continue."};
        field_c = new IntrusiveDeque();
    }
}
