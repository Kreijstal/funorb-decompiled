/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class DefaultWidgetThemeAccess {
    static String field_a;
    static String field_b;

    final static ClientWidgetTheme getDefaultClientWidgetTheme(int param0) {
        int var1 = 0;
        int var1Lifetime1;
        if (ClientSocialListSupport.field_h != null) {
          var1 = -32 / ((param0 - 70) / 46);
          return ClientSocialListSupport.field_h;
        }
        ClientSocialListSupport.field_h = new ClientWidgetTheme();
        ClientSocialListSupport.field_h.initializeDefaultWidgetTheme(-2, MusicPatchNode.field_C);
        ClientSocialListSupport.field_h.field_e = 6;
        ClientSocialListSupport.field_h.field_i = 14;
        ClientSocialListSupport.field_h.field_k = 7697781;
        ClientSocialListSupport.field_h.field_j = 2763306;
        ClientSocialListSupport.field_h.field_f = GameRequestBuffers.field_e;
        ClientSocialListSupport.field_h.field_h = 4;
        ClientSocialListSupport.field_h.field_l = 0;
        ClientSocialListSupport.field_h.field_g = 5;
        var1Lifetime1 = -32 / ((param0 - 70) / 46);
        return ClientSocialListSupport.field_h;
    }

    final static int[][] getMenuOverlayRowLayout(byte param0) {
        if (param0 != 13) {
          DefaultWidgetThemeAccess.getMenuOverlayRowLayout((byte) 114);
          return LabeledWidgetContainer.field_L;
        }
        return LabeledWidgetContainer.field_L;
    }

    final static void clearMeshDepthBucketCounts(int param0) {
        int[] var1 = null;
        int var2 = 0;
        int var3 = 0;
        int var4 = 0;
        int[] var5 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1_ref = null;
        var4 = DungeonAssault.field_K;
        try {
          var5 = ScreenPoint.field_a;
          var1 = var5;
          var2 = param0;
          var3 = var5.length;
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
          decompiledCaughtException = decompiledCaughtParameter0;
          var1_ref = decompiledCaughtException;
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) var1_ref), "ea.C(" + param0 + ')');
        }
    }

    public static void clearStaticReferences(int param0) {
        if (param0 != 0) {
          DefaultWidgetThemeAccess.getMenuOverlayRowLayout((byte) 19);
          field_b = null;
          field_a = null;
          return;
        }
        field_b = null;
        field_a = null;
    }

    static {
        field_b = "Poison Gas";
        field_a = "Vampire Lord";
    }
}
