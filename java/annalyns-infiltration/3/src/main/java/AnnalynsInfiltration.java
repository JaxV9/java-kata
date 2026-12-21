class AnnalynsInfiltration {
    public static boolean canFastAttack(boolean knightIsAwake) {
        return !knightIsAwake;
    }

    public static boolean canSpy(boolean knightIsAwake, boolean archerIsAwake, boolean prisonerIsAwake) {
        return knightIsAwake || archerIsAwake || prisonerIsAwake;
    }

    public static boolean canSignalPrisoner(boolean archerIsAwake, boolean prisonerIsAwake) {
        return !archerIsAwake && prisonerIsAwake;
    }

    public static boolean canFreePrisoner(boolean knightIsAwake, boolean archerIsAwake, boolean prisonerIsAwake, boolean petDogIsPresent) {
        if(!petDogIsPresent) {
            return prisonerIsAwake && !knightIsAwake && !archerIsAwake;
        }
        if(!knightIsAwake && !archerIsAwake && !prisonerIsAwake) return true;
        if(knightIsAwake && !archerIsAwake && !prisonerIsAwake) return true;
        if(canSignalPrisoner(archerIsAwake, prisonerIsAwake)) return true;
        return false;
    }
}
