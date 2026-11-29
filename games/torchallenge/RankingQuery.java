/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class RankingQuery extends IntrusiveNode {
    static boolean[][] field_i;
    int field_m;
    static int[] field_j;
    int field_k;
    static String field_l;

    final static void writeLevelProgressQuery(LevelProgressRequest param0, int param1, int param2) {
        IsaacPacketBuffer var3 = null;
        try {
          var3 = TooltipAndWidgetTheme.field_s;
          var3.writeCipheredOpcode(25, param2);
          var3.writeByte(param1, (byte) 122);
          var3.writeByte(0, (byte) 122);
          var3.writeByte(param0.field_j, (byte) 122);
        } catch (RuntimeException runtimeException) {
          throw LocalizedClientText.wrapException((Throwable) ((Object) runtimeException), "ue.B(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ')');
        }
    }

    final static void buildMenuBorderSprites(byte param0) {
        int var1_int = 0;
        int var4 = 0;
        int var3 = 0;
        int var2 = 0;
        int[] var5 = null;
        int[] var6 = null;
        int var7 = 0;
        int var8 = 0;
        int var9 = TorChallenge.field_F ? 1 : 0;
        int[] var5Lifetime1;
        int[] var6Lifetime1;
        int var1_intLifetime1;
        int var4Lifetime1;
        int var2Lifetime1;
        int var7Lifetime1;
        int var8Lifetime1;
        int var8Lifetime2;
        int var3Lifetime1;
        try {
          DualLinkNodeDeque.field_h = new Sprite[8];
          var1_int = 0;
          DualLinkNodeDeque.field_h[5] = AchievementSubmission.field_i[6];
          DualLinkNodeDeque.field_h[2] = AchievementSubmission.field_i[2];
          DualLinkNodeDeque.field_h[0] = AchievementSubmission.field_i[0];
          DualLinkNodeDeque.field_h[7] = AchievementSubmission.field_i[8];
          var4 = 480 - AchievementSubmission.field_i[0].fullHeight * 2;
          var3 = 3;
          var2 = AchievementSubmission.field_i[0].fullHeight;
          DualLinkNodeDeque.field_h[3] = new Sprite(var3, 480);
          DualLinkNodeDeque.field_h[3].bindAsRenderTarget();
          SoftwareRasterizer.fillRectangleVerticalGradient(var1_int, var2, var3, var4, ModalDialogHost.field_H[0], ModalDialogHost.field_H[2]);
          SoftwareRasterizer.fillRectangleVerticalGradient(var1_int + 1, var2, 1, var4, GuestPlayConfirmationForm.field_N[0], GuestPlayConfirmationForm.field_N[2]);
          DualLinkNodeDeque.field_h[3].trimTransparentBorders();
          DualLinkNodeDeque.field_h[4] = new Sprite(var3, 480);
          DualLinkNodeDeque.field_h[4].bindAsRenderTarget();
          SoftwareRasterizer.fillRectangleVerticalGradient(var1_int, var2, var3, var4, ModalDialogHost.field_H[1], ModalDialogHost.field_H[3]);
          SoftwareRasterizer.fillRectangleVerticalGradient(var1_int + 1, var2, 1, var4, GuestPlayConfirmationForm.field_N[1], GuestPlayConfirmationForm.field_N[3]);
          DualLinkNodeDeque.field_h[4].trimTransparentBorders();
          var1_intLifetime1 = 0;
          var2Lifetime1 = AchievementSubmission.field_i[0].fullHeight;
          var3Lifetime1 = 3;
          var4Lifetime1 = -(AchievementSubmission.field_i[0].fullWidth * 2) + 640;
          DualLinkNodeDeque.field_h[1] = new Sprite(var3Lifetime1, 640);
          DualLinkNodeDeque.field_h[1].bindAsRenderTarget();
          SoftwareRasterizer.fillRectangleVerticalGradient(var1_intLifetime1, var2Lifetime1, var3Lifetime1, var4Lifetime1, ModalDialogHost.field_H[0], ModalDialogHost.field_H[1]);
          SoftwareRasterizer.fillRectangleVerticalGradient(1 + var1_intLifetime1, var2Lifetime1, 1, var4Lifetime1, GuestPlayConfirmationForm.field_N[0], GuestPlayConfirmationForm.field_N[1]);
          var5 = new int[640 * var3Lifetime1];
          for (var7 = 0; var7 < 640; var7++) {
            for (var8 = 0; var3Lifetime1 > var8; var8++) {
              var5[var8 * 640 + var7] = DualLinkNodeDeque.field_h[1].pixels[var8 + var7 * var3Lifetime1];
            }
          }
          var6 = DualLinkNodeDeque.field_h[1].pixels;
          DualLinkNodeDeque.field_h[1].offsetY = 0;
          DualLinkNodeDeque.field_h[1].fullHeight = var3Lifetime1;
          DualLinkNodeDeque.field_h[1].offsetX = 0;
          DualLinkNodeDeque.field_h[1].storedWidth = 640;
          DualLinkNodeDeque.field_h[1].pixels = var5;
          DualLinkNodeDeque.field_h[1].fullWidth = 640;
          DualLinkNodeDeque.field_h[1].storedHeight = var3Lifetime1;
          DualLinkNodeDeque.field_h[1].trimTransparentBorders();
          DualLinkNodeDeque.field_h[6] = new Sprite(var3Lifetime1, 640);
          DualLinkNodeDeque.field_h[6].bindAsRenderTarget();
          SoftwareRasterizer.fillRectangleVerticalGradient(var1_intLifetime1, var2Lifetime1, var3Lifetime1, var4Lifetime1, ModalDialogHost.field_H[2], ModalDialogHost.field_H[3]);
          SoftwareRasterizer.fillRectangleVerticalGradient(1 + var1_intLifetime1, var2Lifetime1, 1, var4Lifetime1, GuestPlayConfirmationForm.field_N[2], GuestPlayConfirmationForm.field_N[3]);
          for (var7Lifetime1 = 0; var7Lifetime1 < 640; var7Lifetime1++) {
            for (var8Lifetime1 = 0; var8Lifetime1 < var3Lifetime1; var8Lifetime1++) {
              var6[var7Lifetime1 + var8Lifetime1 * 640] = DualLinkNodeDeque.field_h[6].pixels[var8Lifetime1 + var7Lifetime1 * var3Lifetime1];
            }
          }
          var8Lifetime2 = 99 % ((-63 - param0) / 49);
          DualLinkNodeDeque.field_h[6].storedWidth = 640;
          DualLinkNodeDeque.field_h[6].pixels = var6;
          DualLinkNodeDeque.field_h[6].fullHeight = var3Lifetime1;
          DualLinkNodeDeque.field_h[6].offsetY = 0;
          DualLinkNodeDeque.field_h[6].fullWidth = 640;
          DualLinkNodeDeque.field_h[6].storedHeight = var3Lifetime1;
          DualLinkNodeDeque.field_h[6].offsetX = 0;
          var5Lifetime1 = null;
          DualLinkNodeDeque.field_h[6].trimTransparentBorders();
          var6Lifetime1 = null;
          SectorCacheStore.field_f.bindAsTarget(112);
        } catch (RuntimeException runtimeException) {
          throw LocalizedClientText.wrapException((Throwable) ((Object) runtimeException), "ue.E(" + param0 + ')');
        }
    }

    final static LogoMeshMaterial[] decodeStartupLogoMaterials(int param0, IsaacPacketBuffer param1) {
        int var5 = 0;
        Object stackIn_3_0 = null;
        LogoMeshMaterial[] stackIn_13_0 = null;
        RuntimeException stackIn_16_0 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        LogoMeshMaterial[] var4 = null;
        LogoMeshMaterial var6 = null;
        int var6_int = 0;
        int var7 = 0;
        var7 = TorChallenge.field_F ? 1 : 0;
        try {
          var2_int = param1.readBits(8, 118);
          if (var2_int > 0) {
            stackIn_3_0 = null;
            return (LogoMeshMaterial[]) (stackIn_3_0);
          }
          if (param0 != -8191) {
            RankingQuery.clearDeclaredStaticReferences((byte) -109);
          }
          var3 = param1.readBits(12, param0 ^ 8171);
          var4 = new LogoMeshMaterial[var3];
          for (var5 = 0; var5 < var3; var5++) {
            if (SocketArchiveNetworkClient.readBooleanBit(param1, (byte) 124)) {
              var6 = new LogoMeshMaterial();
              param1.readBits(24, 122);
              param1.readBits(24, -77);
              var6.field_b = param1.readBits(24, -17);
              param1.readBits(9, param0 ^ 8162);
              param1.readBits(12, 99);
              param1.readBits(12, -70);
              param1.readBits(12, param0 + 8311);
              var4[var5] = var6;
            } else {
              var6_int = param1.readBits(AccountCreationResultPanel.getSignedBitWidth(var5 - 1, 0), 95);
              var4[var5] = var4[var6_int];
            }
          }
          stackIn_13_0 = var4;
          return stackIn_13_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_16_0 = var2;
          stackIn_16_1 = new StringBuilder().append("ue.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_16_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(')').toString());
        }
    }

    public static void clearDeclaredStaticReferences(byte param0) {
        int var1 = -6 % ((90 - param0) / 32);
        field_l = null;
        field_i = (boolean[][]) null;
        field_j = null;
    }

    final static int getWeightedSquaredDistanceToPlayer(int param0, int param1, int param2, int param3, byte param4) {
        int var5 = -BufferedSocket.field_p.x + param0;
        int var6 = param2 - BufferedSocket.field_p.y;
        if (var5 < 0) {
          var5 = -var5;
        }
        if (param4 != 79) {
          IsaacPacketBuffer var8 = (IsaacPacketBuffer) null;
          RankingQuery.decodeStartupLogoMaterials(71, (IsaacPacketBuffer) null);
        }
        if (32 < var5) {
          var5 = 64 - var5;
        }
        if (var6 < 0) {
          var6 = -var6;
        }
        if (var5 > 16) {
          return -1;
        }
        if (var6 * 64 > 240) {
          return -1;
        }
        var6 = var6 * 4 + 1;
        int var7 = var5 * var5 + var6 * var6;
        return var7;
    }

    private RankingQuery() throws Throwable {
        throw new Error();
    }

    final static void updateLogoMeshTransform(int param0, boolean param1) {
        int var2;
        int var3;
        int var4;
        int var5;
        int var6;
        var6 = TorChallenge.field_F ? 1 : 0;
        var2 = 0;
        var3 = IndexedSpriteState.field_c;
        if (var3 >= 5) {
          if (var3 >= 105) {
            if (var3 < 120) {
              var3 = -var3 + 120;
              var2 = -(var3 * var3 * 8192 / 3300) + 8192;
            }
          } else {
            var2 = (var3 * 16384 - 40960) / 220;
          }
        } else {
          var2 = 8192 * (var3 * var3) / 1100;
        }
        var4 = 1;
        var5 = 0;
        if (param0 == 1) {
          var5 = 1;
        }
        if (param0 == 3) {
          var4 = -1;
        }
        if (param0 == 4) {
          var5 = 1;
          var4 = 1;
        }
        if (param0 == 5) {
          var5 = 1;
          var4 = -1;
        }
        if (param1) {
          field_i = (boolean[][]) null;
        }
        if (6 == param0) {
          var4 = 1;
          var5 = -1;
        }
        if (param0 == 7 ||
          8 == param0) {
          var5 = -1;
          var4 = -1;
        }
        if (param0 == 11) {
          var4 = -1;
        }
        if (param0 == 12) {
          var5 = -1;
          var4 = -1;
        }
        if (param0 == 13) {
          var5 = -1;
          var4 = 1;
        }
        if (14 == param0) {
          var5 = 1;
          var4 = -1;
        }
        if (param0 == 15) {
          var5 = 1;
          var4 = 1;
        }
        PacketBuffer.field_n = RankingBufferAndRotationSupport.buildRotationTransform(var4 * var2, 7429, var2 * var5);
    }

    static {
        field_i = new boolean[][]{new boolean[]{true, true, true}, new boolean[]{true, true, true}, new boolean[]{false, false, false}, new boolean[]{false, false, false}, new boolean[]{false, false, false}, new boolean[]{false, false, false}, new boolean[]{false, false, false}, new boolean[]{false, false, false}, new boolean[]{true, true, true}, new boolean[]{false, false, false}, new boolean[]{false, false, false}, new boolean[]{false, false, false}, new boolean[]{false, false, false}, new boolean[]{false, false, false}, new boolean[]{false, false, false}, new boolean[]{false, false, false}, new boolean[]{false, false, false}, new boolean[]{false, false, false}, new boolean[]{true, true, true}, new boolean[]{false, false, false}};
        field_j = new int[]{54, 17, 238, 376};
        field_l = "Please enter your age in years";
    }
}
