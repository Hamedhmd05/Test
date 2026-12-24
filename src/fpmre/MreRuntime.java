package fpmre;

/** Prépare les registres comme MREmu (ArmApp::start / Bridge::ads_start) et exécute le point d'entrée. */
final class MreRuntime implements ArmInterpreter.SwiHandler {
    private final MreApi api;
    boolean returned;
    MreRuntime(MreApi api) { this.api = api; }

    public boolean handle(ArmInterpreter cpu, int number) throws Exception {
        if (number == 0) { returned = true; cpu.halted = true; cpu.stopReason = "Entrée retournée"; return true; }
        return api.handle(cpu, number);
    }

    /** Appelle un rappel de l'application ; null si tout s'est bien passé. */
    String call(ArmInterpreter cpu, int function, int a, int b, int limit) throws Exception {
        if (function == 0 || api.exitRequested) return null;
        returned = false; cpu.halted = false; cpu.stopReason = "";
        cpu.state.r[0] = a; cpu.state.r[1] = b;
        cpu.state.r[13] = api.stackTop; cpu.state.r[14] = api.returnAddress;
        cpu.state.branchExchange(function);
        String reason = execute(cpu, limit);
        return returned || api.exitRequested ? null : reason + " (rappel 0x" + Integer.toHexString(function) + ")";
    }

    ArmInterpreter boot(LoadImage image) throws Exception {
        ArmInterpreter cpu = new ArmInterpreter(image.memory, image.entryPoint);
        cpu.setSwiHandler(this);
        cpu.compiled = image.compiled;
        int[] r = cpu.state.r;
        int getSym = api.armEntries[0];
        r[14] = api.returnAddress;
        r[13] = api.stackTop;
        if (image.ads) {
            r[13] -= 8;
            image.memory.write32(r[13], 0);
            image.memory.write32(r[13] + 4, api.returnAddress);
            int p = image.dataBase - ElfLoader.ADS_PARAMS_SIZE;
            int[] params = {r[13], getSym, image.heapBase, image.heapLimit, ElfLoader.ADS_STACK_SIZE};
            for (int i = 0; i < params.length; i++) image.memory.write32(p + 4 * i, params[i]);
            r[9] = image.dataBase;
        } else {
            r[0] = getSym;
            r[9] = image.dataBase;
            cpu.endAddress = api.returnAddress; cpu.hookPc = Subway.HOOK_PC; cpu.hookAt = image.dataBase + Subway.HOOK_OFFSET; cpu.hookValue = getSym;
        }
        return cpu;
    }

    private String execute(ArmInterpreter cpu, int limit) throws Exception {
        try {
            cpu.run(limit);
            return cpu.stopReason.length() > 0 ? cpu.stopReason : "Limite d'instructions atteinte";
        } catch (IndexOutOfBoundsException e) {
            return "Accès mémoire invalide : " + e.getMessage();
        }
    }

    static String run(LoadImage image, MreApi api, int limit) throws Exception {
        MreRuntime runtime = new MreRuntime(api);
        ArmInterpreter cpu = runtime.boot(image);
        return runtime.report(image, cpu, runtime.execute(cpu, limit));
    }

    private String report(LoadImage image, ArmInterpreter cpu, String reason) {
        int[] r = cpu.state.r;
        StringBuffer out = new StringBuffer();
        if (image.note != null) out.append(image.note).append('\n');
        out.append(image.compiled ? "Converti, " : "Interprété, ").append(image.ads ? "ADS" : "GCC").append(" : ").append(reason)
           .append("\nPC=0x").append(Integer.toHexString(r[15]))
           .append(" LR=0x").append(Integer.toHexString(r[14]))
           .append("\nInstructions : ").append(cpu.instructions);
        if (api.missing.size() > 0) out.append("\nFonctions non implémentées :");
        for (int i = 0; i < api.missing.size(); i++) out.append("\n- ").append((String)api.missing.elementAt(i));
        return out.toString();
    }
}
