public class Student{
    private String name;
    private float kg;
    private int cm;
    private char gender;
    public void setName (String name){
        if (name.length() < 3 || name.length() > 50){
            throw new IllegalArgumentException("Name muss zwischen 3 und 50 charaktern sein");
        }
        this.name = name;
    }
    public void setKg(float kg){
        if (kg > 635 || kg < 2){
            throw new IllegalArgumentException("Lebst du noch? 😭");
        }
        this.kg = kg;
    }
    public void setCm(int cm){
        if (cm < 50){
            throw new IllegalArgumentException("Ich diskriminiere nicht, aber mir wäre das Peinlich.");
        } else if (cm > 250){
            throw new IllegalArgumentException("Wie ist das Wetter da oben?");
        }
        this.cm = cm;
    }
    public void setGender(char gender){
        gender = Character.toLowerCase(gender);
        if (gender != 'm' && gender != 'w'){
            throw new IllegalArgumentException("Nur 'm'/'M' oder 'w'/'W' erlaubt. Sorry Queers!");
        }
        this.gender = gender;
    }
    public Student(String name, float kg, int cm, char gender){
        this.setName(name);
        this.setKg(kg);
        this.setCm(cm);
        this.setGender(gender);
    }
    public Student(String name, boolean isMan, int cm, float kg){
        this.setName(name);
        this.setKg(kg);
        this.setCm(cm);
        if (isMan){
            this.setGender('m');
        }
        else this.setGender('w');
    }
    public float bmiRechner(){
        return this.kg/((this.cm/100.0f)*(this.cm/100.0f));
    }
    public String mannOderFrau(){
        if (this.gender == 'm')
            return "Männlich";
        else
            return "Weiblich";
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
        } else return "Fehler; kein valides Gender angegeben.";
    }
    public void printStudent(){
        System.out.println("Name :" + this.name );
        System.out.println("Gender: " + this.mannOderFrau() );
        System.out.println("Gewicht: " + this.kg );
        System.out.println("Größe: " + this.cm );
        System.out.println("BMI: " + this.bmiRechner() );
        System.out.println("BMI Norm: " + this.gewichtsNorm() );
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
