/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class ColorImageRowCache {
    static QuickChatParameterType field_e;
    private ColorImageRowEntry[] field_m;
    private IntrusiveDeque field_i;
    private int field_g;
    static int field_j;
    private int field_d;
    private int field_k;
    private int field_b;
    private int[][][] field_l;
    static String field_h;
    static UiPanel field_a;
    boolean field_c;
    static UiPanel field_f;

    final int[][] getColorRow(int param0, int param1) {
        boolean stackIn_6_1 = false;
        boolean stackIn_11_1 = false;
        ColorImageRowEntry var3;
        ColorImageRowEntry var4;
        int var5;
        var5 = Vertigo2.field_L ? 1 : 0;
        if (param1 != -2) {
          this.field_g = -121;
        }
        if (this.field_k == this.field_g) {
          stackIn_6_1 = (null == this.field_m[param0]);
          this.field_c = stackIn_6_1;
          this.field_m[param0] = ColorImageRowEntry.field_v;
          return this.field_l[param0];
        }
        if (this.field_g == 1) {
          stackIn_11_1 = (this.field_b != param0);
          this.field_c = stackIn_11_1;
          this.field_b = param0;
          return this.field_l[0];
        }
        var3 = this.field_m[param0];
        if (var3 == null) {
          this.field_c = true;
          if (this.field_g <= this.field_d) {
            var4 = (ColorImageRowEntry) (this.field_i.beginForward((byte) -45));
            var3 = new ColorImageRowEntry(param0, var4.field_s);
            this.field_m[var4.field_r] = null;
            var4.unlink(param1 ^ -4);
          } else {
            var3 = new ColorImageRowEntry(param0, this.field_d);
            this.field_d = this.field_d + 1;
          }
          this.field_m[param0] = var3;
        } else {
          this.field_c = false;
        }
        this.field_i.addLast(var3, (byte) 27);
        return this.field_l[var3.field_s];
    }

    final static byte[] getSeededNoisePermutation(int param0, byte param1) {
        CachedNoisePermutation var2;
        byte[] var3;
        Random var4;
        int var5;
        int var6;
        int var7;
        int var8;
        int var9;
        byte[] var10;
        byte[] var11;
        int var5Lifetime1;
        var9 = Vertigo2.field_L ? 1 : 0;
        var2 = (CachedNoisePermutation) (RandomAccessCacheFile.field_c.findAndTouchNode((long)param0, false));
        if (var2 == null) {
          var11 = new byte[512];
          var10 = var11;
          var3 = var10;
          var4 = new Random((long)param0);
          for (var5 = 0; var5 < 255; var5++) {
            var3[var5] = (byte)var5;
          }
          for (var5Lifetime1 = 0; var5Lifetime1 < 255; var5Lifetime1++) {
            var6 = -var5Lifetime1 + 255;
            var7 = LobbyInitializationAndMath.nextBoundedRandomInt(-116, var4, var6);
            var8 = var11[var7];
            var3[var7] = var11[var6];
            var3[511 - var5Lifetime1] = (byte) var8;
            var3[var6] = (byte) var8;
          }
          var2 = new CachedNoisePermutation(var11);
          RandomAccessCacheFile.field_c.cacheNode(-1, var2, (long)param0);
        }
        if (param1 != 38) {
          ColorImageRowCache.resetChatSendWindow((byte) 22);
        }
        return var2.field_t;
    }

    public static void clearChatAndWidgetReferences(boolean param0) {
        if (!param0) {
          ColorImageRowCache.closeChatComposerAndRestoreHeader((byte) -122);
        }
        field_f = null;
        field_e = null;
        field_h = null;
        field_a = null;
    }

    final static void resetChatSendWindow(byte param0) {
        SoundCache.field_a = SpriteArchiveAndClientClock.correctedCurrentTimeMillis(53);
        if (param0 != 43) {
          ColorImageRowCache.getSeededNoisePermutation(-94, (byte) -26);
        }
        IntrusiveDeque.field_d = 0;
    }

    final int[][][] getFullColorImage(int param0) {
        int var2 = 0;
        int var3 = Vertigo2.field_L ? 1 : 0;
        if (this.field_k != this.field_g) {
          throw new RuntimeException("Can only retrieve a full image cache");
        }
        for (var2 = param0; this.field_g > var2; var2++) {
          this.field_m[var2] = ColorImageRowEntry.field_v;
        }
        return this.field_l;
    }

    final static byte[] copyBytes(byte[] param0, byte param1) {
        int var2_int = 0;
        RuntimeException var2 = null;
        byte[] var3 = null;
        byte[] stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var2_int = param0.length;
          var3 = new byte[var2_int];
          ArrayBlockSupport.copyByteRange(param0, 0, var3, 0, var2_int);
          if (param1 != 103) {
            field_h = (String) null;
          }
          stackIn_3_0 = var3;
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_6_0 = var2;
          stackIn_6_1 = new StringBuilder().append("kk.H(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(')').toString());
        }
    }

    final static void closeChatComposerAndRestoreHeader(byte param0) {
        MouseWheelInput.field_a = true;
        if (param0 <= 78) {
          ColorImageRowCache.getSeededNoisePermutation(117, (byte) 117);
        }
        field_a = null;
        SpriteArchiveAndClientClock.field_c = null;
        if (null != LoadingProgressBar.field_a) {
          SharedPanelAndClientSettingsResources.field_d = LoadingProgressBar.field_a;
          TextureMaterialProperties.field_b = MaskBlendTextureFilter.field_z;
          SharedPanelAndClientSettingsResources.field_d.field_B = -1;
          SharedPanelAndClientSettingsResources.field_d.field_H = -1;
          MaskBlendTextureFilter.field_z = null;
          LoadingProgressBar.field_a = null;
        }
        SamplePlaybackEntry.field_o = null;
        PlayerAvatarRenderer.field_j = null;
        ConfirmedEmailAvailabilityValidator.field_s = null;
    }

    ColorImageRowCache(int param0, int param1, int param2) {
        this.field_b = -1;
        this.field_d = 0;
        this.field_i = new IntrusiveDeque();
        this.field_c = false;
        this.field_g = param0;
        this.field_k = param1;
        this.field_l = new int[this.field_g][3][param2];
        this.field_m = new ColorImageRowEntry[this.field_k];
    }

    final void clearImageCache(int param0) {
        int var2 = 0;
        int var3 = Vertigo2.field_L ? 1 : 0;
        for (var2 = 0; this.field_g > var2; var2++) {
          this.field_l[var2][0] = null;
          this.field_l[var2][1] = null;
          this.field_l[var2][2] = null;
          this.field_l[var2] = (int[][]) null;
        }
        this.field_l = (int[][][]) null;
        if (param0 != 32764) {
          return;
        }
        this.field_m = null;
        this.field_i.clear(0);
        this.field_i = null;
    }

    static {
        field_e = new QuickChatParameterType(7, 0, 1, 1);
        field_h = "You need to play <%0> more rated games to unlock this option.";
    }
}
