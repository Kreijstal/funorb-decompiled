/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ByteArrayPoolSupport {
    static AccountRequestState field_b;
    static double[][] field_a;

    final synchronized static byte[] acquireByteArray(int param0, int param1) {
        int fieldTemp$19 = 0;
        int fieldTemp$20 = 0;
        int dupTemp$21 = 0;
        byte[][] arrayValue$22 = null;
        int fieldTemp$18 = 0;
        int fieldTemp$14 = 0;
        int fieldTemp$15 = 0;
        int dupTemp$16 = 0;
        byte[][] arrayValue$17 = null;
        int fieldTemp$2 = 0;
        int dupTemp$3 = 0;
        byte[][] arrayValue$4 = null;
        int fieldTemp$5 = 0;
        int dupTemp$6 = 0;
        byte[][] arrayValue$7 = null;
        int fieldTemp$13 = 0;
        int dupTemp$8 = 0;
        byte[][] arrayValue$9 = null;
        int fieldTemp$12 = 0;
        int dupTemp$10 = 0;
        byte[][] arrayValue$11 = null;
        byte[] var2_ref_byte__;
        int var2;
        byte[] var3;
        int var2Lifetime1;
        int var2Lifetime2;
        int var2Lifetime3;
        int var2Lifetime4;
        int var2Lifetime1Lifetime1;
        byte[] var2_ref_byte__Lifetime1;
        byte[] var2_ref_byte__Lifetime2;
        byte[] var2_ref_byte__Lifetime3;
        byte[] var2_ref_byte__Lifetime4;
        byte[] var3Lifetime1;
        byte[] var3Lifetime2;
        byte[] var3Lifetime3;
        byte[] var2_ref_byte__Lifetime5;
        byte[] var2_ref_byte__Lifetime6;
        byte[] var2_ref_byte__Lifetime7;
        byte[] var3Lifetime4;
        byte[] var3Lifetime1Lifetime1;
        if (param0 >= -46) {
          field_b = (AccountRequestState) null;
          if (param1 != 100) {
            if (5000 == param1 &&
              CheckboxWidget.field_E > 0) {
              fieldTemp$19 = CheckboxWidget.field_E - 1;
              CheckboxWidget.field_E = CheckboxWidget.field_E - 1;
              var2_ref_byte__ = ArchiveConnectionProgress.field_b[fieldTemp$19];
              ArchiveConnectionProgress.field_b[CheckboxWidget.field_E] = null;
              return var2_ref_byte__;
            }
            if (param1 == 30000 &&
              CacheEntry.field_s > 0) {
              fieldTemp$20 = CacheEntry.field_s - 1;
              CacheEntry.field_s = CacheEntry.field_s - 1;
              var2_ref_byte__ = GrayscaleTintTextureOperation.field_t[fieldTemp$20];
              GrayscaleTintTextureOperation.field_t[CacheEntry.field_s] = null;
              return var2_ref_byte__;
            }
            if (null == ArchiveContainerSupport.field_d) {
              return new byte[param1];
            }
            for (var2 = 0; ThemedButtonRenderer.field_r.length > var2; var2++) {
              if (ThemedButtonRenderer.field_r[var2] == param1 &&
                RankingMetricSupport.field_a[var2] > 0) {
                dupTemp$21 = RankingMetricSupport.field_a[var2] - 1;
                arrayValue$22 = ArchiveContainerSupport.field_d[var2];
                RankingMetricSupport.field_a[var2] = dupTemp$21;
                var3 = arrayValue$22[dupTemp$21];
                ArchiveContainerSupport.field_d[var2][RankingMetricSupport.field_a[var2]] = null;
                return var3;
              }
            }
            return new byte[param1];
          }
          if (CachedArchiveSource.field_q > 0) {
            fieldTemp$18 = CachedArchiveSource.field_q - 1;
            CachedArchiveSource.field_q = CachedArchiveSource.field_q - 1;
            var2_ref_byte__Lifetime5 = ByteArrayPoolStorage.field_b[fieldTemp$18];
            ByteArrayPoolStorage.field_b[CachedArchiveSource.field_q] = null;
            return var2_ref_byte__Lifetime5;
          }
          if (5000 == param1 &&
            CheckboxWidget.field_E > 0) {
            fieldTemp$14 = CheckboxWidget.field_E - 1;
            CheckboxWidget.field_E = CheckboxWidget.field_E - 1;
            var2_ref_byte__Lifetime6 = ArchiveConnectionProgress.field_b[fieldTemp$14];
            ArchiveConnectionProgress.field_b[CheckboxWidget.field_E] = null;
            return var2_ref_byte__Lifetime6;
          }
          if (param1 == 30000 &&
            CacheEntry.field_s > 0) {
            fieldTemp$15 = CacheEntry.field_s - 1;
            CacheEntry.field_s = CacheEntry.field_s - 1;
            var2_ref_byte__Lifetime7 = GrayscaleTintTextureOperation.field_t[fieldTemp$15];
            GrayscaleTintTextureOperation.field_t[CacheEntry.field_s] = null;
            return var2_ref_byte__Lifetime7;
          }
          if (null == ArchiveContainerSupport.field_d) {
            return new byte[param1];
          }
          for (var2Lifetime4 = 0; ThemedButtonRenderer.field_r.length > var2Lifetime4; var2Lifetime4++) {
            if (ThemedButtonRenderer.field_r[var2Lifetime4] == param1 &&
              RankingMetricSupport.field_a[var2Lifetime4] > 0) {
              dupTemp$16 = RankingMetricSupport.field_a[var2Lifetime4] - 1;
              arrayValue$17 = ArchiveContainerSupport.field_d[var2Lifetime4];
              RankingMetricSupport.field_a[var2Lifetime4] = dupTemp$16;
              var3Lifetime4 = arrayValue$17[dupTemp$16];
              ArchiveContainerSupport.field_d[var2Lifetime4][RankingMetricSupport.field_a[var2Lifetime4]] = null;
              return var3Lifetime4;
            }
          }
          return new byte[param1];
        }
        if (param1 == 100 &&
          CachedArchiveSource.field_q > 0) {
          fieldTemp$2 = CachedArchiveSource.field_q - 1;
          CachedArchiveSource.field_q = CachedArchiveSource.field_q - 1;
          var2_ref_byte__Lifetime1 = ByteArrayPoolStorage.field_b[fieldTemp$2];
          ByteArrayPoolStorage.field_b[CachedArchiveSource.field_q] = null;
          return var2_ref_byte__Lifetime1;
        }
        if (5000 != param1) {
          if (param1 != 30000) {
            if (null == ArchiveContainerSupport.field_d) {
              return new byte[param1];
            }
            for (var2Lifetime1 = 0; ThemedButtonRenderer.field_r.length > var2Lifetime1; var2Lifetime1++) {
              if (ThemedButtonRenderer.field_r[var2Lifetime1] == param1 &&
                RankingMetricSupport.field_a[var2Lifetime1] > 0) {
                dupTemp$3 = RankingMetricSupport.field_a[var2Lifetime1] - 1;
                arrayValue$4 = ArchiveContainerSupport.field_d[var2Lifetime1];
                RankingMetricSupport.field_a[var2Lifetime1] = dupTemp$3;
                var3Lifetime1 = arrayValue$4[dupTemp$3];
                ArchiveContainerSupport.field_d[var2Lifetime1][RankingMetricSupport.field_a[var2Lifetime1]] = null;
                return var3Lifetime1;
              }
            }
            return new byte[param1];
          }
          if (CacheEntry.field_s > 0) {
            fieldTemp$5 = CacheEntry.field_s - 1;
            CacheEntry.field_s = CacheEntry.field_s - 1;
            var2_ref_byte__Lifetime2 = GrayscaleTintTextureOperation.field_t[fieldTemp$5];
            GrayscaleTintTextureOperation.field_t[CacheEntry.field_s] = null;
            return var2_ref_byte__Lifetime2;
          }
          if (null == ArchiveContainerSupport.field_d) {
            return new byte[param1];
          }
          for (var2Lifetime1Lifetime1 = 0; ThemedButtonRenderer.field_r.length > var2Lifetime1Lifetime1; var2Lifetime1Lifetime1++) {
            if (ThemedButtonRenderer.field_r[var2Lifetime1Lifetime1] == param1 &&
              RankingMetricSupport.field_a[var2Lifetime1Lifetime1] > 0) {
              dupTemp$6 = RankingMetricSupport.field_a[var2Lifetime1Lifetime1] - 1;
              arrayValue$7 = ArchiveContainerSupport.field_d[var2Lifetime1Lifetime1];
              RankingMetricSupport.field_a[var2Lifetime1Lifetime1] = dupTemp$6;
              var3Lifetime1Lifetime1 = arrayValue$7[dupTemp$6];
              ArchiveContainerSupport.field_d[var2Lifetime1Lifetime1][RankingMetricSupport.field_a[var2Lifetime1Lifetime1]] = null;
              return var3Lifetime1Lifetime1;
            }
          }
          return new byte[param1];
        }
        if (CheckboxWidget.field_E > 0) {
          fieldTemp$13 = CheckboxWidget.field_E - 1;
          CheckboxWidget.field_E = CheckboxWidget.field_E - 1;
          var2_ref_byte__Lifetime3 = ArchiveConnectionProgress.field_b[fieldTemp$13];
          ArchiveConnectionProgress.field_b[CheckboxWidget.field_E] = null;
          return var2_ref_byte__Lifetime3;
        }
        if (param1 != 30000) {
          if (null == ArchiveContainerSupport.field_d) {
            return new byte[param1];
          }
          for (var2Lifetime2 = 0; ThemedButtonRenderer.field_r.length > var2Lifetime2; var2Lifetime2++) {
            if (ThemedButtonRenderer.field_r[var2Lifetime2] == param1 &&
              RankingMetricSupport.field_a[var2Lifetime2] > 0) {
              dupTemp$8 = RankingMetricSupport.field_a[var2Lifetime2] - 1;
              arrayValue$9 = ArchiveContainerSupport.field_d[var2Lifetime2];
              RankingMetricSupport.field_a[var2Lifetime2] = dupTemp$8;
              var3Lifetime2 = arrayValue$9[dupTemp$8];
              ArchiveContainerSupport.field_d[var2Lifetime2][RankingMetricSupport.field_a[var2Lifetime2]] = null;
              return var3Lifetime2;
            }
          }
          return new byte[param1];
        }
        if (CacheEntry.field_s > 0) {
          fieldTemp$12 = CacheEntry.field_s - 1;
          CacheEntry.field_s = CacheEntry.field_s - 1;
          var2_ref_byte__Lifetime4 = GrayscaleTintTextureOperation.field_t[fieldTemp$12];
          GrayscaleTintTextureOperation.field_t[CacheEntry.field_s] = null;
          return var2_ref_byte__Lifetime4;
        }
        if (null != ArchiveContainerSupport.field_d) {
          for (var2Lifetime3 = 0; ThemedButtonRenderer.field_r.length > var2Lifetime3; var2Lifetime3++) {
            if (ThemedButtonRenderer.field_r[var2Lifetime3] == param1 &&
              RankingMetricSupport.field_a[var2Lifetime3] > 0) {
              dupTemp$10 = RankingMetricSupport.field_a[var2Lifetime3] - 1;
              arrayValue$11 = ArchiveContainerSupport.field_d[var2Lifetime3];
              RankingMetricSupport.field_a[var2Lifetime3] = dupTemp$10;
              var3Lifetime3 = arrayValue$11[dupTemp$10];
              ArchiveContainerSupport.field_d[var2Lifetime3][RankingMetricSupport.field_a[var2Lifetime3]] = null;
              return var3Lifetime3;
            }
          }
        }
        return new byte[param1];
    }

    final static void initializeArchiveNetwork(int param0, int param1, int param2, int param3, PlatformTaskDispatcher param4, int param5, String param6, int param7, int param8) {
        LevelObject.field_u = param7;
        MatchingFieldValidator.field_r = param1;
        if (param0 != -1) {
          return;
        }
        try {
          MeshScalingSupport.field_c = param3;
          TextFieldValidator.field_g = param2;
          GrowableIntArray.field_a = param4;
          CrossGradientTextureOperation.field_x = param5;
          VoronoiTextureOperation.field_A = param8;
          LogoIntroResources.field_d = param6;
          ArchiveClientState.field_c = (Js5Transport) ((Object) new SocketJs5Transport());
          QuickChatPhraseCache.field_a = new DiskCacheWorker(param4);
          BufferedSocket.field_n = new ArchiveSourceManager(ArchiveClientState.field_c, QuickChatPhraseCache.field_a);
        } catch (RuntimeException runtimeException) {
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) runtimeException), "mg.A(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + (param4 != null ? "{...}" : "null") + ',' + param5 + ',' + (param6 != null ? "{...}" : "null") + ',' + param7 + ',' + param8 + ')');
        }
    }

    public static void clearByteArrayPoolSupportStatics(int param0) {
        field_b = null;
        field_a = (double[][]) null;
        if (param0 >= -23) {
          String var2 = (String) null;
          ByteArrayPoolSupport.initializeArchiveNetwork(-36, 74, 14, 75, (PlatformTaskDispatcher) null, 80, (String) null, -11, -19);
        }
    }

    static {
        field_a = new double[9][9];
        field_b = new AccountRequestState();
    }
}
