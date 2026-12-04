/*
 * Decompiled by CFR-JS 0.4.0.
 */
class TextFieldRenderer extends DefaultTextWidgetRenderer {
    static FullscreenNoticeType field_x;
    static RgbSprite[] field_w;

    public final void paintWidget(byte param0, UiWidget param1, int param2, int param3, boolean param4) {
        try {
          if (param4) {
            DualLinkNode.drawBeveledFrame(2, param2 + param1.field_q, param1.field_x, param1.field_s, param3 + param1.field_v);
          }
          super.paintWidget(param0, param1, param2, param3, param4);
        } catch (RuntimeException runtimeException) {
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) runtimeException), "mc.B(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ',' + param4 + ')');
        }
    }

    TextFieldRenderer(BitmapFont param0, int param1) {
        super(param0, 4, 2, 2, 2, param1, -1, 0, 1, param0.field_H, -1, 2147483647, false);
    }

    public static void clearDeclaredStaticReferences(int param0) {
        field_x = null;
        field_w = null;
        int var1 = 44 / ((param0 + 51) / 47);
    }

    TextFieldRenderer(int param0) {
        this(MusicPatchNode.field_C, param0);
    }

    final static void setScaledAnimationTiming(int param0, int param1) {
        MenuFrameState.field_d = (param0 << 16) / param1;
        MenuFrameState.field_g = 100 * param0 / 150;
        MenuFrameState.field_c = param0 * 400 / 150;
    }

    final static void defineMenuScreenActions(byte param0, int param1, int[] param2) {
        try {
          if (param0 <= 15) {
            TextFieldRenderer.clearDeclaredStaticReferences(21);
          }
          TextLineMetrics.field_f[param1] = param2;
          GlowingOrbAnimation.field_f[param1] = (DungeonAssaultScreen) ((Object) new MenuScreen(param1));
        } catch (RuntimeException runtimeException) {
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) runtimeException), "mc.D(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    final static void submitRaidPartySelection(String param0, int param1, boolean param2, boolean[] param3) {
        int var5 = 0;
        int var4_int = 0;
        int var6 = 0;
        String var7 = null;
        String var8 = null;
        String var9 = null;
        RuntimeException stackIn_24_0 = null;
        StringBuilder stackIn_24_1 = null;
        String stackIn_25_2 = null;
        StringBuilder stackIn_27_1 = null;
        String stackIn_28_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var4 = null;
        var6 = DungeonAssault.field_K;
        try {
          if (ScrollableWidgetContainer.isOfflineMode(param2)) {
            var7 = (String) null;
            throw new RuntimeException((String) null);
          }
          if (SpriteAnimation.matchesLocalDisplayName(true, param0)) {
            var8 = (String) null;
            throw new RuntimeException((String) null);
          }
          if (null == DungeonProfileState.field_d) {
            var9 = (String) null;
            throw new RuntimeException((String) null);
          }
          if (!DungeonProfileState.field_d.field_H) {
            DungeonRoomType.field_B.writeCipheredByte((byte) -89, 58);
          }
          DungeonSoundEffectPlayback.hideTutorialPanel(121);
          DungeonRoomType.field_B.writeCipheredByte((byte) -105, 61);
          var4_int = 0;
          for (var5 = 0; var5 < 8; var5++) {
            if (param3[var5]) {
              var4_int = var4_int | 1 << var5;
            }
          }
          DungeonRoomType.field_B.writeShort(param1, -97);
          DungeonRoomType.field_B.writeByte(6, var4_int);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_24_0 = var4;
          stackIn_24_1 = new StringBuilder().append("mc.E(");
          if (param0 == null) {
            stackIn_25_2 = "null";
          } else {
            stackIn_25_2 = "{...}";
          }
          stackIn_27_1 = ((StringBuilder) (Object) stackIn_24_1).append(stackIn_25_2).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_28_2 = "null";
          } else {
            stackIn_28_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_24_0), ((StringBuilder) (Object) stackIn_27_1).append(stackIn_28_2).append(')').toString());
        }
    }

    static {
        field_x = new FullscreenNoticeType();
    }
}
