/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class IntrusiveNodeHashTable {
    private IntrusiveNode field_c;
    private int field_d;
    private IntrusiveNode field_a;
    private int field_e;
    private IntrusiveNode[] field_b;

    final static void setSessionMenuTextColors(int param0, int param1, int param2, int param3) {
        AccountTextCharacterCheck.field_b = param3;
        if (param0 != 11130) {
          PrimaryContactEntry var5 = (PrimaryContactEntry) null;
          IntrusiveNodeHashTable.sortsAfterContact((PrimaryContactEntry) null, -29, (PrimaryContactEntry) null);
        }
        NameSuggestionsPanel.field_G = param1;
        PendingProgressSubmission.field_k = param2;
    }

    final IntrusiveNode findByKey(long param0, int param1) {
        IntrusiveNode var6 = null;
        int var7 = stellarshard.field_B;
        int var4 = 33 % ((-51 - param1) / 53);
        IntrusiveNode var5 = this.field_b[(int)(param0 & (long)(this.field_d - 1))];
        this.field_c = var5.next;
        while (this.field_c != var5) {
          if (~this.field_c.key == ~param0) {
            var6 = this.field_c;
            this.field_c = this.field_c.next;
            return var6;
          }
          this.field_c = this.field_c.next;
        }
        this.field_c = null;
        return null;
    }

    final static boolean sortsAfterContact(PrimaryContactEntry param0, int param1, PrimaryContactEntry param2) {
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        PrimaryContactEntry var5 = null;
        RuntimeException stackIn_18_0 = null;
        StringBuilder stackIn_18_1 = null;
        String stackIn_19_2 = null;
        StringBuilder stackIn_21_1 = null;
        String stackIn_22_2 = null;
        RuntimeException decompiledCaughtException = null;
        var4 = stellarshard.field_B;
        try {
          var3_int = param2.field_ob - param0.field_ob;
          if (param2.field_pb != HighscorePlayerInfo.field_f) {
            if (param2.field_pb == null) {
              var3_int += 200;
            }
          } else {
            var3_int -= 200;
          }
          if (param1 != 200) {
            var5 = (PrimaryContactEntry) null;
            IntrusiveNodeHashTable.sortsAfterContact((PrimaryContactEntry) null, 15, (PrimaryContactEntry) null);
          }
          if (HighscorePlayerInfo.field_f != param0.field_pb) {
            if (param0.field_pb == null) {
              var3_int -= 200;
            }
          } else {
            var3_int += 200;
          }
          return !(var3_int <= 0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_18_0 = var3;
          stackIn_18_1 = new StringBuilder().append("uh.G(");
          if (param0 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          stackIn_21_1 = ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_22_2 = "null";
          } else {
            stackIn_22_2 = "{...}";
          }
          throw SavedRasterState.wrapClientException((Throwable) ((Object) stackIn_18_0), ((StringBuilder) (Object) stackIn_21_1).append(stackIn_22_2).append(')').toString());
        }
    }

    final IntrusiveNode next(byte param0) {
        int fieldTemp$0 = 0;
        IntrusiveNode var2;
        int var3;
        var3 = stellarshard.field_B;
        if (this.field_e > 0 &&
          this.field_a != this.field_b[-1 + this.field_e]) {
          var2 = this.field_a;
          this.field_a = var2.next;
          return var2;
        }
        do {
          if (this.field_d <= this.field_e) {
            if (param0 >= 38) {
              return null;
            }
            this.field_d = -87;
            return null;
          }
          fieldTemp$0 = this.field_e;
          this.field_e = this.field_e + 1;
          var2 = this.field_b[fieldTemp$0].next;
        } while (this.field_b[this.field_e - 1] == var2);
        this.field_a = var2.next;
        return var2;
    }

    final static MeshFaceMaterial[] readStartupMeshMaterials(CipheredBitPacketBuffer param0, int param1) {
        int var5 = 0;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        MeshFaceMaterial[] var4 = null;
        MeshFaceMaterial var6_ref_wh = null;
        int var6 = 0;
        int var7 = 0;
        Object stackIn_3_0 = null;
        MeshFaceMaterial[] stackIn_6_0 = null;
        MeshFaceMaterial[] stackIn_14_0 = null;
        RuntimeException stackIn_17_0 = null;
        StringBuilder stackIn_17_1 = null;
        String stackIn_18_2 = null;
        RuntimeException decompiledCaughtException = null;
        var7 = stellarshard.field_B;
        try {
          var2_int = param0.readBits(8, 8);
          if (0 < var2_int) {
            stackIn_3_0 = null;
            return (MeshFaceMaterial[]) (stackIn_3_0);
          }
          if (param1 != -1) {
            stackIn_6_0 = (MeshFaceMaterial[]) null;
            return stackIn_6_0;
          }
          var3 = param0.readBits(12, 8);
          var4 = new MeshFaceMaterial[var3];
          for (var5 = 0; var5 < var3; var5++) {
            if (!ImageProducerRasterBuffer.readBooleanBit(param0, (byte) -77)) {
              var6 = param0.readBits(HighscoreResponseHandler.signedBitLength(var5 - 1, (byte) -109), param1 ^ -9);
              var4[var5] = var4[var6];
            } else {
              var6_ref_wh = new MeshFaceMaterial();
              param0.readBits(24, 8);
              param0.readBits(24, param1 + 9);
              var6_ref_wh.field_b = param0.readBits(24, 8);
              param0.readBits(9, 8);
              param0.readBits(12, 8);
              param0.readBits(12, 8);
              param0.readBits(12, 8);
              var4[var5] = var6_ref_wh;
            }
          }
          stackIn_14_0 = var4;
          return stackIn_14_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_17_0 = var2;
          stackIn_17_1 = new StringBuilder().append("uh.C(");
          if (param0 == null) {
            stackIn_18_2 = "null";
          } else {
            stackIn_18_2 = "{...}";
          }
          throw SavedRasterState.wrapClientException((Throwable) ((Object) stackIn_17_0), ((StringBuilder) (Object) stackIn_17_1).append(stackIn_18_2).append(',').append(param1).append(')').toString());
        }
    }

    final IntrusiveNode first(byte param0) {
        int var2 = -68 % ((param0 - 32) / 59);
        this.field_e = 0;
        return this.next((byte) 63);
    }

    final void put(IntrusiveNode param0, long param1, int param2) {
        IntrusiveNode var5 = null;
        try {
          if (param0.previous != null) {
            param0.unlink(20);
          }
          var5 = this.field_b[(int)((long)(this.field_d - param2) & param1)];
          param0.next = var5;
          param0.previous = var5.previous;
          param0.previous.next = param0;
          param0.next.previous = param0;
          param0.key = param1;
        } catch (RuntimeException runtimeException) {
          throw SavedRasterState.wrapClientException((Throwable) ((Object) runtimeException), "uh.F(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ')');
        }
    }

    IntrusiveNodeHashTable(int param0) {
        int var2 = 0;
        IntrusiveNode dupTemp$0 = null;
        IntrusiveNode var3 = null;
        this.field_e = 0;
        this.field_b = new IntrusiveNode[param0];
        this.field_d = param0;
        for (var2 = 0; param0 > var2; var2++) {
          dupTemp$0 = new IntrusiveNode();
          var3 = dupTemp$0;
          this.field_b[var2] = dupTemp$0;
          var3.previous = var3;
          var3.next = var3;
        }
    }

    static {
    }
}
