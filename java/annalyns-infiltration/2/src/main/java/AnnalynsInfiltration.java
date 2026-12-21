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
        if(petDogIsPresent) {
            if(!knightIsAwake && !archerIsAwake && !prisonerIsAwake) return true;
            if(knightIsAwake && !archerIsAwake && !prisonerIsAwake) return true;
            if(canSignalPrisoner(archerIsAwake, prisonerIsAwake)) return true;
            return false;
        } else {
            if(prisonerIsAwake && !knightIsAwake && !archerIsAwake) return true;
            return false;
        }
    }
}
