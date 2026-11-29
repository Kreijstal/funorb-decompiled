/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ClientLookupTables {
    static int[] field_e;
    static char[] field_h;
    static IndexedSprite[] field_f;
    static double[] field_b;
    static double[] field_a;
    static IndexedSprite[] field_g;
    static IndexedSprite field_d;
    static IndexedSprite[] field_c;

    public static void clearStaticReferences(boolean param0) {
        field_a = null;
        field_h = null;
        field_d = null;
        field_e = null;
        field_c = null;
        if (!param0) {
          field_g = null;
          field_b = null;
          field_f = null;
          return;
        }
        ClientLookupTables.clearStaticReferences(false);
        field_g = null;
        field_b = null;
        field_f = null;
    }

    final static byte encodeCp1252Character(byte param0, char param1) {
        int var2;
        int var3;
        int var2Lifetime1;
        int var2Lifetime2;
        int var2Lifetime3;
        int var2Lifetime4;
        var3 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        if (param0 > 123) {
          regionExit1: {
            if ((param1 <= 0 ||
              param1 >= 128) &&
              (160 > param1 ||
              param1 > 255)) {
              if (param1 == 8364) {
                var2 = -128;
              } else {
                if (8218 == param1) {
                  var2 = -126;
                } else {
                  if (402 == param1) {
                    var2 = -125;
                    return (byte) var2;
                  }
                  if (param1 == 8222) {
                    var2 = -124;
                  } else {
                    if (param1 == 8230) {
                      var2 = -123;
                    } else {
                      if (param1 == 8224) {
                        var2 = -122;
                      } else {
                        if (param1 == 8225) {
                          var2 = -121;
                        } else {
                          if (param1 == 710) {
                            var2 = -120;
                            return (byte) var2;
                          }
                          if (param1 == 8240) {
                            var2 = -119;
                            return (byte) var2;
                          }
                          if (param1 == 352) {
                            var2 = -118;
                            return (byte) var2;
                          }
                          if (param1 == 8249) {
                            var2 = -117;
                          } else {
                            if (param1 == 338) {
                              var2 = -116;
                              return (byte) var2;
                            }
                            if (param1 == 381) {
                              var2 = -114;
                              return (byte) var2;
                            }
                            if (param1 == 8216) {
                              var2 = -111;
                              return (byte) var2;
                            }
                            if (param1 == 8217) {
                              var2 = -110;
                            } else {
                              if (8220 == param1) {
                                var2 = -109;
                              } else {
                                if (param1 == 8221) {
                                  var2 = -108;
                                } else {
                                  if (8226 == param1) {
                                    var2 = -107;
                                  } else {
                                    if (8211 == param1) {
                                      var2 = -106;
                                    } else {
                                      if (param1 == 8212) {
                                        var2 = -105;
                                      } else {
                                        if (param1 == 732) {
                                          var2 = -104;
                                        } else {
                                          if (param1 == 8482) {
                                            var2 = -103;
                                          } else {
                                            if (353 == param1) {
                                              var2 = -102;
                                            } else {
                                              if (param1 == 8250) {
                                                var2 = -101;
                                              } else {
                                                if (339 == param1) {
                                                  var2 = -100;
                                                } else {
                                                  if (param1 == 382) {
                                                    var2 = -98;
                                                  } else {
                                                    if (param1 != 376) {
                                                      var2 = 63;
                                                    } else {
                                                      var2 = -97;
                                                    }
                                                  }
                                                }
                                              }
                                            }
                                          }
                                        }
                                      }
                                    }
                                  }
                                }
                              }
                            }
                          }
                        }
                      }
                    }
                  }
                }
              }
              break regionExit1;
            }
            var2 = (byte)param1;
          }
          return (byte) var2;
        }
        field_f = (IndexedSprite[]) null;
        if (param1 <= 0) {
          if (160 > param1) {
            if (param1 != 8364) {
              if (8218 != param1) {
                if (402 == param1) {
                  var2Lifetime1 = -125;
                } else {
                  if (param1 != 8222) {
                    if (param1 != 8230) {
                      if (param1 != 8224) {
                        if (param1 != 8225) {
                          if (param1 == 710) {
                            var2Lifetime1 = -120;
                          } else {
                            if (param1 == 8240) {
                              var2Lifetime1 = -119;
                            } else {
                              if (param1 == 352) {
                                var2Lifetime1 = -118;
                              } else {
                                if (param1 != 8249) {
                                  if (param1 == 338) {
                                    var2Lifetime1 = -116;
                                  } else {
                                    if (param1 == 381) {
                                      var2Lifetime1 = -114;
                                    } else {
                                      if (param1 == 8216) {
                                        var2Lifetime1 = -111;
                                      } else {
                                        if (param1 == 8217) {
                                          var2Lifetime1 = -110;
                                        } else {
                                          if (8220 != param1) {
                                            if (param1 != 8221) {
                                              if (8226 == param1) {
                                                var2Lifetime1 = -107;
                                              } else {
                                                if (8211 == param1) {
                                                  var2Lifetime1 = -106;
                                                } else {
                                                  if (param1 == 8212) {
                                                    var2Lifetime1 = -105;
                                                  } else {
                                                    if (param1 == 732) {
                                                      var2Lifetime1 = -104;
                                                    } else {
                                                      if (param1 == 8482) {
                                                        var2Lifetime1 = -103;
                                                      } else {
                                                        if (353 == param1) {
                                                          var2Lifetime1 = -102;
                                                        } else {
                                                          if (param1 == 8250) {
                                                            var2Lifetime1 = -101;
                                                          } else {
                                                            if (339 == param1) {
                                                              var2Lifetime1 = -100;
                                                            } else {
                                                              if (param1 == 382) {
                                                                var2Lifetime1 = -98;
                                                              } else {
                                                                var2Lifetime1 = (param1 != 376) ? 63 : -97;
                                                              }
                                                            }
                                                          }
                                                        }
                                                      }
                                                    }
                                                  }
                                                }
                                              }
                                            } else {
                                              var2Lifetime1 = -108;
                                            }
                                          } else {
                                            var2Lifetime1 = -109;
                                          }
                                        }
                                      }
                                    }
                                  }
                                } else {
                                  var2Lifetime1 = -117;
                                }
                              }
                            }
                          }
                        } else {
                          var2Lifetime1 = -121;
                        }
                      } else {
                        var2Lifetime1 = -122;
                      }
                    } else {
                      var2Lifetime1 = -123;
                    }
                  } else {
                    var2Lifetime1 = -124;
                  }
                }
              } else {
                var2Lifetime1 = -126;
              }
            } else {
              var2Lifetime1 = -128;
            }
          } else {
            if (param1 <= 255) {
              var2Lifetime1 = (byte)param1;
            } else {
              if (param1 != 8364) {
                if (8218 != param1) {
                  if (402 == param1) {
                    var2Lifetime1 = -125;
                  } else {
                    if (param1 != 8222) {
                      if (param1 != 8230) {
                        if (param1 != 8224) {
                          if (param1 != 8225) {
                            if (param1 == 710) {
                              var2Lifetime1 = -120;
                            } else {
                              if (param1 == 8240) {
                                var2Lifetime1 = -119;
                              } else {
                                if (param1 == 352) {
                                  var2Lifetime1 = -118;
                                } else {
                                  if (param1 != 8249) {
                                    if (param1 == 338) {
                                      var2Lifetime1 = -116;
                                    } else {
                                      if (param1 == 381) {
                                        var2Lifetime1 = -114;
                                      } else {
                                        if (param1 == 8216) {
                                          var2Lifetime1 = -111;
                                        } else {
                                          if (param1 == 8217) {
                                            var2Lifetime1 = -110;
                                          } else {
                                            if (8220 != param1) {
                                              if (param1 != 8221) {
                                                if (8226 == param1) {
                                                  var2Lifetime1 = -107;
                                                } else {
                                                  if (8211 == param1) {
                                                    var2Lifetime1 = -106;
                                                  } else {
                                                    if (param1 == 8212) {
                                                      var2Lifetime1 = -105;
                                                    } else {
                                                      if (param1 == 732) {
                                                        var2Lifetime1 = -104;
                                                      } else {
                                                        if (param1 == 8482) {
                                                          var2Lifetime1 = -103;
                                                        } else {
                                                          if (353 == param1) {
                                                            var2Lifetime1 = -102;
                                                          } else {
                                                            if (param1 == 8250) {
                                                              var2Lifetime1 = -101;
                                                            } else {
                                                              if (339 == param1) {
                                                                var2Lifetime1 = -100;
                                                              } else {
                                                                if (param1 == 382) {
                                                                  var2Lifetime1 = -98;
                                                                } else {
                                                                  var2Lifetime1 = (param1 != 376) ? 63 : -97;
                                                                }
                                                              }
                                                            }
                                                          }
                                                        }
                                                      }
                                                    }
                                                  }
                                                }
                                              } else {
                                                var2Lifetime1 = -108;
                                              }
                                            } else {
                                              var2Lifetime1 = -109;
                                            }
                                          }
                                        }
                                      }
                                    }
                                  } else {
                                    var2Lifetime1 = -117;
                                  }
                                }
                              }
                            }
                          } else {
                            var2Lifetime1 = -121;
                          }
                        } else {
                          var2Lifetime1 = -122;
                        }
                      } else {
                        var2Lifetime1 = -123;
                      }
                    } else {
                      var2Lifetime1 = -124;
                    }
                  }
                } else {
                  var2Lifetime1 = -126;
                }
              } else {
                var2Lifetime1 = -128;
              }
            }
          }
          return (byte) var2Lifetime1;
        }
        if (param1 < 128) {
          var2Lifetime2 = (byte)param1;
          return (byte) var2Lifetime2;
        }
        if (160 > param1) {
          if (param1 != 8364) {
            if (8218 != param1) {
              if (402 == param1) {
                var2Lifetime3 = -125;
              } else {
                if (param1 != 8222) {
                  if (param1 != 8230) {
                    if (param1 != 8224) {
                      if (param1 != 8225) {
                        if (param1 == 710) {
                          var2Lifetime3 = -120;
                        } else {
                          if (param1 == 8240) {
                            var2Lifetime3 = -119;
                          } else {
                            if (param1 == 352) {
                              var2Lifetime3 = -118;
                            } else {
                              if (param1 != 8249) {
                                if (param1 == 338) {
                                  var2Lifetime3 = -116;
                                } else {
                                  if (param1 == 381) {
                                    var2Lifetime3 = -114;
                                  } else {
                                    if (param1 == 8216) {
                                      var2Lifetime3 = -111;
                                    } else {
                                      if (param1 == 8217) {
                                        var2Lifetime3 = -110;
                                      } else {
                                        if (8220 != param1) {
                                          if (param1 != 8221) {
                                            if (8226 == param1) {
                                              var2Lifetime3 = -107;
                                            } else {
                                              if (8211 == param1) {
                                                var2Lifetime3 = -106;
                                              } else {
                                                if (param1 == 8212) {
                                                  var2Lifetime3 = -105;
                                                } else {
                                                  if (param1 == 732) {
                                                    var2Lifetime3 = -104;
                                                  } else {
                                                    if (param1 == 8482) {
                                                      var2Lifetime3 = -103;
                                                    } else {
                                                      if (353 == param1) {
                                                        var2Lifetime3 = -102;
                                                      } else {
                                                        if (param1 == 8250) {
                                                          var2Lifetime3 = -101;
                                                        } else {
                                                          if (339 == param1) {
                                                            var2Lifetime3 = -100;
                                                          } else {
                                                            if (param1 == 382) {
                                                              var2Lifetime3 = -98;
                                                            } else {
                                                              if (param1 != 376) {
                                                                var2Lifetime3 = 63;
                                                              } else {
                                                                var2Lifetime3 = -97;
                                                              }
                                                            }
                                                          }
                                                        }
                                                      }
                                                    }
                                                  }
                                                }
                                              }
                                            }
                                          } else {
                                            var2Lifetime3 = -108;
                                          }
                                        } else {
                                          var2Lifetime3 = -109;
                                        }
                                      }
                                    }
                                  }
                                }
                              } else {
                                var2Lifetime3 = -117;
                              }
                            }
                          }
                        }
                      } else {
                        var2Lifetime3 = -121;
                      }
                    } else {
                      var2Lifetime3 = -122;
                    }
                  } else {
                    var2Lifetime3 = -123;
                  }
                } else {
                  var2Lifetime3 = -124;
                }
              }
            } else {
              var2Lifetime3 = -126;
            }
          } else {
            var2Lifetime3 = -128;
          }
          return (byte) var2Lifetime3;
        }
        if (param1 > 255) {
          if (param1 != 8364) {
            if (8218 != param1) {
              if (402 == param1) {
                var2Lifetime4 = -125;
              } else {
                if (param1 != 8222) {
                  if (param1 != 8230) {
                    if (param1 != 8224) {
                      if (param1 != 8225) {
                        if (param1 == 710) {
                          var2Lifetime4 = -120;
                          return (byte) var2Lifetime4;
                        }
                        if (param1 == 8240) {
                          var2Lifetime4 = -119;
                          return (byte) var2Lifetime4;
                        }
                        if (param1 == 352) {
                          var2Lifetime4 = -118;
                          return (byte) var2Lifetime4;
                        }
                        if (param1 != 8249) {
                          if (param1 == 338) {
                            var2Lifetime4 = -116;
                            return (byte) var2Lifetime4;
                          }
                          if (param1 == 381) {
                            var2Lifetime4 = -114;
                            return (byte) var2Lifetime4;
                          }
                          if (param1 == 8216) {
                            var2Lifetime4 = -111;
                            return (byte) var2Lifetime4;
                          }
                          if (param1 == 8217) {
                            var2Lifetime4 = -110;
                            return (byte) var2Lifetime4;
                          }
                          if (8220 != param1) {
                            if (param1 != 8221) {
                              if (8226 == param1) {
                                var2Lifetime4 = -107;
                              } else {
                                if (8211 == param1) {
                                  var2Lifetime4 = -106;
                                } else {
                                  if (param1 == 8212) {
                                    var2Lifetime4 = -105;
                                  } else {
                                    if (param1 == 732) {
                                      var2Lifetime4 = -104;
                                    } else {
                                      if (param1 == 8482) {
                                        var2Lifetime4 = -103;
                                      } else {
                                        if (353 == param1) {
                                          var2Lifetime4 = -102;
                                        } else {
                                          if (param1 == 8250) {
                                            var2Lifetime4 = -101;
                                          } else {
                                            if (339 == param1) {
                                              var2Lifetime4 = -100;
                                            } else {
                                              if (param1 == 382) {
                                                var2Lifetime4 = -98;
                                              } else {
                                                if (param1 != 376) {
                                                  var2Lifetime4 = 63;
                                                } else {
                                                  var2Lifetime4 = -97;
                                                }
                                              }
                                            }
                                          }
                                        }
                                      }
                                    }
                                  }
                                }
                              }
                              return (byte) var2Lifetime4;
                            }
                            var2Lifetime4 = -108;
                          } else {
                            var2Lifetime4 = -109;
                          }
                        } else {
                          var2Lifetime4 = -117;
                        }
                      } else {
                        var2Lifetime4 = -121;
                      }
                    } else {
                      var2Lifetime4 = -122;
                    }
                  } else {
                    var2Lifetime4 = -123;
                  }
                } else {
                  var2Lifetime4 = -124;
                }
              }
            } else {
              var2Lifetime4 = -126;
            }
          } else {
            var2Lifetime4 = -128;
          }
        } else {
          var2Lifetime4 = (byte)param1;
        }
        return (byte) var2Lifetime4;
    }

    final static BinaryBitmapFont loadBinaryBitmapFontById(int param0, int param1, ResourceArchive param2, ResourceArchive param3, int param4) {
        RuntimeException var5 = null;
        BinaryBitmapFont stackIn_5_0 = null;
        BinaryBitmapFont stackIn_7_0 = null;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (!DisplayMode.decodeSpriteSheetFromArchive(param1, param2, param0, (byte) -98)) {
            return null;
          }
          if (param4 == 15619) {
            stackIn_7_0 = GameClientShell.createBinaryBitmapFontFromDecodedGlyphs((byte) -83, param3.getFile(param0, param1, (byte) 35));
            return stackIn_7_0;
          }
          stackIn_5_0 = (BinaryBitmapFont) null;
          return stackIn_5_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_10_0 = var5;
          stackIn_10_1 = new StringBuilder().append("oj.C(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          stackIn_13_1 = ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',');
          if (param3 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',').append(param4).append(')').toString());
        }
    }

    static {
        int var0 = 0;
        int var2 = 0;
        int var1 = 0;
        int var3 = 0;
        int var0Lifetime1;
        int var0Lifetime2;
        int var2Lifetime1;
        int var1Lifetime1;
        int var3Lifetime1;
        field_h = new char[]{(char)32, (char)160, (char)95, (char)45, (char)224, (char)225, (char)226, (char)228, (char)227, (char)192, (char)193, (char)194, (char)196, (char)195, (char)232, (char)233, (char)234, (char)235, (char)200, (char)201, (char)202, (char)203, (char)237, (char)238, (char)239, (char)205, (char)206, (char)207, (char)242, (char)243, (char)244, (char)246, (char)245, (char)210, (char)211, (char)212, (char)214, (char)213, (char)249, (char)250, (char)251, (char)252, (char)217, (char)218, (char)219, (char)220, (char)231, (char)199, (char)255, (char)376, (char)241, (char)209, (char)223};
        field_e = new int[256];
        for (var0 = 0; var0 < 128; var0++) {
          var2 = 0;
          var1 = 2 * (-var0 + 127);
          var3 = 2 * var0;
          field_e[var0] = 256 * var2 + 65536 * var1 + 1 * var3;
        }
        for (var0Lifetime1 = 128; var0Lifetime1 < 256; var0Lifetime1++) {
          var1Lifetime1 = 0;
          var2Lifetime1 = (-127 + var0Lifetime1) * 2;
          var3Lifetime1 = 255;
          field_e[var0Lifetime1] = 65536 * var1Lifetime1 - (-(var2Lifetime1 * 256) - 1 * var3Lifetime1);
        }
        field_b = new double[65536];
        field_a = new double[65536];
        for (var0Lifetime2 = 0; 65536 > var0Lifetime2; var0Lifetime2++) {
          field_a[var0Lifetime2] = Math.sin((double)var0Lifetime2 * 3.141592653589793 / 32768.0);
          field_b[var0Lifetime2] = Math.cos(3.141592653589793 * (double)var0Lifetime2 / 32768.0);
        }
    }
}
