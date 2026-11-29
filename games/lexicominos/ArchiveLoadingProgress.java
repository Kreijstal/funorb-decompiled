/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ArchiveLoadingProgress {
    static String field_g;
    static String field_b;
    private int field_h;
    String field_f;
    private int field_d;
    private ArchiveLoadStep[] field_a;
    private int field_e;
    float field_c;

    final static RgbSprite[] loadRgbSpriteFramesByName(String param0, String param1, ResourceArchive param2, int param3) {
        int var4_int = 0;
        RuntimeException var4 = null;
        int var5 = 0;
        int[] var6 = null;
        RgbSprite[] stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param3 != 22306) {
            var6 = (int[]) null;
            ArchiveLoadingProgress.pollIncomingGamePacket((int[]) null, false);
          }
          var4_int = param2.getGroupIdByName(param0, (byte) -89);
          var5 = param2.getFileIdByName(param1, -27964, var4_int);
          stackIn_3_0 = TileDropComponent.loadRgbSpriteFramesById(var5, (byte) -117, param2, var4_int);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_6_0 = var4;
          stackIn_6_1 = new StringBuilder().append("td.C(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          stackIn_9_1 = ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',');
          if (param1 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          stackIn_12_1 = ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',');
          if (param2 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',').append(param3).append(')').toString());
        }
    }

    final static boolean pollIncomingGamePacket(int[] param0, boolean param1) {
        int var5_int = 0;
        int var6 = 0;
        IntrusiveDeque stackIn_12_0 = null;
        boolean stackIn_13_1 = false;
        RuntimeException stackIn_44_0 = null;
        StringBuilder stackIn_44_1 = null;
        String stackIn_45_2 = null;
        RuntimeException decompiledCaughtException = null;
        long var2_long = 0L;
        RuntimeException var2 = null;
        DelayedGamePacket var4_ref_c = null;
        int var4 = 0;
        DelayedGamePacket var5 = null;
        int var7 = 0;
        var7 = Lexicominos.field_L ? 1 : 0;
        try {
          if (ConnectedGameState.field_b != AgeValidator.field_m) {
            return false;
          }
          if (param1) {
            return true;
          }
          var2_long = ClientTimingSupport.correctedCurrentTimeMillis(0);
          if (0 != FieldValidationState.field_f &&
            0 > RichTextLayout.field_r) {
            stackIn_12_0 = PackedWordDictionary.field_f;
            stackIn_13_1 = !(param1);
            var4_ref_c = (DelayedGamePacket) (((IntrusiveDeque) (Object) stackIn_12_0).beginForward(stackIn_13_1));
            if (var4_ref_c != null &&
              var2_long > var4_ref_c.field_l) {
              var4_ref_c.unlink((byte) -119);
              EmailLoginCredentials.field_c = var4_ref_c.field_h.length;
              IntroAnimationDecoder.field_a.position = 0;
              for (var5_int = 0; EmailLoginCredentials.field_c > var5_int; var5_int++) {
                IntroAnimationDecoder.field_a.payload[var5_int] = var4_ref_c.field_h[var5_int];
              }
              PendingGameQueryQueue.field_b = ChatMessage.field_a;
              ChatMessage.field_a = TextHotspotBounds.field_i;
              TextHotspotBounds.field_i = ArchiveSourceManager.field_d;
              ArchiveSourceManager.field_d = var4_ref_c.field_k;
              return true;
            }
          }
          while (true) {
            if (RichTextLayout.field_r < 0) {
              IntroAnimationDecoder.field_a.position = 0;
              if (!EmailLoginCredentials.pollIncomingBytes(1, 10343)) {
                return false;
              }
              RichTextLayout.field_r = IntroAnimationDecoder.field_a.readCipheredByte((byte) -76);
              IntroAnimationDecoder.field_a.position = 0;
              EmailLoginCredentials.field_c = param0[RichTextLayout.field_r];
            }
            if (!NetworkArchiveRequest.pollPacketPayload(2)) {
              return false;
            }
            if (FieldValidationState.field_f == 0) {
              PendingGameQueryQueue.field_b = ChatMessage.field_a;
              ChatMessage.field_a = TextHotspotBounds.field_i;
              TextHotspotBounds.field_i = ArchiveSourceManager.field_d;
              ArchiveSourceManager.field_d = RichTextLayout.field_r;
              RichTextLayout.field_r = -1;
              return true;
            }
            var4 = FieldValidationState.field_f;
            if (0.0 != CachedArchiveSource.field_u) {
              var4 = (int)((double)var4 + IndexedSpriteState.field_a.nextGaussian() * CachedArchiveSource.field_u);
              if (var4 < 0) {
                var4 = 0;
              }
            }
            var5 = new DelayedGamePacket((long)var4 + var2_long, RichTextLayout.field_r, new byte[EmailLoginCredentials.field_c]);
            for (var6 = 0; EmailLoginCredentials.field_c > var6; var6++) {
              var5.field_h[var6] = IntroAnimationDecoder.field_a.payload[var6];
            }
            PackedWordDictionary.field_f.addLast(125, var5);
            RichTextLayout.field_r = -1;
          }
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_44_0 = var2;
          stackIn_44_1 = new StringBuilder().append("td.E(");
          if (param0 == null) {
            stackIn_45_2 = "null";
          } else {
            stackIn_45_2 = "{...}";
          }
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) stackIn_44_0), ((StringBuilder) (Object) stackIn_44_1).append(stackIn_45_2).append(',').append(param1).append(')').toString());
        }
    }

    final static void groupBucketedFacesByPriority(int param0, int[] param1, int param2, byte[] param3, int param4) {
        int incrementValue$0 = 0;
        int incrementValue$1 = 0;
        byte dupTemp$2 = 0;
        int dupTemp$3 = 0;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var5_int = 0;
        RuntimeException var5 = null;
        int var6 = 0;
        int var7 = 0;
        var7 = Lexicominos.field_L ? 1 : 0;
        try {
          var5_int = param0;
          while (true) {
            if (MeshDepthBuckets.field_b.length <= var5_int) {
              return;
            }
            param2 = MeshDepthBuckets.field_b[var5_int];
            var6 = var5_int << 4;
            while (true) {
              incrementValue$0 = param2;
              param2--;
              if (0 == incrementValue$0) {
                var5_int++;
                break;
              }
              incrementValue$1 = var6;
              var6++;
              param4 = WeightedLruCache.field_a[incrementValue$1];
              dupTemp$2 = param3[param4];
              dupTemp$3 = param1[dupTemp$2];
              param1[dupTemp$2] = dupTemp$3 + 1;
              WeightedLruCache.field_a[dupTemp$3] = param4;
            }
          }
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_10_0 = var5;
          stackIn_10_1 = new StringBuilder().append("td.B(").append(param0).append(',');
          if (param1 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          stackIn_13_1 = ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',').append(param4).append(')').toString());
        }
    }

    private final void updateDisplayedLoadProgress(byte param0, ArchiveLoadStep param1, int param2) {
        float var4_float = 0.0f;
        RuntimeException var4 = null;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != 37) {
            return;
          }
          var4_float = (float)param2 / 100.0f + (float)(1 + this.field_h);
          this.field_c = var4_float * (float)this.field_d / (float)(this.field_e + 1);
          if (0 == param2) {
            this.field_f = param1.field_b;
            return;
          }
          this.field_f = param1.field_e + " - " + param2 + "%";
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_8_0 = var4;
          stackIn_8_1 = new StringBuilder().append("td.D(").append(param0).append(',');
          if (param1 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param2).append(')').toString());
        }
    }

    final boolean pollArchiveLoadSteps(int param0) {
        ArchiveLoadStep var2;
        int var3;
        ArchiveLoadStep var4;
        var3 = Lexicominos.field_L ? 1 : 0;
        if (param0 > -38) {
          this.field_e = -36;
        }
        while (this.field_e > this.field_h) {
          var4 = this.field_a[this.field_h];
          var2 = var4;
          if (!var4.field_d.ensureIndexLoaded(88)) {
            this.updateDisplayedLoadProgress((byte) 37, var4, 0);
            return false;
          }
          if (var4.field_i >= 0 &&
            !var4.field_d.tryLoadGroup(5, var4.field_i)) {
            this.updateDisplayedLoadProgress((byte) 37, var2, var4.field_d.getGroupLoadPercent((byte) -91, var4.field_i));
            return false;
          }
          if (var4.field_f != null &&
            !var4.field_d.tryLoadGroupByName(var4.field_f, 10762)) {
            this.updateDisplayedLoadProgress((byte) 37, var2, var4.field_d.getGroupLoadPercentByName(var4.field_f, (byte) 121));
            return false;
          }
          if (var4.field_i < 0 &&
            var4.field_f == null &&
            var4.field_e != null &&
            !var4.field_d.tryLoadAllGroups((byte) -126)) {
            this.updateDisplayedLoadProgress((byte) 37, var2, var4.field_d.getArchiveLoadPercent(false));
            return false;
          }
          this.field_h = this.field_h + 1;
        }
        return true;
    }

    private ArchiveLoadingProgress() throws Throwable {
        throw new Error();
    }

    public static void clearStaticReferences(int param0) {
        field_b = null;
        field_g = null;
        if (param0 == 0) {
          return;
        }
        field_b = (String) null;
    }

    static {
        field_b = "This password contains repeated characters, and would be easy to guess";
        field_g = "TUTORIAL";
    }
}
