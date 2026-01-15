import java.time.LocalDate;
import java.time.Period;
import java.util.Random;

public class Utils {


    public static String formatName(String text){
        if(text == null || text.trim().isEmpty()){
            return "";
        }

        text = text.trim().toLowerCase();
        return text.substring(0, 1).toUpperCase() + text.substring(1);
    }

    public static int getAge(LocalDate date){
        return Period.between(date, LocalDate.now()).getYears();
    }

    public static boolean isValidEmail(String email) {
        return email.contains("@") && email.contains(".");
    }

    public static String generateEmail(String jmeno, String prijmeni){
        int cislo = new Random().nextInt(900) + 100;
        return (jmeno + prijmeni + cislo + "@firma.cz").toLowerCase();
    }

    public static String maskEmail(String email){
        int at =  email.indexOf("@");
        return email.substring(0,2) + "***" + email.substring(at);
    }

    public static String generatePassword(int delka){
        if (delka <= 0) {
            return "";
        }

        String znaky = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
        Random r =  new Random();
        String heslo = "";

        for(int i = 0; i < delka; i++){
            heslo += znaky.charAt(r.nextInt(znaky.length()));
        }
        return heslo;
    }
}


