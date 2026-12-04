/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class BlendFactorAndModelDecodeSupport {
    static String[] field_b;
    static float[] field_a;

    final static InstructionsCaptionAndCounter[] decodePackedMeshParts(boolean param0, CipherPacketBuffer param1) {
        String stackIn_18_2 = null;
        int var7 = AceOfSkies.obfuscationControl ? 1 : 0;
        try {
          int var2_int = param1.readBits((byte) -96, 8);
          if (var2_int > 0) {
            return null;
          }
          int var3 = param1.readBits((byte) -77, 12);
          InstructionsCaptionAndCounter[] var4 = new InstructionsCaptionAndCounter[var3];
          for (int var5 = 0; var3 > var5; var5++) {
            if (!GuestPlayConfirmationForm.readBitFlag(101, param1)) {
              int var6 = param1.readBits((byte) 83, TaggedUiOptionAndLogoState.countSignificantBits(112, var5 - 1));
              var4[var5] = var4[var6];
            } else {
              InstructionsCaptionAndCounter var6_ref_me = new InstructionsCaptionAndCounter();
              param1.readBits((byte) 110, 24);
              param1.readBits((byte) 80, 24);
              var6_ref_me.field_c = param1.readBits((byte) 114, 24);
              param1.readBits((byte) -76, 9);
              param1.readBits((byte) -56, 12);
              param1.readBits((byte) -49, 12);
              param1.readBits((byte) 103, 12);
              var4[var5] = var6_ref_me;
            }
          }
          if (!param0) {
            BlendFactorAndModelDecodeSupport.clearStaticReferences((byte) -3);
          }
          InstructionsCaptionAndCounter[] stackIn_14_0 = var4;
          return stackIn_14_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var2 = decompiledCaughtException;
          RuntimeException stackIn_17_0 = var2;
          StringBuilder stackIn_17_1 = new StringBuilder().append("st.C(").append(param0).append(',');
          if (param1 == null) {
            stackIn_18_2 = "null";
          } else {
            stackIn_18_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_17_0), ((StringBuilder) (Object) stackIn_17_1).append(stackIn_18_2).append(')').toString());
        }
    }

    public static void clearDeclaredStaticReferences(byte param0) {
        if (param0 > -78) {
          return;
        }
        field_a = null;
        field_b = null;
    }

    public final String toString() {
        throw new IllegalStateException();
    }

    final static String getUnsavedResultsDiscardPrompt(boolean param0, boolean param1, boolean param2, boolean param3) {
        int var4 = 0;
        if (param0) {
          var4 += 4;
        }
        if (param2) {
          var4 += 2;
        }
        if (param3) {
          var4++;
        }
        if (param1) {
          return AccountRegistrationPanel.field_G[var4];
        }
        field_a = (float[]) null;
        return AccountRegistrationPanel.field_G[var4];
    }

    final static void clearStaticReferences(byte param0) {
        if (param0 != 87) {
          field_b = (String[]) null;
        }
    }

    static {
        field_b = new String[16];
        field_a = new float[4];
    }
}
