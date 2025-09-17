public class Student{
    private String name;
    private float kg;
    private int cm;
    private char gender;
    public void setName (String name) {
        this.name = name;
    }
    public void setKg(float kg){
        this.kg = kg;
    }
    public void setCm(int cm){
        this.cm = cm;
    }
    public void setGender(char gender){
        this.gender = gender;
    }
    public Student(String name, float kg, int cm, char gender){
        this.setName(name);
        this.setKg(kg);
        this.setCm(cm);
        this.setGender(gender);
    }
    public float bmiRechner(){
        return this.kg/((this.cm/100.0f)*(this.cm/100.0f));
    }
    public String mannOderFrau(){
        if (this.gender == 'm')
            return "Männlich";
        else
            if (this.gender == 'w')
                return "Weiblich";
        return "Kein bekannter Gender angegeben (sorry Queers)";
    }
    public String gewichtsNorm() {
        if (this.gender == 'm') {
            if (this.bmiRechner() >= 25.0f) return "Übergewichtig"; 
            else if (this.bmiRechner() <= 20.0f) return "Untergewichtig";
            else return "Normalgewichtig";
        } else if (this.gender == 'w') {
            if (this.bmiRechner() >= 24.0f) return "Übergewichtig"; 
            else if (this.bmiRechner() <= 19.0f) return "Untergewichtig";
            else return "Normalgewichtig";
        }
        return "Kein bekannter Gender angegeben (sorry Queers)";
    }
    public String printStudent(){
        return this.name +"(Gender: " + this.mannOderFrau() + ") (" + this.gewichtsNorm() + ")";
    }
/*
    m: 20-25 (incl) Norm
    w: 19-24 (incl) Norm
    if gender != m, w
        "unknown gender"
    elif gender = m
        if gender =
*/
}
