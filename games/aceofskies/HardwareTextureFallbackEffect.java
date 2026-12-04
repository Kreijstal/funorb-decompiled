/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class HardwareTextureFallbackEffect extends RenderEffect {
    static boolean field_f;
    static String field_g;
    static String[] upgradeLabels;

    final void disableEffect(boolean param0) {
        if (!param0) {
          HardwareTextureFallbackEffect.clearStaticReferences((byte) -120);
        }
    }

    final static void writeIndexedQueryRequest(QueuedIndexedRequest param0, int param1, byte param2) {
        CipherPacketBuffer var3 = LegacyOpenGlCubeTexture.outgoingPacket;
        var3.writeCipheredOpcode(84, param1);
        var3.writeByte(param2 - 1336879945, 2);
        var3.writeByte(-1336879960, 0);
        if (param2 != -15) {
          return;
        }
        try {
          var3.writeByte(-1336879960, param0.field_e);
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "ae.B(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ')');
        }
    }

    final void updateEffectParameters(int param0, int param1, int param2) {
        if (param0 != 1786747298) {
          HardwareTexture var5 = (HardwareTexture) null;
          this.bindEffectTexture(-40, -118, (HardwareTexture) null);
        }
    }

    final void refreshEffectState(boolean param0, boolean param1) {
        if (param0) {
          field_g = (String) null;
        }
    }

    public static void clearStaticReferences(byte param0) {
        upgradeLabels = null;
        if (param0 != 15) {
          field_g = (String) null;
          field_g = null;
          return;
        }
        field_g = null;
    }

    final boolean isEffectSupported(int param0) {
        if (param0 != 3) {
          return true;
        }
        return false;
    }

    HardwareTextureFallbackEffect(HardwareRenderer param0) {
        super(param0);
    }

    final void bindEffectTexture(int param0, int param1, HardwareTexture param2) {
        try {
          this.field_b.setActiveTextureBinding(param2, -9135);
          if (param1 < 66) {
            HardwareTexture var5 = (HardwareTexture) null;
            this.bindEffectTexture(-11, 5, (HardwareTexture) null);
          }
          this.field_b.setTextureCombineMode(param0, false);
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "ae.I(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    final void enableEffect(boolean param0, byte param1) {
        if (param1 <= 2) {
          upgradeLabels = (String[]) null;
        }
    }

    final static byte encodeCp1252Character(char param0, int param1) {
        int var2;
        int var3;
        if (param0 <= 0) {
          if (param0 >= 160 &&
            255 >= param0) {
            var2 = (byte)param0;
          } else if (param0 == 8364) {
            var2 = -128;
          } else if (param0 != 8218) {
            if (param0 == 402) {
              var2 = -125;
              var3 = -105 % ((-44 - param1) / 59);
              return (byte) var2;
            }
            if (8222 != param0) {
              if (param0 == 8230) {
                var2 = -123;
                var3 = -105 % ((-44 - param1) / 59);
                return (byte) var2;
              }
              if (param0 == 8224) {
                var2 = -122;
                var3 = -105 % ((-44 - param1) / 59);
                return (byte) var2;
              }
              if (param0 == 8225) {
                var2 = -121;
              } else if (param0 == 710) {
                var2 = -120;
              } else if (8240 == param0) {
                var2 = -119;
              } else if (param0 != 352) {
                if (param0 == 8249) {
                  var2 = -117;
                  var3 = -105 % ((-44 - param1) / 59);
                  return (byte) var2;
                }
                if (param0 == 338) {
                  var2 = -116;
                  var3 = -105 % ((-44 - param1) / 59);
                  return (byte) var2;
                }
                if (param0 == 381) {
                  var2 = -114;
                  var3 = -105 % ((-44 - param1) / 59);
                  return (byte) var2;
                }
                if (param0 == 8216) {
                  var2 = -111;
                } else if (param0 == 8217) {
                  var2 = -110;
                } else if (param0 != 8220) {
                  if (8221 == param0) {
                    var2 = -108;
                    var3 = -105 % ((-44 - param1) / 59);
                    return (byte) var2;
                  }
                  if (param0 == 8226) {
                    var2 = -107;
                  } else if (8211 == param0) {
                    var2 = -106;
                  } else if (param0 == 8212) {
                    var2 = -105;
                  } else if (param0 == 732) {
                    var2 = -104;
                  } else if (param0 == 8482) {
                    var2 = -103;
                  } else if (param0 == 353) {
                    var2 = -102;
                  } else if (8250 == param0) {
                    var2 = -101;
                  } else if (param0 == 339) {
                    var2 = -100;
                  } else if (param0 == 382) {
                    var2 = -98;
                  } else {
                    var2 = (376 != param0) ? 63 : -97;
                  }
                } else {
                  var2 = -109;
                }
              } else {
                var2 = -118;
              }
            } else {
              var2 = -124;
            }
          } else {
            var2 = -126;
          }
        } else if (param0 < 128) {
          var2 = (byte)param0;
        } else if (!(param0 < 160)) {
          if (255 >= param0) {
            var2 = (byte)param0;
            var3 = -105 % ((-44 - param1) / 59);
            return (byte) var2;
          }
          if (param0 == 8364) {
            var2 = -128;
          } else if (param0 != 8218) {
            if (param0 == 402) {
              var2 = -125;
              var3 = -105 % ((-44 - param1) / 59);
              return (byte) var2;
            }
            if (8222 != param0) {
              if (param0 == 8230) {
                var2 = -123;
                var3 = -105 % ((-44 - param1) / 59);
                return (byte) var2;
              }
              if (param0 == 8224) {
                var2 = -122;
                var3 = -105 % ((-44 - param1) / 59);
                return (byte) var2;
              }
              if (param0 == 8225) {
                var2 = -121;
              } else if (param0 == 710) {
                var2 = -120;
              } else if (8240 == param0) {
                var2 = -119;
              } else if (param0 != 352) {
                if (param0 == 8249) {
                  var2 = -117;
                  var3 = -105 % ((-44 - param1) / 59);
                  return (byte) var2;
                }
                if (param0 == 338) {
                  var2 = -116;
                  var3 = -105 % ((-44 - param1) / 59);
                  return (byte) var2;
                }
                if (param0 == 381) {
                  var2 = -114;
                  var3 = -105 % ((-44 - param1) / 59);
                  return (byte) var2;
                }
                if (param0 == 8216) {
                  var2 = -111;
                } else if (param0 == 8217) {
                  var2 = -110;
                } else if (param0 != 8220) {
                  if (8221 == param0) {
                    var2 = -108;
                    var3 = -105 % ((-44 - param1) / 59);
                    return (byte) var2;
                  }
                  if (param0 == 8226) {
                    var2 = -107;
                    var3 = -105 % ((-44 - param1) / 59);
                    return (byte) var2;
                  }
                  if (8211 != param0) {
                    if (param0 == 8212) {
                      var2 = -105;
                      var3 = -105 % ((-44 - param1) / 59);
                      return (byte) var2;
                    }
                    if (param0 == 732) {
                      var2 = -104;
                      var3 = -105 % ((-44 - param1) / 59);
                      return (byte) var2;
                    }
                    if (param0 == 8482) {
                      var2 = -103;
                      var3 = -105 % ((-44 - param1) / 59);
                      return (byte) var2;
                    }
                    if (param0 == 353) {
                      var2 = -102;
                      var3 = -105 % ((-44 - param1) / 59);
                      return (byte) var2;
                    }
                    if (8250 == param0) {
                      var2 = -101;
                    } else if (param0 != 339) {
                      if (param0 == 382) {
                        var2 = -98;
                        var3 = -105 % ((-44 - param1) / 59);
                        return (byte) var2;
                      }
                      var2 = (376 != param0) ? 63 : -97;
                    } else {
                      var2 = -100;
                    }
                  } else {
                    var2 = -106;
                  }
                } else {
                  var2 = -109;
                }
              } else {
                var2 = -118;
              }
            } else {
              var2 = -124;
            }
          } else {
            var2 = -126;
          }
        } else if (param0 == 8364) {
          var2 = -128;
        } else if (param0 == 8218) {
          var2 = -126;
        } else if (param0 == 402) {
          var2 = -125;
        } else if (8222 == param0) {
          var2 = -124;
        } else if (param0 == 8230) {
          var2 = -123;
        } else if (param0 == 8224) {
          var2 = -122;
        } else if (param0 == 8225) {
          var2 = -121;
        } else if (param0 == 710) {
          var2 = -120;
        } else if (8240 == param0) {
          var2 = -119;
        } else if (param0 == 352) {
          var2 = -118;
        } else if (param0 == 8249) {
          var2 = -117;
        } else if (param0 == 338) {
          var2 = -116;
        } else if (param0 == 381) {
          var2 = -114;
        } else if (param0 == 8216) {
          var2 = -111;
        } else if (param0 == 8217) {
          var2 = -110;
        } else if (param0 == 8220) {
          var2 = -109;
        } else if (8221 == param0) {
          var2 = -108;
        } else if (param0 == 8226) {
          var2 = -107;
        } else if (8211 == param0) {
          var2 = -106;
        } else if (param0 == 8212) {
          var2 = -105;
        } else if (param0 == 732) {
          var2 = -104;
        } else if (param0 == 8482) {
          var2 = -103;
        } else if (param0 == 353) {
          var2 = -102;
        } else if (8250 == param0) {
          var2 = -101;
        } else if (param0 == 339) {
          var2 = -100;
        } else if (param0 == 382) {
          var2 = -98;
        } else {
          var2 = (376 != param0) ? 63 : -97;
        }
        int var3Lifetime1 = -105 % ((-44 - param1) / 59);
        return (byte) var2;
    }

    final static void decodeAndQueueReflectionCheck(int param0, PacketBuffer param1, boolean param2, SystemTaskService param3) {
        try {
          String stackIn_40_2 = null;
          String stackIn_43_2 = null;
          Throwable decompiledCaughtException = null;
          int var9 = 0;
          int var14 = AceOfSkies.obfuscationControl ? 1 : 0;
          try {
            if (param2) {
              HardwareTextureFallbackEffect.encodeCp1252Character('￫', 105);
            }
            ReflectionCheckRequest var18 = new ReflectionCheckRequest();
            var18.field_g = param1.readUnsignedByte(99);
            var18.field_j = param1.readInt((byte) 127);
            var18.field_k = new byte[var18.field_g][][];
            var18.field_l = new int[var18.field_g];
            var18.field_e = new int[var18.field_g];
            var18.field_h = new SystemTask[var18.field_g];
            var18.field_i = new int[var18.field_g];
            var18.field_f = new SystemTask[var18.field_g];
            for (int var5 = 0; var18.field_g > var5; var5++) {
              try {
                int var6_int = param1.readUnsignedByte(-74);
                if (var6_int == 0 ||
                  var6_int == 1 ||
                  var6_int == 2) {
                  String var16 = param1.readNullTerminatedText(-17883);
                  String var7 = var16;
                  String var15 = param1.readNullTerminatedText(-17883);
                  String var8 = var15;
                  var9 = 0;
                  if (var6_int == 1) {
                    var9 = param1.readInt((byte) 117);
                  }
                  var18.field_l[var5] = var6_int;
                  var18.field_i[var5] = var9;
                  var18.field_f[var5] = param3.requestDeclaredField(var15, NodeHashTableIterator.resolveTypeDescriptor(var16, 1), 9);
                } else if (var6_int == 3 ||
                  var6_int == 4) {
                  String var20 = param1.readNullTerminatedText(-17883);
                  String var21 = param1.readNullTerminatedText(-17883);
                  var9 = param1.readUnsignedByte(-60);
                  String[] var10 = new String[var9];
                  for (int var11_int = 0; var9 > var11_int; var11_int++) {
                    var10[var11_int] = param1.readNullTerminatedText(-17883);
                  }
                  byte[][] var22 = new byte[var9][];
                  byte[][] var19 = var22;
                  byte[][] var11 = var19;
                  if (var6_int == 3) {
                    for (int var12_int = 0; var9 > var12_int; var12_int++) {
                      int var13 = param1.readInt((byte) 117);
                      byte[] array$0 = new byte[var13];
                      var11[var12_int] = array$0;
                      param1.readBytes(0, 7186, var13, var22[var12_int]);
                    }
                  }
                  var18.field_l[var5] = var6_int;
                  Class[] var12 = new Class[var9];
                  int var17 = 0;
                  int var13Lifetime1 = var17;
                  while (var9 > var17) {
                    var12[var17] = NodeHashTableIterator.resolveTypeDescriptor(var10[var17], 1);
                    var17++;
                  }
                  var18.field_h[var5] = param3.requestDeclaredMethod(NodeHashTableIterator.resolveTypeDescriptor(var20, 1), var12, var21, true);
                  var18.field_k[var5] = var22;
                }
              } catch (java.lang.ClassNotFoundException decompiledCaughtParameter0) {
                decompiledCaughtException = decompiledCaughtParameter0;
                ClassNotFoundException var6 = (ClassNotFoundException) (Object) decompiledCaughtException;
                var18.field_e[var5] = -1;
              } catch (java.lang.SecurityException decompiledCaughtParameter1) {
                decompiledCaughtException = decompiledCaughtParameter1;
                SecurityException var6_ref = (SecurityException) (Object) decompiledCaughtException;
                var18.field_e[var5] = -2;
              } catch (java.lang.NullPointerException decompiledCaughtParameter2) {
                decompiledCaughtException = decompiledCaughtParameter2;
                NullPointerException var6_ref2 = (NullPointerException) (Object) decompiledCaughtException;
                var18.field_e[var5] = -3;
              } catch (java.lang.Exception decompiledCaughtParameter3) {
                decompiledCaughtException = decompiledCaughtParameter3;
                Exception var6_ref3 = (Exception) (Object) decompiledCaughtException;
                var18.field_e[var5] = -4;
              } catch (java.lang.Throwable decompiledCaughtParameter4) {
                decompiledCaughtException = decompiledCaughtParameter4;
                Throwable var6_ref4 = decompiledCaughtException;
                var18.field_e[var5] = -5;
              }
            }
            ReflectionCheckQueueAndPalette.field_c.addLast(66, var18);
            return;
          } catch (java.lang.RuntimeException decompiledCaughtParameter5) {
            decompiledCaughtException = decompiledCaughtParameter5;
            RuntimeException var4 = (RuntimeException) (Object) decompiledCaughtException;
            RuntimeException stackIn_39_0 = var4;
            StringBuilder stackIn_39_1 = new StringBuilder().append("ae.C(").append(param0).append(',');
            if (param1 == null) {
              stackIn_40_2 = "null";
            } else {
              stackIn_40_2 = "{...}";
            }
            StringBuilder stackIn_42_1 = ((StringBuilder) (Object) stackIn_39_1).append(stackIn_40_2).append(',').append(param2).append(',');
            if (param3 == null) {
              stackIn_43_2 = "null";
            } else {
              stackIn_43_2 = "{...}";
            }
            throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_39_0), ((StringBuilder) (Object) stackIn_42_1).append(stackIn_43_2).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    static {
        field_f = false;
        field_g = "The account name you use to access RuneScape and other Jagex.com games";
        upgradeLabels = new String[]{"***Speed Upgraded!***", "***Rate of Fire Upgraded!***", "***Manoeuvrability Upgraded!***", "***Armour Upgraded!***", "***Extra Life!***", "***Backup has arrived!***", "***Score Multiplier!***"};
    }
}
