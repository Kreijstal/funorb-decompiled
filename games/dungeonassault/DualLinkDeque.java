/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class DualLinkDeque {
    static int field_d;
    private DualLinkNode field_a;
    static String[] field_c;
    private DualLinkNode field_e;
    static RgbSprite field_b;

    final DualLinkNode beginForward(int param0) {
        if (param0 != 13395) {
          return (DualLinkNode) null;
        }
        DualLinkNode var2 = this.field_a.field_n;
        if (var2 == this.field_a) {
          this.field_e = null;
          return null;
        }
        this.field_e = var2.field_n;
        return var2;
    }

    final static void updatePointerFollowerMotion(byte param0) {
        int var1 = 0;
        int var2 = 0;
        int var3 = 0;
        int var4 = 0;
        int var1Lifetime1;
        int var2Lifetime1;
        int var3Lifetime1;
        int var4Lifetime1;
        DialControlRenderer.field_n.advanceParticles(100, false);
        if (RaiderSelectionWidget.field_S != -1) {
          DungeonAssaultScreen.field_l = SpriteAnimation.field_h << 16;
          DungeonAssaultScreen.field_f = RaiderSelectionWidget.field_S << 16;
          var1 = -DungeonAssaultScreen.field_n + DungeonAssaultScreen.field_f;
          var2 = DungeonAssaultScreen.field_l - DungeonAssaultScreen.field_c;
          var3 = MidiPcmStream.approximateIntegerSquareRoot(true, (var2 >> 12) * (var2 >> 12) + (var1 >> 12) * (var1 >> 12)) >> 6;
          if (0 > var3) {
            throw new RuntimeException();
          }
          if (var3 != 0) {
            var2 = var2 / var3;
            var1 = var1 / var3;
            DungeonAssaultScreen.field_a = DungeonAssaultScreen.field_a + var1;
            DungeonAssaultScreen.field_j = DungeonAssaultScreen.field_j + var2;
            DungeonAssaultScreen.field_j = 14 * DungeonAssaultScreen.field_j >> 4;
            DungeonAssaultScreen.field_a = DungeonAssaultScreen.field_a * 14 >> 4;
          }
          DungeonAssaultScreen.field_n = DungeonAssaultScreen.field_n + (int)(1048576.0 * ProceduralTextureGenerator.sampleOctaveNoise1D(RaidActionResult.field_a));
          var4 = 100 / ((param0 - 46) / 52);
          DungeonAssaultScreen.field_c = DungeonAssaultScreen.field_c + (int)(ProceduralTextureGenerator.sampleOctaveNoise1D(RaidActionResult.field_a ^ 773223) * 1048576.0);
          DungeonAssaultScreen.field_c = DungeonAssaultScreen.field_c + DungeonAssaultScreen.field_j;
          DungeonAssaultScreen.field_n = DungeonAssaultScreen.field_n + DungeonAssaultScreen.field_a;
          return;
        }
        var1Lifetime1 = -DungeonAssaultScreen.field_n + DungeonAssaultScreen.field_f;
        var2Lifetime1 = DungeonAssaultScreen.field_l - DungeonAssaultScreen.field_c;
        var3Lifetime1 = MidiPcmStream.approximateIntegerSquareRoot(true, (var2Lifetime1 >> 12) * (var2Lifetime1 >> 12) + (var1Lifetime1 >> 12) * (var1Lifetime1 >> 12)) >> 6;
        if (0 > var3Lifetime1) {
          throw new RuntimeException();
        }
        if (var3Lifetime1 != 0) {
          var2Lifetime1 = var2Lifetime1 / var3Lifetime1;
          var1Lifetime1 = var1Lifetime1 / var3Lifetime1;
          DungeonAssaultScreen.field_a = DungeonAssaultScreen.field_a + var1Lifetime1;
          DungeonAssaultScreen.field_j = DungeonAssaultScreen.field_j + var2Lifetime1;
          DungeonAssaultScreen.field_j = 14 * DungeonAssaultScreen.field_j >> 4;
          DungeonAssaultScreen.field_a = DungeonAssaultScreen.field_a * 14 >> 4;
        }
        DungeonAssaultScreen.field_n = DungeonAssaultScreen.field_n + (int)(1048576.0 * ProceduralTextureGenerator.sampleOctaveNoise1D(RaidActionResult.field_a));
        var4Lifetime1 = 100 / ((param0 - 46) / 52);
        DungeonAssaultScreen.field_c = DungeonAssaultScreen.field_c + (int)(ProceduralTextureGenerator.sampleOctaveNoise1D(RaidActionResult.field_a ^ 773223) * 1048576.0);
        DungeonAssaultScreen.field_c = DungeonAssaultScreen.field_c + DungeonAssaultScreen.field_j;
        DungeonAssaultScreen.field_n = DungeonAssaultScreen.field_n + DungeonAssaultScreen.field_a;
    }

    final DualLinkNode removeFirst(int param0) {
        DualLinkNode var2 = this.field_a.field_n;
        int var3 = 89 / ((58 - param0) / 60);
        if (var2 != this.field_a) {
          var2.unlinkSecondary((byte) -2);
          return var2;
        }
        return null;
    }

    final DualLinkNode nextForward(byte param0) {
        DualLinkNode var2 = this.field_e;
        if (var2 == this.field_a) {
          this.field_e = null;
          return null;
        }
        this.field_e = var2.field_n;
        if (param0 > 47) {
          return var2;
        }
        field_c = (String[]) null;
        return var2;
    }

    final static void openLoginAfterRegistration(int param0) {
        if (param0 < -78) {
          MusicPatchNode.beginLoginWithCredentials(AccountCreationFlow.field_d, -40, true, AgeValidator.field_m);
          QueuedGameServiceRequest.field_l = true;
          return;
        }
        DualLinkDeque.clearStaticReferences(true);
        MusicPatchNode.beginLoginWithCredentials(AccountCreationFlow.field_d, -40, true, AgeValidator.field_m);
        QueuedGameServiceRequest.field_l = true;
    }

    final void addLast(DualLinkNode param0, int param1) {
        if (null != param0.field_l) {
          param0.unlinkSecondary((byte) -2);
        }
        param0.field_n = this.field_a;
        if (param1 != -32711) {
          return;
        }
        try {
          param0.field_l = this.field_a.field_l;
          param0.field_l.field_n = param0;
          param0.field_n.field_l = param0;
        } catch (RuntimeException runtimeException) {
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) runtimeException), "up.D(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    public static void clearStaticReferences(boolean param0) {
        field_c = null;
        if (param0) {
          DualLinkDeque.updatePointerFollowerMotion((byte) 109);
          field_b = null;
          return;
        }
        field_b = null;
    }

    final int size(byte param0) {
        int var2 = 0;
        DualLinkNode var3 = null;
        int var4 = DungeonAssault.field_K;
        DualLinkNode var3Lifetime1;
        int var2Lifetime1;
        if (param0 == 53) {
          var2 = 0;
          var3 = this.field_a.field_n;
          while (this.field_a != var3) {
            var2++;
            var3 = var3.field_n;
          }
          return var2;
        }
        this.size((byte) 10);
        var2Lifetime1 = 0;
        var3Lifetime1 = this.field_a.field_n;
        while (this.field_a != var3Lifetime1) {
          var2Lifetime1++;
          var3Lifetime1 = var3Lifetime1.field_n;
        }
        return var2Lifetime1;
    }

    public DualLinkDeque() {
        this.field_a = new DualLinkNode();
        this.field_a.field_n = this.field_a;
        this.field_a.field_l = this.field_a;
    }

    static {
        field_c = new String[]{"Retreat", "Exercising the better part of valour, the <%0> is able to leave any room without triggering any trap or engaging any monster. (Single use)"};
    }
}
