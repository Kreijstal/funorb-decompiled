/*
 * Decompiled by CFR-JS 0.4.0.
 */
class DualLinkNode extends IntrusiveNode {
    DualLinkNode secondaryNext;
    static int field_o;
    static int[] field_n;
    DualLinkNode secondaryPrevious;
    static String field_k;
    static LobbyWidget field_j;
    long secondaryKey;

    final long getSecondaryKey(int param0) {
        if (param0 != 0) {
          return -20L;
        }
        return this.secondaryKey;
    }

    final static LoginCredentials createLoginCredentials(boolean param0, String param1, byte param2, String param3, long param4) {
        RuntimeException var6 = null;
        TypeZeroEncodedNameCredentials stackIn_5_0 = null;
        PasswordLoginCredentials stackIn_7_0 = null;
        EncodedNameLoginCredentials stackIn_11_0 = null;
        RuntimeException stackIn_14_0 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        StringBuilder stackIn_17_1 = null;
        String stackIn_18_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param4 == 0L &&
            param3 != null) {
            stackIn_7_0 = new PasswordLoginCredentials(param3, param1);
            return (LoginCredentials) ((Object) stackIn_7_0);
          }
          if (param0) {
            stackIn_5_0 = new TypeZeroEncodedNameCredentials(param4, param1);
            return (LoginCredentials) ((Object) stackIn_5_0);
          }
          if (param2 <= 32) {
            DualLinkNode.drawCurrentChessScreen(true, -31, (byte) -69, false);
          }
          stackIn_11_0 = new EncodedNameLoginCredentials(param4, param1);
          return (LoginCredentials) ((Object) stackIn_11_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_14_0 = var6;
          stackIn_14_1 = new StringBuilder().append("l.N(").append(param0).append(',');
          if (param1 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          stackIn_17_1 = ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_18_2 = "null";
          } else {
            stackIn_18_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_14_0), ((StringBuilder) (Object) stackIn_17_1).append(stackIn_18_2).append(',').append(param4).append(')').toString());
        }
    }

    final void unlinkSecondary(int param0) {
        if (null == this.secondaryPrevious) {
          return;
        }
        this.secondaryPrevious.secondaryNext = this.secondaryNext;
        this.secondaryNext.secondaryPrevious = this.secondaryPrevious;
        this.secondaryPrevious = null;
        if (param0 == -1) {
          this.secondaryNext = null;
          return;
        }
    }

    final static void drawCurrentChessScreen(boolean param0, int param1, byte param2, boolean param3) {
        int var4;
        int var5;
        int stackIn_14_0 = 0;
        boolean stackIn_15_1 = false;
        int stackIn_22_0 = 0;
        int stackIn_26_0 = 0;
        boolean stackIn_27_1 = false;
        int stackIn_39_0 = 0;
        int stackIn_43_0 = 0;
        boolean stackIn_44_1 = false;
        int stackIn_58_0 = 0;
        int stackIn_62_0 = 0;
        boolean stackIn_63_1 = false;
        int stackIn_77_0 = 0;
        int stackIn_81_0 = 0;
        boolean stackIn_82_1 = false;
        int stackIn_95_0 = 0;
        int stackIn_99_0 = 0;
        boolean stackIn_100_1 = false;
        int stackIn_112_0 = 0;
        int stackIn_116_0 = 0;
        boolean stackIn_117_1 = false;
        var5 = Chess.field_G;
        if (param1 == -1) {
          ToggleCheckboxWidget.drawActiveChessMatch(0, param3);
        } else {
          if (param1 == -2) {
            SoftwareRasterizer.clearRaster();
          } else {
            if (!param0) {
              if (0 > param1) {
                if (param1 == 3) {
                  if (ArchiveSourceManager.field_i) {
                    stackIn_77_0 = (!SingleChildWidgetContainer.field_L) ? 0 : 1;
                  } else {
                    stackIn_77_0 = 0;
                  }
                  var4 = stackIn_77_0;
                  stackIn_81_0 = -7093;
                  stackIn_82_1 = (param3) && (ChessMatchStatsSubmission.shouldDrawClientFrame(true)) && (var4 == 0);
                  DebouncedFieldValidator.drawLobbyLayers(stackIn_81_0, stackIn_82_1);
                }
              } else {
                if (ClientContextException.field_e.length <= param1) {
                  if (param1 == 3) {
                    if (ArchiveSourceManager.field_i) {
                      stackIn_95_0 = (!SingleChildWidgetContainer.field_L) ? 0 : 1;
                    } else {
                      stackIn_95_0 = 0;
                    }
                    var4 = stackIn_95_0;
                    stackIn_99_0 = -7093;
                    stackIn_100_1 = (param3) && (ChessMatchStatsSubmission.shouldDrawClientFrame(true)) && (var4 == 0);
                    DebouncedFieldValidator.drawLobbyLayers(stackIn_99_0, stackIn_100_1);
                  }
                } else {
                  ClientContextException.field_e[param1].drawChessScreen((byte) 59);
                  if (param1 == 3) {
                    if (ArchiveSourceManager.field_i) {
                      stackIn_112_0 = (!SingleChildWidgetContainer.field_L) ? 0 : 1;
                    } else {
                      stackIn_112_0 = 0;
                    }
                    var4 = stackIn_112_0;
                    stackIn_116_0 = -7093;
                    stackIn_117_1 = (param3) && (ChessMatchStatsSubmission.shouldDrawClientFrame(true)) && (var4 == 0);
                    DebouncedFieldValidator.drawLobbyLayers(stackIn_116_0, stackIn_117_1);
                  }
                }
              }
            } else {
              ToggleCheckboxWidget.drawActiveChessMatch(0, false);
              SoftwareRasterizer.darkenRectangleHalf(0, 0, 640, 480);
              if (0 > param1) {
                if (param1 == 3) {
                  if (!ArchiveSourceManager.field_i) {
                    var4 = 0;
                    stackIn_14_0 = -7093;
                    stackIn_15_1 = (param3) && (ChessMatchStatsSubmission.shouldDrawClientFrame(true)) && (var4 == 0);
                    DebouncedFieldValidator.drawLobbyLayers(stackIn_14_0, stackIn_15_1);
                  } else {
                    stackIn_22_0 = (!SingleChildWidgetContainer.field_L) ? 0 : 1;
                    var4 = stackIn_22_0;
                    stackIn_26_0 = -7093;
                    stackIn_27_1 = (param3) && (ChessMatchStatsSubmission.shouldDrawClientFrame(true)) && (var4 == 0);
                    DebouncedFieldValidator.drawLobbyLayers(stackIn_26_0, stackIn_27_1);
                  }
                }
              } else {
                if (ClientContextException.field_e.length <= param1) {
                  if (param1 != 3) {
                    if (param2 == -86) {
                      return;
                    }
                    DualLinkNode.drawCurrentChessScreen(true, -111, (byte) 19, true);
                    return;
                  }
                  if (ArchiveSourceManager.field_i) {
                    stackIn_39_0 = (SingleChildWidgetContainer.field_L) ? 1 : 0;
                  } else {
                    stackIn_39_0 = 0;
                  }
                  var4 = stackIn_39_0;
                  stackIn_43_0 = -7093;
                  stackIn_44_1 = (param3) && (ChessMatchStatsSubmission.shouldDrawClientFrame(true)) && (var4 == 0);
                  DebouncedFieldValidator.drawLobbyLayers(stackIn_43_0, stackIn_44_1);
                  if (param2 != -86) {
                    DualLinkNode.drawCurrentChessScreen(true, -111, (byte) 19, true);
                  }
                  return;
                }
                ClientContextException.field_e[param1].drawChessScreen((byte) 59);
                if (param1 == 3) {
                  if (ArchiveSourceManager.field_i) {
                    stackIn_58_0 = (!SingleChildWidgetContainer.field_L) ? 0 : 1;
                  } else {
                    stackIn_58_0 = 0;
                  }
                  var4 = stackIn_58_0;
                  stackIn_62_0 = -7093;
                  stackIn_63_1 = (param3) && (ChessMatchStatsSubmission.shouldDrawClientFrame(true)) && (var4 == 0);
                  DebouncedFieldValidator.drawLobbyLayers(stackIn_62_0, stackIn_63_1);
                }
              }
            }
          }
        }
        if (param2 == -86) {
          return;
        }
        DualLinkNode.drawCurrentChessScreen(true, -111, (byte) 19, true);
    }

    final void setSecondaryKey(long param0, byte param1) {
        if (null != this.secondaryPrevious) {
          throw new RuntimeException();
        }
        this.secondaryKey = param0;
        if (param1 == 71) {
          return;
        }
        this.secondaryKey = -17L;
    }

    public static void clearDeclaredStaticReferences(byte param0) {
        field_n = null;
        field_j = null;
        if (param0 > -24) {
          DualLinkNode.clearDeclaredStaticReferences((byte) 50);
          field_k = null;
          return;
        }
        field_k = null;
    }

    final boolean isSecondaryLinked(int param0) {
        if (this.secondaryPrevious == null) {
          return false;
        }
        if (param0 != -4) {
          return false;
        }
        return true;
    }

    protected DualLinkNode() {
    }

    static {
        field_n = new int[8192];
        field_k = "White in check";
    }
}
