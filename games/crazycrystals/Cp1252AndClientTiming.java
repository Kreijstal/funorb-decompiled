/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class Cp1252AndClientTiming {
    static String field_a;

    final static void setTargetFrameRate(boolean param0, int param1) {
        NanoFrameTimer.field_k = 1000000000L / (long)param1;
        if (param0) {
          field_a = (String) null;
        }
    }

    public static void clearStaticReferences(byte param0) {
        if (param0 < 35) {
          return;
        }
        field_a = null;
    }

    final static byte encodeCp1252Character(char param0, int param1) {
        int var2;
        int var3;
        int var2Lifetime1;
        int var2Lifetime2;
        int var2Lifetime3;
        int var2Lifetime4;
        int var2Lifetime1Lifetime1;
        var3 = CrazyCrystals.field_B;
        if (param1 == 17176) {
          if (0 < param0 &&
            128 > param0) {
            var2 = (byte)param0;
            return (byte) var2;
          }
          if (160 <= param0 &&
            param0 <= 255) {
            var2Lifetime3 = (byte)param0;
            return (byte) var2Lifetime3;
          }
          if (param0 != 8364) {
            if (param0 == 8218) {
              var2Lifetime4 = -126;
            } else {
              if (param0 == 402) {
                var2Lifetime4 = -125;
              } else {
                if (8222 == param0) {
                  var2Lifetime4 = -124;
                } else {
                  if (8230 != param0) {
                    if (param0 == 8224) {
                      var2Lifetime4 = -122;
                    } else {
                      if (param0 == 8225) {
                        var2Lifetime4 = -121;
                      } else {
                        if (param0 != 710) {
                          if (8240 != param0) {
                            if (param0 != 352) {
                              if (8249 == param0) {
                                var2Lifetime4 = -117;
                              } else {
                                if (param0 != 338) {
                                  if (param0 != 381) {
                                    if (param0 != 8216) {
                                      if (param0 == 8217) {
                                        var2Lifetime4 = -110;
                                      } else {
                                        if (param0 == 8220) {
                                          var2Lifetime4 = -109;
                                        } else {
                                          if (param0 == 8221) {
                                            var2Lifetime4 = -108;
                                          } else {
                                            if (8226 != param0) {
                                              if (8211 != param0) {
                                                if (8212 == param0) {
                                                  var2Lifetime4 = -105;
                                                } else {
                                                  if (732 != param0) {
                                                    if (param0 == 8482) {
                                                      var2Lifetime4 = -103;
                                                    } else {
                                                      if (param0 != 353) {
                                                        if (param0 == 8250) {
                                                          var2Lifetime4 = -101;
                                                        } else {
                                                          if (339 != param0) {
                                                            if (param0 != 382) {
                                                              var2Lifetime4 = (param0 == 376) ? -97 : 63;
                                                            } else {
                                                              var2Lifetime4 = -98;
                                                            }
                                                          } else {
                                                            var2Lifetime4 = -100;
                                                          }
                                                        }
                                                      } else {
                                                        var2Lifetime4 = -102;
                                                      }
                                                    }
                                                  } else {
                                                    var2Lifetime4 = -104;
                                                  }
                                                }
                                              } else {
                                                var2Lifetime4 = -106;
                                              }
                                            } else {
                                              var2Lifetime4 = -107;
                                            }
                                          }
                                        }
                                      }
                                    } else {
                                      var2Lifetime4 = -111;
                                    }
                                  } else {
                                    var2Lifetime4 = -114;
                                  }
                                } else {
                                  var2Lifetime4 = -116;
                                }
                              }
                            } else {
                              var2Lifetime4 = -118;
                            }
                          } else {
                            var2Lifetime4 = -119;
                          }
                        } else {
                          var2Lifetime4 = -120;
                        }
                      }
                    }
                  } else {
                    var2Lifetime4 = -123;
                  }
                }
              }
            }
          } else {
            var2Lifetime4 = -128;
          }
          return (byte) var2Lifetime4;
        }
        field_a = (String) null;
        if (0 < param0) {
          if (128 > param0) {
            var2Lifetime1 = (byte)param0;
            return (byte) var2Lifetime1;
          }
          if (160 <= param0 &&
            param0 <= 255) {
            var2Lifetime1Lifetime1 = (byte)param0;
          } else {
            if (param0 != 8364) {
              if (param0 == 8218) {
                var2Lifetime1Lifetime1 = -126;
                return (byte) var2Lifetime1Lifetime1;
              }
              if (param0 == 402) {
                var2Lifetime1Lifetime1 = -125;
                return (byte) var2Lifetime1Lifetime1;
              }
              if (8222 == param0) {
                var2Lifetime1Lifetime1 = -124;
                return (byte) var2Lifetime1Lifetime1;
              }
              if (8230 != param0) {
                if (param0 == 8224) {
                  var2Lifetime1Lifetime1 = -122;
                  return (byte) var2Lifetime1Lifetime1;
                }
                if (param0 == 8225) {
                  var2Lifetime1Lifetime1 = -121;
                  return (byte) var2Lifetime1Lifetime1;
                }
                if (param0 != 710) {
                  if (8240 != param0) {
                    if (param0 != 352) {
                      if (8249 == param0) {
                        var2Lifetime1Lifetime1 = -117;
                        return (byte) var2Lifetime1Lifetime1;
                      }
                      if (param0 != 338) {
                        if (param0 != 381) {
                          if (param0 != 8216) {
                            if (param0 == 8217) {
                              var2Lifetime1Lifetime1 = -110;
                              return (byte) var2Lifetime1Lifetime1;
                            }
                            if (param0 == 8220) {
                              var2Lifetime1Lifetime1 = -109;
                              return (byte) var2Lifetime1Lifetime1;
                            }
                            if (param0 == 8221) {
                              var2Lifetime1Lifetime1 = -108;
                              return (byte) var2Lifetime1Lifetime1;
                            }
                            if (8226 != param0) {
                              if (8211 != param0) {
                                if (8212 == param0) {
                                  var2Lifetime1Lifetime1 = -105;
                                  return (byte) var2Lifetime1Lifetime1;
                                }
                                if (732 == param0) {
                                  var2Lifetime1Lifetime1 = -104;
                                  return (byte) var2Lifetime1Lifetime1;
                                }
                                if (param0 == 8482) {
                                  var2Lifetime1Lifetime1 = -103;
                                  return (byte) var2Lifetime1Lifetime1;
                                }
                                if (param0 == 353) {
                                  var2Lifetime1Lifetime1 = -102;
                                  return (byte) var2Lifetime1Lifetime1;
                                }
                                if (param0 == 8250) {
                                  var2Lifetime1Lifetime1 = -101;
                                  return (byte) var2Lifetime1Lifetime1;
                                }
                                if (339 == param0) {
                                  var2Lifetime1Lifetime1 = -100;
                                  return (byte) var2Lifetime1Lifetime1;
                                }
                                if (param0 == 382) {
                                  var2Lifetime1Lifetime1 = -98;
                                  return (byte) var2Lifetime1Lifetime1;
                                }
                                if (param0 == 376) {
                                  var2Lifetime1Lifetime1 = -97;
                                  return (byte) var2Lifetime1Lifetime1;
                                }
                                var2Lifetime1Lifetime1 = 63;
                                return (byte) var2Lifetime1Lifetime1;
                              }
                              var2Lifetime1Lifetime1 = -106;
                            } else {
                              var2Lifetime1Lifetime1 = -107;
                            }
                          } else {
                            var2Lifetime1Lifetime1 = -111;
                          }
                        } else {
                          var2Lifetime1Lifetime1 = -114;
                        }
                      } else {
                        var2Lifetime1Lifetime1 = -116;
                      }
                    } else {
                      var2Lifetime1Lifetime1 = -118;
                    }
                  } else {
                    var2Lifetime1Lifetime1 = -119;
                  }
                } else {
                  var2Lifetime1Lifetime1 = -120;
                }
              } else {
                var2Lifetime1Lifetime1 = -123;
              }
            } else {
              var2Lifetime1Lifetime1 = -128;
            }
          }
          return (byte) var2Lifetime1Lifetime1;
        }
        if (160 > param0) {
          if (param0 != 8364) {
            if (param0 == 8218) {
              var2Lifetime2 = -126;
            } else {
              if (param0 == 402) {
                var2Lifetime2 = -125;
              } else {
                if (8222 == param0) {
                  var2Lifetime2 = -124;
                } else {
                  if (8230 != param0) {
                    if (param0 == 8224) {
                      var2Lifetime2 = -122;
                    } else {
                      if (param0 == 8225) {
                        var2Lifetime2 = -121;
                      } else {
                        if (param0 != 710) {
                          if (8240 != param0) {
                            if (param0 != 352) {
                              if (8249 == param0) {
                                var2Lifetime2 = -117;
                              } else {
                                if (param0 != 338) {
                                  if (param0 != 381) {
                                    if (param0 != 8216) {
                                      if (param0 == 8217) {
                                        var2Lifetime2 = -110;
                                      } else {
                                        if (param0 == 8220) {
                                          var2Lifetime2 = -109;
                                        } else {
                                          if (param0 == 8221) {
                                            var2Lifetime2 = -108;
                                          } else {
                                            if (8226 != param0) {
                                              if (8211 != param0) {
                                                if (8212 == param0) {
                                                  var2Lifetime2 = -105;
                                                } else {
                                                  if (732 != param0) {
                                                    if (param0 == 8482) {
                                                      var2Lifetime2 = -103;
                                                    } else {
                                                      if (param0 != 353) {
                                                        if (param0 == 8250) {
                                                          var2Lifetime2 = -101;
                                                        } else {
                                                          if (339 != param0) {
                                                            if (param0 != 382) {
                                                              var2Lifetime2 = (param0 == 376) ? -97 : 63;
                                                            } else {
                                                              var2Lifetime2 = -98;
                                                            }
                                                          } else {
                                                            var2Lifetime2 = -100;
                                                          }
                                                        }
                                                      } else {
                                                        var2Lifetime2 = -102;
                                                      }
                                                    }
                                                  } else {
                                                    var2Lifetime2 = -104;
                                                  }
                                                }
                                              } else {
                                                var2Lifetime2 = -106;
                                              }
                                            } else {
                                              var2Lifetime2 = -107;
                                            }
                                          }
                                        }
                                      }
                                    } else {
                                      var2Lifetime2 = -111;
                                    }
                                  } else {
                                    var2Lifetime2 = -114;
                                  }
                                } else {
                                  var2Lifetime2 = -116;
                                }
                              }
                            } else {
                              var2Lifetime2 = -118;
                            }
                          } else {
                            var2Lifetime2 = -119;
                          }
                        } else {
                          var2Lifetime2 = -120;
                        }
                      }
                    }
                  } else {
                    var2Lifetime2 = -123;
                  }
                }
              }
            }
          } else {
            var2Lifetime2 = -128;
          }
        } else {
          if (param0 <= 255) {
            var2Lifetime2 = (byte)param0;
          } else {
            if (param0 != 8364) {
              if (param0 == 8218) {
                var2Lifetime2 = -126;
              } else {
                if (param0 == 402) {
                  var2Lifetime2 = -125;
                } else {
                  if (8222 == param0) {
                    var2Lifetime2 = -124;
                  } else {
                    if (8230 != param0) {
                      if (param0 == 8224) {
                        var2Lifetime2 = -122;
                      } else {
                        if (param0 == 8225) {
                          var2Lifetime2 = -121;
                        } else {
                          if (param0 != 710) {
                            if (8240 != param0) {
                              if (param0 != 352) {
                                if (8249 == param0) {
                                  var2Lifetime2 = -117;
                                } else {
                                  if (param0 != 338) {
                                    if (param0 != 381) {
                                      if (param0 != 8216) {
                                        if (param0 == 8217) {
                                          var2Lifetime2 = -110;
                                        } else {
                                          if (param0 == 8220) {
                                            var2Lifetime2 = -109;
                                          } else {
                                            if (param0 == 8221) {
                                              var2Lifetime2 = -108;
                                            } else {
                                              if (8226 != param0) {
                                                if (8211 != param0) {
                                                  if (8212 == param0) {
                                                    var2Lifetime2 = -105;
                                                  } else {
                                                    if (732 != param0) {
                                                      if (param0 == 8482) {
                                                        var2Lifetime2 = -103;
                                                      } else {
                                                        if (param0 != 353) {
                                                          if (param0 == 8250) {
                                                            var2Lifetime2 = -101;
                                                          } else {
                                                            if (339 != param0) {
                                                              if (param0 != 382) {
                                                                var2Lifetime2 = (param0 == 376) ? -97 : 63;
                                                              } else {
                                                                var2Lifetime2 = -98;
                                                              }
                                                            } else {
                                                              var2Lifetime2 = -100;
                                                            }
                                                          }
                                                        } else {
                                                          var2Lifetime2 = -102;
                                                        }
                                                      }
                                                    } else {
                                                      var2Lifetime2 = -104;
                                                    }
                                                  }
                                                } else {
                                                  var2Lifetime2 = -106;
                                                }
                                              } else {
                                                var2Lifetime2 = -107;
                                              }
                                            }
                                          }
                                        }
                                      } else {
                                        var2Lifetime2 = -111;
                                      }
                                    } else {
                                      var2Lifetime2 = -114;
                                    }
                                  } else {
                                    var2Lifetime2 = -116;
                                  }
                                }
                              } else {
                                var2Lifetime2 = -118;
                              }
                            } else {
                              var2Lifetime2 = -119;
                            }
                          } else {
                            var2Lifetime2 = -120;
                          }
                        }
                      }
                    } else {
                      var2Lifetime2 = -123;
                    }
                  }
                }
              }
            } else {
              var2Lifetime2 = -128;
            }
          }
        }
        return (byte) var2Lifetime2;
    }

    final static void clearLocalProgressAndPendingScores(byte param0) {
        ClientClockSupport.field_b = null;
        SurvivalBonus.field_l.clear(22800);
        FrameTimer.field_b[CrystalTile.field_o] = 0;
        WhirlpoolLookupTables.field_h.clear(22800);
        StyledWidgetRenderer.field_s = 0;
        if (param0 <= -25) {
          InteractiveWidget.field_y = 0;
          return;
        }
        Cp1252AndClientTiming.encodeCp1252Character('ￚ', 73);
        InteractiveWidget.field_y = 0;
    }

    static {
    }
}
