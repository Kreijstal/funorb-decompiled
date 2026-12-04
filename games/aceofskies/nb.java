/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class nb extends ka {
    static int[][] field_b;
    static AccountRequestState field_c;

    final static void a(int param0, OpenGlRenderer param1) {
        try {
          if (null == OpenGlRenderer.field_Kb) {
            od var7 = new od();
            byte[] var19 = var7.a(-959081435, 128, 128, 16);
            OpenGlRenderer.field_Kb = sf.a(false, param0 - 145, var19);
          }
          if (mq.field_e == null) {
            aj var9 = new aj();
            byte[] var20 = var9.a(param0 - 12, 128, 16, 128);
            mq.field_e = sf.a(false, -137, var20);
          }
          if (param0 != 8) {
            field_c = (AccountRequestState) null;
          }
          OpenGlNormalMapGenerator var11 = param1.field_cc;
          if (var11.prepareNormalMapShader(true) &&
            null == ho.field_a) {
            byte[] var21 = gg.a(8, -93, 16.0f, new ol(419684), 128, 128, 4.0f, 4.0f, 0.5f, 16, 0.6000000238418579f);
            ho.field_a = sf.a(false, -137, var21);
          }
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "nb.C(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final static void a(int param0, int param1) {
        if (param0 != 10536) {
          OpenGlRenderer var3 = (OpenGlRenderer) null;
          nb.a(-6, (OpenGlRenderer) null);
        }
    }

    nb(OpenGlRenderer param0) {
        try {
          hl discarded$0 = new hl((fq) null, 5126, 3, 0);
          hl discarded$1 = new hl((fq) null, 5126, 2, 0);
          hl discarded$2 = new hl((fq) null, 5126, 3, 0);
          hl discarded$3 = new hl((fq) null, 5121, 4, 0);
          nn discarded$4 = new nn();
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "nb.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    public static void clearStaticReferences(int param0) {
        field_b = (int[][]) null;
        if (param0 < 66) {
          field_c = (AccountRequestState) null;
          field_c = null;
          return;
        }
        field_c = null;
    }

    static {
    }
}
