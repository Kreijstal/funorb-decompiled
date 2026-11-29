/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class Cp1252Encoder {
    static int field_a;

    final static byte encodeCp1252Character(boolean param0, char param1) {
        int var2;
        int var3;
        var3 = Lexicominos.field_L ? 1 : 0;
        if (0 >= param1) {
          if (param1 >= 160 &&
            param1 <= 255) {
            var2 = (byte)param1;
          } else {
            if (param1 == 8364) {
              var2 = -128;
              if (!param0) {
                Cp1252Encoder.encodeCp1252Character(true, 'ﾇ');
              }
              return (byte) var2;
            }
            if (8218 != param1) {
              if (param1 != 402) {
                if (param1 == 8222) {
                  var2 = -124;
                  if (param0) {
                    return (byte) var2;
                  }
                  Cp1252Encoder.encodeCp1252Character(true, 'ﾇ');
                  return (byte) var2;
                }
                if (param1 == 8230) {
                  var2 = -123;
                  if (param0) {
                    return (byte) var2;
                  }
                  Cp1252Encoder.encodeCp1252Character(true, 'ﾇ');
                  return (byte) var2;
                }
                if (param1 != 8224) {
                  if (param1 == 8225) {
                    var2 = -121;
                    if (param0) {
                      return (byte) var2;
                    }
                    Cp1252Encoder.encodeCp1252Character(true, 'ﾇ');
                    return (byte) var2;
                  }
                  if (param1 != 710) {
                    if (param1 != 8240) {
                      if (param1 == 352) {
                        var2 = -118;
                        if (param0) {
                          return (byte) var2;
                        }
                        Cp1252Encoder.encodeCp1252Character(true, 'ﾇ');
                        return (byte) var2;
                      }
                      if (param1 != 8249) {
                        if (338 == param1) {
                          var2 = -116;
                        } else {
                          if (param1 != 381) {
                            if (param1 != 8216) {
                              if (param1 != 8217) {
                                if (param1 == 8220) {
                                  var2 = -109;
                                } else {
                                  if (param1 == 8221) {
                                    var2 = -108;
                                  } else {
                                    if (8226 == param1) {
                                      var2 = -107;
                                    } else {
                                      if (param1 == 8211) {
                                        var2 = -106;
                                      } else {
                                        if (8212 != param1) {
                                          if (732 != param1) {
                                            if (8482 == param1) {
                                              var2 = -103;
                                            } else {
                                              if (param1 != 353) {
                                                if (param1 != 8250) {
                                                  if (param1 == 339) {
                                                    var2 = -100;
                                                  } else {
                                                    if (param1 != 382) {
                                                      var2 = (param1 != 376) ? 63 : -97;
                                                    } else {
                                                      var2 = -98;
                                                    }
                                                  }
                                                } else {
                                                  var2 = -101;
                                                }
                                              } else {
                                                var2 = -102;
                                              }
                                            }
                                          } else {
                                            var2 = -104;
                                          }
                                        } else {
                                          var2 = -105;
                                        }
                                      }
                                    }
                                  }
                                }
                              } else {
                                var2 = -110;
                              }
                            } else {
                              var2 = -111;
                            }
                          } else {
                            var2 = -114;
                          }
                        }
                      } else {
                        var2 = -117;
                      }
                    } else {
                      var2 = -119;
                    }
                  } else {
                    var2 = -120;
                  }
                } else {
                  var2 = -122;
                }
              } else {
                var2 = -125;
              }
            } else {
              var2 = -126;
            }
          }
        } else {
          if (param1 < 128) {
            var2 = (byte)param1;
          } else {
            if (param1 >= 160 &&
              param1 <= 255) {
              var2 = (byte)param1;
            } else {
              if (param1 == 8364) {
                var2 = -128;
                if (param0) {
                  return (byte) var2;
                }
                Cp1252Encoder.encodeCp1252Character(true, 'ﾇ');
                return (byte) var2;
              }
              if (8218 != param1) {
                if (param1 != 402) {
                  if (param1 == 8222) {
                    var2 = -124;
                    if (param0) {
                      return (byte) var2;
                    }
                    Cp1252Encoder.encodeCp1252Character(true, 'ﾇ');
                    return (byte) var2;
                  }
                  if (param1 == 8230) {
                    var2 = -123;
                    if (param0) {
                      return (byte) var2;
                    }
                    Cp1252Encoder.encodeCp1252Character(true, 'ﾇ');
                    return (byte) var2;
                  }
                  if (param1 != 8224) {
                    if (param1 == 8225) {
                      var2 = -121;
                      if (param0) {
                        return (byte) var2;
                      }
                      Cp1252Encoder.encodeCp1252Character(true, 'ﾇ');
                      return (byte) var2;
                    }
                    if (param1 != 710) {
                      if (param1 != 8240) {
                        if (param1 == 352) {
                          var2 = -118;
                          if (param0) {
                            return (byte) var2;
                          }
                          Cp1252Encoder.encodeCp1252Character(true, 'ﾇ');
                          return (byte) var2;
                        }
                        if (param1 != 8249) {
                          if (338 == param1) {
                            var2 = -116;
                            if (param0) {
                              return (byte) var2;
                            }
                            Cp1252Encoder.encodeCp1252Character(true, 'ﾇ');
                            return (byte) var2;
                          }
                          if (param1 != 381) {
                            if (param1 != 8216) {
                              if (param1 != 8217) {
                                if (param1 == 8220) {
                                  var2 = -109;
                                  if (param0) {
                                    return (byte) var2;
                                  }
                                  Cp1252Encoder.encodeCp1252Character(true, 'ﾇ');
                                  return (byte) var2;
                                }
                                if (param1 == 8221) {
                                  var2 = -108;
                                  if (param0) {
                                    return (byte) var2;
                                  }
                                  Cp1252Encoder.encodeCp1252Character(true, 'ﾇ');
                                  return (byte) var2;
                                }
                                if (8226 == param1) {
                                  var2 = -107;
                                  if (param0) {
                                    return (byte) var2;
                                  }
                                  Cp1252Encoder.encodeCp1252Character(true, 'ﾇ');
                                  return (byte) var2;
                                }
                                if (param1 == 8211) {
                                  var2 = -106;
                                  if (param0) {
                                    return (byte) var2;
                                  }
                                  Cp1252Encoder.encodeCp1252Character(true, 'ﾇ');
                                  return (byte) var2;
                                }
                                if (8212 != param1) {
                                  if (732 != param1) {
                                    if (8482 == param1) {
                                      var2 = -103;
                                      if (param0) {
                                        return (byte) var2;
                                      }
                                      Cp1252Encoder.encodeCp1252Character(true, 'ﾇ');
                                      return (byte) var2;
                                    }
                                    if (param1 != 353) {
                                      if (param1 != 8250) {
                                        if (param1 == 339) {
                                          var2 = -100;
                                          if (param0) {
                                            return (byte) var2;
                                          }
                                          Cp1252Encoder.encodeCp1252Character(true, 'ﾇ');
                                          return (byte) var2;
                                        }
                                        if (param1 != 382) {
                                          var2 = (param1 != 376) ? 63 : -97;
                                        } else {
                                          var2 = -98;
                                        }
                                      } else {
                                        var2 = -101;
                                      }
                                    } else {
                                      var2 = -102;
                                    }
                                  } else {
                                    var2 = -104;
                                  }
                                } else {
                                  var2 = -105;
                                }
                              } else {
                                var2 = -110;
                              }
                            } else {
                              var2 = -111;
                            }
                          } else {
                            var2 = -114;
                          }
                        } else {
                          var2 = -117;
                        }
                      } else {
                        var2 = -119;
                      }
                    } else {
                      var2 = -120;
                    }
                  } else {
                    var2 = -122;
                  }
                } else {
                  var2 = -125;
                }
              } else {
                var2 = -126;
              }
            }
          }
        }
        if (param0) {
          return (byte) var2;
        }
        Cp1252Encoder.encodeCp1252Character(true, 'ﾇ');
        return (byte) var2;
    }

    final static LoginIdentifier getOrRefreshEmailValidation(String param0, int param1) {
        RuntimeException var2 = null;
        LoginIdentifier stackIn_6_0 = null;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (HuffmanCodec.field_c.hasValidationResult(12) &&
            !param0.equals(HuffmanCodec.field_c.getIdentifier(false))) {
            HuffmanCodec.field_c = AccountServiceResult.createLoginIdentifier((byte) -63, param0);
          }
          if (param1 <= 51) {
            field_a = -117;
          }
          stackIn_6_0 = HuffmanCodec.field_c;
          return stackIn_6_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_9_0 = var2;
          stackIn_9_1 = new StringBuilder().append("ua.A(");
          if (param0 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param1).append(')').toString());
        }
    }

    static {
    }
}
