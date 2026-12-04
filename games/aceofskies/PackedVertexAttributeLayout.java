/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class PackedVertexAttributeLayout {
    private long field_a;
    private int field_b;

    final static void clearMeshPriorityBucketCounts(int param0) {
        int var4 = AceOfSkies.obfuscationControl ? 1 : 0;
        try {
          int[] var5 = HardwareRendererNativeHeap.field_i;
          int[] var1 = var5;
          int var2 = param0;
          int var3 = var5.length;
          while (var3 > var2) {
            var5[var2++] = 0;
            var5[var2++] = 0;
            var5[var2++] = 0;
            var5[var2++] = 0;
            var5[var2++] = 0;
            var5[var2++] = 0;
            var5[var2++] = 0;
            var5[var2++] = 0;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var1_ref = decompiledCaughtException;
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) var1_ref), "pl.C(" + param0 + ')');
        }
    }

    final VertexAttributeFormat getVertexAttribute(int param0, int param1) {
        int var3 = -83 % ((param1 + 62) / 63);
        return VertexAttributeFormat.getVertexAttributeFormat(this.getVertexAttributeId(param0, -5825), (byte) -101);
    }

    private final int getVertexAttributeId(int param0, int param1) {
        if (param1 == -5825) {
          return 15 & (int)(this.field_a >> VertexAttributeFormat.field_e * param0);
        }
        this.getVertexAttribute(-43, -86);
        return 15 & (int)(this.field_a >> VertexAttributeFormat.field_e * param0);
    }

    private final void appendVertexAttribute(VertexAttributeFormat param0, int param1) {
        try {
          int fieldTemp$0 = this.field_b;
          this.field_b = this.field_b + 1;
          this.field_a = this.field_a | (long)(param0.field_f << VertexAttributeFormat.field_e * fieldTemp$0);
          if (param1 != 15258) {
            int discarded$1 = this.getVertexAttributeId(45, 78);
          }
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "pl.B(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final static void resendPendingHighscores(int opcode, int obfuscationGuard) {
        int obfuscationControl = AceOfSkies.obfuscationControl ? 1 : 0;
        try {
          ScoreSubmission submission = (ScoreSubmission) (OpenGlVertexLayout.pendingScoreSubmissions.first(268435455));
          while (submission != null) {
            SoftwareDepthBuffer.writeScoreSubmission(0, opcode, submission);
            submission = (ScoreSubmission) (OpenGlVertexLayout.pendingScoreSubmissions.next((byte) 103));
          }
          if (obfuscationGuard != 0) {
            return;
          }
          HighscoreQuery query = (HighscoreQuery) (AccountInputAndTooltipState.pendingHighscoreQueries.first(268435455));
          while (query != null) {
            ArchiveRequest.writeHighscoreQuery(opcode, 5, query);
            query = (HighscoreQuery) (AccountInputAndTooltipState.pendingHighscoreQueries.next((byte) 103));
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var2 = decompiledCaughtException;
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) var2), "pl.F(" + opcode + ',' + obfuscationGuard + ')');
        }
    }

    PackedVertexAttributeLayout(VertexAttributeFormat param0) {
        try {
          this.field_b = 1;
          this.field_a = (long)param0.field_f;
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "pl.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    final static void drawHalfBlendedRgbTriangle(int param0, int param1, int param2, int param3, int param4, int param5, int param6, int param7, int param8, int param9, int param10, int param11, int param12, int param13, int param14, boolean param15) {
        int var17 = AceOfSkies.obfuscationControl ? 1 : 0;
        if (param1 >= param8) {
          if (param4 > param1) {
            Aircraft.rasterizeHalfBlendedRgbTriangle(param4, param9, param6, param10, param3, SoftwareRasterizer.framebuffer, param0, param11, param2, param12, param14, param5, param13, param7, param1, param8, (byte) -120);
          } else if (param8 >= param4) {
            Aircraft.rasterizeHalfBlendedRgbTriangle(param1, param0, param12, param13, param14, SoftwareRasterizer.framebuffer, param11, param9, param3, param5, param2, param6, param7, param10, param8, param4, (byte) -46);
          } else {
            Aircraft.rasterizeHalfBlendedRgbTriangle(param1, param0, param6, param7, param3, SoftwareRasterizer.framebuffer, param9, param11, param14, param5, param2, param12, param13, param10, param4, param8, (byte) -24);
          }
        } else if (param4 > param8) {
          Aircraft.rasterizeHalfBlendedRgbTriangle(param4, param9, param5, param13, param2, SoftwareRasterizer.framebuffer, param11, param0, param3, param12, param14, param6, param10, param7, param8, param1, (byte) -70);
        } else if (param1 < param4) {
          Aircraft.rasterizeHalfBlendedRgbTriangle(param8, param11, param5, param7, param2, SoftwareRasterizer.framebuffer, param9, param0, param14, param6, param3, param12, param10, param13, param4, param1, (byte) -65);
        } else {
          Aircraft.rasterizeHalfBlendedRgbTriangle(param8, param11, param12, param10, param14, SoftwareRasterizer.framebuffer, param0, param9, param2, param6, param3, param5, param7, param13, param1, param4, (byte) -102);
        }
        if (!param15) {
          return;
        }
        PackedVertexAttributeLayout.resendPendingHighscores(70, -13);
    }

    PackedVertexAttributeLayout(VertexAttributeFormat[] param0) {
        String stackIn_8_2 = null;
        try {
          for (int var2_int = 0; param0.length > var2_int; var2_int++) {
            this.appendVertexAttribute(param0[var2_int], 15258);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var2 = decompiledCaughtException;
          RuntimeException stackIn_7_0 = var2;
          StringBuilder stackIn_7_1 = new StringBuilder().append("pl.<init>(");
          if (param0 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(')').toString());
        }
    }

    final int getVertexAttributeCount(byte param0) {
        if (param0 != 90) {
          this.field_a = 34L;
          return this.field_b;
        }
        return this.field_b;
    }

    final static String readIncomingPacketText(int param0) {
        int var1 = 123 % ((param0 + 43) / 56);
        return IntKeyLookup.incomingPacket.readNullTerminatedText(-17883);
    }

    static {
    }
}
