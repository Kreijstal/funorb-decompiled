/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class TextHotspotBounds extends IntrusiveNode {
    int field_n;
    static String field_j;
    int field_m;
    static String[] field_h;
    int field_l;
    int field_i;
    int field_o;
    TextHotspotBounds field_k;

    public static void clearStaticHotspotReferences(int param0) {
        try {
          field_h = null;
          field_j = null;
          if (param0 != 26333) {
            TextHotspotBounds.clearStaticHotspotReferences(-110);
          }
        } catch (RuntimeException runtimeException) {
          throw MusicPatch.wrapClientException((Throwable) ((Object) runtimeException), "li.A(" + param0 + ')');
        }
    }

    final static void handleContactServicePacket(int param0) {
        int fieldTemp$1 = 0;
        int fieldTemp$0 = 0;
        int stackIn_11_0 = 0;
        ContactListEntry stackIn_56_0 = null;
        RuntimeException decompiledCaughtException = null;
        BitPacketBuffer var1 = null;
        RuntimeException var1_ref = null;
        int var2 = 0;
        Object var3 = null;
        int var3_int = 0;
        String var4_ref_String = null;
        int var4 = 0;
        String var5 = null;
        ContactListEntry var5_ref = null;
        ContactListEntry var6 = null;
        String var6_ref = null;
        ContactListEntry var7 = null;
        String var7_ref = null;
        int var8 = 0;
        Object var3Lifetime1;
        String var4_ref_StringLifetime1;
        var8 = SolKnight.field_L ? 1 : 0;
        try {
          var1 = AlphaWidgetContainer.field_N;
          var2 = var1.readUnsignedByte(255);
          if (var2 == 0) {
            if (null == ClientRequestAndFrameState.field_m) {
              ClientRequestAndFrameState.field_m = new SecondaryNodeHashTable(128);
              RichTextWidget.field_O = 0;
            }
            stackIn_11_0 = (var1.readUnsignedByte(255) != 1) ? 0 : 1;
            var3_int = stackIn_11_0;
            var4_ref_String = var1.readString(20);
            if (var3_int != 0) {
              var1.readString(31);
            }
            var5_ref = SocketConnector.findContactInPrimaryListByName(var4_ref_String, 113);
            var6_ref = var1.readString(105);
            var7_ref = FullscreenFocusCanvas.normalizeAccountName((CharSequence) ((Object) var4_ref_String), -2);
            if (null == var7_ref) {
              var7_ref = var4_ref_String;
            }
            if (var5_ref == null) {
              var5_ref = SocketConnector.findContactInPrimaryListByName(var6_ref, 115);
              if (var5_ref != null) {
                ClientRequestAndFrameState.field_m.put((long)var7_ref.hashCode(), (byte) -109, var5_ref);
              }
            }
            if (var5_ref == null) {
              var5_ref = new ContactListEntry();
              ClientRequestAndFrameState.field_m.put((long)var7_ref.hashCode(), (byte) -109, var5_ref);
              fieldTemp$1 = RichTextWidget.field_O;
              RichTextWidget.field_O = RichTextWidget.field_O + 1;
              var5_ref.field_jb = fieldTemp$1;
              AlternateUsernameLoginCredentials.field_h.addFirst(var5_ref, -7044);
            }
            var5_ref.field_ib = var4_ref_String;
            return;
          }
          if (var2 != 1) {
            if (var2 == 2) {
              if (1 == MusicPatchPcmStream.field_p) {
                MusicPatchPcmStream.field_p = 2;
              }
              return;
            }
            if (param0 < 116) {
              TextHotspotBounds.clearStaticHotspotReferences(-55);
            }
            if (3 == var2) {
              if (MusicPatchPcmStream.field_p == 2) {
                MusicPatchPcmStream.field_p = 1;
              }
              return;
            }
            if (var2 != 4) {
              ThreePieceFrameSprites.reportClientError((Throwable) null, "F1: " + QuickChatPhraseLoader.formatNetworkPacketDiagnostics(false), 1);
              ClientClockAndMusicLoadingText.closeActiveGameConnection(false);
              return;
            }
            MusicPatchPcmStream.field_p = 1;
            var3 = var1.readString(37);
            ConfirmedEmailAvailabilityValidator.field_r = ((String) (var3)).intern();
            var4 = var1.readUnsignedByte(255);
            ValidationStatusWidget.unpackServiceStatusFlags((byte) -48, var4);
            return;
          }
          if (ContactLookupAndLoadingProgress.field_a == null) {
            ContactLookupAndLoadingProgress.field_a = new SecondaryNodeHashTable(128);
            FullscreenNoticeType.field_c = 0;
          }
          var3Lifetime1 = var1.readString(55);
          if (((String) (var3Lifetime1)).equals("")) {
            var3Lifetime1 = null;
          }
          var4_ref_StringLifetime1 = var1.readString(75);
          var5 = var1.readString(56);
          var6 = HuffmanDecoder.findContactInSecondaryListByName(var4_ref_StringLifetime1, (byte) 105);
          if (var6 == null) {
            var6 = HuffmanDecoder.findContactInSecondaryListByName(var5, (byte) 105);
            if (var6 != null) {
              ContactLookupAndLoadingProgress.field_a.put((long)FullscreenFocusCanvas.normalizeAccountName((CharSequence) ((Object) var4_ref_StringLifetime1), -2).hashCode(), (byte) -109, var6);
            }
          }
          if (null == var6) {
            var6 = new ContactListEntry();
            ContactLookupAndLoadingProgress.field_a.put((long)FullscreenFocusCanvas.normalizeAccountName((CharSequence) ((Object) var4_ref_StringLifetime1), -2).hashCode(), (byte) -109, var6);
            fieldTemp$0 = FullscreenNoticeType.field_c;
            FullscreenNoticeType.field_c = FullscreenNoticeType.field_c + 1;
            var6.field_jb = fieldTemp$0;
            ArchiveNetworkClient.field_f.addFirst(var6, -7044);
          }
          if (null != var3Lifetime1) {
            var3Lifetime1 = ((String) (var3Lifetime1)).intern();
          }
          var6.field_gb = (String) (var3Lifetime1);
          var6.field_ib = var4_ref_StringLifetime1;
          var6.unlink(10);
          var7 = (ContactListEntry) (ArchiveNetworkClient.field_f.beginBackward((byte) 51));
          scanLoop1: while (true) {
            if (var7 != null) {
              stackIn_56_0 = var6;
              if (var8 != 0) {
                break scanLoop1;
              }
              if (ClientClockAndMusicLoadingText.contactEntrySortsAfter(stackIn_56_0, var7, true)) {
                var7 = (ContactListEntry) (ArchiveNetworkClient.field_f.nextBackward(-40));
                continue;
              }
            }
            stackIn_56_0 = var7;
            break;
          }
          if (stackIn_56_0 == null) {
            ArchiveNetworkClient.field_f.addFirst(var6, -7044);
            if (var8 == 0) {
              return;
            }
          }
          ArchiveIndex.insertNodeBefore(var6, (byte) 51, var7);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1_ref = decompiledCaughtException;
          throw MusicPatch.wrapClientException((Throwable) ((Object) var1_ref), "li.B(" + param0 + ')');
        }
    }

    TextHotspotBounds(int param0, int param1, int param2, int param3, int param4) {
        try {
          this.field_i = param4;
          this.field_m = param3;
          this.field_o = param1;
          this.field_l = param0;
          this.field_n = param2;
        } catch (RuntimeException runtimeException) {
          throw MusicPatch.wrapClientException((Throwable) ((Object) runtimeException), "li.<init>(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ')');
        }
    }

    static {
        field_h = new String[]{"Jan", "Feb", "Mar", "Apr", "May", "Jun", "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"};
        field_j = "Loading extra data";
    }
}
