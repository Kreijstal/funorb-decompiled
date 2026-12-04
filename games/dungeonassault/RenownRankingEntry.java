/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class RenownRankingEntry {
    String field_g;
    int field_h;
    int field_a;
    String field_c;
    String field_i;
    static boolean field_e;
    int field_f;
    int field_j;
    static String field_k;
    int field_b;
    static int field_d;
    static RgbSprite[] field_l;

    final static boolean pollIncomingGamePacket(int[] param0, int param1) {
        int var5_int = 0;
        int var6 = 0;
        RuntimeException stackIn_41_0 = null;
        StringBuilder stackIn_41_1 = null;
        String stackIn_42_2 = null;
        RuntimeException decompiledCaughtException = null;
        long var2_long = 0L;
        RuntimeException var2 = null;
        DeferredGamePacket var4_ref_ao = null;
        int var4 = 0;
        DeferredGamePacket var5 = null;
        int var7 = 0;
        int[] var8 = null;
        var7 = DungeonAssault.field_K;
        try {
          if (VerticalScrollbar.field_A != ArchiveProvider.field_c) {
            return false;
          }
          if (param1 != -1) {
            var8 = (int[]) null;
            RenownRankingEntry.pollIncomingGamePacket((int[]) null, -88);
          }
          var2_long = DungeonAssetInitialization.correctedCurrentTimeMillis(-2456);
          if (RaidRankingsRequest.field_p != 0 &&
            0 > MultiStateSpriteButton.field_J) {
            var4_ref_ao = (DeferredGamePacket) (MouseWheelInput.field_e.beginBackward(-24172));
            if (var4_ref_ao != null &&
              var2_long > var4_ref_ao.field_l) {
              var4_ref_ao.unlink(false);
              AchievementDisplayState.field_b = var4_ref_ao.field_m.length;
              IntHashTable.field_c.position = 0;
              for (var5_int = 0; var5_int < AchievementDisplayState.field_b; var5_int++) {
                IntHashTable.field_c.payload[var5_int] = var4_ref_ao.field_m[var5_int];
              }
              ProxyAuthenticationRequiredException.field_f = RaidEncounterDialog.field_E;
              RaidEncounterDialog.field_E = SpriteGeometry.field_C;
              SpriteGeometry.field_C = IncomingGamePacketState.field_c;
              IncomingGamePacketState.field_c = var4_ref_ao.field_j;
              return true;
            }
          }
          while (true) {
            if (MultiStateSpriteButton.field_J < 0) {
              IntHashTable.field_c.position = 0;
              if (!DraggableWidgetContainer.fillIncomingGamePacketBuffer(-12929, 1)) {
                return false;
              }
              MultiStateSpriteButton.field_J = IntHashTable.field_c.readCipheredByte(255);
              IntHashTable.field_c.position = 0;
              AchievementDisplayState.field_b = param0[MultiStateSpriteButton.field_J];
            }
            if (!AccountNameAvailabilityValidator.pollLengthPrefixedGamePacket((byte) -117)) {
              return false;
            }
            if (RaidRankingsRequest.field_p == 0) {
              ProxyAuthenticationRequiredException.field_f = RaidEncounterDialog.field_E;
              RaidEncounterDialog.field_E = SpriteGeometry.field_C;
              SpriteGeometry.field_C = IncomingGamePacketState.field_c;
              IncomingGamePacketState.field_c = MultiStateSpriteButton.field_J;
              MultiStateSpriteButton.field_J = -1;
              return true;
            }
            var4 = RaidRankingsRequest.field_p;
            if (IterableNodeHashTable.field_a != 0.0) {
              var4 = (int)((double)var4 + ArchiveLoadStep.field_i.nextGaussian() * IterableNodeHashTable.field_a);
              if (var4 < 0) {
                var4 = 0;
              }
            }
            var5 = new DeferredGamePacket((long)var4 + var2_long, MultiStateSpriteButton.field_J, new byte[AchievementDisplayState.field_b]);
            for (var6 = 0; AchievementDisplayState.field_b > var6; var6++) {
              var5.field_m[var6] = IntHashTable.field_c.payload[var6];
            }
            MouseWheelInput.field_e.addFirst(var5, false);
            MultiStateSpriteButton.field_J = -1;
          }
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_41_0 = var2;
          stackIn_41_1 = new StringBuilder().append("di.B(");
          if (param0 == null) {
            stackIn_42_2 = "null";
          } else {
            stackIn_42_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_41_0), ((StringBuilder) (Object) stackIn_41_1).append(stackIn_42_2).append(',').append(param1).append(')').toString());
        }
    }

    final void readRenownRankingEntry(PacketBuffer param0, int param1) {
        try {
          this.field_i = param0.readPrefixedString(-21030);
          if (param1 != -1) {
            PacketBuffer var4 = (PacketBuffer) null;
            this.readRenownRankingEntry((PacketBuffer) null, -21);
          }
          this.field_g = param0.readPrefixedString(-21030);
          this.field_c = param0.readPrefixedString(-21030);
          param0.readPrefixedString(param1 ^ 21029);
          this.field_j = EditableTextField.readUnsignedByteWithMissingSentinel(param0, 6065);
          EditableTextField.readUnsignedByteWithMissingSentinel(param0, 6065);
          EditableTextField.readUnsignedByteWithMissingSentinel(param0, param1 + 6066);
          this.field_a = param0.readUnsignedMedium(param1 - 101);
          this.field_f = param0.readUnsignedMedium(param1 ^ 125);
          this.field_h = param0.readUnsignedMedium(-117);
        } catch (RuntimeException runtimeException) {
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) runtimeException), "di.C(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    public static void clearStaticReferences(byte param0) {
        field_l = null;
        if (param0 != -78) {
          field_k = (String) null;
        }
        field_k = null;
    }

    static {
        field_e = true;
        field_k = "This password contains repeated characters, and would be easy to guess";
    }
}
