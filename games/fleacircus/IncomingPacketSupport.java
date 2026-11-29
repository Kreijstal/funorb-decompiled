/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class IncomingPacketSupport {
    static boolean field_c;
    static java.applet.Applet field_d;
    static String field_e;
    static String field_b;
    static String field_a;
    static RgbSprite field_f;

    final static boolean pollIncomingGamePacket(int param0, int[] param1) {
        int var5_int = 0;
        int var6 = 0;
        RuntimeException stackIn_37_0 = null;
        StringBuilder stackIn_37_1 = null;
        String stackIn_38_2 = null;
        RuntimeException decompiledCaughtException = null;
        long var2_long = 0L;
        RuntimeException var2 = null;
        DelayedInboundPacket var4_ref_ha = null;
        int var4 = 0;
        DelayedInboundPacket var5 = null;
        int var7 = 0;
        CharSequence var8 = null;
        var7 = fleas.field_A ? 1 : 0;
        try {
          if (ResourceArchive.field_k != QuickChatParameterType.field_b) {
            return false;
          }
          var2_long = CorrectedClock.correctedCurrentTimeMillis((byte) -83);
          if (RichTextWidget.field_P != 0 &&
            0 > HighscorePlayerEntry.field_h) {
            var4_ref_ha = (DelayedInboundPacket) (ImageProducerRasterBuffer.field_n.beginForward((byte) 47));
            if (var4_ref_ha != null &&
              var4_ref_ha.field_q < var2_long) {
              var4_ref_ha.unlink(-1);
              SoundEffectPlayback.field_l = var4_ref_ha.field_r.length;
              AccountRequestState.field_a.position = 0;
              for (var5_int = 0; SoundEffectPlayback.field_l > var5_int; var5_int++) {
                AccountRequestState.field_a.payload[var5_int] = var4_ref_ha.field_r[var5_int];
              }
              IntrusiveNodeHashTable.field_j = EmailLoginCredentials.field_k;
              EmailLoginCredentials.field_k = GuestProgressText.field_a;
              GuestProgressText.field_a = CanvasRasterSupport.field_a;
              CanvasRasterSupport.field_a = var4_ref_ha.field_n;
              return true;
            }
          }
          if (param0 > -54) {
            var8 = (CharSequence) null;
            IncomingPacketSupport.hashCp1252Text((CharSequence) null, false);
          }
          while (true) {
            if (HighscorePlayerEntry.field_h < 0) {
              AccountRequestState.field_a.position = 0;
              if (!ArchiveProvider.ensureIncomingBytes(1, true)) {
                return false;
              }
              HighscorePlayerEntry.field_h = AccountRequestState.field_a.readCipheredUnsignedByte((byte) 47);
              AccountRequestState.field_a.position = 0;
              SoundEffectPlayback.field_l = param1[HighscorePlayerEntry.field_h];
            }
            if (!ByteArrayPoolSupport.hasCompleteIncomingPacket(-9)) {
              return false;
            }
            if (RichTextWidget.field_P == 0) {
              IntrusiveNodeHashTable.field_j = EmailLoginCredentials.field_k;
              EmailLoginCredentials.field_k = GuestProgressText.field_a;
              GuestProgressText.field_a = CanvasRasterSupport.field_a;
              CanvasRasterSupport.field_a = HighscorePlayerEntry.field_h;
              HighscorePlayerEntry.field_h = -1;
              return true;
            }
            var4 = RichTextWidget.field_P;
            if (SocketArchiveNetworkClient.field_u != 0.0) {
              var4 = (int)((double)var4 + ResizableModalDialog.field_R.nextGaussian() * SocketArchiveNetworkClient.field_u);
              if (var4 < 0) {
                var4 = 0;
              }
            }
            var5 = new DelayedInboundPacket((long)var4 + var2_long, HighscorePlayerEntry.field_h, new byte[SoundEffectPlayback.field_l]);
            for (var6 = 0; SoundEffectPlayback.field_l > var6; var6++) {
              var5.field_r[var6] = AccountRequestState.field_a.payload[var6];
            }
            ImageProducerRasterBuffer.field_n.addLast(false, var5);
            HighscorePlayerEntry.field_h = -1;
          }
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_37_0 = var2;
          stackIn_37_1 = new StringBuilder().append("tb.C(").append(param0).append(',');
          if (param1 == null) {
            stackIn_38_2 = "null";
          } else {
            stackIn_38_2 = "{...}";
          }
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_37_0), ((StringBuilder) (Object) stackIn_37_1).append(stackIn_38_2).append(')').toString());
        }
    }

    public static void clearStaticReferences(byte param0) {
        if (param0 > -43) {
          field_d = (java.applet.Applet) null;
        }
        field_f = null;
        field_b = null;
        field_d = null;
        field_a = null;
        field_e = null;
    }

    final static int hashCp1252Text(CharSequence param0, boolean param1) {
        int var4 = 0;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var5 = 0;
        int stackIn_3_0 = 0;
        int stackIn_8_0 = 0;
        RuntimeException stackIn_11_0 = null;
        StringBuilder stackIn_11_1 = null;
        String stackIn_12_2 = null;
        RuntimeException decompiledCaughtException = null;
        var5 = fleas.field_A ? 1 : 0;
        try {
          var2_int = param0.length();
          var3 = 0;
          if (param1) {
            stackIn_3_0 = 40;
            return stackIn_3_0;
          }
          for (var4 = 0; var4 < var2_int; var4++) {
            var3 = SecondaryNodeDequeIterator.encodeCp1252Character(param0.charAt(var4), 22861) + ((var3 << 5) - var3);
          }
          stackIn_8_0 = var3;
          return stackIn_8_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_11_0 = var2;
          stackIn_11_1 = new StringBuilder().append("tb.A(");
          if (param0 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_11_0), ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(',').append(param1).append(')').toString());
        }
    }

    static {
        field_e = "Right slope: ";
        field_b = "Tiles in the level (1/3)";
        field_a = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789!#$%&'*+-/=?^_{}~";
    }
}
