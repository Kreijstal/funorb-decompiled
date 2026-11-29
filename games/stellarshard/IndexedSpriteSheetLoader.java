/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class IndexedSpriteSheetLoader {
    static byte[] field_a;
    static int field_b;
    static int field_c;

    final static byte encodeCp1252Character(int param0, char param1) {
        int var2;
        int var3;
        int var2Lifetime1;
        int var2Lifetime2;
        int var2Lifetime3;
        int var2Lifetime4;
        var3 = stellarshard.field_B;
        if (param0 == -8250) {
          regionExit1: {
            if ((param1 <= 0 ||
              param1 >= 128) &&
              (param1 < 160 ||
              255 < param1)) {
              if (param1 == 8364) {
                var2 = -128;
              } else {
                if (param1 == 8218) {
                  var2 = -126;
                } else {
                  if (param1 == 402) {
                    var2 = -125;
                  } else {
                    if (param1 == 8222) {
                      var2 = -124;
                    } else {
                      if (param1 == 8230) {
                        var2 = -123;
                        return (byte) var2;
                      }
                      if (param1 == 8224) {
                        var2 = -122;
                        return (byte) var2;
                      }
                      if (param1 == 8225) {
                        var2 = -121;
                        return (byte) var2;
                      }
                      if (710 == param1) {
                        var2 = -120;
                      } else {
                        if (param1 == 8240) {
                          var2 = -119;
                          return (byte) var2;
                        }
                        if (param1 == 352) {
                          var2 = -118;
                        } else {
                          if (param1 == 8249) {
                            var2 = -117;
                            return (byte) var2;
                          }
                          if (param1 == 338) {
                            var2 = -116;
                            return (byte) var2;
                          }
                          if (param1 == 381) {
                            var2 = -114;
                          } else {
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
                                  if (param1 == 8226) {
                                    var2 = -107;
                                  } else {
                                    if (param1 == 8211) {
                                      var2 = -106;
                                    } else {
                                      if (param1 == 8212) {
                                        var2 = -105;
                                      } else {
                                        if (param1 == 732) {
                                          var2 = -104;
                                        } else {
                                          if (8482 == param1) {
                                            var2 = -103;
                                          } else {
                                            if (param1 == 353) {
                                              var2 = -102;
                                            } else {
                                              if (8250 == param1) {
                                                var2 = -101;
                                              } else {
                                                if (param1 == 339) {
                                                  var2 = -100;
                                                } else {
                                                  if (param1 == 382) {
                                                    var2 = -98;
                                                  } else {
                                                    if (param1 == 376) {
                                                      var2 = -97;
                                                    } else {
                                                      var2 = 63;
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
        field_b = 23;
        if (param1 <= 0) {
          if (param1 < 160) {
            if (param1 != 8364) {
              if (param1 != 8218) {
                if (param1 != 402) {
                  if (param1 != 8222) {
                    if (param1 == 8230) {
                      var2Lifetime1 = -123;
                    } else {
                      if (param1 == 8224) {
                        var2Lifetime1 = -122;
                      } else {
                        if (param1 == 8225) {
                          var2Lifetime1 = -121;
                        } else {
                          if (710 != param1) {
                            if (param1 == 8240) {
                              var2Lifetime1 = -119;
                            } else {
                              if (param1 != 352) {
                                if (param1 == 8249) {
                                  var2Lifetime1 = -117;
                                } else {
                                  if (param1 == 338) {
                                    var2Lifetime1 = -116;
                                  } else {
                                    if (param1 != 381) {
                                      if (param1 == 8216) {
                                        var2Lifetime1 = -111;
                                      } else {
                                        if (param1 != 8217) {
                                          if (8220 != param1) {
                                            if (param1 == 8221) {
                                              var2Lifetime1 = -108;
                                            } else {
                                              if (param1 == 8226) {
                                                var2Lifetime1 = -107;
                                              } else {
                                                if (param1 == 8211) {
                                                  var2Lifetime1 = -106;
                                                } else {
                                                  if (param1 == 8212) {
                                                    var2Lifetime1 = -105;
                                                  } else {
                                                    if (param1 != 732) {
                                                      if (8482 != param1) {
                                                        if (param1 == 353) {
                                                          var2Lifetime1 = -102;
                                                        } else {
                                                          if (8250 != param1) {
                                                            if (param1 != 339) {
                                                              if (param1 != 382) {
                                                                var2Lifetime1 = (param1 == 376) ? -97 : 63;
                                                              } else {
                                                                var2Lifetime1 = -98;
                                                              }
                                                            } else {
                                                              var2Lifetime1 = -100;
                                                            }
                                                          } else {
                                                            var2Lifetime1 = -101;
                                                          }
                                                        }
                                                      } else {
                                                        var2Lifetime1 = -103;
                                                      }
                                                    } else {
                                                      var2Lifetime1 = -104;
                                                    }
                                                  }
                                                }
                                              }
                                            }
                                          } else {
                                            var2Lifetime1 = -109;
                                          }
                                        } else {
                                          var2Lifetime1 = -110;
                                        }
                                      }
                                    } else {
                                      var2Lifetime1 = -114;
                                    }
                                  }
                                }
                              } else {
                                var2Lifetime1 = -118;
                              }
                            }
                          } else {
                            var2Lifetime1 = -120;
                          }
                        }
                      }
                    }
                  } else {
                    var2Lifetime1 = -124;
                  }
                } else {
                  var2Lifetime1 = -125;
                }
              } else {
                var2Lifetime1 = -126;
              }
            } else {
              var2Lifetime1 = -128;
            }
          } else {
            if (255 >= param1) {
              var2Lifetime1 = (byte)param1;
            } else {
              if (param1 != 8364) {
                if (param1 != 8218) {
                  if (param1 != 402) {
                    if (param1 != 8222) {
                      if (param1 == 8230) {
                        var2Lifetime1 = -123;
                      } else {
                        if (param1 == 8224) {
                          var2Lifetime1 = -122;
                        } else {
                          if (param1 == 8225) {
                            var2Lifetime1 = -121;
                          } else {
                            if (710 != param1) {
                              if (param1 == 8240) {
                                var2Lifetime1 = -119;
                              } else {
                                if (param1 != 352) {
                                  if (param1 == 8249) {
                                    var2Lifetime1 = -117;
                                  } else {
                                    if (param1 == 338) {
                                      var2Lifetime1 = -116;
                                    } else {
                                      if (param1 != 381) {
                                        if (param1 == 8216) {
                                          var2Lifetime1 = -111;
                                        } else {
                                          if (param1 != 8217) {
                                            if (8220 != param1) {
                                              if (param1 == 8221) {
                                                var2Lifetime1 = -108;
                                              } else {
                                                if (param1 == 8226) {
                                                  var2Lifetime1 = -107;
                                                } else {
                                                  if (param1 == 8211) {
                                                    var2Lifetime1 = -106;
                                                  } else {
                                                    if (param1 == 8212) {
                                                      var2Lifetime1 = -105;
                                                    } else {
                                                      if (param1 != 732) {
                                                        if (8482 != param1) {
                                                          if (param1 == 353) {
                                                            var2Lifetime1 = -102;
                                                          } else {
                                                            if (8250 != param1) {
                                                              if (param1 != 339) {
                                                                if (param1 != 382) {
                                                                  var2Lifetime1 = (param1 == 376) ? -97 : 63;
                                                                } else {
                                                                  var2Lifetime1 = -98;
                                                                }
                                                              } else {
                                                                var2Lifetime1 = -100;
                                                              }
                                                            } else {
                                                              var2Lifetime1 = -101;
                                                            }
                                                          }
                                                        } else {
                                                          var2Lifetime1 = -103;
                                                        }
                                                      } else {
                                                        var2Lifetime1 = -104;
                                                      }
                                                    }
                                                  }
                                                }
                                              }
                                            } else {
                                              var2Lifetime1 = -109;
                                            }
                                          } else {
                                            var2Lifetime1 = -110;
                                          }
                                        }
                                      } else {
                                        var2Lifetime1 = -114;
                                      }
                                    }
                                  }
                                } else {
                                  var2Lifetime1 = -118;
                                }
                              }
                            } else {
                              var2Lifetime1 = -120;
                            }
                          }
                        }
                      }
                    } else {
                      var2Lifetime1 = -124;
                    }
                  } else {
                    var2Lifetime1 = -125;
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
        if (param1 < 160) {
          if (param1 != 8364) {
            if (param1 != 8218) {
              if (param1 != 402) {
                if (param1 != 8222) {
                  if (param1 == 8230) {
                    var2Lifetime3 = -123;
                  } else {
                    if (param1 == 8224) {
                      var2Lifetime3 = -122;
                    } else {
                      if (param1 == 8225) {
                        var2Lifetime3 = -121;
                      } else {
                        if (710 != param1) {
                          if (param1 == 8240) {
                            var2Lifetime3 = -119;
                          } else {
                            if (param1 != 352) {
                              if (param1 == 8249) {
                                var2Lifetime3 = -117;
                              } else {
                                if (param1 == 338) {
                                  var2Lifetime3 = -116;
                                } else {
                                  if (param1 != 381) {
                                    if (param1 == 8216) {
                                      var2Lifetime3 = -111;
                                    } else {
                                      if (param1 != 8217) {
                                        if (8220 != param1) {
                                          if (param1 == 8221) {
                                            var2Lifetime3 = -108;
                                          } else {
                                            if (param1 == 8226) {
                                              var2Lifetime3 = -107;
                                            } else {
                                              if (param1 == 8211) {
                                                var2Lifetime3 = -106;
                                              } else {
                                                if (param1 == 8212) {
                                                  var2Lifetime3 = -105;
                                                } else {
                                                  if (param1 == 732) {
                                                    var2Lifetime3 = -104;
                                                  } else {
                                                    if (8482 == param1) {
                                                      var2Lifetime3 = -103;
                                                    } else {
                                                      if (param1 == 353) {
                                                        var2Lifetime3 = -102;
                                                      } else {
                                                        if (8250 == param1) {
                                                          var2Lifetime3 = -101;
                                                        } else {
                                                          if (param1 == 339) {
                                                            var2Lifetime3 = -100;
                                                          } else {
                                                            if (param1 == 382) {
                                                              var2Lifetime3 = -98;
                                                            } else {
                                                              if (param1 == 376) {
                                                                var2Lifetime3 = -97;
                                                              } else {
                                                                var2Lifetime3 = 63;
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
                                        } else {
                                          var2Lifetime3 = -109;
                                        }
                                      } else {
                                        var2Lifetime3 = -110;
                                      }
                                    }
                                  } else {
                                    var2Lifetime3 = -114;
                                  }
                                }
                              }
                            } else {
                              var2Lifetime3 = -118;
                            }
                          }
                        } else {
                          var2Lifetime3 = -120;
                        }
                      }
                    }
                  }
                } else {
                  var2Lifetime3 = -124;
                }
              } else {
                var2Lifetime3 = -125;
              }
            } else {
              var2Lifetime3 = -126;
            }
          } else {
            var2Lifetime3 = -128;
          }
          return (byte) var2Lifetime3;
        }
        if (255 < param1) {
          if (param1 != 8364) {
            if (param1 != 8218) {
              if (param1 != 402) {
                if (param1 != 8222) {
                  if (param1 == 8230) {
                    var2Lifetime4 = -123;
                  } else {
                    if (param1 == 8224) {
                      var2Lifetime4 = -122;
                      return (byte) var2Lifetime4;
                    }
                    if (param1 == 8225) {
                      var2Lifetime4 = -121;
                      return (byte) var2Lifetime4;
                    }
                    if (710 != param1) {
                      if (param1 == 8240) {
                        var2Lifetime4 = -119;
                        return (byte) var2Lifetime4;
                      }
                      if (param1 != 352) {
                        if (param1 == 8249) {
                          var2Lifetime4 = -117;
                          return (byte) var2Lifetime4;
                        }
                        if (param1 == 338) {
                          var2Lifetime4 = -116;
                          return (byte) var2Lifetime4;
                        }
                        if (param1 != 381) {
                          if (param1 == 8216) {
                            var2Lifetime4 = -111;
                            return (byte) var2Lifetime4;
                          }
                          if (param1 != 8217) {
                            if (8220 != param1) {
                              if (param1 == 8221) {
                                var2Lifetime4 = -108;
                              } else {
                                if (param1 == 8226) {
                                  var2Lifetime4 = -107;
                                } else {
                                  if (param1 == 8211) {
                                    var2Lifetime4 = -106;
                                  } else {
                                    if (param1 == 8212) {
                                      var2Lifetime4 = -105;
                                    } else {
                                      if (param1 == 732) {
                                        var2Lifetime4 = -104;
                                      } else {
                                        if (8482 == param1) {
                                          var2Lifetime4 = -103;
                                        } else {
                                          if (param1 == 353) {
                                            var2Lifetime4 = -102;
                                          } else {
                                            if (8250 == param1) {
                                              var2Lifetime4 = -101;
                                            } else {
                                              if (param1 == 339) {
                                                var2Lifetime4 = -100;
                                              } else {
                                                if (param1 == 382) {
                                                  var2Lifetime4 = -98;
                                                } else {
                                                  if (param1 == 376) {
                                                    var2Lifetime4 = -97;
                                                  } else {
                                                    var2Lifetime4 = 63;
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
                              return (byte) var2Lifetime4;
                            }
                            var2Lifetime4 = -109;
                          } else {
                            var2Lifetime4 = -110;
                          }
                        } else {
                          var2Lifetime4 = -114;
                        }
                      } else {
                        var2Lifetime4 = -118;
                      }
                    } else {
                      var2Lifetime4 = -120;
                    }
                  }
                } else {
                  var2Lifetime4 = -124;
                }
              } else {
                var2Lifetime4 = -125;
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

    public static void resetStaticState(int param0) {
        if (param0 != 2) {
          field_c = 35;
          field_a = null;
          return;
        }
        field_a = null;
    }

    final static IndexedSprite[] loadNamedIndexedSpriteFrames(String param0, byte param1, String param2, ResourceArchive param3) {
        int var4_int = 0;
        RuntimeException var4 = null;
        int var5 = 0;
        ResourceArchive var6 = null;
        IndexedSprite[] stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var4_int = param3.getGroupIdByName(param2, (byte) -118);
          if (param1 != 37) {
            var6 = (ResourceArchive) null;
            IndexedSpriteSheetLoader.loadNamedIndexedSpriteFrames((String) null, (byte) -24, (String) null, (ResourceArchive) null);
          }
          var5 = param3.getFileIdByName(var4_int, param0, (byte) -11);
          stackIn_3_0 = SpriteButtonRenderer.loadIndexedSpriteFramesById(-127, var5, var4_int, param3);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_6_0 = var4;
          stackIn_6_1 = new StringBuilder().append("bf.D(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          stackIn_9_1 = ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          stackIn_12_1 = ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',');
          if (param3 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw SavedRasterState.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(')').toString());
        }
    }

    final static void writeAchievementProgressQuery(int param0, byte param1) {
        CipheredBitPacketBuffer var2 = StandardContentDialog.field_fb;
        if (param1 < -32) {
          var2.writeCipheredByte(param0, 950);
          var2.writeByte(false, 1);
          var2.writeByte(false, 2);
          return;
        }
    }

    static {
        field_b = 20;
    }
}
