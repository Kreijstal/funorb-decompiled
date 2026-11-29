/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class MenuRowController {
    static String field_d;
    int field_a;
    int field_j;
    static DiskCacheWorker field_k;
    private boolean field_n;
    int field_e;
    int field_l;
    int field_b;
    private boolean field_f;
    static IntrusiveDeque field_c;
    int field_i;
    static String[] field_h;
    static String field_m;
    static volatile int field_g;

    void handleMenuPointerAction(int param0, int param1, byte param2, int param3, int param4, boolean param5) {
        int var8;
        var8 = stellarshard.field_B;
        if (param2 != 8) {
          return;
        }
        if (!param5) {
          if (param0 == 1) {
            this.activateMenuRow(424, param3);
          } else {
            this.handleSecondaryMenuAction(param3, -1);
          }
          ClientProtocolSupport.field_b = IntrusiveDeque.field_b;
          return;
        }
        ClientProtocolSupport.field_b = ClientProtocolSupport.field_b - 1;
        if (0 < ClientProtocolSupport.field_b) {
          return;
        }
        if (param0 != 1) {
          this.handleSecondaryMenuAction(param3, -1);
        } else {
          this.activateMenuRow(424, param3);
        }
        ClientProtocolSupport.field_b = LoginCredentialsFactory.field_b;
    }

    void drawMenu(byte param0) {
        int var4 = stellarshard.field_B;
        int var2 = 0;
        int var3 = this.field_b;
        while (this.field_j > var2) {
          this.drawMenuRow(this.field_l == var2 ? true : false, -9, var2, var3);
          var3 = var3 + this.field_a;
          var2++;
        }
        if (param0 != 85) {
          this.field_b = 82;
        }
    }

    int findMenuRowAt(byte param0, int param1, int param2) {
        int var4 = 0;
        int var4Lifetime1;
        if (param2 < this.field_e) {
          return -1;
        }
        if (param2 >= this.field_i) {
          return -1;
        }
        if (param1 < this.field_b) {
          return -1;
        }
        if (param0 != 59) {
          field_m = (String) null;
          var4 = (-this.field_b + param1) / this.field_a;
          if (var4 < this.field_j) {
            return var4;
          }
          return -1;
        }
        var4Lifetime1 = (-this.field_b + param1) / this.field_a;
        if (var4Lifetime1 < this.field_j) {
          return var4Lifetime1;
        }
        return -1;
    }

    abstract void activateMenuRow(int param0, int param1);

    abstract void handleSecondaryMenuAction(int param0, int param1);

    abstract void drawMenuRow(boolean param0, int param1, int param2, int param3);

    public static void clearStaticReferences(int param0) {
        field_c = null;
        if (param0 != 0) {
          return;
        }
        field_k = null;
        field_h = null;
        field_m = null;
        field_d = null;
    }

    final void updateMenuPointerSelection(boolean param0) {
        int var2;
        int var3;
        var3 = stellarshard.field_B;
        if (ClientInputTiming.field_c != 0) {
          var2 = this.findMenuRowAt((byte) 59, ReflectionCheckQueue.field_e, FullscreenNoticeType.field_b);
          this.field_l = var2;
          if (var2 == -1) {
            this.field_f = false;
          } else {
            this.field_f = true;
            this.handleMenuPointerAction(ClientInputTiming.field_c, FullscreenNoticeType.field_b, (byte) 8, var2, ReflectionCheckQueue.field_e - this.field_b - var2 * this.field_a, false);
          }
        } else {
          if (0 == ArchiveNetworkClient.field_n) {
            this.field_f = false;
            if (NineSliceFrame.field_a) {
              var2 = this.findMenuRowAt((byte) 59, KeyHandler.field_a, StartupUiState.field_e);
              if (var2 != -1) {
                this.field_l = var2;
                this.field_n = false;
                if (param0) {
                  return;
                }
                this.updateMenuPointerSelection(false);
                return;
              }
              if (!this.field_n) {
                this.field_l = var2;
                this.field_n = false;
                if (param0) {
                  return;
                }
                this.updateMenuPointerSelection(false);
                return;
              }
            }
          } else {
            if (!this.field_f) {
              this.field_f = false;
              if (NineSliceFrame.field_a) {
                var2 = this.findMenuRowAt((byte) 59, KeyHandler.field_a, StartupUiState.field_e);
                if (var2 != -1) {
                  this.field_l = var2;
                  this.field_n = false;
                } else {
                  if (!this.field_n) {
                    this.field_l = var2;
                    this.field_n = false;
                  }
                }
              }
            } else {
              var2 = this.field_l;
              if (var2 != -1) {
                this.handleMenuPointerAction(ArchiveNetworkClient.field_n, StartupUiState.field_e, (byte) 8, var2, -(var2 * this.field_a) + (KeyHandler.field_a - this.field_b), true);
              }
            }
          }
        }
        if (param0) {
          return;
        }
        this.updateMenuPointerSelection(false);
    }

    static long bitwiseOr(long param0, long param1) {
        return param0 | param1;
    }

    MenuRowController(int param0, int param1, int param2, int param3, int param4) {
        this.field_n = true;
        this.field_l = 0;
        this.field_a = param4;
        this.field_j = param0;
        this.field_i = param2;
        this.field_e = param1;
        this.field_b = param3;
    }

    static {
        field_d = "Service unavailable";
        field_c = new IntrusiveDeque();
        field_g = 0;
        field_m = "Type your email address again to make sure it's correct";
        field_h = new String[]{"Connecting to update server", "Verbinde mit Aktualisierungsserver", "Connexion au serveur de mise à jour", "Conectando ao servidor de atualização", "Met updateserver verbinden", "Connecting to update server (untranslated)"};
    }
}
