/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class dea extends lw {
    static String field_l;
    static java.awt.Color field_o;
    static UiComponent field_m;
    static int field_n;

    dea() {
        super(true, new String[]{StampedeSpecial.field_p, FlySpecial.field_t}, via.field_c);
        this.field_c = new int[][]{new int[]{150, 190}, new int[]{160, 390}};
    }

    final static void a(String param0, float param1, int param2) {
        try {
          qd.field_q = param1;
          MassPoisonSpecial.field_p = param0;
          if (param2 < 114) {
            dea.releaseStatics(124);
          }
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "dea.A(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ')');
        }
    }

    public static void releaseStatics(int param0) {
        field_m = null;
        field_l = null;
        if (param0 != -35) {
          return;
        }
        field_o = null;
    }

    final void a(int param0, byte param1) {
        int var4;
        var4 = BachelorFridge.field_y;
        if (param0 == 18) {
          this.c(111);
        } else {
          if (param0 != 20) {
            if (param0 != 40) {
              if (param0 == 34) {
                if (this.field_e >= 1) {
                  return;
                }
                this.b((byte) 112);
                if (this.field_e == 0) {
                  this.b(param1 ^ 72);
                  this.c(127);
                }
                if (this.field_e == 1) {
                  MartyrAnimation.field_x = true;
                }
                if (um.a(true) &&
                  this.c((byte) 95)) {
                  ShieldSpecial.b(23621);
                }
              }
            } else {
              if (0 == this.field_e) {
                this.b(1);
                this.c(109);
              } else {
                if (param0 != 34) {
                  if (param1 != 73) {
                    field_o = (java.awt.Color) null;
                  }
                  return;
                }
                if (this.field_e >= 1) {
                  return;
                }
                this.b((byte) 112);
                if (this.field_e == 0) {
                  this.b(param1 ^ 72);
                  this.c(127);
                }
                if (this.field_e == 1) {
                  MartyrAnimation.field_x = true;
                }
                if (um.a(true) &&
                  this.c((byte) 95)) {
                  ShieldSpecial.b(23621);
                  if (param1 != 73) {
                    field_o = (java.awt.Color) null;
                  }
                  return;
                }
              }
            }
          } else {
            if (this.field_e == 1) {
              ShieldSpecial.b(param1 ^ 23564);
            } else {
              if (param0 != 40) {
                if (param0 == 34) {
                  if (this.field_e >= 1) {
                    return;
                  }
                  this.b((byte) 112);
                  if (this.field_e == 0) {
                    this.b(param1 ^ 72);
                    this.c(127);
                  }
                  if (this.field_e == 1) {
                    MartyrAnimation.field_x = true;
                  }
                  if (um.a(true) &&
                    this.c((byte) 95)) {
                    ShieldSpecial.b(23621);
                  }
                }
              } else {
                if (0 == this.field_e) {
                  this.b(1);
                  this.c(109);
                } else {
                  if (param0 == 34) {
                    if (this.field_e >= 1) {
                      return;
                    }
                    this.b((byte) 112);
                    if (this.field_e == 0) {
                      this.b(param1 ^ 72);
                      this.c(127);
                    }
                    if (this.field_e == 1) {
                      MartyrAnimation.field_x = true;
                    }
                    if (um.a(true) &&
                      this.c((byte) 95)) {
                      ShieldSpecial.b(23621);
                    }
                  }
                }
              }
            }
          }
        }
        if (param1 == 73) {
          return;
        }
        field_o = (java.awt.Color) null;
    }

    final void a(byte param0) {
        if (param0 <= 103) {
          dea.releaseStatics(-51);
        }
    }

    static {
        field_l = "Tips";
        field_o = new java.awt.Color(10040319);
    }
}
