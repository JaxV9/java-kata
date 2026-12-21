class Fighter {

    boolean isVulnerable() {
        return true;
    }

    int getDamagePoints(Fighter fighter) {
        return 1;
    }
}

class Warrior extends Fighter {

    @Override()
    boolean isVulnerable() {
        return false;
    }
    
    public String toString() {
        return "Fighter is a Warrior";
    }

    public int getDamagePoints(Fighter fighter) {
        return fighter.isVulnerable() ? 10 : 6;
    }
}

class Wizard extends Fighter {
    boolean preparedSpell = false;

    @Override()
    boolean isVulnerable() {
        return preparedSpell  ? false : true;
    }
    
    public String toString() {
        return "Fighter is a Wizard";
    }

    public void prepareSpell() {
        preparedSpell = true;
    }

    public int getDamagePoints(Fighter fighter) {
        return preparedSpell ? 12 : 3;
    }
}