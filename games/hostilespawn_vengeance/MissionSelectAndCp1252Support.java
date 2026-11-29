/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MissionSelectAndCp1252Support {
    static int field_d;
    static int field_b;
    static IndexedSprite[] field_e;
    static AccountServiceResult field_a;
    static String field_f;
    static int field_c;

    final static byte encodeCp1252Character(boolean param0, char param1) {
        int var2;
        int var3;
        var3 = HostileSpawn.field_I ? 1 : 0;
        if (param1 <= 0) {
          if (param1 >= 160 &&
            param1 <= 255) {
            var2 = (byte)param1;
          } else {
            if (param1 != 8364) {
              if (param1 != 8218) {
                if (param1 != 402) {
                  if (param1 != 8222) {
                    if (8230 == param1) {
                      var2 = -123;
                    } else {
                      if (8224 == param1) {
                        var2 = -122;
                        if (param0) {
                          field_f = (String) null;
                        }
                        return (byte) var2;
                      }
                      if (param1 == 8225) {
                        var2 = -121;
                        if (param0) {
                          field_f = (String) null;
                        }
                        return (byte) var2;
                      }
                      if (param1 != 710) {
                        if (8240 == param1) {
                          var2 = -119;
                          if (param0) {
                            field_f = (String) null;
                          }
                          return (byte) var2;
                        }
                        if (param1 == 352) {
                          var2 = -118;
                          if (param0) {
                            field_f = (String) null;
                          }
                          return (byte) var2;
                        }
                        if (param1 == 8249) {
                          var2 = -117;
                          if (param0) {
                            field_f = (String) null;
                          }
                          return (byte) var2;
                        }
                        if (param1 == 338) {
                          var2 = -116;
                        } else {
                          if (param1 == 381) {
                            var2 = -114;
                          } else {
                            if (param1 != 8216) {
                              if (param1 != 8217) {
                                if (param1 == 8220) {
                                  var2 = -109;
                                } else {
                                  if (param1 == 8221) {
                                    var2 = -108;
                                  } else {
                                    if (param1 == 8226) {
                                      var2 = -107;
                                    } else {
                                      if (8211 == param1) {
                                        var2 = -106;
                                      } else {
                                        if (8212 == param1) {
                                          var2 = -105;
                                        } else {
                                          if (param1 != 732) {
                                            if (8482 == param1) {
                                              var2 = -103;
                                            } else {
                                              if (param1 == 353) {
                                                var2 = -102;
                                              } else {
                                                if (param1 != 8250) {
                                                  if (param1 == 339) {
                                                    var2 = -100;
                                                  } else {
                                                    if (param1 == 382) {
                                                      var2 = -98;
                                                    } else {
                                                      var2 = (param1 != 376) ? 63 : -97;
                                                    }
                                                  }
                                                } else {
                                                  var2 = -101;
                                                }
                                              }
                                            }
                                          } else {
                                            var2 = -104;
                                          }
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
                          }
                        }
                      } else {
                        var2 = -120;
                      }
                    }
                  } else {
                    var2 = -124;
                  }
                } else {
                  var2 = -125;
                }
              } else {
                var2 = -126;
              }
            } else {
              var2 = -128;
            }
          }
        } else {
          if (128 > param1) {
            var2 = (byte)param1;
          } else {
            if (param1 >= 160 &&
              param1 <= 255) {
              var2 = (byte)param1;
            } else {
              if (param1 != 8364) {
                if (param1 != 8218) {
                  if (param1 != 402) {
                    if (param1 != 8222) {
                      if (8230 == param1) {
                        var2 = -123;
                      } else {
                        if (8224 == param1) {
                          var2 = -122;
                          if (!param0) {
                            return (byte) var2;
                          }
                          field_f = (String) null;
                          return (byte) var2;
                        }
                        if (param1 == 8225) {
                          var2 = -121;
                          if (!param0) {
                            return (byte) var2;
                          }
                          field_f = (String) null;
                          return (byte) var2;
                        }
                        if (param1 != 710) {
                          if (8240 == param1) {
                            var2 = -119;
                            if (!param0) {
                              return (byte) var2;
                            }
                            field_f = (String) null;
                            return (byte) var2;
                          }
                          if (param1 == 352) {
                            var2 = -118;
                            if (!param0) {
                              return (byte) var2;
                            }
                            field_f = (String) null;
                            return (byte) var2;
                          }
                          if (param1 == 8249) {
                            var2 = -117;
                            if (!param0) {
                              return (byte) var2;
                            }
                            field_f = (String) null;
                            return (byte) var2;
                          }
                          if (param1 == 338) {
                            var2 = -116;
                            if (!param0) {
                              return (byte) var2;
                            }
                            field_f = (String) null;
                            return (byte) var2;
                          }
                          if (param1 == 381) {
                            var2 = -114;
                            if (!param0) {
                              return (byte) var2;
                            }
                            field_f = (String) null;
                            return (byte) var2;
                          }
                          if (param1 != 8216) {
                            if (param1 != 8217) {
                              if (param1 == 8220) {
                                var2 = -109;
                                if (!param0) {
                                  return (byte) var2;
                                }
                                field_f = (String) null;
                                return (byte) var2;
                              }
                              if (param1 == 8221) {
                                var2 = -108;
                                if (!param0) {
                                  return (byte) var2;
                                }
                                field_f = (String) null;
                                return (byte) var2;
                              }
                              if (param1 == 8226) {
                                var2 = -107;
                                if (!param0) {
                                  return (byte) var2;
                                }
                                field_f = (String) null;
                                return (byte) var2;
                              }
                              if (8211 == param1) {
                                var2 = -106;
                                if (!param0) {
                                  return (byte) var2;
                                }
                                field_f = (String) null;
                                return (byte) var2;
                              }
                              if (8212 == param1) {
                                var2 = -105;
                                if (!param0) {
                                  return (byte) var2;
                                }
                                field_f = (String) null;
                                return (byte) var2;
                              }
                              if (param1 != 732) {
                                if (8482 == param1) {
                                  var2 = -103;
                                } else {
                                  if (param1 == 353) {
                                    var2 = -102;
                                  } else {
                                    if (param1 != 8250) {
                                      if (param1 == 339) {
                                        var2 = -100;
                                      } else {
                                        if (param1 == 382) {
                                          var2 = -98;
                                        } else {
                                          var2 = (param1 != 376) ? 63 : -97;
                                        }
                                      }
                                    } else {
                                      var2 = -101;
                                    }
                                  }
                                }
                              } else {
                                var2 = -104;
                              }
                            } else {
                              var2 = -110;
                            }
                          } else {
                            var2 = -111;
                          }
                        } else {
                          var2 = -120;
                        }
                      }
                    } else {
                      var2 = -124;
                    }
                  } else {
                    var2 = -125;
                  }
                } else {
                  var2 = -126;
                }
              } else {
                var2 = -128;
              }
            }
          }
        }
        if (!param0) {
          return (byte) var2;
        }
        field_f = (String) null;
        return (byte) var2;
    }

    public static void resetStaticState(boolean param0) {
        field_a = null;
        if (param0) {
          field_c = -99;
          field_e = null;
          field_f = null;
          return;
        }
        field_e = null;
        field_f = null;
    }

    static {
        field_d = 0;
        field_f = "MISSION SELECT";
        field_b = 0;
    }
}
