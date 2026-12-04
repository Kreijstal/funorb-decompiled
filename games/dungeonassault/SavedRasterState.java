/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class SavedRasterState extends IntrusiveNode {
    static RgbSprite[] field_r;
    static String field_w;
    static String field_y;
    static int[] field_l;
    static int[] field_u;
    int field_q;
    int[] field_j;
    static BitmapFont field_x;
    int field_p;
    int field_z;
    int field_k;
    static int field_o;
    static int[] field_t;
    int field_m;
    static RgbSprite field_v;
    static PlatformTaskDispatcher field_A;
    int field_i;
    static String field_s;
    static int field_n;

    final void captureRasterState(int param0, int param1, int param2, int param3, int param4, int param5, boolean param6, int[] param7) {
        try {
          this.field_p = param3;
          if (param6) {
            field_r = (RgbSprite[]) null;
          }
          this.field_m = param2;
          this.field_k = param1;
          this.field_i = param5;
          this.field_q = param0;
          this.field_z = param4;
          this.field_j = param7;
        } catch (RuntimeException runtimeException) {
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) runtimeException), "i.A(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ',' + param6 + ',' + (param7 != null ? "{...}" : "null") + ')');
        }
    }

    public static void clearStaticReferences(byte param0) {
        field_l = null;
        field_A = null;
        field_u = null;
        field_r = null;
        field_w = null;
        field_s = null;
        field_x = null;
        field_y = null;
        if (param0 >= 119) {
          field_v = null;
          field_t = null;
          return;
        }
    }

    SavedRasterState() {
    }

    static {
        field_w = "Nails";
        field_u = new int[]{2147483647, 16777216, 11863283, 9686330, 8388608, 7502999, 6849270, 6341192, 5931642, 5592405, 5305422, 5058521, 4843165, 4653163, 4483900, 4331859, 4194304, 4069073, 3954428, 3848957, 3751500, 3661089, 3576914, 3498291, 3424635, 3355443, 3290283, 3228777, 3170596, 3115451, 3063087, 3013277, 2965821, 2920538, 2877269, 2835867, 2796203, 2758157, 2721624, 2686505, 2652711, 2620161, 2588781, 2558501, 2529260, 2501000, 2473666, 2447208, 2421583, 2396745, 2372657, 2349280, 2326581, 2304528, 2283090, 2262239, 2241950, 2222197, 2202956, 2184207, 2165929, 2148102, 2130709, 2113731, 2097152, 2080958, 2065133, 2049663, 2034536, 2019739, 2005261, 1991089, 1977214, 1963625, 1950312, 1937266, 1924479, 1911941, 1899646, 1887584, 1875750, 1864135, 1852734, 1841539, 1830544, 1819745, 1809134, 1798706, 1788457, 1778381, 1768474, 1758730, 1749146, 1739716, 1730438, 1721306, 1712317, 1703468, 1694755, 1686174, 1677722, 1669395, 1661192, 1653108, 1645141, 1637289, 1629547, 1621915, 1614388, 1606966, 1599645, 1592423, 1585298, 1578268, 1571330, 1564483, 1557725, 1551054, 1544468, 1537965, 1531543, 1525201, 1518938, 1512751, 1506638, 1500600, 1494633, 1488737, 1482910, 1477152, 1471459, 1465832, 1460269, 1454769, 1449331, 1443953, 1438634, 1433374, 1428171, 1423025, 1417934, 1412896, 1407913, 1402981, 1398101, 1393272, 1388492, 1383761, 1379079, 1374443, 1369854, 1365310, 1360812, 1356358, 1351947, 1347578, 1343252, 1338968, 1334724, 1330520, 1326355, 1322230, 1318143, 1314093, 1310080, 1306104, 1302165, 1298260, 1294390, 1290555, 1286754, 1282986, 1279251, 1275548, 1271877, 1268238, 1264630, 1261053, 1257506, 1253988, 1250500, 1247041, 1243610, 1240207, 1236833, 1233485, 1230165, 1226872, 1223604, 1220363, 1217147, 1213957, 1210791, 1207650, 1204534, 1201441, 1198373, 1195327, 1192305, 1189305, 1186328, 1183374, 1180441, 1177530, 1174640, 1171772, 1168924, 1166097, 1163291, 1160504, 1157738, 1154991, 1152264, 1149556, 1146867, 1144197, 1141545, 1138912, 1136296, 1133699, 1131120, 1128558, 1126013, 1123485, 1120975, 1118481, 1116004, 1113543, 1111098, 1108670, 1106257, 1103860, 1101478, 1099112, 1096761, 1094425, 1092104, 1089797, 1087505, 1085228, 1082965, 1080715, 1078480, 1076259, 1074051, 1071857, 1069676, 1067509, 1065354, 1063213, 1061084, 1058968, 1056865, 1054775, 1052696, 1050630};
        field_l = new int[8192];
        field_y = "You have collected a bounty";
        field_s = "Unpacking sound effects";
    }
}
