package gro.spengergasse.AutoBus;

class Autobus {

    private Person[] sitze;

    public Autobus(int sitze) {
        this.sitze = new Person[sitze];
    }

    // Anforderungen an die Methode:

    // 1) Exception werfen wenn
    // 1a) person is null
    // 2a) person ist bereits im Bus (caller über logikfehler informieren)

    // 2) die Person auf den ersten freien Sitz setzten und "true" zurückgeben
    // 3) wenn kein Platz mehr frei ist, nix machen und "false" zurückgeben
    public boolean einsteigen(Person person) {
        if (person == null){
            throw new IllegalArgumentException("null sollte nie einsteigen");
        }
        if (istDrin(person)){
            throw new IllegalArgumentException("person sitzt schon drinnen");
        }
        for (int n = 0; n < sitze.length ; n++ ){
            if (sitze[n] == null) {
            sitze[n] = person;
            return true;
            }
        }
        return false;
    }
    // gibt zurück, ob die Person im Bus ist ( true / false )
    // throws on NULL
    public boolean istDrin(Person person) {
        for (Person value : sitze) {
            if (value == person) return true;
        }
        return false;
    }
    
    public boolean istVoll(){
        //for (int n = 0 ; n < sitze.length; n++) if (sitze[n] == null) return false;
        //return true;
        return !istDrin(null);
    }
    
    public boolean hatPlatz(){
        //for (int n = 0 ; n < sitze.length; n++) if (sitze[n] == null) return true;
        //return false;
        return istDrin(null);
    }
}
