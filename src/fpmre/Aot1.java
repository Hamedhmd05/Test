package fpmre;

final class Aot1 {
    static int run(ArmInterpreter c, int k) throws Exception {
        int[] r = c.state.r;
        GuestMemory m = c.memory;
        switch (k) {
        case 204668: return b31f7c(c, r, m);
        case 204688: return b31f90(c, r, m);
        case 204700: return b31f9c(c, r, m);
        case 204712: return b31fa8(c, r, m);
        case 204764: return b31fdc(c, r, m);
        case 204776: return b31fe8(c, r, m);
        case 204788: return b31ff4(c, r, m);
        case 204816: { int n = 0; do { n += b32010(c, r, m); } while (r[15] == 204816 && c.state.thumb() == false && !c.halted && n > 0 && n < 100000); return n; }
        case 204844: return b3202c(c, r, m);
        case 204896: return b32060(c, r, m);
        case 204940: { int n = 0; do { n += b3208c(c, r, m); } while (r[15] == 204940 && c.state.thumb() == false && !c.halted && n > 0 && n < 100000); return n; }
        case 204964: return b320a4(c, r, m);
        case 204988: { int n = 0; do { n += b320bc(c, r, m); } while (r[15] == 204988 && c.state.thumb() == false && !c.halted && n > 0 && n < 100000); return n; }
        case 205000: return b320c8(c, r, m);
        case 205008: return b320d0(c, r, m);
        case 205016: return b320d8(c, r, m);
        case 205036: return b320ec(c, r, m);
        case 205124: return b32144(c, r, m);
        case 205140: return b32154(c, r, m);
        case 205192: return b32188(c, r, m);
        case 205212: return b3219c(c, r, m);
        case 205220: return b321a4(c, r, m);
        case 205316: return b32204(c, r, m);
        case 205328: return b32210(c, r, m);
        case 205336: return b32218(c, r, m);
        case 205340: return b3221c(c, r, m);
        case 205408: return b32260(c, r, m);
        case 205420: return b3226c(c, r, m);
        case 205436: return b3227c(c, r, m);
        case 205448: return b32288(c, r, m);
        case 205564: return b322fc(c, r, m);
        case 205592: return b32318(c, r, m);
        case 205600: return b32320(c, r, m);
        case 205612: return b3232c(c, r, m);
        case 205668: return b32364(c, r, m);
        case 205676: return b3236c(c, r, m);
        case 205692: return b3237c(c, r, m);
        case 205708: return b3238c(c, r, m);
        case 205736: return b323a8(c, r, m);
        case 205760: return b323c0(c, r, m);
        case 205788: return b323dc(c, r, m);
        case 205800: return b323e8(c, r, m);
        case 205808: return b323f0(c, r, m);
        case 205816: return b323f8(c, r, m);
        case 205820: return b323fc(c, r, m);
        case 205924: return b32464(c, r, m);
        case 205932: return b3246c(c, r, m);
        case 205940: return b32474(c, r, m);
        case 205952: return b32480(c, r, m);
        case 205960: return b32488(c, r, m);
        case 206044: return b324dc(c, r, m);
        case 206124: return b3252c(c, r, m);
        case 206188: return b3256c(c, r, m);
        case 206196: return b32574(c, r, m);
        case 206260: return b325b4(c, r, m);
        case 206268: return b325bc(c, r, m);
        case 206280: return b325c8(c, r, m);
        case 206288: return b325d0(c, r, m);
        case 206300: return b325dc(c, r, m);
        case 206316: return b325ec(c, r, m);
        case 206336: return b32600(c, r, m);
        case 206360: return b32618(c, r, m);
        case 206364: return b3261c(c, r, m);
        case 206376: return b32628(c, r, m);
        case 206388: return b32634(c, r, m);
        case 206408: return b32648(c, r, m);
        case 206860: return b3280c(c, r, m);
        case 206876: return b3281c(c, r, m);
        case 206896: return b32830(c, r, m);
        case 206912: return b32840(c, r, m);
        case 206928: return b32850(c, r, m);
        case 206992: return b32890(c, r, m);
        case 207116: return b3290c(c, r, m);
        case 207164: return b3293c(c, r, m);
        case 207564: return b32acc(c, r, m);
        case 207640: return b32b18(c, r, m);
        case 207672: return b32b38(c, r, m);
        case 207676: return b32b3c(c, r, m);
        case 207748: { int n = 0; do { n += b32b84(c, r, m); } while (r[15] == 207748 && c.state.thumb() == false && !c.halted && n > 0 && n < 100000); return n; }
        case 207792: return b32bb0(c, r, m);
        case 207800: return b32bb8(c, r, m);
        case 207836: return b32bdc(c, r, m);
        case 211484: return b33a1c(c, r, m);
        case 211576: return b33a78(c, r, m);
        case 213736: return b342e8(c, r, m);
        case 213856: return b34360(c, r, m);
        case 213868: return b3436c(c, r, m);
        case 213876: return b34374(c, r, m);
        case 214024: return b34408(c, r, m);
        case 214100: return b34454(c, r, m);
        case 214108: return b3445c(c, r, m);
        case 214188: return b344ac(c, r, m);
        case 214216: return b344c8(c, r, m);
        case 214284: return b3450c(c, r, m);
        case 214296: return b34518(c, r, m);
        case 214316: return b3452c(c, r, m);
        case 214324: return b34534(c, r, m);
        case 214332: return b3453c(c, r, m);
        case 214492: return b345dc(c, r, m);
        case 214520: return b345f8(c, r, m);
        case 214744: return b346d8(c, r, m);
        case 214832: return b34730(c, r, m);
        case 214904: return b34778(c, r, m);
        case 214984: return b347c8(c, r, m);
        case 214996: return b347d4(c, r, m);
        case 215008: return b347e0(c, r, m);
        case 215028: return b347f4(c, r, m);
        case 215032: { int n = 0; do { n += b347f8(c, r, m); } while (r[15] == 215032 && c.state.thumb() == false && !c.halted && n > 0 && n < 100000); return n; }
        case 215056: return b34810(c, r, m);
        case 215088: { int n = 0; do { n += b34830(c, r, m); } while (r[15] == 215088 && c.state.thumb() == false && !c.halted && n > 0 && n < 100000); return n; }
        case 215116: { int n = 0; do { n += b3484c(c, r, m); } while (r[15] == 215116 && c.state.thumb() == false && !c.halted && n > 0 && n < 100000); return n; }
        case 215128: return b34858(c, r, m);
        case 215140: return b34864(c, r, m);
        case 215156: return b34874(c, r, m);
        case 215168: return b34880(c, r, m);
        case 215180: return b3488c(c, r, m);
        case 215192: return b34898(c, r, m);
        case 215204: return b348a4(c, r, m);
        case 215216: return b348b0(c, r, m);
        case 215236: return b348c4(c, r, m);
        case 215280: return b348f0(c, r, m);
        case 215316: return b34914(c, r, m);
        case 215328: return b34920(c, r, m);
        case 215396: return b34964(c, r, m);
        case 218192: return b35450(c, r, m);
        case 218204: return b3545c(c, r, m);
        case 218220: return b3546c(c, r, m);
        case 218472: return b35568(c, r, m);
        case 218492: return b3557c(c, r, m);
        case 218532: { int n = 0; do { n += b355a4(c, r, m); } while (r[15] == 218532 && c.state.thumb() == false && !c.halted && n > 0 && n < 100000); return n; }
        case 218540: return b355ac(c, r, m);
        case 218548: return b355b4(c, r, m);
        case 218652: return b3561c(c, r, m);
        case 218688: return b35640(c, r, m);
        case 218712: return b35658(c, r, m);
        case 218984: return b35768(c, r, m);
        case 218996: return b35774(c, r, m);
        case 219000: return b35778(c, r, m);
        case 219704: return b35a38(c, r, m);
        case 219720: return b35a48(c, r, m);
        case 219736: return b35a58(c, r, m);
        case 219760: return b35a70(c, r, m);
        case 219784: return b35a88(c, r, m);
        case 219812: return b35aa4(c, r, m);
        case 219848: return b35ac8(c, r, m);
        case 219852: return b35acc(c, r, m);
        case 226044: return b372fc(c, r, m);
        case 226056: return b37308(c, r, m);
        case 226068: return b37314(c, r, m);
        case 226080: return b37320(c, r, m);
        case 226104: return b37338(c, r, m);
        case 226120: return b37348(c, r, m);
        case 226216: return b373a8(c, r, m);
        case 227196: return b3777c(c, r, m);
        case 227208: return b37788(c, r, m);
        case 228336: return b37bf0(c, r, m);
        case 228744: return b37d88(c, r, m);
        case 228776: return b37da8(c, r, m);
        case 228888: return b37e18(c, r, m);
        case 228896: return b37e20(c, r, m);
        case 228916: return b37e34(c, r, m);
        case 229068: return b37ecc(c, r, m);
        case 229212: return b37f5c(c, r, m);
        case 229220: return b37f64(c, r, m);
        case 229252: return b37f84(c, r, m);
        case 229292: return b37fac(c, r, m);
        case 229296: return b37fb0(c, r, m);
        case 229396: return b38014(c, r, m);
        case 229404: return b3801c(c, r, m);
        case 229504: return b38080(c, r, m);
        case 229512: return b38088(c, r, m);
        case 229608: return b380e8(c, r, m);
        case 230720: return b38540(c, r, m);
        case 230760: return b38568(c, r, m);
        case 230772: return b38574(c, r, m);
        case 230784: return b38580(c, r, m);
        case 230800: return b38590(c, r, m);
        case 230816: return b385a0(c, r, m);
        case 232036: return b38a64(c, r, m);
        case 232044: return b38a6c(c, r, m);
        case 232052: return b38a74(c, r, m);
        case 232508: return b38c3c(c, r, m);
        case 232588: return b38c8c(c, r, m);
        case 232592: return b38c90(c, r, m);
        case 232604: return b38c9c(c, r, m);
        case 232636: return b38cbc(c, r, m);
        case 232684: return b38cec(c, r, m);
        case 232728: return b38d18(c, r, m);
        case 232764: return b38d3c(c, r, m);
        case 232784: return b38d50(c, r, m);
        case 232800: return b38d60(c, r, m);
        case 232836: return b38d84(c, r, m);
        case 232856: return b38d98(c, r, m);
        case 232872: return b38da8(c, r, m);
        case 232908: return b38dcc(c, r, m);
        case 232928: return b38de0(c, r, m);
        case 232944: return b38df0(c, r, m);
        case 232980: return b38e14(c, r, m);
        case 232988: return b38e1c(c, r, m);
        case 233008: return b38e30(c, r, m);
        case 233264: return b38f30(c, r, m);
        case 233272: return b38f38(c, r, m);
        case 233296: return b38f50(c, r, m);
        case 233300: return b38f54(c, r, m);
        case 233336: return b38f78(c, r, m);
        case 233340: return b38f7c(c, r, m);
        case 233376: return b38fa0(c, r, m);
        case 234360: return b39378(c, r, m);
        case 234460: return b393dc(c, r, m);
        case 235480: return b397d8(c, r, m);
        case 235540: return b39814(c, r, m);
        case 235576: return b39838(c, r, m);
        case 236828: return b39d1c(c, r, m);
        case 236912: return b39d70(c, r, m);
        case 236916: return b39d74(c, r, m);
        case 237244: return b39ebc(c, r, m);
        case 252852: return b3dbb4(c, r, m);
        case 252860: return b3dbbc(c, r, m);
        case 252900: return b3dbe4(c, r, m);
        case 253728: return b3df20(c, r, m);
        case 253736: return b3df28(c, r, m);
        case 253792: return b3df60(c, r, m);
        case 253960: return b3e008(c, r, m);
        case 253984: return b3e020(c, r, m);
        case 253996: return b3e02c(c, r, m);
        case 254008: return b3e038(c, r, m);
        case 254020: return b3e044(c, r, m);
        case 254032: return b3e050(c, r, m);
        case 254040: return b3e058(c, r, m);
        case 254188: return b3e0ec(c, r, m);
        case 254204: return b3e0fc(c, r, m);
        case 254584: return b3e278(c, r, m);
        case 254600: return b3e288(c, r, m);
        case 254608: return b3e290(c, r, m);
        case 254616: return b3e298(c, r, m);
        case 254632: return b3e2a8(c, r, m);
        case 254720: return b3e300(c, r, m);
        case 254756: return b3e324(c, r, m);
        case 255256: return b3e518(c, r, m);
        case 255284: { int n = 0; do { n += b3e534(c, r, m); } while (r[15] == 255284 && c.state.thumb() == false && !c.halted && n > 0 && n < 100000); return n; }
        case 255300: { int n = 0; do { n += b3e544(c, r, m); } while (r[15] == 255300 && c.state.thumb() == false && !c.halted && n > 0 && n < 100000); return n; }
        case 255312: { int n = 0; do { n += b3e550(c, r, m); } while (r[15] == 255312 && c.state.thumb() == false && !c.halted && n > 0 && n < 100000); return n; }
        case 255328: { int n = 0; do { n += b3e560(c, r, m); } while (r[15] == 255328 && c.state.thumb() == false && !c.halted && n > 0 && n < 100000); return n; }
        case 255340: return b3e56c(c, r, m);
        case 255432: return b3e5c8(c, r, m);
        case 255440: return b3e5d0(c, r, m);
        case 255476: return b3e5f4(c, r, m);
        case 255808: return b3e740(c, r, m);
        case 255824: return b3e750(c, r, m);
        case 255864: return b3e778(c, r, m);
        }
        return 0;
    }
    private static int b31f7c(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[8] = r[0];
        r[2] = r[0];
        { int a = r[13] + 32; int n = r[13] + 32; r[0] = m.ldr(a); }
        r[1] = 0;
        { r[14] = 204688; r[15] = 8064; }
        return 5;
    }
    private static int b31f90(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[13] + 40; int n = r[13] + 40; m.write32(a, r[0]); }
        { int a = r[13] + 116; int n = r[13] + 116; r[0] = m.ldr(a); }
        { r[14] = 204700; r[15] = 227196; }
        return 3;
    }
    private static int b31f9c(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[4] = r[0];
        { int a = r[13] + 120; int n = r[13] + 120; r[0] = m.ldr(a); }
        { r[14] = 204712; r[15] = 227196; }
        return 3;
    }
    private static int b31fa8(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[6] = r[0];
        { int a = r[13] + 100; int n = r[13] + 100; r[0] = m.ldr(a); }
        { int a = r[13] + 88; int n = r[13] + 88; r[1] = m.ldr(a); }
        { int a = r[13] + 4; int n = r[13] + 4; m.write32(a, r[0]); }
        r[0] = r[1] * r[7];
        { int a = r[13] + 20; int n = r[13] + 20; m.write32(a, r[0]); }
        r[0] = r[0] - 1;
        { int a = r[13] + 24; int n = r[13] + 24; m.write32(a, r[0]); }
        r[0] = (r[0] << 8);
        { int a = r[13] + 28; int n = r[13] + 28; m.write32(a, r[0]); }
        r[0] = (r[1] << 8);
        { int a = r[13] + 16; int n = r[13] + 16; m.write32(a, r[0]); }
        { r[15] = 205420; }
        return 13;
    }
    private static int b31fdc(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[13] + 108; int n = r[13] + 108; r[1] = m.ldr(a); }
        c.sub(r[6], r[1]);
        r[15] = 204776; if (((c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) { r[15] = 204788; }
        return 3;
    }
    private static int b31fe8(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[13] + 112; int n = r[13] + 112; r[1] = m.ldr(a); }
        c.sub(r[4], r[1]);
        r[15] = 204788; if (((c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) { r[15] = 204896; }
        return 3;
    }
    private static int b31ff4(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[13] + 4; int n = r[13] + 4; r[0] = m.ldr(a); }
        { int a = r[13] + 100; int n = r[13] + 100; r[1] = m.ldr(a); }
        { int a = r[13] + 80; int n = r[13] + 80; r[3] = m.ldr(a); }
        r[0] = r[0] - r[1];
        r[0] = r[3] * r[0];
        r[1] = 0;
        r[2] = ~2016;
        { int a = r[13] + 80; int n = r[13] + 80; r[3] = m.ldr(a); }
        c.sub(r[1], r[3]);
        if (((c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) r[3] = r[10] + (r[0] << 1);
        if (((c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) { int a = r[3] + 0; int n = r[3] + 0; m.write16(a, r[2]); }
        if (((c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) r[0] = r[0] + 1;
        if (((c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) r[1] = r[1] + 1;
        r[15] = 204844; if (((c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) { r[15] = 204816; }
        return 14;
    }
    private static int b32010(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[13] + 80; int n = r[13] + 80; r[3] = m.ldr(a); }
        c.sub(r[1], r[3]);
        if (((c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) r[3] = r[10] + (r[0] << 1);
        if (((c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) { int a = r[3] + 0; int n = r[3] + 0; m.write16(a, r[2]); }
        if (((c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) r[0] = r[0] + 1;
        if (((c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) r[1] = r[1] + 1;
        r[15] = 204844; if (((c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) { r[15] = 204816; }
        return 7;
    }
    private static int b3202c(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[13] + 140; int n = r[13] + 140; r[0] = m.ldr(a); }
        c.sub(r[0], 0);
        r[15] = 204856; if (((c.state.cpsr & 0x40000000) != 0)) { r[15] = 205408; }
        return 3;
    }
    private static int b32060(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[13] + 4; int n = r[13] + 4; r[0] = m.ldr(a); }
        { int a = r[13] + 100; int n = r[13] + 100; r[1] = m.ldr(a); }
        { int a = r[13] + 80; int n = r[13] + 80; r[3] = m.ldr(a); }
        r[2] = r[0] - r[1];
        { int a = r[13] + 108; int n = r[13] + 108; r[1] = m.ldr(a); }
        r[0] = r[3] * r[2];
        r[1] = r[4] - r[1];
        { int a = r[13] + 12; int n = r[13] + 12; m.write32(a, r[1]); }
        r[1] = r[1] - 1;
        r[3] = ~2016;
        r[7] = r[0];
        c.sub(r[1], 0);
        if (((c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) r[12] = r[10] + (r[0] << 1);
        if (((c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) { int a = r[12] + 0; int n = r[12] + 0; m.write16(a, r[3]); }
        if (((c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) r[0] = r[0] + 1;
        if (((c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) r[1] = r[1] - 1;
        r[15] = 204964; if (((c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) { r[15] = 204940; }
        return 17;
    }
    private static int b3208c(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        c.sub(r[1], 0);
        if (((c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) r[12] = r[10] + (r[0] << 1);
        if (((c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) { int a = r[12] + 0; int n = r[12] + 0; m.write16(a, r[3]); }
        if (((c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) r[0] = r[0] + 1;
        if (((c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) r[1] = r[1] - 1;
        r[15] = 204964; if (((c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) { r[15] = 204940; }
        return 6;
    }
    private static int b320a4(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[13] + 80; int n = r[13] + 80; r[0] = m.ldr(a); }
        r[1] = r[0] * r[2] + r[0];
        r[0] = r[1] - 1;
        { int a = r[13] + 112; int n = r[13] + 112; r[1] = m.ldr(a); }
        r[1] = r[1] - r[6];
        { r[15] = 205000; }
        return 6;
    }
    private static int b320bc(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[2] = r[10] + (r[0] << 1);
        { int a = r[2] + 0; int n = r[2] + 0; m.write16(a, r[3]); }
        r[0] = r[0] - 1;
        r[1] = c.sub(r[1], 1);
        r[15] = 205008; if ((c.state.cpsr >= 0)) { r[15] = 204988; }
        return 5;
    }
    private static int b320c8(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[1] = c.sub(r[1], 1);
        r[15] = 205008; if ((c.state.cpsr >= 0)) { r[15] = 204988; }
        return 2;
    }
    private static int b320d0(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        c.sub(r[4], r[6]);
        r[15] = 205016; if (((c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) { r[15] = 205220; }
        return 2;
    }
    private static int b320d8(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[11] = 0;
        { int a = r[13] + 8; int n = r[13] + 8; m.write32(a, r[11]); }
        r[0] = r[6] - r[4];
        { int a = r[13] + 16; int n = r[13] + 16; r[1] = m.ldr(a); }
        { r[14] = 205036; r[15] = 297144; }
        return 5;
    }
    private static int b320ec(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[13] + 108; int n = r[13] + 108; r[1] = m.ldr(a); }
        { int a = 205048 + 2124; int n = 205048 + 2124; r[12] = m.ldr(a); }
        c.sub(r[4], r[1]);
        if (((c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) { int a = r[13] + 12; int n = r[13] + 12; r[1] = m.ldr(a); }
        if (((c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) r[7] = r[1] + r[7];
        if (((c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) { int a = r[13] + 108; int n = r[13] + 108; r[1] = m.ldr(a); }
        if (((c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) r[1] = r[1] - r[4];
        if (((c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) r[11] = r[0] * r[1];
        { int a = r[13] + 112; int n = r[13] + 112; r[1] = m.ldr(a); }
        if (((c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) { int a = r[13] + 108; int n = r[13] + 108; r[4] = m.ldr(a); }
        c.sub(r[6], r[1]);
        { int a = r[13] + 44; int n = r[13] + 44; r[1] = m.ldr(a); }
        if ((((c.state.cpsr & 0x40000000) == 0) && (c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) { int a = r[13] + 112; int n = r[13] + 112; r[6] = m.ldr(a); }
        { int a = r[1] + (r[5] << 0); int n = r[1] + (r[5] << 0); r[1] = m.read8(a); }
        { int a = r[13] + 32; int n = r[13] + 32; r[3] = m.ldr(a); }
        { int a = r[3] + 280; int n = r[3] + 280; r[2] = m.ldr(a); }
        c.sub(r[2], r[1]);
        if (((c.state.cpsr & 0x40000000) == 0)) { int a = r[13] + 40; int n = r[13] + 40; r[3] = m.ldr(a); }
        if (((c.state.cpsr & 0x40000000) == 0)) r[1] = r[3] + (r[1] << 1);
        if (((c.state.cpsr & 0x40000000) == 0)) { int a = r[1] + 0; int n = r[1] + 0; r[1] = (short) m.read16(a); }
        if (((c.state.cpsr & 0x40000000) != 0)) { int a = 205124 + 2048; int n = 205124 + 2048; r[1] = m.ldr(a); }
        { r[15] = 205212; }
        return 22;
    }
    private static int b32144(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[13] + 8; int n = r[13] + 8; r[3] = m.ldr(a); }
        r[2] = (r[11] >> 8);
        c.sub(r[3], r[2]);
        r[15] = 205140; if (((c.state.cpsr & 0x40000000) != 0)) { r[15] = 205192; }
        return 4;
    }
    private static int b32154(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[13] + 8; int n = r[13] + 8; r[3] = m.ldr(a); }
        r[1] = r[2] - r[3];
        r[5] = r[1] + r[5];
        { int a = r[13] + 44; int n = r[13] + 44; r[1] = m.ldr(a); }
        { int a = r[1] + (r[5] << 0); int n = r[1] + (r[5] << 0); r[1] = m.read8(a); }
        { int a = r[13] + 32; int n = r[13] + 32; r[3] = m.ldr(a); }
        { int a = r[3] + 280; int n = r[3] + 280; r[3] = m.ldr(a); }
        c.sub(r[3], r[1]);
        if (((c.state.cpsr & 0x40000000) == 0)) { int a = r[13] + 40; int n = r[13] + 40; r[3] = m.ldr(a); }
        if (((c.state.cpsr & 0x40000000) == 0)) r[1] = r[3] + (r[1] << 1);
        if (((c.state.cpsr & 0x40000000) == 0)) { int a = r[1] + 0; int n = r[1] + 0; r[1] = (short) m.read16(a); }
        { int a = r[13] + 8; int n = r[13] + 8; m.write32(a, r[2]); }
        if (((c.state.cpsr & 0x40000000) != 0)) r[1] = r[12];
        r[2] = r[10] + (r[7] << 1);
        { int a = r[2] + 0; int n = r[2] + 0; m.write16(a, r[1]); }
        r[7] = r[7] + 1;
        r[11] = r[11] + r[0];
        r[4] = r[4] + 1;
        c.sub(r[4], r[6]);
        r[15] = 205220; if (((c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) { r[15] = 205124; }
        return 20;
    }
    private static int b32188(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[2] = r[10] + (r[7] << 1);
        { int a = r[2] + 0; int n = r[2] + 0; m.write16(a, r[1]); }
        r[7] = r[7] + 1;
        r[11] = r[11] + r[0];
        r[4] = r[4] + 1;
        c.sub(r[4], r[6]);
        r[15] = 205220; if (((c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) { r[15] = 205124; }
        return 7;
    }
    private static int b3219c(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        c.sub(r[4], r[6]);
        r[15] = 205220; if (((c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) { r[15] = 205124; }
        return 2;
    }
    private static int b321a4(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[13] + 116; int n = r[13] + 116; r[0] = m.ldr(a); }
        { int a = r[13] + 128; int n = r[13] + 128; r[1] = m.ldr(a); }
        r[0] = r[0] + r[1];
        { int a = r[13] + 116; int n = r[13] + 116; m.write32(a, r[0]); }
        { int a = r[13] + 120; int n = r[13] + 120; r[0] = m.ldr(a); }
        { int a = r[13] + 132; int n = r[13] + 132; r[1] = m.ldr(a); }
        r[0] = r[0] + r[1];
        { int a = r[13] + 120; int n = r[13] + 120; m.write32(a, r[0]); }
        { int a = r[13] + 96; int n = r[13] + 96; r[0] = m.ldr(a); }
        { int a = r[13] + 124; int n = r[13] + 124; r[1] = m.ldr(a); }
        r[0] = r[0] + r[1];
        { int a = r[13] + 96; int n = r[13] + 96; m.write32(a, r[0]); }
        { int a = r[13] + 116; int n = r[13] + 116; r[0] = m.ldr(a); }
        r[4] = (r[0] >> 8);
        { int a = r[13] + 120; int n = r[13] + 120; r[0] = m.ldr(a); }
        r[6] = (r[0] >> 8);
        { int a = r[13] + 96; int n = r[13] + 96; r[0] = m.ldr(a); }
        r[1] = (r[0] >> 8);
        { int a = r[13] + 88; int n = r[13] + 88; r[0] = m.ldr(a); }
        r[5] = r[0] * r[1];
        c.sub(r[5], 0);
        if (((c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) r[5] = 0;
        if (((c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) r[0] = 0;
        r[15] = 205316; if (((c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) { r[15] = 205336; }
        return 24;
    }
    private static int b32204(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[13] + 20; int n = r[13] + 20; r[0] = m.ldr(a); }
        c.sub(r[0], r[5]);
        r[15] = 205328; if ((((c.state.cpsr & 0x40000000) == 0) && (c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) { r[15] = 205340; }
        return 3;
    }
    private static int b32210(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[13] + 28; int n = r[13] + 28; r[0] = m.ldr(a); }
        { int a = r[13] + 24; int n = r[13] + 24; r[5] = m.ldr(a); }
        { int a = r[13] + 96; int n = r[13] + 96; m.write32(a, r[0]); }
        { int a = r[13] + 140; int n = r[13] + 140; r[0] = m.ldr(a); }
        c.sub(r[0], 0);
        r[15] = 205352; if (((c.state.cpsr & 0x40000000) != 0)) { r[15] = 205408; }
        return 6;
    }
    private static int b32218(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[13] + 96; int n = r[13] + 96; m.write32(a, r[0]); }
        { int a = r[13] + 140; int n = r[13] + 140; r[0] = m.ldr(a); }
        c.sub(r[0], 0);
        r[15] = 205352; if (((c.state.cpsr & 0x40000000) != 0)) { r[15] = 205408; }
        return 4;
    }
    private static int b3221c(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[13] + 140; int n = r[13] + 140; r[0] = m.ldr(a); }
        c.sub(r[0], 0);
        r[15] = 205352; if (((c.state.cpsr & 0x40000000) != 0)) { r[15] = 205408; }
        return 3;
    }
    private static int b32260(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[13] + 4; int n = r[13] + 4; r[0] = m.ldr(a); }
        r[0] = r[0] + 1;
        { int a = r[13] + 4; int n = r[13] + 4; m.write32(a, r[0]); }
        { int a = r[13] + 4; int n = r[13] + 4; r[0] = m.ldr(a); }
        { int a = r[13] + 104; int n = r[13] + 104; r[1] = m.ldr(a); }
        c.sub(r[0], r[1]);
        r[15] = 205436; if (((c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) { r[15] = 204764; }
        return 7;
    }
    private static int b3226c(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[13] + 4; int n = r[13] + 4; r[0] = m.ldr(a); }
        { int a = r[13] + 104; int n = r[13] + 104; r[1] = m.ldr(a); }
        c.sub(r[0], r[1]);
        r[15] = 205436; if (((c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) { r[15] = 204764; }
        return 4;
    }
    private static int b3227c(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[13] + 96; int n = r[13] + 96; r[0] = m.ldr(a); }
        r[13] = r[13] + 48;
        r[15] = 205448; { int b = r[13]; int a = b + 0; r[4] = m.read32(a + 0); r[5] = m.read32(a + 4); r[6] = m.read32(a + 8); r[7] = m.read32(a + 12); r[8] = m.read32(a + 16); r[10] = m.read32(a + 20); r[11] = m.read32(a + 24); int t = m.read32(a + 28); r[13] = b + 32; c.state.branchExchange(t); }
        return 3;
    }
    private static int b32288(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int b = r[13]; int a = b - 48; m.write32(a + 0, r[0]); m.write32(a + 4, r[1]); m.write32(a + 8, r[2]); m.write32(a + 12, r[3]); m.write32(a + 16, r[4]); m.write32(a + 20, r[5]); m.write32(a + 24, r[6]); m.write32(a + 28, r[7]); m.write32(a + 32, r[8]); m.write32(a + 36, r[10]); m.write32(a + 40, r[11]); m.write32(a + 44, r[14]); r[13] = b - 48; }
        r[13] = r[13] - 208;
        r[11] = r[0];
        r[0] = ~0;
        { int a = r[13] + 180; int n = r[13] + 180; m.write32(a, r[0]); }
        r[0] = 0;
        { int a = r[13] + 264; int n = r[13] + 264; r[10] = m.ldr(a); }
        { int a = r[13] + 168; int n = r[13] + 168; m.write32(a, r[0]); }
        { int a = r[13] + 176; int n = r[13] + 176; m.write32(a, r[0]); }
        { int a = r[13] + 172; int n = r[13] + 172; m.write32(a, r[0]); }
        r[0] = 240;
        { int a = r[13] + 260; int n = r[13] + 260; r[7] = m.ldr(a); }
        { int a = r[13] + 164; int n = r[13] + 164; m.write32(a, r[0]); }
        r[0] = 320;
        { int a = r[13] + 160; int n = r[13] + 160; m.write32(a, r[0]); }
        { int a = r[13] + 284; int n = r[13] + 284; r[0] = m.ldr(a); }
        { int a = r[13] + 280; int n = r[13] + 280; r[5] = m.ldr(a); }
        r[8] = 0;
        r[0] = c.sub(r[5], r[0]);
        if (((c.state.cpsr & 0x40000000) == 0)) r[0] = 1;
        { int a = r[13] + 116; int n = r[13] + 116; m.write32(a, r[0]); }
        r[0] = 0;
        { int a = r[13] + 136; int n = r[13] + 136; m.write32(a, r[8]); }
        { int a = r[13] + 104; int n = r[13] + 104; m.write32(a, r[0]); }
        { int a = r[13] + 256; int n = r[13] + 256; r[0] = m.ldr(a); }
        r[4] = r[3];
        c.sub(r[0], r[4]);
        r[6] = r[2];
        r[15] = 205564; if ((((c.state.cpsr & 0x40000000) != 0) || (c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) { r[15] = 207164; }
        return 29;
    }
    private static int b322fc(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[13] + 272; int n = r[13] + 272; r[0] = m.ldr(a); }
        c.sub(r[0], r[7]);
        if (((c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) { int a = r[13] + 268; int n = r[13] + 268; r[0] = m.ldr(a); }
        if (((c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) c.sub(r[0], r[10]);
        if (((c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) { int a = r[13] + 256; int n = r[13] + 256; r[0] = m.ldr(a); }
        if (((c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) c.sub(r[0], 0);
        r[15] = 205592; if ((((c.state.cpsr & 0x40000000) != 0) || (c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) { r[15] = 207164; }
        return 7;
    }
    private static int b32318(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        c.sub(r[4], 320);
        r[15] = 205600; if (((c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) { r[15] = 207164; }
        return 2;
    }
    private static int b32320(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[1] = r[5];
        r[0] = r[11];
        { r[14] = 205612; r[15] = 27668; }
        return 3;
    }
    private static int b3232c(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[13] + 256; int n = r[13] + 256; r[1] = m.ldr(a); }
        { int a = r[13] + 116; int n = r[13] + 116; r[0] = m.ldr(a); }
        r[1] = r[1] - r[4];
        { int a = r[13] + 204; int n = r[13] + 204; m.write32(a, r[1]); }
        c.sub(r[0], 0);
        r[15] = 205636; if (((c.state.cpsr & 0x40000000) != 0)) { r[15] = 205668; }
        return 6;
    }
    private static int b32364(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[0] = r[11];
        { r[14] = 205676; r[15] = 8056; }
        return 2;
    }
    private static int b3236c(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[13] + 156; int n = r[13] + 156; m.write32(a, r[0]); }
        r[0] = r[11];
        r[1] = r[6];
        { r[14] = 205692; r[15] = 14360; }
        return 4;
    }
    private static int b3237c(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[13] + 152; int n = r[13] + 152; m.write32(a, r[0]); }
        r[0] = r[11];
        r[1] = r[6];
        { r[14] = 205708; r[15] = 14304; }
        return 4;
    }
    private static int b3238c(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[2] = (r[0] << 8);
        { int a = r[13] + 204; int n = r[13] + 204; r[5] = m.ldr(a); }
        { int a = r[13] + 148; int n = r[13] + 148; m.write32(a, r[0]); }
        r[0] = r[5];
        { int a = r[13] + 144; int n = r[13] + 144; m.write32(a, r[2]); }
        r[1] = r[2];
        { r[14] = 205736; r[15] = 297144; }
        return 7;
    }
    private static int b323a8(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[13] + 140; int n = r[13] + 140; m.write32(a, r[0]); }
        r[0] = r[10] - r[7];
        { int a = r[13] + 200; int n = r[13] + 200; m.write32(a, r[0]); }
        r[1] = (r[0] << 8);
        r[0] = r[5];
        { r[14] = 205760; r[15] = 297144; }
        return 6;
    }
    private static int b323c0(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[13] + 132; int n = r[13] + 132; m.write32(a, r[0]); }
        { int a = r[13] + 268; int n = r[13] + 268; r[0] = m.ldr(a); }
        { int a = r[13] + 272; int n = r[13] + 272; r[1] = m.ldr(a); }
        r[0] = r[0] - r[1];
        r[1] = (r[0] << 8);
        r[0] = r[5];
        { r[14] = 205788; r[15] = 297144; }
        return 7;
    }
    private static int b323dc(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        c.sub(r[10], r[7]);
        { int a = r[13] + 128; int n = r[13] + 128; m.write32(a, r[0]); }
        r[15] = 205800; if (((c.state.cpsr & 0x40000000) != 0)) { r[15] = 205820; }
        return 3;
    }
    private static int b323e8(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[13] + 200; int n = r[13] + 200; r[0] = m.ldr(a); }
        { r[14] = 205808; r[15] = 227208; }
        return 2;
    }
    private static int b323f0(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[1] = (r[5] << 8);
        { r[14] = 205816; r[15] = 297144; }
        return 2;
    }
    private static int b323f8(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[13] + 136; int n = r[13] + 136; m.write32(a, r[0]); }
        { int a = r[13] + 272; int n = r[13] + 272; r[1] = m.ldr(a); }
        r[0] = (r[7] << 8);
        r[1] = (r[1] << 8);
        { int a = r[13] + 120; int n = r[13] + 120; m.write32(a, r[1]); }
        c.sub(r[4], 0);
        r[15] = 205844; if (((c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) { r[15] = 205924; }
        return 7;
    }
    private static int b323fc(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[13] + 272; int n = r[13] + 272; r[1] = m.ldr(a); }
        r[0] = (r[7] << 8);
        r[1] = (r[1] << 8);
        { int a = r[13] + 120; int n = r[13] + 120; m.write32(a, r[1]); }
        c.sub(r[4], 0);
        r[15] = 205844; if (((c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) { r[15] = 205924; }
        return 6;
    }
    private static int b32464(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[0] = r[8];
        { r[14] = 205932; r[15] = 227196; }
        return 2;
    }
    private static int b3246c(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        c.sub(r[0], 0);
        r[15] = 205940; if (((c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) { r[15] = 207164; }
        return 2;
    }
    private static int b32474(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[13] + 148; int n = r[13] + 148; r[1] = m.ldr(a); }
        c.sub(r[0], r[1]);
        r[15] = 205952; if (((c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) { r[15] = 207164; }
        return 3;
    }
    private static int b32480(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        c.sub(r[5], 0);
        r[15] = 205960; if ((((c.state.cpsr & 0x40000000) != 0) || (c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) { r[15] = 207164; }
        return 2;
    }
    private static int b32488(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[13] + 256; int n = r[13] + 256; r[0] = m.ldr(a); }
        c.sub(r[0], 320);
        r[15] = 205972; if ((((c.state.cpsr & 0x40000000) != 0) || (c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) { r[15] = 206044; }
        return 3;
    }
    private static int b324dc(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        c.sub(r[7], 240);
        r[15] = 206052; if (((c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) { r[15] = 206124; }
        return 2;
    }
    private static int b3252c(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        c.sub(r[10], 240);
        r[15] = 206132; if (((c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) { r[15] = 206188; }
        return 2;
    }
    private static int b3256c(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        c.sub(r[5], 0);
        r[15] = 206196; if ((((c.state.cpsr & 0x40000000) != 0) || (c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) { r[15] = 207164; }
        return 2;
    }
    private static int b32574(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        c.sub(r[7], r[10]);
        if (((c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) r[1] = r[10];
        if (((c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) r[1] = r[7];
        c.sub(r[1], 0);
        { int a = r[13] + 268; int n = r[13] + 268; r[0] = m.ldr(a); }
        { int a = r[13] + 272; int n = r[13] + 272; r[2] = m.ldr(a); }
        if (((c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) { int a = r[13] + 172; int n = r[13] + 172; r[1] = m.ldr(a); }
        c.sub(r[0], r[2]);
        if ((((c.state.cpsr & 0x40000000) != 0) || (c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) { int a = r[13] + 272; int n = r[13] + 272; r[0] = m.ldr(a); }
        if ((((c.state.cpsr & 0x40000000) == 0) && (c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) { int a = r[13] + 268; int n = r[13] + 268; r[0] = m.ldr(a); }
        c.sub(r[0], 240);
        if ((((c.state.cpsr & 0x40000000) == 0) && (c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) { int a = r[13] + 164; int n = r[13] + 164; r[0] = m.ldr(a); }
        r[0] = r[0] - r[1];
        { int a = r[13] + 96; int n = r[13] + 96; m.write32(a, r[0]); }
        c.sub(r[0], 0);
        r[15] = 206260; if ((((c.state.cpsr & 0x40000000) != 0) || (c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) { r[15] = 207164; }
        return 16;
    }
    private static int b325b4(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[0] = 0;
        { r[14] = 206268; r[15] = 7852; }
        return 2;
    }
    private static int b325bc(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[13] + 112; int n = r[13] + 112; m.write32(a, r[0]); }
        r[0] = r[11];
        { r[14] = 206280; r[15] = 31804; }
        return 3;
    }
    private static int b325c8(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        c.sub(r[0], 0);
        r[15] = 206288; if (((c.state.cpsr & 0x40000000) != 0)) { r[15] = 206312; }
        return 2;
    }
    private static int b325d0(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[1] = r[6];
        r[0] = r[11];
        { r[14] = 206300; r[15] = 31792; }
        return 3;
    }
    private static int b325dc(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        c.sub(r[0], 0);
        if (((c.state.cpsr & 0x40000000) == 0)) r[0] = 1;
        r[15] = 206312; if (((c.state.cpsr & 0x40000000) == 0)) { r[15] = 206316; }
        return 3;
    }
    private static int b325ec(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[13] + 100; int n = r[13] + 100; m.write32(a, r[0]); }
        r[0] = r[11];
        r[1] = 0;
        { int a = r[13] + 156; int n = r[13] + 156; r[2] = m.ldr(a); }
        { r[14] = 206336; r[15] = 8064; }
        return 5;
    }
    private static int b32600(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[13] + 108; int n = r[13] + 108; m.write32(a, r[0]); }
        { int a = r[13] + 100; int n = r[13] + 100; r[0] = m.ldr(a); }
        r[1] = r[6];
        c.sub(r[0], 0);
        r[0] = r[11];
        r[15] = 206360; if (((c.state.cpsr & 0x40000000) != 0)) { r[15] = 206372; }
        return 6;
    }
    private static int b32618(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { r[14] = 206364; r[15] = 31792; }
        return 1;
    }
    private static int b3261c(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[13] + 104; int n = r[13] + 104; m.write32(a, r[0]); }
        { r[15] = 206376; }
        return 2;
    }
    private static int b32628(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[13] + 96; int n = r[13] + 96; r[0] = m.ldr(a); }
        { int a = 206388 + 788; int n = 206388 + 788; r[1] = m.ldr(a); }
        { r[14] = 206388; r[15] = 297144; }
        return 3;
    }
    private static int b32634(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[6] = r[0];
        { int a = r[13] + 256; int n = r[13] + 256; r[0] = m.ldr(a); }
        r[1] = r[0] - r[4];
        r[0] = r[6];
        { r[14] = 206408; r[15] = 297144; }
        return 5;
    }
    private static int b32648(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[13] + 64; int n = r[13] + 64; m.write32(a, r[0]); }
        { int a = r[13] + 272; int n = r[13] + 272; r[0] = m.ldr(a); }
        { int a = r[13] + 92; int n = r[13] + 92; m.write32(a, r[7]); }
        { int a = r[13] + 80; int n = r[13] + 80; m.write32(a, r[0]); }
        r[0] = 0;
        { int a = r[13] + 72; int n = r[13] + 72; m.write32(a, r[0]); }
        { int a = r[13] + 268; int n = r[13] + 268; r[0] = m.ldr(a); }
        { int a = r[13] + 272; int n = r[13] + 272; r[1] = m.ldr(a); }
        r[0] = r[0] - r[1];
        r[0] = r[6] * r[0];
        { int a = r[13] + 196; int n = r[13] + 196; m.write32(a, r[0]); }
        r[0] = r[10] - r[7];
        r[1] = r[6] * r[0];
        { int a = r[13] + 192; int n = r[13] + 192; m.write32(a, r[1]); }
        { r[15] = 206860; }
        return 15;
    }
    private static int b3280c(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[13] + 64; int n = r[13] + 64; r[0] = m.ldr(a); }
        { int a = r[13] + 72; int n = r[13] + 72; r[12] = m.ldr(a); }
        c.sub(r[12], r[0]);
        r[15] = 206876; if (((c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) { r[15] = 206468; }
        return 4;
    }
    private static int b3281c(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[13] + 64; int n = r[13] + 64; r[1] = m.ldr(a); }
        r[0] = r[1] * r[6];
        r[5] = r[5] - r[0];
        c.sub(r[5], 0);
        r[15] = 206896; if ((((c.state.cpsr & 0x40000000) != 0) || (c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) { r[15] = 207164; }
        return 5;
    }
    private static int b32830(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[1] = r[10];
        { int a = r[13] + 268; int n = r[13] + 268; r[10] = m.ldr(a); }
        { int a = r[13] + 92; int n = r[13] + 92; r[0] = m.ldr(a); }
        { r[14] = 206912; r[15] = 226044; }
        return 4;
    }
    private static int b32840(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[7] = r[0];
        r[0] = r[10];
        { int a = r[13] + 80; int n = r[13] + 80; r[1] = m.ldr(a); }
        { r[14] = 206928; r[15] = 226056; }
        return 4;
    }
    private static int b32850(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[12] = r[0];
        { int a = r[13] + 172; int n = r[13] + 172; r[0] = m.ldr(a); }
        c.sub(r[7], r[0]);
        { int a = r[13] + 164; int n = r[13] + 164; r[0] = m.ldr(a); }
        if (((c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) { int a = r[13] + 172; int n = r[13] + 172; r[7] = m.ldr(a); }
        c.sub(r[12], r[0]);
        { int a = r[13] + 92; int n = r[13] + 92; r[0] = m.ldr(a); }
        if ((((c.state.cpsr & 0x40000000) == 0) && (c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) { int a = r[13] + 164; int n = r[13] + 164; r[12] = m.ldr(a); }
        r[0] = (r[0] << 8);
        { int a = r[13] + 124; int n = r[13] + 124; m.write32(a, r[0]); }
        { int a = r[13] + 80; int n = r[13] + 80; r[0] = m.ldr(a); }
        r[10] = r[12] - r[7];
        r[14] = (r[0] << 8);
        { int a = r[13] + 104; int n = r[13] + 104; r[0] = m.ldr(a); }
        c.sub(r[0], 0);
        r[15] = 206992; if (((c.state.cpsr & 0x40000000) != 0)) { r[15] = 207116; }
        return 16;
    }
    private static int b32890(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[13] + 176; int n = r[13] + 176; r[3] = m.ldr(a); }
        { int a = r[13] + 128; int n = r[13] + 128; r[1] = m.ldr(a); }
        { int a = r[13] + 180; int n = r[13] + 180; r[2] = m.ldr(a); }
        { int a = r[13] + 132; int n = r[13] + 132; r[0] = m.ldr(a); }
        { int a = r[13] + 60; int n = r[13] + 60; m.write32(a, r[3]); }
        { int a = r[13] + 52; int n = r[13] + 52; m.write32(a, r[1]); }
        { int a = r[13] + 124; int n = r[13] + 124; r[1] = m.ldr(a); }
        { int a = r[13] + 32; int n = r[13] + 32; m.write32(a, r[12]); }
        { int a = r[13] + 48; int n = r[13] + 48; m.write32(a, r[0]); }
        { int a = r[13] + 64; int n = r[13] + 64; r[0] = m.ldr(a); }
        { int a = r[13] + 36; int n = r[13] + 36; m.write32(a, r[1]); }
        { int a = r[13] + 140; int n = r[13] + 140; r[3] = m.ldr(a); }
        r[1] = r[0] * r[6] + r[4];
        { int a = r[13] + 56; int n = r[13] + 56; m.write32(a, r[2]); }
        { int a = r[13] + 256; int n = r[13] + 256; r[2] = m.ldr(a); }
        r[0] = r[13] + 20;
        { int a = r[13] + 40; int n = r[13] + 40; m.write32(a, r[14]); }
        { int a = r[13] + 44; int n = r[13] + 44; m.write32(a, r[3]); }
        { int b = r[0]; int a = b + 0; m.write32(a + 0, r[1]); m.write32(a + 4, r[2]); m.write32(a + 8, r[7]); }
        { int a = r[13] + 152; int n = r[13] + 152; r[2] = m.ldr(a); }
        { int a = r[13] + 148; int n = r[13] + 148; r[3] = m.ldr(a); }
        { int a = r[13] + 8; int n = r[13] + 8; m.write32(a, r[2]); }
        { int a = r[13] + 12; int n = r[13] + 12; m.write32(a, r[3]); }
        { int a = r[13] + 16; int n = r[13] + 16; m.write32(a, r[8]); }
        { int a = r[13] + 112; int n = r[13] + 112; r[1] = m.ldr(a); }
        { int a = r[13] + 108; int n = r[13] + 108; r[2] = m.ldr(a); }
        { int a = r[13] + 104; int n = r[13] + 104; r[3] = m.ldr(a); }
        { int a = r[13] + 4; int n = r[13] + 4; m.write32(a, r[5]); }
        { int a = r[13] + 0; int n = r[13] + 0; m.write32(a, r[10]); }
        r[0] = r[11];
        { r[14] = 207116; r[15] = 204628; }
        return 31;
    }
    private static int b3290c(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[13] + 64; int n = r[13] + 64; r[12] = m.ldr(a); }
        r[3] = 1;
        { int a = r[13] + 16; int n = r[13] + 16; m.write32(a, r[3]); }
        r[0] = r[12] * r[6] + r[4];
        r[3] = r[10];
        { int b = r[13]; int a = b + 4; m.write32(a + 0, r[0]); m.write32(a + 4, r[10]); }
        { int a = r[13] + 12; int n = r[13] + 12; m.write32(a, r[5]); }
        { int a = r[13] + 0; int n = r[13] + 0; m.write32(a, r[7]); }
        { int a = r[13] + 212; int n = r[13] + 212; r[0] = m.ldr(a); }
        { int a = r[13] + 112; int n = r[13] + 112; r[1] = m.ldr(a); }
        r[2] = 0;
        { r[14] = 207164; r[15] = 229512; }
        return 12;
    }
    private static int b3293c(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[13] = r[13] + 224;
        r[15] = 207172; { int b = r[13]; int a = b + 0; r[4] = m.read32(a + 0); r[5] = m.read32(a + 4); r[6] = m.read32(a + 8); r[7] = m.read32(a + 12); r[8] = m.read32(a + 16); r[10] = m.read32(a + 20); r[11] = m.read32(a + 24); int t = m.read32(a + 28); r[13] = b + 32; c.state.branchExchange(t); }
        return 2;
    }
    private static int b32acc(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[13] + 100; int n = r[13] + 100; r[1] = m.ldr(a); }
        { int a = r[13] + 80; int n = r[13] + 80; r[12] = m.ldr(a); }
        c.sub(r[1], 0);
        if (((c.state.cpsr & 0x40000000) == 0)) { int a = r[13] + 28; int n = r[13] + 28; r[1] = m.ldr(a); }
        if (((c.state.cpsr & 0x40000000) != 0)) r[5] = (r[6] >> 8);
        if (((c.state.cpsr & 0x40000000) == 0)) r[5] = r[1] - (r[6] >> 8);
        { int a = r[13] + 96; int n = r[13] + 96; r[1] = m.ldr(a); }
        { int a = r[13] + 20; int n = r[13] + 20; m.write32(a, r[0]); }
        c.sub(r[1], 0);
        if (((c.state.cpsr & 0x40000000) != 0)) { int a = r[13] + 72; int n = r[13] + 72; r[1] = m.ldr(a); }
        if (((c.state.cpsr & 0x40000000) == 0)) { int a = r[13] + 72; int n = r[13] + 72; r[2] = m.ldr(a); }
        r[12] = r[0] + r[12];
        if (((c.state.cpsr & 0x40000000) != 0)) r[2] = r[1] * r[5];
        if (((c.state.cpsr & 0x40000000) == 0)) r[1] = r[5] + 1;
        if (((c.state.cpsr & 0x40000000) == 0)) r[1] = r[2] * r[1];
        if (((c.state.cpsr & 0x40000000) == 0)) r[2] = r[1] - 1;
        { int a = r[13] + 16; int n = r[13] + 16; r[1] = m.ldr(a); }
        c.sub(r[3], r[5]);
        r[15] = 207640; if (((c.state.cpsr & 0x40000000) == 0)) { r[15] = 207676; }
        return 19;
    }
    private static int b32b18(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[13] + 80; int n = r[13] + 80; r[2] = m.ldr(a); }
        r[3] = 2;
        { int b = r[13]; int a = b + 0; m.write32(a + 0, r[2]); m.write32(a + 4, r[3]); }
        r[1] = r[0] - r[2];
        r[3] = r[0];
        r[0] = r[4];
        r[2] = r[4];
        { r[14] = 207672; r[15] = 294416; }
        return 8;
    }
    private static int b32b38(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { r[15] = 207800; }
        return 1;
    }
    private static int b32b3c(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[13] + 96; int n = r[13] + 96; r[3] = m.ldr(a); }
        c.sub(r[3], 0);
        r[15] = 207688; if (((c.state.cpsr & 0x40000000) != 0)) { r[15] = 207792; }
        return 3;
    }
    private static int b32b84(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[3] = r[2] + (r[1] >> 8);
        { int a = r[10] + (r[3] << 0); int n = r[10] + (r[3] << 0); r[3] = m.read8(a); }
        { int a = r[8] + 280; int n = r[8] + 280; r[14] = m.ldr(a); }
        r[1] = r[1] + r[7];
        c.sub(r[14], r[3]);
        if (((c.state.cpsr & 0x40000000) == 0)) r[3] = r[11] + (r[3] << 1);
        if (((c.state.cpsr & 0x40000000) == 0)) { int a = r[3] + 0; int n = r[3] + 0; r[3] = m.read16(a); }
        r[14] = r[4] + (r[0] << 1);
        r[0] = r[0] + 1;
        if (((c.state.cpsr & 0x40000000) != 0)) r[3] = ~2016;
        { int a = r[14] + 0; int n = r[14] + 0; m.write16(a, r[3]); }
        c.sub(r[0], r[12]);
        r[15] = 207800; if (((c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) { r[15] = 207748; }
        return 13;
    }
    private static int b32bb0(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        c.sub(r[0], r[12]);
        r[15] = 207800; if (((c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) { r[15] = 207748; }
        return 2;
    }
    private static int b32bb8(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[13] + 20; int n = r[13] + 20; r[0] = m.ldr(a); }
        { int a = r[13] + 24; int n = r[13] + 24; r[1] = m.ldr(a); }
        r[3] = r[5];
        r[0] = r[0] + r[1];
        { int a = r[13] + 92; int n = r[13] + 92; r[1] = m.ldr(a); }
        r[6] = r[6] + r[1];
        { int a = r[13] + 12; int n = r[13] + 12; r[1] = m.ldr(a); }
        r[1] = r[1] + 1;
        { int a = r[13] + 12; int n = r[13] + 12; m.write32(a, r[1]); }
        { int a = r[13] + 12; int n = r[13] + 12; r[1] = m.ldr(a); }
        { int a = r[13] + 84; int n = r[13] + 84; r[2] = m.ldr(a); }
        c.sub(r[1], r[2]);
        r[15] = 207852; if (((c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) { r[15] = 207564; }
        return 13;
    }
    private static int b32bdc(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[13] + 12; int n = r[13] + 12; r[1] = m.ldr(a); }
        { int a = r[13] + 84; int n = r[13] + 84; r[2] = m.ldr(a); }
        c.sub(r[1], r[2]);
        r[15] = 207852; if (((c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) { r[15] = 207564; }
        return 4;
    }
    private static int b33a1c(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[6] + 92; int n = r[6] + 92; r[0] = m.ldr(a); }
        { int a = r[0] + (r[5] << 2); int n = r[0] + (r[5] << 2); r[4] = m.ldr(a); }
        c.sub(r[4], 0);
        r[15] = 211500; if (((c.state.cpsr & 0x40000000) != 0)) { r[15] = 211576; }
        return 4;
    }
    private static int b33a78(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[5] = r[5] + 1;
        c.sub(r[5], 500);
        r[15] = 211588; if (((c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) { r[15] = 211484; }
        return 3;
    }
    private static int b342e8(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int b = r[13]; int a = b - 48; m.write32(a + 0, r[0]); m.write32(a + 4, r[1]); m.write32(a + 8, r[2]); m.write32(a + 12, r[3]); m.write32(a + 16, r[4]); m.write32(a + 20, r[5]); m.write32(a + 24, r[6]); m.write32(a + 28, r[7]); m.write32(a + 32, r[8]); m.write32(a + 36, r[10]); m.write32(a + 40, r[11]); m.write32(a + 44, r[14]); r[13] = b - 48; }
        r[13] = r[13] - 256;
        r[0] = ~0;
        { int a = r[13] + 188; int n = r[13] + 188; m.write32(a, r[0]); }
        r[0] = 0;
        { int a = r[13] + 184; int n = r[13] + 184; m.write32(a, r[0]); }
        { int a = r[13] + 144; int n = r[13] + 144; m.write32(a, r[0]); }
        { int a = r[13] + 140; int n = r[13] + 140; m.write32(a, r[0]); }
        { int a = r[13] + 136; int n = r[13] + 136; m.write32(a, r[0]); }
        { int a = r[13] + 132; int n = r[13] + 132; m.write32(a, r[0]); }
        r[0] = 1;
        { int a = r[13] + 124; int n = r[13] + 124; m.write32(a, r[0]); }
        { int a = r[13] + 260; int n = r[13] + 260; r[0] = m.ldr(a); }
        r[2] = 0;
        c.sub(r[0], 57);
        if (((c.state.cpsr & 0x40000000) == 0)) { int a = r[13] + 260; int n = r[13] + 260; r[0] = m.ldr(a); }
        { int a = r[13] + 148; int n = r[13] + 148; m.write32(a, r[2]); }
        if (((c.state.cpsr & 0x40000000) == 0)) c.sub(r[0], 58);
        if (((c.state.cpsr & 0x40000000) == 0)) { int a = r[13] + 260; int n = r[13] + 260; r[0] = m.ldr(a); }
        r[7] = r[3];
        if (((c.state.cpsr & 0x40000000) == 0)) c.sub(r[0], 59);
        if (((c.state.cpsr & 0x40000000) == 0)) { int a = r[13] + 260; int n = r[13] + 260; r[0] = m.ldr(a); }
        if (((c.state.cpsr & 0x40000000) == 0)) c.sub(r[0], 64);
        if (((c.state.cpsr & 0x40000000) == 0)) { int a = r[13] + 260; int n = r[13] + 260; r[0] = m.ldr(a); }
        if (((c.state.cpsr & 0x40000000) == 0)) c.sub(r[0], 72);
        if (((c.state.cpsr & 0x40000000) == 0)) { int a = r[13] + 260; int n = r[13] + 260; r[0] = m.ldr(a); }
        if (((c.state.cpsr & 0x40000000) == 0)) c.sub(r[0], 75);
        if (((c.state.cpsr & 0x40000000) == 0)) { int a = r[13] + 260; int n = r[13] + 260; r[0] = m.ldr(a); }
        if (((c.state.cpsr & 0x40000000) == 0)) c.sub(r[0], 76);
        r[15] = 213856; if (((c.state.cpsr & 0x40000000) != 0)) { r[15] = 218220; }
        return 30;
    }
    private static int b34360(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[13] + 260; int n = r[13] + 260; r[0] = m.ldr(a); }
        c.sub(r[0], 77);
        r[15] = 213868; if (((c.state.cpsr & 0x40000000) != 0)) { r[15] = 218220; }
        return 3;
    }
    private static int b3436c(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[13] + 260; int n = r[13] + 260; r[0] = m.ldr(a); }
        { r[14] = 213876; r[15] = 179416; }
        return 2;
    }
    private static int b34374(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[13] + 316; int n = r[13] + 316; r[1] = m.ldr(a); }
        r[0] = 1;
        r[0] = r[0] & (r[1] >> 1);
        { int a = r[13] + 128; int n = r[13] + 128; m.write32(a, r[0]); }
        { int a = r[13] + 256; int n = r[13] + 256; r[12] = m.ldr(a); }
        r[3] = r[1] & 1;
        { int a = r[13] + 120; int n = r[13] + 120; m.write32(a, r[3]); }
        { int a = r[12] + 32; int n = r[12] + 32; r[2] = m.ldr(a); }
        { int a = r[12] + 36; int n = r[12] + 36; r[1] = m.ldr(a); }
        { int a = r[2] + (r[7] << 2); int n = r[2] + (r[7] << 2); r[5] = m.ldr(a); }
        { int a = r[1] + (r[7] << 2); int n = r[1] + (r[7] << 2); r[14] = m.ldr(a); }
        r[2] = r[2] + (r[7] << 2);
        { int a = r[13] + 116; int n = r[13] + 116; m.write32(a, r[14]); }
        { int a = r[12] + 40; int n = r[12] + 40; r[0] = m.ldr(a); }
        r[1] = r[1] + (r[7] << 2);
        { int a = r[0] + (r[7] << 2); int n = r[0] + (r[7] << 2); r[3] = m.ldr(a); }
        r[0] = r[0] + (r[7] << 2);
        { int a = r[13] + 112; int n = r[13] + 112; m.write32(a, r[3]); }
        { int a = r[2] + 4; int n = r[2] + 4; r[6] = m.ldr(a); }
        { int a = r[1] + 4; int n = r[1] + 4; r[12] = m.ldr(a); }
        { int a = r[13] + 108; int n = r[13] + 108; m.write32(a, r[12]); }
        { int a = r[0] + 4; int n = r[0] + 4; r[2] = m.ldr(a); }
        { int a = 213972 + 1716; int n = 213972 + 1716; r[0] = m.ldr(a); }
        { int a = r[13] + 104; int n = r[13] + 104; m.write32(a, r[2]); }
        r[0] = r[0] + r[9];
        { int a = r[0] + 0; int n = r[0] + 0; r[0] = m.ldr(a); }
        { int a = r[13] + 260; int n = r[13] + 260; r[12] = m.ldr(a); }
        { int a = r[0] + (r[12] << 2); int n = r[0] + (r[12] << 2); r[0] = m.ldr(a); }
        r[12] = 0;
        { int a = r[13] + 88; int n = r[13] + 88; m.write32(a, r[0]); }
        { int a = r[13] + 128; int n = r[13] + 128; r[0] = m.ldr(a); }
        { int a = r[13] + 152; int n = r[13] + 152; m.write32(a, r[12]); }
        c.sub(r[0], 0);
        if (((c.state.cpsr & 0x40000000) != 0)) r[0] = 0;
        if (((c.state.cpsr & 0x40000000) == 0)) r[0] = 1;
        { int a = r[13] + 252; int n = r[13] + 252; m.write32(a, r[0]); }
        { r[15] = 218204; }
        return 37;
    }
    private static int b34408(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = 214032 + 1660; int n = 214032 + 1660; r[0] = m.ldr(a); }
        { int a = r[13] + 312; int n = r[13] + 312; r[1] = m.ldr(a); }
        { int a = r[13] + 308; int n = r[13] + 308; r[2] = m.ldr(a); }
        { int a = r[13] + 304; int n = r[13] + 304; r[3] = m.ldr(a); }
        r[0] = r[0] + r[9];
        { int a = r[0] + 0; int n = r[0] + 0; r[0] = m.ldr(a); }
        { int a = r[13] + 260; int n = r[13] + 260; r[12] = m.ldr(a); }
        { int a = r[0] + (r[12] << 2); int n = r[0] + (r[12] << 2); r[0] = m.ldr(a); }
        { int a = r[13] + 152; int n = r[13] + 152; r[12] = m.ldr(a); }
        { int a = r[0] + (r[12] << 2); int n = r[0] + (r[12] << 2); r[4] = m.ldr(a); }
        { int a = r[4] + 0; int n = r[4] + 0; r[0] = m.read16(a); }
        c.sub(r[0], 0);
        if (((c.state.cpsr & 0x40000000) != 0)) { int a = r[4] + 6; int n = r[4] + 6; r[0] = (short) m.read16(a); }
        if (((c.state.cpsr & 0x40000000) != 0)) { int a = r[4] + 4; int n = r[4] + 4; r[1] = (short) m.read16(a); }
        if (((c.state.cpsr & 0x40000000) != 0)) r[0] = r[0] + (r[1] << 8);
        if (((c.state.cpsr & 0x40000000) != 0)) { int a = r[4] + 2; int n = r[4] + 2; r[1] = m.read16(a); }
        if (((c.state.cpsr & 0x40000000) != 0)) r[0] = r[0] + (r[1] << 16);
        if (((c.state.cpsr & 0x40000000) != 0)) { int a = r[13] + 184; int n = r[13] + 184; m.write32(a, r[0]); }
        r[15] = 214100; if (((c.state.cpsr & 0x40000000) != 0)) { r[15] = 218192; }
        return 19;
    }
    private static int b34454(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        c.sub(r[0], 5);
        r[15] = 214108; if (((c.state.cpsr & 0x40000000) == 0)) { r[15] = 214284; }
        return 2;
    }
    private static int b3445c(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[4] + 4; int n = r[4] + 4; r[0] = (short) m.read16(a); }
        { int a = r[13] + 144; int n = r[13] + 144; m.write32(a, r[0]); }
        { int a = r[4] + 2; int n = r[4] + 2; r[2] = (short) m.read16(a); }
        { int a = r[13] + 148; int n = r[13] + 148; m.write32(a, r[2]); }
        { int a = r[4] + 6; int n = r[4] + 6; r[0] = (short) m.read16(a); }
        { int a = r[13] + 140; int n = r[13] + 140; m.write32(a, r[0]); }
        { int a = r[4] + 8; int n = r[4] + 8; r[0] = (short) m.read16(a); }
        { int a = r[13] + 136; int n = r[13] + 136; m.write32(a, r[0]); }
        { int a = r[13] + 132; int n = r[13] + 132; r[0] = m.ldr(a); }
        c.sub(r[0], 0);
        r[15] = 214152; if (((c.state.cpsr & 0x40000000) != 0)) { r[15] = 214188; }
        return 11;
    }
    private static int b344ac(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[13] + 140; int n = r[13] + 140; r[0] = m.ldr(a); }
        { int a = r[13] + 148; int n = r[13] + 148; r[2] = m.ldr(a); }
        c.sub(r[2], r[0]);
        if (((c.state.cpsr & 0x40000000) == 0)) { int a = 214208 + 1492; int n = 214208 + 1492; r[1] = m.ldr(a); }
        if (((c.state.cpsr & 0x40000000) == 0)) r[0] = ~0;
        if (((c.state.cpsr & 0x40000000) == 0)) r[1] = r[1] + r[9];
        r[15] = 214216; if (((c.state.cpsr & 0x40000000) == 0)) { r[15] = 214268; }
        return 7;
    }
    private static int b344c8(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = 214224 + 1476; int n = 214224 + 1476; r[1] = m.ldr(a); }
        r[1] = r[1] + r[9];
        { int a = r[1] + 0; int n = r[1] + 0; r[0] = m.ldr(a); }
        c.sub(r[0], 0);
        r[15] = 214236; if (((c.state.cpsr & 0x40000000) != 0)) { r[15] = 218192; }
        return 5;
    }
    private static int b3450c(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        c.sub(r[0], 10);
        if (((c.state.cpsr & 0x40000000) == 0)) c.sub(r[0], 11);
        r[15] = 214296; if (((c.state.cpsr & 0x40000000) != 0)) { r[15] = 218192; }
        return 3;
    }
    private static int b34518(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        c.sub(r[0], 9);
        if (((c.state.cpsr & 0x40000000) != 0)) r[0] = 1;
        if (((c.state.cpsr & 0x40000000) != 0)) { int a = r[13] + 132; int n = r[13] + 132; m.write32(a, r[0]); }
        if (((c.state.cpsr & 0x40000000) != 0)) r[0] = 0;
        r[15] = 214316; if (((c.state.cpsr & 0x40000000) != 0)) { r[15] = 218188; }
        return 5;
    }
    private static int b3452c(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        c.sub(r[0], 7);
        r[15] = 214324; if (((c.state.cpsr & 0x40000000) != 0)) { r[15] = 218192; }
        return 2;
    }
    private static int b34534(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        c.sub(r[0], 2);
        r[15] = 214332; if (((c.state.cpsr & 0x40000000) == 0)) { r[15] = 215400; }
        return 2;
    }
    private static int b3453c(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[4] + 6; int n = r[4] + 6; r[0] = (short) m.read16(a); }
        { int a = r[4] + 12; int n = r[4] + 12; r[12] = (short) m.read16(a); }
        r[0] = r[0] + r[1];
        r[14] = r[12] + r[1];
        { int a = r[13] + 172; int n = r[13] + 172; m.write32(a, r[14]); }
        { int a = r[4] + 18; int n = r[4] + 18; r[12] = (short) m.read16(a); }
        r[14] = r[12] + r[1];
        { int a = r[13] + 168; int n = r[13] + 168; m.write32(a, r[14]); }
        { int a = r[13] + 172; int n = r[13] + 172; r[14] = m.ldr(a); }
        { int a = r[13] + 108; int n = r[13] + 108; r[12] = m.ldr(a); }
        r[10] = 256 - r[14];
        { int a = r[13] + 168; int n = r[13] + 168; r[14] = m.ldr(a); }
        { int a = r[13] + 96; int n = r[13] + 96; m.write32(a, r[10]); }
        r[10] = 256 - r[14];
        { int a = r[13] + 116; int n = r[13] + 116; r[14] = m.ldr(a); }
        r[1] = 256 - r[0];
        r[12] = r[0] * r[12];
        r[14] = r[1] * r[14];
        r[12] = (r[12] >> 8);
        r[8] = r[12] + (r[14] >> 8);
        { int a = r[13] + 108; int n = r[13] + 108; r[12] = m.ldr(a); }
        { int a = r[13] + 172; int n = r[13] + 172; r[14] = m.ldr(a); }
        { int a = r[13] + 92; int n = r[13] + 92; m.write32(a, r[10]); }
        r[12] = r[14] * r[12];
        { int a = r[13] + 116; int n = r[13] + 116; r[14] = m.ldr(a); }
        { int a = r[13] + 96; int n = r[13] + 96; r[10] = m.ldr(a); }
        r[12] = (r[12] >> 8);
        r[14] = r[10] * r[14];
        { int a = r[13] + 92; int n = r[13] + 92; r[10] = m.ldr(a); }
        r[11] = r[12] + (r[14] >> 8);
        { int a = r[13] + 108; int n = r[13] + 108; r[12] = m.ldr(a); }
        { int a = r[13] + 168; int n = r[13] + 168; r[14] = m.ldr(a); }
        c.sub(r[8], r[11]);
        r[12] = r[14] * r[12];
        { int a = r[13] + 116; int n = r[13] + 116; r[14] = m.ldr(a); }
        r[12] = (r[12] >> 8);
        r[14] = r[10] * r[14];
        r[10] = r[12] + (r[14] >> 8);
        { int a = 214492 + 1156; int n = 214492 + 1156; r[14] = m.ldr(a); }
        if ((((c.state.cpsr & 0x40000000) == 0) && (c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) r[12] = r[8];
        r[15] = 214492; return 40;
    }
    private static int b345dc(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        if ((((c.state.cpsr & 0x40000000) != 0) || (c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) r[12] = r[11];
        r[14] = r[14] + r[9];
        { int a = r[14] + 0; int n = r[14] + 0; r[14] = m.ldr(a); }
        c.sub(r[12], r[10]);
        if ((((c.state.cpsr & 0x40000000) != 0) || (c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) r[12] = r[10];
        c.sub(r[12], r[14]);
        r[15] = 214520; if (((c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) { r[15] = 218192; }
        return 7;
    }
    private static int b345f8(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[13] + 120; int n = r[13] + 120; r[12] = m.ldr(a); }
        c.sub(r[12], 0);
        { int a = r[13] + 256; int n = r[13] + 256; r[12] = m.ldr(a); }
        if (((c.state.cpsr & 0x40000000) != 0)) { int a = r[12] + 76; int n = r[12] + 76; r[12] = m.ldr(a); }
        if (((c.state.cpsr & 0x40000000) == 0)) { int a = r[12] + 72; int n = r[12] + 72; r[12] = m.ldr(a); }
        { int a = r[12] + (r[7] << 2); int n = r[12] + (r[7] << 2); r[12] = m.ldr(a); }
        { int a = r[13] + 220; int n = r[13] + 220; m.write32(a, r[12]); }
        { int a = r[13] + 216; int n = r[13] + 216; m.write32(a, r[12]); }
        { int a = r[13] + 212; int n = r[13] + 212; m.write32(a, r[12]); }
        { int a = r[13] + 192; int n = r[13] + 192; m.write32(a, r[12]); }
        { int a = r[4] + 4; int n = r[4] + 4; r[12] = (short) m.read16(a); }
        r[12] = r[12] + r[3];
        { int a = r[13] + 180; int n = r[13] + 180; m.write32(a, r[12]); }
        { int a = r[4] + 10; int n = r[4] + 10; r[12] = (short) m.read16(a); }
        r[12] = r[12] + r[3];
        { int a = r[13] + 176; int n = r[13] + 176; m.write32(a, r[12]); }
        { int a = r[4] + 16; int n = r[4] + 16; r[12] = (short) m.read16(a); }
        r[14] = r[12] + r[3];
        { int a = r[4] + 8; int n = r[4] + 8; r[3] = (short) m.read16(a); }
        r[3] = r[3] + r[2];
        { int a = r[13] + 164; int n = r[13] + 164; m.write32(a, r[3]); }
        { int a = r[4] + 14; int n = r[4] + 14; r[3] = (short) m.read16(a); }
        r[3] = r[3] + r[2];
        { int a = r[13] + 160; int n = r[13] + 160; m.write32(a, r[3]); }
        { int a = r[4] + 20; int n = r[4] + 20; r[3] = (short) m.read16(a); }
        r[2] = r[3] + r[2];
        { int a = r[13] + 156; int n = r[13] + 156; m.write32(a, r[2]); }
        r[2] = r[0] * r[6];
        r[3] = r[1] * r[5];
        r[2] = (r[2] >> 8);
        r[2] = r[2] + (r[3] >> 8);
        { int a = r[13] + 180; int n = r[13] + 180; r[3] = m.ldr(a); }
        r[15] = 214652; if (((c.state.cpsr & 0x40000000) != 0)) { r[15] = 214744; }
        return 33;
    }
    private static int b346d8(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[2] = r[2] + r[3];
        { int a = r[13] + 220; int n = r[13] + 220; r[3] = m.ldr(a); }
        { int a = r[13] + 96; int n = r[13] + 96; r[12] = m.ldr(a); }
        r[2] = r[2] + r[3];
        { int a = r[13] + 172; int n = r[13] + 172; r[3] = m.ldr(a); }
        { int a = r[13] + 220; int n = r[13] + 220; m.write32(a, r[2]); }
        r[2] = r[3] * r[6];
        r[3] = r[12] * r[5];
        r[2] = (r[2] >> 8);
        r[2] = r[2] + (r[3] >> 8);
        { int a = r[13] + 176; int n = r[13] + 176; r[3] = m.ldr(a); }
        { int a = r[13] + 92; int n = r[13] + 92; r[12] = m.ldr(a); }
        r[2] = r[2] + r[3];
        { int a = r[13] + 216; int n = r[13] + 216; r[3] = m.ldr(a); }
        r[2] = r[2] + r[3];
        { int a = r[13] + 168; int n = r[13] + 168; r[3] = m.ldr(a); }
        { int a = r[13] + 216; int n = r[13] + 216; m.write32(a, r[2]); }
        r[2] = r[3] * r[6];
        r[3] = r[12] * r[5];
        r[2] = (r[2] >> 8);
        r[2] = r[2] + (r[3] >> 8);
        r[2] = r[2] + r[14];
        { int a = r[13] + 212; int n = r[13] + 212; r[3] = m.ldr(a); }
        { int a = r[13] + 96; int n = r[13] + 96; r[12] = m.ldr(a); }
        r[2] = r[2] + r[3];
        { int a = r[13] + 212; int n = r[13] + 212; m.write32(a, r[2]); }
        { int a = r[13] + 104; int n = r[13] + 104; r[2] = m.ldr(a); }
        { int a = r[13] + 112; int n = r[13] + 112; r[3] = m.ldr(a); }
        r[2] = r[0] * r[2];
        r[3] = r[1] * r[3];
        r[2] = (r[2] >> 8);
        r[2] = r[2] + (r[3] >> 8);
        { int a = r[13] + 164; int n = r[13] + 164; r[3] = m.ldr(a); }
        { int a = r[13] + 248; int n = r[13] + 248; m.write32(a, r[2]); }
        r[2] = r[2] + r[3];
        { int a = r[13] + 204; int n = r[13] + 204; m.write32(a, r[2]); }
        { int a = r[13] + 172; int n = r[13] + 172; r[3] = m.ldr(a); }
        { int a = r[13] + 104; int n = r[13] + 104; r[2] = m.ldr(a); }
        r[2] = r[3] * r[2];
        { int a = r[13] + 112; int n = r[13] + 112; r[3] = m.ldr(a); }
        r[15] = 214904; return 40;
    }
    private static int b34730(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[13] + 212; int n = r[13] + 212; r[3] = m.ldr(a); }
        { int a = r[13] + 96; int n = r[13] + 96; r[12] = m.ldr(a); }
        r[2] = r[2] + r[3];
        { int a = r[13] + 212; int n = r[13] + 212; m.write32(a, r[2]); }
        { int a = r[13] + 104; int n = r[13] + 104; r[2] = m.ldr(a); }
        { int a = r[13] + 112; int n = r[13] + 112; r[3] = m.ldr(a); }
        r[2] = r[0] * r[2];
        r[3] = r[1] * r[3];
        r[2] = (r[2] >> 8);
        r[2] = r[2] + (r[3] >> 8);
        { int a = r[13] + 164; int n = r[13] + 164; r[3] = m.ldr(a); }
        { int a = r[13] + 248; int n = r[13] + 248; m.write32(a, r[2]); }
        r[2] = r[2] + r[3];
        { int a = r[13] + 204; int n = r[13] + 204; m.write32(a, r[2]); }
        { int a = r[13] + 172; int n = r[13] + 172; r[3] = m.ldr(a); }
        { int a = r[13] + 104; int n = r[13] + 104; r[2] = m.ldr(a); }
        r[2] = r[3] * r[2];
        { int a = r[13] + 112; int n = r[13] + 112; r[3] = m.ldr(a); }
        r[2] = (r[2] >> 8);
        r[3] = r[12] * r[3];
        { int a = r[13] + 92; int n = r[13] + 92; r[12] = m.ldr(a); }
        r[2] = r[2] + (r[3] >> 8);
        { int a = r[13] + 160; int n = r[13] + 160; r[3] = m.ldr(a); }
        r[2] = r[2] + r[3];
        { int a = r[13] + 200; int n = r[13] + 200; m.write32(a, r[2]); }
        { int a = r[13] + 104; int n = r[13] + 104; r[2] = m.ldr(a); }
        { int a = r[13] + 168; int n = r[13] + 168; r[3] = m.ldr(a); }
        r[2] = r[3] * r[2];
        { int a = r[13] + 112; int n = r[13] + 112; r[3] = m.ldr(a); }
        r[2] = (r[2] >> 8);
        r[3] = r[12] * r[3];
        r[2] = r[2] + (r[3] >> 8);
        { int a = r[13] + 156; int n = r[13] + 156; r[3] = m.ldr(a); }
        r[2] = r[2] + r[3];
        { int a = r[13] + 196; int n = r[13] + 196; m.write32(a, r[2]); }
        { int a = r[4] + 2; int n = r[4] + 2; r[12] = (short) m.read16(a); }
        r[15] = 214976; c.step(); if (c.halted || r[15] != 214980 || c.stopReason.length() != 0) return 36;
        r[15] = 214984; if (((c.state.cpsr & 0x40000000) == 0)) { r[15] = 215032; }
        return 37;
    }
    private static int b34778(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[2] = (r[2] >> 8);
        r[3] = r[12] * r[3];
        { int a = r[13] + 92; int n = r[13] + 92; r[12] = m.ldr(a); }
        r[2] = r[2] + (r[3] >> 8);
        { int a = r[13] + 160; int n = r[13] + 160; r[3] = m.ldr(a); }
        r[2] = r[2] + r[3];
        { int a = r[13] + 200; int n = r[13] + 200; m.write32(a, r[2]); }
        { int a = r[13] + 104; int n = r[13] + 104; r[2] = m.ldr(a); }
        { int a = r[13] + 168; int n = r[13] + 168; r[3] = m.ldr(a); }
        r[2] = r[3] * r[2];
        { int a = r[13] + 112; int n = r[13] + 112; r[3] = m.ldr(a); }
        r[2] = (r[2] >> 8);
        r[3] = r[12] * r[3];
        r[2] = r[2] + (r[3] >> 8);
        { int a = r[13] + 156; int n = r[13] + 156; r[3] = m.ldr(a); }
        r[2] = r[2] + r[3];
        { int a = r[13] + 196; int n = r[13] + 196; m.write32(a, r[2]); }
        { int a = r[4] + 2; int n = r[4] + 2; r[12] = (short) m.read16(a); }
        r[15] = 214976; c.step(); if (c.halted || r[15] != 214980 || c.stopReason.length() != 0) return 18;
        r[15] = 214984; if (((c.state.cpsr & 0x40000000) == 0)) { r[15] = 215032; }
        return 19;
    }
    private static int b347c8(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[1] = r[10];
        r[0] = r[11];
        { r[14] = 214996; r[15] = 226056; }
        return 3;
    }
    private static int b347d4(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[1] = r[0];
        r[0] = r[8];
        { r[14] = 215008; r[15] = 226056; }
        return 3;
    }
    private static int b347e0(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = 215016 + 688; int n = 215016 + 688; r[1] = m.ldr(a); }
        r[1] = r[1] + r[9];
        { int a = r[1] + 0; int n = r[1] + 0; r[2] = m.ldr(a); }
        { int a = r[13] + 184; int n = r[13] + 184; r[1] = m.ldr(a); }
        { r[14] = 215028; r[15] = 179284; }
        return 5;
    }
    private static int b347f4(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { r[15] = 215316; }
        return 1;
    }
    private static int b347f8(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[15] = 215032; c.step(); if (c.halted || r[15] != 215036 || c.stopReason.length() != 0) return 0;
        if (((c.state.cpsr & 0x40000000) == 0)) { int a = r[13] + 248; int n = r[13] + 248; r[2] = m.ldr(a); }
        if (((c.state.cpsr & 0x40000000) == 0)) { int a = r[13] + 156; int n = r[13] + 156; r[3] = m.ldr(a); }
        if (((c.state.cpsr & 0x40000000) == 0)) r[0] = r[2] + r[3];
        if (((c.state.cpsr & 0x40000000) == 0)) { int a = r[13] + 188; int n = r[13] + 188; m.write32(a, r[0]); }
        r[15] = 215056; if (((c.state.cpsr & 0x40000000) == 0)) { r[15] = 215088; }
        return 5;
    }
    private static int b34810(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[2] = r[0] * r[6];
        r[0] = (r[2] >> 8);
        r[2] = r[1] * r[5];
        { int a = r[13] + 192; int n = r[13] + 192; r[1] = m.ldr(a); }
        r[0] = r[0] + (r[2] >> 8);
        r[0] = r[0] + r[14];
        r[1] = r[0] + r[1];
        { int a = r[13] + 192; int n = r[13] + 192; m.write32(a, r[1]); }
        r[15] = 215088; c.step(); if (c.halted || r[15] != 215092 || c.stopReason.length() != 0) return 8;
        r[15] = 215096; if (((c.state.cpsr & 0x40000000) != 0)) { r[15] = 215116; }
        return 9;
    }
    private static int b34830(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[15] = 215088; c.step(); if (c.halted || r[15] != 215092 || c.stopReason.length() != 0) return 0;
        r[15] = 215096; if (((c.state.cpsr & 0x40000000) != 0)) { r[15] = 215116; }
        return 1;
    }
    private static int b3484c(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[15] = 215116; c.step(); if (c.halted || r[15] != 215120 || c.stopReason.length() != 0) return 0;
        if (((c.state.cpsr & 0x40000000) == 0)) { int a = r[13] + 260; int n = r[13] + 260; r[0] = m.ldr(a); }
        r[15] = 215128; if (((c.state.cpsr & 0x40000000) == 0)) { r[15] = 215096; }
        return 2;
    }
    private static int b34858(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[13] + 148; int n = r[13] + 148; r[0] = m.ldr(a); }
        { int a = r[13] + 144; int n = r[13] + 144; r[1] = m.ldr(a); }
        { r[14] = 215140; r[15] = 180504; }
        return 3;
    }
    private static int b34864(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[13] + 84; int n = r[13] + 84; m.write32(a, r[0]); }
        { int a = r[13] + 140; int n = r[13] + 140; r[0] = m.ldr(a); }
        { int a = r[13] + 136; int n = r[13] + 136; r[1] = m.ldr(a); }
        { r[14] = 215156; r[15] = 180504; }
        return 4;
    }
    private static int b34874(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[13] + 80; int n = r[13] + 80; m.write32(a, r[0]); }
        { int a = r[13] + 84; int n = r[13] + 84; r[0] = m.ldr(a); }
        { r[14] = 215168; r[15] = 164788; }
        return 3;
    }
    private static int b34880(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[13] + 76; int n = r[13] + 76; m.write32(a, r[0]); }
        { int a = r[13] + 140; int n = r[13] + 140; r[0] = m.ldr(a); }
        { r[14] = 215180; r[15] = 164788; }
        return 3;
    }
    private static int b3488c(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[13] + 72; int n = r[13] + 72; m.write32(a, r[0]); }
        { int a = r[13] + 84; int n = r[13] + 84; r[0] = m.ldr(a); }
        { r[14] = 215192; r[15] = 164864; }
        return 3;
    }
    private static int b34898(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[13] + 68; int n = r[13] + 68; m.write32(a, r[0]); }
        { int a = r[13] + 80; int n = r[13] + 80; r[0] = m.ldr(a); }
        { r[14] = 215204; r[15] = 164864; }
        return 3;
    }
    private static int b348a4(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[13] + 64; int n = r[13] + 64; m.write32(a, r[0]); }
        { int a = r[13] + 84; int n = r[13] + 84; r[0] = m.ldr(a); }
        { r[14] = 215216; r[15] = 164872; }
        return 3;
    }
    private static int b348b0(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[0] = (r[0] << 24);
        r[0] = (r[0] >> 24);
        { int a = r[13] + 60; int n = r[13] + 60; m.write32(a, r[0]); }
        { int a = r[13] + 80; int n = r[13] + 80; r[0] = m.ldr(a); }
        { r[14] = 215236; r[15] = 164872; }
        return 5;
    }
    private static int b348c4(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[13] + 76; int n = r[13] + 76; r[0] = m.ldr(a); }
        { int a = r[13] + 72; int n = r[13] + 72; r[1] = m.ldr(a); }
        c.sub(r[0], r[1]);
        if (((c.state.cpsr & 0x40000000) != 0)) { int a = r[13] + 68; int n = r[13] + 68; r[0] = m.ldr(a); }
        if (((c.state.cpsr & 0x40000000) != 0)) { int a = r[13] + 64; int n = r[13] + 64; r[1] = m.ldr(a); }
        if (((c.state.cpsr & 0x40000000) != 0)) c.sub(r[0], r[1]);
        if (((c.state.cpsr & 0x40000000) == 0)) { int a = r[13] + 316; int n = r[13] + 316; r[3] = m.ldr(a); }
        if (((c.state.cpsr & 0x40000000) == 0)) { int a = r[4] + 2; int n = r[4] + 2; r[1] = (short) m.read16(a); }
        if (((c.state.cpsr & 0x40000000) == 0)) { int a = r[13] + 84; int n = r[13] + 84; r[0] = m.ldr(a); }
        if (((c.state.cpsr & 0x40000000) == 0)) r[2] = 1;
        r[15] = 215280; if (((c.state.cpsr & 0x40000000) == 0)) { r[15] = 215328; }
        return 11;
    }
    private static int b348f0(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = 215288 + 412; int n = 215288 + 412; r[2] = m.ldr(a); }
        { int a = r[13] + 68; int n = r[13] + 68; r[1] = m.ldr(a); }
        r[2] = r[2] + r[9];
        { int a = r[2] + 0; int n = r[2] + 0; r[0] = m.ldr(a); }
        c.sub(r[0], 0);
        if (((c.state.cpsr & 0x40000000) != 0)) { int a = r[13] + 60; int n = r[13] + 60; r[2] = m.ldr(a); }
        if (((c.state.cpsr & 0x40000000) == 0)) { int a = r[2] + 8; int n = r[2] + 8; r[2] = m.ldr(a); }
        { int a = r[13] + 76; int n = r[13] + 76; r[0] = m.ldr(a); }
        { r[14] = 215316; r[15] = 180512; }
        return 9;
    }
    private static int b34914(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[13] + 316; int n = r[13] + 316; r[3] = m.ldr(a); }
        { int a = r[4] + 2; int n = r[4] + 2; r[1] = (short) m.read16(a); }
        r[2] = 1;
        r[4] = r[13] + 28;
        { int b = r[4]; int a = b + 0; m.write32(a + 0, r[0]); m.write32(a + 4, r[1]); m.write32(a + 8, r[2]); m.write32(a + 12, r[3]); }
        { int a = r[13] + 196; int n = r[13] + 196; r[1] = m.ldr(a); }
        { int a = r[13] + 192; int n = r[13] + 192; r[2] = m.ldr(a); }
        { int a = r[13] + 188; int n = r[13] + 188; r[3] = m.ldr(a); }
        r[0] = r[13] + 16;
        { int b = r[0]; int a = b + 0; m.write32(a + 0, r[1]); m.write32(a + 4, r[2]); m.write32(a + 8, r[3]); }
        { int a = r[13] + 200; int n = r[13] + 200; r[2] = m.ldr(a); }
        { int a = r[13] + 12; int n = r[13] + 12; m.write32(a, r[10]); }
        { int a = r[13] + 212; int n = r[13] + 212; r[3] = m.ldr(a); }
        { int b = r[13]; int a = b + 4; m.write32(a + 0, r[2]); m.write32(a + 4, r[3]); }
        { int a = r[13] + 0; int n = r[13] + 0; m.write32(a, r[11]); }
        { int a = r[13] + 220; int n = r[13] + 220; r[0] = m.ldr(a); }
        { int a = r[13] + 204; int n = r[13] + 204; r[2] = m.ldr(a); }
        { int a = r[13] + 216; int n = r[13] + 216; r[3] = m.ldr(a); }
        r[1] = r[8];
        { r[14] = 215396; r[15] = 181956; }
        return 20;
    }
    private static int b34920(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[4] = r[13] + 28;
        { int b = r[4]; int a = b + 0; m.write32(a + 0, r[0]); m.write32(a + 4, r[1]); m.write32(a + 8, r[2]); m.write32(a + 12, r[3]); }
        { int a = r[13] + 196; int n = r[13] + 196; r[1] = m.ldr(a); }
        { int a = r[13] + 192; int n = r[13] + 192; r[2] = m.ldr(a); }
        { int a = r[13] + 188; int n = r[13] + 188; r[3] = m.ldr(a); }
        r[0] = r[13] + 16;
        { int b = r[0]; int a = b + 0; m.write32(a + 0, r[1]); m.write32(a + 4, r[2]); m.write32(a + 8, r[3]); }
        { int a = r[13] + 200; int n = r[13] + 200; r[2] = m.ldr(a); }
        { int a = r[13] + 12; int n = r[13] + 12; m.write32(a, r[10]); }
        { int a = r[13] + 212; int n = r[13] + 212; r[3] = m.ldr(a); }
        { int b = r[13]; int a = b + 4; m.write32(a + 0, r[2]); m.write32(a + 4, r[3]); }
        { int a = r[13] + 0; int n = r[13] + 0; m.write32(a, r[11]); }
        { int a = r[13] + 220; int n = r[13] + 220; r[0] = m.ldr(a); }
        { int a = r[13] + 204; int n = r[13] + 204; r[2] = m.ldr(a); }
        { int a = r[13] + 216; int n = r[13] + 216; r[3] = m.ldr(a); }
        r[1] = r[8];
        { r[14] = 215396; r[15] = 181956; }
        return 17;
    }
    private static int b34964(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { r[15] = 218192; }
        return 1;
    }
    private static int b35450(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[13] + 152; int n = r[13] + 152; r[12] = m.ldr(a); }
        r[12] = r[12] + 1;
        { int a = r[13] + 152; int n = r[13] + 152; m.write32(a, r[12]); }
        { int a = r[13] + 88; int n = r[13] + 88; r[0] = m.ldr(a); }
        { int a = r[13] + 152; int n = r[13] + 152; r[12] = m.ldr(a); }
        c.sub(r[12], r[0]);
        r[15] = 218220; if (((c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) { r[15] = 214024; }
        return 7;
    }
    private static int b3545c(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[13] + 88; int n = r[13] + 88; r[0] = m.ldr(a); }
        { int a = r[13] + 152; int n = r[13] + 152; r[12] = m.ldr(a); }
        c.sub(r[12], r[0]);
        r[15] = 218220; if (((c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) { r[15] = 214024; }
        return 4;
    }
    private static int b3546c(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[13] = r[13] + 272;
        r[15] = 218228; { int b = r[13]; int a = b + 0; r[4] = m.read32(a + 0); r[5] = m.read32(a + 4); r[6] = m.read32(a + 8); r[7] = m.read32(a + 12); r[8] = m.read32(a + 16); r[10] = m.read32(a + 20); r[11] = m.read32(a + 24); int t = m.read32(a + 28); r[13] = b + 32; c.state.branchExchange(t); }
        return 2;
    }
    private static int b35568(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[5] = r[0] * r[11] + r[8];
        { int a = r[4] + 96; int n = r[4] + 96; r[0] = m.ldr(a); }
        { int a = r[0] + (r[5] << 2); int n = r[0] + (r[5] << 2); r[7] = m.ldr(a); }
        r[0] = r[7];
        { r[14] = 218492; r[15] = 151132; }
        return 5;
    }
    private static int b3557c(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[2] = r[0];
        { int a = r[4] + 100; int n = r[4] + 100; r[0] = m.ldr(a); }
        r[1] = 0;
        r[0] = r[0] + (r[5] << 1);
        { int a = r[0] + 0; int n = r[0] + 0; r[12] = (short) m.read16(a); }
        { int a = r[4] + 104; int n = r[4] + 104; r[0] = m.ldr(a); }
        c.sub(r[7], 0);
        r[0] = r[0] + (r[5] << 1);
        { int a = r[0] + 0; int n = r[0] + 0; r[0] = (short) m.read16(a); }
        r[15] = 218532; if (((c.state.cpsr & 0x40000000) != 0)) { r[15] = 218996; }
        return 10;
    }
    private static int b355a4(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[15] = 218532; c.step(); if (c.halted || r[15] != 218536 || c.stopReason.length() != 0) return 0;
        r[15] = 218540; if ((c.state.cpsr < 0)) { r[15] = 218996; }
        return 1;
    }
    private static int b355ac(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        c.sub(r[2], 3);
        r[15] = 218548; if (((c.state.cpsr & 0x40000000) == 0)) { r[15] = 218720; }
        return 2;
    }
    private static int b355b4(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = 218556 + 1516; int n = 218556 + 1516; r[3] = m.ldr(a); }
        r[2] = (r[7] << 13);
        r[3] = r[3] + r[9];
        { int a = r[3] + 0; int n = r[3] + 0; r[3] = m.ldr(a); }
        r[14] = (r[7] << 16);
        r[14] = (r[14] >>> 16);
        r[2] = (r[2] >>> 30);
        c.add(r[3], 1);
        r[15] = 218584; if (((c.state.cpsr & 0x40000000) != 0)) { r[15] = 218688; }
        return 9;
    }
    private static int b3561c(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[3] = r[0] + r[12];
        { int a = r[13] + 0; int n = r[13] + 0; m.write32(a, r[3]); }
        r[3] = r[6];
        r[2] = r[10];
        { r[15] = 218984; }
        return 5;
    }
    private static int b35640(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int b = r[13]; int a = b + 4; m.write32(a + 0, r[0]); m.write32(a + 4, r[1]); m.write32(a + 8, r[2]); m.write32(a + 12, r[5]); }
        c.sub(r[2], 0);
        r[15] = 218700; if (((c.state.cpsr & 0x40000000) != 0)) { r[15] = 218712; }
        return 3;
    }
    private static int b35658(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[4] + 112; int n = r[4] + 112; r[0] = m.ldr(a); }
        { r[15] = 218652; }
        return 2;
    }
    private static int b35768(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[1] = r[14];
        r[0] = r[4];
        { r[14] = 218996; r[15] = 213736; }
        return 3;
    }
    private static int b35774(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[8] = r[8] + 1;
        { int a = 219008 + 1076; int n = 219008 + 1076; r[0] = m.ldr(a); }
        r[0] = r[0] + r[9];
        { int a = r[0] + 0; int n = r[0] + 0; r[0] = m.ldr(a); }
        c.sub(r[8], r[0]);
        r[15] = 219020; if (((c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) { r[15] = 218472; }
        return 6;
    }
    private static int b35778(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = 219008 + 1076; int n = 219008 + 1076; r[0] = m.ldr(a); }
        r[0] = r[0] + r[9];
        { int a = r[0] + 0; int n = r[0] + 0; r[0] = m.ldr(a); }
        c.sub(r[8], r[0]);
        r[15] = 219020; if (((c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) { r[15] = 218472; }
        return 5;
    }
    private static int b35a38(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[0] = r[10] + r[4];
        { int a = r[13] + 12; int n = r[13] + 12; m.write32(a, r[0]); }
        c.sub(r[0], 320);
        r[15] = 219720; if (((c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) { r[15] = 219860; }
        return 4;
    }
    private static int b35a48(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[13] + 8; int n = r[13] + 8; r[0] = m.ldr(a); }
        r[1] = r[4] * r[0] + r[6];
        r[0] = r[8];
        { r[14] = 219736; r[15] = 297144; }
        return 4;
    }
    private static int b35a58(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[13] + 48; int n = r[13] + 48; r[1] = m.ldr(a); }
        r[7] = r[0] + r[1];
        { int a = r[13] + 4; int n = r[13] + 4; r[0] = m.ldr(a); }
        r[1] = r[4] * r[0] + r[6];
        r[0] = r[8];
        { r[14] = 219760; r[15] = 297144; }
        return 6;
    }
    private static int b35a70(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[13] + 60; int n = r[13] + 60; r[1] = m.ldr(a); }
        r[0] = r[0] + r[1];
        r[11] = r[0] - r[7];
        r[0] = r[11] - 18;
        r[15] = 219776; c.step(); if (c.halted || r[15] != 219780 || c.stopReason.length() != 0) return 4;
        r[15] = 219784; if ((c.state.cpsr < 0)) { r[15] = 219848; }
        return 5;
    }
    private static int b35a88(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = 219792 + 324; int n = 219792 + 324; r[0] = m.ldr(a); }
        c.sub(r[5], 198);
        r[0] = r[0] + r[9];
        { int a = r[0] + 0; int n = r[0] + 0; r[0] = m.ldr(a); }
        if (((c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) r[5] = 197;
        { int a = r[0] + (r[5] << 2); int n = r[0] + (r[5] << 2); r[0] = m.ldr(a); }
        { r[14] = 219812; r[15] = 265488; }
        return 7;
    }
    private static int b35aa4(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[0] = r[0] - r[11];
        r[1] = r[7] - (r[0] >> 1);
        { int a = 219828 + 288; int n = 219828 + 288; r[0] = m.ldr(a); }
        r[3] = 20;
        r[0] = r[0] + r[9];
        { int a = r[0] + 0; int n = r[0] + 0; r[0] = m.ldr(a); }
        { int a = r[0] + (r[5] << 2); int n = r[0] + (r[5] << 2); r[0] = m.ldr(a); }
        { int a = r[13] + 12; int n = r[13] + 12; r[2] = m.ldr(a); }
        { r[14] = 219848; r[15] = 233340; }
        return 9;
    }
    private static int b35ac8(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[4] = r[4] + 1;
        c.sub(r[4], r[6]);
        r[15] = 219860; if (((c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) { r[15] = 219704; }
        return 3;
    }
    private static int b35acc(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        c.sub(r[4], r[6]);
        r[15] = 219860; if (((c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) { r[15] = 219704; }
        return 2;
    }
    private static int b372fc(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        c.sub(r[0], r[1]);
        if (((c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) r[0] = r[1];
        r[15] = 226056; c.state.branchExchange(r[14]);
        return 3;
    }
    private static int b37308(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        c.sub(r[0], r[1]);
        if ((((c.state.cpsr & 0x40000000) != 0) || (c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) r[0] = r[1];
        r[15] = 226068; c.state.branchExchange(r[14]);
        return 3;
    }
    private static int b37314(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[1] = (r[0] << 8);
        r[0] = 360;
        { r[15] = 297144; }
        return 3;
    }
    private static int b37320(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int b = r[13]; int a = b - 16; m.write32(a + 0, r[3]); m.write32(a + 4, r[4]); m.write32(a + 8, r[5]); m.write32(a + 12, r[14]); r[13] = b - 16; }
        r[4] = r[0];
        c.sub(r[0], 0);
        if (((c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) r[4] = 0 - r[4];
        r[0] = 360;
        { r[14] = 226104; r[15] = 226068; }
        return 6;
    }
    private static int b37338(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[0] = r[0] - 1;
        r[4] = r[0] & r[4];
        r[0] = 90;
        { r[14] = 226120; r[15] = 226068; }
        return 4;
    }
    private static int b37348(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = 226128 + 1132; int n = 226128 + 1132; r[5] = m.ldr(a); }
        c.sub(r[0], r[4]);
        r[5] = r[5] + r[9];
        if (((c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) { int a = r[5] + 4; int n = r[5] + 4; r[0] = m.ldr(a); }
        if (((c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) { int a = r[0] + (r[4] << 2); int n = r[0] + (r[4] << 2); r[0] = m.ldr(a); }
        r[15] = 226144; if (((c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) { r[15] = 226216; }
        return 6;
    }
    private static int b373a8(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[15] = 226220; { int b = r[13]; int a = b + 0; r[3] = m.read32(a + 0); r[4] = m.read32(a + 4); r[5] = m.read32(a + 8); int t = m.read32(a + 12); r[13] = b + 16; c.state.branchExchange(t); }
        return 1;
    }
    private static int b3777c(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[0] = r[0] + 128;
        r[0] = (r[0] >> 8);
        r[15] = 227208; c.state.branchExchange(r[14]);
        return 3;
    }
    private static int b37788(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        c.sub(r[0], 0);
        if ((((c.state.cpsr & 0x40000000) != 0) || (c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) r[0] = 0 - r[0];
        r[15] = 227220; c.state.branchExchange(r[14]);
        return 3;
    }
    private static int b37bf0(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[1] = r[0];
        { int a = 228348 + 2168; int n = 228348 + 2168; r[0] = m.ldr(a); }
        r[0] = r[0] + r[9];
        { int a = r[0] + 0; int n = r[0] + 0; r[0] = m.ldr(a); }
        { r[15] = 253728; }
        return 5;
    }
    private static int b37d88(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = 228752 + 1768; int n = 228752 + 1768; r[1] = m.ldr(a); }
        r[1] = r[1] + r[9];
        { int a = r[1] + 0; int n = r[1] + 0; r[1] = m.ldr(a); }
        c.sub(r[1], 0);
        if (((c.state.cpsr & 0x40000000) != 0)) c.sub(r[0], 0);
        if (((c.state.cpsr & 0x40000000) == 0)) r[0] = 1;
        if (((c.state.cpsr & 0x40000000) != 0)) r[0] = 0;
        r[15] = 228776; c.state.branchExchange(r[14]);
        return 8;
    }
    private static int b37da8(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int b = r[13]; int a = b - 24; m.write32(a + 0, r[4]); m.write32(a + 4, r[5]); m.write32(a + 8, r[6]); m.write32(a + 12, r[7]); m.write32(a + 16, r[8]); m.write32(a + 20, r[14]); r[13] = b - 24; }
        { int a = 228788 + 1732; int n = 228788 + 1732; r[8] = m.ldr(a); }
        r[13] = r[13] - 24;
        { int a = r[13] + 48; int n = r[13] + 48; r[4] = m.ldr(a); }
        r[7] = r[1];
        r[8] = r[8] + r[9];
        { int a = r[8] + 0; int n = r[8] + 0; r[1] = m.ldr(a); }
        r[6] = r[3];
        r[5] = r[2];
        c.sub(r[1], 0);
        r[15] = 228820; if (((c.state.cpsr & 0x40000000) != 0)) { r[15] = 228896; }
        return 11;
    }
    private static int b37e18(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[13] = r[13] + 24;
        r[15] = 228896; { int b = r[13]; int a = b + 0; r[4] = m.read32(a + 0); r[5] = m.read32(a + 4); r[6] = m.read32(a + 8); r[7] = m.read32(a + 12); r[8] = m.read32(a + 16); int t = m.read32(a + 20); r[13] = b + 24; c.state.branchExchange(t); }
        return 2;
    }
    private static int b37e20(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[3] = r[6];
        r[2] = r[5];
        r[1] = r[7];
        { int a = r[13] + 0; int n = r[13] + 0; m.write32(a, r[4]); }
        { r[14] = 228916; r[15] = 254616; }
        return 5;
    }
    private static int b37e34(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { r[15] = 228888; }
        return 1;
    }
    private static int b37ecc(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int b = r[13]; int a = b - 28; m.write32(a + 0, r[4]); m.write32(a + 4, r[5]); m.write32(a + 8, r[6]); m.write32(a + 12, r[7]); m.write32(a + 16, r[8]); m.write32(a + 20, r[10]); m.write32(a + 24, r[14]); r[13] = b - 28; }
        r[13] = r[13] - 36;
        r[8] = r[0];
        { int a = 229088 + 1432; int n = 229088 + 1432; r[0] = m.ldr(a); }
        r[10] = r[2];
        { int a = r[13] + 88; int n = r[13] + 88; r[2] = m.ldr(a); }
        { int a = r[13] + 92; int n = r[13] + 92; r[3] = m.ldr(a); }
        { int a = r[13] + 64; int n = r[13] + 64; r[5] = m.ldr(a); }
        { int a = r[13] + 68; int n = r[13] + 68; r[6] = m.ldr(a); }
        { int a = r[13] + 80; int n = r[13] + 80; r[7] = m.ldr(a); }
        r[0] = r[0] + r[9];
        { int a = r[0] + 0; int n = r[0] + 0; r[12] = m.ldr(a); }
        r[4] = r[1];
        c.sub(r[12], 0);
        r[15] = 229128; if (((c.state.cpsr & 0x40000000) != 0)) { r[15] = 229220; }
        return 15;
    }
    private static int b37f5c(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[13] = r[13] + 36;
        r[15] = 229220; { int b = r[13]; int a = b + 0; r[4] = m.read32(a + 0); r[5] = m.read32(a + 4); r[6] = m.read32(a + 8); r[7] = m.read32(a + 12); r[8] = m.read32(a + 16); r[10] = m.read32(a + 20); int t = m.read32(a + 24); r[13] = b + 28; c.state.branchExchange(t); }
        return 2;
    }
    private static int b37f64(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = 229228 + 1308; int n = 229228 + 1308; r[1] = m.ldr(a); }
        r[0] = r[2] & 7;
        r[1] = r[1] + r[9];
        { int a = r[1] + (r[0] << 2); int n = r[1] + (r[0] << 2); r[3] = m.ldr(a); }
        r[1] = r[13] + 72;
        r[0] = r[4];
        r[2] = r[13] + 76;
        { r[14] = 229252; r[15] = 261092; }
        return 8;
    }
    private static int b37f84(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[13] + 72; int n = r[13] + 72; r[1] = m.ldr(a); }
        { int a = r[13] + 76; int n = r[13] + 76; r[2] = m.ldr(a); }
        r[0] = r[13] + 8;
        { int b = r[0]; int a = b + 0; m.write32(a + 0, r[1]); m.write32(a + 4, r[2]); m.write32(a + 8, r[7]); }
        r[3] = r[1];
        r[1] = r[4];
        { int b = r[13]; int a = b + 0; m.write32(a + 0, r[5]); m.write32(a + 4, r[6]); }
        r[2] = r[10];
        r[0] = r[8];
        { r[14] = 229292; r[15] = 260244; }
        return 10;
    }
    private static int b37fac(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { r[15] = 229212; }
        return 1;
    }
    private static int b37fb0(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int b = r[13]; int a = b - 32; m.write32(a + 0, r[4]); m.write32(a + 4, r[5]); m.write32(a + 8, r[6]); m.write32(a + 12, r[7]); m.write32(a + 16, r[8]); m.write32(a + 20, r[10]); m.write32(a + 24, r[11]); m.write32(a + 28, r[14]); r[13] = b - 32; }
        r[13] = r[13] - 40;
        r[10] = r[2];
        r[2] = r[13] + 92;
        r[7] = r[0];
        r[8] = r[1];
        { int b = r[2]; int a = b + 0; r[0] = m.read32(a + 0); r[1] = m.read32(a + 4); r[2] = m.read32(a + 8); }
        r[6] = r[13] + 80;
        { int b = r[6]; int a = b + 0; r[4] = m.read32(a + 0); r[5] = m.read32(a + 4); r[6] = m.read32(a + 8); }
        { int a = r[13] + 20; int n = r[13] + 20; m.write32(a, r[0]); }
        r[11] = r[3];
        r[3] = 1;
        r[0] = r[7];
        r[7] = r[13] + 8;
        { int a = r[13] + 32; int n = r[13] + 32; m.write32(a, r[3]); }
        { int a = r[13] + 72; int n = r[13] + 72; r[12] = m.ldr(a); }
        { int a = r[13] + 76; int n = r[13] + 76; r[14] = m.ldr(a); }
        { int a = r[13] + 24; int n = r[13] + 24; m.write32(a, r[1]); }
        { int a = r[13] + 28; int n = r[13] + 28; m.write32(a, r[2]); }
        { int b = r[7]; int a = b + 0; m.write32(a + 0, r[4]); m.write32(a + 4, r[5]); m.write32(a + 8, r[6]); }
        { int b = r[13]; int a = b + 0; m.write32(a + 0, r[12]); m.write32(a + 4, r[14]); }
        r[2] = r[10];
        r[1] = r[8];
        r[3] = r[11];
        { r[14] = 229396; r[15] = 229068; }
        return 25;
    }
    private static int b38014(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[13] = r[13] + 40;
        r[15] = 229404; { int b = r[13]; int a = b + 0; r[4] = m.read32(a + 0); r[5] = m.read32(a + 4); r[6] = m.read32(a + 8); r[7] = m.read32(a + 12); r[8] = m.read32(a + 16); r[10] = m.read32(a + 20); r[11] = m.read32(a + 24); int t = m.read32(a + 28); r[13] = b + 32; c.state.branchExchange(t); }
        return 2;
    }
    private static int b3801c(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int b = r[13]; int a = b - 28; m.write32(a + 0, r[4]); m.write32(a + 4, r[5]); m.write32(a + 8, r[6]); m.write32(a + 12, r[7]); m.write32(a + 16, r[8]); m.write32(a + 20, r[10]); m.write32(a + 24, r[14]); r[13] = b - 28; }
        r[13] = r[13] - 36;
        r[8] = r[2];
        r[2] = r[13] + 80;
        r[7] = r[1];
        r[6] = r[0];
        { int b = r[2]; int a = b + 0; r[0] = m.read32(a + 0); r[1] = m.read32(a + 4); r[2] = m.read32(a + 8); }
        { int a = r[13] + 72; int n = r[13] + 72; r[4] = m.ldr(a); }
        { int a = r[13] + 76; int n = r[13] + 76; r[5] = m.ldr(a); }
        r[10] = r[3];
        r[3] = ~0;
        { int a = r[13] + 64; int n = r[13] + 64; r[12] = m.ldr(a); }
        { int a = r[13] + 28; int n = r[13] + 28; m.write32(a, r[3]); }
        { int a = r[13] + 68; int n = r[13] + 68; r[14] = m.ldr(a); }
        { int a = r[13] + 16; int n = r[13] + 16; m.write32(a, r[0]); }
        { int a = r[13] + 20; int n = r[13] + 20; m.write32(a, r[1]); }
        { int a = r[13] + 24; int n = r[13] + 24; m.write32(a, r[2]); }
        { int a = r[13] + 8; int n = r[13] + 8; m.write32(a, r[4]); }
        { int a = r[13] + 12; int n = r[13] + 12; m.write32(a, r[5]); }
        { int b = r[13]; int a = b + 0; m.write32(a + 0, r[12]); m.write32(a + 4, r[14]); }
        r[2] = r[8];
        r[1] = r[7];
        r[0] = r[6];
        r[3] = r[10];
        { r[14] = 229504; r[15] = 229296; }
        return 25;
    }
    private static int b38080(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[13] = r[13] + 36;
        r[15] = 229512; { int b = r[13]; int a = b + 0; r[4] = m.read32(a + 0); r[5] = m.read32(a + 4); r[6] = m.read32(a + 8); r[7] = m.read32(a + 12); r[8] = m.read32(a + 16); r[10] = m.read32(a + 20); int t = m.read32(a + 24); r[13] = b + 28; c.state.branchExchange(t); }
        return 2;
    }
    private static int b38088(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int b = r[13]; int a = b - 24; m.write32(a + 0, r[4]); m.write32(a + 4, r[5]); m.write32(a + 8, r[6]); m.write32(a + 12, r[7]); m.write32(a + 16, r[8]); m.write32(a + 20, r[14]); r[13] = b - 24; }
        r[13] = r[13] - 32;
        r[6] = r[1];
        r[5] = r[0];
        { int a = r[13] + 68; int n = r[13] + 68; r[0] = m.ldr(a); }
        { int a = r[13] + 72; int n = r[13] + 72; r[1] = m.ldr(a); }
        { int a = r[13] + 64; int n = r[13] + 64; r[4] = m.ldr(a); }
        r[8] = r[3];
        r[7] = r[2];
        r[2] = 1;
        r[3] = 0;
        { int a = r[13] + 56; int n = r[13] + 56; r[12] = m.ldr(a); }
        { int a = r[13] + 24; int n = r[13] + 24; m.write32(a, r[3]); }
        { int a = r[13] + 20; int n = r[13] + 20; m.write32(a, r[2]); }
        { int a = r[13] + 60; int n = r[13] + 60; r[14] = m.ldr(a); }
        { int a = r[13] + 12; int n = r[13] + 12; m.write32(a, r[0]); }
        { int a = r[13] + 16; int n = r[13] + 16; m.write32(a, r[1]); }
        { int a = r[13] + 8; int n = r[13] + 8; m.write32(a, r[4]); }
        { int b = r[13]; int a = b + 0; m.write32(a + 0, r[12]); m.write32(a + 4, r[14]); }
        r[1] = r[6];
        r[0] = r[5];
        r[2] = r[7];
        r[3] = r[8];
        { r[14] = 229608; r[15] = 229404; }
        return 24;
    }
    private static int b380e8(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[13] = r[13] + 32;
        r[15] = 229616; { int b = r[13]; int a = b + 0; r[4] = m.read32(a + 0); r[5] = m.read32(a + 4); r[6] = m.read32(a + 8); r[7] = m.read32(a + 12); r[8] = m.read32(a + 16); int t = m.read32(a + 20); r[13] = b + 24; c.state.branchExchange(t); }
        return 2;
    }
    private static int b38540(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = 230728 + 1884; int n = 230728 + 1884; r[1] = m.ldr(a); }
        { int b = r[13]; int a = b - 8; m.write32(a + 0, r[3]); m.write32(a + 4, r[14]); r[13] = b - 8; }
        r[1] = r[1] + r[9];
        { int a = r[1] + 0; int n = r[1] + 0; r[1] = m.ldr(a); }
        c.sub(r[1], 10);
        if (((c.state.cpsr & 0x40000000) == 0)) { int b = r[13]; int a = b + 0; r[3] = m.read32(a + 0); r[14] = m.read32(a + 4); r[13] = b + 8; }
        r[15] = 230748; if (((c.state.cpsr & 0x40000000) == 0)) { r[15] = 252852; }
        return 7;
    }
    private static int b38568(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int b = r[13]; int a = b - 16; m.write32(a + 0, r[4]); m.write32(a + 4, r[5]); m.write32(a + 8, r[6]); m.write32(a + 12, r[14]); r[13] = b - 16; }
        r[4] = r[0];
        { r[14] = 230772; r[15] = 230720; }
        return 3;
    }
    private static int b38574(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[5] = r[0] & 255;
        r[0] = r[4];
        { r[14] = 230784; r[15] = 230720; }
        return 3;
    }
    private static int b38580(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[0] = r[0] & 255;
        r[5] = r[5] | (r[0] << 8);
        r[0] = r[4];
        { r[14] = 230800; r[15] = 230720; }
        return 4;
    }
    private static int b38590(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[0] = (r[0] << 24);
        r[6] = (r[0] >>> 8);
        r[0] = r[4];
        { r[14] = 230816; r[15] = 230720; }
        return 4;
    }
    private static int b385a0(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[0] = r[6] | (r[0] << 24);
        r[0] = r[5] | r[0];
        r[15] = 230828; { int b = r[13]; int a = b + 0; r[4] = m.read32(a + 0); r[5] = m.read32(a + 4); r[6] = m.read32(a + 8); int t = m.read32(a + 12); r[13] = b + 16; c.state.branchExchange(t); }
        return 3;
    }
    private static int b38a64(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[0] = r[5];
        { r[14] = 232044; r[15] = 230760; }
        return 2;
    }
    private static int b38a6c(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[7] + (r[6] << 2); int n = r[7] + (r[6] << 2); m.write32(a, r[0]); }
        r[6] = r[6] + 1;
        c.sub(r[6], r[4]);
        r[15] = 232060; if (((c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) { r[15] = 232036; }
        return 4;
    }
    private static int b38a74(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        c.sub(r[6], r[4]);
        r[15] = 232060; if (((c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) { r[15] = 232036; }
        return 2;
    }
    private static int b38c3c(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int b = r[13]; int a = b - 8; m.write32(a + 0, r[3]); m.write32(a + 4, r[14]); r[13] = b - 8; }
        { int a = 232520 + 96; int n = 232520 + 96; r[14] = m.ldr(a); }
        r[12] = r[3];
        { int a = r[13] + 8; int n = r[13] + 8; r[3] = m.ldr(a); }
        r[14] = r[14] + r[9];
        { int a = r[14] + 0; int n = r[14] + 0; r[14] = m.ldr(a); }
        c.sub(r[14], 0);
        r[15] = 232540; if (((c.state.cpsr & 0x40000000) != 0)) { r[15] = 232592; }
        return 8;
    }
    private static int b38c8c(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[15] = 232592; { int b = r[13]; int a = b + 0; r[3] = m.read32(a + 0); int t = m.read32(a + 4); r[13] = b + 8; c.state.branchExchange(t); }
        return 1;
    }
    private static int b38c90(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[13] + 0; int n = r[13] + 0; m.write32(a, r[3]); }
        r[3] = r[12];
        { r[14] = 232604; r[15] = 255808; }
        return 3;
    }
    private static int b38c9c(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { r[15] = 232588; }
        return 1;
    }
    private static int b38cbc(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int b = r[13]; int a = b - 16; m.write32(a + 0, r[1]); m.write32(a + 4, r[2]); m.write32(a + 8, r[3]); m.write32(a + 12, r[14]); r[13] = b - 16; }
        r[12] = r[2];
        r[2] = r[3];
        r[3] = 1;
        { int b = r[13]; int a = b + 0; m.write32(a + 0, r[2]); m.write32(a + 4, r[3]); }
        r[2] = r[1];
        r[1] = r[0];
        { int a = 232672 + 2660; int n = 232672 + 2660; r[0] = m.ldr(a); }
        r[3] = r[12];
        r[0] = r[0] + r[9];
        { int a = r[0] + 0; int n = r[0] + 0; r[0] = m.ldr(a); }
        { r[14] = 232684; r[15] = 232508; }
        return 12;
    }
    private static int b38cec(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[15] = 232688; { int b = r[13]; int a = b + 0; r[1] = m.read32(a + 0); r[2] = m.read32(a + 4); r[3] = m.read32(a + 8); int t = m.read32(a + 12); r[13] = b + 16; c.state.branchExchange(t); }
        return 1;
    }
    private static int b38d18(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = 232736 + 2600; int n = 232736 + 2600; r[1] = m.ldr(a); }
        r[1] = r[1] + r[9];
        { int a = r[1] + 0; int n = r[1] + 0; r[1] = m.ldr(a); }
        c.sub(r[1], 0);
        r[15] = 232748; if (((c.state.cpsr & 0x40000000) != 0)) { r[15] = 259792; }
        return 5;
    }
    private static int b38d3c(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = 232772 + 2560; int n = 232772 + 2560; r[0] = m.ldr(a); }
        r[1] = 1;
        r[0] = r[0] + r[9];
        { int a = r[0] + 0; int n = r[0] + 0; r[0] = m.ldr(a); }
        { r[15] = 232728; }
        return 5;
    }
    private static int b38d50(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = 232792 + 2540; int n = 232792 + 2540; r[0] = m.ldr(a); }
        r[0] = r[0] + r[9];
        { int a = r[0] + 0; int n = r[0] + 0; r[0] = m.ldr(a); }
        { r[15] = 232764; }
        return 4;
    }
    private static int b38d60(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = 232808 + 2528; int n = 232808 + 2528; r[1] = m.ldr(a); }
        r[1] = r[1] + r[9];
        { int a = r[1] + 0; int n = r[1] + 0; r[1] = m.ldr(a); }
        c.sub(r[1], 0);
        r[15] = 232820; if (((c.state.cpsr & 0x40000000) != 0)) { r[15] = 259808; }
        return 5;
    }
    private static int b38d84(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = 232844 + 2488; int n = 232844 + 2488; r[0] = m.ldr(a); }
        r[1] = 1;
        r[0] = r[0] + r[9];
        { int a = r[0] + 0; int n = r[0] + 0; r[0] = m.ldr(a); }
        { r[15] = 232800; }
        return 5;
    }
    private static int b38d98(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = 232864 + 2468; int n = 232864 + 2468; r[0] = m.ldr(a); }
        r[0] = r[0] + r[9];
        { int a = r[0] + 0; int n = r[0] + 0; r[0] = m.ldr(a); }
        { r[15] = 232836; }
        return 4;
    }
    private static int b38da8(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = 232880 + 2456; int n = 232880 + 2456; r[1] = m.ldr(a); }
        r[1] = r[1] + r[9];
        { int a = r[1] + 0; int n = r[1] + 0; r[1] = m.ldr(a); }
        c.sub(r[1], 0);
        r[15] = 232892; if (((c.state.cpsr & 0x40000000) != 0)) { r[15] = 259824; }
        return 5;
    }
    private static int b38dcc(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = 232916 + 2416; int n = 232916 + 2416; r[0] = m.ldr(a); }
        r[1] = 1;
        r[0] = r[0] + r[9];
        { int a = r[0] + 0; int n = r[0] + 0; r[0] = m.ldr(a); }
        { r[15] = 232872; }
        return 5;
    }
    private static int b38de0(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = 232936 + 2396; int n = 232936 + 2396; r[0] = m.ldr(a); }
        r[0] = r[0] + r[9];
        { int a = r[0] + 0; int n = r[0] + 0; r[0] = m.ldr(a); }
        { r[15] = 232908; }
        return 4;
    }
    private static int b38df0(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = 232952 + 2384; int n = 232952 + 2384; r[1] = m.ldr(a); }
        r[1] = r[1] + r[9];
        { int a = r[1] + 0; int n = r[1] + 0; r[1] = m.ldr(a); }
        c.sub(r[1], 0);
        r[15] = 232964; if (((c.state.cpsr & 0x40000000) != 0)) { r[15] = 259840; }
        return 5;
    }
    private static int b38e14(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[1] = 1;
        { r[15] = 232944; }
        return 2;
    }
    private static int b38e1c(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = 232996 + 2336; int n = 232996 + 2336; r[0] = m.ldr(a); }
        r[0] = r[0] + r[9];
        { int a = r[0] + 0; int n = r[0] + 0; r[0] = m.ldr(a); }
        { r[15] = 232980; }
        return 4;
    }
    private static int b38e30(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int b = r[13]; int a = b - 48; m.write32(a + 0, r[0]); m.write32(a + 4, r[1]); m.write32(a + 8, r[2]); m.write32(a + 12, r[3]); m.write32(a + 16, r[4]); m.write32(a + 20, r[5]); m.write32(a + 24, r[6]); m.write32(a + 28, r[7]); m.write32(a + 32, r[8]); m.write32(a + 36, r[10]); m.write32(a + 40, r[11]); m.write32(a + 44, r[14]); r[13] = b - 48; }
        { int a = 233020 + 2316; int n = 233020 + 2316; r[0] = m.ldr(a); }
        r[13] = r[13] - 24;
        r[7] = r[3];
        { int a = r[13] + 72; int n = r[13] + 72; r[3] = m.ldr(a); }
        r[0] = r[0] + r[9];
        { int a = r[0] + 0; int n = r[0] + 0; r[0] = m.ldr(a); }
        r[10] = r[1];
        r[8] = r[2];
        c.sub(r[0], 0);
        r[15] = 233052; if (((c.state.cpsr & 0x40000000) != 0)) { r[15] = 233272; }
        return 11;
    }
    private static int b38f30(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[13] = r[13] + 40;
        r[15] = 233272; { int b = r[13]; int a = b + 0; r[4] = m.read32(a + 0); r[5] = m.read32(a + 4); r[6] = m.read32(a + 8); r[7] = m.read32(a + 12); r[8] = m.read32(a + 16); r[10] = m.read32(a + 20); r[11] = m.read32(a + 24); int t = m.read32(a + 28); r[13] = b + 32; c.state.branchExchange(t); }
        return 2;
    }
    private static int b38f38(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[13] + 0; int n = r[13] + 0; m.write32(a, r[3]); }
        r[3] = r[7];
        r[2] = r[8];
        r[1] = r[10];
        { int a = r[13] + 24; int n = r[13] + 24; r[0] = m.ldr(a); }
        { r[14] = 233296; r[15] = 255256; }
        return 6;
    }
    private static int b38f50(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { r[15] = 233264; }
        return 1;
    }
    private static int b38f54(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int b = r[13]; int a = b - 16; m.write32(a + 0, r[1]); m.write32(a + 4, r[2]); m.write32(a + 8, r[3]); m.write32(a + 12, r[14]); r[13] = b - 16; }
        r[12] = r[2];
        { int a = r[13] + 16; int n = r[13] + 16; r[2] = m.ldr(a); }
        r[14] = r[3];
        r[3] = 1;
        { int b = r[13]; int a = b + 0; m.write32(a + 0, r[2]); m.write32(a + 4, r[3]); }
        r[3] = r[14];
        r[2] = r[12];
        { r[14] = 233336; r[15] = 233008; }
        return 9;
    }
    private static int b38f78(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[15] = 233340; { int b = r[13]; int a = b + 0; r[1] = m.read32(a + 0); r[2] = m.read32(a + 4); r[3] = m.read32(a + 8); int t = m.read32(a + 12); r[13] = b + 16; c.state.branchExchange(t); }
        return 1;
    }
    private static int b38f7c(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int b = r[13]; int a = b - 8; m.write32(a + 0, r[3]); m.write32(a + 4, r[14]); r[13] = b - 8; }
        { int a = r[13] + 0; int n = r[13] + 0; m.write32(a, r[3]); }
        r[3] = r[2];
        r[2] = r[1];
        r[1] = r[0];
        { int a = 233368 + 1964; int n = 233368 + 1964; r[0] = m.ldr(a); }
        r[0] = r[0] + r[9];
        { int a = r[0] + 0; int n = r[0] + 0; r[0] = m.ldr(a); }
        { r[14] = 233376; r[15] = 233300; }
        return 9;
    }
    private static int b38fa0(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[15] = 233380; { int b = r[13]; int a = b + 0; r[3] = m.read32(a + 0); int t = m.read32(a + 4); r[13] = b + 8; c.state.branchExchange(t); }
        return 1;
    }
    private static int b39378(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = 234368 + 964; int n = 234368 + 964; r[0] = m.ldr(a); }
        r[0] = r[0] + r[9];
        { int a = r[0] + 28; int n = r[0] + 28; r[0] = m.ldr(a); }
        { r[15] = 252852; }
        return 4;
    }
    private static int b393dc(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = 234468 + 900; int n = 234468 + 900; r[0] = m.ldr(a); }
        r[0] = r[0] + r[9];
        { int a = r[0] + 4; int n = r[0] + 4; r[0] = m.ldr(a); }
        r[15] = 234476; c.state.branchExchange(r[14]);
        return 4;
    }
    private static int b397d8(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int b = r[13]; int a = b - 40; m.write32(a + 0, r[2]); m.write32(a + 4, r[3]); m.write32(a + 8, r[4]); m.write32(a + 12, r[5]); m.write32(a + 16, r[6]); m.write32(a + 20, r[7]); m.write32(a + 24, r[8]); m.write32(a + 28, r[10]); m.write32(a + 32, r[11]); m.write32(a + 36, r[14]); r[13] = b - 40; }
        r[10] = r[1];
        r[1] = r[2];
        { int a = r[13] + 48; int n = r[13] + 48; r[2] = m.ldr(a); }
        r[11] = r[3];
        r[3] = 256 - r[2];
        r[4] = r[3] * r[3];
        { int a = r[13] + 40; int n = r[13] + 40; r[12] = m.ldr(a); }
        r[5] = r[2] * r[2];
        r[6] = r[2] * r[3];
        { int a = r[13] + 44; int n = r[13] + 44; r[7] = m.ldr(a); }
        { int b = r[13]; int a = b + 0; m.write32(a + 0, r[4]); m.write32(a + 4, r[5]); }
        r[2] = r[12];
        r[3] = r[6];
        { r[14] = 235540; r[15] = 237244; }
        return 15;
    }
    private static int b39814(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = 235548 + 1736; int n = 235548 + 1736; r[8] = m.ldr(a); }
        r[3] = r[6];
        r[8] = r[8] + r[9];
        { int a = r[8] + 84; int n = r[8] + 84; m.write32(a, r[0]); }
        { int b = r[13]; int a = b + 0; m.write32(a + 0, r[4]); m.write32(a + 4, r[5]); }
        r[0] = r[10];
        r[2] = r[7];
        r[1] = r[11];
        { r[14] = 235576; r[15] = 237244; }
        return 9;
    }
    private static int b39838(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[8] + 80; int n = r[8] + 80; m.write32(a, r[0]); }
        r[15] = 235584; { int b = r[13]; int a = b + 0; r[2] = m.read32(a + 0); r[3] = m.read32(a + 4); r[4] = m.read32(a + 8); r[5] = m.read32(a + 12); r[6] = m.read32(a + 16); r[7] = m.read32(a + 20); r[8] = m.read32(a + 24); r[10] = m.read32(a + 28); r[11] = m.read32(a + 32); int t = m.read32(a + 36); r[13] = b + 40; c.state.branchExchange(t); }
        return 2;
    }
    private static int b39d1c(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[3] + r[0]; int n = r[3] + r[0]; r[1] = (byte) m.read8(a); }
        { int a = r[2] + (r[0] << 0); int n = r[2] + (r[0] << 0); m.write8(a, r[1]); }
        { int a = r[3] + (r[0] << 0); int n = r[3] + (r[0] << 0); r[7] = m.read8(a); }
        c.sub(r[7], 0);
        r[15] = 236848; if (((c.state.cpsr & 0x40000000) != 0)) { r[15] = 236912; }
        return 5;
    }
    private static int b39d70(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[0] = r[0] + 1;
        c.sub(r[0], r[4]);
        r[15] = 236924; if (((c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) { r[15] = 236828; }
        return 3;
    }
    private static int b39d74(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        c.sub(r[0], r[4]);
        r[15] = 236924; if (((c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) { r[15] = 236828; }
        return 2;
    }
    private static int b39ebc(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[13] - 4; int n = r[13] - 4; m.write32(a, r[14]); r[13] = n; }
        { int b = r[13]; int a = b + 4; r[12] = m.read32(a + 0); r[14] = m.read32(a + 4); }
        r[0] = r[12] * r[0];
        r[1] = (r[1] << 1);
        r[0] = r[3] * r[1] + r[0];
        r[0] = r[14] * r[2] + r[0];
        r[1] = (r[0] >> 31);
        r[0] = r[0] + (r[1] >>> 16);
        r[0] = (r[0] >> 16);
        r[15] = 237280; c.step(); if (c.halted || r[15] != 237284 || c.stopReason.length() != 0) return 9;
        r[15] = 237284; c.step(); if (c.halted || r[15] != 237288 || c.stopReason.length() != 0) return 9;
        r[15] = 237288; c.step(); if (c.halted || r[15] != 237292 || c.stopReason.length() != 0) return 9;
        r[15] = 237292; c.step(); if (c.halted || r[15] != 237296 || c.stopReason.length() != 0) return 9;
        if (((c.state.cpsr & 0x40000000) != 0)) r[3] = r[0] & (r[13] << 24);
        { int b = r[13]; int a = b - 32; m.write32(a + 0, r[3]); m.write32(a + 4, r[4]); m.write32(a + 8, r[5]); m.write32(a + 12, r[6]); m.write32(a + 16, r[7]); m.write32(a + 20, r[8]); m.write32(a + 24, r[10]); m.write32(a + 28, r[14]); r[13] = b - 32; }
        r[6] = r[0];
        { int a = r[1] + 0; int n = r[1] + 0; r[0] = m.ldr(a); }
        r[5] = r[1];
        r[1] = r[0] + 1;
        { int a = r[5] + 0; int n = r[5] + 0; m.write32(a, r[1]); }
        { int a = r[6] + r[0]; int n = r[6] + r[0]; r[0] = (byte) m.read8(a); }
        r[10] = r[2];
        r[7] = (r[0] >> 4);
        r[8] = r[0] & 7;
        r[15] = 237340; c.step(); if (c.halted || r[15] != 237344 || c.stopReason.length() != 0) return 20;
        if (((c.state.cpsr & 0x40000000) != 0)) r[0] = r[1] + 1;
        if (((c.state.cpsr & 0x40000000) != 0)) { int a = r[5] + 0; int n = r[5] + 0; m.write32(a, r[0]); }
        if (((c.state.cpsr & 0x40000000) != 0)) { int a = r[6] + r[1]; int n = r[6] + r[1]; r[4] = (byte) m.read8(a); }
        r[15] = 237360; if (((c.state.cpsr & 0x40000000) != 0)) { r[15] = 237376; }
        return 24;
    }
    private static int b3dbb4(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        c.sub(r[0], 0);
        r[15] = 252860; if (((c.state.cpsr & 0x40000000) != 0)) { r[15] = 252896; }
        return 2;
    }
    private static int b3dbbc(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[0] + 4; int n = r[0] + 4; r[2] = m.ldr(a); }
        { int a = r[0] + 8; int n = r[0] + 8; r[1] = m.ldr(a); }
        r[2] = r[2] - 1;
        c.sub(r[1], r[2]);
        if ((((c.state.cpsr & 0x40000000) != 0) || (c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) r[2] = r[1] + 1;
        if ((((c.state.cpsr & 0x40000000) != 0) || (c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) { int a = r[0] + 8; int n = r[0] + 8; m.write32(a, r[2]); }
        if ((((c.state.cpsr & 0x40000000) != 0) || (c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) { int a = r[0] + 0; int n = r[0] + 0; r[0] = m.ldr(a); }
        if ((((c.state.cpsr & 0x40000000) != 0) || (c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) { int a = r[0] + r[1]; int n = r[0] + r[1]; r[0] = (byte) m.read8(a); }
        r[15] = 252896; if ((((c.state.cpsr & 0x40000000) != 0) || (c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) { r[15] = 252900; }
        return 9;
    }
    private static int b3dbe4(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[0] = (r[0] << 24);
        r[0] = (r[0] >> 24);
        r[15] = 252912; c.state.branchExchange(r[14]);
        return 3;
    }
    private static int b3df20(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        c.sub(r[0], 0);
        r[15] = 253736; if (((c.state.cpsr & 0x40000000) != 0)) c.state.branchExchange(r[14]);
        return 2;
    }
    private static int b3df28(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[2] = 63488;
        r[3] = 2016;
        r[3] = r[3] & (r[1] >> 5);
        r[2] = r[2] & (r[1] >> 8);
        r[2] = r[2] | r[3];
        r[3] = (r[1] << 24);
        r[2] = r[2] | (r[3] >>> 27);
        { int a = r[0] + 8; int n = r[0] + 8; m.write32(a, r[2]); r[0] = n; }
        { int a = r[0] + 4; int n = r[0] + 4; m.write32(a, r[1]); }
        { r[15] = 316084; }
        return 10;
    }
    private static int b3df60(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int b = r[13]; int a = b - 24; m.write32(a + 0, r[4]); m.write32(a + 4, r[5]); m.write32(a + 8, r[6]); m.write32(a + 12, r[7]); m.write32(a + 16, r[8]); m.write32(a + 20, r[14]); r[13] = b - 24; }
        { int a = r[13] + 32; int n = r[13] + 32; r[6] = m.ldr(a); }
        { int a = r[13] + 36; int n = r[13] + 36; r[7] = m.ldr(a); }
        { int a = r[13] + 24; int n = r[13] + 24; r[12] = m.ldr(a); }
        { int a = r[13] + 28; int n = r[13] + 28; r[14] = m.ldr(a); }
        { int a = r[0] + 0; int n = r[0] + 0; r[5] = m.ldr(a); }
        { int a = r[2] + 0; int n = r[2] + 0; r[8] = m.ldr(a); }
        c.sub(r[5], r[12]);
        if (((c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) r[4] = r[5];
        if (((c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) r[4] = r[12];
        r[12] = r[12] + r[6];
        r[5] = r[5] + r[8];
        r[5] = r[5] - 1;
        r[12] = r[12] - 1;
        c.sub(r[5], r[12]);
        if ((((c.state.cpsr & 0x40000000) != 0) || (c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) r[12] = r[5];
        { int a = r[1] + 0; int n = r[1] + 0; r[5] = m.ldr(a); }
        r[6] = r[12];
        c.sub(r[5], r[14]);
        { int a = r[3] + 0; int n = r[3] + 0; r[8] = m.ldr(a); }
        if (((c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) r[12] = r[5];
        if (((c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) r[12] = r[14];
        r[14] = r[14] + r[7];
        r[5] = r[5] + r[8];
        r[5] = r[5] - 1;
        r[14] = r[14] - 1;
        c.sub(r[5], r[14]);
        if ((((c.state.cpsr & 0x40000000) != 0) || (c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) r[14] = r[5];
        r[5] = r[6] - r[4];
        r[5] = r[5] + 1;
        r[14] = r[14] - r[12];
        r[14] = r[14] + 1;
        c.sub(r[5], 0);
        if ((((c.state.cpsr & 0x40000000) == 0) && (c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) c.sub(r[14], 0);
        if ((((c.state.cpsr & 0x40000000) == 0) && (c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) { int a = r[0] + 0; int n = r[0] + 0; m.write32(a, r[4]); }
        if ((((c.state.cpsr & 0x40000000) == 0) && (c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) { int a = r[1] + 0; int n = r[1] + 0; m.write32(a, r[12]); }
        if ((((c.state.cpsr & 0x40000000) == 0) && (c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) { int a = r[2] + 0; int n = r[2] + 0; m.write32(a, r[5]); }
        if ((((c.state.cpsr & 0x40000000) == 0) && (c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) { int a = r[3] + 0; int n = r[3] + 0; m.write32(a, r[14]); }
        if ((((c.state.cpsr & 0x40000000) == 0) && (c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) r[0] = 1;
        r[15] = 253952; if ((((c.state.cpsr & 0x40000000) == 0) && (c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) { int b = r[13]; int a = b + 0; r[4] = m.read32(a + 0); r[5] = m.read32(a + 4); r[6] = m.read32(a + 8); r[7] = m.read32(a + 12); r[8] = m.read32(a + 16); int t = m.read32(a + 20); r[13] = b + 24; c.state.branchExchange(t); }
        return 40;
    }
    private static int b3e008(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int b = r[13]; int a = b - 8; m.write32(a + 0, r[4]); m.write32(a + 4, r[14]); r[13] = b - 8; }
        { int a = r[13] + 12; int n = r[13] + 12; r[4] = m.ldr(a); }
        { int a = r[13] + 8; int n = r[13] + 8; r[14] = m.ldr(a); }
        r[12] = 0;
        c.sub(r[1], r[4]);
        r[15] = 253984; if ((((c.state.cpsr & 0x40000000) == 0) && (c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) { r[15] = 254004; }
        return 6;
    }
    private static int b3e020(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        c.sub(r[1], r[3]);
        if (((c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) r[12] = 8;
        r[15] = 253996; if (((c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) { r[15] = 254008; }
        return 3;
    }
    private static int b3e02c(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        c.sub(r[1], 0);
        r[15] = 254004; if (((c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) { r[15] = 254008; }
        return 2;
    }
    private static int b3e038(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        c.sub(r[0], r[14]);
        if ((((c.state.cpsr & 0x40000000) == 0) && (c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) r[12] = r[12] | 2;
        r[15] = 254020; if ((((c.state.cpsr & 0x40000000) == 0) && (c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) { r[15] = 254032; }
        return 3;
    }
    private static int b3e044(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        c.sub(r[0], r[2]);
        if (((c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) c.sub(r[0], 0);
        if (((c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) r[12] = r[12] | 1;
        r[0] = r[12];
        r[15] = 254040; { int b = r[13]; int a = b + 0; r[4] = m.read32(a + 0); int t = m.read32(a + 4); r[13] = b + 8; c.state.branchExchange(t); }
        return 5;
    }
    private static int b3e050(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[0] = r[12];
        r[15] = 254040; { int b = r[13]; int a = b + 0; r[4] = m.read32(a + 0); int t = m.read32(a + 4); r[13] = b + 8; c.state.branchExchange(t); }
        return 2;
    }
    private static int b3e058(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int b = r[13]; int a = b - 32; m.write32(a + 0, r[4]); m.write32(a + 4, r[5]); m.write32(a + 8, r[6]); m.write32(a + 12, r[7]); m.write32(a + 16, r[8]); m.write32(a + 20, r[10]); m.write32(a + 24, r[11]); m.write32(a + 28, r[14]); r[13] = b - 32; }
        r[13] = r[13] - 32;
        r[7] = r[3];
        r[6] = r[1];
        r[5] = r[2];
        { int a = r[13] + 68; int n = r[13] + 68; r[2] = m.ldr(a); }
        { int a = r[13] + 72; int n = r[13] + 72; r[1] = m.ldr(a); }
        { int a = r[13] + 64; int n = r[13] + 64; r[3] = m.ldr(a); }
        r[4] = r[0];
        { int a = r[13] + 76; int n = r[13] + 76; r[0] = m.ldr(a); }
        r[11] = r[13] + 8;
        r[10] = 0;
        { int b = r[11]; int a = b + 0; m.write32(a + 0, r[2]); m.write32(a + 4, r[3]); m.write32(a + 8, r[10]); }
        r[1] = r[3] + r[1];
        r[10] = r[1] - 1;
        { int a = r[4] + 0; int n = r[4] + 0; r[1] = m.ldr(a); }
        r[0] = r[2] + r[0];
        r[11] = r[0] - 1;
        r[0] = 0;
        c.sub(r[1], 0);
        if (((c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) { int a = r[4] + 0; int n = r[4] + 0; m.write32(a, r[0]); }
        { int a = r[6] + 0; int n = r[6] + 0; r[1] = m.ldr(a); }
        r[8] = 0;
        c.sub(r[1], 0);
        if (((c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) { int a = r[6] + 0; int n = r[6] + 0; m.write32(a, r[0]); }
        { int a = r[5] + 0; int n = r[5] + 0; r[0] = m.ldr(a); }
        c.sub(r[0], r[10]);
        if ((((c.state.cpsr & 0x40000000) == 0) && (c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) { int a = r[5] + 0; int n = r[5] + 0; m.write32(a, r[10]); }
        { int a = r[7] + 0; int n = r[7] + 0; r[0] = m.ldr(a); }
        c.sub(r[0], r[11]);
        if ((((c.state.cpsr & 0x40000000) == 0) && (c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) { int a = r[7] + 0; int n = r[7] + 0; m.write32(a, r[11]); }
        { int b = r[13]; int a = b + 0; m.write32(a + 0, r[10]); m.write32(a + 4, r[11]); }
        { int a = r[6] + 0; int n = r[6] + 0; r[1] = m.ldr(a); }
        { int a = r[4] + 0; int n = r[4] + 0; r[0] = m.ldr(a); }
        { int a = r[13] + 12; int n = r[13] + 12; r[2] = m.ldr(a); }
        { int a = r[13] + 8; int n = r[13] + 8; r[3] = m.ldr(a); }
        { r[14] = 254188; r[15] = 253960; }
        return 37;
    }
    private static int b3e0ec(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[13] + 28; int n = r[13] + 28; m.write32(a, r[0]); }
        { int b = r[13]; int a = b + 0; m.write32(a + 0, r[10]); m.write32(a + 4, r[11]); }
        { int a = r[7] + 0; int n = r[7] + 0; r[1] = m.ldr(a); }
        { r[15] = 254584; }
        return 4;
    }
    private static int b3e0fc(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[13] + 28; int n = r[13] + 28; r[0] = m.ldr(a); }
        { int a = r[13] + 24; int n = r[13] + 24; r[1] = m.ldr(a); }
        r[15] = 254212; c.step(); if (c.halted || r[15] != 254216 || c.stopReason.length() != 0) return 2;
        r[15] = 254220; if (((c.state.cpsr & 0x40000000) != 0)) { r[15] = 254608; }
        return 3;
    }
    private static int b3e278(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[5] + 0; int n = r[5] + 0; r[0] = m.ldr(a); }
        { int a = r[13] + 12; int n = r[13] + 12; r[2] = m.ldr(a); }
        { int a = r[13] + 8; int n = r[13] + 8; r[3] = m.ldr(a); }
        { r[14] = 254600; r[15] = 253960; }
        return 4;
    }
    private static int b3e288(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[13] + 24; int n = r[13] + 24; m.write32(a, r[0]); }
        { r[15] = 254204; }
        return 2;
    }
    private static int b3e290(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[13] = r[13] + 32;
        r[15] = 254616; { int b = r[13]; int a = b + 0; r[4] = m.read32(a + 0); r[5] = m.read32(a + 4); r[6] = m.read32(a + 8); r[7] = m.read32(a + 12); r[8] = m.read32(a + 16); r[10] = m.read32(a + 20); r[11] = m.read32(a + 24); int t = m.read32(a + 28); r[13] = b + 32; c.state.branchExchange(t); }
        return 2;
    }
    private static int b3e298(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int b = r[13]; int a = b - 24; m.write32(a + 0, r[0]); m.write32(a + 4, r[1]); m.write32(a + 8, r[2]); m.write32(a + 12, r[3]); m.write32(a + 16, r[4]); m.write32(a + 20, r[14]); r[13] = b - 24; }
        r[13] = r[13] - 16;
        r[15] = 254624; c.step(); if (c.halted || r[15] != 254628 || c.stopReason.length() != 0) return 2;
        r[15] = 254632; if (((c.state.cpsr & 0x40000000) != 0)) { r[15] = 254756; }
        return 3;
    }
    private static int b3e2a8(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[4] + 32; int n = r[4] + 32; r[1] = m.ldr(a); }
        { int a = r[13] + 20; int n = r[13] + 20; r[0] = m.ldr(a); }
        r[3] = r[4] + 16;
        r[0] = r[1] + r[0];
        { int a = r[13] + 20; int n = r[13] + 20; m.write32(a, r[0]); }
        { int a = r[4] + 36; int n = r[4] + 36; r[0] = m.ldr(a); }
        { int a = r[13] + 24; int n = r[13] + 24; r[2] = m.ldr(a); }
        r[2] = r[0] + r[2];
        { int a = r[13] + 24; int n = r[13] + 24; m.write32(a, r[2]); }
        { int a = r[13] + 28; int n = r[13] + 28; r[2] = m.ldr(a); }
        r[1] = r[1] + r[2];
        { int a = r[13] + 28; int n = r[13] + 28; m.write32(a, r[1]); }
        { int a = r[13] + 40; int n = r[13] + 40; r[1] = m.ldr(a); }
        r[0] = r[0] + r[1];
        { int a = r[13] + 40; int n = r[13] + 40; m.write32(a, r[0]); }
        { int b = r[3]; int a = b + 0; r[0] = m.read32(a + 0); r[1] = m.read32(a + 4); r[2] = m.read32(a + 8); r[3] = m.read32(a + 12); }
        { int b = r[13]; int a = b + 0; m.write32(a + 0, r[0]); m.write32(a + 4, r[1]); m.write32(a + 8, r[2]); m.write32(a + 12, r[3]); }
        r[3] = r[13] + 40;
        r[2] = r[13] + 28;
        r[1] = r[13] + 24;
        r[0] = r[13] + 20;
        { r[14] = 254720; r[15] = 254040; }
        return 22;
    }
    private static int b3e300(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[4] + 8; int n = r[4] + 8; r[0] = m.ldr(a); }
        { int a = r[13] + 40; int n = r[13] + 40; r[2] = m.ldr(a); }
        r[3] = (r[0] << 16);
        r[3] = (r[3] >>> 16);
        { int b = r[13]; int a = b + 0; m.write32(a + 0, r[2]); m.write32(a + 4, r[3]); }
        { int a = r[4] + 0; int n = r[4] + 0; r[0] = m.ldr(a); }
        r[3] = r[13] + 20;
        { int b = r[3]; int a = b + 0; r[1] = m.read32(a + 0); r[2] = m.read32(a + 4); r[3] = m.read32(a + 8); }
        { r[14] = 254756; r[15] = 314812; }
        return 9;
    }
    private static int b3e324(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[13] = r[13] + 32;
        r[15] = 254764; { int b = r[13]; int a = b + 0; r[4] = m.read32(a + 0); int t = m.read32(a + 4); r[13] = b + 8; c.state.branchExchange(t); }
        return 2;
    }
    private static int b3e518(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int b = r[13]; int a = b - 20; m.write32(a + 0, r[4]); m.write32(a + 4, r[5]); m.write32(a + 8, r[6]); m.write32(a + 12, r[7]); m.write32(a + 16, r[14]); r[13] = b - 20; }
        r[15] = 255260; c.step(); if (c.halted || r[15] != 255264 || c.stopReason.length() != 0) return 1;
        r[13] = r[13] - 28;
        r[12] = r[1];
        if (((c.state.cpsr & 0x40000000) == 0)) c.sub(r[12], 0);
        { int a = r[13] + 48; int n = r[13] + 48; r[0] = m.ldr(a); }
        r[15] = 255284; if (((c.state.cpsr & 0x40000000) != 0)) { r[15] = 255432; }
        return 6;
    }
    private static int b3e534(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[15] = 255284; c.step(); if (c.halted || r[15] != 255288 || c.stopReason.length() != 0) return 0;
        if (((c.state.cpsr & 0x40000000) == 0)) { int a = r[12] + 8; int n = r[12] + 8; r[1] = m.ldr(a); }
        if (((c.state.cpsr & 0x40000000) == 0)) r[2] = r[2] - r[1];
        r[15] = 255300; if (((c.state.cpsr & 0x40000000) == 0)) { r[15] = 255312; }
        return 3;
    }
    private static int b3e544(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[15] = 255300; c.step(); if (c.halted || r[15] != 255304 || c.stopReason.length() != 0) return 0;
        if (((c.state.cpsr & 0x40000000) == 0)) { int a = r[12] + 8; int n = r[12] + 8; r[1] = m.ldr(a); }
        if (((c.state.cpsr & 0x40000000) == 0)) r[2] = r[2] - (r[1] >> 1);
        r[15] = 255312; c.step(); if (c.halted || r[15] != 255316 || c.stopReason.length() != 0) return 2;
        if (((c.state.cpsr & 0x40000000) == 0)) { int a = r[12] + 12; int n = r[12] + 12; r[0] = m.ldr(a); }
        if (((c.state.cpsr & 0x40000000) == 0)) r[3] = r[3] - r[0];
        r[15] = 255328; if (((c.state.cpsr & 0x40000000) == 0)) { r[15] = 255340; }
        return 5;
    }
    private static int b3e550(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[15] = 255312; c.step(); if (c.halted || r[15] != 255316 || c.stopReason.length() != 0) return 0;
        if (((c.state.cpsr & 0x40000000) == 0)) { int a = r[12] + 12; int n = r[12] + 12; r[0] = m.ldr(a); }
        if (((c.state.cpsr & 0x40000000) == 0)) r[3] = r[3] - r[0];
        r[15] = 255328; if (((c.state.cpsr & 0x40000000) == 0)) { r[15] = 255340; }
        return 3;
    }
    private static int b3e560(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[15] = 255328; c.step(); if (c.halted || r[15] != 255332 || c.stopReason.length() != 0) return 0;
        if (((c.state.cpsr & 0x40000000) == 0)) { int a = r[12] + 12; int n = r[12] + 12; r[0] = m.ldr(a); }
        if (((c.state.cpsr & 0x40000000) == 0)) r[3] = r[3] - (r[0] >> 1);
        { int a = r[14] + 32; int n = r[14] + 32; r[4] = m.ldr(a); }
        { int a = r[12] + 8; int n = r[12] + 8; r[0] = m.ldr(a); }
        r[4] = r[4] + r[2];
        { int a = r[14] + 36; int n = r[14] + 36; r[2] = m.ldr(a); }
        { int a = r[12] + 12; int n = r[12] + 12; r[1] = m.ldr(a); }
        r[5] = r[2] + r[3];
        { int a = r[14] + 48; int n = r[14] + 48; r[2] = m.read8(a); }
        r[6] = 0;
        r[7] = 0;
        c.sub(r[2], 255);
        r[15] = 255384; if (((c.state.cpsr & 0x20000000) != 0)) { r[15] = 255440; }
        return 13;
    }
    private static int b3e56c(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[14] + 32; int n = r[14] + 32; r[4] = m.ldr(a); }
        { int a = r[12] + 8; int n = r[12] + 8; r[0] = m.ldr(a); }
        r[4] = r[4] + r[2];
        { int a = r[14] + 36; int n = r[14] + 36; r[2] = m.ldr(a); }
        { int a = r[12] + 12; int n = r[12] + 12; r[1] = m.ldr(a); }
        r[5] = r[2] + r[3];
        { int a = r[14] + 48; int n = r[14] + 48; r[2] = m.read8(a); }
        r[6] = 0;
        r[7] = 0;
        c.sub(r[2], 255);
        r[15] = 255384; if (((c.state.cpsr & 0x20000000) != 0)) { r[15] = 255440; }
        return 11;
    }
    private static int b3e5c8(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[13] = r[13] + 28;
        r[15] = 255440; { int b = r[13]; int a = b + 0; r[4] = m.read32(a + 0); r[5] = m.read32(a + 4); r[6] = m.read32(a + 8); r[7] = m.read32(a + 12); int t = m.read32(a + 16); r[13] = b + 20; c.state.branchExchange(t); }
        return 2;
    }
    private static int b3e5d0(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[3] = 1;
        r[2] = r[13] + 8;
        { int b = r[2]; int a = b + 0; m.write32(a + 0, r[0]); m.write32(a + 4, r[1]); m.write32(a + 8, r[3]); }
        { int b = r[13]; int a = b + 0; m.write32(a + 0, r[6]); m.write32(a + 4, r[7]); }
        { int a = r[12] + 4; int n = r[12] + 4; r[3] = m.ldr(a); }
        { int a = r[14] + 0; int n = r[14] + 0; r[0] = m.ldr(a); }
        r[2] = r[5];
        r[1] = r[4];
        { r[14] = 255476; r[15] = 312500; }
        return 9;
    }
    private static int b3e5f4(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { r[15] = 255432; }
        return 1;
    }
    private static int b3e740(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int b = r[13]; int a = b - 24; m.write32(a + 0, r[0]); m.write32(a + 4, r[1]); m.write32(a + 8, r[2]); m.write32(a + 12, r[3]); m.write32(a + 16, r[4]); m.write32(a + 20, r[14]); r[13] = b - 24; }
        r[13] = r[13] - 16;
        r[15] = 255816; c.step(); if (c.halted || r[15] != 255820 || c.stopReason.length() != 0) return 2;
        r[15] = 255824; if (((c.state.cpsr & 0x40000000) != 0)) { r[15] = 255928; }
        return 3;
    }
    private static int b3e750(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[4] + 40; int n = r[4] + 40; r[2] = m.ldr(a); }
        { int a = r[4] + 44; int n = r[4] + 44; r[3] = m.ldr(a); }
        r[1] = 0;
        { int a = r[13] + 0; int n = r[13] + 0; m.write32(a, r[1]); }
        { int b = r[13]; int a = b + 4; m.write32(a + 0, r[1]); m.write32(a + 4, r[2]); m.write32(a + 8, r[3]); }
        r[3] = r[13] + 40;
        r[2] = r[13] + 28;
        r[1] = r[13] + 24;
        r[0] = r[13] + 20;
        { r[14] = 255864; r[15] = 253792; }
        return 10;
    }
    private static int b3e778(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[13] + 20; int n = r[13] + 20; r[0] = m.ldr(a); }
        { int a = r[4] + 16; int n = r[4] + 16; m.write32(a, r[0]); }
        { int a = r[13] + 24; int n = r[13] + 24; r[0] = m.ldr(a); }
        { int a = r[4] + 20; int n = r[4] + 20; m.write32(a, r[0]); }
        { int a = r[13] + 28; int n = r[13] + 28; r[0] = m.ldr(a); }
        { int a = r[4] + 24; int n = r[4] + 24; m.write32(a, r[0]); }
        { int a = r[13] + 40; int n = r[13] + 40; r[0] = m.ldr(a); }
        { int a = r[4] + 28; int n = r[4] + 28; m.write32(a, r[0]); }
        { r[14] = 255900; r[15] = 315524; }
        return 9;
    }
}
