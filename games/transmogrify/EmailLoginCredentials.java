/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class EmailLoginCredentials extends LoginCredentials {
    static LongKeyObjectTable field_n;
    private String field_i;
    static String field_h;
    static Sprite field_m;
    private String field_l;
    static long field_j;
    static String[] field_k;

    public static void clearStaticReferences(byte param0) {
        field_h = null;
        if (param0 < -75) {
          field_k = null;
          field_m = null;
          field_n = null;
          return;
        }
        field_m = (Sprite) null;
        field_k = null;
        field_m = null;
        field_n = null;
    }

    final void writeCredentials(byte param0, PacketBuffer param1) {
        try {
          if (param0 >= -50) {
            EmailLoginCredentials.clearStaticReferences((byte) -2);
          }
          param1.writePrefixedString(this.field_l, 124);
          param1.writeBase38String((byte) 118, this.field_i);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) runtimeException), "ac.D(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final static MusicPatch loadMusicPatch(int param0, int param1, ResourceArchive param2) {
        byte[] var3 = null;
        RuntimeException var3_ref = null;
        byte[] var4 = null;
        MusicPatch stackIn_6_0 = null;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var4 = param2.getFlatFile((byte) -121, param0);
          var3 = var4;
          if (var4 == null) {
            return null;
          }
          if (param1 != 270) {
            field_j = -92L;
          }
          stackIn_6_0 = new MusicPatch(var4);
          return stackIn_6_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_9_0 = var3_ref;
          stackIn_9_1 = new StringBuilder().append("ac.E(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(')').toString());
        }
    }

    final LoginCredentialType getCredentialType(int param0) {
        if (param0 != -184) {
          ResourceArchive var3 = (ResourceArchive) null;
          EmailLoginCredentials.loadMusicPatch(31, -57, (ResourceArchive) null);
          return DialWidget.field_I;
        }
        return DialWidget.field_I;
    }

    final static String rackName(int param0, TileRack param1) {
        RuntimeException var2 = null;
        TileRack var3 = null;
        String stackIn_4_0 = null;
        String stackIn_8_0 = null;
        String stackIn_10_0 = null;
        String stackIn_12_0 = null;
        RuntimeException stackIn_15_0 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 < 13) {
            var3 = (TileRack) null;
            EmailLoginCredentials.rackName(-41, (TileRack) null);
          }
          if (param1 == SoundPlaybackNode.submissionRack) {
            stackIn_4_0 = "submission_rack";
            return stackIn_4_0;
          }
          if (DialogTransitionState.carryoverRack == param1) {
            stackIn_12_0 = "carryover_rack";
            return stackIn_12_0;
          }
          if (param1 == MusicPatch.newRack) {
            stackIn_10_0 = "new_rack";
            return stackIn_10_0;
          }
          stackIn_8_0 = "Error:" + param1;
          return stackIn_8_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_15_0 = var2;
          stackIn_15_1 = new StringBuilder().append("ac.F(").append(param0).append(',');
          if (param1 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(')').toString());
        }
    }

    final static Sprite loadSpriteFromArchive(int param0, int param1, ResourceArchive param2, boolean param3) {
        RuntimeException var4 = null;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param3) {
            field_j = -83L;
          }
          if (WhirlpoolHasher.decodeArchiveSpriteGroup(param1, 0, param0, param2)) {
            return ClientClockAndArchiveSupport.buildFirstDecodedBitmapSprite(true);
          }
          return null;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_8_0 = var4;
          stackIn_8_1 = new StringBuilder().append("ac.H(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param3).append(')').toString());
        }
    }

    EmailLoginCredentials(String param0, String param1) {
        try {
          this.field_i = param1;
          this.field_l = param0;
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) runtimeException), "ac.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_h = "Cancel";
        field_m = new Sprite(270, 70);
        field_k = new String[]{"All scores", "My scores", "Best each"};
    }
}
