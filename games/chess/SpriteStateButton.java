/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class SpriteStateButton extends MatchPointerControl {
    private int field_r;
    private boolean field_s;
    private boolean field_n;
    private RgbSprite field_o;
    static long field_t;
    private RgbSprite field_v;
    private BitmapFont field_x;
    private int field_q;
    private boolean field_p;
    RgbSprite field_m;
    private int field_u;
    private String field_w;
    static int field_y;

    private final boolean isSpriteButtonPressActive(byte param0) {
        int var2 = 69 / ((-53 - param0) / 44);
        if (!this.containsPointer((byte) -9)) {
          return false;
        }
        if (ChatColorAndFrameSupport.field_f != 1) {
          return false;
        }
        if (this.field_p) {
          return true;
        }
        if (this.field_n) {
          return false;
        }
        return true;
    }

    final void drawSpriteButton(boolean param0) {
        int var3;
        var3 = Chess.field_G;
        if (this.field_q == NamedSpriteAndAccountUiSupport.field_b) {
          this.field_o.draw(this.field_i, this.field_k);
        } else {
          if (AccountResultAndMouseInputState.field_a != this.field_q) {
            this.field_m.draw(this.field_i, this.field_k);
          } else {
            if (this.field_v == null) {
              this.field_m.draw(this.field_i, this.field_k);
            } else {
              this.field_v.draw(this.field_i, this.field_k);
            }
          }
        }
        if (this.field_x != null) {
          this.field_x.drawCentred(this.field_w, this.field_i + this.field_m.field_v / 2, this.field_m.field_u / 2 + (this.field_k + this.field_x.field_C / 2), this.field_r, this.field_u);
        }
        if (param0) {
          return;
        }
        SpriteStateButton.resetArchiveConnectionFailureCounters(85);
    }

    final void updateSpriteButtonInput(int param0) {
        int var2 = 80 / ((param0 - 24) / 51);
        this.updateSpriteButtonState((byte) 19);
        this.field_n = ChatColorAndFrameSupport.field_f == 1 ? true : false;
    }

    private final void updateSpriteButtonState(byte param0) {
        boolean stackIn_8_1 = false;
        boolean stackIn_36_1 = false;
        boolean stackIn_55_1 = false;
        boolean stackIn_72_1 = false;
        int var3;
        var3 = Chess.field_G;
        if (this.field_d) {
          this.field_q = NamedSpriteAndAccountUiSupport.field_b;
          if (!this.field_s) {
            if (!this.isSpriteButtonPressActive((byte) -126)) {
              this.field_d = false;
            } else {
              this.field_d = true;
            }
          } else {
            if (this.isSpriteButtonPressActive((byte) 121)) {
              stackIn_55_1 = !(this.field_d);
              this.field_d = stackIn_55_1;
            }
          }
        } else {
          boolean decompiledFrameRemainder0 = true;
          if (!this.containsPointer((byte) -9)) {
            this.field_q = TextLineMetrics.field_c;
            if (!this.field_s) {
              if (!this.isSpriteButtonPressActive((byte) -126)) {
                this.field_d = false;
              } else {
                this.field_d = true;
              }
            } else {
              if (this.isSpriteButtonPressActive((byte) 121)) {
                stackIn_36_1 = !(this.field_d);
                this.field_d = stackIn_36_1;
              }
            }
          } else {
            if (ChatColorAndFrameSupport.field_f == 1) {
              this.field_q = NamedSpriteAndAccountUiSupport.field_b;
              if (!this.field_s) {
                if (!this.isSpriteButtonPressActive((byte) -126)) {
                  this.field_d = false;
                } else {
                  this.field_d = true;
                }
                decompiledFrameRemainder0 = false;
              }
              else {
                if (this.isSpriteButtonPressActive((byte) 121)) {
                  stackIn_8_1 = !(this.field_d);
                  this.field_d = stackIn_8_1;
                }
                if (param0 <= 11) {
                  this.drawSpriteButton(false);
                }
                return;
              }
            }
            if (decompiledFrameRemainder0) {
              this.field_q = AccountResultAndMouseInputState.field_a;
              if (!this.field_s) {
                if (!this.isSpriteButtonPressActive((byte) -126)) {
                  this.field_d = false;
                } else {
                  this.field_d = true;
                }
              } else {
                if (this.isSpriteButtonPressActive((byte) 121)) {
                  stackIn_72_1 = !(this.field_d);
                  this.field_d = stackIn_72_1;
                }
              }
            }
          }
        }
        if (param0 > 11) {
          return;
        }
        this.drawSpriteButton(false);
    }

    final boolean containsPointer(byte param0) {
        if (param0 == -9) {
          return this.field_m.isOpaqueAtScreenPosition(this.field_i, this.field_k, BufferedSocket.field_k, ClientAudioAndRenderSupport.field_b);
        }
        this.field_v = (RgbSprite) null;
        return this.field_m.isOpaqueAtScreenPosition(this.field_i, this.field_k, BufferedSocket.field_k, ClientAudioAndRenderSupport.field_b);
    }

    final static void insertLobbyPlayerInOrder(LobbyPlayerRow param0, int param1) {
        LobbyPlayerRow var2 = null;
        RuntimeException var2_ref = null;
        int var3 = 0;
        RuntimeException stackIn_13_0 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        var3 = Chess.field_G;
        try {
          param0.unlink(-2193);
          if (param1 >= -73) {
            SpriteStateButton.resetArchiveConnectionFailureCounters(29);
          }
          var2 = (LobbyPlayerRow) (LobbyInterfaceSupport.field_d.beginBackward(-18110));
          while (var2 != null) {
            if (var2.comesBeforeLobbyPlayer(param0, -343)) {
              var2 = (LobbyPlayerRow) (LobbyInterfaceSupport.field_d.nextBackward((byte) -121));
              continue;
            }
            break;
          }
          if (var2 == null) {
            LobbyInterfaceSupport.field_d.addFirst((IntrusiveNode) (param0), (byte) -43);
            return;
          }
          LobbyCheckbox.insertNodeBefore(param0, var2, true);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          stackIn_13_0 = var2_ref;
          stackIn_13_1 = new StringBuilder().append("ta.J(");
          if (param0 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',').append(param1).append(')').toString());
        }
    }

    SpriteStateButton(int param0, int param1, RgbSprite param2, RgbSprite param3, RgbSprite param4, boolean param5, boolean param6) {
        this.field_n = false;
        this.field_r = 1;
        this.field_s = false;
        this.field_p = false;
        this.field_u = -1;
        try {
          this.field_p = param6 ? true : false;
          this.field_m = param2;
          this.field_i = param0;
          this.field_s = param5 ? true : false;
          this.field_v = param4;
          this.field_k = param1;
          this.field_o = param3;
        } catch (RuntimeException runtimeException) {
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) runtimeException), "ta.<init>(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ',' + (param3 != null ? "{...}" : "null") + ',' + (param4 != null ? "{...}" : "null") + ',' + param5 + ',' + param6 + ')');
        }
    }

    final static void resetArchiveConnectionFailureCounters(int param0) {
        IntHashTable.field_c.field_g = param0;
        IntHashTable.field_c.field_c = 0;
    }

    static {
        field_y = 0;
    }
}
