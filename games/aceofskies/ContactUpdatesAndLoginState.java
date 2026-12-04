/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ContactUpdatesAndLoginState {
    static String field_a;
    static RendererBitmapFont bigGameFont;
    static int field_b;

    public static void clearLoginAndAudioReferences(byte param0) {
        try {
          int var1_int = -15 / ((param0 - 79) / 44);
          field_a = null;
          bigGameFont = null;
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "se.A(" + param0 + ')');
        }
    }

    final static void handleContactListUpdate(int param0) {
        int stackIn_67_0 = 0;
        boolean var8 = (AceOfSkies.obfuscationControl);
        try {
          if (param0 > -64) {
            ContactUpdatesAndLoginState.clearLoginAndAudioReferences((byte) -70);
          }
          CipherPacketBuffer var1 = IntKeyLookup.incomingPacket;
          int var2 = var1.readUnsignedByte(-58);
          if (var2 == 0) {
            if (HardwareRendererNativeHeap.field_g == null) {
              HardwareRendererNativeHeap.field_g = new SecondaryKeyHashTable(128);
              OpenGlVertexAttributeDescription.field_a = 0;
            }
            boolean stackIn_15_0 = !(1 != var1.readUnsignedByte(-60));
            boolean var3_int = stackIn_15_0;
            String var4_ref_String = var1.readNullTerminatedText(-17883);
            if (var3_int) {
              var1.readNullTerminatedText(-17883);
            }
            ContactListEntry var5 = CachedArchiveProvider.findSocialContactByName(var4_ref_String, 17680);
            String var6 = var1.readNullTerminatedText(-17883);
            String var7 = RendererContextState.normalizePlayerName(125, (CharSequence) ((Object) var4_ref_String));
            if (var7 == null) {
              var7 = var4_ref_String;
            }
            if (null == var5) {
              var5 = CachedArchiveProvider.findSocialContactByName(var6, 17680);
              if (null != var5) {
                HardwareRendererNativeHeap.field_g.put(var5, (long)var7.hashCode(), (byte) 56);
              }
            }
            if (var5 == null) {
              var5 = new ContactListEntry();
              HardwareRendererNativeHeap.field_g.put(var5, (long)var7.hashCode(), (byte) 56);
              int fieldTemp$0 = OpenGlVertexAttributeDescription.field_a;
              OpenGlVertexAttributeDescription.field_a = OpenGlVertexAttributeDescription.field_a + 1;
              var5.field_cb = fieldTemp$0;
              AccountInputAndTooltipState.field_d.addLast(75, var5);
            }
            var5.field_I = var4_ref_String;
            return;
          }
          if (var2 != 1) {
            if (2 == var2) {
              if (TaggedUiOptionAndLogoState.field_a == 1) {
                TaggedUiOptionAndLogoState.field_a = 2;
              }
              return;
            }
            if (var2 == 3) {
              if (2 == TaggedUiOptionAndLogoState.field_a) {
                TaggedUiOptionAndLogoState.field_a = 1;
              }
              return;
            }
            if (var2 != 4) {
              ClientErrorAndReconnectState.reportClientException("F1: " + CipherPacketBuffer.describeIncomingPacket((byte) 65), (byte) -52, (Throwable) null);
              ClientTimingAndSocketCleanupState.closeGameSocket(true);
              return;
            }
            TaggedUiOptionAndLogoState.field_a = 1;
            Object var3 = var1.readNullTerminatedText(-17883);
            MaskedPasswordFieldPainter.field_s = ((String) (var3)).intern();
            int var4 = var1.readUnsignedByte(-46);
            RidgedNoiseVolume.applyPackedChatFilters(var4, 2);
            return;
          }
          if (null == RasterBuffer.field_a) {
            RasterBuffer.field_a = new SecondaryKeyHashTable(128);
            RasterStateSnapshot.field_o = 0;
          }
          Object var3Lifetime1 = var1.readNullTerminatedText(-17883);
          if (((String) (var3Lifetime1)).equals("")) {
            var3Lifetime1 = null;
          }
          String var4_ref_StringLifetime1 = var1.readNullTerminatedText(-17883);
          String var5_ref = var1.readNullTerminatedText(-17883);
          ContactListEntry var6_ref = CommonUiAssetLoader.findIgnoredContactByName(var4_ref_StringLifetime1, (byte) 61);
          if (null == var6_ref) {
            var6_ref = CommonUiAssetLoader.findIgnoredContactByName(var5_ref, (byte) 61);
            if (var6_ref != null) {
              RasterBuffer.field_a.put(var6_ref, (long)RendererContextState.normalizePlayerName(126, (CharSequence) ((Object) var4_ref_StringLifetime1)).hashCode(), (byte) 56);
            }
          }
          if (var6_ref == null) {
            var6_ref = new ContactListEntry();
            RasterBuffer.field_a.put(var6_ref, (long)RendererContextState.normalizePlayerName(126, (CharSequence) ((Object) var4_ref_StringLifetime1)).hashCode(), (byte) 56);
            int fieldTemp$1 = RasterStateSnapshot.field_o;
            RasterStateSnapshot.field_o = RasterStateSnapshot.field_o + 1;
            var6_ref.field_cb = fieldTemp$1;
            SoundPlayback.field_f.addLast(71, var6_ref);
          }
          if (null != var3Lifetime1) {
            var3Lifetime1 = ((String) (var3Lifetime1)).intern();
          }
          var6_ref.field_bb = (String) (var3Lifetime1);
          var6_ref.field_I = var4_ref_StringLifetime1;
          var6_ref.unlink(-123);
          ContactListEntry var7_ref = (ContactListEntry) (SoundPlayback.field_f.first(268435455));
          scanLoop1: while (true) {
            if (var7_ref != null) {
              boolean stackOut_56_0 = OpenGlNormalMapGenerator.contactSortsAfter(var7_ref, -115, var6_ref);
              stackIn_67_0 = stackOut_56_0 ? 1 : 0;
              boolean stackIn_57_0 = stackOut_56_0;
              if (var8) {
                break scanLoop1;
              }
              if (stackIn_57_0) {
                var7_ref = (ContactListEntry) (SoundPlayback.field_f.next((byte) 103));
                continue;
              }
            }
            if (null == var7_ref) {
              SoundPlayback.field_f.addLast(120, var6_ref);
              if (!var8) {
                return;
              }
            }
            stackIn_67_0 = -20;
            break;
          }
          InstrumentPatch.insertAdjacentNodeWithIntGuard(stackIn_67_0, var7_ref, var6_ref);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var1_ref = decompiledCaughtException;
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) var1_ref), "se.B(" + param0 + ')');
        }
    }

    static {
    }
}
