/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class ThreeSliceButtonStyle extends DefaultTextWidgetRenderer {
    private int field_z;
    static int field_x;
    static int field_y;
    private int field_t;
    static String[] field_u;
    private int field_B;
    static String field_C;
    static String field_v;
    private Sprite[] field_w;

    final static Archive createCachedResourceArchive(boolean param0, int param1, int param2, int param3, boolean param4, boolean param5) {
        try {
          Object var6 = null;
          Object var7 = null;
          CachedArchiveSource var8 = null;
          String var9 = null;
          Archive stackIn_17_0 = null;
          Throwable decompiledCaughtException = null;
          try {
            var6 = null;
            var7 = null;
            if (null != RotationQuaternion.field_f.field_o) {
              MultiplayerStatusMessages.field_g = new BufferedRandomAccessFile(RotationQuaternion.field_f.field_o, 5200, 0);
              RotationQuaternion.field_f.field_o = null;
              var6 = new SectorCacheStore(255, MultiplayerStatusMessages.field_g, new BufferedRandomAccessFile(RotationQuaternion.field_f.field_r, 12000, 0), 2097152);
            }
            if (MultiplayerStatusMessages.field_g != null) {
              if (null == ProxyAuthenticationRequiredException.field_g) {
                ProxyAuthenticationRequiredException.field_g = new BufferedRandomAccessFile[RotationQuaternion.field_f.field_n.length];
              }
              if (null == ProxyAuthenticationRequiredException.field_g[param3]) {
                ProxyAuthenticationRequiredException.field_g[param3] = new BufferedRandomAccessFile(RotationQuaternion.field_f.field_n[param3], 12000, 0);
                RotationQuaternion.field_f.field_n[param3] = null;
              }
              var7 = new SectorCacheStore(param3, MultiplayerStatusMessages.field_g, ProxyAuthenticationRequiredException.field_g[param3], 2097152);
            }
            var8 = MusicTransitionSupport.field_c.getOrCreateArchiveSource(18162, (SectorCacheStore) (var6), param0, param3, (SectorCacheStore) (var7));
            if (param4) {
              var8.prefetchAllGroups((byte) 81);
            }
            if (param1 < 116) {
              var9 = (String) null;
              ThreeSliceButtonStyle.findFriendByName((String) null, 52);
            }
            stackIn_17_0 = new Archive(var8, param5, param2);
            return stackIn_17_0;
          } catch (java.io.IOException decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var6 = (IOException) (Object) decompiledCaughtException;
            throw new RuntimeException(((IOException) (var6)).toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    public ThreeSliceButtonStyle() {
        this(2188450, 2591221, 9543);
    }

    public static void clearStaticReferences(boolean param0) {
        field_v = null;
        field_u = null;
        if (!param0) {
          return;
        }
        field_C = null;
    }

    final static SocialListPlayerRow findFriendByName(String param0, int param1) {
        String var2 = null;
        SocialListPlayerRow var3 = null;
        String var4 = null;
        int var5 = 0;
        CharSequence var6 = null;
        CharSequence var7 = null;
        Object stackIn_12_0 = null;
        SocialListPlayerRow stackIn_19_0 = null;
        RuntimeException stackIn_24_0 = null;
        StringBuilder stackIn_24_1 = null;
        String stackIn_25_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2_ref = null;
        var5 = Vertigo2.field_L ? 1 : 0;
        try {
          if (SlopeMagnitudeTextureFilter.field_A == null) {
            return null;
          }
          if (param0 == null) {
            return null;
          }
          if (param0.length() == 0) {
            return null;
          }
          if (param1 != 0) {
            ThreeSliceButtonStyle.clearStaticReferences(true);
          }
          var6 = (CharSequence) ((Object) param0);
          var2 = PlayerNameAndMenuSupport.normalizePlayerName(var6, 320);
          if (var2 == null) {
            stackIn_12_0 = null;
            return (SocialListPlayerRow) (stackIn_12_0);
          }
          var3 = (SocialListPlayerRow) (SlopeMagnitudeTextureFilter.field_A.get(3661, (long)var2.hashCode()));
          while (var3 != null) {
            var7 = (CharSequence) ((Object) var3.field_Mb);
            var4 = PlayerNameAndMenuSupport.normalizePlayerName(var7, param1 + 320);
            if (var4.equals(var2)) {
              stackIn_19_0 = var3;
              return stackIn_19_0;
            }
            var3 = (SocialListPlayerRow) (SlopeMagnitudeTextureFilter.field_A.nextWithSameKey(-121));
          }
          return null;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          stackIn_24_0 = var2_ref;
          stackIn_24_1 = new StringBuilder().append("vo.E(");
          if (param0 == null) {
            stackIn_25_2 = "null";
          } else {
            stackIn_25_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_24_0), ((StringBuilder) (Object) stackIn_24_1).append(stackIn_25_2).append(',').append(param1).append(')').toString());
        }
    }

    private ThreeSliceButtonStyle(int param0, int param1, int param2) {
        this.field_l = VertexNormalAccumulator.field_a;
        this.field_z = param1;
        this.field_w = QuickChatPhraseDefinition.field_z;
        this.field_B = param2;
        this.field_t = param0;
    }

    final static void closeLoginProgressNotice(byte param0) {
        int var1;
        int var2;
        var2 = Vertigo2.field_L ? 1 : 0;
        SocketArchiveNetworkClient.field_t = null;
        if (param0 != 117) {
          return;
        }
        PacketBuffer.field_t = false;
        if (ArchiveNetworkClient.field_e) {
          BirthDateValidator.field_l.showConnectionFailure(param0 ^ 2121781);
        } else {
          var1 = PlayerNameAndMenuSupport.field_b;
          if (0 < var1) {
            if (1 != var1) {
              SocketArchiveNetworkClient.field_t = Vertigo2.substituteIndexedPlaceholders(new String[]{Integer.toString(var1)}, CheckboxLabelStyle.field_a, param0 - 111);
            } else {
              SocketArchiveNetworkClient.field_t = FullscreenNoticeType.field_c;
            }
            SocketArchiveNetworkClient.field_t = StrongCacheEntry.concatenateTextSegments(new CharSequence[]{(CharSequence) ((Object) SocketArchiveNetworkClient.field_t), (CharSequence) ((Object) "<br>"), (CharSequence) ((Object) WidgetAppearance.field_j)}, param0 - 31);
          }
          BirthDateValidator.field_l.closeDialog((byte) 63);
          ChatInputAndLoginNotice.showLoginLoadingPanel(-33);
        }
    }

    public final void paintWidget(boolean param0, int param1, boolean param2, UiWidget param3, int param4) {
        int stackIn_8_0 = 0;
        int stackIn_16_0 = 0;
        int stackIn_19_0 = 0;
        RuntimeException stackIn_23_0 = null;
        StringBuilder stackIn_23_1 = null;
        String stackIn_24_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var6_int = 0;
        RuntimeException var6 = null;
        int var7 = 0;
        int var8 = 0;
        try {
          if (!param2) {
            return;
          }
          if (!param3.field_p) {
            stackIn_8_0 = (param3.isFocused(110)) ? 1 : 0;
          } else {
            stackIn_8_0 = 1;
          }
          var6_int = stackIn_8_0;
          if (param3 instanceof InteractiveWidget) {
            param0 = param0 & ((InteractiveWidget) (param3)).field_F;
          }
          if (param0) {
            if (var6_int != 0) {
              stackIn_16_0 = this.field_z;
            } else {
              stackIn_16_0 = this.field_t;
            }
          } else {
            stackIn_16_0 = this.field_B;
          }
          var7 = stackIn_16_0;
          stackIn_19_0 = (param0) ? 16777215 : 7105644;
          var8 = stackIn_19_0;
          LeaderboardRequest.drawTiledHorizontalSpriteStrip((byte) 49, this.field_w, (param3.height - this.field_w[0].field_B >> 1) + param4 + param3.y, param3.width, param3.x + param1, var7);
          this.field_l.drawParagraph(param3.text, param1 + param3.x, -2 + (param4 + param3.y), param3.width, param3.height, var8, -1, 1, 1, this.field_l.field_z);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_23_0 = var6;
          stackIn_23_1 = new StringBuilder().append("vo.A(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_24_2 = "null";
          } else {
            stackIn_24_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_23_0), ((StringBuilder) (Object) stackIn_23_1).append(stackIn_24_2).append(',').append(param4).append(')').toString());
        }
    }

    static {
        field_v = "Options";
        field_C = "Spectate";
    }
}
