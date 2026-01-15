import java.time.LocalDate;


public class User {

    private String jmeno;
    private String prijmeni;
    private LocalDate datumNarozeni;
    private String email;
    private String heslo;


    public User(String jmeno, String prijmeni, LocalDate datumNarozeni, String email, String heslo) {
        this.jmeno = Utils.formatName(jmeno);
        this.prijmeni = Utils.formatName(prijmeni);
        this.datumNarozeni = datumNarozeni;
        this.email = email;
        this.heslo = heslo;


    }

    public int getVek(){
        return Utils.getAge(datumNarozeni);


    }

    @Override

    public String toString() {
        return "Uživatel: " + jmeno + " " + prijmeni + "\nVěk: " + getVek() + "\nEmail: " + Utils.maskEmail(email);
    }

}
